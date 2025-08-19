package com.ss.android.ugc.aweme.service.flavor;

import X.C192374107t;
import X.C19348710g6;
import X.C19358210hd;
import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LegouProfileFlavorService implements IProfileFlavorService {
    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public void adaptProfileActionBtnStyle(Context context, TextView textView) {
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public int getAvatarPermissionDialogDescResId() {
        return R.string.__res_0x7f116d25;
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public String getEnterAwemeText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public int getFollowFrom() {
        return 19;
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public boolean isCurrentAppCallOnAdapted() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public boolean isEditPageOfficialCertificationEnable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public void setBirthdayPageTitle(TextView textView) {
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public void setConfirmTextColor(Context context, TextView textView) {
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public void setNewUserEditPageTitle(TextView textView) {
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public void updateProfileActionBtnStyle(TextView textView, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public boolean isEnterpriseVerified(User user) {
        return C192374107t.LIZJ(user);
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public int getFollowPreFrom(C19348710g6 userProfileData) {
        Intrinsics.checkNotNullParameter(userProfileData, "userProfileData");
        return C19358210hd.LIZ(userProfileData);
    }
}
