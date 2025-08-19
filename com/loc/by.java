package com.loc;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.loc.bm;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class by {
    public static int a(bx bxVar) {
        bm bmVar = null;
        try {
            try {
                if (bxVar.f.c()) {
                    bxVar.f.a(true);
                    bm bmVarA = bm.a(new File(bxVar.a), bxVar.b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] bArrA = a(bmVarA, bxVar, arrayList);
                        if (bArrA == null || bArrA.length == 0) {
                            try {
                                bmVarA.close();
                                return -1;
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                return -1;
                            }
                        }
                        av avVar = new av(bArrA, bxVar.c);
                        bp.a();
                        JSONObject jSONObject = new JSONObject(new String(bp.a(avVar).a));
                        if (jSONObject.has("code") && jSONObject.getInt("code") == 1) {
                            cq cqVar = bxVar.f;
                            if (cqVar != null) {
                                cqVar.a(bArrA.length);
                            }
                            if (bxVar.f.b() < Integer.MAX_VALUE) {
                                a(bmVarA, arrayList);
                            } else {
                                try {
                                    bmVarA.d();
                                } catch (Throwable th2) {
                                    aw.b(th2, "ofm", "dlo");
                                }
                            }
                            return bArrA.length;
                        }
                        if (bmVarA != null) {
                            bmVarA.close();
                            return -1;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bmVar = bmVarA;
                        try {
                            aw.b(th, "leg", "uts");
                            if (bmVar != null) {
                                bmVar.close();
                                return -1;
                            }
                            return -1;
                        } catch (Throwable th4) {
                            if (bmVar != null) {
                                try {
                                    bmVar.close();
                                    throw th4;
                                } catch (Throwable th5) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                                    throw th4;
                                }
                            }
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th6) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
            }
        } catch (Throwable th7) {
            th = th7;
        }
        return -1;
    }

    public static void a(bm bmVar, List<String> list) {
        if (bmVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    bmVar.c(it.next());
                }
                bmVar.close();
            } catch (Throwable th) {
                aw.b(th, "ofm", "dlo");
            }
        }
    }

    public static void a(String str, byte[] bArr, bx bxVar) {
        OutputStream outputStreamA = null;
        try {
            if (a(bxVar.a, str)) {
                return;
            }
            File file = new File(bxVar.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            bm bmVarA = bm.a(file, bxVar.b);
            try {
                bmVarA.a(bxVar.d);
                byte[] bArrB = bxVar.e.b(bArr);
                bm.a aVarB = bmVarA.b(str);
                outputStreamA = aVarB.a();
                outputStreamA.write(bArrB);
                aVarB.b();
                bmVarA.c();
                try {
                    outputStreamA.close();
                } catch (Throwable th) {
                }
                try {
                    bmVarA.close();
                } catch (Throwable th2) {
                }
            } catch (Throwable th3) {
                if (outputStreamA != null) {
                    try {
                        outputStreamA.close();
                    } catch (Throwable th22) {
                    }
                }
                if (bmVarA == null) {
                    throw th3;
                }
                try {
                    bmVarA.close();
                    throw th3;
                } finally {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th22);
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public static boolean a(String str, String str2) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(".0");
            return new File(str, StringBuilderCache.release(sb)).exists();
        } catch (Throwable th) {
            aw.b(th, "leg", "fet");
            return false;
        }
    }

    public static byte[] a(bm bmVar, bx bxVar, List<String> list) {
        try {
            File fileB = bmVar.b();
            if (fileB != null && fileB.exists()) {
                int length = 0;
                for (String str : fileB.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrA = cd.a(bmVar, str2);
                        length += bArrA.length;
                        list.add(str2);
                        if (length > bxVar.f.b()) {
                            break;
                        }
                        bxVar.g.b(bArrA);
                    }
                }
                if (length <= 0) {
                    return null;
                }
                return bxVar.g.a();
            }
        } catch (Throwable th) {
            aw.b(th, "leg", "gCo");
        }
        return new byte[0];
    }
}
