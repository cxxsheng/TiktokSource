package com.bytedance.android.livesdk.message.linker;

import X.C07WH;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.linker.LinkerDegradeAlertContent;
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
public class LinkerDegradeAlertContentFlexImpl extends FlexModelBase<LinkerDegradeAlertContent> implements LinkerDegradeAlertContent, C07WH {
    public final String degrade_content;
    public IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.livesdk.message.linker.LinkerDegradeAlertContent
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerDegradeAlertContent
    public void setUser(IBaseUser iBaseUser) {
        this.userDelegate.setValue(iBaseUser);
    }

    public LinkerDegradeAlertContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkerDegradeAlertContent.class));
        LinkerDegradeAlertContent.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerDegradeAlertContent.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerDegradeAlertContent
    public String getDegrade_content() {
        FlexDataNode dataNode = getDataNode();
        LinkerDegradeAlertContent.Companion.getClass();
        return (String) dataNode.get(LinkerDegradeAlertContent.Companion.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerDegradeAlertContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        LinkerDegradeAlertContent.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerDegradeAlertContent.Companion.LIZJ, null);
        getDataNode().initWith(reader, LinkerDegradeAlertContent.Companion.LIZLLL);
    }
}
