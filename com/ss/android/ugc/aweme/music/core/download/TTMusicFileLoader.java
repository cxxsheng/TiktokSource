package com.ss.android.ugc.aweme.music.core.download;

import X.C13VE;
import X.C13VH;
import X.C13VW;
import X.C20145313lI;
import X.C20145513lK;
import X.C20145613lL;
import X.C20146213lR;
import X.C20146313lS;
import X.C20148313lm;
import X.C20285214It;
import X.InterfaceC20145813lN;
import X.InterfaceC20148213ll;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalServiceDefault;
import com.ss.android.ugc.aweme.music.expect.IMusicKitMonotorHelper;
import com.ss.android.ugc.aweme.music.expect.IMusicProviderConfig;
import com.ss.android.ugc.aweme.music.service.MusicProviderConfigImpl;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.toutiao.proxyserver.Preloader;
import com.toutiao.proxyserver.Proxy;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS1025S0100000_40;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS91S1000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TTMusicFileLoader {
    public static final Lazy<TTMusicFileLoader> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(667));
    public boolean LIZ;
    public volatile boolean LJ;
    public final String LIZIZ = "TTMusicFileLoader";
    public final LinkedList<Pair<String, InterfaceC20148213ll>> LIZJ = new LinkedList<>();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(668));
    public final Function3<String, Long, Long, Unit> LJFF = new ALambdaS1025S0100000_40(this, 0);
    public final TTMusicFileLoader$finishListener$1 LJI = new C13VH() { // from class: com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader$finishListener$1
        @Override // X.C13VH
        public final void LIZ(int i, String path, String key) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(key, "key");
            C20148313lm c20148313lm = C20148313lm.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZIZ);
            sb.append(" onDownloadSuccess path=");
            sb.append(path);
            sb.append(", scene=");
            sb.append(i);
            sb.append(", key=");
            sb.append(key);
            C20285214It.LIZ(c20148313lm, StringBuilderCache.release(sb));
            if (i == 1) {
                this.LIZ.LJI(key, new ALambdaS91S1000000_40(path, 4));
            }
        }

        @Override // X.C13VH
        public final void LIZIZ(C20145313lI e, int i, String key) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(key, "key");
            String strLIZLLL = C13VE.LIZLLL(e.LIZJ);
            C20148313lm c20148313lm = C20148313lm.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZIZ);
            sb.append(" finishListener onDownloadFail scene=");
            sb.append(i);
            sb.append(", key=");
            sb.append(key);
            sb.append(", e=");
            sb.append(strLIZLLL);
            C20285214It.LIZ(c20148313lm, StringBuilderCache.release(sb));
            if (i == 1) {
                this.LIZ.LJI(key, new ALambdaS165S1100000_40(e, strLIZLLL, 18));
            }
        }
    };

    public final MusicPreloaderService LIZLLL() {
        return (MusicPreloaderService) this.LIZLLL.getValue();
    }

    public final synchronized void LJFF() {
        this.LIZJ.clear();
        C20148313lm c20148313lm = C20148313lm.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(" removeDownloadFinishListener 2");
        C20285214It.LIZ(c20148313lm, StringBuilderCache.release(sb));
        MusicPreloaderService musicPreloaderServiceLIZLLL = LIZLLL();
        if (musicPreloaderServiceLIZLLL != null) {
            musicPreloaderServiceLIZLLL.LJ(this.LJFF);
        }
        MusicPreloaderService musicPreloaderServiceLIZLLL2 = LIZLLL();
        if (musicPreloaderServiceLIZLLL2 != null) {
            musicPreloaderServiceLIZLLL2.LIZ(this.LJI);
        }
        this.LJ = false;
    }

    public final void LIZIZ() {
        IMusicProviderConfig iMusicProviderConfigLIZLLL;
        String strLIZ;
        MusicPreloaderService musicPreloaderServiceLIZLLL = LIZLLL();
        if (musicPreloaderServiceLIZLLL != null) {
            musicPreloaderServiceLIZLLL.LIZLLL();
        }
        if (!this.LIZ) {
            this.LIZ = true;
            Proxy.LJIIIZ = new InterfaceC20145813lN() { // from class: X.13lk
                @Override // X.InterfaceC20145813lN
                public final void LIZ(String str, int i) {
                    IMusicKitMonotorHelper iMusicKitMonotorHelper = (IMusicKitMonotorHelper) ServiceManagerExt.getOrNull(IMusicKitMonotorHelper.class);
                    if (iMusicKitMonotorHelper != null) {
                        iMusicKitMonotorHelper.LIZLLL(i, str);
                    }
                }

                @Override // X.InterfaceC20145813lN
                public final void LIZIZ(int i, String str, Exception exc) {
                    IMusicKitMonotorHelper iMusicKitMonotorHelper = (IMusicKitMonotorHelper) ServiceManagerExt.getOrNull(IMusicKitMonotorHelper.class);
                    if (iMusicKitMonotorHelper != null) {
                        iMusicKitMonotorHelper.LIZIZ(i, str, exc);
                    }
                }
            };
        }
        if (Proxy.LIZIZ != null) {
            return;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicProviderConfig.class, false);
        if (serviceFromMap != null) {
            iMusicProviderConfigLIZLLL = (IMusicProviderConfig) serviceFromMap;
        } else {
            iMusicProviderConfigLIZLLL = MusicProviderConfigImpl.LIZLLL();
        }
        if (iMusicProviderConfigLIZLLL != null) {
            strLIZ = iMusicProviderConfigLIZLLL.LIZ();
        } else {
            strLIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            try {
                if (!FileUtils.LIZ(strLIZ)) {
                    FileUtils.LIZJ(strLIZ, false);
                }
                Proxy.LIZLLL(new C13VW(new File(strLIZ)), AppContextManager.INSTANCE.getApplicationContext());
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.do.ttm5", "chin", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJI(key, AFLambdaS398S0000000_40.get$arr$(88));
    }

    public final synchronized LinkedList<Pair<String, InterfaceC20148213ll>> LIZJ(String str) {
        LinkedList<Pair<String, InterfaceC20148213ll>> linkedList;
        linkedList = new LinkedList<>();
        Iterator<Pair<String, InterfaceC20148213ll>> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Pair<String, InterfaceC20148213ll> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair<String, InterfaceC20148213ll> pair = next;
            if (Intrinsics.areEqual(pair.getFirst(), str)) {
                linkedList.add(pair);
            }
        }
        return linkedList;
    }

    public final synchronized void LJI(String str, Function1<? super InterfaceC20148213ll, Unit> function1) {
        LinkedList<Pair<String, InterfaceC20148213ll>> linkedListLIZJ = LIZJ(str);
        if (linkedListLIZJ.size() == 0) {
            return;
        }
        Iterator<Pair<String, InterfaceC20148213ll>> it = linkedListLIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Pair<String, InterfaceC20148213ll> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair<String, InterfaceC20148213ll> pair = next;
            function1.invoke(pair.getSecond());
            this.LIZJ.remove(pair);
        }
        if (this.LIZJ.isEmpty()) {
            C20148313lm c20148313lm = C20148313lm.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append(" removeDownloadFinishListener 1");
            C20285214It.LIZ(c20148313lm, StringBuilderCache.release(sb));
            MusicPreloaderService musicPreloaderServiceLIZLLL = LIZLLL();
            if (musicPreloaderServiceLIZLLL != null) {
                musicPreloaderServiceLIZLLL.LJ(this.LJFF);
            }
            MusicPreloaderService musicPreloaderServiceLIZLLL2 = LIZLLL();
            if (musicPreloaderServiceLIZLLL2 != null) {
                musicPreloaderServiceLIZLLL2.LIZ(this.LJI);
            }
            this.LJ = false;
        }
    }

    public final void LJ(String downloadKey, String str, boolean z, List<String> urls, InterfaceC20148213ll listener) {
        Intrinsics.checkNotNullParameter(downloadKey, "downloadKey");
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ();
        C20145613lL.LIZ.LIZ.set(2);
        synchronized (this) {
            C20148313lm c20148313lm = C20148313lm.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append(" registerListener: ");
            sb.append(downloadKey);
            sb.append(" ,");
            sb.append(downloadKey.hashCode());
            sb.append(" listener ");
            sb.append(listener.hashCode());
            C20285214It.LIZ(c20148313lm, StringBuilderCache.release(sb));
            this.LIZJ.add(new Pair<>(downloadKey, listener));
            if (this.LJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZIZ);
                sb2.append(" setDownloadFinishListener 1");
                C20285214It.LIZ(c20148313lm, StringBuilderCache.release(sb2));
                MusicPreloaderService musicPreloaderServiceLIZLLL = LIZLLL();
                if (musicPreloaderServiceLIZLLL != null) {
                    musicPreloaderServiceLIZLLL.LIZIZ(this.LJI);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZIZ);
                sb3.append(" setDownloadFinishListener 2");
                C20285214It.LIZ(c20148313lm, StringBuilderCache.release(sb3));
                MusicPreloaderService musicPreloaderServiceLIZLLL2 = LIZLLL();
                if (musicPreloaderServiceLIZLLL2 != null) {
                    musicPreloaderServiceLIZLLL2.LIZIZ(this.LJI);
                }
                MusicPreloaderService musicPreloaderServiceLIZLLL3 = LIZLLL();
                if (musicPreloaderServiceLIZLLL3 != null) {
                    musicPreloaderServiceLIZLLL3.LIZJ(this.LJFF);
                }
                this.LJ = true;
            }
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C20146213lR("cache_scene", "music"));
        if (z) {
            listMutableListOf.add(new C20146213lR("cookie", CookieManager.getInstance().getCookie(str)));
        }
        listener.onStart();
        Object iMusicExternalServiceDefault = new IMusicExternalServiceDefault();
        Object orNull = ServiceManagerExt.getOrNull((Class<Object>) IMusicExternalService.class);
        if (orNull != null) {
            iMusicExternalServiceDefault = orNull;
        }
        int iLJIIJJI = ((IMusicExternalService) iMusicExternalServiceDefault).LJIIIZ().LJIIJJI();
        Preloader preloaderLIZIZ = Preloader.LIZIZ();
        String[] strArr = (String[]) urls.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        preloaderLIZIZ.getClass();
        if (!TextUtils.isEmpty(downloadKey) && strArr2 != null && strArr2.length > 0) {
            preloaderLIZIZ.LIZLLL(iLJIIJJI, downloadKey, listMutableListOf, null, new C20145513lK(C20146313lS.LJFF(strArr2)), true);
        }
    }
}
