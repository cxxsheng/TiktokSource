package com.xiaomi.camera.sdk;

import android.os.Build;

/* loaded from: classes30.dex */
public class MultiCameraCapabilities {
    public static int getMultiCameraOperation() {
        String str = Build.DEVICE;
        if ("cas,cygnus,divine,lepus,mars,mercury,odin,star,zeus".contains(str)) {
            return 3;
        }
        if ("lmi,apollo,cezanne,cmi,courbet,cupid,gauguin,haydn,hyacinth,karna,lisa,lyn,mona,monet,renoir,succulent,sweet,sweet_pro,thyme,umi,vayu,venus,vili".contains(str)) {
            return 2;
        }
        return 1;
    }
}
