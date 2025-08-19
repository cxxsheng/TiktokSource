package com.ss.android.ugc.aweme.search.component.keyboard.strategy;

import X.C0K2H;
import X.C1163270gGg;
import X.InterfaceC1162390gFG;
import X.InterfaceC1163310gGk;
import android.view.Window;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class KeyboardModeStrategy implements InterfaceC1162390gFG {
    public static final /* synthetic */ int LIZJ = 0;
    public final SearchComponentContext LIZ;
    public final InterfaceC1163310gGk LIZIZ;

    @Override // X.InterfaceC1162390gFG
    public final void onPause() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onResume() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStart() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStop() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void unBind() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onBind() {
        SearchEnterParam searchEnterParam;
        SearchEnterParam searchEnterParam2 = this.LIZ.LIZIZ().a;
        if (searchEnterParam2 == null || !searchEnterParam2.autoShowKeyboard() || ((searchEnterParam = this.LIZ.LIZIZ().a) != null && searchEnterParam.isPassiveSearch())) {
            LIZ(3);
        } else {
            LIZ(5);
        }
        this.LIZ.LIZJ().yl1().observe(this.LIZ.LIZIZ, new C0K2H(new ALambdaS910S0100000_26(this, 436)));
        this.LIZ.LIZLLL().Yk1().observe(this.LIZ.LIZIZ, new C0K2H(new ALambdaS910S0100000_26(this, 437)));
        ((LiveData) this.LIZ.LIZLLL().i.getValue()).observe(this.LIZ.LIZIZ, new C0K2H(new ALambdaS910S0100000_26(this, 438)));
        ((LiveData) this.LIZ.LIZLLL().g.getValue()).observe(this.LIZ.LIZIZ, new C0K2H(new ALambdaS910S0100000_26(this, 439)));
    }

    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("softInputMode has been set ");
        sb.append(i);
        C1163270gGg.LIZ(StringBuilderCache.release(sb));
        Window window = this.LIZ.LIZ.getWindow();
        if (window != null) {
            window.setSoftInputMode(i);
        }
    }

    public KeyboardModeStrategy(SearchComponentContext context, InterfaceC1163310gGk component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = context;
        this.LIZIZ = component;
    }
}
