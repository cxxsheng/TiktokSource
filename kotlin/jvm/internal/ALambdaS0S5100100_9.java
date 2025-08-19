package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S5100100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j6;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S5100100_9 aLambdaS0S5100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String shootWay = ((InfiniSlideSlipBottomStickerComponent) aLambdaS0S5100100_9.l5).getCreationData().getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("prop_id", aLambdaS0S5100100_9.s4);
        String creationId = ((InfiniSlideSlipBottomStickerComponent) aLambdaS0S5100100_9.l5).getCreationData().getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        creativeMobEvent.appendParam("creation_id", str);
        creativeMobEvent.appendParam("duration", String.valueOf(aLambdaS0S5100100_9.j6));
        creativeMobEvent.appendParam("is_success", aLambdaS0S5100100_9.s2);
        creativeMobEvent.appendParam("is_unusable", aLambdaS0S5100100_9.s3);
        creativeMobEvent.appendParam("is_default_prop", aLambdaS0S5100100_9.s1);
        creativeMobEvent.appendParam(BgAudioManagerClient.API_CALLBACK_ERRMSG, aLambdaS0S5100100_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S5100100_9 aLambdaS0S5100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String shootWay = ((CreationData) aLambdaS0S5100100_9.l5).getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("prop_id", aLambdaS0S5100100_9.s4);
        String creationId = ((CreationData) aLambdaS0S5100100_9.l5).getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        creativeMobEvent.appendParam("creation_id", str);
        creativeMobEvent.appendParam("duration", String.valueOf(aLambdaS0S5100100_9.j6));
        creativeMobEvent.appendParam("is_success", aLambdaS0S5100100_9.s2);
        creativeMobEvent.appendParam("is_unusable", aLambdaS0S5100100_9.s3);
        creativeMobEvent.appendParam("is_default_prop", aLambdaS0S5100100_9.s1);
        creativeMobEvent.appendParam(BgAudioManagerClient.API_CALLBACK_ERRMSG, aLambdaS0S5100100_9.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5100100_9(CreationData creationData, String str, long j, String str2, String str3, String str4, String str5, int i) {
        super(1);
        this.$t = i;
        this.l5 = creationData;
        this.s4 = str;
        this.j6 = j;
        this.s2 = str2;
        this.s3 = str3;
        this.s1 = str4;
        this.s0 = str5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5100100_9(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, String str, long j, String str2, String str3, String str4, String str5, int i) {
        super(1);
        this.$t = i;
        this.l5 = infiniSlideSlipBottomStickerComponent;
        this.s4 = str;
        this.j6 = j;
        this.s2 = str2;
        this.s3 = str3;
        this.s1 = str4;
        this.s0 = str5;
    }
}
