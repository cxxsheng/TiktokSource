package com.ss.android.ugc.aweme.im.external;

import X.C038P;
import X.C13332053n;
import X.C1731730v3Y;
import X.C1737150vCI;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.sub.xrtc.XrInteractiveProviderImpl;
import java.io.File;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes29.dex */
public interface IChatRoomExternalService {
    String LIZ();

    void LIZJ(Context context, EnterChatParamsV2 enterChatParamsV2, String str, String str2, String str3, C038P c038p);

    void LIZLLL(Activity activity, Map map);

    boolean LJFF(Activity activity);

    void LJI();

    boolean LJII(FragmentActivity fragmentActivity);

    void LJIIIIZZ(Context context, Aweme aweme, String str, String str2);

    EnterChatParamsV2 LJIIIZ(Uri uri);

    boolean LJIIJ(Aweme aweme);

    C13332053n LJIIJJI();

    void LJIIL(AppCompatActivity appCompatActivity);

    XrInteractiveProviderImpl LJIILIIL();

    boolean LJIILJJIL();

    Pair<Integer, Integer> LJIILL(int i, int i2, int i3);

    boolean LJIILLIIL();

    Intent LJIIZILJ(Context context, String str, long j, String str2, String str3, boolean z, C1737150vCI c1737150vCI);

    File LJIJ();

    SessionInfo LJIJI(Activity activity);

    int LJIJJ();

    boolean LJIJJLI(Context context, String str, long j, String str2, String str3, boolean z, C1737150vCI c1737150vCI);

    boolean LJIL(Activity activity, int i, Intent intent);

    boolean LJJ();

    void LJJI(long j, Activity activity, IMAdLog iMAdLog, String str, String str2, String str3, String str4);

    void appendDiggInfo(Aweme aweme, C1731730v3Y c1731730v3Y);

    void appendDiggInfo(Aweme aweme, String str);

    IIMAwemeIdProvider.ImDiggInfo getImDiggInfoFromAweme(Aweme aweme, String str);

    boolean isAwemeValidInIM(Aweme aweme);

    void openAlbum(Activity activity, String str);

    IIMAwemeIdProvider.ImDiggInfo unwrapAidIfNecessary(String str);

    String wrapAidIfNecessary(Aweme aweme, String str);
}
