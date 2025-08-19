package kotlin.jvm.internal;

import X.C0PYR;
import X.C1E4A;
import com.bytedance.android.live.ktv.common.speech.LinkSpeechRecognizer;
import com.bytedance.android.live.ktv.common.speech.SpeechRecognizer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes46.dex */
public class ALambdaS1S0402100_49 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public int i5;
    public long j6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0402100_49 aLambdaS1S0402100_49, Object obj) {
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS1S0402100_49.l0;
        long j = longRef.element + aLambdaS1S0402100_49.j6;
        longRef.element = j;
        C0PYR c0pyr = ((LinkSpeechRecognizer) aLambdaS1S0402100_49.l3).LJIILIIL;
        if (c0pyr != null) {
            c0pyr.LJI(j);
        }
        long j2 = ((Ref.LongRef) aLambdaS1S0402100_49.l0).element;
        if (j2 - ((Ref.LongRef) aLambdaS1S0402100_49.l2).element > aLambdaS1S0402100_49.i4) {
            ((LinkSpeechRecognizer) aLambdaS1S0402100_49.l3).LJIIZILJ((C1E4A) aLambdaS1S0402100_49.l1, j2, 1);
            ((Ref.LongRef) aLambdaS1S0402100_49.l2).element = ((Ref.LongRef) aLambdaS1S0402100_49.l0).element;
        }
        if (((Ref.LongRef) aLambdaS1S0402100_49.l0).element >= aLambdaS1S0402100_49.i5) {
            ((LinkSpeechRecognizer) aLambdaS1S0402100_49.l3).LJIILIIL();
            ((LinkSpeechRecognizer) aLambdaS1S0402100_49.l3).LJIIZILJ(null, 0L, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0402100_49 aLambdaS1S0402100_49, Object obj) throws JSONException {
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS1S0402100_49.l0;
        long j = longRef.element + aLambdaS1S0402100_49.j6;
        longRef.element = j;
        C0PYR c0pyr = ((SpeechRecognizer) aLambdaS1S0402100_49.l3).LJIIL;
        if (c0pyr != null) {
            c0pyr.LJI(j);
        }
        long j2 = ((Ref.LongRef) aLambdaS1S0402100_49.l0).element;
        if (j2 - ((Ref.LongRef) aLambdaS1S0402100_49.l2).element > aLambdaS1S0402100_49.i4) {
            ((SpeechRecognizer) aLambdaS1S0402100_49.l3).LJJIFFI((C1E4A) aLambdaS1S0402100_49.l1, j2, 1);
            ((Ref.LongRef) aLambdaS1S0402100_49.l2).element = ((Ref.LongRef) aLambdaS1S0402100_49.l0).element;
        }
        if (((Ref.LongRef) aLambdaS1S0402100_49.l0).element >= aLambdaS1S0402100_49.i5) {
            ((SpeechRecognizer) aLambdaS1S0402100_49.l3).LJIIZILJ();
            ((SpeechRecognizer) aLambdaS1S0402100_49.l3).LJJIFFI(null, 0L, 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0402100_49(Ref.LongRef longRef, long j, SpeechRecognizer speechRecognizer, Ref.LongRef longRef2, int i, C1E4A c1e4a, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = longRef;
        this.j6 = j;
        this.l3 = speechRecognizer;
        this.l2 = longRef2;
        this.i4 = i;
        this.l1 = c1e4a;
        this.i5 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0402100_49(Ref.LongRef longRef, long j, LinkSpeechRecognizer linkSpeechRecognizer, Ref.LongRef longRef2, int i, C1E4A c1e4a, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = longRef;
        this.j6 = j;
        this.l3 = linkSpeechRecognizer;
        this.l2 = longRef2;
        this.i4 = i;
        this.l1 = c1e4a;
        this.i5 = i2;
    }
}
