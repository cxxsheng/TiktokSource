package com.ss.android.ugc.aweme.lancet;

import X.InterfaceC2289561Ecp;
import X.InterfaceC2289571Ecq;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class RecyclerViewUtilsKt {
    public static final boolean alreadyInPreBindCache(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Object tag = recyclerView.getTag(2147483395);
        InterfaceC2289571Ecq interfaceC2289571Ecq = null;
        if (tag != null && (tag instanceof InterfaceC2289571Ecq)) {
            interfaceC2289571Ecq = (InterfaceC2289571Ecq) tag;
        }
        if (interfaceC2289571Ecq == null || !interfaceC2289571Ecq.LIZ(i)) {
            return false;
        }
        return true;
    }

    public static final boolean isCardCompatibleWithPrefetch(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Object tag = recyclerView.getTag(2147483396);
        InterfaceC2289561Ecp interfaceC2289561Ecp = null;
        if (tag != null && (tag instanceof InterfaceC2289561Ecp)) {
            interfaceC2289561Ecp = (InterfaceC2289561Ecp) tag;
        }
        boolean z = false;
        if (interfaceC2289561Ecp != null && !interfaceC2289561Ecp.LIZIZ(i)) {
            z = true;
        }
        return true ^ z;
    }
}
