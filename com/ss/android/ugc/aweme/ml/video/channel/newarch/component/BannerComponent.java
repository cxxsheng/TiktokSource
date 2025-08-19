package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1007530cDU;
import X.C1B48;
import X.C1B4M;
import X.C1B8J;
import X.C21331418Td;
import X.C2203171B4m;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLBannerCoverPreloadExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerValidType;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestErrorReason;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestStatus;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.RealTimeBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.AwemeUpdateManager;
import com.ss.android.ugc.aweme.ml.video.channel.tab.MLFeedPreloadRepository;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils;
import com.ss.android.ugc.aweme.playkit.common.Logger;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.GofeedBizStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes42.dex */
public final class BannerComponent extends C1B8J {
    public static List<? extends Aweme> d;
    public Job b;
    public final DataFilterManager c = new DataFilterManager("0", true);

    public final void LJJIJ() {
        LoadCacheComponent loadCacheComponent = (LoadCacheComponent) LJIILIIL().aU0(Reflection.getOrCreateKotlinClass(LoadCacheComponent.class));
        if (loadCacheComponent != null) {
            loadCacheComponent.b = false;
        }
        TheFirstRefreshComponent theFirstRefreshComponent = (TheFirstRefreshComponent) LJIILIIL().aU0(Reflection.getOrCreateKotlinClass(TheFirstRefreshComponent.class));
        if (theFirstRefreshComponent != null) {
            theFirstRefreshComponent.b = false;
        }
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        BannerRequestErrorReason bannerRequestErrorReason;
        if (C1007530cDU.LIZ != null) {
            return;
        }
        int iLIZ = MLVideoBannerStrategy.LIZ();
        if (iLIZ != 0) {
            if (iLIZ == 1) {
                RealTimeBannerUtils.LJFF();
                if (MLVideoBannerValidType.LIZ() == 0) {
                    bannerRequestErrorReason = BannerRequestErrorReason.NOT_SUPPORT_BANNER;
                } else {
                    bannerRequestErrorReason = null;
                }
                if (CacheSetting.LIZ().LJI() || MLChannelCacheCategoryOpt.LIZ().LJJ()) {
                    bannerRequestErrorReason = BannerRequestErrorReason.NOT_MATCH_CACHE_MODE;
                }
                if (MLFeedPreloadRepository.LIZIZ()) {
                    bannerRequestErrorReason = BannerRequestErrorReason.CHANNELED_INSERT;
                }
                if (C2203171B4m.LIZ()) {
                    bannerRequestErrorReason = BannerRequestErrorReason.UG_INSERT;
                }
                if (bannerRequestErrorReason != null) {
                    C1B48.LIZJ(BannerRequestStatus.NOT_REQUEST, bannerRequestErrorReason, null, 0L, 12);
                    if (!MLBannerCoverPreloadExp.LIZ()) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BannerComponent$preloadBannerWhenFeedInTime$1(this, null), 2, null);
                    return;
                }
                C21331418Td.LIZIZ("pending 缓存/首刷上屏");
                LoadCacheComponent loadCacheComponent = (LoadCacheComponent) LJIILIIL().aU0(Reflection.getOrCreateKotlinClass(LoadCacheComponent.class));
                if (loadCacheComponent != null) {
                    loadCacheComponent.b = true;
                }
                TheFirstRefreshComponent theFirstRefreshComponent = (TheFirstRefreshComponent) LJIILIIL().aU0(Reflection.getOrCreateKotlinClass(TheFirstRefreshComponent.class));
                if (theFirstRefreshComponent != null) {
                    theFirstRefreshComponent.b = true;
                }
                BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BannerComponent$onCreate$1(this, null), 2, null);
                return;
            }
            return;
        }
        if (MLVBannerListExp.LIZJ()) {
            MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
            if (MLVBannerListExp.LIZIZ().LIZ() == 1) {
                MLListBannerUtils.LIZJ = null;
                d = null;
            }
        }
        MLChannelFirstBannerUtils.LJIILLIIL();
        if (MLVBannerListExp.LIZJ()) {
            MLListBannerUtils mLListBannerUtils2 = MLListBannerUtils.LIZ;
            d = LJJIIJZLJL(MLListBannerUtils.LIZLLL());
        }
    }

    public final List<Aweme> LJJIIJZLJL(List<C1B4M> list) {
        Integer numValueOf;
        MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
        Map mapLIZ = MLListBannerUtils.LIZ(list);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("初始化可用Banner列表 ");
        ArrayList arrayList = null;
        if (mapLIZ != null) {
            numValueOf = Integer.valueOf(mapLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (mapLIZ != null) {
            arrayList = new ArrayList(mapLIZ.size());
            for (Map.Entry entry : mapLIZ.entrySet()) {
                Aweme aweme = new Aweme();
                aweme.setAwemeType(161);
                GofeedBizStruct gofeedBizStruct = new GofeedBizStruct();
                gofeedBizStruct.mediumBannerList = (List) entry.getValue();
                aweme.gofeedBizFields = gofeedBizStruct;
                ChanFeedVideoStruct chanFeedVideoStruct = new ChanFeedVideoStruct();
                chanFeedVideoStruct.type = (String) entry.getKey();
                chanFeedVideoStruct.source = "op_config";
                aweme.chanFeedVideo = chanFeedVideoStruct;
                arrayList.add(aweme);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AwemeUpdateManager.LIZ((Aweme) it.next());
            }
        }
        DataFilterManager dataFilterManager = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        List<Aweme> listLIZ = dataFilterManager.LIZ(arrayList);
        Logger logger = Logger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initBanners realTimeAwemes ");
        sb2.append(Integer.valueOf(((ArrayList) listLIZ).size()));
        logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb2));
        if (MLBannerCoverPreloadExp.LIZ()) {
            MLListBannerUtils mLListBannerUtils2 = MLListBannerUtils.LIZ;
            MLListBannerUtils.LJII(listLIZ);
        }
        return listLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIZI(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent$realTimeRequestBanner$1
            if (r0 == 0) goto L8a
            r4 = r12
            com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent$realTimeRequestBanner$1 r4 = (com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent$realTimeRequestBanner$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8a
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r5 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r7 = 0
            r2 = 1
            if (r0 == 0) goto L54
            if (r0 != r2) goto L90
            java.lang.Object r1 = r4.L$0
            com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent r1 = (com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent) r1
            kotlin.ResultKt.throwOnFailure(r5)
        L27:
            kotlinx.coroutines.Job r0 = r1.b
            if (r0 == 0) goto L51
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L51
            kotlinx.coroutines.Job r0 = r1.b
            if (r0 == 0) goto L38
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r7, r2, r7)
        L38:
            java.lang.String r0 = "取消banner请求任务----by timeout"
            X.C21331418Td.LIZIZ(r0)
            java.lang.String r0 = "解除缓存/首刷上屏pending----by timeout"
            X.C21331418Td.LIZIZ(r0)
            r1.LJJIJ()
            com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestStatus r0 = com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestStatus.REQUEST
            r1 = 0
            com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestResult r2 = com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestResult.OUT_TIME
            r3 = 0
            r5 = 10
            X.C1B48.LIZJ(r0, r1, r2, r3, r5)
        L51:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L54:
            kotlin.ResultKt.throwOnFailure(r5)
            X.0ME3 r0 = r11.LJIILIIL()
            androidx.lifecycle.LifecycleCoroutineScope r5 = r0.LLJIJIL()
            kotlinx.coroutines.CoroutineDispatcher r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent$realTimeRequestBanner$2 r8 = new com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent$realTimeRequestBanner$2
            r8.<init>(r11, r7)
            r9 = 2
            r10 = r7
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            r11.b = r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerReqTimeoutLimit.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            r4.L$0 = r11
            r4.label = r2
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r4)
            if (r0 != r3) goto L88
            return r3
        L88:
            r1 = r11
            goto L27
        L8a:
            com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent$realTimeRequestBanner$1 r4 = new com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent$realTimeRequestBanner$1
            r4.<init>(r11, r12)
            goto L12
        L90:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent.LJJIIZI(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
