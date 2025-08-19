package com.ss.android.ugc.aweme.tools.infini.settings;

import X.C0TAY;
import X.C0TJI;
import X.C1DB7;
import X.C1FTD;
import X.C2255171D8m;
import X.C2255641DAh;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C745360T5n;
import X.C747690TEm;
import X.C747830TFa;
import X.C748930TJg;
import X.InterfaceC748680TIh;
import Y.ADListenerS697S0100000_3;
import android.text.TextUtils;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PublishPermissionParams;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IImageService;
import com.ss.android.ugc.aweme.services.external.IImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS1005S0100000_18;
import kotlin.jvm.internal.ALambdaS2S1103000_17;
import kotlin.jvm.internal.ALambdaS30S0500000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes11.dex */
public final class InfiniEditSettingsPanel {
    public final FragmentActivity LIZ;
    public final InfiniProjectData LIZIZ;
    public final CreationData LIZJ;
    public final boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;
    public final Lazy LJII;

    public static boolean LIZIZ(int i) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (!privacyPermissionService.LJJIII(Integer.valueOf(i)) && !privacyPermissionService.LJIIIZ(Integer.valueOf(i)) && !privacyPermissionService.LJIILLIIL(Integer.valueOf(i)) && !privacyPermissionService.isCloseFriends(i)) {
            return false;
        }
        return true;
    }

    public final Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> LIZ(C0TJI c0tji) {
        IAVPublishService iAVPublishServicePublishService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
        IImageService iImageServiceImageService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).imageService();
        if (this.LIZLLL) {
            return null;
        }
        if (c0tji != null) {
            return new ALambdaS1005S0100000_18(c0tji, 2);
        }
        if (!CreationReviewerExtKt.LLLLLLZ(this.LIZJ) && (CreationReviewerExtKt.LLZZZIL(this.LIZJ) || CreationReviewerExtKt.g(this.LIZJ))) {
            return iAVPublishServicePublishService.getInitAdvancedSettingsAction(this.LIZ, this.LIZJ);
        }
        FragmentActivity fragmentActivity = this.LIZ;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        IImagesAdvanceSettingsManager iImagesAdvanceSettingsManagerCreateAdvanceSettingsManager = iImageServiceImageService.createAdvanceSettingsManager(fragmentActivity, supportFragmentManager, this.LIZJ);
        iImagesAdvanceSettingsManagerCreateAdvanceSettingsManager.init();
        return new ALambdaS1005S0100000_18(iImagesAdvanceSettingsManagerCreateAdvanceSettingsManager, 3);
    }

    public InfiniEditSettingsPanel(FragmentActivity activity, InfiniProjectData data, CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = activity;
        this.LIZIZ = data;
        this.LIZJ = creationData;
        this.LIZLLL = z;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(512));
    }

    public static void LIZLLL(InfiniEditSettingsPanel infiniEditSettingsPanel, C0TAY descriptions, C0TJI c0tji, Function0 function0, Function1 onDialogVisibleChanged) {
        boolean z;
        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
        Intrinsics.checkNotNullParameter(onDialogVisibleChanged, "onDialogVisibleChanged");
        boolean zFromDraft = infiniEditSettingsPanel.LIZJ.fromDraft();
        IAVPublishService iAVPublishServicePublishService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).imageService();
        Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> function3LIZ = infiniEditSettingsPanel.LIZ(c0tji);
        EditPermissionModel editPermissionModel = infiniEditSettingsPanel.LIZJ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.PERMISSION_DIALOG_PARAM;
        String creationId = infiniEditSettingsPanel.LIZJ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        int iLJ = C748930TJg.LJ(new C745360T5n(awemePermissionDependScene, creationId), editPermissionModel);
        EditPermissionModel editPermissionModel2 = infiniEditSettingsPanel.LIZJ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
        String creationId2 = infiniEditSettingsPanel.LIZJ.getEditContextModel().getCreationId();
        if (creationId2 == null) {
            creationId2 = C500380Jd3.LIZ();
        }
        List<? extends User> listLIZIZ = C748930TJg.LIZIZ(new C745360T5n(awemePermissionDependScene, creationId2), editPermissionModel2);
        EditPermissionModel editPermissionModel3 = infiniEditSettingsPanel.LIZJ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
        String creationId3 = infiniEditSettingsPanel.LIZJ.getEditContextModel().getCreationId();
        if (creationId3 == null) {
            creationId3 = C500380Jd3.LIZ();
        }
        List<? extends User> listLIZLLL = C748930TJg.LIZLLL(new C745360T5n(awemePermissionDependScene, creationId3), editPermissionModel3);
        C2255641DAh c2255641DAh = new C2255641DAh(zFromDraft ? 1 : 0, iLJ, infiniEditSettingsPanel.LIZJ.getEditPermissionModel().getAllowRecommend(), listLIZIZ, listLIZLLL, null, true, null, null, "video_edit_page", infiniEditSettingsPanel.LIZJ.getEditContextModel().getCreationId(), false, false, ChargeContentModelExtKt.isPaidToWatchEnabled(infiniEditSettingsPanel.LIZJ.getPublishModel().getChargeInfo()), 0, false, null, null, false, null, false, false, false, false, false, false, null, 268411264);
        new WeakReference(infiniEditSettingsPanel.LIZ);
        Boolean bool = Boolean.TRUE;
        onDialogVisibleChanged.invoke(bool);
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJJJZI()) {
            ALambdaS30S0500000_18 aLambdaS30S0500000_18 = new ALambdaS30S0500000_18(infiniEditSettingsPanel, (InfiniEditSettingsPanel) iAVPublishServicePublishService, (IAVPublishService) descriptions, (C0TAY) null, (Function1<? super C747690TEm, Unit>) function0, (Function0<Unit>) 5);
            ADListenerS697S0100000_3 aDListenerS697S0100000_3 = new ADListenerS697S0100000_3(onDialogVisibleChanged, 20);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("pageEnterFrom", "video_edit_page");
            linkedHashMap.put("isPublish", bool);
            linkedHashMap.put("isNewStory", Boolean.FALSE);
            linkedHashMap.put("enter_method", Integer.valueOf(PermissionPanelScene.PUBLISH.getValue()));
            PublishPermissionParams.Builder builder = new PublishPermissionParams.Builder();
            builder.lifecycleOwner(infiniEditSettingsPanel.LIZ);
            builder.initPermission(iLJ);
            builder.scene(C1DB7.LIZJ(zFromDraft ? 1 : 0));
            builder.excludeUserList(listLIZIZ);
            builder.partSeeUserList(listLIZLLL);
            builder.awemeId(null);
            builder.isPaidToWatch(ChargeContentModelExtKt.isPaidToWatchEnabled(infiniEditSettingsPanel.LIZJ.getPublishModel().getChargeInfo()));
            builder.initAdvancedSettingsAction(function3LIZ);
            builder.onResultListener(aLambdaS30S0500000_18);
            builder.onDismissListener(aDListenerS697S0100000_3);
            if (!CreationReviewerExtKt.LLLLZLLIL(infiniEditSettingsPanel.LIZJ) && !CreationReviewerExtKt.LLLZ(infiniEditSettingsPanel.LIZJ) && (Intrinsics.areEqual(infiniEditSettingsPanel.LIZJ.getEditReportModel().getShootWay(), "direct_shoot") || Intrinsics.areEqual(infiniEditSettingsPanel.LIZJ.getEditReportModel().getShootWay(), "duet") || Intrinsics.areEqual(infiniEditSettingsPanel.LIZJ.getEditReportModel().getShootWay(), "single_song") || Intrinsics.areEqual(infiniEditSettingsPanel.LIZJ.getEditReportModel().getShootWay(), "draft_again") || Intrinsics.areEqual(infiniEditSettingsPanel.LIZJ.getEditReportModel().getShootWay(), "mv_page") || Intrinsics.areEqual(infiniEditSettingsPanel.LIZJ.getEditReportModel().getShootWay(), "ai_anchor") || Intrinsics.areEqual(infiniEditSettingsPanel.LIZJ.getEditReportModel().getShootWay(), "prop_page"))) {
                z = true;
            } else {
                z = false;
            }
            builder.needShowPanelDescription(z);
            builder.extraMobMap(linkedHashMap);
            privacyPermissionService.LJJLIIIJILLIZJL(builder.build());
            return;
        }
        InterfaceC748680TIh interfaceC748680TIhShowPublishPermissionDialog = iAVPublishServicePublishService.showPublishPermissionDialog(infiniEditSettingsPanel.LIZ.getSupportFragmentManager(), c2255641DAh, function3LIZ, new ALambdaS30S0500000_18(infiniEditSettingsPanel, (InfiniEditSettingsPanel) iAVPublishServicePublishService, (IAVPublishService) descriptions, (C0TAY) null, (Function1<? super C747690TEm, Unit>) function0, (Function0<Unit>) 4));
        if (interfaceC748680TIhShowPublishPermissionDialog == null) {
            return;
        }
        interfaceC748680TIhShowPublishPermissionDialog.setOnDismissListener(new ADListenerS697S0100000_3(onDialogVisibleChanged, 19));
    }

    public final void LIZJ(IAVPublishService iAVPublishService, FragmentActivity fragmentActivity, C747690TEm c747690TEm, C0TAY c0tay, Function1<? super C747690TEm, Unit> function1) throws NumberFormatException {
        List arrayList;
        List arrayList2;
        String string;
        List listFilterNotNull;
        List listFilterNotNull2;
        this.LJFF = iAVPublishService.showPermissionConfirmToast(c747690TEm.LIZ, c0tay);
        if (iAVPublishService.showActivityPrivateDialogIfNeeded(fragmentActivity, this.LIZJ.getEditContextModel().getActivityVideoType(), c747690TEm.LIZ, c747690TEm.LIZLLL)) {
            HashMap<String, String> map = new HashMap<>();
            map.put("shoot_way", this.LIZJ.getEditReportModel().getShootWay());
            map.put("creation_id", this.LIZJ.getEditContextModel().getCreationId());
            map.put("enter_from", this.LIZJ.getEditReportModel().getEnterFrom());
            map.put("enter_method", this.LIZJ.getEditReportModel().getEnterMethod());
            map.put("content_type", CreationReviewerExtKt.LJJIL(this.LIZJ));
            map.put("content_source", this.LIZJ.getEditReportModel().getContentSource());
            iAVPublishService.mobActivityPrivateDialog(map, this.LIZJ.getEditReportModel().getActivityMobJson());
        }
        this.LJ = Intrinsics.areEqual(c747690TEm.LIZLLL, "click_confirm");
        int i = c747690TEm.LIZ;
        List<User> list = c747690TEm.LIZIZ;
        List<User> list2 = c747690TEm.LJI;
        int i2 = c747690TEm.LIZJ;
        C747830TFa.LIZ(i);
        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.EDIT_PAGE_ON_DIALOG_CHANGE_TO_REMOVE;
        String creationId = this.LIZJ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        C1FTD c1ftd = new C1FTD(awemePermissionModifierTag, creationId, null);
        EditPermissionModel editPermissionModel = this.LIZJ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C748930TJg.LJIIJ(i, c1ftd, editPermissionModel);
        EditPermissionModel editPermissionModel2 = this.LIZJ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
        if (list2 == null || (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list2)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull2)) == null) {
            arrayList = new ArrayList();
        }
        C748930TJg.LJIIIZ(c1ftd, editPermissionModel2, arrayList);
        EditPermissionModel editPermissionModel3 = this.LIZJ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
        if (list == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) == null) {
            arrayList2 = new ArrayList();
        }
        C748930TJg.LJII(c1ftd, editPermissionModel3, arrayList2);
        this.LIZJ.getEditPermissionModel().setAllowRecommend(i2);
        if (this.LJI != i) {
            this.LJI = i;
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (!privacyPermissionService.isVisibleAndPermissionDecoupled() && LIZIZ(i)) {
                if (this.LIZJ.getEditPermissionModel().getDownloadType() != null) {
                    this.LIZJ.getEditPermissionModel().setDownloadType("3");
                }
                if (this.LIZJ.getEditPermissionModel().getDuetType() != null) {
                    this.LIZJ.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
                }
            } else if (privacyPermissionService.isVisibleAndPermissionDecoupled() && !C2268221DjV.LIZ().getAccountService().getCurUser().isSecret() && LIZIZ(i)) {
                this.LIZJ.getEditPermissionModel().setDownloadType("3");
                this.LIZJ.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
                this.LIZJ.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
            }
        }
        int i3 = c747690TEm.LIZ;
        List<User> list3 = c747690TEm.LIZIZ;
        if (list3 != null) {
            list3.size();
        }
        if (this.LJ && !this.LJFF) {
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                if (i3 != 5) {
                                    string = "";
                                } else {
                                    string = "已设为密友可见";
                                }
                            } else {
                                string = "已设为部分可见";
                            }
                        } else {
                            string = this.LIZ.getString(R.string.__res_0x7f118d31);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                    } else {
                        string = this.LIZ.getString(R.string.__res_0x7f118d3b);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                } else {
                    Object value = this.LJII.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((IFamiliarToolsServiceProxy) value).LJFF();
                    if (C2255171D8m.LIZ.LIZ()) {
                        CreativeStyleToastFactory.LIZJ(this.LIZ, ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), R.string.__res_0x7f116c95, (Map) null, 2, (Object) null));
                        this.LJ = false;
                    } else {
                        string = this.LIZ.getString(R.string.__res_0x7f118d40);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
            } else if (C2268221DjV.LIZ().getAccountService().getCurUser().isSecret()) {
                string = this.LIZ.getString(R.string.__res_0x7f118d45);
                Intrinsics.checkNotNull(string);
            } else {
                string = this.LIZ.getString(R.string.__res_0x7f118d46);
                Intrinsics.checkNotNull(string);
            }
            if (!TextUtils.isEmpty(string)) {
                CreativeStyleToastFactory.LIZJ(this.LIZ, string);
                this.LJ = false;
            }
        }
        int i4 = c747690TEm.LIZ;
        int i5 = c747690TEm.LIZJ;
        String str = c747690TEm.LIZLLL;
        int i6 = c747690TEm.LJ;
        if (TextUtils.equals(str, "click_confirm") || TextUtils.equals(str, "auto")) {
            CreativeMonitorExperiment.LJII("select_privacy_setting", new ALambdaS2S1103000_17(i4, i6, this, str, i5, 1));
        }
        if (function1 != null) {
            function1.invoke(c747690TEm);
        }
    }
}
