package com.bytedance.ies.ugc.aweme.script.core.method.buildin;

import X.C1239050iEu;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsPropertyMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes21.dex */
public class StringScriptMethodModule extends AbsScriptMethodModule {
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public String name() {
        return "String";
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void loadModule() {
        registerPropertyMethod("length", new AbsPropertyMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.StringScriptMethodModule.1
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsPropertyMethodInvoker
            public Object invoke(Object obj) {
                if (obj instanceof String) {
                    return Integer.valueOf(((String) obj).length());
                }
                if (obj != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("target type error:");
                    sb.append(obj.getClass().toString());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                throw new IllegalArgumentException("target is null");
            }
        });
        registerProtoMethod("stripZero", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.StringScriptMethodModule.2
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                String str;
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    return null;
                }
                int iIndexOf = str.indexOf(46);
                if (iIndexOf == -1) {
                    iIndexOf = str.length();
                }
                StringBuilder sb = new StringBuilder(str);
                for (int length = sb.length() - 1; length >= iIndexOf; length--) {
                    char cCharAt = sb.charAt(length);
                    if (cCharAt != '0' && cCharAt != '.') {
                        break;
                    }
                    sb.deleteCharAt(length);
                }
                return sb.toString();
            }
        });
        registerProtoMethod("indexOf", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.StringScriptMethodModule.3
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                Object obj2;
                if (list != null && !list.isEmpty()) {
                    if (list.size() <= 2) {
                        if (obj == null) {
                            return -1;
                        }
                        if (obj instanceof String) {
                            int iIntValue = 0;
                            Object obj3 = list.get(0);
                            if (obj3 == null) {
                                return -1;
                            }
                            if (obj3 instanceof String) {
                                String str = (String) obj3;
                                if (str.isEmpty()) {
                                    return 0;
                                }
                                if (list.size() == 2) {
                                    obj2 = list.get(1);
                                } else {
                                    obj2 = null;
                                }
                                if (obj2 instanceof Integer) {
                                    iIntValue = ((Integer) obj2).intValue();
                                }
                                return Integer.valueOf(((String) obj).indexOf(str, iIntValue));
                            }
                            throw new IllegalArgumentException("first args must be string");
                        }
                        throw new IllegalArgumentException("target must be string");
                    }
                    throw new IllegalArgumentException("args must be <= 2");
                }
                throw new IllegalArgumentException("args cannot be null");
            }
        });
        registerProtoMethod("substring", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.StringScriptMethodModule.4
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                Object obj2 = null;
                if (!(obj instanceof String)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("target must be String,but target is ");
                    if (obj != null) {
                        obj2 = obj.getClass();
                    }
                    sb.append(obj2);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                if (list != null && !list.isEmpty()) {
                    String str = (String) obj;
                    if (list.size() <= 2) {
                        int length = 0;
                        Object obj3 = list.get(0);
                        if (obj3 instanceof Number) {
                            int iIntValue = ((Number) obj3).intValue();
                            if (iIntValue < 0) {
                                iIntValue = 0;
                            } else if (iIntValue > str.length()) {
                                iIntValue = str.length();
                            }
                            if (list.size() >= 2) {
                                obj2 = list.get(1);
                            }
                            if (obj2 instanceof Number) {
                                int iIntValue2 = ((Number) obj2).intValue();
                                if (iIntValue2 >= 0) {
                                    if (iIntValue2 > str.length()) {
                                        length = str.length();
                                    } else {
                                        length = iIntValue2;
                                    }
                                }
                                if (length < iIntValue) {
                                    return str.substring(length, iIntValue);
                                }
                                return str.substring(iIntValue, length);
                            }
                            return str.substring(iIntValue);
                        }
                        throw new IllegalArgumentException("first args must be int value");
                    }
                    throw new IllegalArgumentException(" args size must be <= 2");
                }
                throw new IllegalArgumentException("listArgs must be empty");
            }
        });
        registerProtoMethod("getSplitItem", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.StringScriptMethodModule.5
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                Object obj2;
                String string = null;
                if (!(obj instanceof String)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("target must be String,target type is");
                    if (obj != null) {
                        string = obj.getClass().toString();
                    }
                    sb.append(string);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                int size = 0;
                if (list != null && !list.isEmpty() && list.size() <= 2) {
                    String str = (String) obj;
                    int size2 = list.size();
                    Object obj3 = list.get(0);
                    if (obj3 instanceof String) {
                        List listLIZ = C1239050iEu.LIZ(str, (String) obj3);
                        if (size2 == 2) {
                            obj2 = list.get(1);
                        } else {
                            obj2 = null;
                        }
                        if (((obj2 instanceof Number) && (size = ((Number) obj2).intValue()) < 0 && (size = size + listLIZ.size()) < 0) || listLIZ.size() <= size) {
                            return null;
                        }
                        return listLIZ.get(size);
                    }
                    throw new IllegalArgumentException("first argument MUST be string");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("args size must be >0&&<=2,but get ");
                if (list != null) {
                    size = list.size();
                }
                sb2.append(size);
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
        });
        registerProtoMethod("split", new AbsProtoTypeMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.StringScriptMethodModule.6
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker
            public Object invoke(Object obj, List<?> list) {
                if (list != null && list.size() != 0 && (obj instanceof String)) {
                    Object obj2 = list.get(0);
                    if (obj2 instanceof String) {
                        return C1239050iEu.LIZ((String) obj, (String) obj2);
                    }
                    return null;
                }
                return null;
            }
        });
    }
}
