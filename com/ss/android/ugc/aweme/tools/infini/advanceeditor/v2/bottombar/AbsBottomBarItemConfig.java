package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar;

import X.C0SPE;
import X.C1395270mIs;
import X.InterfaceC680210QfQ;
import X.InterfaceC724950SPa;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class AbsBottomBarItemConfig implements InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f13137m = 0;
    public boolean a;
    public boolean b;
    public BottomBarManager c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    public void LJI() {
    }

    public abstract String LJIIIIZZ();

    public int LJIIIZ() {
        return 1;
    }

    public abstract int LJIIJ();

    public abstract BottomBarLocalPosition LJIIJJI();

    public String LJIIL() {
        return "";
    }

    public abstract String LJIILIIL();

    public boolean LJIILJJIL() {
        return false;
    }

    public abstract boolean LJIILL();

    public void onClick(View view) {
    }

    public final C0SPE LIZIZ() {
        return (C0SPE) this.i.getValue();
    }

    public final InterfaceC724950SPa LIZJ() {
        return (InterfaceC724950SPa) this.h.getValue();
    }

    public final CreationData LIZLLL() {
        return (CreationData) this.k.getValue();
    }

    public final FragmentActivity LJ() {
        return (FragmentActivity) this.f.getValue();
    }

    public final ADVEditorLegacyApi LJFF() {
        return (ADVEditorLegacyApi) this.g.getValue();
    }

    public final void LJII() {
        BottomBarManager bottomBarManager = this.c;
        if (bottomBarManager != null) {
            C1395270mIs.LIZLLL(1L, new ALambdaS542S0200000_17(bottomBarManager, this, 45));
        }
    }

    public final int hashCode() {
        return LJIIJJI().hashCode() + LJIIJ() + LJIILIIL().hashCode() + LJIIIIZZ().hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarItemConfig: id:");
        sb.append(LJIIJJI().getConfigName());
        sb.append(", icon:");
        sb.append(LJIIJ());
        sb.append(", title:");
        sb.append(LJIILIIL());
        sb.append(", state:");
        sb.append(this.e.getValue());
        return StringBuilderCache.release(sb);
    }

    public AbsBottomBarItemConfig() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 384));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 385));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 382));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 380));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 379));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 383));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 381));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof AbsBottomBarItemConfig)) {
            return false;
        }
        AbsBottomBarItemConfig absBottomBarItemConfig = (AbsBottomBarItemConfig) obj;
        if (!Intrinsics.areEqual(LJIIJJI().getConfigName(), absBottomBarItemConfig.LJIIJJI().getConfigName()) || !Intrinsics.areEqual(LJIILIIL(), absBottomBarItemConfig.LJIILIIL())) {
            return false;
        }
        return true;
    }

    public final void LIZ(int i, boolean z) {
        Integer value = this.d.getValue();
        if (value != null && value.intValue() == i) {
            return;
        }
        this.d.setValue(Integer.valueOf(i));
        if (z) {
            LJII();
        }
    }
}
