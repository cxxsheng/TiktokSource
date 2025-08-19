package com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar;

import X.C0T4D;
import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0T62;
import X.C0TCF;
import X.C0TCU;
import X.C0TD2;
import X.C0TEN;
import X.C0TJZ;
import X.C0TKL;
import X.C0TMB;
import X.C1258204pN;
import X.C1395560mJL;
import X.C1DRD;
import X.C1IBU;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C672990QLe;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C717890Rz6;
import X.C718210Rzc;
import X.C739390Ssg;
import X.C745360T5n;
import X.C748930TJg;
import X.C756630TfO;
import X.C758940Tj7;
import X.C759820TkX;
import X.C761880Tnr;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC746230T8w;
import X.InterfaceC746870TBi;
import X.InterfaceC748880TJb;
import X.InterfaceC748890TJc;
import X.InterfaceC748900TJd;
import X.InterfaceC758950Tj8;
import Y.ACListenerS545S0100000_18;
import Y.AObjectS288S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageChanges;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.ExitPublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class ActionBarComponent extends UISlotComponent<C0T62, ActionBarScene, C1395560mJL, C1258204pN> implements C0T62, InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC758950Tj8 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12591t;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final PublishData f12592m;
    public final boolean n;
    public final Function0<C1395560mJL> o;
    public final Function0<C1258204pN> p;
    public final String q;
    public final C694510R5y<Unit> r;
    public final int s;

    @Override // X.C0T62
    public final int TJ0() {
        return this.s;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1395560mJL> getDefaultStates() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.q;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1258204pN> getSceneActions() {
        return this.p;
    }

    @Override // X.C0T62
    public final C694510R5y qY0() {
        return this.r;
    }

    public final C759820TkX A0() {
        return (C759820TkX) this.c.getValue(this, f12591t[1]);
    }

    public final void u0() {
        this.r.LJI(Unit.INSTANCE);
        A0().LIZ(false);
    }

    public final InterfaceC748890TJc x0() {
        return (InterfaceC748890TJc) this.k.getValue(this, f12591t[9]);
    }

    public final DraftAndPublishApi z0() {
        return (DraftAndPublishApi) this.g.getValue(this, f12591t[5]);
    }

    public static void t0() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
        } else {
            callScope.getCallResult();
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((C758940Tj7) this.d.getValue(this, f12591t[2])).LIZJ(this);
    }

    public final void D0() {
        if (C0T4D.LIZ()) {
            C0TD2 c0td2 = (C0TD2) this.l.getValue(this, f12591t[11]);
            if (c0td2 != null) {
                c0td2.bU0(QuickStoryPublishScene.PUBLISH_BOTTOM_BAR);
                return;
            }
            return;
        }
        DraftAndPublishApi draftAndPublishApiZ0 = z0();
        if (draftAndPublishApiZ0 == null) {
            return;
        }
        draftAndPublishApiZ0.xj0(DraftAndPublishApi.PublishFrom.BOTTOM_BAR_FRIENDS_DAILY);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        LiveState liveStateI01;
        super.onCreate();
        A0().LJI = new C0TCU() { // from class: X.0TJY
            @Override // X.C0TCU
            public final boolean onBackPressed() throws UnsupportedBranchException {
                this.LIZ.B0();
                return true;
            }
        };
        C680160QfL c680160QfL = this.e;
        KProperty<?>[] kPropertyArr = f12591t;
        C0TMB c0tmb = (C0TMB) c680160QfL.getValue(this, kPropertyArr[3]);
        if (c0tmb != null && (liveStateI01 = c0tmb.i01()) != null) {
            liveStateI01.observe(this, new AObjectS288S0100000_18(this, 0));
        }
        ((C758940Tj7) this.d.getValue(this, kPropertyArr[2])).LIZ(this);
        whenReady(this, InterfaceC746870TBi.class, new ALambdaS902S0100000_18(this, 210));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ActionBarComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ActionBarComponent.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ActionBarComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ActionBarComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ActionBarComponent.class, "reeditVideoDownloadApi", "getReeditVideoDownloadApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reeditmediadownload/ReeditVideoDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ActionBarComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ActionBarComponent.class, "reeditApi", "getReeditApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reedit/ReeditApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ActionBarComponent.class, "otherLogicApi", "getOtherLogicApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/otherlogic/OtherLogicApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ActionBarComponent.class, "dataPrefetchApi", "getDataPrefetchApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/dataprefetch/DataPrefetchApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ActionBarComponent.class, "baseCoverApi", "getBaseCoverApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/cover/BaseCoverApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ActionBarComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/config/PublishOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ActionBarComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        f12591t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void B0() throws UnsupportedBranchException {
        InterfaceC746230T8w interfaceC746230T8w;
        EditAwemeModel editAwemeModelLJIIIIZZ;
        ReeditData reeditData;
        if (this.f12592m.getBusinessType().LIZIZ) {
            ExitPublishHelper.LIZ(this.a);
            CreativeMonitorExperiment.LJII("edit_again_back", new ALambdaS902S0100000_18(this, 211));
            ReeditData reeditData2 = this.f12592m.getReeditData();
            if (reeditData2 == null || (editAwemeModelLJIIIIZZ = C0TEN.LJIIIIZZ(reeditData2)) == null || !editAwemeModelLJIIIIZZ.isContentChanged(C718210Rzc.LIZ(this.f12592m)) || ((reeditData = this.f12592m.getReeditData()) != null && reeditData.j)) {
                u0();
                return;
            }
            Activity activityLJ = C2274291DtI.LJ(this);
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = C2274291DtI.LJ(this).getString(R.string.__res_0x7f1129c2);
            c1drd.LIZ(C2274291DtI.LJ(this).getString(R.string.__res_0x7f1129c0), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarComponent$onReeditBackClick$2$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CreativeMonitorExperiment.LJII("select_edit_again_back_popup", new ALambdaS902S0100000_18(this.a, 212));
                    this.a.u0();
                }
            });
            c1drd.LIZIZ(C2274291DtI.LJ(this).getString(R.string.__res_0x7f1129c6), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarComponent$onReeditBackClick$2$2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CreativeMonitorExperiment.LJII("select_edit_again_back_popup", new ALambdaS902S0100000_18(this.a, 213));
                    dialogInterface.dismiss();
                }
            });
            CreativeStyleDialogFactory.LIZ(activityLJ, 1810, c1drd).show();
            CreativeMonitorExperiment.LJII("edit_again_back_popup_show", new ALambdaS902S0100000_18(this, 214));
            return;
        }
        C680160QfL c680160QfL = this.i;
        KProperty<?>[] kPropertyArr = f12591t;
        InterfaceC746230T8w interfaceC746230T8w2 = (InterfaceC746230T8w) c680160QfL.getValue(this, kPropertyArr[7]);
        if (interfaceC746230T8w2 != null) {
            interfaceC746230T8w2.wS0("enter_video_edit_page");
        }
        if (this.f12592m.getFromData().isFromDraft()) {
            PublishData publishData = this.f12592m;
            if (!(publishData instanceof EditModelPublishData)) {
                if (publishData instanceof CreationDataPublishData) {
                    CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                    if (!CreationReviewerExtKt.LLLLZLLIL(creationData) && !CreationReviewerExtKt.LLJLILLLLZIIL(creationData)) {
                        PublishData publishData2 = this.f12592m;
                        C0T4E businessType = publishData2.getBusinessType();
                        if (businessType instanceof C0T52) {
                            publishData2.getBusinessType().getClass();
                            s0();
                            return;
                        } else if (businessType instanceof C0T4G) {
                            publishData2.getBusinessType().getClass();
                            s0();
                            return;
                        } else {
                            if (businessType instanceof C0T53) {
                                publishData2.getBusinessType().getClass();
                                s0();
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (CreationReviewerExtKt.LJZ(creationData) || ((interfaceC746230T8w = (InterfaceC746230T8w) this.i.getValue(this, kPropertyArr[7])) != null && interfaceC746230T8w.RE())) {
                        Context contextLJFF = C2274291DtI.LJFF(this);
                        C1DRD c1drd2 = new C1DRD();
                        c1drd2.LIZ.LIZIZ = C739390Ssg.LIZJ(R.string.__res_0x7f116396);
                        c1drd2.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f116395), new ACListenerS545S0100000_18(this, 8));
                        c1drd2.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f116394), new ACListenerS545S0100000_18(this, 9));
                        c1drd2.LIZ.LJIIZILJ = false;
                        CreativeStyleDialogFactory.LIZ(contextLJFF, 1815, c1drd2).show();
                        return;
                    }
                    u0();
                    return;
                }
                throw new IllegalStateException();
            }
            ((EditModelPublishData) publishData).getEditModel();
            throw new UnsupportedBranchException();
        }
        PublishData publishData3 = this.f12592m;
        if (!(publishData3 instanceof EditModelPublishData)) {
            if (publishData3 instanceof CreationDataPublishData) {
                CreationData creationData2 = ((CreationDataPublishData) publishData3).getCreationData();
                if (CreationReviewerExtKt.i(creationData2) && CreationReviewerExtKt.LJZ(creationData2) && !CreationReviewerExtKt.LLJLILLLLZIIL(creationData2)) {
                    Context contextLJFF2 = C2274291DtI.LJFF(this);
                    C1DRD c1drd3 = new C1DRD();
                    c1drd3.LIZ.LIZIZ = C739390Ssg.LIZJ(R.string.__res_0x7f118408);
                    c1drd3.LIZ.LIZ = C739390Ssg.LIZJ(R.string.__res_0x7f118407);
                    c1drd3.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f111e60), new ACListenerS545S0100000_18(this, 10));
                    c1drd3.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f110cca), null);
                    c1drd3.LIZ.LJIIZILJ = false;
                    CreativeStyleDialogFactory.LIZ(contextLJFF2, 1815, c1drd3).show();
                    return;
                }
                s0();
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData3).getEditModel();
        throw new UnsupportedBranchException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v82, types: [X.0TJa] */
    /* JADX WARN: Type inference failed for: r0v83, types: [X.0TCD] */
    public final void s0() {
        DefaultSelectStickerPoi defaultSelectStickerPoi;
        InfiniPackData infiniPackDataLIZLLL;
        int allowDownloadSetting;
        ImageAlbumData imageAlbumData;
        List<InfiniPackData> packData;
        List listLIZJ;
        C0TKL c0tkl;
        ShareContext shareContext;
        CreativeMonitorExperiment.LJ("back_to_edit");
        DraftAndPublishApi draftAndPublishApiZ0 = z0();
        if (draftAndPublishApiZ0 != 0) {
            draftAndPublishApiZ0.U81(new C0TCF() { // from class: X.0TCD
                @Override // X.C0TCF
                public final boolean intercept() {
                    PublishModel publishModel;
                    C0TF3 c0tf3 = PrePublishHelper.LIZ;
                    PublishTask prestartPublishTask = PublishScheduler.getPrestartPublishTask();
                    if (prestartPublishTask != null && (publishModel = prestartPublishTask.a) != null && publishModel.isEditPrePublish()) {
                        return true;
                    }
                    return false;
                }
            });
        }
        C0TJZ c0tjz = (C0TJZ) this.j.getValue(this, f12591t[8]);
        if (c0tjz != 0) {
            c0tjz.e90(new InterfaceC748880TJb() { // from class: X.0TJa
                @Override // X.InterfaceC748880TJb
                public final void intercept() {
                }
            });
        }
        C2268221DjV.LIZ().getPoiService().LIZIZ();
        ExitPublishHelper.LIZ(this.a);
        this.r.LJI(Unit.INSTANCE);
        C759820TkX c759820TkXA0 = A0();
        Intent intent = new Intent();
        CompileProbeResult compileProbeResult = null;
        if (CreationModelExperiment.LIZ()) {
            PublishData publishData = this.f12592m;
            if (!(publishData instanceof EditModelPublishData)) {
                if (publishData instanceof CreationDataPublishData) {
                    CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                    intent.putExtra("creation_model_creation_id", this.f12592m.getCreationId());
                    C761880Tnr.LIZ().LIZ(this.f12592m.getCreationId(), C672990QLe.LIZ).LIZIZ(CreationData.class, creationData);
                    C761880Tnr.LIZ().LIZ(this.f12592m.getCreationId(), C717890Rz6.LIZ).LIZIZ(CreationData.class, creationData);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                ((EditModelPublishData) publishData).getEditModel();
                throw new UnsupportedBranchException();
            }
        } else {
            ObjectContainer diContainer = this.a;
            Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            Object objLJII = diContainer.LJII(null, PublishPageParams.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
            PublishData publishData2 = ((PublishPageParams) objLJII).a;
            com.ss.ugc.aweme.creative.PublishModel publishModel = publishData2.getPublishModel();
            EditPermissionModel editPermissionModel = publishData2.getEditPermissionModel();
            AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.PUBLISH_PAGE_CHANGE_COLLECT;
            int iLJ = C748930TJg.LJ(new C745360T5n(awemePermissionDependScene, publishData2.getCreationId()), editPermissionModel);
            POIModel poiModel = publishData2.getPositionData().getPoiModel();
            List<AVChallenge> challengeList = publishData2.getEditChallengeModel().getChallengeList();
            boolean z = publishData2 instanceof EditModelPublishData;
            if (z) {
                defaultSelectStickerPoi = ((EditModelPublishData) publishData2).getEditModel().defaultSelectStickerPoi;
                ((EditModelPublishData) publishData2).getEditModel();
                infiniPackDataLIZLLL = null;
            } else if (publishData2 instanceof CreationDataPublishData) {
                defaultSelectStickerPoi = ((CreationDataPublishData) publishData2).getCreationData().getPoiExtraModel().getDefaultSelectStickerPoi();
                if (publishData2 instanceof CreationDataPublishData) {
                    infiniPackDataLIZLLL = CoverExtKt.LIZLLL(((CreationDataPublishData) publishData2).getCreationData());
                } else {
                    throw new IllegalStateException();
                }
            } else {
                throw new IllegalStateException();
            }
            StickerChallenge stickerChallenge = publishData2.getEditChallengeModel().getStickerChallenge();
            if (z) {
                compileProbeResult = ((EditModelPublishData) publishData2).getEditModel().compileProbeResult;
            } else if (publishData2 instanceof CreationDataPublishData) {
                ((CreationDataPublishData) publishData2).getCreationData();
            } else {
                throw new IllegalStateException();
            }
            PublishExternalModel publishExternalModel = C718210Rzc.LIZ(publishData2).publishExternalModel;
            NearbyModel nearbyModel = C718210Rzc.LIZ(publishData2).nearbyModel;
            int commentSetting = publishData2.getEditPermissionModel().getCommentSetting();
            int danType = publishData2.getEditPermissionModel().getDanType();
            CommerceModel commerceModel = C718210Rzc.LIZ(publishData2).getCommerceModel();
            if (publishData2.getEditPermissionModel().getDownloadType() == null) {
                allowDownloadSetting = publishData2.getEditPermissionModel().getAllowDownloadSetting();
            } else if (Intrinsics.areEqual("0", publishData2.getEditPermissionModel().getDownloadType())) {
                allowDownloadSetting = 0;
            } else {
                allowDownloadSetting = 3;
            }
            List listLIZIZ = C748930TJg.LIZIZ(new C745360T5n(awemePermissionDependScene, publishData2.getCreationId()), publishData2.getEditPermissionModel());
            List listLIZLLL = C748930TJg.LIZLLL(new C745360T5n(awemePermissionDependScene, publishData2.getCreationId()), publishData2.getEditPermissionModel());
            int allowRecommend = publishData2.getEditPermissionModel().getAllowRecommend();
            if (z) {
                imageAlbumData = ((EditModelPublishData) publishData2).getEditModel().getImageAlbumData();
            } else if (publishData2 instanceof CreationDataPublishData) {
                ((CreationDataPublishData) publishData2).getCreationData();
                imageAlbumData = null;
            } else {
                throw new IllegalStateException();
            }
            MainBusinessContext mainBusinessContextLJIIJ = C0TEN.LJIIJ(publishData2);
            boolean shouldHideInMyWorks = publishData2.getEditPermissionModel().getShouldHideInMyWorks();
            String duetType = publishData2.getEditPermissionModel().getDuetType();
            int commentPermissionStatus = publishData2.getEditPermissionModel().getCommentPermissionStatus();
            String shareToDailyType = publishData2.getEditPermissionModel().getShareToDailyType();
            AnchorNoteModel anchorNoteModelLJ = C0TEN.LJ(publishData2);
            boolean zIsCoverImageEdited = publishData2.getPublishModel().isCoverImageEdited();
            if (z) {
                ((EditModelPublishData) publishData2).getEditModel();
                packData = new ArrayList<>();
            } else if (publishData2 instanceof CreationDataPublishData) {
                packData = ((CreationDataPublishData) publishData2).getCreationData().getEditorData().getPackData();
            } else {
                throw new IllegalStateException();
            }
            EditShareModel shareModel = publishData2.getShareModel();
            OpenPlatformMicroAppExtraInfo microAppExtraInfo = publishData2.getMicroAppData().getMicroAppExtraInfo();
            if (!z) {
                if (publishData2 instanceof CreationDataPublishData) {
                    CreationDataPublishData creationDataPublishData = (CreationDataPublishData) publishData2;
                    AVMusic music = creationDataPublishData.getCreationData().getEditorData().getAudioData().getMusic();
                    Creation composerData = publishData2.getComposerData();
                    Integer numLJFF = C748930TJg.LJFF(new C745360T5n(awemePermissionDependScene, publishData2.getCreationId()), publishData2.getQuickStoryModel());
                    Lazy lazy = PublishPrivacyParamsOpt.LIZ;
                    if (PublishPrivacyParamsOpt.LIZ(publishData2.getMobData().getEditReportModel().getShootWay())) {
                        listLIZJ = C748930TJg.LIZ(new C745360T5n(awemePermissionDependScene, publishData2.getCreationId()), publishData2.getEditPermissionModel());
                    } else {
                        listLIZJ = C748930TJg.LIZJ(new C745360T5n(awemePermissionDependScene, publishData2.getCreationId()), publishData2.getQuickStoryModel());
                    }
                    intent.putExtra("extra_publish_data_changes", new PublishPageChanges(publishModel, poiModel, defaultSelectStickerPoi, infiniPackDataLIZLLL, challengeList, stickerChallenge, compileProbeResult, publishExternalModel, nearbyModel, Integer.valueOf(iLJ), commerceModel, Integer.valueOf(commentSetting), Integer.valueOf(allowDownloadSetting), listLIZIZ, listLIZLLL, Integer.valueOf(allowRecommend), imageAlbumData, mainBusinessContextLJIIJ, Boolean.valueOf(shouldHideInMyWorks), duetType, Integer.valueOf(commentPermissionStatus), shareToDailyType, Integer.valueOf(danType), anchorNoteModelLJ, Boolean.valueOf(zIsCoverImageEdited), packData, shareModel, microAppExtraInfo, music, composerData, numLJFF, listLIZJ, creationDataPublishData.getCreationData().getEditReportModel().getVideoQualityParams(), MapsKt__MapsKt.toMap(creationDataPublishData.getCreationData().getEditReportModel().getVegaAnchorTrackInfo())));
                } else {
                    throw new IllegalStateException();
                }
            } else {
                ((EditModelPublishData) publishData2).getEditModel();
                throw new UnsupportedBranchException();
            }
        }
        c759820TkXA0.LIZIZ(true, intent, 0);
        PublishData publishData3 = this.f12592m;
        AnchorStage anchorStage = AnchorStage.START_EDIT;
        if (publishData3 instanceof EditModelPublishData) {
            VideoPublishEditModel editModel = ((EditModelPublishData) publishData3).getEditModel();
            c0tkl = new C0TKL(editModel.getStickers(), editModel.contributionHotSpot, null, null);
        } else if (publishData3 instanceof CreationDataPublishData) {
            CreationData creationData2 = ((CreationDataPublishData) publishData3).getCreationData();
            c0tkl = new C0TKL(CreationReviewerExtKt.LJJJLL(creationData2), creationData2.getHotSpotModel().getContributionHotSpot(), null, null);
        } else {
            throw new IllegalStateException();
        }
        C0TEN.LIZ(publishData3, anchorStage, "lose", c0tkl);
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(this.f12592m.getCreationId(), this.f12592m.getMobData().getEditReportModel().getEnterFrom(), this.f12592m.getMobData().getEditReportModel().getShootWay(), this.f12592m.getCommerceModel(), this.f12592m.getMicroAppData().getMicroAppModel(), this.f12592m.getPositionData().getPoiModel(), this.f12592m.getMobData().getEditReportModel().getNonCommerceAnchor(), "back_edit");
        C2268221DjV.LIZ().LJIIZILJ().LJJIII(BrightnessKt.LJFF(C2274291DtI.LJ(this)), C0TEN.LIZJ(this.f12592m), null, null, "image_publish");
        MainBusinessContext mainBusinessContextLJIIJ2 = C0TEN.LJIIJ(this.f12592m);
        if (mainBusinessContextLJIIJ2 != null && (shareContext = mainBusinessContextLJIIJ2.getShareContext()) != null && ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(shareContext) && shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_PUBLISH) {
            ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(C2274291DtI.LJ(this), shareContext);
        }
    }

    @Override // X.InterfaceC758950Tj8
    public final void LJII(int i) {
        setState(AFLambdaS375S0000000_18.get$arr$(101));
    }

    @Override // X.InterfaceC758950Tj8
    public final void onKeyboardShow(int i) {
        setState(AFLambdaS375S0000000_18.get$arr$(102));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionBarComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.b = c680150QfKLIZ;
        this.c = C680170QfM.LIZ(diContainer, C759820TkX.class);
        this.d = C680170QfM.LIZ(diContainer, C758940Tj7.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC748900TJd.class);
        this.g = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.h = C680170QfM.LIZIZ(diContainer, ReeditApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC746230T8w.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0TJZ.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC748890TJc.class);
        C680170QfM.LIZIZ(diContainer, C1IBU.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        boolean z = false;
        PublishData publishData = ((PublishPageParams) c680150QfKLIZ.getValue(this, f12591t[0])).a;
        this.f12592m = publishData;
        ReeditData reeditData = publishData.getReeditData();
        if ((reeditData == null || !reeditData.j) && !Intrinsics.areEqual(publishData.getMobData().getEditReportModel().getEnterMethod(), "re_edit") && !Intrinsics.areEqual(publishData.getMobData().getEditReportModel().getEnterMethod(), "re_edit_after_delete") && !Intrinsics.areEqual(publishData.getMobData().getEditReportModel().getEnterMethod(), "click_draft_push") && !publishData.getFromData().isFromCrash() && publishData.getFromData().isFromDraft()) {
            z = true;
        }
        this.n = z;
        this.o = new ALambdaS849S0100000_18(this, 162);
        this.p = new ALambdaS849S0100000_18(this, 163);
        this.q = "ActionBarComponent";
        this.r = new C694510R5y<>();
        this.s = C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.uikit_default_title_bar_height);
    }
}
