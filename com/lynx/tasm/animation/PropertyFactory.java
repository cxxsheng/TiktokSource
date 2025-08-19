package com.lynx.tasm.animation;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;

/* loaded from: classes30.dex */
public final class PropertyFactory {
    public static final String propertyToString(int i) {
        if (i != 1) {
            if (i != 2) {
                switch (i) {
                    case 4:
                        return "scaleY";
                    case 8:
                        return "scaleXY";
                    case 16:
                        return "width";
                    case 32:
                        return "height";
                    case 64:
                        return "background-color";
                    case 128:
                        return "visibility";
                    case 256:
                        return "left";
                    case 512:
                        return "top";
                    case 1024:
                        return "right";
                    case 2048:
                        return "bottom";
                    case 4096:
                        return "transform";
                    default:
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported animated property: ");
                        sb.append(i);
                        LLog.DTHROW(new IllegalArgumentException(StringBuilderCache.release(sb)));
                        return "none";
                }
            }
            return "scaleX";
        }
        return "opacity";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int fromPropertyString(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1383228885:
                if (str.equals("bottom")) {
                    return 2048;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    return 1;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    return 32;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    return 2;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    return 4;
                }
                break;
            case 115029:
                if (str.equals("top")) {
                    return 512;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    return 256;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    return 1024;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    return 16;
                }
                break;
            case 605322756:
                if (str.equals("background-color")) {
                    return 64;
                }
                break;
            case 1052666732:
                if (str.equals("transform")) {
                    return 4096;
                }
                break;
            case 1910893003:
                if (str.equals("scaleXY")) {
                    return 8;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    return 128;
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported animated property: ");
        sb.append(str);
        LLog.DTHROW(new IllegalArgumentException(StringBuilderCache.release(sb)));
        return 0;
    }
}
