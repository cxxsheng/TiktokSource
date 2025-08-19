package com.ss.android.ugc.aweme.profile.center;

import X.C0XTT;
import X.InterfaceC854850XYq;
import android.view.View;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.Entry;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class AbsBaseEntryItem implements IEntryItem {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 534));
    public User LIZIZ;

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final Entry LIZLLL() {
        IEntryItem iEntryItem = (IEntryItem) this.LIZ.getValue();
        if (iEntryItem != null) {
            return iEntryItem.LIZLLL();
        }
        return null;
    }

    @Override // X.InterfaceC854850XYq
    public final boolean LJ() {
        InterfaceC854850XYq interfaceC854850XYq = (InterfaceC854850XYq) this.LIZ.getValue();
        if (interfaceC854850XYq != null) {
            return interfaceC854850XYq.LJ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final View LIZ(int i) {
        IEntryItem iEntryItem = (IEntryItem) this.LIZ.getValue();
        if (iEntryItem != null) {
            return iEntryItem.LIZ(i);
        }
        return null;
    }

    @Override // X.InterfaceC854850XYq
    public final void LIZJ(C0XTT result) {
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC854850XYq interfaceC854850XYq = (InterfaceC854850XYq) this.LIZ.getValue();
        if (interfaceC854850XYq != null) {
            interfaceC854850XYq.LIZJ(result);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public void LIZIZ(Entry entryInfo, int i, User user) {
        Intrinsics.checkNotNullParameter(entryInfo, "entryInfo");
        this.LIZIZ = user;
        IEntryItem iEntryItem = (IEntryItem) this.LIZ.getValue();
        if (iEntryItem != null) {
            iEntryItem.LIZIZ(entryInfo, i, user);
        }
    }
}
