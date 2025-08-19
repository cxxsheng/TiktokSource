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
import com.ss.android.ugc.aweme.spi.PrivacyPermissionServiceImpl;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PrivacyPermissionService implements IPrivacyPermissionService {
    public static final PrivacyPermissionService LIZIZ = new PrivacyPermissionService();
    public final /* synthetic */ IPrivacyPermissionService LIZ = PrivacyPermissionServiceImpl.LJJLIIIJJIZ();

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LIZ(Aweme aweme) {
        return this.LIZ.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final Drawable LIZIZ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZIZ(i, i2, context);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LIZJ(Aweme aweme) {
        return this.LIZ.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LIZLLL(Aweme aweme) {
        return this.LIZ.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJ(Aweme aweme) {
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJFF(Aweme aweme) {
        return this.LIZ.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJI(Aweme aweme) {
        return this.LIZ.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJII(Aweme aweme) {
        return this.LIZ.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final DialogFragment LJIIIIZZ(FragmentActivity activity, RecommendMeToFamiliarGuideScene scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LJIIIIZZ(activity, scene);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIIIZ(Integer num) {
        return this.LIZ.LJIIIZ(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIIJJI(Aweme aweme) {
        return this.LIZ.LJIIJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJIIL() {
        this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIILIIL(Integer num) {
        return this.LIZ.LJIILIIL(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final InterfaceC2255471D9q LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIILL(Aweme aweme) {
        return this.LIZ.LJIILL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIILLIIL(Integer num) {
        return this.LIZ.LJIILLIIL(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIIZILJ(Integer num) {
        return this.LIZ.LJIIZILJ(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJIJ(int i, String enterFromDesc, String nodeDesc) {
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        this.LIZ.LJIJ(i, enterFromDesc, nodeDesc);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIJI(Aweme aweme) {
        return this.LIZ.LJIJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIJJ(Integer num) {
        return this.LIZ.LJIJJ(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIJJLI(Integer num) {
        return this.LIZ.LJIJJLI(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJIL(Aweme aweme, Extra extra) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJIL(aweme, extra);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJJI(Exception exc) {
        return this.LIZ.LJJI(exc);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJIFFI(C821330W3s data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.LJJIFFI(data);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJII(String str) {
        return this.LIZ.LJJII(str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIII(Integer num) {
        return this.LIZ.LJJIII(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJIIJ(int i, String enterFromDesc, String nodeDesc) {
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        this.LIZ.LJJIIJ(i, enterFromDesc, nodeDesc);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final C0G0Q LJJIIJZLJL() {
        return this.LIZ.LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final InterfaceC748680TIh LJJIIZ(FragmentManager fragmentManager, C2255641DAh c2255641DAh, Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3, Function1<? super C747690TEm, Unit> onPermissionSetListener) {
        Intrinsics.checkNotNullParameter(onPermissionSetListener, "onPermissionSetListener");
        return this.LIZ.LJJIIZ(fragmentManager, c2255641DAh, function3, onPermissionSetListener);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final int LJJIIZI(Exception exc) {
        return this.LIZ.LJJIIZI(exc);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJJIJ(Exception exc) {
        return this.LIZ.LJJIJ(exc);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJIJIIJI(int i, String enterFromDesc, String nodeDesc, String str) {
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        this.LIZ.LJJIJIIJI(i, enterFromDesc, nodeDesc, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIJIIJIL(Aweme aweme) {
        return this.LIZ.LJJIJIIJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIJIL(Aweme aweme) {
        return this.LIZ.LJJIJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIJL(Aweme aweme) {
        return this.LIZ.LJJIJL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final InterfaceC748670TIg LJJIJLIJ(C2255451D9o params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LJJIJLIJ(params);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJIL(FragmentManager fragmentManager, PermissionDialogConfig params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LJJIL(fragmentManager, params);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIZ() {
        return this.LIZ.LJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJJ(FragmentActivity fragmentActivity, C2255641DAh c2255641DAh, Bundle bundle) {
        this.LIZ.LJJJ(fragmentActivity, c2255641DAh, bundle);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJJJI(Aweme aweme) {
        return this.LIZ.LJJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJIL(Aweme aweme) {
        return this.LIZ.LJJJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJJJ(boolean z) {
        this.LIZ.LJJJJ(z);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJI(Aweme aweme) {
        return this.LIZ.LJJJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJIZL(Integer num) {
        return this.LIZ.LJJJJIZL(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJJ(Aweme aweme, RecommendMeToFamiliarGuideScene scene) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LJJJJJ(aweme, scene);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJJL(String str) {
        return this.LIZ.LJJJJJL(str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJL(Integer num) {
        return this.LIZ.LJJJJL(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJLI(Aweme aweme) {
        return this.LIZ.LJJJJLI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final DataSource LJJJJLL(DataSourceType dataSourceType) {
        Intrinsics.checkNotNullParameter(dataSourceType, "dataSourceType");
        return this.LIZ.LJJJJLL(dataSourceType);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJZ(Integer num) {
        return this.LIZ.LJJJJZ(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJZI() {
        return this.LIZ.LJJJJZI();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJJLIIL(int i, String enterFromDesc, String nodeDesc, String str) {
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        this.LIZ.LJJJLIIL(i, enterFromDesc, nodeDesc, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final Observable<PartSeeListBean> LJJJLL(String str) {
        return this.LIZ.LJJJLL(str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJJJLZIJ(Integer num) {
        return this.LIZ.LJJJLZIJ(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJZ(Aweme aweme) {
        return this.LIZ.LJJJZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJL(Aweme aweme) {
        return this.LIZ.LJJL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJLI(View view) {
        this.LIZ.LJJLI(view);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJLIIIIJ() {
        return this.LIZ.LJJLIIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJLIIIJ() {
        return this.LIZ.LJJLIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final InterfaceC748670TIg LJJLIIIJILLIZJL(PublishPermissionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LJJLIIIJILLIZJL(params);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJLIIIJJI(Integer num) {
        return this.LIZ.LJJLIIIJJI(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean allowDownload(String str) {
        return this.LIZ.allowDownload(str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void checkPublishPermission(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.checkPublishPermission(model);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public C0TFS getPermissionAlertDialogParam(Context context, AdvanceSettingType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.getPermissionAlertDialogParam(context, type);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public C747190TCo getPublishAdvanceSettingManagerProxy() {
        return this.LIZ.getPublishAdvanceSettingManagerProxy();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public String getVisiblePermissionDesc(int i, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        return this.LIZ.getVisiblePermissionDesc(i, z, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean hasCloseFriends() {
        return this.LIZ.hasCloseFriends();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean hasShowPrivateDownloadGuide() {
        return this.LIZ.hasShowPrivateDownloadGuide();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean hasShowPrivateDuetGuide() {
        return this.LIZ.hasShowPrivateDuetGuide();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean hasShowPrivateShareGuide() {
        return this.LIZ.hasShowPrivateShareGuide();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void initAdvanceSettingsIfNeed(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.initAdvanceSettingsIfNeed(model);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean isCloseFriends(int i) {
        return this.LIZ.isCloseFriends(i);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean isDownloadSettingDisabled() {
        return this.LIZ.isDownloadSettingDisabled();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean isDuetSettingDisabled() {
        return this.LIZ.isDuetSettingDisabled();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean isNonPublicProduction(BaseShortVideoContext baseShortVideoContext) {
        return this.LIZ.isNonPublicProduction(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean isVisibleAndPermissionDecoupled() {
        return this.LIZ.isVisibleAndPermissionDecoupled();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean isWaterMarkChecked(Function2<? super Boolean, ? super Boolean, Unit> function2) {
        return this.LIZ.isWaterMarkChecked(function2);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void logPrivacyPermission(String nodeDesc, BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        this.LIZ.logPrivacyPermission(nodeDesc, baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean publishAdvancedSettingsExperimentIsEnabled() {
        return this.LIZ.publishAdvancedSettingsExperimentIsEnabled();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean publishAdvancedSettingsExperimentUseNewSettingStyle() {
        return this.LIZ.publishAdvancedSettingsExperimentUseNewSettingStyle();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean publishPackSyncExperimentIsEnabled() {
        return this.LIZ.publishPackSyncExperimentIsEnabled();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean selfWaterMarkSettingExperimentIsEnabled() {
        return this.LIZ.selfWaterMarkSettingExperimentIsEnabled();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void setShowPrivateDownloadGuide(boolean z) {
        this.LIZ.setShowPrivateDownloadGuide(z);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void setShowPrivateDuetGuide(boolean z) {
        this.LIZ.setShowPrivateDuetGuide(z);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void setShowPrivateShareGuide(boolean z) {
        this.LIZ.setShowPrivateShareGuide(z);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void setWaterMarkChecked(boolean z, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.setWaterMarkChecked(z, callback);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public boolean shouldShowSecretPermissionDialogWhenClickAdvanceSetting(BaseShortVideoContext baseShortVideoContext, View advanceItem) {
        Intrinsics.checkNotNullParameter(advanceItem, "advanceItem");
        return this.LIZ.shouldShowSecretPermissionDialogWhenClickAdvanceSetting(baseShortVideoContext, advanceItem);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void showPermissionAlertDialog(FragmentManager fragmentManager, C0TFS c0tfs, Function1<? super DismissAction, Unit> function1) {
        this.LIZ.showPermissionAlertDialog(fragmentManager, c0tfs, function1);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void showUserSelectDialog(FragmentManager fragmentManager, CommonPanelParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.showUserSelectDialog(fragmentManager, param);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public void tryShowSecretPermissionDialogWhenClickAdvance(Context context, FragmentManager fragmentManager, BaseShortVideoContext baseShortVideoContext, Function1<? super DismissAction, Unit> dismissAction) {
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.LIZ.tryShowSecretPermissionDialogWhenClickAdvance(context, fragmentManager, baseShortVideoContext, dismissAction);
    }
}
