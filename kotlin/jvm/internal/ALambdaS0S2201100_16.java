package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.tools.infini.cutsame.helper.InfiniCutSameMonitorHelper;
import com.ss.android.ugc.gamora.editor.cutsame.helper.CutSameMonitorHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S2201100_16 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public long j5;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2201100_16 aLambdaS0S2201100_16, Object obj) {
        String aiUploadEntrance;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniCutSameMonitorHelper) aLambdaS0S2201100_16.l3).LIZ.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InfiniCutSameMonitorHelper) aLambdaS0S2201100_16.l3).LIZ.getEditReportModel().getShootWay());
        MvThemeCreationData mvThemeCreationData = ((InfiniCutSameMonitorHelper) aLambdaS0S2201100_16.l3).LIZ.getMvThemeCreationData();
        if (mvThemeCreationData != null) {
            aiUploadEntrance = mvThemeCreationData.getAiUploadEntrance();
        } else {
            aiUploadEntrance = null;
        }
        creativeMobEvent.appendParam("ai_upload_entrance", aiUploadEntrance);
        creativeMobEvent.appendParam("template_id", (Long) aLambdaS0S2201100_16.l2);
        creativeMobEvent.appendParam("preload", 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S2201100_16.j5);
        creativeMobEvent.appendParam("error_state", aLambdaS0S2201100_16.s1);
        int i = aLambdaS0S2201100_16.i4;
        if (i == 0) {
            i = -1;
        }
        creativeMobEvent.appendParam("error_code", i);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S2201100_16.s0);
        creativeMobEvent.appendParam("status", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2201100_16 aLambdaS0S2201100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CutSameMonitorHelper) aLambdaS0S2201100_16.l3).LIZ.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CutSameMonitorHelper) aLambdaS0S2201100_16.l3).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("ai_upload_entrance", ((CutSameMonitorHelper) aLambdaS0S2201100_16.l3).LIZ.aiUploadEntrance);
        creativeMobEvent.appendParam("template_id", (Long) aLambdaS0S2201100_16.l2);
        creativeMobEvent.appendParam("preload", 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S2201100_16.j5);
        creativeMobEvent.appendParam("error_state", aLambdaS0S2201100_16.s1);
        int i = aLambdaS0S2201100_16.i4;
        if (i == 0) {
            i = -1;
        }
        creativeMobEvent.appendParam("error_code", i);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S2201100_16.s0);
        creativeMobEvent.appendParam("status", 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2201100_16(CutSameMonitorHelper cutSameMonitorHelper, Long l, long j, String str, int i, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = cutSameMonitorHelper;
        this.l2 = l;
        this.j5 = j;
        this.s1 = str;
        this.i4 = i;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2201100_16(InfiniCutSameMonitorHelper infiniCutSameMonitorHelper, Long l, long j, String str, int i, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = infiniCutSameMonitorHelper;
        this.l2 = l;
        this.j5 = j;
        this.s1 = str;
        this.i4 = i;
        this.s0 = str2;
    }
}
