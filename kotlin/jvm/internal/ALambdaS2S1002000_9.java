package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS2S1002000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1002000_9 aLambdaS2S1002000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("draft_cnt", aLambdaS2S1002000_9.i1);
        creativeMobEvent.appendParam("enter_method", aLambdaS2S1002000_9.s0);
        creativeMobEvent.appendParam("notification_type", aLambdaS2S1002000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1002000_9 aLambdaS2S1002000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setFileUri(aLambdaS2S1002000_9.s0);
        clip.setFileUrl(aLambdaS2S1002000_9.s0);
        clip.setFastImport(true);
        clip.setDuration(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        clip.setEndTime(clip.getDuration());
        clip.setOriginWidth(aLambdaS2S1002000_9.i2);
        clip.setOriginHeight(aLambdaS2S1002000_9.i1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1002000_9(String str, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.s0 = str;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1002000_9(int i, String str, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.s0 = str;
        this.i2 = i2;
    }
}
