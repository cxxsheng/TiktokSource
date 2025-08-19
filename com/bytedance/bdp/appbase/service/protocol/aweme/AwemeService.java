package com.bytedance.bdp.appbase.service.protocol.aweme;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AwemeService extends ContextService<BdpAppContext> {

    public interface GetPlatformIMSchemaListener {
        void onFail(int i, String str);

        void onSuccess(String str);
    }

    public abstract void followAwemeAccountDirectly(Activity activity, String str, String str2, FollowAwemeCallback followAwemeCallback);

    public abstract void getFollowAwemeModel(AwemeCallback awemeCallback);

    public abstract String getHostClientSessionId();

    public abstract boolean hasAwemeDepend();

    public abstract boolean hasLogin();

    public abstract void openAwemeContact(String str, GetPlatformIMSchemaListener getPlatformIMSchemaListener);

    public abstract void openAwemeUserProfile(Activity activity, String str, String str2, String str3, boolean z, FollowAwemeCallback followAwemeCallback);

    public abstract void queryAwemeUserInfo(String str, String str2, String str3, Function1<? super AwemeUserInfoModel, Unit> function1, Function0<Unit> function0, Function1<? super BaseOperateResult, Unit> function12);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
