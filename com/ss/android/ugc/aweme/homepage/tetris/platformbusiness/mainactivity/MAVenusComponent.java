package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.InterfaceC21634319es;
import android.content.Intent;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MAVenusComponent extends BaseComponent<ViewModel> implements InterfaceC21634319es {
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAVenusComponent";
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return false;
    }
}
