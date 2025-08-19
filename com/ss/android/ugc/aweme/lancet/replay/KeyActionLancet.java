package com.ss.android.ugc.aweme.lancet.replay;

import X.C0XNK;
import android.view.KeyEvent;
import kotlin.jvm.internal.Intrinsics;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public final class KeyActionLancet {
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        String string;
        Object objCall = Origin.call();
        Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) objCall).booleanValue();
        if (zBooleanValue) {
            C0XNK c0xnk = C0XNK.LJII;
            String[] strArr = new String[2];
            strArr[0] = String.valueOf(i);
            if (keyEvent != null) {
                string = keyEvent.toString();
            } else {
                string = null;
            }
            strArr[1] = string;
            c0xnk.LJIILIIL("onKeyDown", false, strArr);
        }
        return zBooleanValue;
    }
}
