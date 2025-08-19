package kotlin.jvm.internal;

import X.C0T70;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS4S0110100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0110100_9 aLambdaS4S0110100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C0T70.LIZIZ(creativeMobEvent, "nle_string", ((NLEEditor) aLambdaS4S0110100_9.l0).toString(), !aLambdaS4S0110100_9.z1);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS4S0110100_9.j2);
        creativeMobEvent.appendParam("result", Boolean.valueOf(aLambdaS4S0110100_9.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0110100_9 aLambdaS4S0110100_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS4S0110100_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS4S0110100_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS4S0110100_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS4S0110100_9.l0));
        if (aLambdaS4S0110100_9.z1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_success", str);
        creativeMobEvent.appendParam("request_time", System.currentTimeMillis() - aLambdaS4S0110100_9.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0110100_9 aLambdaS4S0110100_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS4S0110100_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS4S0110100_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS4S0110100_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS4S0110100_9.l0));
        if (aLambdaS4S0110100_9.z1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_success", str);
        creativeMobEvent.appendParam("request_time", System.currentTimeMillis() - aLambdaS4S0110100_9.j2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0110100_9(CreationData creationData, boolean z, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.z1 = z;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0110100_9(NLEEditor nLEEditor, boolean z, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = nLEEditor;
        this.z1 = z;
        this.j2 = j;
    }
}
