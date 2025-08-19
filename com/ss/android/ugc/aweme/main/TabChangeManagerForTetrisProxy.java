package com.ss.android.ugc.aweme.main;

import X.C1303790jvK;
import X.C1BQJ;
import X.C2209221BRt;
import X.C2209431BSo;
import X.InterfaceC2209471BSs;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.tetris.page.manager.ObserveManager;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS129S1000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TabChangeManagerForTetrisProxy extends C1303790jvK implements C1BQJ {
    public final C2209221BRt h;
    public final List<WeakReference<C2209431BSo>> i;

    @Override // X.C1BUZ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        ((ArrayList) this.i).clear();
    }

    @Override // X.InterfaceC2209661BTl
    public final Fragment getCurFragment() {
        return this.h.d.LIZ("page_feed");
    }

    @Override // X.InterfaceC2209661BTl
    public final String sc() {
        String strLIZJ = this.h.d.LIZJ("page_feed");
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    @Override // X.InterfaceC2209661BTl
    public final void onDestroyView() {
        if (SettingsManager.getInstance().getBooleanValue("fix_home_feed_play_pause", true)) {
            this.g = false;
        }
    }

    @Override // X.InterfaceC2209661BTl
    public final void lR0(Bundle bundle) {
        this.f = bundle;
    }

    @Override // X.InterfaceC2209661BTl
    public final Fragment F3(String str) {
        return cQ0(str);
    }

    public TabChangeManagerForTetrisProxy(C2209221BRt tetrisPage) {
        Intrinsics.checkNotNullParameter(tetrisPage, "tetrisPage");
        this.h = tetrisPage;
        this.i = new ArrayList();
    }

    @Override // X.InterfaceC2209661BTl
    public final Fragment cQ0(String str) {
        boolean z;
        Integer numLJFF;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (numLJFF = this.h.d.LJFF(str)) == null) {
            return null;
        }
        return this.h.d.LJ(numLJFF.intValue(), "page_feed");
    }

    @Override // X.InterfaceC2209661BTl
    public final void x7(InterfaceC2209471BSs listener) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (listener instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) listener;
        } else {
            lifecycleOwner = null;
        }
        C2209431BSo c2209431BSo = new C2209431BSo(listener);
        this.h.c.LIZLLL(lifecycleOwner, c2209431BSo, "page_feed", false);
        ((ArrayList) this.i).add(new WeakReference(c2209431BSo));
    }

    @Override // X.InterfaceC2209661BTl
    public final void Wh(InterfaceC2209471BSs listener) {
        InterfaceC2209471BSs interfaceC2209471BSs;
        Reference reference;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((ArrayList) this.i).iterator();
        do {
            interfaceC2209471BSs = null;
            if (it.hasNext()) {
                reference = (Reference) it.next();
                C2209431BSo c2209431BSo = (C2209431BSo) reference.get();
                if (c2209431BSo != null) {
                    interfaceC2209471BSs = c2209431BSo.a;
                }
            } else {
                return;
            }
        } while (!Intrinsics.areEqual(interfaceC2209471BSs, listener));
        ObserveManager observeManager = this.h.c;
        Object obj = reference.get();
        Intrinsics.checkNotNull(obj);
        observeManager.LJ("page_feed", (Observer) obj);
        ((ArrayList) this.i).remove(reference);
    }

    @Override // X.C1BUZ
    public final void Yk1(String tag, boolean z, int i, boolean z2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("isForcedRefreshView", z);
        bundle2.putBoolean("isInit", z2);
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        this.g = this.h.e.LIZJ(tag, bundle2, new ALambdaS129S1000000_36(tag, 7));
    }
}
