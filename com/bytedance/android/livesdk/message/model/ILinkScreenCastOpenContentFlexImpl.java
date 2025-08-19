package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import com.bytedance.android.livesdk.message.model.ILinkScreenCastOpenContent;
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
public class ILinkScreenCastOpenContentFlexImpl extends FlexModelBase<ILinkScreenCastOpenContent> implements ILinkScreenCastOpenContent, C07WH {
    public final String liveCoreExtInfo;
    public final String rtcExtInfo;
    public final ILinkScreenCastInfo screenCastInfo;
    public NullableCachedModelProperty<ILinkScreenCastInfo> screenCastInfoDelegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkScreenCastOpenContent
    public ILinkScreenCastInfo getScreenCastInfo() {
        return this.screenCastInfoDelegate.getValue();
    }

    public ILinkScreenCastOpenContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkScreenCastOpenContent.class));
        ILinkScreenCastOpenContent.Companion.getClass();
        this.screenCastInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkScreenCastOpenContent.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkScreenCastOpenContent
    public String getLiveCoreExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkScreenCastOpenContent.Companion.getClass();
        return (String) dataNode.get(ILinkScreenCastOpenContent.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkScreenCastOpenContent
    public String getRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkScreenCastOpenContent.Companion.getClass();
        return (String) dataNode.get(ILinkScreenCastOpenContent.Companion.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkScreenCastOpenContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkScreenCastOpenContent.Companion.getClass();
        this.screenCastInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkScreenCastOpenContent.Companion.LIZIZ, null);
        getDataNode().initWith(reader, ILinkScreenCastOpenContent.Companion.LJ);
    }
}
