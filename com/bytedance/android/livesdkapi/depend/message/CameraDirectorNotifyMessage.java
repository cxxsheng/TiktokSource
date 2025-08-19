package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C263570AEm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.CameraDirectorNotifyMessage")
/* loaded from: classes51.dex */
public final class CameraDirectorNotifyMessage extends BaseLiveMessage implements Serializable, InterfaceC2508409lX {
    public static final C263570AEm Companion = new C263570AEm();
    public static final InterfaceC21248117ym<CameraDirectorNotifyMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_connected_num;
    public static final InterfaceC21252217zR meta_current_device_view;
    public static final InterfaceC21252217zR meta_main_device_view;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_sub_device_view;
    public static final InterfaceC21252217zR meta_toast;

    @SerializedName("connected_num")
    public Long _connectedNum;

    @SerializedName("current_device_view")
    public DeviceViewMessage _currentDeviceView;

    @SerializedName("main_device_view")
    public DeviceViewMessage _mainDeviceView;

    @SerializedName("status")
    public Integer _status;

    @SerializedName("sub_device_view")
    public DeviceViewMessage _subDeviceView;

    @SerializedName("toast")
    public String _toast;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Long getConnectedNum() {
        return this._connectedNum;
    }

    public final DeviceViewMessage getCurrentDeviceView() {
        return this._currentDeviceView;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final DeviceViewMessage getMainDeviceView() {
        return this._mainDeviceView;
    }

    public final Integer getStatus() {
        return this._status;
    }

    public final DeviceViewMessage getSubDeviceView() {
        return this._subDeviceView;
    }

    public final String getToast() {
        return this._toast;
    }

    public final Long get_connectedNum() {
        return this._connectedNum;
    }

    public final DeviceViewMessage get_currentDeviceView() {
        return this._currentDeviceView;
    }

    public final DeviceViewMessage get_mainDeviceView() {
        return this._mainDeviceView;
    }

    public final Integer get_status() {
        return this._status;
    }

    public final DeviceViewMessage get_subDeviceView() {
        return this._subDeviceView;
    }

    public final String get_toast() {
        return this._toast;
    }

    public final void setConnectedNum(Long l) {
        this._connectedNum = l;
    }

    public final void setCurrentDeviceView(DeviceViewMessage deviceViewMessage) {
        this._currentDeviceView = deviceViewMessage;
    }

    public final void setMainDeviceView(DeviceViewMessage deviceViewMessage) {
        this._mainDeviceView = deviceViewMessage;
    }

    public final void setStatus(Integer num) {
        this._status = num;
    }

    public final void setSubDeviceView(DeviceViewMessage deviceViewMessage) {
        this._subDeviceView = deviceViewMessage;
    }

    public final void setToast(String str) {
        this._toast = str;
    }

    public final void set_connectedNum(Long l) {
        this._connectedNum = l;
    }

    public final void set_currentDeviceView(DeviceViewMessage deviceViewMessage) {
        this._currentDeviceView = deviceViewMessage;
    }

    public final void set_mainDeviceView(DeviceViewMessage deviceViewMessage) {
        this._mainDeviceView = deviceViewMessage;
    }

    public final void set_status(Integer num) {
        this._status = num;
    }

    public final void set_subDeviceView(DeviceViewMessage deviceViewMessage) {
        this._subDeviceView = deviceViewMessage;
    }

    public final void set_toast(String str) {
        this._toast = str;
    }

    public CameraDirectorNotifyMessage() {
        this.type = MessageType.LIVE_MULTI_CAMERA_DIRECTOR;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("status", 2, C260330A2a.LIZJ, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast", 3, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("connected_num", 4, C0A2Z.LIZJ, null);
        meta_connected_num = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("current_device_view", 5, new C21247617yh("webcast.im.DeviceViewInfo"), AFLambdaS301S0000000_5.get$arr$(2403));
        meta_current_device_view = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("main_device_view", 6, new C21247617yh("webcast.im.DeviceViewInfo"), AFLambdaS301S0000000_5.get$arr$(2404));
        meta_main_device_view = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("sub_device_view", 7, new C21247617yh("webcast.im.DeviceViewInfo"), AFLambdaS301S0000000_5.get$arr$(2405));
        meta_sub_device_view = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2402));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk3, c21247917yk7, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CameraDirectorNotifyMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CameraDirectorNotifyMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(CameraDirectorNotifyMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraDirectorNotifyMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LIVE_MULTI_CAMERA_DIRECTOR;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
