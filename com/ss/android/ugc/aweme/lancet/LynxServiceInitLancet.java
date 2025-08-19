package com.ss.android.ugc.aweme.lancet;

import com.bytedance.android.anniex.assemble.AnnieX;
import com.ss.android.ugc.aweme.legoImp.task.LynxServiceInitTask;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class LynxServiceInitLancet {
    public void ensureInitializeLynxService() {
        AnnieX.INSTANCE.getClass();
        if (!AnnieX.LIZLLL()) {
            LynxServiceInitTask.Companion.LIZ();
        }
        Origin.callVoid();
    }

    public void load(String str) {
        LocalTest.get().showHybridKitOfflineMsg();
        Origin.callVoid();
    }
}
