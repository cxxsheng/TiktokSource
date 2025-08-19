package com.ss.android.ugc.aweme.setting.model;

import X.InterfaceC1094210eTI;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class WebShareModeOrder implements Comparator<InterfaceC1094210eTI> {
    public final List<WebShareMode> shareModes;

    public WebShareModeOrder(List<WebShareMode> list) {
        this.shareModes = list;
    }

    @Override // java.util.Comparator
    public final int compare(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC1094210eTI interfaceC1094210eTI2) {
        boolean z;
        int iIntValue;
        InterfaceC1094210eTI lhs = interfaceC1094210eTI;
        InterfaceC1094210eTI rhs = interfaceC1094210eTI2;
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        List<WebShareMode> list = this.shareModes;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        Iterator<WebShareMode> it = this.shareModes.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZLLL(), lhs.key())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            numValueOf = null;
        }
        int iIntValue2 = 100;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 100;
        }
        Iterator<WebShareMode> it2 = this.shareModes.iterator();
        int i2 = 0;
        while (true) {
            if (it2.hasNext()) {
                if (Intrinsics.areEqual(it2.next().LIZLLL(), rhs.key())) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        Integer numValueOf2 = Integer.valueOf(i2);
        if (numValueOf2.intValue() != -1) {
            iIntValue2 = numValueOf2.intValue();
        }
        return iIntValue - iIntValue2;
    }
}
