package com.minigame.merge.miniapp.scservice.impl;

import X.C0J7A;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.scservice.AbsScCommonService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class ScCommonServiceStub extends AbsScCommonService {
    public final List<C0J7A> a;

    @Override // com.minigame.merge.miniapp.scservice.AbsScCommonService
    public void addVerifiedResultListener(C0J7A c0j7a) {
        ((ArrayList) this.a).add(c0j7a);
    }

    public ScCommonServiceStub(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.a = new ArrayList();
    }

    @Override // com.minigame.merge.miniapp.scservice.AbsScCommonService
    public void onVerifiedResult(boolean z) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((C0J7A) it.next()).LIZ(z);
        }
    }
}
