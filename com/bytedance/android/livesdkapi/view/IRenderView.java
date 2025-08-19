package com.bytedance.android.livesdkapi.view;

import X.C0ZMM;
import X.C0ZMN;
import X.C0ZR4;
import X.C903150ZOk;
import X.InterfaceC903650ZQi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Pair;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;

/* loaded from: classes16.dex */
public interface IRenderView {

    public enum RenderViewType {
        TEXTURE_VIEW,
        SURFACE_VIEW,
        KEEP_TEXTURE_RENDER_VIEW
    }

    void LIZ(C0ZMM c0zmm);

    boolean LIZIZ();

    void LIZJ(InterfaceC903650ZQi interfaceC903650ZQi);

    void LIZLLL(C0ZMM c0zmm);

    void LJ(C0ZMN c0zmn);

    void LJFF(C0ZMN c0zmn);

    void LJI(InterfaceC903650ZQi interfaceC903650ZQi);

    Bitmap getBitmap();

    Context getContext();

    C903150ZOk getDisplayRatio();

    int getHeight();

    ViewGroup.LayoutParams getLayoutParams();

    Pair<Integer, Integer> getMeasuredSize();

    long getNotVisibleTime();

    ViewParent getParent();

    int getScaleType();

    View getSelfView();

    SurfaceHolder getSurfaceHolder();

    SurfaceTexture getSurfaceTexture();

    int getVisibility();

    int getWidth();

    void reset();

    void setCurrentLandscape(boolean z);

    void setDisplayRatio(C903150ZOk c903150ZOk);

    void setLayoutParams(ViewGroup.LayoutParams layoutParams);

    void setPlayerLogger(IPlayerLogger iPlayerLogger);

    void setScaleType(int i);

    void setStrictMeasureData(C0ZR4 c0zr4);

    void setVideoSize(int i, int i2);

    void setVisibility(int i);

    void setVrMode(boolean z);

    void setVrStyle(int i);
}
