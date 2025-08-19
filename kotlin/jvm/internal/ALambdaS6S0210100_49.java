package kotlin.jvm.internal;

import X.C0CKT;
import X.C12M5;
import X.C1E4A;
import X.C2269521Dlb;
import X.C2577209wd;
import X.C936650aNA;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.SearchFingerprintResponse;
import com.bytedance.android.live.ktv.common.speech.LinkSpeechRecognizer;
import com.bytedance.android.live.ktv.common.speech.SpeechRecognizer;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.speech.speechengine.SpeechEngine;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class ALambdaS6S0210100_49 extends Lambda implements Function1 {
    public final int $t;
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS6S0210100_49 aLambdaS6S0210100_49, Object obj) {
        Integer numValueOf;
        List<C2577209wd> listLIZ = ((SearchFingerprintResponse) ((C12M5) obj).LIZJ).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover res size: ");
        if (listLIZ != null) {
            numValueOf = Integer.valueOf(listLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
        ((SpeechRecognizer) aLambdaS6S0210100_49.l1).LJIJJLI(listLIZ, aLambdaS6S0210100_49.j3, (byte[]) aLambdaS6S0210100_49.l0, aLambdaS6S0210100_49.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS6S0210100_49 aLambdaS6S0210100_49, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover searchFingerprint exception: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
        ((SpeechRecognizer) aLambdaS6S0210100_49.l1).LJJI.put("cover_error_code", "1001");
        ((SpeechRecognizer) aLambdaS6S0210100_49.l1).LJIILJJIL((byte[]) aLambdaS6S0210100_49.l0, aLambdaS6S0210100_49.j3, aLambdaS6S0210100_49.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS6S0210100_49 aLambdaS6S0210100_49, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fp searchFingerprint exception: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
        ((SpeechRecognizer) aLambdaS6S0210100_49.l1).LJJI.put("fp_error_code", "2001");
        ((SpeechRecognizer) aLambdaS6S0210100_49.l1).LJIILLIIL((byte[]) aLambdaS6S0210100_49.l0, aLambdaS6S0210100_49.j3, aLambdaS6S0210100_49.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0210100_49 aLambdaS6S0210100_49, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover searchFingerprint exception: ");
        sb.append(th.getMessage());
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(th);
        boolean z = aLambdaS6S0210100_49.z2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_verify", z);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.AILyricsRecognize, MultiTraceData$TraceEvent.LyricsRecognize, "cover_request", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        ((LinkSpeechRecognizer) aLambdaS6S0210100_49.l1).LJJIFFI.put("cover_error_code", "1001");
        LinkSpeechRecognizer linkSpeechRecognizer = (LinkSpeechRecognizer) aLambdaS6S0210100_49.l1;
        long j = aLambdaS6S0210100_49.j3;
        byte[] bArr = (byte[]) aLambdaS6S0210100_49.l0;
        if (!aLambdaS6S0210100_49.z2) {
            SpeechEngine speechEngine = linkSpeechRecognizer.LJFF;
            if (speechEngine != null) {
                linkSpeechRecognizer.LJIIL(j, speechEngine, false, bArr);
            }
        } else {
            linkSpeechRecognizer.LJIILJJIL(1, null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S0210100_49 aLambdaS6S0210100_49, Object obj) throws JSONException {
        C1E4A c1e4a;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fp searchFingerprint exception: ");
        sb.append(th.getMessage());
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(th);
        boolean z = aLambdaS6S0210100_49.z2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_verify", z);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.AILyricsRecognize, MultiTraceData$TraceEvent.LyricsRecognize, "fp_request", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        ((LinkSpeechRecognizer) aLambdaS6S0210100_49.l1).LJJIFFI.put("fp_error_code", "2001");
        LinkSpeechRecognizer linkSpeechRecognizer = (LinkSpeechRecognizer) aLambdaS6S0210100_49.l1;
        if (!aLambdaS6S0210100_49.z2 && (c1e4a = linkSpeechRecognizer.LJIILJJIL) != null) {
            Intrinsics.checkNotNull(c1e4a);
            linkSpeechRecognizer.LJIILLIIL(c1e4a);
        } else {
            linkSpeechRecognizer.LJIILJJIL(0, null, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS6S0210100_49 aLambdaS6S0210100_49, Object obj) {
        Integer numValueOf;
        List<C2577209wd> listLIZ = ((SearchFingerprintResponse) ((C12M5) obj).LIZJ).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fp res size: ");
        if (listLIZ != null) {
            numValueOf = Integer.valueOf(listLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", isVerity: ");
        sb.append(aLambdaS6S0210100_49.z2);
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
        ((SpeechRecognizer) aLambdaS6S0210100_49.l1).LJIL(listLIZ, aLambdaS6S0210100_49.j3, (byte[]) aLambdaS6S0210100_49.l0, aLambdaS6S0210100_49.z2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0210100_49 aLambdaS6S0210100_49, Object obj) throws JSONException {
        Integer numValueOf;
        boolean zLJIILL;
        String str;
        List<C2577209wd> listLIZ = ((SearchFingerprintResponse) ((C12M5) obj).LIZJ).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover res size: ");
        if (listLIZ != null) {
            numValueOf = Integer.valueOf(listLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
        LinkSpeechRecognizer linkSpeechRecognizer = (LinkSpeechRecognizer) aLambdaS6S0210100_49.l1;
        long j = aLambdaS6S0210100_49.j3;
        byte[] bArr = (byte[]) aLambdaS6S0210100_49.l0;
        boolean z = aLambdaS6S0210100_49.z2;
        linkSpeechRecognizer.getClass();
        if (listLIZ != null) {
            zLJIILL = linkSpeechRecognizer.LJIILL(listLIZ, j, 1, bArr);
            if (!zLJIILL) {
            }
            return Unit.INSTANCE;
        }
        zLJIILL = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cover response is null, invoke getSongInfoByFp, checkSuccess: ");
        sb2.append(zLJIILL);
        sb2.append(", isVerity: ");
        sb2.append(z);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb2));
        if (listLIZ == null) {
            C2269521Dlb.LIZ(0, 1002, "cover", "cover result is empty", "", z);
        }
        Map<String, String> map = linkSpeechRecognizer.LJJIFFI;
        if (listLIZ == null) {
            str = "1003";
        } else {
            str = "1002";
        }
        map.put("cover_error_code", str);
        if (!z) {
            SpeechEngine speechEngine = linkSpeechRecognizer.LJFF;
            if (speechEngine != null) {
                linkSpeechRecognizer.LJIIL(j, speechEngine, false, bArr);
            }
        } else {
            linkSpeechRecognizer.LJIILJJIL(1, null, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0210100_49 aLambdaS6S0210100_49, Object obj) throws JSONException {
        Integer numValueOf;
        boolean zLJIILL;
        String str;
        C1E4A c1e4a;
        List<C2577209wd> listLIZ = ((SearchFingerprintResponse) ((C12M5) obj).LIZJ).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fp res size: ");
        if (listLIZ != null) {
            numValueOf = Integer.valueOf(listLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", isVerity: ");
        sb.append(aLambdaS6S0210100_49.z2);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
        LinkSpeechRecognizer linkSpeechRecognizer = (LinkSpeechRecognizer) aLambdaS6S0210100_49.l1;
        long j = aLambdaS6S0210100_49.j3;
        byte[] bArr = (byte[]) aLambdaS6S0210100_49.l0;
        boolean z = aLambdaS6S0210100_49.z2;
        linkSpeechRecognizer.getClass();
        if (listLIZ != null) {
            zLJIILL = linkSpeechRecognizer.LJIILL(listLIZ, j, 0, bArr);
            if (!zLJIILL) {
            }
            return Unit.INSTANCE;
        }
        zLJIILL = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fp response is null, checkSuccess: ");
        sb2.append(zLJIILL);
        sb2.append(", isVerify: ");
        sb2.append(z);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb2));
        if (listLIZ == null) {
            C2269521Dlb.LIZ(0, 2002, "fp", "fp result is empty", "", z);
        }
        Map<String, String> map = linkSpeechRecognizer.LJJIFFI;
        if (listLIZ == null) {
            str = "2003";
        } else {
            str = "2002";
        }
        map.put("fp_error_code", str);
        if (!z && (c1e4a = linkSpeechRecognizer.LJIILJJIL) != null) {
            Intrinsics.checkNotNull(c1e4a);
            linkSpeechRecognizer.LJIILLIIL(c1e4a);
        } else {
            linkSpeechRecognizer.LJIILJJIL(0, null, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0210100_49(SpeechRecognizer speechRecognizer, long j, byte[] bArr, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = speechRecognizer;
        this.j3 = j;
        this.l0 = bArr;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0210100_49(LinkSpeechRecognizer linkSpeechRecognizer, long j, byte[] bArr, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = linkSpeechRecognizer;
        this.j3 = j;
        this.l0 = bArr;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0210100_49(boolean z, SpeechRecognizer speechRecognizer, long j, byte[] bArr, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = speechRecognizer;
        this.j3 = j;
        this.l0 = bArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0210100_49(boolean z, LinkSpeechRecognizer linkSpeechRecognizer, long j, byte[] bArr, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = linkSpeechRecognizer;
        this.j3 = j;
        this.l0 = bArr;
    }
}
