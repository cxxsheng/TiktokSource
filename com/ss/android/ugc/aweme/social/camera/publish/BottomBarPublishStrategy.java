package com.ss.android.ugc.aweme.social.camera.publish;

import X.C0L9S;
import X.C0T4D;
import X.C0TAR;
import X.C0TC1;
import X.C0TC2;
import X.C0TC3;
import X.C0TC6;
import X.C0TEN;
import X.C0TF3;
import X.C0TMB;
import X.C0TSO;
import X.C1FTD;
import X.C535410KsS;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C718210Rzc;
import X.C745360T5n;
import X.C747290TCy;
import X.C747830TFa;
import X.C748930TJg;
import X.C761880Tnr;
import X.C763150Tpu;
import X.InterfaceC1386410m4a;
import X.InterfaceC746600TAh;
import X.InterfaceC747030TBy;
import X.InterfaceC747300TCz;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.performance.AssembleAdvancedSettingsWhenPublish;
import com.ss.android.ugc.aweme.setting.performance.BottomToQuickPublishOpt;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.camera.publish.basic.QuickStoryPublishManager;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.StoryPublishPermissionChecker;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class BottomBarPublishStrategy implements InterfaceC747300TCz {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final C747290TCy a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C0TF3 h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a.LIZIZ;
    }

    public final PublishData LIZIZ() {
        return ((PublishPageParams) this.b.getValue(this, i[0])).a;
    }

    public final InterfaceC747030TBy LIZJ() {
        return (InterfaceC747030TBy) this.c.getValue(this, i[1]);
    }

    public final C0TMB LIZLLL() {
        return (C0TMB) this.e.getValue(this, i[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BottomBarPublishStrategy.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BottomBarPublishStrategy.class, "publishPageStateApi", "getPublishPageStateApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/pagestate/PublishPageStateApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BottomBarPublishStrategy.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/bottombar/BottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(BottomBarPublishStrategy.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(BottomBarPublishStrategy.class, "loginManager", "getLoginManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/LoginManager;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(BottomBarPublishStrategy.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC747300TCz
    public final boolean jg() {
        DraftAndPublishApi.PublishFrom publishFrom;
        if (!C0T4D.LIZ()) {
            return LJ();
        }
        InterfaceC747030TBy interfaceC747030TByLIZJ = LIZJ();
        if (interfaceC747030TByLIZJ == null || !interfaceC747030TByLIZJ.Wl()) {
            return false;
        }
        InterfaceC747030TBy interfaceC747030TByLIZJ2 = LIZJ();
        if (interfaceC747030TByLIZJ2 != null) {
            interfaceC747030TByLIZJ2.CS0();
        }
        AVPerformance.a.start("tool_performance_click_to_publish", "start");
        Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
        C0L9S.LIZ().LJ(new ALambdaS849S0100000_18(this, 314));
        int i2 = C0TC2.LIZ[this.a.LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                publishFrom = DraftAndPublishApi.PublishFrom.NONE;
            } else {
                publishFrom = DraftAndPublishApi.PublishFrom.PREVIEW_PAGE;
            }
        } else {
            publishFrom = DraftAndPublishApi.PublishFrom.BOTTOM_BAR_FRIENDS_DAILY;
        }
        Activity activity = (Activity) this.a.LIZIZ.LJII(null, Activity.class);
        PublishHelper.LJ(activity, this.a.LIZIZ, publishFrom, true).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(activity, this, 101), 37)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 414), 8)).flatMap(new AFunctionS451S0100000_18(new ALambdaS491S0200000_18(activity, this, 102), 8)).flatMap(new AFunctionS451S0100000_18(new ALambdaS491S0200000_18(activity, this, 103), 8)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(activity, 415), 8)).flatMap(new AFunctionS451S0100000_18(new ALambdaS491S0200000_18(activity, this, 104), 8)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS241S0300000_18((Context) this.a.LIZIZ.LJII(null, Context.class), this, publishFrom, 54), 37)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, publishFrom, 105), 37)).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 412), 8)).doOnSuccess(new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(167), 37)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(activity, this, 99), 37)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 413), 37), new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, publishFrom, 100), 37));
        return true;
    }

    public final boolean LJ() {
        PermissionWrapper permissionWrapper;
        int iLJ;
        int iLIZ;
        LIZ("real_publish_strategy");
        if (LIZIZ().getPublishModel().getChapter() != null && (!r0.getChapterDetails().isEmpty())) {
            Activity activityLIZ = C0TC1.LIZ(this);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = BrandService.INSTANCE.getString(R.string.__res_0x7f117312);
            CreativeStyleToastFactory.LIZ(activityLIZ, c677850Qbc).show();
            InterfaceC747030TBy interfaceC747030TByLIZJ = LIZJ();
            if (interfaceC747030TByLIZJ != null) {
                interfaceC747030TByLIZJ.dv();
            }
            return false;
        }
        C718210Rzc.LIZ(LIZIZ()).getPublishSafeModel().setClickStoryPublishBtnTime(Long.valueOf(System.currentTimeMillis()));
        if (ChargeContentModelExtKt.isPaidToWatchEnabled(LIZIZ().getPublishModel().getChargeInfo())) {
            LIZIZ().getPublishModel().setChargeInfo(null);
        }
        LIZIZ().getPublishModel().setFromShortCutPublish(true);
        if (((Boolean) BottomToQuickPublishOpt.LIZ.getValue()).booleanValue()) {
            C0TC6.LIZ("发布页发布日常时，权限值赋值代码迁移");
            C0TAR c0tarPublishService = C763150Tpu.LIZIZ.publishService();
            if (c0tarPublishService != null) {
                c0tarPublishService.LIZ(LIZIZ());
            }
        } else {
            if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen()) {
                LIZIZ().getQuickStoryModel().setPermissionRefactor(1);
                LIZIZ().getQuickStoryModel().setDownloadType("3");
                LIZIZ().getQuickStoryModel().setItemShare(ProfileManager.VERSION);
                LIZIZ().getQuickStoryModel().setItemDuet(ProfileManager.VERSION);
            } else {
                LIZIZ().getQuickStoryModel().setPermissionRefactor(0);
            }
            if (!C0TEN.LJIIZILJ(LIZIZ())) {
                C748930TJg.LJIIJJI(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.QUICK_STORY_PUBLISH, LIZIZ().getCreationId(), C535410KsS.LIZIZ()), LIZIZ().getQuickStoryModel());
            }
            C748930TJg.LJIIJ(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.QUICK_STORY_PUBLISH_ATTACH, LIZIZ().getCreationId(), C535410KsS.LIZIZ()), LIZIZ().getEditPermissionModel());
            if (!AssembleAdvancedSettingsWhenPublish.LIZ()) {
                EditPermissionModel editPermissionModel = LIZIZ().getEditPermissionModel();
                if (editPermissionModel != null) {
                    editPermissionModel.setDownloadType("3");
                }
                EditPermissionModel editPermissionModel2 = LIZIZ().getEditPermissionModel();
                if (editPermissionModel2 != null) {
                    editPermissionModel2.setShareToDailyType(ProfileManager.VERSION);
                }
                EditPermissionModel editPermissionModel3 = LIZIZ().getEditPermissionModel();
                if (editPermissionModel3 != null) {
                    editPermissionModel3.setDuetType(ProfileManager.VERSION);
                }
            }
            LIZIZ().getPublishModel().setFromShortCutPublish(true);
            QuickStoryModel quickStoryModel = LIZIZ().getQuickStoryModel();
            if (quickStoryModel != null) {
                quickStoryModel.set24Story(Boolean.TRUE);
            }
            QuickStoryModel quickStoryModel2 = LIZIZ().getQuickStoryModel();
            if (quickStoryModel2 != null) {
                quickStoryModel2.setNewStoryPublishFrom("video_post_page_bottom");
            }
            QuickStoryModel quickStoryModel3 = LIZIZ().getQuickStoryModel();
            if (quickStoryModel3 != null) {
                quickStoryModel3.setFriendPanel(1);
            }
            if (C0TEN.LJIIZILJ(LIZIZ())) {
                PublishData publishDataLIZIZ = LIZIZ();
                EditPermissionModel editPermissionModel4 = publishDataLIZIZ.getEditPermissionModel();
                C1FTD c1ftd = new C1FTD(AwemePermissionModifierTag.QUICK_STORY_PUBLISH, LIZIZ().getCreationId(), null);
                Integer numLJFF = C748930TJg.LJFF(new C745360T5n(AwemePermissionDependScene.QUICK_PUBLISH, LIZIZ().getCreationId()), publishDataLIZIZ.getQuickStoryModel());
                if (numLJFF != null) {
                    iLIZ = numLJFF.intValue();
                } else {
                    iLIZ = C0TSO.LIZ(false);
                }
                C748930TJg.LJIIJ(iLIZ, c1ftd, editPermissionModel4);
                QuickStoryModel quickStoryModel4 = LIZIZ().getQuickStoryModel();
                if (quickStoryModel4 != null) {
                    quickStoryModel4.setFriendPanel(1);
                }
            }
            AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.STORY_PUBLISH_CHECK;
            C745360T5n c745360T5n = new C745360T5n(awemePermissionDependScene, LIZIZ().getCreationId());
            Lazy lazy = StoryPublishPermissionChecker.LIZ;
            String creationId = LIZIZ().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            StoryPublishPermissionChecker.LIZJ(C748930TJg.LJ(c745360T5n, LIZIZ().getEditPermissionModel()), C748930TJg.LJ(c745360T5n, LIZIZ().getEditPermissionModel()), creationId, C748930TJg.LIZJ(new C745360T5n(awemePermissionDependScene, LIZIZ().getCreationId()), LIZIZ().getQuickStoryModel()));
            if (C0TEN.LJIIZILJ(LIZIZ())) {
                EditPermissionModel editPermissionModel5 = LIZIZ().getEditPermissionModel();
                C745360T5n c745360T5n2 = new C745360T5n(AwemePermissionDependScene.QUICK_PUBLISH, LIZIZ().getCreationId());
                Lazy lazy2 = PublishPrivacyParamsOpt.LIZ;
                if (PublishPrivacyParamsOpt.LIZ(LIZIZ().getMobData().getEditReportModel().getShootWay())) {
                    permissionWrapper = new PermissionWrapper(C748930TJg.LJ(c745360T5n2, editPermissionModel5), C748930TJg.LIZIZ(c745360T5n2, editPermissionModel5), editPermissionModel5.getAllowRecommend(), C748930TJg.LIZLLL(c745360T5n2, editPermissionModel5), false, 0, C748930TJg.LIZ(c745360T5n2, editPermissionModel5));
                } else {
                    Integer numLJFF2 = C748930TJg.LJFF(c745360T5n2, LIZIZ().getQuickStoryModel());
                    if (numLJFF2 != null) {
                        iLJ = numLJFF2.intValue();
                    } else {
                        iLJ = C748930TJg.LJ(c745360T5n2, editPermissionModel5);
                    }
                    permissionWrapper = new PermissionWrapper(iLJ, C748930TJg.LIZIZ(c745360T5n2, editPermissionModel5), editPermissionModel5.getAllowRecommend(), C748930TJg.LIZLLL(c745360T5n2, editPermissionModel5), false, 0, C748930TJg.LIZJ(c745360T5n2, LIZIZ().getQuickStoryModel()));
                }
                C0TAR c0tarPublishService2 = C763150Tpu.LIZIZ.publishService();
                if (c0tarPublishService2 != null) {
                    c0tarPublishService2.LIZIZ(permissionWrapper);
                }
            }
            C747830TFa.LIZIZ(LIZIZ().getEditPermissionModel(), LIZIZ().getCreationId());
        }
        C0TC6.LIZ("BottomBarPublishStrategy#publish dealQuickPublish");
        C0TAR c0tarPublishService3 = C763150Tpu.LIZIZ.publishService();
        if (c0tarPublishService3 != null) {
            c0tarPublishService3.LJ(C718210Rzc.LIZ(LIZIZ()), new InterfaceC746600TAh() { // from class: X.0TC4
                @Override // X.InterfaceC746600TAh
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.InterfaceC746600TAh
                public final void start() {
                    AVPerformance.a.step("tool_performance_click_to_publish", "prepareGoPublish");
                }

                @Override // X.InterfaceC746600TAh
                public final void LIZ() {
                    FragmentActivity fragmentActivity;
                    Intent intent = new Intent();
                    BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ.LIZIZ());
                    Intrinsics.checkNotNull(baseShortVideoContextLIZ, "null cannot be cast to non-null type android.os.Parcelable");
                    intent.putExtra("extra_infini_publish_args", baseShortVideoContextLIZ);
                    C0TC6.LIZ("BottomBarPublishStrategy#publish infiniQuickPublish");
                    this.LIZ.LIZ("infini_quick_publich");
                    Activity activityLIZ2 = C0TC1.LIZ(this.LIZ);
                    if (activityLIZ2 instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) activityLIZ2;
                    } else {
                        fragmentActivity = null;
                    }
                    QuickStoryPublishManager.LIZ(fragmentActivity, intent, IAVPublishService.QuickPublishFrom.PUBLISH_PAGE, "video_post_page");
                    AVPerformance.a.step("tool_performance_click_to_publish", "shortCutPublish");
                    C0TDG.LIZ();
                }
            });
        }
        if (CreationModelExperiment.LIZ()) {
            C761880Tnr.LIZ().LIZIZ(LIZIZ().getCreationId());
        }
        InterfaceC747030TBy interfaceC747030TByLIZJ2 = LIZJ();
        if (interfaceC747030TByLIZJ2 != null) {
            interfaceC747030TByLIZJ2.dv();
        }
        return true;
    }

    public final void LIZ(String str) {
        InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZLLL("publish", str, LIZIZ().getMobData().getEditReportModel().getShootWay());
        }
    }

    public BottomBarPublishStrategy(C747290TCy param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.b = C680170QfM.LIZ(param.LIZIZ, PublishPageParams.class);
        this.c = C680170QfM.LIZIZ(param.LIZIZ, InterfaceC747030TBy.class);
        this.d = C680170QfM.LIZIZ(param.LIZIZ, C0TC3.class);
        this.e = C680170QfM.LIZIZ(param.LIZIZ, C0TMB.class);
        this.f = C680170QfM.LIZ(param.LIZIZ, LoginManager.class);
        this.g = C680170QfM.LIZIZ(param.LIZIZ, DraftAndPublishApi.class);
        this.h = new C0TF3("BottomBarPublishStrategy");
    }
}
