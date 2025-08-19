package com.bytedance.android.window.shop.home.tabcard;

import X.C0NKM;
import X.C0NMK;
import X.C0NPE;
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
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.window.base.utils.quick.WindowGenericUniqueModule;
import com.bytedance.android.window.shop.home.ECWindowActivity;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.tabcard.WindowTabCardGroup.WindowNotifyShakePlugin;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class TabCardFragment extends Fragment implements SceneInterface {
    public QUIManager c;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/window/shop/home/tabcard/TabCardFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TabCardFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        QUIManager qUIManager = this.c;
        if (qUIManager != null) {
            C595900NIr.LIZIZ(qUIManager);
        }
        super.onDestroy();
    }

    public static final class TabCardPresenter extends QFragmentPresenter {
        public WindowTabCardGroup a;
        public final Lazy b;

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
        public final void onUnBind() {
            WindowTabCardGroup windowTabCardGroup = this.a;
            if (windowTabCardGroup != null) {
                C0NKM c0nkm = windowTabCardGroup.LIZJ;
                Function1<Map<Integer, ? extends C0NPE>, Unit> receiver = windowTabCardGroup.LJFF;
                c0nkm.getClass();
                Intrinsics.checkNotNullParameter(receiver, "receiver");
                c0nkm.b.remove(receiver);
                windowTabCardGroup.LJ.LIZIZ();
            }
            super.onUnBind();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabCardPresenter(TabCardFragment fragment) {
            super(fragment);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 754));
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
            LinearLayout linearLayout;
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
                    ((ECWindowViewModel) this.b.getValue()).y.observe(getFragment(), new AObjectS152S0100000_14(this, 343));
                } else {
                    ((ECWindowViewModel) this.b.getValue()).w.LIZIZ(getFragment(), new AObjectS152S0100000_14(this, 344), false);
                }
                C0NKM c0nkm = (C0NKM) ECQuickUtilKt.vmOfFragmentOrActivitySafe(getQContext(), C0NKM.class, ECWindowDialogFragment.class);
                if (this.a != null) {
                    return;
                }
                View view = getFragment().getView();
                if ((view instanceof LinearLayout) && (linearLayout = (LinearLayout) view) != null) {
                    WindowTabCardGroup windowTabCardGroup = new WindowTabCardGroup(getFragment(), linearLayout, c0nkm, (ECWindowViewModel) this.b.getValue());
                    this.a = windowTabCardGroup;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(windowTabCardGroup.LIZIZ);
                    C0NKM c0nkm2 = windowTabCardGroup.LIZJ;
                    Function1<Map<Integer, ? extends C0NPE>, Unit> receiver = windowTabCardGroup.LJFF;
                    c0nkm2.getClass();
                    Intrinsics.checkNotNullParameter(receiver, "receiver");
                    c0nkm2.b.add(receiver);
                    c0nkm2.Yk1();
                    windowTabCardGroup.LJ.LIZ(windowTabCardGroup.new WindowNotifyShakePlugin());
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
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        QUIManager qUIManager2 = this.c;
        if (qUIManager2 != null) {
            WindowGenericUniqueModule windowGenericUniqueModule = new WindowGenericUniqueModule(linearLayout, this, new ALambdaS898S0100000_14(this, 467));
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C0NMK.LIZ(qUIManager2, windowGenericUniqueModule, contextRequireContext, this);
        }
        return linearLayout;
    }
}
