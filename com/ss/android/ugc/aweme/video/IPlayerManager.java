package com.ss.android.ugc.aweme.video;

import X.C1399070mP0;
import X.C13VN;
import X.C13ZS;
import X.C1ISL;
import X.C20077613aN;
import X.C20167713ou;
import X.InterfaceC1690710tzO;
import X.InterfaceC20065613Wh;
import X.InterfaceC773690UGm;
import android.view.Surface;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes28.dex */
public interface IPlayerManager extends IPlayerInfoProvider, InterfaceC773690UGm, InterfaceC1690710tzO {

    /* loaded from: classes36.dex */
    public interface PlayHost {

        /* renamed from: com.ss.android.ugc.aweme.video.IPlayerManager$PlayHost$-CC, reason: invalid class name */
        /* loaded from: classes22.dex */
        public final /* synthetic */ class CC {
            public static InterfaceC20065613Wh $default$getAudioProcessorListener(PlayHost playHost) {
                return null;
            }

            public static boolean $default$useSurfaceView(PlayHost playHost, String str) {
                return false;
            }
        }

        C1ISL LIZJ();

        boolean LLLLIIIILLL();

        Long LLLLIIL();

        List<Surface> LLLLIILL();

        boolean LLLLIILLL(String str);

        InterfaceC20065613Wh LLLLIL();
    }

    IResolution[] LIZ();

    void LIZIZ(int i);

    Observable<C1399070mP0> LJ(float f);

    void LJFF();

    void LJIIIZ();

    void LJIIJ(Surface surface);

    void LJIIJJI(float f, float f2);

    void LJIJJ();

    boolean LJIL(OnUIPlayListener onUIPlayListener);

    void LJLJJI();

    void LJLJJL();

    String LJLJJLL(C20077613aN c20077613aN);

    void LJLJL(PlayHost playHost);

    void LJLJLJ();

    String LJLJLLL(PlayRequest playRequest);

    String LJLL(Video video, int i);

    String LJLLI(Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2);

    void LJLLILLLL(PlayRequest playRequest);

    String LJLLJ(Video video, OnUIPlayListener onUIPlayListener, int i, String str, boolean z, String str2, boolean z2, boolean z3, int i2, int i3);

    void LJLLL(C13VN c13vn);

    String LJLLLL(Video video, OnUIPlayListener onUIPlayListener, String str);

    String LJLLLLLL(Video video, boolean z, int i, boolean z2, String str, boolean z3, String str2, boolean z4, int i2, int i3);

    String LJLZ(Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2, boolean z);

    PlayHost LJZ();

    String LJZI(Video video, int i, boolean z, String str, String str2, boolean z2);

    String LJZL(C13ZS c13zs, Aweme aweme);

    void LL();

    String LLD(Video video, OnUIPlayListener onUIPlayListener, int i, String str);

    String LLF(Video video, OnUIPlayListener onUIPlayListener, int i, String str, boolean z, String str2, boolean z2, boolean z3, int i2, int i3);

    void LLFF(Aweme aweme);

    void LLFFF(Aweme aweme);

    void LLFII();

    String LLFZ(Video video, C20167713ou c20167713ou);

    String LLI(Video video, boolean z, String str);

    String LLIFFJFJJ(Video video, boolean z, String str, boolean z2);

    String LLII(Video video, boolean z);

    ISimPlayer LLIIJLIL();

    void configResolution(IResolution iResolution);

    IResolution getCurrentResolution();

    OnUIPlayListener getOnUIPlayListener();

    void init();

    void release();

    void resumePlay();

    void seek(float f);

    void setOnUIPlayListener(OnUIPlayListener onUIPlayListener);

    void setSpeed(float f);

    void setSurface(Surface surface);

    void simSeek(float f);

    void startSamplePlayProgress();

    void stopPlay();

    void stopSamplePlayProgress();
}
