package com.ss.android.ugc.incentive_publish.shortvideo;

import X.C0WJ2;
import X.C1126060fIf;
import X.C1139710feg;
import X.C1147000fqR;
import X.C1147090fqa;
import X.C1147100fqb;
import X.C1147110fqc;
import X.C1147120fqd;
import X.C1147130fqe;
import X.C1147140fqf;
import X.C1147150fqg;
import X.C1147230fqo;
import X.C1147270fqs;
import X.C1147290fqu;
import X.C1147300fqv;
import X.C1147610frQ;
import X.C319260CWr;
import X.C817760Vvn;
import X.InterfaceC1126030fIc;
import X.InterfaceC1147080fqZ;
import X.InterfaceC1147390fr4;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.api.ShortVideoTaskApi;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.CustomPopup;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.DismissReason;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.ui.TaskCompleteDialog;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketAfterPublishDialog;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketDialog;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.WeekendVideoRedPacketAfterPublishDialog;
import com.ss.android.ugc.incentive_publish.shortvideo.view.NewStylePublishSuccessDialog;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS10S1200100_25;
import kotlin.jvm.internal.ALambdaS16S0300100_25;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS34S0200100_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ShortVideoTaskServiceImpl implements IShortVideoTaskService {
    public PublishSubject<Pair<String, Integer>> redPacketStatusSubject;
    public final Lazy mKeva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(567));
    public final String TAG = "ShortVideoTaskServiceImpl";
    public final IGoldBoosterDialog mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public boolean showRightTopVideoRedPacketEntrance() {
        return false;
    }

    public PublishSubject<Pair<String, Integer>> redPacketStatusSubject() {
        return this.redPacketStatusSubject;
    }

    private final boolean checkPlusInspireTask() {
        HomepageCommonService.LJII().LJJJJ();
        return false;
    }

    public final Keva getMKeva() {
        return (Keva) this.mKeva$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public void recordClickShortVideo() {
        getMKeva().storeBoolean("has_click_short_video", true);
        getMKeva().storeBoolean("has_click_tool_icon_v2", true);
    }

    public ShortVideoTaskServiceImpl() {
        PublishSubject<Pair<String, Integer>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.redPacketStatusSubject = publishSubjectCreate;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public void completeStartRecorderTask() {
        Object objCreateFailure;
        new Object() { // from class: X.0fqi
        }.getClass();
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("incentive_complete_task_server_api_switch", false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.inc5.exp1.IncentiveCompleteTaskServerApiSwitch", "isop", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (!((Boolean) objCreateFailure).booleanValue()) {
            return;
        }
        if (getMKeva().getBoolean("has_click_tool_icon_v2", false) || checkPlusInspireTask()) {
            completeStartRecorderTask(new JsonObject(), new InterfaceC1147080fqZ<C1147000fqR>() { // from class: X.0fqS
                @Override // X.InterfaceC1147080fqZ
                public final void onFailed(String errMsg) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start recorder task error msg = ");
                    sb.append(errMsg);
                    ALog.i("tooltask", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1147080fqZ
                public final void onSuccess(C1147000fqR c1147000fqR) {
                    long jLIZ;
                    C1147000fqR c1147000fqR2 = c1147000fqR;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start recorder task done and coin-obtained = ");
                    long jLIZ2 = -1;
                    if (c1147000fqR2 != null) {
                        jLIZ = c1147000fqR2.LIZ();
                    } else {
                        jLIZ = -1;
                    }
                    sb.append(jLIZ);
                    ALog.i("tooltask", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start recorder task done and coin-obtained = ");
                    if (c1147000fqR2 != null) {
                        jLIZ2 = c1147000fqR2.LIZ();
                    }
                    sb2.append(jLIZ2);
                    StringBuilderCache.release(sb2);
                    if (c1147000fqR2 != null) {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            TaskCompleteDialog taskCompleteDialog = new TaskCompleteDialog(currentActivity);
                            taskCompleteDialog.setTips(c1147000fqR2.LIZJ());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(taskCompleteDialog);
                        }
                        this.LIZ.getMKeva().storeBoolean("tool_inspire_task_done", true);
                    }
                }
            });
        }
    }

    public void isNeedSendFeedTaskDoneEvent(String str) throws JSONException {
        if (str != null && Intrinsics.areEqual(str, "publish_guide_feed_card")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("task_key", str);
            EventCenter.enqueueEvent(new Event("lite_luckycat_feed_card_task_done", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        }
    }

    private final void completeStartRecorderTask(JsonObject jsonObject, InterfaceC1147080fqZ<C1147000fqR> interfaceC1147080fqZ) {
        Lazy lazy = ShortVideoTaskApi.LIZ;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        ShortVideoTaskApi.LIZ().completeStartRecorderTask(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(interfaceC1147080fqZ, (InterfaceC1147080fqZ<C1147000fqR>) 269), 142)).LJIIIZ().LJIIL();
    }

    private final void reportPopShowEvent(String str, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("coins", i);
        eventMapBuilderNewBuilder.appendParam("task_key", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl", "com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl", "reportPopShowEvent", "(Ljava/lang/String;I)V", "0");
    }

    public void isNeedResetExcitationParams(FragmentActivity fragmentActivity, String str) {
        if (fragmentActivity != null && str != null && str.length() != 0 && Intrinsics.areEqual(str, "publish_red_pack")) {
            C1147150fqg c1147150fqgLIZ = C1147610frQ.LIZ(fragmentActivity);
            c1147150fqgLIZ.f = false;
            c1147150fqgLIZ.a = null;
            c1147150fqgLIZ.b = null;
            c1147150fqgLIZ.c = null;
            c1147150fqgLIZ.e = null;
            ((ArrayList) c1147150fqgLIZ.i).clear();
            ((ArrayList) c1147150fqgLIZ.i).clear();
            c1147150fqgLIZ.d = null;
        }
    }

    public final void mobCancelDeleteVideo(String str, Aweme aweme) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("type", "video_redpacket");
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("impr_id", aweme.getRequestId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_delete_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl", "com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl", "mobCancelDeleteVideo", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public final void mobConfirmDeleteVideo(String str, Aweme aweme) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("type", "video_redpacket");
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("impr_id", aweme.getRequestId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_delete_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl", "com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl", "mobConfirmDeleteVideo", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public void showRewardToast(String str, C319260CWr c319260CWr) {
        Integer numLIZ;
        C1126060fIf c1126060fIfLIZ;
        if (c319260CWr != null && (numLIZ = c319260CWr.LIZ()) != null) {
            int iIntValue = numLIZ.intValue();
            String strLIZIZ = c319260CWr.LIZIZ();
            if (strLIZIZ == null || iIntValue <= 0) {
                return;
            }
            InterfaceC1126030fIc toastService = GoldBoosterDowngradeImpl.LIZ().getToastService();
            if (toastService != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                c1126060fIfLIZ.LIZLLL(iIntValue, strLIZIZ);
            }
            reportPopShowEvent(str, iIntValue);
        }
    }

    public final void updateAwemeRedPacketStatus(String str, int i) {
        AwemeLiteStruct liteInfoV2;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById != null && (liteInfoV2 = awemeById.getLiteInfoV2()) != null) {
            liteInfoV2.redPackUserStatus = i;
        }
        if (str != null) {
            this.redPacketStatusSubject.onNext(new Pair<>(str, Integer.valueOf(i)));
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public void queryInspireAfterCreationPublishChallengeTask(Map<String, String> params, InterfaceC1147080fqZ<C1147000fqR> listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = ShortVideoTaskApi.LIZ;
        ShortVideoTaskApi.LIZ().queryInspireAfterCreationPublishChallengeTask(params).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(this, (ShortVideoTaskServiceImpl) jCurrentTimeMillis, (long) listener, (InterfaceC1147080fqZ<C1147000fqR>) 6), 142)).LJIIIZ().LJIIL();
    }

    public void queryInspireAfterRedPacketVideoPublish(Map<String, String> params, InterfaceC1147080fqZ<C1147290fqu> listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = ShortVideoTaskApi.LIZ;
        ShortVideoTaskApi.LIZ().queryInspireAfterCreationPublish(params).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(this, (ShortVideoTaskServiceImpl) jCurrentTimeMillis, (long) listener, (InterfaceC1147080fqZ<C1147000fqR>) 7), 142)).LJIIIZ().LJIIL();
    }

    public void queryPublishRedPacketStatus(C1147090fqa c1147090fqa, InterfaceC1147080fqZ<C1147300fqv> interfaceC1147080fqZ) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = ShortVideoTaskApi.LIZ;
        if (c1147090fqa != null) {
            c1147090fqa.getClass();
            c1147090fqa.getClass();
            c1147090fqa.getClass();
        }
        Maybe<C1139710feg<C1147300fqv>> maybeObserveOn = ShortVideoTaskApi.LIZ().queryPublishRedPacketStatus(null, null, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeObserveOn, "observeOn(...)");
        maybeObserveOn.doOnSuccess(new AConsumerS112S0100000_25((Function1) new ALambdaS16S0300100_25((InterfaceC1147080fqZ) interfaceC1147080fqZ, (InterfaceC1147080fqZ<C1147300fqv>) this, (ShortVideoTaskServiceImpl) jCurrentTimeMillis, (long) c1147090fqa, (C1147090fqa) 1), 142)).LJIIIZ().LJIIL();
    }

    public boolean tryShowVideoRedPacketResultDialog(FragmentActivity fragmentActivity, C1147270fqs c1147270fqs, InterfaceC1147390fr4 interfaceC1147390fr4) {
        VideoRedPacketDialog.Companion.getClass();
        C1147110fqc.LIZIZ(fragmentActivity, c1147270fqs, interfaceC1147390fr4);
        return true;
    }

    public void getRedPackConsumeInfo(Long l, Boolean bool, InterfaceC1147080fqZ<C1147230fqo> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Maybe<C1139710feg<C1147230fqo>> maybeObserveOn = ShortVideoTaskApi.LIZ().getRedPackConsumeInfo(l, bool).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeObserveOn, "observeOn(...)");
        maybeObserveOn.doOnSuccess(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(listener, (InterfaceC1147080fqZ<C1147000fqR>) 270), 142)).LJIIIZ().LJIIL();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public boolean tryShowVideoRedPacketAfterPublishDialog(FragmentActivity fragmentActivity, C1147290fqu c1147290fqu, Aweme aweme) {
        String strLJIIJJI;
        if (c1147290fqu == null || (strLJIIJJI = c1147290fqu.LJIIJJI()) == null) {
            return true;
        }
        switch (strLJIIJJI.hashCode()) {
            case -1026689372:
                if (strLJIIJJI.equals("jianying_excitation")) {
                    C1147100fqb.LIZ(fragmentActivity, c1147290fqu);
                    break;
                }
                break;
            case -162928073:
                if (strLJIIJJI.equals("publish_red_pack")) {
                    VideoRedPacketAfterPublishDialog.Companion.getClass();
                    C1147120fqd.LIZ(fragmentActivity, c1147290fqu, aweme);
                    break;
                }
                break;
            case -39429202:
                if (strLJIIJJI.equals("vocation_publish_diary_activity_2022")) {
                    VideoRedPacketAfterPublishDialog.Companion.getClass();
                    C1147120fqd.LIZ(fragmentActivity, c1147290fqu, aweme);
                    break;
                }
                break;
            case 828068623:
                if (strLJIIJJI.equals("weekend_publish_red_pack")) {
                    WeekendVideoRedPacketAfterPublishDialog.Companion.getClass();
                    C1147130fqe.LIZ(fragmentActivity, c1147290fqu, aweme);
                    break;
                }
                break;
        }
        return true;
    }

    public boolean tryShowVideoRedPacketDialog(FragmentActivity fragmentActivity, C1147270fqs c1147270fqs, InterfaceC1147390fr4 interfaceC1147390fr4, Boolean bool) {
        VideoRedPacketDialog.Companion.getClass();
        C1147110fqc.LIZ(fragmentActivity, c1147270fqs, interfaceC1147390fr4, bool);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public void openRedPacket(String str, String str2, String str3, InterfaceC1147080fqZ<C1147300fqv> interfaceC1147080fqZ) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Maybe<C1139710feg<C1147300fqv>> maybeObserveOn = ShortVideoTaskApi.LIZ().openRedPacket(str, str2, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeObserveOn, "observeOn(...)");
        maybeObserveOn.doOnSuccess(new AConsumerS112S0100000_25((Function1) new ALambdaS10S1200100_25((InterfaceC1147080fqZ) interfaceC1147080fqZ, (InterfaceC1147080fqZ<C1147300fqv>) this, (ShortVideoTaskServiceImpl) jCurrentTimeMillis, (long) str2, (String) 1), 142)).LJIIIZ().LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public void showNewStylePublishSuccessDialogForChallengeTask(C1147000fqR taskData, int i, Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        Intrinsics.checkNotNullParameter(activity, "activity");
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1136c0);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        String strLIZJ = taskData.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        String strLIZIZ = taskData.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = C817760Vvn.LJFF(R.string.__res_0x7f1136bf);
        }
        Intrinsics.checkNotNull(strLIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new NewStylePublishSuccessDialog(i, activity, strLJFF, strLIZJ, R.string.__res_0x7f1136c1, strLIZIZ, true));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public void queryRetentionDialogData(String itemId, String taskKey, int i, C0WJ2 dialogInfo, InterfaceC1147080fqZ<C1147230fqo> listener) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = ShortVideoTaskApi.LIZ;
        ShortVideoTaskApi.LIZ().getRetentionDialogInfo(itemId, taskKey, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS16S0300100_25((InterfaceC1147080fqZ) listener, (InterfaceC1147080fqZ<C1147230fqo>) this, (ShortVideoTaskServiceImpl) dialogInfo, (C0WJ2) jCurrentTimeMillis, 2L), 142), new AConsumerS112S0100000_25((Function1) new ALambdaS248S0300000_25((InterfaceC1147080fqZ) listener, (InterfaceC1147080fqZ<C1147230fqo>) this, (ShortVideoTaskServiceImpl) dialogInfo, (C0WJ2) 20), 142));
    }

    public void showCenterDeleteDialog(Activity activity, final Aweme aweme, final Function0<Unit> deleteCallback, PopupStruct popupData, final String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(deleteCallback, "deleteCallback");
        Intrinsics.checkNotNullParameter(popupData, "popupData");
        IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
        PopType popType = PopType.POP_TYPE_DYNAMIC;
        String key = popupData.getKey();
        if (key == null) {
            key = "delete_video_popup";
        }
        C0WJ2 c0wj2 = new C0WJ2(popType, key, -1);
        iGoldBoosterDialogLIZ.mobTriggerEvent(this.TAG, c0wj2, false);
        new PopupV2Processor(activity, popupData, new CustomPopup(activity) { // from class: com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl.showCenterDeleteDialog.1
            @Override // com.ss.android.ugc.aweme.goldbooster.popup.activity.CustomPopup, X.InterfaceC1145050fnI
            public void dismiss(DismissReason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                dismiss();
                if (reason == DismissReason.Callback) {
                    this.mobConfirmDeleteVideo(str, aweme);
                    deleteCallback.invoke();
                } else {
                    this.mobCancelDeleteVideo(str, aweme);
                }
            }
        }, new ALambdaS550S0200000_25(iGoldBoosterDialogLIZ, c0wj2, 81), AFLambdaS323S0000000_25.get$arr$(568), false).LIZ();
    }

    public void onEventVideoRedPacketIconShow(String str, String str2, String str3, Integer num, String str4, Integer num2, Integer num3) {
        int iIntValue;
        int iIntValue2;
        String str5;
        C1147140fqf c1147140fqf = new C1147140fqf();
        c1147140fqf.LIZIZ = str;
        c1147140fqf.LIZJ = str2;
        c1147140fqf.LIZLLL = str3;
        int iIntValue3 = -1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        c1147140fqf.LJFF = iIntValue;
        c1147140fqf.LIZ = str4;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = -1;
        }
        c1147140fqf.LJI = iIntValue2;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        }
        c1147140fqf.LJII = iIntValue3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c1147140fqf.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", c1147140fqf.LIZJ);
        eventMapBuilderNewBuilder.appendParam("type", c1147140fqf.LIZ);
        eventMapBuilderNewBuilder.appendParam("author_id", c1147140fqf.LIZLLL);
        int i = c1147140fqf.LJFF;
        if (i != 0 && i != 1 && i != 2) {
            if (i != 3 && i != 4 && i != 6) {
                str5 = "overdue";
            } else {
                str5 = "received";
            }
        } else {
            str5 = "open";
        }
        eventMapBuilderNewBuilder.appendParam("status", str5);
        eventMapBuilderNewBuilder.appendParam("is_open", c1147140fqf.LJI);
        eventMapBuilderNewBuilder.appendParam("is_author", c1147140fqf.LJII);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_redpacket_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "onEventVideoRedPacketIconShow", "()V", "0");
    }
}
