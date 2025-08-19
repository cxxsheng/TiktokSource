package com.bytedance.minigame.merge.appbase.service.protocol.hostRelated;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class HostRelatedService extends ContextService<BdpAppContext> {

    public interface AwemeVideoViewCallback {
        void hostNotSupport();

        void onFailure(String str, int i);

        void onSuccess();
    }

    public static final class Constent {
        public static final Constent INSTANCE = new Constent();
    }

    public interface DealUserRelationListener {
        void hostNotSupport();

        void onDealUserRelationFail(String str);

        void onInternalError(String str);

        void onSuccess();
    }

    public interface OpenCustomerServiceCallback {
        void hostNotSupport();

        void onFailure(String str);

        void onLoginFail();

        void onLoginUnSupport();

        void onLoginWhenBackground();

        void onSuccess();
    }

    public enum OpenUserProfileError {
        BAD_OPEN_ID
    }

    public interface OpenUserProfileListener {
        void hostNotSupport();

        void onInternalError(String str);

        void onOpenIdIllegal();

        void onSuccess();
    }

    public abstract void dealUserRelation(JSONObject jSONObject, String str, String str2, DealUserRelationListener dealUserRelationListener);

    public abstract void navigateToVideoView(String str, AwemeVideoViewCallback awemeVideoViewCallback);

    public abstract void openCustomerService(OpenCustomerServiceCallback openCustomerServiceCallback);

    public abstract void openUserProfile(String str, ExtendOperateListener<OpenUserProfileError> extendOperateListener, String str2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostRelatedService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
