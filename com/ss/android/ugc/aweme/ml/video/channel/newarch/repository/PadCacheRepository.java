package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import X.C0LTQ;
import X.C18QS;
import X.C1B4Q;
import X.C21331418Td;
import X.C969220bDh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedDataOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.filter.MLFilterTabManager;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedJingxuanCacheManager;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadJxChannelCacheSizeExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PadCacheRepository extends BaseCacheRepository {
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0184 A[PHI: r1
      0x0184: PHI (r1v10 java.lang.String) = (r1v8 java.lang.String), (r1v12 java.lang.String) binds: [B:81:0x0199, B:75:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019c  */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0LTQ LJI(com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheReadFromTypeV2 r9) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PadCacheRepository.LJI(com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheReadFromTypeV2):X.0LTQ");
    }

    public static void LJIILIIL(List list, C0LTQ c0ltq) {
        C0LTQ c0ltq2;
        String str = "";
        if (PadJxChannelCacheSizeExperiment.LIZ()) {
            if (list.size() > PadJxChannelCacheSizeExperiment.LIZIZ()) {
                c0ltq2 = new C0LTQ(CollectionsKt___CollectionsKt.take(list, PadJxChannelCacheSizeExperiment.LIZIZ()));
            } else {
                c0ltq2 = c0ltq;
            }
            C18QS.LIZ.getClass();
            String json = GsonProtectorUtils.toJson(C18QS.LIZIZ(), c0ltq2);
            Keva kevaLJ = BaseCacheRepository.LJ();
            if (json == null) {
                json = "";
            }
            kevaLJ.storeString("last_response", json);
            if (list.size() > 7) {
                c0ltq = new C0LTQ(CollectionsKt___CollectionsKt.take(list, 7));
            }
            String json2 = GsonProtectorUtils.toJson(C18QS.LIZIZ(), c0ltq);
            Keva kevaLJ2 = BaseCacheRepository.LJ();
            if (json2 != null) {
                str = json2;
            }
            kevaLJ2.storeString("last_landscape_response", str);
            return;
        }
        C18QS.LIZ.getClass();
        String json3 = GsonProtectorUtils.toJson(C18QS.LIZIZ(), c0ltq);
        Keva kevaLJ3 = BaseCacheRepository.LJ();
        if (json3 != null) {
            str = json3;
        }
        kevaLJ3.storeString("last_response", str);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository
    public final void LJIIL(List<? extends Aweme> cards, CacheFromType fromType, String requestId) {
        Object objCreateFailure;
        int i;
        String aid;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (!CacheSetting.LIZ().LIZIZ()) {
            return;
        }
        if ((MLChannelCacheCategoryOpt.LIZ().LJIL() == 4 && fromType != CacheFromType.FIRST_DATA) || !Intrinsics.areEqual(MLFilterTabManager.LIZIZ, "all")) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Aweme> listLJIIIZ = ((C1B4Q) this.LJFF.getValue()).LJIIIZ(cards, fromType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveLastResponse : ----- cards  ");
        sb.append(listLJIIIZ.size());
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (listLJIIIZ.isEmpty()) {
            PageMonitor.LJJIIZI = 203;
            BaseCacheRepository.LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
            return;
        }
        if (MLChannelCacheCategoryOpt.LIZ().LJIIIZ() != -1) {
            listLJIIIZ = CollectionsKt___CollectionsKt.take(listLJIIIZ, MLChannelCacheCategoryOpt.LIZ().LJIIIZ());
            if (listLJIIIZ.size() < MLChannelCacheCategoryOpt.LIZ().LJIIIZ()) {
                PageMonitor.LJJIIZI = 210;
                BaseCacheRepository.LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
                return;
            } else {
                PageMonitor.LJJIIZI = 211;
                BaseCacheRepository.LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
            }
        } else if (PageLayoutSetting.LIZLLL().LIZIZ() && PageLayoutSetting.LIZLLL().LIZJ() > 0) {
            if (listLJIIIZ.size() < PageLayoutSetting.LIZLLL().LIZJ()) {
                PageMonitor.LJJIIZI = 212;
                BaseCacheRepository.LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
                return;
            }
        } else if (listLJIIIZ.size() < ((C1B4Q) this.LJFF.getValue()).LJIIJJI()) {
            PageMonitor.LJJIIZI = 201;
            BaseCacheRepository.LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
            return;
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && PadJxChannelCacheSizeExperiment.LIZ()) {
            listLJIIIZ = CollectionsKt___CollectionsKt.take(listLJIIIZ, Math.max(7, PadJxChannelCacheSizeExperiment.LIZIZ()));
        }
        if (requestId.length() > 0) {
            Iterator<T> it = listLJIIIZ.iterator();
            while (it.hasNext()) {
                ((Aweme) it.next()).setRequestId(requestId);
            }
        }
        BaseCacheRepository.LJIIJJI(listLJIIIZ);
        C969220bDh c969220bDh = new C969220bDh(BaseCacheRepository.LIZLLL(listLJIIIZ));
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJIIIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (PadCacheRepository$saveLastResponse$awemeIds$1) new Function1<Aweme, CharSequence>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PadCacheRepository$saveLastResponse$awemeIds$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Aweme aweme) {
                Aweme it2 = aweme;
                Intrinsics.checkNotNullParameter(it2, "it");
                String aid2 = it2.getAid();
                if (aid2 == null) {
                    return "";
                }
                return aid2;
            }
        }, 30, null);
        if (Intrinsics.areEqual(this.LJII, strJoinToString$default)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cache has saved  awemeIds");
            sb2.append(strJoinToString$default);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
            return;
        }
        Intrinsics.checkNotNullParameter(strJoinToString$default, "<set-?>");
        this.LJII = strJoinToString$default;
        this.LJIIIZ = new C0LTQ(listLJIIIZ);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cache system:  saved  ");
        sb3.append(listLJIIIZ.size());
        C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
        BaseCacheRepository.LJ().storeString("last_response_ids", strJoinToString$default);
        int size = listLJIIIZ.size();
        if (PadJxChannelCacheSizeExperiment.LIZ()) {
            BaseCacheRepository.LJ().storeInt("last_response_size", Math.min(size, PadJxChannelCacheSizeExperiment.LIZIZ()));
            BaseCacheRepository.LJ().storeInt("last_landscape_response_size", Math.min(size, 7));
        } else {
            BaseCacheRepository.LJ().storeInt("last_response_size", size);
        }
        BaseCacheRepository.LJ().storeLong("last_response_time", System.currentTimeMillis());
        try {
            if ((!listLJIIIZ.isEmpty()) && MLChannelCacheCategoryOpt.LIZ().LJIL() == 4) {
                Aweme aweme = listLJIIIZ.get(0);
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                this.LIZIZ = aid;
            }
            Keva kevaLJ = BaseCacheRepository.LJ();
            C18QS.LIZ.getClass();
            String json = C18QS.LIZIZ().toJson(c969220bDh);
            if (json == null) {
                json = "";
            }
            kevaLJ.storeString("last_cover_list", json);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("2,缓存数据存入timing: ");
            sb4.append(C21331418Td.LJ());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb4));
            if (MLChannelFeedDataOpt.LIZ().LIZJ() == 3) {
                boolean zLIZJ = ((C2FeedJingxuanCacheManager) this.LIZLLL.getValue()).LIZJ(listLJIIIZ);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("pbCache success ? : ");
                sb5.append(zLIZJ);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb5));
                if (!zLIZJ) {
                    throw new Exception("pbCache 存储失败 ");
                }
            } else {
                LJIILIIL(listLJIIIZ, this.LJIIIZ);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("saveCache Coast ");
            sb6.append(jCurrentTimeMillis2);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb6));
            BaseCacheRepository.LJ().storeLong("last_response_write_time", jCurrentTimeMillis2);
            BaseCacheRepository.LJ().storeBoolean("jingxuan_has_cache", true);
            BaseCacheRepository.LJ().storeInt("last_response_error_code_key", 0);
            Keva kevaLJ2 = BaseCacheRepository.LJ();
            if (CacheFromType.UNCONSUMED == fromType) {
                i = 1;
            } else {
                i = 2;
            }
            kevaLJ2.storeInt("last_from_save_cache_event", i);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("save 缓存 updated了, 缓存来源 fromType: ");
            sb7.append(fromType);
            C21331418Td.LIZ(StringBuilderCache.release(sb7), listLJIIIZ);
            if (MLChannelCacheCategoryOpt.LIZ().LIZ()) {
                BaseCacheRepository.LJ().storeBoolean("last_response_has_used", false);
                C21331418Td.LIZIZ("save: cache updated");
            }
            if (MLChannelCacheCategoryOpt.LIZ().LJIIJJI() == 2 && MLChannelCacheCategoryOpt.LIZ().LJIIL() == 1) {
                CoverUtil.LIZ.getClass();
                CoverUtil.LIZ();
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.rep.PadCacheRepository", "salasres1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            BaseCacheRepository.LJ().storeBoolean("jingxuan_has_cache", false);
            PageMonitor.LJJIIZI = 202;
            BaseCacheRepository.LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "ml_video_channel save response cache error");
        }
        BaseCacheRepository.LJ().storeInt("last_layout_style", PageLayoutSetting.LIZLLL().LIZ());
    }
}
