package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover;

import X.AbstractC758270Ti2;
import X.C0T54;
import X.C0TD2;
import X.C0TEI;
import X.C0TEN;
import X.C0TMB;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C718200Rzb;
import X.C758310Ti6;
import X.C758340Ti9;
import X.C758380TiD;
import X.C758940Tj7;
import X.C759010TjE;
import X.C759720TkN;
import X.C759820TkX;
import X.C763990TrG;
import X.HandlerC276560Alv;
import X.InterfaceC1882870yzK;
import X.InterfaceC428050Gjg;
import X.InterfaceC680210QfQ;
import X.InterfaceC748370THc;
import X.InterfaceC758280Ti3;
import X.InterfaceC759760TkR;
import X.InterfaceC760080Tkx;
import X.InterfaceC761520TnH;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.property.PublishNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewFeedComponentsStyleExperiment;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewPageAnimationExperiment;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishCoverProduceLimitTimeSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.als.AlsBridgeActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SlidesCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SlidesCoverComponent extends UISlotComponent<InterfaceC760080Tkx, VideoCoverScene, C763990TrG, C759720TkN> implements InterfaceC760080Tkx, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final Lazy j;
    public C758340Ti9 k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12603m;
    public final boolean n;
    public final Lazy o;
    public final Function0<C763990TrG> p;
    public final Function0<C759720TkN> q;
    public final String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12604t;
    public boolean u;

    @Override // X.InterfaceC748890TJc
    public final boolean GY0() {
        return this.s;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean T70() {
        return this.f12604t;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean eM() {
        return this.u;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C763990TrG> getDefaultStates() {
        return this.p;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.r;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C759720TkN> getSceneActions() {
        return this.q;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean wh1() {
        return this.n;
    }

    public final C0TMB A0() {
        return (C0TMB) this.f.getValue(this, v[4]);
    }

    public final DraftAndPublishApi u0() {
        return (DraftAndPublishApi) this.e.getValue(this, v[3]);
    }

    public final PublishData x0() {
        return ((PublishPageParams) this.b.getValue(this, v[0])).a;
    }

    @Override // X.InterfaceC748890TJc
    public final int getHeight() {
        View view = (View) this.o.getValue();
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    public final ReeditData getReeditData() {
        return ((PublishPageParams) this.b.getValue(this, v[0])).a.getReeditData();
    }

    public final void hideKeyboard() {
        C0TMB c0tmbA0;
        if (((C758940Tj7) this.d.getValue(this, v[2])).LIZIZ() && (c0tmbA0 = A0()) != null) {
            c0tmbA0.GX0(C759010TjE.LIZ);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((AbstractC758270Ti2) this.f12603m.getValue()).LIZ();
        C758340Ti9 c758340Ti9 = this.k;
        if (c758340Ti9 != null) {
            c758340Ti9.LIZ = null;
        }
    }

    public final void D0() {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            setState(new ALambdaS902S0100000_18(this, 234));
        } else {
            postState(new ALambdaS902S0100000_18(this, 235));
        }
    }

    public final CreationData F0() throws UnsupportedBranchException {
        PublishData publishDataX0 = x0();
        if (!(publishDataX0 instanceof EditModelPublishData)) {
            if (publishDataX0 instanceof CreationDataPublishData) {
                return ((CreationDataPublishData) publishDataX0).getCreationData();
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataX0).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // X.InterfaceC748890TJc
    public final void UO() throws UnsupportedBranchException {
        PublishData publishDataX0 = x0();
        if (!(publishDataX0 instanceof EditModelPublishData)) {
            if (publishDataX0 instanceof CreationDataPublishData) {
                ((CreationDataPublishData) publishDataX0).getCreationData();
                t0();
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataX0).getEditModel();
        throw new UnsupportedBranchException();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SlidesCoverComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SlidesCoverComponent.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SlidesCoverComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SlidesCoverComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SlidesCoverComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SlidesCoverComponent.class, "publishPrefMobApi", "getPublishPrefMobApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/publishprefmob/PublishPrefMobApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SlidesCoverComponent.class, "reeditMixedDownloadApi", "getReeditMixedDownloadApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reeditmediadownload/ReeditMixedDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(SlidesCoverComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(SlidesCoverComponent.class, "checkPointApi", "getCheckPointApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/checkpoint/CheckPointApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public final void B0() throws UnsupportedBranchException {
        if (PublishSelectedCoverOptExperiment.LIZJ() && !C0TEN.LJIILLIIL(x0())) {
            PublishData publishDataX0 = x0();
            if (!(publishDataX0 instanceof EditModelPublishData)) {
                if (publishDataX0 instanceof CreationDataPublishData) {
                    CreationData creationData = ((CreationDataPublishData) publishDataX0).getCreationData();
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    if (creationData.getPublishModel().isCoverImageEdited()) {
                        booleanRef.element = C0TEI.LJFF(creationData.getNleCoverEditDraftModel().getCoverClipParams());
                    } else if (PublishSelectedCoverOptExperiment.LIZIZ()) {
                        booleanRef.element = C0TEI.LJ(creationData);
                    }
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        setState(new ALambdaS902S0100000_18(booleanRef, 232));
                        return;
                    } else {
                        postState(new ALambdaS902S0100000_18(booleanRef, 233));
                        return;
                    }
                }
                throw new IllegalStateException();
            }
            ((EditModelPublishData) publishDataX0).getEditModel();
            throw new UnsupportedBranchException();
        }
    }

    public final void s0() throws UnsupportedBranchException {
        String str;
        int uniqueCode;
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = v;
        InterfaceC428050Gjg interfaceC428050Gjg = (InterfaceC428050Gjg) c680160QfL.getValue(this, kPropertyArr[6]);
        if (interfaceC428050Gjg != null && !interfaceC428050Gjg.L0()) {
            interfaceC428050Gjg.y5(new SlidesCoverComponent$clickChooseCover$1$1(this));
            InterfaceC428050Gjg interfaceC428050Gjg2 = (InterfaceC428050Gjg) this.h.getValue(this, kPropertyArr[6]);
            if (interfaceC428050Gjg2 != null) {
                interfaceC428050Gjg2.dK0(false, new SlidesCoverComponent$initSlidesCoverWhenReedit$1(this));
                return;
            }
            return;
        }
        hideKeyboard();
        PublishData publishDataX0 = x0();
        if (this.f12604t) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        MapsKt__MapsJVMKt.mapOf(TuplesKt.to("first_enter", str));
        PublishMobHelper.LJII(publishDataX0);
        this.f12604t = true;
        PublishData publishDataX02 = x0();
        if (!(publishDataX02 instanceof EditModelPublishData)) {
            if (publishDataX02 instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishDataX02).getCreationData();
                if (VideoCoverEditUsePixelTemplateAB.LIZ()) {
                    uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
                } else {
                    uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER.getUniqueCode();
                }
                C758380TiD.LIZJ(C2274291DtI.LJFF(this), creationData, uniqueCode, "normal_publish", false, VideoCoverEditUsePixelTemplateAB.LIZ(), false, 80);
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataX02).getEditModel();
        throw new UnsupportedBranchException();
    }

    public final void t0() throws UnsupportedBranchException {
        String string;
        String titleText;
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = v;
        InterfaceC428050Gjg interfaceC428050Gjg = (InterfaceC428050Gjg) c680160QfL.getValue(this, kPropertyArr[6]);
        if (interfaceC428050Gjg != null && !interfaceC428050Gjg.L0()) {
            interfaceC428050Gjg.y5(new SlidesCoverComponent$clickCover$1$1(this));
            InterfaceC428050Gjg interfaceC428050Gjg2 = (InterfaceC428050Gjg) this.h.getValue(this, kPropertyArr[6]);
            if (interfaceC428050Gjg2 != null) {
                interfaceC428050Gjg2.dK0(false, new SlidesCoverComponent$initSlidesCoverWhenReedit$1(this));
                return;
            }
            return;
        }
        hideKeyboard();
        PublishMobHelper.LJIIJ(x0(), 1);
        this.u = true;
        PublishData publishDataX0 = x0();
        if (!(publishDataX0 instanceof EditModelPublishData)) {
            if (publishDataX0 instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishDataX0).getCreationData();
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData());
                Activity activityLJ = C2274291DtI.LJ(this);
                String uuid = infiniPackData.getUuid();
                Lazy lazy = PublishPreviewFeedComponentsStyleExperiment.LIZ;
                String str = (String) PublishPreviewFeedComponentsStyleExperiment.LIZIZ(new ALambdaS849S0100000_18(this, 185), true);
                String contentText = null;
                if (x0().getBusinessType().LIZIZ) {
                    string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f1171f3);
                } else {
                    string = null;
                }
                ReeditData reeditData = getReeditData();
                C0TMB c0tmbA0 = A0();
                if (c0tmbA0 != null) {
                    titleText = c0tmbA0.getTitleText();
                } else {
                    titleText = null;
                }
                C0TMB c0tmbA02 = A0();
                if (c0tmbA02 != null) {
                    contentText = c0tmbA02.getContentText();
                }
                C718200Rzb.LIZ(activityLJ, new AlsBridgeActivity.Params.InfiniPreview(creationData, uuid, str, "new_video", string, false, reeditData, titleText, contentText), Integer.valueOf(RequestToken.SINGLE_VIDEO_PREVIEW.getUniqueCode()), PublishPreviewPageAnimationExperiment.LIZ());
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataX0).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws UnsupportedBranchException {
        UrlModel urlModel;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        String editCoverPath;
        super.onCreate();
        C680160QfL c680160QfL = this.g;
        KProperty<?>[] kPropertyArr = v;
        InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) c680160QfL.getValue(this, kPropertyArr[5]);
        if (interfaceC748370THc != null) {
            interfaceC748370THc.xv0();
        }
        ((C759820TkX) this.c.getValue(this, kPropertyArr[1])).LJ(RequestToken.SINGLE_VIDEO_PREVIEW, new InterfaceC761520TnH() { // from class: X.0Tkc
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) {
                if (i != 1000) {
                    if (i != 1002) {
                        if (i == 1004) {
                            if (C0T4D.LIZ()) {
                                SlidesCoverComponent slidesCoverComponent = this.LIZ;
                                C0TD2 c0td2 = (C0TD2) slidesCoverComponent.i.getValue(slidesCoverComponent, SlidesCoverComponent.v[7]);
                                if (c0td2 != null) {
                                    c0td2.bU0(QuickStoryPublishScene.PREVIEW_PAGE);
                                    return;
                                }
                                return;
                            }
                            DraftAndPublishApi draftAndPublishApiU0 = this.LIZ.u0();
                            if (draftAndPublishApiU0 == null) {
                                return;
                            }
                            draftAndPublishApiU0.xj0(DraftAndPublishApi.PublishFrom.PREVIEW_PAGE);
                            return;
                        }
                        return;
                    }
                    this.LIZ.E0(-1, intent);
                    return;
                }
                C711550Ros.LIZ(intent, this.LIZ.F0());
                DraftAndPublishApi draftAndPublishApiU02 = this.LIZ.u0();
                if (draftAndPublishApiU02 == null) {
                    return;
                }
                draftAndPublishApiU02.zI(DraftAndPublishApi.PublishFrom.PREVIEW_PAGE);
            }
        });
        ((C759820TkX) this.c.getValue(this, kPropertyArr[1])).LJ(RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW, new InterfaceC761520TnH() { // from class: X.0TkV
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) throws UnsupportedBranchException {
                EditAwemeModel editAwemeModelLJIIIIZZ;
                CreationData creationData;
                final InfiniPackData infiniPackDataLIZLLL;
                InfiniPackData infiniPackData;
                InfiniPackData infiniPackData2;
                String strLJIIIZ;
                final SlidesCoverComponent slidesCoverComponent = this.LIZ;
                slidesCoverComponent.getClass();
                if (i != -1 && i != 1006) {
                    return;
                }
                PublishData publishDataX0 = slidesCoverComponent.x0();
                if (!(publishDataX0 instanceof EditModelPublishData)) {
                    if (publishDataX0 instanceof CreationDataPublishData) {
                        CreationData creationData2 = ((CreationDataPublishData) publishDataX0).getCreationData();
                        if (intent != null && (creationData = (CreationData) intent.getParcelableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT")) != null && (infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationData)) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0)) != null && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData2.getEditorData().getPackData(), 0)) != null) {
                            creationData2.getPublishModel().setCoverImgModel(creationData.getPublishModel().getCoverImgModel());
                            CoverExtKt.LJIIZILJ(creationData2, infiniPackDataLIZLLL);
                            final String coverToolsInfo = creationData.getPublishModel().getCoverToolsInfo();
                            creationData2.getPublishModel().setCoverImageEdited(true);
                            boolean booleanExtra = intent.getBooleanExtra("KEY_IMAGE_COVER_EDIT_RESULT", false);
                            if (booleanExtra) {
                                creationData2.getPublishModel().setUseCoverNleEditor(Boolean.valueOf(booleanExtra));
                            }
                            if (infiniPackData.getCoverModel().getPickFrameInfo() != null) {
                                strLJIIIZ = CoverExtKt.LJIIIZ(infiniPackData);
                            } else {
                                strLJIIIZ = CoverExtKt.LJIIIZ(infiniPackData2);
                            }
                            final NewCoverMobParams newCoverMobParams = creationData.getNleCoverEditDraftModel().getNewCoverMobParams();
                            if (booleanExtra) {
                                String uuid = infiniPackData2.getUuid();
                                slidesCoverComponent.F0();
                                CoverExtKt.LJIILJJIL(null, infiniPackDataLIZLLL, strLJIIIZ);
                                if (uuid != null) {
                                    infiniPackDataLIZLLL.setUuid(uuid);
                                }
                                C758340Ti9 c758340Ti9 = slidesCoverComponent.k;
                                if (c758340Ti9 != null) {
                                    c758340Ti9.LIZ();
                                }
                                infiniPackDataLIZLLL.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(true);
                                C758340Ti9 c758340Ti92 = new C758340Ti9(slidesCoverComponent.F0(), CollectionsKt__CollectionsKt.mutableListOf(infiniPackDataLIZLLL), null, true);
                                c758340Ti92.LIZ = new InterfaceC758280Ti3() { // from class: X.0Tkb
                                    public final /* synthetic */ boolean LIZJ = true;

                                    @Override // X.InterfaceC758280Ti3
                                    public final void failed(Throwable t2) {
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                    }

                                    @Override // X.InterfaceC758280Ti3
                                    public final void start(String uuid2) {
                                        Intrinsics.checkNotNullParameter(uuid2, "uuid");
                                    }

                                    @Override // X.InterfaceC758280Ti3
                                    public final void onComplete() {
                                        SlidesCoverComponent slidesCoverComponent2 = slidesCoverComponent;
                                        C680160QfL c680160QfL2 = slidesCoverComponent2.l;
                                        KProperty<?>[] kPropertyArr2 = SlidesCoverComponent.v;
                                        InterfaceC759760TkR interfaceC759760TkR = (InterfaceC759760TkR) c680160QfL2.getValue(slidesCoverComponent2, kPropertyArr2[8]);
                                        if (interfaceC759760TkR != null) {
                                            interfaceC759760TkR.I50();
                                        }
                                        SlidesCoverComponent slidesCoverComponent3 = slidesCoverComponent;
                                        InterfaceC748370THc interfaceC748370THc2 = (InterfaceC748370THc) slidesCoverComponent3.g.getValue(slidesCoverComponent3, kPropertyArr2[5]);
                                        if (interfaceC748370THc2 != null) {
                                            interfaceC748370THc2.VL();
                                        }
                                        slidesCoverComponent.s = true;
                                    }

                                    @Override // X.InterfaceC758280Ti3
                                    public final void LIZ(String coverPath) {
                                        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                                        CoverExtKt.LJIJI(slidesCoverComponent.F0(), coverPath);
                                    }

                                    @Override // X.InterfaceC758280Ti3
                                    public final void LIZIZ(String uuid2, String coverPath, boolean z) throws UnsupportedBranchException {
                                        Intrinsics.checkNotNullParameter(uuid2, "uuid");
                                        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                                        CreationData creationDataF0 = slidesCoverComponent.F0();
                                        InfiniPackData infiniPackData3 = infiniPackDataLIZLLL;
                                        boolean z2 = this.LIZJ;
                                        SlidesCoverComponent slidesCoverComponent2 = slidesCoverComponent;
                                        NewCoverMobParams newCoverMobParams2 = newCoverMobParams;
                                        String str = coverToolsInfo;
                                        CoverExtKt.LJIJI(creationDataF0, coverPath);
                                        infiniPackData3.setCoverUrl(coverPath);
                                        if (z2) {
                                            slidesCoverComponent2.N0(infiniPackData3, creationDataF0, coverPath, newCoverMobParams2);
                                            slidesCoverComponent2.B0();
                                            slidesCoverComponent2.I0(creationDataF0, str);
                                        }
                                        slidesCoverComponent2.D0();
                                        DraftAndPublishApi draftAndPublishApiU0 = slidesCoverComponent.u0();
                                        if (draftAndPublishApiU0 != null) {
                                            draftAndPublishApiU0.cancelPrePublish("choose_cover");
                                        }
                                        DraftAndPublishApi draftAndPublishApiU02 = slidesCoverComponent.u0();
                                        if (draftAndPublishApiU02 != null) {
                                            draftAndPublishApiU02.WX0();
                                        }
                                    }
                                };
                                c758340Ti92.LIZJ();
                                slidesCoverComponent.k = c758340Ti92;
                            } else if (!Intrinsics.areEqual(strLJIIIZ, CoverExtKt.LJIIIZ(infiniPackData2))) {
                                InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData2.getEditorData().getPackData());
                                if (infiniPackData3 != null) {
                                    infiniPackData3.setCoverUrl(strLJIIIZ);
                                }
                                creationData2.getPublishModel().setCoverImagePath(creationData.getPublishModel().getCoverImagePath());
                                creationData2.getPublishModel().setCoverPublishModel(creationData.getPublishModel().getCoverPublishModel());
                                slidesCoverComponent.I0(creationData2, coverToolsInfo);
                                slidesCoverComponent.N0(infiniPackDataLIZLLL, creationData2, strLJIIIZ, newCoverMobParams);
                                slidesCoverComponent.B0();
                                slidesCoverComponent.D0();
                            }
                            infiniPackData2.setCoverModel(infiniPackData.getCoverModel());
                        }
                        ReeditData reeditData = slidesCoverComponent.getReeditData();
                        if (reeditData == null || (editAwemeModelLJIIIIZZ = C0TEN.LJIIIIZZ(reeditData)) == null) {
                            return;
                        }
                        editAwemeModelLJIIIIZZ.setCoverChanged(true);
                        return;
                    }
                    throw new IllegalStateException();
                }
                ((EditModelPublishData) publishDataX0).getEditModel();
                throw new UnsupportedBranchException();
            }
        });
        ((C759820TkX) this.c.getValue(this, kPropertyArr[1])).LJ(RequestToken.MIDDLE_VIDEO_CHOOSE_COVER, new InterfaceC761520TnH() { // from class: X.0Tko
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) {
                this.LIZ.E0(i, intent);
            }
        });
        AbstractC758270Ti2 abstractC758270Ti2 = (AbstractC758270Ti2) this.f12603m.getValue();
        InterfaceC758280Ti3 interfaceC758280Ti3 = new InterfaceC758280Ti3() { // from class: X.0TkZ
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
                SlidesCoverComponent slidesCoverComponent = this.LIZ;
                slidesCoverComponent.s = true;
                InterfaceC748370THc interfaceC748370THc2 = (InterfaceC748370THc) slidesCoverComponent.g.getValue(slidesCoverComponent, SlidesCoverComponent.v[5]);
                if (interfaceC748370THc2 != null) {
                    interfaceC748370THc2.VL();
                }
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZ(String coverPath) throws UnsupportedBranchException {
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                PublishData publishDataX0 = this.LIZ.x0();
                if (!(publishDataX0 instanceof EditModelPublishData)) {
                    if (publishDataX0 instanceof CreationDataPublishData) {
                        ((CreationDataPublishData) publishDataX0).getCreationData().getPublishModel().setCoverImagePath(coverPath);
                        return;
                    }
                    throw new IllegalStateException();
                }
                ((EditModelPublishData) publishDataX0).getEditModel();
                throw new UnsupportedBranchException();
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZIZ(String uuid, String coverPath, boolean z) throws UnsupportedBranchException {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                SlidesCoverComponent slidesCoverComponent = this.LIZ;
                slidesCoverComponent.s = true;
                PublishData publishDataX0 = slidesCoverComponent.x0();
                SlidesCoverComponent slidesCoverComponent2 = this.LIZ;
                if (!(publishDataX0 instanceof EditModelPublishData)) {
                    if (publishDataX0 instanceof CreationDataPublishData) {
                        CreationData creationData = ((CreationDataPublishData) publishDataX0).getCreationData();
                        Iterator<InfiniPackData> it = creationData.getEditorData().getPackData().iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            if (TextUtils.equals(it.next().getUuid(), uuid)) {
                                if (i == 0) {
                                    InfiniPackData infiniPackData = creationData.getEditorData().getPackData().get(i);
                                    infiniPackData.setCoverUrl(coverPath);
                                    infiniPackData.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(z);
                                    slidesCoverComponent2.D0();
                                    return;
                                }
                                return;
                            }
                            i++;
                        }
                        return;
                    }
                    throw new IllegalStateException();
                }
                ((EditModelPublishData) publishDataX0).getEditModel();
                throw new UnsupportedBranchException();
            }
        };
        abstractC758270Ti2.getClass();
        abstractC758270Ti2.LIZ = interfaceC758280Ti3;
        if (C0T54.LJFF(x0()) && (nleCoverEditDraftModel = x0().getPublishModel().getNleCoverEditDraftModel()) != null && C758310Ti6.LIZ(nleCoverEditDraftModel)) {
            PublishModel publishModel = x0().getPublishModel();
            NleCoverEditDraftModel nleCoverEditDraftModel2 = x0().getPublishModel().getNleCoverEditDraftModel();
            if (nleCoverEditDraftModel2 != null) {
                editCoverPath = nleCoverEditDraftModel2.getEditCoverPath();
            } else {
                editCoverPath = null;
            }
            publishModel.setCoverImagePath(editCoverPath);
        }
        PublishData publishDataX0 = x0();
        if (!(publishDataX0 instanceof EditModelPublishData)) {
            if (publishDataX0 instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishDataX0).getCreationData();
                if (CoverExtKt.LIZLLL(creationData) != null) {
                    CoverExtKt.LJIIZILJ(creationData, null);
                    creationData.getPublishModel().setUseCoverNleEditor(Boolean.FALSE);
                    CoverExtKt.LJIJI(creationData, null);
                }
                if (x0().getBusinessType().LIZIZ) {
                    ReeditData reeditData = getReeditData();
                    if (reeditData != null && (urlModel = reeditData.b) != null) {
                        setState(new ALambdaS902S0100000_18(urlModel, 236));
                    }
                    InterfaceC428050Gjg interfaceC428050Gjg = (InterfaceC428050Gjg) this.h.getValue(this, kPropertyArr[6]);
                    if (interfaceC428050Gjg != null) {
                        interfaceC428050Gjg.dK0(true, new SlidesCoverComponent$initSlidesCoverWhenReedit$1(this));
                    }
                    this.s = true;
                    return;
                }
                D0();
                ((C758340Ti9) this.f12603m.getValue()).LIZJ();
                HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this);
                QmiHandler.setName2(handlerC276560Alv, "SlidesCoverComponent_onCreate");
                handlerC276560Alv.postDelayed(new Runnable() { // from class: X.0Tkq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.s = true;
                    }
                }, PublishCoverProduceLimitTimeSwitch.LIZ());
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataX0).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // X.InterfaceC748890TJc
    public final void xd1(boolean z) {
        setState(new ALambdaS28S0010000_18(z, 2));
    }

    @Override // X.InterfaceC748890TJc
    public final Animator CA(boolean z) {
        float f;
        if (this.n) {
            Object value = this.o.getValue();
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

    public final String z0(PublishData publishData) throws UnsupportedBranchException {
        InfiniPackLivePhotoData livePhotoData;
        String imageSource;
        String coverUrl;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                String coverImagePath = publishData.getPublishModel().getCoverImagePath();
                if (coverImagePath != null && FileUtils.LIZ(coverImagePath)) {
                    return coverImagePath;
                }
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                if (infiniPackData != null && (coverUrl = infiniPackData.getCoverUrl()) != null && FileUtils.LIZ(coverUrl)) {
                    return coverUrl;
                }
                InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                if (infiniPackData2 != null && InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData2) && (livePhotoData = infiniPackData2.getLivePhotoData()) != null && (imageSource = livePhotoData.getImageSource()) != null && FileUtils.LIZ(imageSource)) {
                    return imageSource;
                }
                return "";
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public final void E0(int i, Intent intent) {
        EditAwemeModel editAwemeModelLJIIIIZZ;
        BaseShortVideoContext baseShortVideoContext;
        PublishModel publishModel;
        if (i == -1) {
            Object serializableExtra = null;
            if (intent != null) {
                serializableExtra = intent.getSerializableExtra("intent_publish_creation_data");
            }
            if ((serializableExtra instanceof CreationData) && (baseShortVideoContext = (BaseShortVideoContext) serializableExtra) != null && (publishModel = baseShortVideoContext.getPublishModel()) != null) {
                x0().setPublishModel(publishModel);
                D0();
            }
            ReeditData reeditData = getReeditData();
            if (reeditData != null && (editAwemeModelLJIIIIZZ = C0TEN.LJIIIIZZ(reeditData)) != null) {
                editAwemeModelLJIIIIZZ.setCoverChanged(true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesCoverComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZ(diContainer, C759820TkX.class);
        this.d = C680170QfM.LIZ(diContainer, C758940Tj7.class);
        this.e = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC748370THc.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC428050Gjg.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 187));
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC759760TkR.class);
        this.f12603m = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 188));
        Lazy lazy = PublishNewPreviewStyleExperiment.LIZ;
        this.n = PublishNewPreviewStyleExperiment.LIZ(x0());
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(parentScene, 186));
        this.p = new ALambdaS849S0100000_18(this, 189);
        this.q = new ALambdaS849S0100000_18(this, BuildConfig.VERSION_CODE);
        this.r = "SlidesCoverComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[Catch: all -> 0x0094, TryCatch #0 {all -> 0x0094, blocks: (B:16:0x002e, B:17:0x0033, B:19:0x0039, B:21:0x0040, B:25:0x004a, B:26:0x0052, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:35:0x0070, B:37:0x0076, B:39:0x007c, B:13:0x0022, B:15:0x0028), top: B:45:0x0022 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6, java.lang.String r7) {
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
            java.lang.String r3 = "c.s.a.u.aw.sho.ui.com.com7.cov.vid46.SlidesCoverComponent"
            java.lang.String r2 = "ucovtoo1i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SlidesCoverComponent.I0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String):void");
    }

    public final void N0(InfiniPackData infiniPackData, CreationData creationData, String str, NewCoverMobParams newCoverMobParams) {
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
}
