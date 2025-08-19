package com.bytedance.ies.bullet.lynx.init;

import X.C1527340pjt;
import android.app.Application;
import com.bytedance.ies.bullet.service.base.lynx.ILynxConfig;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.Behavior;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class LynxConfig implements ILynxConfig {
    public final Builder LIZ;

    public static final class Builder {
        public final Application LIZ;
        public boolean LIZIZ;
        public final List<LynxDevtoolProcessor> LIZJ;
        public final List<Behavior> LIZLLL;
        public final Map<String, C1527340pjt> LJ;
        public ILynxCanvasConfig LJFF;
        public ILynxImageConfig LJI;
        public final Function1<? super LynxEnv, Unit> LJII;
        public Float LJIIIIZZ;
        public Boolean LJIIIZ;
        public Boolean LJIIJ;
        public Boolean LJIIJJI;

        public final LynxConfig build() {
            return new LynxConfig(this.LIZ, this);
        }

        public final Builder setCheckPropsSetter(boolean z) {
            this.LIZIZ = z;
            return this;
        }

        public final Builder lynxCanvasConfig(ILynxCanvasConfig initCanvasConfig) {
            Intrinsics.checkNotNullParameter(initCanvasConfig, "initCanvasConfig");
            this.LJFF = initCanvasConfig;
            return this;
        }

        public final Builder lynxImageConfig(ILynxImageConfig initImageConfig) {
            Intrinsics.checkNotNullParameter(initImageConfig, "initImageConfig");
            this.LJI = initImageConfig;
            return this;
        }

        public final Builder setForceInit(boolean z) {
            this.LJIIJJI = Boolean.valueOf(z);
            return this;
        }

        public final void LIZ(LynxDevtoolProcessor lynxDevtoolProcessor) {
            Intrinsics.checkNotNullParameter(lynxDevtoolProcessor, "lynxDevtoolProcessor");
            ((ArrayList) this.LIZJ).add(lynxDevtoolProcessor);
        }

        public final Builder setDebug(boolean z) {
            LynxKitBase.INSTANCE.getClass();
            LynxKitBase.LIZIZ = z;
            this.LJIIIZ = Boolean.valueOf(z);
            return this;
        }

        public final Builder setFontScale(Float f) {
            LynxKitBase.INSTANCE.getClass();
            LynxKitBase.LIZLLL = f;
            this.LJIIIIZZ = f;
            return this;
        }

        public final Builder setOuterDevtoolControl(boolean z) {
            LynxKitBase.INSTANCE.getClass();
            LynxKitBase.LIZJ = z;
            this.LJIIJ = Boolean.valueOf(z);
            return this;
        }

        public Builder(Application context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = context;
            this.LIZIZ = true;
            this.LIZJ = new ArrayList();
            this.LIZLLL = new ArrayList();
            this.LJ = new LinkedHashMap();
            this.LJII = AFLambdaS389S0000000_31.get$arr$(31);
        }
    }

    public final ILynxCanvasConfig canvasInitConfig() {
        return this.LIZ.LJFF;
    }

    public final Boolean getDebug() {
        return this.LIZ.LJIIIZ;
    }

    public final Boolean getDevtoolOuterControl() {
        return this.LIZ.LJIIJ;
    }

    public final Float getFontScale() {
        return this.LIZ.LJIIIIZZ;
    }

    public final Boolean getForceInit() {
        return this.LIZ.LJIIJJI;
    }

    public final ILynxImageConfig imageInitConfig() {
        return this.LIZ.LJI;
    }

    public final void lynxCanvasConfig(ILynxCanvasConfig initCanvasConfig) {
        Intrinsics.checkNotNullParameter(initCanvasConfig, "initCanvasConfig");
        this.LIZ.LJFF = initCanvasConfig;
    }

    public final void lynxImageConfig(ILynxImageConfig initImageConfig) {
        Intrinsics.checkNotNullParameter(initImageConfig, "initImageConfig");
        this.LIZ.LJI = initImageConfig;
    }

    public final void setDebug(boolean z) {
        LynxKitBase.INSTANCE.getClass();
        LynxKitBase.LIZIZ = z;
        this.LIZ.LJIIIZ = Boolean.valueOf(z);
    }

    public final void setFontScale(Float f) {
        LynxKitBase.INSTANCE.getClass();
        LynxKitBase.LIZLLL = f;
        this.LIZ.LJIIIIZZ = f;
    }

    public final void setForceInit(boolean z) {
        this.LIZ.LJIIJJI = Boolean.valueOf(z);
    }

    public final void setOuterDevtoolControl(boolean z) {
        LynxKitBase.INSTANCE.getClass();
        LynxKitBase.LIZJ = z;
        this.LIZ.LJIIJ = Boolean.valueOf(z);
    }

    public LynxConfig(Application application, Builder builder) {
        this.LIZ = builder;
        LynxKitBase.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(application, "<set-?>");
        LynxKitBase.LIZ = application;
    }
}
