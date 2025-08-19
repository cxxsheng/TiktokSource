package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata;

import X.C0FQE;
import X.C0FQF;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.picker.business.datasource.DataSourceIntegrityChecker;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class SimpleRecommendIMContact {
    public static boolean LIZ = true;

    public static void LIZLLL() {
        if (!LIZ) {
            return;
        }
        LIZ = false;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new SimpleRecommendIMContact$preload$1(null), 3, null);
    }

    public static boolean LIZ() {
        if (C0FQE.LIZIZ().getFriendCount() > 0 || C0FQE.LIZIZ().getFollowingCount() > 25) {
            return true;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getRelation().LJIIJ() || platformAbility.getRelation().LJI()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load share list: checkShowHeader, friendCount=");
        sb.append(C0FQE.LIZIZ().getFriendCount());
        sb.append(", followingCount=");
        sb.append(C0FQE.LIZIZ().getFollowingCount());
        IMLog.i(StringBuilderCache.release(sb));
        return false;
    }

    public static void LIZIZ(String source, RelationFilterParams parameters, IImContactService.ILoadCallback callback, int i, boolean z) {
        IImShareService shareService;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load share list: loadRecentContact, start load contact list, source=");
        sb.append(source);
        IMLog.i(StringBuilderCache.release(sb));
        C0FQF c0fqf = new C0FQF("SimpleRecommendIMContact", source);
        c0fqf.LIZ();
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
            shareService.LJLIIIL();
        }
        DataSourceIntegrityChecker.LIZ(new SimpleRecommendIMContact$loadRecentContact$1(parameters, source, i, c0fqf, z, callback, null));
    }
}
