package com.bytedance.minigame.merge.appbase.service.protocol.hostRelated;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.entity.CreateFollowButtonEntity;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class FollowService extends ContextService<BdpAppContext> {

    public interface FollowOfficialAccountListener {
        void followOfficialAccountFail(String str, int i);

        void onInternalError(String str);

        void onSuccess(int i, String str);
    }

    public interface OperateFollowButtonListener {
        void illegalButtonId();

        void nativeViewNotFound();

        void onInternalError(String str);

        void onSuccess();
    }

    public abstract Chain<NetResult<Boolean>> checkFollowState();

    public abstract CreateFollowButtonEntity.Result createFollowButton(String str, String str2, String str3, JSONObject jSONObject);

    public abstract void followOfficialAccount(FollowOfficialAccountListener followOfficialAccountListener);

    public abstract void operateFollowButton(String str, String str2, OperateFollowButtonListener operateFollowButtonListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
