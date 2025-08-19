package com.ss.android.ugc.aweme.commerce_challenge_impl.service;

import X.C1035780cx3;
import X.C1257830ijC;
import X.C1297270jko;
import X.C1328840kZj;
import X.C1328880kZn;
import X.C1328930kZs;
import X.C1328980kZx;
import X.C1IUN;
import X.C678340QcP;
import X.C941670aVG;
import X.C944330aZY;
import X.InterfaceC1337410knY;
import X.RunnableC941680aVH;
import Y.ACListenerS1S3200000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.CommerceChallengeApi;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetActivity;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.DuetModel;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.discover.model.TaskButtonStruct;
import com.ss.android.ugc.aweme.discover.model.TaskDetailLiteStruct;
import com.ss.android.ugc.aweme.discover.model.TaskInfoCardStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class CommerceChallengeServiceImpl implements ICommerceChallengeService {
    public static volatile CommerceChallengeServiceImpl LIZ;

    public static CommerceChallengeServiceImpl LJJI() {
        if (LIZ == null) {
            synchronized (CommerceChallengeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommerceChallengeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJ() {
        new C1328840kZj();
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJIILJJIL() {
        new C1328840kZj();
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJIJJLI() {
        new C1328840kZj();
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final C1328840kZj createCommerceHeaderDelegate() {
        return new C1328840kZj();
    }

    public static ICommerceChallengeService LJJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceChallengeService.class, false);
        if (serviceFromMap != null) {
            return (ICommerceChallengeService) serviceFromMap;
        }
        return LJJI();
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJIL(String str) {
        C1328980kZx.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) ChallengeTaskDuetActivity.class));
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final C941670aVG LJIIIZ(Challenge challenge) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        C941670aVG c941670aVG = new C941670aVG();
        c941670aVG.d = challenge;
        return c941670aVG;
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final boolean LJIILIIL(Challenge challenge) {
        if (challenge != null && C1328980kZx.LIZ(challenge)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJI(Fragment fragment) {
        C941670aVG c941670aVG;
        if ((fragment instanceof C941670aVG) && (c941670aVG = (C941670aVG) fragment) != null) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "CommerceChallengeECLiveCardsFragment_noticeFirstSelected");
            transmitHandler.postDelayed(new RunnableC941680aVH(c941670aVG), 300L);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1328930kZs c1328930kZsLIZ = C1328880kZn.LIZ(activity);
        if (c1328930kZsLIZ != null && !c1328930kZsLIZ.LIZIZ()) {
            c1328930kZsLIZ.show();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJIJI(TextExtraStruct textExtraStruct) {
        if (textExtraStruct != null && textExtraStruct.isCommerce()) {
            C1328980kZx.LIZIZ(textExtraStruct.getCid());
            C1328980kZx.LIZIZ(textExtraStruct.getHashTagName());
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            AdLogService.LJI().LIZ("topic_ads", "receive", String.valueOf(awemeRawAdLIZIZ.getCreativeId()), awemeRawAdLIZIZ.getLogExtra(), null, null).LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final boolean LJIIJ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        ReentrantReadWriteLock.ReadLock lock = C1328980kZx.LIZ.readLock();
        lock.lock();
        try {
            return C1328980kZx.LIZIZ.contains(str);
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final String LJIIJJI(String id) {
        C944330aZY c944330aZY;
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            ListenableFuture listenableFutureLIZ = CommerceChallengeApi.LIZ(id);
            if (listenableFutureLIZ != null && (c944330aZY = (C944330aZY) listenableFutureLIZ.get()) != null) {
                return c944330aZY.LIZ();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.se.com308", "qhastagnabid", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJIJJ(Challenge challenge) {
        int readHoldCount;
        int i = 0;
        if (challenge != null && C1328980kZx.LIZ(challenge)) {
            ReentrantReadWriteLock reentrantReadWriteLock = C1328980kZx.LIZ;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                C1328980kZx.LIZJ(challenge.getCid());
                C1328980kZx.LIZJ(challenge.getChallengeName());
            } finally {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final C678340QcP LJIIIIZZ(ViewStub view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new C678340QcP(view, i);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0cx3] */
    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final C1035780cx3 LJIILLIIL(final ViewStub view, final int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new InterfaceC1337410knY(view, i) { // from class: X.0cx3
            public final ViewStub LIZ;
            public final int LIZIZ;
            public View LIZJ;
            public View LIZLLL;

            @Override // X.InterfaceC1337410knY
            public final void LIZ() {
                View view2 = this.LIZJ;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }

            @Override // X.InterfaceC1337410knY
            public final void setVisibility(boolean z) {
                if (z) {
                    View view2 = this.LIZLLL;
                    if (view2 != null) {
                        view2.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view3 = this.LIZLLL;
                if (view3 == null) {
                    return;
                }
                view3.setVisibility(8);
            }

            {
                Intrinsics.checkNotNullParameter(view, "viewStub");
                this.LIZ = view;
                this.LIZIZ = i;
            }

            @Override // X.InterfaceC1337410knY
            public final void LIZIZ(TaskDetailLiteStruct taskDetailLiteStruct, View.OnClickListener onCardClickListener) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                int i2;
                Intrinsics.checkNotNullParameter(onCardClickListener, "onCardClickListener");
                if (this.LIZLLL == null) {
                    if (this.LIZ.getParent() != null) {
                        this.LIZ.setInflatedId(R.id.efj);
                        ViewStub viewStub = this.LIZ;
                        int i3 = this.LIZIZ;
                        if (i3 != 1) {
                            if (i3 != 4) {
                                i2 = R.layout.__res_0x7f0d0717;
                            } else {
                                i2 = R.layout.__res_0x7f0d0719;
                            }
                        } else {
                            i2 = R.layout.__res_0x7f0d0718;
                        }
                        viewStub.setLayoutResource(i2);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.LIZ.inflate();
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.efj);
                    }
                    this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }
                View view2 = this.LIZLLL;
                if (view2 != null) {
                    if (taskDetailLiteStruct == null) {
                        view2.setVisibility(8);
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, (int) C085A.LIZIZ(8));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                    TaskInfoCardStruct taskInfoCardStruct = taskDetailLiteStruct.getTaskInfoCardStruct();
                    if (taskInfoCardStruct == null) {
                        view2.setVisibility(8);
                    } else {
                        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.mpj);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1vu_res_0x7f0ab531);
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1vt_res_0x7f0ab530);
                        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1vr_res_0x7f0ab52e);
                        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1vs_res_0x7f0ab52f);
                        FrescoHelper.bindImage(remoteImageView, taskInfoCardStruct.getIconUrl());
                        if (textView != null) {
                            textView.setText(taskInfoCardStruct.getTitle());
                        }
                        if (textView2 != null) {
                            textView2.setText(taskInfoCardStruct.getSubTitle());
                        }
                        if (TextUtils.isEmpty(taskInfoCardStruct.getRewardTips())) {
                            if (textView3 != null) {
                                textView3.setVisibility(8);
                            }
                            if (textView4 != null) {
                                textView4.setVisibility(8);
                            }
                        } else {
                            if (textView3 != null) {
                                textView3.setText(taskInfoCardStruct.getRewardTips());
                            }
                            if (textView4 != null) {
                                textView4.setText(taskInfoCardStruct.getHighestProfit());
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, onCardClickListener);
                    }
                    this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c_3_res_0x7f0a19b1);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LIZIZ(Uri uri, String str) {
        int readHoldCount;
        if (uri != null) {
            int i = 0;
            if (str != null && str.length() != 0) {
                String queryParameter = uri.getQueryParameter("is_commerce");
                if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) || StringsKt__StringsJVMKt.equals("true", queryParameter, true)) {
                    ReentrantReadWriteLock reentrantReadWriteLock = C1328980kZx.LIZ;
                    ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                    if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                        readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                        for (int i2 = 0; i2 < readHoldCount; i2++) {
                            lock.unlock();
                        }
                    } else {
                        readHoldCount = 0;
                    }
                    ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                    writeLock.lock();
                    try {
                        C1328980kZx.LIZJ(str);
                    } finally {
                        while (i < readHoldCount) {
                            lock.lock();
                            i++;
                        }
                        writeLock.unlock();
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJIJ(Activity activity, TaskDetailLiteStruct taskInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        C1328930kZs c1328930kZsLIZ = C1328880kZn.LIZ(activity);
        if (c1328930kZsLIZ != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1328930kZsLIZ, R.id.i2l);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            TaskButtonStruct taskButtonStruct = taskInfo.getTaskButtonStruct();
            if (taskButtonStruct != null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._2q2_res_0x7f0ababa);
                if (taskButtonStruct.getVisible()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    textView.setText(taskButtonStruct.getText());
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(taskButtonStruct.getEnable());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS1S3200000_28(activity, taskInfo, 1));
                    return;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LIZLLL(String url, String schemaType, String objectId) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(schemaType, "schemaType");
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        if (TextUtils.equals(schemaType, "23")) {
            C1328980kZx.LIZIZ(objectId);
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!LJIIJ(objectId) && C1IUN.LIZJ.LJLLILLLL()) {
            str = "aweme://topic/detail";
        } else {
            str = "aweme://challenge/detail/";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, str);
        smartRouteBuildRoute.withParam("id", objectId);
        smartRouteBuildRoute.withParam("extra_challenge_from", "scan");
        smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
        smartRouteBuildRoute.withParam("extra_challenge_is_hashtag", false);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJIILL(Activity activity, Challenge challenge, String str, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1328880kZn.LIZIZ(activity, challenge, str, list, null, 112);
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final C1328930kZs LJIIZILJ(FragmentActivity activity, ViewStub view, TaskDetailLiteStruct taskInfo, Challenge challenge, String str, List list) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        try {
            C1328930kZs c1328930kZs = new C1328930kZs(activity);
            c1328930kZs.setId(R.id.efg);
            SceneContextHookUtil.setViewInvokePoint(c1328930kZs, "com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.ChallengeDescPopUpView$Companion.init()");
            c1328930kZs.r = challenge;
            c1328930kZs.s = str;
            c1328930kZs.f3197t = list;
            c1328930kZs.v = null;
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1328930kZs, R.id.i2l);
            frameLayout.setVisibility(8);
            TaskButtonStruct taskButtonStruct = taskInfo.getTaskButtonStruct();
            if (taskButtonStruct != null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._2q2_res_0x7f0ababa);
                if (taskButtonStruct.getVisible()) {
                    frameLayout.setVisibility(0);
                    textView.setText(taskButtonStruct.getText());
                    frameLayout.setClickable(taskButtonStruct.getEnable());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS1S3200000_28(activity, taskInfo, 0));
                } else {
                    frameLayout.setVisibility(8);
                }
            }
            C1257830ijC.LIZ.LIZ().LIZJ(list);
            View viewInflate = view.inflate();
            if ((viewInflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewInflate) != null) {
                viewGroup.addView(c1328930kZs);
            }
            return c1328930kZs;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ela.cha85", "c", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJII(Boolean bool, List<? extends Aweme> list, String str, String str2, String str3, String str4, String str5, Challenge challenge, NationalTask nationalTask) {
        LJFF(bool, list, str, str2, str3, str4, str5, challenge, nationalTask, null);
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService
    public final void LJFF(Boolean bool, List<? extends Aweme> list, String str, String str2, String str3, String str4, String str5, Challenge challenge, NationalTask nationalTask, JSONObject jSONObject) {
        DuetModel duetModel = new DuetModel();
        duetModel.setCanShoot(bool);
        duetModel.setDuetAwemes(list);
        duetModel.setEnterFrom(str2);
        duetModel.setShootWay(str);
        duetModel.setCid(str3);
        duetModel.setTaskId(str4);
        duetModel.setStickerId(str5);
        C1297270jko.LIZ().LIZIZ = challenge;
        C1297270jko.LIZ().LIZJ = nationalTask;
        C1297270jko.LIZ().LIZ = duetModel;
        C1297270jko.LIZ().LIZLLL = jSONObject;
    }
}
