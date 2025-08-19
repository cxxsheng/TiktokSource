package kotlin.jvm.internal;

import X.AbstractC761690TnY;
import X.C0TFA;
import X.C0TFW;
import X.C0TSD;
import X.C0U3P;
import X.C1776250wDM;
import X.C1G59;
import X.C503050JhM;
import X.C545560LLb;
import X.C759900Tkf;
import X.C761230Tmo;
import X.C772260UAz;
import X.InterfaceC428940Gl7;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.wave.core.WaveException;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.applet.publish.AppletEditInfo;
import com.ss.android.ugc.aweme.applet.publish.AppletEditInfoResponse;
import com.ss.android.ugc.aweme.applet.publish.XiguaPublishActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.privacy.DismissAction;
import com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.DuetAndSharePermissionModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.core.window.BaseInfiniPreviewBmpHelper;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverNewTemplateListAdapter;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import com.ss.android.ugc.tools.performance.check.JumpProgressRuntimeException;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS69S0201000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0201000_18(Intent intent, Activity activity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = intent;
        this.l0 = activity;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0201000_18(DuetAndSharePermissionModel duetAndSharePermissionModel, C0TFA c0tfa, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = duetAndSharePermissionModel;
        this.l0 = c0tfa;
        this.i2 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        PerformanceMonitor performanceMonitorLIZ = ((ProgressPerformanceMonitor) aLambdaS69S0201000_18.l1).LIZ();
        String str = ((AbstractC761690TnY) aLambdaS69S0201000_18.l0).LIZ;
        int i = aLambdaS69S0201000_18.i2;
        performanceMonitorLIZ.LJ(i, i, str, obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZIZ((PackComposer) aLambdaS69S0201000_18.l1, aLambdaS69S0201000_18.i2, (InterfaceC741680SwN) aLambdaS69S0201000_18.l0, C761230Tmo.LIZ(RenderBuz.ADVANCED_EDIT, RenderOp.UPDATE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) throws NumberFormatException {
        String str;
        DismissAction action = (DismissAction) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == DismissAction.CONFIRM) {
            ((DuetAndSharePermissionModel) aLambdaS69S0201000_18.l1).LJIIIZ((C0TFA) aLambdaS69S0201000_18.l0, aLambdaS69S0201000_18.i2);
            if (aLambdaS69S0201000_18.i2 == 1) {
                str = "allow_share_notify_click";
            } else {
                str = "allow_duet_notify_click";
            }
            CreativeMonitorExperiment.LJII(str, new ALambdaS902S0100000_18((DuetAndSharePermissionModel) aLambdaS69S0201000_18.l1, 153));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        C503050JhM bmp = (C503050JhM) obj;
        Intrinsics.checkNotNullParameter(bmp, "bmp");
        ((BaseInfiniPreviewBmpHelper) aLambdaS69S0201000_18.l1).LIZ().put(Integer.valueOf(aLambdaS69S0201000_18.i2), (InterfaceC741680SwN) aLambdaS69S0201000_18.l0);
        return Observable.just(bmp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        AppletEditInfoResponse it = (AppletEditInfoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Intent) aLambdaS69S0201000_18.l1).putExtra("extra_applet_publish", true);
        ((Intent) aLambdaS69S0201000_18.l1).putExtra("extra_applet_modify_model", new AppletEditInfo(it.getMsg(), it.getExtra_param(), it.getAuthorPermission()));
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XiguaApplet | openAppletModify bundle : ");
        sb.append(((Intent) aLambdaS69S0201000_18.l1).getExtras());
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        ((Intent) aLambdaS69S0201000_18.l1).setClass((Activity) aLambdaS69S0201000_18.l0, XiguaPublishActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) aLambdaS69S0201000_18.l0, (Intent) aLambdaS69S0201000_18.l1, aLambdaS69S0201000_18.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        JumpProgressRuntimeException jumpProgressRuntimeException;
        int code;
        String msg;
        Throwable th = (Throwable) obj;
        ((ProgressPerformanceMonitor) aLambdaS69S0201000_18.l1).LJIIIIZZ.lock();
        if (th instanceof JumpProgressRuntimeException) {
            jumpProgressRuntimeException = (JumpProgressRuntimeException) th;
        } else {
            jumpProgressRuntimeException = null;
        }
        PerformanceMonitor performanceMonitorLIZ = ((ProgressPerformanceMonitor) aLambdaS69S0201000_18.l1).LIZ();
        String str = ((AbstractC761690TnY) aLambdaS69S0201000_18.l0).LIZ;
        String str2 = ((AbstractC761690TnY) aLambdaS69S0201000_18.l0).LIZ;
        Intrinsics.checkNotNull(th);
        if (jumpProgressRuntimeException != null) {
            code = jumpProgressRuntimeException.getCode();
            msg = jumpProgressRuntimeException.getMsg();
            if (msg == null) {
            }
            WaveException waveException = new WaveException(str2, th, code, msg);
            int i = aLambdaS69S0201000_18.i2;
            performanceMonitorLIZ.LIZJ(str, waveException, i, i);
            ((ProgressPerformanceMonitor) aLambdaS69S0201000_18.l1).LJIIIIZZ.unlock();
            return Unit.INSTANCE;
        }
        code = -40000;
        msg = "";
        WaveException waveException2 = new WaveException(str2, th, code, msg);
        int i2 = aLambdaS69S0201000_18.i2;
        performanceMonitorLIZ.LIZJ(str, waveException2, i2, i2);
        ((ProgressPerformanceMonitor) aLambdaS69S0201000_18.l1).LJIIIIZZ.unlock();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        DismissAction action = (DismissAction) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == DismissAction.CONFIRM) {
            Function0 function0 = (Function0) aLambdaS69S0201000_18.l0;
            if (function0 != null) {
                function0.invoke();
            }
            ((DuetAndDownloadPermissionDialog) aLambdaS69S0201000_18.l1).doDuetSetting(aLambdaS69S0201000_18.i2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "published");
            eventMapBuilderNewBuilder.appendParam("enter_from", "others");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_duet_notify_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog$toggleDuetSetting$1", "invoke", "(Lcom/ss/android/ugc/aweme/privacy/DismissAction;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        DismissAction action = (DismissAction) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == DismissAction.CONFIRM) {
            Function0 function0 = (Function0) aLambdaS69S0201000_18.l0;
            if (function0 != null) {
                function0.invoke();
            }
            ((DuetAndDownloadPermissionDialog) aLambdaS69S0201000_18.l1).doShareToDailySetting(aLambdaS69S0201000_18.i2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "published");
            eventMapBuilderNewBuilder.appendParam("enter_from", "others");
            C0TFW.LIZ(eventMapBuilderNewBuilder, ((DuetAndDownloadPermissionDialog) aLambdaS69S0201000_18.l1).mAweme);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_share_notify_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog$toggleShareToDailySetting$1", "invoke", "(Lcom/ss/android/ugc/aweme/privacy/DismissAction;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        String strLJIIJ;
        C0U3P postState = (C0U3P) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        int i = aLambdaS69S0201000_18.i2;
        if (i == CoverExtKt.LIZJ((CreationData) aLambdaS69S0201000_18.l0)) {
            strLJIIJ = CoverExtKt.LJ((CreationData) aLambdaS69S0201000_18.l0);
            if (strLJIIJ == null) {
                strLJIIJ = CoverExtKt.LJIIJ((InfiniPackData) aLambdaS69S0201000_18.l1, true);
            }
        } else {
            strLJIIJ = CoverExtKt.LJIIJ((InfiniPackData) aLambdaS69S0201000_18.l1, false);
        }
        return C0U3P.LIZ(postState, false, null, null, new UIEvent(new C759900Tkf(i, strLJIIJ)), null, 3071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        Pair pair = (Pair) obj;
        if (((CoverNewTemplateListAdapter) aLambdaS69S0201000_18.l1).b == ((Number) pair.getFirst()).intValue() && aLambdaS69S0201000_18.i2 - 1 == ((Number) pair.getSecond()).intValue()) {
            ((C772260UAz) ((RecyclerView.ViewHolder) aLambdaS69S0201000_18.l0)).b.setVisibility(0);
        } else {
            ((C772260UAz) ((RecyclerView.ViewHolder) aLambdaS69S0201000_18.l0)).b.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS69S0201000_18.i2);
        creativeMobEvent.appendParam("code", ((C0TSD) aLambdaS69S0201000_18.l1).LIZ);
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS69S0201000_18.l0).LJJIJIIJI());
        creativeMobEvent.appendParam("update_time", ((AwemeDraft) aLambdaS69S0201000_18.l0).LIZLLL());
        creativeMobEvent.appendParam("module", ((C0TSD) aLambdaS69S0201000_18.l1).LIZIZ);
        creativeMobEvent.appendParam("sub_module", ((C0TSD) aLambdaS69S0201000_18.l1).LIZJ);
        creativeMobEvent.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((C0TSD) aLambdaS69S0201000_18.l1).LIZLLL);
        creativeMobEvent.appendParam("draft_type", ((AwemeDraft) aLambdaS69S0201000_18.l0).LJJIJIL());
        creativeMobEvent.appendParam("content_type", AwemeDraftExtension.LJI((AwemeDraft) aLambdaS69S0201000_18.l0));
        Map<String, String> map = ((C0TSD) aLambdaS69S0201000_18.l1).LJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS69S0201000_18 aLambdaS69S0201000_18, Object obj) {
        String originResourcePath;
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setType(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getType());
        clip.setFileUri(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginResourcePath());
        boolean z = true;
        if (((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getDraftDirFilePath().length() > 0) {
            originResourcePath = ((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getDraftDirFilePath();
        } else {
            originResourcePath = ((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginResourcePath();
        }
        clip.setFileUrl(originResourcePath);
        clip.setOriginWidth(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginWidth());
        clip.setOriginHeight(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginHeight());
        clip.setOriginMimeType(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginMimeType());
        clip.setOriginFileSize(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginFileSize());
        clip.setRgbaBufferPath(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getRgbaBufferPath());
        clip.setRgbaWidth(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getRgbaWidth());
        clip.setRgbaHeight(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getRgbaHeight());
        clip.setOriginOrientation(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginOrientation());
        clip.setOriginRotation(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginRotation());
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stage:[pack->clip] Orientation:");
        sb.append(clip.getOriginOrientation());
        sb.append(" Rotation:");
        sb.append(clip.getOriginRotation());
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        clip.setOriginBitrate(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginBitrate());
        clip.setOriginFps(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginFps());
        clip.setOriginCodeId(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getOriginCodeId());
        clip.setHDR(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).isHDR());
        clip.setLivePhoto(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getLivePhoto());
        if (InfiniPackDataReviewerExtKt.LJJJLZIJ((InfiniPackData) aLambdaS69S0201000_18.l1) && clip.isLivePhoto()) {
            if (InfiniPackDataReviewerExtKt.LJJLIIIJJI((InfiniPackData) aLambdaS69S0201000_18.l1)) {
                if (clip.getType() != InfiniResourceMode.IMAGE) {
                    z = false;
                }
                clip.setEnable(Boolean.valueOf(z));
            } else {
                if (clip.getType() == InfiniResourceMode.IMAGE || aLambdaS69S0201000_18.i2 == 2) {
                    z = false;
                }
                clip.setEnable(Boolean.valueOf(z));
            }
        }
        clip.setNeedTranscode(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getNeedTranscode());
        clip.setFastImport(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).isFastImport());
        clip.setType(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getType());
        clip.setDuration(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getDuration());
        clip.setEndTime(((InfiniClipOriginalData) aLambdaS69S0201000_18.l0).getDuration());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0201000_18(int i, CreationData creationData, InfiniPackData infiniPackData, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = creationData;
        this.l1 = infiniPackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0201000_18(int i, C0TSD c0tsd, AwemeDraft awemeDraft, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = c0tsd;
        this.l0 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS69S0201000_18(Function0 function0, Function0<Unit> function02, DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = function0;
        this.l1 = function02;
        this.i2 = duetAndDownloadPermissionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0201000_18(InfiniClipOriginalData infiniClipOriginalData, InfiniPackData infiniPackData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = infiniClipOriginalData;
        this.l1 = infiniPackData;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0201000_18(CoverNewTemplateListAdapter coverNewTemplateListAdapter, int i, RecyclerView.ViewHolder viewHolder, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = coverNewTemplateListAdapter;
        this.i2 = i;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0201000_18(ProgressPerformanceMonitor progressPerformanceMonitor, AbstractC761690TnY abstractC761690TnY, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = progressPerformanceMonitor;
        this.l0 = abstractC761690TnY;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0201000_18(PackComposer packComposer, int i, InterfaceC741680SwN interfaceC741680SwN, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = packComposer;
        this.i2 = i;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0201000_18(BaseInfiniPreviewBmpHelper baseInfiniPreviewBmpHelper, int i, InterfaceC741680SwN interfaceC741680SwN, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = baseInfiniPreviewBmpHelper;
        this.i2 = i;
        this.l0 = interfaceC741680SwN;
    }
}
