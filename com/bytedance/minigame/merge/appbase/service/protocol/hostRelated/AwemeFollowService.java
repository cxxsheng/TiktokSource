package com.bytedance.minigame.merge.appbase.service.protocol.hostRelated;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AwemeFollowService extends ContextService<BdpAppContext> {

    public interface FollowAwemeOfficialAccountListener {
        void onFailure(String str);

        void onSuccess(Boolean bool);
    }

    public abstract void followAwemeOfficialAccount(Activity activity, FollowAwemeModel followAwemeModel, FollowAwemeOfficialAccountListener followAwemeOfficialAccountListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeFollowService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
