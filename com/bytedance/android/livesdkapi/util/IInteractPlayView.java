package com.bytedance.android.livesdkapi.util;

import android.content.Context;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IInteractPlayView {

    public static final class DefaultImpls {
    }

    ParseSeiData LIZ(String str, JSONObject jSONObject, JSONObject jSONObject2);

    void LIZIZ(int i);

    void LIZJ();

    int LIZLLL();

    void LJ(int i, int i2, JSONObject jSONObject, LivePlayerView livePlayerView, Context context, IRoom iRoom, int i3, int i4, int i5, ClientUIInfo clientUIInfo);

    void resizeLinkPlayView(int i, JSONObject jSONObject, LivePlayerView livePlayerView, Context context, IRoom iRoom, int i2);

    void resizePlayView(int i, int i2, JSONObject jSONObject, LivePlayerView livePlayerView, Context context, IRoom iRoom, int i3);

    void resizePlayView(int i, int i2, JSONObject jSONObject, LivePlayerView livePlayerView, Context context, IRoom iRoom, int i3, Map<String, ? extends Object> map);

    void resizePlayView(int i, JSONObject jSONObject, IRenderView iRenderView, Context context, IRoom iRoom, int i2);

    void resizeRenderViewBeforeFirstFrame(String str, LivePlayerView livePlayerView, IRoom iRoom, int i, ParseSeiData parseSeiData);

    void resizeRenderViewByLastSei(JSONObject jSONObject, IRenderView iRenderView, IRoom iRoom, int i, int i2, int i3);

    void updateRenderViewLPGravityIfNeed(IRenderView iRenderView, int i, String str);

    void updateRoom(IRoom iRoom);
}
