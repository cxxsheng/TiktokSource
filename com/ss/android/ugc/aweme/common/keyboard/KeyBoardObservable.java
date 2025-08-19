package com.ss.android.ugc.aweme.common.keyboard;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public class KeyBoardObservable {
    public int LIZ;
    public int LIZIZ;
    public List<KeyBoardObserver> LIZJ;
    public boolean LIZLLL;
    public int LJ = 80;

    public void unRegister(KeyBoardObserver keyBoardObserver) {
        List<KeyBoardObserver> list = this.LIZJ;
        if (list != null) {
            ((ArrayList) list).remove(keyBoardObserver);
        }
    }

    public void register(KeyBoardObserver keyBoardObserver) {
        if (this.LIZJ == null) {
            this.LIZJ = new ArrayList();
        }
        this.LIZJ.add(keyBoardObserver);
    }
}
