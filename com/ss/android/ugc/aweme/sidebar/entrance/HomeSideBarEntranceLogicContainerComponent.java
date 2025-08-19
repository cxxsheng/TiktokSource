package com.ss.android.ugc.aweme.sidebar.entrance;

import X.C039G;
import X.C0O4K;
import X.C0XT3;
import X.C1BQX;
import X.C788130Up6;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HomeSideBarEntranceLogicContainerComponent extends BaseComponent<ViewModel> implements C0XT3 {
    public static final /* synthetic */ Collection c;
    public HomeSideBarEntranceLogicManager a;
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
        return "HomeSideBarEntranceLogicContainerComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, fragment: ");
        Fragment fragment = getFragment();
        Integer numValueOf2 = null;
        if (fragment != null) {
            numValueOf = Integer.valueOf(fragment.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", activity: ");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            numValueOf2 = Integer.valueOf(activity.hashCode());
        }
        sb.append(numValueOf2);
        sb.append(' ');
        c1bqx.LIZLLL("HomeSideBarEntranceLogicContainerComponent", StringBuilderCache.release(sb));
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity2 = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C0XT3.class, this, activity2);
    }

    @Override // X.C0XT3
    public final HomeSideBarEntranceLogicManager I31(String from) {
        Integer numValueOf;
        CommonPageFragment commonPageFragment;
        Integer numValueOf2;
        Integer numValueOf3;
        Intrinsics.checkNotNullParameter(from, "from");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBridge, from: ");
        sb.append(from);
        c1bqx.LIZLLL("HomeSideBarEntranceLogicContainerComponent", StringBuilderCache.release(sb));
        if (this.a == null) {
            Integer numValueOf4 = null;
            if (this.b) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fragment is destoryed, return null. from: ");
                sb2.append(from);
                sb2.append(", fragment: ");
                Fragment fragment = getFragment();
                if (fragment != null) {
                    numValueOf2 = Integer.valueOf(fragment.hashCode());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                sb2.append(", acitivty: ");
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    numValueOf3 = Integer.valueOf(activity.hashCode());
                } else {
                    numValueOf3 = null;
                }
                sb2.append(numValueOf3);
                sb2.append(' ');
                c1bqx.LIZ("HomeSideBarEntranceLogicContainerComponent", StringBuilderCache.release(sb2));
                return null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initLogic by ");
            sb3.append(from);
            sb3.append(", fragment: ");
            Fragment fragment2 = getFragment();
            if (fragment2 != null) {
                numValueOf = Integer.valueOf(fragment2.hashCode());
            } else {
                numValueOf = null;
            }
            sb3.append(numValueOf);
            sb3.append(", activity: ");
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                numValueOf4 = Integer.valueOf(activity2.hashCode());
            }
            sb3.append(numValueOf4);
            sb3.append(' ');
            c1bqx.LIZLLL("HomeSideBarEntranceLogicContainerComponent", StringBuilderCache.release(sb3));
            Fragment fragment3 = getFragment();
            if ((fragment3 instanceof CommonPageFragment) && (commonPageFragment = (CommonPageFragment) fragment3) != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("initLogic by ");
                sb4.append(from);
                c1bqx.LIZLLL("HomeSideBarEntranceLogicContainerComponent", StringBuilderCache.release(sb4));
                this.a = new HomeSideBarEntranceLogicManager(commonPageFragment);
            }
        }
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Integer numValueOf;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C0XT3.class, this);
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy, fragment: ");
            Fragment fragment = getFragment();
            Integer numValueOf2 = null;
            if (fragment != null) {
                numValueOf = Integer.valueOf(fragment.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", activity: ");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                numValueOf2 = Integer.valueOf(activity.hashCode());
            }
            sb.append(numValueOf2);
            sb.append(' ');
            c1bqx.LIZLLL("HomeSideBarEntranceLogicContainerComponent", StringBuilderCache.release(sb));
            this.b = true;
        }
    }
}
