package kotlin.jvm.internal;

import X.C1DQS;
import X.C1DRR;
import X.C1DRS;
import X.C1DRT;
import X.C1DRX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.musicprovider.download.MusicFileDownloadTask$createListener$1;
import com.ss.android.ugc.musicprovider.download.MusicFileDownloadTaskV2$createListener$1;
import com.ss.android.ugc.musicprovider.util.RunOnThreadKt;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS1S1200300_48 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public long j4;
    public long j5;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1200300_48 aLambdaS1S1200300_48, Object obj) throws InterruptedException {
        int iIntValue = ((Number) obj).intValue();
        C1DRX c1drx = ((C1DRR) aLambdaS1S1200300_48.l1).LJIILJJIL;
        if (c1drx != null) {
            c1drx.step("av_music_download", "music audioLegal");
        }
        if (iIntValue < 0) {
            C1DRR c1drr = (C1DRR) aLambdaS1S1200300_48.l1;
            c1drr.getClass();
            RunOnThreadKt.LIZ(new ALambdaS158S0110000_48(c1drr, false, 4));
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Download Music AUDIO_VE_ERROR, id: ");
            sb.append(((C1DRR) aLambdaS1S1200300_48.l1).LJI);
            sb.append(" ，duration: ");
            sb.append(aLambdaS1S1200300_48.j4);
            c1dqsLJIIJ.d(StringBuilderCache.release(sb));
            ((C1DRR) aLambdaS1S1200300_48.l1).onDownloadFailEvent(-2, "", "", iIntValue, aLambdaS1S1200300_48.j5, FileUtils.LJIIIIZZ(aLambdaS1S1200300_48.s0));
            C1DRR c1drr2 = (C1DRR) aLambdaS1S1200300_48.l1;
            c1drr2.LIZIZ.LIZIZ(c1drr2.LIZ(-2));
        } else {
            ((C1DRR) aLambdaS1S1200300_48.l1).onDownloadSuccessEvent("", aLambdaS1S1200300_48.j4, aLambdaS1S1200300_48.j5);
            C1DRR c1drr3 = (C1DRR) aLambdaS1S1200300_48.l1;
            long j = aLambdaS1S1200300_48.j3;
            String str = aLambdaS1S1200300_48.s0;
            C1DRX c1drx2 = c1drr3.LJIILJJIL;
            if (c1drx2 != null) {
                c1drx2.step("av_music_download", "audio2wavebean");
            }
            CountDownLatch countDownLatch = c1drr3.LIZJ;
            if (countDownLatch != null) {
                try {
                    countDownLatch.await(1500L, TimeUnit.MILLISECONDS);
                    IMusicExternalServiceKt.LIZ().LJIIJ().d("[BeatDownload] Download Music, music download, countDownLatch await done");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.mus.do.MusicFileDownloadTask$createListener$1$onSuccess$1", "invoke$doWithMusicWaveResult", "java/lang/Exception", ProfileManager.VERSION);
                    C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[BeatDownload] Download Music, music download, countDownLatch await error: ");
                    sb2.append(e);
                    c1dqsLJIIJ2.e(StringBuilderCache.release(sb2));
                }
            } else {
                IMusicExternalServiceKt.LIZ().LJIIJ().d("[BeatDownload] Download Music, music download, without countDownLatch");
            }
            C1DRX c1drx3 = c1drr3.LJIILJJIL;
            if (c1drx3 != null) {
                c1drx3.step("av_music_download", "await countDownLatch");
            }
            C1DQS c1dqsLJIIJ3 = IMusicExternalServiceKt.LIZ().LJIIJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Download Music get wave data duration: ");
            sb3.append(System.currentTimeMillis() - j);
            sb3.append(" currentTime: ");
            sb3.append(System.currentTimeMillis());
            c1dqsLJIIJ3.d(StringBuilderCache.release(sb3));
            if (c1drr3.LJIIJ) {
                c1drr3.LIZIZ.onProgress(100);
            }
            C1DRX c1drx4 = c1drr3.LJIILJJIL;
            if (c1drx4 != null) {
                c1drx4.LIZ("av_music_download");
            }
            C1DRT c1drt = c1drr3.LJIILL;
            if (c1drt != null) {
                String str2 = c1drr3.LJI;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getMusicId$p(...)");
                c1drt.LIZLLL(str2, c1drr3);
            }
            c1drr3.LIZIZ.LIZ(str, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1200300_48 aLambdaS1S1200300_48, Object obj) throws InterruptedException {
        int iIntValue = ((Number) obj).intValue();
        C1DRX c1drx = ((C1DRS) aLambdaS1S1200300_48.l1).LJIILJJIL;
        if (c1drx != null) {
            c1drx.step("av_music_download", "music audioLegal");
        }
        if (iIntValue < 0) {
            C1DRS c1drs = (C1DRS) aLambdaS1S1200300_48.l1;
            c1drs.getClass();
            RunOnThreadKt.LIZ(new ALambdaS158S0110000_48(c1drs, false, 5));
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Download Music AUDIO_VE_ERROR, id: ");
            sb.append(((C1DRS) aLambdaS1S1200300_48.l1).LJI);
            sb.append(" ，duration: ");
            sb.append(aLambdaS1S1200300_48.j4);
            c1dqsLJIIJ.d(StringBuilderCache.release(sb));
            ((C1DRS) aLambdaS1S1200300_48.l1).onDownloadFailEvent(-2, "", "", iIntValue, aLambdaS1S1200300_48.j5, FileUtils.LJIIIIZZ(aLambdaS1S1200300_48.s0));
            C1DRS c1drs2 = (C1DRS) aLambdaS1S1200300_48.l1;
            c1drs2.LIZIZ.LIZIZ(c1drs2.LIZ(-2));
        } else {
            ((C1DRS) aLambdaS1S1200300_48.l1).onDownloadSuccessEvent("", aLambdaS1S1200300_48.j4, aLambdaS1S1200300_48.j5);
            C1DRS c1drs3 = (C1DRS) aLambdaS1S1200300_48.l1;
            long j = aLambdaS1S1200300_48.j3;
            String str = aLambdaS1S1200300_48.s0;
            C1DRX c1drx2 = c1drs3.LJIILJJIL;
            if (c1drx2 != null) {
                c1drx2.step("av_music_download", "audio2wavebean");
            }
            CountDownLatch countDownLatch = c1drs3.LIZJ;
            if (countDownLatch != null) {
                try {
                    countDownLatch.await(1500L, TimeUnit.MILLISECONDS);
                    IMusicExternalServiceKt.LIZ().LJIIJ().d("[BeatDownload] Download Music, music2 download, countDownLatch await done");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.mus.do.MusicFileDownloadTaskV2$createListener$1$onSuccess$1", "invoke$doWithMusicWaveResult", "java/lang/Exception", ProfileManager.VERSION);
                    C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[BeatDownload] Download Music, music2 download, countDownLatch await error: ");
                    sb2.append(e);
                    c1dqsLJIIJ2.e(StringBuilderCache.release(sb2));
                }
            } else {
                IMusicExternalServiceKt.LIZ().LJIIJ().d("[BeatDownload] Download Music, music2 download, without countDownLatch");
            }
            C1DRX c1drx3 = c1drs3.LJIILJJIL;
            if (c1drx3 != null) {
                c1drx3.step("av_music_download", "await countDownLatch");
            }
            C1DQS c1dqsLJIIJ3 = IMusicExternalServiceKt.LIZ().LJIIJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Download Music get wave data duration: ");
            sb3.append(System.currentTimeMillis() - j);
            sb3.append(" currentTime: ");
            sb3.append(System.currentTimeMillis());
            c1dqsLJIIJ3.d(StringBuilderCache.release(sb3));
            if (c1drs3.LJIIJ) {
                c1drs3.LIZIZ.onProgress(100);
            }
            C1DRX c1drx4 = c1drs3.LJIILJJIL;
            if (c1drx4 != null) {
                c1drx4.LIZ("av_music_download");
            }
            C1DRT c1drt = c1drs3.LJIILL;
            if (c1drt != null) {
                c1drt.LIZLLL(c1drs3.LJI, c1drs3);
            }
            c1drs3.LIZIZ.LIZ(str, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1200300_48(C1DRS c1drs, long j, long j2, String str, MusicFileDownloadTaskV2$createListener$1 musicFileDownloadTaskV2$createListener$1, long j3, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1drs;
        this.j4 = j;
        this.j5 = j2;
        this.s0 = str;
        this.l2 = musicFileDownloadTaskV2$createListener$1;
        this.j3 = j3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1200300_48(C1DRR c1drr, long j, long j2, String str, MusicFileDownloadTask$createListener$1 musicFileDownloadTask$createListener$1, long j3, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1drr;
        this.j4 = j;
        this.j5 = j2;
        this.s0 = str;
        this.l2 = musicFileDownloadTask$createListener$1;
        this.j3 = j3;
    }
}
