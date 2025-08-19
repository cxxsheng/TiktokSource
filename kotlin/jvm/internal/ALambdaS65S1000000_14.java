package kotlin.jvm.internal;

import X.C0NHH;
import X.C0NTS;
import X.C0O03;
import X.C0O0S;
import X.C0O0T;
import X.C0OCH;
import X.C0OCK;
import X.C0OEQ;
import X.C1525850phU;
import X.C1528520pln;
import X.C5804027z;
import X.C607140Nkr;
import X.InterfaceC607050Nki;
import X.InterfaceC607160Nkt;
import Y.AConsumerS101S0100000_14;
import android.net.Uri;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import com.bytedance.android.shopping.store.hybrid.csp.ECStoreCspApi;
import com.bytedance.android.window.shop.repository.api.ECWindowApi;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS65S1000000_14 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S1000000_14(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        String str = (String) obj;
        C0NHH c0nhh = C0NHH.LIZ;
        String str2 = aLambdaS65S1000000_14.s0;
        Intrinsics.checkNotNull(str);
        c0nhh.LJ(str2, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        C0NHH.LIZ.LIZLLL(aLambdaS65S1000000_14.s0, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        C0NHH.LIZ.LIZLLL(aLambdaS65S1000000_14.s0, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        JSONObject jSONObject = C0OCH.LIZ;
        C0OCH.LJ(new C0OCK("", 2), aLambdaS65S1000000_14.s0);
        C0OCH.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        BtmModel BtmModel = (BtmModel) obj;
        Intrinsics.checkNotNullParameter(BtmModel, "$this$BtmModel");
        BtmModel.setBtm("a1128.b0438.c70244.d73637");
        PageFinder pageFinderVia = PageFinder.via(aLambdaS65S1000000_14.s0);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BtmModel.setPageFinder(pageFinderVia);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        if (C0OEQ.LIZIZ(aLambdaS65S1000000_14.s0)) {
            module.visibility(0);
        } else {
            module.visibility(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            String str = aLambdaS65S1000000_14.s0;
            try {
                ECLiveHybridUtil.INSTANCE.getClass();
                ECLiveHybridUtil.LJFF(str, true);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ECMallSubsidyBootExecutor$preloadResourceForLynx$disposable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            String str = aLambdaS65S1000000_14.s0;
            try {
                ECLiveHybridUtil.INSTANCE.getClass();
                ECLiveHybridUtil.LJFF(str, true);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ECMallSubsidyBootExecutorV2$preloadResourceForLynx$disposable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            String str = aLambdaS65S1000000_14.s0;
            try {
                ECLiveHybridUtil.INSTANCE.getClass();
                ECLiveHybridUtil.LJFF(str, true);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.drainageprefetch.ECMallDrainagePreloadHelper$preloadResourceForLynx$disposable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) throws Throwable {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ForestLoader forestLoader = ForestLoader.INSTANCE;
        Forest forest = forestLoader.getDefault();
        String str = aLambdaS65S1000000_14.s0;
        PreloadType preloadType = PreloadType.LYNX;
        Uri uri = Uri.parse(aLambdaS65S1000000_14.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        C1528520pln c1528520pln = new C1528520pln(C1525850phU.LIZ(uri), 2);
        forestLoader.getClass();
        return Integer.valueOf(ForestLoader.LJFF(forest, str, null, "jsb", "caijing_yuefu_preload", preloadType, null, c1528520pln, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNull(list);
        C0O0S c0o0s = (C0O0S) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (c0o0s == null) {
            boolean z = C0O03.LIZ;
            String str = aLambdaS65S1000000_14.s0;
            if (!C0O03.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preCreateView: no entity for layoutName ");
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        } else {
            WindowDynamicViewCache windowDynamicViewCache = WindowDynamicViewCache.a;
            if (!WindowDynamicViewCache.d.containsKey(c0o0s.LIZ)) {
                windowDynamicViewCache.LJ(CollectionsKt__CollectionsJVMKt.listOf(new C0O0T(c0o0s.LIZ, c0o0s.LIZJ, c0o0s.LIZIZ)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) {
        Long sortType;
        Integer sort;
        String targetFilterType;
        String clickedProducts;
        String targetCategory;
        String string;
        String targetSubCategory;
        String childCategory;
        InterfaceC607160Nkt interfaceC607160Nkt;
        InterfaceC607160Nkt interfaceC607160Nkt2;
        InterfaceC607160Nkt interfaceC607160Nkt3;
        InterfaceC607160Nkt interfaceC607160Nkt4;
        InterfaceC607160Nkt interfaceC607160Nkt5;
        InterfaceC607160Nkt interfaceC607160Nkt6;
        InterfaceC607160Nkt interfaceC607160Nkt7;
        InterfaceC607050Nki reqParam = (InterfaceC607050Nki) obj;
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        String path = aLambdaS65S1000000_14.s0;
        Intrinsics.checkNotNullParameter(path, "path");
        ECWindowApi.LIZ.getClass();
        ECWindowApi eCWindowApi = C607140Nkr.LIZJ;
        if (eCWindowApi != null) {
            String secAuthorId = reqParam.getSecAuthorId();
            int tabType = reqParam.getTabType();
            int pageNum = reqParam.getPageNum();
            Integer numValueOf = Integer.valueOf(reqParam.getPageSize());
            String passThroughApi = reqParam.getPassThroughApi();
            boolean z = reqParam instanceof InterfaceC607160Nkt;
            if (z && (interfaceC607160Nkt7 = (InterfaceC607160Nkt) reqParam) != null) {
                sortType = interfaceC607160Nkt7.getSortType();
            } else {
                sortType = null;
            }
            if (z && (interfaceC607160Nkt6 = (InterfaceC607160Nkt) reqParam) != null) {
                sort = interfaceC607160Nkt6.getSort();
            } else {
                sort = null;
            }
            if (z && (interfaceC607160Nkt5 = (InterfaceC607160Nkt) reqParam) != null) {
                targetFilterType = interfaceC607160Nkt5.getTargetFilterType();
            } else {
                targetFilterType = null;
            }
            String commonPassThroughParam = reqParam.getCommonPassThroughParam();
            Boolean boolValueOf = Boolean.valueOf(reqParam.isFirstEnter());
            if (z && (interfaceC607160Nkt4 = (InterfaceC607160Nkt) reqParam) != null) {
                clickedProducts = interfaceC607160Nkt4.getClickedProducts();
            } else {
                clickedProducts = null;
            }
            if (z && (interfaceC607160Nkt3 = (InterfaceC607160Nkt) reqParam) != null) {
                targetCategory = interfaceC607160Nkt3.getTargetCategory();
            } else {
                targetCategory = null;
            }
            Integer upgradeVersion = reqParam.getUpgradeVersion();
            String forceInsertInfo = reqParam.getForceInsertInfo();
            String ecExtra = reqParam.getEcExtra();
            synchronized (WindowDynamicViewCache.a) {
                string = WindowDynamicViewCache.f.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            if (z && (interfaceC607160Nkt2 = (InterfaceC607160Nkt) reqParam) != null) {
                targetSubCategory = interfaceC607160Nkt2.getTargetSubCategory();
            } else {
                targetSubCategory = null;
            }
            if (z && (interfaceC607160Nkt = (InterfaceC607160Nkt) reqParam) != null) {
                childCategory = interfaceC607160Nkt.getChildCategory();
            } else {
                childCategory = null;
            }
            Observable<WindowHybridTabDataListResponseDTO> windowTabExtBffDataList = eCWindowApi.getWindowTabExtBffDataList(path, secAuthorId, tabType, pageNum, numValueOf, passThroughApi, sortType, sort, targetFilterType, commonPassThroughParam, boolValueOf, clickedProducts, targetCategory, upgradeVersion, forceInsertInfo, ecExtra, string, targetSubCategory, childCategory);
            if (windowTabExtBffDataList != null) {
                return windowTabExtBffDataList;
            }
        }
        Observable observableError = Observable.error(new Throwable("ECNetworkService not init"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS65S1000000_14 aLambdaS65S1000000_14, Object obj) throws JSONException {
        boolean z;
        Boolean bool;
        String str;
        Observable<String> observableReport;
        Observable observableIo2main;
        String str2;
        String strTakeIfNotEmpty;
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            String str3 = aLambdaS65S1000000_14.s0;
            if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                z = false;
            } else {
                z = true;
            }
            Boolean bool2 = null;
            if (!z) {
                Object objOpt = jSONObject.opt("url");
                if ((objOpt instanceof String) && (str2 = (String) objOpt) != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str2)) != null) {
                    jSONObject.put("url", C5804027z.LIZ(strTakeIfNotEmpty, "csp_sec_shop_id", aLambdaS65S1000000_14.s0));
                }
            }
            Object objOpt2 = jSONObject.opt("cancel_request");
            if (objOpt2 instanceof Boolean) {
                bool = (Boolean) objOpt2;
            } else {
                bool = null;
            }
            Object objOpt3 = jSONObject.opt("is_allowed");
            if (objOpt3 instanceof Boolean) {
                bool2 = (Boolean) objOpt3;
            }
            if (bool != null && bool2 != null && (bool.booleanValue() || !bool2.booleanValue())) {
                Object obj2 = "unknown";
                if (bool.booleanValue()) {
                    str = "enforce";
                } else if (bool.booleanValue() || bool2.booleanValue()) {
                    str = "unknown";
                } else {
                    str = "reported";
                }
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("type", "csp-violation");
                Object objOpt4 = jSONObject.opt("origin");
                if (objOpt4 == null) {
                    objOpt4 = "unknown";
                }
                pairArr[1] = TuplesKt.to("url", objOpt4);
                Pair[] pairArr2 = new Pair[4];
                Object objOpt5 = jSONObject.opt("url");
                if (objOpt5 == null) {
                    objOpt5 = "unknown";
                }
                pairArr2[0] = TuplesKt.to("blockedURL", objOpt5);
                Object objOpt6 = jSONObject.opt("origin");
                if (objOpt6 == null) {
                    objOpt6 = "unknown";
                }
                pairArr2[1] = TuplesKt.to("documentURL", objOpt6);
                pairArr2[2] = TuplesKt.to("disposition", str);
                Object objOpt7 = jSONObject.opt("matched_rule");
                if (objOpt7 != null) {
                    obj2 = objOpt7;
                }
                pairArr2[3] = TuplesKt.to("originalPolicy", obj2);
                pairArr[2] = TuplesKt.to("body", MapsKt__MapsKt.hashMapOf(pairArr2));
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                ECStoreCspApi.LIZ.getClass();
                ECStoreCspApi eCStoreCspApi = C0NTS.LIZIZ;
                if (eCStoreCspApi != null && (observableReport = eCStoreCspApi.report("https://mon.zijieapi.com/monitor_browser/collect/batch/security/?bid=isv_h5_page", new Map[]{mapHashMapOf})) != null && (observableIo2main = SchedulerUtilKt.io2main(observableReport)) != null) {
                    observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(162), 60), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(163), 60));
                }
            }
        }
        return Unit.INSTANCE;
    }
}
