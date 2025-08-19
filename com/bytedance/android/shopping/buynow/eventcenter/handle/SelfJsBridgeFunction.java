package com.bytedance.android.shopping.buynow.eventcenter.handle;

import X.C0E64;
import android.content.Context;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfJsBridgeFunction extends C0E64 {
    public final Context LIZ;
    public final BuyNowViewModel LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SelfJsBridgeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SelfJsBridgeType[] $VALUES;
        public static final SelfJsBridgeType APPEND_ENTRANCE_INFO;
        public static final SelfJsBridgeType EC_GALLERY;
        public static final SelfJsBridgeType GET_BCM_CHAIN_V2;
        public static final SelfJsBridgeType SEND_AD_LOG;
        public static final SelfJsBridgeType SET_CONTAINER;
        public final String type;

        public static EnumEntries<SelfJsBridgeType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static SelfJsBridgeType[] values() {
            return (SelfJsBridgeType[]) $VALUES.clone();
        }

        static {
            SelfJsBridgeType selfJsBridgeType = new SelfJsBridgeType("EC_GALLERY", 0, "ecGallery");
            EC_GALLERY = selfJsBridgeType;
            SelfJsBridgeType selfJsBridgeType2 = new SelfJsBridgeType("SEND_AD_LOG", 1, "sendAdLog");
            SEND_AD_LOG = selfJsBridgeType2;
            SelfJsBridgeType selfJsBridgeType3 = new SelfJsBridgeType("SET_CONTAINER", 2, "setContainer");
            SET_CONTAINER = selfJsBridgeType3;
            SelfJsBridgeType selfJsBridgeType4 = new SelfJsBridgeType("GET_BCM_CHAIN_V2", 3, "getBcmChainV2");
            GET_BCM_CHAIN_V2 = selfJsBridgeType4;
            SelfJsBridgeType selfJsBridgeType5 = new SelfJsBridgeType("APPEND_ENTRANCE_INFO", 4, "appendEntranceInfo");
            APPEND_ENTRANCE_INFO = selfJsBridgeType5;
            SelfJsBridgeType[] selfJsBridgeTypeArr = {selfJsBridgeType, selfJsBridgeType2, selfJsBridgeType3, selfJsBridgeType4, selfJsBridgeType5};
            $VALUES = selfJsBridgeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(selfJsBridgeTypeArr);
        }

        public static SelfJsBridgeType valueOf(String str) {
            return (SelfJsBridgeType) Enum.valueOf(SelfJsBridgeType.class, str);
        }

        public SelfJsBridgeType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StatusBarMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StatusBarMode[] $VALUES;
        public static final StatusBarMode DARK;
        public static final StatusBarMode LIGHT;
        public final String mode;

        public static EnumEntries<StatusBarMode> getEntries() {
            return $ENTRIES;
        }

        public final String getMode() {
            return this.mode;
        }

        public static StatusBarMode[] values() {
            return (StatusBarMode[]) $VALUES.clone();
        }

        static {
            StatusBarMode statusBarMode = new StatusBarMode("DARK", 0, "dark");
            DARK = statusBarMode;
            StatusBarMode statusBarMode2 = new StatusBarMode("LIGHT", 1, "light");
            LIGHT = statusBarMode2;
            StatusBarMode[] statusBarModeArr = {statusBarMode, statusBarMode2};
            $VALUES = statusBarModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusBarModeArr);
        }

        public static StatusBarMode valueOf(String str) {
            return (StatusBarMode) Enum.valueOf(StatusBarMode.class, str);
        }

        public StatusBarMode(String str, int i, String str2) {
            this.mode = str2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018a  */
    @Override // X.C0E64
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0E66 LIZJ(X.C0E62 r15) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.eventcenter.handle.SelfJsBridgeFunction.LIZJ(X.0E62):X.0E66");
    }

    public SelfJsBridgeFunction(Context context, BuyNowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = context;
        this.LIZIZ = viewModel;
    }
}
