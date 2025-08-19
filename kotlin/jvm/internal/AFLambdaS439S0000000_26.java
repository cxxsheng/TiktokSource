package kotlin.jvm.internal;

import X.C1170670gSc;
import X.C1182480glf;
import X.C1195150h66;
import X.C1195710h70;
import X.C1207650hQG;
import X.C1209470hTC;
import X.C1213710ha2;
import X.C1218010hgy;
import X.C1224460hrN;
import X.C1224470hrO;
import X.C1224480hrP;
import X.C1224490hrQ;
import X.C1224800hrv;
import X.C1230240i0h;
import X.InterfaceC1208950hSM;
import X.InterfaceC1209450hTA;
import X.InterfaceC1209530hTI;
import X.InterfaceC1209570hTM;
import android.graphics.Bitmap;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.inner.C2HubbleInternalUIExtension;
import com.ss.android.ugc.aweme.hubble.feed.inner.C2MiddlePageFeedDataExtension;
import com.ss.android.ugc.aweme.hubble.feed.mob.HubbleInnerMobExtension;
import com.ss.android.ugc.aweme.hubble.feed.utils.C2MiddlePageRounterKt;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import io.noties.markwon.html.customdata.ICustomDataSpan;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public class AFLambdaS439S0000000_26 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(13);
    public final int $t;

    public static AFLambdaS439S0000000_26 get$arr$(int i) {
        AFLambdaS439S0000000_26 aFLambdaS439S0000000_26 = (AFLambdaS439S0000000_26) arr$.get(i);
        if (aFLambdaS439S0000000_26 != null) {
            return aFLambdaS439S0000000_26;
        }
        arr$.compareAndSet(i, null, new AFLambdaS439S0000000_26(i));
        return (AFLambdaS439S0000000_26) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS439S0000000_26(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        JsonObject home = (JsonObject) obj;
        JsonObject rare = (JsonObject) obj2;
        Intrinsics.checkNotNullParameter(home, "home");
        Intrinsics.checkNotNullParameter(rare, "rare");
        return TuplesKt.to(home, rare);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        SearchVTagInfo searchVTagInfo = (SearchVTagInfo) obj;
        Bitmap videoFrame = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(searchVTagInfo, "searchVTagInfo");
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        return new C1213710ha2(searchVTagInfo, videoFrame);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        return Integer.valueOf(((C1224480hrP) obj).LIZIZ.LIZLLL - ((C1224480hrP) obj2).LIZIZ.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        return Integer.valueOf(((C1224460hrN) obj).LIZIZ.LIZJ - ((C1224460hrN) obj2).LIZIZ.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        return Integer.valueOf(((C1224490hrQ) obj).LIZIZ.LIZLLL - ((C1224490hrQ) obj2).LIZIZ.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        return Integer.valueOf(((C1224470hrO) obj).LIZIZ.LIZJ - ((C1224470hrO) obj2).LIZIZ.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        InterfaceC1208950hSM top1CardModuleApi = (InterfaceC1208950hSM) obj;
        C1207650hQG foldViewListener = (C1207650hQG) obj2;
        Intrinsics.checkNotNullParameter(top1CardModuleApi, "top1CardModuleApi");
        Intrinsics.checkNotNullParameter(foldViewListener, "foldViewListener");
        top1CardModuleApi.C(foldViewListener);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue > -1 && jLongValue > -1) {
            C1182480glf.LJI(C1182480glf.LIZ, iIntValue, null, Long.valueOf(jLongValue), 2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue > -1 && jLongValue > -1) {
            C1182480glf.LJI(C1182480glf.LIZ, iIntValue, null, Long.valueOf(jLongValue), 2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        float fLJ;
        C1195150h66 c1195150h66 = (C1195150h66) obj2;
        C1195710h70 c1195710h70LIZIZ = ((C1195150h66) obj).LIZIZ();
        float fLJ2 = 0.0f;
        if (c1195710h70LIZIZ != null) {
            fLJ = c1195710h70LIZIZ.LJ();
        } else {
            fLJ = 0.0f;
        }
        C1195710h70 c1195710h70LIZIZ2 = c1195150h66.LIZIZ();
        if (c1195710h70LIZIZ2 != null) {
            fLJ2 = c1195710h70LIZIZ2.LJ();
        }
        return Integer.valueOf(Float.compare(fLJ, fLJ2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        DetailFeedRouter videoRouteConfig = (DetailFeedRouter) obj;
        C2CardContext it = (C2CardContext) obj2;
        Intrinsics.checkNotNullParameter(videoRouteConfig, "$this$videoRouteConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        videoRouteConfig.uiExtension(C2HubbleInternalUIExtension.class);
        videoRouteConfig.mobExtension(HubbleInnerMobExtension.class);
        videoRouteConfig.dataExtension(C2MiddlePageFeedDataExtension.class, it.l);
        videoRouteConfig.withUrl(C2MiddlePageRounterKt.LIZIZ(it).LIZJ());
        videoRouteConfig.withParam("key_detail_feed_param", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        InterfaceC1209570hTM interfaceC1209570hTM;
        Object next;
        InterfaceC1209530hTI interfaceC1209530hTI;
        Object obj3;
        String str;
        InterfaceC1209530hTI interfaceC1209530hTI2;
        ICustomDataSpan span = (ICustomDataSpan) obj;
        Map map = (Map) obj2;
        Intrinsics.checkNotNullParameter(span, "span");
        String type = span.getDataType();
        Intrinsics.checkNotNullParameter(type, "type");
        Collection<InterfaceC1209450hTA> collectionValues = C1209470hTC.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            interfaceC1209570hTM = null;
            if (it.hasNext()) {
                next = it.next();
                InterfaceC1209450hTA interfaceC1209450hTA = (InterfaceC1209450hTA) next;
                if ((interfaceC1209450hTA instanceof InterfaceC1209530hTI) && (interfaceC1209530hTI2 = (InterfaceC1209530hTI) interfaceC1209450hTA) != null) {
                    interfaceC1209530hTI2.LIZJ();
                    str = "decision-rich_medias";
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, type)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1209450hTA interfaceC1209450hTA2 = (InterfaceC1209450hTA) next;
        if (!(interfaceC1209450hTA2 instanceof InterfaceC1209530hTI) || (interfaceC1209530hTI = (InterfaceC1209530hTI) interfaceC1209450hTA2) == null) {
            return null;
        }
        if (map != null) {
            obj3 = map.get("async_tag_data_cache");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof InterfaceC1209570hTM) {
            interfaceC1209570hTM = (InterfaceC1209570hTM) obj3;
        }
        return interfaceC1209530hTI.LIZ(span, interfaceC1209570hTM);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS439S0000000_26 aFLambdaS439S0000000_26, Object obj, Object obj2) {
        String previousPage;
        String shareUrl;
        String aid;
        DetailFeedParam videoRouteConfig = (DetailFeedParam) obj;
        C2CardContext it = (C2CardContext) obj2;
        Intrinsics.checkNotNullParameter(videoRouteConfig, "$this$videoRouteConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        SearchEnterParam searchEnterParamLIZJ = C1230240i0h.LIZJ(it.c.getFragment().getActivity());
        if (searchEnterParamLIZJ == null || (previousPage = searchEnterParamLIZJ.getPreviousPage()) == null) {
            previousPage = "deeplink";
        }
        videoRouteConfig.setEnterFrom("search_middle_page");
        String str = C1224800hrv.LIZLLL;
        int iLIZ = it.LIZ();
        String strLIZJ = C2MiddlePageRounterKt.LIZJ(it.j);
        Aweme aweme = it.l;
        String str2 = "";
        if (aweme == null || (shareUrl = aweme.getShareUrl()) == null) {
            shareUrl = "";
        }
        String str3 = C1224800hrv.LJ;
        if (str3 == null) {
            str3 = "";
        }
        C1218010hgy c1218010hgy = new C1218010hgy("search_middle_page", "first", str, Integer.valueOf(iLIZ), strLIZJ, str3, shareUrl, previousPage, new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(395))).toString());
        HashMap<String, String> map = new HashMap<>();
        String json = GsonProtectorUtils.toJson(new Gson(), c1218010hgy);
        json.toString();
        map.put("search_params", json);
        Aweme aweme2 = it.l;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str2 = aid;
        }
        map.put("from_gid", str2);
        videoRouteConfig.setFeedParamExtra(map);
        return Unit.INSTANCE;
    }
}
