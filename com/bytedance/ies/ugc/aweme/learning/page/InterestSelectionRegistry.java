package com.bytedance.ies.ugc.aweme.learning.page;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C0X6E;
import X.C11ED;
import X.C11EK;
import X.C1360010lO0;
import X.C1364190lUk;
import X.C19823312aS;
import X.InterfaceC19821612aB;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.ies.ugc.aweme.learning.model.InterestLabelModel;
import com.bytedance.ies.ugc.aweme.learning.page.InterestSelectionRegistry;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.xtab.guidemanager.EnterLearnPageTrigger;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

@PopViewBusiness(business = "知识")
@PopViewOwner(owner = "yuzhaoxin.fisher")
@PopViewDescription(description = "学习页兴趣选择弹窗")
/* loaded from: classes44.dex */
public final class InterestSelectionRegistry implements InterfaceC19821612aB {
    public static final InterestSelectionRegistry LIZ = new InterestSelectionRegistry();
    public static WeakReference<List<C0X6E>> LIZIZ;

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "InterestSelectionRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 50;
    }

    @Override // X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return EnterLearnPageTrigger.LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new LearnPageInterestSelectionTask();
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        if (C1360010lO0.LIZ() != 0) {
            return C11ED.LIZJ;
        }
        return C19823312aS.LIZ;
    }

    static {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.1Cxe
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "InterestSelectionRegistry";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                InterestSelectionRegistry interestSelectionRegistry = InterestSelectionRegistry.LIZ;
                InterestSelectionRegistry.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                InterestSelectionRegistry interestSelectionRegistry = InterestSelectionRegistry.LIZ;
                InterestSelectionRegistry.LIZ();
            }
        });
    }

    public static void LIZ() {
        List<C0X6E> list;
        WeakReference<List<C0X6E>> weakReference = LIZIZ;
        if (weakReference != null) {
            list = weakReference.get();
        } else {
            list = null;
        }
        if (C1364190lUk.LIZ(list)) {
            InterestLabelModel interestLabelModel = new InterestLabelModel();
            interestLabelModel.LIZ(new ALambdaS879S0100000_48(interestLabelModel, 14));
        }
    }
}
