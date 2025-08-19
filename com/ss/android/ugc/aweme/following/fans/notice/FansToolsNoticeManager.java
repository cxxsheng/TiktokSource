package com.ss.android.ugc.aweme.following.fans.notice;

import X.InterfaceC1299760jop;
import com.ss.android.ugc.aweme.following.fans.FansToolsNoticeEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FansToolsNoticeManager implements InterfaceC1299760jop {
    public static final Lazy LIZ;

    static {
        FansToolsNoticeManager fansToolsNoticeManager = new FansToolsNoticeManager();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(340));
        LIZ = lazy;
        ((List) lazy.getValue()).add(new FansToolsEntryNoticeManager(FansToolsNoticeEntry.RELATION_FOLLOW_LIST, fansToolsNoticeManager));
        ((List) lazy.getValue()).add(new FansToolsEntryNoticeManager(FansToolsNoticeEntry.IM_FOLLOWER_MESSAGE, fansToolsNoticeManager));
    }

    @Override // X.InterfaceC1299760jop
    public final void LIZ(FansToolsNoticeEntry source) {
        Intrinsics.checkNotNullParameter(source, "source");
        List list = (List) LIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FansToolsEntryNoticeManager) obj).LIZ != source) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((FansToolsEntryNoticeManager) it.next()).LIZ(source);
        }
    }
}
