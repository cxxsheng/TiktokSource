package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.AbstractC21647719h2;
import X.C039G;
import X.C03OI;
import X.C0M4G;
import X.C0O4K;
import X.C21626919dg;
import X.C565630M0g;
import X.C788130Up6;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MAFloatWindowAdaptationComponent extends BaseComponent<ViewModel> implements C03OI {
    public static final /* synthetic */ Collection b;
    public boolean a;

    static {
        ArrayList arrayList = new ArrayList(3);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, State.ON_PAUSE, false, "onPause"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAFloatWindowAdaptationComponent";
    }

    @Override // X.C03OI
    public final boolean N61(boolean z) {
        boolean z2;
        boolean z3;
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        C21626919dg c21626919dgLIZ = C0M4G.LIZ(getActivity());
        if (c21626919dgLIZ == null) {
            return false;
        }
        String str = abstractC21647719h2LIZ.j;
        String eventType = c21626919dgLIZ.getEventType();
        if (abstractC21647719h2LIZ.isCurrentPager("page_feed") && (this.a || !z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (Intrinsics.areEqual("FAMILIAR", str) || Intrinsics.areEqual("FRIENDS", str) || (Intrinsics.areEqual("HOME", str) && (Intrinsics.areEqual("homepage_hot", eventType) || Intrinsics.areEqual("homepage_follow", eventType) || Intrinsics.areEqual("homepage_familiar", eventType)))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || !z3) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C03OI.class, this, activity);
            return;
        }
        if (i == 102) {
            this.a = true;
        } else if (i == 103) {
            this.a = false;
        }
    }
}
