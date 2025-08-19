package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.C1G59;
import X.C432510Gqs;
import X.InterfaceC1879520ytv;
import X.InterfaceC1881620yxJ;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class InfiniStableMusicBeatStrategy$downloadMusicInfo$1 implements InterfaceC1879520ytv {
    public final /* synthetic */ InfiniStableMusicBeatStrategy LIZ;

    public InfiniStableMusicBeatStrategy$downloadMusicInfo$1(InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy) {
        this.LIZ = infiniStableMusicBeatStrategy;
    }

    @Override // X.InterfaceC1879520ytv
    public final void LIZIZ(AVMusic aVMusic, boolean z) {
        if (!z) {
            this.LIZ.LJJIJLIJ(3);
            InterfaceC1881620yxJ interfaceC1881620yxJ = this.LIZ.LJIIJ;
            if (interfaceC1881620yxJ != null && interfaceC1881620yxJ.isShowing()) {
                C1G59.LIZJ(C432510Gqs.LIZIZ, "[SingleMusicBeatStrategy]Close Dialog#6");
                InterfaceC1881620yxJ interfaceC1881620yxJ2 = this.LIZ.LJIIJ;
                if (interfaceC1881620yxJ2 != null) {
                    interfaceC1881620yxJ2.dismiss();
                }
            }
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SingleMusicBeatStrategy] musicDownloadFinish: ");
        sb.append(z);
        C1G59.LJIILIIL(c432510Gqs, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1879520ytv
    public final void LIZ(AVMusic aVMusic, boolean z) {
        long jLongValue;
        int i;
        InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy = this.LIZ;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.LIZ.LJJ;
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jElapsedRealtime - jLongValue;
        Long l2 = this.LIZ.LJJI;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        infiniStableMusicBeatStrategy.LJJIFFI = Long.valueOf(j - jLongValue2);
        InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy2 = this.LIZ;
        int i2 = infiniStableMusicBeatStrategy2.LJIIIZ;
        boolean z2 = false;
        if ((i2 == 1 || i2 == 4) && infiniStableMusicBeatStrategy2.LJIL) {
            if (z) {
                i = 4;
            } else {
                i = 3;
            }
            infiniStableMusicBeatStrategy2.LJJIJLIJ(i);
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SingleMusicBeatStrategy] algorithmDownloadFinish: ");
            if (aVMusic != null && z && this.LIZ.LJIIIZ == 4) {
                z2 = true;
            }
            sb.append(z2);
            C1G59.LJIILIIL(c432510Gqs, StringBuilderCache.release(sb));
            if (aVMusic != null && z) {
                InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy3 = this.LIZ;
                infiniStableMusicBeatStrategy3.LJJIJL(aVMusic, infiniStableMusicBeatStrategy3.LJIJJLI, new ALambdaS921S0100000_37(this, 565));
                return;
            }
            return;
        }
        InterfaceC1881620yxJ interfaceC1881620yxJ = infiniStableMusicBeatStrategy2.LJIIJ;
        if (interfaceC1881620yxJ != null && interfaceC1881620yxJ.isShowing()) {
            C1G59.LIZJ(C432510Gqs.LIZIZ, "[SingleMusicBeatStrategy]Close Dialog#2");
            InterfaceC1881620yxJ interfaceC1881620yxJ2 = this.LIZ.LJIIJ;
            if (interfaceC1881620yxJ2 != null) {
                interfaceC1881620yxJ2.dismiss();
            }
        }
        C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[SingleMusicBeatStrategy] algorithmDownloadFinish: return ,status: ");
        sb2.append(this.LIZ.LJIIIZ);
        sb2.append(" active:");
        sb2.append(this.LIZ.LJIL);
        C1G59.LJIILIIL(c432510Gqs2, StringBuilderCache.release(sb2));
    }
}
