package com.ss.android.ugc.playerkit.videoview;

import X.AnonymousClass1455;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes28.dex */
public interface VideoSurfaceHolder {
    void LIZ();

    int LIZIZ();

    void LIZJ();

    void LIZLLL();

    void LJ(InterfaceC20176913qO interfaceC20176913qO);

    void LJFF(boolean z, boolean z2);

    void LJI(boolean z);

    void LJII(InterfaceC20176913qO interfaceC20176913qO);

    void LJIIIIZZ(InterfaceC20093313cu interfaceC20093313cu);

    void LJIIIZ();

    void LJIIJJI();

    void LJIIL();

    void LJIILJJIL();

    boolean LJIILL();

    View LJIILLIIL(ViewGroup viewGroup, AnonymousClass1455 anonymousClass1455);

    void LJIIZILJ(View view);

    boolean LJIJ();

    void LJIJI();

    View LJIJJLI();

    void LJIL(View view);

    FrameLayout LJJ();

    ImageView LJJIFFI();

    void LJJII();

    Surface getSurface();

    View getView();

    boolean isTextureAvailable();

    void onScrollEnd();

    void onScrolling();

    void onSelected(boolean z);

    void release();

    void resume();
}
