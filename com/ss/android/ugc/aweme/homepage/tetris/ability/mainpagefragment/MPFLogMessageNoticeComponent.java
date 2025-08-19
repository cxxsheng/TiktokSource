package com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C788130Up6;
import X.C847103Co;
import X.C849103Di;
import X.InterfaceC847403Cr;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class MPFLogMessageNoticeComponent extends BaseComponent<C847103Co> implements InterfaceC847403Cr {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFLogMessageNoticeComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC847403Cr.class, this, activity);
            return;
        }
        if (i == 102) {
            getViewModel().a.observe(getActivity(), new C849103Di(new ALambdaS885S0100000_1(this, 182)));
        }
    }
}
