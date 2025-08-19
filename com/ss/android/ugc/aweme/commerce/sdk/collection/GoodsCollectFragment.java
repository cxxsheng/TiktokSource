package com.ss.android.ugc.aweme.commerce.sdk.collection;

import X.AbstractC19287710Rc;
import X.AbstractC2291771EgO;
import X.C047S;
import X.C0BMU;
import X.C0E54;
import X.C0E5A;
import X.C10OS;
import X.C20627715gu;
import X.C20799716Kq;
import X.C2258008mF;
import X.C895903Vi;
import X.InterfaceC1512505pI;
import X.InterfaceC20626815gl;
import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.host.api.collect.CollectionChangedEvent;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGood;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodsCollectFragment;
import com.ss.android.ugc.aweme.commerce.sdk.collection.view.CollectGoodsGULView;
import com.ss.android.ugc.aweme.commerce.sdk.collection.view.CollectGoodsLinkedScrollView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class GoodsCollectFragment extends AbstractC19287710Rc implements JediView, ViewModelFactoryOwner<C0BMU>, C10OS {
    public static final /* synthetic */ int v = 0;
    public Map<Integer, View> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final C0BMU f9053m = new C0BMU();
    public final lifecycleAwareLazy n;
    public C20627715gu o;
    public CollectionChangedEvent p;
    public boolean q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9054t;
    public final Lazy u;

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void LJIJJ(Aweme aweme) {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/collection/GoodsCollectFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoodsCollectFragment";
    }

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void yf() {
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.f9053m;
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return Wp();
    }

    @Override // X.C10OS
    public final View LJJLIIIJJIZ() {
        return Wp();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return JV().b;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    public final boolean IV() {
        return ((Boolean) this.f9054t.getValue()).booleanValue();
    }

    public final GoodListViewModel JV() {
        return (GoodListViewModel) this.n.getValue();
    }

    public final boolean NV() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.l.clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (!IV()) {
            MV();
        }
    }

    public final DmtStatusView KV() {
        if (NV()) {
            return (DmtStatusView) _$_findCachedViewById(R.id.y1s);
        }
        return (DmtStatusView) _$_findCachedViewById(R.id.uje);
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (isViewValid()) {
            GoodListViewModel goodListViewModelJV = JV();
            if (!goodListViewModelJV.c) {
                goodListViewModelJV.c = true;
                goodListViewModelJV.h.refresh();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (!isHidden() && IV()) {
            MV();
        }
    }

    public final RecyclerView Wp() {
        if (NV()) {
            CollectGoodsLinkedScrollView collectGoodsLinkedScrollView = (CollectGoodsLinkedScrollView) _$_findCachedViewById(R.id.d6g);
            if (collectGoodsLinkedScrollView != null) {
                return collectGoodsLinkedScrollView.getRv();
            }
            return null;
        }
        return (RecyclerView) _$_findCachedViewById(R.id.d6f);
    }

    public GoodsCollectFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GoodListViewModel.class);
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(orCreateKotlinClass, 151);
        this.n = new lifecycleAwareLazy(this, aLambdaS873S0100000_42, new ALambdaS163S0400000_46(this, aLambdaS873S0100000_42, orCreateKotlinClass, AFLambdaS457S0000000_42.get$arr$(14), 1));
        this.q = true;
        this.f9054t = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 418));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 150));
    }

    public final void MV() {
        boolean z;
        String str;
        CollectionChangedEvent collectionChangedEvent = this.p;
        if (collectionChangedEvent != null) {
            if (collectionChangedEvent.LIZ) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !IV()) {
                CollectionChangedEvent collectionChangedEvent2 = this.p;
                if (collectionChangedEvent2 == null || (str = collectionChangedEvent2.LIZIZ) == null) {
                    str = "";
                }
                C20627715gu c20627715gu = this.o;
                if (c20627715gu == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c20627715gu = null;
                }
                c20627715gu.getClass();
                List currentList = DiffableAdapter.DefaultImpls.getCurrentList(c20627715gu);
                final ArrayList arrayList = new ArrayList();
                for (Object obj : currentList) {
                    if (!Intrinsics.areEqual(((CollectionGood) obj).getItemId(), str)) {
                        arrayList.add(obj);
                    }
                }
                RecyclerView recyclerViewWp = Wp();
                if (recyclerViewWp != null) {
                    TimonTransmit.android_view_View_postDelayed(recyclerViewWp, new Runnable() { // from class: X.15gx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C20627715gu c20627715gu2 = this.a.o;
                            C20627715gu c20627715gu3 = null;
                            if (c20627715gu2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                c20627715gu2 = null;
                            }
                            c20627715gu2.F = true;
                            C20627715gu c20627715gu4 = this.a.o;
                            if (c20627715gu4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            } else {
                                c20627715gu3 = c20627715gu4;
                            }
                            List<CollectionGood> list = arrayList;
                            c20627715gu3.getClass();
                            DiffableAdapter.DefaultImpls.submitList(c20627715gu3, list);
                        }
                    }, 500L);
                }
            } else {
                GoodListViewModel goodListViewModelJV = JV();
                goodListViewModelJV.getClass();
                goodListViewModelJV.setState(AFLambdaS401S0000000_42.get$arr$(20));
                goodListViewModelJV.h.refresh();
                C20627715gu c20627715gu2 = this.o;
                if (c20627715gu2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c20627715gu2 = null;
                }
                c20627715gu2.F = true;
                RecyclerView recyclerViewWp2 = Wp();
                if (recyclerViewWp2 != null) {
                    recyclerViewWp2.scrollToPosition(0);
                }
            }
            this.p = null;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void clickCommentEvent(CollectionChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.p = event;
    }

    @Override // X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.l.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.l.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            if (IV()) {
                if (!NV()) {
                    GoodListViewModel goodListViewModelJV = JV();
                    goodListViewModelJV.getClass();
                    goodListViewModelJV.setState(AFLambdaS401S0000000_42.get$arr$(20));
                    goodListViewModelJV.h.refresh();
                }
                BtmSDK.INSTANCE.onPageShow((Fragment) this, (Boolean) null);
                return;
            }
            return;
        }
        BtmSDK.INSTANCE.onPageHide((Fragment) this, Boolean.FALSE);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void receiveGroupBuyEvent(C895903Vi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZIZ.optString("eventName"), "awe_favorite_goods_action")) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = event.LIZIZ.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        boolean z = true;
        if (jSONObjectOptJSONObject.optInt("action") != 1) {
            z = false;
        }
        String strOptString = jSONObjectOptJSONObject.optString("item_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.p = new CollectionChangedEvent(z, strOptString);
    }

    public final void HV(boolean z) {
        int i;
        C20627715gu c20627715gu = null;
        if (z) {
            C20627715gu c20627715gu2 = this.o;
            if (c20627715gu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20627715gu2 = null;
            }
            if (c20627715gu2.v == null) {
                C20627715gu c20627715gu3 = this.o;
                if (c20627715gu3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c20627715gu3 = null;
                }
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d446c, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, UnitUtils.dp2px(182.0d)));
                c20627715gu3.v = viewInflate;
                c20627715gu3.notifyItemInserted(0);
            } else {
                C20627715gu c20627715gu4 = this.o;
                if (c20627715gu4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c20627715gu4 = null;
                }
                UIUtils.updateLayout(c20627715gu4.v, -3, UnitUtils.dp2px(182.0d));
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.hn__res_0x7f0a357f);
            if (IV()) {
                i = 8;
            } else {
                i = 0;
            }
            UIUtils.setViewVisibility(view_$_findCachedViewById, i);
            if (!NV()) {
                C20627715gu c20627715gu5 = this.o;
                if (c20627715gu5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c20627715gu = c20627715gu5;
                }
                c20627715gu.setShowFooter(false);
                return;
            }
            return;
        }
        C20627715gu c20627715gu6 = this.o;
        if (c20627715gu6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20627715gu6 = null;
        }
        UIUtils.updateLayout(c20627715gu6.v, -3, 0);
        if (NV()) {
            return;
        }
        C20627715gu c20627715gu7 = this.o;
        if (c20627715gu7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c20627715gu = c20627715gu7;
        }
        c20627715gu.setShowFooter(true);
    }

    public final void OV(int i, boolean z) {
        if (!this.s && NV()) {
            if (!z) {
                if (!this.q) {
                    C20627715gu c20627715gu = this.o;
                    C20627715gu c20627715gu2 = null;
                    if (c20627715gu == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        c20627715gu = null;
                    }
                    c20627715gu.getClass();
                    if (DiffableAdapter.DefaultImpls.getCurrentList(c20627715gu).size() > 0) {
                        C20627715gu c20627715gu3 = this.o;
                        if (c20627715gu3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        } else {
                            c20627715gu2 = c20627715gu3;
                        }
                        c20627715gu2.getClass();
                        if (DiffableAdapter.DefaultImpls.getCurrentList(c20627715gu2).size() - i >= 3) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.s = true;
            RecyclerView recyclerViewWp = Wp();
            if (recyclerViewWp != null) {
                TimonTransmit.android_view_View_postDelayed(recyclerViewWp, new Runnable() { // from class: X.0E52
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        String string;
                        String string2;
                        String string3;
                        Resources resources;
                        Bundle arguments = this.a.getArguments();
                        Drawable drawable = null;
                        if (arguments != null) {
                            string = arguments.getString("previous_page");
                        } else {
                            string = null;
                        }
                        if (StringUtils.isEmpty(string)) {
                            string2 = "personal_homepage";
                        } else {
                            Bundle arguments2 = this.a.getArguments();
                            if (arguments2 != null) {
                                string2 = arguments2.getString("previous_page");
                            } else {
                                string2 = null;
                            }
                        }
                        CollectGoodsLinkedScrollView collectGoodsLinkedScrollView = (CollectGoodsLinkedScrollView) this.a._$_findCachedViewById(R.id.d6g);
                        if (collectGoodsLinkedScrollView != null) {
                            GoodsCollectFragment goodsCollectFragment = this.a;
                            CollectGoodsGULView gul = collectGoodsLinkedScrollView.getGul();
                            Bundle arguments3 = goodsCollectFragment.getArguments();
                            if (arguments3 != null) {
                                string3 = arguments3.getString("ecom_scene_id");
                            } else {
                                string3 = null;
                            }
                            boolean zIsNightMode = TiktokSkinHelper.isNightMode();
                            JediView.DefaultImpls.getLifecycleOwner(goodsCollectFragment);
                            gul.LJFF(new C361550Dzi(string2, string3, zIsNightMode, goodsCollectFragment, null, 432));
                            if (goodsCollectFragment.IV() && !TiktokSkinHelper.isNightMode()) {
                                CollectGoodsGULView gul2 = collectGoodsLinkedScrollView.getGul();
                                Context context = collectGoodsLinkedScrollView.getContext();
                                if (context != null && (resources = context.getResources()) != null) {
                                    drawable = resources.getDrawable(R.color.white);
                                }
                                gul2.setBackground(drawable);
                            }
                            collectGoodsLinkedScrollView.LJFF(collectGoodsLinkedScrollView.n.getFeedView(), "rev2");
                            IMExtKt.setHeight(collectGoodsLinkedScrollView.getInnerLayout(), collectGoodsLinkedScrollView.getHeight());
                            collectGoodsLinkedScrollView.getGul().initOrRefresh();
                        }
                    }
                }, 100L);
            }
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.15gw] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String string;
        String string2;
        String string3;
        RecyclerView recyclerViewWp;
        Resources resources;
        Drawable drawable;
        Resources resources2;
        Drawable drawable2;
        Resources resources3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        GoodListViewModel goodListViewModelJV = JV();
        Bundle arguments = getArguments();
        Drawable drawable3 = null;
        if (arguments != null) {
            string = arguments.getString("uid");
        } else {
            string = null;
        }
        goodListViewModelJV.e = string;
        GoodListViewModel goodListViewModelJV2 = JV();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.getString("sec_user_id");
        }
        goodListViewModelJV2.getClass();
        ListMiddleware.LJFF(JV().h, new ALambdaS930S0100000_46(this, 169));
        RecyclerView recyclerViewWp2 = Wp();
        if (recyclerViewWp2 != null) {
            recyclerViewWp2.setOverScrollMode(2);
            recyclerViewWp2.setLayoutManager(new LocalWrapLinearLayoutManager(getActivity()));
            AbstractC2291771EgO abstractC2291771EgO = new AbstractC2291771EgO() { // from class: X.1AZz
            };
            abstractC2291771EgO.setAddDuration(0L);
            recyclerViewWp2.setItemAnimator(abstractC2291771EgO);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("previous_page");
        } else {
            string2 = null;
        }
        ListMiddleware<GoodListState, CollectionGood, C20799716Kq> listMiddleware = JV().h;
        ?? r10 = new InterfaceC20626815gl() { // from class: X.15gw
            @Override // X.InterfaceC20626815gl
            public final void LIZIZ() {
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC20626815gl
            public final void LIZ(String str) {
                if (str == null) {
                    DmtToast.makeNeutralToast(this.LIZ.getContext(), R.string.__res_0x7f11173c, 0).show();
                    return;
                }
                C20627715gu c20627715gu = this.LIZ.o;
                C20627715gu c20627715gu2 = null;
                if (c20627715gu == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c20627715gu = null;
                }
                c20627715gu.getClass();
                List currentList = DiffableAdapter.DefaultImpls.getCurrentList(c20627715gu);
                ArrayList arrayList = new ArrayList();
                for (Object obj : currentList) {
                    if (true ^ Intrinsics.areEqual(((CollectionGood) obj).getItemId(), str)) {
                        arrayList.add(obj);
                    }
                }
                C20627715gu c20627715gu3 = this.LIZ.o;
                if (c20627715gu3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c20627715gu3 = null;
                }
                c20627715gu3.F = true;
                C20627715gu c20627715gu4 = this.LIZ.o;
                if (c20627715gu4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c20627715gu2 = c20627715gu4;
                }
                c20627715gu2.getClass();
                DiffableAdapter.DefaultImpls.submitList(c20627715gu2, arrayList);
                DmtToast.makeNeutralToast(this.LIZ.getContext(), R.string.__res_0x7f11173d, 0).show();
            }
        };
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string3 = arguments4.getString("uid");
        } else {
            string3 = null;
        }
        C20627715gu c20627715gu = new C20627715gu(this, string2, listMiddleware, r10, string3);
        c20627715gu.E = this;
        this.o = c20627715gu;
        RecyclerView recyclerViewWp3 = Wp();
        if (recyclerViewWp3 != null) {
            C20627715gu c20627715gu2 = this.o;
            if (c20627715gu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20627715gu2 = null;
            }
            recyclerViewWp3.setAdapter(c20627715gu2);
        }
        C20627715gu c20627715gu3 = this.o;
        if (c20627715gu3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20627715gu3 = null;
        }
        c20627715gu3.o = new InterfaceC1512505pI() { // from class: com.ss.android.ugc.aweme.commerce.sdk.collection.GoodsCollectFragment$initView$4
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                GoodsCollectFragment goodsCollectFragment = this.a;
                GoodListViewModel goodListViewModelJV3 = goodsCollectFragment.JV();
                ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this.a, 175);
                goodsCollectFragment.getClass();
                JediView.DefaultImpls.withState(goodsCollectFragment, goodListViewModelJV3, aLambdaS926S0100000_42);
            }
        };
        C20627715gu c20627715gu4 = this.o;
        if (c20627715gu4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20627715gu4 = null;
        }
        c20627715gu4.LLLLLJIL(R.string.__res_0x7f11226e);
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS79S0100000_42(this, 22));
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        builder.useDefaultLoadingView();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d446c, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        builder.setEmptyView(viewInflate);
        builder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        if (IV()) {
            builder.LJ(R.string.__res_0x7f115413, new ACListenerS79S0100000_42(this, 21));
        }
        KV().setBuilder(builder);
        if (IV()) {
            ViewGroup.LayoutParams layoutParams = KV().getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            layoutParams.height = C047S.LIZ(210);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(KV(), layoutParams);
        }
        ListMiddleware<GoodListState, CollectionGood, C20799716Kq> listMiddleware2 = JV().h;
        C20627715gu c20627715gu5 = this.o;
        if (c20627715gu5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20627715gu5 = null;
        }
        final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 176);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42(this, 29);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_422 = new ALambdaS979S0100000_42(this, 30);
        ListListener<CollectionGood, IdentitySubscriber> listListener = new ListListener<CollectionGood, IdentitySubscriber>(aLambdaS926S0100000_42, aLambdaS979S0100000_42, aLambdaS979S0100000_422) { // from class: X.16Ka
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends CollectionGood>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends CollectionGood>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS926S0100000_42;
                this.LIZIZ = aLambdaS979S0100000_42;
                this.LIZJ = aLambdaS979S0100000_422;
            }
        };
        final ALambdaS926S0100000_42 aLambdaS926S0100000_422 = new ALambdaS926S0100000_42(this, 178);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_423 = new ALambdaS979S0100000_42(this, 31);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_424 = new ALambdaS979S0100000_42(this, 32);
        listMiddleware2.subscribe(this, c20627715gu5, false, getUniqueOnlyGlobal(), listListener, new ListListener<CollectionGood, IdentitySubscriber>(aLambdaS926S0100000_422, aLambdaS979S0100000_423, aLambdaS979S0100000_424) { // from class: X.16Kb
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends CollectionGood>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends CollectionGood>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS926S0100000_422;
                this.LIZIZ = aLambdaS979S0100000_423;
                this.LIZJ = aLambdaS979S0100000_424;
            }
        }, new ALambdaS979S0100000_42(this, 33), null, null, null);
        if (this.c) {
            GoodListViewModel goodListViewModelJV3 = JV();
            if (!goodListViewModelJV3.c) {
                goodListViewModelJV3.c = true;
                goodListViewModelJV3.h.refresh();
            }
        }
        if (TiktokSkinHelper.isNightMode()) {
            if (NV()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6g);
                Context context = getContext();
                if (context != null && (resources3 = context.getResources()) != null) {
                    drawable2 = resources3.getDrawable(R.color.__res_0x7f060d9b);
                } else {
                    drawable2 = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawable2);
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6f);
                Context context2 = getContext();
                if (context2 != null && (resources2 = context2.getResources()) != null) {
                    drawable = resources2.getDrawable(R.color.__res_0x7f060d9b);
                } else {
                    drawable = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(drawable);
            }
        }
        if (IV()) {
            if (!TiktokSkinHelper.isNightMode() && (recyclerViewWp = Wp()) != null) {
                Context context3 = getContext();
                if (context3 != null && (resources = context3.getResources()) != null) {
                    drawable3 = resources.getDrawable(R.color.white);
                }
                recyclerViewWp.setBackground(drawable3);
            }
            UIUtils.updateLayoutMargin(_$_findCachedViewById(R.id.d6g), -3, 0, -3, -3);
            C0E54 c0e54 = (C0E54) _$_findCachedViewById(R.id.d6g);
            if (c0e54 != null) {
                c0e54.setNeedBlockLongClick(true);
            }
        }
        JV().f.observe(getViewLifecycleOwner(), new C0E5A(new ALambdaS922S0100000_38(this, 228)));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (NV()) {
            i = R.layout.__res_0x7f0d0741;
        } else {
            i = R.layout.__res_0x7f0d0740;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
