package com.bytedance.lynx.media.playable;

import X.C1GZW;
import X.InterfaceC2343931GiK;
import X.InterfaceC2350661GtB;
import android.widget.FrameLayout;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes48.dex */
public interface IVideoEnginePlayable {

    public enum IVideoEnginePlayablePlayOptionType {
        TYPE_STRING,
        TYPE_INT,
        TYPE_LONG,
        TYPE_FLOAT
    }

    void LIZ(InterfaceC2343931GiK interfaceC2343931GiK);

    void LIZIZ(InterfaceC2343931GiK interfaceC2343931GiK);

    int LIZJ(C1GZW c1gzw);

    void LIZLLL(InterfaceC2343931GiK interfaceC2343931GiK);

    void LJ(InterfaceC2343931GiK interfaceC2343931GiK);

    void LJFF(Map<String, ? extends Object> map);

    void LJI(long j, boolean z, InterfaceC2343931GiK interfaceC2343931GiK);

    void LJII(InterfaceC2343931GiK interfaceC2343931GiK);

    void LJIIIIZZ(Map<Integer, ? extends Pair<? extends Object, ? extends IVideoEnginePlayablePlayOptionType>> map);

    void LJIIIZ(InterfaceC2343931GiK interfaceC2343931GiK);

    void LJIIJ(InterfaceC2343931GiK interfaceC2343931GiK);

    void LJIIJJI(InterfaceC2350661GtB interfaceC2350661GtB);

    void LJIIL(FrameLayout frameLayout);

    void destroy();

    void initialize();

    void setDataSource(DataSource dataSource);

    void setVideoEngineCallback(VideoEngineCallback videoEngineCallback);

    void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener);
}
