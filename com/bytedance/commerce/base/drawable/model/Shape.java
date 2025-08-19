package com.bytedance.commerce.base.drawable.model;

/* loaded from: classes32.dex */
public abstract class Shape {
    public final int value;

    public abstract Shape fromInt();

    /* loaded from: classes53.dex */
    public static final class Rectangle extends Shape {
        public static final Rectangle INSTANCE = new Rectangle();

        @Override // com.bytedance.commerce.base.drawable.model.Shape
        public Shape fromInt() {
            return INSTANCE;
        }

        public Rectangle() {
            super(0);
        }
    }

    public final int getValue() {
        return this.value;
    }

    public Shape(int i) {
        this.value = i;
    }
}
