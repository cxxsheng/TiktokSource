package com.ss.android.ugc.aweme.im.sdk.relations.core;

import X.C0FQE;
import X.C194974119t;
import com.bytedance.ies.im.core.api.exp.ImSharePanelDataOpt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class SharePanelRelationModel$requireLoader$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public SharePanelRelationModel$requireLoader$1(Object obj) {
        super(0, obj, SharePanelRelationModel.class, "interceptStart", "interceptStart()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        int iLJIIL;
        int iLJIILIIL;
        boolean z = true;
        if (((BaseRelationModel) this.receiver).b.LJFF) {
            if (ImSharePanelDataOpt.LIZ()) {
                iLJIIL = C0FQE.LIZIZ().getFollowingCount();
            } else {
                C194974119t.LJIILLIIL().getClass();
                iLJIIL = C194974119t.LJIIL("SharePanelRelationModel-getCurUserFollowingCount", false);
            }
            if (ImSharePanelDataOpt.LIZ()) {
                iLJIILIIL = C0FQE.LIZIZ().getFriendCount();
            } else {
                C194974119t.LJIILLIIL().getClass();
                iLJIILIIL = C194974119t.LJIILIIL("SharePanelRelationModel-getCurUserFriendsCount");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SharePanelRelationModel checkShowHeader: ");
            sb.append(iLJIIL);
            sb.append(", ");
            sb.append(iLJIILIIL);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getRelation().LJIIJ() && !platformAbility.getRelation().LJI() && iLJIIL <= 25 && iLJIILIIL <= 0) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
