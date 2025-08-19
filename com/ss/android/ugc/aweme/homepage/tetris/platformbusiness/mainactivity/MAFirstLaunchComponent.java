package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C039G;
import X.C039K;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MAFirstLaunchComponent extends BaseComponent<ViewModel> {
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
        return "MAFirstLaunchComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C039K.LIZ.getClass();
            Keva keva = C039K.LIZIZ;
            if (keva.getBoolean("is_first_launch", true)) {
                keva.storeBoolean("is_first_launch", false);
                TrackerAttributionWrapper.LIZLLL("first_launch_after_install", "com.ss.android.ugc.aweme.main.privacydialog.FirstLaunchMarker", "com.ss.android.ugc.aweme.main.privacydialog.FirstLaunchMarker", "markFirstLaunch", "()V", "0");
            }
        }
    }
}
