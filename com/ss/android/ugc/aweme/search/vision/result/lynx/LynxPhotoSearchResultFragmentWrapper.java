package com.ss.android.ugc.aweme.search.vision.result.lynx;

import X.AbstractC1198160hAx;
import X.C1189180gwT;
import X.C1195630h6s;
import X.C1197710hAE;
import X.C515230K2k;
import X.C877210YMq;
import X.C877770YOu;
import X.C895310Yxa;
import X.InterfaceC1195610h6q;
import X.InterfaceC1195620h6r;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LynxPhotoSearchResultFragmentWrapper extends AmeBaseFragment {
    public InterfaceC1195610h6q c;
    public InterfaceC1195620h6r d;
    public C1195630h6s e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 991));
    public boolean g = true;
    public PhotoEnterModel h;
    public List<String> j;
    public List<? extends HashMap<String, String>> k;
    public String l;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/lynx/LynxPhotoSearchResultFragmentWrapper";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LynxPhotoSearchResultFragmentWrapper";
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

    public final void uV() {
        MutableLiveData<C1197710hAE<?>> mutableLiveDataQx;
        InterfaceC1195610h6q interfaceC1195610h6q = this.c;
        if (interfaceC1195610h6q != null && (mutableLiveDataQx = interfaceC1195610h6q.qx()) != null) {
            mutableLiveDataQx.setValue(new C1197710hAE<>(null, null, Status.Failed, null));
        }
    }

    public LynxPhotoSearchResultFragmentWrapper() {
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(858));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        MutableLiveData mutableLiveData;
        String enterFrom;
        C1189180gwT c1189180gwTLJJJIL;
        AbstractC1198160hAx abstractC1198160hAxLJIIL;
        String enterFromSecond;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (C1195630h6s) ViewModelProviders.of(this).get(C1195630h6s.class);
        FragmentActivity activity = getActivity();
        String enterMethod = null;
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
                PhotoEnterModel photoEnterModel = this.h;
                if (photoEnterModel == null || (enterFromSecond = photoEnterModel.getSearchEntrance()) == null) {
                    PhotoEnterModel photoEnterModel2 = this.h;
                    if (photoEnterModel2 != null) {
                        enterFromSecond = photoEnterModel2.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                }
                abstractC1198160hAxLJIIL = ecommerceServiceLIZIZ2.LJIIL(activity, enterFromSecond);
            } else {
                abstractC1198160hAxLJIIL = null;
            }
            this.c = abstractC1198160hAxLJIIL;
            if (abstractC1198160hAxLJIIL != null) {
                abstractC1198160hAxLJIIL.Ca0(hashCode());
            }
        }
        PhotoEnterModel photoEnterModel3 = this.h;
        if (photoEnterModel3 != null) {
            InterfaceC1195620h6r interfaceC1195620h6r = this.d;
            if (interfaceC1195620h6r != null) {
                interfaceC1195620h6r.N4(photoEnterModel3);
            }
            InterfaceC1195610h6q interfaceC1195610h6q = this.c;
            if (interfaceC1195610h6q != null) {
                interfaceC1195610h6q.N4(photoEnterModel3);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ != null) {
                    PhotoEnterModel photoEnterModel4 = this.h;
                    if (photoEnterModel4 != null) {
                        enterFrom = photoEnterModel4.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    PhotoEnterModel photoEnterModel5 = this.h;
                    if (photoEnterModel5 != null) {
                        enterMethod = photoEnterModel5.getEnterMethod();
                    }
                    iSearchBusinessServiceLIZIZ.LJJIIJZLJL(activity2, new SearchEnterParam(null, enterFrom, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, true, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, enterMethod, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null));
                }
            }
        }
        Utils.LJIJ(this);
        Fragment fragment = (Fragment) this.f.getValue();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("is_from_lynx", 1);
        fragment.setArguments(bundle2);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.tar, (Fragment) this.f.getValue(), "PhotoSearchFragment");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        C1195630h6s c1195630h6s = this.e;
        if (c1195630h6s != null && (mutableLiveData = c1195630h6s.b) != null) {
            mutableLiveData.observe(this, new C515230K2k(new ALambdaS910S0100000_26(this, 589)));
        }
        C1195630h6s c1195630h6s2 = this.e;
        if (c1195630h6s2 != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                i = arguments.getInt("detection_idx");
            } else {
                i = 0;
            }
            c1195630h6s2.a.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d27c1, viewGroup, false);
    }
}
