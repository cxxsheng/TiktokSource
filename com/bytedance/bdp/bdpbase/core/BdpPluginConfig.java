package com.bytedance.bdp.bdpbase.core;

import android.content.Context;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapphost.util.TimeMeter;

/* loaded from: classes4.dex */
public class BdpPluginConfig {
    public final Context LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final long LJI;
    public long LJII = -1;
    public final IBdpPluginInstallListener LJIIIIZZ;

    public Context getContext() {
        return this.LIZ;
    }

    public String getEnterFrom() {
        return this.LIZLLL;
    }

    public String getEnterMethod() {
        return this.LJ;
    }

    public IBdpPluginInstallListener getListener() {
        return this.LJIIIIZZ;
    }

    public String getPackageName() {
        return this.LIZIZ;
    }

    public boolean isPluginReady() {
        return this.LJFF;
    }

    public boolean isShowDialog() {
        return this.LIZJ;
    }

    public static class Builder {
        public Context context;
        public String enterFrom;
        public String enterMethod;
        public boolean isPluginReady;
        public boolean isShowDialog;
        public IBdpPluginInstallListener listener;
        public long mPluginStartTime;
        public String packageName;

        public BdpPluginConfig build() {
            return new BdpPluginConfig(this);
        }

        public Builder enterFrom(String str) {
            this.enterFrom = str;
            return this;
        }

        public Builder enterMethod(String str) {
            this.enterMethod = str;
            return this;
        }

        public Builder setContext(Context context) {
            this.context = context;
            return this;
        }

        public Builder setListener(IBdpPluginInstallListener iBdpPluginInstallListener) {
            this.listener = iBdpPluginInstallListener;
            return this;
        }

        public Builder setPackageName(String str) {
            this.packageName = str;
            return this;
        }

        public Builder setShowDialog(boolean z) {
            this.isShowDialog = z;
            return this;
        }

        public void preparePlugin(String str) {
            this.mPluginStartTime = TimeMeter.currentMillis();
            this.isPluginReady = ((BdpPluginAdapterService) BdpManager.getInst().getService(BdpPluginService.class)).isPluginInstalled(str, this.enterFrom, this.enterMethod);
        }
    }

    public long preparePluginCost() {
        if (this.LJII == -1) {
            this.LJII = TimeMeter.currentMillis() - this.LJI;
        }
        return this.LJII;
    }

    public BdpPluginConfig(Builder builder) {
        this.LIZ = builder.context;
        this.LIZIZ = builder.packageName;
        this.LIZJ = builder.isShowDialog;
        this.LJIIIIZZ = builder.listener;
        this.LIZLLL = builder.enterFrom;
        this.LJ = builder.enterMethod;
        this.LJFF = builder.isPluginReady;
        this.LJI = builder.mPluginStartTime;
    }
}
