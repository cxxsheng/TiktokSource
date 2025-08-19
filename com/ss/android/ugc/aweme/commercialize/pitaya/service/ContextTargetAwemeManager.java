package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C20021113Fe;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.commercialize.rank.IContextTargetAdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ContextTargetAwemeManager implements IContextTargetAdService {
    public static final Lazy<AdPitayaReRankClientAbModel> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(215));
    public static final ContextTargetAwemeManager$Companion$observableAwemeMap$1 LIZIZ = new ContextTargetAwemeManager$Companion$observableAwemeMap$1();
    public static final ContextTargetAwemeManager$Companion$contextTargetAdMap$1 LIZJ = new WriteThreadSafeLinkedHashMap<String, Aweme>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.service.ContextTargetAwemeManager$Companion$contextTargetAdMap$1
        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        public /* bridge */ boolean containsValue(Aweme aweme) {
            return super.containsValue((Object) aweme);
        }

        public /* bridge */ Aweme get(String str) {
            return (Aweme) super.get((Object) str);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return containsKey((String) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (!(obj instanceof Aweme)) {
                return false;
            }
            return containsValue((Aweme) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Aweme get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Aweme remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, ? extends Aweme> eldest) {
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            if (size() > ContextTargetAwemeManager.LIZ.getValue().LJJIFFI()) {
                return true;
            }
            return false;
        }

        public /* bridge */ Aweme remove(String str) {
            return (Aweme) super.remove((Object) str);
        }

        public /* bridge */ Aweme getOrDefault(String str, Aweme aweme) {
            return (Aweme) super.getOrDefault((Object) str, (String) aweme);
        }

        public /* bridge */ boolean remove(String str, Aweme aweme) {
            return super.remove((Object) str, (Object) aweme);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            if (!(obj instanceof String)) {
                return obj2;
            }
            return getOrDefault((String) obj, (Aweme) obj2);
        }

        public final /* bridge */ Aweme getOrDefault(Object obj, Aweme aweme) {
            if (!(obj instanceof String)) {
                return aweme;
            }
            return getOrDefault((String) obj, aweme);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (!(obj instanceof String) || !(obj2 instanceof Aweme)) {
                return false;
            }
            return remove((String) obj, (Aweme) obj2);
        }
    };
    public static volatile ContextTargetAwemeManager LIZLLL;

    public static ContextTargetAwemeManager LIZIZ() {
        if (LIZLLL == null) {
            synchronized (ContextTargetAwemeManager.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ContextTargetAwemeManager();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.rank.IContextTargetAdService
    public final boolean LIZ(Aweme adAweme) {
        ExtraInfoModel extraInfoModel;
        String bindAwemeId;
        String bindAdId;
        Long adId;
        Intrinsics.checkNotNullParameter(adAweme, "adAweme");
        if (!adAweme.isAd() || (extraInfoModel = adAweme.getExtraInfoModel()) == null || (bindAwemeId = extraInfoModel.getBindAwemeId()) == null) {
            return false;
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(bindAwemeId);
        Long adId2 = null;
        if (awemeById != null) {
            ExtraInfoModel extraInfoModel2 = awemeById.getExtraInfoModel();
            if (extraInfoModel2 != null) {
                bindAdId = extraInfoModel2.getBindAdId();
            } else {
                bindAdId = null;
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(adAweme);
            if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null && Intrinsics.areEqual(bindAdId, String.valueOf(adId.longValue()))) {
                ContextTargetAwemeManager$Companion$observableAwemeMap$1 contextTargetAwemeManager$Companion$observableAwemeMap$1 = LIZIZ;
                String aid = awemeById.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                String groupIdForMob = awemeById.getGroupIdForMob();
                if (groupIdForMob == null) {
                    groupIdForMob = "";
                }
                contextTargetAwemeManager$Companion$observableAwemeMap$1.put(bindAwemeId, new C20021113Fe(adAweme, aid, groupIdForMob));
                ContextTargetAwemeManager$Companion$contextTargetAdMap$1 contextTargetAwemeManager$Companion$contextTargetAdMap$1 = LIZJ;
                String aid2 = adAweme.getAid();
                if (aid2 != null) {
                    str = aid2;
                }
                contextTargetAwemeManager$Companion$contextTargetAdMap$1.put(str, adAweme);
                AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(bindAdId);
                sb.append('-');
                sb.append(bindAwemeId);
                awemeAdRankPitayaService.LJIILLIIL(5, "receive_context_target_ad_success", StringBuilderCache.release(sb), null);
                return true;
            }
        }
        AwemeAdRankPitayaService awemeAdRankPitayaService2 = AwemeAdRankPitayaService.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(adAweme);
        if (awemeRawAdLIZIZ2 != null) {
            adId2 = awemeRawAdLIZIZ2.getAdId();
        }
        sb2.append(adId2);
        sb2.append('-');
        sb2.append(bindAwemeId);
        awemeAdRankPitayaService2.LJIILLIIL(5, "receive_context_target_ad_failed", StringBuilderCache.release(sb2), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("err_msg", "bindAweme not found")));
        return true;
    }
}
