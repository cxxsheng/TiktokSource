package com.ss.android.ugc.aweme.o.oseekbar.mob;

import X.AbstractC20793016Ib;
import com.ss.android.ugc.aweme.o.oseekbar.mob.BaseOSeekbarEvent;
import java.util.HashMap;

/* loaded from: classes24.dex */
public class BaseOSeekbarEvent<T extends BaseOSeekbarEvent<T>> extends AbstractC20793016Ib<T> {
    public final HashMap<String, String> LJIJJ;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
    }

    public BaseOSeekbarEvent() {
        super("click_progress_bar");
        this.LJIJJ = new HashMap<>();
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        super.LJIJ();
        ((HashMap) this.LJIILIIL).putAll(this.LJIJJ);
    }
}
