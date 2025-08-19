package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C0AFM;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.DeviceViewInfo")
/* loaded from: classes51.dex */
public final class DeviceViewMessage implements InterfaceC2508409lX {
    public static final C0AFM Companion = new C0AFM();
    public static final InterfaceC21248117ym<DeviceViewMessage> META;
    public static final InterfaceC21252217zR meta_device_id;
    public static final InterfaceC21252217zR meta_device_model;
    public static final InterfaceC21252217zR meta_rtc_info;
    public static final InterfaceC21252217zR meta_view_id;

    @SerializedName("device_id")
    public Long _deviceId;

    @SerializedName("device_model")
    public String _deviceModel;

    @SerializedName("rtc_info")
    public RTCInfo _rtcInfo;

    @SerializedName("view_id")
    public Long _viewId;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeviceViewMessage(ProtoReader reader) {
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

    public final Long getDeviceId() {
        return this._deviceId;
    }

    public final String getDeviceModel() {
        return this._deviceModel;
    }

    public final RTCInfo getRtcInfo() {
        return this._rtcInfo;
    }

    public final Long getViewId() {
        return this._viewId;
    }

    public final Long get_deviceId() {
        return this._deviceId;
    }

    public final String get_deviceModel() {
        return this._deviceModel;
    }

    public final RTCInfo get_rtcInfo() {
        return this._rtcInfo;
    }

    public final Long get_viewId() {
        return this._viewId;
    }

    public final void setDeviceId(Long l) {
        this._deviceId = l;
    }

    public final void setDeviceModel(String str) {
        this._deviceModel = str;
    }

    public final void setRtcInfo(RTCInfo rTCInfo) {
        this._rtcInfo = rTCInfo;
    }

    public final void setViewId(Long l) {
        this._viewId = l;
    }

    public final void set_deviceId(Long l) {
        this._deviceId = l;
    }

    public final void set_deviceModel(String str) {
        this._deviceModel = str;
    }

    public final void set_rtcInfo(RTCInfo rTCInfo) {
        this._rtcInfo = rTCInfo;
    }

    public final void set_viewId(Long l) {
        this._viewId = l;
    }

    public DeviceViewMessage() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("device_id", 1, c0a2z, null);
        meta_device_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("device_model", 2, C260390A2g.LIZJ, null);
        meta_device_model = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("view_id", 3, c0a2z, null);
        meta_view_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rtc_info", 4, new C21247617yh("webcast.im.RTCInfo"), AFLambdaS301S0000000_5.get$arr$(2407));
        meta_rtc_info = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DeviceViewMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DeviceViewInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(DeviceViewMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
