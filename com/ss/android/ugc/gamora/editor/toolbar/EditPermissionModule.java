package com.ss.android.ugc.gamora.editor.toolbar;

import X.C0TAY;
import X.C0TDB;
import X.C1DB7;
import X.C1FTD;
import X.C2255171D8m;
import X.C2255641DAh;
import X.C2268221DjV;
import X.C745360T5n;
import X.C747690TEm;
import X.C747830TFa;
import X.C748930TJg;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PublishPermissionParams;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promotion.api.campaign.exps.SocialCampaignSettings;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IImageService;
import com.ss.android.ugc.aweme.services.external.IImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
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
import kotlin.jvm.internal.ALambdaS2S1103000_17;
import kotlin.jvm.internal.ALambdaS30S0500000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes11.dex */
public final class EditPermissionModule {
    public final FragmentActivity LIZ;
    public final VideoPublishEditModel LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final Lazy LJFF;

    public static boolean LIZIZ(int i) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (!privacyPermissionService.LJJIII(Integer.valueOf(i)) && !privacyPermissionService.LJIIIZ(Integer.valueOf(i)) && !privacyPermissionService.LJIILLIIL(Integer.valueOf(i)) && !privacyPermissionService.isCloseFriends(i)) {
            return false;
        }
        return true;
    }

    public final Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> LIZ(final Function1<? super C747690TEm, Unit> function1) {
        IAVPublishService iAVPublishServicePublishService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
        IImageService iImageServiceImageService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).imageService();
        if (!this.LIZIZ.isImageEditMode() && !this.LIZIZ.isOriginTextMode()) {
            return iAVPublishServicePublishService.getInitAdvancedSettingsAction(this.LIZ, this.LIZIZ);
        }
        FragmentActivity fragmentActivity = this.LIZ;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        final IImagesAdvanceSettingsManager iImagesAdvanceSettingsManagerCreateAdvanceSettingsManager = iImageServiceImageService.createAdvanceSettingsManager(fragmentActivity, supportFragmentManager, this.LIZIZ);
        iImagesAdvanceSettingsManagerCreateAdvanceSettingsManager.init();
        return new Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit>() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditPermissionModule$getAdvancedSettingAction$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, PopupWindow.OnDismissListener onDismissListener) {
                bool.booleanValue();
                int iIntValue = num.intValue();
                final PopupWindow.OnDismissListener onDismiss = onDismissListener;
                Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
                IImagesAdvanceSettingsManager iImagesAdvanceSettingsManager = iImagesAdvanceSettingsManagerCreateAdvanceSettingsManager;
                final EditPermissionModule editPermissionModule = this;
                final Function1<C747690TEm, Unit> function12 = function1;
                iImagesAdvanceSettingsManager.showPanel(iIntValue, new PopupWindow.OnDismissListener() { // from class: X.0TJH
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        Function1<C747690TEm, Unit> function13;
                        onDismiss.onDismiss();
                        if (editPermissionModule.LIZIZ.isOriginTextMode() && (function13 = function12) != null) {
                            function13.invoke(new C747690TEm(0, null, "", 0, 0, null, false, false, null, false, 8176));
                        }
                    }
                });
                return Unit.INSTANCE;
            }
        };
    }

    public EditPermissionModule(FragmentActivity activity, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = activity;
        this.LIZIZ = model;
        this.LJ = model.isPrivate();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(552));
    }

    public final void LIZLLL(C0TAY descriptions, Function1 function1, Function0 function0) {
        boolean z;
        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
        boolean zFromDraft = this.LIZIZ.fromDraft();
        IAVPublishService iAVPublishServicePublishService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
        Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> function3LIZ = LIZ(function1);
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJJJZI()) {
            ALambdaS30S0500000_18 aLambdaS30S0500000_18 = new ALambdaS30S0500000_18(this, (EditPermissionModule) iAVPublishServicePublishService, (IAVPublishService) descriptions, (C0TAY) function1, (Function1<? super C747690TEm, Unit>) function0, (Function0<Unit>) 7);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("pageEnterFrom", "video_edit_page");
            linkedHashMap.put("isPublish", Boolean.TRUE);
            linkedHashMap.put("isNewStory", Boolean.FALSE);
            linkedHashMap.put("enter_method", Integer.valueOf(PermissionPanelScene.PUBLISH.getValue()));
            ArrayList arrayList = new ArrayList();
            if (Intrinsics.areEqual(this.LIZIZ.getEditReportModel().getShootWay(), "mask_story") && !this.LIZIZ.fromDraft()) {
                arrayList.add(PermissionItemType.PRIVATE);
            }
            PublishPermissionParams.Builder builder = new PublishPermissionParams.Builder();
            builder.lifecycleOwner(this.LIZ);
            builder.initPermission(this.LIZIZ.isPrivate());
            builder.scene(C1DB7.LIZJ(zFromDraft ? 1 : 0));
            VideoPublishEditModel videoPublishEditModel = this.LIZIZ;
            EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
            Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
            AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.OLD_PERMISSION_DIALOG_PARAM;
            builder.excludeUserList(C748930TJg.LIZIZ(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(videoPublishEditModel).LIZ), editPermissionModel));
            VideoPublishEditModel videoPublishEditModel2 = this.LIZIZ;
            EditPermissionModel editPermissionModel2 = videoPublishEditModel2.getEditPermissionModel();
            Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
            builder.partSeeUserList(C748930TJg.LIZLLL(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(videoPublishEditModel2).LIZ), editPermissionModel2));
            builder.awemeId(null);
            builder.disablePermissionItemTypeList(arrayList);
            builder.isPaidToWatch(ChargeContentModelExtKt.isPaidToWatchEnabled(this.LIZIZ.getPublishModel().getChargeInfo()));
            builder.initAdvancedSettingsAction(function3LIZ);
            builder.onResultListener(aLambdaS30S0500000_18);
            builder.extraMobMap(linkedHashMap);
            privacyPermissionService.LJJLIIIJILLIZJL(builder.build());
            return;
        }
        int iIsPrivate = this.LIZIZ.isPrivate();
        int allowRecommend = this.LIZIZ.getEditPermissionModel().getAllowRecommend();
        VideoPublishEditModel videoPublishEditModel3 = this.LIZIZ;
        EditPermissionModel editPermissionModel3 = videoPublishEditModel3.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
        AwemePermissionDependScene awemePermissionDependScene2 = AwemePermissionDependScene.OLD_PERMISSION_DIALOG_PARAM;
        List listLIZIZ = C748930TJg.LIZIZ(new C745360T5n(awemePermissionDependScene2, C0TDB.LJIILIIL(videoPublishEditModel3).LIZ), editPermissionModel3);
        VideoPublishEditModel videoPublishEditModel4 = this.LIZIZ;
        EditPermissionModel editPermissionModel4 = videoPublishEditModel4.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel4, "getEditPermissionModel(...)");
        List listLIZLLL = C748930TJg.LIZLLL(new C745360T5n(awemePermissionDependScene2, C0TDB.LJIILIIL(videoPublishEditModel4).LIZ), editPermissionModel4);
        String creationId = this.LIZIZ.getEditContextModel().getCreationId();
        C2268221DjV.LIZ().LJ().LIZ();
        if (Intrinsics.areEqual(this.LIZIZ.getEditReportModel().getShootWay(), "mask_story") && !this.LIZIZ.fromDraft()) {
            z = true;
        } else {
            z = false;
        }
        iAVPublishServicePublishService.showPublishPermissionDialog(this.LIZ.getSupportFragmentManager(), new C2255641DAh(zFromDraft ? 1 : 0, iIsPrivate, allowRecommend, listLIZIZ, listLIZLLL, null, true, null, null, "video_edit_page", creationId, false, z, ChargeContentModelExtKt.isPaidToWatchEnabled(this.LIZIZ.getPublishModel().getChargeInfo()), 0, false, null, null, false, null, false, false, false, false, false, false, null, 268403072), function3LIZ, new ALambdaS30S0500000_18(this, (EditPermissionModule) iAVPublishServicePublishService, (IAVPublishService) descriptions, (C0TAY) function1, (Function1<? super C747690TEm, Unit>) function0, (Function0<Unit>) 6));
    }

    public final void LIZJ(IAVPublishService iAVPublishService, FragmentActivity fragmentActivity, C747690TEm c747690TEm, C0TAY c0tay, Function1<? super C747690TEm, Unit> function1) throws NumberFormatException {
        List arrayList;
        List arrayList2;
        String string;
        int activityVideoType;
        List listFilterNotNull;
        List listFilterNotNull2;
        String id;
        this.LIZLLL = iAVPublishService.showPermissionConfirmToast(c747690TEm.LIZ, c0tay);
        if (iAVPublishService.showActivityPrivateDialogIfNeeded(fragmentActivity, this.LIZIZ.getEditContextModel().getActivityVideoType(), c747690TEm.LIZ, c747690TEm.LIZLLL)) {
            HashMap<String, String> map = new HashMap<>();
            map.put("shoot_way", this.LIZIZ.getEditReportModel().getShootWay());
            map.put("creation_id", this.LIZIZ.getEditContextModel().getCreationId());
            map.put("enter_from", this.LIZIZ.getEditReportModel().getEnterFrom());
            map.put("enter_method", this.LIZIZ.getEditReportModel().getEnterMethod());
            map.put("content_type", VideoPublishEditModelExtKt.LJIL(this.LIZIZ));
            map.put("content_source", VideoPublishEditModelExtKt.LJIJJ(this.LIZIZ));
            map.put("prop_list", this.LIZIZ.getStickers());
            KtvRecordParam ktvRecordParam = this.LIZIZ.ktvRecordParam;
            if (ktvRecordParam != null) {
                id = ktvRecordParam.getId();
            } else {
                id = null;
            }
            map.put("pop_music_id", id);
            iAVPublishService.mobActivityPrivateDialog(map, this.LIZIZ.getEditReportModel().getActivityMobJson());
        }
        this.LIZJ = Intrinsics.areEqual(c747690TEm.LIZLLL, "click_confirm");
        int i = c747690TEm.LIZ;
        List<User> list = c747690TEm.LIZIZ;
        List<User> list2 = c747690TEm.LJI;
        int i2 = c747690TEm.LIZJ;
        int i3 = c747690TEm.LJIIIZ;
        C747830TFa.LIZ(i);
        C1FTD c1ftd = new C1FTD(AwemePermissionModifierTag.OLD_EDIT_PAGE_ON_DIALOG_CHANGE, C0TDB.LJIILIIL(this.LIZIZ).LIZ, null);
        EditPermissionModel editPermissionModel = this.LIZIZ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C748930TJg.LJIIJ(i, c1ftd, editPermissionModel);
        this.LIZIZ.getEditPermissionModel().setXgPrivateType(Integer.valueOf(i3));
        EditPermissionModel editPermissionModel2 = this.LIZIZ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
        if (list2 == null || (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list2)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull2)) == null) {
            arrayList = new ArrayList();
        }
        C748930TJg.LJIIIZ(c1ftd, editPermissionModel2, arrayList);
        EditPermissionModel editPermissionModel3 = this.LIZIZ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
        if (list == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) == null) {
            arrayList2 = new ArrayList();
        }
        C748930TJg.LJII(c1ftd, editPermissionModel3, arrayList2);
        this.LIZIZ.getEditPermissionModel().setAllowRecommend(i2);
        if (this.LJ != i) {
            this.LJ = i;
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (!privacyPermissionService.isVisibleAndPermissionDecoupled() && LIZIZ(i)) {
                if (this.LIZIZ.getEditPermissionModel().getDownloadType() != null) {
                    this.LIZIZ.getEditPermissionModel().setDownloadType("3");
                }
                if (this.LIZIZ.getEditPermissionModel().getDuetType() != null) {
                    this.LIZIZ.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
                }
            } else if (privacyPermissionService.isVisibleAndPermissionDecoupled() && !C2268221DjV.LIZ().getAccountService().getCurUser().isSecret() && LIZIZ(i)) {
                this.LIZIZ.getEditPermissionModel().setDownloadType("3");
                this.LIZIZ.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
                this.LIZIZ.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
            }
        }
        int i4 = c747690TEm.LIZ;
        List<User> list3 = c747690TEm.LIZIZ;
        if (list3 != null) {
            list3.size();
        }
        if (this.LIZJ && !this.LIZLLL) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 != 5) {
                                    string = "";
                                } else {
                                    string = "已设为密友可见";
                                }
                            } else {
                                string = "已设为部分可见";
                            }
                        } else {
                            string = "已设为对特定用户不可见";
                        }
                    } else {
                        string = this.LIZ.getString(R.string.__res_0x7f118d3b);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                } else {
                    Object value = this.LJFF.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((IFamiliarToolsServiceProxy) value).LJFF();
                    if (C2255171D8m.LIZ.LIZ()) {
                        CreativeStyleToastFactory.LIZJ(this.LIZ, ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), R.string.__res_0x7f116c95, (Map) null, 2, (Object) null));
                        this.LIZJ = false;
                    } else {
                        ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
                        Bundle bundle = new Bundle();
                        EditContextModel editContextModel = this.LIZIZ.getEditContextModel();
                        if (editContextModel != null) {
                            activityVideoType = editContextModel.getActivityVideoType();
                        } else {
                            activityVideoType = -1;
                        }
                        bundle.putInt("activity_video_type", activityVideoType);
                        if (socialCampaignManager.isTaskActive(bundle)) {
                            CreativeStyleToastFactory.LIZJ(this.LIZ, SocialCampaignSettings.getPublishPrivateCannotCompleteToast());
                            this.LIZJ = false;
                        } else if (C2268221DjV.LIZ().getPublishService().LJFF(this.LIZIZ)) {
                            this.LIZJ = false;
                        } else {
                            string = this.LIZ.getString(R.string.__res_0x7f118d40);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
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
                this.LIZJ = false;
            }
        }
        int i5 = c747690TEm.LIZ;
        int i6 = c747690TEm.LIZJ;
        String str = c747690TEm.LIZLLL;
        int i7 = c747690TEm.LJ;
        if (TextUtils.equals(str, "click_confirm") || TextUtils.equals(str, "auto")) {
            CreativeMonitorExperiment.LJII("select_privacy_setting", new ALambdaS2S1103000_17(i5, i7, this, str, i6, 2));
        }
        if (function1 != null) {
            function1.invoke(c747690TEm);
        }
    }
}
