package com.bytedance.bdp.app.onecard.card;

import android.content.Context;

/* loaded from: classes29.dex */
public final class OneCard {
    public static final OneCard INSTANCE = new OneCard();

    public final BdpCard createCard(Context context) {
        return new BdpOneCard(context);
    }
}
