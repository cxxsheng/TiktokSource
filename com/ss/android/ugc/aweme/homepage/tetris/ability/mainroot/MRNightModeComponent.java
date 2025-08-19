package com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot;

import X.C039G;
import X.C0O4K;
import X.C19WU;
import X.C783820Ui9;
import X.C858740Xfh;
import X.C858760Xfj;
import X.InterfaceC1339640kr9;
import X.InterfaceC2209291BSa;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.reflect.Reflect;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MRNightModeComponent extends BaseComponent<C783820Ui9> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_NIGHT_MODE_CHANGED, false, "onNightModeChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MRNightModeComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        List<Fragment> listEmptyList;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IHomeBottomTabAbility bottomTabAbility;
        FragmentManager childFragmentManager;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C858760Xfj c858760XfjLIZIZ = MainPageServiceImpl.LIZJ().LIZIZ(getActivity());
            if (c858760XfjLIZIZ != null) {
                Class[] clsArr = {InterfaceC1339640kr9.class};
                if (!CollectionUtils.isEmpty(c858760XfjLIZIZ.c) && !CollectionUtils.isEmpty(c858760XfjLIZIZ.e)) {
                    FragmentTransaction fragmentTransactionBeginTransaction = c858760XfjLIZIZ.f.beginTransaction();
                    Iterator<C858740Xfh> it = c858760XfjLIZIZ.c.iterator();
                    while (it.hasNext()) {
                        Fragment fragmentFindFragmentByTag = c858760XfjLIZIZ.f.findFragmentByTag(c858760XfjLIZIZ.LJJIJ(it.next()));
                        if (fragmentFindFragmentByTag != null && !clsArr[0].isInstance(fragmentFindFragmentByTag)) {
                            fragmentTransactionBeginTransaction.detach(fragmentFindFragmentByTag);
                            fragmentTransactionBeginTransaction.attach(fragmentFindFragmentByTag);
                        }
                    }
                    if (!fragmentTransactionBeginTransaction.isEmpty()) {
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                }
            }
            Fragment fragment = getFragment();
            if (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null || (listEmptyList = childFragmentManager.getFragments()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            for (ActivityResultCaller activityResultCaller : listEmptyList) {
                if (activityResultCaller instanceof C19WU) {
                    ((C19WU) activityResultCaller).ic();
                } else if ((activityResultCaller instanceof InterfaceC1339640kr9) && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                    bottomTabAbility.e31();
                }
            }
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (view = fragment2.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qff)) != null) {
                FragmentManager fragmentManager = (FragmentManager) Reflect.on(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).get("mFragmentManager", new Class[0]);
                FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
                for (Fragment fragment3 : fragmentManager.getFragments()) {
                    if (!(fragment3 instanceof InterfaceC2209291BSa)) {
                        fragmentTransactionBeginTransaction2.detach(fragment3);
                        fragmentTransactionBeginTransaction2.attach(fragment3);
                    }
                }
                if (!fragmentTransactionBeginTransaction2.isEmpty()) {
                    fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                }
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLILLIZIL(getActivity());
        }
    }
}
