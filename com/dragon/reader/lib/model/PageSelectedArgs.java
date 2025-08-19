package com.dragon.reader.lib.model;

import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;

/* loaded from: classes43.dex */
public class PageSelectedArgs {
    public final IDragonPage data;

    public IDragonPage getData() {
        return this.data;
    }

    public PageSelectedArgs(IDragonPage iDragonPage) {
        this.data = iDragonPage;
    }
}
