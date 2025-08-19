package com.ss.android.ugc.aweme.feed.preload.refactor;

import X.C013B;
import X.C013C;
import X.C1023550cdK;
import X.C1023860cdp;
import X.C1023880cdr;
import X.C1024050ce8;
import X.C1024180ceL;
import X.C1024190ceM;
import X.C1024200ceN;
import X.C1024850cfQ;
import X.C1025020cfh;
import X.C1025110cfq;
import X.InterfaceC1024300ceX;
import X.InterfaceC2248271CsQ;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.familiar.dot.FTDHelper;
import com.ss.android.ugc.aweme.feed.api.FamiliarFeedApi;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.preload.exp.FamiliarPreloadV2Experiment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class FamiliarFeedPreloadManager extends FamiliarFeedStashBaseManager {
    public static final FamiliarFeedPreloadManager f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public static final C1024190ceM h;
    public static final C1024180ceL i;
    public static final C1024200ceN j;
    public static boolean k;

    @Override // X.InterfaceC1024260ceT
    public final String LIZJ() {
        return "familiar_preload_video_preload";
    }

    @Override // X.InterfaceC1024260ceT
    public final String LIZLLL() {
        return "familiar_last_preload_data_preload_time_millis";
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final int LJIJI() {
        return 1;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "FamiliarFeedPreloadManager";
    }

    @Override // X.InterfaceC1024260ceT
    public final void LIZ() {
        LJJIJLIJ();
    }

    @Override // X.InterfaceC1024260ceT
    public final FamiliarFeedStashType LJIIIZ() {
        return FamiliarFeedStashType.PRELOAD;
    }

    public final void LJJIJLIJ() {
        LJIIL();
        k = false;
    }

    @Override // X.InterfaceC1024260ceT
    public final InterfaceC1024300ceX LJII() {
        Lazy<FamiliarDownloaderPreload> lazy = FamiliarDownloaderPreload.LIZLLL;
        return FamiliarDownloaderPreload.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1024260ceT
    public final FamiliarFeedSerializer LJIIIIZZ() {
        return FamiliarFeedSerializer.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC1024260ceT
    public final long LJFF() {
        int iIntValue;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        Integer numLIZ = C1024050ce8.LIZ.LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 1440;
        }
        return timeUnit.toMillis(iIntValue);
    }

    @Override // X.InterfaceC1024260ceT
    public final boolean LJI() {
        if (FamiliarPreloadV2Experiment.LIZ() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final int LJIJ() {
        Integer numLIZJ = C1024050ce8.LIZ.LIZJ();
        if (numLIZJ != null) {
            return numLIZJ.intValue();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJIJJ() {
        super.LJIJJ();
        if (LJJ()) {
            this.a = LJIIIIZZ().LIZ();
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FamiliarFeedPreloadManager.class, "historyPreloadExpireCount", "getHistoryPreloadExpireCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(FamiliarFeedPreloadManager.class, "historyPreloadFetchTime", "getHistoryPreloadFetchTime()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(FamiliarFeedPreloadManager.class, "firstPreloadFetchTime", "getFirstPreloadFetchTime()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        g = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        f = new FamiliarFeedPreloadManager();
        h = new C1024190ceM(10, "familiar_history_preload_fetch_count", null, false);
        i = new C1024180ceL(10, "familiar_history_preload_fetch_time_millis", true);
        j = new C1024200ceN(10, "familiar_first_preload_fetch_time_millis", (String) null, true);
    }

    public final String LJJIL() {
        String str;
        String str2;
        List<FamiliarFeed> items;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C1024850cfQ c1024850cfQLIZJ;
        if (!LJI()) {
            return null;
        }
        InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
        if (interfaceC2248271CsQLJFF != null && (c1024850cfQLIZJ = ((FTDHelper) interfaceC2248271CsQLJFF).LIZJ()) != null) {
            str = c1024850cfQLIZJ.LIZ;
            str2 = c1024850cfQLIZJ.LIZIZ;
        } else {
            str = null;
            str2 = null;
        }
        if (C1023880cdr.LIZ() && StringExtKt.isNotNullOrEmpty(str) && StringExtKt.isNotNullOrEmpty(str2) && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put(str, str2))) != null && StringExtKt.isNotNullOrEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        FamiliarFeedList familiarFeedList = this.a;
        if (familiarFeedList == null || (items = familiarFeedList.getItems()) == null || (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items, 0)) == null || (aweme = baseFlowFeed.getAweme()) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put(aid, aweme.getAuthorUid()));
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final boolean LJJI(boolean z) {
        if (z) {
            C1024190ceM c1024190ceM = h;
            KProperty<?>[] kPropertyArr = g;
            c1024190ceM.LIZIZ(this, kPropertyArr[0], 0);
            j.LIZIZ(this, kPropertyArr[2], 0L);
        }
        return super.LJJI(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager, X.InterfaceC1024260ceT
    public final FamiliarFeedList LJ(boolean z) {
        if (!LJI()) {
            if (z) {
                LJJII(2);
            }
            return null;
        }
        C1024190ceM c1024190ceM = h;
        KProperty<?>[] kPropertyArr = g;
        c1024190ceM.LIZIZ(this, kPropertyArr[0], 0);
        j.LIZIZ(this, kPropertyArr[2], 0L);
        if (LJIJJLI()) {
            LJJIJLIJ();
            if (z) {
                LJJII(1);
            }
            return null;
        }
        return super.LJ(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJIIJ(FamiliarFeedList familiarFeedList) {
        super.LJIIJ(familiarFeedList);
        if (ABManager.getInstance().getBooleanValue(true, "more_familiar_preload_init_update_invalid_time_opt", 31744, false)) {
            this.c.LIZIZ(this, FamiliarFeedStashBaseManager.e[0], 0L);
        }
        LJIIIIZZ().LL(AccountProxyService.userService().getCurUserId());
    }

    public final void LJJIZ(C1023860cdp c1023860cdp) {
        FamiliarFeedList familiarFeedListLIZLLL;
        if (FTFeedOptExp.LIZ()) {
            familiarFeedListLIZLLL = FamiliarFeedApi.LJ(c1023860cdp);
        } else {
            familiarFeedListLIZLLL = FamiliarFeedApi.LIZLLL(c1023860cdp);
        }
        int i2 = C013B.LIZ;
        C1023550cdK.LIZIZ(familiarFeedListLIZLLL);
        if (C013C.LIZ) {
            LJJIJIIJIL(familiarFeedListLIZLLL, 9999, i2);
        } else {
            LJJIJIIJIL(familiarFeedListLIZLLL, 1, i2);
        }
    }

    public static C1023860cdp LJJIJL(boolean z) {
        int i2;
        if (z) {
            i2 = 0;
        } else {
            i2 = -1;
        }
        Lazy lazy = NoticeManager.LIZ;
        int iLJI = NoticeManager.LJI(new int[]{53});
        Set<String> reducedAwemeIds = NoticeManager.LIZJ().getReducedAwemeIds(53);
        Map mapMapOf = null;
        Integer numValueOf = null;
        mapMapOf = null;
        if (z && FTFeedOptExp.LIZ()) {
            int i3 = C013B.LIZ;
            if (i3 > 0) {
                numValueOf = Integer.valueOf(i3);
            }
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("preload_count", String.valueOf(numValueOf)), TuplesKt.to("is_preload", String.valueOf(1)));
        }
        return new C1023860cdp(i2, 0L, 0, null, null, null, 0, reducedAwemeIds, iLJI, null, Boolean.FALSE, null, true, mapMapOf, null, 649726);
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJIILL(FamiliarFeedList familiarFeedList) {
        QArchLiveData<C1024850cfQ> qArchLiveData;
        C1024850cfQ value;
        C1024850cfQ c1024850cfQLIZJ;
        String str;
        String str2 = null;
        if (C1023880cdr.LIZ()) {
            InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
            if (interfaceC2248271CsQLJFF != null && (c1024850cfQLIZJ = ((FTDHelper) interfaceC2248271CsQLJFF).LIZJ()) != null && (str = c1024850cfQLIZJ.LIZ) != null && str.length() != 0) {
                str2 = str;
            } else {
                C1025020cfh c1025020cfhLJIIZILJ = LJIIZILJ();
                if (c1025020cfhLJIIZILJ != null && (qArchLiveData = c1025020cfhLJIIZILJ.f) != null && (value = qArchLiveData.getValue()) != null) {
                    str2 = value.LIZ;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadId = ");
        sb.append(str2);
        LJJIIZ(StringBuilderCache.release(sb));
        if (StringExtKt.isNotNullOrEmpty(str2) && familiarFeedList != null) {
            familiarFeedList.LJLIIL(new ALambdaS52S1000000_1(str2, 8));
        }
        super.LJIILL(familiarFeedList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a4, code lost:
    
        if (r8 > r6.toMillis(r0)) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ(final boolean r23) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager.LJJJ(boolean):void");
    }

    public final boolean LJJJI(String str, boolean z, boolean z2) {
        String str2;
        QArchLiveData<C1024850cfQ> qArchLiveData;
        C1024850cfQ value;
        if (z) {
            LJJIIZ("not use preload by navi");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            FamiliarFeedModelUtils.INSTANCE.getClass();
            if (TextUtils.isEmpty(FamiliarFeedModelUtils.LIZJ(false))) {
                if (!LJI()) {
                    LJJIIZ("not use preload by valid type");
                    return false;
                }
                if (LJIJJLI()) {
                    LJJIIZ("not use preload by data expired");
                    return false;
                }
                if (FamiliarPreloadV2Experiment.LIZ()) {
                    LJJIIZ("try use preload and check data");
                    boolean zLJJI = LJJI(z2);
                    FamiliarFeedPreloadManager familiarFeedPreloadManager = f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" ** result = ");
                    sb.append(zLJJI);
                    familiarFeedPreloadManager.LJJIIZ(StringBuilderCache.release(sb));
                    return zLJJI;
                }
                C1025020cfh c1025020cfhLJIIZILJ = LJIIZILJ();
                if (c1025020cfhLJIIZILJ != null && (qArchLiveData = c1025020cfhLJIIZILJ.f) != null && (value = qArchLiveData.getValue()) != null) {
                    str2 = value.LIZ;
                } else {
                    str2 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showingAid = ");
                sb2.append(str2);
                LJJIIZ(StringBuilderCache.release(sb2));
                if (!TextUtils.isEmpty(str2)) {
                    LJJIIZ("not use preload because not hit exp");
                    return false;
                }
                return LJJI(z2);
            }
        }
        LJJIIZ("not use preload by force insert");
        return false;
    }
}
