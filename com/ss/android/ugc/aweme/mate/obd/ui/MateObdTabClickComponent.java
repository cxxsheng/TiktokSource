package com.ss.android.ugc.aweme.mate.obd.ui;

import X.AbstractC21633419ej;
import X.C039G;
import X.C0O4K;
import X.C19389610mh;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MateObdTabClickComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 340));

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MateObdTabClickComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Fragment fragment;
        Fragment fragmentYk1;
        MateObdOnePageFragment mateObdOnePageFragment;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (fragment = getFragment()) != null) {
            String string = null;
            if (bundle != null) {
                string = bundle.getString("bottomTabName");
            }
            String str = ((AbstractC21633419ej) this.a.getValue()).j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBottomTabClick: currentBottomTabName: ");
            sb.append(str);
            sb.append(", bottomTabName: ");
            sb.append(string);
            sb.append(", fragment:");
            sb.append(fragment);
            C19389610mh.LIZ(StringBuilderCache.release(sb));
            if (Intrinsics.areEqual("FAMILIAR", str) && Intrinsics.areEqual("FAMILIAR", string) && (fragmentYk1 = ((AbstractC21633419ej) this.a.getValue()).Yk1()) != null && fragmentYk1.isAdded()) {
                Fragment fragmentFindFragmentByTag = fragmentYk1.getChildFragmentManager().findFragmentByTag("MateObdNormalFragment");
                if ((fragmentFindFragmentByTag instanceof MateObdOnePageFragment) && (mateObdOnePageFragment = (MateObdOnePageFragment) fragmentFindFragmentByTag) != null) {
                    C19389610mh.LIZ("onBottomTabClick: findObdPage, do exit anim");
                    mateObdOnePageFragment.uV();
                }
            }
        }
    }
}
