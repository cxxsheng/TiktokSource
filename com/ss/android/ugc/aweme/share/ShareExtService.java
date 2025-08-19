package com.ss.android.ugc.aweme.share;

import X.C1085510eFG;
import X.C1085570eFM;
import X.C1091580eP3;
import X.C1295100jhJ;
import X.InterfaceC1094210eTI;
import X.InterfaceC1339520kqx;
import X.InterfaceC1340650ksm;
import X.InterfaceC1342010kuy;
import X.InterfaceC20710615uH;
import android.app.Activity;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.share.component.MAShareComponent;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction4Friend;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface ShareExtService {
    void LIZ(int i, String str, Function1 function1);

    InterfaceC1342010kuy LIZIZ(Context context, String str, String str2);

    InterfaceC1339520kqx LIZJ(Activity activity, Bundle bundle);

    MAShareComponent LIZLLL();

    String LJ(Context context);

    boolean LJFF(Aweme aweme, String str, String str2);

    void LJI(String str);

    InterfaceC1340650ksm LJII(Context context, int i, RecordConfig recordConfig);

    SQLiteDatabase LJIIIIZZ();

    void LJIIIZ(Context context, C1091580eP3 c1091580eP3);

    DislikeAction LJIIJ(Aweme aweme, String str, String str2);

    boolean LJIIJJI();

    C1295100jhJ LJIIL();

    void LJIILIIL(int i, String str, String str2, String str3);

    boolean LJIILJJIL(Aweme aweme);

    boolean LJIILL(Uri uri);

    void LJIILLIIL(DecorateQrChannel decorateQrChannel);

    DislikeAction LJIIZILJ(String str, int i, Aweme aweme, String str2);

    boolean LJIJ();

    C1085510eFG LJIJI(Aweme aweme);

    DownloadAction LJIJJ(Activity activity, Aweme aweme, String str, String str2, InterfaceC20710615uH interfaceC20710615uH);

    boolean LJIJJLI(Context context, String str);

    C1085570eFM LJIL(Aweme aweme, String str);

    DislikeAction4Friend LJJ(Aweme aweme, String str, String str2);

    void LJJI(String str);

    void LJJIFFI();

    boolean LJJII(Aweme aweme);

    void LJJIII(Context context, String str, String str2);

    boolean LJJIIJ(Aweme aweme);

    boolean LJJIIJZLJL(Aweme aweme);

    String LJJIIZ();

    void LJJIIZI(Context context, String str, boolean z);

    void LJJIJ(FragmentActivity fragmentActivity, TokenShareDialogParams tokenShareDialogParams);

    String LJJIJIIJI(String str, String str2);

    String LJJIJIIJIL(ShareInfo shareInfo, String str);

    InterfaceC1340650ksm getReuseMvThemeHelper(Context context, int i);

    InterfaceC1094210eTI keyToChannel(String str, Activity activity);

    void markLocalCommand(Context context, String str);

    boolean needDownloadAction(Aweme aweme, String str);
}
