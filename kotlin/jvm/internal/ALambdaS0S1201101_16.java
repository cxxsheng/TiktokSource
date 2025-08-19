package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.tools.infini.cutsame.helper.InfiniCutSameMobHelper;
import com.ss.android.ugc.gamora.editor.cutsame.helper.CutSameMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S1201101_16 extends Lambda implements Function1 {
    public final int $t;
    public float f5;
    public int i3;
    public long j4;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1201101_16 aLambdaS0S1201101_16, Object obj) {
        String creationId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EditContextModel editContextModel = ((InfiniCutSameMobHelper) aLambdaS0S1201101_16.l2).LIZ.getEditContextModel();
        String aiUploadEntrance = null;
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((InfiniCutSameMobHelper) aLambdaS0S1201101_16.l2).LIZ.getEditReportModel().getShootWay());
        MvThemeCreationData mvThemeCreationData = ((InfiniCutSameMobHelper) aLambdaS0S1201101_16.l2).LIZ.getMvThemeCreationData();
        if (mvThemeCreationData != null) {
            aiUploadEntrance = mvThemeCreationData.getAiUploadEntrance();
        }
        creativeMobEvent.appendParam("ai_upload_entrance", aiUploadEntrance);
        creativeMobEvent.appendParam("template_id", (Long) aLambdaS0S1201101_16.l1);
        creativeMobEvent.appendParam("template_size", Float.valueOf(aLambdaS0S1201101_16.f5));
        creativeMobEvent.appendParam("duration", aLambdaS0S1201101_16.j4);
        creativeMobEvent.appendParam("error_code", aLambdaS0S1201101_16.i3);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S1201101_16.s0);
        creativeMobEvent.appendParam("type", "change");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1201101_16 aLambdaS0S1201101_16, Object obj) {
        String creationId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EditContextModel editContextModel = ((CutSameMobHelper) aLambdaS0S1201101_16.l2).LIZ.getEditContextModel();
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CutSameMobHelper) aLambdaS0S1201101_16.l2).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("ai_upload_entrance", ((CutSameMobHelper) aLambdaS0S1201101_16.l2).LIZ.aiUploadEntrance);
        creativeMobEvent.appendParam("template_id", (Long) aLambdaS0S1201101_16.l1);
        creativeMobEvent.appendParam("template_size", Float.valueOf(aLambdaS0S1201101_16.f5));
        creativeMobEvent.appendParam("duration", aLambdaS0S1201101_16.j4);
        creativeMobEvent.appendParam("error_code", aLambdaS0S1201101_16.i3);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S1201101_16.s0);
        creativeMobEvent.appendParam("type", "change");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1201101_16(InfiniCutSameMobHelper infiniCutSameMobHelper, Long l, float f, long j, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = infiniCutSameMobHelper;
        this.l1 = l;
        this.f5 = f;
        this.j4 = j;
        this.i3 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1201101_16(CutSameMobHelper cutSameMobHelper, Long l, float f, long j, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = cutSameMobHelper;
        this.l1 = l;
        this.f5 = f;
        this.j4 = j;
        this.i3 = i;
        this.s0 = str;
    }
}
