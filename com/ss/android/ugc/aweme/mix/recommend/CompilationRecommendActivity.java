package com.ss.android.ugc.aweme.mix.recommend;

import X.C0MIB;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C14HE;
import X.C1699330uDI;
import X.C1699400uDP;
import X.C554090LhU;
import X.C920003bv;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.recommend.fragment.CompilationRecommendFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationRecommendActivity extends DetailActivity {
    public static final /* synthetic */ int T1 = 0;
    public long H1 = -1;
    public final Lazy L1 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 624));
    public Boolean P1;

    public final C554090LhU d5() {
        return (C554090LhU) this.L1.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        if (isFinishing()) {
            return;
        }
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f0100e9, R.anim.__res_0x7f010101);
        e5();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        e5();
        Boolean bool = this.P1;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            int i = C14HE.LJIIL;
            C920003bv.LIZ.LJIL(zBooleanValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.H1 = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mix1.rec2.CompilationRecommendActivity", "com_ss_android_ugc_aweme_mix_recommend_CompilationRecommendActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mix1.rec2.CompilationRecommendActivity", "com_ss_android_ugc_aweme_mix_recommend_CompilationRecommendActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void e5() {
        String uid;
        String str;
        String str2;
        String str3;
        String uid2;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer numValueOf;
        String gameContentCollectionId;
        User user;
        User user2;
        if (this.H1 > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.H1;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "compilation_play");
            MixStruct mixStructYk1 = d5().Yk1();
            if (mixStructYk1 == null || (user2 = mixStructYk1.author) == null || (uid = user2.getUid()) == null) {
                uid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            MixStruct mixStructYk12 = d5().Yk1();
            if (mixStructYk12 != null) {
                str = mixStructYk12.mixId;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("compilation_id", str);
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("more_compilation_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.recommend.CompilationRecommendActivity", "com.ss.android.ugc.aweme.mix.recommend.CompilationRecommendActivity", "reportStayTime", "()V", "0");
            C0MIB c0mib = d5().b;
            if (c0mib == null || (str2 = c0mib.LIZ) == null) {
                str2 = "";
            }
            MixStruct mixStructYk13 = d5().Yk1();
            if (mixStructYk13 != null) {
                str3 = mixStructYk13.mixId;
            } else {
                str3 = null;
            }
            MixStruct mixStructYk14 = d5().Yk1();
            if (mixStructYk14 != null && (user = mixStructYk14.author) != null) {
                uid2 = user.getUid();
            } else {
                uid2 = null;
            }
            C1699400uDP c1699400uDP = d5().c;
            if (c1699400uDP != null) {
                str4 = c1699400uDP.LIZLLL;
            } else {
                str4 = null;
            }
            C0MIB c0mib2 = d5().b;
            if (c0mib2 != null) {
                str5 = c0mib2.LJFF;
            } else {
                str5 = null;
            }
            C0MIB c0mib3 = d5().b;
            if (c0mib3 != null) {
                str6 = c0mib3.LJI;
            } else {
                str6 = null;
            }
            MixStruct mixStructYk15 = d5().Yk1();
            C0MIB c0mib4 = d5().b;
            if (c0mib4 == null || (str7 = c0mib4.LJIIL) == null) {
                str7 = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "compilation_play"), TuplesKt.to("compilation_id", str3), TuplesKt.to("author_id", uid2), TuplesKt.to("previous_page", str2), TuplesKt.to("pre_compilation_id", str4), TuplesKt.to("feed_group_id", str5), TuplesKt.to("feed_author_id", str6), TuplesKt.to("compilation_enter_method", str7)));
            eventMapBuilderNewBuilder2.appendParam("duration", jCurrentTimeMillis);
            if (mixStructYk15 != null) {
                numValueOf = Integer.valueOf(mixStructYk15.mixPicType);
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder2.appendParam("mix_pic_type", C1699330uDI.LIZ(numValueOf));
            eventMapBuilderNewBuilder2.appendParam("playlist_id", str3);
            if (mixStructYk15 != null) {
                gameContentCollectionId = mixStructYk15.getGameContentCollectionId();
            } else {
                gameContentCollectionId = null;
            }
            eventMapBuilderNewBuilder2.appendParam("game_content_collection_id", gameContentCollectionId);
            MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder2, null, mixStructYk15, 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "stayTimeEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Ljava/lang/String;)V", ProfileManager.VERSION);
            this.H1 = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final DetailFragment h4(FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        param.setPreviousPage("compilation_play");
        param.setEventType("compilation_recommend");
        new MixVideoParam();
        Bundle bundle = new Bundle();
        bundle.putSerializable("feed_param", param);
        CompilationRecommendFragment compilationRecommendFragment = new CompilationRecommendFragment();
        compilationRecommendFragment.setArguments(bundle);
        return compilationRecommendFragment;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = CompilationRecommendActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        int i = C14HE.LJIIL;
        this.P1 = Boolean.valueOf(C920003bv.LIZ.LJIIIIZZ);
        overridePendingTransition(R.anim.__res_0x7f0100ed, R.anim.__res_0x7f0100ea);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CompilationRecommendActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
