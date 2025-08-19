package kotlin.jvm.internal;

import X.C0TRM;
import X.C1877020ypt;
import X.C692320Qyx;
import X.C763150Tpu;
import X.InterfaceC675780QVx;
import X.InterfaceC682730QjU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS8S2400000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S2400000_16 aLambdaS8S2400000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("size_byte", ((Ref.LongRef) aLambdaS8S2400000_16.l4).element);
        creativeMobEvent.appendParam("duration_ms", ((Ref.LongRef) aLambdaS8S2400000_16.l2).element);
        creativeMobEvent.appendParam("operation_total_count", ((Ref.LongRef) aLambdaS8S2400000_16.l5).element);
        creativeMobEvent.appendParam("operation_group_count", ((Ref.LongRef) aLambdaS8S2400000_16.l3).element);
        creativeMobEvent.appendParam("shoot_way", aLambdaS8S2400000_16.s1);
        creativeMobEvent.appendParam("creation_id", aLambdaS8S2400000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S2400000_16 aLambdaS8S2400000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS8S2400000_16.l5).LIZJ((Effect) aLambdaS8S2400000_16.l2, (C1877020ypt) aLambdaS8S2400000_16.l4).builder());
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS8S2400000_16.l5).LIZLLL((Effect) aLambdaS8S2400000_16.l2, (C1877020ypt) aLambdaS8S2400000_16.l4, (Integer) aLambdaS8S2400000_16.l3, aLambdaS8S2400000_16.s1, aLambdaS8S2400000_16.s0).builder());
        ((EditEffectPanelPerfMonitor) aLambdaS8S2400000_16.l5).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S2400000_16 aLambdaS8S2400000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS8S2400000_16.l5).LIZJ((Effect) aLambdaS8S2400000_16.l2, (C1877020ypt) aLambdaS8S2400000_16.l4).builder());
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS8S2400000_16.l5).LIZLLL((Effect) aLambdaS8S2400000_16.l2, (C1877020ypt) aLambdaS8S2400000_16.l4, (Integer) aLambdaS8S2400000_16.l3, aLambdaS8S2400000_16.s1, aLambdaS8S2400000_16.s0).builder());
        ((EditEffectPanelPerfMonitor) aLambdaS8S2400000_16.l5).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S2400000_16 aLambdaS8S2400000_16, Object obj) {
        int i;
        String activityMobJson;
        InterfaceC675780QVx interfaceC675780QVxLJFF;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS8S2400000_16.l4).F);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS8S2400000_16.l4).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((ShortVideoContext) aLambdaS8S2400000_16.l4).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("to_status", (String) ((Ref.ObjectRef) aLambdaS8S2400000_16.l5).element);
        creativeMobEvent.appendParam("from_status", (String) ((Ref.ObjectRef) aLambdaS8S2400000_16.l2).element);
        creativeMobEvent.appendParam("change_type", aLambdaS8S2400000_16.s1);
        creativeMobEvent.appendParam("change_method", aLambdaS8S2400000_16.s0);
        if (((InterfaceC682730QjU) aLambdaS8S2400000_16.l3).Ey0()) {
            i = 1;
        } else {
            i = 2;
        }
        creativeMobEvent.appendParam("is_layer_permission_page_show", i);
        if (Intrinsics.areEqual("text", ((Ref.ObjectRef) aLambdaS8S2400000_16.l5).element)) {
            creativeMobEvent.appendParam("content_type", "text");
        } else if (Intrinsics.areEqual("micro_game", ((Ref.ObjectRef) aLambdaS8S2400000_16.l5).element)) {
            creativeMobEvent.appendParam("content_type", "micro_game");
        }
        if (C692320Qyx.LIZ()) {
            String str = "recognize";
            if (!Intrinsics.areEqual("recognize", ((Ref.ObjectRef) aLambdaS8S2400000_16.l5).element)) {
                str = UGCMonitor.TYPE_VIDEO;
            }
            creativeMobEvent.appendParam("content_type", str);
            creativeMobEvent.appendParam("is_teen_mode", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(((Ref.ObjectRef) aLambdaS8S2400000_16.l5).element, CameraShootMode.SHOOT_MODE_STORY.getLabel()) && (interfaceC675780QVxLJFF = C763150Tpu.LIZIZ.LJFF()) != null && interfaceC675780QVxLJFF.LIZJ()) {
            creativeMobEvent.appendParam("if_green_dot", ProfileManager.VERSION);
        }
        EditReportModel editReportModel = ((ShortVideoContext) aLambdaS8S2400000_16.l4).getEditReportModel();
        if (editReportModel != null) {
            activityMobJson = editReportModel.getActivityMobJson();
        } else {
            activityMobJson = null;
        }
        FlashMobMobHelper.LIZLLL(activityMobJson, creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS8S2400000_16 aLambdaS8S2400000_16, Object obj) {
        int i;
        String activityMobJson;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((StoryBaseRecordBottomTabComponent) aLambdaS8S2400000_16.l5).getShortVideoContext().F);
        creativeMobEvent.appendParam("shoot_way", ((StoryBaseRecordBottomTabComponent) aLambdaS8S2400000_16.l5).getShortVideoContext().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((StoryBaseRecordBottomTabComponent) aLambdaS8S2400000_16.l5).getShortVideoContext().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("to_status", (String) ((Ref.ObjectRef) aLambdaS8S2400000_16.l4).element);
        creativeMobEvent.appendParam("from_status", (String) ((Ref.ObjectRef) aLambdaS8S2400000_16.l2).element);
        creativeMobEvent.appendParam("change_type", aLambdaS8S2400000_16.s1);
        creativeMobEvent.appendParam("change_method", aLambdaS8S2400000_16.s0);
        if (((InterfaceC682730QjU) aLambdaS8S2400000_16.l3).Ey0()) {
            i = 1;
        } else {
            i = 2;
        }
        creativeMobEvent.appendParam("is_layer_permission_page_show", i);
        if (Intrinsics.areEqual("text", ((Ref.ObjectRef) aLambdaS8S2400000_16.l4).element)) {
            creativeMobEvent.appendParam("content_type", "text");
        } else if (Intrinsics.areEqual("micro_game", ((Ref.ObjectRef) aLambdaS8S2400000_16.l4).element)) {
            creativeMobEvent.appendParam("content_type", "micro_game");
        }
        if (C692320Qyx.LIZ()) {
            String str = "recognize";
            if (!Intrinsics.areEqual("recognize", ((Ref.ObjectRef) aLambdaS8S2400000_16.l4).element)) {
                str = UGCMonitor.TYPE_VIDEO;
            }
            creativeMobEvent.appendParam("content_type", str);
            creativeMobEvent.appendParam("is_teen_mode", ProfileManager.VERSION);
        }
        EditReportModel editReportModel = ((StoryBaseRecordBottomTabComponent) aLambdaS8S2400000_16.l5).getShortVideoContext().getEditReportModel();
        if (editReportModel != null) {
            activityMobJson = editReportModel.getActivityMobJson();
        } else {
            activityMobJson = null;
        }
        C0TRM.LJIILJJIL(activityMobJson, creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S2400000_16(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, String str, String str2, InterfaceC682730QjU interfaceC682730QjU) {
        super(1);
        this.$t = interfaceC682730QjU;
        this.l4 = shortVideoContext;
        this.l5 = shortVideoContext2;
        this.l2 = objectRef;
        this.s1 = objectRef2;
        this.s0 = str;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2400000_16(Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, Ref.LongRef longRef4, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l4 = longRef;
        this.l2 = longRef2;
        this.l5 = longRef3;
        this.l3 = longRef4;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S2400000_16(StoryBaseRecordBottomTabComponent storyBaseRecordBottomTabComponent, StoryBaseRecordBottomTabComponent storyBaseRecordBottomTabComponent2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, String str, String str2, InterfaceC682730QjU interfaceC682730QjU) {
        super(1);
        this.$t = interfaceC682730QjU;
        this.l5 = storyBaseRecordBottomTabComponent;
        this.l4 = storyBaseRecordBottomTabComponent2;
        this.l2 = objectRef;
        this.s1 = objectRef2;
        this.s0 = str;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2400000_16(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, Effect effect, C1877020ypt c1877020ypt, Integer num, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l5 = editEffectPanelPerfMonitor;
        this.l2 = effect;
        this.l4 = c1877020ypt;
        this.l3 = num;
        this.s1 = str;
        this.s0 = str2;
    }
}
