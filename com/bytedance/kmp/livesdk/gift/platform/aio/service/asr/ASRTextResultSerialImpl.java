package com.bytedance.kmp.livesdk.gift.platform.aio.service.asr;

import X.C07WH;
import X.C21221117uQ;
import X.InterfaceC21221217uR;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ASRTextResultSerialImpl extends SerializableObjectBase<InterfaceC21221217uR> implements InterfaceC21221217uR, C07WH {
    public String errorMessage;
    public String reqId;
    public long statusCode;
    public String step;
    public String text;

    public String getErrorMessage() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        return (String) dataNode.get(C21221117uQ.LIZLLL, "");
    }

    public String getReqId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        return (String) dataNode.get(C21221117uQ.LJFF, "");
    }

    @Override // X.InterfaceC21221217uR
    public long getStatusCode() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        return ((Long) dataNode.get(C21221117uQ.LIZJ, 0L)).longValue();
    }

    public String getStep() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        return (String) dataNode.get(C21221117uQ.LJ, "");
    }

    @Override // X.InterfaceC21221217uR
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        return (String) dataNode.get(C21221117uQ.LIZIZ, "");
    }

    @Override // X.InterfaceC21221217uR
    public void setErrorMessage(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        dataNode.set(C21221117uQ.LIZLLL, value);
    }

    @Override // X.InterfaceC21221217uR
    public void setReqId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        dataNode.set(C21221117uQ.LJFF, value);
    }

    @Override // X.InterfaceC21221217uR
    public void setStatusCode(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        dataNode.set(C21221117uQ.LIZJ, Long.valueOf(j));
    }

    @Override // X.InterfaceC21221217uR
    public void setStep(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        dataNode.set(C21221117uQ.LJ, value);
    }

    @Override // X.InterfaceC21221217uR
    public void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221217uR.LLLLLZIL.getClass();
        dataNode.set(C21221117uQ.LIZIZ, value);
    }
}
