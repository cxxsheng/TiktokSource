package com.bytedance.gamecp.cloudgame_impl.activity;

import X.AnonymousClass1268;
import X.C126B;
import X.C126C;
import X.C126O;
import X.C19662011pX;
import X.C197347123a;
import X.C197358123l;
import X.C19758012Bz;
import X.C846970X4i;
import X.InterfaceC197516129n;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS51S0200000_39;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLifeCycle;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerOrientation;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public class CGLynxActivity extends FragmentActivity {
    public static final Map<String, C126B> l = new LinkedHashMap();
    public C126B g;
    public C126C h;
    public AnonymousClass1268 i;
    public boolean j;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 183));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 179));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 180));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 184));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 181));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 182));
    public final C126O k = new InterfaceC197516129n() { // from class: X.126O
        @Override // X.InterfaceC197516129n
        public final String getTag() {
            return null;
        }

        @Override // X.InterfaceC197516129n
        public final void onLoadSuccess() {
            String str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx full screen load success, schema: ");
            C126B c126b = this.LIZ.g;
            if (c126b != null) {
                str = c126b.LIZ;
            } else {
                str = null;
            }
            sb.append(str);
            C197347123a.LIZLLL("CGLynxActivity", StringBuilderCache.release(sb));
            View view = (View) this.LIZ.b.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "access$getErrorContainer(...)");
            UtilityKotlinExtentionsKt.LJIIJJI(view, false);
        }

        @Override // X.InterfaceC197516129n
        public final void LIZIZ(Integer num, String str) {
            String str2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx full screen load failed, schema: ");
            C126B c126b = this.LIZ.g;
            if (c126b != null) {
                str2 = c126b.LIZ;
            } else {
                str2 = null;
            }
            sb.append(str2);
            C197347123a.LIZ("CGLynxActivity", StringBuilderCache.release(sb));
            View view = (View) this.LIZ.b.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "access$getErrorContainer(...)");
            UtilityKotlinExtentionsKt.LJIIJJI(view, true);
            View view2 = (View) this.LIZ.c.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "access$getErrorRetryPage(...)");
            UtilityKotlinExtentionsKt.LJIIJJI(view2, true);
            View view3 = (View) this.LIZ.f.getValue();
            Intrinsics.checkNotNullExpressionValue(view3, "access$getLoadingBall(...)");
            UtilityKotlinExtentionsKt.LJIIJJI(view3, false);
        }
    };

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.j = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.j = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C126C c126c = this.h;
        if (c126c != null) {
            c126c.LIZJ(null);
            AnonymousClass1268 anonymousClass1268 = this.i;
            if (anonymousClass1268 != null) {
                anonymousClass1268.LJIILJJIL(c126c, true);
            }
        }
        this.h = null;
        this.i = null;
        this.g = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.act.CGLynxActivity", "com_bytedance_gamecp_cloudgame_impl_activity_CGLynxActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C126B cgLynxConfig;
        C126C c126c = this.h;
        if (c126c != null) {
            c126c.LJII(CGLynxContainerLifeCycle.CONTAINER_BACKPRESSED.getValue(), "cg.onLynxContainerLifeCycle", null);
        }
        C126C c126c2 = this.h;
        if (c126c2 == null || (cgLynxConfig = c126c2.getCgLynxConfig()) == null || !cgLynxConfig.LJIIJJI) {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AnonymousClass1268 anonymousClass1268LJJJLL;
        WindowManager.LayoutParams attributes;
        C19758012Bz c19758012Bz;
        CGLynxProvider cGLynxProvider;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("cg_lynx_activity_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        C126B c126bRemove = l.remove(stringExtra);
        C197358123l c197358123lLIZIZ = CGInstanceManagerV2.LIZIZ();
        CGLynxContainerOrientation cGLynxContainerOrientation = null;
        if (c197358123lLIZIZ != null && (c19758012Bz = c197358123lLIZIZ.LIZ) != null && (cGLynxProvider = (CGLynxProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null) {
            anonymousClass1268LJJJLL = cGLynxProvider.LJJJLL();
        } else {
            anonymousClass1268LJJJLL = null;
        }
        if (c126bRemove != null && anonymousClass1268LJJJLL != null) {
            this.i = anonymousClass1268LJJJLL;
            this.g = c126bRemove;
            try {
                C846970X4i.LIZ(getWindow());
                C846970X4i.LIZIZ(getWindow());
                int i = 1;
                if (Build.VERSION.SDK_INT >= 28) {
                    Window window = getWindow();
                    if (window != null) {
                        attributes = window.getAttributes();
                        if (attributes != null) {
                            attributes.layoutInDisplayCutoutMode = 1;
                        }
                    } else {
                        attributes = null;
                    }
                    Window window2 = getWindow();
                    if (window2 != null) {
                        window2.setAttributes(attributes);
                    }
                }
                if (C19662011pX.LIZ()) {
                    C126B c126b = this.g;
                    if (c126b != null) {
                        cGLynxContainerOrientation = c126b.LJI;
                    }
                    if (cGLynxContainerOrientation == CGLynxContainerOrientation.LANDSCAPE) {
                        i = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, i);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.act.CGLynxActivity", "fitScreen", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1375);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.d.getValue(), new ACListenerS51S0200000_39(c126bRemove, this, 8));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.e.getValue(), new ACListenerS19S0200000_6(c126bRemove, this, 62));
            C126C c126cLIZJ = anonymousClass1268LJJJLL.LIZJ(this, c126bRemove, this.k);
            this.h = c126cLIZJ;
            ViewGroup viewGroup = (ViewGroup) this.a.getValue();
            Intrinsics.checkNotNullExpressionValue(viewGroup, "<get-lynxCardContainer>(...)");
            c126cLIZJ.LIZIZ(viewGroup, new FrameLayout.LayoutParams(-1, -1));
            return;
        }
        C197347123a.LIZ("CGLynxActivity", "onCreate lynxConfig or lynxViewManager null");
        finish();
    }
}
