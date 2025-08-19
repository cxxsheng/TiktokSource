package com.bytedance.ies.ugc.aweme.photos.detail.flow.page;

import X.AbstractActivityC1074780dxx;
import X.AbstractC21647719h2;
import X.C0LNI;
import X.C105Y;
import X.C1071660dsv;
import X.C1072040dtX;
import X.C1220960hlj;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1663080tGp;
import X.C1667410tNo;
import X.C1675020ta5;
import X.C1BKS;
import X.C565630M0g;
import X.InterfaceC1072050dtY;
import X.InterfaceC1296730jjw;
import X.InterfaceC1678980tgT;
import X.InterfaceC207641166y;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.ab.SlidesDragEnablePageConfig;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.slides.minidetail.utils.PhotosFlowMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.experiment.InflateLock2AB;
import com.ss.android.ugc.aweme.experiment.InflateLockAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;

/* loaded from: classes28.dex */
public final class FlowPageActivity extends AbstractActivityC1074780dxx implements C0LNI, InterfaceC1678980tgT, InterfaceC207641166y {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f7759m = 0;
    public SlidesDetailParams b;
    public boolean d;
    public PhotosDetailContainerFragment e;
    public C1675020ta5 l;
    public String c = "";
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(46));
    public final Lazy g = CommonUtilsKt.LJJIIZ(AFLambdaS325S0000000_27.get$arr$(BuildConfig.VERSION_CODE));
    public final ViewModelLazy h = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24((ComponentActivity) this, 75), new ALambdaS855S0100000_24((ComponentActivity) this, 74), new ALambdaS549S0200000_24((Function0) null, this, 4));
    public final ViewModelLazy i = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS855S0100000_24((ComponentActivity) this, 77), new ALambdaS855S0100000_24((ComponentActivity) this, 76), new ALambdaS549S0200000_24((Function0) null, this, 5));
    public final ViewModelLazy j = new ViewModelLazy(Reflection.getOrCreateKotlinClass(PhotosFlowMonitor.class), new ALambdaS855S0100000_24((ComponentActivity) this, 79), new ALambdaS855S0100000_24((ComponentActivity) this, 78), new ALambdaS549S0200000_24((Function0) null, this, 6));
    public final QGroupPresenter k = new QGroupPresenter();

    @Override // X.AbstractActivityC1074780dxx, X.InterfaceC1074790dxy
    public final boolean I0() {
        return false;
    }

    @Override // X.InterfaceC207641166y
    public final String getEnterFrom() {
        return this.c;
    }

    @Override // X.InterfaceC1074790dxy
    public final Fragment LJJIJIL() {
        PhotosDetailContainerFragment photosDetailContainerFragment = new PhotosDetailContainerFragment();
        this.e = photosDetailContainerFragment;
        return photosDetailContainerFragment;
    }

    @Override // X.InterfaceC1678980tgT
    public final Bundle LLLLLJLJLL() {
        SlidesDetailParams slidesDetailParams = this.b;
        if (slidesDetailParams != null) {
            return slidesDetailParams.getExtraBundle();
        }
        return null;
    }

    @Override // X.InterfaceC207641166y
    public final boolean LLZZZIL() {
        AbstractC21647719h2.w.getClass();
        return C565630M0g.LIZ(this).isCurrentPager("page_feed");
    }

    public final C1071660dsv Z3() {
        return (C1071660dsv) this.h.getValue();
    }

    @Override // X.C0LNI
    public final InterfaceC1296730jjw getHelper() {
        PhotosDetailContainerFragment photosDetailContainerFragment = this.e;
        if (photosDetailContainerFragment != null) {
            return photosDetailContainerFragment.h;
        }
        return null;
    }

    @Override // X.InterfaceC207641166y
    public final Aweme LJJLIIIJJI() {
        String playerKey;
        ISlidesSharePlayerManager iSlidesSharePlayerManager = (ISlidesSharePlayerManager) this.g.getValue();
        SlidesDetailParams slidesDetailParams = this.b;
        if (slidesDetailParams != null) {
            playerKey = slidesDetailParams.getPlayerKey();
        } else {
            playerKey = null;
        }
        return iSlidesSharePlayerManager.LJJLIIIJJI(playerKey);
    }

    public final boolean a4() {
        String eventType;
        String[] strArr = SlidesDragEnablePageConfig.LIZ;
        SlidesDetailParams slidesDetailParams = this.b;
        if (slidesDetailParams != null) {
            eventType = slidesDetailParams.getEventType();
        } else {
            eventType = null;
        }
        return ArraysKt___ArraysKt.contains((String[]) SlidesDragEnablePageConfig.LIZIZ.getValue(), eventType);
    }

    public final boolean c4() {
        String eventType;
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            SlidesDetailParams slidesDetailParams = this.b;
            if (slidesDetailParams != null) {
                eventType = slidesDetailParams.getEventType();
            } else {
                eventType = null;
            }
            if (Intrinsics.areEqual(eventType, "homepage_search_result")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        int i;
        Integer numValueOf;
        SlidesDetailParams slidesDetailParams = this.b;
        if (slidesDetailParams != null && (numValueOf = Integer.valueOf(slidesDetailParams.getTransitionAnimationType())) != null && numValueOf.intValue() == 0) {
            i = R.color.__res_0x7f0603d9;
        } else {
            i = R.color.__res_0x7f060004;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((PhotosFlowMonitor) this.j.getValue()).c.clear();
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJLJ(this) || Z3().j) {
            return;
        }
        Z3().Zk1("system_back");
    }

    @Override // X.AbstractActivityC1074780dxx, com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.pag.FlowPageActivity", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_FlowPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.ph.de.flo.pag.FlowPageActivity", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_FlowPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.k.unbind();
        SlidesDetailParams slidesDetailParams = this.b;
        if (slidesDetailParams != null) {
            slidesDetailParams.clearSingleton();
            String playerKey = slidesDetailParams.getPlayerKey();
            Map<String, Long> map = PhotosFlowMonitor.g;
            if (playerKey == null) {
                playerKey = "";
            }
            map.remove(playerKey);
            ((ISlidesSharePlayerManager) this.g.getValue()).LJJL(slidesDetailParams.getPlayerKey());
        }
        C1675020ta5 c1675020ta5 = this.l;
        if (c1675020ta5 != null) {
            Map<String, LayoutInflater> map2 = c1675020ta5.LIZ;
            if (map2 != null) {
                ((ConcurrentHashMap) map2).clear();
            }
            synchronized (c1675020ta5) {
                c1675020ta5.LIZIZ = null;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String eventType;
        Bundle extraBundle;
        String string;
        InterfaceC1072050dtY.i4.getClass();
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (isFinishing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFinishing ");
            sb.append(this);
            C105Y.LIZ(this, StringBuilderCache.release(sb));
        } else {
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            for (Fragment fragment : fragments) {
                if (fragment != null) {
                    C1072040dtX.LIZ(fragment);
                }
            }
        }
        super.finish();
        if (this.d) {
            C1272600j71.LIZ(this);
            return;
        }
        SlidesDetailParams slidesDetailParams = this.b;
        Integer numValueOf = null;
        if (slidesDetailParams != null && (extraBundle = slidesDetailParams.getExtraBundle()) != null && (string = extraBundle.getString("back_to")) != null && string.length() != 0) {
            Aweme aweme = Z3().a.LIZIZ;
            if (!aweme.isDelete() && !C1667410tNo.LJ(aweme)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                Uri uri = Uri.parse(string);
                if (Intrinsics.areEqual("sslocal", uri.getScheme())) {
                    Regex regex = new Regex("sslocal");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("snssdk");
                    sb2.append(AppContextManager.INSTANCE.getAppId());
                    uri = Uri.parse(regex.replaceFirst(string, StringBuilderCache.release(sb2)));
                }
                intent.setData(uri);
                intent.setPackage(getPackageName());
                intent.addCategory("android.intent.category.BROWSABLE");
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            }
        }
        C1BKS c1bks = C1BKS.b;
        SlidesDetailParams slidesDetailParams2 = this.b;
        if (slidesDetailParams2 != null) {
            eventType = slidesDetailParams2.getEventType();
        } else {
            eventType = null;
        }
        SlidesDetailParams slidesDetailParams3 = this.b;
        if (slidesDetailParams3 != null) {
            numValueOf = Integer.valueOf(slidesDetailParams3.getPageType());
        }
        c1bks.LJIIIIZZ(numValueOf, eventType);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("is_recreate", true);
        Aweme aweme = Z3().a.LIZIZ;
        if (aweme.getAwemeType() != -1) {
            ((IAwemeService) this.f.getValue()).LLIIIZ(aweme);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        LayoutInflater layoutInflaterLIZ;
        String[] strArrLIZJ;
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual("layout_inflater", name) && !isFinishing()) {
            if (getBaseContext() != null) {
                C1675020ta5 c1675020ta5 = this.l;
                if (c1675020ta5 != null && c1675020ta5.LIZIZ != null) {
                    Lazy lazy = InflateLockAB.LIZJ;
                    if (((C1220960hlj) lazy.getValue()).LIZ()) {
                        String name2 = ThreadMethodProxy.currentThread().getName();
                        if (name2 != null && (strArrLIZJ = ((C1220960hlj) lazy.getValue()).LIZJ()) != null && ArraysKt___ArraysKt.contains(strArrLIZJ, name2)) {
                            Intrinsics.checkNotNull(name2);
                            layoutInflaterLIZ = c1675020ta5.LIZ(this, name2);
                        } else if (((Boolean) InflateLock2AB.LIZ.getValue()).booleanValue() && !Intrinsics.areEqual(name2, "main")) {
                            Intrinsics.checkNotNull(name2);
                            layoutInflaterLIZ = c1675020ta5.LIZ(this, "other");
                        }
                        if (layoutInflaterLIZ != null) {
                            return layoutInflaterLIZ;
                        }
                    }
                }
            } else {
                "System services not available to Activities before onCreate()".toString();
                throw new IllegalStateException("System services not available to Activities before onCreate()");
            }
        }
        return super.getSystemService(name);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d4  */
    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.FlowPageActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnKeyUp = super.onKeyUp(i, event);
        Z3().onKeyEvent(i, event);
        return zOnKeyUp;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent event) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FlowPageActivity.class.getName(), null);
        }
        Intrinsics.checkNotNullParameter(event, "event");
        Z3().onKeyEvent(i, event);
        return super.onKeyDown(i, event);
    }
}
