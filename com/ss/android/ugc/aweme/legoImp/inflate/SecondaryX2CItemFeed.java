package com.ss.android.ugc.aweme.legoImp.inflate;

import android.content.Context;
import android.view.View;

/* loaded from: classes21.dex */
public class SecondaryX2CItemFeed extends X2CItemFeed {
    public static int d;
    public boolean c;

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed, com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "SecondaryX2CItemFeed";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed, com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate, com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final View getView(Context context, int i) {
        if (this.c) {
            return null;
        }
        this.c = true;
        return super.getView(context, i);
    }
}
