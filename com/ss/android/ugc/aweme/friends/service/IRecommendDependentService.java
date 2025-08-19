package com.ss.android.ugc.aweme.friends.service;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public interface IRecommendDependentService {
    IMUser convert(User user);

    List<IMUser> getAllFollowIMUsers();

    List<IMUser> getRecentIMUsers();

    IImContactService getRelationService();

    void inviteFriends(Activity activity, TokenShareDialogParams tokenShareDialogParams);

    void inviteFriendsByChannel(Activity activity, TokenShareDialogParams tokenShareDialogParams);

    void inviteFriendsWithoutPanel(Activity activity, TokenShareDialogParams tokenShareDialogParams, Function1<? super Boolean, Unit> function1);

    void launchProfileActivity(Context context, User user, String str, String str2, int i);

    void launchProfileActivity(Context context, User user, String str, String str2, String str3, int i, Boolean bool, String str4);

    void launchQRCodePermissionActivity(Context context, boolean z, String str);

    void openPrivacyReminder(Context context, String str);

    List<IMUser> searchFollowIMUser(List<? extends IMUser> list, String str, boolean z);

    void sendEnterPersonalDetailForAddFriend(int i, String str, int i2, String str2, String str3, String str4, String str5, Boolean bool);

    String toPinyin(char c);

    void watchFromSearch(Context context, User user, String str, Bundle bundle);
}
