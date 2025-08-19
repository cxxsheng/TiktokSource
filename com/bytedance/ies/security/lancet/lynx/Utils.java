package com.bytedance.ies.security.lancet.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public class Utils {
    public static List<DescInfo> parseDesc(String str) throws Exception {
        int iIndexOf;
        Map<Character, DescType> descMapping = ParseUtil.INSTANCE.getDescMapping();
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i = 0;
        while (i < length) {
            DescType object = descMapping.get(Character.valueOf(str.charAt(i)));
            if (object != null) {
                String strSubstring = "";
                if (object.equals(DescType.ARRAY)) {
                    iIndexOf = i + 1;
                    if (descMapping.get(Character.valueOf(str.charAt(iIndexOf))) == DescType.valueOf("byte")) {
                        object = DescType.BYTE_ARRAY;
                    }
                } else {
                    if (object.equals(DescType.OBJECT)) {
                        iIndexOf = str.indexOf(59, i);
                        strSubstring = str.substring(i + 1, iIndexOf);
                        object = parseObject(strSubstring);
                    }
                    arrayList.add(new DescInfo(object, strSubstring));
                }
                i = iIndexOf;
                arrayList.add(new DescInfo(object, strSubstring));
            }
            i++;
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static DescType parseObject(String str) throws Exception {
        str.getClass();
        switch (str.hashCode()) {
            case -2083121403:
                if (str.equals("java/lang/String")) {
                    return DescType.STRING;
                }
                break;
            case -1975975136:
                if (str.equals("com/lynx/react/bridge/ReadableMap")) {
                    return DescType.READABLE_MAP;
                }
                break;
            case -1409664493:
                if (str.equals("com/lynx/react/bridge/Dynamic")) {
                    return DescType.DYNAMIC;
                }
                break;
            case -1175775512:
                if (str.equals("com/lynx/jsbridge/Promise")) {
                    return DescType.PROMISE;
                }
                break;
            case -676029075:
                if (str.equals("com/lynx/react/bridge/WritableArray")) {
                    return DescType.WRITABLE_ARRAY;
                }
                break;
            case -607409974:
                if (str.equals("java/lang/Integer")) {
                    return DescType.INT;
                }
                break;
            case -547131619:
                if (str.equals("com/lynx/react/bridge/ReadableArray")) {
                    return DescType.READABLE_ARRAY;
                }
                break;
            case -90077840:
                if (str.equals("com/lynx/react/bridge/WritableMap")) {
                    return DescType.WRITABLE_MAP;
                }
                break;
            case 202917116:
                if (str.equals("java/lang/Byte")) {
                    return DescType.BYTE;
                }
                break;
            case 203205232:
                if (str.equals("java/lang/Long")) {
                    return DescType.LONG;
                }
                break;
            case 1466314677:
                if (str.equals("java/lang/Character")) {
                    return DescType.CHAR;
                }
                break;
            case 1777873605:
                if (str.equals("java/lang/Double")) {
                    return DescType.DOUBLE;
                }
                break;
            case 1794216884:
                if (str.equals("java/lang/Boolean")) {
                    return DescType.BOOL;
                }
                break;
            case 1929543921:
                if (str.equals("com/lynx/react/bridge/Callback")) {
                    return DescType.CALLBACK;
                }
                break;
            case 1998765288:
                if (str.equals("java/lang/Float")) {
                    return DescType.FLOAT;
                }
                break;
            case 2010652424:
                if (str.equals("java/lang/Short")) {
                    return DescType.SHORT;
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unSupport type ");
        sb.append(str);
        throw new Exception(StringBuilderCache.release(sb));
    }
}
