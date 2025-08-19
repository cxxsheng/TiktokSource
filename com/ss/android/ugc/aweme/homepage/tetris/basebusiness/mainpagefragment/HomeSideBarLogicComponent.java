package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C1BQX;
import X.C788130Up6;
import X.InterfaceC852170XOi;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HomeSideBarLogicComponent extends BaseComponent<ViewModel> implements InterfaceC852170XOi {
    public static final /* synthetic */ Collection c;
    public HomeSideBarLogicManager a;
    public boolean b;

    static {
        ArrayList arrayList = new ArrayList(1);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "HomeSideBarLogicComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC852170XOi.class, this, activity);
    }

    @Override // X.InterfaceC852170XOi
    public final HomeSideBarLogicManager ul(String from) {
        Integer numValueOf;
        CommonPageFragment commonPageFragment;
        Integer numValueOf2;
        Integer numValueOf3;
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.a == null) {
            Integer numValueOf4 = null;
            if (this.b) {
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment is destoryed, return null. from: ");
                sb.append(from);
                sb.append(", fragment: ");
                Fragment fragment = getFragment();
                if (fragment != null) {
                    numValueOf2 = Integer.valueOf(fragment.hashCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(", acitivty: ");
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    numValueOf3 = Integer.valueOf(activity.hashCode());
                } else {
                    numValueOf3 = null;
                }
                sb.append(numValueOf3);
                sb.append(' ');
                c1bqx.LIZ("HomeSideBarLogicComponent", StringBuilderCache.release(sb));
                return null;
            }
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initLogic by ");
            sb2.append(from);
            sb2.append(", fragment: ");
            Fragment fragment2 = getFragment();
            if (fragment2 != null) {
                numValueOf = Integer.valueOf(fragment2.hashCode());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            sb2.append(", acitivty: ");
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                numValueOf4 = Integer.valueOf(activity2.hashCode());
            }
            sb2.append(numValueOf4);
            sb2.append(' ');
            c1bqx2.LIZLLL("HomeSideBarLogicComponent", StringBuilderCache.release(sb2));
            Fragment fragment3 = getFragment();
            if ((fragment3 instanceof CommonPageFragment) && (commonPageFragment = (CommonPageFragment) fragment3) != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("initLogic by ");
                sb3.append(from);
                c1bqx2.LIZLLL("HomeSideBarLogicComponent", StringBuilderCache.release(sb3));
                this.a = new HomeSideBarLogicManager(commonPageFragment);
            }
        }
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC852170XOi.class, this);
            this.b = true;
        }
    }
}
