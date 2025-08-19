package com.ss.android.ugc.aweme.privacy.model;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes44.dex */
public interface UserSelectCallBack {

    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static void onDismiss(UserSelectCallBack userSelectCallBack) {
        }
    }

    void onDismiss();

    void onUserSelect(List<User> list);
}
