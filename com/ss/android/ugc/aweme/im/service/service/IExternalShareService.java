package com.ss.android.ugc.aweme.im.service.service;

import X.AbstractC391050FEu;
import X.C1069070dok;
import X.C1082370eAC;
import X.C1087610eIe;
import X.C1087620eIf;
import X.C1089860eMH;
import X.C1401530mSy;
import X.C1844060xyj;
import X.C1844300xz7;
import X.C1844530xzU;
import X.C1846430y2Y;
import X.C1846510y2g;
import X.C1846530y2i;
import X.C1846860y3F;
import X.C1849180y6z;
import X.C20716315vC;
import X.InterfaceC1066480dkZ;
import X.InterfaceC1082490eAO;
import X.InterfaceC1090110eMg;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.ui.ScreenshotShareInsideItemAdapter$doClick$shareCallBack$1;
import com.ss.android.ugc.aweme.im.feedguide.BeSharedPromoteFeedImShareGuideModule;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideModuleV2;
import com.ss.android.ugc.aweme.im.sdk.share.model.XPlanChannel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ImShareLandscapePanelController;
import com.ss.android.ugc.aweme.im.sdk.share.publish.IMPublishTopAvatarShareDialog;
import com.ss.android.ugc.aweme.im.sdk.share.videopublish.ImVideoPublishShareDialog;
import com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareFragment;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.ImSharePanelController;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public interface IExternalShareService extends IImShareService {
    String LIZ(DmtTextView dmtTextView, String str, String str2, Context context);

    String LIZIZ(SharePackage sharePackage);

    InterfaceC1066480dkZ LIZLLL(C1849180y6z c1849180y6z);

    InterfaceC1082490eAO LJFF(C1082370eAC c1082370eAC);

    InterfaceC1090110eMg LJII(C1846430y2Y c1846430y2Y);

    void LJIIIIZZ(Activity activity, LongPressDialogConfig longPressDialogConfig);

    boolean LJIILJJIL(String str);

    C1844060xyj LJIILLIIL(C1087610eIe c1087610eIe, IImShareLandscapePanelCallback iImShareLandscapePanelCallback);

    void LJIJ(IMContact iMContact, SharePackage sharePackage, FragmentActivity fragmentActivity, ITipParams iTipParams);

    BeSharedPromoteFeedImShareGuideModule LJIJJLI(String str);

    void LJIL(Dialog dialog, String str, int i, SharePackage sharePackage, String str2);

    void LJJI(SharePackage sharePackage, List<IMContact> list);

    void LJJIFFI(Aweme aweme, QContext qContext);

    C1844530xzU LJJII(C1844300xz7 c1844300xz7);

    void LJJIIJ(Context context, List<? extends IMContact> list, SharePackage sharePackage, Callback<Boolean> callback);

    void LJJIIJZLJL(SharePackage sharePackage, IMContact iMContact, String str);

    boolean LJJIJIIJI(Aweme aweme, String str);

    Float LJJIJIL(IMContact iMContact);

    SharePackage LJJIJL(C1401530mSy c1401530mSy);

    boolean LJJIJLIJ(Aweme aweme, String str);

    XPlanChannel LJJIL(SharePackage sharePackage);

    void LJJJI();

    FeedImShareGuideModuleV2 LJJJIL(String str);

    IMPublishTopAvatarShareDialog LJJJJI(Activity activity, SharePackage sharePackage, List list, List list2);

    int LJJJJJ();

    QUIModule LJJJJJL();

    void LJJJJL(C1846860y3F c1846860y3F);

    void LJJJLIIL(Context context, IMContact iMContact, SharePackage sharePackage, Callback<Boolean> callback);

    boolean LJJLI();

    QUIModule LJJLIIIJJI(String str);

    void LJJLIIIJLLLLLLLZ(Activity activity, SharePackage sharePackage, IMUser iMUser, Callback<Boolean> callback);

    QUIModule LJJLIIJ(String str);

    void LJJLJLI(Aweme aweme, String str, String str2, Function1 function1);

    void LJJLL(SharePackage sharePackage, String str, Set set, Set set2, boolean z);

    ImShareLandscapePanelController LJLI(C1087620eIf c1087620eIf, C1069070dok c1069070dok);

    ImVideoPublishShareDialog LJLIIL(FragmentActivity fragmentActivity, String str, Intent intent, Runnable runnable, C20716315vC c20716315vC);

    boolean LJLIL(SharePackage sharePackage, IMContact iMContact);

    String LJLILLLLZI(String str);

    SystemSearchShareFragment LJLJL();

    ITipParams LJLJLLL(Context context);

    void LJLL(String str);

    ViewGroup.LayoutParams LJLLJ(Context context);

    void LJLLLLLL(SharePackage sharePackage, ArrayList<IMContact> arrayList);

    boolean LJZI(Conversation conversation);

    void LL(SimpleDraweeView simpleDraweeView, Callback callback);

    void LLFF(IMContact iMContact, SharePackage sharePackage, ScreenshotShareInsideItemAdapter$doClick$shareCallBack$1 screenshotShareInsideItemAdapter$doClick$shareCallBack$1);

    int LLFFF(String str);

    void LLI(Context context, Callback callback, IImShareCallback iImShareCallback, ITipParams iTipParams, SharePackage sharePackage, String str, List list);

    C1846510y2g LLIIIILZ(C1846530y2i c1846530y2i, ImSharePanelController imSharePanelController, boolean z);

    void LLIIIJ(SharePackage sharePackage, String str);

    String LLIIIL(IMContact iMContact);

    void addExternalDataSource(List<? extends AbstractC391050FEu> list);

    boolean isContactListContainFlow(List<? extends IMContact> list);

    boolean isFlowContact(IMContact iMContact);

    SharePanelDialog openSharePanel(FragmentActivity fragmentActivity, C1089860eMH c1089860eMH);

    void removeExternalDataSource(List<String> list);

    Dialog showPublishShareDialog(Activity activity, SharePackage sharePackage, List<IMContact> list);
}
