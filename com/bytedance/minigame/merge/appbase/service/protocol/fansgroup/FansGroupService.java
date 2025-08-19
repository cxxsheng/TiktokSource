package com.bytedance.minigame.merge.appbase.service.protocol.fansgroup;

import android.os.Bundle;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class FansGroupService extends ContextService<BdpAppContext> {
    public abstract void checkGroupInfo(Bundle bundle, CheckGroupInfoCallBack checkGroupInfoCallBack);

    public abstract void createGroupInfo(Bundle bundle, CreateGroupInfoCallback createGroupInfoCallback);

    public abstract void joinGroup(Bundle bundle, JoinGroupCallBack joinGroupCallBack);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansGroupService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
