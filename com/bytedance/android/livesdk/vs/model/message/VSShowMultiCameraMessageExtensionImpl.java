package com.bytedance.android.livesdk.vs.model.message;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.IShowMultiCameraMessage;
import com.bytedance.android.livesdk.vs.model.message.VSShowMultiCameraMessage;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public class VSShowMultiCameraMessageExtensionImpl extends ModelExtensionBase<IShowMultiCameraMessage, VSShowMultiCameraMessage> implements VSShowMultiCameraMessage, C07WH {
    public final List<VSCameraInfo> cameraInfos;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSShowMultiCameraMessageExtensionImpl(IShowMultiCameraMessage flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.live.base.model.message.IShowMultiCameraMessage
    public final int randomTime() {
        return getFlexInstance().randomTime();
    }

    @Override // com.bytedance.android.live.base.model.message.IShowMultiCameraMessage
    public final String returnMainMessage() {
        return getFlexInstance().returnMainMessage();
    }

    @Override // com.bytedance.android.live.base.model.message.IShowMultiCameraMessage
    public final void setReturnMainMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        getFlexInstance().setReturnMainMessage(message);
    }

    public VSShowMultiCameraMessageExtensionImpl() {
        this((IShowMultiCameraMessage) ((FlexModel) C21248617yr.LIZLLL(IShowMultiCameraMessage.class)));
    }

    @Override // com.bytedance.android.livesdk.vs.model.message.VSShowMultiCameraMessage
    public List<VSCameraInfo> getCameraInfos() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        VSShowMultiCameraMessage.Companion.getClass();
        return (List) dataNode.get(VSShowMultiCameraMessage.Companion.LIZIZ, arrayList);
    }
}
