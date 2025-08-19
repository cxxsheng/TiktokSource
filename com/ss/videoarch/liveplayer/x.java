package com.ss.videoarch.liveplayer;

import android.view.Surface;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface x extends IABRObserver {
    void LIZ(int i, int i2, int i3);

    void LIZIZ(boolean z);

    void LIZJ();

    void LIZLLL();

    void LJ(long j);

    void LJI(t tVar);

    void LJII();

    void LJIIIIZZ(long j);

    void LJIIIZ(VeLivePlayerDef$VeLivePlayerStatus veLivePlayerDef$VeLivePlayerStatus);

    void LJIIJ(v vVar);

    void LJIIJJI();

    void LJIIL(float f, float f2, float f3, float f4);

    void LJIILJJIL(p pVar);

    void LJIILL();

    void LJIILLIIL(w wVar);

    void LJIIZILJ();

    void LJIJ();

    void LJIJI();

    void LJIJJ(r rVar);

    void LJIJJLI(String str);

    void onAudioFrameRenderMetaInfo(s sVar);

    void onBinarySeiUpdate(ByteBuffer byteBuffer);

    void onMonitorLog(JSONObject jSONObject, String str);

    String onMuteIssueWarning();

    void onNetworkQualityChanged(int i, String str);

    void onReportALog(int i, String str);

    void onResolutionSwitch(v vVar, w wVar, VeLivePlayerDef$VeLivePlayerResolutionSwitchReason veLivePlayerDef$VeLivePlayerResolutionSwitchReason);

    void onResponseSmoothSwitch(boolean z, int i);

    void onStallEnd();

    void onStallStart();

    void onTextureRenderDrawFrame(Surface surface);

    void onVideoFrameRenderMetaInfo(b0 b0Var);

    void onVideoSizeChanged(int i, int i2);
}
