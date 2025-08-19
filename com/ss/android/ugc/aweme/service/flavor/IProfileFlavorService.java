package com.ss.android.ugc.aweme.service.flavor;

import X.C19348710g6;
import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes33.dex */
public interface IProfileFlavorService {
    void adaptProfileActionBtnStyle(Context context, TextView textView);

    int getAvatarPermissionDialogDescResId();

    String getEnterAwemeText();

    int getFollowFrom();

    int getFollowPreFrom(C19348710g6 c19348710g6);

    boolean isCurrentAppCallOnAdapted();

    boolean isEditPageOfficialCertificationEnable();

    boolean isEnterpriseVerified(User user);

    void setBirthdayPageTitle(TextView textView);

    void setConfirmTextColor(Context context, TextView textView);

    void setNewUserEditPageTitle(TextView textView);

    void updateProfileActionBtnStyle(TextView textView, boolean z);
}
