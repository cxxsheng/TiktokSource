package com.ss.ugc.effectplatform;

import X.C12NQ;
import X.C2314431Fbq;
import X.C2314671FcE;
import X.C2314761FcN;
import X.C2314831FcU;
import X.C2315281FdD;
import X.C2316291Feq;
import X.C2316561FfH;
import X.C2316801Fff;
import X.C2317631Fh0;
import X.C708990Rkk;
import X.InterfaceC2211151BZe;
import X.InterfaceC2314441Fbr;
import X.InterfaceC2314641FcB;
import X.InterfaceC2314721FcJ;
import X.InterfaceC2314811FcS;
import X.InterfaceC2315181Fd3;
import X.InterfaceC2315931FeG;
import X.InterfaceC965670b7y;
import X.InterfaceExecutorC20350214dF;
import bytekn.foundation.concurrent.executor.AsyncExecutor;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.listener.CallbackManager;
import com.ss.ugc.effectplatform.model.algorithm.FetchModelType;
import com.ss.ugc.effectplatform.repository.EffectDownloadManager;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class EffectConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;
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
    public final String LJIILL;
    public final HashMap<String, String> LJIILLIIL;
    public final boolean LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public final IJsonConverter LJIJJLI;
    public final C2317631Fh0<INetworkClient> LJIL;
    public final C2317631Fh0<InterfaceC965670b7y> LJJ;
    public final C2317631Fh0<InterfaceC2314721FcJ> LJJI;
    public final int LJJIFFI;
    public final C2317631Fh0<InterfaceC2314811FcS> LJJII;
    public final C2317631Fh0<InterfaceC2315181Fd3> LJJIII;
    public final String LJJIIJ;
    public final String LJJIIJZLJL;
    public final C2316561FfH LJJIIZ;
    public final String LJJIIZI;
    public List<String> LJJIJ;
    public final Object LJJIJIIJI;
    public final FetchModelType LJJIJIIJIL;
    public final String LJJIJIL;
    public final ModelFileEnv LJJIJL;
    public final String LJJIJLIJ;
    public final long LJJIL;
    public final EffectDownloadManager LJJIZ;
    public final CallbackManager LJJJ;
    public final Integer LJJJI;
    public final boolean LJJJIL;
    public final String LJJJJ;
    public final boolean LJJJJI;
    public final String[] LJJJJIZL;
    public final boolean LJJJJJ;
    public final C2316291Feq LJJJJJL;
    public final InterfaceC2211151BZe LJJJJL;
    public final InterfaceC2314641FcB LJJJJLI;
    public final boolean LJJJJLL;
    public final boolean LJJJJZ;
    public final int LJJJJZI;
    public final boolean LJJJLIIL;
    public final boolean LJJJLL;
    public final boolean LJJJLZIJ;
    public final boolean LJJJZ;
    public final boolean LJJL;
    public final boolean LJJLI;
    public final boolean LJJLIIIIJ;

    /* loaded from: classes43.dex */
    public enum ModelFileEnv {
        TEST,
        ONLINE
    }

    public static class Builder {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public INetworkClient LJI;
        public IJsonConverter LJII;
        public String LJIIIIZZ;
        public String LJIIIZ;
        public String LJIIJ;
        public String LJIIJJI;
        public String LJIIL;
        public String LJIILIIL;
        public String LJIILLIIL;
        public InterfaceExecutorC20350214dF LJIIZILJ;
        public InterfaceC2314811FcS LJIJ;
        public InterfaceC965670b7y LJIJI;
        public String LJIJJ;
        public String LJIJJLI;
        public int LJJ;
        public String LJJI;
        public List<String> LJJII;
        public Object LJJIII;
        public String LJJIIJZLJL;
        public ModelFileEnv LJJIIZ;
        public Integer LJJIIZI;
        public boolean LJJIJIIJI;
        public C2316291Feq LJJIJIIJIL;
        public boolean LJJIJLIJ;
        public boolean LJJIZ;
        public InterfaceC2211151BZe LJJJ;
        public InterfaceC2314641FcB LJJJI;
        public boolean LJJJIL;
        public boolean LJJJJ;
        public boolean LJJJJI;
        public boolean LJJJJIZL;
        public boolean LJJJJJL;
        public boolean LJJJJL;
        public int LJJJJLI;
        public boolean LJJJJLL;
        public boolean LJJJJZI;
        public int LJIILJJIL = 1;
        public int LJIILL = 3;
        public final HashMap<String, String> LJIL = new HashMap<>();
        public boolean LJJIFFI = true;
        public FetchModelType LJJIIJ = FetchModelType.ORIGIN;
        public long LJJIJ = 838860800;
        public String LJJIJIL = "";
        public int LJJIJL = 5;
        public String[] LJJIL = new String[0];
        public boolean LJJJJJ = true;
        public boolean LJJJJZ = true;
        public C708990Rkk LJJJLIIL = new C708990Rkk();

        public final EffectConfig build() {
            return new EffectConfig(this);
        }

        public final Builder appContext(Object obj) {
            this.LJJIII = obj;
            return this;
        }

        public final Builder appID(String str) {
            this.LJFF = str;
            return this;
        }

        public final Builder effectDir(String str) {
            this.LJIIL = str;
            return this;
        }

        public final Builder retryCount(int i) {
            this.LJIILJJIL = i;
            return this;
        }

        public final Builder appVersion(String appVersion) {
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            this.LIZJ = appVersion;
            return this;
        }

        public final Builder channel(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.LJIIIIZZ = channel;
            return this;
        }

        public final Builder deviceId(String deviceId) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            this.LIZLLL = deviceId;
            return this;
        }

        public final Builder deviceType(String deviceType) {
            Intrinsics.checkNotNullParameter(deviceType, "deviceType");
            this.LJIIJ = deviceType;
            return this;
        }

        public final Builder effectNetWorker(INetworkClient effectINetworkClient) {
            Intrinsics.checkNotNullParameter(effectINetworkClient, "effectINetworkClient");
            this.LJI = effectINetworkClient;
            return this;
        }

        public final Builder hosts(String hosts) {
            Intrinsics.checkNotNullParameter(hosts, "hosts");
            this.LJJI = hosts;
            return this;
        }

        public final Builder jsonConverter(IJsonConverter jsonConverter) {
            Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
            this.LJII = jsonConverter;
            return this;
        }

        public final Builder modelFileEnv(ModelFileEnv modelFileEnv) {
            Intrinsics.checkNotNullParameter(modelFileEnv, "modelFileEnv");
            this.LJJIIZ = modelFileEnv;
            return this;
        }

        public final Builder platform(String platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.LJIIIZ = platform;
            return this;
        }

        public final Builder region(String region) {
            Intrinsics.checkNotNullParameter(region, "region");
            this.LJ = region;
            return this;
        }

        public final Builder sdkVersion(String sdkVersion) {
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            this.LIZIZ = sdkVersion;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v68, types: [V, X.0b7y] */
    /* JADX WARN: Type inference failed for: r8v1, types: [V, X.1FeD] */
    public EffectConfig(Builder builder) {
        String str;
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.getClass();
        this.LIZ = "/effect/api";
        this.LIZIZ = builder.LIZ;
        this.LIZJ = builder.LIZIZ;
        this.LIZLLL = builder.LIZJ;
        this.LJ = builder.LIZLLL;
        String str3 = builder.LJIIIIZZ;
        this.LJFF = str3 == null ? "online" : str3;
        String str4 = builder.LJIIIZ;
        this.LJI = str4 == null ? "android" : str4;
        this.LJII = builder.LJIIJ;
        this.LJIIIIZZ = builder.LJIIJJI;
        String str5 = builder.LJIIL;
        if (str5 == null) {
            str = "";
        } else {
            str = str5;
        }
        this.LJIIIZ = str;
        if (str5 == null) {
            str2 = "";
        } else {
            str2 = str5;
        }
        this.LJIIJ = str2;
        String str6 = builder.LJIILIIL;
        this.LJIIJJI = str6 == null ? "" : str6;
        this.LJIIL = str5 == null ? "" : str5;
        this.LJIILIIL = builder.LJ;
        String str7 = builder.LJFF;
        this.LJIILJJIL = str7 == null ? "0" : str7;
        this.LJIILL = builder.LJIILLIIL;
        this.LJIILLIIL = builder.LJIL;
        this.LJIIZILJ = builder.LJJIFFI;
        this.LJIJ = builder.LJIILJJIL;
        this.LJIJI = builder.LJIILL;
        this.LJIJJ = builder.LJJ;
        IJsonConverter iJsonConverter = builder.LJII;
        this.LJIJJLI = iJsonConverter == null ? null : iJsonConverter;
        C2317631Fh0<INetworkClient> c2317631Fh0 = new C2317631Fh0<>(null);
        this.LJIL = c2317631Fh0;
        C2317631Fh0<InterfaceC965670b7y> c2317631Fh02 = new C2317631Fh0<>(null);
        this.LJJ = c2317631Fh02;
        this.LJJI = new C2317631Fh0<>(null);
        InterfaceExecutorC20350214dF asyncExecutor = builder.LJIIZILJ;
        asyncExecutor = asyncExecutor == null ? new AsyncExecutor() : asyncExecutor;
        int i = builder.LJJIJL;
        this.LJJIFFI = i;
        C2317631Fh0<InterfaceC2314811FcS> c2317631Fh03 = new C2317631Fh0<>(null);
        this.LJJII = c2317631Fh03;
        C2317631Fh0<InterfaceC2315181Fd3> c2317631Fh04 = new C2317631Fh0<>(null);
        this.LJJIII = c2317631Fh04;
        this.LJJIIJ = builder.LJIJJLI;
        this.LJJIIJZLJL = builder.LJIJJ;
        C708990Rkk config = builder.LJJJLIIL;
        C2316801Fff c2316801Fff = new C2316801Fff();
        c2316801Fff.LIZIZ = i;
        Intrinsics.checkNotNullParameter(config, "config");
        c2316801Fff.LIZJ = config;
        Intrinsics.checkNotNull(asyncExecutor);
        c2316801Fff.LIZ = asyncExecutor;
        this.LJJIIZ = c2316801Fff.LIZ();
        this.LJJIIZI = builder.LJJI;
        this.LJJIJ = builder.LJJII;
        this.LJJIJIIJI = builder.LJJIII;
        this.LJJIJIIJIL = builder.LJJIIJ;
        this.LJJIJIL = builder.LJJIIJZLJL;
        this.LJJIJL = builder.LJJIIZ;
        String strRelease = builder.LJIILIIL;
        if (strRelease == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            FileManager.LIZ.getClass();
            sb.append(FileManager.LJFF);
            sb.append("algorithm");
            strRelease = StringBuilderCache.release(sb);
        }
        this.LJJIJLIJ = strRelease;
        this.LJJIL = builder.LJJIJ;
        this.LJJIZ = EffectDownloadManager.LIZ;
        this.LJJJ = new CallbackManager();
        this.LJJJI = builder.LJJIIZI;
        this.LJJJIL = builder.LJJIJIIJI;
        String str8 = builder.LIZIZ;
        boolean z2 = true;
        this.LJJJJ = (builder.LJJIJIL.length() != 0 || str8 == null || str8.length() == 0) ? builder.LJJIJIL : str8;
        this.LJJJJI = builder.LJJIJLIJ;
        this.LJJJJIZL = builder.LJJIL;
        this.LJJJJJ = builder.LJJIZ;
        this.LJJJJJL = builder.LJJIJIIJIL;
        this.LJJJJL = builder.LJJJ;
        this.LJJJJLI = builder.LJJJI;
        this.LJJJJLL = builder.LJJJIL;
        this.LJJJJZ = builder.LJJJJ;
        this.LJJJJZI = builder.LJJJJLI;
        this.LJJJLIIL = builder.LJJJJIZL;
        this.LJJJLL = builder.LJJJJJ;
        this.LJJJLZIJ = builder.LJJJJJL;
        this.LJJJZ = builder.LJJJJL;
        this.LJJL = builder.LJJJJLL;
        this.LJJLI = builder.LJJJJZ;
        this.LJJLIIIIJ = builder.LJJJJZI;
        Object obj = builder.LJJIII;
        if (obj != null && builder.LJI != null) {
            Intrinsics.checkNotNull(obj);
            if (C12NQ.LJFF == null) {
                synchronized (C12NQ.LJ) {
                    if (C12NQ.LJFF == null) {
                        C12NQ.LJFF = new C12NQ(obj);
                    }
                }
            }
            final C12NQ c12nq = C12NQ.LJFF;
            c12nq = c12nq == null ? new C12NQ(obj) : c12nq;
            final INetworkClient iNetworkClient = builder.LJI;
            Intrinsics.checkNotNull(iNetworkClient);
            c2317631Fh0.LIZ = new InterfaceC2315931FeG(c12nq, iNetworkClient) { // from class: X.1FeD
                public final InterfaceC2315931FeG LIZ;
                public final INetworkClient LIZIZ;

                @Override // X.InterfaceC2315931FeG
                public final void cancel(String requestUrl) {
                    Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
                    this.LIZ.cancel(requestUrl);
                }

                @Override // com.ss.ugc.effectplatform.bridge.network.INetworkClient
                public final NetResponse fetchFromNetwork(NetRequest netRequest) {
                    Intrinsics.checkNotNullParameter(netRequest, "netRequest");
                    return this.LIZIZ.fetchFromNetwork(netRequest);
                }

                @Override // X.InterfaceC2315931FeG
                public final void pause(String requestUrl) {
                    Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
                    this.LIZ.pause(requestUrl);
                }

                {
                    Intrinsics.checkNotNullParameter(c12nq, "ex");
                    Intrinsics.checkNotNullParameter(iNetworkClient, "client");
                    this.LIZ = c12nq;
                    this.LIZIZ = iNetworkClient;
                }

                @Override // X.InterfaceC2315931FeG
                public final NetResponse LIZ(NetRequest netRequest, String path, String tag, C12NU c12nu) {
                    Intrinsics.checkNotNullParameter(netRequest, "netRequest");
                    Intrinsics.checkNotNullParameter(path, "path");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    return this.LIZ.LIZ(netRequest, path, tag, c12nu);
                }
            };
        }
        String str9 = builder.LJIIL;
        str9 = str9 == null ? builder.LJIILIIL : str9;
        String strLJIIIIZZ = C2315281FdD.LJIIIIZZ(str9);
        if (strLJIIIIZZ != null && strLJIIIIZZ.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) str9);
            FileManager.LIZ.getClass();
            sb2.append(FileManager.LJFF);
            sb2.append("common");
            this.LJIIL = StringBuilderCache.release(sb2);
        }
        String strLJIIIIZZ2 = C2315281FdD.LJIIIIZZ(str9);
        if (strLJIIIIZZ2 != null && strLJIIIIZZ2.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((Object) C2315281FdD.LJIIIIZZ(str9));
            FileManager.LIZ.getClass();
            sb3.append(FileManager.LJFF);
            sb3.append("effectpreload");
            this.LJIIJ = StringBuilderCache.release(sb3);
        }
        String strLJIIIIZZ3 = C2315281FdD.LJIIIIZZ(str9);
        if (strLJIIIIZZ3 != null && strLJIIIIZZ3.length() > 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append((Object) C2315281FdD.LJIIIIZZ(str9));
            FileManager.LIZ.getClass();
            sb4.append(FileManager.LJFF);
            sb4.append("effectmodel");
            this.LJIIJJI = StringBuilderCache.release(sb4);
        }
        InterfaceC2314811FcS interfaceC2314811FcS = builder.LJIJ;
        c2317631Fh03.LIZ = interfaceC2314811FcS == null ? new C2314761FcN(this) : interfaceC2314811FcS;
        c2317631Fh02.LIZ = builder.LJIJI;
        c2317631Fh04.LIZ = null;
        boolean z3 = builder.LJJJJ;
        if (!C2314831FcU.LIZ && !z3) {
            z = false;
        } else {
            z = true;
        }
        C2314831FcU.LIZ = z;
        boolean z4 = builder.LJJJJI;
        if (!C2314671FcE.LIZLLL && !z4) {
            z2 = false;
        }
        C2314671FcE.LIZLLL = z2;
        FileManager.LIZ.getClass();
        List<InterfaceC2314441Fbr> list = C2314431Fbq.LIZ;
        Set<String> set = C2314431Fbq.LIZIZ;
        String path = new File(str).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "File(path).path");
        set.add(path);
    }
}
