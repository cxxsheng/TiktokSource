package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes11.dex */
public interface INLEPlayer extends INLEPurePlayer {

    public static final class DefaultImpls {
    }

    int J0(long j, long j2);

    int K0(long j, NLESeekFlag nLESeekFlag, float f, float f2);

    void L0(INLEListenerCommon iNLEListenerCommon);

    int M0(long j, NLESeekFlag nLESeekFlag);

    void N0(Object obj);

    void O0(int i, int i2);

    void P0(INLEListenerCommon iNLEListenerCommon);

    void Q0(INLEModelChangeListener iNLEModelChangeListener);

    int R0(long j, NLESeekFlag nLESeekFlag, INLEListenerSeek iNLEListenerSeek);

    int S0();

    int T0(long j);

    void U0(INLEListenerPlayerStatus iNLEListenerPlayerStatus);

    void V0();

    void W0(INLEListenerVideoOutput iNLEListenerVideoOutput);

    void X0(INLEListenerFirstFrame iNLEListenerFirstFrame);

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    /* synthetic */ int seekTime(long j);

    NLEPlayerState state();
}
