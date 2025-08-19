package com.bytedance.lynx.service.model;

import X.C0NEI;
import android.app.Application;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public final class HybridKitServiceConfig {
    public static final /* synthetic */ int LJIIL = 0;
    public final Application LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final C0NEI LJIIJ;
    public final Function0<Unit> LJIIJJI;

    /* loaded from: classes7.dex */
    public static final class Builder {
        public boolean LJI;
        public C0NEI LJIIIZ;
        public final Application LJIIJJI;
        public String LIZ = "gecko.zijieapi.com";
        public String LIZIZ = "";
        public String LIZJ = "";
        public String LIZLLL = "";
        public String LJ = "";
        public String LJFF = "";
        public String LJII = "";
        public boolean LJIIIIZZ = true;
        public Function0<Unit> LJIIJ = (HybridKitServiceConfig$Builder$additionInit$1) new Function0<Unit>() { // from class: com.bytedance.lynx.service.model.HybridKitServiceConfig$Builder$additionInit$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                return Unit.INSTANCE;
            }
        };

        public final HybridKitServiceConfig LIZ() {
            return new HybridKitServiceConfig(this.LJIIJJI, this.LJII, this.LIZ, this.LIZIZ, this.LIZJ, this.LJ, this.LJFF, this.LIZLLL, this.LJI, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ);
        }

        public final void LIZIZ(String str) {
            if (str.length() == 0) {
                this.LJFF = "0";
            } else {
                this.LJFF = str;
            }
        }

        public Builder(Application application) {
            this.LJIIJJI = application;
        }
    }

    public HybridKitServiceConfig(Application application, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, C0NEI c0nei, Function0 function0) {
        this.LIZ = application;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = c0nei;
        this.LJIIJJI = function0;
    }
}
