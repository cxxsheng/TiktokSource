package com.ss.android.ugc.aweme.share.component;

import X.C039G;
import X.C0O4K;
import X.C997103oM;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;

/* loaded from: classes36.dex */
public final class MAShareComponent extends BaseComponent<ViewModel> {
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
        return "MAShareComponent";
    }

    public static void LLFZ(ICommandService iCommandService, String str) {
        HashMap map = new HashMap();
        map.put("stage", MiPushClient.COMMAND_REGISTER);
        map.put("time", Long.valueOf(System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ));
        map.put("type", str);
        iCommandService.LJJII(map);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            ICommandService iCommandServiceLIZJ = CommandServiceImpl.LIZJ();
            iCommandServiceLIZJ.setIsCanShow(true);
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS565S0200000_40 aLambdaS565S0200000_40 = new ALambdaS565S0200000_40(this, iCommandServiceLIZJ, 24);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZJ("share_component", aLambdaS565S0200000_40, true);
            TetrisExecutor.LIZJ("share_component", new ALambdaS871S0100000_40(this, 251), true);
        }
    }
}
