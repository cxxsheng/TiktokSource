package com.bytedance.android.shopping.store.moments.module.presenter;

import X.C0DU9;
import X.C0NLW;
import X.C0NU4;
import X.C0XNL;
import X.C337620D5h;
import X.C363000E4x;
import X.C600670NaQ;
import X.C602590NdW;
import X.C602600NdX;
import X.C602610NdY;
import X.C602620NdZ;
import X.C604890NhE;
import X.C604900NhF;
import X.C604960NhL;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.BstBindBuilder;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstEventInterceptor;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.models.ShoppingMediaModel;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.PreloadStatus;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.store.common.datachannel.ECSShopSourceMethod;
import com.bytedance.android.ec.store.common.datachannel.ECShopStoreType;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.utils.SoundState;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.moments.dto.card.ShortVideoDTO;
import com.bytedance.android.shopping.store.moments.viewmodel.ECStoreMomentViewModel;
import com.bytedance.android.shopping.store.moments.vo.Aweme;
import com.bytedance.android.shopping.store.moments.vo.Video;
import com.bytedance.android.shopping.store.moments.widget.ECShortVideoExpandableTextView;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.base.widget.round.RoundLinearLayout;
import com.bytedance.android.ui.base.widget.round.RoundRelativeLayout;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECStoreShortVideoPresenterNew extends QFragmentPresenter implements IHybridListViewHolder, View.OnClickListener, ByteXGenericLifecycleObserver {
    public final ECStoreViewModel a;
    public final C0NLW b;
    public final Lazy c;
    public final IECVideoHostService d;
    public RoundLinearLayout e;
    public RoundRelativeLayout f;
    public ECDraweeView g;
    public ViewGroup h;
    public ImageView i;
    public ImageView j;
    public TextView k;
    public ECShortVideoExpandableTextView l;

    /* renamed from: m, reason: collision with root package name */
    public RoundRelativeLayout f7270m;
    public TextView n;
    public TextView o;
    public PriceView p;
    public ECDraweeView q;
    public Aweme r;
    public ShortVideoDTO s;

    /* renamed from: t, reason: collision with root package name */
    public StoreV2ProductItemVO f7271t;
    public String u;
    public final String v;
    public final QLiveData<Boolean> w;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnPause() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnPause(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnResume() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnResume(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnStart() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnStart(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnStop() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnStop(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onCreate() {
        IHybridListViewHolder.DefaultImpls.onCreate(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        IHybridListViewHolder.DefaultImpls.onShow(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onVideoComplete() {
        IHybridListViewHolder.DefaultImpls.onVideoComplete(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return IHybridListViewHolder.DefaultImpls.needScrollEvent(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        LLJLIL(false);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void stopVideo() {
        LLJLIL(false);
    }

    public final ECStoreMomentViewModel LLJLILLLLZIIL() {
        return (ECStoreMomentViewModel) this.c.getValue();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() {
        IECVideoHostService iECVideoHostService;
        IECVideoHostService iECVideoHostService2 = this.d;
        if (iECVideoHostService2 != null) {
            iECVideoHostService2.endVideo(this.v);
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null && (iECVideoHostService = this.d) != null) {
            iECVideoHostService.detachVideo(this.v, viewGroup);
        }
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() {
        IECVideoHostService iECVideoHostService;
        IECVideoHostService iECVideoHostService2 = this.d;
        if (iECVideoHostService2 != null) {
            iECVideoHostService2.endVideo(this.v);
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null && (iECVideoHostService = this.d) != null) {
            iECVideoHostService.detachVideo(this.v, viewGroup);
        }
        if (Intrinsics.areEqual(LLJLILLLLZIIL().e, this.u)) {
            ECStoreMomentViewModel eCStoreMomentViewModelLLJLILLLLZIIL = LLJLILLLLZIIL();
            eCStoreMomentViewModelLLJLILLLLZIIL.getClass();
            eCStoreMomentViewModelLLJLILLLLZIIL.e = "";
        }
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        ECDraweeView eCDraweeView = this.g;
        if (eCDraweeView != null) {
            eCDraweeView.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void setPreLoadStatus(PreloadStatus preloadStatus) {
        IHybridListViewHolder.DefaultImpls.setPreLoadStatus(this, preloadStatus);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void LLLILZLLLI(Long l) {
        this.w.setValue(Boolean.TRUE);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJL(this, view);
        } else {
            OperateMonitor.onClick(view, ECStoreShortVideoPresenterNew.class.getName());
            LLJL(this, view);
        }
    }

    public final void LLJLIL(boolean z) {
        Boolean boolValueOf;
        if (z) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            IECVideoHostService iECVideoHostService = this.d;
            boolean zBooleanValue = true;
            if (iECVideoHostService != null && !iECVideoHostService.hasVideoDataInCache(this.u)) {
                Disposable disposableSubscribe = SchedulerUtilKt.io2main(this.d.getVideoDataToCacheByIds(CollectionsKt__CollectionsKt.mutableListOf(this.u))).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(this, booleanRef, 73), 67));
                ECStoreViewModel eCStoreViewModel = this.a;
                Intrinsics.checkNotNull(disposableSubscribe);
                eCStoreViewModel.add(disposableSubscribe);
                return;
            }
            ViewGroup viewGroup = this.h;
            if (viewGroup == null) {
                return;
            }
            IECVideoHostService iECVideoHostService2 = this.d;
            if (iECVideoHostService2 != null) {
                Context context = getQContext().context();
                String str = this.u;
                String str2 = this.v;
                Boolean value = LLJLILLLLZIIL().d.getValue();
                if (value != null) {
                    zBooleanValue = value.booleanValue();
                }
                boolValueOf = Boolean.valueOf(iECVideoHostService2.playVideo(context, str, str2, viewGroup, zBooleanValue, true, true, new ALambdaS898S0100000_14(this, 332), null, AVScene.SHOP_DEFAULT));
            } else {
                boolValueOf = null;
            }
            C337620D5h.LJIIIIZZ(boolValueOf);
            return;
        }
        IECVideoHostService iECVideoHostService3 = this.d;
        if (iECVideoHostService3 == null) {
            return;
        }
        iECVideoHostService3.pauseVideo(this.v);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ShortVideoDTO shortVideoDTO;
        Integer numValueOf;
        String feedData;
        Integer numValueOf2;
        String awemeId;
        Integer numValueOf3;
        String strLJJIII;
        int iIsFromAd;
        C604900NhF product;
        String momentTime;
        List<String> list;
        String str;
        C604900NhF product2;
        String titleText;
        String momentTime2;
        ViewGroup.LayoutParams layoutParams;
        int width;
        ECUrlModel originCover;
        Video video;
        String feedData2;
        ECShortVideoExpandableTextView eCShortVideoExpandableTextView;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        TextView textView;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        TextView textView2;
        Integer numValueOf4 = null;
        if ((qModel instanceof ShortVideoDTO) && (shortVideoDTO = (ShortVideoDTO) qModel) != null) {
            this.s = shortVideoDTO;
            this.e = (RoundLinearLayout) getQuery().find(R.id.x98).view();
            this.k = (TextView) getQuery().find(R.id.g7n).view();
            this.f = (RoundRelativeLayout) getQuery().find(R.id.g7o).view();
            ECDraweeView eCDraweeView = (ECDraweeView) getQuery().find(R.id.g7p).view();
            this.g = eCDraweeView;
            if (eCDraweeView != null) {
                eCDraweeView.setVisibility(0);
            }
            this.h = (ViewGroup) getQuery().find(R.id.g7q).view();
            this.i = (ImageView) getQuery().find(R.id.g7f).view();
            ImageView imageView = (ImageView) getQuery().find(R.id.g7g).view();
            this.j = imageView;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            this.l = (ECShortVideoExpandableTextView) getQuery().find(R.id.g7m).view();
            this.f7270m = (RoundRelativeLayout) getQuery().find(R.id.g7h).view();
            this.n = (TextView) getQuery().find(R.id.g7l).view();
            this.p = (PriceView) getQuery().find(R.id.g7k).view();
            this.o = (TextView) getQuery().find(R.id.g7j).view();
            this.q = (ECDraweeView) getQuery().find(R.id.g7i).view();
            RoundLinearLayout roundLinearLayout = this.e;
            if (roundLinearLayout != null) {
                C363000E4x.LJII(roundLinearLayout, false, C0NU4.LIZIZ(8), C0NU4.LIZIZ(8), C0NU4.LIZIZ(8), C0NU4.LIZIZ(8));
            }
            RoundLinearLayout roundLinearLayout2 = this.e;
            if (roundLinearLayout2 != null) {
                roundLinearLayout2.setPadding(C0NU4.LIZIZ(12), C0NU4.LIZIZ(12), C0NU4.LIZIZ(12), C0NU4.LIZIZ(12));
            }
            TextView textView3 = this.k;
            if (textView3 != null) {
                textView3.setTextSize(0, C0NU4.LIZIZ(14));
            }
            TextView textView4 = this.k;
            if (textView4 != null) {
                textView4.setBottom(C0NU4.LIZIZ(8));
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && (textView2 = this.k) != null) {
                textView2.setLineHeight(C0NU4.LIZIZ(20));
            }
            RoundRelativeLayout roundRelativeLayout = this.f;
            if (roundRelativeLayout != null) {
                C363000E4x.LJII(roundRelativeLayout, false, C0NU4.LIZIZ(8), C0NU4.LIZIZ(8), C0NU4.LIZIZ(8), C0NU4.LIZIZ(8));
            }
            RoundRelativeLayout roundRelativeLayout2 = this.f;
            if (roundRelativeLayout2 != null && (layoutParams6 = roundRelativeLayout2.getLayoutParams()) != null) {
                layoutParams6.height = C0NU4.LIZIZ(436);
            }
            RoundRelativeLayout roundRelativeLayout3 = this.f7270m;
            if (roundRelativeLayout3 != null) {
                C363000E4x.LJII(roundRelativeLayout3, false, C0NU4.LIZIZ(6), C0NU4.LIZIZ(6), C0NU4.LIZIZ(6), C0NU4.LIZIZ(6));
            }
            RoundRelativeLayout roundRelativeLayout4 = this.f7270m;
            if (roundRelativeLayout4 != null) {
                C0DU9.LJ(roundRelativeLayout4, false, 0, C0NU4.LIZIZ(12), 0, 0);
            }
            RoundRelativeLayout roundRelativeLayout5 = this.f7270m;
            if (roundRelativeLayout5 != null && (layoutParams5 = roundRelativeLayout5.getLayoutParams()) != null) {
                layoutParams5.height = C0NU4.LIZIZ(53);
            }
            TextView textView5 = this.n;
            if (textView5 != null) {
                textView5.setTextSize(0, C0NU4.LIZIZ(12));
            }
            TextView textView6 = this.n;
            if (textView6 != null && (layoutParams4 = textView6.getLayoutParams()) != null) {
                layoutParams4.width = C0NU4.LIZIZ(26);
            }
            if (i >= 28 && (textView = this.n) != null) {
                textView.setLineHeight(C0NU4.LIZIZ(14));
            }
            ECDraweeView eCDraweeView2 = this.q;
            if (eCDraweeView2 != null && (layoutParams3 = eCDraweeView2.getLayoutParams()) != null) {
                layoutParams3.width = C0NU4.LIZIZ(48);
            }
            ECDraweeView eCDraweeView3 = this.q;
            if (eCDraweeView3 != null && (layoutParams2 = eCDraweeView3.getLayoutParams()) != null) {
                layoutParams2.height = C0NU4.LIZIZ(48);
            }
            TextView textView7 = this.o;
            if (textView7 != null) {
                textView7.setTextSize(0, C0NU4.LIZIZ(12));
            }
            PriceView priceView = this.p;
            if (priceView != null) {
                priceView.setTextSize(0, C0NU4.LIZIZ(12));
            }
            ECShortVideoExpandableTextView eCShortVideoExpandableTextView2 = this.l;
            if (eCShortVideoExpandableTextView2 != null) {
                C0DU9.LJ(eCShortVideoExpandableTextView2, false, 0, C0NU4.LIZIZ(12), 0, 0);
            }
            ECShortVideoExpandableTextView eCShortVideoExpandableTextView3 = this.l;
            if (eCShortVideoExpandableTextView3 != null) {
                eCShortVideoExpandableTextView3.setTextSize(0, C0NU4.LIZIZ(14));
            }
            if (i >= 28 && (eCShortVideoExpandableTextView = this.l) != null) {
                eCShortVideoExpandableTextView.setLineHeight(C0NU4.LIZIZ(20));
            }
            ImageView imageView2 = this.j;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
            }
            ImageView imageView3 = this.i;
            if (imageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, this);
            }
            RoundRelativeLayout roundRelativeLayout6 = this.f7270m;
            if (roundRelativeLayout6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundRelativeLayout6, this);
            }
            RoundRelativeLayout roundRelativeLayout7 = this.f;
            if (roundRelativeLayout7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundRelativeLayout7, this);
            }
            LLJLILLLLZIIL().d.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 248));
            this.w.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 249));
            this.w.setValue(Boolean.FALSE);
            ECStoreViewModel eCStoreViewModel = this.a;
            String str2 = this.v;
            eCStoreViewModel.getClass();
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            eCStoreViewModel.j = str2;
            ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
            Map<Integer, Aweme> map = LLJLILLLLZIIL().k;
            ShortVideoDTO shortVideoDTO2 = this.s;
            if (shortVideoDTO2 != null) {
                numValueOf = Integer.valueOf(shortVideoDTO2.getMomentId());
            } else {
                numValueOf = null;
            }
            Aweme aweme = (Aweme) ((LinkedHashMap) map).get(numValueOf);
            String str3 = "";
            if (aweme != null) {
                this.r = aweme;
            } else {
                Gson gson = new Gson();
                ShortVideoDTO shortVideoDTO3 = this.s;
                if (shortVideoDTO3 == null || (feedData = shortVideoDTO3.getFeedData()) == null) {
                    feedData = "";
                }
                Aweme aweme2 = (Aweme) GsonProtectorUtils.fromJson(gson, feedData, new TypeToken<Aweme>() { // from class: X.0Ncp
                }.getType());
                this.r = aweme2;
                if (aweme2 != null) {
                    Map<Integer, Aweme> map2 = LLJLILLLLZIIL().k;
                    ShortVideoDTO shortVideoDTO4 = this.s;
                    if (shortVideoDTO4 != null) {
                        numValueOf2 = Integer.valueOf(shortVideoDTO4.getMomentId());
                    } else {
                        numValueOf2 = null;
                    }
                    map2.put(Integer.valueOf(C337620D5h.LJI(numValueOf2)), aweme2);
                }
            }
            Aweme aweme3 = this.r;
            if (aweme3 != null) {
                awemeId = aweme3.getAwemeId();
            } else {
                awemeId = null;
            }
            this.u = C337620D5h.LJIIIZ(awemeId);
            IECVideoHostService iECVideoHostService = this.d;
            if (iECVideoHostService != null) {
                ShortVideoDTO shortVideoDTO5 = this.s;
                if (shortVideoDTO5 != null) {
                    feedData2 = shortVideoDTO5.getFeedData();
                } else {
                    feedData2 = null;
                }
                iECVideoHostService.cacheAweme(feedData2, this.u);
            }
            ECDraweeView eCDraweeView4 = this.g;
            if (eCDraweeView4 != null) {
                Aweme aweme4 = this.r;
                if (aweme4 != null && (video = aweme4.getVideo()) != null) {
                    originCover = video.getOriginCover();
                } else {
                    originCover = null;
                }
                ImageHelper.LIZIZ(eCDraweeView4, originCover, null, null, null, null, null);
            }
            C602590NdW c602590NdW = this.a.A4;
            String id = this.v;
            C602600NdX c602600NdX = new C602600NdX() { // from class: X.0NdV
                @Override // X.C602600NdX
                public final void LIZ() {
                    this.LIZ.LLJLILLLLZIIL().d.setValue(Boolean.TRUE);
                }

                @Override // X.C602600NdX
                public final void LIZIZ() {
                    this.LIZ.LLJLILLLLZIIL().d.setValue(Boolean.FALSE);
                }
            };
            c602590NdW.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            c602590NdW.LIZ.put(id, c602600NdX);
            SoundState soundState = SoundState.MUTE;
            IECVideoHostService iECVideoHostService2 = this.d;
            if (iECVideoHostService2 != null) {
                numValueOf3 = Integer.valueOf(iECVideoHostService2.getAwemeVideoScaleType(this.u));
            } else {
                numValueOf3 = null;
            }
            RoundRelativeLayout roundRelativeLayout8 = this.f;
            if (roundRelativeLayout8 != null && (layoutParams = roundRelativeLayout8.getLayoutParams()) != null) {
                if (numValueOf3 != null && numValueOf3.intValue() == 0) {
                    width = (this.b.s.getWidth() * 4) / 3;
                } else {
                    width = (this.b.s.getWidth() * 3) / 4;
                }
                layoutParams.height = width;
            }
            RoundLinearLayout roundLinearLayout3 = this.e;
            if (roundLinearLayout3 != null) {
                roundLinearLayout3.requestLayout();
            }
            ECDraweeView eCDraweeView5 = this.g;
            if (eCDraweeView5 != null) {
                eCDraweeView5.setVisibility(0);
            }
            TextView textView8 = this.k;
            if (textView8 != null) {
                ShortVideoDTO shortVideoDTO6 = this.s;
                if (shortVideoDTO6 != null) {
                    momentTime2 = shortVideoDTO6.getMomentTime();
                } else {
                    momentTime2 = null;
                }
                textView8.setText(momentTime2);
            }
            ECShortVideoExpandableTextView eCShortVideoExpandableTextView4 = this.l;
            if (eCShortVideoExpandableTextView4 != null) {
                ShortVideoDTO shortVideoDTO7 = this.s;
                if (shortVideoDTO7 != null) {
                    titleText = shortVideoDTO7.getTitleText();
                } else {
                    titleText = null;
                }
                eCShortVideoExpandableTextView4.setText(titleText);
            }
            ShortVideoDTO shortVideoDTO8 = this.s;
            if (shortVideoDTO8 != null && (product2 = shortVideoDTO8.getProduct()) != null) {
                StoreV2ProductItemVO.R.getClass();
                this.f7271t = C604890NhE.LIZIZ(product2);
            }
            TextView textView9 = this.o;
            if (textView9 != null) {
                StoreV2ProductItemVO storeV2ProductItemVO = this.f7271t;
                if (storeV2ProductItemVO != null) {
                    str = storeV2ProductItemVO.d;
                } else {
                    str = null;
                }
                textView9.setText(str);
            }
            PriceView priceView2 = this.p;
            if (priceView2 != null) {
                priceView2.updatePrice(new ALambdaS898S0100000_14(this, 335));
            }
            ECDraweeView eCDraweeView6 = this.q;
            if (eCDraweeView6 != null) {
                StoreV2ProductItemVO storeV2ProductItemVO2 = this.f7271t;
                if (storeV2ProductItemVO2 != null) {
                    list = storeV2ProductItemVO2.f;
                } else {
                    list = null;
                }
                ImageHelper.LIZJ(eCDraweeView6, list, null, null, null, null, null);
            }
            LLJJL("", "a1.b6269.c22689.d2300", false);
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("tab_name", "moments");
            ShortVideoDTO shortVideoDTO9 = this.s;
            if (shortVideoDTO9 != null) {
                numValueOf4 = Integer.valueOf(shortVideoDTO9.getMomentType());
            }
            pairArr[1] = TuplesKt.to("card_type", String.valueOf(numValueOf4));
            ShortVideoDTO shortVideoDTO10 = this.s;
            if (shortVideoDTO10 != null && (momentTime = shortVideoDTO10.getMomentTime()) != null) {
                str3 = momentTime;
            }
            pairArr[2] = TuplesKt.to("card_time", str3);
            pairArr[3] = TuplesKt.to("click_area", "more");
            final Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            if (BstSDK.getABPageControl().isBstBindEnable("store")) {
                ShortVideoDTO shortVideoDTO11 = this.s;
                if (shortVideoDTO11 == null || (product = shortVideoDTO11.getProduct()) == null || (strLJJIII = product.LJJIII()) == null) {
                    strLJJIII = "0";
                }
                ECStoreParam eCStoreParam = LLJLILLLLZIIL().a;
                if (eCStoreParam != null) {
                    iIsFromAd = eCStoreParam.isFromAd();
                } else {
                    iIsFromAd = 0;
                }
                ShoppingMediaModel shoppingMediaModel = new ShoppingMediaModel(strLJJIII, iIsFromAd, UGCMonitor.TYPE_VIDEO, 0);
                BstBindBuilder bstBindBuilder = new BstBindBuilder();
                bstBindBuilder.setView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g7h));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("a1.b6269.c22689.d64919_i");
                sb.append(this.b.getAdapterPosition() + 1);
                bstBindBuilder.setBtm(StringBuilderCache.release(sb));
                bstBindBuilder.setModel(shoppingMediaModel);
                bstBindBuilder.setUniqueKey(this.s);
                bstBindBuilder.addBstEventInterceptor(new BstEventInterceptor() { // from class: X.0DSt
                    @Override // com.bytedance.android.bst.api.BstEventInterceptor
                    public final boolean onClick(View view, BaseBstModel model, Map<Object, Object> params) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(params, "params");
                        params.putAll(mapMapOf);
                        return super.onClick(view, model, params);
                    }

                    @Override // com.bytedance.android.bst.api.BstEventInterceptor
                    public final boolean onExposure(View view, BaseBstModel model, boolean z, Map<Object, Object> params) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(params, "params");
                        params.putAll(mapMapOf);
                        return super.onExposure(view, model, z, params);
                    }
                });
                BstBindItem bstBindItemBuild = bstBindBuilder.build();
                if (bstBindItemBuild != null) {
                    BstSDK.bindView(bstBindItemBuild);
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onListScrollStateChange(int i, double d) {
        IHybridListViewHolder.DefaultImpls.onListScrollStateChange(this, i, d);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onReceiveCustomCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.onReceiveCustomCardEvent(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onReceiveGlobalCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.onReceiveGlobalCardEvent(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void sendCustomCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.sendCustomCardEvent(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void sendGlobalCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.sendGlobalCardEvent(this, str, map);
    }

    public static void LLJL(ECStoreShortVideoPresenterNew eCStoreShortVideoPresenterNew, View view) throws JSONException {
        String simpleName;
        String entranceLocation;
        String string;
        String strLJIIIIZZ;
        String str;
        String str2;
        String strLJ;
        long type;
        String strOptString;
        eCStoreShortVideoPresenterNew.getClass();
        if (view != null) {
            int id = view.getId();
            if (id == R.id.g7f) {
                C602590NdW c602590NdW = eCStoreShortVideoPresenterNew.a.A4;
                String id2 = eCStoreShortVideoPresenterNew.v;
                boolean zLJIIIIZZ = true ^ C337620D5h.LJIIIIZZ(eCStoreShortVideoPresenterNew.LLJLILLLLZIIL().d.getValue());
                c602590NdW.getClass();
                Intrinsics.checkNotNullParameter(id2, "id");
                if (zLJIIIIZZ) {
                    SoundState soundState = SoundState.MUTE;
                    C602600NdX c602600NdX = (C602600NdX) ((LinkedHashMap) c602590NdW.LIZ).get(id2);
                    if (c602600NdX != null) {
                        c602600NdX.LIZ();
                    }
                    Object obj = ((LinkedHashMap) c602590NdW.LIZ).get(id2);
                    if (obj != null) {
                        Intrinsics.checkNotNullParameter(soundState, "<set-?>");
                        obj.getClass();
                    }
                } else {
                    SoundState soundState2 = SoundState.MUTE;
                    C602600NdX c602600NdX2 = (C602600NdX) ((LinkedHashMap) c602590NdW.LIZ).get(c602590NdW.LIZIZ);
                    if (c602600NdX2 != null) {
                        c602600NdX2.LIZ();
                    }
                    for (Map.Entry entry : ((LinkedHashMap) c602590NdW.LIZ).entrySet()) {
                        Object key = entry.getKey();
                        C602600NdX c602600NdX3 = (C602600NdX) entry.getValue();
                        if (Intrinsics.areEqual(key, id2)) {
                            c602600NdX3.getClass();
                        } else {
                            SoundState soundState3 = SoundState.MUTE;
                            c602600NdX3.getClass();
                            Intrinsics.checkNotNullParameter(soundState3, "<set-?>");
                            c602600NdX3.getClass();
                            c602600NdX3.LIZ();
                        }
                    }
                    C602600NdX c602600NdX4 = (C602600NdX) ((LinkedHashMap) c602590NdW.LIZ).get(id2);
                    if (c602600NdX4 != null) {
                        c602600NdX4.LIZIZ();
                    }
                }
                c602590NdW.LIZIZ = id2;
            } else if (id == R.id.g7h) {
                StoreV2ProductItemVO storeV2ProductItemVO = eCStoreShortVideoPresenterNew.f7271t;
                if (storeV2ProductItemVO != null) {
                    eCStoreShortVideoPresenterNew.LLJJL("more", "a1.b6269.c22689.d64919", true);
                    eCStoreShortVideoPresenterNew.a.p2.LIZLLL();
                    ECStoreParam eCStoreParam = eCStoreShortVideoPresenterNew.a.f;
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via(eCStoreShortVideoPresenterNew.getFragment());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    BcmParams bcmParams = new BcmParams();
                    bcmParams.put("bst_group_type", UGCMonitor.TYPE_VIDEO);
                    String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("a1.b6269.c22689.d64919", pageFinderVia, bcmParams);
                    C602620NdZ c602620NdZ = C602620NdZ.LIZJ;
                    Context context = eCStoreShortVideoPresenterNew.getQContext().context();
                    String str3 = storeV2ProductItemVO.b;
                    if (str3 == null || str3.length() <= 0) {
                        str3 = storeV2ProductItemVO.a;
                    }
                    String str4 = storeV2ProductItemVO.l;
                    String str5 = storeV2ProductItemVO.a;
                    Integer followStatus = eCStoreParam.getFollowStatus();
                    String whichAccount = eCStoreParam.getWhichAccount();
                    JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[27];
                    if (Intrinsics.areEqual(eCStoreParam.getShareContent(), "shop")) {
                        entranceLocation = "share_alert";
                    } else {
                        entranceLocation = eCStoreParam.getEntranceLocation();
                    }
                    jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", entranceLocation);
                    jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("carrier_source", "store_page");
                    jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", "moments");
                    String str6 = "";
                    jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("tab_label", "");
                    jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("category_id", "");
                    jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("tab_type", "");
                    jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("page_version", "");
                    jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("page_name", eCStoreParam.getPageName());
                    jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("price_type", String.valueOf(storeV2ProductItemVO.h));
                    Integer followStatus2 = eCStoreParam.getFollowStatus();
                    if (followStatus2 == null || (string = followStatus2.toString()) == null) {
                        string = "";
                    }
                    jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("follow_status", string);
                    String tempId = eCStoreParam.getTempId();
                    if (tempId == null) {
                        tempId = "";
                    }
                    jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("temp_id", tempId);
                    jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("store_type", "shop");
                    String storeSourcePage = eCStoreParam.getStoreSourcePage();
                    if (storeSourcePage == null) {
                        storeSourcePage = "";
                    }
                    jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
                    String storeSourceMethod = eCStoreParam.getStoreSourceMethod();
                    if (storeSourceMethod == null) {
                        storeSourceMethod = "";
                    }
                    jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
                    String storeGroupType = eCStoreParam.getStoreGroupType();
                    if (storeGroupType == null) {
                        storeGroupType = "";
                    }
                    jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
                    String liveAnchorId = eCStoreParam.getLiveAnchorId();
                    if (liveAnchorId == null) {
                        liveAnchorId = "";
                    }
                    jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("live_anchor_id", liveAnchorId);
                    jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("pre_product_id", eCStoreParam.getPreProductId());
                    jSONObjectEnvPairArr[17] = JsonDslUtilKt.objto("pre_room_id", eCStoreParam.getPreRoomId());
                    jSONObjectEnvPairArr[18] = JsonDslUtilKt.objto("pre_group_id", eCStoreParam.getPreGroupId());
                    C600670NaQ c600670NaQ = storeV2ProductItemVO.v;
                    if (c600670NaQ != null) {
                        strLJIIIIZZ = c600670NaQ.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = null;
                    }
                    jSONObjectEnvPairArr[19] = JsonDslUtilKt.objto("room_id", String.valueOf(strLJIIIIZZ));
                    String str7 = storeV2ProductItemVO.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("promotion_id", str7);
                    String str8 = "0";
                    if (storeV2ProductItemVO.LIZJ() == null) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    jSONObjectEnvPairArr[21] = JsonDslUtilKt.objto("is_product_info", str);
                    if (!C337620D5h.LIZJ(storeV2ProductItemVO.h)) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    jSONObjectEnvPairArr[22] = JsonDslUtilKt.objto("is_price_info", str2);
                    if (storeV2ProductItemVO.LIZIZ() != null) {
                        str8 = ProfileManager.VERSION;
                    }
                    jSONObjectEnvPairArr[23] = JsonDslUtilKt.objto("is_recommend_info", str8);
                    C604960NhL c604960NhL = storeV2ProductItemVO.f5328t;
                    if (c604960NhL == null) {
                        strLJ = "";
                    } else {
                        strLJ = c604960NhL.LJ();
                    }
                    jSONObjectEnvPairArr[24] = JsonDslUtilKt.objto("content_form", strLJ);
                    jSONObjectEnvPairArr[25] = JsonDslUtilKt.objto("card_type", "201");
                    jSONObjectEnvPairArr[26] = JsonDslUtilKt.objto("content_source", "shop");
                    JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
                    if (eCStoreParam.getProductBasicRequestParam().isCustom()) {
                        jSONObjectJsonObj.accumulate("customer_id", eCStoreParam.getProductBasicRequestParam().getMaterialId());
                    }
                    if (eCStoreParam.isEcShare()) {
                        jSONObjectJsonObj.accumulate("share_content", eCStoreParam.getShareContent());
                        jSONObjectJsonObj.accumulate("share_object", eCStoreParam.getShareObject());
                    }
                    jSONObjectJsonObj.accumulate("icon_type", eCStoreParam.getPassThroughParam("icon_type"));
                    JSONObject jSONObjectLJIJI = C337620D5h.LJIJI((String) eCStoreParam.getPassThroughParam("pass_through_api"));
                    if (jSONObjectLJIJI != null) {
                        jSONObjectJsonObj.accumulate("ecom_scene_id", jSONObjectLJIJI.optString("ecom_scene_id"));
                    }
                    Map<String, String> map = storeV2ProductItemVO.o;
                    if (map != null) {
                        for (Map.Entry<String, String> entry2 : map.entrySet()) {
                            jSONObjectJsonObj.accumulate(entry2.getKey(), entry2.getValue());
                        }
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
                    String searchParams = eCStoreParam.getSearchParams();
                    JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[1];
                    JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI((String) eCStoreParam.getPassThroughParam("pass_through_api"));
                    if (jSONObjectLJIJI2 != null && (strOptString = jSONObjectLJIJI2.optString("ecom_scene_id")) != null) {
                        str6 = strOptString;
                    }
                    jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", str6);
                    JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
                    String str9 = (String) CollectionsKt___CollectionsKt.getOrNull(storeV2ProductItemVO.f, 0);
                    Long l = storeV2ProductItemVO.c;
                    if (l != null) {
                        type = l.longValue();
                    } else {
                        type = SourceType.UNKNOWN.getType();
                    }
                    c602620NdZ.LIZ(context, str3, "store_page", str4, "", "", str5, followStatus, "moments", whichAccount, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, searchParams, jSONObjectJsonObj2, str9, true, null, null, type, Boolean.FALSE, eCStoreShortVideoPresenterNew.a.ll1(), null, null, "7f000000", null, null, strCreateJumpSourceBtmToken, null);
                }
            } else if (id == R.id.g7o) {
                eCStoreShortVideoPresenterNew.LLJJL(UGCMonitor.TYPE_VIDEO, "a1.b6269.c22689.d2300", true);
                eCStoreShortVideoPresenterNew.a.p2.LIZLLL();
                IECVideoHostService iECVideoHostService = eCStoreShortVideoPresenterNew.d;
                if (iECVideoHostService != null) {
                    iECVideoHostService.pauseVideo(eCStoreShortVideoPresenterNew.v);
                }
                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                PageFinder pageFinderVia2 = PageFinder.via(eCStoreShortVideoPresenterNew.getFragment());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                String strCreateJumpSourceBtmToken2 = btmSDK2.createJumpSourceBtmToken("a1.b6269.c22689.d2300", pageFinderVia2, null);
                ViewGroup viewGroup = eCStoreShortVideoPresenterNew.h;
                if (viewGroup != null) {
                    C602620NdZ.LIZJ.LIZJ(ECUIExtensionsKt.findActivity(eCStoreShortVideoPresenterNew.getQContext().context()), CollectionsKt__CollectionsJVMKt.listOf(eCStoreShortVideoPresenterNew.u), eCStoreShortVideoPresenterNew.v, viewGroup, new C602610NdY(ECShopStoreType.STORE, ECSShopSourceMethod.MOMENTS), strCreateJumpSourceBtmToken2, new ALambdaS898S0100000_14(eCStoreShortVideoPresenterNew, 334));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(eCStoreShortVideoPresenterNew.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.mom2.mod.pre.ECStoreShortVideoPresenterNew", "com_bytedance_android_shopping_store_moments_module_presenter_ECStoreShortVideoPresenterNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String str, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        IHybridListViewHolder.DefaultImpls.onBind(this, obj, str, eCHybridListItemConfig);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onListScroll(int i, int i2, double d) {
        IHybridListViewHolder.DefaultImpls.onListScroll(this, i, i2, d);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onPageVisibleChange(boolean z, String str, String str2) {
        IHybridListViewHolder.DefaultImpls.onPageVisibleChange(this, z, str, str2);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void preLoad(String str, Integer num, Function0<Unit> function0) {
        IHybridListViewHolder.DefaultImpls.preLoad(this, str, num, function0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreShortVideoPresenterNew(Fragment fragment, ECStoreViewModel storeViewModel, C0NLW viewHolder) {
        IECVideoHostService iECHostVideoService;
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.a = storeViewModel;
        this.b = viewHolder;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 488));
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iECHostVideoService = iEShoppingHostService.getIECHostVideoService();
        } else {
            iECHostVideoService = null;
        }
        this.d = iECHostVideoService;
        this.u = "";
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.v = string;
        this.w = new QLiveData<>();
    }

    public final void LLJJL(String str, String str2, boolean z) {
        String str3;
        Integer numValueOf;
        String momentTime;
        Map<String, String> mapEmptyMap;
        if (z) {
            str3 = "moments_card_click";
        } else {
            str3 = "moments_card_show";
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("tab_name", "moments");
        ShortVideoDTO shortVideoDTO = this.s;
        String momentIdStr = null;
        if (shortVideoDTO != null) {
            numValueOf = Integer.valueOf(shortVideoDTO.getMomentType());
        } else {
            numValueOf = null;
        }
        pairArr[1] = TuplesKt.to("card_type", String.valueOf(numValueOf));
        ShortVideoDTO shortVideoDTO2 = this.s;
        if (shortVideoDTO2 == null || (momentTime = shortVideoDTO2.getMomentTime()) == null) {
            momentTime = "";
        }
        pairArr[2] = TuplesKt.to("card_time", momentTime);
        pairArr[3] = TuplesKt.to("click_area", str);
        ShortVideoDTO shortVideoDTO3 = this.s;
        if (shortVideoDTO3 != null) {
            momentIdStr = shortVideoDTO3.getMomentIdStr();
        }
        pairArr[4] = TuplesKt.to("moment_id", momentIdStr);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str2, Boolean.FALSE);
        btmItemBuilder.withBtmPage(ECAppInfoService.INSTANCE.getCurrentActivity());
        pairArr[5] = TuplesKt.to("btm_id", btmSDK.createBtmId(btmItemBuilder.build()));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        ShortVideoDTO shortVideoDTO4 = this.s;
        if (shortVideoDTO4 == null || (mapEmptyMap = shortVideoDTO4.getLogExtra()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(mapEmptyMap);
        ECStoreViewModel eCStoreViewModel = this.a;
        PageFinder pageFinderVia = PageFinder.via(getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        eCStoreViewModel.doAnyEventActionWithBtm(str2, pageFinderVia, str3, mapMutableMapOf, new Pair[0]);
    }
}
