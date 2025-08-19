package kotlin.jvm.internal;

import X.C1878740ysf;
import com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerLogic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ALambdaS2S1111000_49 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1111000_49 aLambdaS2S1111000_49) {
        IFormatLiveAudioUiApi formatLiveAudioUIApi = ((FormatLiveAudioLogic) aLambdaS2S1111000_49.l1).getFormatLiveAudioUIApi();
        if (formatLiveAudioUIApi != null) {
            formatLiveAudioUIApi.onSpeechRecognize(aLambdaS2S1111000_49.s0, aLambdaS2S1111000_49.z2, aLambdaS2S1111000_49.i3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1111000_49 aLambdaS2S1111000_49) {
        FormatLiveVideoContentPlayerLogic formatLiveVideoContentPlayerLogic = (FormatLiveVideoContentPlayerLogic) aLambdaS2S1111000_49.l1;
        final String str = aLambdaS2S1111000_49.s0;
        final int i = aLambdaS2S1111000_49.i3;
        final boolean z = aLambdaS2S1111000_49.z2;
        formatLiveVideoContentPlayerLogic.setState(new Function1<C1878740ysf, C1878740ysf>() { // from class: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerLogic$updateBackground$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1878740ysf invoke(C1878740ysf c1878740ysf) {
                C1878740ysf setState = c1878740ysf;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return C1878740ysf.LIZ(setState, null, str, i, z, 1);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1111000_49(FormatLiveAudioLogic formatLiveAudioLogic, String str, boolean z, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = formatLiveAudioLogic;
        this.s0 = str;
        this.z2 = z;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1111000_49(FormatLiveVideoContentPlayerLogic formatLiveVideoContentPlayerLogic, String str, int i, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = formatLiveVideoContentPlayerLogic;
        this.s0 = str;
        this.i3 = i;
        this.z2 = z;
    }
}
