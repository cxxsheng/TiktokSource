package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component;

import X.C0MAS;
import X.C2375609Cl;
import X.InterfaceC20710615uH;
import X.InterfaceC568220MAf;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;

/* loaded from: classes6.dex */
public final class TeenDownloadActionPerformComponent extends TeenBaseFragmentComponent implements InterfaceC568220MAf, InterfaceC20710615uH {
    public final Lazy b = LLII(C2375609Cl.class);
    public final Lazy c = UiExtKt.LJJI(new ALambdaS844S0100000_13(this, 698));

    public final C2375609Cl LLIIZ() {
        return (C2375609Cl) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C2375609Cl c2375609ClLLIIZ = LLIIZ();
        if (c2375609ClLLIIZ != null) {
            LLIILZL(c2375609ClLLIIZ.b, new ALambdaS897S0100000_13(this, 649));
        }
    }

    @Override // X.InterfaceC20702915t2
    public final void onDownloadFailure() {
        MutableLiveData<C0MAS<Aweme>> mutableLiveData;
        Aweme awemeYk1;
        C2375609Cl c2375609ClLLIIZ = LLIIZ();
        if (c2375609ClLLIIZ != null && (mutableLiveData = c2375609ClLLIIZ.a) != null) {
            C2375609Cl c2375609ClLLIIZ2 = LLIIZ();
            if (c2375609ClLLIIZ2 != null) {
                awemeYk1 = c2375609ClLLIIZ2.Yk1();
            } else {
                awemeYk1 = null;
            }
            mutableLiveData.setValue(new C0MAS<>(awemeYk1, (Integer) (-2), 4));
        }
    }

    @Override // X.InterfaceC20710615uH
    public final void onDownloadStart() {
        MutableLiveData<C0MAS<Aweme>> mutableLiveData;
        Aweme awemeYk1;
        C2375609Cl c2375609ClLLIIZ = LLIIZ();
        if (c2375609ClLLIIZ != null && (mutableLiveData = c2375609ClLLIIZ.a) != null) {
            C2375609Cl c2375609ClLLIIZ2 = LLIIZ();
            if (c2375609ClLLIIZ2 != null) {
                awemeYk1 = c2375609ClLLIIZ2.Yk1();
            } else {
                awemeYk1 = null;
            }
            mutableLiveData.setValue(new C0MAS<>(awemeYk1, (Integer) 1, (Integer) 0));
        }
    }

    @Override // X.InterfaceC20702915t2
    public final void onDownloadProgress(int i, long j) {
        MutableLiveData<C0MAS<Aweme>> mutableLiveData;
        Aweme awemeYk1;
        C2375609Cl c2375609ClLLIIZ = LLIIZ();
        if (c2375609ClLLIIZ != null && (mutableLiveData = c2375609ClLLIIZ.a) != null) {
            C2375609Cl c2375609ClLLIIZ2 = LLIIZ();
            if (c2375609ClLLIIZ2 != null) {
                awemeYk1 = c2375609ClLLIIZ2.Yk1();
            } else {
                awemeYk1 = null;
            }
            mutableLiveData.setValue(new C0MAS<>(awemeYk1, (Integer) 1, Integer.valueOf(i)));
        }
    }

    @Override // X.InterfaceC20702915t2
    public final void onDownloadSuccess(String str, Boolean bool) {
        MutableLiveData<C0MAS<Aweme>> mutableLiveData;
        Aweme awemeYk1;
        C2375609Cl c2375609ClLLIIZ = LLIIZ();
        if (c2375609ClLLIIZ != null && (mutableLiveData = c2375609ClLLIIZ.a) != null) {
            C2375609Cl c2375609ClLLIIZ2 = LLIIZ();
            if (c2375609ClLLIIZ2 != null) {
                awemeYk1 = c2375609ClLLIIZ2.Yk1();
            } else {
                awemeYk1 = null;
            }
            mutableLiveData.setValue(new C0MAS<>(awemeYk1, (Integer) 0, 4));
        }
    }
}
