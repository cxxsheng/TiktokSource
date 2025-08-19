package com.bytedance.ies.nle.editor_jni;

import X.C767410Twm;
import X.InterfaceC2395541IjN;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public interface INLEMultiEditorPlayer {

    public static final class DefaultImpls {
    }

    public enum LoopMode {
        LOOP_NONE,
        LOOP_SINGLE,
        LOOP_ALL,
        LOOP_NONE_AND_PLAY_ONE
    }

    void LIZ(int i);

    InterfaceC2395541IjN LIZIZ();

    void LIZJ(C767410Twm c767410Twm);

    void LIZLLL(LoopMode loopMode);

    void LJ(SurfaceView surfaceView, NLESurfaceFlag nLESurfaceFlag, TextureView textureView, NLESurfaceFlag nLESurfaceFlag2);

    int LJFF();

    void LJI(boolean z);

    void LJII(boolean z);

    void LJIIIIZZ(int i, SurfaceView surfaceView, boolean z, Boolean bool, Function0<Unit> function0, NLESurfaceFlag nLESurfaceFlag, TextureView textureView, NLESurfaceFlag nLESurfaceFlag2);

    void destroy();
}
