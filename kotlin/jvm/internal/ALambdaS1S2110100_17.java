package kotlin.jvm.internal;

import X.C1785210wRo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS1S2110100_17 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2110100_17 aLambdaS1S2110100_17, Object obj) {
        String strLIZ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("success", !aLambdaS1S2110100_17.z3 ? 1 : 0);
        creativeMobEvent.appendParam("url", aLambdaS1S2110100_17.s1);
        creativeMobEvent.appendParam("alg_type", aLambdaS1S2110100_17.s0);
        Exception exc = (Exception) aLambdaS1S2110100_17.l2;
        if (exc == null) {
            strLIZ = "";
        } else {
            strLIZ = C1785210wRo.LIZ(exc);
        }
        creativeMobEvent.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, strLIZ);
        long j = aLambdaS1S2110100_17.j4;
        if (j > 0) {
            creativeMobEvent.appendParam("file_size", j);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2110100_17 aLambdaS1S2110100_17, Object obj) {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_success", aLambdaS1S2110100_17.z3 ? 1 : 0);
        creativeMobEvent.appendParam("extract_cover_type", aLambdaS1S2110100_17.s1);
        creativeMobEvent.appendParam("time", aLambdaS1S2110100_17.j4);
        creativeMobEvent.appendParam("error_msg", aLambdaS1S2110100_17.s0);
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS1S2110100_17.l2));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS1S2110100_17.l2));
        creativeMobEvent.appendParam("enter_from", VideoPublishEditModelExtKt.LJJIIZI((VideoPublishEditModel) aLambdaS1S2110100_17.l2));
        if (!VideoPublishEditModelExtKt.LJLIL((VideoPublishEditModel) aLambdaS1S2110100_17.l2) && !((VideoPublishEditModel) aLambdaS1S2110100_17.l2).isMultiVideoEditNoPhoto()) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_other_tyope", i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2110100_17(boolean z, String str, long j, String str2, VideoPublishEditModel videoPublishEditModel, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.s1 = str;
        this.j4 = j;
        this.s0 = str2;
        this.l2 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2110100_17(boolean z, String str, String str2, Exception exc, long j, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = exc;
        this.j4 = j;
    }
}
