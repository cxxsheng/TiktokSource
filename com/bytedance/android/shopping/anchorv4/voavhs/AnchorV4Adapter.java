package com.bytedance.android.shopping.anchorv4.voavhs;

import X.AbstractC328880Co7;
import X.C048J;
import X.C0CTJ;
import X.C0CWH;
import X.C0CWI;
import X.C0CWJ;
import X.C0CWK;
import X.C0CWL;
import X.C0CWM;
import X.C0CWN;
import X.C0CWO;
import X.C0CWW;
import X.C0CWZ;
import X.C0CYK;
import X.C0CZO;
import X.C0CZX;
import X.C0CZY;
import X.C0D26;
import X.C0D4B;
import X.C0D60;
import X.C291270BNa;
import X.C319100CWb;
import X.C319280CWt;
import X.C320900CbF;
import X.C322010Cd2;
import X.C322020Cd3;
import X.C322040Cd5;
import X.C322070Cd8;
import X.C322430Cdi;
import X.C322440Cdj;
import X.C322470Cdm;
import X.C322550Cdu;
import X.C323060Cej;
import X.C323400CfH;
import X.C324010CgG;
import X.C324070CgM;
import X.C324140CgT;
import X.C324590ChC;
import X.C324600ChD;
import X.C324670ChK;
import X.C324710ChO;
import X.C324940Chl;
import X.C326120Cjf;
import X.C328180Cmz;
import X.C328400CnL;
import X.C328890Co8;
import X.C334320Cwt;
import X.C335350CyY;
import X.C337140D3l;
import X.C337620D5h;
import X.C357840Dtj;
import X.InterfaceC328310CnC;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.config.PageConfig;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ecom.arch.slice.BaseSlice;
import com.bytedance.android.ecom.arch.slice.DefaultSlcTemplateStore;
import com.bytedance.android.ecom.arch.slice.ISlcTemplateStore;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterListener;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter;
import com.bytedance.android.ecom.arch.slice.adapter.SlcAdapterHelper;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.group.SlcGroupViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.anchorv3.anchorv3.detail.widget.CategoryView;
import com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.helper.JisooManager;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoVH;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVH;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VH;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsAndCouponVH;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.slice.SlcScaleProvider;
import com.bytedance.android.shopping.utils.LargeFontModeUtil;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.JediListUpdateCallback;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.JediViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class AnchorV4Adapter extends AbstractC328880Co7<ISlcAdapterItem> implements C0CTJ, ISlcRecyclerAdapter, InterfaceC328310CnC {
    public static final boolean Q = ECSettingKeys.getTRY_FIX_ANCHOR_V4_DIFF_ERROR();
    public final VisibleLogManager A;
    public final GULShowManager B;
    public final FragmentManager C;
    public final AnchorV4VM D;
    public final C328400CnL<ISlcAdapterItem> E;
    public volatile IECMallFeedComponent F;
    public final ISlcTemplateLoader G;
    public List<? extends ISlcAdapterItem> H;
    public final SlcContext I;

    /* renamed from: J, reason: collision with root package name */
    public SlcAdapterHelper f7058J;
    public int K;
    public Function1<? super RecyclerView.ViewHolder, Unit> L;
    public Function1<? super RecyclerView.ViewHolder, Unit> M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f7059O;
    public final JediViewHolderFactoryManager<JediViewHolder> P;
    public final LifecycleOwner w;
    public final IDisposableScope x;
    public final RecyclerView y;
    public final FragmentActivity z;

    public AnchorV4Adapter() {
        throw null;
    }

    @Override // X.InterfaceC328310CnC
    public final void LJJIJL(int i) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LLLLILI(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void g1(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void onOffset(float f) {
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final boolean removeSlice(boolean z, Function1<? super ISlice, Boolean> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return false;
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final SlcAdapterHelper getAdapterHelper() {
        SlcAdapterHelper slcAdapterHelper = this.f7058J;
        if (slcAdapterHelper == null) {
            return this.I.getAdapterHelper();
        }
        return slcAdapterHelper;
    }

    public final void LLLLLLL() {
        if (JisooManager.LIZLLL.LIZ()) {
            this.f7058J = new SlcAdapterHelper(this.K);
            this.K += 100;
            notifyDataSetChanged();
        }
    }

    @Override // X.AbstractC328880Co7, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        int size;
        if (Q) {
            C328400CnL<ISlcAdapterItem> c328400CnL = this.E;
            synchronized (c328400CnL) {
                size = c328400CnL.LIZLLL.size();
            }
            return size + LLLLLJIL();
        }
        return super.getBasicItemCount();
    }

    @Override // X.AbstractC328880Co7, com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final List<ISlcAdapterItem> getCurrentList() {
        List list;
        if (Q) {
            C328400CnL<ISlcAdapterItem> c328400CnL = this.E;
            synchronized (c328400CnL) {
                list = c328400CnL.LIZLLL;
            }
            return list;
        }
        return DiffableAdapter.DefaultImpls.getCurrentList(this);
    }

    @Override // X.AbstractC328880Co7, X.AbstractC342640DOp, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        if (Q) {
            C328400CnL<ISlcAdapterItem> c328400CnL = this.E;
            synchronized (c328400CnL) {
                size = c328400CnL.LIZLLL.size();
            }
            return size;
        }
        return super.getItemCount();
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final List<ISlice> getFlattenList() {
        Iterable currentList;
        if (Q) {
            currentList = getCurrentList();
        } else {
            currentList = this.H;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : currentList) {
            if (obj instanceof ISlice) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final void addAdapterLifecycleListener(ISlcAdapterListener iSlcAdapterListener) {
        ISlcRecyclerAdapter.DefaultImpls.addAdapterLifecycleListener(this, iSlcAdapterListener);
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final void removeAdapterLifecycleListener(ISlcAdapterListener iSlcAdapterListener) {
        ISlcRecyclerAdapter.DefaultImpls.removeAdapterLifecycleListener(this, iSlcAdapterListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        getAdapterHelper().recycleViewHolder(holder);
    }

    @Override // X.InterfaceC328310CnC
    public final void LJIIJ(boolean z) {
        LLLLLLLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_small_mode", Boolean.valueOf(z))), true);
    }

    @Override // X.C0DW0, X.AbstractC342640DOp, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        FragmentActivity fragmentActivity = this.z;
        PageConfig pageConfig = new PageConfig();
        pageConfig.setUseHighFrequencyDrawEvent(true);
        BstSDK.configPage(fragmentActivity, pageConfig);
    }

    @Override // X.C0DW0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        FragmentActivity fragmentActivity = this.z;
        PageConfig pageConfig = new PageConfig();
        pageConfig.setUseHighFrequencyDrawEvent(false);
        BstSDK.configPage(fragmentActivity, pageConfig);
    }

    @Override // X.AbstractC342640DOp, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C0D60) {
            ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
            if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
                layoutParams.setFullSpan(true);
            }
        }
    }

    @Override // X.AbstractC328880Co7, com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(final List<? extends ISlcAdapterItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0D4D
            public CallbackRunnable _d_p;

            @Override // com.bytedance.android.ec.opt.asynctask.Task
            public final IReady policy() {
                return Policy.Companion.get().timeliness().heavy();
            }

            @Override // java.lang.Runnable
            public final void run() {
                List<? extends ISlcAdapterItem> currentList;
                C2214481Bf1.LIZ.getClass();
                C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Detail");
                C2214451Bey c2214451Bey = new C2214451Bey();
                c2214451Bey.LIZ = "AnchorV4Adapter";
                c2214451Bey.LIZIZ = "submitList";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("originCount:");
                if (AnchorV4Adapter.Q) {
                    currentList = this.a.getCurrentList();
                } else {
                    currentList = this.a.H;
                }
                sb.append(currentList.size());
                sb.append("，itemCount:");
                sb.append(list.size());
                sb.append(" # run on thread-");
                sb.append(ThreadMethodProxy.currentThread().getName());
                c2214451Bey.LIZJ = StringBuilderCache.release(sb);
                c2214471Bf0LIZ.LJ(3, c2214451Bey.LIZ());
            }
        });
        DiffableAdapter.DefaultImpls.submitList(this, list);
    }

    @Override // X.C0DW0, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        ISlcAdapterItem iSlcAdapterItem = (ISlcAdapterItem) DiffableAdapter.DefaultImpls.getItem$default(this, i, false, 2, null);
        if (iSlcAdapterItem instanceof ISlice) {
            ISlice iSlice = (ISlice) iSlcAdapterItem;
            if (C337620D5h.LIZJ(iSlice.getViewType())) {
                return getAdapterHelper().getViewType(iSlice);
            }
        }
        return this.P.findItemViewType(i);
    }

    public static void LLLLLLJ(ViewGroup viewGroup) {
        if (viewGroup != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.aud) == null) {
            TextView textView = new TextView(viewGroup.getContext());
            textView.setId(R.id.aud);
            SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter.addPlatformTag()");
            textView.setText("platform");
            textView.setTextColor(-1);
            textView.setBackgroundColor(-65536);
            textView.setTextSize(10.0f);
            C048J.LIZJ(textView, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388661;
            viewGroup.addView(textView, layoutParams);
            viewGroup.requestLayout();
        }
    }

    @Override // X.C0CTJ
    public final ISlcAdapterItem LJJLJLI(int i) {
        List currentList;
        Object obj;
        Object obj2;
        while (true) {
            Object obj3 = null;
            if (-1 >= i) {
                return null;
            }
            if (Q) {
                currentList = getCurrentList();
            } else {
                currentList = this.H;
            }
            ISlcAdapterItem iSlcAdapterItem = (ISlcAdapterItem) CollectionsKt___CollectionsKt.getOrNull(currentList, i);
            if (iSlcAdapterItem instanceof VOIdentifier) {
                if (((VOIdentifier) iSlcAdapterItem).canDock()) {
                    return iSlcAdapterItem;
                }
            } else if (iSlcAdapterItem instanceof TemplateSlice) {
                BaseSlice baseSlice = (BaseSlice) iSlcAdapterItem;
                Map<String, Object> config = baseSlice.getConfig();
                if (config != null) {
                    obj = config.get("scroll_id");
                } else {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, "id_detail") && Intrinsics.areEqual(baseSlice.getSliceId(), "std_detail_title")) {
                    return iSlcAdapterItem;
                }
                Map<String, Object> config2 = ((BaseSlice) iSlcAdapterItem).getConfig();
                if (config2 != null) {
                    obj2 = config2.get("scroll_id");
                } else {
                    obj2 = null;
                }
                if (Intrinsics.areEqual(obj2, "id_comments")) {
                    return iSlcAdapterItem;
                }
                Map<String, Object> config3 = ((BaseSlice) iSlcAdapterItem).getConfig();
                if (config3 != null) {
                    obj3 = config3.get("scroll_id");
                }
                if (Intrinsics.areEqual(obj3, "id_shop_recommend")) {
                    return iSlcAdapterItem;
                }
            } else {
                continue;
            }
            i--;
        }
    }

    @Override // X.C0CTJ
    public final C324600ChD LJJLJ(String componentId) {
        Iterable currentList;
        Object obj;
        Number number;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (Q) {
            currentList = getCurrentList();
        } else {
            currentList = this.H;
        }
        int iLIZIZ = 0;
        Object obj2 = null;
        int i = 0;
        C324600ChD c324600ChD = null;
        for (Object obj3 : currentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ISlcAdapterItem iSlcAdapterItem = (ISlcAdapterItem) obj3;
            if (iSlcAdapterItem instanceof VOIdentifier) {
                C324710ChO c324710ChOConfig = ((VOIdentifier) iSlcAdapterItem).config();
                if (Intrinsics.areEqual(c324710ChOConfig.LIZ, componentId)) {
                    return new C324600ChD(i, c324710ChOConfig.LIZIZ);
                }
                if (Intrinsics.areEqual(c324710ChOConfig.LIZ, "id_unified_tips")) {
                    c324600ChD = new C324600ChD(i, c324710ChOConfig.LIZIZ);
                }
            } else if (iSlcAdapterItem instanceof TemplateSlice) {
                Map<String, Object> config = ((BaseSlice) iSlcAdapterItem).getConfig();
                if (config != null) {
                    obj = config.get("scroll_id");
                } else {
                    obj = null;
                }
                if (Intrinsics.areEqual(String.valueOf(obj), componentId)) {
                    if (config != null) {
                        obj2 = config.get("scroll_amount");
                    }
                    if ((obj2 instanceof Number) && (number = (Number) obj2) != null) {
                        iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(number.intValue()));
                    }
                    return new C324600ChD(i, iLIZIZ);
                }
            } else {
                continue;
            }
            i = i2;
        }
        if (!Intrinsics.areEqual(componentId, "id_detail")) {
            return null;
        }
        return c324600ChD;
    }

    @Override // X.C0DW0
    public final void LLLLLL(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CZY);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C326120Cjf(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CZX);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C324140CgT(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof AnchorV4HeadVO);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new AnchorV4HeadVH(it, anchorV4Adapter.A, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof AnchorV4HeadV2VO);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                anchorV4Adapter.getClass();
                Context context = anchorV4Adapter.y.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new AnchorV4HeadV2VH(context, anchorV4Adapter.A, anchorV4Adapter.y, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$9
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWW);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new AnchorV4BaseInfoVH(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.C, anchorV4Adapter.x, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$11
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWO);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$12
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new AnchorV4LogisticsAndCouponVH(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$13
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWM);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$14
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C323400CfH(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$15
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C319100CWb);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$16
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C324010CgG(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$17
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWH);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$18
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C323060Cej(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$19
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWJ);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$20
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C322020Cd3(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$21
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWN);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$22
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C322470Cdm(it, anchorV4Adapter.A, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$23
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWI);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$24
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C322550Cdu(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$25
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C319280CWt);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$26
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C324070CgM(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$27
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C320900CbF);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$28
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                return new C0D60<C320900CbF>(it, this.this$0.D) { // from class: X.0Cd4
                    public final boolean b;
                    public final AnchorV4VM c;

                    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
                    public final void onBind(Object obj) {
                        C2163208St c2163208St;
                        int i;
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        ViewGroup.MarginLayoutParams marginLayoutParams3;
                        int i2;
                        ViewGroup.MarginLayoutParams marginLayoutParams4;
                        C320900CbF item = (C320900CbF) obj;
                        Intrinsics.checkNotNullParameter(item, "item");
                        View view = this.itemView;
                        Boolean boolValueOf = null;
                        if ((view instanceof C2163208St) && (c2163208St = (C2163208St) view) != null) {
                            boolean z = this.b;
                            CommonMeta commonMetaBl1 = this.c.bl1();
                            if (commonMetaBl1 != null) {
                                boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
                            }
                            boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
                            if (z) {
                                c2163208St.a.setVisibility(8);
                                TextView textView = c2163208St.b;
                                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    marginLayoutParams4.topMargin = C357840Dtj.LIZIZ(24);
                                    marginLayoutParams4.bottomMargin = C357840Dtj.LIZIZ(4);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams4);
                                }
                            } else {
                                CategoryView categoryView = c2163208St.a;
                                if (item.b) {
                                    i = 0;
                                } else {
                                    i = 8;
                                }
                                categoryView.setVisibility(i);
                                c2163208St.a.LIZ(item.c, zLJIIIIZZ);
                                C0CSP c0csp = item.c;
                                if (Intrinsics.areEqual(c0csp, C0CSQ.LIZ)) {
                                    TextView textView2 = c2163208St.b;
                                    ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                        marginLayoutParams3.topMargin = C357840Dtj.LIZIZ(14);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams3);
                                    }
                                } else if (Intrinsics.areEqual(c0csp, C0CSR.LIZ)) {
                                    TextView textView3 = c2163208St.b;
                                    ViewGroup.LayoutParams layoutParams3 = textView3.getLayoutParams();
                                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                        marginLayoutParams.topMargin = C357840Dtj.LIZIZ(10);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, marginLayoutParams);
                                    }
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (zLJIIIIZZ) {
                                    TextView textView4 = c2163208St.b;
                                    ViewGroup.LayoutParams layoutParams4 = textView4.getLayoutParams();
                                    if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                                        marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(24);
                                        marginLayoutParams2.bottomMargin = C357840Dtj.LIZIZ(8);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, marginLayoutParams2);
                                    }
                                }
                            }
                            TextView textView5 = c2163208St.b;
                            if (((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getRecommendStatus()) {
                                i2 = R.string.__res_0x7f11171e;
                            } else {
                                i2 = R.string.__res_0x7f11171f;
                            }
                            textView5.setText(i2);
                        }
                    }

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(it, "viewGroup");
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        Context context = it.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        super(new C2163208St(context), false);
                        this.b = false;
                        this.c = viewModel;
                    }
                };
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$29
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CZO);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$30
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C322010Cd2(it, anchorV4Adapter.A, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$31
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                int iIntValue = num.intValue();
                boolean z = false;
                if (DiffableAdapter.DefaultImpls.getItem$default(this.this$0, iIntValue, false, 2, null) instanceof C0CYK) {
                    Object item$default = DiffableAdapter.DefaultImpls.getItem$default(this.this$0, iIntValue, false, 2, null);
                    Intrinsics.checkNotNull(item$default, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.detailimages.AnchorV4DetailImageVO");
                    if (((C0CYK) item$default).d != null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$32
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C322440Cdj(it, anchorV4Adapter.A, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$33
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                int iIntValue = num.intValue();
                boolean z = false;
                if (DiffableAdapter.DefaultImpls.getItem$default(this.this$0, iIntValue, false, 2, null) instanceof C0CYK) {
                    Object item$default = DiffableAdapter.DefaultImpls.getItem$default(this.this$0, iIntValue, false, 2, null);
                    Intrinsics.checkNotNull(item$default, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.detailimages.AnchorV4DetailImageVO");
                    if (((C0CYK) item$default).d == null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$34
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C322430Cdi(it, anchorV4Adapter.A, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$35
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWZ);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$36
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C322470Cdm(it, anchorV4Adapter.A, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$37
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWK);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$38
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C322040Cd5(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$39
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(DiffableAdapter.DefaultImpls.getItem$default(this.this$0, num.intValue(), false, 2, null) instanceof C0CWL);
            }
        }, (Function2) null, new Function1<ViewGroup, JediViewHolder>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$registerFactories$40
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JediViewHolder invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4Adapter anchorV4Adapter = this.this$0;
                return new C322070Cd8(it, anchorV4Adapter.A, anchorV4Adapter.z, anchorV4Adapter.D);
            }
        }, 2, (Object) null);
        if (!C334320Cwt.LIZLLL) {
            ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 207), (Function2) null, new ALambdaS891S0100000_7(this, 208), 2, (Object) null);
            ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 209), (Function2) null, new ALambdaS891S0100000_7(this, 210), 2, (Object) null);
            ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 211), (Function2) null, new ALambdaS891S0100000_7(this, 212), 2, (Object) null);
            return;
        }
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 213), (Function2) null, new ALambdaS891S0100000_7(this, 214), 2, (Object) null);
    }

    @Override // X.AbstractC328880Co7, X.C0DW0
    public final Object LLLLLJLJLL(int i, boolean z) {
        if (Q) {
            C328400CnL<ISlcAdapterItem> c328400CnL = this.E;
            int iLLLLLJIL = i - LLLLLJIL();
            synchronized (c328400CnL) {
                List<? extends ISlcAdapterItem> list = c328400CnL.LIZLLL;
                if (iLLLLLJIL < list.size() && iLLLLLJIL >= 0) {
                    return list.get(iLLLLLJIL);
                }
                return null;
            }
        }
        return super.LLLLLJLJLL(i, true);
    }

    public final void LLLLLLLLL(Map<String, ? extends Object> updateMap, boolean z) {
        Intrinsics.checkNotNullParameter(updateMap, "updateMap");
        SlcContext slcContext = this.I;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> globalData = this.I.getGlobalData();
        if (globalData != null) {
            linkedHashMap.putAll(globalData);
        }
        linkedHashMap.putAll(updateMap);
        slcContext.setGlobalData(linkedHashMap);
        if (z) {
            notifyDataSetChanged();
        }
    }

    @Override // X.AbstractC328880Co7, com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final Object getItem(int i, boolean z) {
        if (Q) {
            C328400CnL<ISlcAdapterItem> c328400CnL = this.E;
            synchronized (c328400CnL) {
                List<? extends ISlcAdapterItem> list = c328400CnL.LIZLLL;
                if (i < list.size() && i >= 0) {
                    return list.get(i);
                }
                return null;
            }
        }
        return DiffableAdapter.DefaultImpls.getItem(this, i, z);
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.ViewHolder viewHolderCreateViewHolder = getAdapterHelper().createViewHolder(this.I, i);
        if (viewHolderCreateViewHolder != null) {
            if (viewHolderCreateViewHolder instanceof SlcGroupViewHolder) {
                ((SlcGroupViewHolder) viewHolderCreateViewHolder).getSlcView().setItemAnimator(null);
            }
            return viewHolderCreateViewHolder;
        }
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, i);
        if (viewHolderOnCreateViewHolder instanceof AnchorV4HeadVH) {
            SlcContext slcRenderContext = this.I;
            viewHolderOnCreateViewHolder.getClass();
            Intrinsics.checkNotNullParameter(slcRenderContext, "slcRenderContext");
            View view = viewHolderOnCreateViewHolder.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
            ((AnchorV4HeadView) view).setSlcRenderContext(slcRenderContext);
        } else if (viewHolderOnCreateViewHolder instanceof AnchorV4HeadV2VH) {
            AnchorV4HeadV2VH anchorV4HeadV2VH = (AnchorV4HeadV2VH) viewHolderOnCreateViewHolder;
            SlcContext slcRenderContext2 = this.I;
            anchorV4HeadV2VH.getClass();
            Intrinsics.checkNotNullParameter(slcRenderContext2, "slcRenderContext");
            anchorV4HeadV2VH.e.j.LIZJ = slcRenderContext2;
            return viewHolderOnCreateViewHolder;
        }
        return viewHolderOnCreateViewHolder;
    }

    @Override // X.AbstractC328880Co7, com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(final List<? extends ISlcAdapterItem> list, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(list, "list");
        String str = this.D.vl1().LIZIZ;
        if (str != null) {
            this.I.setCustomEventParams(MapsKt__MapsKt.hashMapOf(TuplesKt.to("log_id", str)));
            this.I.setLogId(str);
        }
        C0D4B c0d4b = C328890Co8.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call submitList, listSize=");
        sb.append(list.size());
        C0D4B.LIZ(c0d4b, StringBuilderCache.release(sb));
        if (Q) {
            SlcOsUtils.executeOnUIThread(new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter.submitList.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    BasePdpMessageOptWorker basePdpMessageOptWorker;
                    if (!list.isEmpty()) {
                        boolean z = PdpMessageOpt.LIZ;
                        AnchorV4VM anchorV4VM = this.D;
                        String str2 = anchorV4VM.c;
                        boolean z2 = !anchorV4VM.pl1().LJJIIJ;
                        if (Intrinsics.areEqual(str2, PdpMessageOpt.LIZJ) && (basePdpMessageOptWorker = PdpMessageOpt.LIZLLL) != null) {
                            basePdpMessageOptWorker.LJ(z2);
                        }
                    }
                    final C328400CnL<ISlcAdapterItem> c328400CnL = this.E;
                    final List<ISlcAdapterItem> newList = list;
                    Function0<Unit> function02 = function0;
                    synchronized (c328400CnL) {
                        Intrinsics.checkNotNullParameter(newList, "newList");
                        int i = c328400CnL.LIZJ + 1;
                        c328400CnL.LIZJ = i;
                        final List<? extends ISlcAdapterItem> list2 = c328400CnL.LIZLLL;
                        if (newList != list2) {
                            if (newList.isEmpty()) {
                                int size = list2.size();
                                c328400CnL.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
                                c328400CnL.LIZ.onRemoved(0, size);
                                if (function02 != null) {
                                    function02.invoke();
                                }
                            } else if (list2.isEmpty()) {
                                c328400CnL.LIZLLL = newList;
                                c328400CnL.LIZ.onInserted(0, newList.size());
                                if (function02 != null) {
                                    function02.invoke();
                                }
                            } else {
                                DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0CnM
                                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                                    public final int getNewListSize() {
                                        return newList.size();
                                    }

                                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                                    public final int getOldListSize() {
                                        return list2.size();
                                    }

                                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                                    public final boolean areContentsTheSame(int i2, int i3) {
                                        Object obj = list2.get(i2);
                                        Object obj2 = newList.get(i3);
                                        if (obj != null) {
                                            if (obj2 != null) {
                                                return c328400CnL.LIZIZ.LIZ.areContentsTheSame(obj, obj2);
                                            }
                                        } else if (obj2 == null) {
                                            return true;
                                        }
                                        throw new AssertionError();
                                    }

                                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                                    public final boolean areItemsTheSame(int i2, int i3) {
                                        Object obj = list2.get(i2);
                                        Object obj2 = newList.get(i3);
                                        if (obj != null) {
                                            if (obj2 != null) {
                                                return c328400CnL.LIZIZ.LIZ.areItemsTheSame(obj, obj2);
                                            }
                                            return false;
                                        }
                                        if (obj2 == null) {
                                            return true;
                                        }
                                        return false;
                                    }

                                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                                    public final Object getChangePayload(int i2, int i3) {
                                        Object obj = list2.get(i2);
                                        Object obj2 = newList.get(i3);
                                        if (obj != null && obj2 != null) {
                                            return c328400CnL.LIZIZ.LIZ.getChangePayload(obj, obj2);
                                        }
                                        throw new AssertionError();
                                    }
                                });
                                Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                                if (c328400CnL.LIZJ == i) {
                                    c328400CnL.LIZLLL = newList;
                                    diffResultCalculateDiff.dispatchUpdatesTo(c328400CnL.LIZ);
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                }
                            }
                        }
                    }
                    this.H = list;
                    return Unit.INSTANCE;
                }
            });
        } else {
            DiffableAdapter.DefaultImpls.submitList(this, list, function0);
            this.H = list;
        }
    }

    @Override // X.C0DW0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Object config;
        String str;
        ISlice iSlice;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        final ISlcAdapterItem iSlcAdapterItem = (ISlcAdapterItem) DiffableAdapter.DefaultImpls.getItem$default(this, i, false, 2, null);
        if ((iSlcAdapterItem instanceof ISlice) && (iSlice = (ISlice) iSlcAdapterItem) != null) {
            config = iSlice.getConfig("show_water_fall");
        } else {
            config = null;
        }
        if (config instanceof String) {
            str = (String) config;
        } else {
            str = null;
        }
        boolean z = !C337620D5h.LIZJ(str);
        if (getAdapterHelper().LIZ(holder, iSlcAdapterItem, i, z)) {
            if (holder instanceof SlcBaseViewHolder) {
                if (!z) {
                    C0D26 c0d26 = C291270BNa.g;
                    View itemView = holder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    c0d26.getClass();
                    C0D26.LIZIZ(itemView, true);
                }
                Object tag = holder.itemView.getTag(R.id.s9t);
                if (!(tag instanceof C324670ChK) || tag == null) {
                    C324670ChK c324670ChK = new C324670ChK((SlcBaseViewHolder) holder, this.D);
                    if (iSlcAdapterItem != null) {
                        VisibleLogManager.LIZ(this.A, c324670ChK, iSlcAdapterItem);
                    }
                    holder.itemView.setTag(R.id.s9t, c324670ChK);
                }
                final SlcBaseViewHolder slcBaseViewHolder = (SlcBaseViewHolder) holder;
                if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && ECBaseHostService.INSTANCE.getIECSPService().getBoolean("platform_switch", false)) {
                    View view = slcBaseViewHolder.itemView;
                    if ((view instanceof ViewGroup) && view != null) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0CgA
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ String b = "platform";

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewParent parent;
                                ISlcViewHolder iSlcViewHolder;
                                View slcRootView;
                                ISlcAdapterItem iSlcAdapterItem2 = iSlcAdapterItem;
                                ViewGroup viewGroup = null;
                                if (iSlcAdapterItem2 instanceof SliceGroup) {
                                    List<ISlice> slices = ((SliceGroup) iSlcAdapterItem2).getSlices();
                                    if (slices != null) {
                                        String str2 = this.b;
                                        AnchorV4Adapter anchorV4Adapter = this;
                                        int i2 = 0;
                                        for (Object obj : slices) {
                                            int i3 = i2 + 1;
                                            if (i2 < 0) {
                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                            }
                                            ISlice iSlice2 = (ISlice) obj;
                                            if (Intrinsics.areEqual(iSlice2.getViewType(), str2)) {
                                                WeakReference<ISlcViewHolder> slcViewHolder = iSlice2.getSlcViewHolder();
                                                if (slcViewHolder != null && (iSlcViewHolder = slcViewHolder.get()) != null && (slcRootView = iSlcViewHolder.getSlcRootView()) != null) {
                                                    parent = slcRootView.getParent();
                                                } else {
                                                    parent = null;
                                                }
                                                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                                anchorV4Adapter.getClass();
                                                AnchorV4Adapter.LLLLLLJ((ViewGroup) parent);
                                            }
                                            i2 = i3;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if ((iSlcAdapterItem2 instanceof TemplateSlice) && Intrinsics.areEqual(((BaseSlice) iSlcAdapterItem2).getViewType(), this.b)) {
                                    AnchorV4Adapter anchorV4Adapter2 = this;
                                    View view2 = slcBaseViewHolder.itemView;
                                    if (view2 instanceof ViewGroup) {
                                        viewGroup = (ViewGroup) view2;
                                    }
                                    anchorV4Adapter2.getClass();
                                    AnchorV4Adapter.LLLLLLJ(viewGroup);
                                }
                            }
                        });
                    }
                }
            }
        } else {
            super.onBindViewHolder(holder, i, payloads);
        }
        if (this.N) {
            Function1<? super RecyclerView.ViewHolder, Unit> function1 = this.L;
            if (function1 != null) {
                function1.invoke(holder);
            }
            this.N = false;
        }
        if (this.D.pl1().LJJIIJ && this.f7059O) {
            Function1<? super RecyclerView.ViewHolder, Unit> function12 = this.M;
            if (function12 != null) {
                function12.invoke(holder);
            }
            this.f7059O = false;
        }
    }

    public AnchorV4Adapter(LifecycleOwner parent, ConfigPageAdapterComponent disposableScope, RecyclerView recyclerView, FragmentActivity context, VisibleLogManager visibleLogManager, GULShowManager gulShowManager, FragmentManager fragmentManager, AnchorV4VM anchorV4VM) {
        ISlcTemplateLoader pageLoader;
        SlcExprCacheManager exprCache;
        ISlcTemplateStore defaultSlcTemplateStore;
        boolean z;
        float f;
        float fLJFF;
        DiffUtil.ItemCallback<ISlcAdapterItem> itemCallback = new DiffUtil.ItemCallback<ISlcAdapterItem>() { // from class: X.0ChN
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(ISlcAdapterItem iSlcAdapterItem, ISlcAdapterItem iSlcAdapterItem2) {
                ISlcAdapterItem pre = iSlcAdapterItem;
                ISlcAdapterItem post = iSlcAdapterItem2;
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(post, "post");
                return pre.areContentsTheSame(post);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(ISlcAdapterItem iSlcAdapterItem, ISlcAdapterItem iSlcAdapterItem2) {
                ISlcAdapterItem pre = iSlcAdapterItem;
                ISlcAdapterItem post = iSlcAdapterItem2;
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(post, "post");
                return pre.areItemsTheSame(post);
            }
        };
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(visibleLogManager, "visibleLogManager");
        Intrinsics.checkNotNullParameter(gulShowManager, "gulShowManager");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        super(parent, itemCallback, 4);
        this.w = parent;
        this.x = disposableScope;
        this.y = recyclerView;
        this.z = context;
        this.A = visibleLogManager;
        this.B = gulShowManager;
        this.C = fragmentManager;
        this.D = anchorV4VM;
        this.E = new C328400CnL<>(new JediListUpdateCallback(this, new Function1<Integer, Integer>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter$mAnchorDiffer$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return Integer.valueOf(num.intValue() + this.this$0.LLLLLJIL());
            }
        }), new C324940Chl(new C324590ChC(itemCallback).LIZ));
        if (C337140D3l.LIZ.LJIIIZ()) {
            pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(context, "pdp");
        } else {
            pageLoader = null;
        }
        this.G = pageLoader;
        this.H = CollectionsKt__CollectionsKt.emptyList();
        SlcAdapterHelper slcAdapterHelper = new SlcAdapterHelper(1000);
        if (pageLoader == null || (exprCache = pageLoader.getExprCache()) == null) {
            AnchorV4DataManager.LIZ.getClass();
            exprCache = (SlcExprCacheManager) AnchorV4DataManager.LJI.getValue();
        }
        SlcExprContext slcExprContext = new SlcExprContext(exprCache);
        ActionContext actionContext = ActionContext.Companion.getActionContext(context, recyclerView);
        if (JisooManager.LIZLLL.LIZ()) {
            defaultSlcTemplateStore = new ISlcTemplateStore() { // from class: X.0ChG
                public final HashMap<String, SlcElement> LIZ = new HashMap<>();

                @Override // com.bytedance.android.ecom.arch.slice.ISlcTemplateStore
                public final void addTemplate(Map<String, SlcElement> map) {
                    ISlcTemplateStore.DefaultImpls.addTemplate(this, map);
                }

                @Override // com.bytedance.android.ecom.arch.slice.ISlcTemplateStore
                public final SlcElement getTemplate(String name) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    return this.LIZ.get(name);
                }

                @Override // com.bytedance.android.ecom.arch.slice.ISlcTemplateStore
                public final void LIZ(String name, SlcElement element) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(element, "element");
                    this.LIZ.put(name, element);
                }
            };
        } else {
            defaultSlcTemplateStore = new DefaultSlcTemplateStore();
        }
        SlcContext slcContext = new SlcContext(context, recyclerView, actionContext, slcAdapterHelper, "pdp", slcExprContext, defaultSlcTemplateStore, null, 128, null);
        if (C337140D3l.LJI()) {
            slcContext.setFrescoFadeDuration(0);
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("STATUS_BAR_HEIGHT", 36);
        pairArr[1] = TuplesKt.to("NAVIGATION_BAR_VIEW_HEIGHT", 44);
        float fLIZ = LargeFontModeUtil.LIZ();
        float f2 = 1.15f;
        if (fLIZ == 1.15f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.15f;
        } else if (fLIZ == 1.3f) {
            f = 1.3f;
        } else {
            f = 1.0f;
        }
        pairArr[2] = TuplesKt.to("FONT_SCALE_RATIO", Float.valueOf(f));
        float fLIZ2 = LargeFontModeUtil.LIZ();
        if (fLIZ2 != 1.15f && fLIZ2 != 1.3f) {
            f2 = 1.0f;
        }
        pairArr[3] = TuplesKt.to("VIEW_SCALE_RATIO", Float.valueOf(f2));
        slcContext.setCustomGlobalProps(MapsKt__MapsKt.mapOf(pairArr));
        CommonMeta commonMetaBl1 = anchorV4VM.bl1();
        if (commonMetaBl1 != null) {
            fLJFF = C328180Cmz.LJFF(commonMetaBl1);
        } else {
            fLJFF = 375.0f;
        }
        if (C335350CyY.LIZIZ()) {
            slcContext.setDisplayMetrics(SlcDisplayMetrics.Companion.getSlcDisplayMetricsOnWidthAndScale(fLJFF, LargeFontModeUtil.LIZ(), LargeFontModeUtil.LIZ()));
        }
        if (pageLoader != null) {
            slcContext.setSlicePreloaded(pageLoader);
            pageLoader.preCreateTemplateView(slcContext);
        } else {
            slcContext.setEnableGeckoPreload(true);
        }
        slcContext.setImageLoaderHook(new ISlcImageLoaderHook() { // from class: X.0D3a
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
            public final ImageRequest LIZIZ(Uri uri) {
                return null;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
            public final void LIZJ(Object controller) {
                Intrinsics.checkNotNullParameter(controller, "controller");
                if (PdpMessageOpt.LIZIZ()) {
                    PdpMessageOpt.LIZ(controller, this.LIZ.D.c);
                }
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
            public final boolean LIZ(Uri uri, SlcAsyncImageElementView imageView, C1884660z2D imageFetchCancelTag, Object obj, C1884610z28 callback) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(imageView, "imageView");
                Intrinsics.checkNotNullParameter(imageFetchCancelTag, "imageFetchCancelTag");
                Intrinsics.checkNotNullParameter(callback, "callback");
                return C337050D3c.LIZ.LIZ(uri, imageView, imageFetchCancelTag, obj, callback);
            }
        });
        slcContext.enableFilterDisplayNone = false;
        slcContext.forceEnableFilterDisplayNone = false;
        slcContext.setEnableLynxTypeface(false);
        slcContext.setInFirstScreen(true);
        this.I = slcContext;
        this.K = 100;
        anchorV4VM.vm1(this);
        LLLLLLLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_small_mode", Boolean.valueOf(anchorV4VM.pl1().LJJ))), false);
        slcContext.setScaleProvider(new SlcScaleProvider());
        this.N = true;
        this.f7059O = true;
        this.P = this.u;
    }
}
