package com.bytedance.ies.ugc.aweme.script.core.method.buildin;

import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsPropertyMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class ArrayMethodModule extends AbsScriptMethodModule {
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public String name() {
        return "Array";
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void loadModule() {
        registerProtoMethod("push", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.ArrayMethodModule.1
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                if (obj instanceof List) {
                    if (list != null && !list.isEmpty()) {
                        List list2 = (List) obj;
                        list2.add(list.get(0));
                        return Integer.valueOf(list2.size());
                    }
                    return Integer.valueOf(((List) obj).size());
                }
                return null;
            }
        });
        registerProtoMethod("pop", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.ArrayMethodModule.2
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                if (!(obj instanceof List)) {
                    return null;
                }
                List list2 = (List) obj;
                if (list2.isEmpty()) {
                    return null;
                }
                return list2.remove(list2.size() - 1);
            }
        });
        registerProtoMethod("slice", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.ArrayMethodModule.3
            /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x004f A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x005c  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x005e A[ADDED_TO_REGION, LOOP:0: B:36:0x005e->B:37:0x0060, LOOP_START, PHI: r2
              0x005e: PHI (r2v2 int) = (r2v1 int), (r2v3 int) binds: [B:26:0x004d, B:37:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Object invoke(java.lang.Object r8, java.util.List<?> r9) {
                /*
                    r7 = this;
                    boolean r0 = r8 instanceof java.util.List
                    r6 = 0
                    if (r0 == 0) goto L6b
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r4.<init>()
                    java.util.List r8 = (java.util.List) r8
                    int r3 = r8.size()
                    r5 = 1
                    r1 = 0
                    if (r9 == 0) goto L5c
                    int r0 = r9.size()
                    if (r0 < r5) goto L5c
                    java.lang.Object r1 = r9.get(r1)
                    if (r1 == 0) goto L5c
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L6b
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r2 = r1.intValue()
                    int r0 = -r3
                    if (r2 < r0) goto L5c
                    if (r2 >= 0) goto L58
                    int r2 = r2 + r3
                L30:
                    if (r9 == 0) goto L4d
                    int r1 = r9.size()
                    r0 = 2
                    if (r1 < r0) goto L4d
                    java.lang.Object r1 = r9.get(r5)
                    if (r1 == 0) goto L4d
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L6b
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r1 = r1.intValue()
                    int r0 = -r3
                    if (r1 >= r0) goto L50
                    r3 = 0
                L4d:
                    if (r2 < r3) goto L5e
                    return r4
                L50:
                    if (r1 >= 0) goto L55
                    int r1 = r1 + r3
                L53:
                    r3 = r1
                    goto L4d
                L55:
                    if (r1 < r3) goto L53
                    goto L4d
                L58:
                    if (r2 < r3) goto L30
                    r2 = r3
                    goto L30
                L5c:
                    r2 = 0
                    goto L30
                L5e:
                    if (r2 >= r3) goto L6a
                    java.lang.Object r0 = r8.get(r2)
                    r4.add(r0)
                    int r2 = r2 + 1
                    goto L5e
                L6a:
                    return r4
                L6b:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.script.core.method.buildin.ArrayMethodModule.AnonymousClass3.invoke(java.lang.Object, java.util.List):java.lang.Object");
            }
        });
        registerProtoMethod("join", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.ArrayMethodModule.4
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                String str;
                String string;
                Object obj2;
                if (!(obj instanceof List)) {
                    return null;
                }
                int i = 0;
                if (list != null && list.size() >= 1 && (obj2 = list.get(0)) != null) {
                    if (!(obj2 instanceof String)) {
                        return null;
                    }
                    str = (String) obj2;
                } else {
                    str = Constants.ACCEPT_TIME_SEPARATOR_SP;
                }
                StringBuilder sb = new StringBuilder();
                while (true) {
                    List list2 = (List) obj;
                    if (i < list2.size()) {
                        Object obj3 = list2.get(i);
                        String str2 = "";
                        if (!(obj3 instanceof String) && !(obj3 instanceof Number)) {
                            string = "";
                        } else {
                            string = obj3.toString();
                        }
                        sb.append(string);
                        if (i != list2.size() - 1) {
                            str2 = str;
                        }
                        sb.append(str2);
                        i++;
                    } else {
                        return sb.toString();
                    }
                }
            }
        });
        registerProtoMethod("splice", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.ArrayMethodModule.5
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                Object obj2;
                Object obj3;
                int iIntValue;
                ArrayList arrayList = null;
                if (obj instanceof List) {
                    List list2 = (List) obj;
                    int size = list2.size();
                    if (list != null && list.size() >= 1) {
                        obj2 = list.get(0);
                    } else {
                        obj2 = null;
                    }
                    if (!(obj2 instanceof Number)) {
                        return null;
                    }
                    Number number = (Number) obj2;
                    if (number.intValue() < 0) {
                        return null;
                    }
                    int iMin = Math.min(size, number.intValue());
                    if (list.size() >= 2) {
                        obj3 = list.get(1);
                    } else {
                        obj3 = null;
                    }
                    if (!(obj3 instanceof Number) || (iIntValue = ((Number) obj3).intValue()) < 0) {
                        return null;
                    }
                    int iMin2 = Math.min(iIntValue, size - iMin);
                    arrayList = new ArrayList();
                    for (int i = iMin; i < iMin + iMin2; i++) {
                        arrayList.add(list2.remove(iMin));
                    }
                    if (list.size() >= 3) {
                        for (int size2 = list.size() - 1; size2 >= 2; size2--) {
                            list2.add(iMin, list.get(size2));
                        }
                    }
                }
                return arrayList;
            }
        });
        registerPropertyMethod("length", new AbsPropertyMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.ArrayMethodModule.6
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsPropertyMethodInvoker
            public Object invoke(Object obj) {
                Class<?> cls;
                if (obj instanceof List) {
                    return Integer.valueOf(((List) obj).size());
                }
                if (obj != null && obj.getClass().isArray()) {
                    return Integer.valueOf(Array.getLength(obj));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("target type error,target is");
                if (obj != null) {
                    cls = obj.getClass();
                } else {
                    cls = null;
                }
                sb.append(cls);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        });
        registerProtoMethod("forEach", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.ArrayMethodModule.7
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                Class<?> cls = null;
                if (list == null || list.isEmpty()) {
                    return null;
                }
                Object obj2 = list.get(0);
                if (!(obj2 instanceof FunctionToken)) {
                    return null;
                }
                FunctionToken functionToken = (FunctionToken) obj2;
                if (obj instanceof List) {
                    List list2 = (List) obj;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        functionToken.invoke(list2.get(i), Integer.valueOf(i), obj);
                    }
                } else if (obj != null && obj.getClass().isArray()) {
                    int length = Array.getLength(obj);
                    for (int i2 = 0; i2 < length; i2++) {
                        functionToken.invoke(Array.get(obj, i2), Integer.valueOf(i2), obj);
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("target type error,target is");
                    if (obj != null) {
                        cls = obj.getClass();
                    }
                    sb.append(cls);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return null;
            }
        });
    }
}
