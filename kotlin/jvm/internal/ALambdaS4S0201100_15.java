package kotlin.jvm.internal;

import X.C0CKT;
import X.C0PQL;
import X.C0PYR;
import X.C0QAO;
import X.C1428350nAE;
import X.C671380QEz;
import X.C936650aNA;
import X.C941030aUE;
import com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.speech.AudienceLyricsRecognizer;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS4S0201100_15 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0201100_15 aLambdaS4S0201100_15, Object obj) {
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS4S0201100_15.l0;
        long j = longRef.element + aLambdaS4S0201100_15.j3;
        longRef.element = j;
        AudienceLyricsRecognizer audienceLyricsRecognizer = (AudienceLyricsRecognizer) aLambdaS4S0201100_15.l1;
        audienceLyricsRecognizer.LJII = j;
        C0PYR c0pyr = audienceLyricsRecognizer.LIZ;
        if (c0pyr != null) {
            c0pyr.LJI(j);
        }
        if (((Ref.LongRef) aLambdaS4S0201100_15.l0).element >= aLambdaS4S0201100_15.i2) {
            ((AudienceLyricsRecognizer) aLambdaS4S0201100_15.l1).LIZ();
            AudienceLyricsRecognizer audienceLyricsRecognizer2 = (AudienceLyricsRecognizer) aLambdaS4S0201100_15.l1;
            audienceLyricsRecognizer2.LJFF = null;
            audienceLyricsRecognizer2.LJII = 0L;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0201100_15 aLambdaS4S0201100_15, Object obj) {
        List<IVoiceLiveTheme> list;
        boolean z;
        C941030aUE c941030aUE = (C941030aUE) obj;
        C0QAO c0qao = (C0QAO) c941030aUE.data;
        if (c0qao != null) {
            list = c0qao.LIZ;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ALogger.e("[VideoTalk]VoiceLiveThemeManager", "theme list is empty");
            C671380QEz.LIZLLL(new Exception("theme list is empty"), false);
        } else {
            C0QAO c0qao2 = (C0QAO) c941030aUE.data;
            if (c0qao2 != null) {
                int i = aLambdaS4S0201100_15.i2;
                long j = aLambdaS4S0201100_15.j3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestThemeList.success.bgType:");
                sb.append(i);
                sb.append(",roomId:");
                sb.append(j);
                sb.append(",preChoice:");
                sb.append(c0qao2.LIZJ);
                sb.append(",ugc:");
                sb.append(c0qao2.LIZIZ);
                sb.append(",imgType:");
                sb.append(c0qao2.LJ);
                sb.append(",animType:");
                sb.append(c0qao2.LIZLLL);
                sb.append(",list:");
                sb.append(c0qao2.LIZ);
                ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
            }
            VoiceLiveThemeManager voiceLiveThemeManager = (VoiceLiveThemeManager) aLambdaS4S0201100_15.l1;
            T data = c941030aUE.data;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            voiceLiveThemeManager.LJJII((C0QAO) data, aLambdaS4S0201100_15.i2);
            Function2 function2 = (Function2) aLambdaS4S0201100_15.l0;
            if (function2 != null) {
                function2.invoke(((C0QAO) c941030aUE.data).LIZ, Boolean.TRUE);
            }
            C671380QEz.LIZLLL(null, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0201100_15 aLambdaS4S0201100_15, Object obj) throws JSONException {
        Long lValueOf;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNull(throwable);
        ToastUtil.centerToast(C1428350nAE.LIZIZ(throwable));
        int i = aLambdaS4S0201100_15.i2;
        long j = aLambdaS4S0201100_15.j3;
        MusicPanel musicPanel = (MusicPanel) ((Ref.ObjectRef) aLambdaS4S0201100_15.l0).element;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("leaveType", String.valueOf(i));
        jSONObject.put("chorusId", String.valueOf(j));
        if (musicPanel != null) {
            jSONObject.put("music_name", musicPanel.getMusic().getTitle());
            jSONObject.put("music_id", musicPanel.getMusic().LJIILIIL());
            InteractiveSongUserInfo topUser = musicPanel.getTopUser();
            if (topUser != null) {
                lValueOf = Long.valueOf(topUser.getId());
            } else {
                lValueOf = null;
            }
            jSONObject.put("order_user_id", String.valueOf(lValueOf));
        }
        C0CKT.LJJII(throwable, jSONObject);
        C0PQL.LJFF(jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.LeaveChorus, "LeaveChorusFailed", 0, null, jSONObject, 88);
        ((RealTimeChorusViewModel) aLambdaS4S0201100_15.l1).o = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS4S0201100_15) (LINE:84017152) kotlin.jvm.internal.ALambdaS4S0201100_15.$t int, block:B:2:0x0000 */
    public ALambdaS4S0201100_15(VoiceLiveThemeManager voiceLiveThemeManager, VoiceLiveThemeManager voiceLiveThemeManager2, int i, Function2<? super List<? extends IVoiceLiveTheme>, ? super Boolean, Unit> function2, long j) {
        int i2;
        super(1);
        this.$t = i2;
        this.l1 = voiceLiveThemeManager;
        this.i2 = voiceLiveThemeManager2;
        this.l0 = i;
        this.j3 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0201100_15(Ref.LongRef longRef, long j, AudienceLyricsRecognizer audienceLyricsRecognizer, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = longRef;
        this.j3 = j;
        this.l1 = audienceLyricsRecognizer;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS4S0201100_15) (LINE:84148231) kotlin.jvm.internal.ALambdaS4S0201100_15.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS4S0201100_15(int i, int i2, long j, Ref.ObjectRef<MusicPanel> objectRef, RealTimeChorusViewModel realTimeChorusViewModel) {
        Object obj;
        super(1);
        this.$t = realTimeChorusViewModel;
        this.i2 = i;
        this.j3 = i2;
        this.l0 = obj;
        this.l1 = objectRef;
    }
}
