package com.ss.android.ugc.aweme.feed.pioneer.abs;

import X.C039G;
import X.C0O4J;
import X.C0O4K;
import X.C788130Up6;
import X.C983703mC;
import X.InterfaceC983603mB;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class AbsFollowPageComponent implements C0O4J<FollowPageState> {
    public InterfaceC983603mB<FollowPageState> a;
    public Fragment b;
    public Fragment c;

    public void LJIILL(int i, Bundle bundle, C039G c039g) {
    }

    @Override // X.C0O4J
    public Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return null;
    }

    @Override // X.C0O4J
    public String key() {
        return C983703mC.LIZ(this);
    }

    public final FragmentActivity LJIILIIL() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    @Override // X.C0O4J
    public final void setParent(InterfaceC983603mB<FollowPageState> group) {
        Intrinsics.checkNotNullParameter(group, "group");
        this.a = group;
    }

    public final <T extends IAbility> T LJIIJ(Class<? extends T> clazz) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Fragment fragment2 = this.b;
        if (fragment2 == null || (fragment = this.c) == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        T t2 = (T) C788130Up6.LJFF(clazz, fragment2);
        if (t2 == null) {
            return (T) C788130Up6.LJFF(clazz, fragment);
        }
        return t2;
    }

    public void LJIILJJIL(Fragment fragment, Fragment root) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        this.b = fragment;
        this.c = root;
    }

    @Override // X.C0O4J
    public final /* bridge */ /* synthetic */ void run(int i, FollowPageState followPageState, Bundle bundle, C039G c039g, boolean z) {
        LJIILL(i, bundle, c039g);
    }
}
