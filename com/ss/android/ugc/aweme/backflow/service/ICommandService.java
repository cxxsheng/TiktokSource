package com.ss.android.ugc.aweme.backflow.service;

import X.C20681715pc;
import X.InterfaceC1350750l94;
import X.InterfaceC562640LvH;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.backflow.ShoppingLiteShareShoppingDialog;
import com.ss.android.ugc.aweme.backflow.ShowCommandDialogParams;
import com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.CommandSendItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface ICommandService {
    void LIZ(int i, String str, Function1 function1);

    int LIZIZ(Aweme aweme);

    String LJ(Schema schema, String str);

    String LJFF(String str);

    void LJI();

    void LJII(Context context, C20681715pc c20681715pc);

    String LJIIIIZZ();

    boolean LJIIIZ(Uri uri);

    boolean LJIIJ();

    void LJIIJJI();

    void LJIIL(Context context, String str, String str2, String str3, InterfaceC562640LvH interfaceC562640LvH);

    void LJIILIIL(String str);

    boolean LJIILJJIL();

    void LJIILL(String str);

    ShoppingLiteShareShoppingDialog LJIILLIIL(Context context, Schema schema, String str, String str2, String str3, String str4);

    void LJIIZILJ();

    void LJIJ(Aweme aweme);

    boolean LJIJI(String str);

    void LJIJJ();

    void LJIJJLI(Activity activity);

    void LJIL(String str);

    boolean LJJ(Bundle bundle, InterfaceC1350750l94 interfaceC1350750l94);

    void LJJI(Context context, String str);

    void LJJIFFI(Activity activity, TokenShareDialogParams tokenShareDialogParams, Function1<? super Boolean, Unit> function1);

    void LJJII(Map<String, ? extends Object> map);

    CommandSendItem LJJIII(String str, int i, Context context, int i2);

    boolean LJJIIJ();

    boolean checkValidSMSInviteCode(String str);

    void clearClip(Context context);

    String getLongUrl(String str);

    Object getLongUrlSync(String str, Continuation<? super String> continuation);

    String getMicroActualCode(String str);

    void handleSmsInviteCode(String str, String str2);

    void inviteFriends(Activity activity, TokenShareDialogParams tokenShareDialogParams);

    void inviteFriendsByChannel(Activity activity, TokenShareDialogParams tokenShareDialogParams);

    boolean isCanShow();

    boolean isShareCommandActivity(Activity activity);

    boolean isShowingShareCommandDialog();

    void removeBackFlowCallBack(String str);

    void saveImgFileName(Context context, String str);

    void setIsCanShow(boolean z);

    void setIsDeepLink(boolean z);

    void tryToShowCommandDialog(ShowCommandDialogParams showCommandDialogParams);
}
