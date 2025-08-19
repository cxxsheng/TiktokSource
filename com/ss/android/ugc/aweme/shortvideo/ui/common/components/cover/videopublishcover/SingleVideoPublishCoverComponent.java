package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover;

import X.AbstractC2274651Dts;
import X.C0T54;
import X.C0TEN;
import X.C0TJ2;
import X.C0TMB;
import X.C1898770zOy;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C545560LLb;
import X.C617950O5m;
import X.C677850Qbc;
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
import X.C759720TkN;
import X.C759820TkX;
import X.C763990TrG;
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
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.property.FixDraftMidCoverLost;
import com.ss.android.ugc.aweme.property.FixSingleVideoChooseCoverRestartPublish;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.setting.LvCoverPublishExpr;
import com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.experiment.FixVideoPublishMemoryLeak;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishCoverProduceLimitTimeSwitch;
import com.ss.android.ugc.aweme.shortvideo.experiment.RecommendCoverAfterPrePublishExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.RecommendCoverDelayTimeExperimentV2;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover.InfiniPublishVideoCoverProducer;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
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
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class SingleVideoPublishCoverComponent extends UISlotComponent<InterfaceC760070Tkw, VideoCoverScene, C763990TrG, C759720TkN> implements InterfaceC760070Tkw, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] F;
    public final Function0<C759720TkN> A;
    public final String B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final AbstractC2274651Dts e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12601m;
    public final C680160QfL n;
    public boolean o;
    public int p;
    public boolean q;
    public final Function1<Long, Unit> r;
    public final InterfaceC679930Qey s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12602t;
    public final Lazy u;
    public final boolean v;
    public final Lazy w;
    public C758340Ti9 x;
    public final boolean y;
    public final Function0<C763990TrG> z;

    @Override // X.InterfaceC748890TJc
    public final boolean GY0() {
        return this.C;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean T70() {
        return this.D;
    }

    @Override // X.InterfaceC748890TJc
    public final void UO() throws Resources.NotFoundException {
        t0();
    }

    @Override // X.InterfaceC748890TJc
    public final boolean eM() {
        return this.E;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C763990TrG> getDefaultStates() {
        return this.z;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.B;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C759720TkN> getSceneActions() {
        return this.A;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean wh1() {
        return this.y;
    }

    public final PublishData D0() {
        return B0().a;
    }

    public final PublishPageParams B0() {
        return (PublishPageParams) this.b.getValue(this, F[0]);
    }

    public final InterfaceC759730TkO F0() {
        return (InterfaceC759730TkO) this.l.getValue(this, F[9]);
    }

    public final C0TMB I0() {
        return (C0TMB) this.h.getValue(this, F[5]);
    }

    public final InterfaceC758870Tj0 N0() {
        return (InterfaceC758870Tj0) this.i.getValue(this, F[6]);
    }

    public final ReeditData getReeditData() {
        return B0().a.getReeditData();
    }

    public final InfiniPublishVideoCoverProducer u0() {
        return (InfiniPublishVideoCoverProducer) this.w.getValue();
    }

    public final DraftAndPublishApi x0() {
        return (DraftAndPublishApi) this.f.getValue(this, F[3]);
    }

    public final C759820TkX z0() {
        return (C759820TkX) this.c.getValue(this, F[1]);
    }

    public final boolean O0() {
        CreationDataPublishData creationDataPublishData;
        CreationData creationData;
        PublishData publishDataD0 = D0();
        if (publishDataD0 instanceof CreationDataPublishData) {
            creationDataPublishData = (CreationDataPublishData) publishDataD0;
        } else {
            creationDataPublishData = null;
        }
        if (creationDataPublishData == null || (creationData = creationDataPublishData.getCreationData()) == null || !C0TJ2.LJ(creationData)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC748890TJc
    public final int getHeight() {
        View view = (View) this.u.getValue();
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    public final void hideKeyboard() {
        C0TMB c0tmbI0;
        if (((C758940Tj7) this.d.getValue(this, F[2])).LIZIZ() && (c0tmbI0 = I0()) != null) {
            c0tmbI0.GX0(C759010TjE.LIZ);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (!this.q && P0()) {
            PublishTaskProgressNotify.INSTANCE.addCompileTaskFinishListener(this.r);
        }
    }

    public final CreationData a1() {
        PublishData publishDataD0 = D0();
        if (!(publishDataD0 instanceof EditModelPublishData)) {
            if (publishDataD0 instanceof CreationDataPublishData) {
                return ((CreationDataPublishData) publishDataD0).getCreationData();
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataD0).getEditModel();
        throw new UnsupportedBranchException();
    }

    public final String A0() {
        File fileLIZ = C2268221DjV.LIZ().LJJIJL().LIZ(B0().a.getCreationId(), DraftResourceType.MID_VIDEO_COVER);
        if (!fileLIZ.exists() && !fileLIZ.mkdirs()) {
            return "";
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String absolutePath = C1898770zOy.LIZJ(fileLIZ, string).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final boolean P0() {
        CreationDataPublishData creationDataPublishData;
        CreationData creationData;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        List<InfiniClipOriginalData> originDataList;
        if (!RecommendCoverAfterPrePublishExperiment.LIZIZ()) {
            return false;
        }
        PublishData publishDataD0 = D0();
        if (publishDataD0 instanceof CreationDataPublishData) {
            creationDataPublishData = (CreationDataPublishData) publishDataD0;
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

    public final void T0() throws UnsupportedBranchException {
        if (CoverAutoCutFrameExp.LIZ()) {
            PublishData publishDataD0 = D0();
            if (!(publishDataD0 instanceof EditModelPublishData)) {
                if (publishDataD0 instanceof CreationDataPublishData) {
                    CreationData creationData = ((CreationDataPublishData) publishDataD0).getCreationData();
                    if (C0TJ2.LJ(creationData)) {
                        String capCutAfterCutCoverPath = creationData.getEditorData().getCapCutAfterCutCoverPath();
                        if (capCutAfterCutCoverPath != null && capCutAfterCutCoverPath.length() != 0) {
                            String capCutAfterCutCoverPath2 = creationData.getEditorData().getCapCutAfterCutCoverPath();
                            if (capCutAfterCutCoverPath2 != null) {
                                Z0(capCutAfterCutCoverPath2);
                                return;
                            }
                            return;
                        }
                        AutoCutManager autoCutManager = AutoCutManager.LIZ;
                        AutoCutManager.LJ(E0(D0()), D0().getCreationId(), new ALambdaS491S0200000_18(creationData, this, 65));
                        return;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else {
                ((EditModelPublishData) publishDataD0).getEditModel();
                throw new UnsupportedBranchException();
            }
        }
        Z0(E0(D0()));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        InfiniPublishVideoCoverProducer infiniPublishVideoCoverProducerU0 = u0();
        if (infiniPublishVideoCoverProducerU0 != null) {
            infiniPublishVideoCoverProducerU0.LIZ();
        }
        AutoCutManager autoCutManager = AutoCutManager.LIZ;
        AutoCutManager.LJFF.setEmpty();
        AutoCutManager.LJII.setEmpty();
        ((HashMap) AutoCutManager.LJIIL.getValue()).clear();
        AutoCutManager.LIZLLL = false;
        AutoCutManager.LJIIIIZZ = null;
        AutoCutManager.LIZJ = false;
        if (((Boolean) FixVideoPublishMemoryLeak.LIZ.getValue()).booleanValue()) {
            InfiniPublishVideoCoverProducer infiniPublishVideoCoverProducerU02 = u0();
            if (infiniPublishVideoCoverProducerU02 != null) {
                infiniPublishVideoCoverProducerU02.LIZ = null;
            }
            C758340Ti9 c758340Ti9 = this.x;
            if (c758340Ti9 != null) {
                c758340Ti9.LIZ = null;
            }
        }
        PublishTaskProgressNotify.INSTANCE.removeCompileTaskFinishListener(this.r);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "reeditApi", "getReeditApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reedit/ReeditApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "titleEditorExtraApi", "getTitleEditorExtraApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditorextra/TitleEditorExtraApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "publishPrefMobApi", "getPublishPrefMobApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/publishprefmob/PublishPrefMobApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "reeditVideoDownloadApi", "getReeditVideoDownloadApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reeditmediadownload/ReeditVideoDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "reeditImagesDownloadApi", "getReeditImagesDownloadApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reeditmediadownload/ReeditImagesDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "checkPointApi", "getCheckPointApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/checkpoint/CheckPointApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/config/PublishOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(SingleVideoPublishCoverComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        F = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X0() throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException, org.json.JSONException {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r1 = r8.D0()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData
            if (r0 != 0) goto L99
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData r1 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData) r1
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r7 = r1.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r7.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            java.lang.String r5 = "lv_sync"
            r6 = 0
            if (r0 == 0) goto L91
            boolean r0 = r0.equals(r5)
            r2 = 1
            if (r0 != r2) goto L91
        L26:
            com.ss.ugc.aweme.creative.PublishModel r0 = r7.getPublishModel()
            com.ss.ugc.aweme.creative.CoverImgModel r0 = r0.getCoverImgModel()
            if (r0 == 0) goto L40
            com.ss.ugc.aweme.creative.AISearchCoverModel r0 = r0.getAiSearchCoverModel()
            if (r0 == 0) goto L40
            java.lang.Boolean r1 = r0.getHasAllResources()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L40:
            java.lang.String r4 = "video_cover_source"
            java.lang.String r3 = "original_cover_from"
            if (r2 == 0) goto L74
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r7.getEditReportModel()
            java.lang.Boolean r1 = r0.isHoldCapcutCover()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            com.ss.ugc.aweme.creative.PublishModel r2 = r7.getPublishModel()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            if (r0 == 0) goto L64
            java.lang.String r0 = "capcut"
            r1.put(r3, r0)
        L64:
            boolean r0 = r8.O0()
            if (r0 == 0) goto L6d
            r1.put(r4, r5)
        L6d:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
            r2.setCoverToolsInfo(r0)
        L74:
            if (r6 == 0) goto L90
            com.ss.ugc.aweme.creative.PublishModel r2 = r7.getPublishModel()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "AI_search"
            r1.put(r3, r0)
            java.lang.String r0 = "ai_search"
            r1.put(r4, r0)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
            r2.setCoverToolsInfo(r0)
        L90:
            return
        L91:
            r2 = 0
            goto L26
        L93:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L99:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData r1 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData) r1
            r1.getEditModel()
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException r0 = new com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent.X0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q0() throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent.Q0():void");
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws UnsupportedBranchException, JSONException {
        List<InfiniPackData> list;
        ReeditData reeditData;
        UrlModel urlModel;
        UrlModel urlModel2;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        String editCoverPath;
        super.onCreate();
        z0().LJ(RequestToken.SINGLE_VIDEO_PREVIEW, new InterfaceC761520TnH() { // from class: X.0TkC
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) throws UnsupportedBranchException, JSONException {
                switch (i) {
                    case 1000:
                        C711550Ros.LIZ(intent, this.LIZ.a1());
                        if (this.LIZ.D0().getBusinessType().LIZIZ) {
                            SingleVideoPublishCoverComponent singleVideoPublishCoverComponent = this.LIZ;
                            ReeditApi reeditApi = (ReeditApi) singleVideoPublishCoverComponent.g.getValue(singleVideoPublishCoverComponent, SingleVideoPublishCoverComponent.F[4]);
                            if (reeditApi != null) {
                                reeditApi.Tb0(ReeditApi.ReeditFrom.PREVIEW);
                                break;
                            }
                        } else {
                            DraftAndPublishApi draftAndPublishApiX0 = this.LIZ.x0();
                            if (draftAndPublishApiX0 != null) {
                                draftAndPublishApiX0.zI(DraftAndPublishApi.PublishFrom.PREVIEW_PAGE);
                                break;
                            }
                        }
                        break;
                    case 1001:
                        this.LIZ.W0(-1, intent);
                        break;
                    case 1002:
                        this.LIZ.V0(-1, intent);
                        break;
                    case 1003:
                        this.LIZ.W0(-1, intent);
                        break;
                    case 1004:
                        if (this.LIZ.D0().getBusinessType().LIZIZ) {
                            SingleVideoPublishCoverComponent singleVideoPublishCoverComponent2 = this.LIZ;
                            ReeditApi reeditApi2 = (ReeditApi) singleVideoPublishCoverComponent2.g.getValue(singleVideoPublishCoverComponent2, SingleVideoPublishCoverComponent.F[4]);
                            if (reeditApi2 != null) {
                                reeditApi2.Tb0(ReeditApi.ReeditFrom.PREVIEW);
                                break;
                            }
                        } else if (C0T4D.LIZ()) {
                            SingleVideoPublishCoverComponent singleVideoPublishCoverComponent3 = this.LIZ;
                            C0TD2 c0td2 = (C0TD2) singleVideoPublishCoverComponent3.n.getValue(singleVideoPublishCoverComponent3, SingleVideoPublishCoverComponent.F[12]);
                            if (c0td2 != null) {
                                c0td2.bU0(QuickStoryPublishScene.PREVIEW_PAGE);
                                break;
                            }
                        } else {
                            DraftAndPublishApi draftAndPublishApiX02 = this.LIZ.x0();
                            if (draftAndPublishApiX02 != null) {
                                draftAndPublishApiX02.xj0(DraftAndPublishApi.PublishFrom.PREVIEW_PAGE);
                                break;
                            }
                        }
                        break;
                    case 1006:
                        this.LIZ.U0(i, intent);
                        C0TMB c0tmbI0 = this.LIZ.I0();
                        if (c0tmbI0 != null) {
                            c0tmbI0.tM();
                        }
                        InterfaceC758870Tj0 interfaceC758870Tj0N0 = this.LIZ.N0();
                        if (interfaceC758870Tj0N0 != null) {
                            interfaceC758870Tj0N0.X10();
                            break;
                        }
                        break;
                }
            }
        });
        z0().LJ(RequestToken.SINGLE_VIDEO_CHOOSE_COVER, new InterfaceC761520TnH() { // from class: X.0TkI
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) throws UnsupportedBranchException {
                this.LIZ.W0(i, intent);
                C0TMB c0tmbI0 = this.LIZ.I0();
                if (c0tmbI0 != null) {
                    c0tmbI0.tM();
                }
                InterfaceC758870Tj0 interfaceC758870Tj0N0 = this.LIZ.N0();
                if (interfaceC758870Tj0N0 != null) {
                    interfaceC758870Tj0N0.X10();
                }
            }
        });
        z0().LJ(RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW, new InterfaceC761520TnH() { // from class: X.0TkJ
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) throws UnsupportedBranchException, JSONException {
                this.LIZ.U0(i, intent);
                C0TMB c0tmbI0 = this.LIZ.I0();
                if (c0tmbI0 != null) {
                    c0tmbI0.tM();
                }
                InterfaceC758870Tj0 interfaceC758870Tj0N0 = this.LIZ.N0();
                if (interfaceC758870Tj0N0 != null) {
                    interfaceC758870Tj0N0.X10();
                }
            }
        });
        z0().LJ(RequestToken.MIDDLE_VIDEO_CHOOSE_COVER, new InterfaceC761520TnH() { // from class: X.0TkK
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) throws UnsupportedBranchException {
                this.LIZ.V0(i, intent);
                C0TMB c0tmbI0 = this.LIZ.I0();
                if (c0tmbI0 != null) {
                    c0tmbI0.tM();
                }
                InterfaceC758870Tj0 interfaceC758870Tj0N0 = this.LIZ.N0();
                if (interfaceC758870Tj0N0 != null) {
                    interfaceC758870Tj0N0.X10();
                }
            }
        });
        InfiniPublishVideoCoverProducer infiniPublishVideoCoverProducerU0 = u0();
        if (infiniPublishVideoCoverProducerU0 != null) {
            infiniPublishVideoCoverProducerU0.LIZ = new InterfaceC758280Ti3() { // from class: X.0TkA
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
                    if (!this.LIZ.P0()) {
                        this.LIZ.r.invoke(Long.valueOf(((Number) RecommendCoverDelayTimeExperimentV2.LIZ.getValue()).longValue()));
                    }
                    CreationData creationDataA1 = this.LIZ.a1();
                    SingleVideoPublishCoverComponent singleVideoPublishCoverComponent = this.LIZ;
                    InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationDataA1);
                    if (infiniPackDataLIZLLL != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataA1.getEditorData().getPackData())) != null && (!Intrinsics.areEqual(infiniPackData.getUuid(), infiniPackDataLIZLLL.getUuid()) || !Intrinsics.areEqual(infiniPackData.getCoverUrl(), infiniPackDataLIZLLL.getCoverUrl()))) {
                        singleVideoPublishCoverComponent.b1(CoverExtKt.LJIIIZ(infiniPackData), infiniPackDataLIZLLL, infiniPackData.getUuid(), false, null, null);
                    }
                    SingleVideoPublishCoverComponent singleVideoPublishCoverComponent2 = this.LIZ;
                    InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) singleVideoPublishCoverComponent2.j.getValue(singleVideoPublishCoverComponent2, SingleVideoPublishCoverComponent.F[7]);
                    if (interfaceC748370THc != null) {
                        interfaceC748370THc.VL();
                    }
                    this.LIZ.C = true;
                }

                @Override // X.InterfaceC758280Ti3
                public final void LIZ(String coverPath) {
                    Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                    this.LIZ.a1().getPublishModel().setCoverImagePath(coverPath);
                }

                @Override // X.InterfaceC758280Ti3
                public final void LIZIZ(String uuid, String coverPath, boolean z) throws UnsupportedBranchException {
                    SlideImageTemplateModel slideImageTemplateModel;
                    Intrinsics.checkNotNullParameter(uuid, "uuid");
                    Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                    this.LIZ.C = true;
                    int i = 0;
                    if (((Boolean) FixDraftMidCoverLost.LIZ.getValue()).booleanValue()) {
                        String strA0 = this.LIZ.A0();
                        if (strA0.length() != 0) {
                            NewCoverEditResUtils.LIZ(coverPath, strA0);
                            coverPath = strA0;
                        }
                    }
                    CreationData creationDataA1 = this.LIZ.a1();
                    SingleVideoPublishCoverComponent singleVideoPublishCoverComponent = this.LIZ;
                    Iterator<InfiniPackData> it = creationDataA1.getEditorData().getPackData().iterator();
                    while (it.hasNext()) {
                        if (TextUtils.equals(it.next().getUuid(), uuid)) {
                            if (i == 0) {
                                InfiniPackData infiniPackData = creationDataA1.getEditorData().getPackData().get(i);
                                infiniPackData.setCoverUrl(coverPath);
                                singleVideoPublishCoverComponent.D0().getPublishModel().setCoverImagePath(coverPath);
                                if (InfiniPackDataReviewerExtKt.LJIJJ(infiniPackData)) {
                                    InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                                    if (editPageEffectData != null && (slideImageTemplateModel = editPageEffectData.getSlideImageTemplateModel()) != null) {
                                        slideImageTemplateModel.setPreviewPath(coverPath);
                                    }
                                    C757550Tgs.LIZ();
                                }
                                infiniPackData.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(z);
                                singleVideoPublishCoverComponent.T0();
                                return;
                            }
                            return;
                        }
                        i++;
                    }
                }
            };
        }
        if (C0T54.LJ(D0()) && (nleCoverEditDraftModel = D0().getPublishModel().getNleCoverEditDraftModel()) != null && C758310Ti6.LIZ(nleCoverEditDraftModel)) {
            PublishModel publishModel = D0().getPublishModel();
            NleCoverEditDraftModel nleCoverEditDraftModel2 = D0().getPublishModel().getNleCoverEditDraftModel();
            if (nleCoverEditDraftModel2 != null) {
                editCoverPath = nleCoverEditDraftModel2.getEditCoverPath();
            } else {
                editCoverPath = null;
            }
            publishModel.setCoverImagePath(editCoverPath);
        }
        if (LvCoverPublishExpr.INSTANCE.enable()) {
            X0();
        }
        PublishData publishDataD0 = D0();
        if (!(publishDataD0 instanceof EditModelPublishData)) {
            if (publishDataD0 instanceof CreationDataPublishData) {
                CoverImgModel coverImgModel = ((CreationDataPublishData) publishDataD0).getCreationData().getPublishModel().getCoverImgModel();
                if (coverImgModel != null && coverImgModel.getAiSearchCoverModel() != null) {
                    X0();
                }
                if (D0().getBusinessType().LIZIZ) {
                    ReeditData reeditData2 = getReeditData();
                    if (reeditData2 != null && (urlModel2 = reeditData2.b) != null) {
                        setState(new ALambdaS902S0100000_18(urlModel2, 231));
                    }
                    InterfaceC759730TkO interfaceC759730TkOF0 = F0();
                    if (interfaceC759730TkOF0 != null) {
                        interfaceC759730TkOF0.zS0(new InterfaceC370560EXz() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent$initImageCoverWhenReedit$1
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
                                    this.LIZ.setState(new ALambdaS69S1000000_18(path, 9));
                                }
                            }
                        });
                    }
                    if (PublishSelectedCoverOptExperiment.LIZJ() && !C0TEN.LJIILLIIL(D0()) && (reeditData = getReeditData()) != null && (urlModel = reeditData.b) != null) {
                        setState(new ALambdaS902S0100000_18(urlModel, 230));
                    }
                    this.C = true;
                } else {
                    InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) this.j.getValue(this, F[7]);
                    if (interfaceC748370THc != null) {
                        interfaceC748370THc.xv0();
                    }
                    CreationData creationDataA1 = a1();
                    if (CoverExtKt.LIZ(creationDataA1) || creationDataA1.realFromDraft()) {
                        if (CreationReviewerExtKt.LLZZZIL(creationDataA1) && creationDataA1.getPublishModel().getNleCoverEditDraftModel() != null) {
                            creationDataA1.getPublishModel().setCoverImageEdited(false);
                            creationDataA1.getPublishModel().setNleCoverEditDraftModel(null);
                            creationDataA1.getPublishModel().setCoverToolsInfo(null);
                            CoverExtKt.LJIJI(creationDataA1, null);
                        }
                        if (!CreationReviewerExtKt.LLZZZIL(creationDataA1) && CoverExtKt.LIZLLL(creationDataA1) != null && !VideoCoverEditUsePixelTemplateAB.LIZ()) {
                            CoverExtKt.LJIIZILJ(creationDataA1, null);
                            creationDataA1.getPublishModel().setUseCoverNleEditor(Boolean.FALSE);
                            CoverExtKt.LJIJI(creationDataA1, null);
                        }
                    }
                    T0();
                    Q0();
                    InfiniPublishVideoCoverProducer infiniPublishVideoCoverProducerU02 = u0();
                    if (infiniPublishVideoCoverProducerU02 != null && (list = infiniPublishVideoCoverProducerU02.LIZLLL) != null) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else if (((InfiniPackData) it.next()).getEditedData().getEditTwiceWhenBackToEditPageFromPublishPage()) {
                                this.o = true;
                                break;
                            }
                        }
                    }
                    C545560LLb.LIZJ.LJIIJJI("NewCover", "use common get cover");
                    InfiniPublishVideoCoverProducer infiniPublishVideoCoverProducerU03 = u0();
                    if (infiniPublishVideoCoverProducerU03 != null) {
                        infiniPublishVideoCoverProducerU03.LIZJ();
                    }
                    HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this);
                    QmiHandler.setName2(handlerC276560Alv, "SingleVideoPublishCoverComponent_onCreate");
                    handlerC276560Alv.postDelayed(new Runnable() { // from class: X.0TkQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.C = true;
                        }
                    }, PublishCoverProduceLimitTimeSwitch.LIZ());
                }
                if (P0()) {
                    HandlerC276560Alv handlerC276560Alv2 = new HandlerC276560Alv(this);
                    QmiHandler.setName2(handlerC276560Alv2, "SingleVideoPublishCoverComponent_onCreate");
                    handlerC276560Alv2.postDelayed(new Runnable() { // from class: X.0TkM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.r.invoke(0L);
                        }
                    }, RecommendCoverAfterPrePublishExperiment.LIZ().LIZJ());
                    return;
                }
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataD0).getEditModel();
        throw new UnsupportedBranchException();
    }

    public final void s0() throws Resources.NotFoundException {
        boolean z;
        String str;
        String strLIZ;
        long j;
        String str2;
        int uniqueCode;
        C759580Tk9 c759580Tk9N40;
        C759580Tk9 c759580Tk9C21;
        ReeditData reeditData = getReeditData();
        if (reeditData != null && reeditData.o) {
            z = true;
        } else {
            z = false;
        }
        String strLIZ2 = null;
        if (z) {
            Context contextLJFF = C2274291DtI.LJFF(this);
            C677850Qbc c677850Qbc = new C677850Qbc();
            Resources resources = C2274291DtI.LJFF(this).getResources();
            if (resources != null) {
                strLIZ2 = resources.getString(R.string.__res_0x7f118cb3);
            }
            c677850Qbc.LIZ.LIZ = strLIZ2;
            CreativeStyleToastFactory.LIZ(contextLJFF, c677850Qbc).show();
            return;
        }
        if (!this.v) {
            InterfaceC748900TJd interfaceC748900TJd = (InterfaceC748900TJd) this.k.getValue(this, F[8]);
            if (interfaceC748900TJd != null && !interfaceC748900TJd.L0()) {
                interfaceC748900TJd.y5(new SingleVideoPublishCoverComponent$clickChooseCover$1$1(this));
                interfaceC748900TJd.q7();
                return;
            } else {
                InterfaceC759730TkO interfaceC759730TkOF0 = F0();
                if (interfaceC759730TkOF0 != null && !interfaceC759730TkOF0.L0()) {
                    return;
                }
            }
        }
        hideKeyboard();
        PublishData publishDataD0 = D0();
        if (this.D) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        MapsKt__MapsJVMKt.mapOf(TuplesKt.to("first_enter", str));
        PublishMobHelper.LJII(publishDataD0);
        this.D = true;
        CreationData creationDataA1 = a1();
        if (CreationReviewerExtKt.LLZZZIL(creationDataA1)) {
            if (CoverExtKt.LIZ(creationDataA1)) {
                C717980RzF.LIZ(C2274291DtI.LJ(this), creationDataA1, "video_post_page", RequestToken.SINGLE_VIDEO_CHOOSE_COVER.getUniqueCode());
                return;
            } else {
                C717990RzG.LIZIZ(C2274291DtI.LJ(this), creationDataA1, "video_post_page", RequestToken.SINGLE_VIDEO_CHOOSE_COVER.getUniqueCode());
                return;
            }
        }
        if (CreationReviewerExtKt.LLLLLJIL(creationDataA1)) {
            C717990RzG.LIZIZ(C2274291DtI.LJ(this), creationDataA1, "video_post_page", RequestToken.SINGLE_VIDEO_CHOOSE_COVER.getUniqueCode());
            return;
        }
        PublishModel publishModel = creationDataA1.getPublishModel();
        C0TMB c0tmbI0 = I0();
        if (c0tmbI0 != null && (c759580Tk9C21 = c0tmbI0.C21()) != null) {
            strLIZ = c759580Tk9C21.LIZ();
        } else {
            strLIZ = null;
        }
        publishModel.setText(strLIZ);
        PublishModel publishModel2 = creationDataA1.getPublishModel();
        C0TMB c0tmbI02 = I0();
        if (c0tmbI02 != null && (c759580Tk9N40 = c0tmbI02.N40()) != null) {
            strLIZ2 = c759580Tk9N40.LIZ();
        }
        publishModel2.setTitle(strLIZ2);
        InfiniPassThroughData passThroughData = creationDataA1.getPassThroughData();
        ReeditData reeditData2 = getReeditData();
        if (reeditData2 == null || (j = reeditData2.l) == null) {
            j = 0L;
        }
        passThroughData.setVideoTagId(j);
        InfiniPassThroughData passThroughData2 = creationDataA1.getPassThroughData();
        ReeditData reeditData3 = getReeditData();
        if (reeditData3 == null || (str2 = reeditData3.f12503m) == null) {
            str2 = "";
        }
        passThroughData2.setVideoTagName(str2);
        creationDataA1.getEditReportModel().setToPickFrameStartTime(SystemClock.elapsedRealtime());
        if (VideoCoverEditUsePixelTemplateAB.LIZ()) {
            uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        } else {
            uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER.getUniqueCode();
        }
        C758380TiD.LIZJ(C2274291DtI.LJFF(this), creationDataA1, uniqueCode, "normal_publish", false, VideoCoverEditUsePixelTemplateAB.LIZ(), false, 80);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t0() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent.t0():void");
    }

    @Override // X.InterfaceC748890TJc
    public final void xd1(boolean z) {
        setState(new ALambdaS28S0010000_18(z, 1));
    }

    @Override // X.InterfaceC748890TJc
    public final Animator CA(boolean z) {
        float f;
        if (this.y) {
            Object value = this.u.getValue();
            Property property = View.ALPHA;
            float[] fArr = new float[1];
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            fArr[0] = f;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(value, (Property<Object, Float>) property, fArr);
            objectAnimatorOfFloat.setAutoCancel(true);
            return objectAnimatorOfFloat;
        }
        return null;
    }

    public final void Z0(String str) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            setState(new ALambdaS143S1100000_18(str, this, 27));
        } else {
            postState(new ALambdaS143S1100000_18(str, this, 28));
        }
    }

    public final String E0(PublishData publishData) throws UnsupportedBranchException {
        Object next;
        C758570TiW c758570TiW;
        InfiniPackData infiniPackData;
        C758240Thz c758240Thz;
        C758230Thy<Pair<Boolean, String>> c758230Thy;
        Pair<Boolean, String> pairLIZ;
        String second;
        InfiniPackData infiniPackData2;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String customizedPropCoverPath;
        String coverUrl;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                String coverImagePath = publishData.getPublishModel().getCoverImagePath();
                if (coverImagePath != null && FileUtils.LIZ(coverImagePath)) {
                    return coverImagePath;
                }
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
                    if ((next instanceof C758570TiW) && (c758570TiW = (C758570TiW) next) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null && (c758240Thz = c758570TiW.LIZ.get(infiniPackData.getUuid())) != null && (c758230Thy = c758240Thz.LIZ) != null && (pairLIZ = c758230Thy.LIZ()) != null && (second = pairLIZ.getSecond()) != null) {
                        return second;
                    }
                    return "";
                }
                return "";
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
    public final void h1(com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean r26) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent.h1(com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean):void");
    }

    public final void W0(int i, Intent intent) throws UnsupportedBranchException {
        CreationData creationData;
        String coverUrl;
        EditAwemeModel editAwemeModelLJIIIIZZ;
        CreationData creationData2;
        InfiniPackData infiniPackDataLIZLLL;
        if (i == -1) {
            CreationData creationDataA1 = a1();
            if (CoverExtKt.LIZ(creationDataA1) && CreationReviewerExtKt.LLZZZIL(creationDataA1)) {
                if (intent != null && (creationData2 = (CreationData) intent.getParcelableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT")) != null && (infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationData2)) != null) {
                    CoverExtKt.LJIIZILJ(creationDataA1, infiniPackDataLIZLLL);
                    boolean booleanExtra = intent.getBooleanExtra("KEY_IMAGE_COVER_EDIT_RESULT", false);
                    if (booleanExtra) {
                        creationDataA1.getPublishModel().setUseCoverNleEditor(Boolean.valueOf(booleanExtra));
                        b1(CoverExtKt.LJIIIZ(creationDataA1.getEditorData().getPackData().get(0)), infiniPackDataLIZLLL, creationDataA1.getEditorData().getPackData().get(0).getUuid(), false, null, null);
                    }
                }
            } else if (intent != null && (creationData = (CreationData) intent.getParcelableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT")) != null) {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataA1.getEditorData().getPackData());
                if (infiniPackData != null) {
                    InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                    if (infiniPackData2 != null) {
                        coverUrl = infiniPackData2.getCoverUrl();
                    } else {
                        coverUrl = null;
                    }
                    infiniPackData.setCoverUrl(coverUrl);
                }
                creationDataA1.getPublishModel().setCoverImagePath(creationData.getPublishModel().getCoverImagePath());
                creationDataA1.getPublishModel().setCoverPublishModel(creationData.getPublishModel().getCoverPublishModel());
                creationDataA1.getEditorData().setCoverUsedAutoCut(creationData.getEditorData().isCoverUsedAutoCut());
                creationDataA1.getEditorData().setUserClickAutoCut(creationData.getEditorData().isUserClickAutoCut());
                T0();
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
    public final void d1(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6, java.lang.String r7) {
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
            java.lang.String r3 = "c.s.a.u.aw.sho.ui.com.com7.cov.vid46.sin5"
            java.lang.String r2 = "ucovtoo1i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent.d1(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SingleVideoPublishCoverComponent(com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene r5, com.bytedance.objectcontainer.ObjectContainer r6) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent.<init>(com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene, com.bytedance.objectcontainer.ObjectContainer):void");
    }

    public final void V0(int i, Intent intent) throws UnsupportedBranchException {
        Serializable serializableExtra;
        CreationData creationData;
        String recommendCoverTimestamp;
        boolean zIsCoverUsedAutoCut;
        boolean zIsUserClickAutoCut;
        EditAwemeModel editAwemeModelLJIIIIZZ;
        JSONObject jSONObject;
        InfiniProjectData editorData;
        InfiniProjectData editorData2;
        if (i == -1) {
            PublishModel publishModel = null;
            if (intent != null) {
                serializableExtra = intent.getSerializableExtra("intent_publish_creation_data");
            } else {
                serializableExtra = null;
            }
            if (serializableExtra instanceof CreationData) {
                creationData = (CreationData) serializableExtra;
            } else {
                creationData = null;
            }
            PublishData publishDataD0 = D0();
            if (!(publishDataD0 instanceof EditModelPublishData)) {
                if (publishDataD0 instanceof CreationDataPublishData) {
                    CreationData creationData2 = ((CreationDataPublishData) publishDataD0).getCreationData();
                    NewCoverMobParams newCoverMobParams = creationData2.getNleCoverEditDraftModel().getNewCoverMobParams();
                    if (newCoverMobParams == null || (recommendCoverTimestamp = newCoverMobParams.getRecommendCoverTimestamp()) == null) {
                        recommendCoverTimestamp = "";
                    }
                    InfiniProjectData editorData3 = creationData2.getEditorData();
                    if (creationData != null && (editorData2 = creationData.getEditorData()) != null) {
                        zIsCoverUsedAutoCut = editorData2.isCoverUsedAutoCut();
                    } else {
                        zIsCoverUsedAutoCut = false;
                    }
                    editorData3.setCoverUsedAutoCut(zIsCoverUsedAutoCut);
                    InfiniProjectData editorData4 = creationData2.getEditorData();
                    if (creationData != null && (editorData = creationData.getEditorData()) != null) {
                        zIsUserClickAutoCut = editorData.isUserClickAutoCut();
                    } else {
                        zIsUserClickAutoCut = false;
                    }
                    editorData4.setUserClickAutoCut(zIsUserClickAutoCut);
                    if (creationData != null) {
                        publishModel = creationData.getPublishModel();
                    }
                    if (publishModel != null) {
                        D0().setPublishModel(publishModel);
                        PublishData publishDataD02 = D0();
                        if (!(publishDataD02 instanceof EditModelPublishData)) {
                            if (publishDataD02 instanceof CreationDataPublishData) {
                                CreationData creationData3 = ((CreationDataPublishData) publishDataD02).getCreationData();
                                NewCoverMobParams newCoverMobParams2 = creationData3.getNleCoverEditDraftModel().getNewCoverMobParams();
                                if (newCoverMobParams2 != null) {
                                    newCoverMobParams2.setRecommendCoverTimestamp(recommendCoverTimestamp);
                                    try {
                                        String coverToolsInfo = creationData3.getPublishModel().getCoverToolsInfo();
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
                                        String videoCoverSource = creationData3.getNleCoverEditDraftModel().getVideoCoverSource();
                                        if (videoCoverSource == null || videoCoverSource.length() == 0 || videoCoverSource == null) {
                                            videoCoverSource = "pic_adjust";
                                        }
                                        jSONObject.put("video_cover_source", videoCoverSource);
                                        creationData3.getPublishModel().setCoverToolsInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.cov.vid46.sin5", "ochonecovres", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                    Q0();
                                }
                                T0();
                            } else {
                                throw new IllegalStateException();
                            }
                        } else {
                            ((EditModelPublishData) publishDataD02).getEditModel();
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
            ((EditModelPublishData) publishDataD0).getEditModel();
            throw new UnsupportedBranchException();
        }
    }

    public final void U0(int i, Intent intent) throws UnsupportedBranchException, JSONException {
        EditAwemeModel editAwemeModelLJIIIIZZ;
        CreationData creationData;
        InfiniPackData infiniPackData;
        InfiniPackData infiniPackData2;
        float fFloatValue;
        String strLJIIIZ;
        CoverImgModel coverImgModel;
        String coverImagePath;
        AISearchCoverModel aiSearchCoverModel;
        AISearchCoverModel aiSearchCoverModel2;
        AISearchCoverModel aiSearchCoverModel3;
        AISearchCoverModel aiSearchCoverModel4;
        Boolean hasEditCover;
        AISearchCoverModel aiSearchCoverModel5;
        if (i != -1 && i != 1006) {
            return;
        }
        CreationData creationDataA1 = a1();
        if (intent != null && (creationData = (CreationData) intent.getParcelableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT")) != null) {
            creationDataA1.getEditorData().setCoverUsedAutoCut(creationData.getEditorData().isCoverUsedAutoCut());
            creationDataA1.getEditorData().setUserClickAutoCut(creationData.getEditorData().isUserClickAutoCut());
            creationDataA1.getPublishModel().setCoverImgModel(creationData.getPublishModel().getCoverImgModel());
            Pair<String, C617950O5m> pair = CoverDiagnosePanel.LJI;
            if (pair != null) {
                EditReportModel editReportModel = creationDataA1.getEditReportModel();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("evaluate_uri", pair.getSecond().LJIIJJI);
                jSONObject.put("model_score", pair.getSecond().LJFF());
                jSONObject.put("evaluate_result", pair.getSecond().LIZIZ());
                jSONObject.put("problem_list", pair.getSecond().LJI());
                editReportModel.setCoverDiagnosisInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationData);
            if (infiniPackDataLIZLLL != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0)) != null && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationDataA1.getEditorData().getPackData(), 0)) != null) {
                CoverExtKt.LJIIZILJ(creationDataA1, infiniPackDataLIZLLL);
                String coverToolsInfo = creationData.getPublishModel().getCoverToolsInfo();
                PublishModel publishModel = creationDataA1.getPublishModel();
                Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(infiniPackData.getCoverModel().getCoverTimestamp());
                if (floatOrNull != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                publishModel.setCoverTsp(fFloatValue / 1000.0f);
                creationDataA1.getPublishModel().setCoverImageEdited(true);
                CoverImgModel coverImgModel2 = creationDataA1.getPublishModel().getCoverImgModel();
                Boolean hasEditBg = null;
                if (coverImgModel2 != null && (aiSearchCoverModel4 = coverImgModel2.getAiSearchCoverModel()) != null) {
                    CoverImgModel coverImgModel3 = creationData.getPublishModel().getCoverImgModel();
                    if (coverImgModel3 != null && (aiSearchCoverModel5 = coverImgModel3.getAiSearchCoverModel()) != null) {
                        hasEditCover = aiSearchCoverModel5.getHasEditCover();
                    } else {
                        hasEditCover = null;
                    }
                    aiSearchCoverModel4.setHasEditCover(hasEditCover);
                }
                CoverImgModel coverImgModel4 = creationDataA1.getPublishModel().getCoverImgModel();
                if (coverImgModel4 != null && (aiSearchCoverModel2 = coverImgModel4.getAiSearchCoverModel()) != null) {
                    CoverImgModel coverImgModel5 = creationData.getPublishModel().getCoverImgModel();
                    if (coverImgModel5 != null && (aiSearchCoverModel3 = coverImgModel5.getAiSearchCoverModel()) != null) {
                        hasEditBg = aiSearchCoverModel3.getHasEditBg();
                    }
                    aiSearchCoverModel2.setHasEditBg(hasEditBg);
                }
                boolean booleanExtra = intent.getBooleanExtra("KEY_IMAGE_COVER_EDIT_RESULT", false);
                if (booleanExtra) {
                    creationDataA1.getPublishModel().setUseCoverNleEditor(Boolean.valueOf(booleanExtra));
                }
                if (infiniPackData.getCoverModel().getPickFrameInfo() != null) {
                    strLJIIIZ = CoverExtKt.LJIIIZ(infiniPackData);
                } else {
                    strLJIIIZ = CoverExtKt.LJIIIZ(infiniPackData2);
                }
                NewCoverMobParams newCoverMobParams = creationData.getNleCoverEditDraftModel().getNewCoverMobParams();
                if (booleanExtra) {
                    b1(strLJIIIZ, infiniPackDataLIZLLL, infiniPackData2.getUuid(), true, coverToolsInfo, newCoverMobParams);
                } else if (!Intrinsics.areEqual(strLJIIIZ, CoverExtKt.LJIIIZ(infiniPackData2))) {
                    InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataA1.getEditorData().getPackData());
                    if (infiniPackData3 != null) {
                        infiniPackData3.setCoverUrl(strLJIIIZ);
                    }
                    PublishModel publishModel2 = creationDataA1.getPublishModel();
                    String shootWay = creationDataA1.getEditReportModel().getShootWay();
                    if ((shootWay != null && shootWay.equals("lv_sync") && LvCoverPublishExpr.INSTANCE.enable()) || ((coverImgModel = creationDataA1.getPublishModel().getCoverImgModel()) != null && (aiSearchCoverModel = coverImgModel.getAiSearchCoverModel()) != null && Intrinsics.areEqual(aiSearchCoverModel.getHasAllResources(), Boolean.TRUE))) {
                        coverImagePath = strLJIIIZ;
                    } else {
                        coverImagePath = creationData.getPublishModel().getCoverImagePath();
                    }
                    publishModel2.setCoverImagePath(coverImagePath);
                    creationDataA1.getPublishModel().setCoverPublishModel(creationData.getPublishModel().getCoverPublishModel());
                    d1(creationDataA1, coverToolsInfo);
                    g1(infiniPackDataLIZLLL, creationDataA1, strLJIIIZ, newCoverMobParams);
                    Q0();
                    T0();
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

    public final void g1(InfiniPackData infiniPackData, CreationData creationData, String str, NewCoverMobParams newCoverMobParams) {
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

    public final void b1(String str, final InfiniPackData infiniPackData, String str2, final boolean z, final String str3, final NewCoverMobParams newCoverMobParams) {
        InterfaceC679930Qey interfaceC679930Qey;
        CreationData creationDataA1 = a1();
        if (!z && (!CoverExtKt.LIZ(creationDataA1) || !CreationReviewerExtKt.LLZZZIL(creationDataA1))) {
            return;
        }
        CoverExtKt.LJIILJJIL(null, infiniPackData, str);
        if (str2 != null) {
            infiniPackData.setUuid(str2);
        }
        C758340Ti9 c758340Ti9 = this.x;
        if (c758340Ti9 != null) {
            c758340Ti9.LIZ();
        }
        infiniPackData.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(true);
        if (CreationReviewerExtKt.g(creationDataA1) && (interfaceC679930Qey = this.s) != null) {
            interfaceC679930Qey.show();
        }
        C758340Ti9 c758340Ti92 = new C758340Ti9(a1(), CollectionsKt__CollectionsKt.mutableListOf(infiniPackData), null, z);
        c758340Ti92.LIZ = new InterfaceC758280Ti3() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent$updateCover$3$1
            @Override // X.InterfaceC758280Ti3
            public final void start(String uuid) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
            }

            @Override // X.InterfaceC758280Ti3
            public final void onComplete() {
                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS849S0100000_18(this.LIZ, 184));
                SingleVideoPublishCoverComponent singleVideoPublishCoverComponent = this.LIZ;
                C680160QfL c680160QfL = singleVideoPublishCoverComponent.f12601m;
                KProperty<?>[] kPropertyArr = SingleVideoPublishCoverComponent.F;
                InterfaceC759760TkR interfaceC759760TkR = (InterfaceC759760TkR) c680160QfL.getValue(singleVideoPublishCoverComponent, kPropertyArr[10]);
                if (interfaceC759760TkR != null) {
                    interfaceC759760TkR.I50();
                }
                SingleVideoPublishCoverComponent singleVideoPublishCoverComponent2 = this.LIZ;
                InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) singleVideoPublishCoverComponent2.j.getValue(singleVideoPublishCoverComponent2, kPropertyArr[7]);
                if (interfaceC748370THc != null) {
                    interfaceC748370THc.VL();
                }
                this.LIZ.C = true;
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZ(String coverPath) {
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                CoverExtKt.LJIJI(this.LIZ.a1(), coverPath);
            }

            @Override // X.InterfaceC758280Ti3
            public final void failed(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS849S0100000_18(this.LIZ, 183));
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZIZ(String uuid, String coverPath, boolean z2) throws UnsupportedBranchException {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                if (((Boolean) FixDraftMidCoverLost.LIZ.getValue()).booleanValue()) {
                    String strA0 = this.LIZ.A0();
                    if (strA0.length() != 0) {
                        NewCoverEditResUtils.LIZ(coverPath, strA0);
                        coverPath = strA0;
                    }
                }
                CreationData creationDataA12 = this.LIZ.a1();
                InfiniPackData infiniPackData2 = infiniPackData;
                boolean z3 = z;
                SingleVideoPublishCoverComponent singleVideoPublishCoverComponent = this.LIZ;
                NewCoverMobParams newCoverMobParams2 = newCoverMobParams;
                String str4 = str3;
                CoverExtKt.LJIJI(creationDataA12, coverPath);
                infiniPackData2.setCoverUrl(coverPath);
                if (z3) {
                    singleVideoPublishCoverComponent.g1(infiniPackData2, creationDataA12, coverPath, newCoverMobParams2);
                    singleVideoPublishCoverComponent.Q0();
                    singleVideoPublishCoverComponent.d1(creationDataA12, str4);
                }
                singleVideoPublishCoverComponent.T0();
                if (!((Boolean) FixSingleVideoChooseCoverRestartPublish.LIZ.getValue()).booleanValue()) {
                    DraftAndPublishApi draftAndPublishApiX0 = this.LIZ.x0();
                    if (draftAndPublishApiX0 != null) {
                        draftAndPublishApiX0.cancelPrePublish("choose_cover");
                    }
                    DraftAndPublishApi draftAndPublishApiX02 = this.LIZ.x0();
                    if (draftAndPublishApiX02 != null) {
                        draftAndPublishApiX02.WX0();
                    }
                }
            }
        };
        c758340Ti92.LIZJ();
        this.x = c758340Ti92;
    }
}
