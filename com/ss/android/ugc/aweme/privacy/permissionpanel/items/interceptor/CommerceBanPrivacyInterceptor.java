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
public final class CommerceBanPrivacyInterceptor implements IItemClickInterceptor {
    public static volatile CommerceBanPrivacyInterceptor LIZLLL;
    public final int LIZIZ = 9000;
    public final List<PermissionItemType> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new PermissionItemType[]{PermissionItemType.PRIVATE, PermissionItemType.FRIEND, PermissionItemType.EXCLUDE, PermissionItemType.PART_SEE, PermissionItemType.CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_DONT_SHARE, PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS, PermissionItemType.MATE, PermissionItemType.MATE_AND_DONT_SHARE});

    public static CommerceBanPrivacyInterceptor LIZJ() {
        if (LIZLLL == null) {
            synchronized (CommerceBanPrivacyInterceptor.class) {
                if (LIZLLL == null) {
                    LIZLLL = new CommerceBanPrivacyInterceptor();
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
        if (!interceptorParams.LIZ.isSpecifyAdType() || !interceptorParams.LIZ.isTipForPrivacy() || !this.LIZJ.contains(interceptorParams.LIZIZ.LIZIZ)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final void LIZIZ(C2255821DAz interceptorParams) {
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        if (interceptorParams.LIZ.isTipForPrivacy() && interceptorParams.LIZ.isSpecifyAdType()) {
            DmtToast.makeNeutralToast(interceptorParams.LIZIZ.LIZ, R.string.__res_0x7f116bd3).show();
            Function0<Unit> function0 = interceptorParams.LIZ.getPanelContext().LIZ;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
