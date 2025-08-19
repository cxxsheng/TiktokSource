package com.bytedance.mira.plugin;

import X.C21714719rq;
import X.C21714919rs;
import X.C2319741FkP;
import X.C2320001Fkp;
import X.C2320021Fkr;
import X.C440040H7f;
import X.C444690HPc;
import X.C457700HqP;
import X.C458010Hqu;
import X.C458640Hrv;
import X.C458800HsB;
import X.C458990HsU;
import X.C459000HsV;
import X.C459040HsZ;
import X.C459080Hsd;
import X.C459090Hse;
import X.C459140Hsj;
import X.C459260Hsv;
import X.C459270Hsw;
import X.C459310Ht0;
import X.InterfaceC459070Hsc;
import Y.AComparatorS64S0000000_10;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.helper.NativeLibHelper;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class Plugin implements Parcelable {
    public static final Parcelable.Creator<Plugin> CREATOR = new Parcelable.Creator<Plugin>() { // from class: X.0HsY
        @Override // android.os.Parcelable.Creator
        public final Plugin[] newArray(int i) {
            return new Plugin[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Plugin createFromParcel(Parcel parcel) {
            return new Plugin(parcel);
        }
    };
    public final Object A;
    public final Object B;
    public final Object C;
    public final AtomicBoolean D;
    public Handler E;
    public final String a;
    public String b;
    public int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final int g;
    public final String h;
    public final List<String> i;
    public final int j;
    public final int k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8075m;
    public volatile int n;
    public final String o;
    public final String p;
    public final boolean q;
    public final boolean r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f8076t;
    public final String u;
    public String v;
    public final JSONObject w;
    public volatile boolean x;
    public final AtomicInteger y;
    public final AtomicInteger z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean LJIILJJIL() {
        if (this.n == 8) {
            return true;
        }
        return false;
    }

    public final boolean LJIILL() {
        if (this.n >= 4) {
            return true;
        }
        return false;
    }

    public final boolean LJIIZILJ() {
        if (this.n < 4) {
            return true;
        }
        return false;
    }

    public final String LJIIJ() {
        if (!this.x) {
            LJIIJJI();
        }
        if (LJIIIZ() > 0) {
            return C458990HsU.LIZJ().LIZLLL(this.a);
        }
        return "";
    }

    public final boolean LJIILLIIL() {
        if (this.d == 1 || this.f || (!TextUtils.isEmpty(this.l) && this.f8075m > 0)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.a;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return (((((((iHashCode * 31) + this.c) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0)) * 31) + (this.f8076t ? 1 : 0);
    }

    public final void LIZIZ() {
        if (!C440040H7f.LIZJ(Mira.LIZ)) {
            return;
        }
        C458990HsU.LIZJ().LJIIJ(this.a, "");
        C21714919rs.LIZ(new File(C458640Hrv.LIZ(this.a, "backup")));
    }

    public final File LJIIIIZZ() {
        String strLIZIZ = C458640Hrv.LIZIZ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Mira.LIZ), ".internal"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(".apk");
        return new File(strLIZIZ, StringBuilderCache.release(sb));
    }

    public final void LJJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Plugin onPluginInitStart pkg=");
        sb.append(this.a);
        MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
        List<InterfaceC459070Hsc> list = C457700HqP.LIZ().LJIIIIZZ;
        if (list != null && list.size() > 0) {
            Iterator<InterfaceC459070Hsc> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZ(this);
            }
        }
    }

    public final void LJJIII() {
        try {
            C21714919rs.LIZ(LJIIIIZZ());
            MiraLogger.LIZJ("mira/init", "Plugin removeInternalCopyFile successful");
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Plugin removeInternalCopyFile failed. ");
            sb.append(this.a);
            MiraLogger.LIZIZ("mira/init", StringBuilderCache.release(sb), e);
        }
    }

    public Plugin() {
        this.c = -1;
        this.e = true;
        this.i = new ArrayList();
        this.k = UserPublishActiveness.INVALID_VALUE;
        this.n = 1;
        this.y = new AtomicInteger(0);
        this.z = new AtomicInteger(0);
        this.A = new Object();
        this.B = new Object();
        this.C = new Object();
        this.D = new AtomicBoolean(false);
    }

    public final boolean LJI() {
        if (!LJIILLIIL() || !C440040H7f.LIZJ(Mira.LIZ)) {
            return false;
        }
        C458990HsU c458990HsULIZJ = C458990HsU.LIZJ();
        String str = this.a;
        c458990HsULIZJ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OFFLINE_");
        sb.append(C458010Hqu.LIZIZ().LIZIZ);
        sb.append("_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OFFLINE_VERSION_");
        sb2.append(C458010Hqu.LIZIZ().LIZIZ);
        sb2.append("_");
        sb2.append(str);
        String strRelease2 = StringBuilderCache.release(sb2);
        if (c458990HsULIZJ.LIZ.getBoolean(strRelease, false)) {
            int i = c458990HsULIZJ.LIZ.getInt(strRelease2, 0);
            SharedPreferences sharedPreferences = c458990HsULIZJ.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("INTERNAL_VERSION_");
            sb3.append(str);
            if (sharedPreferences.getInt(StringBuilderCache.release(sb3), 0) == i) {
                return false;
            }
        }
        return true;
    }

    public final int LJIIIZ() {
        if (TextUtils.isEmpty(this.v)) {
            this.v = C458640Hrv.LJIIIIZZ(this.a);
        }
        File[] fileArrListFiles = new File(this.v).listFiles(new FileFilter() { // from class: X.0Hsb
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                if (file != null && file.getName().matches("^version-(\\d+)$")) {
                    return true;
                }
                return false;
            }
        });
        int i = -1;
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file : fileArrListFiles) {
                int i2 = Integer.parseInt(file.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]);
                if (i2 > i && C458990HsU.LIZJ().LJII(i2, this.a) && new File(C458640Hrv.LJIIL(i2, this.a)).exists()) {
                    i = i2;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Plugin getInstalledMaxVersion, pkg=");
        sb.append(this.a);
        sb.append(", maxVer=");
        sb.append(i);
        MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
        return i;
    }

    public final String toString() {
        String string = super.toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Plugin{pkg=");
        sb.append(this.a);
        sb.append(", ver=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", life=");
        sb.append(this.n);
        sb.append(", address=");
        sb.append(string);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL() {
        if (C440040H7f.LIZJ(Mira.LIZ)) {
            C458990HsU c458990HsULIZJ = C458990HsU.LIZJ();
            String str = this.a;
            SharedPreferences sharedPreferences = c458990HsULIZJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DELETED_");
            sb.append(str);
            if (sharedPreferences.getBoolean(StringBuilderCache.release(sb), false)) {
                C458990HsU c458990HsULIZJ2 = C458990HsU.LIZJ();
                String str2 = this.a;
                SharedPreferences.Editor editorEdit = c458990HsULIZJ2.LIZ.edit();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DELETED_");
                sb2.append(str2);
                editorEdit.remove(StringBuilderCache.release(sb2));
                editorEdit.apply();
                C458990HsU c458990HsULIZJ3 = C458990HsU.LIZJ();
                String str3 = this.a;
                SharedPreferences sharedPreferences2 = c458990HsULIZJ3.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("DELETE_REASON_");
                sb3.append(str3);
                LJ(sharedPreferences2.getInt(StringBuilderCache.release(sb3), 41004));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Plugin deleteIfNeeded ");
                sb4.append(this.a);
                MiraLogger.LJ("mira/init", StringBuilderCache.release(sb4));
            }
        }
    }

    public final boolean LJIJ() {
        if (TextUtils.isEmpty(this.a)) {
            MiraLogger.LIZIZ("mira", "Plugin isValid missing mPackageName.", null);
            return false;
        }
        if (this.d == 1) {
            if (this.f8075m <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Plugin isValid[");
                sb.append(this.a);
                sb.append("] missing internalPluginVersion.");
                MiraLogger.LIZIZ("mira", StringBuilderCache.release(sb), null);
                return false;
            }
            if (TextUtils.isEmpty(this.l)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Plugin isValid[");
                sb2.append(this.a);
                sb2.append("] missing internalPluginMD5.");
                MiraLogger.LIZIZ("mira", StringBuilderCache.release(sb2), null);
                return false;
            }
        }
        if (this.f8075m > 0 && TextUtils.isEmpty(this.l)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Plugin isValid[");
            sb3.append(this.a);
            sb3.append("], mInternalPluginVersion = ");
            sb3.append(this.f8075m);
            sb3.append(" && mInternalPluginMD5 == ");
            sb3.append(this.l);
            sb3.append(".");
            MiraLogger.LIZIZ("mira", StringBuilderCache.release(sb3), null);
            return false;
        }
        if (this.f8075m > 0 || TextUtils.isEmpty(this.l)) {
            return true;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Plugin isValid[");
        sb4.append(this.a);
        sb4.append("], mInternalPluginVersion = ");
        sb4.append(this.f8075m);
        sb4.append(" && mInternalPluginMD5 == ");
        sb4.append(this.l);
        sb4.append(".");
        MiraLogger.LIZIZ("mira", StringBuilderCache.release(sb4), null);
        return false;
    }

    public final File LJJII() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("plugins/");
            sb.append(this.a);
            sb.append(".jar");
            String strRelease = StringBuilderCache.release(sb);
            File fileLJIIIIZZ = LJIIIIZZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Plugin releaseCopyFile ");
            sb2.append(strRelease);
            sb2.append(" --> ");
            sb2.append(fileLJIIIIZZ.getAbsolutePath());
            MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb2));
            C444690HPc.LJ(Mira.LIZ.getAssets().open(strRelease), new FileOutputStream(fileLJIIIIZZ), 0L);
            if (fileLJIIIIZZ.exists()) {
                return fileLJIIIIZZ;
            }
        } catch (Exception e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Plugin releaseCopyFile failed. ");
            sb3.append(this.a);
            MiraLogger.LIZIZ("mira/init", StringBuilderCache.release(sb3), e);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Plugin releaseCopyFile not exist. ");
        sb4.append(this.a);
        MiraLogger.LJ("mira/init", StringBuilderCache.release(sb4));
        return null;
    }

    public final void LJIIJJI() {
        boolean zLJI;
        boolean z;
        boolean z2;
        if (this.x) {
            return;
        }
        synchronized (this.C) {
            if (this.x) {
                return;
            }
            LJJ();
            int i = C458010Hqu.LIZIZ().LIZIZ;
            C459000HsV c459000HsVLIZIZ = C459000HsV.LIZIZ();
            String str = this.a;
            SharedPreferences sharedPreferences = c459000HsVLIZIZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ROM_LAST_");
            sb.append(str);
            if (!TextUtils.isEmpty(sharedPreferences.getString(StringBuilderCache.release(sb), ""))) {
                C459000HsV c459000HsVLIZIZ2 = C459000HsV.LIZIZ();
                String str2 = this.a;
                SharedPreferences sharedPreferences2 = c459000HsVLIZIZ2.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ROM_LAST_");
                sb2.append(str2);
                String string = sharedPreferences2.getString(StringBuilderCache.release(sb2), "");
                String str3 = Build.VERSION.INCREMENTAL;
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(str3)) {
                    TextUtils.equals(string, str3);
                }
            } else {
                C458990HsU c458990HsULIZJ = C458990HsU.LIZJ();
                String string2 = c458990HsULIZJ.LIZ.getString("ROM_LAST", "");
                String str4 = Build.VERSION.INCREMENTAL;
                SharedPreferences.Editor editorEdit = c458990HsULIZJ.LIZ.edit();
                editorEdit.putString("ROM_LAST", str4);
                editorEdit.apply();
                if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(str4)) {
                    string2.equals(str4);
                }
            }
            if (C459000HsV.LIZIZ().LIZJ(this.a)) {
                C459000HsV c459000HsVLIZIZ3 = C459000HsV.LIZIZ();
                String str5 = this.a;
                SharedPreferences sharedPreferences3 = c459000HsVLIZIZ3.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("UPDATE_VERSION_CODE_");
                sb3.append(str5);
                sharedPreferences3.getInt(StringBuilderCache.release(sb3), -1);
            } else {
                C458990HsU.LIZJ().LIZ.getInt("__UPDATE_VERSION_CODE__", -1);
            }
            C459000HsV c459000HsVLIZIZ4 = C459000HsV.LIZIZ();
            String str6 = this.a;
            SharedPreferences sharedPreferences4 = c459000HsVLIZIZ4.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("HOST_ABI_");
            sb4.append(str6);
            if (!TextUtils.isEmpty(sharedPreferences4.getString(StringBuilderCache.release(sb4), ""))) {
                zLJI = C459000HsV.LIZIZ().LIZLLL(this.a);
            } else {
                zLJI = C458990HsU.LIZJ().LJI();
            }
            boolean z3 = false;
            if (C459000HsV.LIZIZ().LIZJ(this.a)) {
                C459000HsV c459000HsVLIZIZ5 = C459000HsV.LIZIZ();
                String str7 = this.a;
                SharedPreferences sharedPreferences5 = c459000HsVLIZIZ5.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("UPDATE_VERSION_CODE_");
                sb5.append(str7);
                if (i < sharedPreferences5.getInt(StringBuilderCache.release(sb5), -1)) {
                    z = true;
                }
                z = false;
            } else if (i < C458990HsU.LIZJ().LIZ.getInt("__UPDATE_VERSION_CODE__", -1)) {
                z = true;
            } else {
                z = false;
            }
            LIZJ(z);
            LIZLLL();
            int[] iArrLJII = LJII(i, zLJI);
            int i2 = iArrLJII[0];
            int i3 = iArrLJII[1];
            if (i2 >= 0) {
                LJJIIJ(i2);
            } else if (LJI()) {
                C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
                String str8 = this.a;
                if ((c458800HsB.LJJIFFI == null || !(!Objects.equals(str8, "com.ss.android.ugc.aweme.cjplugin"))) && LJIILIIL(null)) {
                    i2 = this.c;
                    i3 = i2;
                }
            }
            if (i2 >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i3 >= 0) {
                z3 = true;
            }
            if (C457700HqP.LIZ().LIZLLL.LJIIJ) {
                if (!z2) {
                    if (z3) {
                        LIZIZ();
                        LJIJI(i3);
                    }
                } else {
                    LIZIZ();
                }
            } else {
                LIZIZ();
            }
            LJFF(i2);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Plugin loadPlugins result=");
            sb6.append(this);
            MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb6));
            if (C440040H7f.LIZJ(Mira.LIZ)) {
                C459000HsV c459000HsVLIZIZ6 = C459000HsV.LIZIZ();
                String str9 = this.a;
                SharedPreferences.Editor editorEdit2 = c459000HsVLIZIZ6.LIZ.edit();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("ROM_LAST_");
                sb7.append(str9);
                editorEdit2.putString(StringBuilderCache.release(sb7), Build.VERSION.INCREMENTAL);
                editorEdit2.apply();
                C459000HsV c459000HsVLIZIZ7 = C459000HsV.LIZIZ();
                String str10 = this.a;
                SharedPreferences.Editor editorEdit3 = c459000HsVLIZIZ7.LIZ.edit();
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("UPDATE_VERSION_CODE_");
                sb8.append(str10);
                editorEdit3.putInt(StringBuilderCache.release(sb8), i);
                editorEdit3.apply();
                C459000HsV.LIZIZ().LJ(this.a);
                C459000HsV.LIZIZ().LJFF(this.a, C459260Hsv.LIZ(Mira.LIZ));
            }
            this.x = true;
        }
    }

    public final <T> T LJJIFFI(String str) {
        T t2;
        JSONObject jSONObject = this.w;
        if (jSONObject == null || (t2 = (T) jSONObject.opt(str)) == null) {
            return null;
        }
        return t2;
    }

    public final void LIZJ(boolean z) {
        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
        if (c458800HsB != null && c458800HsB.LJJIZ && C440040H7f.LIZJ(Mira.LIZ) && LJIILLIIL() && z) {
            LJ(41005);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Plugin deleteIfHostDowngradeWithInternalPlugin, pkg=");
            sb.append(this.a);
            MiraLogger.LJ("mira/init", StringBuilderCache.release(sb));
        }
    }

    public final void LJ(final int i) {
        if (TextUtils.isEmpty(this.v)) {
            this.v = C458640Hrv.LJIIIIZZ(this.a);
        }
        new File(this.v).listFiles(new FileFilter() { // from class: X.0HsI
            @Override // java.io.FileFilter
            public final boolean accept(File file) throws NumberFormatException {
                if (file.getName().matches("^version-(\\d+)$")) {
                    int i2 = Integer.parseInt(file.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]);
                    C459140Hsj.LIZIZ().LIZLLL(i, i2, System.currentTimeMillis(), this.LIZIZ.a);
                    C458990HsU.LIZJ().LJIIIZ(i2, this.LIZIZ.a, false);
                    C458990HsU.LIZJ().LJIIL(i2, this.LIZIZ.a, "");
                }
                return false;
            }
        });
        C21714919rs.LIZ(new File(this.v));
    }

    public final void LJFF(int i) {
        if (C440040H7f.LIZJ(Mira.LIZ)) {
            if (TextUtils.isEmpty(this.v)) {
                this.v = C458640Hrv.LJIIIIZZ(this.a);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("version-");
            sb.append(i);
            final String strRelease = StringBuilderCache.release(sb);
            new File(this.v).listFiles(new FileFilter() { // from class: X.0HsG
                @Override // java.io.FileFilter
                public final boolean accept(File file) throws NumberFormatException {
                    if (file != null && !strRelease.equals(file.getName()) && !"data".equals(file.getName()) && !"backup".equals(file.getName())) {
                        C21714919rs.LIZ(new File(file.getAbsolutePath()));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Plugin deleteOtherExpired ");
                        sb2.append(file.getAbsolutePath());
                        MiraLogger.LJ("mira/init", StringBuilderCache.release(sb2));
                        if (file.getName().matches("^version-(\\d+)$")) {
                            int i2 = Integer.parseInt(file.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]);
                            C459140Hsj.LIZIZ().LIZLLL(41002, i2, System.currentTimeMillis(), this.LIZIZ.a);
                            C458990HsU.LIZJ().LJIIIZ(i2, this.LIZIZ.a, false);
                            C458990HsU.LIZJ().LJIIL(i2, this.LIZIZ.a, "");
                        }
                    }
                    return false;
                }
            });
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Plugin plugin = (Plugin) obj;
        if (this.c != plugin.c || this.q != plugin.q || this.r != plugin.r || this.f8076t != plugin.f8076t) {
            return false;
        }
        String str = this.a;
        String str2 = plugin.a;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public static void LJIJJLI(C459080Hsd c459080Hsd) {
        C459040HsZ c459040HsZ;
        if (c459080Hsd != null && (c459040HsZ = c459080Hsd.LIZ.b) != null) {
            String str = C459040HsZ.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local download start : ");
            sb.append(c459040HsZ.LIZ);
            sb.append(" : ");
            sb.append(c459040HsZ.LIZIZ);
            MiraLogger.LIZ(str, StringBuilderCache.release(sb));
            C2319741FkP.LIZ().getClass();
            C2319741FkP.LIZJ.LIZJ(10000, c459040HsZ.LIZ, c459040HsZ.LIZIZ, -1L, -1, null, System.currentTimeMillis(), -1, null, null);
        }
    }

    public final boolean LJIILIIL(C459080Hsd c459080Hsd) {
        if (LJIILL()) {
            return true;
        }
        if (!this.D.compareAndSet(false, true)) {
            return false;
        }
        try {
            LJIJJLI(c459080Hsd);
            File fileLJJII = LJJII();
            if (fileLJJII != null) {
                LJIL(c459080Hsd, fileLJJII);
                boolean zLJIIL = LJIIL(fileLJJII, null, true);
                if (zLJIIL) {
                    C458990HsU c458990HsULIZJ = C458990HsU.LIZJ();
                    String str = this.a;
                    int i = this.c;
                    SharedPreferences.Editor editorEdit = c458990HsULIZJ.LIZ.edit();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("INTERNAL_VERSION_");
                    sb.append(str);
                    editorEdit.putInt(StringBuilderCache.release(sb), i);
                    editorEdit.apply();
                }
                return zLJIIL;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("release apk failed, pkg=");
            sb2.append(this.a);
            LJIJJ(c459080Hsd, new IOException(StringBuilderCache.release(sb2)));
            return false;
        } finally {
            this.D.set(false);
        }
    }

    public final void LJJIIJ(int i) {
        String strValueOf;
        this.c = i;
        this.n = 4;
        try {
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            if (c458800HsB != null && c458800HsB.LJJIIZI) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append("_");
                sb.append(C458990HsU.LIZJ().LJ(this.c, this.a));
                strValueOf = StringBuilderCache.release(sb);
            } else {
                strValueOf = C459310Ht0.LIZIZ(128, new File(C458640Hrv.LJIIL(this.c, this.a))).applicationInfo.metaData.getString("sld_release_build", "empty");
            }
        } catch (Throwable th) {
            strValueOf = String.valueOf(th);
        }
        this.b = strValueOf;
    }

    public Plugin(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        JSONObject jSONObject;
        this.c = -1;
        this.e = true;
        this.i = new ArrayList();
        this.k = UserPublishActiveness.INVALID_VALUE;
        this.n = 1;
        this.y = new AtomicInteger(0);
        this.z = new AtomicInteger(0);
        this.A = new Object();
        this.B = new Object();
        this.C = new Object();
        this.D = new AtomicBoolean(false);
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.i = parcel.createStringArrayList();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readString();
        this.f8075m = parcel.readInt();
        this.n = parcel.readInt();
        this.o = parcel.readString();
        this.p = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.g = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.q = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.r = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.s = z4;
        try {
            String string = parcel.readString();
            if (string == null) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject(string);
            }
            this.w = jSONObject;
        } catch (Exception unused) {
            this.w = null;
        }
        this.f8076t = parcel.readByte() != 0;
        this.u = parcel.readString();
    }

    public final void LJIJI(int i) {
        if (!C440040H7f.LIZJ(Mira.LIZ) || !C458990HsU.LIZJ().LJII(i, this.a)) {
            return;
        }
        String strLJIIL = C458640Hrv.LJIIL(i, this.a);
        File file = new File(strLJIIL);
        if (!file.exists()) {
            return;
        }
        String strLJ = C458990HsU.LIZJ().LJ(i, this.a);
        if (TextUtils.isEmpty(strLJ)) {
            strLJ = C458990HsU.LIZJ().LIZLLL(this.a);
        }
        C458990HsU.LIZJ().LJIIJ(this.a, strLJ);
        String strLIZJ = C458640Hrv.LIZJ(this.a);
        try {
            boolean zRenameTo = file.renameTo(new File(strLIZJ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Plugin safeRename pkg=");
            sb.append(this.a);
            sb.append(" success~");
            MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
            if (zRenameTo) {
                C21714919rs.LIZ(new File(C458640Hrv.LJIIIZ(i, this.a)));
                C458990HsU.LIZJ().LJIIIZ(i, this.a, false);
                C458990HsU.LIZJ().LJIIL(i, this.a, "");
                return;
            }
        } catch (Throwable th) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Plugin safeRename pkg=");
            sb2.append(this.a);
            sb2.append(" error=");
            sb2.append(th.toString());
            MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb2));
        }
        try {
            C444690HPc.LIZJ(strLJIIL, strLIZJ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Plugin safeCopy pkg=");
            sb3.append(this.a);
            sb3.append(" success~");
            MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb3));
        } catch (Throwable th2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Plugin safeCopy pkg=");
            sb4.append(this.a);
            sb4.append(" error=");
            sb4.append(th2.toString());
            MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb4));
        }
    }

    public Plugin(JSONObject jSONObject) {
        this.c = -1;
        this.e = true;
        this.i = new ArrayList();
        this.k = UserPublishActiveness.INVALID_VALUE;
        this.n = 1;
        this.y = new AtomicInteger(0);
        this.z = new AtomicInteger(0);
        this.A = new Object();
        this.B = new Object();
        this.C = new Object();
        this.D = new AtomicBoolean(false);
        this.a = jSONObject.optString("packageName");
        this.d = jSONObject.optInt("pluginType");
        this.e = jSONObject.optBoolean("shareRes", true);
        this.h = jSONObject.optString("classToVerify");
        this.l = jSONObject.optString("internalPluginMD5");
        this.f8075m = jSONObject.optInt("internalPluginVersion", 0);
        this.o = jSONObject.optString("routerModuleName");
        this.p = jSONObject.optString("routerRegExp");
        this.j = jSONObject.optInt("minVersionCode", 0);
        this.k = jSONObject.optInt("maxVersionCode", UserPublishActiveness.INVALID_VALUE);
        this.q = jSONObject.optBoolean("loadAsHostClass", false);
        this.r = jSONObject.optBoolean("disabledInDebug", false);
        this.f = jSONObject.optBoolean("internalAsSo", false);
        this.g = jSONObject.optInt("reinstallIfRomUpdate", 0);
        this.s = jSONObject.optBoolean("enableDeleteNativeEntry", false);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("extraPackages");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.i.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extraData");
        if (jSONObjectOptJSONObject != null) {
            this.w = jSONObjectOptJSONObject;
        }
        this.f8076t = jSONObject.optBoolean("enableSoLink", false);
        this.u = jSONObject.optString("soLinkConfig");
    }

    public final void LJJI(PackageInfo packageInfo, File file) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Plugin onPluginInitStart pkg=");
        sb.append(this.a);
        MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
        List<InterfaceC459070Hsc> list = C457700HqP.LIZ().LJIIIIZZ;
        if (list != null && list.size() > 0) {
            Iterator<InterfaceC459070Hsc> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(this, file, packageInfo);
            }
        }
    }

    public static void LJIL(C459080Hsd c459080Hsd, File file) {
        C459040HsZ c459040HsZ;
        if (c459080Hsd != null && (c459040HsZ = c459080Hsd.LIZ.b) != null) {
            String str = C459040HsZ.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local download success : ");
            sb.append(c459040HsZ.LIZ);
            sb.append(" : ");
            sb.append(c459040HsZ.LIZIZ);
            MiraLogger.LIZ(str, StringBuilderCache.release(sb));
            C2319741FkP.LIZ().getClass();
            C2319741FkP.LIZJ.LIZJ(11000, c459040HsZ.LIZ, c459040HsZ.LIZIZ, 0L, -1, null, System.currentTimeMillis(), -1, null, null);
            C2320001Fkp c2320001Fkp = new C2320001Fkp(c459040HsZ.LIZ, c459040HsZ.LIZIZ, 3);
            c2320001Fkp.LIZLLL = file.length();
            c2320001Fkp.LJ = file.length();
            c2320001Fkp.LJFF = 0L;
            C2320021Fkr.LIZ().LIZJ(c2320001Fkp);
            if (C458010Hqu.LIZIZ().LIZJ(c459040HsZ.LIZ).LJIIZILJ()) {
                C2320021Fkr.LIZ().LIZIZ(c2320001Fkp);
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeStringList(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeString(this.l);
        parcel.writeInt(this.f8075m);
        parcel.writeInt(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.g);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        JSONObject jSONObject = this.w;
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        parcel.writeByte(this.f8076t ? (byte) 1 : (byte) 0);
        parcel.writeString(this.u);
    }

    public static void LJIJJ(C459080Hsd c459080Hsd, Exception exc) {
        C459040HsZ c459040HsZ;
        if (c459080Hsd != null && (c459040HsZ = c459080Hsd.LIZ.b) != null) {
            String str = C459040HsZ.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local download onFailed : ");
            sb.append(c459040HsZ.LIZ);
            sb.append(" : ");
            sb.append(c459040HsZ.LIZIZ);
            sb.append(" => \n\t e : ");
            sb.append(exc.toString());
            MiraLogger.LIZ(str, StringBuilderCache.release(sb));
            C2320001Fkp c2320001Fkp = new C2320001Fkp(c459040HsZ.LIZ, c459040HsZ.LIZIZ, 6);
            c2320001Fkp.LJI = -100;
            c2320001Fkp.LJIIIIZZ = exc;
            C2320021Fkr.LIZ().LIZJ(c2320001Fkp);
            if (C458010Hqu.LIZIZ().LIZJ(c459040HsZ.LIZ).LJIIZILJ()) {
                C2320021Fkr.LIZ().LIZIZ(c2320001Fkp);
            }
            C2319741FkP.LIZ().getClass();
            C2319741FkP.LIZJ.LIZJ(12007, c459040HsZ.LIZ, c459040HsZ.LIZIZ, -1L, -1, exc, System.currentTimeMillis(), -1, null, null);
        }
    }

    public final int[] LJII(int i, boolean z) {
        int i2;
        char c;
        boolean z2;
        boolean z3;
        int iLIZIZ;
        int iLIZ;
        if (TextUtils.isEmpty(this.v)) {
            this.v = C458640Hrv.LJIIIIZZ(this.a);
        }
        File[] fileArrListFiles = new File(this.v).listFiles(new FileFilter() { // from class: X.0Hsa
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                if (file != null && file.getName().matches("^version-(\\d+)$")) {
                    return true;
                }
                return false;
            }
        });
        char c2 = 2;
        if (fileArrListFiles == null) {
            return new int[]{-1, -1};
        }
        int length = fileArrListFiles.length;
        C459090Hse[] c459090HseArr = new C459090Hse[length];
        int i3 = 0;
        while (true) {
            i2 = -1;
            c = 1;
            if (i3 >= fileArrListFiles.length) {
                break;
            }
            try {
                i2 = Integer.parseInt(fileArrListFiles[i3].getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]);
            } catch (Throwable unused) {
            }
            C459090Hse c459090Hse = new C459090Hse();
            c459090Hse.LIZ = i2;
            c459090HseArr[i3] = c459090Hse;
            i3++;
        }
        Arrays.sort(c459090HseArr, new AComparatorS64S0000000_10(6));
        int i4 = length - 1;
        int i5 = -1;
        while (true) {
            if (i4 < 0) {
                break;
            }
            int i6 = c459090HseArr[i4].LIZ;
            if (C458990HsU.LIZJ().LJII(i6, this.a) && new File(C458640Hrv.LJIIL(i6, this.a)).exists()) {
                if (z && !NativeLibHelper.isPluginApkMatchHostAbi(new File(C458640Hrv.LJIIL(i6, this.a)))) {
                    Object[] objArr = new Object[3];
                    objArr[0] = this.a;
                    objArr[c] = Integer.valueOf(i6);
                    objArr[c2] = Integer.valueOf(i);
                    String str = String.format("checkAbi plugin[%s, ver=%s] not match hostAbi", objArr);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Plugin");
                    sb.append(str);
                    MiraLogger.LJ("mira/init", StringBuilderCache.release(sb));
                    z2 = false;
                } else {
                    z2 = true;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Plugin checkAbi, pkg=");
                sb2.append(this.a);
                sb2.append(", ver=");
                sb2.append(this.c);
                sb2.append(", valid=");
                sb2.append(z2);
                MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb2));
                if (z2 && i5 == i2) {
                    i5 = i6;
                }
                if (i6 >= 0 && i6 >= this.j && i6 <= this.k) {
                    if (LJIILLIIL()) {
                        int i7 = this.f8075m;
                        if (i6 < i7) {
                            Object[] objArr2 = new Object[3];
                            objArr2[0] = this.a;
                            objArr2[c] = Integer.valueOf(i6);
                            objArr2[2] = Integer.valueOf(this.f8075m);
                            String str2 = String.format(" checkVersion %s installed ver miss match, maxVer=%s , mInternalPluginVer=%s", objArr2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Plugin");
                            sb3.append(str2);
                            MiraLogger.LJ("mira/init", StringBuilderCache.release(sb3));
                        } else if (i6 == i7) {
                            String strLIZLLL = C458990HsU.LIZJ().LIZLLL(this.a);
                            if (!this.l.equalsIgnoreCase(strLIZLLL)) {
                                Object[] objArr3 = new Object[3];
                                objArr3[0] = this.a;
                                objArr3[c] = strLIZLLL;
                                objArr3[2] = this.l;
                                String str3 = String.format(" checkVersion %s installed md5 miss match, md5=%s , mInternalPluginMD5=%s", objArr3);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("Plugin");
                                sb4.append(str3);
                                MiraLogger.LJ("mira/init", StringBuilderCache.release(sb4));
                            }
                        }
                    }
                    z3 = true;
                    if (z3 && i != -1) {
                        iLIZIZ = C458990HsU.LIZJ().LIZIZ(i6, this.a);
                        iLIZ = C458990HsU.LIZJ().LIZ(i6, this.a);
                        if (i >= iLIZIZ || i > iLIZ) {
                            String str4 = String.format(" checkVersion plugin[%s, ver=%s] is not compatible with host[update_ver_code=%s], hostCompatibleVer=[%s,%s]", this.a, Integer.valueOf(i6), Integer.valueOf(i), Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZ));
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Plugin");
                            sb5.append(str4);
                            MiraLogger.LJ("mira/init", StringBuilderCache.release(sb5));
                            z3 = false;
                        }
                        MiraLogger.LIZJ("mira/init", "Plugin checkVersion, hostCompatMinVer=" + iLIZIZ + ", hostCompatMaxVer=" + iLIZ);
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Plugin checkVersion, hostUpdateCode=");
                    sb6.append(i);
                    MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb6));
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Plugin checkVersion, pkg=");
                    sb7.append(this.a);
                    sb7.append(", ver=");
                    sb7.append(i6);
                    sb7.append(", valid=");
                    sb7.append(z3);
                    MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb7));
                    if (z2 && z3) {
                        i2 = i6;
                        break;
                    }
                }
                z3 = false;
                if (z3) {
                    iLIZIZ = C458990HsU.LIZJ().LIZIZ(i6, this.a);
                    iLIZ = C458990HsU.LIZJ().LIZ(i6, this.a);
                    if (i >= iLIZIZ) {
                    }
                    String str42 = String.format(" checkVersion plugin[%s, ver=%s] is not compatible with host[update_ver_code=%s], hostCompatibleVer=[%s,%s]", this.a, Integer.valueOf(i6), Integer.valueOf(i), Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZ));
                    StringBuilder sb52 = StringBuilderCache.get();
                    sb52.append("Plugin");
                    sb52.append(str42);
                    MiraLogger.LJ("mira/init", StringBuilderCache.release(sb52));
                    z3 = false;
                    MiraLogger.LIZJ("mira/init", "Plugin checkVersion, hostCompatMinVer=" + iLIZIZ + ", hostCompatMaxVer=" + iLIZ);
                }
                StringBuilder sb62 = StringBuilderCache.get();
                sb62.append("Plugin checkVersion, hostUpdateCode=");
                sb62.append(i);
                MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb62));
                StringBuilder sb72 = StringBuilderCache.get();
                sb72.append("Plugin checkVersion, pkg=");
                sb72.append(this.a);
                sb72.append(", ver=");
                sb72.append(i6);
                sb72.append(", valid=");
                sb72.append(z3);
                MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb72));
                if (z2) {
                    continue;
                }
            }
            i4--;
            c2 = 2;
            i2 = -1;
            c = 1;
        }
        if (C457700HqP.LIZ().LIZLLL.LJJJJIZL) {
            String strLIZ = C459260Hsv.LIZ(Mira.LIZ);
            if (TextUtils.isEmpty(strLIZ) || !TextUtils.equals(C459000HsV.LIZIZ().LIZ(this.a), strLIZ)) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("modifyRes by init. ");
                sb8.append(this.a);
                sb8.append(" ");
                sb8.append(i2);
                MiraLogger.LIZ("mira/init", StringBuilderCache.release(sb8));
                StringBuilder sb9 = new StringBuilder();
                int iLIZ2 = C21714719rq.LIZ(new File(C458640Hrv.LJIIL(i2, this.a)), true, sb9);
                if (iLIZ2 != 100 && iLIZ2 != 200) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(" modifyRes by init failed. ");
                    sb10.append((Object) sb9);
                    MiraLogger.LJ("mira/init", StringBuilderCache.release(sb10));
                    i2 = 0;
                }
            }
        }
        int[] iArr = {i2, i5};
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("Plugin getCanUsedVersions, pkg=");
        sb11.append(this.a);
        sb11.append(", ver=");
        sb11.append(Arrays.toString(iArr));
        MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb11));
        return iArr;
    }

    public final boolean LIZ(File file, String str, int i) {
        if (!TextUtils.equals(this.a, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Plugin checkValid ");
            sb.append(str);
            sb.append(" package name not match !!!");
            MiraLogger.LJ("mira/install", StringBuilderCache.release(sb));
            return false;
        }
        if (i >= this.j && i <= this.k) {
            int i2 = C458010Hqu.LIZIZ().LIZIZ;
            if (i2 != -1) {
                int iLIZIZ = C458990HsU.LIZJ().LIZIZ(i, str);
                int iLIZ = C458990HsU.LIZJ().LIZ(i, str);
                if (i2 < iLIZIZ || i2 > iLIZ) {
                    String str2 = String.format(" checkVersion plugin[%s, ver=%s] is not compatible with host[update_ver_code=%s], hostCompatibleVer=[%s,%s]", str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZ));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Plugin");
                    sb2.append(str2);
                    MiraLogger.LJ("mira/install", StringBuilderCache.release(sb2));
                    C459140Hsj.LIZIZ().LIZJ(22998, i, System.currentTimeMillis(), str, null);
                    return false;
                }
            }
            if (i < this.c && (this.n == 4 || this.n == 7 || this.n == 8)) {
                String str3 = String.format(" pluginApk ver[%s] lower than installed plugin[%s].", Integer.valueOf(i), Integer.valueOf(this.c));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Plugin checkValid ");
                sb3.append(str);
                sb3.append(str3);
                MiraLogger.LJ("mira/install", StringBuilderCache.release(sb3));
                return false;
            }
            if (file != null && file.exists()) {
                if (i == this.c && C458990HsU.LIZJ().LIZLLL(str).equals(C459270Hsw.LIZIZ(file))) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Plugin checkValid ");
                    sb4.append(str);
                    sb4.append(" pluginApk with the same md5 has already installed.");
                    MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb4), null);
                    return false;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Plugin checkValid ");
                sb5.append(str);
                sb5.append(Constants.COLON_SEPARATOR);
                sb5.append(i);
                sb5.append(" true");
                MiraLogger.LIZJ("mira/install", StringBuilderCache.release(sb5));
                return true;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Plugin checkValid ");
            sb6.append(str);
            sb6.append(" pluginApk not exist.");
            MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb6), null);
            return false;
        }
        String str4 = String.format(" pluginApk ver[%s] not match plugin VerRange[%s, %s].", Integer.valueOf(i), Integer.valueOf(this.j), Integer.valueOf(this.k));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("Plugin checkValid ");
        sb7.append(str);
        sb7.append(" ");
        sb7.append(str4);
        MiraLogger.LJ("mira/install", StringBuilderCache.release(sb7));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0 A[Catch: all -> 0x028e, TryCatch #5 {all -> 0x028e, blocks: (B:21:0x008a, B:23:0x0093, B:25:0x009b, B:27:0x00a5, B:28:0x00aa, B:30:0x00b6, B:39:0x00cf, B:41:0x00d3, B:43:0x00d7, B:49:0x0107, B:50:0x0129, B:36:0x00c0, B:33:0x00bb, B:51:0x0187, B:71:0x0286, B:78:0x028d, B:53:0x018a, B:56:0x01ac, B:66:0x0277, B:67:0x027e, B:70:0x0285, B:75:0x028a, B:57:0x01da, B:65:0x0273, B:62:0x0213, B:63:0x0234, B:64:0x0252, B:68:0x027f, B:69:0x0284), top: B:95:0x008a, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(java.io.File r14, android.content.pm.PackageInfo r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.plugin.Plugin.LJIIL(java.io.File, android.content.pm.PackageInfo, boolean):boolean");
    }
}
