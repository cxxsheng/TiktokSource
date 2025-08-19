package com.ss.android.ugc.aweme.homepage.edit.pintop.ui;

import X.InterfaceC1223740hqD;
import android.content.res.Configuration;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class AbsPinTopUI {
    public final FragmentActivity LIZ;
    public final List<InterfaceC1223740hqD> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1223740hqD() { // from class: X.1BYe
        @Override // X.InterfaceC1223740hqD
        public final void onShow() {
            ((DialogShowingManager) this.a.LIZJ.getValue()).setPinTopUiPanelShowing(true);
        }

        @Override // X.InterfaceC1223740hqD
        public final void LJFF(PinTopDismissReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            ((DialogShowingManager) this.a.LIZJ.getValue()).setPinTopUiPanelShowing(false);
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 759));

    public abstract void LIZ(PinTopDismissReason pinTopDismissReason);

    public abstract boolean LIZIZ();

    public void LIZJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    public abstract void LIZLLL();

    public AbsPinTopUI(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
    }
}
