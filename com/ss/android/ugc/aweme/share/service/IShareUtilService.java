package com.ss.android.ugc.aweme.share.service;

import X.C1069070dok;
import X.C1086920eHX;
import X.C1090390eN8;
import X.C1094630eTy;
import X.C1094720eU7;
import X.C112J;
import X.C16EX;
import X.InterfaceC1089280eLL;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.UserSharePackage;
import com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils$getSaveListener$1;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import io.reactivex.Maybe;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes18.dex */
public interface IShareUtilService {
    ViewGroup LIZ(ShareQrcodeConfig shareQrcodeConfig);

    int LIZIZ(Aweme aweme);

    void LIZJ(boolean z, ShareQrcodeConfig shareQrcodeConfig);

    ViewGroup LIZLLL(ShareQrcodeConfig shareQrcodeConfig);

    String LJ(Schema schema, String str);

    Aweme LJFF(C16EX c16ex);

    boolean LJI();

    LinearLayout LJII(Context context, ShareQrcodeConfig shareQrcodeConfig, C1090390eN8 c1090390eN8);

    SharePanelModel LJIIIIZZ(C1086920eHX c1086920eHX);

    C16EX LJIIIZ();

    boolean LJIIJ();

    Maybe LJIIJJI(Context context, int i, String str, String str2);

    void LJIIL(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, Bitmap.CompressFormat compressFormat, Function3 function3);

    ShareQrCodeUtils$getSaveListener$1 LJIILIIL(Context context, DecorateQrChannel decorateQrChannel, ShareQrcodeConfig shareQrcodeConfig);

    boolean LJIILJJIL(SheetAction sheetAction);

    void LJIILL(FragmentActivity fragmentActivity, User user, List list, Bundle bundle);

    UserSharePackage LJIILLIIL(Context context, User user, List list, String str);

    void LJIIZILJ(int i);

    String LJIJ(String str, String str2, boolean z);

    void LJIJI();

    SharePanelModel LJIJJ(C1086920eHX c1086920eHX, boolean z);

    void LJIJJLI(int i, String str, String str2, Function1<? super String, Unit> function1);

    void LJIL(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC1089280eLL interfaceC1089280eLL);

    void LJJ(String str, TokenCert tokenCert);

    String LJJI();

    void LJJIFFI(int i, String str, Function1<? super String, Unit> function1);

    void LJJII();

    void LJJIII(Activity activity, User user, List<? extends Aweme> list);

    void LJJIIJ(ShareLinkConfig shareLinkConfig, Context context, Function1<? super String, Unit> function1);

    void LJJIIJZLJL();

    boolean LJJIIZ();

    String LJJIIZI(String str, String str2);

    String LJJIJ(Bitmap bitmap, String str, TokenCert tokenCert);

    void LJJIJIIJI(Context context, String str, String str2, String str3, int i, int i2, Function0<Unit> function0, Function0<Unit> function02);

    void LJJIJIIJIL();

    void LJJIJIL(C1094720eU7 c1094720eU7, Context context, C1094630eTy c1094630eTy);

    CommonShareDialogPanel LJJIJL(Context context, C1069070dok c1069070dok);

    boolean LJJIJLIJ(int i);

    boolean LJJIL();

    void LJJIZ();

    Dialog LJJJ(Activity activity, int i, SharePanelModel sharePanelModel);

    boolean LJJJI();

    String LJJJIL();

    void LJJJJ(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, boolean z, Function3 function3);

    void LJJJJI(Activity activity, User user, List list, HashMap map);

    void LJJJJIZL();

    void LJJJJJ(Context context, Bitmap bitmap, String str, boolean z, Function3<? super Boolean, ? super String, ? super String, Unit> function3);

    boolean LJJJJJL();

    boolean LJJJJL(RemoteImageView remoteImageView, SharePackage sharePackage);

    void LJJJJLI(InterfaceC1094210eTI interfaceC1094210eTI);

    void LJJJJLL(ShareQrcodeConfig shareQrcodeConfig);

    List<DecorateQrChannel> LJJJJZ(List<DecorateQrChannel> list);

    AbsActivity LJJJJZI(C112J c112j);

    Aweme extractAwemeFromSharePackage(SharePackage sharePackage);

    ShareParams extractLiveFromSharePackage(SharePackage sharePackage);

    String getShortUrl(String str);

    void jumpToApp(Context context, String str, TokenCert tokenCert);

    void jumpToAppStore(Context context, String str, TokenCert tokenCert);

    LiveSharePackage parseLive(ShareParams shareParams, Context context);

    void recordLastShareType(String str);

    void saveImgFileName(Context context, String str);

    MultiImageSelectionDialog showMultiImageSelectionDialog(Activity activity, CharSequence charSequence, CharSequence charSequence2, String str, Aweme aweme, List list, Function1 function1);
}
