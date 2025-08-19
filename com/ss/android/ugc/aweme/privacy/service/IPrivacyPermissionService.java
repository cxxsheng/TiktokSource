package com.ss.android.ugc.aweme.privacy.service;

import X.C0G0Q;
import X.C0TFS;
import X.C2255451D9o;
import X.C2255641DAh;
import X.C747190TCo;
import X.C747690TEm;
import X.C821330W3s;
import X.InterfaceC2255471D9q;
import X.InterfaceC748670TIg;
import X.InterfaceC748680TIh;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.privacy.AdvanceSettingType;
import com.ss.android.ugc.aweme.privacy.DismissAction;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.privacy.model.DataSource;
import com.ss.android.ugc.aweme.privacy.model.DataSourceType;
import com.ss.android.ugc.aweme.privacy.model.PartSeeListBean;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.privacy.model.RecommendMeToFamiliarGuideScene;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PublishPermissionParams;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes44.dex */
public interface IPrivacyPermissionService {
    boolean LIZ(Aweme aweme);

    Drawable LIZIZ(int i, int i2, Context context);

    boolean LIZJ(Aweme aweme);

    String LIZLLL(Aweme aweme);

    boolean LJ(Aweme aweme);

    boolean LJFF(Aweme aweme);

    String LJI(Aweme aweme);

    boolean LJII(Aweme aweme);

    DialogFragment LJIIIIZZ(FragmentActivity fragmentActivity, RecommendMeToFamiliarGuideScene recommendMeToFamiliarGuideScene);

    boolean LJIIIZ(Integer num);

    boolean LJIIJ();

    boolean LJIIJJI(Aweme aweme);

    void LJIIL();

    boolean LJIILIIL(Integer num);

    InterfaceC2255471D9q LJIILJJIL();

    boolean LJIILL(Aweme aweme);

    boolean LJIILLIIL(Integer num);

    boolean LJIIZILJ(Integer num);

    void LJIJ(int i, String str, String str2);

    boolean LJIJI(Aweme aweme);

    boolean LJIJJ(Integer num);

    boolean LJIJJLI(Integer num);

    void LJIL(Aweme aweme, Extra extra);

    boolean LJJ();

    String LJJI(Exception exc);

    void LJJIFFI(C821330W3s c821330W3s);

    boolean LJJII(String str);

    boolean LJJIII(Integer num);

    void LJJIIJ(int i, String str, String str2);

    C0G0Q LJJIIJZLJL();

    InterfaceC748680TIh LJJIIZ(FragmentManager fragmentManager, C2255641DAh c2255641DAh, Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3, Function1<? super C747690TEm, Unit> function1);

    int LJJIIZI(Exception exc);

    String LJJIJ(Exception exc);

    void LJJIJIIJI(int i, String str, String str2, String str3);

    boolean LJJIJIIJIL(Aweme aweme);

    boolean LJJIJIL(Aweme aweme);

    boolean LJJIJL(Aweme aweme);

    InterfaceC748670TIg LJJIJLIJ(C2255451D9o c2255451D9o);

    void LJJIL(FragmentManager fragmentManager, PermissionDialogConfig permissionDialogConfig);

    boolean LJJIZ();

    void LJJJ(FragmentActivity fragmentActivity, C2255641DAh c2255641DAh, Bundle bundle);

    String LJJJI(Aweme aweme);

    boolean LJJJIL(Aweme aweme);

    void LJJJJ(boolean z);

    boolean LJJJJI(Aweme aweme);

    boolean LJJJJIZL(Integer num);

    boolean LJJJJJ(Aweme aweme, RecommendMeToFamiliarGuideScene recommendMeToFamiliarGuideScene);

    boolean LJJJJJL(String str);

    boolean LJJJJL(Integer num);

    boolean LJJJJLI(Aweme aweme);

    DataSource LJJJJLL(DataSourceType dataSourceType);

    boolean LJJJJZ(Integer num);

    boolean LJJJJZI();

    void LJJJLIIL(int i, String str, String str2, String str3);

    Observable<PartSeeListBean> LJJJLL(String str);

    String LJJJLZIJ(Integer num);

    boolean LJJJZ(Aweme aweme);

    boolean LJJL(Aweme aweme);

    void LJJLI(View view);

    boolean LJJLIIIIJ();

    boolean LJJLIIIJ();

    InterfaceC748670TIg LJJLIIIJILLIZJL(PublishPermissionParams publishPermissionParams);

    boolean LJJLIIIJJI(Integer num);

    boolean allowDownload(String str);

    void checkPublishPermission(BaseShortVideoContext baseShortVideoContext);

    C0TFS getPermissionAlertDialogParam(Context context, AdvanceSettingType advanceSettingType);

    C747190TCo getPublishAdvanceSettingManagerProxy();

    String getVisiblePermissionDesc(int i, boolean z, String str);

    boolean hasCloseFriends();

    boolean hasShowPrivateDownloadGuide();

    boolean hasShowPrivateDuetGuide();

    boolean hasShowPrivateShareGuide();

    void initAdvanceSettingsIfNeed(BaseShortVideoContext baseShortVideoContext);

    boolean isCloseFriends(int i);

    boolean isDownloadSettingDisabled();

    boolean isDuetSettingDisabled();

    boolean isNonPublicProduction(BaseShortVideoContext baseShortVideoContext);

    boolean isVisibleAndPermissionDecoupled();

    boolean isWaterMarkChecked(Function2<? super Boolean, ? super Boolean, Unit> function2);

    void logPrivacyPermission(String str, BaseShortVideoContext baseShortVideoContext);

    boolean publishAdvancedSettingsExperimentIsEnabled();

    boolean publishAdvancedSettingsExperimentUseNewSettingStyle();

    boolean publishPackSyncExperimentIsEnabled();

    boolean selfWaterMarkSettingExperimentIsEnabled();

    void setShowPrivateDownloadGuide(boolean z);

    void setShowPrivateDuetGuide(boolean z);

    void setShowPrivateShareGuide(boolean z);

    void setWaterMarkChecked(boolean z, Function1<? super Boolean, Unit> function1);

    boolean shouldShowSecretPermissionDialogWhenClickAdvanceSetting(BaseShortVideoContext baseShortVideoContext, View view);

    void showPermissionAlertDialog(FragmentManager fragmentManager, C0TFS c0tfs, Function1<? super DismissAction, Unit> function1);

    void showUserSelectDialog(FragmentManager fragmentManager, CommonPanelParams commonPanelParams);

    void tryShowSecretPermissionDialogWhenClickAdvance(Context context, FragmentManager fragmentManager, BaseShortVideoContext baseShortVideoContext, Function1<? super DismissAction, Unit> function1);
}
