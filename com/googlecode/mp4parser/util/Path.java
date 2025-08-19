package com.googlecode.mp4parser.util;

import O.O;
import com.GlobalProxyLancet;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.AbstractContainerBox;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes41.dex */
public class Path {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Pattern component = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(....|\\.\\.)(\\[(.*)\\])?");

    public static String createPath(Box box) {
        return createPath(box, "");
    }

    public static boolean isContained(Box box, String str) {
        return getPaths(box, str).contains(box);
    }

    public static <T extends Box> T getPath(Container container, String str) {
        List paths = getPaths(container, str, true);
        if (paths.isEmpty()) {
            return null;
        }
        return (T) paths.get(0);
    }

    public static <T extends Box> T getPath(Box box, String str) {
        List paths = getPaths(box, str, true);
        if (paths.isEmpty()) {
            return null;
        }
        return (T) paths.get(0);
    }

    public static <T extends Box> List<T> getPaths(Container container, String str) {
        return getPaths(container, str, false);
    }

    public static String createPath(Box box, String str) {
        Container parent = box.getParent();
        int i = 0;
        for (Box box2 : parent.getBoxes()) {
            if (box2.getType().equals(box.getType())) {
                if (box2 == box) {
                    break;
                }
                i++;
            }
        }
        String strC = O.C(String.valueOf(String.format("/%s[%d]", box.getType(), Integer.valueOf(i))), str);
        if (parent instanceof Box) {
            return createPath((Box) parent, strC);
        }
        return strC;
    }

    public static <T extends Box> T getPath(AbstractContainerBox abstractContainerBox, String str) {
        List paths = getPaths(abstractContainerBox, str, true);
        if (paths.isEmpty()) {
            return null;
        }
        return (T) paths.get(0);
    }

    public static <T extends Box> List<T> getPaths(Box box, String str) {
        return getPaths(box, str, false);
    }

    public static <T extends Box> List<T> getPaths(Box box, String str, boolean z) {
        return getPaths((Object) box, str, z);
    }

    public static <T extends Box> List<T> getPaths(Container container, String str, boolean z) {
        return getPaths((Object) container, str, z);
    }

    public static <T extends Box> List<T> getPaths(AbstractContainerBox abstractContainerBox, String str, boolean z) {
        return getPaths((Object) abstractContainerBox, str, z);
    }

    public static <T extends Box> List<T> getPaths(Object obj, String str, boolean z) throws NumberFormatException {
        String strSubstring;
        int i;
        if (str.startsWith("/")) {
            str = str.substring(1);
            while (obj instanceof Box) {
                obj = ((Box) obj).getParent();
            }
        }
        if (str.length() == 0) {
            if (obj instanceof Box) {
                return Collections.singletonList(obj);
            }
            throw new RuntimeException("Result of path expression seems to be the root container. This is not allowed!");
        }
        int i2 = 0;
        if (str.contains("/")) {
            strSubstring = str.substring(str.indexOf(47) + 1);
            str = str.substring(0, str.indexOf(47));
        } else {
            strSubstring = "";
        }
        Matcher matcher = component.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            if ("..".equals(strGroup)) {
                if (obj instanceof Box) {
                    return getPaths(((Box) obj).getParent(), strSubstring, z);
                }
                return Collections.emptyList();
            }
            if (obj instanceof Container) {
                if (matcher.group(2) != null) {
                    i = Integer.parseInt(matcher.group(3));
                } else {
                    i = -1;
                }
                LinkedList linkedList = new LinkedList();
                for (Box box : ((Container) obj).getBoxes()) {
                    if (box.getType().matches(strGroup)) {
                        if (i == -1 || i == i2) {
                            linkedList.addAll(getPaths(box, strSubstring, z));
                        }
                        i2++;
                    }
                    if (z || i >= 0) {
                        if (!linkedList.isEmpty()) {
                            return linkedList;
                        }
                    }
                }
                return linkedList;
            }
            return Collections.emptyList();
        }
        throw new RuntimeException(String.valueOf(str).concat(" is invalid path."));
    }
}
