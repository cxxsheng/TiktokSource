package com.bytedance.android.shopping.abscontainer.commonbiz.customevent;

import X.AbstractC354900Doz;
import X.C355550Dq2;
import X.C355810DqS;
import X.InterfaceC354840Dot;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfJsBridgeEvent<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> extends AbstractC354900Doz<STATE, PROPS> {
    public final String LIZIZ;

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

    @Override // X.AbstractC354900Doz
    public final String LIZLLL() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfJsBridgeEvent(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "selfJSBridge";
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016d  */
    @Override // X.AbstractC354900Doz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C354880Dox r14) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.abscontainer.commonbiz.customevent.SelfJsBridgeEvent.LJ(X.0Dox):void");
    }
}
