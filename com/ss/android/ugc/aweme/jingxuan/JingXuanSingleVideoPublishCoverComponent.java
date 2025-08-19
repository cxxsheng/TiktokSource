package com.ss.android.ugc.aweme.jingxuan;

import X.AbstractC758270Ti2;
import X.C0T54;
import X.C0TEI;
import X.C0TEN;
import X.C0TMB;
import X.C1251104oE;
import X.C1898770zOy;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C545560LLb;
import X.C680150QfK;
import X.C680160QfL;
import X.C717980RzF;
import X.C717990RzG;
import X.C758230Thy;
import X.C758240Thz;
import X.C758310Ti6;
import X.C758340Ti9;
import X.C758380TiD;
import X.C758540TiT;
import X.C758570TiW;
import X.C758940Tj7;
import X.C759010TjE;
import X.C759580Tk9;
import X.C759820TkX;
import X.C760110Tl0;
import X.C764000TrH;
import X.HandlerC276560Alv;
import X.InterfaceC1882870yzK;
import X.InterfaceC370560EXz;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC748370THc;
import X.InterfaceC748900TJd;
import X.InterfaceC758280Ti3;
import X.InterfaceC758870Tj0;
import X.InterfaceC759730TkO;
import X.InterfaceC759760TkR;
import X.InterfaceC760070Tkw;
import X.InterfaceC761520TnH;
import android.animation.Animator;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.jingxuan.JingXuanSingleVideoPublishCoverComponent;
import com.ss.android.ugc.aweme.property.FixDraftMidCoverLost;
import com.ss.android.ugc.aweme.property.FixSingleVideoChooseCoverRestartPublish;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.setting.LvCoverPublishExpr;
import com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishCoverProduceLimitTimeSwitch;
import com.ss.android.ugc.aweme.shortvideo.experiment.RecommendCoverAfterPrePublishExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.RecommendCoverDelayTimeExperimentV2;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.PublishTaskProgressNotify;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class JingXuanSingleVideoPublishCoverComponent extends UISlotComponent<InterfaceC760070Tkw, JingXuanVideoPublishCoverScene, C764000TrH, C1251104oE> implements InterfaceC760070Tkw, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final boolean A;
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
    public final C680160QfL f10969m;
    public boolean n;
    public int o;
    public boolean p;
    public final Function1<Long, Unit> q;
    public final InterfaceC679930Qey r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10970t;
    public C758340Ti9 u;
    public final Function0<C764000TrH> v;
    public final Function0<C1251104oE> w;
    public final String x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC748890TJc
    public final Animator CA(boolean z) {
        return null;
    }

    @Override // X.InterfaceC748890TJc
    public final void UO() {
    }

    @Override // X.InterfaceC748890TJc
    public final boolean eM() {
        return false;
    }

    @Override // X.InterfaceC748890TJc
    public final int getHeight() {
        return 0;
    }

    @Override // X.InterfaceC748890TJc
    public final void xd1(boolean z) {
    }

    @Override // X.InterfaceC748890TJc
    public final boolean GY0() {
        return this.y;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean T70() {
        return this.z;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C764000TrH> getDefaultStates() {
        return this.v;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.x;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1251104oE> getSceneActions() {
        return this.w;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean wh1() {
        return this.A;
    }

    public final C0TMB B0() {
        return (C0TMB) this.g.getValue(this, B[5]);
    }

    public final InterfaceC758870Tj0 D0() {
        return (InterfaceC758870Tj0) this.h.getValue(this, B[6]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<JingXuanVideoPublishCoverScene> getSceneInstance() {
        return AFLambdaS316S0000000_18.get$arr$(130);
    }

    public final DraftAndPublishApi t0() {
        return (DraftAndPublishApi) this.e.getValue(this, B[3]);
    }

    public final C759820TkX x0() {
        return (C759820TkX) this.c.getValue(this, B[1]);
    }

    public final PublishData z0() {
        return ((PublishPageParams) this.b.getValue(this, B[0])).a;
    }

    public final ReeditData getReeditData() {
        return ((PublishPageParams) this.b.getValue(this, B[0])).a.getReeditData();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        AbstractC758270Ti2 abstractC758270Ti2 = (AbstractC758270Ti2) this.f10970t.getValue();
        if (abstractC758270Ti2 != null) {
            abstractC758270Ti2.LIZ();
        }
        PublishTaskProgressNotify.INSTANCE.removeCompileTaskFinishListener(this.q);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (!this.p && F0()) {
            PublishTaskProgressNotify.INSTANCE.addCompileTaskFinishListener(this.q);
        }
    }

    public final void I0() throws UnsupportedBranchException {
        if (PublishSelectedCoverOptExperiment.LIZJ() && !C0TEN.LJIILLIIL(z0())) {
            PublishData publishDataZ0 = z0();
            if (!(publishDataZ0 instanceof EditModelPublishData)) {
                if (publishDataZ0 instanceof CreationDataPublishData) {
                    postState(new ALambdaS491S0200000_18(this, ((CreationDataPublishData) publishDataZ0).getCreationData(), 12));
                    return;
                }
                throw new IllegalStateException();
            }
            ((EditModelPublishData) publishDataZ0).getEditModel();
            throw new UnsupportedBranchException();
        }
    }

    public final void N0() {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            setState(new ALambdaS902S0100000_18(this, 54));
        } else {
            postState(new ALambdaS902S0100000_18(this, 55));
        }
    }

    public final CreationData T0() {
        PublishData publishDataZ0 = z0();
        if (!(publishDataZ0 instanceof EditModelPublishData)) {
            if (publishDataZ0 instanceof CreationDataPublishData) {
                return ((CreationDataPublishData) publishDataZ0).getCreationData();
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataZ0).getEditModel();
        throw new UnsupportedBranchException();
    }

    public final boolean F0() {
        CreationDataPublishData creationDataPublishData;
        CreationData creationData;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        List<InfiniClipOriginalData> originDataList;
        if (!RecommendCoverAfterPrePublishExperiment.LIZIZ()) {
            return false;
        }
        PublishData publishDataZ0 = z0();
        if (publishDataZ0 instanceof CreationDataPublishData) {
            creationDataPublishData = (CreationDataPublishData) publishDataZ0;
        } else {
            creationDataPublishData = null;
        }
        long playDuration = 0;
        if (creationDataPublishData != null && (creationData = creationDataPublishData.getCreationData()) != null && (editorData = creationData.getEditorData()) != null && (packData = editorData.getPackData()) != null) {
            for (InfiniPackData infiniPackData : packData) {
                if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null) {
                    Iterator<T> it = originDataList.iterator();
                    while (it.hasNext()) {
                        playDuration += ((InfiniClipOriginalData) it.next()).getPlayDuration();
                    }
                }
            }
        }
        if (playDuration >= RecommendCoverAfterPrePublishExperiment.LIZ().LJ()) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "reeditApi", "getReeditApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reedit/ReeditApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "titleEditorExtraApi", "getTitleEditorExtraApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditorextra/TitleEditorExtraApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "publishPrefMobApi", "getPublishPrefMobApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/publishprefmob/PublishPrefMobApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "reeditVideoDownloadApi", "getReeditVideoDownloadApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reeditmediadownload/ReeditVideoDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "reeditImagesDownloadApi", "getReeditImagesDownloadApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reeditmediadownload/ReeditImagesDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "checkPointApi", "getCheckPointApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/checkpoint/CheckPointApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(JingXuanSingleVideoPublishCoverComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void E0() {
        String str;
        int uniqueCode;
        String strLIZ;
        C759580Tk9 c759580Tk9N40;
        C759580Tk9 c759580Tk9C21;
        C0TMB c0tmbB0;
        if (!this.s) {
            C680160QfL c680160QfL = this.j;
            KProperty<?>[] kPropertyArr = B;
            InterfaceC748900TJd interfaceC748900TJd = (InterfaceC748900TJd) c680160QfL.getValue(this, kPropertyArr[8]);
            if (interfaceC748900TJd != null && !interfaceC748900TJd.L0()) {
                interfaceC748900TJd.y5(new JingXuanSingleVideoPublishCoverComponent$launchCoverEdit$1$1(this));
                interfaceC748900TJd.q7();
                return;
            } else {
                InterfaceC759730TkO interfaceC759730TkO = (InterfaceC759730TkO) this.k.getValue(this, kPropertyArr[9]);
                if (interfaceC759730TkO != null && !interfaceC759730TkO.L0()) {
                    return;
                }
            }
        }
        if (((C758940Tj7) this.d.getValue(this, B[2])).LIZIZ() && (c0tmbB0 = B0()) != null) {
            c0tmbB0.GX0(C759010TjE.LIZ);
        }
        PublishData publishDataZ0 = z0();
        if (this.z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        MapsKt__MapsJVMKt.mapOf(TuplesKt.to("first_enter", str));
        PublishMobHelper.LJII(publishDataZ0);
        this.z = true;
        CreationData creationDataT0 = T0();
        if (CreationReviewerExtKt.LLZZZIL(creationDataT0)) {
            if (CoverExtKt.LIZ(creationDataT0)) {
                C717980RzF.LIZ(C2274291DtI.LJ(this), creationDataT0, "video_post_page", RequestToken.SINGLE_VIDEO_CHOOSE_COVER.getUniqueCode());
                return;
            } else {
                C717990RzG.LIZIZ(C2274291DtI.LJ(this), creationDataT0, "video_post_page", RequestToken.SINGLE_VIDEO_CHOOSE_COVER.getUniqueCode());
                return;
            }
        }
        if (CreationReviewerExtKt.LLLLLJIL(creationDataT0)) {
            C717990RzG.LIZIZ(C2274291DtI.LJ(this), creationDataT0, "video_post_page", RequestToken.SINGLE_VIDEO_CHOOSE_COVER.getUniqueCode());
            return;
        }
        if (VideoCoverEditUsePixelTemplateAB.LIZ()) {
            uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        } else {
            uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER.getUniqueCode();
        }
        PublishModel publishModel = creationDataT0.getPublishModel();
        C0TMB c0tmbB02 = B0();
        String strLIZ2 = null;
        if (c0tmbB02 != null && (c759580Tk9C21 = c0tmbB02.C21()) != null) {
            strLIZ = c759580Tk9C21.LIZ();
        } else {
            strLIZ = null;
        }
        publishModel.setText(strLIZ);
        PublishModel publishModel2 = creationDataT0.getPublishModel();
        C0TMB c0tmbB03 = B0();
        if (c0tmbB03 != null && (c759580Tk9N40 = c0tmbB03.N40()) != null) {
            strLIZ2 = c759580Tk9N40.LIZ();
        }
        publishModel2.setTitle(strLIZ2);
        C758380TiD.LIZJ(C2274291DtI.LJFF(this), creationDataT0, uniqueCode, "normal_publish", false, VideoCoverEditUsePixelTemplateAB.LIZ(), false, 80);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws UnsupportedBranchException {
        List<InfiniPackData> list;
        ReeditData reeditData;
        UrlModel urlModel;
        UrlModel urlModel2;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        String editCoverPath;
        super.onCreate();
        x0().LJ(RequestToken.SINGLE_VIDEO_PREVIEW, new InterfaceC761520TnH() { // from class: X.0TkB
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) throws UnsupportedBranchException {
                switch (i) {
                    case 1000:
                        C711550Ros.LIZ(intent, this.LIZ.T0());
                        if (this.LIZ.z0().getBusinessType().LIZIZ) {
                            JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent = this.LIZ;
                            ReeditApi reeditApi = (ReeditApi) jingXuanSingleVideoPublishCoverComponent.f.getValue(jingXuanSingleVideoPublishCoverComponent, JingXuanSingleVideoPublishCoverComponent.B[4]);
                            if (reeditApi != null) {
                                reeditApi.Tb0(ReeditApi.ReeditFrom.PREVIEW);
                                break;
                            }
                        } else {
                            DraftAndPublishApi draftAndPublishApiT0 = this.LIZ.t0();
                            if (draftAndPublishApiT0 != null) {
                                draftAndPublishApiT0.zI(DraftAndPublishApi.PublishFrom.PREVIEW_PAGE);
                                break;
                            }
                        }
                        break;
                    case 1001:
                        this.LIZ.Q0(-1, intent);
                        break;
                    case 1002:
                        this.LIZ.P0(-1, intent);
                        break;
                    case 1003:
                        this.LIZ.Q0(-1, intent);
                        break;
                    case 1004:
                        if (this.LIZ.z0().getBusinessType().LIZIZ) {
                            JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent2 = this.LIZ;
                            ReeditApi reeditApi2 = (ReeditApi) jingXuanSingleVideoPublishCoverComponent2.f.getValue(jingXuanSingleVideoPublishCoverComponent2, JingXuanSingleVideoPublishCoverComponent.B[4]);
                            if (reeditApi2 != null) {
                                reeditApi2.Tb0(ReeditApi.ReeditFrom.PREVIEW);
                                break;
                            }
                        } else if (C0T4D.LIZ()) {
                            JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent3 = this.LIZ;
                            C0TD2 c0td2 = (C0TD2) jingXuanSingleVideoPublishCoverComponent3.f10969m.getValue(jingXuanSingleVideoPublishCoverComponent3, JingXuanSingleVideoPublishCoverComponent.B[11]);
                            if (c0td2 != null) {
                                c0td2.bU0(QuickStoryPublishScene.PREVIEW_PAGE);
                                break;
                            }
                        } else {
                            DraftAndPublishApi draftAndPublishApiT02 = this.LIZ.t0();
                            if (draftAndPublishApiT02 != null) {
                                draftAndPublishApiT02.xj0(DraftAndPublishApi.PublishFrom.PREVIEW_PAGE);
                                break;
                            }
                        }
                        break;
                    case 1006:
                        this.LIZ.O0(i, intent);
                        C0TMB c0tmbB0 = this.LIZ.B0();
                        if (c0tmbB0 != null) {
                            c0tmbB0.tM();
                        }
                        InterfaceC758870Tj0 interfaceC758870Tj0D0 = this.LIZ.D0();
                        if (interfaceC758870Tj0D0 != null) {
                            interfaceC758870Tj0D0.X10();
                            break;
                        }
                        break;
                }
            }
        });
        x0().LJ(RequestToken.SINGLE_VIDEO_CHOOSE_COVER, new InterfaceC761520TnH() { // from class: X.0TkF
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) {
                if (i == -1) {
                    this.LIZ.z0().getPublishModel().setCoverImageEdited(true);
                }
                this.LIZ.Q0(i, intent);
                C0TMB c0tmbB0 = this.LIZ.B0();
                if (c0tmbB0 != null) {
                    c0tmbB0.tM();
                }
                InterfaceC758870Tj0 interfaceC758870Tj0D0 = this.LIZ.D0();
                if (interfaceC758870Tj0D0 != null) {
                    interfaceC758870Tj0D0.X10();
                }
            }
        });
        x0().LJ(RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW, new InterfaceC761520TnH() { // from class: X.0TkG
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) throws UnsupportedBranchException {
                this.LIZ.O0(i, intent);
                C0TMB c0tmbB0 = this.LIZ.B0();
                if (c0tmbB0 != null) {
                    c0tmbB0.tM();
                }
                InterfaceC758870Tj0 interfaceC758870Tj0D0 = this.LIZ.D0();
                if (interfaceC758870Tj0D0 != null) {
                    interfaceC758870Tj0D0.X10();
                }
            }
        });
        x0().LJ(RequestToken.MIDDLE_VIDEO_CHOOSE_COVER, new InterfaceC761520TnH() { // from class: X.0TkH
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) throws UnsupportedBranchException {
                this.LIZ.P0(i, intent);
                C0TMB c0tmbB0 = this.LIZ.B0();
                if (c0tmbB0 != null) {
                    c0tmbB0.tM();
                }
                InterfaceC758870Tj0 interfaceC758870Tj0D0 = this.LIZ.D0();
                if (interfaceC758870Tj0D0 != null) {
                    interfaceC758870Tj0D0.X10();
                }
            }
        });
        AbstractC758270Ti2 abstractC758270Ti2 = (AbstractC758270Ti2) this.f10970t.getValue();
        if (abstractC758270Ti2 != null) {
            abstractC758270Ti2.LIZ = new InterfaceC758280Ti3() { // from class: X.0TiP
                @Override // X.InterfaceC758280Ti3
                public final void failed(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                }

                @Override // X.InterfaceC758280Ti3
                public final void start(String uuid) {
                    Intrinsics.checkNotNullParameter(uuid, "uuid");
                }

                @Override // X.InterfaceC758280Ti3
                public final void onComplete() {
                    InfiniPackData infiniPackData;
                    if (!this.LIZ.F0()) {
                        this.LIZ.q.invoke(Long.valueOf(((Number) RecommendCoverDelayTimeExperimentV2.LIZ.getValue()).longValue()));
                    }
                    CreationData creationDataT0 = this.LIZ.T0();
                    JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent = this.LIZ;
                    InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationDataT0);
                    if (infiniPackDataLIZLLL != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataT0.getEditorData().getPackData())) != null && (!Intrinsics.areEqual(infiniPackData.getUuid(), infiniPackDataLIZLLL.getUuid()) || !Intrinsics.areEqual(infiniPackData.getCoverUrl(), infiniPackDataLIZLLL.getCoverUrl()))) {
                        jingXuanSingleVideoPublishCoverComponent.U0(CoverExtKt.LJIIIZ(infiniPackData), infiniPackDataLIZLLL, infiniPackData.getUuid(), false, null, null);
                    }
                    JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent2 = this.LIZ;
                    InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) jingXuanSingleVideoPublishCoverComponent2.i.getValue(jingXuanSingleVideoPublishCoverComponent2, JingXuanSingleVideoPublishCoverComponent.B[7]);
                    if (interfaceC748370THc != null) {
                        interfaceC748370THc.VL();
                    }
                    this.LIZ.y = true;
                }

                @Override // X.InterfaceC758280Ti3
                public final void LIZ(String coverPath) {
                    Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                    this.LIZ.T0().getPublishModel().setCoverImagePath(coverPath);
                }

                @Override // X.InterfaceC758280Ti3
                public final void LIZIZ(String uuid, String coverPath, boolean z) {
                    SlideImageTemplateModel slideImageTemplateModel;
                    Intrinsics.checkNotNullParameter(uuid, "uuid");
                    Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                    JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent = this.LIZ;
                    jingXuanSingleVideoPublishCoverComponent.y = true;
                    CreationData creationDataT0 = jingXuanSingleVideoPublishCoverComponent.T0();
                    JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent2 = this.LIZ;
                    Iterator<InfiniPackData> it = creationDataT0.getEditorData().getPackData().iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (TextUtils.equals(it.next().getUuid(), uuid)) {
                            if (i == 0) {
                                InfiniPackData infiniPackData = creationDataT0.getEditorData().getPackData().get(i);
                                infiniPackData.setCoverUrl(coverPath);
                                if (InfiniPackDataReviewerExtKt.LJIJJ(infiniPackData)) {
                                    InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                                    if (editPageEffectData != null && (slideImageTemplateModel = editPageEffectData.getSlideImageTemplateModel()) != null) {
                                        slideImageTemplateModel.setPreviewPath(coverPath);
                                    }
                                    C757550Tgs.LIZ();
                                }
                                infiniPackData.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(z);
                                jingXuanSingleVideoPublishCoverComponent2.N0();
                                return;
                            }
                            return;
                        }
                        i++;
                    }
                }
            };
        }
        if (C0T54.LJ(z0()) && (nleCoverEditDraftModel = z0().getPublishModel().getNleCoverEditDraftModel()) != null && C758310Ti6.LIZ(nleCoverEditDraftModel)) {
            PublishModel publishModel = z0().getPublishModel();
            NleCoverEditDraftModel nleCoverEditDraftModel2 = z0().getPublishModel().getNleCoverEditDraftModel();
            if (nleCoverEditDraftModel2 != null) {
                editCoverPath = nleCoverEditDraftModel2.getEditCoverPath();
            } else {
                editCoverPath = null;
            }
            publishModel.setCoverImagePath(editCoverPath);
        }
        if (z0().getBusinessType().LIZIZ) {
            ReeditData reeditData2 = getReeditData();
            if (reeditData2 != null && (urlModel2 = reeditData2.b) != null) {
                setState(new ALambdaS902S0100000_18(urlModel2, 56));
            }
            InterfaceC759730TkO interfaceC759730TkO = (InterfaceC759730TkO) this.k.getValue(this, B[9]);
            if (interfaceC759730TkO != null) {
                interfaceC759730TkO.zS0(new InterfaceC370560EXz() { // from class: com.ss.android.ugc.aweme.jingxuan.JingXuanSingleVideoPublishCoverComponent$initImageCoverWhenReedit$1
                    @Override // X.InterfaceC370560EXz
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC370560EXz
                    public final void LIZJ(List<String> pathList) {
                        Intrinsics.checkNotNullParameter(pathList, "pathList");
                    }

                    @Override // X.InterfaceC370560EXz
                    public final void LIZ(int i, String path) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        if (i == 0) {
                            this.LIZ.setState(new ALambdaS69S1000000_18(path, 0));
                        }
                    }
                });
            }
            if (PublishSelectedCoverOptExperiment.LIZJ() && !C0TEN.LJIILLIIL(z0()) && (reeditData = getReeditData()) != null && (urlModel = reeditData.b) != null) {
                setState(new ALambdaS491S0200000_18(this, urlModel, 13));
            }
            this.y = true;
        } else {
            InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) this.i.getValue(this, B[7]);
            if (interfaceC748370THc != null) {
                interfaceC748370THc.xv0();
            }
            CreationData creationDataT0 = T0();
            if (CoverExtKt.LIZ(creationDataT0) || creationDataT0.realFromDraft()) {
                if (CreationReviewerExtKt.LLZZZIL(creationDataT0) && creationDataT0.getPublishModel().getNleCoverEditDraftModel() != null) {
                    creationDataT0.getPublishModel().setCoverImageEdited(false);
                    creationDataT0.getPublishModel().setNleCoverEditDraftModel(null);
                    creationDataT0.getPublishModel().setCoverToolsInfo(null);
                    CoverExtKt.LJIJI(creationDataT0, null);
                }
                if (!CreationReviewerExtKt.LLZZZIL(creationDataT0) && CoverExtKt.LIZLLL(creationDataT0) != null && !VideoCoverEditUsePixelTemplateAB.LIZ()) {
                    CoverExtKt.LJIIZILJ(creationDataT0, null);
                    creationDataT0.getPublishModel().setUseCoverNleEditor(Boolean.FALSE);
                    CoverExtKt.LJIJI(creationDataT0, null);
                }
            }
            N0();
            I0();
            C758340Ti9 c758340Ti9 = (C758340Ti9) this.f10970t.getValue();
            if (c758340Ti9 != null && (list = c758340Ti9.LIZLLL) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((InfiniPackData) it.next()).getEditedData().getEditTwiceWhenBackToEditPageFromPublishPage()) {
                        this.n = true;
                        break;
                    }
                }
            }
            C545560LLb.LIZJ.LJIIJJI("NewCover", "use common get cover");
            C758340Ti9 c758340Ti92 = (C758340Ti9) this.f10970t.getValue();
            if (c758340Ti92 != null) {
                c758340Ti92.LIZJ();
            }
            HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this);
            QmiHandler.setName2(handlerC276560Alv, "JingXuanSingleVideoPublishCoverComponent_onCreate");
            handlerC276560Alv.postDelayed(new Runnable() { // from class: X.0TkP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.y = true;
                }
            }, PublishCoverProduceLimitTimeSwitch.LIZ());
        }
        if (F0()) {
            HandlerC276560Alv handlerC276560Alv2 = new HandlerC276560Alv(this);
            QmiHandler.setName2(handlerC276560Alv2, "JingXuanSingleVideoPublishCoverComponent_onCreate");
            handlerC276560Alv2.postDelayed(new Runnable() { // from class: X.0TkL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.q.invoke(0L);
                }
            }, RecommendCoverAfterPrePublishExperiment.LIZ().LIZJ());
        }
    }

    public static C760110Tl0 s0(boolean z) {
        if (z) {
            return new C760110Tl0(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 254, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 188, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return new C760110Tl0(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 165, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 220, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final boolean u0(CreationData creationData) {
        ReeditData reeditData;
        CoverClipParams coverClipParams = null;
        if (creationData.getPublishModel().isCoverImageEdited()) {
            NleCoverEditDraftModel nleCoverEditDraftModel = creationData.getPublishModel().getNleCoverEditDraftModel();
            if (nleCoverEditDraftModel != null) {
                coverClipParams = nleCoverEditDraftModel.getCoverClipParams();
            }
            return C0TEI.LJFF(coverClipParams);
        }
        if (z0().getBusinessType().LIZIZ && (reeditData = getReeditData()) != null && reeditData.b != null) {
            ReeditData reeditData2 = getReeditData();
            Intrinsics.checkNotNull(reeditData2);
            UrlModel urlModel = reeditData2.b;
            Intrinsics.checkNotNull(urlModel);
            if (urlModel.getWidth().intValue() > urlModel.getHeight().intValue()) {
                return true;
            }
            return false;
        }
        return C0TEI.LJ(creationData);
    }

    public final String A0(PublishData publishData) throws UnsupportedBranchException {
        Object next;
        C758570TiW c758570TiW;
        InfiniPackData infiniPackData;
        C758240Thz c758240Thz;
        C758230Thy<Pair<Boolean, String>> c758230Thy;
        Pair<Boolean, String> pairLIZ;
        InfiniPackData infiniPackData2;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String customizedPropCoverPath;
        String coverUrl;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                String coverImagePath = publishData.getPublishModel().getCoverImagePath();
                if (coverImagePath == null || !FileUtils.LIZ(coverImagePath)) {
                    InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                    if (infiniPackData3 != null && (coverUrl = infiniPackData3.getCoverUrl()) != null && FileUtils.LIZ(coverUrl)) {
                        return coverUrl;
                    }
                    if (CreationReviewerExtKt.LLJJI(creationData) && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null && (editPageEffectData = infiniPackData2.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (customizedPropCoverPath = editPageSlideEffectMobModel.getCustomizedPropCoverPath()) != null && FileUtils.LIZ(customizedPropCoverPath) && customizedPropCoverPath.length() > 0) {
                        return customizedPropCoverPath;
                    }
                    if (EditorNextStepOpt.LIZ().getPublishBackupCoverOpt()) {
                        Iterator<T> it = C758540TiT.LIZ.LIZJ(creationData).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof C758570TiW) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (!(next instanceof C758570TiW) || (c758570TiW = (C758570TiW) next) == null || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) == null || (c758240Thz = c758570TiW.LIZ.get(infiniPackData.getUuid())) == null || (c758230Thy = c758240Thz.LIZ) == null || (pairLIZ = c758230Thy.LIZ()) == null || (coverImagePath = pairLIZ.getSecond()) == null) {
                            return "";
                        }
                    } else {
                        return "";
                    }
                }
                return coverImagePath;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc A[Catch: all -> 0x00dc, TryCatch #0 {all -> 0x00dc, blocks: (B:29:0x00bf, B:31:0x00c5, B:33:0x00d2, B:32:0x00cc), top: B:42:0x00bf }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z0(com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean r26) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.jingxuan.JingXuanSingleVideoPublishCoverComponent.Z0(com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public JingXuanSingleVideoPublishCoverComponent(com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishRoot r5, com.bytedance.objectcontainer.ObjectContainer r6) {
        /*
            r4 = this;
            java.lang.String r0 = "parentScene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "diContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4.<init>(r5)
            r4.a = r6
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams> r0 = com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams.class
            X.0QfK r0 = X.C680170QfM.LIZ(r6, r0)
            r4.b = r0
            java.lang.Class<X.0TkX> r0 = X.C759820TkX.class
            X.0QfK r0 = X.C680170QfM.LIZ(r6, r0)
            r4.c = r0
            java.lang.Class<X.0Tj7> r0 = X.C758940Tj7.class
            X.0QfK r0 = X.C680170QfM.LIZ(r6, r0)
            r4.d = r0
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi> r0 = com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi.class
            X.0QfL r0 = X.C680170QfM.LIZIZ(r6, r0)
            r4.e = r0
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi> r0 = com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi.class
            X.0QfL r0 = X.C680170QfM.LIZIZ(r6, r0)
            r4.f = r0
            java.lang.Class<X.0TMB> r0 = X.C0TMB.class
            X.0QfL r0 = X.C680170QfM.LIZIZ(r6, r0)
            r4.g = r0
            java.lang.Class<X.0Tj0> r0 = X.InterfaceC758870Tj0.class
            X.0QfL r0 = X.C680170QfM.LIZIZ(r6, r0)
            r4.h = r0
            java.lang.Class<X.0THc> r0 = X.InterfaceC748370THc.class
            X.0QfL r0 = X.C680170QfM.LIZIZ(r6, r0)
            r4.i = r0
            java.lang.Class<X.0TJd> r0 = X.InterfaceC748900TJd.class
            X.0QfL r0 = X.C680170QfM.LIZIZ(r6, r0)
            r4.j = r0
            java.lang.Class<X.0TkO> r0 = X.InterfaceC759730TkO.class
            X.0QfL r0 = X.C680170QfM.LIZIZ(r6, r0)
            r4.k = r0
            java.lang.Class<X.0TkR> r0 = X.InterfaceC759760TkR.class
            X.0QfL r0 = X.C680170QfM.LIZIZ(r6, r0)
            r4.l = r0
            java.lang.Class<X.0TD2> r0 = X.C0TD2.class
            X.0QfL r0 = X.C680170QfM.LIZIZ(r6, r0)
            r4.f10969m = r0
            kotlin.jvm.internal.ALambdaS902S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 52
            r1.<init>(r4, r0)
            r4.q = r1
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.FixWaitUpdateCover.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le1
            android.content.Context r3 = X.C2274291DtI.LJFF(r4)
            com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder r2 = new com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder
            r2.<init>()
            com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder$CancelType r0 = com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder.CancelType.VISIBLE
            r2.LIZ(r0)
            X.0yzn r1 = r2.LIZ
            java.lang.String r0 = "正在合成封面"
            r1.LIZJ = r0
            r0 = 1807(0x70f, float:2.532E-42)
            X.0Qey r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory.LIZ(r3, r0, r2)
        La0:
            r4.r = r0
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData r0 = r4.getReeditData()
            if (r0 == 0) goto Ldf
            boolean r1 = r0.j
            r0 = 1
            if (r1 != r0) goto Ldf
        Lad:
            r4.s = r0
            kotlin.jvm.internal.ALambdaS849S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS849S0100000_18
            r0 = 24
            r1.<init>(r4, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r4.f10970t = r0
            kotlin.jvm.internal.ALambdaS849S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS849S0100000_18
            r0 = 25
            r1.<init>(r4, r0)
            r4.v = r1
            kotlin.jvm.internal.ALambdaS849S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS849S0100000_18
            r0 = 26
            r1.<init>(r4, r0)
            r4.w = r1
            java.lang.String r0 = "SingleVideoCoverComponent"
            r4.x = r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.PublishNewPreviewStyleExperiment.LIZ
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r4.z0()
            boolean r0 = com.ss.android.ugc.aweme.property.PublishNewPreviewStyleExperiment.LIZ(r0)
            r4.A = r0
            return
        Ldf:
            r0 = 0
            goto Lad
        Le1:
            r0 = 0
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.jingxuan.JingXuanSingleVideoPublishCoverComponent.<init>(com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishRoot, com.bytedance.objectcontainer.ObjectContainer):void");
    }

    public final void Q0(int i, Intent intent) {
        CreationData creationData;
        String coverUrl;
        EditAwemeModel editAwemeModelLJIIIIZZ;
        CreationData creationData2;
        InfiniPackData infiniPackDataLIZLLL;
        if (i == -1) {
            CreationData creationDataT0 = T0();
            if (CoverExtKt.LIZ(creationDataT0) && CreationReviewerExtKt.LLZZZIL(creationDataT0)) {
                if (intent != null && (creationData2 = (CreationData) intent.getParcelableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT")) != null && (infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationData2)) != null) {
                    CoverExtKt.LJIIZILJ(creationDataT0, infiniPackDataLIZLLL);
                    boolean booleanExtra = intent.getBooleanExtra("KEY_IMAGE_COVER_EDIT_RESULT", false);
                    if (booleanExtra) {
                        creationDataT0.getPublishModel().setUseCoverNleEditor(Boolean.valueOf(booleanExtra));
                        U0(CoverExtKt.LJIIIZ(creationDataT0.getEditorData().getPackData().get(0)), infiniPackDataLIZLLL, creationDataT0.getEditorData().getPackData().get(0).getUuid(), false, null, null);
                    }
                }
            } else if (intent != null && (creationData = (CreationData) intent.getParcelableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT")) != null) {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataT0.getEditorData().getPackData());
                if (infiniPackData != null) {
                    InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                    if (infiniPackData2 != null) {
                        coverUrl = infiniPackData2.getCoverUrl();
                    } else {
                        coverUrl = null;
                    }
                    infiniPackData.setCoverUrl(coverUrl);
                }
                creationDataT0.getPublishModel().setCoverImagePath(creationData.getPublishModel().getCoverImagePath());
                creationDataT0.getPublishModel().setCoverPublishModel(creationData.getPublishModel().getCoverPublishModel());
                N0();
            }
            ReeditData reeditData = getReeditData();
            if (reeditData != null && (editAwemeModelLJIIIIZZ = C0TEN.LJIIIIZZ(reeditData)) != null) {
                editAwemeModelLJIIIIZZ.setCoverChanged(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[Catch: all -> 0x0094, TryCatch #0 {all -> 0x0094, blocks: (B:16:0x002e, B:17:0x0033, B:19:0x0039, B:21:0x0040, B:25:0x004a, B:26:0x0052, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:35:0x0070, B:37:0x0076, B:39:0x007c, B:13:0x0022, B:15:0x0028), top: B:45:0x0022 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6, java.lang.String r7) {
        /*
            r5 = this;
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r6.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.NewCoverMobParams r0 = r0.getNewCoverMobParams()
            if (r0 == 0) goto L10
            java.lang.String r1 = r0.getRecommendCoverTimestamp()
            if (r1 != 0) goto L12
        L10:
            java.lang.String r1 = ""
        L12:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt.LIZLLL(r6)
            r2 = 0
            if (r0 == 0) goto L20
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel r4 = r0.getCoverModel()
        L1d:
            if (r7 == 0) goto L2e
            goto L22
        L20:
            r4 = r2
            goto L1d
        L22:
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L94
            if (r0 == 0) goto L2e
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L94
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L94
            goto L33
        L2e:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L94
            r3.<init>()     // Catch: java.lang.Throwable -> L94
        L33:
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L94
            if (r0 <= 0) goto L3e
            java.lang.String r0 = "recommend_timestamp"
            r3.put(r0, r1)     // Catch: java.lang.Throwable -> L94
        L3e:
            if (r4 == 0) goto L6c
            int r0 = r4.getRecommendCoverIndex()     // Catch: java.lang.Throwable -> L94
            if (r0 < 0) goto L55
            java.lang.String r1 = "recommend_index"
            if (r4 == 0) goto L52
            int r0 = r4.getRecommendCoverIndex()     // Catch: java.lang.Throwable -> L94
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L94
        L52:
            r3.put(r1, r2)     // Catch: java.lang.Throwable -> L94
        L55:
            if (r4 == 0) goto L6c
            java.lang.String r0 = r4.getCoverTimestamp()     // Catch: java.lang.Throwable -> L94
            if (r0 == 0) goto L6c
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L94
            if (r0 <= 0) goto L6c
            java.lang.String r1 = "cover_timestamp"
            java.lang.String r0 = r4.getCoverTimestamp()     // Catch: java.lang.Throwable -> L94
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L94
        L6c:
            java.lang.String r2 = "video_cover_source"
            if (r4 == 0) goto L90
            java.lang.String r1 = r4.getVideoCoverSource()     // Catch: java.lang.Throwable -> L94
            if (r1 == 0) goto L90
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L94
            if (r0 <= 0) goto L90
        L7c:
            r3.put(r2, r1)     // Catch: java.lang.Throwable -> L94
            com.ss.ugc.aweme.creative.PublishModel r1 = r6.getPublishModel()     // Catch: java.lang.Throwable -> L94
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: java.lang.Throwable -> L94
            r1.setCoverToolsInfo(r0)     // Catch: java.lang.Throwable -> L94
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L94
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L94
            goto L93
        L90:
            java.lang.String r1 = "pic_adjust"
            goto L7c
        L93:
            return
        L94:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.jin1.jin2"
            java.lang.String r2 = "ucovtoo1i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.jingxuan.JingXuanSingleVideoPublishCoverComponent.W0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String):void");
    }

    public final void O0(int i, Intent intent) throws UnsupportedBranchException {
        EditAwemeModel editAwemeModelLJIIIIZZ;
        CreationData creationData;
        InfiniPackData infiniPackData;
        InfiniPackData infiniPackData2;
        float fFloatValue;
        String strLJIIIZ;
        String coverImagePath;
        if (i != -1 && i != 1006) {
            return;
        }
        CreationData creationDataT0 = T0();
        if (intent != null && (creationData = (CreationData) intent.getParcelableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT")) != null) {
            creationDataT0.getEditorData().setCoverUsedAutoCut(creationData.getEditorData().isCoverUsedAutoCut());
            creationDataT0.getEditorData().setUserClickAutoCut(creationData.getEditorData().isUserClickAutoCut());
            InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationData);
            if (infiniPackDataLIZLLL != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0)) != null && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationDataT0.getEditorData().getPackData(), 0)) != null) {
                CoverExtKt.LJIIZILJ(creationDataT0, infiniPackDataLIZLLL);
                String coverToolsInfo = creationData.getPublishModel().getCoverToolsInfo();
                PublishModel publishModel = creationDataT0.getPublishModel();
                Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(infiniPackData.getCoverModel().getCoverTimestamp());
                if (floatOrNull != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                publishModel.setCoverTsp(fFloatValue / 1000.0f);
                creationDataT0.getPublishModel().setCoverImageEdited(true);
                boolean booleanExtra = intent.getBooleanExtra("KEY_IMAGE_COVER_EDIT_RESULT", false);
                if (booleanExtra) {
                    creationDataT0.getPublishModel().setUseCoverNleEditor(Boolean.valueOf(booleanExtra));
                }
                if (infiniPackData.getCoverModel().getPickFrameInfo() != null) {
                    strLJIIIZ = CoverExtKt.LJIIIZ(infiniPackData);
                } else {
                    strLJIIIZ = CoverExtKt.LJIIIZ(infiniPackData2);
                }
                NewCoverMobParams newCoverMobParams = creationData.getNleCoverEditDraftModel().getNewCoverMobParams();
                if (booleanExtra) {
                    U0(strLJIIIZ, infiniPackDataLIZLLL, infiniPackData2.getUuid(), true, coverToolsInfo, newCoverMobParams);
                } else if (!Intrinsics.areEqual(strLJIIIZ, CoverExtKt.LJIIIZ(infiniPackData2))) {
                    InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataT0.getEditorData().getPackData());
                    if (infiniPackData3 != null) {
                        infiniPackData3.setCoverUrl(strLJIIIZ);
                    }
                    PublishModel publishModel2 = creationDataT0.getPublishModel();
                    String shootWay = creationDataT0.getEditReportModel().getShootWay();
                    if (shootWay != null && shootWay.equals("lv_sync") && LvCoverPublishExpr.INSTANCE.enable()) {
                        coverImagePath = strLJIIIZ;
                    } else {
                        coverImagePath = creationData.getPublishModel().getCoverImagePath();
                    }
                    publishModel2.setCoverImagePath(coverImagePath);
                    creationDataT0.getPublishModel().setCoverPublishModel(creationData.getPublishModel().getCoverPublishModel());
                    W0(creationDataT0, coverToolsInfo);
                    X0(infiniPackDataLIZLLL, creationDataT0, strLJIIIZ, newCoverMobParams);
                    I0();
                    N0();
                }
                infiniPackData2.setCoverModel(infiniPackData.getCoverModel());
            }
        }
        ReeditData reeditData = getReeditData();
        if (reeditData == null || (editAwemeModelLJIIIIZZ = C0TEN.LJIIIIZZ(reeditData)) == null) {
            return;
        }
        editAwemeModelLJIIIIZZ.setCoverChanged(true);
    }

    public final void P0(int i, Intent intent) throws UnsupportedBranchException {
        String recommendCoverTimestamp;
        Object serializableExtra;
        EditAwemeModel editAwemeModelLJIIIIZZ;
        JSONObject jSONObject;
        BaseShortVideoContext baseShortVideoContext;
        if (i == -1) {
            PublishData publishDataZ0 = z0();
            if (!(publishDataZ0 instanceof EditModelPublishData)) {
                if (publishDataZ0 instanceof CreationDataPublishData) {
                    NewCoverMobParams newCoverMobParams = ((CreationDataPublishData) publishDataZ0).getCreationData().getNleCoverEditDraftModel().getNewCoverMobParams();
                    if (newCoverMobParams == null || (recommendCoverTimestamp = newCoverMobParams.getRecommendCoverTimestamp()) == null) {
                        recommendCoverTimestamp = "";
                    }
                    PublishModel publishModel = null;
                    if (intent != null) {
                        serializableExtra = intent.getSerializableExtra("intent_publish_creation_data");
                    } else {
                        serializableExtra = null;
                    }
                    if ((serializableExtra instanceof CreationData) && (baseShortVideoContext = (BaseShortVideoContext) serializableExtra) != null) {
                        publishModel = baseShortVideoContext.getPublishModel();
                    }
                    if (publishModel != null) {
                        z0().setPublishModel(publishModel);
                        PublishData publishDataZ02 = z0();
                        if (!(publishDataZ02 instanceof EditModelPublishData)) {
                            if (publishDataZ02 instanceof CreationDataPublishData) {
                                CreationData creationData = ((CreationDataPublishData) publishDataZ02).getCreationData();
                                NewCoverMobParams newCoverMobParams2 = creationData.getNleCoverEditDraftModel().getNewCoverMobParams();
                                if (newCoverMobParams2 != null) {
                                    newCoverMobParams2.setRecommendCoverTimestamp(recommendCoverTimestamp);
                                    try {
                                        String coverToolsInfo = creationData.getPublishModel().getCoverToolsInfo();
                                        if (coverToolsInfo != null && coverToolsInfo.length() != 0) {
                                            jSONObject = new JSONObject(coverToolsInfo);
                                        } else {
                                            jSONObject = new JSONObject();
                                        }
                                        String recommendCoverTimestamp2 = newCoverMobParams2.getRecommendCoverTimestamp();
                                        if (recommendCoverTimestamp2 != null && recommendCoverTimestamp2.length() != 0) {
                                            jSONObject.put("recommend_timestamp", newCoverMobParams2.getRecommendCoverTimestamp());
                                        }
                                        Integer recommendCoverIndex = newCoverMobParams2.getRecommendCoverIndex();
                                        if (recommendCoverIndex != null && recommendCoverIndex.intValue() >= 0) {
                                            jSONObject.put("recommend_index", newCoverMobParams2.getRecommendCoverIndex());
                                        }
                                        String coverTimestamp = newCoverMobParams2.getCoverTimestamp();
                                        if (coverTimestamp != null && coverTimestamp.length() != 0) {
                                            jSONObject.put("cover_timestamp", newCoverMobParams2.getCoverTimestamp());
                                        }
                                        String videoCoverSource = creationData.getNleCoverEditDraftModel().getVideoCoverSource();
                                        if (videoCoverSource == null || videoCoverSource.length() == 0 || videoCoverSource == null) {
                                            videoCoverSource = "pic_adjust";
                                        }
                                        jSONObject.put("video_cover_source", videoCoverSource);
                                        creationData.getPublishModel().setCoverToolsInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.jin1.jin2", "ochonecovres", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                    I0();
                                }
                                N0();
                            } else {
                                throw new IllegalStateException();
                            }
                        } else {
                            ((EditModelPublishData) publishDataZ02).getEditModel();
                            throw new UnsupportedBranchException();
                        }
                    }
                    ReeditData reeditData = getReeditData();
                    if (reeditData != null && (editAwemeModelLJIIIIZZ = C0TEN.LJIIIIZZ(reeditData)) != null) {
                        editAwemeModelLJIIIIZZ.setCoverChanged(true);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException();
            }
            ((EditModelPublishData) publishDataZ0).getEditModel();
            throw new UnsupportedBranchException();
        }
    }

    public final void X0(InfiniPackData infiniPackData, CreationData creationData, String str, NewCoverMobParams newCoverMobParams) {
        List<String> textContent;
        NleCoverEditDraftModel nleCoverEditDraftModel = creationData.getNleCoverEditDraftModel();
        nleCoverEditDraftModel.setDraftFilePath(str);
        nleCoverEditDraftModel.setEditCoverPath(str);
        CoverClipParams pickFrameInfo = infiniPackData.getCoverModel().getPickFrameInfo();
        if (pickFrameInfo != null) {
            nleCoverEditDraftModel.setCoverClipParams(pickFrameInfo);
        }
        if (newCoverMobParams != null) {
            nleCoverEditDraftModel.setNewCoverMobParams(newCoverMobParams);
        }
        if (infiniPackData.getCoverModel().getVideoCoverSource().length() > 0) {
            nleCoverEditDraftModel.setVideoCoverSource(infiniPackData.getCoverModel().getVideoCoverSource());
        }
        if (newCoverMobParams != null && (textContent = newCoverMobParams.getTextContent()) != null) {
            nleCoverEditDraftModel.setTextStickerReview(textContent);
        }
    }

    public final void U0(String str, final InfiniPackData infiniPackData, String str2, final boolean z, final String str3, final NewCoverMobParams newCoverMobParams) {
        InterfaceC679930Qey interfaceC679930Qey;
        CreationData creationDataT0 = T0();
        if (!z && (!CoverExtKt.LIZ(creationDataT0) || !CreationReviewerExtKt.LLZZZIL(creationDataT0))) {
            return;
        }
        CoverExtKt.LJIILJJIL(null, infiniPackData, str);
        if (str2 != null) {
            infiniPackData.setUuid(str2);
        }
        C758340Ti9 c758340Ti9 = this.u;
        if (c758340Ti9 != null) {
            c758340Ti9.LIZ();
        }
        infiniPackData.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(true);
        if (CreationReviewerExtKt.g(creationDataT0) && (interfaceC679930Qey = this.r) != null) {
            interfaceC679930Qey.show();
        }
        C758340Ti9 c758340Ti92 = new C758340Ti9(T0(), CollectionsKt__CollectionsKt.mutableListOf(infiniPackData), null, z);
        c758340Ti92.LIZ = new InterfaceC758280Ti3() { // from class: com.ss.android.ugc.aweme.jingxuan.JingXuanSingleVideoPublishCoverComponent$updateCover$3$1
            @Override // X.InterfaceC758280Ti3
            public final void start(String uuid) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
            }

            @Override // X.InterfaceC758280Ti3
            public final void onComplete() {
                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS849S0100000_18(this.LIZ, 28));
                JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent = this.LIZ;
                C680160QfL c680160QfL = jingXuanSingleVideoPublishCoverComponent.l;
                KProperty<?>[] kPropertyArr = JingXuanSingleVideoPublishCoverComponent.B;
                InterfaceC759760TkR interfaceC759760TkR = (InterfaceC759760TkR) c680160QfL.getValue(jingXuanSingleVideoPublishCoverComponent, kPropertyArr[10]);
                if (interfaceC759760TkR != null) {
                    interfaceC759760TkR.I50();
                }
                JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent2 = this.LIZ;
                InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) jingXuanSingleVideoPublishCoverComponent2.i.getValue(jingXuanSingleVideoPublishCoverComponent2, kPropertyArr[7]);
                if (interfaceC748370THc != null) {
                    interfaceC748370THc.VL();
                }
                this.LIZ.y = true;
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZ(String coverPath) {
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                CoverExtKt.LJIJI(this.LIZ.T0(), coverPath);
            }

            @Override // X.InterfaceC758280Ti3
            public final void failed(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS849S0100000_18(this.LIZ, 27));
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZIZ(String uuid, String coverPath, boolean z2) throws UnsupportedBranchException {
                String absolutePath;
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                if (((Boolean) FixDraftMidCoverLost.LIZ.getValue()).booleanValue()) {
                    JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent = this.LIZ;
                    jingXuanSingleVideoPublishCoverComponent.getClass();
                    File fileLIZ = C2268221DjV.LIZ().LJJIJL().LIZ(((PublishPageParams) jingXuanSingleVideoPublishCoverComponent.b.getValue(jingXuanSingleVideoPublishCoverComponent, JingXuanSingleVideoPublishCoverComponent.B[0])).a.getCreationId(), DraftResourceType.MID_VIDEO_COVER);
                    if (!fileLIZ.exists() && !fileLIZ.mkdirs()) {
                        absolutePath = "";
                    } else {
                        absolutePath = C1898770zOy.LIZJ(fileLIZ, "mid_cover_file").getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    }
                    if (absolutePath.length() != 0) {
                        NewCoverEditResUtils.LIZ(coverPath, absolutePath);
                        coverPath = absolutePath;
                    }
                }
                CreationData creationDataT02 = this.LIZ.T0();
                InfiniPackData infiniPackData2 = infiniPackData;
                boolean z3 = z;
                JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent2 = this.LIZ;
                NewCoverMobParams newCoverMobParams2 = newCoverMobParams;
                String str4 = str3;
                CoverExtKt.LJIJI(creationDataT02, coverPath);
                infiniPackData2.setCoverUrl(coverPath);
                if (z3) {
                    jingXuanSingleVideoPublishCoverComponent2.X0(infiniPackData2, creationDataT02, coverPath, newCoverMobParams2);
                    jingXuanSingleVideoPublishCoverComponent2.I0();
                    jingXuanSingleVideoPublishCoverComponent2.W0(creationDataT02, str4);
                }
                jingXuanSingleVideoPublishCoverComponent2.N0();
                if (!((Boolean) FixSingleVideoChooseCoverRestartPublish.LIZ.getValue()).booleanValue()) {
                    DraftAndPublishApi draftAndPublishApiT0 = this.LIZ.t0();
                    if (draftAndPublishApiT0 != null) {
                        draftAndPublishApiT0.cancelPrePublish("choose_cover");
                    }
                    DraftAndPublishApi draftAndPublishApiT02 = this.LIZ.t0();
                    if (draftAndPublishApiT02 != null) {
                        draftAndPublishApiT02.WX0();
                    }
                }
            }
        };
        c758340Ti92.LIZJ();
        this.u = c758340Ti92;
    }
}
