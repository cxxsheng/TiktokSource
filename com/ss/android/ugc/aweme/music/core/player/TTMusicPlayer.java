package com.ss.android.ugc.aweme.music.core.player;

import X.AbstractC20148613lp;
import X.C13HU;
import X.C14IP;
import X.C14IU;
import X.C14IW;
import X.C14J3;
import X.C19902912nI;
import X.C19903012nJ;
import X.C1DQ2;
import X.C1DQS;
import X.C20141413kf;
import X.C20144913lE;
import X.C20145613lL;
import X.C20285214It;
import X.InterfaceC20284914Iq;
import X.InterfaceC20285014Ir;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader;
import com.ss.android.ugc.aweme.music.expect.IMusicKitMonotorHelper;
import com.ss.android.ugc.aweme.music.expect.IMusicPlayerExternalSettings;
import com.ss.android.ugc.aweme.music.expect.IMusicProviderConfig;
import com.ss.android.ugc.aweme.music.tracker.PlayerType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TTMusicPlayer implements C1DQ2 {
    public final String LIZ;
    public TTVideoEngine LIZIZ;
    public InterfaceC20285014Ir LIZJ;
    public InterfaceC20284914Iq LIZLLL;
    public C14IU LJ;
    public C14IP LJFF;
    public final TTMusicFileLoader LJI;
    public final Lazy LJII;
    public long LJIIIIZZ;

    @Override // X.C1DQ2
    public final void LJIIIIZZ() {
    }

    @Override // X.C1DQ2
    public final boolean LIZJ() {
        return !Intrinsics.areEqual(this.LJII.getValue(), MusicPlayerManager.LJII);
    }

    @Override // X.C1DQ2
    public final boolean isPlaying() {
        TTVideoEngine tTVideoEngine = this.LIZIZ;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.C1DQ2
    public final void LIZIZ() {
        try {
            TTMusicFileLoader tTMusicFileLoader = this.LJI;
            if (tTMusicFileLoader != null) {
                tTMusicFileLoader.LIZIZ();
            }
            TTVideoEngine tTVideoEngine = this.LIZIZ;
            if (tTVideoEngine != null) {
                tTVideoEngine.pause();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.pl.ttm", "onlpau", "java/lang/Exception", ProfileManager.VERSION);
            LJIIJJI(e);
        }
    }

    @Override // X.C1DQ2
    public final int duration() {
        int duration = 0;
        try {
            TTVideoEngine tTVideoEngine = this.LIZIZ;
            if (tTVideoEngine == null) {
                return 0;
            }
            duration = tTVideoEngine.getDuration();
            return duration;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.pl.ttm", "du", "java/lang/Exception", ProfileManager.VERSION);
            LJIIJJI(e);
            return duration;
        }
    }

    @Override // X.C1DQ2
    public final void resume() {
        try {
            TTMusicFileLoader tTMusicFileLoader = this.LJI;
            if (tTMusicFileLoader != null) {
                tTMusicFileLoader.LIZIZ();
            }
            TTVideoEngine tTVideoEngine = this.LIZIZ;
            if (tTVideoEngine != null) {
                tTVideoEngine.play();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.pl.ttm", "res3", "java/lang/Exception", ProfileManager.VERSION);
            LJIIJJI(e);
        }
    }

    @Override // X.C1DQ2
    public final int LJFF() {
        try {
            TTMusicFileLoader tTMusicFileLoader = this.LJI;
            if (tTMusicFileLoader != null) {
                tTMusicFileLoader.LIZIZ();
            }
            TTVideoEngine tTVideoEngine = this.LIZIZ;
            if (tTVideoEngine != null) {
                return tTVideoEngine.getCurrentPlaybackTime();
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.pl.ttm", "cur1plti", "java/lang/Exception", ProfileManager.VERSION);
            LJIIJJI(e);
            return 0;
        }
    }

    @Override // X.C1DQ2
    public final void pause() {
        try {
            TTMusicFileLoader tTMusicFileLoader = this.LJI;
            if (tTMusicFileLoader != null) {
                tTMusicFileLoader.LIZIZ();
            }
            TTVideoEngine tTVideoEngine = this.LIZIZ;
            if (tTVideoEngine != null) {
                tTVideoEngine.pause();
            }
            TTVideoEngine tTVideoEngine2 = this.LIZIZ;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.stop();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.pl.ttm", "pau", "java/lang/Exception", ProfileManager.VERSION);
            LJIIJJI(e);
        }
    }

    @Override // X.C1DQ2
    public final void release() {
        try {
            AtomicInteger atomicInteger = MusicPlayerManager.LJ;
            atomicInteger.decrementAndGet();
            if (atomicInteger.get() == 0) {
                setVolume(1.0f, 1.0f);
                pause();
                TTVideoEngine tTVideoEngine = this.LIZIZ;
                if (tTVideoEngine != null) {
                    tTVideoEngine.stop();
                }
            }
            this.LIZIZ = null;
            C14IU c14iu = (C14IU) this.LJII.getValue();
            if (c14iu != null && Intrinsics.areEqual(MusicPlayerManager.LJII, c14iu)) {
                MusicPlayerManager.LJII = null;
            }
            InterfaceC20285014Ir interfaceC20285014Ir = this.LIZJ;
            if (interfaceC20285014Ir != null && Intrinsics.areEqual(MusicPlayerManager.LJI, interfaceC20285014Ir)) {
                MusicPlayerManager.LJI = null;
            }
            InterfaceC20284914Iq interfaceC20284914Iq = this.LIZLLL;
            if (interfaceC20284914Iq != null && Intrinsics.areEqual(MusicPlayerManager.LJFF, interfaceC20284914Iq)) {
                MusicPlayerManager.LJFF = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.pl.ttm", "rel", "java/lang/Exception", ProfileManager.VERSION);
            LJIIJJI(e);
        }
    }

    public final void onPlaySuccessEvent() {
        String currentPlayPath;
        String string;
        String currentPlayPath2;
        String string2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJIIIIZZ;
        C14IP c14ip = this.LJFF;
        if (c14ip != null) {
            C1DQS c1dqs = C13HU.LIZ;
            TTVideoEngine tTVideoEngine = this.LIZIZ;
            String currentPlayPath3 = null;
            if (tTVideoEngine != null) {
                currentPlayPath = tTVideoEngine.getCurrentPlayPath();
            } else {
                currentPlayPath = null;
            }
            C13HU.LIZIZ(new C19902912nI(currentPlayPath, PlayerType.SINGLE_INSTANCE, Integer.valueOf((int) jElapsedRealtime)));
            String str = c14ip.LJII;
            List<String> list = c14ip.LIZIZ;
            if (list != null) {
                string = list.toString();
            } else {
                string = null;
            }
            TTVideoEngine tTVideoEngine2 = this.LIZIZ;
            if (tTVideoEngine2 != null) {
                currentPlayPath2 = tTVideoEngine2.getCurrentPlayPath();
            } else {
                currentPlayPath2 = null;
            }
            Long lValueOf = Long.valueOf(jElapsedRealtime);
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("music_id", str);
            eventMapBuilder.appendParam("url", currentPlayPath2);
            eventMapBuilder.appendParam("time", lValueOf);
            eventMapBuilder.appendParam("url_list", string);
            eventMapBuilder.appendParam("is_use_tt_player", Boolean.TRUE);
            C1DQS c1dqs2 = C13HU.LIZ;
            if (c1dqs2 != null) {
                c1dqs2.onEventV3("download_play_succeed", eventMapBuilder.builder());
            }
            IMusicKitMonotorHelper iMusicKitMonotorHelper = (IMusicKitMonotorHelper) ServiceManagerExt.getOrNull(IMusicKitMonotorHelper.class);
            if (iMusicKitMonotorHelper != null) {
                List<String> list2 = c14ip.LIZIZ;
                if (list2 != null) {
                    string2 = list2.toString();
                } else {
                    string2 = null;
                }
                TTVideoEngine tTVideoEngine3 = this.LIZIZ;
                if (tTVideoEngine3 != null) {
                    currentPlayPath3 = tTVideoEngine3.getCurrentPlayPath();
                }
                iMusicKitMonotorHelper.LIZ(jElapsedRealtime, string2, currentPlayPath3, this.LIZ);
            }
        }
    }

    @Override // X.C1DQ2
    public final void LIZ(InterfaceC20284914Iq interfaceC20284914Iq) {
        this.LIZLLL = interfaceC20284914Iq;
    }

    @Override // X.C1DQ2
    public final void LIZLLL(InterfaceC20285014Ir interfaceC20285014Ir) {
        this.LIZJ = interfaceC20285014Ir;
    }

    @Override // X.C1DQ2
    public final void LJII(C14IU c14iu) {
        this.LJ = c14iu;
    }

    public final void LJIIJJI(final Exception exc) {
        MusicPlayerManager musicPlayerManager = MusicPlayerManager.LIZ;
        MusicPlayerManager.LIZ(new Runnable() { // from class: X.14IQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                ((C14IU) this.a.LJII.getValue()).LJJIZ(0, exc);
            }
        });
    }

    public TTMusicPlayer(String str) {
        this.LIZ = str;
        MusicPlayerManager.LJ.incrementAndGet();
        if (MusicPlayerManager.LIZIZ == null) {
            TTVideoEngine tTVideoEngine = new TTVideoEngine(AppContextManager.INSTANCE.getApplicationContext(), 0);
            MusicPlayerManager.LIZIZ = tTVideoEngine;
            Intrinsics.checkNotNull(tTVideoEngine);
            tTVideoEngine.setListener(MusicPlayerManager.LJIIIZ);
            TTVideoEngine tTVideoEngine2 = MusicPlayerManager.LIZIZ;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setIntOption(1136, 1);
            }
        }
        this.LIZIZ = MusicPlayerManager.LIZIZ;
        this.LJI = TTMusicFileLoader.LJII.getValue();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 197));
    }

    public final void onPlayFailEvent(Object obj) {
        String string;
        String currentPlayPath;
        String currentPlayPath2;
        String string2;
        String string3;
        String currentPlayPath3;
        String currentPlayPath4;
        String string4;
        String currentPlayPath5;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJIIIIZZ;
        C14IP c14ip = this.LJFF;
        if (c14ip != null) {
            String currentPlayPath6 = null;
            if (obj instanceof Exception) {
                C1DQS c1dqs = C13HU.LIZ;
                String str = c14ip.LJII;
                List<String> list = c14ip.LIZIZ;
                if (list != null) {
                    string3 = list.toString();
                } else {
                    string3 = null;
                }
                TTVideoEngine tTVideoEngine = this.LIZIZ;
                if (tTVideoEngine != null) {
                    currentPlayPath3 = tTVideoEngine.getCurrentPlayPath();
                } else {
                    currentPlayPath3 = null;
                }
                Throwable th = (Throwable) obj;
                C13HU.LIZJ(str, string3, currentPlayPath3, th.getMessage());
                TTVideoEngine tTVideoEngine2 = this.LIZIZ;
                if (tTVideoEngine2 != null) {
                    currentPlayPath4 = tTVideoEngine2.getCurrentPlayPath();
                } else {
                    currentPlayPath4 = null;
                }
                C13HU.LIZ(new C19903012nJ(currentPlayPath4, th.getMessage(), -1, PlayerType.SINGLE_INSTANCE));
                IMusicKitMonotorHelper iMusicKitMonotorHelper = (IMusicKitMonotorHelper) ServiceManagerExt.getOrNull(IMusicKitMonotorHelper.class);
                if (iMusicKitMonotorHelper != null) {
                    List<String> list2 = c14ip.LIZIZ;
                    if (list2 != null) {
                        string4 = list2.toString();
                    } else {
                        string4 = null;
                    }
                    TTVideoEngine tTVideoEngine3 = this.LIZIZ;
                    if (tTVideoEngine3 != null) {
                        currentPlayPath5 = tTVideoEngine3.getCurrentPlayPath();
                    } else {
                        currentPlayPath5 = null;
                    }
                    iMusicKitMonotorHelper.LIZJ(-1, string4, jElapsedRealtime, currentPlayPath5, th.getMessage(), this.LIZ);
                }
            }
            if (obj instanceof Error) {
                C1DQS c1dqs2 = C13HU.LIZ;
                String str2 = c14ip.LJII;
                List<String> list3 = c14ip.LIZIZ;
                if (list3 != null) {
                    string = list3.toString();
                } else {
                    string = null;
                }
                TTVideoEngine tTVideoEngine4 = this.LIZIZ;
                if (tTVideoEngine4 != null) {
                    currentPlayPath = tTVideoEngine4.getCurrentPlayPath();
                } else {
                    currentPlayPath = null;
                }
                Error error = (Error) obj;
                C13HU.LIZJ(str2, string, currentPlayPath, error.description);
                TTVideoEngine tTVideoEngine5 = this.LIZIZ;
                if (tTVideoEngine5 != null) {
                    currentPlayPath2 = tTVideoEngine5.getCurrentPlayPath();
                } else {
                    currentPlayPath2 = null;
                }
                C13HU.LIZ(new C19903012nJ(currentPlayPath2, error.description, Integer.valueOf(error.code), PlayerType.SINGLE_INSTANCE));
                IMusicKitMonotorHelper iMusicKitMonotorHelper2 = (IMusicKitMonotorHelper) ServiceManagerExt.getOrNull(IMusicKitMonotorHelper.class);
                if (iMusicKitMonotorHelper2 != null) {
                    int i = error.code;
                    List<String> list4 = c14ip.LIZIZ;
                    if (list4 != null) {
                        string2 = list4.toString();
                    } else {
                        string2 = null;
                    }
                    TTVideoEngine tTVideoEngine6 = this.LIZIZ;
                    if (tTVideoEngine6 != null) {
                        currentPlayPath6 = tTVideoEngine6.getCurrentPlayPath();
                    }
                    iMusicKitMonotorHelper2.LIZJ(i, string2, jElapsedRealtime, currentPlayPath6, error.description, this.LIZ);
                }
            }
        }
    }

    @Override // X.C1DQ2
    public final void setVolume(float f, float f2) {
        TTVideoEngine tTVideoEngine = this.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.setVolume(f, f2);
        }
    }

    @Override // X.C1DQ2
    public final void LJI(C14IP musicPlayModel, boolean z) {
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        LJIIJ(0, 0, musicPlayModel, z);
    }

    @Override // X.C1DQ2
    public final void LJIIIZ(int i, final C14IW c14iw) {
        TTVideoEngine tTVideoEngine = this.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.seekTo(i, new SeekCompletionListener() { // from class: X.14IS
                @Override // com.ss.ttvideoengine.SeekCompletionListener
                public final void onCompletion(boolean z) {
                    C14IW c14iw2 = c14iw;
                    if (c14iw2 != null) {
                        c14iw2.onCompletion(z);
                    }
                }
            });
        }
    }

    public final void LJIIL(float f, float f2, float f3) {
        boolean z;
        TTVideoEngine tTVideoEngine;
        if (f == Float.MIN_VALUE) {
            z = true;
        } else {
            z = false;
        }
        if (!z && f2 != Float.MIN_VALUE) {
            TTVideoEngine tTVideoEngine2 = this.LIZIZ;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setIntOption(329, 1);
            }
            TTVideoEngine tTVideoEngine3 = this.LIZIZ;
            if (tTVideoEngine3 != null) {
                tTVideoEngine3.setIntOption(343, 1);
            }
            IMusicPlayerExternalSettings iMusicPlayerExternalSettings = (IMusicPlayerExternalSettings) ServiceManagerExt.getOrNull(IMusicPlayerExternalSettings.class);
            if (iMusicPlayerExternalSettings != null) {
                float fLIZ = iMusicPlayerExternalSettings.LIZ();
                TTVideoEngine tTVideoEngine4 = this.LIZIZ;
                if (tTVideoEngine4 != null) {
                    tTVideoEngine4.setFloatOption(344, fLIZ);
                }
            }
            TTVideoEngine tTVideoEngine5 = this.LIZIZ;
            if (tTVideoEngine5 != null) {
                tTVideoEngine5.setFloatOption(345, f);
            }
            TTVideoEngine tTVideoEngine6 = this.LIZIZ;
            if (tTVideoEngine6 != null) {
                tTVideoEngine6.setFloatOption(346, f2);
            }
            if (f3 != Float.MIN_VALUE && (tTVideoEngine = this.LIZIZ) != null) {
                tTVideoEngine.setFloatOption(344, f3);
            }
            TTVideoEngine tTVideoEngine7 = this.LIZIZ;
            if (tTVideoEngine7 != null) {
                tTVideoEngine7.setIntOption(347, 1);
                return;
            }
            return;
        }
        TTVideoEngine tTVideoEngine8 = this.LIZIZ;
        if (tTVideoEngine8 == null) {
            return;
        }
        tTVideoEngine8.setIntOption(329, 0);
    }

    @Override // X.C1DQ2
    public final void LJ(int i, int i2, boolean z, final C14IW c14iw) {
        try {
            TTMusicFileLoader tTMusicFileLoader = this.LJI;
            if (tTMusicFileLoader != null) {
                tTMusicFileLoader.LIZIZ();
            }
            TTVideoEngine tTVideoEngine = this.LIZIZ;
            if (tTVideoEngine != null) {
                tTVideoEngine.setIntOption(24, i);
            }
            TTVideoEngine tTVideoEngine2 = this.LIZIZ;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setIntOption(25, i2);
            }
            TTVideoEngine tTVideoEngine3 = this.LIZIZ;
            if (tTVideoEngine3 != null) {
                tTVideoEngine3.seekTo(i, new SeekCompletionListener() { // from class: X.14IR
                    @Override // com.ss.ttvideoengine.SeekCompletionListener
                    public final void onCompletion(boolean z2) {
                        C14IW c14iw2 = c14iw;
                        if (c14iw2 != null) {
                            c14iw2.onCompletion(z2);
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.pl.ttm", "see", "java/lang/Exception", ProfileManager.VERSION);
            LJIIJJI(e);
        }
    }

    @Override // X.C1DQ2
    public final void LJIIJ(int i, int i2, C14IP musicPlayModel, boolean z) {
        TTVideoEngine tTVideoEngine;
        String str;
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        try {
            TTMusicFileLoader tTMusicFileLoader = this.LJI;
            if (tTMusicFileLoader != null) {
                tTMusicFileLoader.LIZIZ();
            }
            C20144913lE c20144913lE = C20145613lL.LIZ;
            c20144913lE.LIZ.set(1);
            c20144913lE.LIZIZ.set(0);
            boolean zIsEmpty = TextUtils.isEmpty(musicPlayModel.LIZ);
            boolean zIsEmpty2 = CollectionUtils.isEmpty(musicPlayModel.LIZIZ);
            if ((!zIsEmpty || !zIsEmpty2) && (tTVideoEngine = this.LIZIZ) != null) {
                tTVideoEngine.stop();
                LJIIL(musicPlayModel.LIZJ, musicPlayModel.LIZLLL, musicPlayModel.LJ);
                TTVideoEngine tTVideoEngine2 = this.LIZIZ;
                if (tTVideoEngine2 != null) {
                    tTVideoEngine2.setIntOption(24, i);
                }
                TTVideoEngine tTVideoEngine3 = this.LIZIZ;
                if (tTVideoEngine3 != null) {
                    tTVideoEngine3.setIntOption(25, i2);
                }
                TTVideoEngine tTVideoEngine4 = this.LIZIZ;
                if (tTVideoEngine4 != null) {
                    tTVideoEngine4.setIntOption(415, 1);
                }
                tTVideoEngine.setLooping(z);
                this.LJIIIIZZ = SystemClock.elapsedRealtime();
                HashMap<String, String> map = musicPlayModel.LJI;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        tTVideoEngine.setCustomHeader(entry.getKey(), entry.getValue());
                    }
                }
                if (zIsEmpty) {
                    if (!zIsEmpty2) {
                        String str2 = musicPlayModel.LJII;
                        if (str2 == null || str2.length() == 0) {
                            C20285214It.LIZ(new AbstractC20148613lp() { // from class: X.13lq
                            }, "music id is null");
                        }
                        List<String> list = musicPlayModel.LIZIZ;
                        if (list != null) {
                            str = list.get(0);
                        } else {
                            str = null;
                        }
                        String str3 = musicPlayModel.LJII;
                        Intrinsics.checkNotNullExpressionValue(str3, "getMusicId(...)");
                        String strLIZ = C14J3.LIZ(str, str3, musicPlayModel.LJIIIIZZ);
                        IMusicProviderConfig iMusicProviderConfig = (IMusicProviderConfig) ServiceManagerExt.getOrNull(IMusicProviderConfig.class);
                        if (iMusicProviderConfig != null) {
                            iMusicProviderConfig.LIZIZ(strLIZ, musicPlayModel.LJII, musicPlayModel.LIZIZ.toString());
                        }
                        C20141413kf c20141413kfLIZIZ = C20141413kf.LIZIZ();
                        List<String> list2 = musicPlayModel.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(list2, "getUrlList(...)");
                        String[] strArr = (String[]) list2.toArray(new String[0]);
                        tTVideoEngine.setDirectURL(c20141413kfLIZIZ.LIZLLL(strLIZ, true, (String[]) Arrays.copyOf(strArr, strArr.length)));
                    }
                } else {
                    tTVideoEngine.setLocalURL(musicPlayModel.LIZ);
                }
                this.LJFF = musicPlayModel;
                MusicPlayerManager musicPlayerManager = MusicPlayerManager.LIZ;
                MusicPlayerManager.LJII = (C14IU) this.LJII.getValue();
                MusicPlayerManager.LJI = this.LIZJ;
                MusicPlayerManager.LJFF = this.LIZLLL;
                tTVideoEngine.play();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.pl.ttm", "pl", "java/lang/Exception", ProfileManager.VERSION);
            LJIIJJI(e);
        }
    }
}
