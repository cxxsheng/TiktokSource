package com.bytedance.bdp.app.miniapp.ttwebview;

import X.C1CCK;
import X.InterfaceC1796710wkM;
import android.graphics.Matrix;
import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.map.EmbedMap;
import com.tt.miniapp.component.nativeview.video.EmbedVideoView;

/* loaded from: classes43.dex */
public interface IBdpTTWebComponentPluginManager {
    void LIZ(String str, EmbedVideoView.AnonymousClass1 anonymousClass1);

    void LIZIZ(String str, EmbedVideoView.C2434751 c2434751);

    int LIZJ(String str);

    void LIZLLL(String str);

    void LJ(String str, View view, InterfaceC1796710wkM interfaceC1796710wkM);

    void LJFF(String str, C1CCK c1cck, String str2);

    String LJI(EmbedVideoView.C2434761 c2434761);

    void LJII(String str, View view, EmbedMap.AnonymousClass2 anonymousClass2);

    String LJIIIIZZ(String str, VideoModelWrap videoModelWrap);

    void bindAppContext(BdpAppContext bdpAppContext);

    void onWebDestroy();

    void setSurfaceRotation(String str, int i);

    void setTransformMatrix(String str, Matrix matrix);

    void unbindComponent(String str, View view);

    void unbindSurfaceView(String str);
}
