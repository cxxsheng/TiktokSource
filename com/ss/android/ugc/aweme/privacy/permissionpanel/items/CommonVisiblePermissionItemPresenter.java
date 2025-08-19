package com.ss.android.ugc.aweme.privacy.permissionpanel.items;

import X.C1DAR;
import X.C1DAW;
import X.C23568095f;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class CommonVisiblePermissionItemPresenter extends C1DAW {
    @Override // X.C1DAW, X.InterfaceC2255831DBa
    public final void LIZJ() {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleItemClick tempInterceptorStack-");
        List<IItemClickInterceptor> list = this.LJI;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS353S0000000_1.get$arr$(354), 31, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        C23568095f.LIZ("CVPIPresenter", StringBuilderCache.release(sb));
        if (this.LIZ.getDisablePermissionItemTypeList().contains(this.LIZIZ.LIZIZ)) {
            return;
        }
        Function0<Boolean> blockPermissionChangeAction = this.LIZ.getBlockPermissionChangeAction();
        if (blockPermissionChangeAction != null && blockPermissionChangeAction.invoke().booleanValue()) {
            Function0<Unit> function0 = this.LIZ.getPanelContext().LIZ;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (LJIIIZ(LJFF())) {
            return;
        }
        LJIIJJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonVisiblePermissionItemPresenter(C1DAR permissionItemParams, PermissionPanelParams params) {
        super(permissionItemParams, params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
    }
}
