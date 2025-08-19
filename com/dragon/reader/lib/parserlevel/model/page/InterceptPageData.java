package com.dragon.reader.lib.parserlevel.model.page;

/* loaded from: classes43.dex */
public abstract class InterceptPageData extends BusinessPage {
    public IDragonPage next;
    public IDragonPage previous;

    public IDragonPage getNext() {
        return this.next;
    }

    public IDragonPage getPrevious() {
        return this.previous;
    }

    public final void LIZJ(IDragonPage iDragonPage) {
        this.next = iDragonPage;
    }

    public final void LIZLLL(IDragonPage iDragonPage) {
        this.previous = iDragonPage;
    }
}
