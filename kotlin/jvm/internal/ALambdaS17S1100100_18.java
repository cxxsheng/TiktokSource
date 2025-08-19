package kotlin.jvm.internal;

import X.C0T70;
import X.C680160QfL;
import X.C718210Rzc;
import X.InterfaceC748890TJc;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.NewTemplateViewModel;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.otherlogic.OtherLogicComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public class ALambdaS17S1100100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S1100100_18 aLambdaS17S1100100_18, Object obj) {
        String strLJIL;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("shoot_way", ((ImagesPublishFragment) aLambdaS17S1100100_18.l1).BV().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((ImagesPublishFragment) aLambdaS17S1100100_18.l1).BV().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("leave_action", aLambdaS17S1100100_18.s0);
        creativeMobEvent.appendParam("is_enter_cover", ((ImagesPublishFragment) aLambdaS17S1100100_18.l1).EV().LIZJ ? 1 : 0);
        creativeMobEvent.appendParam("is_enter_preview", ((ImagesPublishFragment) aLambdaS17S1100100_18.l1).EV().LIZIZ ? 1 : 0);
        creativeMobEvent.appendParam("is_content_modified", ((ImagesPublishFragment) aLambdaS17S1100100_18.l1).M ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS17S1100100_18.j2);
        creativeMobEvent.appendParam("is_draft", ((ImagesPublishFragment) aLambdaS17S1100100_18.l1).BV().fromDraft() ? 1 : 0);
        creativeMobEvent.appendParam("publish_action_trace_id", ((ImagesPublishFragment) aLambdaS17S1100100_18.l1).S);
        if (((ImagesPublishFragment) aLambdaS17S1100100_18.l1).BV().isImageEditMode()) {
            strLJIL = "multi_photo";
        } else {
            strLJIL = VideoPublishEditModelExtKt.LJIL(((ImagesPublishFragment) aLambdaS17S1100100_18.l1).BV());
        }
        creativeMobEvent.appendParam("content_type", strLJIL);
        String value = VideoSyncMob.VideoSyncParams.VIDEO_SYNCHRO_PLAN_STATUS.getValue();
        if (VideoSyncModel.INSTANCE.isOpenSync()) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam(value, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S1100100_18 aLambdaS17S1100100_18, Object obj) {
        int i;
        String strY50;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("shoot_way", ((OtherLogicComponent) aLambdaS17S1100100_18.l1).x0().getMobData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((OtherLogicComponent) aLambdaS17S1100100_18.l1).x0().getCreationId());
        creativeMobEvent.appendParam("leave_action", aLambdaS17S1100100_18.s0);
        OtherLogicComponent otherLogicComponent = (OtherLogicComponent) aLambdaS17S1100100_18.l1;
        C680160QfL c680160QfL = otherLogicComponent.c;
        KProperty<?>[] kPropertyArr = OtherLogicComponent.l;
        InterfaceC748890TJc interfaceC748890TJc = (InterfaceC748890TJc) c680160QfL.getValue(otherLogicComponent, kPropertyArr[2]);
        int i2 = 0;
        if (interfaceC748890TJc != null && interfaceC748890TJc.T70()) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_enter_cover", i);
        OtherLogicComponent otherLogicComponent2 = (OtherLogicComponent) aLambdaS17S1100100_18.l1;
        InterfaceC748890TJc interfaceC748890TJc2 = (InterfaceC748890TJc) otherLogicComponent2.c.getValue(otherLogicComponent2, kPropertyArr[2]);
        if (interfaceC748890TJc2 != null && interfaceC748890TJc2.eM()) {
            i2 = 1;
        }
        creativeMobEvent.appendParam("is_enter_preview", i2);
        creativeMobEvent.appendParam("is_content_modified", ((OtherLogicComponent) aLambdaS17S1100100_18.l1).i ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS17S1100100_18.j2);
        creativeMobEvent.appendParam("is_draft", ((OtherLogicComponent) aLambdaS17S1100100_18.l1).x0().getFromData().isFromDraft() ? 1 : 0);
        OtherLogicComponent otherLogicComponent3 = (OtherLogicComponent) aLambdaS17S1100100_18.l1;
        DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) otherLogicComponent3.d.getValue(otherLogicComponent3, kPropertyArr[3]);
        if (draftAndPublishApi != null) {
            strY50 = draftAndPublishApi.y50();
        } else {
            strY50 = null;
        }
        creativeMobEvent.appendParam("publish_action_trace_id", strY50);
        creativeMobEvent.appendParam("content_type", ((OtherLogicComponent) aLambdaS17S1100100_18.l1).x0().getMobData().getContentType());
        String value = VideoSyncMob.VideoSyncParams.VIDEO_SYNCHRO_PLAN_STATUS.getValue();
        if (VideoSyncModel.INSTANCE.isOpenSync()) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam(value, str);
        C0T70.LIZ(1, creativeMobEvent, "is_infini", C718210Rzc.LIZIZ(((OtherLogicComponent) aLambdaS17S1100100_18.l1).x0()));
        creativeMobEvent.appendParam("is_note", C718210Rzc.LIZJ(((OtherLogicComponent) aLambdaS17S1100100_18.l1).x0()) ? 1 : 0);
        NoteMobUtils.LIZJ(creativeMobEvent, ((OtherLogicComponent) aLambdaS17S1100100_18.l1).t0());
        creativeMobEvent.appendParam("is_edit_adjustment", ((OtherLogicComponent) aLambdaS17S1100100_18.l1).t0().nm() ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS17S1100100_18 r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS17S1100100_18.invoke$0(kotlin.jvm.internal.ALambdaS17S1100100_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1100100_18(OtherLogicComponent otherLogicComponent, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = otherLogicComponent;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1100100_18(ImagesPublishFragment imagesPublishFragment, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = imagesPublishFragment;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1100100_18(NewTemplateViewModel newTemplateViewModel, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = newTemplateViewModel;
        this.j2 = j;
        this.s0 = str;
    }
}
