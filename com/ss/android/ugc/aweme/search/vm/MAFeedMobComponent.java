package com.ss.android.ugc.aweme.search.vm;

import X.C039G;
import X.C0O4K;
import X.C848803Df;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MAFeedMobComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public boolean a = true;

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAFeedMobComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && this.a) {
            this.a = false;
            C848803Df.LIZ = SystemClock.uptimeMillis();
        }
    }
}
