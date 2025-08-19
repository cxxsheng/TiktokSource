package com.ss.android.ecom.pigeon.depend.frontier;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public interface IPigeonFrontierDepend {

    public static final class DefaultImpls {
        public static void addPsmIdentifier(IPigeonFrontierDepend iPigeonFrontierDepend, int i) {
        }
    }

    void addPsmIdentifier(int i);

    void initFrontierConfig(FrontierConfig frontierConfig);

    boolean isFrontierConnected();

    void onFrontierHeaderChanged(Map<String, String> map);

    void registerListener(IFrontierCallBack iFrontierCallBack);

    void removeListener(IFrontierCallBack iFrontierCallBack);

    void sendFrontierMessage(Context context, String str, int i, int i2, String str2, byte[] bArr, long j, List<Pair<String, String>> list);

    void tryConnect(Context context);

    void tryDisconnect();

    /* loaded from: classes44.dex */
    public static final class FrontierConfig {
        public final Context LIZ;
        public final int LIZIZ;
        public final String LIZJ;
        public final int LIZLLL;
        public final int LJ;
        public final String LJFF;
        public final String LJI;
        public final String LJII;
        public final int LJIIIIZZ;
        public final String LJIIIZ;
        public final boolean LJIIJ;
        public final String LJIIJJI;
        public final Map<String, String> LJIIL;

        public final int getAppId() {
            return this.LIZLLL;
        }

        public final String getAppKey() {
            return this.LJFF;
        }

        public final Context getContext() {
            return this.LIZ;
        }

        public final String getDeviceId() {
            return this.LJI;
        }

        public final String getEnv() {
            return this.LJIIIZ;
        }

        public final Map<String, String> getExtraArg() {
            return this.LJIIL;
        }

        public final int getFpId() {
            return this.LJ;
        }

        public final String getInstallId() {
            return this.LJII;
        }

        public final int getPigeonChannelId() {
            return this.LIZIZ;
        }

        public final String getToken() {
            return this.LJIIJJI;
        }

        public final int getUpdateVersionCode() {
            return this.LJIIIIZZ;
        }

        public final String getUrl() {
            return this.LIZJ;
        }

        public final boolean getUsingBOE() {
            return this.LJIIJ;
        }

        public FrontierConfig(Context context, int i, String url, int i2, int i3, String appKey, String deviceId, String installId, int i4, String env, boolean z, String token, Map<String, String> extraArg) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(installId, "installId");
            Intrinsics.checkNotNullParameter(env, "env");
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(extraArg, "extraArg");
            this.LIZ = context;
            this.LIZIZ = i;
            this.LIZJ = url;
            this.LIZLLL = i2;
            this.LJ = i3;
            this.LJFF = appKey;
            this.LJI = deviceId;
            this.LJII = installId;
            this.LJIIIIZZ = i4;
            this.LJIIIZ = env;
            this.LJIIJ = z;
            this.LJIIJJI = token;
            this.LJIIL = extraArg;
        }
    }
}
