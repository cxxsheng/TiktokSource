package com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor;

import X.C2255821DAz;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NewChallengeInterceptor implements IItemClickInterceptor {
    public static volatile NewChallengeInterceptor LIZLLL;
    public final int LIZIZ = 10000;
    public final List<PermissionItemType> LIZJ = CollectionsKt__CollectionsJVMKt.listOf(PermissionItemType.PRIVATE);

    public static NewChallengeInterceptor LIZJ() {
        if (LIZLLL == null) {
            synchronized (NewChallengeInterceptor.class) {
                if (LIZLLL == null) {
                    LIZLLL = new NewChallengeInterceptor();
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
        if (!interceptorParams.LIZ.isDyliteNewChallenge() || !this.LIZJ.contains(interceptorParams.LIZIZ.LIZIZ) || interceptorParams.LIZIZ.LIZ == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final void LIZIZ(C2255821DAz interceptorParams) {
        Fragment fragment;
        Activity activity;
        IGoldBoosterDialog iGoldBoosterDialogLIZ;
        Object obj;
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        Object outerLifecycleOwner = interceptorParams.LIZ.getOuterLifecycleOwner();
        String str = null;
        if (!(outerLifecycleOwner instanceof Activity) || (activity = (Activity) outerLifecycleOwner) == null) {
            LifecycleOwner outerLifecycleOwner2 = interceptorParams.LIZ.getOuterLifecycleOwner();
            if ((outerLifecycleOwner2 instanceof Fragment) && (fragment = (Fragment) outerLifecycleOwner2) != null) {
                activity = fragment.getActivity();
            } else {
                return;
            }
        }
        if (activity != null && (iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ()) != null) {
            String awemeId = interceptorParams.LIZ.getAwemeId();
            Map<String, Object> extraMobMap = interceptorParams.LIZ.getExtraMobMap();
            if (extraMobMap != null) {
                obj = extraMobMap.get("enter_from");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            }
            iGoldBoosterDialogLIZ.tryShowRetentionDialog(activity, 2, awemeId, str, new ALambdaS520S0200000_48(this, interceptorParams, 93));
        }
    }
}
