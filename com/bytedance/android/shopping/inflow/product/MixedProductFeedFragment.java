package com.bytedance.android.shopping.inflow.product;

import X.AbstractC334300Cwr;
import X.C0DNO;
import X.C0DOI;
import X.C0DQM;
import X.C333640Cvn;
import X.C342200DMx;
import X.C342290DNg;
import X.C357840Dtj;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS44S0100000_7;
import Y.AObjectS147S0100000_7;
import Y.ASListenerS3S0100000_7;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.data.repo.MixedProductFeedRepository;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.view.MallInflowSearchView;
import com.bytedance.android.shopping.inflow.product.ui.MixedProductFeedAdapter;
import com.bytedance.android.shopping.inflow.product.viewmodel.MixedProductFeedViewModel;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class MixedProductFeedFragment extends AbstractC334300Cwr {
    public final FpsMonitor d = FpsMonitorFactory.Companion.get(MonitorScenes.FPS_SCENE_MALL_MIXED_PRODUCT_FEED);
    public InFeedParams e;
    public final lifecycleAwareLazy f;
    public View g;
    public RecyclerView h;
    public final PagerSnapHelper j;
    public MixedProductFeedAdapter k;
    public final Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final ASListenerS3S0100000_7 f7146m;

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/inflow/product/MixedProductFeedFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MixedProductFeedFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ImmersionBar.with(this).destroy();
    }

    public final MixedProductFeedViewModel uV() {
        return (MixedProductFeedViewModel) this.f.getValue();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        MixedProductFeedViewModel mixedProductFeedViewModelUV = uV();
        mixedProductFeedViewModelUV.getClass();
        mixedProductFeedViewModelUV.h = SystemClock.uptimeMillis();
        C0DOI.LJIIJ("mall_mixed_product_feed");
        C0DOI.LJIIIZ("mall_mixed_product_feed");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        MixedProductFeedViewModel mixedProductFeedViewModelUV = uV();
        mixedProductFeedViewModelUV.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        mixedProductFeedViewModelUV.i += jUptimeMillis - mixedProductFeedViewModelUV.h;
        mixedProductFeedViewModelUV.h = jUptimeMillis;
        C0DOI.LJIIL("mall_mixed_product_feed");
        C0DOI.LJIIJJI();
    }

    public MixedProductFeedFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MixedProductFeedViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 598);
        this.f = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(13), 12));
        this.j = new PagerSnapHelper();
        this.l = new ALambdaS838S0100000_7(this, 597);
        this.f7146m = new ASListenerS3S0100000_7(this, 25);
    }

    public final void vV() {
        String imageUrl;
        String imageUrl2;
        InFeedParams inFeedParams = this.e;
        if (inFeedParams != null && (imageUrl = inFeedParams.getImageUrl()) != null && imageUrl.length() != 0) {
            MixedFeedCard mixedFeedCard = new MixedFeedCard();
            mixedFeedCard.setType(2);
            FeedCardProduct feedCardProduct = new FeedCardProduct();
            PromotionProductStruct promotionProductStruct = new PromotionProductStruct(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, null, null);
            PromotionProductBaseStruct promotionProductBaseStruct = new PromotionProductBaseStruct("", null, null, null, null, 2, 0, null, null, null, null, null, -1, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            ArrayList arrayList = new ArrayList();
            ECUrlModel eCUrlModel = new ECUrlModel();
            ArrayList arrayList2 = new ArrayList();
            InFeedParams inFeedParams2 = this.e;
            if (inFeedParams2 == null || (imageUrl2 = inFeedParams2.getImageUrl()) == null) {
                imageUrl2 = "";
            }
            arrayList2.add(imageUrl2);
            eCUrlModel.setUrlList(arrayList2);
            arrayList.add(eCUrlModel);
            promotionProductBaseStruct.setImages(arrayList);
            promotionProductStruct.setBaseInfo(promotionProductBaseStruct);
            feedCardProduct.setProduct(promotionProductStruct);
            mixedFeedCard.setPromotion(feedCardProduct);
            mixedFeedCard.setFake(true);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(mixedFeedCard);
            MixedProductFeedAdapter mixedProductFeedAdapter = this.k;
            if (mixedProductFeedAdapter != null) {
                DiffableAdapter.DefaultImpls.submitList(mixedProductFeedAdapter, arrayList3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        InFeedParams inFeedParams;
        String originLogExtra;
        Consumer<C0DNO> consumer;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("inflow_feed_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof InFeedParams) {
            inFeedParams = (InFeedParams) serializable;
        } else {
            inFeedParams = null;
        }
        this.e = inFeedParams;
        if (inFeedParams != null) {
            MixedProductFeedViewModel mixedProductFeedViewModelUV = uV();
            InFeedParams params = this.e;
            Intrinsics.checkNotNull(params);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            InFeedCardActionHelper inFeedCardActionHelper = new InFeedCardActionHelper(fragmentActivityRequireActivity, this);
            mixedProductFeedViewModelUV.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            mixedProductFeedViewModelUV.b = params;
            mixedProductFeedViewModelUV.c = inFeedCardActionHelper;
            C342200DMx c342200DMx = new C342200DMx();
            c342200DMx.LIZJ(params.getTracker());
            c342200DMx.initEventContext(TuplesKt.to("ecom_type", "product"), TuplesKt.to("module_label", "guess_you_like_product"), TuplesKt.to("ecom_entrance_form", "guess_you_like"));
            mixedProductFeedViewModelUV.d = c342200DMx;
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            InFeedParams inFeedParams2 = mixedProductFeedViewModelUV.b;
            if (inFeedParams2 == null || (originLogExtra = inFeedParams2.getOriginLogExtra()) == null) {
                originLogExtra = "";
            }
            pairArr[0] = TuplesKt.to("label_info", originLogExtra);
            c342200DMx.LIZ(pairArr);
            MixedProductFeedRepository mixedProductFeedRepositoryLIZJ = C0DQM.LIZJ(params);
            mixedProductFeedViewModelUV.e = mixedProductFeedRepositoryLIZJ;
            mixedProductFeedRepositoryLIZJ.h = mixedProductFeedViewModelUV.g;
            if ((!((ArrayList) mixedProductFeedRepositoryLIZJ.n).isEmpty()) && (consumer = mixedProductFeedRepositoryLIZJ.h) != null) {
                consumer.accept(new C0DNO((List) mixedProductFeedRepositoryLIZJ.f.getValue(), (Boolean) mixedProductFeedRepositoryLIZJ.g.getValue()));
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String firstCardData;
        String firstCardData2;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v1t);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.titleBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            immersionBarWith.init();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 881));
        }
        MallInflowSearchView mallInflowSearchView = (MallInflowSearchView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s5p);
        if (mallInflowSearchView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mallInflowSearchView.getSearchButton(), new ACListenerS40S0100000_2(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mallInflowSearchView, new ACListenerS40S0100000_2(this, 883));
        }
        C342200DMx c342200DMx = uV().d;
        if (c342200DMx != null) {
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c9107.d17225", Boolean.FALSE);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C342290DNg.LIZIZ(linkedHashMap, btmItemBuilder);
            c342200DMx.LIZIZ("show_search_button", linkedHashMap);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6o);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS44S0100000_7(this, 37));
        }
        MixedProductFeedAdapter mixedProductFeedAdapter = new MixedProductFeedAdapter(this);
        mixedProductFeedAdapter.setShowFooter(true);
        mixedProductFeedAdapter.LLLLLIL(0, 0);
        mixedProductFeedAdapter.g = C357840Dtj.LIZIZ(100);
        mixedProductFeedAdapter.c = C333640Cvn.LIZIZ(R.color.TextReverse3);
        mixedProductFeedAdapter.b = C333640Cvn.LIZIZ(R.color.__res_0x7f061958);
        mixedProductFeedAdapter.LLLLJI(C333640Cvn.LIZJ(R.string.__res_0x7f118344));
        mixedProductFeedAdapter.LLLLL();
        int iLIZIZ = C357840Dtj.LIZIZ(16);
        mixedProductFeedAdapter.l = Integer.valueOf(iLIZIZ);
        TextView textView = mixedProductFeedAdapter.e;
        if (textView != null) {
            textView.setPadding(0, iLIZIZ, 0, 0);
        }
        mixedProductFeedAdapter.resetLoadMoreState();
        mixedProductFeedAdapter.r = this.l;
        this.k = mixedProductFeedAdapter;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.k);
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            recyclerView.addOnScrollListener(this.f7146m);
            this.j.attachToRecyclerView(recyclerView);
        } else {
            recyclerView = null;
        }
        this.h = recyclerView;
        MixedProductFeedRepository mixedProductFeedRepository = uV().e;
        if (mixedProductFeedRepository != null && (mutableLiveData2 = mixedProductFeedRepository.f) != null) {
            mutableLiveData2.observe(this, new AObjectS147S0100000_7(this, 113));
        }
        MixedProductFeedRepository mixedProductFeedRepository2 = uV().e;
        if (mixedProductFeedRepository2 != null && (mutableLiveData = mixedProductFeedRepository2.d) != null) {
            mutableLiveData.observe(this, new AObjectS147S0100000_7(this, 114));
        }
        uV().f.observe(this, new AObjectS147S0100000_7(this, 115));
        InFeedParams inFeedParams = this.e;
        if (inFeedParams != null) {
            firstCardData = inFeedParams.getFirstCardData();
        } else {
            firstCardData = null;
        }
        if (firstCardData == null) {
            vV();
            MixedProductFeedViewModel mixedProductFeedViewModelUV = uV();
            ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 395);
            mixedProductFeedViewModelUV.getClass();
            MixedProductFeedRepository mixedProductFeedRepository3 = mixedProductFeedViewModelUV.e;
            if (mixedProductFeedRepository3 != null) {
                mixedProductFeedRepository3.LJJII(aLambdaS891S0100000_7);
                return;
            }
            return;
        }
        try {
            InFeedParams inFeedParams2 = this.e;
            if (inFeedParams2 != null && (firstCardData2 = inFeedParams2.getFirstCardData()) != null) {
                Object objFromJson = JsonUtil.INSTANCE.fromJson(firstCardData2, MixedFeedCard.class);
                if (objFromJson != null) {
                    MixedProductFeedRepository mixedProductFeedRepository4 = uV().e;
                    if (mixedProductFeedRepository4 == null) {
                        return;
                    }
                    List<MixedFeedCard> list = CollectionsKt__CollectionsJVMKt.listOf(objFromJson);
                    Intrinsics.checkNotNullParameter(list, "list");
                    mixedProductFeedRepository4.LJJI(list, null, true);
                    ((ArrayList) mixedProductFeedRepository4.n).add(0, objFromJson);
                    mixedProductFeedRepository4.i = true;
                    if (!((ArrayList) mixedProductFeedRepository4.j).isEmpty()) {
                        ((ArrayList) mixedProductFeedRepository4.n).addAll(1, mixedProductFeedRepository4.j);
                        ((ArrayList) mixedProductFeedRepository4.j).clear();
                    }
                    MutableLiveData mutableLiveData3 = mixedProductFeedRepository4.f;
                    Intrinsics.checkNotNullParameter(mutableLiveData3, "<this>");
                    mutableLiveData3.setValue(mixedProductFeedRepository4.n);
                    MutableLiveData mutableLiveData4 = mixedProductFeedRepository4.g;
                    Intrinsics.checkNotNullParameter(mutableLiveData4, "<this>");
                    mutableLiveData4.setValue(Boolean.TRUE);
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.mix35", "hfircard", "java/lang/Exception", ProfileManager.VERSION);
        }
        vV();
        MixedProductFeedViewModel mixedProductFeedViewModelUV2 = uV();
        ALambdaS891S0100000_7 aLambdaS891S0100000_72 = new ALambdaS891S0100000_7(this, 395);
        mixedProductFeedViewModelUV2.getClass();
        MixedProductFeedRepository mixedProductFeedRepository5 = mixedProductFeedViewModelUV2.e;
        if (mixedProductFeedRepository5 == null) {
            return;
        }
        mixedProductFeedRepository5.LJJII(aLambdaS891S0100000_72);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3453, viewGroup, false);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
