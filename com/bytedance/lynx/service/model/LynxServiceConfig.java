package com.bytedance.lynx.service.model;

import android.app.Application;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxServiceConfig {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final Application LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Function0<Unit> LJIIJ;
    public final String LJIIJJI;
    public final AdapterType LJIIL;

    public enum AdapterType {
        COMMON,
        GLOBAL
    }

    public static final class Builder {
        public final Application LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public String LJI;
        public String LJII;
        public String LJIIIIZZ;
        public String LJIIIZ;
        public final Function0<Unit> LJIIJ;
        public String LJIIJJI;
        public final AdapterType LJIIL;

        public final LynxServiceConfig LIZ() {
            return new LynxServiceConfig(this.LIZ, this.LIZIZ, this.LIZJ, this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ, this.LIZLLL, this.LJI, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL);
        }

        public final void LIZIZ(String deviceId) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            if (deviceId.length() == 0) {
                this.LJIIIIZZ = "0";
            } else {
                this.LJIIIIZZ = deviceId;
            }
        }

        public Builder(Application context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = context;
            this.LIZIZ = "";
            this.LIZJ = "offlineX";
            this.LIZLLL = "";
            this.LJ = "";
            this.LJFF = "";
            this.LJI = "";
            this.LJII = "";
            this.LJIIIIZZ = "";
            this.LJIIIZ = "";
            this.LJIIJ = (LynxServiceConfig$Builder$additionInit$1) new Function0<Unit>() { // from class: com.bytedance.lynx.service.model.LynxServiceConfig$Builder$additionInit$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    return Unit.INSTANCE;
                }
            };
            this.LJIIJJI = "";
            this.LJIIL = AdapterType.COMMON;
        }
    }

    public LynxServiceConfig(Application application, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Function0 function0, String str10, AdapterType adapterType) {
        this.LIZ = application;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
        this.LJIIJ = function0;
        this.LJIIJJI = str10;
        this.LJIIL = adapterType;
    }
}
