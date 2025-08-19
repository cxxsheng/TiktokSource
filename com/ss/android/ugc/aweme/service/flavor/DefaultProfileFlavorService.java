package com.ss.android.ugc.aweme.service.flavor;

import X.C192374107t;
import X.C19348710g6;
import X.C19358210hd;
import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DefaultProfileFlavorService implements IProfileFlavorService {
    public static volatile DefaultProfileFlavorService LIZ;

    public static DefaultProfileFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultProfileFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultProfileFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void adaptProfileActionBtnStyle(Context context, TextView textView) {
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final int getAvatarPermissionDialogDescResId() {
        return R.string.__res_0x7f116d24;
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final String getEnterAwemeText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final int getFollowFrom() {
        return 19;
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final boolean isCurrentAppCallOnAdapted() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final boolean isEditPageOfficialCertificationEnable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void setBirthdayPageTitle(TextView textView) {
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void setConfirmTextColor(Context context, TextView textView) {
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void setNewUserEditPageTitle(TextView textView) {
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void updateProfileActionBtnStyle(TextView textView, boolean z) {
    }

    public static IProfileFlavorService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IProfileFlavorService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final boolean isEnterpriseVerified(User user) {
        return C192374107t.LIZJ(user);
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final int getFollowPreFrom(C19348710g6 userProfileData) {
        Intrinsics.checkNotNullParameter(userProfileData, "userProfileData");
        return C19358210hd.LIZ(userProfileData);
    }
}
