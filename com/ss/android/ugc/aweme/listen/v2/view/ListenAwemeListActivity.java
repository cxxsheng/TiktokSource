package com.ss.android.ugc.aweme.listen.v2.view;

import X.AbstractC20195513tO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1305300jxl;
import X.C1311104xu;
import X.C1501905na;
import X.C20196613tZ;
import X.C20203913uk;
import X.C21620319cc;
import X.InterfaceC20194413tD;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeListFlow;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeListCard;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeListActivity;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenAwemeListActivity extends AppCompatActivity {
    public AbstractC20195513tO b;
    public C2Feed c;
    public long e;
    public boolean j;
    public String a = "none";
    public String d = "视频收藏";
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public final C20196613tZ k = new InterfaceC20194413tD() { // from class: X.13tZ
        @Override // X.InterfaceC20194413tD
        public final void LJ() {
        }

        @Override // X.InterfaceC20194413tD
        public final void LIZ(Aweme aweme, EntranceParam entranceParam, C1678810tgC status) {
            List<C20140813kZ> listNl1;
            RecyclerView recyclerView;
            String aid;
            Intrinsics.checkNotNullParameter(entranceParam, "entranceParam");
            Intrinsics.checkNotNullParameter(status, "status");
            AbstractC20195513tO abstractC20195513tO = this.LIZ.b;
            if (abstractC20195513tO != null && (listNl1 = abstractC20195513tO.nl1()) != null) {
                Iterator it = ((ArrayList) listNl1).iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        C20140813kZ c20140813kZ = (C20140813kZ) it.next();
                        String aid2 = c20140813kZ.getAweme().getAid();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(aid2, aid) && c20140813kZ.getAweme().getAid() != null) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf != null) {
                    ListenAwemeListActivity listenAwemeListActivity = this.LIZ;
                    int iIntValue = numValueOf.intValue();
                    C2Feed c2Feed = listenAwemeListActivity.c;
                    if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
                        recyclerView.scrollToPosition(iIntValue);
                    }
                }
            }
        }
    };

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        String modelName = this.a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("model_name", modelName);
        eventMapBuilderNewBuilder.appendParam("enter_from", "listen_video");
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "modelPageStayTime", "(Ljava/lang/String;Ljava/lang/String;J)V", ProfileManager.VERSION);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.loginService().LIZJ(new IAccountService.LoginParamBuilder().build());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.v.ListenAwemeListActivity", "com_ss_android_ugc_aweme_listen_v2_view_ListenAwemeListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lis1.v2.v.ListenAwemeListActivity", "com_ss_android_ugc_aweme_listen_v2_view_ListenAwemeListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC20195513tO listenAwemeListFlow;
        ImageView startBtn;
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        String name = ListenAwemeListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        if (windowInsetsController != null) {
            boolean z = true;
            if (AppCompatDelegate.getDefaultNightMode() != 1) {
                z = false;
            }
            windowInsetsController.setAppearanceLightStatusBars(z);
        }
        getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0111);
        String stringExtra = getIntent().getStringExtra(Scene.SCENE_SERVICE);
        String str = "none";
        if (stringExtra == null) {
            stringExtra = "none";
        }
        this.a = stringExtra;
        this.e = System.currentTimeMillis();
        String stringExtra2 = getIntent().getStringExtra("aid");
        if (stringExtra2 == null) {
            stringExtra2 = "none";
        }
        this.f = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("author_id");
        if (stringExtra3 == null) {
            stringExtra3 = "none";
        }
        this.g = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra(MiPushMessage.KEY_TITLE);
        if (stringExtra4 == null) {
            stringExtra4 = "none";
        }
        this.d = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra("enter_from");
        if (stringExtra5 == null) {
            stringExtra5 = "none";
        }
        this.h = stringExtra5;
        String stringExtra6 = getIntent().getStringExtra("enter_method");
        if (stringExtra6 != null) {
            str = stringExtra6;
        }
        this.i = str;
        if (Intrinsics.areEqual(this.a, "favorite")) {
            listenAwemeListFlow = new ListenAwemeFavoriteFlow(false);
        } else {
            listenAwemeListFlow = new ListenAwemeListFlow(this.a);
        }
        this.b = listenAwemeListFlow;
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet2 = listenAwemeListFlow.w;
        if (enableReserveStatusSet2 != null && (nextLiveData2 = enableReserveStatusSet2.LJ) != null) {
            nextLiveData2.observe(this, new C1311104xu(new ALambdaS924S0100000_40(this, 176)));
        }
        AbstractC20195513tO abstractC20195513tO = this.b;
        if (abstractC20195513tO != null && (enableReserveStatusSet = abstractC20195513tO.w) != null && (nextLiveData = enableReserveStatusSet.LIZLLL) != null) {
            nextLiveData.observe(this, new C1311104xu(new ALambdaS924S0100000_40(this, 177)));
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.if0);
        C2Feed.Companion companion = C2Feed.Companion;
        Intrinsics.checkNotNull(viewGroup);
        C2Feed c2FeedWithConfig = companion.withConfig(viewGroup, new ALambdaS930S0100000_46(this, 519));
        c2FeedWithConfig.addCard(new ListenAwemeListCard(new C20203913uk(this, this.a, this.d, this.b, this.k, this.h, this.i)));
        this.c = c2FeedWithConfig;
        c2FeedWithConfig.LJJI(new C1305300jxl() { // from class: X.13u0
            @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
            public final void onLoadMore() {
                AbstractC20195513tO abstractC20195513tO2 = this.LIZ.b;
                if (abstractC20195513tO2 != null) {
                    abstractC20195513tO2.rl1(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "listen_video"), TuplesKt.to("previous_page", this.LIZ.h)));
                }
            }
        }, C2Feed.LoadMoreOrRefresh.LoadMore, true, false);
        DuxButtonTitleBar duxButtonTitleBar = (DuxButtonTitleBar) findViewById(R.id.title_bar);
        if (duxButtonTitleBar != null) {
            ImageView startBtn2 = duxButtonTitleBar.getStartBtn();
            if (startBtn2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startBtn2, new ACListenerS40S0100000_2(this, 3030));
            }
            duxButtonTitleBar.setTitle(this.d);
        }
        if (ListenAwemeLargeFontExperiment.LIZ()) {
            FeedFontMode feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ();
            int iLIZIZ = C1501905na.LIZIZ(12);
            if (feedFontModeLIZIZ == FeedFontMode.SCALE_115) {
                iLIZIZ = C1501905na.LIZIZ(10);
            } else if (feedFontModeLIZIZ == FeedFontMode.SCALE_130) {
                iLIZIZ = C1501905na.LIZIZ(9);
            }
            if (duxButtonTitleBar != null && (startBtn = duxButtonTitleBar.getStartBtn()) != null) {
                startBtn.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
            }
        }
        TextView titleView = duxButtonTitleBar.getTitleView();
        if ((titleView instanceof DuxTextView) && titleView != null) {
            ListenAwemeCommonExtKt.LJI(titleView, null, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ListenAwemeListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
