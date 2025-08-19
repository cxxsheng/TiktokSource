package kotlin.jvm.internal;

import X.C14IW;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.mediapublic.DefaultNLEMultiEditorPlayer;
import com.bytedance.ies.nle.mediapublic.DefaultNLESingleEditorPlayer;
import com.bytedance.ies.nleeditor.NLE;
import com.ss.android.ugc.aweme.music.core.player.AsyncTTMusicPlayer;
import com.ss.android.ugc.aweme.music.core.player.TTMusicPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS137S0201000_53 extends Lambda implements Function0 {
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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS137S0201000_53 aLambdaS137S0201000_53) {
        DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer = (DefaultNLEMultiEditorPlayer) aLambdaS137S0201000_53.l1;
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = (INLEMultiEditorDataSourceAdapter) aLambdaS137S0201000_53.l0;
        int i = aLambdaS137S0201000_53.i2;
        defaultNLEMultiEditorPlayer.getClass();
        int i2 = i + 1;
        if (i2 >= iNLEMultiEditorDataSourceAdapter.LIZIZ()) {
            i2 = 0;
        }
        defaultNLEMultiEditorPlayer.LJIIJ(iNLEMultiEditorDataSourceAdapter, i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS137S0201000_53 aLambdaS137S0201000_53) {
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = ((DefaultNLEMultiEditorPlayer) aLambdaS137S0201000_53.l1).LIZIZ;
        if (iNLEMultiEditorInfoListener != null) {
            iNLEMultiEditorInfoListener.LIZ(aLambdaS137S0201000_53.i2, (INLEPurePlayer) aLambdaS137S0201000_53.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS137S0201000_53 aLambdaS137S0201000_53) {
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = ((DefaultNLEMultiEditorPlayer) aLambdaS137S0201000_53.l1).LIZIZ;
        if (iNLEMultiEditorInfoListener != null) {
            iNLEMultiEditorInfoListener.LJFF(aLambdaS137S0201000_53.i2, (INLEPurePlayer) aLambdaS137S0201000_53.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS137S0201000_53 aLambdaS137S0201000_53) {
        TTMusicPlayer tTMusicPlayer = ((AsyncTTMusicPlayer) aLambdaS137S0201000_53.l1).LIZ;
        if (tTMusicPlayer != null) {
            tTMusicPlayer.LJIIIZ(aLambdaS137S0201000_53.i2, (C14IW) aLambdaS137S0201000_53.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS137S0201000_53 aLambdaS137S0201000_53) {
        NLE nle = NLE.LIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: single ins loop none, callback onPlayerEnd.");
        }
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = ((DefaultNLESingleEditorPlayer) aLambdaS137S0201000_53.l1).LIZLLL;
        if (iNLEMultiEditorInfoListener != null) {
            iNLEMultiEditorInfoListener.LIZIZ(aLambdaS137S0201000_53.i2, (INLEPurePlayer) aLambdaS137S0201000_53.l0, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS137S0201000_53 aLambdaS137S0201000_53) {
        DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer = (DefaultNLEMultiEditorPlayer) aLambdaS137S0201000_53.l1;
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = (INLEMultiEditorDataSourceAdapter) aLambdaS137S0201000_53.l0;
        int i = aLambdaS137S0201000_53.i2;
        if (i != defaultNLEMultiEditorPlayer.LIZJ.get()) {
            INLEPlayer iNLEPlayerLIZ = iNLEMultiEditorDataSourceAdapter.LIZ(i);
            synchronized (iNLEPlayerLIZ) {
                if (i != defaultNLEMultiEditorPlayer.LIZJ.get()) {
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: recycleEngine ", Integer.valueOf(i)));
                    }
                    iNLEPlayerLIZ.LLILZ();
                    INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = defaultNLEMultiEditorPlayer.LIZIZ;
                    if (iNLEMultiEditorInfoListener != null) {
                        iNLEMultiEditorInfoListener.LIZJ(i, iNLEPlayerLIZ);
                    }
                    defaultNLEMultiEditorPlayer.LJ.remove(Integer.valueOf(i));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS137S0201000_53 aLambdaS137S0201000_53) {
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = ((DefaultNLEMultiEditorPlayer) aLambdaS137S0201000_53.l1).LIZIZ;
        if (iNLEMultiEditorInfoListener != null) {
            iNLEMultiEditorInfoListener.LIZIZ(aLambdaS137S0201000_53.i2, (INLEPurePlayer) aLambdaS137S0201000_53.l0, true);
        }
        NLE nle = NLE.LIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: loop single, reset player");
        }
        ((INLEPurePlayer) aLambdaS137S0201000_53.l0).seekTime(0L);
        ((INLEPurePlayer) aLambdaS137S0201000_53.l0).play();
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener2 = ((DefaultNLEMultiEditorPlayer) aLambdaS137S0201000_53.l1).LIZIZ;
        if (iNLEMultiEditorInfoListener2 != null) {
            iNLEMultiEditorInfoListener2.LIZLLL(aLambdaS137S0201000_53.i2, (INLEPurePlayer) aLambdaS137S0201000_53.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS137S0201000_53 aLambdaS137S0201000_53) {
        NLE nle = NLE.LIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: single ins loop single.");
        }
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = ((DefaultNLESingleEditorPlayer) aLambdaS137S0201000_53.l1).LIZLLL;
        if (iNLEMultiEditorInfoListener != null) {
            iNLEMultiEditorInfoListener.LIZIZ(aLambdaS137S0201000_53.i2, (INLEPurePlayer) aLambdaS137S0201000_53.l0, true);
        }
        ((INLEPurePlayer) aLambdaS137S0201000_53.l0).seekTime(0L);
        ((INLEPurePlayer) aLambdaS137S0201000_53.l0).play();
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener2 = ((DefaultNLESingleEditorPlayer) aLambdaS137S0201000_53.l1).LIZLLL;
        if (iNLEMultiEditorInfoListener2 != null) {
            iNLEMultiEditorInfoListener2.LIZLLL(aLambdaS137S0201000_53.i2, (INLEPurePlayer) aLambdaS137S0201000_53.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0201000_53(DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer, int i, INLEPurePlayer iNLEPurePlayer, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = defaultNLEMultiEditorPlayer;
        this.i2 = i;
        this.l0 = iNLEPurePlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0201000_53(DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayer, int i, INLEPurePlayer iNLEPurePlayer, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = defaultNLESingleEditorPlayer;
        this.i2 = i;
        this.l0 = iNLEPurePlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0201000_53(DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer, INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = defaultNLEMultiEditorPlayer;
        this.l0 = iNLEMultiEditorDataSourceAdapter;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0201000_53(AsyncTTMusicPlayer asyncTTMusicPlayer, int i, C14IW c14iw, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = asyncTTMusicPlayer;
        this.i2 = i;
        this.l0 = c14iw;
    }
}
