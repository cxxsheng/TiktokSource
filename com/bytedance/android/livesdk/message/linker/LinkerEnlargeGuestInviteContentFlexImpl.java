package com.bytedance.android.livesdk.message.linker;

import X.C07WH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent;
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
public class LinkerEnlargeGuestInviteContentFlexImpl extends FlexModelBase<LinkerEnlargeGuestInviteContent> implements LinkerEnlargeGuestInviteContent, C07WH {
    public final String _fromOpenId;
    public final long _fromUid;
    public final String _toOpenId;
    public final long _toUid;
    public final int inviteType;
    public final int targetEnlargeGuestType;
    public final IImageModel uiImage;
    public NullableCachedModelProperty<IImageModel> uiImageDelegate;

    @Override // com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent
    public IImageModel getUiImage() {
        return this.uiImageDelegate.getValue();
    }

    public LinkerEnlargeGuestInviteContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkerEnlargeGuestInviteContent.class));
        LinkerEnlargeGuestInviteContent.Companion.getClass();
        this.uiImageDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerEnlargeGuestInviteContent.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent
    public int getInviteType() {
        FlexDataNode dataNode = getDataNode();
        LinkerEnlargeGuestInviteContent.Companion.getClass();
        return ((Integer) dataNode.get(LinkerEnlargeGuestInviteContent.Companion.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent
    public int getTargetEnlargeGuestType() {
        FlexDataNode dataNode = getDataNode();
        LinkerEnlargeGuestInviteContent.Companion.getClass();
        return ((Integer) dataNode.get(LinkerEnlargeGuestInviteContent.Companion.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent
    public String get_fromOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkerEnlargeGuestInviteContent.Companion.getClass();
        return (String) dataNode.get(LinkerEnlargeGuestInviteContent.Companion.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent
    public long get_fromUid() {
        FlexDataNode dataNode = getDataNode();
        LinkerEnlargeGuestInviteContent.Companion.getClass();
        return ((Long) dataNode.get(LinkerEnlargeGuestInviteContent.Companion.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent
    public String get_toOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkerEnlargeGuestInviteContent.Companion.getClass();
        return (String) dataNode.get(LinkerEnlargeGuestInviteContent.Companion.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent
    public long get_toUid() {
        FlexDataNode dataNode = getDataNode();
        LinkerEnlargeGuestInviteContent.Companion.getClass();
        return ((Long) dataNode.get(LinkerEnlargeGuestInviteContent.Companion.LJFF, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerEnlargeGuestInviteContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        LinkerEnlargeGuestInviteContent.Companion.getClass();
        this.uiImageDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerEnlargeGuestInviteContent.Companion.LIZJ, null);
        getDataNode().initWith(reader, LinkerEnlargeGuestInviteContent.Companion.LJIIIIZZ);
    }
}
