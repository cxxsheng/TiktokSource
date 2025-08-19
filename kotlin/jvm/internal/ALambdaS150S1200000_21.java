package kotlin.jvm.internal;

import X.C0G0D;
import X.C0Y3F;
import X.C0Y3G;
import X.C0YK7;
import X.C0YK8;
import X.C0YK9;
import X.C0YKA;
import X.C0YKB;
import X.C0YKC;
import X.C0YME;
import X.C0YMF;
import X.C19592211eH;
import X.C21400218iD;
import X.C875660YGr;
import X.C875670YGs;
import X.InterfaceC19773912Ic;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.ad.search.AdTextProgressButton;
import com.ss.android.ugc.aweme.ad.search.SearchAdItemView;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommoditySingleViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.shop.SearchShopViewHolder;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS150S1200000_21 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, String str, MediaError mediaError, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchVideoListenerDelegate;
        this.s0 = str;
        this.l1 = mediaError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, String str, PlayerFirstFrameEvent playerFirstFrameEvent, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchVideoListenerDelegate;
        this.s0 = str;
        this.l1 = playerFirstFrameEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchVideoListenerDelegate;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(String str, View view, C0YK7 c0yk7, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = c0yk7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(String str, View view, C0YK8 c0yk8, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = c0yk8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(String str, View view, C0YK9 c0yk9, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = c0yk9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(String str, View view, C0YKA c0yka, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = c0yka;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(String str, View view, C0YKB c0ykb, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = c0ykb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(String str, View view, C0YKC c0ykc, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = c0ykc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(String str, View view, SearchLiveCommodityDoubleViewHolder searchLiveCommodityDoubleViewHolder, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = searchLiveCommodityDoubleViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(String str, View view, SearchLiveCommoditySingleViewHolder searchLiveCommoditySingleViewHolder, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = searchLiveCommoditySingleViewHolder;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(aLambdaS150S1200000_21.s0)) {
            pageFinderVia = PageFinder.via(aLambdaS150S1200000_21.s0);
        } else {
            pageFinderVia = PageFinder.via((View) aLambdaS150S1200000_21.l1);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        ((C0YKB) aLambdaS150S1200000_21.l2).p.LJIIIIZZ(btmSDK.createReportParams("c6098.d316685", pageFinderVia));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(aLambdaS150S1200000_21.s0)) {
            pageFinderVia = PageFinder.via(aLambdaS150S1200000_21.s0);
        } else {
            pageFinderVia = PageFinder.via((View) aLambdaS150S1200000_21.l1);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        ((C0YK8) aLambdaS150S1200000_21.l2).F2(btmSDK.createReportParams("c6098.d445486", pageFinderVia));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(aLambdaS150S1200000_21.s0)) {
            pageFinderVia = PageFinder.via(aLambdaS150S1200000_21.s0);
        } else {
            pageFinderVia = PageFinder.via((View) aLambdaS150S1200000_21.l1);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        ((C0YKC) aLambdaS150S1200000_21.l2).A2().LJIIIIZZ(btmSDK.createReportParams("c6098.d77610", pageFinderVia));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS150S1200000_21.l1, R.id.b6v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new C0YMF((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (CommodityContentRecommendListener) ((C0YKC) aLambdaS150S1200000_21.l2).F.getValue(), ((C0YKC) aLambdaS150S1200000_21.l2).M2(), new ALambdaS150S1200000_21(aLambdaS150S1200000_21.s0, (View) aLambdaS150S1200000_21.l1, (C0YKC) aLambdaS150S1200000_21.l2, 11));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(aLambdaS150S1200000_21.s0)) {
            pageFinderVia = PageFinder.via(aLambdaS150S1200000_21.s0);
        } else {
            pageFinderVia = PageFinder.via((View) aLambdaS150S1200000_21.l1);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        ((C0YK9) aLambdaS150S1200000_21.l2).p.LJIIIIZZ(btmSDK.createReportParams("c6098.d77610", pageFinderVia));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS150S1200000_21 aLambdaS150S1200000_21) throws Throwable {
        SearchShopViewHolder searchShopViewHolder = (SearchShopViewHolder) aLambdaS150S1200000_21.l2;
        FrameLayout parent = searchShopViewHolder.A;
        C875670YGs c875670YGs = searchShopViewHolder.F;
        Integer num = (Integer) aLambdaS150S1200000_21.l1;
        String str = aLambdaS150S1200000_21.s0;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31c9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C875660YGr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, searchShopViewHolder, c875670YGs, num, str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS150S1200000_21.l2).LIZIZ();
        String str = aLambdaS150S1200000_21.s0;
        JSONObject jSONObject = (JSONObject) aLambdaS150S1200000_21.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayStop(str, jSONObject);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS150S1200000_21.l2).LIZIZ();
        String str = aLambdaS150S1200000_21.s0;
        PlayerFirstFrameEvent playerFirstFrameEvent = (PlayerFirstFrameEvent) aLambdaS150S1200000_21.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onRenderFirstFrame(str, playerFirstFrameEvent);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS150S1200000_21.l2).LIZIZ();
        String str = aLambdaS150S1200000_21.s0;
        MediaError mediaError = (MediaError) aLambdaS150S1200000_21.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onRetryOnError(str, mediaError);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS150S1200000_21.l1, R.id.b6v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CommodityContentRecommendListener commodityContentRecommendListener = (CommodityContentRecommendListener) ((C0YKB) aLambdaS150S1200000_21.l2).K.getValue();
        C0YKB c0ykb = (C0YKB) aLambdaS150S1200000_21.l2;
        return new C0YMF((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, commodityContentRecommendListener, c0ykb.E, new ALambdaS150S1200000_21(aLambdaS150S1200000_21.s0, (View) aLambdaS150S1200000_21.l1, c0ykb, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(aLambdaS150S1200000_21.s0)) {
            pageFinderVia = PageFinder.via(aLambdaS150S1200000_21.s0);
        } else {
            pageFinderVia = PageFinder.via((View) aLambdaS150S1200000_21.l1);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        ((C0YKA) aLambdaS150S1200000_21.l2).p.LJIIIIZZ(btmSDK.createReportParams("c6098.d445486", pageFinderVia));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        View viewRequireViewById = ViewCompat.requireViewById((View) aLambdaS150S1200000_21.l1, R.id.v_c_res_0x7f0a9206);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        View view = (View) aLambdaS150S1200000_21.l1;
        C0YKA c0yka = (C0YKA) aLambdaS150S1200000_21.l2;
        SmartImageView smartImageView = c0yka.i;
        CommodityContentRecommendListener commodityContentRecommendListener = (CommodityContentRecommendListener) c0yka.L.getValue();
        C0YKA c0yka2 = (C0YKA) aLambdaS150S1200000_21.l2;
        return new C0YME((ViewGroup) viewRequireViewById, view, smartImageView, commodityContentRecommendListener, false, c0yka2.E, new ALambdaS150S1200000_21(aLambdaS150S1200000_21.s0, (View) aLambdaS150S1200000_21.l1, c0yka2, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(aLambdaS150S1200000_21.s0)) {
            pageFinderVia = PageFinder.via(aLambdaS150S1200000_21.s0);
        } else {
            pageFinderVia = PageFinder.via((View) aLambdaS150S1200000_21.l1);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        ((SearchLiveCommodityDoubleViewHolder) aLambdaS150S1200000_21.l2).D2().LJIIIIZZ(btmSDK.createReportParams("c6098.d97903", pageFinderVia));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS150S1200000_21.l1, R.id.b6v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CommodityContentRecommendListener commodityContentRecommendListener = (CommodityContentRecommendListener) ((SearchLiveCommodityDoubleViewHolder) aLambdaS150S1200000_21.l2).f9382O.getValue();
        SearchLiveCommodityDoubleViewHolder searchLiveCommodityDoubleViewHolder = (SearchLiveCommodityDoubleViewHolder) aLambdaS150S1200000_21.l2;
        return new C0YMF((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, commodityContentRecommendListener, searchLiveCommodityDoubleViewHolder.M, new ALambdaS150S1200000_21(aLambdaS150S1200000_21.s0, (View) aLambdaS150S1200000_21.l1, searchLiveCommodityDoubleViewHolder, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(aLambdaS150S1200000_21.s0)) {
            pageFinderVia = PageFinder.via(aLambdaS150S1200000_21.s0);
        } else {
            pageFinderVia = PageFinder.via((View) aLambdaS150S1200000_21.l1);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        ((SearchLiveCommoditySingleViewHolder) aLambdaS150S1200000_21.l2).C.LJIIIIZZ(btmSDK.createReportParams("c6098.d97903", pageFinderVia));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS150S1200000_21.l1, R.id.v_c_res_0x7f0a9206);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View view = (View) aLambdaS150S1200000_21.l1;
        SearchLiveCommoditySingleViewHolder searchLiveCommoditySingleViewHolder = (SearchLiveCommoditySingleViewHolder) aLambdaS150S1200000_21.l2;
        SmartImageView smartImageView = searchLiveCommoditySingleViewHolder.x;
        CommodityContentRecommendListener commodityContentRecommendListener = (CommodityContentRecommendListener) searchLiveCommoditySingleViewHolder.P.getValue();
        SearchLiveCommoditySingleViewHolder searchLiveCommoditySingleViewHolder2 = (SearchLiveCommoditySingleViewHolder) aLambdaS150S1200000_21.l2;
        return new C0YME((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view, smartImageView, commodityContentRecommendListener, false, searchLiveCommoditySingleViewHolder2.M, new ALambdaS150S1200000_21(aLambdaS150S1200000_21.s0, (View) aLambdaS150S1200000_21.l1, searchLiveCommoditySingleViewHolder2, 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(aLambdaS150S1200000_21.s0)) {
            pageFinderVia = PageFinder.via(aLambdaS150S1200000_21.s0);
        } else {
            pageFinderVia = PageFinder.via((View) aLambdaS150S1200000_21.l1);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        ((C0YK7) aLambdaS150S1200000_21.l2).F2(btmSDK.createReportParams("c6098.d445486", pageFinderVia));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        View viewRequireViewById = ViewCompat.requireViewById((View) aLambdaS150S1200000_21.l1, R.id.v_c_res_0x7f0a9206);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        View view = (View) aLambdaS150S1200000_21.l1;
        C0YK9 c0yk9 = (C0YK9) aLambdaS150S1200000_21.l2;
        return new C0YME((ViewGroup) viewRequireViewById, view, c0yk9.i, (CommodityContentRecommendListener) c0yk9.G.getValue(), false, ((C0YK9) aLambdaS150S1200000_21.l2).M2(), new ALambdaS150S1200000_21(aLambdaS150S1200000_21.s0, (View) aLambdaS150S1200000_21.l1, (C0YK9) aLambdaS150S1200000_21.l2, 13));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS150S1200000_21 aLambdaS150S1200000_21) {
        InterfaceC19773912Ic downloadDepend;
        if (((SearchAdItemView) aLambdaS150S1200000_21.l2).h == 0) {
            ((C19592211eH) C21400218iD.LJII()).LIZIZ(((SearchAdItemView) aLambdaS150S1200000_21.l2).getAwemeRawAd(), ((AdTextProgressButton) ((SearchAdItemView) aLambdaS150S1200000_21.l2).LIZ(R.id.u2c)).getText(), "result_ad");
        }
        AdDownloadEventConfig adDownloadEventConfigLJFF = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJFF((AwemeRawAd) aLambdaS150S1200000_21.l1, "result_ad", aLambdaS150S1200000_21.s0);
        IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
        if (iAdAppDownloadServiceLJIIL != null && (downloadDepend = iAdAppDownloadServiceLJIIL.getDownloadDepend()) != null) {
            downloadDepend.LJIIL(adDownloadEventConfigLJFF, "search_ad");
        }
        AppDownloadServiceDelegate.LJIIL().LJIIJ().action(((AwemeRawAd) aLambdaS150S1200000_21.l1).getDownloadUrl(), C0G0D.LJII(((AwemeRawAd) aLambdaS150S1200000_21.l1).getCreativeId()), 2, adDownloadEventConfigLJFF, AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIIZILJ((AwemeRawAd) aLambdaS150S1200000_21.l1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(View view, SearchLiveCommodityDoubleViewHolder searchLiveCommodityDoubleViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = searchLiveCommodityDoubleViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(View view, C0YK9 c0yk9, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = c0yk9;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(View view, C0YKC c0ykc, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = c0ykc;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(View view, SearchLiveCommoditySingleViewHolder searchLiveCommoditySingleViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = searchLiveCommoditySingleViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(View view, C0YKA c0yka, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = c0yka;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(View view, C0YKB c0ykb, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = c0ykb;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(SearchShopViewHolder searchShopViewHolder, Integer num, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchShopViewHolder;
        this.l1 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1200000_21(SearchAdItemView searchAdItemView, AwemeRawAd awemeRawAd, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchAdItemView;
        this.l1 = awemeRawAd;
        this.s0 = str;
    }
}
