package com.bytedance.ies.ugc.aweme.script.core.method.buildin;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/* loaded from: classes21.dex */
public class NumberScriptMethodModule extends AbsScriptMethodModule {
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public String name() {
        return "Number";
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void loadModule() {
        registerGlobalMethod("parseInt", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.NumberScriptMethodModule.1
            /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Object invoke(java.util.List<?> r8) {
                /*
                    r7 = this;
                    if (r8 == 0) goto L7d
                    boolean r0 = r8.isEmpty()
                    if (r0 != 0) goto L7d
                    int r1 = r8.size()
                    r0 = 2
                    if (r1 > r0) goto L75
                    int r0 = r8.size()
                    r3 = 10
                    r1 = 1
                    r6 = 0
                    if (r0 != r1) goto L24
                    java.lang.Object r2 = r8.get(r6)
                L1d:
                    r5 = 10
                L1f:
                    boolean r0 = r2 instanceof java.lang.String
                    if (r0 == 0) goto L46
                    goto L3f
                L24:
                    int r0 = r8.size()
                    if (r0 <= r1) goto L3d
                    java.lang.Object r2 = r8.get(r6)
                    java.lang.Object r1 = r8.get(r1)
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L1d
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r5 = r1.intValue()
                    goto L1f
                L3d:
                    r2 = 0
                    goto L1d
                L3f:
                    java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L57
                    int r0 = com.bytedance.ies.ugc.aweme.script.core.method.buildin.NumberScriptMethodModule.parseInt(r2, r3)     // Catch: java.lang.Exception -> L57
                    goto L50
                L46:
                    boolean r0 = r2 instanceof java.lang.Number
                    if (r0 == 0) goto L66
                    java.lang.Number r2 = (java.lang.Number) r2
                    int r0 = r2.intValue()
                L50:
                    if (r0 != 0) goto L68
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                    return r0
                L57:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.ie.u.aw.scr8.co.met.bui2.NumberScriptMethodModule$1"
                    java.lang.String r0 = "inv1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                L66:
                    r0 = 0
                    goto L50
                L68:
                    java.lang.String r0 = java.lang.Integer.toString(r0)
                    int r0 = com.bytedance.ies.ugc.aweme.script.core.method.buildin.NumberScriptMethodModule.parseInt(r0, r5)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    return r0
                L75:
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                    java.lang.String r0 = "args must <= 2"
                    r1.<init>(r0)
                    throw r1
                L7d:
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                    java.lang.String r0 = "args must not be empty"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.script.core.method.buildin.NumberScriptMethodModule.AnonymousClass1.invoke(java.util.List):java.lang.Object");
            }
        });
        registerGlobalMethod("parseFloat", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.NumberScriptMethodModule.2
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Object obj;
                if (list == null) {
                    return 0;
                }
                if (list.size() > 0) {
                    obj = list.get(0);
                } else {
                    obj = 0;
                }
                if (obj == null) {
                    return 0;
                }
                String string = obj.toString();
                if (!string.matches("^((-?\\d+.?\\d*)[Ee]{1}([-+]?\\d+))$")) {
                    StringBuilder sb = new StringBuilder();
                    int length = string.length();
                    boolean z = false;
                    for (int i = 0; i < string.length(); i++) {
                        char cCharAt = string.charAt(i);
                        if (Character.isDigit(cCharAt)) {
                            sb.append(cCharAt);
                            z = true;
                        } else {
                            if (i == 0 && !Character.isWhitespace(cCharAt)) {
                                break;
                            }
                            if (z && '.' == cCharAt) {
                                sb.append(cCharAt);
                                length = i;
                            } else if (z) {
                                break;
                            }
                        }
                    }
                    for (int length2 = sb.length() - 1; length2 >= length; length2--) {
                        char cCharAt2 = sb.charAt(length2);
                        if (cCharAt2 != '0' && cCharAt2 != '.') {
                            break;
                        }
                        sb.deleteCharAt(length2);
                    }
                    string = sb.toString();
                }
                try {
                    return Double.valueOf(Double.parseDouble(string));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.met.bui2.NumberScriptMethodModule$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return 0;
                }
            }
        });
        registerProtoMethod("toFixed", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.NumberScriptMethodModule.3
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                Object obj2;
                if (list == null) {
                    return "";
                }
                if (list.size() <= 1) {
                    if (obj == null) {
                        return "";
                    }
                    if (list.size() > 0) {
                        obj2 = list.get(0);
                    } else {
                        obj2 = null;
                    }
                    return NumberScriptMethodModule.toFixed(obj, obj2);
                }
                throw new IllegalArgumentException("args size must be <= 1");
            }
        });
    }

    public static String toFixed(Object obj, Object obj2) throws NumberFormatException {
        double dDoubleValue;
        int iIntValue;
        if (obj instanceof Number) {
            dDoubleValue = ((Number) obj).doubleValue();
        } else if (obj instanceof String) {
            dDoubleValue = Double.parseDouble((String) obj);
        } else {
            dDoubleValue = 0.0d;
        }
        if (obj2 instanceof Number) {
            iIntValue = ((Number) obj2).intValue();
        } else if (obj2 instanceof String) {
            try {
                iIntValue = Integer.parseInt((String) obj2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.met.bui2.num6", "tfix2", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            iIntValue = 0;
        }
        if (iIntValue >= 0 && iIntValue <= 100) {
            return BigDecimal.valueOf(dDoubleValue).setScale(iIntValue, RoundingMode.HALF_UP).toPlainString();
        }
        throw new IllegalArgumentException("fixed number must be >0&&<100, but get " + iIntValue);
    }

    public static int parseInt(String str, int i) {
        boolean z;
        int i2;
        if (str != null) {
            if (i >= 2) {
                if (i <= 36) {
                    int length = str.length();
                    int i3 = 0;
                    if (length > 0) {
                        char cCharAt = str.charAt(0);
                        int i4 = -2147483647;
                        if (cCharAt < '0') {
                            i2 = 1;
                            if (cCharAt == '-') {
                                i4 = Integer.MIN_VALUE;
                                z = true;
                            } else if (cCharAt == '+') {
                                z = false;
                            } else {
                                throw new NumberFormatException(str);
                            }
                            if (length == 1) {
                                throw new NumberFormatException(str);
                            }
                        } else {
                            z = false;
                            i2 = 0;
                        }
                        int i5 = i4 / i;
                        while (i2 < length) {
                            int i6 = i2 + 1;
                            int iDigit = Character.digit(str.charAt(i2), i);
                            if (iDigit < 0) {
                                break;
                            }
                            if (i3 >= i5) {
                                int i7 = i3 * i;
                                if (i7 >= i4 + iDigit) {
                                    i3 = i7 - iDigit;
                                    i2 = i6;
                                } else {
                                    throw new NumberFormatException(str);
                                }
                            } else {
                                throw new NumberFormatException(str);
                            }
                        }
                        if (z) {
                            return i3;
                        }
                    } else {
                        i3 = 0;
                    }
                    return -i3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("radix ");
                sb.append(i);
                sb.append(" greater than Character.MAX_RADIX");
                throw new NumberFormatException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("radix ");
            sb2.append(i);
            sb2.append(" less than Character.MIN_RADIX");
            throw new NumberFormatException(StringBuilderCache.release(sb2));
        }
        throw new NumberFormatException("s == null");
    }
}
