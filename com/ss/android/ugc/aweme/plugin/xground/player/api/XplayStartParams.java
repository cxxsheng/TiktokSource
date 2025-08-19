package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.bytedance.cloudplay.common.model.CGFunctionConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes35.dex */
public final class XplayStartParams {
    public int LIZJ;
    public int LIZLLL;
    public int LJFF;
    public int LJI;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public Object LJIJ;
    public int LJIJJLI;
    public String clientLibraLabel;
    public boolean enableExternalRender;
    public boolean enableFrameSEIData;
    public boolean enableGameSafeArea;
    public boolean enablePureDetect;
    public JSONArray videoSimulcastArray;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LJ = "";
    public Map<String, ? extends Object> LJII = new LinkedHashMap();
    public Map<String, ? extends Object> LJIIIIZZ = new LinkedHashMap();
    public Map<String, ? extends Object> LJIIIZ = new LinkedHashMap();
    public Map<String, ? extends Object> LJIIJ = new LinkedHashMap();
    public String LJIIZILJ = "";
    public int LJIJI = 1;
    public List<String> cloudPlayers = new ArrayList();
    public boolean isRenderToView = true;
    public Map<String, Integer> LJIJJ = new LinkedHashMap();
    public CGFunctionConfig LJIL = new CGFunctionConfig();

    public final void LJ() {
        this.enableGameSafeArea = true;
    }

    public final CGFunctionConfig getCgFunctionConfig() {
        return this.LJIL;
    }

    public final String getChannel() {
        return this.LIZIZ;
    }

    public final String getClientLibraLabel() {
        return this.clientLibraLabel;
    }

    public final List<String> getCloudPlayers() {
        return this.cloudPlayers;
    }

    public final String getCore() {
        return this.LJIIZILJ;
    }

    public final int getDisplayHeight() {
        return this.LIZLLL;
    }

    public final int getDisplayWidth() {
        return this.LIZJ;
    }

    public final Object getEglContext() {
        return this.LJIJ;
    }

    public final boolean getEnableAudioFrame() {
        return this.LJIILJJIL;
    }

    public final boolean getEnableExternalRender() {
        return this.enableExternalRender;
    }

    public final boolean getEnableFrameSEIData() {
        return this.enableFrameSEIData;
    }

    public final boolean getEnableGameSafeArea() {
        return this.enableGameSafeArea;
    }

    public final boolean getEnablePureDetect() {
        return this.enablePureDetect;
    }

    public final boolean getEnableRTCMulti() {
        return this.LJIIJJI;
    }

    public final boolean getEnableVideoFrame() {
        return this.LJIILIIL;
    }

    public final Map<String, Object> getExtra2Game() {
        return this.LJII;
    }

    public final Map<String, Object> getExtra2Sever() {
        return this.LJIIIIZZ;
    }

    public final String getGameId() {
        return this.LIZ;
    }

    public final int getHeightRatio() {
        return this.LJI;
    }

    public final Map<String, Integer> getHookPermissions() {
        return this.LJIJJ;
    }

    public final Map<String, Object> getInnerExtra() {
        return this.LJIIIZ;
    }

    public final Map<String, Object> getMonitorCommonParams() {
        return this.LJIIJ;
    }

    public final boolean getMuteAudioPlayback() {
        return this.LJIIL;
    }

    public final int getRenderBackgroundColor() {
        return this.LJIILL;
    }

    public final int getRoomGuestType() {
        return this.LJIJJLI;
    }

    public final int getVideoFrameFormat() {
        return this.LJIJI;
    }

    public final JSONArray getVideoSimulcastArray() {
        return this.videoSimulcastArray;
    }

    public final int getWidthRatio() {
        return this.LJFF;
    }

    public final String getXToken() {
        return this.LJ;
    }

    public final boolean isRenderToView() {
        return this.isRenderToView;
    }

    public final boolean isUseTextureView() {
        return this.LJIILLIIL;
    }

    public final void LIZ(String str) {
        this.clientLibraLabel = str;
    }

    public final void LIZJ(boolean z) {
        this.enableExternalRender = z;
    }

    public final void LIZLLL(boolean z) {
        this.enableFrameSEIData = z;
    }

    public final void LJFF(boolean z) {
        this.enablePureDetect = z;
    }

    public final void LJI(JSONArray jSONArray) {
        this.videoSimulcastArray = jSONArray;
    }

    public final void LIZIZ(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cloudPlayers = list;
    }
}
