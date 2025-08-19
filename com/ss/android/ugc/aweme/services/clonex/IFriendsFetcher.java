package com.ss.android.ugc.aweme.services.clonex;

import android.content.Context;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes5.dex */
public interface IFriendsFetcher {
    User fetchUserInfo(String str, String str2);

    Observable<List<User>> friendsFetch(Context context);
}
