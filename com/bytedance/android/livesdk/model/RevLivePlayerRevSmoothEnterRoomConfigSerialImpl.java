package com.bytedance.android.livesdk.model;

import X.C07WH;
import X.C17U6;
import X.InterfaceC20884116hA;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevLivePlayerRevSmoothEnterRoomConfigSerialImpl extends SerializableObjectBase<InterfaceC20884116hA> implements InterfaceC20884116hA, C07WH {
    public final long removeFrameViewMockTimeOut;
    public final boolean removeFrameViewMockWhenPause;
    public final boolean smoothClose;
    public final boolean smoothViewMock;
    public final boolean totalSwitch;

    public long getRemoveFrameViewMockTimeOut() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20884116hA.LLLIIL.getClass();
        return ((Long) dataNode.get(C17U6.LJFF, 10L)).longValue();
    }

    public boolean getRemoveFrameViewMockWhenPause() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20884116hA.LLLIIL.getClass();
        return ((Boolean) dataNode.get(C17U6.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20884116hA
    public boolean getSmoothClose() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20884116hA.LLLIIL.getClass();
        return ((Boolean) dataNode.get(C17U6.LIZLLL, bool)).booleanValue();
    }

    public boolean getSmoothViewMock() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20884116hA.LLLIIL.getClass();
        return ((Boolean) dataNode.get(C17U6.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20884116hA
    public boolean getTotalSwitch() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20884116hA.LLLIIL.getClass();
        return ((Boolean) dataNode.get(C17U6.LIZIZ, bool)).booleanValue();
    }
}
