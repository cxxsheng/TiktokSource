package com.ss.ugc.android.ckresource;

import X.C2317321FgV;
import android.content.Context;
import android.os.Build;
import com.ss.ugc.android.davinciresource.jni.CKGlobalABConfig;

/* loaded from: classes47.dex */
public final class CKConfig {
    public final Context LIZ;
    public final CKGlobalABConfig LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;

    public final String getHost() {
        return this.LJIILIIL;
    }

    public CKConfig(C2317321FgV c2317321FgV) {
        this.LIZ = c2317321FgV.LIZ;
        this.LIZIZ = c2317321FgV.LIZIZ.build();
        this.LIZJ = c2317321FgV.LIZJ;
        this.LIZLLL = c2317321FgV.LIZLLL;
        this.LJ = c2317321FgV.LJ;
        this.LJFF = c2317321FgV.LJFF;
        String str = c2317321FgV.LJIIIIZZ;
        this.LJI = str == null ? "online" : str;
        String str2 = c2317321FgV.LJIIIZ;
        this.LJII = str2 == null ? "android" : str2;
        String str3 = c2317321FgV.LJIIJ;
        this.LJIIIIZZ = str3 == null ? Build.MODEL : str3;
        String str4 = c2317321FgV.LJIIJJI;
        this.LJIIIZ = str4 == null ? Build.VERSION.RELEASE : str4;
        this.LJIIJ = c2317321FgV.LJI;
        String str5 = c2317321FgV.LJII;
        this.LJIIJJI = str5 == null ? "0" : str5;
        this.LJIIL = c2317321FgV.LJIILIIL;
        this.LJIILIIL = c2317321FgV.LJIIL;
        String str6 = c2317321FgV.LJIILJJIL;
        this.LJIILJJIL = str6 == null ? "" : str6;
    }
}
