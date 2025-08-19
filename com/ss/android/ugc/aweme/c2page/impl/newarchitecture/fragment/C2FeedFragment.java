package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.fragment;

import X.C1229680hzn;
import X.C1229730hzs;
import X.C1230080i0R;
import X.C1B8J;
import X.C1BCP;
import X.InterfaceC1231840i3H;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context.C2StateContextImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes20.dex */
public final class C2FeedFragment extends Fragment implements SceneInterface {
    public C2ComposerImpl c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 33));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/c2page/impl/newarchitecture/fragment/C2FeedFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "C2FeedFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C2ComposerImpl c2ComposerImpl = this.c;
        if (c2ComposerImpl != null) {
            c2ComposerImpl.onDestroyView();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        uV(false);
        Iterator it = ((List) this.d.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1231840i3H) it.next()).LJIIIIZZ(1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        uV(true);
        Iterator it = ((List) this.d.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1231840i3H) it.next()).LJIIJ(1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C2ComposerImpl c2ComposerImpl = this.c;
        if (c2ComposerImpl != null) {
            C1BCP c1bcp = new C1BCP((String) null, (String) null, (String) null, 15);
            if (c2ComposerImpl.i.LIZJ.c) {
                c2ComposerImpl.M70(new C1229730hzs(c1bcp), IDispatcher.EventType.STICKY_CONSUMED_REPEAT);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C2ComposerImpl c2ComposerImpl = this.c;
        if (c2ComposerImpl != null) {
            C1230080i0R c1230080i0R = new C1230080i0R(null, 3);
            if (c2ComposerImpl.i.LIZJ.c) {
                c2ComposerImpl.M70(new C1229680hzn(c1230080i0R), IDispatcher.EventType.NONE);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        C2ComposerImpl c2ComposerImpl = this.c;
        if (c2ComposerImpl != null) {
            c2ComposerImpl.LIZ(context);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C2ComposerImpl c2ComposerImpl = this.c;
        if (c2ComposerImpl != null) {
            c2ComposerImpl.setUserVisibleHint(z);
        }
    }

    public final void uV(boolean z) {
        MutableStateFlow<Boolean> mutableStateFlow;
        C2ComposerImpl c2ComposerImpl = this.c;
        C2StateContextImpl c2StateContextImpl = null;
        if (c2ComposerImpl != null) {
            c2StateContextImpl = c2ComposerImpl.f8802m;
        }
        if ((c2StateContextImpl instanceof C2StateContextImpl) && c2StateContextImpl != null && (mutableStateFlow = c2StateContextImpl.LIZLLL) != null) {
            mutableStateFlow.setValue(Boolean.valueOf(z));
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C2ComposerImpl c2ComposerImpl = this.c;
        if (c2ComposerImpl != null) {
            Iterator it = ((ArrayList) c2ComposerImpl.n).iterator();
            while (it.hasNext()) {
                ((C1B8J) it.next()).LJIILL(newConfig);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2ComposerImpl c2ComposerImpl = this.c;
        if (c2ComposerImpl != null) {
            c2ComposerImpl.onViewCreated(view, bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C2ComposerImpl c2ComposerImpl = this.c;
        if (c2ComposerImpl != null) {
            return c2ComposerImpl.onCreateView(inflater, viewGroup, bundle);
        }
        return null;
    }
}
