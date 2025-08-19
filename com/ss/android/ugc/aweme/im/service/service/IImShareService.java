package com.ss.android.ugc.aweme.im.service.service;

import X.C1364250lUq;
import X.C1401530mSy;
import X.C1837620xoL;
import X.C1844200xyx;
import X.C1848030y58;
import X.InterfaceC1733310v66;
import X.InterfaceC1736890vBs;
import X.InterfaceC967530bAy;
import X.ViewTreeObserverOnGlobalLayoutListenerC1216860hf7;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.im.SharePanelToShareImageService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ShareAwemeRiskWarnClickListener;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter$showImAwemeReplyPanel$1$1$2;
import com.ss.android.ugc.aweme.im.sdk.service.PublishImShare;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.share.IBottomToast;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public interface IImShareService {
    boolean LIZJ();

    boolean LJ();

    void LJI(String str);

    void LJIIIZ(ImEditOutData imEditOutData);

    void LJIIJ();

    void LJIIJJI();

    ImSharePanelPopoverHelper LJIIL();

    void LJIILIIL(int i, Function1 function1);

    List<String> LJIILL(IMContact[] iMContactArr);

    void LJIIZILJ(String str);

    void LJIJI(Intent intent, PublishImShare.AnonymousClass1 anonymousClass1);

    int LJIJJ();

    void LJJ(EditText editText, Function0<Unit> function0);

    Fragment LJJIII(C1837620xoL c1837620xoL);

    void LJJIIZ(Context context, C1401530mSy c1401530mSy, SharePanelToShareImageService.AnonymousClass2 anonymousClass2);

    Bundle LJJIIZI(Aweme aweme);

    void LJJIJ(Context context, IMContact iMContact, SharePackage sharePackage, Callback<Boolean> callback);

    boolean LJJIJIIJIL(Context context, String str, C1848030y58 c1848030y58);

    IMConversation LJJIZ(String str);

    void LJJJ(Context context, User user, String str);

    void LJJJJ(int i, int i2, Map<String, ? extends Object> map, InterfaceC967530bAy interfaceC967530bAy);

    void LJJJJIZL(Activity activity, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, Function1 function1, Bundle bundle);

    void LJJJJLI(List<String> list, List<String> list2, Function1<? super String, Unit> function1);

    void LJJJJLL(IMContact iMContact, String str, String str2, String str3);

    void LJJJJZ();

    void LJJJJZI(IMConversation iMConversation, TextView textView, boolean z, Boolean bool);

    void LJJJLL(SimpleDraweeView simpleDraweeView, Boolean bool, Boolean bool2);

    void LJJJLZIJ(IMContact iMContact);

    void LJJJZ(String str, boolean z);

    int LJJL(IMContact iMContact);

    void LJJLIIIIJ(Context context, String str, List list);

    void LJJLIIIJ(List<IMContact> list, Function1<? super Long, Unit> function1);

    void LJJLIIIJILLIZJL(FragmentActivity fragmentActivity, C1848030y58 c1848030y58, IMContact iMContact, IImShareCallback iImShareCallback);

    void LJJLIIIJJIZ();

    void LJJLIIIJL();

    int LJJLIIIJLJLI(String str);

    boolean LJJLIL(String str, boolean z);

    void LJJLJ(Context context, List<? extends IMContact> list, ITipParams iTipParams, Bundle bundle, SharePackage sharePackage);

    void LJJZ(String str);

    boolean LJJZZI(C1848030y58 c1848030y58, IMContact iMContact, MentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1 mentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1);

    void LJJZZIII(int i, Function1 function1);

    void LJL(Aweme aweme, String str);

    void LJLIIIL();

    Fragment LJLJI(C1837620xoL c1837620xoL);

    ShareVideoTaskManager LJLJJI();

    void LJLJJL(FragmentActivity fragmentActivity, C1848030y58 c1848030y58, UnreadShareIMReplyPresenter$showImAwemeReplyPanel$1$1$2 unreadShareIMReplyPresenter$showImAwemeReplyPanel$1$1$2, String str, String str2);

    void LJLJJLL(FragmentActivity fragmentActivity, C1848030y58 c1848030y58, String str, IImShareCallback iImShareCallback);

    void LJLJLJ(C1844200xyx c1844200xyx);

    void LJLLI(View view, boolean z, Boolean bool, Integer num);

    void LJLLILLLL(String str);

    void LJLLL(Context context, Uri uri);

    SpannableString LJLLLL(Aweme aweme, ShareAwemeRiskWarnClickListener shareAwemeRiskWarnClickListener);

    void LJLZ();

    C1364250lUq LJZ(boolean z);

    InterfaceC1733310v66 LJZL(int i);

    void LLD(SharePackage sharePackage);

    void LLF(int i);

    ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 LLFII(FragmentActivity fragmentActivity, View view, Window window, Function1 function1, Function0 function0);

    void LLFZ(ImageView imageView, int i, int i2, int i3, int i4, int i5, Integer num);

    boolean LLIFFJFJJ();

    boolean LLII(Aweme aweme, String str, Map map);

    IBottomToast.IBottomToastBuilder LLIIII(Context context);

    boolean LLIIIZ(String str);

    IBottomToast.IBottomToastBuilder getBottomToastBuilder(Context context, View view);

    void requestImageAiText(String str, InterfaceC1736890vBs interfaceC1736890vBs);

    void sendMediaMsg(Intent intent);

    void shareMediaCallBack(String str, int i, List<IMContact> list, IImShareCallback iImShareCallback, ITipParams iTipParams, Map<String, String> map);

    void shareWithCallBack(SharePackage sharePackage, List<IMContact> list, IImShareCallback iImShareCallback, ITipParams iTipParams);

    void showMultiChoosePanel(FragmentActivity fragmentActivity, Function1<? super List<String>, Unit> function1);
}
