package kotlin.jvm.internal;

import X.C0S1H;
import X.C2200071Aws;
import X.C717570Rya;
import X.C717580Ryb;
import X.C724450SNc;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import com.ss.android.ugc.aweme.privewedit.adapter.ImagesEditPagerSceneAdapter;
import com.ss.ugc.android.editor.components.base.EditorPlayground;
import com.ss.ugc.android.editor.track.TrackPanel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS109S0201000_17 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS109S0201000_17 aLambdaS109S0201000_17) {
        ((ImagesEditPagerSceneAdapter) aLambdaS109S0201000_17.l1).d.invoke(Integer.valueOf(aLambdaS109S0201000_17.i2), (PreviewImageItemScene) aLambdaS109S0201000_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS109S0201000_17 aLambdaS109S0201000_17) {
        if (!((Ref.BooleanRef) aLambdaS109S0201000_17.l0).element) {
            C2200071Aws c2200071AwsZ0 = ((C717570Rya) aLambdaS109S0201000_17.l1).z0();
            Intrinsics.checkNotNull(c2200071AwsZ0);
            c2200071AwsZ0.LIZJ(true, false);
            C0S1H c0s1hE0 = ((C717570Rya) aLambdaS109S0201000_17.l1).E0();
            Intrinsics.checkNotNull(c0s1hE0);
            c0s1hE0.setBackgroundColor(aLambdaS109S0201000_17.i2);
        } else {
            ((C717570Rya) aLambdaS109S0201000_17.l1).tc(true, false, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS109S0201000_17 aLambdaS109S0201000_17) {
        if (!((Ref.BooleanRef) aLambdaS109S0201000_17.l0).element) {
            C2200071Aws c2200071AwsZ0 = ((C717580Ryb) aLambdaS109S0201000_17.l1).z0();
            Intrinsics.checkNotNull(c2200071AwsZ0);
            c2200071AwsZ0.LIZJ(true, false);
            C0S1H c0s1hE0 = ((C717580Ryb) aLambdaS109S0201000_17.l1).E0();
            Intrinsics.checkNotNull(c0s1hE0);
            c0s1hE0.setBackgroundColor(aLambdaS109S0201000_17.i2);
        } else {
            ((C717580Ryb) aLambdaS109S0201000_17.l1).tc(true, false, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS109S0201000_17 aLambdaS109S0201000_17) {
        long jLIZIZ;
        if (aLambdaS109S0201000_17.i2 == 0) {
            jLIZIZ = ((NLETrackSlot) aLambdaS109S0201000_17.l0).LJIIJJI() + 1000;
        } else {
            jLIZIZ = ((NLETrackSlot) aLambdaS109S0201000_17.l0).LIZIZ() - 1000;
        }
        TrackPanel trackPanel = ((EditorPlayground) aLambdaS109S0201000_17.l1).d;
        if (trackPanel != null) {
            trackPanel.K3(new C724450SNc(jLIZIZ, false, false), false, true);
        }
        long j = jLIZIZ / 1000;
        ((EditorPlayground) aLambdaS109S0201000_17.l1).LIZ().getPlayer().seek(j);
        ((EditorPlayground) aLambdaS109S0201000_17.l1).LJFF(Long.valueOf(j), 0L);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0201000_17(ImagesEditPagerSceneAdapter imagesEditPagerSceneAdapter, int i, PreviewImageItemScene previewImageItemScene, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = imagesEditPagerSceneAdapter;
        this.i2 = i;
        this.l0 = previewImageItemScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0201000_17(Ref.BooleanRef booleanRef, C717570Rya c717570Rya, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = booleanRef;
        this.l1 = c717570Rya;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0201000_17(Ref.BooleanRef booleanRef, C717580Ryb c717580Ryb, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = booleanRef;
        this.l1 = c717580Ryb;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0201000_17(int i, NLETrackSlot nLETrackSlot, EditorPlayground editorPlayground, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l0 = nLETrackSlot;
        this.l1 = editorPlayground;
    }
}
