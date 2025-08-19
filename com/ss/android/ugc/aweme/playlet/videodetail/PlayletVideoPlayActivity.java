package com.ss.android.ugc.aweme.playlet.videodetail;

import X.AbstractC21647719h2;
import X.AbstractC2276421Dwj;
import X.C03GV;
import X.C08E7;
import X.C1109720esJ;
import X.C1129600fON;
import X.C1254970iea;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1281950jM6;
import X.C1298800jnH;
import X.C1351240l9r;
import X.C1360705Ec;
import X.C1695900u7l;
import X.C1695920u7n;
import X.C1696230u8I;
import X.C1696920u9P;
import X.C1696950u9S;
import X.C1697090u9g;
import X.C1698570uC4;
import X.C1698650uCC;
import X.C1BQP;
import X.C2002107m4;
import X.InterfaceC1129310fNu;
import X.InterfaceC1255000ied;
import X.InterfaceC1297420jl3;
import X.InterfaceC1694430u5O;
import X.InterfaceC1697030u9a;
import X.InterfaceC2137908Ja;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.entertainment.ab.PlayletStartOptExp;
import com.ss.android.ugc.aweme.entertainment.basement.apm.ApmLifeState;
import com.ss.android.ugc.aweme.entertainment.basement.apm.EntertainmentApm;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.payment.request.ApplyCouponScene;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletPageAppWidgetGuideHolder;
import com.ss.android.ugc.aweme.playlet.exp.PlayletColdStartExp;
import com.ss.android.ugc.aweme.playlet.history.PlayletProgressHistoryManager;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.performance.RouterPreloadType;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushUtil;
import com.ss.android.ugc.aweme.playlet.schedule.PlayletBootSchedule;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity;
import com.ss.android.ugc.aweme.playlet.videodetail.extensions.PlayletDetailFeedUIExtension;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.new_pendant_frame.playlet_video.IPlayletVideoPendantService;
import com.ss.android.ugc.pendant_base.playlet_video.service.PlayletVideoPendantServiceDefaultImpl;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.List;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class PlayletVideoPlayActivity extends DetailActivity implements InterfaceC1129310fNu, InterfaceC1697030u9a {
    public static final /* synthetic */ int p2 = 0;
    public FeedParam H1;
    public PlayletVideoParam L1;
    public InterfaceC1297420jl3 P1;
    public boolean V1;
    public String T1 = "";
    public final Lazy b2 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 976));
    public final Lazy g2 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 549));

    @Override // X.InterfaceC1129310fNu
    public final PlayletVideoParam M() {
        return this.L1;
    }

    @Override // X.InterfaceC1697030u9a
    public final DoubleBallLoadingDialog t3() {
        return (DoubleBallLoadingDialog) this.g2.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final boolean a4() {
        String previousPage;
        PlayletVideoParam playletVideoParam = this.L1;
        if (playletVideoParam != null) {
            previousPage = playletVideoParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        if (Intrinsics.areEqual(previousPage, "gold_page")) {
            return false;
        }
        return super.a4();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final View d4() {
        View viewLIZ = C1695920u7n.LIZ(this, R.layout.__res_0x7f0d0b17, "R.layout.detail_feed_activity_video_detail");
        if (viewLIZ == null) {
            View viewD4 = super.d4();
            Intrinsics.checkNotNullExpressionValue(viewD4, "createContentView(...)");
            return viewD4;
        }
        return viewLIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        InterfaceC1297420jl3 interfaceC1297420jl3 = this.P1;
        if (interfaceC1297420jl3 != null) {
            interfaceC1297420jl3.LIZJ(new InterfaceC1694430u5O() { // from class: X.0u9X
                @Override // X.InterfaceC1694430u5O
                public final void LIZIZ() {
                    this.LIZ.superFinish();
                }
            });
        } else {
            superFinish();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        ApmLifeState apmLifeState = ApmLifeState.ON_PAUSE;
        EntertainmentApm.LIZ(apmLifeState);
        super.onPause();
        EntertainmentApm.LIZIZ(apmLifeState);
        Disposable disposable = C1109720esJ.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        C1109720esJ.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        ApmLifeState apmLifeState = ApmLifeState.ON_RESUME;
        EntertainmentApm.LIZ(apmLifeState);
        super.onResume();
        EntertainmentApm.LIZIZ(apmLifeState);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        ApmLifeState apmLifeState = ApmLifeState.ON_START;
        EntertainmentApm.LIZ(apmLifeState);
        super.onStart();
        EntertainmentApm.LIZIZ(apmLifeState);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
        PlayletCenterSourceHolder.INSTANCE.getClass();
        Stack<C1698570uC4> stack = PlayletCenterSourceHolder.LIZ;
        if (!stack.isEmpty()) {
            C1698570uC4 c1698570uC4Peek = stack.peek();
            c1698570uC4Peek.getClass();
            c1698570uC4Peek.LIZJ = "";
        }
        InterfaceC1297420jl3 interfaceC1297420jl3 = this.P1;
        if (interfaceC1297420jl3 != null) {
            interfaceC1297420jl3.LIZ();
        }
        this.P1 = null;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.vid20.pla67", "com_ss_android_ugc_aweme_playlet_videodetail_PlayletVideoPlayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pla2.vid20.pla67", "com_ss_android_ugc_aweme_playlet_videodetail_PlayletVideoPlayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void superFinish() {
        SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment;
        C1698650uCC c1698650uCCVW;
        C1351240l9r c1351240l9rCV = null;
        if (PlayletStartOptExp.LIZIZ()) {
            QLiveData.Companion.getClass();
            QLiveData.sExecutor = null;
            PlayletBootSchedule.LIZ.clear();
            PlayletBootSchedule.LIZIZ.clear();
        }
        DetailFragment detailFragment = this.a;
        if (detailFragment != null) {
            c1351240l9rCV = detailFragment.CV();
        }
        if ((c1351240l9rCV instanceof SeriesVideoPlayDetailPageFragment) && (seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) c1351240l9rCV) != null && (c1698650uCCVW = seriesVideoPlayDetailPageFragment.vW()) != null) {
            c1698650uCCVW.LIZJ();
        }
        super.finish();
        C1696950u9S.LIZ(LJJLIIIJJI(), this.L1);
    }

    public final void d5() {
        C1351240l9r c1351240l9rCV;
        SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment;
        C1698650uCC c1698650uCCVW;
        String previousPage = null;
        if (PlayletStartOptExp.LIZIZ()) {
            QLiveData.Companion.getClass();
            QLiveData.sExecutor = null;
            PlayletBootSchedule.LIZ.clear();
            PlayletBootSchedule.LIZIZ.clear();
        }
        DetailFragment detailFragment = this.a;
        if (detailFragment != null) {
            c1351240l9rCV = detailFragment.CV();
        } else {
            c1351240l9rCV = null;
        }
        if ((c1351240l9rCV instanceof SeriesVideoPlayDetailPageFragment) && (seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) c1351240l9rCV) != null && (c1698650uCCVW = seriesVideoPlayDetailPageFragment.vW()) != null) {
            c1698650uCCVW.LIZJ();
        }
        C1696950u9S.LIZ(LJJLIIIJJI(), this.L1);
        PlayletVideoParam playletVideoParam = this.L1;
        if (playletVideoParam != null) {
            previousPage = playletVideoParam.getPreviousPage();
        }
        if (ColdStartManager.LIZLLL(this, previousPage)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1351240l9r c1351240l9rCV;
        SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment;
        DetailFragment detailFragment = this.a;
        final PlayletPageAppWidgetGuideHolder playletPageAppWidgetGuideHolder = null;
        if (detailFragment != null) {
            c1351240l9rCV = detailFragment.CV();
        } else {
            c1351240l9rCV = null;
        }
        if ((c1351240l9rCV instanceof SeriesVideoPlayDetailPageFragment) && (seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) c1351240l9rCV) != null) {
            playletPageAppWidgetGuideHolder = seriesVideoPlayDetailPageFragment.V3;
        }
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LLJZ(this)) {
            InterfaceC1297420jl3 interfaceC1297420jl3 = this.P1;
            if (interfaceC1297420jl3 != null) {
                interfaceC1297420jl3.LIZJ(new InterfaceC1694430u5O() { // from class: com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity.onBackPressed.1
                    @Override // X.InterfaceC1694430u5O
                    public final void LIZIZ() {
                        PlayletPageAppWidgetGuideHolder playletPageAppWidgetGuideHolder2 = playletPageAppWidgetGuideHolder;
                        if (playletPageAppWidgetGuideHolder2 != null) {
                            playletPageAppWidgetGuideHolder2.LJ(PlayletAppWidgetGuideSource.LEAVE_PLAYLET_PAGE, new ALambdaS864S0100000_33(this, 977));
                        } else {
                            this.d5();
                        }
                    }
                });
                return;
            } else if (playletPageAppWidgetGuideHolder != null) {
                playletPageAppWidgetGuideHolder.LJ(PlayletAppWidgetGuideSource.LEAVE_PLAYLET_PAGE, new ALambdaS864S0100000_33(this, 978));
                return;
            } else {
                d5();
                return;
            }
        }
        d5();
    }

    @Subscribe
    public final void onPlayletCenterDiscoverFinishEvent(C1360705Ec event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Serializable serializableExtra;
        PlayletVideoParam playletVideoParam;
        PlayletCustomPushUtil.LIZ.getClass();
        if (PlayletCustomPushUtil.LIZ(intent)) {
            String seriesId = null;
            if (intent != null) {
                serializableExtra = intent.getSerializableExtra("playlet_video_list_params");
            } else {
                serializableExtra = null;
            }
            if ((serializableExtra instanceof PlayletVideoParam) && (playletVideoParam = (PlayletVideoParam) serializableExtra) != null) {
                String seriesId2 = playletVideoParam.getSeriesId();
                PlayletVideoParam playletVideoParam2 = this.L1;
                if (playletVideoParam2 != null) {
                    seriesId = playletVideoParam2.getSeriesId();
                }
                if (!Intrinsics.areEqual(seriesId2, seriesId)) {
                    Intent intent2 = new Intent(this, (Class<?>) PlayletVideoPlayActivity.class);
                    intent2.putExtras(intent);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent2);
                    return;
                }
            }
            AbstractC21647719h2 abstractC21647719h2 = this.r;
            if (abstractC21647719h2 != null && !abstractC21647719h2.isCurrentPager("page_feed")) {
                abstractC21647719h2.Il1("page_feed", C1BQP.LIZ());
            }
            PlayletCustomPushUtil.LIZLLL(intent);
            return;
        }
        super.onNewIntent(intent);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final DetailFragment h4(final FeedParam param) {
        PlayletVideoParam playletVideoParam;
        String strLJIIJ;
        PlayletVideoParam playletVideoParam2;
        String str;
        C08E7 c08e7;
        Intrinsics.checkNotNullParameter(param, "param");
        this.H1 = param;
        C2002107m4.Yk1(this, this, new InterfaceC2137908Ja() { // from class: X.0jot
            @Override // X.InterfaceC2137908Ja
            public final void Uj(final Aweme aweme) {
                EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
                if (entertainmentProductStruct != null && Long.valueOf(entertainmentProductStruct.productId) != null) {
                    final PlayletVideoPlayActivity playletVideoPlayActivity = this.a;
                    final FeedParam feedParam = param;
                    TimonTransmit.android_app_Activity_runOnUiThread(playletVideoPlayActivity, new Runnable() { // from class: X.0jor
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            String chatType;
                            PlayletVideoPlayActivity playletVideoPlayActivity2 = playletVideoPlayActivity;
                            String aid = feedParam.getAid();
                            Intrinsics.checkNotNullExpressionValue(aid, "getAid(...)");
                            Aweme aweme2 = aweme;
                            Intrinsics.checkNotNull(aweme2);
                            playletVideoPlayActivity2.getClass();
                            ALog.e("playlet_video", "Popup_ initPopupInfo start");
                            if (!TextUtils.isEmpty(aid) && !Intrinsics.areEqual(aid, aweme2.getAid())) {
                                ALog.e("playlet_video", "Popup_ aweme is not correct");
                                return;
                            }
                            if (Intrinsics.areEqual(aweme2.getAid(), playletVideoPlayActivity2.T1)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Popup_ AwemeChangeCallBack return because:popInfoInited ");
                                sb.append(playletVideoPlayActivity2.T1);
                                ALog.e("playlet_video", StringBuilderCache.release(sb));
                                return;
                            }
                            playletVideoPlayActivity2.T1 = String.valueOf(aweme2.getAid());
                            InterfaceC1297420jl3 interfaceC1297420jl3 = playletVideoPlayActivity2.P1;
                            if (interfaceC1297420jl3 != null) {
                                interfaceC1297420jl3.LIZ();
                            }
                            playletVideoPlayActivity2.P1 = C1693260u3V.LIZIZ.LJIILL(aweme2, playletVideoPlayActivity2.H1, playletVideoPlayActivity2);
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            String str2 = "";
                            objectRef.element = "";
                            try {
                                PlayletVideoParam playletVideoParam3 = playletVideoPlayActivity2.L1;
                                T t2 = str2;
                                if (playletVideoParam3 != null) {
                                    String shareTicketParams = playletVideoParam3.getShareTicketParams();
                                    t2 = str2;
                                    if (shareTicketParams != null) {
                                        String string = JSONObjectProtectorUtils.getString(new JSONObject(shareTicketParams), "ticket_url");
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        PlayletVideoParam playletVideoParam4 = playletVideoPlayActivity2.L1;
                                        if (playletVideoParam4 != null) {
                                            chatType = playletVideoParam4.getChatType();
                                        } else {
                                            chatType = null;
                                        }
                                        String strLIZ = IMExtKt.LIZ(string, "chat_type", chatType);
                                        t2 = str2;
                                        if (strLIZ != null) {
                                            t2 = strLIZ;
                                        }
                                    }
                                }
                                objectRef.element = t2;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.vid20.pla67", "inpopi", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Popup_ initPopupInfo exception ");
                                sb2.append(e);
                                ALog.e("playlet_video", StringBuilderCache.release(sb2));
                            }
                            if (!TextUtils.isEmpty((CharSequence) objectRef.element) && !playletVideoPlayActivity2.V1) {
                                ALog.e("playlet_video", "Popup_ initPopupInfo ready show shareTicket:" + ((String) objectRef.element));
                                InterfaceC1297420jl3 interfaceC1297420jl32 = playletVideoPlayActivity2.P1;
                                if (interfaceC1297420jl32 != null) {
                                    interfaceC1297420jl32.LIZLLL((String) objectRef.element, new C1299790jos(objectRef, playletVideoPlayActivity2));
                                }
                                playletVideoPlayActivity2.V1 = true;
                                return;
                            }
                            ALog.e("playlet_video", "Popup_ initPopupInfo ready to fetchPopupInfo");
                            InterfaceC1297420jl3 interfaceC1297420jl33 = playletVideoPlayActivity2.P1;
                            if (interfaceC1297420jl33 == null) {
                                return;
                            }
                            interfaceC1297420jl33.LIZIZ(ApplyCouponScene.SeriesAwemeEnter, Boolean.TRUE, ApplyCouponScene.SeriesAwemeLeave);
                        }
                    });
                }
            }
        });
        Serializable serializableExtra = getIntent().getSerializableExtra("playlet_video_list_params");
        if (serializableExtra instanceof PlayletVideoParam) {
            playletVideoParam = (PlayletVideoParam) serializableExtra;
        } else {
            playletVideoParam = null;
        }
        if (playletVideoParam == null) {
            String stringExtra = getIntent().getStringExtra("first_page");
            String stringExtra2 = getIntent().getStringExtra("from");
            String stringExtra3 = getIntent().getStringExtra("playlet_id");
            playletVideoParam = new PlayletVideoParam();
            SeriesStructV2 seriesStructV2 = new SeriesStructV2();
            seriesStructV2.seriesId = stringExtra3;
            playletVideoParam.setPlayletInfo(seriesStructV2);
            if (TextUtils.isEmpty(param.getFirstPage()) || TextUtils.isEmpty(playletVideoParam.getFirstPage())) {
                playletVideoParam.setFirstPage(stringExtra);
                param.setFirstPage(stringExtra);
            }
            playletVideoParam.setEventType(stringExtra2);
            playletVideoParam.setPreviousPage(stringExtra2);
            playletVideoParam.setStartTimeStamp(System.currentTimeMillis());
            if (playletVideoParam.getEnterData() == null) {
                playletVideoParam.setEnterData(new EnterData(stringExtra2, null, null, null, null, null, null, null, null, null));
            }
            String innerEnterMethod = playletVideoParam.getEnterData().getInnerEnterMethod();
            if (innerEnterMethod == null || innerEnterMethod.length() == 0) {
                C1129600fON.LIZ(playletVideoParam.getPreviousPage());
                playletVideoParam.getEnterData().setInnerEnterMethod("click");
            }
        }
        playletVideoParam.setOriginPlayletId(playletVideoParam.getSeriesId());
        if (ColdStartManager.LJFF(playletVideoParam.getPreviousPage()) && PlayletColdStartExp.LIZJ() && PlayletColdStartExp.LIZ() && PlayletColdStartExp.LIZIZ() && (((str = ColdStartManager.LJIIIIZZ) != null || ((c08e7 = ColdStartManager.LJ) != null && (str = c08e7.LIZIZ) != null)) && str.length() != 0)) {
            playletVideoParam.getSeriesInfo().seriesId = str;
        }
        C1695900u7l c1695900u7l = (C1695900u7l) this.b2.getValue();
        if (c1695900u7l != null) {
            c1695900u7l.a = playletVideoParam;
        }
        this.L1 = playletVideoParam;
        String bizParam = playletVideoParam.getBizParam();
        if ((bizParam == null || bizParam.length() == 0) && (strLJIIJ = C1697090u9g.LJIIJ("playlet", "biz_param")) != null && strLJIIJ.length() > 0 && (playletVideoParam2 = this.L1) != null) {
            playletVideoParam2.setBizParam(strLJIIJ);
        }
        Bundle bundle = new Bundle();
        String previousPage = playletVideoParam.getPreviousPage();
        if (!TextUtils.isEmpty(previousPage) && (previousPage.equals("playlet_center_page_cinema") || previousPage.equals("playlet_center_page_stream") || previousPage.equals("homepage_playlet_stream") || previousPage.equals("playlet_category_page") || previousPage.equals("homepage_playlet_cinema"))) {
            param.setEnterMethodValue(playletVideoParam.getEnterMethod());
            param.setPreviousPage(playletVideoParam.getPreviousPage());
        }
        param.customCurrentParams = playletVideoParam.getCustomCurrentParams();
        param.customAllParams = playletVideoParam.customAllParams;
        param.enterFromMerge = playletVideoParam.getEnterFromMerge();
        param.playletId = playletVideoParam.getPlayletId();
        param.fromAuthorId = playletVideoParam.getFromAuthorId();
        param.fromContentId = playletVideoParam.getFromContentId();
        param.fromContentType = playletVideoParam.getFromContentType();
        param.liveEnterMethod = playletVideoParam.getEnterMethodValue();
        param.setFirstPage(playletVideoParam.getFirstPage());
        bundle.putSerializable("feed_param", param);
        bundle.putSerializable("playlet_video_list_params", playletVideoParam);
        DetailFragment detailFragment = new DetailFragment() { // from class: X.0u9D
            public static final /* synthetic */ int H = 0;

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/playlet/videodetail/PlayletVideoPlayFragment";
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "PlayletVideoPlayFragment";
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment
            public final boolean wV() {
                return false;
            }

            @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onPause() {
                String str2;
                SeriesStructV2 seriesStructV22;
                super.onPause();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPause name:");
                Aweme aweme = this.n;
                if (aweme != null && (seriesStructV22 = aweme.seriesInfo) != null) {
                    str2 = seriesStructV22.seriesName;
                } else {
                    str2 = null;
                }
                sb.append(str2);
                StringBuilderCache.release(sb);
                PlayletProgressHistoryManager.LIZ.LJ(getContext(), this.n, "unSelectPage");
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C858730Xfg BV() {
                /*
                    r12 = this;
                    androidx.fragment.app.FragmentActivity r0 = r12.getActivity()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    X.1BRt r0 = X.C2209211BRs.LIZ(r0)
                    X.1BSj r0 = r0.g
                    X.0Xfg r6 = new X.0Xfg
                    r6.<init>()
                    java.lang.String r2 = "page_root"
                    java.lang.String r3 = "page_feed"
                    r9 = 0
                    r1 = 0
                    r4 = 1
                    r5 = 1
                    r0.LIZIZ(r1, r2, r3, r4, r5)
                    java.lang.String r2 = "page_root"
                    java.lang.String r3 = "page_profile"
                    r1 = 1
                    r4 = 1
                    r5 = 0
                    r0.LIZIZ(r1, r2, r3, r4, r5)
                    java.lang.Class<com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment> r7 = com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment.class
                    java.lang.String r8 = "page_feed"
                    r10 = 1065353216(0x3f800000, float:1.0)
                    android.os.Bundle r11 = r12.getArguments()
                    r6.LIZIZ(r7, r8, r9, r10, r11)
                    android.os.Bundle r1 = r12.getArguments()
                    r4 = 0
                    if (r1 == 0) goto Lb1
                    java.lang.String r0 = "playlet_video_list_params"
                    java.io.Serializable r3 = r1.getSerializable(r0)
                L41:
                    boolean r0 = r3 instanceof com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam
                    if (r0 == 0) goto Lae
                    com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam r3 = (com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam) r3
                    if (r3 == 0) goto Laf
                    java.lang.String r0 = r3.getPreloadTicket()
                L4d:
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L9d
                    java.util.List<X.0ied> r0 = X.C1254970iea.LIZ
                    if (r3 == 0) goto L5d
                    java.lang.String r0 = r3.getPreloadTicket()
                    if (r0 != 0) goto L5f
                L5d:
                    java.lang.String r0 = ""
                L5f:
                    X.1Dwj r1 = X.C1254970iea.LIZIZ(r0)
                    boolean r0 = r1 instanceof X.C1696920u9P
                    if (r0 == 0) goto L9d
                    X.0u9P r1 = (X.C1696920u9P) r1
                    if (r1 == 0) goto L9d
                    java.util.concurrent.atomic.AtomicBoolean r0 = r1.LJFF
                    boolean r2 = r0.get()
                    if (r3 == 0) goto Lac
                    java.lang.String r1 = r3.getSeriesId()
                L77:
                    java.lang.String r0 = "series_play_page"
                    X.0u8I r3 = X.C1298800jnH.LIZIZ(r1, r0)
                    if (r2 == 0) goto La9
                    com.ss.android.ugc.aweme.playlet.performance.RouterPreloadType r0 = com.ss.android.ugc.aweme.playlet.performance.RouterPreloadType.REQUEST_DONE_WHEN_OPERATE
                L81:
                    int r2 = r0.getValue()
                    r3.getClass()
                    X.0u8I r0 = X.C1298800jnH.LIZIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    if (r0 != 0) goto L9d
                    boolean r0 = r3.LJIILL()
                    if (r0 == 0) goto L9d
                    int r1 = r3.LJIIIZ
                    r0 = -1
                    if (r1 != r0) goto L9d
                    r3.LJIIIZ = r2
                L9d:
                    X.11Fk r0 = X.C19512111Fk.LIZIZ
                    java.lang.Class r1 = r0.getProfilePageClass()
                    java.lang.String r0 = "page_profile"
                    r6.LIZ(r4, r0, r1)
                    return r6
                La9:
                    com.ss.android.ugc.aweme.playlet.performance.RouterPreloadType r0 = com.ss.android.ugc.aweme.playlet.performance.RouterPreloadType.REQUEST_WAITING_WHEN_OPERATE
                    goto L81
                Lac:
                    r1 = r4
                    goto L77
                Lae:
                    r3 = r4
                Laf:
                    r0 = r4
                    goto L4d
                Lb1:
                    r3 = r4
                    goto L41
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1696800u9D.BV():X.0Xfg");
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                View viewLIZ = C1695920u7n.LIZ(getActivity(), R.layout.__res_0x7f0d0b26, "R.layout.detail_feed_fragment_detail");
                if (viewLIZ == null) {
                    return super.onCreateView(inflater, viewGroup, bundle2);
                }
                return viewLIZ;
            }
        };
        detailFragment.setArguments(bundle);
        return detailFragment;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String previousPage;
        String seriesId;
        String previousPage2;
        String preloadTicket;
        String preloadTicket2;
        C1696920u9P c1696920u9P;
        RouterPreloadType routerPreloadType;
        PlayletVideoParam playletVideoParam;
        String gdLabel;
        IPlayletVideoPendantService iPlayletVideoPendantServiceLIZ;
        String name = PlayletVideoPlayActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        EventBusWrapper.register(this);
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        ApmLifeState apmLifeState = ApmLifeState.ON_CREATE;
        EntertainmentApm.LIZ(apmLifeState);
        getIntent().putExtra(DetailFeedUIExtension.class.getCanonicalName(), PlayletDetailFeedUIExtension.class);
        super.onCreate(bundle);
        PlayletVideoParam playletVideoParam2 = this.L1;
        String seriesId2 = null;
        if (playletVideoParam2 != null) {
            previousPage = playletVideoParam2.getPreviousPage();
        } else {
            previousPage = null;
        }
        if (!Intrinsics.areEqual(previousPage, "toufanglahuo") || (!ColdStartManager.LJIIJ && !ColdStartManager.LJIIIZ)) {
            ColdStartManager.LIZLLL.observe(this, new C03GV(new ALambdaS917S0100000_33(this, 598)));
        }
        PlayletVideoParam playletVideoParam3 = this.L1;
        if (playletVideoParam3 != null) {
            seriesId = playletVideoParam3.getSeriesId();
        } else {
            seriesId = null;
        }
        C1298800jnH.LIZIZ(seriesId, "series_play_page").LIZIZ();
        PlayletVideoParam playletVideoParam4 = this.L1;
        if (playletVideoParam4 != null) {
            previousPage2 = playletVideoParam4.getPreviousPage();
        } else {
            previousPage2 = null;
        }
        if (Intrinsics.areEqual(previousPage2, "gold_page")) {
            PlayletVideoParam playletVideoParam5 = this.L1;
            if (playletVideoParam5 != null) {
                playletVideoParam5.getInspireTypeByGoldTask();
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletVideoPendantService.class, false);
            if (serviceFromMap != null) {
                iPlayletVideoPendantServiceLIZ = (IPlayletVideoPendantService) serviceFromMap;
            } else {
                iPlayletVideoPendantServiceLIZ = PlayletVideoPendantServiceDefaultImpl.LIZ();
            }
            iPlayletVideoPendantServiceLIZ.registerPlayletVideoPendant(this);
        }
        PlayletVideoParam playletVideoParam6 = this.L1;
        if (playletVideoParam6 != null && playletVideoParam6.getGdLabel() != null && (playletVideoParam = this.L1) != null && (gdLabel = playletVideoParam.getGdLabel()) != null && StringsKt__StringsKt.contains$default((CharSequence) gdLabel, (CharSequence) "fdslh", false, 2, (Object) null)) {
            C1109720esJ.LIZ();
        }
        EntertainmentApm.LIZIZ(apmLifeState);
        PlayletCustomPushUtil playletCustomPushUtil = PlayletCustomPushUtil.LIZ;
        Intent intent = getIntent();
        playletCustomPushUtil.getClass();
        if (PlayletCustomPushUtil.LIZ(intent)) {
            PlayletCustomPushUtil.LIZLLL(getIntent());
            PlayletCustomPushUtil.LJFF(getIntent());
        }
        PlayletVideoParam playletVideoParam7 = this.L1;
        if (playletVideoParam7 != null) {
            preloadTicket = playletVideoParam7.getPreloadTicket();
        } else {
            preloadTicket = null;
        }
        if (!TextUtils.isEmpty(preloadTicket)) {
            List<InterfaceC1255000ied> list = C1254970iea.LIZ;
            PlayletVideoParam playletVideoParam8 = this.L1;
            if (playletVideoParam8 == null || (preloadTicket2 = playletVideoParam8.getPreloadTicket()) == null) {
                preloadTicket2 = "";
            }
            AbstractC2276421Dwj abstractC2276421DwjLIZIZ = C1254970iea.LIZIZ(preloadTicket2);
            if ((abstractC2276421DwjLIZIZ instanceof C1696920u9P) && (c1696920u9P = (C1696920u9P) abstractC2276421DwjLIZIZ) != null) {
                boolean z = c1696920u9P.LJFF.get();
                PlayletVideoParam playletVideoParam9 = this.L1;
                if (playletVideoParam9 != null) {
                    seriesId2 = playletVideoParam9.getSeriesId();
                }
                C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(seriesId2, "series_play_page");
                if (z) {
                    routerPreloadType = RouterPreloadType.REQUEST_DONE_WHEN_OPERATE;
                } else {
                    routerPreloadType = RouterPreloadType.REQUEST_WAITING_WHEN_OPERATE;
                }
                int value = routerPreloadType.getValue();
                c1696230u8ILIZIZ.getClass();
                if (!Intrinsics.areEqual(c1696230u8ILIZIZ, C1298800jnH.LIZIZ) && c1696230u8ILIZIZ.LJIILL() && c1696230u8ILIZIZ.LJIIIIZZ == -1) {
                    c1696230u8ILIZIZ.LJIIIIZZ = value;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PlayletVideoPlayActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
