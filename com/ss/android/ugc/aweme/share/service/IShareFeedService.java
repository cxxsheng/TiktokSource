package com.ss.android.ugc.aweme.share.service;

import X.AbstractC1082920eB5;
import X.C0CZB;
import X.C1069070dok;
import X.C1069100don;
import X.C1069120dop;
import X.C1069150dos;
import X.C1081220e8L;
import X.C1081290e8S;
import X.C1082940eB7;
import X.C1084960eEN;
import X.C1084990eEQ;
import X.C1085290eEu;
import X.C1086920eHX;
import X.C1086990eHe;
import X.C1087590eIc;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharefeed.dialog.landscape.LandscapeShareDialogPanel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;

/* loaded from: classes18.dex */
public interface IShareFeedService {
    ShareChannelModel LIZ(AwemeSharePackage awemeSharePackage, C1085290eEu c1085290eEu, C1082940eB7 c1082940eB7, String str, C0CZB c0czb);

    C1081290e8S LIZIZ(C1086920eHX c1086920eHX);

    ShareChannelModel LIZJ(String str);

    C1069150dos LIZLLL(C1086920eHX c1086920eHX);

    void LJ(int i, String str, List list, List list2);

    C1069120dop LJFF(C1086920eHX c1086920eHX);

    C1069150dos LJI(C1086920eHX c1086920eHX);

    C1087590eIc LJII();

    C1081220e8L LJIIIIZZ();

    void LJIIIZ(C1084990eEQ c1084990eEQ, Context context);

    void LJIIJ(String str, String str2, SharePackage sharePackage, boolean z);

    int LJIIJJI(String str);

    boolean LJIIL(Aweme aweme, C1084960eEN c1084960eEN);

    void LJIILIIL(Context context, Aweme aweme, String str, List<? extends IMContact> list, String str2);

    PanelBuilder$buildPanel$1 LJIILJJIL(C1069070dok c1069070dok);

    LandscapeShareDialogPanel LJIILL(Activity activity, int i, SharePanelModel sharePanelModel);

    boolean LJIILLIIL(ShareChannelModel shareChannelModel);

    C1069100don LJIIZILJ(C1086920eHX c1086920eHX);

    boolean LJIJ(String str);

    Dialog LJIJI(Activity activity, Fragment fragment, Aweme aweme, C1086990eHe c1086990eHe, AwemeSharePackage awemeSharePackage, Bundle bundle);

    boolean LJIJJ(SharePackage sharePackage);

    void LJIJJLI();

    C1086920eHX LJIL(Activity activity, Fragment fragment, Aweme aweme, C1086990eHe c1086990eHe, AwemeSharePackage awemeSharePackage, Bundle bundle, AbstractC1082920eB5 abstractC1082920eB5);

    SharePanelModel LJJ(C1086920eHX c1086920eHX);
}
