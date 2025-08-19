package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A9V;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260380A2f;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomReqUserData")
/* loaded from: classes51.dex */
public final class RoomReqUserData implements InterfaceC2508409lX {
    public static final C0A9V Companion = new C0A9V();
    public static final InterfaceC21248117ym<RoomReqUserData> META;
    public static final InterfaceC21252217zR meta_enter_user_device_type;
    public static final InterfaceC21252217zR meta_user_share_room_score;

    @SerializedName("enter_user_device_type")
    public int _enterUserDeviceType;

    @SerializedName("user_share_room_score")
    public float _shareScore;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomReqUserData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getEnterUserDeviceType() {
        return this._enterUserDeviceType;
    }

    public final float getShareScore() {
        return this._shareScore;
    }

    public final int get_enterUserDeviceType() {
        return this._enterUserDeviceType;
    }

    public final float get_shareScore() {
        return this._shareScore;
    }

    public final void setEnterUserDeviceType(int i) {
        this._enterUserDeviceType = i;
    }

    public final void setShareScore(float f) {
        this._shareScore = f;
    }

    public final void set_enterUserDeviceType(int i) {
        this._enterUserDeviceType = i;
    }

    public final void set_shareScore(float f) {
        this._shareScore = f;
    }

    public RoomReqUserData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final String getAudienceType() {
        int enterUserDeviceType = getEnterUserDeviceType();
        if (enterUserDeviceType != 0) {
            if (enterUserDeviceType != 2) {
                if (enterUserDeviceType != 3) {
                    return "";
                }
                return "second_device";
            }
            return "anchor_audience";
        }
        return "audience";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user_share_room_score", 1, C260380A2f.LIZJ, null);
        meta_user_share_room_score = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("enter_user_device_type", 2, C260330A2a.LIZJ, null);
        meta_enter_user_device_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomReqUserData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomReqUserData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(RoomReqUserData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
