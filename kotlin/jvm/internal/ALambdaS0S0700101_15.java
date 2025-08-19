package kotlin.jvm.internal;

import X.C0AZG;
import X.C0CKT;
import X.C0PQL;
import X.C12M5;
import X.C311420C2n;
import X.C648770PQa;
import X.C648800PQd;
import X.C656340Pi1;
import X.C936650aNA;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS0S0700101_15 extends Lambda implements Function1 {
    public final int $t;
    public float f8;
    public long j7;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0700101_15 aLambdaS0S0700101_15, Object obj) throws JSONException {
        Object objValueOf;
        String strLJIJJ;
        String strLJIJJ2;
        KtvMusic music;
        KtvMusic music2;
        KtvMusic music3;
        KtvMusic music4;
        C12M5 c12m5 = (C12M5) obj;
        MusicPanel musicPanel = (MusicPanel) ((Ref.ObjectRef) aLambdaS0S0700101_15.l1).element;
        String chorusId = String.valueOf(((Ref.LongRef) aLambdaS0S0700101_15.l0).element);
        C311420C2n.c.getClass();
        int iLIZIZ = C648770PQa.LIZIZ();
        int i = ((Ref.IntRef) aLambdaS0S0700101_15.l4).element;
        float f = ((Ref.FloatRef) aLambdaS0S0700101_15.l5).element;
        float f2 = aLambdaS0S0700101_15.f8;
        int i2 = ((C656340Pi1) aLambdaS0S0700101_15.l3).LJ + 1;
        String logId = c12m5.logId;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS0S0700101_15.j7;
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorus_id", chorusId);
        jSONObject.put("cur_chorus_role", String.valueOf(iLIZIZ));
        jSONObject.put("segment", i);
        jSONObject.put("single_segment_midi_score", String.valueOf(f));
        jSONObject.put("average_midi_score", String.valueOf(f2));
        jSONObject.put("cur_sentence_index", String.valueOf(i2));
        Object objValueOf2 = "0";
        if (musicPanel == null || (music4 = musicPanel.getMusic()) == null) {
            objValueOf = "0";
        } else {
            objValueOf = "0";
            objValueOf2 = Long.valueOf(music4.LJIILIIL());
        }
        jSONObject.put("music_id", objValueOf2);
        if (musicPanel == null || (music3 = musicPanel.getMusic()) == null || (strLJIJJ = music3.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        jSONObject.put("music_name", strLJIJJ);
        LinkMonitorData data = LinkMonitorData.ReportClientChorusInfoSuccess;
        Intrinsics.checkNotNullParameter(data, "data");
        C648800PQd.LIZ(jSONObject);
        C0CKT.LJJIFFI(data, LiveTracingMonitor.EventModule.KTV_CHORUS, jCurrentTimeMillis, logId, jSONObject, 32);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call success:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(jSONObject);
        C0AZG.LIZ("RTChorusFullLinkMonitor", StringBuilderCache.release(sb));
        MusicPanel musicPanel2 = (MusicPanel) ((Ref.ObjectRef) aLambdaS0S0700101_15.l1).element;
        String chorusId2 = String.valueOf(((Ref.LongRef) aLambdaS0S0700101_15.l0).element);
        int iLIZIZ2 = C648770PQa.LIZIZ();
        int i3 = ((Ref.IntRef) aLambdaS0S0700101_15.l4).element;
        float f3 = ((Ref.FloatRef) aLambdaS0S0700101_15.l5).element;
        float f4 = aLambdaS0S0700101_15.f8;
        int i4 = ((C656340Pi1) aLambdaS0S0700101_15.l3).LJ + 1;
        String logId2 = c12m5.logId;
        float f5 = ((Ref.FloatRef) aLambdaS0S0700101_15.l6).element;
        int i5 = ((Ref.IntRef) aLambdaS0S0700101_15.l2).element;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - aLambdaS0S0700101_15.j7;
        Intrinsics.checkNotNullParameter(chorusId2, "chorusId");
        Intrinsics.checkNotNullParameter(logId2, "logId");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("chorus_id", chorusId2);
        jSONObject2.put("cur_chorus_role", String.valueOf(iLIZIZ2));
        jSONObject2.put("segment", i3);
        jSONObject2.put("single_segment_midi_score", String.valueOf(f3));
        jSONObject2.put("average_midi_score", String.valueOf(f4));
        jSONObject2.put("cur_sentence_index", String.valueOf(i4));
        if (musicPanel2 != null && (music2 = musicPanel2.getMusic()) != null) {
            objValueOf = Long.valueOf(music2.LJIILIIL());
        }
        jSONObject2.put("music_id", objValueOf);
        if (musicPanel2 == null || (music = musicPanel2.getMusic()) == null || (strLJIJJ2 = music.LJIJJ()) == null) {
            strLJIJJ2 = "";
        }
        jSONObject2.put("music_name", strLJIJJ2);
        jSONObject2.put("logId", logId2);
        jSONObject2.put("volume", Float.valueOf(f5));
        jSONObject2.put("rtt", i5);
        jSONObject2.put("duration", jCurrentTimeMillis2);
        C0PQL.LJFF(jSONObject2);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusFlow, "ReportClientInfoSuccess", 0, null, jSONObject2, 88);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0700101_15 aLambdaS0S0700101_15, Object obj) throws JSONException {
        Object objValueOf;
        String strLJIJJ;
        String strLJIJJ2;
        KtvMusic music;
        KtvMusic music2;
        KtvMusic music3;
        KtvMusic music4;
        Throwable th = (Throwable) obj;
        MusicPanel musicPanel = (MusicPanel) ((Ref.ObjectRef) aLambdaS0S0700101_15.l1).element;
        String chorusId = String.valueOf(((Ref.LongRef) aLambdaS0S0700101_15.l0).element);
        C311420C2n.c.getClass();
        int iLIZIZ = C648770PQa.LIZIZ();
        int i = ((Ref.IntRef) aLambdaS0S0700101_15.l4).element;
        float f = ((Ref.FloatRef) aLambdaS0S0700101_15.l5).element;
        float f2 = aLambdaS0S0700101_15.f8;
        int i2 = ((C656340Pi1) aLambdaS0S0700101_15.l3).LJ + 1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS0S0700101_15.j7;
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorus_id", chorusId);
        jSONObject.put("cur_chorus_role", String.valueOf(iLIZIZ));
        jSONObject.put("segment", i);
        jSONObject.put("single_segment_midi_score", String.valueOf(f));
        jSONObject.put("average_midi_score", String.valueOf(f2));
        jSONObject.put("cur_sentence_index", String.valueOf(i2));
        Object objValueOf2 = "0";
        if (musicPanel == null || (music4 = musicPanel.getMusic()) == null) {
            objValueOf = "0";
        } else {
            objValueOf = Long.valueOf(music4.LJIILIIL());
        }
        jSONObject.put("music_id", objValueOf);
        if (musicPanel == null || (music3 = musicPanel.getMusic()) == null || (strLJIJJ = music3.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        jSONObject.put("music_name", strLJIJJ);
        LinkMonitorData data = LinkMonitorData.ReportClientChorusInfoFailed;
        Intrinsics.checkNotNullParameter(data, "data");
        C648800PQd.LIZ(jSONObject);
        C0CKT.LIZ.LJJ(data, LiveTracingMonitor.EventModule.KTV_CHORUS, jCurrentTimeMillis, th, jSONObject, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call fail:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(jSONObject);
        C0AZG.LIZ("RTChorusFullLinkMonitor", StringBuilderCache.release(sb));
        MusicPanel musicPanel2 = (MusicPanel) ((Ref.ObjectRef) aLambdaS0S0700101_15.l1).element;
        String chorusId2 = String.valueOf(((Ref.LongRef) aLambdaS0S0700101_15.l0).element);
        int iLIZIZ2 = C648770PQa.LIZIZ();
        int i3 = ((Ref.IntRef) aLambdaS0S0700101_15.l4).element;
        float f3 = ((Ref.FloatRef) aLambdaS0S0700101_15.l5).element;
        float f4 = aLambdaS0S0700101_15.f8;
        int i4 = ((C656340Pi1) aLambdaS0S0700101_15.l3).LJ + 1;
        float f5 = ((Ref.FloatRef) aLambdaS0S0700101_15.l6).element;
        int i5 = ((Ref.IntRef) aLambdaS0S0700101_15.l2).element;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - aLambdaS0S0700101_15.j7;
        Intrinsics.checkNotNullParameter(chorusId2, "chorusId");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("chorus_id", chorusId2);
        jSONObject2.put("cur_chorus_role", String.valueOf(iLIZIZ2));
        jSONObject2.put("segment", i3);
        jSONObject2.put("single_segment_midi_score", String.valueOf(f3));
        jSONObject2.put("average_midi_score", String.valueOf(f4));
        jSONObject2.put("cur_sentence_index", String.valueOf(i4));
        if (musicPanel2 != null && (music2 = musicPanel2.getMusic()) != null) {
            objValueOf2 = Long.valueOf(music2.LJIILIIL());
        }
        jSONObject2.put("music_id", objValueOf2);
        if (musicPanel2 == null || (music = musicPanel2.getMusic()) == null || (strLJIJJ2 = music.LJIJJ()) == null) {
            strLJIJJ2 = "";
        }
        jSONObject2.put("music_name", strLJIJJ2);
        jSONObject2.put("volume", Float.valueOf(f5));
        jSONObject2.put("rtt", i5);
        jSONObject2.put("duration", jCurrentTimeMillis2);
        C0CKT.LJJII(th, jSONObject2);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusFlow, "ReportClientInfoFailed", 0, null, jSONObject2, 88);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0011: IPUT (r11 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0700101_15) (LINE:167968785) kotlin.jvm.internal.ALambdaS0S0700101_15.l6 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0700101_15(Ref.ObjectRef objectRef, Ref.ObjectRef<MusicPanel> objectRef2, Ref.LongRef longRef, Ref.IntRef intRef, Ref.FloatRef floatRef, float f, C656340Pi1 c656340Pi1, long j, Ref.FloatRef floatRef2, Ref.IntRef intRef2) {
        Object obj;
        super(1);
        this.$t = intRef2;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l4 = longRef;
        this.l5 = intRef;
        this.f8 = floatRef;
        this.l3 = f;
        this.j7 = c656340Pi1;
        this.l6 = obj;
        this.l2 = floatRef2;
    }
}
