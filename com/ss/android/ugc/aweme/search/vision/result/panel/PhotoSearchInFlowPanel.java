package com.ss.android.ugc.aweme.search.vision.result.panel;

import X.C03N2;
import X.C1178380gf3;
import X.C1189180gwT;
import X.C1197550h9y;
import X.C1197710hAE;
import X.C1198090hAq;
import X.C1198360hBH;
import X.C1199820hDd;
import X.C877210YMq;
import X.C877770YOu;
import X.C895310Yxa;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel;
import com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanelListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.model.repo.PhotoSearchRepo;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchInFlowPanel extends AmeBaseFragment implements LazyFragmentPagerAdapter.Laziable, IPhotoSearchPanel {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12174m = 0;
    public PhotoSearchResultFragment c;
    public IPhotoSearchPanelListener d;
    public PhotoEnterModel e;
    public C1189180gwT f;
    public PhotoSearchModel g;
    public boolean h;
    public PhotoSearchUIConfig j;
    public Integer k;
    public boolean l = true;

    @Override // com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel
    public final Fragment getSearchPanelFragment() {
        return this;
    }

    @Override // com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel
    public final void scrollPanelToTop() {
        PhotoSearchResultFragment photoSearchResultFragment = this.c;
        if (photoSearchResultFragment != null) {
            photoSearchResultFragment.xV();
        }
    }

    @Override // com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel
    public final ViewGroup bd() {
        PhotoSearchResultFragment photoSearchResultFragment = this.c;
        if (photoSearchResultFragment != null) {
            return photoSearchResultFragment.j;
        }
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel
    public final String getSearchId() {
        SearchPhotoRequest searchPhotoRequest;
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null && (searchPhotoRequest = photoSearchModel.h) != null) {
            return searchPhotoRequest.LJFF;
        }
        return null;
    }

    public PhotoSearchInFlowPanel() {
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(859));
    }

    @Override // com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel
    public final void ZI() {
        SearchPhotoRequest searchPhotoRequest;
        this.h = true;
        PhotoSearchResultFragment photoSearchResultFragment = this.c;
        if (photoSearchResultFragment != null) {
            photoSearchResultFragment.T1 = true;
            PhotoSearchModel photoSearchModel = photoSearchResultFragment.g;
            if (photoSearchModel != null && (searchPhotoRequest = photoSearchModel.h) != null && searchPhotoRequest.LJFF != null) {
                photoSearchResultFragment.gW(photoSearchResultFragment.L1, photoSearchResultFragment.P1);
            }
        }
    }

    @Override // com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel
    public final void preLoadData() {
        PhotoEnterModel photoEnterModel;
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) && C1198090hAq.LIZ && (photoEnterModel = this.e) != null) {
            PhotoSearchRepo photoSearchRepo = new PhotoSearchRepo();
            photoSearchRepo.LIZIZ = photoEnterModel;
            photoSearchRepo.LIZJ = C1178380gf3.LIZ;
            if (!TextUtils.isEmpty(photoEnterModel.getSearchImageUrl())) {
                C1198360hBH.LIZ(photoEnterModel, photoSearchRepo, null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        PhotoSearchResultFragment photoSearchResultFragment = this.c;
        if (photoSearchResultFragment != null) {
            photoSearchResultFragment.setUserVisibleHint(z);
        }
        BtmViewPagerUtils.INSTANCE.setUserVisibleHint(this, z);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String sourceBtmToken;
        MutableLiveData mutableLiveData;
        MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData2;
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT;
        C1189180gwT c1189180gwT2;
        String enterFrom;
        String enterMethod;
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        PhotoEnterModel photoEnterModel2 = this.e;
        AObjectS164S0100000_26 aObjectS164S0100000_26 = null;
        if (photoEnterModel2 != null) {
            sourceBtmToken = photoEnterModel2.getSourceBtmToken();
        } else {
            sourceBtmToken = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1128.b00907", sourceBtmToken);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PhotoSearchResultFragment photoSearchResultFragment = new PhotoSearchResultFragment();
            this.c = photoSearchResultFragment;
            photoSearchResultFragment.f12169X = true;
            photoSearchResultFragment.b2 = this.k;
            if (!this.h) {
                photoSearchResultFragment.T1 = false;
            }
            photoSearchResultFragment.f12170Y = this.d;
            this.f = (C1189180gwT) ViewModelProviders.of(requireParentFragment()).get(C1189180gwT.class);
            PhotoSearchModel photoSearchModel = (PhotoSearchModel) ViewModelProviders.of(requireParentFragment()).get(PhotoSearchModel.class);
            this.g = photoSearchModel;
            if (photoSearchModel != null) {
                photoSearchModel.Ca0(hashCode());
            }
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                PhotoEnterModel photoEnterModel3 = this.e;
                if (photoEnterModel3 != null) {
                    enterFrom = photoEnterModel3.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                PhotoEnterModel photoEnterModel4 = this.e;
                if (photoEnterModel4 != null) {
                    enterMethod = photoEnterModel4.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                iSearchBusinessServiceLIZIZ.LJJIIJZLJL(activity, new SearchEnterParam(null, enterFrom, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, true, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, enterMethod, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null));
            }
        }
        PhotoEnterModel photoEnterModel5 = this.e;
        if (photoEnterModel5 != null && (c1189180gwT2 = this.f) != null) {
            c1189180gwT2.N4(photoEnterModel5);
        }
        PhotoSearchUIConfig photoSearchUIConfig = this.j;
        if (photoSearchUIConfig != null && (c1189180gwT = this.f) != null) {
            c1189180gwT.b = photoSearchUIConfig;
        }
        PhotoSearchModel photoSearchModel2 = this.g;
        if (photoSearchModel2 != null) {
            C1189180gwT c1189180gwT3 = this.f;
            if (c1189180gwT3 != null) {
                photoEnterModel = c1189180gwT3.a;
            } else {
                photoEnterModel = null;
            }
            photoSearchModel2.sl1(photoEnterModel);
        }
        PhotoSearchModel photoSearchModel3 = this.g;
        if (photoSearchModel3 != null && (mutableLiveData2 = photoSearchModel3.k) != null) {
            PhotoSearchResultFragment photoSearchResultFragment2 = this.c;
            if (photoSearchResultFragment2 != null) {
                aObjectS164S0100000_26 = photoSearchResultFragment2.v2;
            }
            Intrinsics.checkNotNull(aObjectS164S0100000_26);
            mutableLiveData2.observe(this, aObjectS164S0100000_26);
        }
        PhotoSearchModel photoSearchModel4 = this.g;
        if (photoSearchModel4 != null && (mutableLiveData = photoSearchModel4.E) != null) {
            mutableLiveData.observe(this, new C03N2(new ALambdaS910S0100000_26(this, 590)));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<C1197710hAE<?>> mutableLiveDataQx;
        PhotoEnterModel photoEnterModel;
        String searchImageUrl;
        String enterMethod;
        String searchChannel;
        MutableLiveData<C1197710hAE<?>> mutableLiveDataQx2;
        Context context;
        int iLJIILLIIL;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Utils.LJIJ(this);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        PhotoSearchResultFragment photoSearchResultFragment = this.c;
        Intrinsics.checkNotNull(photoSearchResultFragment);
        fragmentTransactionBeginTransaction.replace(R.id.b_g_res_0x7f0a12ae, photoSearchResultFragment, "PhotoSearchFragment");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        C1189180gwT c1189180gwT = this.f;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null && photoEnterModel.getSearchImageUrl() != null) {
            C1199820hDd.LIZLLL = System.currentTimeMillis();
            SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
            C1189180gwT c1189180gwT2 = this.f;
            if (c1189180gwT2 != null && (photoEnterModel4 = c1189180gwT2.a) != null) {
                searchImageUrl = photoEnterModel4.getSearchImageUrl();
            } else {
                searchImageUrl = null;
            }
            searchPhotoRequest.LIZJ = searchImageUrl;
            C1189180gwT c1189180gwT3 = this.f;
            if (c1189180gwT3 != null && (photoEnterModel3 = c1189180gwT3.a) != null) {
                enterMethod = photoEnterModel3.getEnterMethod();
            } else {
                enterMethod = null;
            }
            searchPhotoRequest.LJI = enterMethod;
            C1189180gwT c1189180gwT4 = this.f;
            if (c1189180gwT4 != null && (photoEnterModel2 = c1189180gwT4.a) != null) {
                searchChannel = photoEnterModel2.getSearchChannel();
            } else {
                searchChannel = null;
            }
            searchPhotoRequest.setSearchChannel(searchChannel);
            PhotoSearchResultFragment photoSearchResultFragment2 = this.c;
            if (photoSearchResultFragment2 != null) {
                photoSearchResultFragment2.c = searchPhotoRequest;
                photoSearchResultFragment2.uV(20);
            }
            if (NetworkUtils.isNetworkAvailable(getContext())) {
                PhotoSearchModel photoSearchModel = this.g;
                if (photoSearchModel != null) {
                    photoSearchModel.nV0(searchPhotoRequest, null);
                }
                PhotoSearchResultFragment photoSearchResultFragment3 = this.c;
                if (photoSearchResultFragment3 != null && (context = photoSearchResultFragment3.getContext()) != null) {
                    ICommodityBusinessService.LIZ.getClass();
                    ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                    if (iCommodityBusinessServiceLIZ != null) {
                        EcommerceService.LIZ.getClass();
                        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                        if (ecommerceServiceLIZIZ != null) {
                            iLJIILLIIL = ecommerceServiceLIZIZ.LJIILLIIL(this.f);
                        } else {
                            iLJIILLIIL = 166;
                        }
                        iCommodityBusinessServiceLIZ.LJJJJI(iLJIILLIIL, context, this.l);
                    }
                }
                this.l = false;
                return;
            }
            PhotoSearchModel photoSearchModel2 = this.g;
            if (photoSearchModel2 == null || (mutableLiveDataQx2 = photoSearchModel2.qx()) == null) {
                return;
            }
            mutableLiveDataQx2.setValue(new C1197710hAE<>(null, null, Status.Failed, null));
            return;
        }
        PhotoSearchModel photoSearchModel3 = this.g;
        if (photoSearchModel3 == null || (mutableLiveDataQx = photoSearchModel3.qx()) == null) {
            return;
        }
        mutableLiveDataQx.setValue(new C1197710hAE<>(null, null, Status.Failed, null));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d27c2, viewGroup, false);
    }
}
