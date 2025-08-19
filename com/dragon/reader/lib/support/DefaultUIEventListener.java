package com.dragon.reader.lib.support;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IUIEventListener;
import com.dragon.reader.lib.pager.PagerClickArgs;

/* loaded from: classes43.dex */
public class DefaultUIEventListener implements IUIEventListener {
    public ReaderClient a;

    @Override // com.dragon.reader.lib.interfaces.IUIEventListener
    public void LIZ() {
    }

    @Override // com.dragon.reader.lib.interfaces.IUIEventListener
    public void LIZIZ() {
    }

    @Override // com.dragon.reader.lib.interfaces.IUIEventListener
    public void LIZJ() {
    }

    @Override // com.dragon.reader.lib.interfaces.IUIEventListener
    public boolean LIZLLL(PagerClickArgs pagerClickArgs) {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IUIEventListener
    public void LJ() {
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        this.a = null;
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        this.a = readerClient;
    }
}
