package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneMobUtils;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneResponse;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS12S1000100_48 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1000100_48 aLambdaS12S1000100_48, Object obj) {
        Throwable th = (Throwable) obj;
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        long j = aLambdaS12S1000100_48.j1;
        String str = aLambdaS12S1000100_48.s0;
        String message = th.getMessage();
        if (message == null && (message = th.getMessage()) == null) {
            message = "";
        }
        VoiceCloneMobUtils.LJIIIIZZ(1, j, -1, "sami", str, message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1000100_48 aLambdaS12S1000100_48, Object obj) {
        VoiceCloneResponse voiceCloneResponse = (VoiceCloneResponse) obj;
        if (voiceCloneResponse.status_code == 0) {
            Lazy lazy = VoiceCloneMobUtils.LIZ;
            VoiceCloneMobUtils.LJIIIIZZ(0, aLambdaS12S1000100_48.j1, -1, "sami", aLambdaS12S1000100_48.s0, "");
        } else {
            Lazy lazy2 = VoiceCloneMobUtils.LIZ;
            long j = aLambdaS12S1000100_48.j1;
            String str = aLambdaS12S1000100_48.s0;
            String str2 = voiceCloneResponse.message;
            if (str2 == null && (str2 = voiceCloneResponse.status_msg) == null) {
                str2 = "";
            }
            VoiceCloneMobUtils.LJIIIIZZ(1, j, voiceCloneResponse.error_code, "sami", str, str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1000100_48(long j, String str, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.s0 = str;
    }
}
