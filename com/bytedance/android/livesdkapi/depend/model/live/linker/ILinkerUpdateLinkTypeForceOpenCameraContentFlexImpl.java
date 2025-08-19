package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0AAL;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerUpdateLinkTypeForceOpenCameraContentFlexImpl extends FlexModelBase<ILinkerUpdateLinkTypeForceOpenCameraContent> implements ILinkerUpdateLinkTypeForceOpenCameraContent, C07WH {
    public final String fromOpenId;
    public final Long fromUserId;
    public final Integer linkType;
    public final ILinkmicMediaInfoBridge linkmicMediaInfo;
    public NullableCachedModelProperty<ILinkmicMediaInfoBridge> linkmicMediaInfoDelegate;
    public final String toOpenId;
    public final Long toUserId;
    public final String toast;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent
    public ILinkmicMediaInfoBridge getLinkmicMediaInfo() {
        return this.linkmicMediaInfoDelegate.getValue();
    }

    public ILinkerUpdateLinkTypeForceOpenCameraContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerUpdateLinkTypeForceOpenCameraContent.class));
        ILinkerUpdateLinkTypeForceOpenCameraContent.Companion.getClass();
        this.linkmicMediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AAL.LJFF, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent
    public String getFromOpenId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateLinkTypeForceOpenCameraContent.Companion.getClass();
        return (String) dataNode.get(C0AAL.LJI, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent
    public Long getFromUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateLinkTypeForceOpenCameraContent.Companion.getClass();
        return (Long) dataNode.get(C0AAL.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent
    public Integer getLinkType() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateLinkTypeForceOpenCameraContent.Companion.getClass();
        return (Integer) dataNode.get(C0AAL.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent
    public String getToOpenId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateLinkTypeForceOpenCameraContent.Companion.getClass();
        return (String) dataNode.get(C0AAL.LJII, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent
    public Long getToUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateLinkTypeForceOpenCameraContent.Companion.getClass();
        return (Long) dataNode.get(C0AAL.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateLinkTypeForceOpenCameraContent.Companion.getClass();
        return (String) dataNode.get(C0AAL.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerUpdateLinkTypeForceOpenCameraContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkerUpdateLinkTypeForceOpenCameraContent.Companion.getClass();
        this.linkmicMediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AAL.LJFF, null);
        getDataNode().initWith(reader, C0AAL.LJIIIIZZ);
    }
}
