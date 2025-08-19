package com.bytedance.ies.bullet.secure;

import X.C1524760pfj;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.bullet.base.depend.INetworkDepend;
import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HybridSecureConfig {
    public Function3<? super Context, ? super String, ? super Function0<Unit>, ? extends View> LIZ;
    public Function3<? super Context, ? super String, ? super Function0<Unit>, ? extends View> LIZIZ;
    public INetworkDepend LIZJ;
    public SccConfig LIZLLL;
    public boolean LJ;
    public C1524760pfj LJFF;
    public IPermissionConfigProvider LJI;

    public /* synthetic */ HybridSecureConfig(int i) {
        this();
    }

    public static final class Builder {
        public final HybridSecureConfig hybridSecureConfig = new HybridSecureConfig(0);

        public final HybridSecureConfig build() {
            return this.hybridSecureConfig;
        }

        public final Builder enableArgus(boolean z) {
            this.hybridSecureConfig.LJ = z;
            return this;
        }

        public final Builder createDenyView(Function3<? super Context, ? super String, ? super Function0<Unit>, ? extends View> createDenyView) {
            Intrinsics.checkNotNullParameter(createDenyView, "createDenyView");
            this.hybridSecureConfig.LIZ = createDenyView;
            return this;
        }

        public final Builder createNoticeView(Function3<? super Context, ? super String, ? super Function0<Unit>, ? extends View> createNoticeView) {
            Intrinsics.checkNotNullParameter(createNoticeView, "createNoticeView");
            this.hybridSecureConfig.LIZIZ = createNoticeView;
            return this;
        }

        public final Builder networkDepend(INetworkDepend networkDepend) {
            Intrinsics.checkNotNullParameter(networkDepend, "networkDepend");
            this.hybridSecureConfig.LIZJ = networkDepend;
            return this;
        }

        public final Builder permissionConfigProvider(IPermissionConfigProvider permissionConfigProvider) {
            Intrinsics.checkNotNullParameter(permissionConfigProvider, "permissionConfigProvider");
            this.hybridSecureConfig.LJI = permissionConfigProvider;
            return this;
        }

        public final Builder sccConfig(SccConfig sccConfig) {
            Intrinsics.checkNotNullParameter(sccConfig, "sccConfig");
            this.hybridSecureConfig.LIZLLL = sccConfig;
            return this;
        }

        public final Builder setArgusInitHostConfig(C1524760pfj argusInitHostConfig) {
            Intrinsics.checkNotNullParameter(argusInitHostConfig, "argusInitHostConfig");
            this.hybridSecureConfig.LJFF = argusInitHostConfig;
            return this;
        }
    }

    public HybridSecureConfig() {
    }

    public final HybridSecureConfig LIZ() {
        SccConfig sccConfigLIZ;
        HybridSecureConfig hybridSecureConfig = new HybridSecureConfig();
        hybridSecureConfig.LIZ = this.LIZ;
        hybridSecureConfig.LIZIZ = this.LIZIZ;
        hybridSecureConfig.LIZJ = this.LIZJ;
        SccConfig sccConfig = this.LIZLLL;
        if (sccConfig != null) {
            sccConfigLIZ = sccConfig.LIZ();
        } else {
            sccConfigLIZ = null;
        }
        hybridSecureConfig.LIZLLL = sccConfigLIZ;
        return hybridSecureConfig;
    }
}
