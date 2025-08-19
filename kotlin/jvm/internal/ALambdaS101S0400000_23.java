package kotlin.jvm.internal;

import X.AbstractC1021500ca1;
import X.AbstractC1022050cau;
import X.AbstractC1022140cb3;
import X.AbstractC2210941BYj;
import X.C0GAA;
import X.C1005610cAO;
import X.C1006140cBF;
import X.C1011280cJX;
import X.C1011290cJY;
import X.C1021060cZJ;
import X.C1021070cZK;
import X.C1021570ca8;
import X.C1021970cam;
import X.C1BYR;
import X.C2401111IsM;
import X.C969690bES;
import X.C972830bJW;
import X.C973460bKX;
import X.C973600bKl;
import X.C973850bLA;
import X.C973960bLL;
import X.C973970bLM;
import X.C975690bO8;
import X.C975700bO9;
import X.C975740bOD;
import X.C975910bOU;
import X.C975930bOW;
import X.C975950bOY;
import X.C976390bPG;
import X.C976430bPK;
import X.C976460bPN;
import X.C979700bUb;
import X.C979750bUg;
import X.C980510bVu;
import X.C980760bWJ;
import X.C984700bcf;
import X.C989900bl3;
import X.C990220blZ;
import X.C990340bll;
import X.C995570buC;
import X.C995940bun;
import X.C997000bwV;
import X.InterfaceC1005780cAf;
import X.InterfaceC973680bKt;
import X.InterfaceC975880bOR;
import X.InterfaceC980900bWX;
import Y.ACallableS10S0001000_23;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.FloatInfoStruct;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.thread.ExecutorType;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2CommonRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RequesterCheckException;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyC2StrategyManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.playlettab.pintop.PlayletTabPinTopTracker;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;
import com.ss.android.ugc.aweme.homepage.touch.utils.MsgReachCacheUtil;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import com.ss.android.ugc.aweme.playlet.model.SeriesPopupStruct;
import com.ss.android.ugc.aweme.poi.dcard.poi.mallcard.component.PoiMallCardComponent;
import com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.cardcache.PoiCardCacheManager;
import com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.component.ConflictCardManager;
import com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.component.FeedShopCardComponent;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes17.dex */
public class ALambdaS101S0400000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0400000_23(C973600bKl c973600bKl, C973850bLA c973850bLA, NearbyC2RefreshComponent nearbyC2RefreshComponent, HomepageRefreshParams homepageRefreshParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = c973600bKl;
        this.l1 = c973850bLA;
        this.l3 = nearbyC2RefreshComponent;
        this.l2 = homepageRefreshParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S0400000_23(List list, List<C1021070cZK> list2, AbstractC1021500ca1 abstractC1021500ca1, MsgReachGlobalContext msgReachGlobalContext, Set<String> set) {
        super(1);
        this.$t = set;
        this.l2 = list;
        this.l3 = list2;
        this.l1 = abstractC1021500ca1;
        this.l0 = msgReachGlobalContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S0400000_23(Function3 function3, Function3<? super Boolean, ? super AbstractC2210941BYj, ? super Function1<? super Boolean, Unit>, Unit> function32, AbstractC2210941BYj abstractC2210941BYj, PlayletTabPinTopTracker playletTabPinTopTracker, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l0 = function3;
        this.l2 = function32;
        this.l3 = abstractC2210941BYj;
        this.l1 = playletTabPinTopTracker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S0400000_23(CancellableContinuation cancellableContinuation, CancellableContinuation<? super C973460bKX> cancellableContinuation2, NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel, C975700bO9 c975700bO9, C976460bPN c976460bPN) {
        super(1);
        this.$t = c976460bPN;
        this.l0 = cancellableContinuation;
        this.l3 = cancellableContinuation2;
        this.l1 = nearbyC2HomepageRequestViewModel;
        this.l2 = c975700bO9;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        PlayletTabPinTopTracker playletTabPinTopTracker = (PlayletTabPinTopTracker) aLambdaS101S0400000_23.l3;
        AbstractC2210941BYj abstractC2210941BYj = (AbstractC2210941BYj) aLambdaS101S0400000_23.l2;
        Map map = (Map) aLambdaS101S0400000_23.l1;
        playletTabPinTopTracker.getClass();
        C1BYR c1byrLJIIIZ = PlayletTabPinTopTracker.LJIIIZ(abstractC2210941BYj, map);
        if (c1byrLJIIIZ != null) {
            ((Function3) aLambdaS101S0400000_23.l0).invoke(Boolean.TRUE, c1byrLJIIIZ, AFLambdaS381S0000000_23.get$arr$(207));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        C969690bES it = (C969690bES) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) aLambdaS101S0400000_23.l2;
        AbstractC1021500ca1 abstractC1021500ca1 = (AbstractC1021500ca1) aLambdaS101S0400000_23.l3;
        MsgReachGlobalContext msgReachGlobalContext = (MsgReachGlobalContext) aLambdaS101S0400000_23.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tab=");
        sb.append(it.LJI());
        sb.append(" excluded=");
        sb.append((Set) aLambdaS101S0400000_23.l0);
        MsgReachFunnelChartMobExtKt.LIZ(list, abstractC1021500ca1, it, msgReachGlobalContext, 2, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        NearbyC2HomepageResponse nearbyC2HomepageResponse = (NearbyC2HomepageResponse) obj;
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = (NearbyC2HomepageRequestViewModel) aLambdaS101S0400000_23.l3;
        C975700bO9 c975700bO9 = (C975700bO9) aLambdaS101S0400000_23.l1;
        Intrinsics.checkNotNull(nearbyC2HomepageResponse);
        C973460bKX c973460bKXIl1 = nearbyC2HomepageRequestViewModel.il1(c975700bO9, nearbyC2HomepageResponse, true, (C976460bPN) aLambdaS101S0400000_23.l2);
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS101S0400000_23.l0;
        Result.m1866constructorimpl(c973460bKXIl1);
        cancellableContinuation.resumeWith(c973460bKXIl1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        CrashlyticsWrapper.log(((Throwable) obj).getMessage());
        C973460bKX c973460bKXHl1 = ((NearbyC2HomepageRequestViewModel) aLambdaS101S0400000_23.l3).hl1((C975700bO9) aLambdaS101S0400000_23.l1, false, true, (C976460bPN) aLambdaS101S0400000_23.l2);
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS101S0400000_23.l0;
        Result.m1866constructorimpl(c973460bKXHl1);
        cancellableContinuation.resumeWith(c973460bKXHl1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        NearbyC2HomepageResponse nearbyC2HomepageResponse = (NearbyC2HomepageResponse) obj;
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = (NearbyC2HomepageRequestViewModel) aLambdaS101S0400000_23.l3;
        C975700bO9 c975700bO9 = (C975700bO9) aLambdaS101S0400000_23.l1;
        Intrinsics.checkNotNull(nearbyC2HomepageResponse);
        C973460bKX c973460bKXIl1 = nearbyC2HomepageRequestViewModel.il1(c975700bO9, nearbyC2HomepageResponse, false, (C976460bPN) aLambdaS101S0400000_23.l2);
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS101S0400000_23.l0;
        Result.m1866constructorimpl(c973460bKXIl1);
        cancellableContinuation.resumeWith(c973460bKXIl1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof NearbyC2RequesterCheckException) {
            ((CancellableContinuation) aLambdaS101S0400000_23.l0).cancel(th);
        } else {
            CrashlyticsWrapper.log(Log.getStackTraceString(th));
            C973460bKX c973460bKXHl1 = ((NearbyC2HomepageRequestViewModel) aLambdaS101S0400000_23.l3).hl1((C975700bO9) aLambdaS101S0400000_23.l1, false, false, (C976460bPN) aLambdaS101S0400000_23.l2);
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS101S0400000_23.l0;
            Result.m1866constructorimpl(c973460bKXHl1);
            cancellableContinuation.resumeWith(c973460bKXHl1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        NearbyC2HomepageResponse nearbyC2HomepageResponse = (NearbyC2HomepageResponse) obj;
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = (NearbyC2HomepageRequestViewModel) aLambdaS101S0400000_23.l3;
        C975700bO9 c975700bO9 = (C975700bO9) aLambdaS101S0400000_23.l1;
        Intrinsics.checkNotNull(nearbyC2HomepageResponse);
        C973460bKX c973460bKXIl1 = nearbyC2HomepageRequestViewModel.il1(c975700bO9, nearbyC2HomepageResponse, false, (C976460bPN) aLambdaS101S0400000_23.l2);
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS101S0400000_23.l0;
        Result.m1866constructorimpl(c973460bKXIl1);
        cancellableContinuation.resumeWith(c973460bKXIl1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        CrashlyticsWrapper.log(((Throwable) obj).getMessage());
        C973460bKX c973460bKXHl1 = ((NearbyC2HomepageRequestViewModel) aLambdaS101S0400000_23.l3).hl1((C975700bO9) aLambdaS101S0400000_23.l1, true, false, (C976460bPN) aLambdaS101S0400000_23.l2);
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS101S0400000_23.l0;
        Result.m1866constructorimpl(c973460bKXHl1);
        cancellableContinuation.resumeWith(c973460bKXHl1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        if (((Boolean) obj).booleanValue() && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            C995940bun.LIZ.LIZ(ExecutorType.COMPUTE_HIGH_LEVEL, new ALambdaS142S0400000_23((NearbyC2BulletCard) aLambdaS101S0400000_23.l3, (C995570buC) aLambdaS101S0400000_23.l2, (Integer) aLambdaS101S0400000_23.l0, (NearbyC2FmpManager) aLambdaS101S0400000_23.l1, 2));
        } else {
            ((NearbyC2BulletCard) aLambdaS101S0400000_23.l3).LJIIIZ((C995570buC) aLambdaS101S0400000_23.l2, (Integer) aLambdaS101S0400000_23.l0, (NearbyC2FmpManager) aLambdaS101S0400000_23.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        SeriesPopupStruct popupInfo = ((PlayletTabPopupResponse) obj).getPopupInfo();
        if (popupInfo != null && popupInfo.getCanPopup()) {
            ((Function3) aLambdaS101S0400000_23.l0).invoke(Boolean.FALSE, (AbstractC2210941BYj) aLambdaS101S0400000_23.l2, AFLambdaS381S0000000_23.get$arr$(205));
        } else {
            PlayletTabPinTopTracker playletTabPinTopTracker = (PlayletTabPinTopTracker) aLambdaS101S0400000_23.l3;
            AbstractC2210941BYj abstractC2210941BYj = (AbstractC2210941BYj) aLambdaS101S0400000_23.l2;
            Map map = (Map) aLambdaS101S0400000_23.l1;
            playletTabPinTopTracker.getClass();
            C1BYR c1byrLJIIIZ = PlayletTabPinTopTracker.LJIIIZ(abstractC2210941BYj, map);
            if (c1byrLJIIIZ != null) {
                ((Function3) aLambdaS101S0400000_23.l0).invoke(Boolean.TRUE, c1byrLJIIIZ, AFLambdaS381S0000000_23.get$arr$(206));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        String string;
        String string2;
        AbstractC1022050cau showBubbleResult = (AbstractC1022050cau) obj;
        Intrinsics.checkNotNullParameter(showBubbleResult, "showBubbleResult");
        ((MsgReachHandler) aLambdaS101S0400000_23.l3).LJIIZILJ((C1021970cam) aLambdaS101S0400000_23.l1);
        Lazy<Keva> lazy = MsgReachCacheUtil.LIZJ;
        C1021570ca8.LIZ().LIZLLL(((MsgReachHandler) aLambdaS101S0400000_23.l3).LIZ, null);
        C1021060cZJ c1021060cZJ = (C1021060cZJ) aLambdaS101S0400000_23.l0;
        AbstractC1022140cb3 abstractC1022140cb3 = showBubbleResult.LIZIZ;
        if (abstractC1022140cb3 == null || (string = abstractC1022140cb3.toString()) == null) {
            string = showBubbleResult.LIZ;
        }
        AbstractC1022140cb3 abstractC1022140cb32 = showBubbleResult.LIZJ;
        if (abstractC1022140cb32 == null || (string2 = abstractC1022140cb32.toString()) == null) {
            string2 = showBubbleResult.LIZ;
        }
        MsgReachFunnelChartMobExtKt.LIZLLL(c1021060cZJ, 14, string, null, string2, false, 20);
        ((MsgReachHandler) aLambdaS101S0400000_23.l3).LJIL((C1021060cZJ) aLambdaS101S0400000_23.l0, showBubbleResult);
        ((ConflatedEventBus) aLambdaS101S0400000_23.l2).LIZ(MsgReachHandler.MsgReachNextSignal.BubbleFailed);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        Integer cacheSource;
        Integer cacheSource2;
        C1011290cJY result = (C1011290cJY) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ) {
            ((PoiMallCardComponent) aLambdaS101S0400000_23.l3).j = (Aweme) aLambdaS101S0400000_23.l0;
            Lazy lazy = ConflictCardManager.LIZ;
            Task.call(new ACallableS10S0001000_23(1, 1), Task.UI_THREAD_EXECUTOR);
            PoiMallCardComponent poiMallCardComponent = (PoiMallCardComponent) aLambdaS101S0400000_23.l3;
            String aid = ((Aweme) aLambdaS101S0400000_23.l0).getAid();
            String strLJJZ = ((PoiMallCardComponent) aLambdaS101S0400000_23.l3).LJJZ((Aweme) aLambdaS101S0400000_23.l0);
            LifeNoticeStruct lifeNoticeStruct = (LifeNoticeStruct) aLambdaS101S0400000_23.l1;
            if (lifeNoticeStruct != null) {
                cacheSource2 = lifeNoticeStruct.getCacheSource();
            } else {
                cacheSource2 = null;
            }
            int awemePosition = poiMallCardComponent.a.feedDataContext().getAwemePosition(aid);
            if (awemePosition >= 0) {
                C1011280cJX.LIZ(strLJJZ, 1, cacheSource2, Integer.valueOf(awemePosition), null, 1);
            } else {
                C1011280cJX.LIZ(strLJJZ, 0, cacheSource2, null, "feed_not_contain", 1);
            }
            InterfaceC1005780cAf interfaceC1005780cAfLIZIZ = ((PoiMallCardComponent) aLambdaS101S0400000_23.l3).l.LIZIZ();
            if (interfaceC1005780cAfLIZIZ != null && interfaceC1005780cAfLIZIZ.LJ()) {
                ((PoiMallCardComponent) aLambdaS101S0400000_23.l3).l.LIZ((LifeNoticeStruct) aLambdaS101S0400000_23.l1, (NearbySyncData) aLambdaS101S0400000_23.l2, 4);
            }
        } else {
            PoiMallCardComponent poiMallCardComponent2 = (PoiMallCardComponent) aLambdaS101S0400000_23.l3;
            String strLJJZ2 = poiMallCardComponent2.LJJZ((Aweme) aLambdaS101S0400000_23.l0);
            LifeNoticeStruct lifeNoticeStruct2 = (LifeNoticeStruct) aLambdaS101S0400000_23.l1;
            if (lifeNoticeStruct2 != null) {
                cacheSource = lifeNoticeStruct2.getCacheSource();
            } else {
                cacheSource = null;
            }
            poiMallCardComponent2.LJL((NearbySyncData) aLambdaS101S0400000_23.l2, cacheSource, strLJJZ2, result.LIZIZ);
        }
        ((PoiMallCardComponent) aLambdaS101S0400000_23.l3).k = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        Integer cacheSource;
        Integer cacheSource2;
        C1011290cJY result = (C1011290cJY) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ) {
            ((FeedShopCardComponent) aLambdaS101S0400000_23.l3).j = (Aweme) aLambdaS101S0400000_23.l0;
            ((FeedShopCardComponent) aLambdaS101S0400000_23.l3).getClass();
            Lazy lazy = ConflictCardManager.LIZ;
            Task.call(new ACallableS10S0001000_23(2, 1), Task.UI_THREAD_EXECUTOR);
            FeedShopCardComponent feedShopCardComponent = (FeedShopCardComponent) aLambdaS101S0400000_23.l3;
            String aid = ((Aweme) aLambdaS101S0400000_23.l0).getAid();
            String strLJJZ = ((FeedShopCardComponent) aLambdaS101S0400000_23.l3).LJJZ((Aweme) aLambdaS101S0400000_23.l0);
            LifeNoticeStruct lifeNoticeStruct = (LifeNoticeStruct) aLambdaS101S0400000_23.l1;
            if (lifeNoticeStruct != null) {
                cacheSource2 = lifeNoticeStruct.getCacheSource();
            } else {
                cacheSource2 = null;
            }
            int awemePosition = feedShopCardComponent.a.feedDataContext().getAwemePosition(aid);
            if (awemePosition >= 0) {
                C1011280cJX.LIZ(strLJJZ, 1, cacheSource2, Integer.valueOf(awemePosition), null, 2);
            } else {
                C1011280cJX.LIZ(strLJJZ, 0, cacheSource2, null, "feed_not_contain", 2);
            }
            InterfaceC1005780cAf interfaceC1005780cAfLIZIZ = ((FeedShopCardComponent) aLambdaS101S0400000_23.l3).f11693m.LIZIZ();
            if (interfaceC1005780cAfLIZIZ != null && interfaceC1005780cAfLIZIZ.LIZJ()) {
                PoiCardCacheManager poiCardCacheManager = ((FeedShopCardComponent) aLambdaS101S0400000_23.l3).f11693m;
                Aweme aweme = (Aweme) aLambdaS101S0400000_23.l0;
                LifeNoticeStruct lifeNoticeStruct2 = (LifeNoticeStruct) aLambdaS101S0400000_23.l1;
                NearbySyncData syncData = (NearbySyncData) aLambdaS101S0400000_23.l2;
                poiCardCacheManager.getClass();
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(syncData, "syncData");
                poiCardCacheManager.LIZ(lifeNoticeStruct2, syncData, 4);
            }
        } else {
            String strLJJZ2 = ((FeedShopCardComponent) aLambdaS101S0400000_23.l3).LJJZ((Aweme) aLambdaS101S0400000_23.l0);
            LifeNoticeStruct lifeNoticeStruct3 = (LifeNoticeStruct) aLambdaS101S0400000_23.l1;
            if (lifeNoticeStruct3 != null) {
                cacheSource = lifeNoticeStruct3.getCacheSource();
            } else {
                cacheSource = null;
            }
            String str = result.LIZIZ;
            C2401111IsM.LIZIZ.LJLL(new C1005610cAO("poi_shop_card_show_result", 0, str, (NearbySyncData) aLambdaS101S0400000_23.l2, cacheSource, strLJJZ2, null, 64));
            C1011280cJX.LIZ(strLJJZ2, 0, cacheSource, null, str, 2);
        }
        ((FeedShopCardComponent) aLambdaS101S0400000_23.l3).k = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        String str;
        String strG7;
        String strLJIIJ;
        C980510bVu c980510bVu;
        int iIntValue;
        Integer numValueOf;
        InterfaceC975880bOR interfaceC975880bORLIZ;
        int iEl1;
        boolean zLIZ;
        C975910bOU build = (C975910bOU) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        C975950bOY c975950bOY = C975950bOY.LIZ;
        C973600bKl c973600bKl = (C973600bKl) aLambdaS101S0400000_23.l0;
        c975950bOY.getClass();
        build.LJIJ(C975950bOY.LIZIZ(c973600bKl));
        build.LJIIIIZZ(((C973850bLA) aLambdaS101S0400000_23.l1).LIZIZ);
        C980760bWJ c980760bWJ = (C980760bWJ) ((NearbyC2RefreshComponent) aLambdaS101S0400000_23.l3).a.LIZJ(C980760bWJ.class);
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = null;
        if (c980760bWJ != null) {
            str = c980760bWJ.c;
        } else {
            str = null;
        }
        build.LJIL(str);
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(((NearbyC2RefreshComponent) aLambdaS101S0400000_23.l3).a);
        if (interfaceC980900bWXLIZ != null) {
            strG7 = interfaceC980900bWXLIZ.G7();
        } else {
            strG7 = null;
        }
        build.LJIIJJI(strG7);
        if (C0GAA.LIZ[((NearbyC2RefreshComponent) aLambdaS101S0400000_23.l3).a.getPageType().ordinal()] == 1) {
            strLJIIJ = C979750bUg.LJIIJ(((NearbyC2RefreshComponent) aLambdaS101S0400000_23.l3).a.getPageType());
        } else {
            NearbyDiamondVM nearbyDiamondVM = ((NearbyC2RefreshComponent) aLambdaS101S0400000_23.l3).k;
            if (nearbyDiamondVM == null || (c980510bVu = nearbyDiamondVM.q) == null || (strLJIIJ = c980510bVu.LIZ) == null) {
                strLJIIJ = "";
            }
        }
        build.LJI(strLJIIJ);
        build.LJIJJLI(((C973600bKl) aLambdaS101S0400000_23.l0).LIZLLL);
        if (((HomepageRefreshParams) aLambdaS101S0400000_23.l2).requestAll()) {
            numValueOf = Integer.valueOf(FeedTab.RECOMMEND.getTabId());
        } else {
            Integer numValueOf2 = ((C973600bKl) aLambdaS101S0400000_23.l0).LJ;
            if (numValueOf2 != null || ((interfaceC975880bORLIZ = C997000bwV.LIZIZ.LIZ(((NearbyC2RefreshComponent) aLambdaS101S0400000_23.l3).a.getLifecycleOwner())) != null && (numValueOf2 = Integer.valueOf(interfaceC975880bORLIZ.HC0())) != null)) {
                iIntValue = numValueOf2.intValue();
            } else {
                iIntValue = FeedTab.RECOMMEND.getTabId();
            }
            numValueOf = Integer.valueOf(iIntValue);
        }
        build.LJIIIZ(numValueOf);
        ((HomepageRefreshParams) aLambdaS101S0400000_23.l2).setTabId(build.LIZIZ());
        C973600bKl refreshEvent = ((HomepageRefreshParams) aLambdaS101S0400000_23.l2).getRefreshEvent();
        if (refreshEvent != null) {
            refreshEvent.LJ = build.LIZIZ();
        }
        int iLIZJ = 0;
        if (build.LJ() == 2) {
            NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel2 = ((NearbyC2RefreshComponent) aLambdaS101S0400000_23.l3).i;
            if (nearbyC2HomepageRequestViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homepageRequestViewModel");
            } else {
                nearbyC2HomepageRequestViewModel = nearbyC2HomepageRequestViewModel2;
            }
            iEl1 = nearbyC2HomepageRequestViewModel.el1(build.LIZIZ());
        } else {
            iEl1 = 0;
        }
        build.LJIJJ(iEl1);
        C972830bJW<NearbyC2StrategyManager> c972830bJW = NearbyC2StrategyManager.LJII;
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = c972830bJW.LIZ(((NearbyC2RefreshComponent) aLambdaS101S0400000_23.l3).e, true);
        if (nearbyC2StrategyManagerLIZ != null) {
            zLIZ = nearbyC2StrategyManagerLIZ.LIZ();
        } else {
            zLIZ = false;
        }
        build.LJIILL(zLIZ);
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ2 = c972830bJW.LIZ(((NearbyC2RefreshComponent) aLambdaS101S0400000_23.l3).e, true);
        if (nearbyC2StrategyManagerLIZ2 != null) {
            iLIZJ = nearbyC2StrategyManagerLIZ2.LIZJ();
        }
        build.LJIIZILJ(iLIZJ);
        if (((C973600bKl) aLambdaS101S0400000_23.l0).LIZIZ == RefreshType.ORDER_MSG && C975930bOW.LIZ) {
            build.LJIILLIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS101S0400000_23 aLambdaS101S0400000_23, Object obj) {
        String strLJIIL;
        String strLIZ;
        String str;
        String name;
        int i;
        int tabId;
        String strDiamondTransParam;
        String str2;
        C976430bPK c976430bPK;
        String strLIZIZ;
        String strLIZ2;
        String strLIZ3;
        NearbyC2CommonRequestParams build = (NearbyC2CommonRequestParams) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setCommonTransInfo(((C973850bLA) aLambdaS101S0400000_23.l1).LJ);
        build.setGuideParam(((C973850bLA) aLambdaS101S0400000_23.l1).LIZLLL);
        build.setRefresh(((HomepageRefreshParams) aLambdaS101S0400000_23.l2).toJSONStr());
        if (TextUtils.isEmpty(C1006140cBF.LJIIL((NearbyPageType) aLambdaS101S0400000_23.l3))) {
            strLJIIL = C1006140cBF.LIZLLL((NearbyPageType) aLambdaS101S0400000_23.l3);
        } else {
            strLJIIL = C1006140cBF.LJIIL((NearbyPageType) aLambdaS101S0400000_23.l3);
        }
        String str3 = "";
        C979700bUb c979700bUbLJIIJJI = C989900bl3.LJIIJJI((NearbyPageType) aLambdaS101S0400000_23.l3);
        NearbyHalfScreenStruct halfScreen = null;
        if (c979700bUbLJIIJJI != null) {
            strLIZ = c979700bUbLJIIJJI.LIZ("city", strLJIIL);
        } else {
            strLIZ = null;
        }
        Intrinsics.checkNotNullParameter(strLJIIL, "default");
        if (strLIZ != null) {
            strLJIIL = strLIZ;
        }
        build.setCityCode(strLJIIL);
        C973970bLM c973970bLM = C973960bLL.LIZ;
        build.setLocationPermission(C990220blZ.LIZ());
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ((NearbyPageType) aLambdaS101S0400000_23.l3);
        if (cityBeanLJIIJ == null || (str = cityBeanLJIIJ.roamCityCode) == null) {
            str = "";
        }
        if (c979700bUbLJIIJJI != null && (strLIZ3 = c979700bUbLJIIJJI.LIZ("roam_city_code", str)) != null) {
            str = strLIZ3;
        }
        build.setRoamCityCode(str);
        if (cityBeanLJIIJ == null || (name = cityBeanLJIIJ.getName()) == null) {
            name = "";
        }
        if (c979700bUbLJIIJJI != null && (strLIZ2 = c979700bUbLJIIJJI.LIZ("roam_city_name", name)) != null) {
            name = strLIZ2;
        }
        build.setRoamCityName(name);
        int iLJIIIZ = 0;
        if (cityBeanLJIIJ == null) {
            i = 0;
        } else if (cityBeanLJIIJ.isL3) {
            i = 3;
        } else {
            i = 2;
        }
        build.setRoamLevel(i);
        build.setColdStart(false);
        Integer num = ((C973600bKl) aLambdaS101S0400000_23.l0).LJ;
        if (num != null) {
            tabId = num.intValue();
        } else {
            tabId = FeedTab.RECOMMEND.getTabId();
        }
        if (tabId == FeedTab.RECOMMEND.getTabId()) {
            NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
            NearbyPageType nearbyPageType = (NearbyPageType) aLambdaS101S0400000_23.l3;
            nearbyExtensionUtils.getClass();
            iLJIIIZ = NearbyExtensionUtils.LJIIIZ(nearbyPageType);
        }
        build.setFirstPullScene(iLJIIIZ);
        build.setPageType(C979750bUg.LJI((NearbyPageType) aLambdaS101S0400000_23.l3));
        build.setNearbyRequestMode(NearbyFeedStyle.DUAL.ordinal());
        NearbyExtensionUtils.LIZ.getClass();
        build.setAppSession((String) NearbyExtensionUtils.LIZIZ.getValue());
        FloatInfoStruct floatInfoStruct = new FloatInfoStruct();
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ((NearbyPageType) aLambdaS101S0400000_23.l3);
        if (nearbyBottomDialogStructLJIIIZ != null) {
            halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
        }
        floatInfoStruct.convert(halfScreen);
        build.setFloatInfo(floatInfoStruct.toJSONStr());
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType2 = (NearbyPageType) aLambdaS101S0400000_23.l3;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType2);
        if (nearbyPageConfigLIZ == null || (strDiamondTransParam = nearbyPageConfigLIZ.diamondTransParam()) == null) {
            strDiamondTransParam = "";
        }
        build.setTransParam(strDiamondTransParam);
        build.setDistrictCode(C1006140cBF.LJIILL((NearbyPageType) aLambdaS101S0400000_23.l3));
        Object obj2 = ((C973600bKl) aLambdaS101S0400000_23.l0).LIZJ;
        if ((obj2 instanceof C976430bPK) && (c976430bPK = (C976430bPK) obj2) != null && (strLIZIZ = c976430bPK.LIZIZ()) != null) {
            str3 = strLIZIZ;
        }
        build.setLynxRequestParam(str3);
        C975690bO8.LIZ.getClass();
        build.setRestartStoreParam(C975690bO8.LIZ());
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        build.setNeedPersonalRecommend(str2);
        RefactorConfig refactorConfig = C990340bll.LIZ;
        if (C990340bll.LIZJ((NearbyPageType) aLambdaS101S0400000_23.l3)) {
            build.setTransformerVersion(1);
        }
        C975740bOD c975740bOD = NearbyC2CommonRequestParams.Companion;
        NearbyPageType nearbyPageType3 = (NearbyPageType) aLambdaS101S0400000_23.l3;
        c975740bOD.getClass();
        build.setControlParam(C975740bOD.LIZIZ(nearbyPageType3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS101S0400000_23 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS101S0400000_23.invoke$3(kotlin.jvm.internal.ALambdaS101S0400000_23, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0400000_23(FeedShopCardComponent feedShopCardComponent, Aweme aweme, LifeNoticeStruct lifeNoticeStruct, NearbySyncData nearbySyncData, int i) {
        super(1);
        this.$t = i;
        this.l3 = feedShopCardComponent;
        this.l0 = aweme;
        this.l1 = lifeNoticeStruct;
        this.l2 = nearbySyncData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S0400000_23(MsgReachHandler msgReachHandler, MsgReachHandler msgReachHandler2, C1021970cam c1021970cam, C1021060cZJ c1021060cZJ, ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus) {
        super(1);
        this.$t = conflatedEventBus;
        this.l3 = msgReachHandler;
        this.l1 = msgReachHandler2;
        this.l0 = c1021970cam;
        this.l2 = c1021060cZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0400000_23(NearbyPageType nearbyPageType, C973600bKl c973600bKl, InterfaceC973680bKt interfaceC973680bKt, HomepageRefreshParams homepageRefreshParams, int i) {
        super(1);
        this.$t = i;
        this.l3 = nearbyPageType;
        this.l0 = c973600bKl;
        this.l2 = interfaceC973680bKt;
        this.l1 = homepageRefreshParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S0400000_23(PlayletTabPinTopTracker playletTabPinTopTracker, PlayletTabPinTopTracker playletTabPinTopTracker2, AbstractC2210941BYj abstractC2210941BYj, Map<String, ? extends Object> map, Function3<? super Boolean, ? super AbstractC2210941BYj, ? super Function1<? super Boolean, Unit>, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l3 = playletTabPinTopTracker;
        this.l2 = playletTabPinTopTracker2;
        this.l1 = abstractC2210941BYj;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0400000_23(PoiMallCardComponent poiMallCardComponent, Aweme aweme, LifeNoticeStruct lifeNoticeStruct, NearbySyncData nearbySyncData, int i) {
        super(1);
        this.$t = i;
        this.l3 = poiMallCardComponent;
        this.l0 = aweme;
        this.l1 = lifeNoticeStruct;
        this.l2 = nearbySyncData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S0400000_23(NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel, NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel2, C975700bO9 c975700bO9, C976460bPN c976460bPN, CancellableContinuation<? super C973460bKX> cancellableContinuation) {
        super(1);
        this.$t = cancellableContinuation;
        this.l3 = nearbyC2HomepageRequestViewModel;
        this.l1 = nearbyC2HomepageRequestViewModel2;
        this.l2 = c975700bO9;
        this.l0 = c976460bPN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0400000_23(NearbyC2BulletCard nearbyC2BulletCard, C995570buC c995570buC, Integer num, NearbyC2FmpManager nearbyC2FmpManager, int i) {
        super(1);
        this.$t = i;
        this.l3 = nearbyC2BulletCard;
        this.l2 = c995570buC;
        this.l0 = num;
        this.l1 = nearbyC2FmpManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0400000_23(C973850bLA c973850bLA, HomepageRefreshParams homepageRefreshParams, NearbyPageType nearbyPageType, C973600bKl c973600bKl, int i) {
        super(1);
        this.$t = i;
        this.l1 = c973850bLA;
        this.l2 = homepageRefreshParams;
        this.l3 = nearbyPageType;
        this.l0 = c973600bKl;
    }
}
