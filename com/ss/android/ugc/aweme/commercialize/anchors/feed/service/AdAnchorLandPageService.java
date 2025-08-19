package com.ss.android.ugc.aweme.commercialize.anchors.feed.service;

import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C18NA;
import X.C18NB;
import Y.AConsumerS131S0100000_44;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.anchors.api.IAdAnchorLandPageService;
import com.ss.android.ugc.aweme.commercialize.anchors.settings.AdAnchorPreloadData;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdAnchorLandPageService implements IAdAnchorLandPageService {
    public static volatile AdAnchorLandPageService LJIIIIZZ;
    public String LIZIZ;
    public String LIZJ;
    public C18NA LIZLLL;
    public String LJ;
    public String LJFF;
    public final AdAnchorLandPageApi LJII;
    public final String LIZ = "AdAnchorLandPageService";
    public final int LJI = 1;

    public interface AdAnchorLandPageApi {
        @GET("/aweme/v1/saiyan/industry/component/anchor/page")
        Observable<String> getAnchorLandPageData(@Query("ad_id") String str, @Query("component_id") String str2, @Query("cmpt_version") String str3, @Query(MiPushMessage.KEY_EXTRA) String str4, @Query(Constants.APP_ID) String str5, @Query("ad_anchor_new_title") String str6);
    }

    public static AdAnchorLandPageService LJFF() {
        if (LJIIIIZZ == null) {
            synchronized (AdAnchorLandPageService.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new AdAnchorLandPageService();
                }
            }
        }
        return LJIIIIZZ;
    }

    public static IAdAnchorLandPageService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdAnchorLandPageService.class, false);
        if (serviceFromMap != null) {
            return (IAdAnchorLandPageService) serviceFromMap;
        }
        return LJFF();
    }

    public AdAnchorLandPageService() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://api.amemv.com").create(AdAnchorLandPageApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LJII = (AdAnchorLandPageApi) objCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.commercialize.anchors.api.IAdAnchorLandPageService
    public final void LIZJ(String str) throws JSONException {
        if (str == null || str.length() == 0 || !((Boolean) AdAnchorPreloadData.LIZ.getValue()).booleanValue()) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        try {
            Uri uri = Uri.parse(str);
            if (!Intrinsics.areEqual(uri.getQueryParameter("anchor_page_preload_enable"), ProfileManager.VERSION)) {
                return;
            }
            final ?? queryParameter = uri.getQueryParameter("ad_plan_id_for_sell_point_query");
            objectRef.element = queryParameter;
            final String queryParameter2 = uri.getQueryParameter("component_id");
            String queryParameter3 = uri.getQueryParameter("cmpt_version");
            String queryParameter4 = uri.getQueryParameter("item_id");
            String queryParameter5 = uri.getQueryParameter("author_id");
            String queryParameter6 = uri.getQueryParameter("show_product_info_anchor_page");
            String queryParameter7 = uri.getQueryParameter(Constants.APP_ID);
            String queryParameter8 = uri.getQueryParameter("ad_anchor_new_title");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("item_id", queryParameter4);
            jSONObject.put("author_id", queryParameter5);
            jSONObject.put("device_platform", "android");
            jSONObject.put("show_product_info_anchor_page", queryParameter6);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            AdALogHelper.LJIIIIZZ(this.LIZ, "request AdAnchorLandPageData");
            this.LJII.getAnchorLandPageData(queryParameter, queryParameter2, queryParameter3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, queryParameter7, queryParameter8).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.anchors.feed.service.AdAnchorLandPageService$requestAdAnchorLandPageData$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                    C18NA c18na;
                    String str3 = str2;
                    AdAnchorLandPageService adAnchorLandPageService = this.this$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(queryParameter);
                    sb.append('_');
                    sb.append(queryParameter2);
                    adAnchorLandPageService.LIZJ = StringBuilderCache.release(sb);
                    AdAnchorLandPageService adAnchorLandPageService2 = this.this$0;
                    adAnchorLandPageService2.LIZIZ = str3;
                    if (Intrinsics.areEqual(adAnchorLandPageService2.LJ, queryParameter) && Intrinsics.areEqual(this.this$0.LJFF, queryParameter2) && (c18na = this.this$0.LIZLLL) != null) {
                        c18na.onSuccess(str3);
                    }
                    AdAnchorLandPageService adAnchorLandPageService3 = this.this$0;
                    adAnchorLandPageService3.LIZLLL = null;
                    adAnchorLandPageService3.LJ = null;
                    adAnchorLandPageService3.LJFF = null;
                    AdALogHelper.LJIIIIZZ(adAnchorLandPageService3.LIZ, "request onSuccess");
                    return Unit.INSTANCE;
                }
            }, 23), new AConsumerS131S0100000_44((Function1) new ALambdaS517S0200000_44(this, (AdAnchorLandPageService) objectRef, (Ref.ObjectRef<String>) 12), 23));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.anc2.f.se.AdAnchorLandPageService", "requestAdAnchorLandPageData", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL(0, Integer.valueOf(this.LJI), (String) objectRef.element, e.toString());
            String str2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request Exception: ");
            sb.append(e);
            AdALogHelper.LJIIIIZZ(str2, StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.api.IAdAnchorLandPageService
    public final String LIZ(String str, String str2) {
        String str3 = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        if (Intrinsics.areEqual(str3, StringBuilderCache.release(sb))) {
            return this.LIZIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.api.IAdAnchorLandPageService
    public final void LIZIZ(String str, String str2, C18NB callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZLLL = callback;
        this.LJ = str;
        this.LJFF = str2;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.api.IAdAnchorLandPageService
    public final void LIZLLL(Integer num, Integer num2, String str, String str2) {
        String str3 = null;
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "ad_anchor_landpage_request", str, str3, str3, str3, str3, 32));
        c1570200qr1LIZ.LJIILIIL.LIZLLL(num, "status");
        c1570200qr1LIZ.LJIILIIL.LIZLLL(num2, SyncSampleEntry.TYPE);
        c1570200qr1LIZ.LJIILIIL.LIZLLL(str2, "msg");
        c1570200qr1LIZ.LIZIZ();
    }
}
