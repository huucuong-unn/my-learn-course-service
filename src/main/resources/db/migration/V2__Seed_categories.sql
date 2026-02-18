INSERT INTO categories (id, name, slug, description, created_at, updated_at)
VALUES
    (gen_random_uuid(), 'Development', 'development', 'Software engineering, web development, and mobile apps.', NOW(), NOW()),
    (gen_random_uuid(), 'Business', 'business', 'Entrepreneurship, management, and marketing.', NOW(), NOW()),
    (gen_random_uuid(), 'Design', 'design', 'Graphic design, UI/UX, and 3D modeling.', NOW(), NOW()),
    (gen_random_uuid(), 'Marketing', 'marketing', 'Digital marketing, SEO, and social media.', NOW(), NOW());