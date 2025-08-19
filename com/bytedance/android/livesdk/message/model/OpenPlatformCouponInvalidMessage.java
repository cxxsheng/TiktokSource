package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.ActivityCouponInvalidMessage")
/* loaded from: classes51.dex */
public final class OpenPlatformCouponInvalidMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("room_id")
    public String a;

    @SerializedName("invalid_type")
    public int b;

    @SerializedName("anchor_toast_content")
    public String c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InvalidType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InvalidType[] $VALUES;
        public static final InvalidType CouponTemplateDeleted;
        public static final InvalidType CouponTemplateExpired;
        public static final InvalidType MountPrivilegeRevoked;
        public static final InvalidType UnknownInvalidType;
        public final int value;

        public static EnumEntries<InvalidType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static InvalidType[] values() {
            return (InvalidType[]) $VALUES.clone();
        }

        static {
            InvalidType invalidType = new InvalidType("UnknownInvalidType", 0, 0);
            UnknownInvalidType = invalidType;
            InvalidType invalidType2 = new InvalidType("CouponTemplateDeleted", 1, 1);
            CouponTemplateDeleted = invalidType2;
            InvalidType invalidType3 = new InvalidType("CouponTemplateExpired", 2, 2);
            CouponTemplateExpired = invalidType3;
            InvalidType invalidType4 = new InvalidType("MountPrivilegeRevoked", 3, 3);
            MountPrivilegeRevoked = invalidType4;
            InvalidType[] invalidTypeArr = {invalidType, invalidType2, invalidType3, invalidType4};
            $VALUES = invalidTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(invalidTypeArr);
        }

        public static InvalidType valueOf(String str) {
            return (InvalidType) Enum.valueOf(InvalidType.class, str);
        }

        public InvalidType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public OpenPlatformCouponInvalidMessage() {
        this.type = MessageType.OPEN_PLATFORM_COUPON_INVALID_MESSAGE;
        this.b = InvalidType.UnknownInvalidType.getValue();
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 2, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("invalid_type", 3, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2018)), new C21247917yk("anchor_toast_content", 4, c260390A2g, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OpenPlatformCouponInvalidMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ActivityCouponInvalidMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        e = new C21247717yi(OpenPlatformCouponInvalidMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenPlatformCouponInvalidMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.OPEN_PLATFORM_COUPON_INVALID_MESSAGE;
        this.b = InvalidType.UnknownInvalidType.getValue();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
