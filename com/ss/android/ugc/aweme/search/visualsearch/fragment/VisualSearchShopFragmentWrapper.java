package com.ss.android.ugc.aweme.search.visualsearch.fragment;

import X.AbstractC1198160hAx;
import X.C03GX;
import X.C1189180gwT;
import X.C1192520h1r;
import X.C1192530h1s;
import X.C1194790h5W;
import X.C1194990h5q;
import X.C1195050h5w;
import X.C1197710hAE;
import X.C837900WnB;
import X.C877770YOu;
import X.C895310Yxa;
import X.InterfaceC1195610h6q;
import X.InterfaceC1195620h6r;
import Y.AObjectS164S0100000_26;
import Y.AObjectS69S0200000_9;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchShopFragmentWrapper;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.settings.PhotoSearchShopTabRebuildOpt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class VisualSearchShopFragmentWrapper extends AmeBaseFragment {
    public InterfaceC1195610h6q c;
    public InterfaceC1195620h6r d;
    public VisualSearchViewModel e;
    public VisualSearchResultViewModel f;
    public boolean h;
    public C1192520h1r j;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(942));
    public boolean k = true;
    public final String l = "click_more_general_coupon_card";

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS164S0100000_26 f12209m = new AObjectS164S0100000_26(this, 194);

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/visualsearch/fragment/VisualSearchShopFragmentWrapper";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSearchShopFragmentWrapper";
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(VisualSearchShopFragmentWrapper.class, "a1128.b72867", true);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            iCommodityBusinessServiceLIZ.LJJIFFI();
        }
    }

    public final void wV() {
        MutableLiveData<C1197710hAE<?>> mutableLiveDataQx;
        InterfaceC1195610h6q interfaceC1195610h6q = this.c;
        if (interfaceC1195610h6q != null && (mutableLiveDataQx = interfaceC1195610h6q.qx()) != null) {
            mutableLiveDataQx.setValue(new C1197710hAE<>(null, null, Status.Failed, null));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e = C1194790h5W.LIZ(getActivity());
        this.f = C837900WnB.LIZ(getActivity());
        this.j = C1192530h1s.LIZ(getActivity());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        int iIntValue;
        LiveData<Integer> liveDataCl1;
        Integer value;
        super.onViewStateRestored(bundle);
        Lazy lazy = PhotoSearchShopTabRebuildOpt.LIZ;
        if (((Boolean) PhotoSearchShopTabRebuildOpt.LIZ.getValue()).booleanValue()) {
            VisualSearchResultViewModel visualSearchResultViewModel = this.f;
            if (visualSearchResultViewModel != null && (liveDataCl1 = visualSearchResultViewModel.cl1()) != null && (value = liveDataCl1.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            vV(Integer.valueOf(iIntValue));
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        LiveData<Integer> liveDataCl1;
        LiveData<Integer> liveDataCl12;
        LiveData<Integer> liveDataCl13;
        super.setUserVisibleHint(z);
        if (z) {
            this.h = true;
            VisualSearchResultViewModel visualSearchResultViewModel = this.f;
            if (visualSearchResultViewModel != null && (liveDataCl13 = visualSearchResultViewModel.cl1()) != null) {
                liveDataCl13.observe(this, this.f12209m);
            }
            VisualSearchResultViewModel visualSearchResultViewModel2 = this.f;
            if (visualSearchResultViewModel2 == null || (liveDataCl12 = visualSearchResultViewModel2.cl1()) == null || liveDataCl12.getValue() == null) {
                wV();
            }
        } else {
            VisualSearchResultViewModel visualSearchResultViewModel3 = this.f;
            if (visualSearchResultViewModel3 != null && (liveDataCl1 = visualSearchResultViewModel3.cl1()) != null) {
                liveDataCl1.removeObserver(this.f12209m);
            }
        }
        BtmViewPagerUtils.INSTANCE.setUserVisibleHint(this, z);
        ((PhotoSearchBaseFragment) this.g.getValue()).vV(z);
    }

    public final String uV(int i) {
        MutableLiveData<List<C1194990h5q>> mutableLiveDataJl1;
        List<C1194990h5q> value;
        C1194990h5q c1194990h5q;
        MutableLiveData<String> mutableLiveData;
        String value2;
        MutableLiveData<String> mutableLiveData2;
        VisualSearchResultViewModel visualSearchResultViewModel = this.f;
        if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.d) != null && (value2 = mutableLiveData.getValue()) != null && value2.length() > 0) {
            VisualSearchResultViewModel visualSearchResultViewModel2 = this.f;
            if (visualSearchResultViewModel2 != null && (mutableLiveData2 = visualSearchResultViewModel2.d) != null) {
                return mutableLiveData2.getValue();
            }
            return null;
        }
        VisualSearchResultViewModel visualSearchResultViewModel3 = this.f;
        if (visualSearchResultViewModel3 != null && (mutableLiveDataJl1 = visualSearchResultViewModel3.jl1("vision_general")) != null && (value = mutableLiveDataJl1.getValue()) != null && (c1194990h5q = value.get(i)) != null) {
            return c1194990h5q.LIZIZ();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf A[PHI: r0
      0x00bf: PHI (r0v64 java.lang.String) = (r0v63 java.lang.String), (r0v65 java.lang.String) binds: [B:43:0x00bd, B:41:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vV(java.lang.Integer r12) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchShopFragmentWrapper.vV(java.lang.Integer):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String enterFromSecond;
        String groupId;
        String groupId2;
        String str;
        String str2;
        String federationInfo;
        MutableLiveData<C1195050h5w> mutableLiveDataHM0;
        LiveData<Integer> liveDataCl1;
        Integer value;
        MutableLiveData<String> mutableLiveData;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value2;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        VisualSearchParams value3;
        NextLiveData<VisualSearchParams> nextLiveDataAl13;
        VisualSearchParams value4;
        HashMap<String, String> logMap;
        NextLiveData<VisualSearchParams> nextLiveDataAl14;
        VisualSearchParams value5;
        HashMap<String, String> logMap2;
        NextLiveData<VisualSearchParams> nextLiveDataAl15;
        VisualSearchParams value6;
        NextLiveData<VisualSearchParams> nextLiveDataAl16;
        VisualSearchParams value7;
        NextLiveData<VisualSearchParams> nextLiveDataAl17;
        VisualSearchParams value8;
        C1189180gwT c1189180gwTLJJJIL;
        AbstractC1198160hAx abstractC1198160hAxLJIIL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        Integer itemPlayTime = null;
        if (activity != null) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                c1189180gwTLJJJIL = ecommerceServiceLIZIZ.LJJJIL(activity);
            } else {
                c1189180gwTLJJJIL = null;
            }
            this.d = c1189180gwTLJJJIL;
            EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ2 != null) {
                abstractC1198160hAxLJIIL = ecommerceServiceLIZIZ2.LJIIL(activity, "scan_goods_tab");
            } else {
                abstractC1198160hAxLJIIL = null;
            }
            this.c = abstractC1198160hAxLJIIL;
            if (abstractC1198160hAxLJIIL != null) {
                abstractC1198160hAxLJIIL.Ca0(hashCode());
            }
        }
        PhotoEnterModel photoEnterModel = new PhotoEnterModel();
        photoEnterModel.setEnterFrom("search_ecommerce_scan");
        VisualSearchViewModel visualSearchViewModel = this.e;
        if (visualSearchViewModel != null && (nextLiveDataAl17 = visualSearchViewModel.al1()) != null && (value8 = nextLiveDataAl17.getValue()) != null) {
            enterFromSecond = value8.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        photoEnterModel.setEnterFromSecond(enterFromSecond);
        VisualSearchViewModel visualSearchViewModel2 = this.e;
        if (visualSearchViewModel2 != null && (nextLiveDataAl16 = visualSearchViewModel2.al1()) != null && (value7 = nextLiveDataAl16.getValue()) != null) {
            groupId = value7.getGroupId();
        } else {
            groupId = null;
        }
        photoEnterModel.setGroupId(groupId);
        VisualSearchViewModel visualSearchViewModel3 = this.e;
        if (visualSearchViewModel3 != null && (nextLiveDataAl15 = visualSearchViewModel3.al1()) != null && (value6 = nextLiveDataAl15.getValue()) != null) {
            groupId2 = value6.getGroupId();
        } else {
            groupId2 = null;
        }
        photoEnterModel.setAwemeId(groupId2);
        VisualSearchViewModel visualSearchViewModel4 = this.e;
        if (visualSearchViewModel4 != null && (nextLiveDataAl14 = visualSearchViewModel4.al1()) != null && (value5 = nextLiveDataAl14.getValue()) != null && (logMap2 = value5.getLogMap()) != null) {
            str = logMap2.get("room_id");
        } else {
            str = null;
        }
        photoEnterModel.setRoomId(str);
        VisualSearchViewModel visualSearchViewModel5 = this.e;
        if (visualSearchViewModel5 != null && (nextLiveDataAl13 = visualSearchViewModel5.al1()) != null && (value4 = nextLiveDataAl13.getValue()) != null && (logMap = value4.getLogMap()) != null) {
            str2 = logMap.get("anchor_id");
        } else {
            str2 = null;
        }
        photoEnterModel.setAnchorId(str2);
        VisualSearchViewModel visualSearchViewModel6 = this.e;
        if (visualSearchViewModel6 != null && (nextLiveDataAl12 = visualSearchViewModel6.al1()) != null && (value3 = nextLiveDataAl12.getValue()) != null) {
            federationInfo = value3.getFederationInfo();
        } else {
            federationInfo = null;
        }
        photoEnterModel.setFederationInfo(federationInfo);
        photoEnterModel.setSearchEntrance("scan_goods_tab");
        VisualSearchViewModel visualSearchViewModel7 = this.e;
        if (visualSearchViewModel7 != null && (nextLiveDataAl1 = visualSearchViewModel7.al1()) != null && (value2 = nextLiveDataAl1.getValue()) != null) {
            itemPlayTime = value2.getItemPlayTime();
        }
        photoEnterModel.setItemPlayTime(itemPlayTime);
        InterfaceC1195620h6r interfaceC1195620h6r = this.d;
        if (interfaceC1195620h6r != null) {
            interfaceC1195620h6r.N4(photoEnterModel);
        }
        InterfaceC1195610h6q interfaceC1195610h6q = this.c;
        if (interfaceC1195610h6q != null) {
            interfaceC1195610h6q.N4(photoEnterModel);
        }
        VisualSearchResultViewModel visualSearchResultViewModel = this.f;
        if (visualSearchResultViewModel != null && (liveDataCl1 = visualSearchResultViewModel.cl1()) != null && (value = liveDataCl1.getValue()) != null) {
            final int iIntValue = value.intValue();
            VisualSearchResultViewModel visualSearchResultViewModel2 = this.f;
            if (visualSearchResultViewModel2 != null && (mutableLiveData = visualSearchResultViewModel2.f12215m) != null) {
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                mutableLiveData.observe(viewLifecycleOwner, new AObjectS69S0200000_9(mutableLiveData, new Observer() { // from class: X.0h2f
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) throws JSONException {
                        VisualSearchResultViewModel visualSearchResultViewModel3;
                        List<RectF> listGl1;
                        String enterFromSecond2;
                        String str3;
                        String str4;
                        String str5;
                        JSONObject jSONObject;
                        NextLiveData<VisualSearchParams> nextLiveDataAl18;
                        VisualSearchParams value9;
                        String federationInfo2;
                        NextLiveData<VisualSearchParams> nextLiveDataAl19;
                        VisualSearchParams value10;
                        if (obj != null && (visualSearchResultViewModel3 = this.a.f) != null && (listGl1 = visualSearchResultViewModel3.gl1("vision_general")) != null) {
                            int i = iIntValue;
                            VisualSearchShopFragmentWrapper visualSearchShopFragmentWrapper = this.a;
                            if (i < listGl1.size()) {
                                visualSearchShopFragmentWrapper.uV(i);
                                C1195720h71.LIZJ(listGl1.get(i));
                                HashMap map = new HashMap();
                                String strUV = visualSearchShopFragmentWrapper.uV(i);
                                String str6 = "";
                                if (strUV == null) {
                                    strUV = "";
                                }
                                map.put("image_uri", strUV);
                                map.put("detection", C1195720h71.LIZJ(listGl1.get(i)));
                                map.put("search_source", "from_preload");
                                map.put("enter_from", "search_ecommerce_scan");
                                map.put("is_from_preload", 1);
                                VisualSearchViewModel visualSearchViewModel8 = visualSearchShopFragmentWrapper.e;
                                if (visualSearchViewModel8 == null || (nextLiveDataAl19 = visualSearchViewModel8.al1()) == null || (value10 = nextLiveDataAl19.getValue()) == null || (enterFromSecond2 = value10.getEnterFromSecond()) == null) {
                                    enterFromSecond2 = "";
                                }
                                map.put("enter_from_second", enterFromSecond2);
                                VisualSearchResultViewModel visualSearchResultViewModel4 = visualSearchShopFragmentWrapper.f;
                                if (visualSearchResultViewModel4 == null || (str3 = visualSearchResultViewModel4.f) == null) {
                                    str3 = "";
                                }
                                map.put("previous_searchid", str3);
                                VisualSearchResultViewModel visualSearchResultViewModel5 = visualSearchShopFragmentWrapper.f;
                                if (visualSearchResultViewModel5 == null || (str4 = visualSearchResultViewModel5.g) == null) {
                                    str4 = "";
                                }
                                map.put("search_id", str4);
                                C1192520h1r c1192520h1r = visualSearchShopFragmentWrapper.j;
                                if (c1192520h1r == null || (str5 = c1192520h1r.c) == null) {
                                    str5 = "";
                                }
                                map.put("client_engine_exta", str5);
                                try {
                                    VisualSearchViewModel visualSearchViewModel9 = visualSearchShopFragmentWrapper.e;
                                    if (visualSearchViewModel9 != null && (nextLiveDataAl18 = visualSearchViewModel9.al1()) != null && (value9 = nextLiveDataAl18.getValue()) != null && (federationInfo2 = value9.getFederationInfo()) != null) {
                                        str6 = federationInfo2;
                                    }
                                    jSONObject = new JSONObject(str6);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.fra.VisualSearchShopFragmentWrapper$registPreloadJob$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                                    jSONObject = new JSONObject();
                                }
                                jSONObject.putOpt("search_entrance", "scan_goods_tab");
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.putOpt("federation_info", jSONObject);
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                map.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                        }
                    }
                }, 0));
            }
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ3 = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ3 != null) {
            ecommerceServiceLIZIZ3.LJJIL(this);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.b_g_res_0x7f0a12ae, (Fragment) this.g.getValue(), "PhotoSearchFragment");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        InterfaceC1195610h6q interfaceC1195610h6q2 = this.c;
        if (interfaceC1195610h6q2 != null && (mutableLiveDataHM0 = interfaceC1195610h6q2.HM0()) != null) {
            mutableLiveDataHM0.observe(getViewLifecycleOwner(), new C03GX(new ALambdaS910S0100000_26(this, 642)));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3014, viewGroup, false);
    }
}
