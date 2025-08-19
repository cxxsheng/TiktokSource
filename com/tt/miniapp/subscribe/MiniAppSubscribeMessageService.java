package com.tt.miniapp.subscribe;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class MiniAppSubscribeMessageService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public static final Lazy<JSONObject> subscribeSetting$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(622));
    public static final Lazy<Boolean> lcpPreload$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(621));

    public abstract void cleanSubscribeMessageCache();

    public abstract boolean hasInitSubscribeMessageCache();

    public abstract boolean hasSubscribeMessageCache();

    public abstract void initSubscribeMessageCache();

    public static final class Companion {
        public final boolean getLcpPreload() {
            return MiniAppSubscribeMessageService.lcpPreload$delegate.getValue().booleanValue();
        }

        public final JSONObject getSubscribeSetting() {
            return MiniAppSubscribeMessageService.subscribeSetting$delegate.getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppSubscribeMessageService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
