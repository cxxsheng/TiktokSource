package com.bytedance.sync;

import X.C14W8;
import X.C20335414ar;
import X.C453110Hj0;
import X.InterfaceC20329714Zw;
import X.InterfaceC453120Hj1;
import android.text.TextUtils;
import com.bytedance.sync.interfaze.ILogger;
import com.bytedance.sync.interfaze.IWsService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class Configuration {
    public final String LIZ;
    public final C14W8 LIZIZ;
    public final IWsService LIZJ;
    public final InterfaceC453120Hj1 LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final ILogger LJIIIZ;
    public final boolean LJIIJ;
    public final Map<String, C20335414ar> LJIIJJI = new HashMap();
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final List<Integer> LJIILJJIL;
    public final InterfaceC20329714Zw LJIILL;

    public static final class Builder {
        public final String LIZ;
        public final int LIZIZ;
        public final int LIZJ;
        public ILogger LIZLLL;
        public ICommonParamProvider LJ;
        public IWsService LJFF;
        public C453110Hj0 LJI;
        public String LJII;
        public String LJIIIIZZ;
        public boolean LJIIIZ;
        public boolean LJIIJ;
        public boolean LJIIJJI;
        public boolean LJIIL = true;
        public List<Integer> LJIILIIL;
        public InterfaceC20329714Zw LJIILJJIL;

        /* JADX WARN: Type inference failed for: r0v19, types: [X.0Hj0] */
        public Configuration build() {
            List<Integer> list;
            if (!TextUtils.isEmpty(this.LJII)) {
                if (!TextUtils.isEmpty(this.LIZ)) {
                    if (this.LIZJ >= 0) {
                        if (this.LJ != null) {
                            if (this.LJFF != null) {
                                if (this.LJI == null) {
                                    this.LJI = new InterfaceC453120Hj1() { // from class: X.0Hj0
                                    };
                                }
                                if (!this.LJIIJJI || ((list = this.LJIILIIL) != null && !((ArrayList) list).isEmpty())) {
                                    return new Configuration(this);
                                }
                                throw new IllegalArgumentException("please set process business id before build");
                            }
                            throw new IllegalArgumentException("please set wsService before build");
                        }
                        throw new IllegalArgumentException("please set commonParamProvider before build");
                    }
                    throw new IllegalArgumentException("please set upStreamServiceId before build");
                }
                throw new IllegalArgumentException("please set aid before build");
            }
            throw new IllegalArgumentException("please set host before build");
        }

        public Builder commonParam(ICommonParamProvider iCommonParamProvider) {
            this.LJ = iCommonParamProvider;
            return this;
        }

        public Builder host(String str) {
            this.LJII = str;
            return this;
        }

        public Builder isDebug(boolean z) {
            this.LJIIJ = z;
            return this;
        }

        public Builder isOversea(boolean z) {
            this.LJIIIZ = z;
            return this;
        }

        public Builder logger(ILogger iLogger) {
            this.LIZLLL = iLogger;
            return this;
        }

        public Builder monitorHost(String str) {
            this.LJIIIIZZ = str;
            return this;
        }

        public Builder wsService(IWsService iWsService) {
            this.LJFF = iWsService;
            return this;
        }

        public Builder(String str, int i, int i2) {
            this.LIZ = str;
            this.LIZIZ = i;
            this.LIZJ = i2;
        }
    }

    public Configuration(Builder builder) {
        this.LIZ = builder.LIZ;
        this.LIZIZ = new C14W8(builder.LJ);
        this.LIZJ = builder.LJFF;
        this.LIZLLL = builder.LJI;
        this.LJ = builder.LIZIZ;
        this.LJFF = builder.LIZJ;
        this.LJI = builder.LJII;
        this.LJII = builder.LJIIIIZZ;
        this.LJIIIIZZ = builder.LJIIIZ;
        this.LJIIIZ = builder.LIZLLL;
        this.LJIIJ = builder.LJIIJ;
        this.LJIIL = builder.LJIIJJI;
        this.LJIILIIL = builder.LJIIL;
        this.LJIILJJIL = builder.LJIILIIL;
        this.LJIILL = builder.LJIILJJIL;
    }
}
