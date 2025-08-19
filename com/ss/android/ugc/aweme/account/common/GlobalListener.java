package com.ss.android.ugc.aweme.account.common;

import X.C0VI1;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes13.dex */
public final class GlobalListener {
    public static final List<C0VI1> LIZ = new CopyOnWriteArrayList();

    public static void LIZ(int i) {
        Iterator it = ((CopyOnWriteArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((C0VI1) it.next()).LLLLZIL(i);
        }
    }
}
