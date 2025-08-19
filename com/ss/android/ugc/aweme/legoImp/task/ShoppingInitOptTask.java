package com.ss.android.ugc.aweme.legoImp.task;

import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes.dex */
public final class ShoppingInitOptTask extends BaseShoppingInitTask {
    @Override // com.ss.android.ugc.aweme.legoImp.task.BaseShoppingInitTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "shop_init";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.BaseShoppingInitTask, com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }
}
