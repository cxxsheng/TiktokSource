package com.ss.android.ugc.aweme.o.common.view;

import X.C0XNL;
import X.C2232321CIp;
import X.InterfaceC2232331CIq;
import Y.ARunnableS96S0300000_47;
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
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import defpackage.v2;
import java.lang.ref.WeakReference;

@RemoteViews.RemoteView
/* loaded from: classes43.dex */
public final class ViewGroupStub extends ViewGroup {
    public static boolean g;
    public int a;
    public int b;
    public final Context c;
    public WeakReference<ViewGroup> d;
    public LayoutInflater e;
    public InterfaceC2232331CIq f;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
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

    public final ViewGroup LIZ() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            if (this.b != 0) {
                ViewGroup viewGroup = (ViewGroup) parent;
                ViewGroup viewGroupLIZIZ = LIZIZ(viewGroup);
                int iIndexOfChild = viewGroup.indexOfChild(this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, this);
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams != null) {
                    viewGroup.addView(viewGroupLIZIZ, iIndexOfChild, layoutParams);
                } else {
                    viewGroup.addView(viewGroupLIZIZ, iIndexOfChild);
                }
                this.d = new WeakReference<>(viewGroupLIZIZ);
                InterfaceC2232331CIq interfaceC2232331CIq = this.f;
                if (interfaceC2232331CIq != null) {
                    C2232321CIp c2232321CIp = (C2232321CIp) interfaceC2232331CIq;
                    viewGroupLIZIZ.addView(c2232321CIp.LIZ, c2232321CIp.LIZIZ, c2232321CIp.LIZJ);
                }
                return viewGroupLIZIZ;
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

    public void setOnInflateListener(InterfaceC2232331CIq interfaceC2232331CIq) {
        this.f = interfaceC2232331CIq;
    }

    public final ViewGroup LIZIZ(ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = this.e;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(this.c);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, this.b, viewGroup, false);
        int i = this.a;
        if (i != -1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(i);
            SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "com.ss.android.ugc.aweme.o.common.view.ViewGroupStub.inflateViewNoAdd()");
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        throw new IllegalStateException("must be ViewGroup");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com.v.vie8", "com_ss_android_ugc_aweme_o_common_view_ViewGroupStub_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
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
        try {
            LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com.v.vie8", "sevis1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public ViewGroupStub(Context context, AttributeSet attributeSet) {
        super(context);
        this.c = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0405e2, R.attr.__res_0x7f0406a8, R.attr.__res_0x7f04070e}, 0, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, new int[]{R.attr.__res_0x7f0405e2, R.attr.__res_0x7f0406a8, R.attr.__res_0x7f04070e}, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        this.a = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        this.b = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(1, -1));
        SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.o.common.view.ViewGroupStub.<init>()");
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
        try {
            if (g) {
                C2232321CIp c2232321CIp = new C2232321CIp(i, view, layoutParams);
                ViewParent parent = getParent();
                if (parent == null || !(parent instanceof ViewGroup) || this.b == 0) {
                    return;
                }
                QExecutor.INSTANCE.LIZIZ().post(new ARunnableS96S0300000_47(this, (ViewGroup) parent, c2232321CIp, 3));
                return;
            }
            LIZ().addView(view, i, layoutParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com.v.vie8", "av", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
