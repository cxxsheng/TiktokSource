package com.ss.android.ugc.aweme.port.internal;

import X.C03I7;
import X.C0TDB;
import X.C0TLL;
import X.C16EX;
import X.C202392141b;
import X.C20848616bR;
import X.C502000Jff;
import X.C745370T5o;
import X.InterfaceC20520815Bj;
import android.app.Activity;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.photo.publish.Publish;
import com.ss.android.ugc.aweme.port.internal.MainActivityCallback;
import com.ss.android.ugc.aweme.service.PublishLandingHomeService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ILegacyService;
import com.ss.android.ugc.aweme.services.external.model.IAvVideoPublishEditModelService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.external.publish.ToolsPublishServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class MainActivityCallback implements PublishCallback, ByteXGenericLifecycleObserver {
    public boolean containerProcessToast;
    public boolean isBindSuccess;
    public FragmentActivity mActivity;
    public final IExternalService mIExternalService;
    public C502000Jff mLocalCoverMgr;
    public boolean noPublishContainer;
    public List<String> publishId;
    public IAVPublishService publishService;
    public boolean showToast;
    public final String tag;
    public List<String> taskKeyList;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "MainAcitivtyCallback";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0846  */
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFinish(com.ss.android.ugc.aweme.shortvideo.publish.EndResult r25, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r26) {
        /*
            Method dump skipped, instructions count: 2199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.port.internal.MainActivityCallback.onFinish(com.ss.android.ugc.aweme.shortvideo.publish.EndResult, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel):void");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.mIExternalService.legacyService().publishLogI("MainActivityCallback onDestroy");
        Class<? extends FragmentActivity> livePlayActivityClass = LiveOuterService.LLLLLLIL().getLivePlayActivityClass();
        if (!LIZJ(this.mActivity) && !this.mActivity.getClass().equals(livePlayActivityClass)) {
            Iterator<String> it = this.publishId.iterator();
            while (it.hasNext()) {
                this.publishService.removePublishCallback(this, it.next());
            }
        }
    }

    public static boolean isProgressHostActivity(Activity activity) {
        if (!(activity instanceof MainActivity) && !(activity instanceof InterfaceC20520815Bj)) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(String str) {
        ILegacyService iLegacyServiceLegacyService = IExternalService.Companion.getOrDefault().legacyService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainActivityCallback ");
        sb.append(str);
        iLegacyServiceLegacyService.publishLogI(StringBuilderCache.release(sb));
    }

    public static boolean LIZJ(Activity activity) {
        IExternalService.Companion companion = IExternalService.Companion;
        Class<? extends Activity> videoPublishActivityClass = companion.getOrDefault().classnameService().getVideoPublishActivityClass();
        Class<? extends Activity> imagePublishActivityClass = companion.getOrDefault().classnameService().getImagePublishActivityClass();
        Class<? extends Activity> videoEditActivityClass = companion.getOrDefault().classnameService().getVideoEditActivityClass();
        Class<? extends Activity> imageEditActivityClass = companion.getOrDefault().classnameService().getImageEditActivityClass();
        if (!activity.getClass().equals(videoPublishActivityClass) && !activity.getClass().equals(imagePublishActivityClass) && !activity.getClass().equals(videoEditActivityClass) && !activity.getClass().equals(imageEditActivityClass)) {
            return false;
        }
        return true;
    }

    public MainActivityCallback(FragmentActivity fragmentActivity, List<String> list) {
        this(fragmentActivity, list, false);
    }

    public static /* synthetic */ void LIZ(MainActivityCallback mainActivityCallback, PublishModel publishModel) {
        mainActivityCallback.getClass();
        if (C0TDB.LJFF(publishModel.getEditModel(), new C745370T5o(publishModel.getCreationId()))) {
            DmtToast.makeNeutralToast(mainActivityCallback.mActivity, R.string.__res_0x7f114f80, 0).show();
        } else {
            DmtToast.makeNeutralToast(mainActivityCallback.mActivity, R.string.__res_0x7f114f7f, 0).show();
        }
    }

    public final void LJFF(C16EX c16ex, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postEvent isSticky: ");
        sb.append(z);
        sb.append(", response = ");
        sb.append(c16ex.LJI);
        LIZLLL(StringBuilderCache.release(sb));
        if (z) {
            EventBusWrapper.postSticky(c16ex);
        } else {
            EventBusWrapper.post(c16ex);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        if (publishModel.getDraft() != null && publishModel.getDraft().LJIL() != null && publishModel.getDraft().LJIL().getPublishInCommentPanel() && !publishModel.getEditModel().fromDraft()) {
            ToolsPublishServiceImpl.LIZIZ().hidePublishView(this.mActivity);
        }
        PublishLandingHomeService impl = PublishLandingHomeService.CC.getImpl();
        publishModel.getPublishType();
        publishModel.getEditModel().getPrivateType();
        impl.LIZLLL();
    }

    public MainActivityCallback(final FragmentActivity fragmentActivity, List<String> list, boolean z) {
        this.tag = "MainActivityCallback";
        this.mLocalCoverMgr = new C502000Jff();
        this.publishId = new ArrayList();
        this.taskKeyList = Arrays.asList("publish_red_pack", "weekend_publish_red_pack", "jianying_excitation", "vocation_publish_diary_activity_2022", "creation_new_challenge_task", "publish_guide_feed_card");
        IExternalService orDefault = IExternalService.Companion.getOrDefault();
        this.mIExternalService = orDefault;
        orDefault.legacyService().publishLogI("MainActivityCallback init");
        this.publishService = orDefault.publishService();
        for (final String str : list) {
            final PublishModel publishModel = this.publishService.getPublishModel(str);
            this.publishId = list;
            if (publishModel == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(fragmentActivity, R.string.__res_0x7f112cba, 0));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MainActivityCallback getPublishModelFailed publishId:");
                sb.append(list);
                String strRelease = StringBuilderCache.release(sb);
                ToolsLogUtil.LIZIZ(strRelease);
                ExceptionMonitor.ensureNotReachHere(strRelease);
                return;
            }
            if (Publish.LIZJ(publishModel.getPublishType())) {
                ToolsLogUtil.LIZ("MainActivityCallback is story return");
                return;
            }
            final IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault().modelService().videoPublishEditModelService();
            final boolean zIsQuickShareToStory = iAvVideoPublishEditModelServiceVideoPublishEditModelService.isQuickShareToStory(publishModel.getEditModel());
            final boolean zNeedBlockPublishToast = iAvVideoPublishEditModelServiceVideoPublishEditModelService.needBlockPublishToast(publishModel.getEditModel());
            this.isBindSuccess = true;
            this.mActivity = fragmentActivity;
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.16bQ
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivityCallback.LIZIZ(this.a, fragmentActivity, str, zIsQuickShareToStory, zNeedBlockPublishToast, publishModel, iAvVideoPublishEditModelServiceVideoPublishEditModelService);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.shortvideo.VideoPublishException r12, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.port.internal.MainActivityCallback.LJ(com.ss.android.ugc.aweme.shortvideo.VideoPublishException, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnstageUpdate stage ");
        sb.append(str);
        sb.append("\nstate: ");
        sb.append(state);
        C03I7.LIZ(StringBuilderCache.release(sb));
        if ((state instanceof C0TLL) && publishModel.getDraft() != null && publishModel.getDraft().LJIL() != null && publishModel.getDraft().LJIL().getPublishInCommentPanel() && !publishModel.getEditModel().fromDraft()) {
            ToolsPublishServiceImpl.LIZIZ().hidePublishView(this.mActivity);
        }
        if (str == "publish_cancel_finish") {
            PublishLandingHomeService impl = PublishLandingHomeService.CC.getImpl();
            publishModel.getCreationId();
            publishModel.getShootWay();
            impl.LJ();
            PublishLandingHomeService.CC.getImpl().LJFF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(MainActivityCallback mainActivityCallback, FragmentActivity fragmentActivity, String str, boolean z, boolean z2, PublishModel publishModel, IAvVideoPublishEditModelService iAvVideoPublishEditModelService) {
        boolean z3;
        mainActivityCallback.getClass();
        fragmentActivity.getLifecycle().addObserver(mainActivityCallback);
        mainActivityCallback.publishService.addPublishCallback(mainActivityCallback, str);
        boolean z4 = fragmentActivity instanceof MainActivity;
        if (!z4 && !z && !z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        mainActivityCallback.showToast = z3;
        boolean z5 = fragmentActivity instanceof InterfaceC20520815Bj;
        mainActivityCallback.containerProcessToast = z5;
        mainActivityCallback.noPublishContainer = LIZJ(fragmentActivity);
        ToolsLogUtil.LIZ("MainActivityCallback new publish start event");
        C16EX c16ex = new C16EX(2);
        c16ex.LJIIIIZZ = publishModel.getEditModel().getEditReportModel().getShootWay();
        c16ex.LJIJ = Boolean.valueOf(publishModel.isRetry());
        c16ex.LJIILLIIL = publishModel.getEditModel().getEditContextModel().getActivityVideoType();
        if (Publish.LIZIZ(publishModel.getEditModel())) {
            publishModel.getCreationId();
            c16ex.LJIIJJI = true;
        }
        if (publishModel.getEditModel().getPrivateType() != 1) {
            iAvVideoPublishEditModelService.stickerIds(publishModel.getEditModel());
        }
        c16ex.LJIIL = str;
        c16ex.LIZLLL = publishModel.getEditModel();
        ToolsLogUtil.LIZ("MainActivityCallback send publish start event");
        EventBusWrapper.post(c16ex);
        C16EX c16ex2 = new C16EX(5);
        c16ex2.LJIIIIZZ = publishModel.getEditModel().getEditReportModel().getShootWay();
        c16ex2.LJIIL = str;
        c16ex2.LIZLLL = publishModel.getEditModel();
        EventBusWrapper.postSticky(c16ex2);
        if (z4) {
            ((MainActivity) fragmentActivity).onPublishServiceConnected(str, publishModel.getEditModel());
            ((C202392141b) ViewModelProviders.of(fragmentActivity).get(C202392141b.class)).a.setValue(new C20848616bR(str, publishModel.getEditModel()));
            return;
        }
        if (z5) {
            ((InterfaceC20520815Bj) fragmentActivity).onPublishServiceConnected(str, publishModel.getEditModel());
            return;
        }
        if (!z) {
            return;
        }
        try {
            for (Activity activity : ActivityStack.getActivityStack()) {
                if (activity instanceof MainActivity) {
                    MainActivity mainActivity = (MainActivity) activity;
                    if (mainActivity == null) {
                        return;
                    }
                    ((C202392141b) ViewModelProviders.of(mainActivity).get(C202392141b.class)).a.setValue(new C20848616bR(str, publishModel.getEditModel()));
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.mai9", "lam22", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("quick share to story show dialog failed ,  ");
            sb.append(e);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
    }
}
