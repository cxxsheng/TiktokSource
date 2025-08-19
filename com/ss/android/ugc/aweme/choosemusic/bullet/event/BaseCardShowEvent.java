package com.ss.android.ugc.aweme.choosemusic.bullet.event;

import X.AbstractC20793016Ib;
import com.ss.android.ugc.aweme.choosemusic.bullet.event.BaseCardShowEvent;

/* loaded from: classes22.dex */
public abstract class BaseCardShowEvent<T extends BaseCardShowEvent<T>> extends AbstractC20793016Ib<T> {
    public Integer LJIJJ;
    public String LJIJJLI;

    public BaseCardShowEvent() {
        super("search_lynx_card_show");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJ() {
        Integer num = this.LJIJJ;
        if (num != null) {
            LIZLLL("status", String.valueOf(num.intValue()));
        }
        String str = this.LJIJJLI;
        if (str != null) {
            LIZLLL("schema", str);
        }
    }
}
