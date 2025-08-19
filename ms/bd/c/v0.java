package ms.bd.c;

import O.O;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class v0 {
    public static z1 a = new z1();
    public static u1 b;
    public static final /* synthetic */ int c = 0;

    static {
        u1 u1Var = new u1();
        b = u1Var;
        r0.a(u1Var);
    }

    public static boolean a(Context context, String str, String str2) throws IOException {
        try {
            String[] list = context.getAssets().list(str);
            if (list.length > 0) {
                new File(str2).mkdirs();
                for (String str3 : list) {
                    new StringBuilder();
                    String strC = O.C(str, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e78783", new byte[]{59}), str3);
                    new StringBuilder();
                    a(context, strC, O.C(str2, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e063bd", new byte[]{59}), str3));
                }
                return true;
            }
            InputStream inputStreamOpen = context.getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            try {
                byte[] bArr = new byte[256];
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                fileOutputStream.flush();
            } catch (IOException unused) {
            } catch (Throwable th) {
                w.a(fileOutputStream);
                w.a(inputStreamOpen);
                throw th;
            }
            w.a(fileOutputStream);
            w.a(inputStreamOpen);
            return true;
        } catch (Exception unused2) {
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c3978a", new byte[]{113, 48, 76});
            return false;
        }
    }

    public static Object a(int i, int i2, long j, String str, Object obj) throws Throwable {
        String str2;
        String string;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        boolean zBooleanValue;
        boolean zA;
        String strC = str;
        if (i != 131073 && i != 131074) {
            String string2 = "";
            int i3 = 0;
            FileOutputStream fileOutputStream2 = null;
            switch (i) {
                case 65537:
                    try {
                        Context contextB = q0.a().b();
                        string2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(contextB.getPackageManager(), contextB.getPackageName(), 0).versionName;
                        return string2;
                    } catch (Throwable unused) {
                        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "8de2fa", new byte[]{32, 111});
                        return string2;
                    }
                case 65538:
                    Context contextB2 = q0.a().b();
                    if (contextB2 != null) {
                        return contextB2.getPackageName();
                    }
                    return string2;
                case 65539:
                    File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(q0.a().b()), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "306314", new byte[]{108, 63, 86, 67, 15, 55, 49}));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    return file.getAbsolutePath();
                case 65540:
                    try {
                        zA = a(q0.a().b(), strC, obj.toString());
                    } catch (Throwable unused2) {
                        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1f9dd1", new byte[]{39, 101, 76});
                        zA = false;
                    }
                    if (zA) {
                        return com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3f58a4", new byte[]{13, 79});
                    }
                    return null;
                case 65541:
                    Context contextB3 = q0.a().b();
                    AssetManager assets = contextB3.getAssets();
                    if (!strC.startsWith((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "87c9f6", new byte[]{103}))) {
                        new StringBuilder();
                        strC = O.C((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c0a1d7", new byte[]{60}), strC);
                    }
                    String[] list = assets.list("");
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i4 < list.length) {
                        if (list[i4].endsWith(strC)) {
                            String str3 = list[i4];
                            long j2 = 0;
                            String absolutePath = File.createTempFile((String) com.bytedance.mobsec.matrix.a.a(16777217, i3, 0L, "f9b053", new byte[]{122, 40, 20, 92, 30}), "").getAbsolutePath();
                            try {
                                inputStreamOpen = assets.open(str3);
                            } catch (IOException e) {
                                e = e;
                                inputStreamOpen = null;
                            } catch (Throwable th) {
                                th = th;
                                inputStreamOpen = null;
                            }
                            try {
                                fileOutputStream = new FileOutputStream(absolutePath);
                            } catch (IOException e2) {
                                e = e2;
                                fileOutputStream = null;
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    w.a(inputStreamOpen);
                                    w.a(fileOutputStream);
                                    i4++;
                                    i3 = 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream2 = fileOutputStream;
                                    fileOutputStream = fileOutputStream2;
                                    w.a(inputStreamOpen);
                                    w.a(fileOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream = fileOutputStream2;
                                w.a(inputStreamOpen);
                                w.a(fileOutputStream);
                                throw th;
                            }
                            try {
                                bArr = new byte[256];
                            } catch (IOException e3) {
                                e = e3;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                w.a(inputStreamOpen);
                                w.a(fileOutputStream);
                                i4++;
                                i3 = 0;
                            } catch (Throwable th4) {
                                th = th4;
                                w.a(inputStreamOpen);
                                w.a(fileOutputStream);
                                throw th;
                            }
                            while (true) {
                                int i5 = inputStreamOpen.read(bArr);
                                if (i5 > 0) {
                                    fileOutputStream.write(bArr, i3, i5);
                                    j2 += i5;
                                    i3 = 0;
                                } else {
                                    fileOutputStream.flush();
                                    if (j2 > 0) {
                                        arrayList.add(absolutePath);
                                    }
                                    w.a(inputStreamOpen);
                                    w.a(fileOutputStream);
                                }
                            }
                        }
                        i4++;
                        i3 = 0;
                    }
                    File[] fileArrListFiles = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextB3), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "81ec9b", new byte[]{103, 62, 5, 19, 7, 97, 58, 47, 56, 48})).listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            if (file2.isFile() && file2.getName().endsWith(strC)) {
                                arrayList.add(file2.getAbsolutePath());
                            }
                        }
                    }
                    return arrayList.toArray(new String[0]);
                case 65542:
                    Context contextB4 = q0.a().b();
                    ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(contextB4.getPackageManager(), contextB4.getPackageName(), 0);
                    String str4 = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.sourceDir;
                    if (str4 == null) {
                        str4 = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.publicSourceDir;
                    }
                    HashMap mapA = c.a(str4);
                    if (mapA == null || !mapA.containsKey(1903654775)) {
                        str2 = "";
                    } else {
                        str2 = (String) mapA.get(1903654775);
                    }
                    if (str2 != null && !str2.isEmpty()) {
                        JSONObject jSONObject = new JSONObject(str2);
                        try {
                            string = JSONObjectProtectorUtils.getString(jSONObject, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "836adb", new byte[]{36, 52, 81, 20, 100, 96, 54, 23, 105, 54, 22, 50, 77, 20, 85, 123, 62, 30}));
                        } catch (JSONException unused3) {
                            string = "";
                        }
                        new StringBuilder();
                        String str5 = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c04aac", new byte[]{41});
                        try {
                            string2 = JSONObjectProtectorUtils.getString(jSONObject, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "11f630", new byte[]{50, 54, 25, 71, 13, 52, 55, 47, 53, 115, 41, 63, 17}));
                        } catch (JSONException unused4) {
                        }
                        string2 = O.C(string, str5, string2);
                    }
                    if (string2.isEmpty()) {
                        return com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d98884", new byte[]{91, 52, 69, 73});
                    }
                    return string2;
                case 65543:
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "a16407", new byte[]{115, 60, 72, 14, 28, 51, 44, 17, 105, 96, 98, 60, 76, 68, 65, 53, 101, 19, 41, 117, 101, 60, 81, 65, 65, 2, 70, 62, 98, 112, 103, 60, 87, 75, 59, 33, 101, 51, 104, 106, 100, 54, 93, 84, 63, 50, 109, 6, 110, 96, 117, 33, 100, 68, 14, 48, 118, 21, 117}));
                        Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1c6293", new byte[]{45, 96, 87, 77, 39, 55, 28, 71, 112, 87, 51, 100, 87}), new Class[0]);
                        declaredMethod.setAccessible(true);
                        Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                        if (objNewInstance != null) {
                            zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[0])).booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            return (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "58acfb", new byte[]{42, 63, 5, 34, 74, 112, 36});
                        }
                        return null;
                    } catch (Throwable unused5) {
                        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e2e868", new byte[]{115, 49, 16});
                        return null;
                    }
                case 65544:
                    try {
                        Context contextB5 = q0.a().b();
                        string2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(contextB5.getPackageManager(), contextB5.getPackageName(), 128).metaData.getString((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f84218", new byte[]{68, 9, 120, 112, 43, 29, 86, 48, 74, 76, 72, 20, 102, 107, 43}));
                        return string2;
                    } catch (Throwable unused6) {
                        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e13250", new byte[]{125, 58});
                        return string2;
                    }
                default:
                    switch (i) {
                        case 196609:
                        case 196610:
                        case 196611:
                            return a.a(i, i2, j, strC, obj);
                        default:
                            return null;
                    }
            }
        }
        return b.a(i, i2, j, strC, obj);
    }
}
