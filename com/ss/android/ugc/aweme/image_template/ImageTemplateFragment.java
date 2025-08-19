package com.ss.android.ugc.aweme.image_template;

import X.AbstractC1330750kco;
import X.C04EG;
import X.C0G80;
import X.C0R1K;
import X.C10XR;
import X.C1331330kdk;
import X.C1333890khs;
import X.C1342060kv3;
import X.C1342100kv7;
import X.C1342220kvJ;
import X.C1342230kvK;
import X.C1342300kvR;
import X.C1344010kyC;
import X.C1972707hK;
import X.C2244551CmQ;
import X.C432980Grd;
import X.C693630R2o;
import X.InterfaceC1330760kcp;
import X.InterfaceC1330820kcv;
import X.InterfaceC432990Gre;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS396S0100000_9;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.image_template.view.ImageTemplateDetailAwemeListProvider;
import com.ss.android.ugc.aweme.image_template.widget.DefaultImageTemplateRecordWidget;
import com.ss.android.ugc.aweme.services.IExternalService;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS107S1000000_9;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class ImageTemplateFragment extends BaseDetailFragment implements BaseJediView, InterfaceC432990Gre {
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String j;
    public C432980Grd k;
    public float n;
    public float o;
    public C1331330kdk q;
    public C1342060kv3 s;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 361));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10911m = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 360));
    public final LogPbBean p = new LogPbBean();
    public final MutableLiveData<C1342220kvJ> r = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10912t = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(364));

    @Override // X.AbstractC1330750kco
    public final String getLabelName(int i) {
        return "photo_mv";
    }

    @Override // X.AbstractC1330750kco
    public final int getResId() {
        return R.layout.__res_0x7f0d3727;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/image_template/ImageTemplateFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ImageTemplateFragment";
    }

    @Override // X.AbstractC1330750kco
    public final String getShootWayLabel() {
        return "photo_mv_page";
    }

    @Override // X.AbstractC1330750kco
    public final String getCurId() {
        String str = this.d;
        if (str == null) {
            return "";
        }
        return str;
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

    public final DmtStatusView getMStatusView() {
        return (DmtStatusView) this.l.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final void refresh() {
        if (getMStatusView().showOnRefresh(true)) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            asyncServiceAsyncSpi.withDialog(activity);
            asyncServiceAsyncSpi.execute(new ALambdaS912S0100000_28(this, 177));
        }
    }

    @Override // X.AbstractC1330750kco
    public final FragmentPagerAdapter getFragmentPagerAdapter() {
        boolean z;
        FragmentManager childFragmentManager = getChildFragmentManager();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AbstractC1330750kco.FRAGMENT_TAG);
        sb.append('0');
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
        boolean z2 = fragmentFindFragmentByTag instanceof C1331330kdk;
        Fragment fragment = fragmentFindFragmentByTag;
        if (!z2) {
            String str = this.d;
            ImageTemplateDetailAwemeListProvider imageTemplateDetailAwemeListProvider = new ImageTemplateDetailAwemeListProvider();
            DetailAwemeListFragment detailAwemeListFragment = new DetailAwemeListFragment() { // from class: X.0kdk

                /* renamed from: O, reason: collision with root package name */
                public static final /* synthetic */ int f3208O = 0;

                @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/image_template/ImageTemplateDetailAwemeListFragment";
                }

                @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "ImageTemplateDetailAwemeListFragment";
                }

                @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC869940Xxl
                public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) throws JSONException {
                    LJFF((AbstractC1331410kds) viewHolder);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
                /* renamed from: KV */
                public final void LJFF(AbstractC1331410kds<?> abstractC1331410kds) throws JSONException {
                    Aweme aweme;
                    super.LJFF(abstractC1331410kds);
                    if ((abstractC1331410kds instanceof AbstractC874340YBp) && abstractC1331410kds != null && (aweme = (Aweme) abstractC1331410kds.a) != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "photo_mv");
                        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                        eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
                        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
                        eventMapBuilderNewBuilder.appendParam("photo_mv_id", this.f);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_page_client_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.image_template.ImageTemplateDetailAwemeListFragment", "com.ss.android.ugc.aweme.image_template.ImageTemplateDetailAwemeListFragment", "onViewAttachedToWindow", "(Lcom/ss/android/ugc/aweme/common/adapter/AnimatedViewHolder;)V", "0");
                    }
                }

                @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
                public final SmartRoute wV(C1331750keQ c1331750keQ, Aweme aweme) {
                    SmartRoute smartRouteWV = super.wV(c1331750keQ, aweme);
                    smartRouteWV.withParam("image_template_id", this.f);
                    Intrinsics.checkNotNull(smartRouteWV);
                    return smartRouteWV;
                }

                @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC1477705jg
                public final void onClick(View view, Aweme aweme, String str2) {
                    String aid;
                    super.onClick(view, aweme, str2);
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", "photo_mv");
                    eventMapBuilder.appendParam("photo_mv_id", this.f);
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    eventMapBuilder.appendParam("group_id", aid);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_enter", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.image_template.ImageTemplateDetailAwemeListFragment", "com.ss.android.ugc.aweme.image_template.ImageTemplateDetailAwemeListFragment", "onClick", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
                }
            };
            Bundle bundle = new Bundle();
            bundle.putInt("detail_aweme_list_type", 30);
            bundle.putString("event_label", "photo_mv");
            bundle.putString("detail_id", str);
            bundle.putString("detail_aweme_from", "photo_mv");
            detailAwemeListFragment.setArguments(bundle);
            detailAwemeListFragment.M = imageTemplateDetailAwemeListProvider;
            if (this.mCurPos == 0) {
                z = true;
            } else {
                z = false;
            }
            detailAwemeListFragment.D = z;
            detailAwemeListFragment.E = true;
            fragment = detailAwemeListFragment;
        }
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.image_template.ImageTemplateDetailAwemeListFragment");
        this.q = (C1331330kdk) fragment;
        ArrayList arrayList = new ArrayList();
        this.mFragments = arrayList;
        C1331330kdk c1331330kdk = this.q;
        if (c1331330kdk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAwemeListFragment");
            c1331330kdk = null;
        }
        arrayList.add(c1331330kdk);
        List<InterfaceC1330760kcp> mFragments = this.mFragments;
        Intrinsics.checkNotNullExpressionValue(mFragments, "mFragments");
        final ArrayList arrayList2 = new ArrayList();
        for (InterfaceC1330760kcp interfaceC1330760kcp : this.mFragments) {
            Intrinsics.checkNotNull(interfaceC1330760kcp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment");
            arrayList2.add(interfaceC1330760kcp);
        }
        final FragmentManager childFragmentManager2 = getChildFragmentManager();
        return new FragmentPagerAdapter(childFragmentManager2, arrayList2) { // from class: X.0BKc
            public final List<T> a;

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final long getItemId(int i) {
                return i;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                return this.a.get(i);
            }

            {
                this.a = arrayList2;
            }
        };
    }

    @Override // X.InterfaceC432990Gre
    public final void Ce(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (isViewValid()) {
            getMStatusView().showError(true);
        }
    }

    @Override // X.AbstractC1330750kco
    public final InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C1333890khs((ViewGroup) _$_findCachedViewById(R.id.yy8));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1330750kco
    public final void initArguments(Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Bundle arguments = getArguments();
        String string6 = null;
        if (arguments != null) {
            string = arguments.getString("image_template_id");
        } else {
            string = null;
        }
        this.d = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("image_template_model");
        } else {
            string2 = null;
        }
        this.e = string2;
        Bundle arguments3 = getArguments();
        String str = "";
        if (arguments3 == null || (string3 = arguments3.getString("enter_from")) == null) {
            string3 = "";
        }
        this.f = string3;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string4 = arguments4.getString("group_id")) == null) {
            string4 = "";
        }
        this.g = string4;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string6 = arguments5.getString("from_group_id", "");
        }
        this.h = string6;
        Bundle arguments6 = getArguments();
        if (arguments6 != null && (string5 = arguments6.getString("author_id")) != null) {
            str = string5;
        }
        this.j = str;
    }

    @Override // X.InterfaceC432990Gre
    public final void Ho(C1342220kvJ mvDetailModel) {
        String imprId;
        Intrinsics.checkNotNullParameter(mvDetailModel, "mvDetailModel");
        if (!isViewValid()) {
            return;
        }
        Integer numLIZIZ = mvDetailModel.LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 0 && mvDetailModel.LIZJ() == null) {
            getMStatusView().reset(false);
            getMStatusView().showEmpty();
            return;
        }
        Integer numLIZIZ2 = mvDetailModel.LIZIZ();
        if (numLIZIZ2 != null && numLIZIZ2.intValue() == 3005011) {
            getMStatusView().reset(false);
            getMStatusView().showError2();
            return;
        }
        Integer numLIZIZ3 = mvDetailModel.LIZIZ();
        if (numLIZIZ3 != null && numLIZIZ3.intValue() == 0) {
            this.r.setValue(mvDetailModel);
            getMStatusView().reset(true);
            LogPbBean logPbBeanLIZ = mvDetailModel.LIZ();
            if (logPbBeanLIZ == null || (imprId = logPbBeanLIZ.getImprId()) == null) {
                imprId = "";
            }
            this.p.setImprId(imprId);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.f);
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZ(this.p));
            eventMapBuilderNewBuilder.appendParam("group_id", this.g);
            eventMapBuilderNewBuilder.appendParam("author_id", this.j);
            eventMapBuilderNewBuilder.appendParam("photo_mv_id", this.d);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_photo_mv_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.image_template.ImageTemplateFragment", "com.ss.android.ugc.aweme.image_template.ImageTemplateFragment", "onLoadDetailSuccess", "(Lcom/ss/android/ugc/aweme/image_template/model/ImageTempDetailModel;)V", "0");
            return;
        }
        getMStatusView().reset(false);
        getMStatusView().showError(true);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC1330750kco, X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        Object next;
        Object next2;
        int bottom;
        DmtTextView dmtTextView;
        super.onScroll(i, i2);
        C10XR c10xr = ((C1344010kyC) this.f10912t.getValue()).LIZ;
        if (c10xr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
        }
        C1342060kv3 c1342060kv3 = this.s;
        Object obj = null;
        if (c1342060kv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetInstaller");
            c1342060kv3 = null;
        }
        Iterator it = ((ArrayList) c1342060kv3.c).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C1342230kvK) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C1342230kvK)) {
            next = null;
        }
        C1342230kvK c1342230kvK = (C1342230kvK) next;
        if (c1342230kvK != null) {
            int bottom2 = c1342230kvK.a.getBottom();
            float f = 0.0f;
            if (this.o == 0.0f) {
                C1342060kv3 c1342060kv32 = this.s;
                if (c1342060kv32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widgetInstaller");
                    c1342060kv32 = null;
                }
                Iterator it2 = ((ArrayList) c1342060kv32.c).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 instanceof C1342100kv7) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (next2 instanceof C1342100kv7) {
                    obj = next2;
                }
                C1342100kv7 c1342100kv7 = (C1342100kv7) obj;
                if (c1342100kv7 != null && (dmtTextView = c1342100kv7.f) != null) {
                    bottom = dmtTextView.getBottom();
                } else {
                    bottom = 0;
                }
                this.o = bottom - bottom2;
            }
            if (this.n == 0.0f) {
                this.n = ((View) this.f10911m.getValue()).getBottom() - bottom2;
            }
            float f2 = this.o;
            float f3 = (i - f2) / (this.n - f2);
            if (f3 > 0.2d) {
                f = f3;
                if (f > 1.0f) {
                    f = 1.0f;
                }
            }
            c1342230kvK.a.setAlpha(f);
            ((View) this.f10911m.getValue()).setAlpha((float) Math.pow(1 - (r6 / this.n), 3.0d));
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Grd, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C1342060kv3 c1342060kv3 = new C1342060kv3(activity, lifecycle);
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._0l9_res_0x7f0aad51);
        MutableLiveData<C1342220kvJ> mutableLiveData = this.r;
        C04EG c04eg = new C04EG(c1342060kv3.a, null, 14);
        ImageView imageView = (ImageView) c04eg.LIZ(R.id.back_btn);
        imageView.setEnabled(true);
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(imageView, 2982));
        C1342230kvK c1342230kvK = new C1342230kvK(c04eg);
        C1342300kvR.LIZ(c1342060kv3, viewGroup, c1342230kvK);
        mutableLiveData.observe(c1342060kv3, new AObjectS165S0100000_28(c1342230kvK, 243));
        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.hte);
        MutableLiveData<C1342220kvJ> mutableLiveData2 = this.r;
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        C1342100kv7 c1342100kv7 = new C1342100kv7(activity2, c1342060kv3.b);
        C1342300kvR.LIZ(c1342060kv3, viewGroup2, c1342100kv7);
        mutableLiveData2.observe(c1342060kv3, new AObjectS165S0100000_28(c1342100kv7, 243));
        ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id.yy8);
        MutableLiveData<C1342220kvJ> mutableLiveData3 = this.r;
        DefaultImageTemplateRecordWidget defaultImageTemplateRecordWidget = new DefaultImageTemplateRecordWidget(c1342060kv3.a, new ALambdaS912S0100000_28(this, 176));
        C1342300kvR.LIZ(c1342060kv3, viewGroup3, defaultImageTemplateRecordWidget);
        mutableLiveData3.observe(c1342060kv3, new AObjectS165S0100000_28(defaultImageTemplateRecordWidget, 243));
        this.s = c1342060kv3;
        super.onViewCreated(view, bundle);
        ?? r0 = new C2244551CmQ<C0G80<C1342220kvJ>, InterfaceC432990Gre>() { // from class: X.0Grd
            {
                bindModel(new C0G80<C1342220kvJ>() { // from class: X.0Gp7
                    @Override // X.C0G80
                    public final boolean checkParams(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        return true;
                    }

                    @Override // X.C0G80
                    public final boolean sendRequest(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (!super.sendRequest(params)) {
                            return false;
                        }
                        C432980Grd c432980Grd = this.a;
                        WeakHandler mHandler = this.mHandler;
                        Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
                        Object obj = params[1];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj;
                        c432980Grd.getClass();
                        if (!C10W6.LJIIIZ()) {
                            C1008460cEz.LIZIZ().LIZ(mHandler, new ACallableS396S0100000_9((Function0) new ALambdaS107S1000000_9(str, 4), 11), 0);
                        }
                        return true;
                    }
                });
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                T t2;
                K k = this.mView;
                if (k != 0 && (t2 = this.mModel) != 0) {
                    Object data = t2.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    ((InterfaceC432990Gre) k).Ho((C1342220kvJ) data);
                }
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                K k = this.mView;
                if (k != 0) {
                    ((InterfaceC432990Gre) k).Ce(e);
                }
            }
        };
        this.k = r0;
        r0.LJJ(this);
        DmtStatusView mStatusView = getMStatusView();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2981));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context2);
        builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder2.title(R.string.__res_0x7f114dca);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.LJI(dmtDefaultStatusBuild2);
        mStatusView.setBuilder(builderCreateDefaultBuilder);
        refresh();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
