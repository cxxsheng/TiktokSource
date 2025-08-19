package com.ss.android.ugc.aweme.discover.commodity.marketing;

import X.C1175870gb0;
import X.C1181120gjT;
import X.C1187770guC;
import X.C877210YMq;
import X.C895310Yxa;
import X.InterfaceC1181990gks;
import X.InterfaceC1182290glM;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityCoinTaskBannerResponse;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class MarketingRitServiceImpl implements MarketingRitService {
    public String LIZ;
    public boolean LIZIZ;
    public WeakReference<FrameLayout> LIZJ;
    public WeakReference<Context> LIZLLL;
    public WeakReference<Fragment> LJ;
    public BulletContainerView LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIJJI;
    public WeakReference<InterfaceC1182290glM> LJIILIIL;
    public final JSONObject LJIIIZ = new JSONObject();
    public final JSONObject LJIIJ = new JSONObject();
    public boolean LJIIL = true;

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final String getJumpSchema() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void release() {
        BulletContainerView bulletContainerView = this.LJFF;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        WeakReference<FrameLayout> weakReference = this.LIZJ;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference<Fragment> weakReference2 = this.LJ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        WeakReference<Context> weakReference3 = this.LIZLLL;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void LJIIJJI() {
        Boolean boolValueOf;
        JSONObject jSONObjectOptJSONObject;
        Fragment fragment;
        if (!LJIILLIIL()) {
            C1181120gjT.LJFF("MarketingRitManager", "locateToCommodityTab checkEnvValid failed");
            return;
        }
        WeakReference<Fragment> weakReference = this.LJ;
        String strOptString = null;
        if (weakReference != null && (fragment = weakReference.get()) != null) {
            boolValueOf = Boolean.valueOf(fragment.getUserVisibleHint());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            JSONObject jSONObject = this.LJIIJ;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("search_params")) != null) {
                strOptString = jSONObjectOptJSONObject.optString("enter_from");
            }
            if (Intrinsics.areEqual(strOptString, "search_order_center") || Intrinsics.areEqual(strOptString, "search_ecommerce")) {
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ != null) {
                    iSearchBusinessServiceLIZIZ.LJIILLIIL(new C1175870gb0("goods", "switch_tab", false, null, 8));
                }
            }
        }
    }

    public final boolean LJIILLIIL() {
        String str;
        String str2;
        WeakReference<Context> weakReference;
        WeakReference<FrameLayout> weakReference2;
        Fragment fragment;
        Context context;
        Context context2;
        WeakReference<FrameLayout> weakReference3;
        Fragment fragment2;
        String str3 = this.LJIIIIZZ;
        if (str3 != null && str3.length() != 0) {
            WeakReference<Context> weakReference4 = this.LIZLLL;
            if (weakReference4 == null || weakReference4.get() == null || (weakReference3 = this.LIZJ) == null || weakReference3.get() == null) {
                return false;
            }
            WeakReference<Fragment> weakReference5 = this.LJ;
            if (weakReference5 == null || (fragment2 = weakReference5.get()) == null || fragment2.isAdded()) {
                return true;
            }
            return false;
        }
        if (this.LIZIZ) {
            IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
            if (iMarketingServiceV2LJIIIZ != null) {
                WeakReference<Context> weakReference6 = this.LIZLLL;
                if (weakReference6 != null) {
                    context2 = weakReference6.get();
                } else {
                    context2 = null;
                }
                iMarketingServiceV2LJIIIZ.changeComponentVisible(context2, null, false);
            }
            BulletContainerView bulletContainerView = this.LJFF;
            if (bulletContainerView != null) {
                bulletContainerView.setVisibility(8);
            }
            return false;
        }
        IMarketingServiceV2 iMarketingServiceV2LJIIIZ2 = MarketingServiceImplV2.LJIIIZ();
        if (iMarketingServiceV2LJIIIZ2 != null) {
            WeakReference<Context> weakReference7 = this.LIZLLL;
            if (weakReference7 != null) {
                context = weakReference7.get();
            } else {
                context = null;
            }
            iMarketingServiceV2LJIIIZ2.changeComponentVisible(context, null, true);
        }
        BulletContainerView bulletContainerView2 = this.LJFF;
        if (bulletContainerView2 != null) {
            bulletContainerView2.setVisibility(0);
        }
        String str4 = this.LIZ;
        if (str4 == null || str4.length() == 0 || (str = this.LJI) == null || str.length() == 0 || (str2 = this.LJII) == null || str2.length() == 0 || (weakReference = this.LIZLLL) == null || weakReference.get() == null || (weakReference2 = this.LIZJ) == null || weakReference2.get() == null) {
            return false;
        }
        WeakReference<Fragment> weakReference8 = this.LJ;
        if (weakReference8 == null || (fragment = weakReference8.get()) == null || fragment.isAdded()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017f  */
    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl.LJFF():void");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void LIZ(String str) {
        this.LJIIJJI = str;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final MarketingRitServiceImpl LIZIZ(String str) {
        this.LIZ = str;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void LJIIL(boolean z) {
        this.LJIIL = z;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final MarketingRitService bizParamsV2(String str) {
        this.LJIIIIZZ = str;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final MarketingRitServiceImpl LJII(String str) {
        if (str == null) {
            return this;
        }
        this.LJII = str;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final MarketingRitServiceImpl LJIIIIZZ(String str) {
        if (str == null) {
            return this;
        }
        this.LJI = str;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final MarketingRitServiceImpl LJ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return this;
        }
        this.LIZLLL = new WeakReference<>(fragmentActivity);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final MarketingRitServiceImpl LJIIJ(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LIZIZ = zBooleanValue;
        return this;
    }

    public final MarketingRitServiceImpl LJIIZILJ(FrameLayout frameLayout) {
        if (frameLayout == null) {
            return this;
        }
        this.LIZJ = new WeakReference<>(frameLayout);
        return this;
    }

    public final MarketingRitServiceImpl LJIJ(Fragment fragment) {
        if (fragment == null) {
            return this;
        }
        this.LJ = new WeakReference<>(fragment);
        return this;
    }

    public final MarketingRitServiceImpl LJIJI(InterfaceC1182290glM interfaceC1182290glM) {
        if (interfaceC1182290glM != null) {
            this.LJIILIIL = new WeakReference<>(interfaceC1182290glM);
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void tb(JSONObject params) {
        InterfaceC1182290glM interfaceC1182290glM;
        Intrinsics.checkNotNullParameter(params, "params");
        C1181120gjT.LJFF("MarketingRitManager", "insertCardByLynx # MarketingRitServiceImpl");
        WeakReference<InterfaceC1182290glM> weakReference = this.LJIILIIL;
        if (weakReference != null && (interfaceC1182290glM = weakReference.get()) != null) {
            interfaceC1182290glM.tb(params);
        }
    }

    public final void LJIJJ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("ecm_load_type", Integer.valueOf(i));
        jSONObject.putOpt("ecm_rit_name", this.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_marketing_init", jSONObject, "com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl", "com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl", "monitorSearchMarketingInit", "(I)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void LIZJ(String str) throws JSONException {
        BulletContainerView bulletContainerView;
        IKitViewService kitView;
        Context context;
        if (str != null) {
            if (!LJIILLIIL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendEventToFe checkEnvValid failed, eventName = ");
                sb.append(str);
                C1181120gjT.LJFF("MarketingRitManager", StringBuilderCache.release(sb));
                return;
            }
            IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
            if (iMarketingServiceV2LJIIIZ != null) {
                WeakReference<Context> weakReference = this.LIZLLL;
                if (weakReference != null) {
                    context = weakReference.get();
                } else {
                    context = null;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pendant_toast", str);
                iMarketingServiceV2LJIIIZ.LIZLLL(context, "event_show_toast", jSONObject, null, null, null);
            }
            BulletContainerView bulletContainerView2 = this.LJFF;
            if (bulletContainerView2 == null || !bulletContainerView2.hasKitView() || (bulletContainerView = this.LJFF) == null || (kitView = bulletContainerView.getKitView()) == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pendant_toast", str);
            kitView.sendEvent("event_show_toast", jSONObject2);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void LIZLLL(boolean z) {
        WeakReference<Fragment> weakReference;
        WeakReference<FrameLayout> weakReference2;
        Context context;
        Fragment fragment;
        WeakReference<Context> weakReference3 = this.LIZLLL;
        if (weakReference3 != null && weakReference3.get() != null && (weakReference = this.LJ) != null && weakReference.get() != null && (weakReference2 = this.LIZJ) != null && weakReference2.get() != null) {
            if (this.LJII == null && this.LJIIIIZZ == null) {
                return;
            }
            WeakReference<Fragment> weakReference4 = this.LJ;
            int i = 0;
            if (weakReference4 != null && (fragment = weakReference4.get()) != null && !fragment.isAdded()) {
                return;
            }
            IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
            if (iMarketingServiceV2LJIIIZ != null) {
                WeakReference<Context> weakReference5 = this.LIZLLL;
                if (weakReference5 != null) {
                    context = weakReference5.get();
                } else {
                    context = null;
                }
                iMarketingServiceV2LJIIIZ.changeComponentVisible(context, null, z);
            }
            BulletContainerView bulletContainerView = this.LJFF;
            if (bulletContainerView != null) {
                if (!z) {
                    i = 8;
                }
                bulletContainerView.setVisibility(i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void showToast(JSONObject jSONObject) {
        Object obj;
        try {
            WeakReference<Context> weakReference = this.LIZLLL;
            FragmentActivity fragmentActivity = null;
            if (weakReference != null) {
                obj = (Context) weakReference.get();
            } else {
                obj = null;
            }
            if (obj instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) obj;
            }
            if (jSONObject != null && fragmentActivity != null) {
                String strOptString = jSONObject.optString("toast_data");
                long jOptLong = jSONObject.optLong("delay_show_time");
                if (strOptString != null && strOptString.length() != 0) {
                    MapModeKtxKt.runOnUiThread(this, jOptLong, new ALambdaS551S0200000_26(fragmentActivity, (SearchCommodityCoinTaskBannerResponse) new Gson().fromJson(strOptString, SearchCommodityCoinTaskBannerResponse.class), 5));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.mar.mar6", "stoa", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void LJIILIIL(JSONObject jSONObject) throws JSONException {
        Fragment fragment;
        boolean zOptBoolean;
        SearchEnterParam searchEnterParamLJJJZ;
        WeakReference<Fragment> weakReference = this.LJ;
        if (weakReference != null && (fragment = weakReference.get()) != null) {
            try {
                zOptBoolean = this.LJIIJ.optBoolean("from_saas", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.mar.mar6", "isfsaa2s", "java/lang/Exception", ProfileManager.VERSION);
                zOptBoolean = false;
            }
            Object objOpt = null;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            Object objOpt2 = null;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            if (zOptBoolean && (fragment instanceof ECSearchResultFragment)) {
                ECSearchResultFragment eCSearchResultFragment = (ECSearchResultFragment) fragment;
                if (eCSearchResultFragment.v != null) {
                    String extra = eCSearchResultFragment.AV().getExtra();
                    if (extra == null) {
                        ECSearchParam eCSearchParamAV = eCSearchResultFragment.AV();
                        if (jSONObject != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        eCSearchParamAV.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    } else {
                        if (jSONObject != null) {
                            objOpt2 = jSONObject.opt("coupon_industry_pass_through");
                        }
                        JSONObject jSONObject2 = new JSONObject(extra);
                        if (objOpt2 == null) {
                            jSONObject2.remove("coupon_industry_pass_through");
                        } else {
                            jSONObject2.put("coupon_industry_pass_through", objOpt2);
                        }
                        eCSearchResultFragment.AV().setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    }
                }
                eCSearchResultFragment.FV().ol1(eCSearchResultFragment.AV());
                InterfaceC1181990gks interfaceC1181990gksIV = eCSearchResultFragment.IV();
                if (interfaceC1181990gksIV != null) {
                    interfaceC1181990gksIV.LJIJJ(jSONObject);
                    return;
                }
                return;
            }
            if (jSONObject != null && (fragment instanceof PhotoSearchBaseFragment)) {
                ((PhotoSearchBaseFragment) fragment).wV(jSONObject);
                return;
            }
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(fragment.getActivity())) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enterParam: ");
                sb.append(searchEnterParamLJJJZ.getExtra());
                C1181120gjT.LJFF("MarketingRitManager", StringBuilderCache.release(sb));
                String extra2 = searchEnterParamLJJJZ.getExtra();
                if (extra2 == null) {
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                    searchEnterParamLJJJZ.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    return;
                }
                if (jSONObject != null) {
                    objOpt = jSONObject.opt("coupon_industry_pass_through");
                }
                JSONObject jSONObject3 = new JSONObject(extra2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enterParam json before: ");
                sb2.append(jSONObject3);
                C1181120gjT.LJFF("MarketingRitManager", StringBuilderCache.release(sb2));
                if (objOpt == null) {
                    jSONObject3.remove("coupon_industry_pass_through");
                } else {
                    jSONObject3.put("coupon_industry_pass_through", objOpt);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("enterParam json after: ");
                sb3.append(jSONObject3);
                C1181120gjT.LJFF("MarketingRitManager", StringBuilderCache.release(sb3));
                searchEnterParamLJJJZ.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c5  */
    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(org.json.JSONObject r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl.LJI(org.json.JSONObject):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final MarketingRitServiceImpl LJIILJJIL(Object obj, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            return this;
        }
        this.LJIIJ.put(key, obj);
        return this;
    }

    public final void LJIILL(int i, Object obj, String str) {
        try {
            if (Intrinsics.areEqual(str, "search_params") && (obj instanceof JSONObject)) {
                ((JSONObject) obj).putOpt("ecm_load_type", Integer.valueOf(i));
                ((JSONObject) obj).putOpt("ecm_rit_name", this.LIZ);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.mar.mar6", "alotyfoseap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService
    public final void LJIIIZ(String str, String str2, Map<String, ? extends Object> map) throws JSONException {
        SelectStatusViewModel selectStatusViewModelLIZLLL;
        boolean z;
        SelectItemStatus selectItemStatusLIZ;
        Fragment fragment;
        List<RenderLine> listLJI;
        String type;
        Context context;
        if (!LJIILLIIL()) {
            C1181120gjT.LJFF("MarketingRitManager", "onCouponSelected checkEnvValid failed");
            return;
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            WeakReference<Context> weakReference = this.LIZLLL;
            if (weakReference != null) {
                context = weakReference.get();
            } else {
                context = null;
            }
            selectStatusViewModelLIZLLL = ecommerceServiceLIZIZ.LIZLLL(context);
        } else {
            selectStatusViewModelLIZLLL = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str3 = "coupon_banner_search";
        if (z) {
            if (selectStatusViewModelLIZLLL != null) {
                SearchResultParam searchResultParam = new SearchResultParam();
                searchResultParam.getCommodityResultParam().setTabSearchType("unchecked");
                searchResultParam.getCommodityResultParam().setIsHidden("0");
                searchResultParam.getCommodityResultParam().setFilterLogInfo(map);
                if (str2 != null && str2.length() != 0) {
                    str3 = str2;
                }
                searchResultParam.setEnterMethod(str3);
                selectStatusViewModelLIZLLL.el1(false, searchResultParam);
                return;
            }
            return;
        }
        WeakReference<Fragment> weakReference2 = this.LJ;
        if (weakReference2 != null && (fragment = weakReference2.get()) != null && (listLJI = C1187770guC.LIZIZ(fragment).l.LJI()) != null) {
            Iterator<T> it = listLJI.iterator();
            selectItemStatusLIZ = null;
            boolean z2 = true;
            while (it.hasNext()) {
                List<RenderItem> renderItemList = ((RenderLine) it.next()).getRenderItemList();
                if (renderItemList != null) {
                    for (RenderItem renderItem : renderItemList) {
                        BusinessItem businessItem = renderItem.getBusinessItem();
                        if (businessItem != null) {
                            type = businessItem.getType();
                        } else {
                            type = null;
                        }
                        if (Intrinsics.areEqual(type, "filter") && Intrinsics.areEqual(renderItem.getDataId(), str)) {
                            SelectStatusHelper selectStatusHelper = C1187770guC.LIZIZ(fragment).l;
                            selectItemStatusLIZ = selectStatusHelper.LIZ(renderItem);
                            if (selectStatusHelper.LJIIIIZZ(renderItem.getDataId()) == null) {
                                z2 = true;
                                C1187770guC.LIZIZ(fragment).l.LJIL(renderItem.getDataId(), selectItemStatusLIZ, false);
                            } else {
                                z2 = false;
                            }
                        }
                    }
                }
            }
            if (!z2) {
                return;
            }
        } else {
            selectItemStatusLIZ = null;
        }
        if (selectStatusViewModelLIZLLL == null) {
            return;
        }
        SearchResultParam searchResultParam2 = new SearchResultParam();
        searchResultParam2.getCommodityResultParam().setTabSearchType("unchecked");
        searchResultParam2.getCommodityResultParam().setIsHidden("0");
        if (selectItemStatusLIZ != null) {
            searchResultParam2.getCommodityResultParam().setFilterOption(selectItemStatusLIZ.getLogText());
            searchResultParam2.getCommodityResultParam().setFilterOptionId(selectItemStatusLIZ.getDataId());
            searchResultParam2.getCommodityResultParam().setFilterLogInfo(map);
        }
        if (str2 != null && str2.length() != 0) {
            str3 = str2;
        }
        searchResultParam2.setEnterMethod(str3);
        selectStatusViewModelLIZLLL.el1(false, searchResultParam2);
    }
}
