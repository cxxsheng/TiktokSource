package com.ss.android.ugc.aweme.profile.tab;

import X.AbstractC19287710Rc;
import X.C039G;
import X.C0O4J;
import X.C0O4K;
import X.C565660M0j;
import X.C788130Up6;
import X.C983703mC;
import X.InterfaceC2262671DaY;
import X.InterfaceC983603mB;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsTabComponent implements C0O4J<TabPageState> {
    public InterfaceC983603mB<TabPageState> a;
    public Fragment b;
    public Fragment c;
    public InterfaceC2262671DaY d;

    @Override // X.C0O4J
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
    }

    @Override // X.C0O4J
    public Collection<C0O4K<TabPageState>> getComponentMessages() {
        return null;
    }

    @Override // X.C0O4J
    public String key() {
        return C983703mC.LIZ(this);
    }

    public final FragmentActivity LIZLLL() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    public final C565660M0j LJ() {
        AbstractC19287710Rc abstractC19287710Rc;
        Fragment fragment = this.b;
        if (!(fragment instanceof AbstractC19287710Rc) || (abstractC19287710Rc = (AbstractC19287710Rc) fragment) == null) {
            return null;
        }
        return abstractC19287710Rc.qq();
    }

    @Override // X.C0O4J
    public final void setParent(InterfaceC983603mB<TabPageState> group) {
        Intrinsics.checkNotNullParameter(group, "group");
        this.a = group;
    }

    public final <T extends IAbility> T LIZJ(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Fragment fragment = this.c;
        if (fragment == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        return (T) C788130Up6.LJFF(clazz, fragment);
    }

    public void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        this.b = fragment;
        this.c = root;
        this.d = interfaceC2262671DaY;
    }
}
