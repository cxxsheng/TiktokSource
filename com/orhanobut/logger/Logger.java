package com.orhanobut.logger;

import X.InterfaceC21731619uZ;
import X.InterfaceC2405451IzM;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public final class Logger {
    public static InterfaceC2405451IzM printer = new InterfaceC2405451IzM() { // from class: X.19uY
        public final ThreadLocal<String> LIZ = new ThreadLocal<>();
        public final List<InterfaceC21731619uZ> LIZIZ = new ArrayList();

        @Override // X.InterfaceC2405451IzM
        public final void LIZLLL() {
            ((ArrayList) this.LIZIZ).clear();
        }

        @Override // X.InterfaceC2405451IzM
        public final C21731519uY LIZIZ(String str) {
            if (str != null) {
                this.LIZ.set(str);
            }
            return this;
        }

        @Override // X.InterfaceC2405451IzM
        public final void LJI(InterfaceC21731619uZ interfaceC21731619uZ) {
            List<InterfaceC21731619uZ> list = this.LIZIZ;
            interfaceC21731619uZ.getClass();
            ((ArrayList) list).add(interfaceC21731619uZ);
        }

        @Override // X.InterfaceC2405451IzM
        public final void LJ(String str) throws TransformerException, IllegalArgumentException {
            if (str != null && str.length() != 0) {
                try {
                    StreamSource streamSource = new StreamSource(new StringReader(str));
                    StreamResult streamResult = new StreamResult(new StringWriter());
                    Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                    transformerNewTransformer.setOutputProperty("indent", "yes");
                    transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                    transformerNewTransformer.transform(streamSource, streamResult);
                    LIZ(streamResult.getWriter().toString().replaceFirst(">", ">\n"));
                    return;
                } catch (TransformerException unused) {
                    LJIIIZ(6, "Invalid xml", null, new Object[0]);
                    return;
                }
            }
            LIZ("Empty/Null xml content");
        }

        @Override // X.InterfaceC2405451IzM
        public final void LJFF(String str) {
            if (str != null && str.length() != 0) {
                try {
                    String strTrim = str.trim();
                    if (strTrim.startsWith("{")) {
                        LIZ(new JSONObject(strTrim).toString(2));
                        return;
                    } else if (strTrim.startsWith("[")) {
                        LIZ(new JSONArray(strTrim).toString(2));
                        return;
                    } else {
                        LJIIIZ(6, "Invalid Json", null, new Object[0]);
                        return;
                    }
                } catch (JSONException unused) {
                    LJIIIZ(6, "Invalid Json", null, new Object[0]);
                    return;
                }
            }
            LIZ("Empty/Null json content");
        }

        @Override // X.InterfaceC2405451IzM
        public final void LIZ(Object obj) {
            String strDeepToString;
            if (obj == null) {
                strDeepToString = "null";
            } else if (!obj.getClass().isArray()) {
                strDeepToString = obj.toString();
            } else if (obj instanceof boolean[]) {
                strDeepToString = Arrays.toString((boolean[]) obj);
            } else if (obj instanceof byte[]) {
                strDeepToString = Arrays.toString((byte[]) obj);
            } else if (obj instanceof char[]) {
                strDeepToString = Arrays.toString((char[]) obj);
            } else if (obj instanceof short[]) {
                strDeepToString = Arrays.toString((short[]) obj);
            } else if (obj instanceof int[]) {
                strDeepToString = Arrays.toString((int[]) obj);
            } else if (obj instanceof long[]) {
                strDeepToString = Arrays.toString((long[]) obj);
            } else if (obj instanceof float[]) {
                strDeepToString = Arrays.toString((float[]) obj);
            } else if (obj instanceof double[]) {
                strDeepToString = Arrays.toString((double[]) obj);
            } else if (obj instanceof Object[]) {
                strDeepToString = Arrays.deepToString((Object[]) obj);
            } else {
                strDeepToString = "Couldn't find a correct type for the object";
            }
            LJIIIZ(3, strDeepToString, null, new Object[0]);
        }

        @Override // X.InterfaceC2405451IzM
        public final void LIZJ(String str, Object... objArr) {
            LJIIIZ(2, str, null, objArr);
        }

        @Override // X.InterfaceC2405451IzM
        public final void LJII(String str, Object... objArr) {
            LJIIIZ(7, str, null, objArr);
        }

        @Override // X.InterfaceC2405451IzM
        public final void d(String str, Object... objArr) {
            LJIIIZ(3, str, null, objArr);
        }

        @Override // X.InterfaceC2405451IzM
        public final void i(String str, Object... objArr) {
            LJIIIZ(4, str, null, objArr);
        }

        @Override // X.InterfaceC2405451IzM
        public final void w(String str, Object... objArr) {
            LJIIIZ(5, str, null, objArr);
        }

        @Override // X.InterfaceC2405451IzM
        public final void LJIIIIZZ(Throwable th, String str, Object... objArr) {
            LJIIIZ(6, str, th, objArr);
        }

        public final synchronized void LJIIIZ(int i, String str, Throwable th, Object... objArr) {
            str.getClass();
            String str2 = this.LIZ.get();
            if (str2 != null) {
                this.LIZ.remove();
            } else {
                str2 = null;
            }
            if (objArr != null && objArr.length != 0) {
                str = String.format(str, objArr);
            }
            log(i, str2, str, th);
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
        
            if (r6 == null) goto L7;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[Catch: all -> 0x004c, PHI: r6
          0x0024: PHI (r6v4 java.lang.String) = (r6v1 java.lang.String), (r6v5 java.lang.String) binds: [B:8:0x0022, B:6:0x001c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:5:0x0005, B:9:0x0024, B:12:0x002c, B:13:0x0034, B:15:0x003a, B:17:0x0046, B:7:0x001e), top: B:23:0x0005 }] */
        @Override // X.InterfaceC2405451IzM
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized void log(int r4, java.lang.String r5, java.lang.String r6, java.lang.Throwable r7) {
            /*
                r3 = this;
                monitor-enter(r3)
                if (r7 == 0) goto L22
                if (r6 == 0) goto L1e
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L4c
                r1.append(r6)     // Catch: java.lang.Throwable -> L4c
                java.lang.String r0 = " : "
                r1.append(r0)     // Catch: java.lang.Throwable -> L4c
                java.lang.String r0 = X.C0H80.LIZ(r7)     // Catch: java.lang.Throwable -> L4c
                r1.append(r0)     // Catch: java.lang.Throwable -> L4c
                java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L4c
                if (r6 != 0) goto L24
            L1e:
                java.lang.String r6 = X.C0H80.LIZ(r7)     // Catch: java.lang.Throwable -> L4c
            L22:
                if (r6 == 0) goto L2a
            L24:
                int r0 = r6.length()     // Catch: java.lang.Throwable -> L4c
                if (r0 != 0) goto L2c
            L2a:
                java.lang.String r6 = "Empty/NULL log message"
            L2c:
                java.util.List<X.19uZ> r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L4c
                java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L4c
                java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L4c
            L34:
                boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L4c
                if (r0 == 0) goto L4a
                java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L4c
                X.19uZ r1 = (X.InterfaceC21731619uZ) r1     // Catch: java.lang.Throwable -> L4c
                boolean r0 = r1.LIZ()     // Catch: java.lang.Throwable -> L4c
                if (r0 == 0) goto L34
                r1.log(r4, r5, r6)     // Catch: java.lang.Throwable -> L4c
                goto L34
            L4a:
                monitor-exit(r3)
                return
            L4c:
                r0 = move-exception
                monitor-exit(r3)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C21731519uY.log(int, java.lang.String, java.lang.String, java.lang.Throwable):void");
        }
    };

    public static void clearLogAdapters() {
        printer.LIZLLL();
    }

    public static void d(Object obj) {
        printer.LIZ(obj);
    }

    public static void json(String str) {
        printer.LJFF(str);
    }

    public static void printer(InterfaceC2405451IzM interfaceC2405451IzM) {
        interfaceC2405451IzM.getClass();
        printer = interfaceC2405451IzM;
    }

    public static InterfaceC2405451IzM t(String str) {
        return printer.LIZIZ(str);
    }

    public static void xml(String str) {
        printer.LJ(str);
    }

    public static void addLogAdapter(InterfaceC21731619uZ interfaceC21731619uZ) {
        InterfaceC2405451IzM interfaceC2405451IzM = printer;
        interfaceC21731619uZ.getClass();
        interfaceC2405451IzM.LJI(interfaceC21731619uZ);
    }

    public static void i(String str, Object... objArr) {
        printer.i(str, objArr);
    }

    public static void v(String str, Object... objArr) {
        printer.LIZJ(str, objArr);
    }

    public static void w(String str, Object... objArr) {
        printer.w(str, objArr);
    }

    public static void wtf(String str, Object... objArr) {
        printer.LJII(str, objArr);
    }

    public static void d(String str, Object... objArr) {
        printer.d(str, objArr);
    }

    public static void e(String str, Object... objArr) {
        printer.LJIIIIZZ(null, str, objArr);
    }

    public static void e(Throwable th, String str, Object... objArr) {
        printer.LJIIIIZZ(th, str, objArr);
    }

    public static void log(int i, String str, String str2, Throwable th) {
        printer.log(i, str, str2, th);
    }
}
