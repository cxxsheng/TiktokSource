package com.ss.android.ugc.aweme.services.external;

import X.C0JXD;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.social.closefriends.CloseFriendsMobParams;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* loaded from: classes5.dex */
public interface ISocialExpressService {

    public static final class DefaultImpls {
    }

    Observable<Intent> buildEnterEditPageIntent(FragmentActivity fragmentActivity, C0JXD c0jxd);

    String generatePhotoPath(String str);

    String generateRandomUploadFramePhotoPath(String str);

    Pair<Integer, Integer> getScreenSize();

    String getShootDir();

    Pair<String, String> getWenYueXinFontType(Context context);

    void jumpToImageEditingPage(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, User user, List<? extends AVChallenge> list, boolean z, boolean z2, String str7, int i, String str8, boolean z3, String str9, String str10);

    void mobOnCloseFriendsEntryClicked(CloseFriendsMobParams closeFriendsMobParams);

    String saveToSystemAlbumFile(String str, String str2, boolean z);

    Object serviceGenerateVideoCover(String str, Bitmap.Config config, Continuation<? super Bitmap> continuation);
}
