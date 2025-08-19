package com.bytedance.minigame.merge.app.minigame.basic.floatview;

import X.AbstractC1809260x4b;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class AbsFloatViewDelegate<T extends View> extends AbstractC1809260x4b implements FloatViewEventListener {
    public static final Companion Companion = new Companion();
    public AttachArea attachArea;
    public float downTouchX;
    public float downTouchY;
    public int fallDirection;
    public final T floatView;
    public boolean isMoving;
    public final Lazy mValueAnimator$delegate;
    public final Property property;
    public float upViewX;
    public float upViewY;
    public float xFallEnd;
    public float yFallEnd;

    public static final class Companion {
    }

    private final boolean isOutOfPosition(float f, float f2, float f3) {
        return f < f2 || f > f3;
    }

    public boolean canOutOfSafeAreaY() {
        return true;
    }

    public int getAutoFallDirection(float f, float f2, int i) {
        return i;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public void informEventDown(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public void informEventMove(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public void informEventUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public void informFallEnd(int i) {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public void informMoveStart() {
    }

    public boolean isAttachedToEdge() {
        return false;
    }

    public boolean isDraggable() {
        return true;
    }

    public static final class AttachArea {
        public final float lEnd;
        public final float lStart;
        public final float rEnd;
        public final float rStart;

        private Object[] getObjects() {
            return new Object[]{Float.valueOf(this.lStart), Float.valueOf(this.lEnd), Float.valueOf(this.rStart), Float.valueOf(this.rEnd)};
        }

        public final AttachArea copy(float f, float f2, float f3, float f4) {
            return new AttachArea(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AttachArea) {
                return CheckNpe.checkEqual(((AttachArea) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AbsFloatViewDelegate$AttachArea:%s,%s,%s,%s", getObjects());
        }

        public final float getLEnd() {
            return this.lEnd;
        }

        public final float getLStart() {
            return this.lStart;
        }

        public final float getREnd() {
            return this.rEnd;
        }

        public final float getRStart() {
            return this.rStart;
        }

        public AttachArea(float f, float f2, float f3, float f4) {
            this.lStart = f;
            this.lEnd = f2;
            this.rStart = f3;
            this.rEnd = f4;
        }
    }

    public static final class Property {
        public final int allowAttach;
        public final int fallLMargin;
        public final int fallRMargin;
        public final int fallTime;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.allowAttach), Integer.valueOf(this.fallTime), Integer.valueOf(this.fallRMargin), Integer.valueOf(this.fallLMargin)};
        }

        public final Property copy(int i, int i2, int i3, int i4) {
            return new Property(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Property) {
                return CheckNpe.checkEqual(((Property) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AbsFloatViewDelegate$Property:%s,%s,%s,%s", getObjects());
        }

        public final int getAllowAttach() {
            return this.allowAttach;
        }

        public final int getFallLMargin() {
            return this.fallLMargin;
        }

        public final int getFallRMargin() {
            return this.fallRMargin;
        }

        public final int getFallTime() {
            return this.fallTime;
        }

        public Property() {
            this(1, CameraPositionSearchWaitTime.DEFAULT, 0, 0);
        }

        public Property(int i, int i2, int i3, int i4) {
            this.allowAttach = i;
            this.fallTime = i2;
            this.fallRMargin = i3;
            this.fallLMargin = i4;
        }
    }

    public final AttachArea getAttachArea() {
        return this.attachArea;
    }

    public final int getFallDirection() {
        return this.fallDirection;
    }

    public final T getFloatView() {
        return this.floatView;
    }

    public void hide() {
        this.floatView.setVisibility(4);
    }

    public void show() {
        this.floatView.setVisibility(0);
    }

    private final ValueAnimator getMValueAnimator() {
        return (ValueAnimator) this.mValueAnimator$delegate.getValue();
    }

    public final int getViewParentHeight() {
        if (this.floatView.getParent() instanceof View) {
            Object parent = this.floatView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            return ((View) parent).getHeight();
        }
        return 0;
    }

    public final int getViewParentWidth() {
        if (this.floatView.getParent() instanceof View) {
            Object parent = this.floatView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            return ((View) parent).getWidth();
        }
        return 0;
    }

    public void gravityFall() {
        int viewParentWidth;
        this.fallDirection = 0;
        if (this.upViewX + (this.floatView.getWidth() / 2.0d) >= getViewParentWidth() / 2.0d) {
            this.fallDirection = 1;
        }
        this.fallDirection = getAutoFallDirection(this.upViewX, this.upViewY, this.fallDirection);
        if (this.property.getAllowAttach() <= 0) {
            return;
        }
        if (this.fallDirection == 0) {
            viewParentWidth = this.property.getFallLMargin();
        } else {
            viewParentWidth = (getViewParentWidth() - this.floatView.getWidth()) - this.property.getFallRMargin();
        }
        this.xFallEnd = viewParentWidth;
        if (isAttachedToEdge()) {
            this.xFallEnd = this.upViewX;
        }
        int i = this.fallDirection;
        if (i == 0) {
            this.yFallEnd = nearLandPosition(this.upViewY, this.attachArea.getLStart(), this.attachArea.getLEnd());
        } else if (i == 1) {
            this.yFallEnd = nearLandPosition(this.upViewY, this.attachArea.getRStart(), this.attachArea.getREnd());
        }
        getMValueAnimator().setFloatValues(0.0f, 1.0f);
        if (!getMValueAnimator().isRunning()) {
            getMValueAnimator().start();
        }
    }

    public final void setAttachArea(AttachArea attachArea) {
        Intrinsics.checkNotNullParameter(attachArea, "<set-?>");
        this.attachArea = attachArea;
    }

    private final boolean childOfRootView(View view) {
        Object parent;
        View view2 = view;
        while (!Intrinsics.areEqual(view2, view.getRootView())) {
            if (view2 != null) {
                parent = view2.getParent();
            } else {
                parent = null;
            }
            view2 = (View) parent;
            if (view2 == null) {
                return false;
            }
        }
        return true;
    }

    public final void unbindMoveWithChildView(View childView) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        if (!childOfRootView(childView)) {
            AppBrandLogger.e("FloatViewDelegate", "unbind move with a view not child");
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(childView, null);
        }
    }

    public final void bindMoveWithChildView(final View childView) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        if (!childOfRootView(childView)) {
            AppBrandLogger.e("FloatViewDelegate", "bind move with a view not child");
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(childView, new View.OnTouchListener(this) { // from class: com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate.bindMoveWithChildView.1
                public final /* synthetic */ AbsFloatViewDelegate<T> this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent event) {
                    AbsFloatViewDelegate<T> absFloatViewDelegate = this.this$0;
                    Intrinsics.checkNotNullExpressionValue(event, "event");
                    return absFloatViewDelegate.onTouchEventForMove(event, childView);
                }
            });
        }
    }

    public boolean onTouchEventForMove(MotionEvent event, View childView) {
        float rStart;
        float rEnd;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(childView, "childView");
        float x = event.getX();
        float y = event.getY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float f = x - this.downTouchX;
                    float f2 = y - this.downTouchY;
                    if (((Math.abs(f) <= 5.0f || Math.abs(f2) <= 5.0f) && !this.isMoving) || !isDraggable()) {
                        return true;
                    }
                    if (!this.isMoving) {
                        this.isMoving = true;
                        informMoveStart();
                    }
                    if (!isAttachedToEdge()) {
                        T t2 = this.floatView;
                        t2.setX(t2.getX() + f);
                    }
                    T t3 = this.floatView;
                    t3.setY(t3.getY() + f2);
                    int viewParentHeight = getViewParentHeight();
                    if (!canOutOfSafeAreaY()) {
                        if (this.fallDirection == 0) {
                            rStart = this.attachArea.getLStart();
                        } else {
                            rStart = this.attachArea.getRStart();
                        }
                        if (this.fallDirection == 1) {
                            rEnd = this.attachArea.getLEnd();
                        } else {
                            rEnd = this.attachArea.getREnd();
                        }
                        viewParentHeight = (int) rEnd;
                    } else {
                        rStart = 0.0f;
                    }
                    if (this.floatView.getY() < rStart) {
                        this.floatView.setY(rStart);
                    } else if (this.floatView.getY() + this.floatView.getHeight() > viewParentHeight) {
                        this.floatView.setY(viewParentHeight - r1.getHeight());
                    }
                    informEventMove(event);
                    return true;
                }
            } else {
                this.upViewX = this.floatView.getX();
                this.upViewY = this.floatView.getY();
                if (this.isMoving) {
                    gravityFall();
                    informEventUp(event);
                } else {
                    childView.performClick();
                }
                this.isMoving = false;
                return true;
            }
        } else {
            this.downTouchX = x;
            this.downTouchY = y;
            informEventDown(event);
        }
        return true;
    }

    private final float nearLandPosition(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        if (f > f3) {
            return f3 - this.floatView.getHeight();
        }
        return f;
    }

    public AbsFloatViewDelegate(ViewGroup rootView, T floatView, Property property) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(floatView, "floatView");
        Intrinsics.checkNotNullParameter(property, "property");
        this.floatView = floatView;
        this.property = property;
        rootView.addView(floatView);
        floatView.setVisibility(8);
        this.attachArea = new AttachArea(0.0f, getViewParentHeight(), 0.0f, getViewParentHeight());
        this.mValueAnimator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((AbsFloatViewDelegate) this, 86));
    }
}
