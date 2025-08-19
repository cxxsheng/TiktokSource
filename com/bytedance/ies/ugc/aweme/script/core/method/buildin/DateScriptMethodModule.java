package com.bytedance.ies.ugc.aweme.script.core.method.buildin;

import X.C1868760ycZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* loaded from: classes21.dex */
public class DateScriptMethodModule extends AbsScriptMethodModule {
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public String name() {
        return "Date";
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void loadModule() {
        registerMethod("now", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.DateScriptMethodModule.1
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                if (list != null && list.size() > 0) {
                    throw new IllegalArgumentException("args must be 0");
                }
                return Long.valueOf(System.currentTimeMillis());
            }
        });
        registerMethod("parse", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.DateScriptMethodModule.2
            /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Object invoke(java.util.List<?> r7) {
                /*
                    r6 = this;
                    r5 = 0
                    if (r7 != 0) goto L4
                    return r5
                L4:
                    int r0 = r7.size()     // Catch: java.lang.Exception -> L5e
                    if (r0 <= 0) goto L33
                    r0 = 0
                    java.lang.Object r3 = r7.get(r0)     // Catch: java.lang.Exception -> L5e
                Lf:
                    int r1 = r7.size()     // Catch: java.lang.Exception -> L5e
                    r0 = 2
                    if (r1 != r0) goto L31
                    r0 = 1
                    java.lang.Object r2 = r7.get(r0)     // Catch: java.lang.Exception -> L5e
                    boolean r0 = r2 instanceof java.lang.String     // Catch: java.lang.Exception -> L5e
                    if (r0 == 0) goto L31
                    java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L5e
                L21:
                    boolean r0 = r3 instanceof java.lang.Number     // Catch: java.lang.Exception -> L5e
                    if (r0 == 0) goto L35
                    java.util.Date r4 = new java.util.Date     // Catch: java.lang.Exception -> L5e
                    java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.Exception -> L5e
                    long r0 = r3.longValue()     // Catch: java.lang.Exception -> L5e
                    r4.<init>(r0)     // Catch: java.lang.Exception -> L5e
                    goto L42
                L31:
                    r2 = r5
                    goto L21
                L33:
                    r3 = r5
                    goto Lf
                L35:
                    boolean r0 = r3 instanceof java.lang.String     // Catch: java.lang.Exception -> L5e
                    if (r0 == 0) goto L41
                    java.util.Date r4 = new java.util.Date     // Catch: java.lang.Exception -> L5e
                    java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L5e
                    r4.<init>(r3)     // Catch: java.lang.Exception -> L5e
                    goto L42
                L41:
                    r4 = r5
                L42:
                    if (r4 == 0) goto L5d
                    if (r2 == 0) goto L5d
                    java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> L5e
                    r3.<init>(r2)     // Catch: java.lang.Exception -> L5e
                    java.util.Date r2 = new java.util.Date     // Catch: java.lang.Exception -> L5e
                    long r0 = r4.getTime()     // Catch: java.lang.Exception -> L5e
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L5e
                    java.lang.String r0 = r3.format(r0)     // Catch: java.lang.Exception -> L5e
                    r2.<init>(r0)     // Catch: java.lang.Exception -> L5e
                    return r2
                L5d:
                    return r4
                L5e:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.ie.u.aw.scr8.co.met.bui2.DateScriptMethodModule$2"
                    java.lang.String r2 = "inv1"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    X.C1868760ycZ.LIZ(r4)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.script.core.method.buildin.DateScriptMethodModule.AnonymousClass2.invoke(java.util.List):java.lang.Object");
            }
        });
        registerProtoMethod("format", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.DateScriptMethodModule.3
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                Date date;
                boolean z;
                try {
                    if (obj instanceof Date) {
                        date = (Date) obj;
                    } else {
                        date = null;
                    }
                    String str = "YYYY-MM-DDTHH:mm:ss.sssZ";
                    boolean z2 = false;
                    if (list.size() > 0 && (list.get(0) instanceof String)) {
                        str = (String) list.get(0);
                    }
                    if (date != null && str != null) {
                        return new SimpleDateFormat(str).format(Long.valueOf(date.getTime()));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("targetDate is null?");
                    if (date == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    sb.append(",format is null?");
                    if (str == null) {
                        z2 = true;
                    }
                    sb.append(z2);
                    C1868760ycZ.LIZ(new IllegalArgumentException(StringBuilderCache.release(sb)));
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.met.bui2.DateScriptMethodModule$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    C1868760ycZ.LIZ(e);
                    return null;
                }
            }
        });
    }
}
