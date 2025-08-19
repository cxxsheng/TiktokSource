package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.tools.infini.cutsame.helper.InfiniCutSameMonitorHelper;
import com.ss.android.ugc.gamora.editor.cutsame.helper.CutSameMonitorHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S0210101_16 extends Lambda implements Function1 {
    public final int $t;
    public float f4;
    public long j3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0210101_16 aLambdaS0S0210101_16, Object obj) {
        String aiUploadEntrance;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniCutSameMonitorHelper) aLambdaS0S0210101_16.l1).LIZ.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InfiniCutSameMonitorHelper) aLambdaS0S0210101_16.l1).LIZ.getEditReportModel().getShootWay());
        MvThemeCreationData mvThemeCreationData = ((InfiniCutSameMonitorHelper) aLambdaS0S0210101_16.l1).LIZ.getMvThemeCreationData();
        if (mvThemeCreationData != null) {
            aiUploadEntrance = mvThemeCreationData.getAiUploadEntrance();
        } else {
            aiUploadEntrance = null;
        }
        creativeMobEvent.appendParam("ai_upload_entrance", aiUploadEntrance);
        creativeMobEvent.appendParam("template_id", (Long) aLambdaS0S0210101_16.l0);
        creativeMobEvent.appendParam("template_size", Float.valueOf(aLambdaS0S0210101_16.f4));
        creativeMobEvent.appendParam("preload", aLambdaS0S0210101_16.z2 ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S0210101_16.j3);
        creativeMobEvent.appendParam("error_code", 0);
        creativeMobEvent.appendParam("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0210101_16 aLambdaS0S0210101_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CutSameMonitorHelper) aLambdaS0S0210101_16.l1).LIZ.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CutSameMonitorHelper) aLambdaS0S0210101_16.l1).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("ai_upload_entrance", ((CutSameMonitorHelper) aLambdaS0S0210101_16.l1).LIZ.aiUploadEntrance);
        creativeMobEvent.appendParam("template_id", (Long) aLambdaS0S0210101_16.l0);
        creativeMobEvent.appendParam("template_size", Float.valueOf(aLambdaS0S0210101_16.f4));
        creativeMobEvent.appendParam("preload", aLambdaS0S0210101_16.z2 ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S0210101_16.j3);
        creativeMobEvent.appendParam("error_code", 0);
        creativeMobEvent.appendParam("status", 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0210101_16(InfiniCutSameMonitorHelper infiniCutSameMonitorHelper, Long l, float f, boolean z, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniCutSameMonitorHelper;
        this.l0 = l;
        this.f4 = f;
        this.z2 = z;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0210101_16(CutSameMonitorHelper cutSameMonitorHelper, Long l, float f, boolean z, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = cutSameMonitorHelper;
        this.l0 = l;
        this.f4 = f;
        this.z2 = z;
        this.j3 = j;
    }
}
