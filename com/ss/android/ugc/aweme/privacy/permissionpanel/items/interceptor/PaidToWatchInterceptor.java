package com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor;

import X.C2255821DAz;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PaidToWatchInterceptor implements IItemClickInterceptor {
    public static volatile PaidToWatchInterceptor LIZLLL;
    public final int LIZIZ = 7000;
    public final List<PermissionItemType> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new PermissionItemType[]{PermissionItemType.PRIVATE, PermissionItemType.FRIEND, PermissionItemType.EXCLUDE, PermissionItemType.PART_SEE, PermissionItemType.CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_DONT_SHARE, PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS, PermissionItemType.MATE, PermissionItemType.MATE_AND_DONT_SHARE});

    public static PaidToWatchInterceptor LIZJ() {
        if (LIZLLL == null) {
            synchronized (PaidToWatchInterceptor.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PaidToWatchInterceptor();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final int getPriority() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final boolean LIZ(C2255821DAz interceptorParams) {
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        if (!interceptorParams.LIZ.isPaidToWatch() || !this.LIZJ.contains(interceptorParams.LIZIZ.LIZIZ)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final void LIZIZ(C2255821DAz interceptorParams) {
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        DmtToast.makeNeutralToast(interceptorParams.LIZIZ.LIZ, R.string.__res_0x7f116c0e).show();
        Function0<Unit> function0 = interceptorParams.LIZ.getPanelContext().LIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
