package javax.jmdns.impl;

import com.GlobalProxyLancet;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.jmdns.ServiceInfo;

/* loaded from: classes43.dex */
public class ServiceTypeDecoder {
    public static final Pattern SUBTYPE_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^((.*)\\._)?_?(.*)\\._sub\\._([^.]*)\\._([^.]*)\\.(.*)\\.?$");
    public static final Pattern PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^((.*)?\\._)?([^.]*)\\._([^.]*)\\.(.*)\\.?$");

    public static Map<ServiceInfo.Fields, String> decodeQualifiedNameMapForType(String str) {
        int iIndexOf;
        String strRemoveSeparators;
        String strSubstring;
        String strOriginalCase;
        String strOriginalCase2;
        String lowerCase = str.toLowerCase(Locale.getDefault());
        String strOriginalCase3 = "";
        if (!lowerCase.contains("in-addr.arpa") && !lowerCase.contains("ip6.arpa")) {
            if (!lowerCase.contains("_") && lowerCase.contains(".")) {
                int iIndexOf2 = lowerCase.indexOf(46);
                strRemoveSeparators = ServiceInfoImpl.removeSeparators(str.substring(0, iIndexOf2));
                strSubstring = ServiceInfoImpl.removeSeparators(str.substring(iIndexOf2));
            } else {
                Matcher matcher = SUBTYPE_PATTERN.matcher(lowerCase);
                if (matcher.matches()) {
                    strOriginalCase3 = originalCase(str, matcher, 2);
                    strOriginalCase = originalCase(str, matcher, 3);
                    lowerCase = originalCase(str, matcher, 4);
                    strOriginalCase2 = originalCase(str, matcher, 5);
                    strSubstring = originalCase(str, matcher, 6);
                } else {
                    Matcher matcher2 = PATTERN.matcher(lowerCase);
                    if (!matcher2.matches()) {
                        strSubstring = "";
                        strOriginalCase = "";
                        strOriginalCase2 = "";
                    } else {
                        String strOriginalCase4 = originalCase(str, matcher2, 2);
                        lowerCase = originalCase(str, matcher2, 3);
                        strOriginalCase2 = originalCase(str, matcher2, 4);
                        strSubstring = originalCase(str, matcher2, 5);
                        strOriginalCase = "";
                        strOriginalCase3 = strOriginalCase4;
                    }
                }
                return ServiceInfoImpl.createQualifiedMap(strOriginalCase3, ServiceInfoImpl.removeSeparators(lowerCase), strOriginalCase2, ServiceInfoImpl.removeSeparators(strSubstring), strOriginalCase);
            }
        } else {
            if (lowerCase.contains("in-addr.arpa")) {
                iIndexOf = lowerCase.indexOf("in-addr.arpa");
            } else {
                iIndexOf = lowerCase.indexOf("ip6.arpa");
            }
            strRemoveSeparators = ServiceInfoImpl.removeSeparators(str.substring(0, iIndexOf));
            strSubstring = str.substring(iIndexOf);
        }
        lowerCase = "";
        strOriginalCase2 = "";
        strOriginalCase3 = strRemoveSeparators;
        strOriginalCase = lowerCase;
        return ServiceInfoImpl.createQualifiedMap(strOriginalCase3, ServiceInfoImpl.removeSeparators(lowerCase), strOriginalCase2, ServiceInfoImpl.removeSeparators(strSubstring), strOriginalCase);
    }

    public static Map<ServiceInfo.Fields, String> decodeQualifiedNameMap(String str, String str2, String str3) {
        Map<ServiceInfo.Fields, String> mapDecodeQualifiedNameMapForType = decodeQualifiedNameMapForType(str);
        mapDecodeQualifiedNameMapForType.put(ServiceInfo.Fields.Instance, str2);
        mapDecodeQualifiedNameMapForType.put(ServiceInfo.Fields.Subtype, str3);
        return ServiceInfoImpl.checkQualifiedNameMap(mapDecodeQualifiedNameMapForType);
    }

    public static String originalCase(String str, Matcher matcher, int i) {
        if (matcher.start(i) != -1) {
            return str.substring(matcher.start(i), matcher.end(i));
        }
        return "";
    }
}
