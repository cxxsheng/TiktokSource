package com.ss.android.agilelogger.utils;

import X.C2322111FoE;
import X.C460170HuO;
import X.InterfaceC472860IZl;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.formatter.message.json.DefaultJsonFormatter;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes47.dex */
public class FormatUtils {
    public static ConcurrentHashMap<TYPE, InterfaceC472860IZl> formatterHashMap;

    public enum TYPE {
        MSG,
        JSON,
        BUNDLE,
        INTENT,
        THROWABLE,
        BORDER,
        STACKTRACE,
        THREAD,
        STACKTRACE_STR
    }

    static {
        ConcurrentHashMap<TYPE, InterfaceC472860IZl> concurrentHashMap = new ConcurrentHashMap<>();
        formatterHashMap = concurrentHashMap;
        concurrentHashMap.put(TYPE.MSG, new InterfaceC472860IZl<String>() { // from class: X.19sO
            {
                new Date();
            }

            @Override // X.InterfaceC472860IZl
            public final String LIZ(String str) {
                return str;
            }
        });
        formatterHashMap.put(TYPE.JSON, new DefaultJsonFormatter());
        formatterHashMap.put(TYPE.BUNDLE, new InterfaceC472860IZl() { // from class: X.1FoF
            @Override // X.InterfaceC472860IZl
            public final String LIZ(Object obj) {
                return C460170HuO.LIZIZ((Bundle) obj);
            }
        });
        formatterHashMap.put(TYPE.INTENT, new C2322111FoE());
        formatterHashMap.put(TYPE.BORDER, new InterfaceC472860IZl() { // from class: X.0IPB
            @Override // X.InterfaceC472860IZl
            public final String LIZ(Object obj) {
                String[] strArr = (String[]) obj;
                if (strArr == null || strArr.length == 0) {
                    return "";
                }
                String[] strArr2 = new String[strArr.length];
                int i = 0;
                for (String str : strArr) {
                    if (str != null) {
                        strArr2[i] = str;
                        i++;
                    }
                }
                if (i == 0) {
                    return "";
                }
                StringBuilder sb = new StringBuilder("╔═══════════════════════════════════════════════════════════════════════════════════════════════════\n");
                for (int i2 = 0; i2 < i; i2++) {
                    String str2 = strArr2[i2];
                    StringBuilder sb2 = new StringBuilder(str2.length() + 10);
                    String[] strArrSplit = str2.split("\n");
                    int length = strArrSplit.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        if (i3 != 0) {
                            sb2.append("\n");
                        }
                        String str3 = strArrSplit[i3];
                        sb2.append((char) 9553);
                        sb2.append(str3);
                    }
                    sb.append(sb2.toString());
                    if (i2 != i - 1) {
                        sb.append("\n╟───────────────────────────────────────────────────────────────────────────────────────────────────\n");
                    } else {
                        sb.append("\n╚═══════════════════════════════════════════════════════════════════════════════════════════════════");
                    }
                }
                return sb.toString();
            }
        });
        formatterHashMap.put(TYPE.STACKTRACE, new InterfaceC472860IZl() { // from class: X.13wm
            @Override // X.InterfaceC472860IZl
            public final String LIZ(Object obj) {
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) obj;
                StringBuilder sb = new StringBuilder(256);
                if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
                    if (stackTraceElementArr.length == 1) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("\t─ ");
                        sb2.append(stackTraceElementArr[0].toString());
                        return StringBuilderCache.release(sb2);
                    }
                    int length = stackTraceElementArr.length;
                    for (int i = 0; i < length; i++) {
                        if (i == 0) {
                            sb.append("\n");
                        }
                        if (i != length - 1) {
                            sb.append("\t├ ");
                            sb.append(stackTraceElementArr[i].toString());
                            sb.append("\n");
                        } else {
                            sb.append("\t└ ");
                            sb.append(stackTraceElementArr[i].toString());
                        }
                    }
                    return sb.toString();
                }
                return null;
            }
        });
        formatterHashMap.put(TYPE.THREAD, new InterfaceC472860IZl() { // from class: X.13wl
            @Override // X.InterfaceC472860IZl
            public final String LIZ(Object obj) {
                StringBuffer stringBuffer = new StringBuffer("Thread: ");
                stringBuffer.append(((Thread) obj).getName());
                return stringBuffer.toString();
            }
        });
        formatterHashMap.put(TYPE.THROWABLE, new InterfaceC472860IZl() { // from class: X.1FoK
            @Override // X.InterfaceC472860IZl
            public final String LIZ(Object obj) {
                return StackTraceUtils.getStackTraceString((Throwable) obj);
            }
        });
    }

    public static String format(TYPE type, StackTraceElement[] stackTraceElementArr) {
        return formatterHashMap.get(type).LIZ(stackTraceElementArr);
    }

    public static String format(TYPE type, Throwable th) {
        return formatterHashMap.get(type).LIZ(th);
    }

    public static String format(TYPE type, Thread thread) {
        return formatterHashMap.get(type).LIZ(thread);
    }

    public static String format(TYPE type, Intent intent) {
        formatterHashMap.get(type).getClass();
        return C2322111FoE.LIZIZ(intent);
    }

    public static String format(TYPE type, Bundle bundle) {
        formatterHashMap.get(type).getClass();
        return C460170HuO.LIZIZ(bundle);
    }

    public static String format(TYPE type, String str) {
        InterfaceC472860IZl interfaceC472860IZl = formatterHashMap.get(type);
        if (interfaceC472860IZl != null) {
            if (type == TYPE.BORDER) {
                return interfaceC472860IZl.LIZ(new String[]{str});
            }
            return interfaceC472860IZl.LIZ(str);
        }
        return str;
    }
}
