package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent;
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
public class LinkerPrepareInviteContentFlexImpl extends FlexModelBase<LinkerPrepareInviteContent> implements LinkerPrepareInviteContent, C07WH {
    public IText content;
    public NullableCachedModelProperty<IText> contentDelegate;
    public String fromOpenId;
    public long fromRoomId;
    public long fromUserId;
    public IBaseUser invitorUser;
    public NullableCachedModelProperty<IBaseUser> invitorUserDelegate;
    public String source;
    public String toOpenId;
    public long toUserId;

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public IText getContent() {
        return this.contentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public IBaseUser getInvitorUser() {
        return this.invitorUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public void setContent(IText iText) {
        this.contentDelegate.setValue(iText);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public void setInvitorUser(IBaseUser iBaseUser) {
        this.invitorUserDelegate.setValue(iBaseUser);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public String getFromOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return (String) dataNode.get(LinkerPrepareInviteContent.Companion.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public long getFromRoomId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return ((Long) dataNode.get(LinkerPrepareInviteContent.Companion.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public long getFromUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return ((Long) dataNode.get(LinkerPrepareInviteContent.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public String getSource() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return (String) dataNode.get(LinkerPrepareInviteContent.Companion.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public String getToOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return (String) dataNode.get(LinkerPrepareInviteContent.Companion.LJFF, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public long getToUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return ((Long) dataNode.get(LinkerPrepareInviteContent.Companion.LJ, 0L)).longValue();
    }

    public LinkerPrepareInviteContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkerPrepareInviteContent.class));
        LinkerPrepareInviteContent.Companion.getClass();
        this.invitorUserDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerPrepareInviteContent.Companion.LJI, null);
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerPrepareInviteContent.Companion.LJII, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public void setSource(String str) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LJIIIIZZ, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public void setFromOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public void setFromRoomId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public void setFromUserId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public void setToOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LJFF, value);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.LinkerPrepareInviteContent
    public void setToUserId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerPrepareInviteContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        LinkerPrepareInviteContent.Companion.getClass();
        this.invitorUserDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerPrepareInviteContent.Companion.LJI, null);
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerPrepareInviteContent.Companion.LJII, null);
        getDataNode().initWith(reader, LinkerPrepareInviteContent.Companion.LJIIIZ);
    }
}
