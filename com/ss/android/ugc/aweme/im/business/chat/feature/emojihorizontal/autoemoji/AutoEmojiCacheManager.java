package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.AbstractC1735650v9s;
import X.C0FQE;
import X.C1734760v8R;
import X.C1735390v9S;
import X.C1735540v9h;
import X.C1735580v9l;
import X.C1735630v9q;
import X.C1735640v9r;
import X.C1735700v9x;
import X.C1735710v9y;
import X.C1750190vXK;
import X.C1789570wYq;
import X.C196500iW;
import X.C19909112oI;
import X.C551910Ldy;
import X.InterfaceC1735610v9o;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.AutoEmojiDatabase;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.EmojisResponse;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAutoEmojiCacheExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAutoEmojiCacheSetting;
import com.ss.android.ugc.aweme.im.sdk.model.AutoEmojiIntervene;
import com.ss.android.ugc.aweme.im.sdk.model.ClearCacheStrategy;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes29.dex */
public final class AutoEmojiCacheManager {
    public static boolean LIZIZ;
    public static int LIZJ;
    public static final Lazy<Integer> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(327));
    public static final Lazy<Integer> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(328));
    public static long LJFF;
    public static final Lazy<LruCache<String, Pair<Long, EmojisResponse>>> LJI;
    public static boolean LJII;
    public final CoroutineScope LIZ;

    static {
        IMKevaConfig.Companion.getClass();
        LJFF = C1750190vXK.LIZ().getAutoEmojiWarmupFinishTime();
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(329));
    }

    public final synchronized void LJI() {
        long jLIZIZ;
        if (LJII) {
            return;
        }
        LJII = true;
        try {
            jLIZIZ = C1735640v9r.LIZIZ();
            IMKevaConfig.Companion.getClass();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut20.aut11", "trtri1dbsi", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZLLL("AutoEmojiCache", "tryTrimDb error", e);
        }
        if (jLIZIZ - C1750190vXK.LIZ().getAutoEmojiTrimDbTime() < LIZLLL.getValue().intValue()) {
            return;
        }
        IMLog.LIZIZ("AutoEmojiCache", "tryTrimDb, 清理DB start");
        AutoEmojiDatabase autoEmojiDatabaseLIZIZ = C1789570wYq.LIZ.LIZIZ();
        if (autoEmojiDatabaseLIZIZ == null) {
            return;
        }
        autoEmojiDatabaseLIZIZ.LIZJ().LJIIIZ(ABAutoEmojiCacheSetting.LIZ().LJII(), jLIZIZ - ABAutoEmojiCacheSetting.LIZ().LIZJ());
        autoEmojiDatabaseLIZIZ.LIZLLL().LIZLLL(ABAutoEmojiCacheSetting.LIZ().LJII());
        IMLog.LIZIZ("AutoEmojiCache", "tryTrimDb, 清理DB end");
        C1750190vXK.LIZ().setAutoEmojiTrimDbTime(jLIZIZ);
    }

    public AutoEmojiCacheManager(CoroutineScope vmScope) {
        Intrinsics.checkNotNullParameter(vmScope, "vmScope");
        this.LIZ = vmScope;
    }

    public static boolean LIZLLL(String str) {
        AutoEmojiIntervene autoEmojiInterveneLIZJ = IMResourceManager.LIZ.LIZJ();
        if (autoEmojiInterveneLIZJ == null) {
            IMLog.LIZIZ("AutoEmojiCache", "isInterveneKeyword haven't intervene data");
            return false;
        }
        List<String> queryFilter = autoEmojiInterveneLIZJ.getQueryFilter();
        if (queryFilter == null || !queryFilter.contains(str)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(EmojisResponse emojisResponse) {
        C1735390v9S c1735390v9SLJJLIIIJLLLLLLLZ;
        List<C1734760v8R> listLIZJ;
        List<String> stickerIdFilter;
        C1735390v9S c1735390v9SLJJLIIIJLLLLLLLZ2;
        if (emojisResponse != null && (c1735390v9SLJJLIIIJLLLLLLLZ = emojisResponse.LJJLIIIJLLLLLLLZ()) != null && (listLIZJ = c1735390v9SLJJLIIIJLLLLLLLZ.LIZJ()) != null) {
            AutoEmojiIntervene autoEmojiInterveneLIZJ = IMResourceManager.LIZ.LIZJ();
            if (autoEmojiInterveneLIZJ != null && (stickerIdFilter = autoEmojiInterveneLIZJ.getStickerIdFilter()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLIZJ) {
                    if (!CollectionsKt___CollectionsKt.contains(stickerIdFilter, ((C1734760v8R) obj).LIZLLL())) {
                        arrayList.add(obj);
                    }
                }
                List<C1734760v8R> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                if (emojisResponse != null && (c1735390v9SLJJLIIIJLLLLLLLZ2 = emojisResponse.LJJLIIIJLLLLLLLZ()) != null) {
                    c1735390v9SLJJLIIIJLLLLLLLZ2.LJ(mutableList);
                    return;
                }
                return;
            }
            IMLog.LIZIZ("AutoEmojiCache", "isInterveneKeyword haven't intervene data");
        }
    }

    public static boolean LJ(Long l, String str) {
        boolean z;
        int clearMode;
        long clearTimeStamp;
        List<String> specifiedQueries;
        if (C196500iW.LIZ != 1) {
            return true;
        }
        IMResourceManager iMResourceManager = IMResourceManager.LIZ;
        AutoEmojiIntervene autoEmojiInterveneLIZJ = iMResourceManager.LIZJ();
        if (autoEmojiInterveneLIZJ == null) {
            IMLog.i("AutoEmojiCacheUtils", "isInterveneKeyword haven't intervene data");
            z = true;
        } else {
            z = !autoEmojiInterveneLIZJ.getDisableCache();
        }
        if (!z) {
            IMLog.i("AutoEmojiCache", "disable all cache");
            return false;
        }
        AutoEmojiIntervene autoEmojiInterveneLIZJ2 = iMResourceManager.LIZJ();
        if (autoEmojiInterveneLIZJ2 == null) {
            IMLog.i("AutoEmojiCacheUtils", "isInterveneKeyword haven't intervene data");
            clearMode = -1;
        } else {
            ClearCacheStrategy cacheClear = autoEmojiInterveneLIZJ2.getCacheClear();
            if (cacheClear != null) {
                clearMode = cacheClear.getClearMode();
            } else {
                clearMode = 0;
            }
        }
        AutoEmojiIntervene autoEmojiInterveneLIZJ3 = iMResourceManager.LIZJ();
        if (autoEmojiInterveneLIZJ3 == null) {
            IMLog.i("AutoEmojiCacheUtils", "isInterveneKeyword haven't intervene data");
            clearTimeStamp = -1;
        } else {
            ClearCacheStrategy cacheClear2 = autoEmojiInterveneLIZJ3.getCacheClear();
            if (cacheClear2 != null) {
                clearTimeStamp = cacheClear2.getClearTimeStamp();
            } else {
                clearTimeStamp = 0;
            }
        }
        if (clearMode == 1 && l != null && clearTimeStamp > l.longValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disable cache before ");
            sb.append(clearTimeStamp);
            sb.append(", clearMode = ");
            sb.append(clearMode);
            sb.append(", keyword = ");
            sb.append(str);
            sb.append(", cacheupdateTime = ");
            sb.append(l);
            IMLog.i("AutoEmojiCache", StringBuilderCache.release(sb));
            return false;
        }
        AutoEmojiIntervene autoEmojiInterveneLIZJ4 = iMResourceManager.LIZJ();
        if (autoEmojiInterveneLIZJ4 == null) {
            IMLog.i("AutoEmojiCacheUtils", "isInterveneKeyword haven't intervene data");
        } else {
            ClearCacheStrategy cacheClear3 = autoEmojiInterveneLIZJ4.getCacheClear();
            if (cacheClear3 != null) {
                specifiedQueries = cacheClear3.getSpecifiedQueries();
            }
            if (clearMode == 2 || l == null || clearTimeStamp <= l.longValue() || specifiedQueries == null || !specifiedQueries.contains(str)) {
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("disable cache before ");
            sb2.append(clearTimeStamp);
            sb2.append(", clearMode = ");
            sb2.append(clearMode);
            sb2.append(", keyword = ");
            sb2.append(str);
            sb2.append(", cacheupdateTime = ");
            sb2.append(l);
            IMLog.i("AutoEmojiCache", StringBuilderCache.release(sb2));
            return false;
        }
        specifiedQueries = null;
        if (clearMode == 2) {
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(long r17, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r19) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager.LIZJ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJIIIIZZ(C551910Ldy c551910Ldy, Integer num, boolean z) {
        String checksum;
        int i;
        boolean z2;
        List<C1734760v8R> arrayList;
        try {
            IMResourceManager iMResourceManager = IMResourceManager.LIZ;
            AutoEmojiIntervene autoEmojiInterveneLIZJ = iMResourceManager.LIZJ();
            if (autoEmojiInterveneLIZJ != null) {
                checksum = autoEmojiInterveneLIZJ.getChecksum();
            } else {
                checksum = null;
            }
            ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
            String strLIZ = C19909112oI.LIZ();
            String str = c551910Ldy.LIZ;
            String str2 = c551910Ldy.LIZIZ;
            Boolean bool = Boolean.FALSE;
            String str3 = c551910Ldy.LIZJ;
            String str4 = c551910Ldy.LIZLLL;
            int i2 = c551910Ldy.LJ;
            boolean zLJJJI = PlatformAbility.LIZIZ.getProfile().LJJJI();
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            EmojisResponse emojisResponseBlockingFirst = chatRoomApi.searchEmoticon(strLIZ, str, 0, str2, bool, str3, str4, i2, null, zLJJJI ? 1 : 0, i, 0, checksum, C0FQE.LIZIZ().recommendAgeStage, C0FQE.LIZIZ().getGender()).blockingFirst();
            if (emojisResponseBlockingFirst != null) {
                if (C196500iW.LIZ == 1) {
                    C1735390v9S c1735390v9SLJJLIIIJLLLLLLLZ = emojisResponseBlockingFirst.LJJLIIIJLLLLLLLZ();
                    if (c1735390v9SLJJLIIIJLLLLLLLZ == null || (arrayList = c1735390v9SLJJLIIIJLLLLLLLZ.LIZJ()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    z2 = true;
                    LJII(c551910Ldy, emojisResponseBlockingFirst, arrayList, num, C1735700v9x.LIZ);
                } else {
                    z2 = true;
                    LJFF(c551910Ldy, emojisResponseBlockingFirst, num, "warm_up");
                }
                if (emojisResponseBlockingFirst.LJJLIIIJLJLI() != null) {
                    z2 = false;
                }
                iMResourceManager.LJIIJJI(z2, emojisResponseBlockingFirst.LJJLIIIJLJLI(), "warmup");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut20.aut11", "war4oned", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("warmupOneData searchEmoticon request:");
            sb.append(c551910Ldy);
            sb.append(",error");
            IMLog.LIZLLL("AutoEmojiCache", StringBuilderCache.release(sb), e);
        }
    }

    public static void LJFF(C551910Ldy c551910Ldy, EmojisResponse emojisResponse, Integer num, String str) {
        AutoEmojiDatabase autoEmojiDatabaseLIZIZ = C1789570wYq.LIZ.LIZIZ();
        if (autoEmojiDatabaseLIZIZ == null) {
            return;
        }
        InterfaceC1735610v9o interfaceC1735610v9oLIZJ = autoEmojiDatabaseLIZIZ.LIZJ();
        C1735630v9q c1735630v9q = new C1735630v9q();
        String str2 = c551910Ldy.LIZ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c1735630v9q.LIZ = str2;
        c1735630v9q.LIZIZ = emojisResponse;
        c1735630v9q.LJ = str;
        c1735630v9q.LIZLLL = num;
        c1735630v9q.LIZJ = Long.valueOf(C1735640v9r.LIZIZ());
        c1735630v9q.LJFF = 1;
        interfaceC1735610v9oLIZJ.LJIIIIZZ(c1735630v9q);
    }

    public static String LIZ(EmojisResponse emojisResponse, Long l, String str, Function0 function0) {
        if (emojisResponse != null && l != null) {
            if (!LJ(l, str)) {
                return "skip_cache_disable";
            }
            C1735540v9h c1735540v9hLIZ = ABAutoEmojiCacheSetting.LIZ();
            long jLIZIZ = C1735640v9r.LIZIZ() - l.longValue();
            if (jLIZIZ > c1735540v9hLIZ.LIZJ()) {
                return "skip_drop";
            }
            if (jLIZIZ > c1735540v9hLIZ.LIZLLL()) {
                if ((((Number) ABAutoEmojiCacheExp.LIZ.getValue()).intValue() & 2) == 2) {
                    function0.invoke();
                    return null;
                }
                return "skip_expired";
            }
            return null;
        }
        return "skip_unknown_error";
    }

    public final void LJII(C551910Ldy request, EmojisResponse emojisResponse, List<C1734760v8R> allData, Integer num, AbstractC1735650v9s dataSource) {
        List<C1734760v8R> arrayList;
        List<C1734760v8R> arrayList2;
        long jLIZIZ;
        EmojisResponse emojisResponse2;
        C1735390v9S c1735390v9SLJJLIIIJLLLLLLLZ;
        long jLIZIZ2;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(emojisResponse, "emojisResponse");
        Intrinsics.checkNotNullParameter(allData, "allData");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!LJ(emojisResponse.e, request.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCache ");
            sb.append(request.LIZ);
            sb.append(", intervene, not store");
            IMLog.i("AutoEmojiCache", StringBuilderCache.release(sb));
            return;
        }
        if (dataSource instanceof C1735710v9y) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateCache ");
            sb2.append(request.LIZ);
            sb2.append(" is memCache, not store");
            IMLog.LIZIZ("AutoEmojiCache", StringBuilderCache.release(sb2));
            return;
        }
        if (request.LJFF == 0) {
            LruCache lruCacheLIZ = C1735640v9r.LIZ();
            String str = request.LIZ;
            Long l = emojisResponse.e;
            if (l != null) {
                jLIZIZ2 = l.longValue();
            } else {
                jLIZIZ2 = C1735640v9r.LIZIZ();
            }
            lruCacheLIZ.put(str, new Pair(Long.valueOf(jLIZIZ2), emojisResponse));
        } else {
            Pair pair = (Pair) C1735640v9r.LIZ().get(request.LIZ);
            if (pair == null || (emojisResponse2 = (EmojisResponse) pair.getSecond()) == null || (c1735390v9SLJJLIIIJLLLLLLLZ = emojisResponse2.LJJLIIIJLLLLLLLZ()) == null || (arrayList = c1735390v9SLJJLIIIJLLLLLLLZ.LIZJ()) == null) {
                arrayList = new ArrayList<>();
            }
            int iMin = Math.min(request.LJFF, arrayList.size());
            if (iMin > 0) {
                arrayList2 = arrayList.subList(0, iMin);
            } else {
                arrayList2 = new ArrayList<>();
            }
            arrayList2.addAll(allData);
            C1735390v9S c1735390v9SLJJLIIIJLLLLLLLZ2 = emojisResponse.LJJLIIIJLLLLLLLZ();
            if (c1735390v9SLJJLIIIJLLLLLLLZ2 != null) {
                c1735390v9SLJJLIIIJLLLLLLLZ2.LJ(arrayList2);
            }
            LruCache lruCacheLIZ2 = C1735640v9r.LIZ();
            String str2 = request.LIZ;
            Long l2 = emojisResponse.e;
            if (l2 != null) {
                jLIZIZ = l2.longValue();
            } else {
                jLIZIZ = C1735640v9r.LIZIZ();
            }
            lruCacheLIZ2.put(str2, new Pair(Long.valueOf(jLIZIZ), emojisResponse));
        }
        if (dataSource instanceof C1735580v9l) {
            IMLog.LIZIZ("AutoEmojiCache", "updateCache " + request.LIZ + " is dbcache, not store");
            return;
        }
        if (LIZLLL(request.LIZ)) {
            IMLog.LIZIZ("AutoEmojiCache", "updateCache, but " + request.LIZ + " is intervene ,skip");
            return;
        }
        if (allData.isEmpty()) {
            IMLog.LIZIZ("AutoEmojiCache", "updateCache, but " + request.LIZ + " no data ,skip");
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AutoEmojiCacheManager$updateCachePartial$1(this, request, emojisResponse, num, null), 2, null);
    }
}
