package com.ss.ugc.aweme.large_font_mode_impl.service;

import X.C039G;
import X.C0O4K;
import X.C20643815jV;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MAFontSwitchComponent extends BaseComponent<ViewModel> {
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
        return "MAFontSwitchComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            ILargeFontModeService iLargeFontModeService = C20643815jV.LIZ;
            FragmentActivity mainActivity = getActivity();
            Intrinsics.checkNotNullParameter(mainActivity, "mainActivity");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMainActivityCreate, isHotSwitching = ");
            sb.append(C20643815jV.LIZLLL);
            ALog.i("FontModeHotSwitchManager", StringBuilderCache.release(sb));
            C20643815jV.LIZ();
        }
    }
}
