package com.ss.android.ugc.aweme.tools.external.ma;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IInitTaskService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class MACameraComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_STOP, false, "onStop"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MACameraComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        IExternalService orNull;
        IInitTaskService iInitTaskServiceInitService;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(this, 234);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZ("camera_component", aLambdaS858S0100000_27);
            return;
        }
        if (i == 102 && (orNull = IExternalService.Companion.getOrNull()) != null && (iInitTaskServiceInitService = orNull.initService()) != null) {
            iInitTaskServiceInitService.avCameraInitManagerInit(0, true, false);
        }
    }
}
