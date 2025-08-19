package com.bytedance.im.core.init;

import X.InterfaceC20412614nJ;
import android.content.Context;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.dependency.ICmdToPathMapService;
import com.bytedance.im.core.dependency.IDaoProxyImplClassService;
import com.bytedance.im.core.dependency.IImSDKMonitor;
import com.bytedance.im.core.dependency.IUtilsProxyImplClassService;
import com.bytedance.im.core.init.InitConfig;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public interface InitConfig {
    ICmdToPathMapService LIZ();

    IClientBridge LIZIZ();

    @Deprecated(message = "仅仅用来初始化时打印log使用，不要直接使用该接口")
    IImSDKMonitor LIZJ();

    IUtilsProxyImplClassService LIZLLL();

    IDaoProxyImplClassService LJ();

    InterfaceC20412614nJ getABSettingsDepend();

    Context getAppContext();

    Bid getBid();

    boolean isMainProcess();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Bid {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Bid[] $VALUES;
        public static final Bid DEFAULT;
        public static final Bid DOUYIN;
        public static final Bid PIGEON;
        public final String value;

        public static EnumEntries<Bid> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Bid[] values() {
            return (Bid[]) $VALUES.clone();
        }

        static {
            Bid bid = new Bid("DOUYIN", 0, "douyin");
            DOUYIN = bid;
            Bid bid2 = new Bid("PIGEON", 1, "pigeon");
            PIGEON = bid2;
            Bid bid3 = new Bid("DEFAULT", 2, "default");
            DEFAULT = bid3;
            Bid[] bidArr = {bid, bid2, bid3};
            $VALUES = bidArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bidArr);
        }

        public static Bid valueOf(String str) {
            return (Bid) Enum.valueOf(Bid.class, str);
        }

        public Bid(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static final class EmptyInitConfig implements InitConfig {
        @Override // com.bytedance.im.core.init.InitConfig
        public final ICmdToPathMapService LIZ() {
            return null;
        }

        @Override // com.bytedance.im.core.init.InitConfig
        public final IClientBridge LIZIZ() {
            return null;
        }

        @Override // com.bytedance.im.core.init.InitConfig
        public final IImSDKMonitor LIZJ() {
            return null;
        }

        @Override // com.bytedance.im.core.init.InitConfig
        public final IUtilsProxyImplClassService LIZLLL() {
            return null;
        }

        @Override // com.bytedance.im.core.init.InitConfig
        public final IDaoProxyImplClassService LJ() {
            return null;
        }

        @Override // com.bytedance.im.core.init.InitConfig
        public final InterfaceC20412614nJ getABSettingsDepend() {
            return null;
        }

        @Override // com.bytedance.im.core.init.InitConfig
        public final Context getAppContext() {
            return null;
        }

        @Override // com.bytedance.im.core.init.InitConfig
        public final boolean isMainProcess() {
            return false;
        }

        @Override // com.bytedance.im.core.init.InitConfig
        public final Bid getBid() {
            return Bid.DOUYIN;
        }
    }

    public static final class Builder {
        public final Bid LIZ;
        public IDaoProxyImplClassService LIZIZ;
        public IUtilsProxyImplClassService LIZJ;
        public IImSDKMonitor LIZLLL;
        public ICmdToPathMapService LJ;
        public boolean LJFF;
        public InterfaceC20412614nJ LJI;
        public Context LJII;
        public IClientBridge LJIIIIZZ;

        public final Builder setIsDebugOrLocalTest(boolean z) {
            return this;
        }

        public final InitConfig build() {
            return new InitConfig() { // from class: com.bytedance.im.core.init.InitConfig$Builder$build$1
                @Override // com.bytedance.im.core.init.InitConfig
                public final ICmdToPathMapService LIZ() {
                    return this.LIZ.LJ;
                }

                @Override // com.bytedance.im.core.init.InitConfig
                public final IClientBridge LIZIZ() {
                    return this.LIZ.LJIIIIZZ;
                }

                @Override // com.bytedance.im.core.init.InitConfig
                public final IImSDKMonitor LIZJ() {
                    return this.LIZ.LIZLLL;
                }

                @Override // com.bytedance.im.core.init.InitConfig
                public final IUtilsProxyImplClassService LIZLLL() {
                    return this.LIZ.LIZJ;
                }

                @Override // com.bytedance.im.core.init.InitConfig
                public final IDaoProxyImplClassService LJ() {
                    return this.LIZ.LIZIZ;
                }

                @Override // com.bytedance.im.core.init.InitConfig
                public final InterfaceC20412614nJ getABSettingsDepend() {
                    return this.LIZ.LJI;
                }

                @Override // com.bytedance.im.core.init.InitConfig
                public final Context getAppContext() {
                    return this.LIZ.LJII;
                }

                @Override // com.bytedance.im.core.init.InitConfig
                public final InitConfig.Bid getBid() {
                    return this.LIZ.LIZ;
                }

                @Override // com.bytedance.im.core.init.InitConfig
                public final boolean isMainProcess() {
                    return this.LIZ.LJFF;
                }
            };
        }

        public final Builder setDaoProxyImplClassService(IDaoProxyImplClassService iDaoProxyImplClassService) {
            this.LIZIZ = iDaoProxyImplClassService;
            return this;
        }

        public final Builder setICmdToPathMapService(ICmdToPathMapService iCmdToPathMapService) {
            this.LJ = iCmdToPathMapService;
            return this;
        }

        public final Builder setUtilsProxyImplClassService(IUtilsProxyImplClassService iUtilsProxyImplClassService) {
            this.LIZJ = iUtilsProxyImplClassService;
            return this;
        }

        public Builder(Bid bid) {
            Intrinsics.checkNotNullParameter(bid, "bid");
            this.LIZ = bid;
        }
    }
}
