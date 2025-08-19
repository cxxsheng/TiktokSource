package com.ss.android.ugc.aweme.lancet;

import X.C0W6Z;
import X.C1275970jCS;
import X.C822170W6y;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class ResourcesLancet {
    public static Resources getSystem() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Resources) Origin.call();
        }
        Resources resources = (Resources) Origin.call();
        C1275970jCS.LIZIZ(null, resources);
        return resources;
    }

    public int getIdentifier(String str, String str2, String str3) {
        AssetManager assets;
        C0W6Z c0w6zLIZ = null;
        boolean z = false;
        if (C822170W6y.LIZJ && (c0w6zLIZ = C822170W6y.LIZ(str, str3)) != null) {
            if (c0w6zLIZ.LIZ) {
                return c0w6zLIZ.LIZIZ;
            }
            z = true;
        }
        Resources resources = (Resources) This.get();
        if (resources != null && (assets = resources.getAssets()) != null && C822170W6y.LIZ) {
            if (str != null) {
                int iLIZIZ = C822170W6y.LIZIZ(assets, str, str2, str3);
                if (C822170W6y.LIZ) {
                    if (z) {
                        c0w6zLIZ.LIZ(iLIZIZ);
                    }
                    return iLIZIZ;
                }
            } else {
                throw new NullPointerException("name is null");
            }
        }
        int iIntValue = ((Integer) Origin.call()).intValue();
        if (z) {
            c0w6zLIZ.LIZ(iIntValue);
        }
        return iIntValue;
    }
}
