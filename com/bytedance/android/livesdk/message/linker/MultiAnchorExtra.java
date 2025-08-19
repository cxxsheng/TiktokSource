package com.bytedance.android.livesdk.message.linker;

import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.MultiAnchorExtra")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MultiAnchorExtra extends FlexModelBase<IMultiAnchorExtraBridge> implements IMultiAnchorExtraBridge {

    @SerializedName("invite_role")
    public int mInviteRole;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge
    public int getInviteRole() {
        return this.mInviteRole;
    }

    public MultiAnchorExtra() {
        super(IMultiAnchorExtraBridge.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiAnchorExtra{inviteRole=");
        sb.append(this.mInviteRole);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
