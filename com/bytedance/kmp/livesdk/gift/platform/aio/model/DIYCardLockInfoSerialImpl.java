package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21219717uC;
import X.InterfaceC21219617uB;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class DIYCardLockInfoSerialImpl extends SerializableObjectBase<InterfaceC21219617uB> implements InterfaceC21219617uB, C07WH {
    public String cellText;
    public int lockStatus;
    public String reason;
    public String schema;
    public String toast;

    public String getCellText() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        return (String) dataNode.get(C21219717uC.LJFF, "");
    }

    public int getLockStatus() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        return ((Integer) dataNode.get(C21219717uC.LIZIZ, 0)).intValue();
    }

    public String getReason() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        return (String) dataNode.get(C21219717uC.LIZLLL, "");
    }

    public String getSchema() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        return (String) dataNode.get(C21219717uC.LJ, "");
    }

    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        return (String) dataNode.get(C21219717uC.LIZJ, "");
    }

    public void setCellText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        dataNode.set(C21219717uC.LJFF, value);
    }

    public void setLockStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        dataNode.set(C21219717uC.LIZIZ, Integer.valueOf(i));
    }

    public void setReason(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        dataNode.set(C21219717uC.LIZLLL, value);
    }

    public void setSchema(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        dataNode.set(C21219717uC.LJ, value);
    }

    public void setToast(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219617uB.LLLLLJLJLL.getClass();
        dataNode.set(C21219717uC.LIZJ, value);
    }
}
