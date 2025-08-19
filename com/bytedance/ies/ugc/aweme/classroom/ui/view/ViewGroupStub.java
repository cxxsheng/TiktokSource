package com.bytedance.ies.ugc.aweme.classroom.ui.view;

import X.C04GU;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;

@RemoteViews.RemoteView
/* loaded from: classes12.dex */
public final class ViewGroupStub extends ViewGroup {
    public int a;
    public int b;
    public final Context c;
    public WeakReference<ViewGroup> d;
    public LayoutInflater e;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public void setOnInflateListener(C04GU c04gu) {
    }

    public int getInflatedId() {
        return this.a;
    }

    public LayoutInflater getLayoutInflater() {
        return this.e;
    }

    public int getLayoutResource() {
        return this.b;
    }

    public final ViewGroup LIZ() throws Throwable {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            if (this.b != 0) {
                ViewGroup viewGroup = (ViewGroup) parent;
                LayoutInflater layoutInflaterFrom = this.e;
                if (layoutInflaterFrom == null) {
                    layoutInflaterFrom = LayoutInflater.from(this.c);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, this.b, viewGroup, false);
                int i = this.a;
                if (i != -1) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(i);
                    SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "com.bytedance.ies.ugc.aweme.classroom.ui.view.ViewGroupStub.inflateViewNoAdd()");
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    int iIndexOfChild = viewGroup.indexOfChild(this);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, this);
                    ViewGroup.LayoutParams layoutParams = getLayoutParams();
                    if (layoutParams != null) {
                        viewGroup.addView(viewGroup2, iIndexOfChild, layoutParams);
                    } else {
                        viewGroup.addView(viewGroup2, iIndexOfChild);
                    }
                    this.d = new WeakReference<>(viewGroup2);
                    return viewGroup2;
                }
                throw new IllegalStateException("must be ViewGroup");
            }
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
    }

    public void setInflatedId(int i) {
        this.a = i;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.e = layoutInflater;
    }

    public void setLayoutResource(int i) {
        this.b = i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.vie8", "com_bytedance_ies_ugc_aweme_classroom_ui_view_ViewGroupStub_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) throws Throwable {
        WeakReference<ViewGroup> weakReference = this.d;
        if (weakReference != null) {
            ViewGroup viewGroup = weakReference.get();
            if (viewGroup != null) {
                viewGroup.setVisibility(i);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i);
        if (i != 0 && i != 4) {
            return;
        }
        LIZ();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public ViewGroupStub(Context context, AttributeSet attributeSet) throws Throwable {
        super(context);
        this.c = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0405e2, R.attr.__res_0x7f0406a8, R.attr.__res_0x7f04070e}, 0, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, new int[]{R.attr.__res_0x7f0405e2, R.attr.__res_0x7f0406a8, R.attr.__res_0x7f04070e}, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        this.a = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        this.b = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(1, -1));
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.ies.ugc.aweme.classroom.ui.view.ViewGroupStub.<init>()");
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        WeakReference<ViewGroup> weakReference = this.d;
        if (weakReference != null) {
            ViewGroup viewGroup = weakReference.get();
            if (viewGroup != null) {
                viewGroup.addView(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("addView called on un-referenced view");
        }
        LIZ().addView(view, i, layoutParams);
    }
}
