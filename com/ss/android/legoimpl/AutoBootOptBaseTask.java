package com.ss.android.legoimpl;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public class AutoBootOptBaseTask implements LegoTask {
    public static final AtomicBoolean c = new AtomicBoolean();
    public final Lazy a = LazyKt__LazyJVMKt.lazy((AutoBootOptBaseTask$optTaskNames$2) new Function0<List<String>>() { // from class: com.ss.android.legoimpl.AutoBootOptBaseTask$optTaskNames$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            return CollectionsKt__CollectionsKt.mutableListOf("com.ss.android.ugc.aweme.requesttask.background.PreCreatePlayerTask", "com.ss.android.ugc.aweme.power.PowerModeTask", "com.ss.android.ugc.aweme.legoImp.task.OptFirstFrameTask");
        }
    });
    public final Lazy b = LazyKt__LazyJVMKt.lazy((AutoBootOptBaseTask$secondOptTaskNames$2) new Function0<List<String>>() { // from class: com.ss.android.legoimpl.AutoBootOptBaseTask$secondOptTaskNames$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            return CollectionsKt__CollectionsKt.mutableListOf("com.ss.android.ugc.aweme.launch.PoiLynxPreloadTask", "com.ss.android.ugc.aweme.feed.task.NearbyVideoPreloadTask", "com.ss.android.ugc.aweme.legoImp.task.VEHookTask", "com.ss.android.ugc.aweme.legoImp.task.InitBDPoiSdkTask", "com.ss.android.ugc.aweme.live.util.LivePluginPreloadTask", "com.ss.android.ugc.aweme.feed.diamond.download.NearbyDiamondFontDownloadTask", "com.ss.android.ugc.aweme.InitGameCenterTask", "com.ss.android.ugc.aweme.feed.volume.PlaySmartVolumeTask", "com.ss.android.ugc.aweme.legoImp.task.InitCloudMessageTask", "com.ss.android.ugc.aweme.homepage.ui.toast.ToastReplaceTask", "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetLegoTask", "com.ss.android.ugc.aweme.zlink.ZlinkInitRequest", "com.ss.android.ugc.aweme.account.lego.FetchUserInfoRequest", "com.ss.android.ugc.aweme.requesttask.normal.PlayableUploadThirdAppInfoRequest", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.lego.SyncAntiAddictionSettingRequest", "com.ss.android.ugc.aweme.requesttask.sparse.LocalFeWsChannelCreateRequest", "com.ss.android.ugc.aweme.legoImp.request.idle.LiveInitRequest", "com.ss.android.ugc.aweme.homepage.quickshoot.FamiliarStoryTask", "com.ss.android.ugc.aweme.external.ui.AVCameraInitTask", "com.ss.android.ugc.aweme.external.ui.DownloadSuperEntranceResTask", "com.ss.android.ugc.aweme.legoimpl.task.TCPreFetchEffectTask", "com.ss.android.ugc.aweme.legoimpl.task.MotivationTaskResPrefetchTask", "com.ss.android.ugc.aweme.external.ui.AVUpdateDraftTask", "com.ss.android.ugc.aweme.legoimpl.task.CleanEffectsTask", "com.ss.android.ugc.aweme.im.sdk.module.digg.PreloadEmojiReplyTask", "com.ss.android.ugc.aweme.im.sdk.relations.core.active.PreloadFriendsCountTask", "com.ss.android.ugc.aweme.refactor.douyin.feed.share.video.ShareCacheRegisterTask", "com.ss.android.ugc.aweme.account.lego.LoginHistoryStateUploadRequest");
        }
    });

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!c.compareAndSet(false, true)) {
            return;
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        LIZ(transaction, (List) this.a.getValue());
        LIZ(transaction, (List) this.b.getValue());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        transaction.commit();
    }

    public static void LIZ(Lego.Transaction transaction, List list) {
        LegoComponent legoComponent;
        Object objNewInstance;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) it.next()).newInstance();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.leg2.aut34", "com11autboo1ta", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (objNewInstance instanceof LegoComponent) {
                legoComponent = (LegoComponent) objNewInstance;
            } else {
                legoComponent = null;
            }
            arrayList.add(legoComponent);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            LegoComponent legoComponent2 = (LegoComponent) it2.next();
            if (legoComponent2 != null) {
                legoComponent2.key();
                transaction.add(legoComponent2);
            }
        }
    }
}
