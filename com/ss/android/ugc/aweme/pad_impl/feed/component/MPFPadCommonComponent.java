package com.ss.android.ugc.aweme.pad_impl.feed.component;

import X.C039G;
import X.C0O4K;
import X.C847103Co;
import android.os.Bundle;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes12.dex */
public final class MPFPadCommonComponent extends BaseComponent<C847103Co> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CONFIGURATION_CHANGED, false, "onConfigurationChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPadCommonComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        IPadCommonService iPadCommonServiceLIZJ;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ()) != null) {
            iPadCommonServiceLIZJ.executeOperationInPadMode(AFLambdaS344S0000000_46.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        }
    }
}
