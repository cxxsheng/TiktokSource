package com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor;

import X.C2255821DAz;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.utils.AdAuthManageHelper;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AdAuthInterceptor implements IItemClickInterceptor {
    public static volatile AdAuthInterceptor LIZLLL;
    public final int LIZIZ = ReportExperiment.REPORT_RANDOM_MAX;
    public final List<PermissionItemType> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new PermissionItemType[]{PermissionItemType.PRIVATE, PermissionItemType.FRIEND, PermissionItemType.EXCLUDE, PermissionItemType.PART_SEE, PermissionItemType.CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS});

    public static AdAuthInterceptor LIZJ() {
        if (LIZLLL == null) {
            synchronized (AdAuthInterceptor.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AdAuthInterceptor();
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
    public final void LIZIZ(C2255821DAz interceptorParams) {
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        AdAuthManageHelper adAuthManageHelper = AdAuthManageHelper.LIZ;
        Context context = interceptorParams.LIZIZ.LIZ;
        AdAuthManageHelper.Scene scene = AdAuthManageHelper.Scene.SET_PRIVATE;
        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(interceptorParams, 435);
        adAuthManageHelper.getClass();
        AdAuthManageHelper.LIZJ(context, scene, aLambdaS879S0100000_48);
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final boolean LIZ(C2255821DAz interceptorParams) {
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        if (!interceptorParams.LIZ.isFromAdAuth() || !this.LIZJ.contains(interceptorParams.LIZIZ.LIZIZ)) {
            return false;
        }
        PermissionItemType permissionItemType = interceptorParams.LIZIZ.LIZIZ;
        PermissionItemType permissionItemType2 = PermissionItemType.EXCLUDE;
        if (permissionItemType == permissionItemType2) {
            Integer num = interceptorParams.LJ;
            int value = permissionItemType2.getValue();
            if ((num == null || num.intValue() != value) && !interceptorParams.LJFF.isEmpty()) {
                return false;
            }
            return true;
        }
        PermissionItemType permissionItemType3 = PermissionItemType.PART_SEE;
        if (permissionItemType != permissionItemType3) {
            return true;
        }
        Integer num2 = interceptorParams.LJ;
        int value2 = permissionItemType3.getValue();
        if ((num2 == null || num2.intValue() != value2) && !interceptorParams.LJFF.isEmpty()) {
            return false;
        }
        return true;
    }
}
