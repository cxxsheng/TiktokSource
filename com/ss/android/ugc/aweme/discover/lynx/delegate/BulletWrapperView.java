package com.ss.android.ugc.aweme.discover.lynx.delegate;

import X.C0XNL;
import X.C0Z8X;
import X.C1175330ga8;
import X.C889700YoX;
import X.C894840Ywp;
import X.InterfaceC889950Yow;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.widget.SearchPlayerBottomExtraLayout;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes15.dex */
public final class BulletWrapperView extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final Lazy a;
    public boolean b;
    public View c;
    public FrameLayout.LayoutParams d;
    public InterfaceC889950Yow e;

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    public final View getExpandLayout() {
        return this.c;
    }

    public final InterfaceC889950Yow getLayoutCostInspect() {
        return this.e;
    }

    public final FrameLayout.LayoutParams getMContainerViewLayoutParams() {
        return this.d;
    }

    public final boolean getNeedMatchWidth() {
        return this.b;
    }

    private final String getTAG() {
        return (String) this.a.getValue();
    }

    public final void LIZLLL() {
        BulletContainerView bulletContainerView = getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LIZ(C894840Ywp.LIZ(context));
    }

    public final BulletContainerView getBulletContainerView() {
        if (getChildCount() <= 0) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BulletContainerView)) {
            return null;
        }
        return (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    public final void setExpandLayout(View view) {
        this.c = view;
    }

    public final void setLayoutCostInspect(InterfaceC889950Yow interfaceC889950Yow) {
        this.e = interfaceC889950Yow;
    }

    public final void setMContainerViewLayoutParams(FrameLayout.LayoutParams layoutParams) {
        this.d = layoutParams;
    }

    public final void setNeedMatchWidth(boolean z) {
        this.b = z;
    }

    public final void LIZ(BulletContainerView bulletContainerView) {
        addView(bulletContainerView);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        addView(new SearchPlayerBottomExtraLayout(context), new FrameLayout.LayoutParams(-2, -2));
    }

    public final void LIZJ(BulletContainerView bulletContainerView) {
        Intrinsics.checkNotNullParameter(bulletContainerView, "bulletContainerView");
        View view = this.c;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
            this.c = null;
            FrameLayout.LayoutParams layoutParams = this.d;
            if (layoutParams != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, layoutParams);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.del.BulletWrapperView", "com_ss_android_ugc_aweme_discover_lynx_delegate_BulletWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onMeasure(i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        InterfaceC889950Yow interfaceC889950Yow = this.e;
        if (interfaceC889950Yow != null) {
            interfaceC889950Yow.LIZ(jCurrentTimeMillis2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletWrapperView(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 231));
        this.b = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTAG());
        sb.append(" init");
        String name = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ(C894840Ywp.LIZ(context));
        if (z) {
            addView(new View(context), new FrameLayout.LayoutParams(-1, 1));
        }
    }

    public final void LIZIZ(BulletContainerView bulletContainerView, Context context) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bulletContainerView, "bulletContainerView");
        this.d = new FrameLayout.LayoutParams(bulletContainerView.getLayoutParams());
        int width = bulletContainerView.getWidth();
        int height = bulletContainerView.getHeight();
        if (this.c == null) {
            ViewStub viewStub = new ViewStub(context);
            viewStub.setId(R.id.c4u);
            SceneContextHookUtil.setViewInvokePoint(viewStub, "com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView.createBulletExpandView()");
            LinearLayout linearLayout = new LinearLayout(context);
            this.c = linearLayout;
            Intrinsics.checkNotNull(linearLayout, "null cannot be cast to non-null type android.widget.LinearLayout");
            linearLayout.setOrientation(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            linearLayout.addView(new View(context), new FrameLayout.LayoutParams(bulletContainerView.getWidth(), bulletContainerView.getHeight()));
            linearLayout.addView(viewStub);
            ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = (int) UIUtils.dip2Px(viewStub.getContext(), 8.0f);
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, layoutParams2);
            if (C0Z8X.LIZ(context)) {
                strLIZIZ = C889700YoX.LIZ.LIZ();
            } else {
                strLIZIZ = C889700YoX.LIZ.LIZIZ();
            }
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085455);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                drawable.mutate();
                if (strLIZIZ == null) {
                    strLIZIZ = "0";
                }
                DrawableCompat.setTint(drawable, C1175330ga8.LJ(strLIZIZ));
            } else {
                drawable = null;
            }
            linearLayout.setBackground(drawable);
        }
        ViewGroup.LayoutParams layoutParams3 = bulletContainerView.getLayoutParams();
        layoutParams3.width = width;
        layoutParams3.height = height;
        addView(this.c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletWrapperView(Context context, boolean z, boolean z2) {
        this(context, z);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = z2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onLayout(z, i, i2, i3, i4);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        InterfaceC889950Yow interfaceC889950Yow = this.e;
        if (interfaceC889950Yow != null) {
            interfaceC889950Yow.LJI(jCurrentTimeMillis2);
        }
    }
}
