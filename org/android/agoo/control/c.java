package org.android.agoo.control;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;
import java.util.ArrayList;
import java.util.Iterator;
import org.android.agoo.common.MsgDO;

/* loaded from: classes3.dex */
public class c implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AgooFactory a;

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<MsgDO> arrayListB = this.a.messageService.b();
        if (arrayListB != null && arrayListB.size() > 0) {
            ALog.e("AgooFactory", "reportCacheMsg", "size", Integer.valueOf(arrayListB.size()));
            Iterator<MsgDO> it = arrayListB.iterator();
            while (it.hasNext()) {
                MsgDO next = it.next();
                if (next != null) {
                    next.isFromCache = true;
                    this.a.notifyManager.report(next, null);
                }
            }
        }
    }

    public c(AgooFactory agooFactory) {
        this.a = agooFactory;
    }
}
