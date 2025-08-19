package kotlin.jvm.internal;

import X.C0R30;
import X.C712410RqG;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.ss.android.ugc.gamora.editor.cutmusic.EditMusicCutState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS0S0020000_17 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0020000_17 aLambdaS0S0020000_17, Object obj) {
        EditMusicCutState setState = (EditMusicCutState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.musicWaveData, aLambdaS0S0020000_17.z0, aLambdaS0S0020000_17.z1, setState.videoLength, setState.enterFromChooseMusicCut, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0020000_17 aLambdaS0S0020000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        INLEMediaSettings iNLEMediaSettingsLJFF = editorPro.LIZIZ.LJFF();
        if (aLambdaS0S0020000_17.z0) {
            iNLEMediaSettingsLJFF.LJJJJJ(aLambdaS0S0020000_17.z1);
        } else {
            iNLEMediaSettingsLJFF.LJLLLLLL(aLambdaS0S0020000_17.z1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0020000_17(boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
        this.z1 = z2;
    }
}
