package com.ss.android.ugc.aweme.interaction.api.clonex;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes42.dex */
public interface ICloneXServiceBridge {
    void LIZ(Context context, String str, String str2, String str3, User user, boolean z);

    void LIZIZ(Context context, ArrayList<TopRecommendUserModel> arrayList, TopRecommendUserModel topRecommendUserModel, String str);

    void LIZJ(Context context, User user, String str, String str2, String str3, String str4, String str5, boolean z);

    void LIZLLL(CloneXAvatarComposeActivity cloneXAvatarComposeActivity, User user, User user2, Bundle bundle);

    void LJ(FragmentActivity fragmentActivity, String str, String str2, String str3, User user, User user2, String str4);

    void LJFF(Context context, User user, String str);

    void LJI(Context context, User user, Bundle bundle);

    void LJII(Context context, User user, Bundle bundle);

    void LJIIIIZZ(FragmentActivity fragmentActivity, String str);

    void LJIIIZ(CloneXAvatarComposeActivity cloneXAvatarComposeActivity, User user, String str, Bundle bundle);

    Observable<List<User>> LJIIJ(Context context, Integer num);

    void LJIIJJI(Context context, User user, User user2, String str, String str2, String str3);
}
