package com.ss.android.ugc.aweme.notice.api.utils;

import Y.AConsumerS127S0100000_40;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS216S1100000_40;
import kotlin.jvm.internal.ALambdaS41S1101000_40;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes36.dex */
public final class NoticeApiCacheManager {
    public final Keva LIZ;
    public final Set<Integer> LIZIZ;

    public final void LJ(String nid) {
        Intrinsics.checkNotNullParameter(nid, "nid");
        LIZJ(new ALambdaS216S1100000_40(this, nid, 6));
    }

    public static String LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_notice_group_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static void LIZJ(Function0 function0) {
        Observable.just("").observeOn(Schedulers.single()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS896S0100000_12(function0, (Function0<Unit>) 601), 65), new AConsumerS127S0100000_40(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.notice.api.utils.NoticeApiCacheManager$postToSingleThread$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                CrashlyticsWrapper.catchException(new RuntimeException("oops, crash:", th));
                return Unit.INSTANCE;
            }
        }, 65));
    }

    public final String LIZLLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRspFromCache:");
        sb.append(i);
        IMLog.i("NoticeApiCacheManager", StringBuilderCache.release(sb));
        String stringJustDisk = this.LIZ.getStringJustDisk(LIZIZ(i), null);
        if (stringJustDisk == null) {
            return null;
        }
        return stringJustDisk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    public NoticeApiCacheManager(String curUserId) {
        ?? EmptyList;
        List<String> list;
        Intrinsics.checkNotNullParameter(curUserId, "curUserId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init with uid:");
        sb.append(curUserId);
        IMLog.i("NoticeApiCacheManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("notice_detail_cache_");
        sb2.append(curUserId);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb2), 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        String[] stringArray = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getStringArray("key_group_list", null);
        if (stringArray != null && (list = ArraysKt___ArraysKt.toList(stringArray)) != null) {
            EmptyList = new ArrayList();
            for (String str : list) {
                Intrinsics.checkNotNull(str);
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                if (intOrNull != null) {
                    EmptyList.add(intOrNull);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LIZIZ = CollectionsKt___CollectionsKt.toMutableSet(EmptyList);
    }

    public final void LIZ(int i, String rsp) {
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        LIZJ(new ALambdaS41S1101000_40(this, i, rsp, 1));
    }
}
