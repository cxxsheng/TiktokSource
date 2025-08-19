package com.ss.android.ugc.aweme.lancet;

import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class PluginPackageManagerLancet {
    public final byte[] encode() {
        if (This.getField("adapter") == null) {
            return new byte[0];
        }
        return (byte[]) Origin.call();
    }

    public static boolean checkPluginInstalled(String str) {
        return ((Boolean) Origin.call()).booleanValue();
    }
}
