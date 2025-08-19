package com.bytedance.commerce.base.drawable;

import X.C1909390zg6;
import X.C1909440zgB;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.commerce.base.drawable.model.Corners;
import com.bytedance.commerce.base.drawable.model.Shape;
import com.bytedance.commerce.base.drawable.model.Size;
import com.bytedance.commerce.base.drawable.model.Stroke;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes32.dex */
public final class DrawableDslKt {
    public static final Drawable layerDrawable(Drawable... drawableArr) {
        return new LayerDrawable(drawableArr);
    }

    public static final Drawable shapeDrawable(Function1<? super IGradientDrawable, Unit> function1) {
        final GradientDrawable gradientDrawable = new GradientDrawable();
        function1.invoke(new IGradientDrawable(gradientDrawable) { // from class: X.0zg5
            public final GradientDrawable LIZ;

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final int getSize() {
                return this.LIZ.getIntrinsicWidth();
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final int[] getColors() {
                "don't support getter".toString();
                throw new IllegalStateException("don't support getter");
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final GradientDrawable.Orientation getOrientation() {
                "don't support getter".toString();
                throw new IllegalStateException("don't support getter");
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final Shape getShape() {
                return getShape().fromInt();
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final int getSolidColor() {
                "don't support getter".toString();
                throw new IllegalStateException("don't support getter");
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final float getCornerRadius() {
                if (Build.VERSION.SDK_INT >= 24) {
                    return this.LIZ.getCornerRadius();
                }
                return FloatCompanionObject.INSTANCE.getNaN();
            }

            {
                this.LIZ = gradientDrawable;
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final void setColors(int[] iArr) {
                this.LIZ.setColors(iArr);
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final void setCornerRadius(float f) {
                this.LIZ.setCornerRadius(f);
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final void setOrientation(GradientDrawable.Orientation orientation) {
                this.LIZ.setOrientation(orientation);
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final void setSize(int i) {
                this.LIZ.setSize(i, i);
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final void setSolidColor(int i) {
                this.LIZ.setColor(i);
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final void setShape(Shape shape) {
                this.LIZ.setShape(shape.getValue());
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final Size size(Function1<? super Size, Unit> function12) {
                Size size = new Size(-1, -1);
                function12.invoke(size);
                this.LIZ.setSize(size.getWidth(), size.getHeight());
                return size;
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final Stroke stroke(Function1<? super Stroke, Unit> function12) {
                Stroke stroke = new Stroke(-1, -1, 0.0f, 0.0f);
                function12.invoke(stroke);
                this.LIZ.setStroke(stroke.getWidth(), stroke.getColor(), stroke.getDashWidth(), stroke.getDashGap());
                return stroke;
            }

            @Override // com.bytedance.commerce.base.drawable.IGradientDrawable
            public final Corners corners(Function1<? super Corners, Unit> function12) {
                Corners corners = new Corners(0.0f, FloatCompanionObject.INSTANCE.getNaN(), FloatCompanionObject.INSTANCE.getNaN(), FloatCompanionObject.INSTANCE.getNaN(), FloatCompanionObject.INSTANCE.getNaN());
                function12.invoke(corners);
                this.LIZ.setCornerRadii(new float[]{corners.orRadius(corners.getTopLeft()), corners.orRadius(corners.getTopLeft()), corners.orRadius(corners.getTopRight()), corners.orRadius(corners.getTopRight()), corners.orRadius(corners.getBottomRight()), corners.orRadius(corners.getBottomRight()), corners.orRadius(corners.getBottomLeft()), corners.orRadius(corners.getBottomLeft())});
                return corners;
            }
        });
        return gradientDrawable;
    }

    public static final Drawable stateListDrawable(Function1<Object, Unit> function1) {
        final StateListDrawable stateListDrawable = new StateListDrawable();
        function1.invoke(new Object(stateListDrawable) { // from class: X.0zgA
        });
        return stateListDrawable;
    }

    /* renamed from: com.bytedance.commerce.base.drawable.DrawableDslKt$circleShape$1, reason: invalid class name */
    public static final class AnonymousClass1 extends Lambda implements Function1<IGradientDrawable, Unit> {
        public final /* synthetic */ int $color;
        public final /* synthetic */ int $diameter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, int i2) {
            super(1);
            this.$color = i;
            this.$diameter = i2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IGradientDrawable iGradientDrawable) {
            IGradientDrawable iGradientDrawable2 = iGradientDrawable;
            iGradientDrawable2.setShape(C1909390zg6.LIZ);
            iGradientDrawable2.setSolidColor(this.$color);
            iGradientDrawable2.size(new ALambdaS921S0100000_37(this, 89));
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.commerce.base.drawable.DrawableDslKt$rectangleShape$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428431 extends Lambda implements Function1<IGradientDrawable, Unit> {
        public final /* synthetic */ int $color;
        public final /* synthetic */ float $cornerRadius;
        public final /* synthetic */ int $height;
        public final /* synthetic */ int $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2428431(int i, int i2, float f, int i3) {
            super(1);
            this.$width = i;
            this.$height = i2;
            this.$cornerRadius = f;
            this.$color = i3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IGradientDrawable iGradientDrawable) {
            IGradientDrawable iGradientDrawable2 = iGradientDrawable;
            iGradientDrawable2.setShape(Shape.Rectangle.INSTANCE);
            iGradientDrawable2.size(new ALambdaS921S0100000_37(this, 90));
            if (!Float.isNaN(this.$cornerRadius)) {
                iGradientDrawable2.setCornerRadius(this.$cornerRadius);
            }
            iGradientDrawable2.setSolidColor(this.$color);
            return Unit.INSTANCE;
        }
    }

    public static final Drawable circleShape(int i, int i2) {
        return shapeDrawable(new AnonymousClass1(i2, i));
    }

    public static final Drawable tintDrawable(int i, Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Drawable drawableCopy = copy(drawable, AFLambdaS395S0000000_37.get$arr$(19));
        DrawableCompat.setTint(drawableCopy, i);
        return drawableCopy;
    }

    public static final Drawable copy(Drawable drawable, Function1<? super Drawable, Unit> function1) {
        Drawable drawableNewDrawable;
        Drawable drawableMutate;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null && (drawableNewDrawable = constantState.newDrawable()) != null && (drawableMutate = drawableNewDrawable.mutate()) != null) {
            function1.invoke(drawableMutate);
            return drawableMutate;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static final Drawable rippleDrawable(int i, Drawable drawable, Drawable drawable2) {
        return new C1909440zgB(i, drawable, drawable2).LIZ;
    }

    public static final Drawable rectangleShape(int i, int i2, int i3, float f) {
        return shapeDrawable(new C2428431(i, i2, f, i3));
    }
}
