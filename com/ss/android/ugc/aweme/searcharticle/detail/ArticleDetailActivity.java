package com.ss.android.ugc.aweme.searcharticle.detail;

import X.C0LNI;
import X.C1068460dnl;
import X.C1068830doM;
import X.C1226630hus;
import X.C1226700huz;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C511160JuR;
import X.C846220X1l;
import X.InterfaceC1296730jjw;
import Y.AObjectS164S0100000_26;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.NavigationBarHelper;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.article.ArticleDetailParamsKt;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity;
import com.ss.android.ugc.aweme.searcharticle.detail.fragment.ArticleMainFragment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ArticleDetailActivity extends SearchSwipeBaseActivity implements C0LNI {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1((Activity) this, 405));
    public final Lazy d = ArticleDetailParamsKt.LIZ(this);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1153));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1151));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(970));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1152));
    public ArticleMainFragment i;

    @Override // X.C0LNI
    public final InterfaceC1296730jjw getHelper() {
        ArticleMainFragment articleMainFragment = this.i;
        if (articleMainFragment != null) {
            return articleMainFragment.e;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        ((C1068460dnl) this.f.getValue()).f.postValue(Boolean.FALSE);
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        ((C1068460dnl) this.f.getValue()).f.postValue(Boolean.TRUE);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.searcharticle.de.ArticleDetailActivity", "com_ss_android_ugc_aweme_searcharticle_detail_ArticleDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.searcharticle.de.ArticleDetailActivity", "com_ss_android_ugc_aweme_searcharticle_detail_ArticleDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String enterFrom;
        super.finish();
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        ArticleDetailParams articleDetailParams = (ArticleDetailParams) this.d.getValue();
        String aid = null;
        if (articleDetailParams != null) {
            enterFrom = articleDetailParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        Aweme aweme = (Aweme) this.c.getValue();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        Pair<Integer, Integer> pairLLL = commentServiceLLLL.LLL(this, enterFrom, aid);
        int iIntValue = pairLLL.getFirst().intValue() + pairLLL.getSecond().intValue();
        ArticleDetailParams articleDetailParams2 = (ArticleDetailParams) this.d.getValue();
        Aweme aweme2 = (Aweme) this.c.getValue();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1068830doM.LIZ(eventMapBuilderNewBuilder, articleDetailParams2, aweme2, "a1128.b94652");
        eventMapBuilderNewBuilder.appendParam("read_comment_cnt", iIntValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("end_multi_photo_consume", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.searcharticle.detail.utils.ArticleMob", "com.ss.android.ugc.aweme.searcharticle.detail.utils.ArticleMob", "endConsume", "(Lcom/ss/android/ugc/aweme/article/ArticleDetailParams;Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.searcharticle.de.ArticleDetailActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_searcharticle_detail_ArticleDetailActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        ((C1068460dnl) this.f.getValue()).h.postValue(newConfig);
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Fragment fragment;
        Bundle extras;
        Bundle arguments;
        String name = ArticleDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        C1226630hus c1226630hus = (C1226630hus) this.e.getValue();
        Aweme aweme = (Aweme) this.c.getValue();
        c1226630hus.c = (ArticleDetailParams) this.d.getValue();
        if (aweme != null) {
            Aweme aweme2 = c1226630hus.b;
            if (aweme2 == null) {
                c1226630hus.b = aweme;
            } else {
                aweme2.update(aweme);
            }
            c1226630hus.a.setValue(C1226700huz.LIZ);
        }
        ((C1226630hus) this.e.getValue()).Yk1(false);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2f2b);
        Bundle extras2 = null;
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b94652", (String) null);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (((C1226630hus) this.e.getValue()).b != null) {
            fragment = (Fragment) this.h.getValue();
        } else {
            fragment = (Fragment) this.g.getValue();
        }
        if (fragment.getArguments() == null) {
            Intent intent = getIntent();
            if (intent != null) {
                extras2 = intent.getExtras();
            }
            fragment.setArguments(extras2);
        } else {
            Intent intent2 = getIntent();
            if (intent2 != null && (extras = intent2.getExtras()) != null && (arguments = fragment.getArguments()) != null) {
                arguments.putAll(extras);
            }
        }
        fragmentTransactionBeginTransaction.replace(R.id.hkp, fragment);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        StatusBarUtils.setTransparentSystemUI(this);
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
        NavigationBarHelper navigationBarHelperLIZ = C846220X1l.LIZ(this);
        navigationBarHelperLIZ.Zk1(new NavigationBarHelper.ColorInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060004)));
        navigationBarHelperLIZ.Yk1(this, new AObjectS164S0100000_26(this, 213));
        ((C1226630hus) this.e.getValue()).a.observe(this, new C511160JuR(new ALambdaS910S0100000_26(this, 677)));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ArticleDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
