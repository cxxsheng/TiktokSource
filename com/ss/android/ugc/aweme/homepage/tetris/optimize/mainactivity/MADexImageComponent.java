package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C039G;
import X.C0O4K;
import Y.AConsumerS89S0100000_1;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;

/* loaded from: classes12.dex */
public final class MADexImageComponent extends BaseComponent<ViewModel> {
    public static boolean a;
    public static final /* synthetic */ Collection b;

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_PAUSE, false, "beforeSuperOnPause"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MADexImageComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && !a) {
            a = true;
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(303), 15));
        }
    }
}
