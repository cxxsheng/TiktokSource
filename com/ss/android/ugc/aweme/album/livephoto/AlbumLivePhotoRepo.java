package com.ss.android.ugc.aweme.album.livephoto;

import X.C1868270ybm;
import X.C535720Ksx;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class AlbumLivePhotoRepo {
    public static volatile Effect LIZJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(66));
    public static volatile ConcurrentHashMap<String, AlbumLivePhotoEntity> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(65));

    public static Keva LJ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZ() {
        ConcurrentHashMap<String, AlbumLivePhotoEntity> concurrentHashMap = LIZIZ;
        LIZIZ = new ConcurrentHashMap<>();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus((CoroutineContext) LIZLLL.getValue()), null, new AlbumLivePhotoRepo$clearMemoryCache$1(concurrentHashMap, null), 2, null);
    }

    public static boolean LIZJ() {
        boolean z = LJ().getBoolean("has_aweme_live", false);
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getHasAwemeLive] result:");
        sb.append(z);
        c1868270ybm.LJIIJJI("album_livephoto", StringBuilderCache.release(sb));
        return z;
    }

    public static boolean LIZLLL() {
        boolean z = LJ().getBoolean("has_system_live", false);
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getHasSystemLive] result:");
        sb.append(z);
        c1868270ybm.LJIIJJI("album_livephoto", StringBuilderCache.release(sb));
        return z;
    }

    public static void LIZIZ() {
        if (LIZIZ.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap<String, AlbumLivePhotoEntity> concurrentHashMap = LIZIZ;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator<Map.Entry<String, AlbumLivePhotoEntity>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        Lazy<AlbumLivePhotoDatabase> lazy = AlbumLivePhotoDatabase.LIZ;
        C535720Ksx.LIZ().LIZJ().LIZ(arrayList);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[commitUpdate] all memory size:");
        sb.append(arrayList.size());
        sb.append(" cost:");
        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb.append("ms. ");
        c1868270ybm.LJIIJJI("album_live_photo_repo", StringBuilderCache.release(sb));
    }

    public static void LJFF(LifecycleCoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        BuildersKt__Builders_commonKt.launch$default(scope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus((CoroutineContext) LIZLLL.getValue()), null, new AlbumLivePhotoRepo$init$1(null), 2, null);
        if (!LJ().contains("last_clear_time")) {
            LJ().storeLong("last_clear_time", System.currentTimeMillis());
        }
    }
}
