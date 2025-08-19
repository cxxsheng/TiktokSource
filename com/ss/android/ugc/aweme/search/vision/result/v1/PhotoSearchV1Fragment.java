package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.AbstractC1199580hDF;
import X.C0YNI;
import X.C1020003s3;
import X.C1181560gkB;
import X.C1181570gkC;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1189180gwT;
import X.C1197710hAE;
import X.C1198090hAq;
import X.C1198360hBH;
import X.C1198370hBI;
import X.C1198550hBa;
import X.C1198580hBd;
import X.C1198670hBm;
import X.C1198830hC2;
import X.C1199050hCO;
import X.C1199180hCb;
import X.C1199200hCd;
import X.C1199720hDT;
import X.C1199750hDW;
import X.C1199820hDd;
import X.C526720KeR;
import X.C877210YMq;
import X.C877770YOu;
import X.C979103lS;
import X.InterfaceC1182810gmC;
import X.InterfaceC1894670zIM;
import X.RunnableC1199160hCZ;
import Y.ACallableS121S0200000_26;
import Y.ACallableS6S0200100_26;
import Y.AConsumerS113S0100000_26;
import Y.AObjectS164S0100000_26;
import Y.AObjectS82S0200000_26;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIRefactorAB;
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.PhotoSearchBottomSheetBehavior;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.model.PhotoSearchRepoV1;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchDelayExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchPreloadResultFragmentExperiment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.search.vision.widget.blur.RealtimeBlurView;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS53S0100100_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class PhotoSearchV1Fragment extends AmeBaseFragment {
    public FrameLayout e;
    public FrameLayout f;
    public FrameLayout g;
    public FrameLayout h;
    public FrameLayout j;
    public FrameLayout k;
    public RealtimeBlurView l;

    /* renamed from: m, reason: collision with root package name */
    public View f12191m;
    public PhotoSearchModelV1 n;
    public C1189180gwT o;

    /* renamed from: t, reason: collision with root package name */
    public C1199050hCO f12192t;
    public boolean v;
    public boolean w;
    public final AObjectS164S0100000_26 x;
    public Map<Integer, View> c = new LinkedHashMap();
    public final C1183050gma d = new C1183050gma(hashCode());
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(870));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(869));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(871));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1012));
    public final RunnableC1199160hCZ u = new Runnable() { // from class: X.0hCZ
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.AV();
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/v1/PhotoSearchV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhotoSearchV1Fragment";
    }

    public final C1199200hCd vV() {
        return (C1199200hCd) this.q.getValue();
    }

    public final C1199720hDT wV() {
        return (C1199720hDT) this.p.getValue();
    }

    public final PhotoSearchBottomSheetBehavior<FrameLayout> xV() {
        return (PhotoSearchBottomSheetBehavior) this.s.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData;
        MutableLiveData<ImageInfo> mutableLiveData2;
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PhotoSearchModelV1 photoSearchModelV1 = this.n;
            if (photoSearchModelV1 != null && (mutableLiveData2 = photoSearchModelV1.f12183m) != null) {
                mutableLiveData2.removeObservers(activity);
            }
            PhotoSearchModelV1 photoSearchModelV12 = this.n;
            if (photoSearchModelV12 != null && (mutableLiveData = photoSearchModelV12.l) != null) {
                mutableLiveData.removeObservers(activity);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.u);
        }
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    public final void BV() {
        if (((Number) PhotoSearchPreloadResultFragmentExperiment.LIZ.getValue()).intValue() == 1) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.b_g_res_0x7f0a12ae, (Fragment) this.r.getValue(), "PhotoSearchV1Fragment");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            xV().setState(5);
            this.w = true;
        }
    }

    public final boolean uV() {
        String enterFromSecond;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        Lazy lazy = PhotoSearchDelayExperiment.LIZ;
        C1189180gwT c1189180gwT = this.o;
        if (c1189180gwT == null || (photoEnterModel2 = c1189180gwT.a) == null || (enterFromSecond = photoEnterModel2.getSearchEntrance()) == null) {
            C1189180gwT c1189180gwT2 = this.o;
            if (c1189180gwT2 != null && (photoEnterModel = c1189180gwT2.a) != null) {
                enterFromSecond = photoEnterModel.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
        }
        return PhotoSearchDelayExperiment.LIZ(enterFromSecond);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0hCZ] */
    public PhotoSearchV1Fragment() {
        if (SearchBcmChainSettings.LIZ()) {
            BtmSDKWrapper.INSTANCE.registerPageClass(PhotoSearchV1Fragment.class, "a1128.b00907", true);
        } else {
            BtmSDKWrapper.INSTANCE.registerPageClass(PhotoSearchV1Fragment.class, "a1128.b72867", true);
        }
        this.x = new AObjectS164S0100000_26(this, 185);
    }

    public final void AV() {
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData;
        if (!wV().isVisible()) {
            return;
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        C1199820hDd.LJIIJ = System.currentTimeMillis();
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(wV());
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        if (Utils.LJIILLIIL(this.o)) {
            vV().uV(null);
            PhotoSearchModelV1 photoSearchModelV1 = this.n;
            if (photoSearchModelV1 != null && (mutableLiveData = photoSearchModelV1.l) != null) {
                mutableLiveData.removeObserver(this.x);
                return;
            }
            return;
        }
        vV().uV(new ALambdaS857S0100000_26(this, 1011));
    }

    public final void HV() {
        PhotoSearchModelV1 photoSearchModelV1;
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData;
        if (!this.w) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.b_g_res_0x7f0a12ae, (Fragment) this.r.getValue(), "PhotoSearchV1Fragment");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (!Utils.LJIILLIIL(this.o) && (photoSearchModelV1 = this.n) != null && (mutableLiveData = photoSearchModelV1.l) != null) {
            mutableLiveData.removeObserver(this.x);
        }
        xV().setState(4);
        xV().z = true;
        this.v = true;
    }

    public final SearchPhotoRequest zV() {
        PhotoEnterModel photoEnterModel;
        String searchImageUrl;
        SearchPhotoRequest searchPhotoRequest;
        String localFilePath;
        String searchImageUrl2;
        String localFilePath2 = null;
        if (!C1198090hAq.LIZ) {
            return null;
        }
        C1189180gwT c1189180gwT = this.o;
        if (c1189180gwT != null) {
            photoEnterModel = c1189180gwT.a;
        } else {
            photoEnterModel = null;
        }
        if (photoEnterModel != null) {
            searchImageUrl = photoEnterModel.getSearchImageUrl();
        } else {
            searchImageUrl = null;
        }
        if (!C1020003s3.LIZIZ(searchImageUrl)) {
            Map<String, SearchPhotoRequest> map = C1198370hBI.LIZIZ;
            if (photoEnterModel != null) {
                searchImageUrl2 = photoEnterModel.getSearchImageUrl();
            } else {
                searchImageUrl2 = null;
            }
            searchPhotoRequest = (SearchPhotoRequest) ((ConcurrentHashMap) map).get(searchImageUrl2);
            if (searchPhotoRequest == null) {
            }
            return searchPhotoRequest;
        }
        searchPhotoRequest = null;
        if (photoEnterModel != null) {
            localFilePath = photoEnterModel.getLocalFilePath();
        } else {
            localFilePath = null;
        }
        if (!C1020003s3.LIZIZ(localFilePath)) {
            Map<String, SearchPhotoRequest> map2 = C1198370hBI.LIZIZ;
            if (photoEnterModel != null) {
                localFilePath2 = photoEnterModel.getLocalFilePath();
            }
            return (SearchPhotoRequest) ((ConcurrentHashMap) map2).get(localFilePath2);
        }
        return searchPhotoRequest;
    }

    public final void FV() {
        int iHashCode;
        PhotoEnterModel photoEnterModel;
        String searchEntrance;
        String searchChannel;
        boolean z;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        PhotoEnterModel photoEnterModel5;
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            ViewExtensionsKt.LJIIIIZZ(frameLayout);
        }
        C1189180gwT c1189180gwT = this.o;
        if (c1189180gwT != null && (photoEnterModel5 = c1189180gwT.a) != null) {
            iHashCode = photoEnterModel5.hashCode();
        } else {
            iHashCode = -1;
        }
        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
        if (eCSearchPageActionEventLIZ != null) {
            eCSearchPageActionEventLIZ.LJJIIJZLJL = 2;
        }
        C1199720hDT c1199720hDTWV = wV();
        C1189180gwT c1189180gwT2 = this.o;
        String searchEntrance2 = null;
        if (c1189180gwT2 != null) {
            photoEnterModel = c1189180gwT2.a;
        } else {
            photoEnterModel = null;
        }
        boolean zLJIIIZ = Utils.LJIIIZ(photoEnterModel);
        C1189180gwT c1189180gwT3 = this.o;
        if (c1189180gwT3 != null && (photoEnterModel4 = c1189180gwT3.a) != null) {
            searchEntrance = photoEnterModel4.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(searchEntrance, "product_card_compare_price");
        C1189180gwT c1189180gwT4 = this.o;
        if (c1189180gwT4 != null && (photoEnterModel3 = c1189180gwT4.a) != null) {
            searchChannel = photoEnterModel3.getSearchChannel();
        } else {
            searchChannel = null;
        }
        C1189180gwT c1189180gwT5 = this.o;
        if (c1189180gwT5 != null && (photoEnterModel2 = c1189180gwT5.a) != null) {
            searchEntrance2 = photoEnterModel2.getSearchEntrance();
        }
        if ((!C1198550hBa.LIZ(searchChannel, searchEntrance2) || (!zLJIIIZ && !zAreEqual)) && !Utils.LJIILLIIL(this.o)) {
            z = false;
        } else {
            z = true;
        }
        c1199720hDTWV.n = z;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.mtc, wV(), "PhotoSearchV1Fragment");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    public final void refresh() {
        String searchChannel;
        String searchEntrance;
        MutableLiveData<ImageInfo> mutableLiveData;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        Object searchResultShowEventListener;
        InterfaceC1182810gmC interfaceC1182810gmC;
        if (getActivity() == null) {
            return;
        }
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        SearchResultShowEvent searchResultShowEventLJIILIIL = C1182980gmT.LIZ.LJIILIIL(this.d);
        String searchImageUrl = null;
        if (searchResultShowEventLJIILIIL != null) {
            searchResultShowEventLJIILIIL.LJIILJJIL(Long.valueOf(longRef.element));
            searchResultShowEventLJIILIIL.LJJIFFI(Utils.LIZJ(this.o));
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                searchResultShowEventListener = iCommodityBusinessServiceLIZ.getSearchResultShowEventListener(UGCMonitor.TYPE_PHOTO);
            } else {
                searchResultShowEventListener = null;
            }
            if (searchResultShowEventListener instanceof InterfaceC1182810gmC) {
                interfaceC1182810gmC = (InterfaceC1182810gmC) searchResultShowEventListener;
            } else {
                interfaceC1182810gmC = null;
            }
            searchResultShowEventLJIILIIL.LJLJI = interfaceC1182810gmC;
        }
        C1198360hBH.LIZJ = this.d;
        if (!wV().uV(new ALambdaS857S0100000_26(this, 1013))) {
            return;
        }
        C1189180gwT c1189180gwT = this.o;
        if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
            searchChannel = photoEnterModel3.getSearchChannel();
        } else {
            searchChannel = null;
        }
        C1189180gwT c1189180gwT2 = this.o;
        if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
            searchEntrance = photoEnterModel2.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        if (C1198550hBa.LIZ(searchChannel, searchEntrance)) {
            wV().p.start();
        }
        if (Utils.LJIILLIIL(this.o)) {
            C1189180gwT c1189180gwT3 = this.o;
            if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                searchImageUrl = photoEnterModel.getSearchImageUrl();
            }
            if (!TextUtils.isEmpty(searchImageUrl) && !FrescoHelper.isDownloaded(Uri.parse(searchImageUrl))) {
                Intrinsics.checkNotNull(searchImageUrl);
                C1198580hBd.LIZ(new InterfaceC1894670zIM() { // from class: X.0hCV
                    @Override // X.InterfaceC1894670zIM
                    public final void onError() {
                    }

                    @Override // X.InterfaceC1894670zIM
                    public final void onFinish(String path) {
                        PhotoEnterModel photoEnterModel4;
                        Intrinsics.checkNotNullParameter(path, "path");
                        C1189180gwT c1189180gwT4 = this.LIZ.o;
                        if (c1189180gwT4 != null && (photoEnterModel4 = c1189180gwT4.a) != null) {
                            photoEnterModel4.setLocalFilePath(path);
                        }
                        C1199200hCd c1199200hCdVV = this.LIZ.vV();
                        if (c1199200hCdVV != null) {
                            c1199200hCdVV.vV(path);
                        }
                    }
                }, searchImageUrl);
            }
            CV(longRef.element);
            return;
        }
        PhotoSearchModelV1 photoSearchModelV1 = this.n;
        if (photoSearchModelV1 == null || (mutableLiveData = photoSearchModelV1.f12183m) == null) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C979103lS.LIZ(mutableLiveData, fragmentActivityRequireActivity, new AObjectS82S0200000_26(longRef, this, 20));
    }

    public final void EV(SearchPhotoRequest searchPhotoRequest) {
        PhotoSearchModelV1 photoSearchModelV1;
        MutableLiveData mutableLiveDataNl1;
        FragmentActivity activity = getActivity();
        if (activity != null && (photoSearchModelV1 = this.n) != null && (mutableLiveDataNl1 = PhotoSearchModelV1.nl1(photoSearchModelV1, searchPhotoRequest, null, 0, 6)) != null) {
            mutableLiveDataNl1.observe(activity, this.x);
        }
    }

    public final void GV(boolean z) {
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData;
        C1197710hAE<ECSearchCommodityResponse> value;
        if (z) {
            HV();
        }
        PhotoSearchModelV1 photoSearchModelV1 = this.n;
        if (photoSearchModelV1 != null && (mutableLiveData = photoSearchModelV1.l) != null && (value = mutableLiveData.getValue()) != null) {
            value.LIZ(Status.Failed);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(getContext(), "failed", 0));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (SearchBcmChainSettings.LIZ()) {
            BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, "a1128.b00907", C1199750hDW.LIZJ(this));
        } else {
            BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, "a1128.b72867", C1199750hDW.LIZJ(this));
        }
    }

    public final void IV(float f) {
        if (Utils.LIZ(this.o) && !Float.isNaN(f) && PhotoSearchUIRefactorAB.LIZ()) {
            RealtimeBlurView realtimeBlurView = this.l;
            if (realtimeBlurView == null || realtimeBlurView.getVisibility() != 0) {
                RealtimeBlurView realtimeBlurView2 = this.l;
                if (realtimeBlurView2 != null) {
                    realtimeBlurView2.setVisibility(0);
                }
                View view = this.f12191m;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
            float fRoundToInt = 0.0f;
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast((1.0f - Math.abs(f)) * 0.3f, 0.0f), 0.3f);
            float f2 = 60;
            float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * (1.0f - Math.abs(f));
            if (fRoundToInt2 >= 0.0f) {
                fRoundToInt = fRoundToInt2;
            }
            if (fRoundToInt > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            try {
                RealtimeBlurView realtimeBlurView3 = this.l;
                if (realtimeBlurView3 != null) {
                    realtimeBlurView3.setBlurRadius(fRoundToInt);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho48", "ubablu", "java/lang/Exception", ProfileManager.VERSION);
            }
            View view2 = this.f12191m;
            if (view2 != null) {
                view2.setAlpha(fCoerceAtMost);
            }
        }
    }

    public final void CV(long j) {
        long jCurrentTimeMillis;
        PhotoEnterModel photoEnterModel;
        String localFilePath;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        String searchImageUrl;
        String enterMethod;
        String enterFromSecond;
        PhotoEnterModel photoEnterModel5;
        SearchEnterParam searchEnterParamLJJJZ;
        PhotoEnterModel photoEnterModel6;
        PhotoEnterModel photoEnterModel7;
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        C1199820hDd.LIZ();
        C1199820hDd.LIZLLL = jCurrentTimeMillis2;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("image_background_load_cost", Long.valueOf(jCurrentTimeMillis2 - j));
        searchResultShowEventLJIIIZ.LJJIFFI(linkedHashMap);
        Long lValueOf = Long.valueOf(jCurrentTimeMillis2);
        if (lValueOf != null) {
            jCurrentTimeMillis = lValueOf.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        searchResultShowEventLJIIIZ.LJLZ = jCurrentTimeMillis;
        C1189180gwT c1189180gwT = this.o;
        String clientEngineExtra = null;
        if (c1189180gwT != null) {
            photoEnterModel = c1189180gwT.a;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIJJ(photoEnterModel)) {
            SearchPhotoRequest searchPhotoRequestZV = zV();
            if (searchPhotoRequestZV == null) {
                searchPhotoRequestZV = new SearchPhotoRequest();
                searchPhotoRequestZV.LIZ = null;
                C1189180gwT c1189180gwT2 = this.o;
                if (c1189180gwT2 != null && (photoEnterModel7 = c1189180gwT2.a) != null) {
                    searchImageUrl = photoEnterModel7.getSearchImageUrl();
                } else {
                    searchImageUrl = null;
                }
                searchPhotoRequestZV.LIZJ = searchImageUrl;
                searchPhotoRequestZV.LIZIZ = null;
                searchPhotoRequestZV.LIZLLL = null;
                searchPhotoRequestZV.LJ = null;
                C1189180gwT c1189180gwT3 = this.o;
                if (c1189180gwT3 != null && (photoEnterModel6 = c1189180gwT3.a) != null) {
                    enterMethod = photoEnterModel6.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                searchPhotoRequestZV.LJI = enterMethod;
                searchPhotoRequestZV.LJFF = null;
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(getContext())) != null) {
                    enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                searchPhotoRequestZV.LJIIIZ = enterFromSecond;
                C1189180gwT c1189180gwT4 = this.o;
                if (c1189180gwT4 != null && (photoEnterModel5 = c1189180gwT4.a) != null) {
                    clientEngineExtra = photoEnterModel5.getClientEngineExtra();
                }
                searchPhotoRequestZV.LJIILIIL = clientEngineExtra;
            }
            EV(searchPhotoRequestZV);
            if (Utils.LJIILLIIL(this.o)) {
                HV();
                return;
            }
            C1189180gwT c1189180gwT5 = this.o;
            if (c1189180gwT5 != null && (photoEnterModel4 = c1189180gwT5.a) != null && photoEnterModel4.getForbidBackgroundAnim()) {
                AV();
                return;
            } else {
                BV();
                return;
            }
        }
        if (C1198090hAq.LIZ) {
            SearchPhotoRequest searchPhotoRequestZV2 = zV();
            if (searchPhotoRequestZV2 != null) {
                EV(searchPhotoRequestZV2);
                if (Utils.LJIILLIIL(this.o)) {
                    HV();
                    return;
                }
                C1189180gwT c1189180gwT6 = this.o;
                if (c1189180gwT6 != null && (photoEnterModel3 = c1189180gwT6.a) != null && photoEnterModel3.getForbidBackgroundAnim()) {
                    AV();
                    return;
                } else {
                    BV();
                    return;
                }
            }
            C1198670hBm.LIZ.getClass();
            ExecutorService executorServiceLIZ = C1198670hBm.LIZ();
            if (executorServiceLIZ == null) {
                return;
            }
            executorServiceLIZ.execute(new Runnable() { // from class: X.0hCN
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v19, types: [T, byte[]] */
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    String localFilePath2;
                    PhotoEnterModel photoEnterModel8;
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
                    SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(this.a.d);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("image_bitmap_first_switch_thread_cost", Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
                    searchResultShowEventLJIIIZ2.LJJIFFI(linkedHashMap2);
                    SearchPhotoRequest searchPhotoRequestZV3 = this.a.zV();
                    if (searchPhotoRequestZV3 != null) {
                        Task.call(new ACallableS121S0200000_26(this.a, searchPhotoRequestZV3, 14), Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                    C1189180gwT c1189180gwT7 = this.a.o;
                    if (c1189180gwT7 == null || (photoEnterModel8 = c1189180gwT7.a) == null || (localFilePath2 = photoEnterModel8.getLocalFilePath()) == null) {
                        localFilePath2 = "";
                    }
                    Bitmap bitmapLJ = C1218180hhF.LJ(Uri.parse(C526720KeR.LIZ(localFilePath2)), this.a.getContext());
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (bitmapLJ != null) {
                        objectRef.element = C1218180hhF.LIZJ(95, bitmapLJ);
                    }
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    SearchResultShowEvent searchResultShowEventLJIIIZ3 = C1182980gmT.LJIIIZ(this.a.d);
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.put("image_bitmap_load_cost", Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3));
                    searchResultShowEventLJIIIZ3.LJJIFFI(linkedHashMap3);
                    Task.call(new ACallableS6S0200100_26(objectRef, this.a, jCurrentTimeMillis4, 1), Task.UI_THREAD_EXECUTOR);
                }
            });
            return;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        PhotoSearchModelV1 photoSearchModelV1 = this.n;
        if (photoSearchModelV1 == null) {
            return;
        }
        C1189180gwT c1189180gwT7 = this.o;
        if (c1189180gwT7 == null || (photoEnterModel2 = c1189180gwT7.a) == null || (localFilePath = photoEnterModel2.getLocalFilePath()) == null) {
            localFilePath = "";
        }
        Observable observableEl1 = photoSearchModelV1.el1(getContext(), Uri.parse(C526720KeR.LIZ(localFilePath)));
        if (observableEl1 == null) {
            return;
        }
        observableEl1.subscribe(new AConsumerS113S0100000_26(new ALambdaS53S0100100_26(this, jCurrentTimeMillis3, 2), 49), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 619), 49));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<C1199180hCb> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        PhotoEnterModel photoEnterModel;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoEnterModel photoEnterModel2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_x_res_0x7f0a0c61);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.taa);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mtc);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_g_res_0x7f0a12ae);
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_layout);
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_2);
        this.l = (RealtimeBlurView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tau);
        this.f12191m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tas);
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.o = C0YNI.LIZIZ(activity);
            this.n = C1181570gkC.LIZ(activity);
            this.f12192t = C1181560gkB.LIZ(activity);
            PhotoSearchModelV1 photoSearchModelV1 = this.n;
            if (photoSearchModelV1 != null) {
                C1183050gma c1183050gma = this.d;
                photoSearchModelV1.f = c1183050gma;
                ((PhotoSearchRepoV1) photoSearchModelV1.C.getValue()).LIZJ = c1183050gma;
            }
            PhotoSearchModelV1 photoSearchModelV12 = this.n;
            if (photoSearchModelV12 != null) {
                C1189180gwT c1189180gwT = this.o;
                if (c1189180gwT != null) {
                    photoEnterModel2 = c1189180gwT.a;
                } else {
                    photoEnterModel2 = null;
                }
                photoSearchModelV12.rl1(photoEnterModel2);
            }
        }
        if (Utils.LJIILLIIL(this.o)) {
            C1189180gwT c1189180gwT2 = this.o;
            if (c1189180gwT2 != null && (photoSearchUIConfig = c1189180gwT2.b) != null && !photoSearchUIConfig.getHasCropAreaFs()) {
                FrameLayout frameLayout2 = this.e;
                if (frameLayout2 != null) {
                    frameLayout2.setBackgroundResource(R.drawable.__res_0x7f081a48);
                }
            } else {
                FrameLayout frameLayout3 = this.e;
                if (frameLayout3 != null) {
                    frameLayout3.setBackgroundResource(R.drawable.__res_0x7f0856fd);
                }
            }
        } else {
            FrameLayout frameLayout4 = this.e;
            if (frameLayout4 != null) {
                frameLayout4.setBackgroundColor(0);
            }
        }
        FrameLayout frameLayout5 = this.h;
        if (frameLayout5 != null) {
            frameLayout5.setBackgroundColor(0);
        }
        C1189180gwT c1189180gwT3 = this.o;
        if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null && photoEnterModel.getStartLiveWindow() && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            iLiveVideoFloatWindowService.stopShowFloat();
        }
        if (Utils.LIZ(this.o)) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.a_x_res_0x7f0a0c61, vV(), "PhotoSearchV1Fragment");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        int screenHeight = ScreenUtils.getScreenHeight(getContext());
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(StatusBarUtil.getStatusBarHeight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int i = screenHeight - iCoerceAtMost;
        float f = screenHeight;
        float fRoundToInt = i - ((0.2f * f) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f2 = 244;
        if (fRoundToInt >= screenHeight - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            fRoundToInt = f - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        FrameLayout frameLayout6 = this.j;
        if (frameLayout6 != null && (layoutParams2 = frameLayout6.getLayoutParams()) != null) {
            layoutParams2.height = screenHeight;
        }
        FrameLayout frameLayout7 = this.k;
        if (frameLayout7 != null && (layoutParams = frameLayout7.getLayoutParams()) != null) {
            layoutParams.height = i;
        }
        xV().h = true;
        if (!Utils.LIZ(this.o)) {
            xV().h = false;
        }
        int i2 = (int) fRoundToInt;
        xV().x = i2;
        xV().y = iCoerceAtMost;
        C1199050hCO c1199050hCO = this.f12192t;
        if (c1199050hCO != null) {
            c1199050hCO.b = i2;
            c1199050hCO.c = (int) (f - fRoundToInt);
        }
        xV().i = false;
        xV().z = false;
        if (Utils.LJIILLIIL(this.o)) {
            xV().setState(3);
            IV(-0.002f);
            PhotoSearchModelV1 photoSearchModelV13 = this.n;
            if (photoSearchModelV13 != null && (mutableLiveData2 = photoSearchModelV13.n) != null) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                C979103lS.LIZ(mutableLiveData2, fragmentActivityRequireActivity, new AObjectS164S0100000_26(this, 188));
            }
        } else {
            xV().setState(5);
        }
        xV().LJFF(new AbstractC1199580hDF() { // from class: X.0hCQ
            @Override // X.AbstractC1199580hDF
            public final void LIZ(View bottomSheet, float f3) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                this.LIZ.IV(f3);
                this.LIZ.vV().k.LIZ(f3);
            }

            @Override // X.AbstractC1199580hDF
            public final void LIZIZ(View bottomSheet, int i3) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                PhotoSearchV1Fragment photoSearchV1Fragment = this.LIZ;
                C1199050hCO c1199050hCO2 = photoSearchV1Fragment.f12192t;
                if (c1199050hCO2 != null) {
                    c1199050hCO2.a = i3;
                }
                if (i3 == 4) {
                    ((Fragment) photoSearchV1Fragment.r.getValue()).setUserVisibleHint(true);
                }
            }
        });
        FV();
        refresh();
        C1199050hCO c1199050hCO2 = this.f12192t;
        if (c1199050hCO2 != null && (mutableLiveData = c1199050hCO2.e) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS164S0100000_26(this, 186));
        }
        Utils.LJIIZILJ(this);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ffc, viewGroup, false);
    }
}
