package com.ss.android.ugc.aweme.music;

import X.C13VI;
import X.C20062113Uy;
import X.InterfaceC20053613Rr;
import com.ss.android.ugc.aweme.music.core.download.MusicPreloaderService;
import com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader$finishListener$1;
import com.ss.android.ugc.aweme.video.preload.VideoCachePreloader;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class MusicPreloaderServiceImpl implements MusicPreloaderService {
    public static volatile MusicPreloaderServiceImpl LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(326));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(665));

    public static MusicPreloaderServiceImpl LJFF() {
        if (LIZJ == null) {
            synchronized (MusicPreloaderServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new MusicPreloaderServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.music.core.download.MusicPreloaderService
    public final void LIZLLL() {
        File file = VideoCachePreloader.LJIILLIIL;
        C20062113Uy.LIZ.LJJIJ();
    }

    @Override // com.ss.android.ugc.aweme.music.core.download.MusicPreloaderService
    public final void LIZJ(final Function3<? super String, ? super Long, ? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC20053613Rr interfaceC20053613Rr = new InterfaceC20053613Rr() { // from class: X.0cee
            @Override // X.InterfaceC20053613Rr
            public final /* synthetic */ void onAllUrlInvalid(String str, boolean z) {
            }

            @Override // X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                C1024360ced.LIZ(this, j, j2, str);
            }

            @Override // X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
                C1024360ced.LIZIZ(this, i, jSONObject);
            }

            @Override // X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
                C1024360ced.LIZJ(this, str, i, i2, str2);
            }

            @Override // X.InterfaceC20053613Rr
            public final void onDownloadProgress(String str, long j, long j2) {
                Function3<String, Long, Long, Unit> function3 = listener;
                Intrinsics.checkNotNull(str);
                function3.invoke(str, Long.valueOf(j), Long.valueOf(j2));
            }
        };
        ((ConcurrentHashMap) this.LIZ.getValue()).put(listener, interfaceC20053613Rr);
        File file = VideoCachePreloader.LJIILLIIL;
        C20062113Uy.LIZ.LJJIJLIJ(interfaceC20053613Rr);
    }

    @Override // com.ss.android.ugc.aweme.music.core.download.MusicPreloaderService
    public final void LJ(Function3<? super String, ? super Long, ? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC20053613Rr interfaceC20053613Rr = (InterfaceC20053613Rr) ((ConcurrentHashMap) this.LIZ.getValue()).remove(listener);
        File file = VideoCachePreloader.LJIILLIIL;
        C20062113Uy.LIZ.LJFF(interfaceC20053613Rr);
    }

    @Override // com.ss.android.ugc.aweme.music.core.download.MusicPreloaderService
    public final void LIZ(TTMusicFileLoader$finishListener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object objRemove = ((ConcurrentHashMap) this.LIZIZ.getValue()).remove(listener);
        if (objRemove != null) {
            File file = VideoCachePreloader.LJIILLIIL;
            VideoCachePreloader videoCachePreloader = C20062113Uy.LIZ;
            WeakReference<C13VI> weakReference = videoCachePreloader.LJIIL;
            if (weakReference != null && weakReference.get() == objRemove) {
                videoCachePreloader.LJIIL = null;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.music.core.download.MusicPreloaderService
    public final void LIZIZ(final TTMusicFileLoader$finishListener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C13VI c13vi = new C13VI() { // from class: X.13VG
            @Override // X.C13VI
            public final void LIZ(int i, String path, String key) {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(key, "key");
                listener.LIZ(i, path, key);
            }

            @Override // X.C13VI
            public final void LIZIZ(C20145313lI e, int i, String key) {
                Intrinsics.checkNotNullParameter(e, "e");
                Intrinsics.checkNotNullParameter(key, "key");
                listener.LIZIZ(e, i, key);
            }
        };
        ((ConcurrentHashMap) this.LIZIZ.getValue()).put(listener, c13vi);
        File file = VideoCachePreloader.LJIILLIIL;
        VideoCachePreloader videoCachePreloader = C20062113Uy.LIZ;
        videoCachePreloader.getClass();
        videoCachePreloader.LJIIL = new WeakReference<>(c13vi);
    }
}
