package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.AbstractC19824012aZ;
import X.C10WB;
import X.C1115700f1x;
import X.C112J;
import X.C549160LYx;
import android.view.View;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class ContactAndLocationAuthTask extends AbstractC19824012aZ<View> {
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null && myProfileGuideWidgetLIZJ.LIZIZ() != null) {
            ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LJI();
        }
        ALog.i("ContactAndLocationAuthTask", "showPopView");
        if (myProfileGuideWidgetLIZJ != null) {
            return myProfileGuideWidgetLIZJ.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        ProfileState profileStateLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(650)) {
            return true;
        }
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null && (profileStateLJFF = myProfileGuideWidgetLIZJ.LJFF()) != null) {
            return Intrinsics.areEqual(profileStateLJFF.isPostGuideShow(), Boolean.FALSE);
        }
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        IAwemeHotsoonService iAwemeHotsoonService;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(650)) {
            return true;
        }
        if (C10WB.LIZ() && (iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)) != null) {
            iAwemeHotsoonService.LJI();
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        ProfileViewModel profileViewModelLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(650)) {
            C549160LYx.LIZ(this, true);
            return;
        }
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null && (profileViewModelLIZ = myProfileGuideWidgetLIZJ.LIZ()) != null) {
            profileViewModelLIZ.Yk1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.popview.ContactAndLocationAuthTask.runAsyncTask.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ProfileState) obj).isPostGuideShow();
                }
            }, new ALambdaS922S0100000_38(this, 793));
        }
    }
}
