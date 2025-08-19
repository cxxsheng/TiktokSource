package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget;

import X.InterfaceC1312030k8c;
import X.InterfaceC872300Y3t;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerVideoItemActionHelper$onLongPressAwemeListener$1 implements InterfaceC1312030k8c {
    public final /* synthetic */ StaggerVideoItemActionHelper LIZ;

    public StaggerVideoItemActionHelper$onLongPressAwemeListener$1(StaggerVideoItemActionHelper staggerVideoItemActionHelper) {
        this.LIZ = staggerVideoItemActionHelper;
    }

    @Override // X.InterfaceC1312030k8c
    public final void LIZ(final float f, final float f2) {
        Fragment containerFragment;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            IComplianceBusinessService iComplianceBusinessServiceBusinessService = ComplianceServiceProvider.businessService();
            Context context = this.LIZ.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iComplianceBusinessServiceBusinessService.showExitGuestModeDialog(context);
            return;
        }
        StaggerVideoItemActionHelper staggerVideoItemActionHelper = this.LIZ;
        Aweme aweme = staggerVideoItemActionHelper.i;
        InterfaceC872300Y3t interfaceC872300Y3t = staggerVideoItemActionHelper.g;
        if (interfaceC872300Y3t != null) {
            containerFragment = interfaceC872300Y3t.getContainerFragment();
        } else {
            containerFragment = null;
        }
        final StaggerVideoItemActionHelper staggerVideoItemActionHelper2 = this.LIZ;
        GlobalApiKt.ifNotNull(aweme, containerFragment, new Function2<Aweme, Fragment, Unit>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.StaggerVideoItemActionHelper$onLongPressAwemeListener$1$onLongPressAwemeSure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:80:0x0226  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.feed.model.Aweme r22, androidx.fragment.app.Fragment r23) {
                /*
                    Method dump skipped, instructions count: 553
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.StaggerVideoItemActionHelper$onLongPressAwemeListener$1$onLongPressAwemeSure$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }
}
