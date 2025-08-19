package com.ss.android.ugc.aweme.closefriends;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS832S0100000_1;

/* loaded from: classes12.dex */
public final class MACloseFriendsComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MACloseFriendsComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(this, BuildConfig.VERSION_CODE);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZJ("close_friends_component", aLambdaS832S0100000_1, false);
        }
    }
}
