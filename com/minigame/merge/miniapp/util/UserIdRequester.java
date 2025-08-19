package com.minigame.merge.miniapp.util;

import X.C488900Izd;
import X.C488910Ize;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUidRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserIdRequesterParams;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UserIdRequester extends ContextService<BdpAppContext> {
    public static final C488910Ize Companion = new Object() { // from class: X.0Ize
    };
    public final C488900Izd a;

    public final C488900Izd getUidRequester() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Izd] */
    public UserIdRequester(final BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new AbsUidRequester(appContext) { // from class: X.0Izd
            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUidRequester
            public final String getQuery_UserIdRequester_Aid() {
                String appId = HostAppInfoUtil.getInstance().getAppId();
                Intrinsics.checkNotNullExpressionValue(appId, "getInstance().getAppId()");
                return appId;
            }

            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUidRequester
            public final String getQuery_UserIdRequester_Appid() {
                String appId = ((AbsUidRequester) this).appContext.getAppInfo().getAppId();
                if (appId != null) {
                    return appId;
                }
                throw new IllegalArgumentException("appContext no appid!");
            }

            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUidRequester
            public final String getQuery_UserIdRequester_Ttcode() {
                String str = TTCodeHolder.getCode(((AbsUidRequester) this).appContext.getApplicationContext()).code;
                Intrinsics.checkNotNullExpressionValue(str, "getCode(appContext.applicationContext).code");
                return str;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext);
                Intrinsics.checkNotNullParameter(appContext, "appContext");
            }
        };
    }

    public final Chain<NetResult<String>> requestUserId(UserIdRequesterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return requestUserIdRequester(params).map(new ALambdaS948S0100000_11(this, 481));
    }
}
