package com.ss.android.ugc.aweme.share;

import X.AbstractC1082920eB5;
import X.C1080930e7s;
import X.C1080960e7v;
import X.C1081000e7z;
import X.C1085030eEU;
import X.C1085050eEW;
import X.C1085120eEd;
import X.C1085140eEf;
import X.C1085510eFG;
import X.C1085570eFM;
import X.C1085750eFe;
import X.C1085800eFj;
import X.C1085910eFu;
import X.C1085970eG0;
import X.C1085980eG1;
import X.C1085990eG2;
import X.C1086170eGK;
import X.C1086700eHB;
import X.C1087780eIv;
import X.C1087880eJ5;
import X.C1088560eKB;
import X.C1088740eKT;
import X.C1090350eN4;
import X.C1091570eP2;
import X.C1091610eP6;
import X.C1091940ePd;
import X.C1094140eTB;
import X.C1094640eTz;
import X.C1122470fCs;
import X.C19UG;
import X.C1AZ4;
import X.C20841116aE;
import X.InterfaceC1082590eAY;
import X.InterfaceC2238708j8;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.ReuseMusicAction;
import com.ss.android.ugc.aweme.refactor.main.share.improve.action.ReuseMvThemeAction;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.improve.action.IDeleteAction;
import com.ss.android.ugc.aweme.share.improve.action.IDouShareAction;
import com.ss.android.ugc.aweme.share.improve.action.LocalPromotionAction;
import com.ss.android.ugc.aweme.share.improve.action.ShareToThirdAppAction;
import com.ss.android.ugc.aweme.share.improve.action.VideoFeedbackAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;

/* loaded from: classes18.dex */
public interface ShareActionService {
    C1122470fCs LIZ(Aweme aweme);

    C1094640eTz LIZIZ(Aweme aweme);

    IDeleteAction LIZJ(Aweme aweme, InterfaceC2238708j8 interfaceC2238708j8, String str, int i, String str2, Bundle bundle, boolean z);

    boolean LIZLLL(int i, Aweme aweme, boolean z);

    C1091940ePd LJ(Aweme aweme, Activity activity, boolean z, String str);

    IDouShareAction LJFF(Activity activity, Aweme aweme, SharePackage sharePackage, String str);

    BaseCopyAction LJI(int i, SharePackage sharePackage);

    C1085800eFj LJII(FragmentActivity fragmentActivity, Aweme aweme);

    C1085910eFu LJIIIIZZ(Aweme aweme, String str);

    boolean LJIIIZ(int i, Aweme aweme);

    C1088740eKT LJIIJ(Aweme aweme, String str);

    SheetAction LJIIJJI(Aweme aweme, String str);

    C1085980eG1 LJIIL(Aweme aweme, String str);

    DislikeAction LJIILIIL(int i, int i2, Aweme aweme, SharePackage sharePackage, String str, String str2, String str3);

    SheetAction LJIILJJIL(Aweme aweme);

    C1087880eJ5 LJIILL(Aweme aweme, String str);

    LocalPromotionAction LJIILLIIL(Activity activity, Aweme aweme, String str, int i, int i2, boolean z);

    C1085510eFG LJIIZILJ(InterfaceC2238708j8 interfaceC2238708j8, Aweme aweme, SharePackage sharePackage, boolean z);

    C1086170eGK LJIJ(Music music);

    C1085570eFM LJIJI(int i, Aweme aweme, SharePackage sharePackage, String str);

    C1085990eG2 LJIJJ(Aweme aweme);

    C1085120eEd LJIJJLI(Aweme aweme, String str);

    C1094140eTB LJIL(int i, Aweme aweme, SharePackage sharePackage, String str);

    C1080960e7v LJJ(FragmentActivity fragmentActivity, Aweme aweme, String str);

    C1090350eN4 LJJI(Aweme aweme);

    SheetAction LJJIFFI(Aweme aweme);

    C1087780eIv LJJII(Aweme aweme);

    C1085140eEf LJJIII(Aweme aweme, String str);

    SheetAction LJJIIJ(Aweme aweme);

    C1AZ4 LJJIIJZLJL(FragmentActivity fragmentActivity, Aweme aweme, String str);

    C1080930e7s LJJIIZ(Activity activity, Aweme aweme, String str);

    C1085050eEW LJJIIZI(Aweme aweme);

    C1086700eHB LJJIJ(NewFaceStickerBean newFaceStickerBean);

    C19UG LJJIJIIJI(Aweme aweme);

    boolean LJJIJIIJIL(int i, InterfaceC1082590eAY interfaceC1082590eAY, Aweme aweme);

    C1081000e7z LJJIJIL(Aweme aweme, String str, String str2);

    C1085750eFe LJJIJL();

    SheetAction LJJIJLIJ(Aweme aweme);

    C1091570eP2 LJJIL(Aweme aweme, String str);

    C1094140eTB LJJIZ(AbstractC1082920eB5 abstractC1082920eB5, String str);

    DownloadAction LJJJ(Activity activity, Aweme aweme, String str, boolean z, boolean z2, String str2, int i, InterfaceC1082590eAY interfaceC1082590eAY, boolean z3);

    C1091610eP6 LJJJI(Aweme aweme, FragmentActivity fragmentActivity, SharePackage sharePackage);

    ReuseMvThemeAction LJJJIL(Aweme aweme, String str);

    VideoFeedbackAction LJJJJ(Aweme aweme);

    SheetAction LJJJJI(Aweme aweme, String str);

    C1085030eEU LJJJJIZL(Aweme aweme);

    ReuseMusicAction LJJJJJ(Aweme aweme, String str);

    ShareToThirdAppAction LJJJJJL(int i, SharePackage sharePackage);

    C1088560eKB LJJJJL(Aweme aweme, String str);

    C1085970eG0 LJJJJLI(Aweme aweme, String str);

    C20841116aE LJJJJLL(Aweme aweme);

    boolean LJJJJZ(int i, InterfaceC1082590eAY interfaceC1082590eAY, Aweme aweme);
}
