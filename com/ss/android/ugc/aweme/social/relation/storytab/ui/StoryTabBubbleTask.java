package com.ss.android.ugc.aweme.social.relation.storytab.ui;

import X.AbstractC19824012aZ;
import X.C10TZ;
import X.C10WB;
import X.C10Y0;
import X.C112J;
import X.C19382710la;
import X.C19512111Fk;
import X.C549160LYx;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class StoryTabBubbleTask extends AbstractC19824012aZ<DuxPopover> {
    public final long e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(690));

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) throws InterruptedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Thread.sleep(this.e);
        C549160LYx.LIZ(this, true);
    }

    public StoryTabBubbleTask(long j) {
        this.e = j;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null) {
            return C19512111Fk.LIZIZ.isInMainPageProfile(fragmentActivityLIZJ);
        }
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        C10TZ c10tz;
        ProfileBubbleManager profileBubbleManager;
        Intrinsics.checkNotNullParameter(context, "context");
        long jLJIJI = FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIJI();
        if (jLJIJI != -1 && System.currentTimeMillis() - jLJIJI <= ((Number) this.f.getValue()).intValue() * 1000 && (c10tz = C10WB.LIZIZ(context).f) != null && (profileBubbleManager = c10tz.q) != null) {
            Lazy<C19382710la> lazy = StoryTabBubbleManager.LIZIZ;
            return C10Y0.LIZ(profileBubbleManager);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ee  */
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C112J r16) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.relation.storytab.ui.StoryTabBubbleTask.LIZLLL(X.112J):java.lang.Object");
    }
}
