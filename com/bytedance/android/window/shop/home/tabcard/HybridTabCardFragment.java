package com.bytedance.android.window.shop.home.tabcard;

import X.C0NKN;
import X.C0NMK;
import X.C595900NIr;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECLynxCardPage;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.window.base.utils.quick.WindowGenericUniqueModule;
import com.bytedance.android.ec.window.base.widget.ECWindowRoundedLinearLayout;
import com.bytedance.android.window.shop.home.ECWindowActivity;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.tabcard.WindowHybridTabCardGroup.WindowNotifyShakePlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class HybridTabCardFragment extends Fragment implements SceneInterface {
    public QUIManager c;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/window/shop/home/tabcard/HybridTabCardFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HybridTabCardFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        QUIManager qUIManager = this.c;
        if (qUIManager != null) {
            C595900NIr.LIZIZ(qUIManager);
        }
        super.onDestroy();
    }

    public static final class HybridTabCardPresenter extends QFragmentPresenter {
        public WindowHybridTabCardGroup a;
        public final Lazy b;

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
        public final void onUnBind() {
            WindowHybridTabCardGroup windowHybridTabCardGroup = this.a;
            if (windowHybridTabCardGroup != null) {
                C0NKN c0nkn = windowHybridTabCardGroup.LIZJ;
                Function1<ECHybridListVO, Unit> receiver = windowHybridTabCardGroup.LJI;
                c0nkn.getClass();
                Intrinsics.checkNotNullParameter(receiver, "receiver");
                c0nkn.a.remove(receiver);
                windowHybridTabCardGroup.LJFF.LIZIZ();
            }
            super.onUnBind();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HybridTabCardPresenter(HybridTabCardFragment fragment) {
            super(fragment);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 753));
        }

        public final void LLJJL(float f) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            ViewGroup viewGroup;
            float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
            View view = getView();
            if ((view instanceof LinearLayout) && (viewGroup = (ViewGroup) view) != null && viewGroup.getChildCount() == 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = -((int) (getView().getHeight() * fCoerceIn));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), marginLayoutParams);
            }
        }

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
        public final void onBind(QModel qModel) {
            ECHybridListContainer eCHybridListContainer;
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(getQContext().context());
            if (fragmentActivityFindFragmentActivity != null) {
                List<Fragment> fragments = fragmentActivityFindFragmentActivity.getSupportFragmentManager().getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : fragments) {
                    if (obj instanceof ECWindowDialogFragment) {
                        arrayList.add(obj);
                    }
                }
                if (((Fragment) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) == null) {
                    List<Fragment> fragments2 = fragmentActivityFindFragmentActivity.getSupportFragmentManager().getFragments();
                    Intrinsics.checkNotNullExpressionValue(fragments2, "getFragments(...)");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : fragments2) {
                        if (((Fragment) obj2).getHost() != null) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((Fragment) it.next()).getChildFragmentManager().getFragments());
                    }
                    List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : listFlatten) {
                        if (obj3 instanceof ECWindowDialogFragment) {
                            arrayList4.add(obj3);
                        }
                    }
                    if (((Fragment) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList4)) == null && (!Intrinsics.areEqual(fragmentActivityFindFragmentActivity.getClass(), ECWindowActivity.class) || !(fragmentActivityFindFragmentActivity instanceof QViewModelOwner))) {
                        return;
                    }
                }
                if (((ECWindowViewModel) this.b.getValue()).il1()) {
                    ((ECWindowViewModel) this.b.getValue()).y.observe(getFragment(), new AObjectS152S0100000_14(this, 341));
                } else {
                    ((ECWindowViewModel) this.b.getValue()).w.LIZIZ(getFragment(), new AObjectS152S0100000_14(this, 342), false);
                }
                C0NKN c0nkn = (C0NKN) ECQuickUtilKt.vmOfFragmentOrActivitySafe(getQContext(), C0NKN.class, ECWindowDialogFragment.class);
                if (this.a != null) {
                    return;
                }
                View view = getFragment().getView();
                if ((view instanceof ECHybridListContainer) && (eCHybridListContainer = (ECHybridListContainer) view) != null) {
                    final WindowHybridTabCardGroup windowHybridTabCardGroup = new WindowHybridTabCardGroup(getFragment(), eCHybridListContainer, c0nkn, (ECWindowViewModel) this.b.getValue());
                    this.a = windowHybridTabCardGroup;
                    for (Map.Entry entry : MapsKt__MapsKt.mapOf(TuplesKt.to(LynxHolderCreator.class, new LynxHolderCreator() { // from class: X.0NI0
                        @Override // com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator
                        public final ECLynxCardHolder createLynxHolder(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            ECWindowRoundedLinearLayout eCWindowRoundedLinearLayout = new ECWindowRoundedLinearLayout(context, null, 6);
                            eCWindowRoundedLinearLayout.setOrientation(1);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCWindowRoundedLinearLayout, new RecyclerView.LayoutParams(-1, -2));
                            eCWindowRoundedLinearLayout.setMinimumHeight(1);
                            ECLynxCardHolder eCLynxCardHolder = new ECLynxCardHolder(eCWindowRoundedLinearLayout, (String) windowHybridTabCardGroup.LJ.getValue()) { // from class: X.0NG1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(eCWindowRoundedLinearLayout, sceneId, ECLynxCardPage.Default.INSTANCE, null, null, null, MapsKt__MapsKt.emptyMap(), null, null, true);
                                    Intrinsics.checkNotNullParameter(eCWindowRoundedLinearLayout, "layout");
                                    Intrinsics.checkNotNullParameter(sceneId, "sceneId");
                                }
                            };
                            eCLynxCardHolder.setGlobalProps(C606130NjE.LIZIZ(windowHybridTabCardGroup.LIZLLL, null, null));
                            return eCLynxCardHolder;
                        }
                    }), TuplesKt.to(LoadMoreHolderCreator.class, new LoadMoreHolderCreator() { // from class: X.0NIp
                        @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator
                        public final ECLoadMoreViewHolder createLoadMoreHolder(ViewGroup parent) {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            final View view2 = new View(parent.getContext());
                            return new ECLoadMoreViewHolder(view2) { // from class: X.0NIq
                            };
                        }
                    }), TuplesKt.to(ItemTypeMappingAbility.class, new ItemTypeMappingAbility() { // from class: X.0NIo
                        @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
                        public final void release() {
                        }

                        @Override // com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility
                        public final int getHybridOriginVoType(int i) {
                            return C0NJ1.LIZIZ(i);
                        }

                        @Override // com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility
                        public final int getHybridRecyclerViewItemType(ECHybridListItemVO vo) {
                            Intrinsics.checkNotNullParameter(vo, "vo");
                            return C0NJ1.LIZJ(vo);
                        }
                    })).entrySet()) {
                        Class cls = (Class) entry.getKey();
                        Object value = entry.getValue();
                        ECHybridListEngine eCHybridListEngine = (ECHybridListEngine) windowHybridTabCardGroup.LJIIIIZZ.getValue();
                        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<com.bytedance.android.ec.hybrid.list.ability.IAbility>");
                        eCHybridListEngine.register(cls, value);
                    }
                    C0NKN c0nkn2 = windowHybridTabCardGroup.LIZJ;
                    Function1<ECHybridListVO, Unit> receiver = windowHybridTabCardGroup.LJI;
                    c0nkn2.getClass();
                    Intrinsics.checkNotNullParameter(receiver, "receiver");
                    c0nkn2.a.add(receiver);
                    windowHybridTabCardGroup.LJFF.LIZ(windowHybridTabCardGroup.new WindowNotifyShakePlugin());
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        QUIManager qUIManager = this.c;
        if (qUIManager != null) {
            C595900NIr.LIZ(null, qUIManager);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.c;
        if (qUIManager != null) {
            return qUIManager.rootView();
        }
        this.c = new QUIManager();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ECHybridListContainer eCHybridListContainer = new ECHybridListContainer(contextRequireContext);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCHybridListContainer, new ViewGroup.LayoutParams(-1, -2));
        QUIManager qUIManager2 = this.c;
        if (qUIManager2 != null) {
            WindowGenericUniqueModule windowGenericUniqueModule = new WindowGenericUniqueModule(eCHybridListContainer, this, new ALambdaS898S0100000_14(this, 466));
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            C0NMK.LIZ(qUIManager2, windowGenericUniqueModule, contextRequireContext2, this);
        }
        return eCHybridListContainer;
    }
}
