package com.bytedance.android.livesdk.message.linker;

import X.C07WH;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.linker.LinkerApplyStrongReminderContent;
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
public class LinkerApplyStrongReminderContentFlexImpl extends FlexModelBase<LinkerApplyStrongReminderContent> implements LinkerApplyStrongReminderContent, C07WH {
    public int source;
    public IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.livesdk.message.linker.LinkerApplyStrongReminderContent
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerApplyStrongReminderContent
    public void setUser(IBaseUser iBaseUser) {
        this.userDelegate.setValue(iBaseUser);
    }

    public LinkerApplyStrongReminderContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkerApplyStrongReminderContent.class));
        LinkerApplyStrongReminderContent.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerApplyStrongReminderContent.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerApplyStrongReminderContent
    public int getSource() {
        FlexDataNode dataNode = getDataNode();
        LinkerApplyStrongReminderContent.Companion.getClass();
        return ((Integer) dataNode.get(LinkerApplyStrongReminderContent.Companion.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerApplyStrongReminderContent
    public void setSource(int i) {
        FlexDataNode dataNode = getDataNode();
        LinkerApplyStrongReminderContent.Companion.getClass();
        dataNode.set(LinkerApplyStrongReminderContent.Companion.LIZIZ, Integer.valueOf(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerApplyStrongReminderContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        LinkerApplyStrongReminderContent.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerApplyStrongReminderContent.Companion.LIZJ, null);
        getDataNode().initWith(reader, LinkerApplyStrongReminderContent.Companion.LIZLLL);
    }
}
