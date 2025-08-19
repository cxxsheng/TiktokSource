package kotlin.jvm.internal;

import X.C12M5;
import X.C1E4A;
import X.C1E4B;
import X.C2577209wd;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.SearchFingerprintResponse;
import com.bytedance.android.live.ktv.common.speech.LyricsRecognizer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.speech.speechengine.SpeechEngine;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS28S0300100_49 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S0300100_49 aLambdaS28S0300100_49, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fp searchFingerprint exception: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb));
        LyricsRecognizer lyricsRecognizer = (LyricsRecognizer) aLambdaS28S0300100_49.l2;
        SpeechEngine speechEngine = lyricsRecognizer.LIZJ;
        if (speechEngine != null) {
            lyricsRecognizer.LJII(aLambdaS28S0300100_49.j3, (C1E4B) aLambdaS28S0300100_49.l0, speechEngine, (byte[]) aLambdaS28S0300100_49.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0300100_49 aLambdaS28S0300100_49, Object obj) {
        Integer numValueOf;
        boolean zLJIIIIZZ;
        List<C2577209wd> listLIZ = ((SearchFingerprintResponse) ((C12M5) obj).LIZJ).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover res size: ");
        if (listLIZ != null) {
            numValueOf = Integer.valueOf(listLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb));
        LyricsRecognizer lyricsRecognizer = (LyricsRecognizer) aLambdaS28S0300100_49.l2;
        long j = aLambdaS28S0300100_49.j3;
        byte[] bArr = (byte[]) aLambdaS28S0300100_49.l1;
        C1E4B c1e4b = (C1E4B) aLambdaS28S0300100_49.l0;
        lyricsRecognizer.getClass();
        if (listLIZ != null) {
            zLJIIIIZZ = lyricsRecognizer.LJIIIIZZ(listLIZ, j, 1, bArr, c1e4b);
            if (!zLJIIIIZZ) {
            }
            return Unit.INSTANCE;
        }
        zLJIIIIZZ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cover response is null, invoke getSongInfoByCover, checkSuccess: ");
        sb2.append(zLJIIIIZZ);
        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb2));
        C1E4A c1e4a = lyricsRecognizer.LJIIL;
        if (c1e4a != null) {
            Intrinsics.checkNotNull(c1e4a);
            LyricsRecognizer.LJIIIZ(c1e4a, c1e4b);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0300100_49 aLambdaS28S0300100_49, Object obj) {
        Integer numValueOf;
        boolean zLJIIIIZZ;
        List<C2577209wd> listLIZ = ((SearchFingerprintResponse) ((C12M5) obj).LIZJ).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fp res size: ");
        if (listLIZ != null) {
            numValueOf = Integer.valueOf(listLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb));
        LyricsRecognizer lyricsRecognizer = (LyricsRecognizer) aLambdaS28S0300100_49.l2;
        long j = aLambdaS28S0300100_49.j3;
        byte[] bArr = (byte[]) aLambdaS28S0300100_49.l1;
        C1E4B c1e4b = (C1E4B) aLambdaS28S0300100_49.l0;
        lyricsRecognizer.getClass();
        if (listLIZ != null) {
            zLJIIIIZZ = lyricsRecognizer.LJIIIIZZ(listLIZ, j, 0, bArr, c1e4b);
            if (!zLJIIIIZZ) {
            }
            return Unit.INSTANCE;
        }
        zLJIIIIZZ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fp response is null, invoke getSongInfoByCover, checkSuccess: ");
        sb2.append(zLJIIIIZZ);
        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb2));
        SpeechEngine speechEngine = lyricsRecognizer.LIZJ;
        if (speechEngine != null) {
            lyricsRecognizer.LJII(j, c1e4b, speechEngine, bArr);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0300100_49(LyricsRecognizer lyricsRecognizer, long j, byte[] bArr, C1E4B c1e4b, int i) {
        super(1);
        this.$t = i;
        this.l2 = lyricsRecognizer;
        this.j3 = j;
        this.l1 = bArr;
        this.l0 = c1e4b;
    }
}
