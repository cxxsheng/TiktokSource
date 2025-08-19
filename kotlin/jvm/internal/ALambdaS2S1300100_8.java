package kotlin.jvm.internal;

import X.C0SF0;
import X.C0SJA;
import X.C722290SEu;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionRequestLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes54.dex */
public class ALambdaS2S1300100_8 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1300100_8 aLambdaS2S1300100_8, Object obj) {
        UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) obj;
        Intrinsics.checkNotNullParameter(uploadAuthKeyConfig, "uploadAuthKeyConfig");
        ((VoiceConversionRequestLogicComponent) aLambdaS2S1300100_8.l3).x0(new C722290SEu<>(12, aLambdaS2S1300100_8.s0, uploadAuthKeyConfig, (List) aLambdaS2S1300100_8.l2));
        C0SJA c0sja = C0SJA.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end fetchAuthKey.cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS2S1300100_8.j4);
        ToolsLogUtil.d(c0sja, StringBuilderCache.release(sb));
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS2S1300100_8.l1;
        Result.m1866constructorimpl(uploadAuthKeyConfig);
        cancellableContinuation.resumeWith(uploadAuthKeyConfig);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1300100_8 aLambdaS2S1300100_8, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((VoiceConversionRequestLogicComponent) aLambdaS2S1300100_8.l3).x0(new C722290SEu<>(22, aLambdaS2S1300100_8.s0, null, (List) aLambdaS2S1300100_8.l2));
        C0SJA c0sja = C0SJA.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end fetchAuthKey.cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS2S1300100_8.j4);
        ToolsLogUtil.d(c0sja, StringBuilderCache.release(sb));
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS2S1300100_8.l1;
        Result.m1866constructorimpl(null);
        cancellableContinuation.resumeWith(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S1300100_8 aLambdaS2S1300100_8, Object obj) {
        UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) obj;
        Intrinsics.checkNotNullParameter(uploadAuthKeyConfig, "uploadAuthKeyConfig");
        ((InfiniVoiceConversionRequestLogicComponent) aLambdaS2S1300100_8.l3).u0(new C722290SEu<>(12, aLambdaS2S1300100_8.s0, uploadAuthKeyConfig, (List) aLambdaS2S1300100_8.l2));
        C0SF0 c0sf0 = C0SF0.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end fetchAuthKey.cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS2S1300100_8.j4);
        c0sf0.LIZ(StringBuilderCache.release(sb));
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS2S1300100_8.l1;
        Result.m1866constructorimpl(uploadAuthKeyConfig);
        cancellableContinuation.resumeWith(uploadAuthKeyConfig);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S1300100_8 aLambdaS2S1300100_8, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniVoiceConversionRequestLogicComponent) aLambdaS2S1300100_8.l3).u0(new C722290SEu<>(22, aLambdaS2S1300100_8.s0, null, (List) aLambdaS2S1300100_8.l2));
        C0SF0 c0sf0 = C0SF0.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end fetchAuthKey.cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS2S1300100_8.j4);
        sb.append(' ');
        sb.append(it.getMessage());
        c0sf0.LJ(StringBuilderCache.release(sb));
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS2S1300100_8.l1;
        Result.m1866constructorimpl(null);
        cancellableContinuation.resumeWith(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS2S1300100_8) (LINE:100859915) kotlin.jvm.internal.ALambdaS2S1300100_8.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS2S1300100_8(InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent, InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent2, String str, List<String> list, long j, CancellableContinuation<? super UploadAuthKeyConfig> cancellableContinuation) {
        Object obj;
        super(1);
        this.$t = cancellableContinuation;
        this.l3 = infiniVoiceConversionRequestLogicComponent;
        this.s0 = infiniVoiceConversionRequestLogicComponent2;
        this.l2 = str;
        this.j4 = list;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS2S1300100_8) (LINE:100925451) kotlin.jvm.internal.ALambdaS2S1300100_8.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS2S1300100_8(VoiceConversionRequestLogicComponent voiceConversionRequestLogicComponent, VoiceConversionRequestLogicComponent voiceConversionRequestLogicComponent2, String str, List<String> list, long j, CancellableContinuation<? super UploadAuthKeyConfig> cancellableContinuation) {
        Object obj;
        super(1);
        this.$t = cancellableContinuation;
        this.l3 = voiceConversionRequestLogicComponent;
        this.s0 = voiceConversionRequestLogicComponent2;
        this.l2 = str;
        this.j4 = list;
        this.l1 = obj;
    }
}
