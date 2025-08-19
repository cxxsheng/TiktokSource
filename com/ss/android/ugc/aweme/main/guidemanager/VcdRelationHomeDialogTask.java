package com.ss.android.ugc.aweme.main.guidemanager;

import X.AbstractC19824012aZ;
import X.C112J;
import X.C400101aG;
import X.C549160LYx;
import X.C808280VgV;
import X.C808390Vgg;
import X.C808420Vgj;
import X.C808500Vgr;
import android.app.Dialog;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.vcd.Vcd;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class VcdRelationHomeDialogTask extends AbstractC19824012aZ<Dialog> {
    public final Lazy e = LazyKt__LazyJVMKt.lazy((VcdRelationHomeDialogTask$relationDialogData$2) new Function0<C808420Vgj>() { // from class: com.ss.android.ugc.aweme.main.guidemanager.VcdRelationHomeDialogTask$relationDialogData$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C808420Vgj invoke() {
            C808390Vgg c808390VggLIZ = C808280VgV.LIZ();
            if (c808390VggLIZ != null) {
                return c808390VggLIZ.LJI();
            }
            return null;
        }
    });

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Vcd.LIZ().LJI(C808500Vgr.LIZ(context), new C808420Vgj(null, "", "", "", "", null, null, "others", null), null);
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AccountProxyService.userService().getCurUser().getAwemeHotsoonAuthRelation() > 0 || !StringsKt__StringsJVMKt.equals(Feed0VVManagerUtils.LIZJ(), "FEED", true)) {
            return false;
        }
        AccountProxyService.vcdService().getClass();
        if (!C400101aG.LIZIZ() || this.e.getValue() == null) {
            return false;
        }
        C808420Vgj c808420Vgj = (C808420Vgj) this.e.getValue();
        Intrinsics.checkNotNull(c808420Vgj);
        if (TextUtils.isEmpty(c808420Vgj.LJFF())) {
            return false;
        }
        C808420Vgj c808420Vgj2 = (C808420Vgj) this.e.getValue();
        Intrinsics.checkNotNull(c808420Vgj2);
        if (TextUtils.isEmpty(c808420Vgj2.LJ())) {
            return false;
        }
        return true;
    }
}
