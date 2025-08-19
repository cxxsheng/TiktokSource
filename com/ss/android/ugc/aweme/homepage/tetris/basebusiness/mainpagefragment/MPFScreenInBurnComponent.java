package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnManageServiceImpl;
import com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnManager;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.ScreenInBurnManageService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes36.dex */
public final class MPFScreenInBurnComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public boolean a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFScreenInBurnComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.1BUL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.a) {
                        return;
                    }
                    ScreenInBurnManager.LIZ();
                    View viewLJIIIIZZ = C2209831BUc.LJIIIIZZ();
                    if (viewLJIIIIZZ != null) {
                        ScreenInBurnManageServiceImpl.LIZLLL().LIZIZ(viewLJIIIIZZ, ScreenInBurnManageService.ShiftLayoutType.BOTTOM);
                    }
                }
            }, "bottom_tab");
        } else if (i == 102) {
            this.a = true;
        }
    }
}
