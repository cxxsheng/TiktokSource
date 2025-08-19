package com.ss.android.ugc.aweme.shortvideo.countdown;

import X.C14IP;
import X.C14IU;
import X.C1AOH;
import X.C1DQ2;
import X.C1DRC;
import X.C2311371FSq;
import X.C2317371Fga;
import X.InterfaceC2311351FSo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS190S0101000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class CountDownMusicPlayer implements InterfaceC2311351FSo {
    public final String LIZ;
    public final AVMusic LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final Lazy LJFF;
    public C1DRC LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;

    public final boolean LIZJ() {
        return ((Boolean) this.LJIIIIZZ.getValue()).booleanValue();
    }

    public final C1DQ2 LIZLLL() {
        return (C1DQ2) this.LJFF.getValue();
    }

    @Override // X.InterfaceC2311351FSo
    public final void pause() {
        if (LIZLLL() == null) {
            return;
        }
        LIZLLL().pause();
    }

    @Override // X.InterfaceC2311351FSo
    public final void resume() {
        if (LIZLLL() == null) {
            return;
        }
        LIZLLL().resume();
    }

    @Override // X.InterfaceC2311351FSo
    public final void LIZ(C2311371FSq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJI = listener;
    }

    @Override // X.InterfaceC2311351FSo
    public final void release(boolean z) {
        if (!this.LJII) {
            this.LJII = true;
            if (LIZLLL() == null) {
                return;
            }
            if (LIZLLL().isPlaying() || z) {
                LIZLLL().pause();
            }
            LIZLLL().release();
        }
    }

    @Override // X.InterfaceC2311351FSo
    public final void LIZIZ(int i, final int i2) {
        String str;
        if (LIZLLL() == null) {
            return;
        }
        if (LIZJ()) {
            C1AOH c1aoh = C2317371Fga.LJII;
            AVMusic aVMusic = this.LIZIZ;
            if (aVMusic != null) {
                str = aVMusic.path;
            } else {
                str = null;
            }
            int iLJJJJZI = c1aoh.LJJJJZI(aVMusic, str);
            this.LJIIIZ = iLJJJJZI;
            this.LJIIJ = i;
            this.LJIIJJI = i2;
            if (iLJJJJZI > 0) {
                long j = iLJJJJZI;
                long j2 = this.LIZJ;
                if (j < j2) {
                    int i3 = 0;
                    if (this.LJ) {
                        long j3 = this.LIZLLL;
                        int i4 = ((int) j3) / iLJJJJZI;
                        this.LJIILIIL = i4;
                        this.LJIIL = ((int) j2) / iLJJJJZI;
                        if (j3 > 0) {
                            i3 = ((int) j3) - (i4 * iLJJJJZI);
                        }
                        this.LJIIJ = i3;
                    } else {
                        this.LJIILIIL = 0;
                        this.LJIIL = 0;
                        long j4 = this.LIZLLL;
                        if (j4 > 0) {
                            i3 = (int) j4;
                        }
                        this.LJIIJ = i3;
                    }
                    this.LJIIJJI = iLJJJJZI;
                    if (this.LJIIJ > 0) {
                        this.LJIILJJIL = true;
                    }
                }
            }
        }
        LIZLLL().LJII(new C14IU() { // from class: com.ss.android.ugc.aweme.shortvideo.countdown.CountDownMusicPlayer$previewMusic$1
            @Override // X.C14IU
            public final void LJJIFFI() {
            }

            @Override // X.C14IU
            public final void LJJII() {
            }

            @Override // X.C14IU
            public final void LJJIL(int i5) {
            }

            @Override // X.C14IU
            public final void LJJIZ(int i5, Object obj) {
            }

            @Override // X.C14IU
            public final void onPrepared() {
            }

            @Override // X.C14IU
            public final void onPlayCompleted() {
                if (this.LIZ.LIZJ()) {
                    CountDownMusicPlayer countDownMusicPlayer = this.LIZ;
                    if (countDownMusicPlayer.LJIILIIL >= countDownMusicPlayer.LJIIL) {
                        countDownMusicPlayer.LIZLLL().pause();
                        this.LIZ.release(false);
                    }
                    CountDownMusicPlayer countDownMusicPlayer2 = this.LIZ;
                    if (countDownMusicPlayer2.LJIILJJIL && countDownMusicPlayer2.LJIILIIL < countDownMusicPlayer2.LJIIL) {
                        countDownMusicPlayer2.LJIILJJIL = false;
                        countDownMusicPlayer2.LIZLLL().pause();
                        CountDownMusicPlayer countDownMusicPlayer3 = this.LIZ;
                        int i5 = countDownMusicPlayer3.LJIIIZ;
                        countDownMusicPlayer3.LJ(0, i5, i5);
                    }
                    this.LIZ.LJIILIIL++;
                    return;
                }
                this.LIZ.LIZLLL().pause();
                this.LIZ.release(false);
            }

            @Override // X.C14IU
            public final void LJJIJLIJ(float f, int i5) {
                if (this.LIZ.LIZJ()) {
                    CountDownMusicPlayer countDownMusicPlayer = this.LIZ;
                    i5 += countDownMusicPlayer.LJIIIZ * countDownMusicPlayer.LJIILIIL;
                }
                if (i5 < i2) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS190S0101000_48(this.LIZ, i5, 8));
                } else {
                    this.LIZ.LIZLLL().pause();
                    this.LIZ.release(false);
                }
            }
        });
        if (LIZJ()) {
            int i5 = this.LJIIJ;
            int i6 = this.LJIIJJI;
            if (i5 < i6) {
                LJ(i5, i6, this.LJIIIZ);
                return;
            }
            return;
        }
        LJ(i, i2, -1);
    }

    public final void LJ(int i, int i2, int i3) {
        String urlKey;
        String musicId;
        UrlModel urlModel;
        C1DQ2 c1dq2LIZLLL = LIZLLL();
        C14IP c14ip = new C14IP();
        AVMusic aVMusic = this.LIZIZ;
        if (aVMusic != null && (urlModel = aVMusic.playUrl) != null) {
            urlKey = urlModel.getUrlKey();
        } else {
            urlKey = null;
        }
        c14ip.LJIIIIZZ = urlKey;
        AVMusic aVMusic2 = this.LIZIZ;
        if (aVMusic2 != null) {
            musicId = aVMusic2.getMusicId();
        } else {
            musicId = null;
        }
        c14ip.LJII = musicId;
        if (StringsKt__StringsJVMKt.startsWith$default(this.LIZ, "http", false, 2, null)) {
            c14ip.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(this.LIZ);
        } else {
            c14ip.LIZ = this.LIZ;
        }
        if (i3 <= 0) {
            i3 = i2 - i;
        }
        c14ip.LJFF = i3;
        c1dq2LIZLLL.LJIIJ(i, i2, c14ip, true);
    }

    public CountDownMusicPlayer(AVMusic aVMusic, long j, long j2, String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = aVMusic;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(497));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(589));
    }
}
