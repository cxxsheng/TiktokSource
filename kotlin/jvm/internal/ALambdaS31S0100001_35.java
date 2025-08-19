package kotlin.jvm.internal;

import com.bytedance.alligator.tools.now.camera.audio.AudioRecordAnimView;
import com.ss.android.vesdk.VEListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* loaded from: classes30.dex */
public class ALambdaS31S0100001_35 extends Lambda implements Function0 {
    public final int $t;
    public float f1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0100001_35 aLambdaS31S0100001_35) {
        VEListener.VEEditorCompileListener vEEditorCompileListener = (VEListener.VEEditorCompileListener) aLambdaS31S0100001_35.l0;
        if (vEEditorCompileListener != null) {
            vEEditorCompileListener.onCompileProgress(aLambdaS31S0100001_35.f1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0100001_35 aLambdaS31S0100001_35) {
        float f;
        AudioRecordAnimView audioRecordAnimView = (AudioRecordAnimView) aLambdaS31S0100001_35.l0;
        if (audioRecordAnimView.a) {
            audioRecordAnimView.B = Math.max(aLambdaS31S0100001_35.f1, audioRecordAnimView.B);
            AudioRecordAnimView audioRecordAnimView2 = (AudioRecordAnimView) aLambdaS31S0100001_35.l0;
            int i = audioRecordAnimView2.H + 1;
            audioRecordAnimView2.H = i;
            if (i == audioRecordAnimView2.C) {
                float f2 = audioRecordAnimView2.r;
                float f3 = audioRecordAnimView2.s;
                float f4 = ((f2 - f3) * audioRecordAnimView2.B) + f3;
                audioRecordAnimView2.H = 0;
                audioRecordAnimView2.B = 0.0f;
                int size = audioRecordAnimView2.getVoiceWaveOnScreenHeightList().size();
                AudioRecordAnimView audioRecordAnimView3 = (AudioRecordAnimView) aLambdaS31S0100001_35.l0;
                if (size >= audioRecordAnimView3.w && audioRecordAnimView3.getVoiceWaveOnScreenHeightList().size() > 0) {
                    ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).getVoiceWaveOnScreenHeightList().remove(0);
                    ((ArrayList) ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).y).remove(0);
                    ((ArrayList) ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).z).remove(0);
                }
                ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).getVoiceWaveOnScreenHeightList().add(new Pair<>(Float.valueOf(((AudioRecordAnimView) aLambdaS31S0100001_35.l0).f5236t), Integer.valueOf((int) ((((AudioRecordAnimView) aLambdaS31S0100001_35.l0).f5236t / f4) * 255))));
                ((ArrayList) ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).y).add(Float.valueOf(f4));
                ((ArrayList) ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).z).add(Float.valueOf(0.0f));
                int size2 = ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).getVoiceWaveOnScreenHeightList().size() - 1;
                if (size2 == 0) {
                    AudioRecordAnimView audioRecordAnimView4 = (AudioRecordAnimView) aLambdaS31S0100001_35.l0;
                    ((ArrayList) audioRecordAnimView4.z).set(0, Float.valueOf(audioRecordAnimView4.k + audioRecordAnimView4.u));
                } else {
                    List<Float> list = ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).z;
                    ((ArrayList) list).set(size2, Float.valueOf(((Number) ((ArrayList) list).get(size2 - 1)).floatValue() + ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).x));
                }
            }
            AudioRecordAnimView audioRecordAnimView5 = (AudioRecordAnimView) aLambdaS31S0100001_35.l0;
            int size3 = audioRecordAnimView5.getVoiceWaveOnScreenHeightList().size();
            if (size3 > audioRecordAnimView5.v) {
                Iterator it = ((ArrayList) audioRecordAnimView5.z).iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ((ArrayList) audioRecordAnimView5.z).set(i2, Float.valueOf(((Number) next).floatValue() - (audioRecordAnimView5.x / audioRecordAnimView5.C)));
                    i2 = i3;
                }
                if (audioRecordAnimView5.f5234J && audioRecordAnimView5.M) {
                    audioRecordAnimView5.M = false;
                    audioRecordAnimView5.postInvalidate();
                }
            }
            int i4 = size3 - 1;
            Iterator<Integer> it2 = new IntRange(Math.max(i4 - (audioRecordAnimView5.C - 1), 0), i4).iterator();
            while (it2.hasNext()) {
                int iNextInt = ((IntIterator) it2).nextInt();
                float fFloatValue = ((Number) ((ArrayList) audioRecordAnimView5.y).get(iNextInt)).floatValue();
                float f5 = (((i4 - iNextInt) * 20 * audioRecordAnimView5.C) + (audioRecordAnimView5.H * 20)) * 2;
                if (f5 > 1000.0f) {
                    f = 1.0f;
                } else {
                    f = f5 / 1000;
                }
                double d = f - 1.0d;
                float f6 = audioRecordAnimView5.f5236t;
                float f7 = ((fFloatValue - f6) * ((((float) (d * d)) * ((float) (((r12 + 2.0f) * d) + 2.0f))) + 1)) + f6;
                int i5 = (int) ((f7 / fFloatValue) * 255);
                if (i5 > 255) {
                    i5 = 255;
                }
                audioRecordAnimView5.getVoiceWaveOnScreenHeightList().set(iNextInt, new Pair<>(Float.valueOf(f7), Integer.valueOf(i5)));
            }
            ((AudioRecordAnimView) aLambdaS31S0100001_35.l0).postInvalidate();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100001_35(AudioRecordAnimView audioRecordAnimView, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioRecordAnimView;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100001_35(VEListener.VEEditorCompileListener vEEditorCompileListener, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = vEEditorCompileListener;
        this.f1 = f;
    }
}
