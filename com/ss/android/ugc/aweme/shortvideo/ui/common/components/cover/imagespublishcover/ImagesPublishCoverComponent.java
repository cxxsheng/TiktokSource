package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import X.C0GHI;
import X.C0S6T;
import X.C0SR6;
import X.C0T54;
import X.C0TD2;
import X.C0TEN;
import X.C0TJX;
import X.C0TMB;
import X.C0U3P;
import X.C1880780yvx;
import X.C1FTD;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C421910GZm;
import X.C673410QMu;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C717980RzF;
import X.C717990RzG;
import X.C718200Rzb;
import X.C730040Sdb;
import X.C745370T5o;
import X.C752010TVc;
import X.C757550Tgs;
import X.C758240Thz;
import X.C758330Ti8;
import X.C758340Ti9;
import X.C758380TiD;
import X.C758540TiT;
import X.C758580TiX;
import X.C758940Tj7;
import X.C759010TjE;
import X.C759820TkX;
import X.C759890Tke;
import X.C759970Tkm;
import X.C760030Tks;
import X.C760190Tl8;
import X.C767150TwM;
import X.HandlerC276560Alv;
import X.InterfaceC1882870yzK;
import X.InterfaceC370560EXz;
import X.InterfaceC429620GmD;
import X.InterfaceC429660GmH;
import X.InterfaceC429680GmJ;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC746150T8o;
import X.InterfaceC746870TBi;
import X.InterfaceC748370THc;
import X.InterfaceC749380TKz;
import X.InterfaceC758280Ti3;
import X.InterfaceC759730TkO;
import X.InterfaceC759760TkR;
import X.InterfaceC759770TkS;
import X.InterfaceC760040Tkt;
import X.InterfaceC760050Tku;
import X.InterfaceC760270TlG;
import X.InterfaceC761520TnH;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;
import com.ss.android.ugc.aweme.property.BackupAlbumSelectMediaLogOpt;
import com.ss.android.ugc.aweme.property.EnableImageAlbumReeditEdit;
import com.ss.android.ugc.aweme.property.PublishNewPreviewOptimizeExperiment;
import com.ss.android.ugc.aweme.property.PublishNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.property.PublishPageImportLivePhotoFromAlbum;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewFeedComponentsStyleExperiment;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewPageAnimationExperiment;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AlbumAutoFilmCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostThemeCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishCoverProduceLimitTimeSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditStateData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEraseData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackBrushData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSecurityData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniSmartBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiCommonData;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.als.AlsBridgeActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent$onAddCameraMedias$1;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPacType;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackFrameMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.LivePhotoRuntimeMode;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS16S1001000_18;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS69S0201000_18;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes11.dex */
public final class ImagesPublishCoverComponent extends UISlotComponent<InterfaceC746150T8o, ImagesPublishCoverScene, C0U3P, C759890Tke> implements InterfaceC746150T8o, InterfaceC680210QfQ, InterfaceC1882870yzK {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12598J;
    public final boolean A;
    public final Function0<C0U3P> B;
    public final Function0<C759890Tke> C;
    public final String D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12599m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final Lazy p;
    public final boolean q;
    public C758340Ti9 r;
    public C758340Ti9 s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12600t;
    public final Lazy u;
    public int v;
    public int w;
    public final Lazy x;
    public final Lazy y;
    public final Function0<ImagesPublishCoverScene> z;

    @Override // X.InterfaceC746150T8o
    public final boolean BX() {
        return this.H;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean GY0() {
        return this.E;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean T70() {
        return this.F;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean eM() {
        return this.G;
    }

    @Override // X.InterfaceC746150T8o
    public final int fb1() {
        return this.v;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0U3P> getDefaultStates() {
        return this.B;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.D;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C759890Tke> getSceneActions() {
        return this.C;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ImagesPublishCoverScene> getSceneInstance() {
        return this.z;
    }

    @Override // X.InterfaceC748890TJc
    public final boolean wh1() {
        return this.A;
    }

    public final PublishData F0() {
        return E0().a;
    }

    public final DraftAndPublishApi A0() {
        return (DraftAndPublishApi) this.f.getValue(this, f12598J[4]);
    }

    public final C759820TkX B0() {
        return (C759820TkX) this.c.getValue(this, f12598J[1]);
    }

    public final InterfaceC760050Tku D0() {
        return (InterfaceC760050Tku) this.n.getValue(this, f12598J[12]);
    }

    public final PublishPageParams E0() {
        return (PublishPageParams) this.b.getValue(this, f12598J[0]);
    }

    public final InterfaceC748370THc I0() {
        return (InterfaceC748370THc) this.k.getValue(this, f12598J[9]);
    }

    public final ImagesPublishCoverScene N0() {
        return (ImagesPublishCoverScene) this.p.getValue();
    }

    public final InterfaceC746870TBi O0() {
        return (InterfaceC746870TBi) this.h.getValue(this, f12598J[6]);
    }

    public final C0TMB P0() {
        return (C0TMB) this.i.getValue(this, f12598J[7]);
    }

    public final void U0() {
        setState(new ALambdaS491S0200000_18(this, a1(), 62));
    }

    @Override // X.InterfaceC748890TJc
    public final int getHeight() {
        return N0().getView().getHeight();
    }

    public final void Z0() {
        C0TMB c0tmbP0 = P0();
        if (c0tmbP0 != null) {
            c0tmbP0.xx(F0().getPublishModel(), new ALambdaS955S0100000_18(this, 11));
        }
    }

    public final void hideKeyboard() {
        C0TMB c0tmbP0;
        if (((C758940Tj7) this.e.getValue(this, f12598J[3])).LIZIZ() && (c0tmbP0 = P0()) != null) {
            c0tmbP0.GX0(C759010TjE.LIZ);
        }
    }

    public final CreationData a1() {
        PublishData publishDataF0 = F0();
        if (!(publishDataF0 instanceof EditModelPublishData)) {
            if (publishDataF0 instanceof CreationDataPublishData) {
                return ((CreationDataPublishData) publishDataF0).getCreationData();
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataF0).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // X.InterfaceC748890TJc
    public final void UO() throws UnsupportedBranchException {
        ImagePublishBigCoverContainer imagePublishBigCoverContainer;
        int currentItem;
        PublishData publishDataF0 = F0();
        if (!(publishDataF0 instanceof EditModelPublishData)) {
            if (publishDataF0 instanceof CreationDataPublishData) {
                ((CreationDataPublishData) publishDataF0).getCreationData();
                View viewFindViewById = N0().findViewById(R.id._0h3_res_0x7f0aacab);
                if (viewFindViewById instanceof ImagePublishBigCoverContainer) {
                    imagePublishBigCoverContainer = (ImagePublishBigCoverContainer) viewFindViewById;
                } else {
                    imagePublishBigCoverContainer = null;
                }
                if (imagePublishBigCoverContainer != null) {
                    currentItem = imagePublishBigCoverContainer.getCurrentItem();
                } else {
                    currentItem = 0;
                }
                u0(currentItem, false);
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataF0).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC429620GmD<InterfaceC429680GmJ> interfaceC429620GmDIi1;
        super.onDestroy();
        C758340Ti9 c758340Ti9 = this.r;
        if (c758340Ti9 != null) {
            c758340Ti9.LIZ();
        }
        C758340Ti9 c758340Ti92 = this.s;
        if (c758340Ti92 != null) {
            c758340Ti92.LIZ();
        }
        C759820TkX c759820TkXB0 = B0();
        Object value = this.x.getValue();
        if (value != null) {
            if (c759820TkXB0.LJFF.contains(value)) {
                c759820TkXB0.LJFF.remove(value);
            }
        } else {
            c759820TkXB0.getClass();
        }
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.j.getValue(this, f12598J[8]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDIi1 = interfaceC429780GmT.ii1()) != null) {
            interfaceC429620GmDIi1.LIZJ((InterfaceC429660GmH) this.y.getValue());
        }
    }

    public final void x0() {
        String str;
        EffectTextModel effectTextModel;
        StickerItemModel textSticker;
        InterfaceC748370THc interfaceC748370THcI0 = I0();
        if (interfaceC748370THcI0 != null) {
            interfaceC748370THcI0.xv0();
        }
        CreationData creationDataA1 = a1();
        List<InfiniPackData> packData = creationDataA1.getEditorData().getPackData();
        int iLIZJ = CoverExtKt.LIZJ(creationDataA1);
        CoverPublishModel coverPublishModel = creationDataA1.getPublishModel().getCoverPublishModel();
        if (coverPublishModel == null || (effectTextModel = coverPublishModel.getEffectTextModel()) == null || (textSticker = effectTextModel.getTextSticker()) == null || (str = textSticker.path) == null) {
            str = "";
        }
        C758340Ti9 c758340Ti9 = new C758340Ti9(creationDataA1, packData, new C758330Ti8(iLIZJ, str), false);
        this.r = c758340Ti9;
        c758340Ti9.LIZ = new InterfaceC758280Ti3() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent$createCoverProductCover$2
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
                Object next;
                C758580TiX c758580TiX;
                Map<String, C758240Thz> map;
                C758240Thz c758240Thz;
                InterfaceC759760TkR interfaceC759760TkR;
                CreationData creationDataA12 = this.LIZ.a1();
                ImagesPublishCoverComponent imagesPublishCoverComponent = this.LIZ;
                if (CreationReviewerExtKt.LLLLZLLIL(creationDataA12) && (interfaceC759760TkR = (InterfaceC759760TkR) imagesPublishCoverComponent.f12599m.getValue(imagesPublishCoverComponent, ImagesPublishCoverComponent.f12598J[11])) != null) {
                    interfaceC759760TkR.I50();
                }
                InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationDataA12);
                if (infiniPackDataLIZLLL != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataA12.getEditorData().getPackData())) != null && (!Intrinsics.areEqual(infiniPackData.getUuid(), infiniPackDataLIZLLL.getUuid()) || !Intrinsics.areEqual(infiniPackData.getCoverUrl(), infiniPackDataLIZLLL.getCoverUrl()))) {
                    if (C767150TwM.LIZIZ(creationDataA12)) {
                        Iterator<T> it = C758540TiT.LIZ.LIZJ(creationDataA12).iterator();
                        do {
                            next = null;
                            if (!it.hasNext()) {
                                break;
                            } else {
                                next = it.next();
                            }
                        } while (!(next instanceof C758580TiX));
                        if ((next instanceof C758580TiX) && (c758580TiX = (C758580TiX) next) != null && (map = c758580TiX.LIZ) != null && (c758240Thz = map.get(creationDataA12.getEditorData().getPackData().get(0).getUuid())) != null) {
                            c758240Thz.LIZIZ = true;
                        }
                    }
                    imagesPublishCoverComponent.b1(infiniPackDataLIZLLL, CoverExtKt.LJIIIZ(infiniPackData), false, infiniPackData.getUuid());
                }
                ImagesPublishCoverComponent imagesPublishCoverComponent2 = this.LIZ;
                imagesPublishCoverComponent2.E = true;
                InterfaceC748370THc interfaceC748370THcI02 = imagesPublishCoverComponent2.I0();
                if (interfaceC748370THcI02 != null) {
                    interfaceC748370THcI02.VL();
                }
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZ(String coverPath) {
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                CoverExtKt.LJIJI(this.LIZ.a1(), coverPath);
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZIZ(String uuid, String coverPath, boolean z) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                ImagesPublishCoverComponent imagesPublishCoverComponent = this.LIZ;
                imagesPublishCoverComponent.E = true;
                CreationData creationDataA12 = imagesPublishCoverComponent.a1();
                ImagesPublishCoverComponent imagesPublishCoverComponent2 = this.LIZ;
                Iterator<InfiniPackData> it = creationDataA12.getEditorData().getPackData().iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().getUuid(), uuid)) {
                        if (i >= 0) {
                            InfiniPackData infiniPackData = creationDataA12.getEditorData().getPackData().get(i);
                            infiniPackData.setCoverUrl(coverPath);
                            infiniPackData.setCoverOriginUrl(coverPath);
                            infiniPackData.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(z);
                            imagesPublishCoverComponent2.postState(new ALambdaS69S0201000_18(i, creationDataA12, infiniPackData, 5));
                            return;
                        }
                        return;
                    }
                    i++;
                }
            }
        };
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "floatManager", "getFloatManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/floatmanager/FloatManager;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "mediaExifProcessApi", "getMediaExifProcessApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/mediaexifprocess/MediaExifProcessApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "settingsListApi", "getSettingsListApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/settingslist/SettingsListApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "publishPrefMobApi", "getPublishPrefMobApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/publishprefmob/PublishPrefMobApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "reeditImagesDownloadApi", "getReeditImagesDownloadApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reeditmediadownload/ReeditImagesDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "checkPointApi", "getCheckPointApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/checkpoint/CheckPointApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "noteAnchorProcessApi", "getNoteAnchorProcessApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/noteanchorprocess/NoteAnchorProcessApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(ImagesPublishCoverComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        f12598J = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C758340Ti9 c758340Ti9;
        InterfaceC429620GmD<InterfaceC429680GmJ> interfaceC429620GmDIi1;
        super.onCreate();
        C759820TkX c759820TkXB0 = B0();
        RequestToken token = RequestToken.IMAGE_GROUP_ADD_MEDIAS;
        c759820TkXB0.LJ(token, new InterfaceC761520TnH() { // from class: X.0Tl9
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) {
                EffectTextModel effectTextModel;
                InfiniPackLivePhotoData livePhotoData;
                String fileUri;
                final ImagesPublishCoverComponent imagesPublishCoverComponent = this.LIZ;
                imagesPublishCoverComponent.getClass();
                if (i == -1 && intent != null) {
                    CreationData creationDataA1 = imagesPublishCoverComponent.a1();
                    imagesPublishCoverComponent.Z0();
                    Serializable serializableExtra = intent.getSerializableExtra("infini_composer");
                    Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer");
                    InfiniComposer infiniComposer = (InfiniComposer) serializableExtra;
                    ExecutorService executorService = VideoQualityWatchDog.LIZ;
                    VideoQualityWatchDog.LJJIJIIJIL(intent, creationDataA1);
                    if (((Boolean) BackupAlbumSelectMediaLogOpt.LIZ.getValue()).booleanValue() && infiniComposer != null) {
                        CreationData creationDataA12 = imagesPublishCoverComponent.a1();
                        List<InfiniPackData> packData = creationDataA12.getEditorData().getPackData();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
                        Iterator<T> it = packData.iterator();
                        while (true) {
                            String originResourcePath = "";
                            if (!it.hasNext()) {
                                break;
                            }
                            InfiniPackData infiniPackData = (InfiniPackData) it.next();
                            if (!infiniPackData.getOriginDataList().isEmpty()) {
                                originResourcePath = infiniPackData.getOriginDataList().get(0).getOriginResourcePath();
                            }
                            arrayList.add(originResourcePath);
                        }
                        HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList);
                        List<PackComposer> packs = infiniComposer.getPacks();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : packs) {
                            ClipComposer clipComposer = (ClipComposer) CollectionsKt___CollectionsKt.firstOrNull((List) ((PackComposer) obj).getClips());
                            if (clipComposer == null || (fileUri = clipComposer.getFileUri()) == null) {
                                fileUri = "";
                            }
                            if (!hashSet.contains(fileUri)) {
                                arrayList2.add(obj);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, C0TQG.LIZJ((PackComposer) it2.next()));
                        }
                        if (!arrayList3.isEmpty()) {
                            C2268221DjV.LIZ().LJIJ();
                            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS543S0200000_18(creationDataA12, (CreationData) arrayList3, (List<C761100Tmb>) 13));
                        }
                    }
                    String originResourcePath2 = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationDataA1.getEditorData().getPackData())).getOriginDataList())).getOriginResourcePath();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (InfiniPackData infiniPackData2 : creationDataA1.getEditorData().getPackData()) {
                        linkedHashMap.put(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData2.getOriginDataList())).getOriginResourcePath(), infiniPackData2);
                    }
                    List<InfiniPackData> packData2 = creationDataA1.getEditorData().getPackData();
                    ArrayList arrayList4 = new ArrayList();
                    if (((Boolean) PublishPageImportLivePhotoFromAlbum.LIZ.getValue()).booleanValue()) {
                        int i2 = 0;
                        for (Object obj2 : infiniComposer.getPacks()) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            PackComposer packComposer = (PackComposer) obj2;
                            InfiniPackData infiniPackData3 = (InfiniPackData) linkedHashMap.get(((ClipComposer) CollectionsKt___CollectionsKt.first((List) packComposer.getClips())).getFileUri());
                            Integer numValueOf = (infiniPackData3 == null || (livePhotoData = infiniPackData3.getLivePhotoData()) == null) ? null : Integer.valueOf(livePhotoData.getMode());
                            LivePhotoComposer livePhotoComposer = packComposer.getLivePhotoComposer();
                            boolean z = !Intrinsics.areEqual(numValueOf, livePhotoComposer != null ? Integer.valueOf(livePhotoComposer.getMode()) : null);
                            if (infiniPackData3 == null || z) {
                                String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                infiniPackData3 = new InfiniPackData(string, new InfiniClipOriginalData(InfiniResourceMode.NONE, InfiniResourceFrom.NONE, 1.0f, 10000, -1, -1, 0L, null, null, 0, -1, -1, -1, -1, "", false, false, false, -1, "", "", false, null, -1, -1, null, null, -1L, null, null, false, 0L, null, null, null, new ArrayList(), null, false), InfiniPackDataKt.LIZIZ(packComposer), new ArrayList(), null, null, null, new InfiniPackCoverModel(null, false, null, false, -1, "", "", false, new ArrayList(), new ArrayList(), false), null, new ArrayList(), new InfiniFilterData(CollectionsKt__CollectionsKt.emptyList()), new InfiniAdvanceEditEffectData(new ArrayList()), null, new ArrayList(), new InfiniPackSyntheticData(1080, 1920, 1080, 1920, false, 0, 0, 0, null, 0, false, false, -1, new UploadData.Image("", "", 0, 0, -1, null, null), new UploadData.Video("", "", 0, 0, -1, null, new UploadData.Image("", "", 0, 0, -1, null, null), 0, false, 0, 0, 0, 0), null), InfiniResourceMode.NONE, packComposer.getType(), InfiniPackFrameMode.NONE, new InfiniPackStickerData(new ArrayList(), 0, null, new InteractStickerData(new CopyOnWriteArrayList()), new GrootStickerModel(), null, null, new ArrayList(), null), new InfiniAdvanceEditorData(null, null), null, null, new InfiniAdjustData(1.0f, 0.0f, 0.0f, 0), null, new InfiniEditStateData(false, false, false, false, false, false, false, false, false, false, false, false, false, false), null, new InfiniEditEffectData(new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null), "", "", new StickerInfo(), new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null), new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)), new SlideEffectMusicModel(false, false, null, false, 1.0f, null), new EditImageTemplateModel("", null, false, null, null), new AlbumAutoFilmCCGModel(false, "", null, null, false), new GeneralPostThemeCCGModel(false, "general_post", null, null, null), null, null, null, null, false, new DynamicTemplateInfo(null, 0L, -1L, null, false)), new InfiniBeautyData(new ArrayList(), false), null, null, null, null, new InfiniPackSecurityData(null, null, null), new InfiniPackBrushData(-1.0f, -1.0f, 0), new InfiniSmartBeautyData(false, false, null), new AIImageExpandData(0, null, null, null), InfiniPacType.NORMAL, null, null, new InfiniEraseData(false, false, false, false, false, "", "", "", null), new InfiniAiEnhanceData(1, -1.0f, null, null, null, null, null, null), new InfiniAiCommonData(new LinkedList(), new LinkedList(), "", "", 0.0f), null, null, null);
                                if (!CreationReviewerExtKt.LLLZ(creationDataA1)) {
                                    Pair<Integer, Integer> pairLIZIZ = C0LLV.LIZIZ();
                                    Pair pair = TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData3.getOriginDataList())).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData3.getOriginDataList())).getRotatedHeight()));
                                    infiniPackData3.getSyntheticData().setCanvasWidthOnSurface(pairLIZIZ.getFirst().intValue());
                                    infiniPackData3.getSyntheticData().setCanvasHeightOnSurface(RangesKt___RangesKt.coerceAtMost((int) ((((Number) pair.getSecond()).intValue() / ((Number) pair.getFirst()).intValue()) * pairLIZIZ.getFirst().floatValue()), pairLIZIZ.getSecond().intValue()));
                                    infiniPackData3.getSyntheticData().setOriginalWidthOnSurface(((Number) pair.getFirst()).intValue());
                                    infiniPackData3.getSyntheticData().setOriginalHeightOnSurface(((Number) pair.getSecond()).intValue());
                                    infiniPackData3.getSyntheticData().setUseCanvasSize(true);
                                    infiniPackData3.getSyntheticData().setExportSizeType(1);
                                }
                                LivePhotoComposer livePhotoComposer2 = packComposer.getLivePhotoComposer();
                                if (livePhotoComposer2 != null) {
                                    InfiniPackLivePhotoData.Companion.getClass();
                                    infiniPackData3.setLivePhotoData(C1880810yw0.LIZ(livePhotoComposer2));
                                }
                                C2268221DjV.LIZ().LJJIIJ().LJIL(packComposer, infiniPackData3);
                            }
                            ImagesPublishCoverComponent.s0(imagesPublishCoverComponent.w, infiniComposer.getPacks().size(), infiniPackData3);
                            if (!imagesPublishCoverComponent.H) {
                                if (i2 < 0 || i2 >= packData2.size()) {
                                    imagesPublishCoverComponent.H = true;
                                } else {
                                    InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) packData2.get(i2).getOriginDataList());
                                    String originResourcePath3 = infiniClipOriginalData != null ? infiniClipOriginalData.getOriginResourcePath() : null;
                                    InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData3.getOriginDataList());
                                    if (!TextUtils.equals(originResourcePath3, infiniClipOriginalData2 != null ? infiniClipOriginalData2.getOriginResourcePath() : null)) {
                                        imagesPublishCoverComponent.H = true;
                                    }
                                }
                            }
                            arrayList4.add(infiniPackData3);
                            i2 = i3;
                        }
                    } else {
                        int i4 = 0;
                        for (Object obj3 : infiniComposer.getPacks()) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            PackComposer packComposer2 = (PackComposer) obj3;
                            Object obj4 = linkedHashMap.get(((ClipComposer) CollectionsKt___CollectionsKt.first((List) packComposer2.getClips())).getFileUri());
                            Object obj5 = obj4;
                            if (obj4 == null) {
                                String string2 = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                InfiniPackData infiniPackData4 = new InfiniPackData(string2, new InfiniClipOriginalData(InfiniResourceMode.NONE, InfiniResourceFrom.NONE, 1.0f, 10000, -1, -1, 0L, null, null, 0, -1, -1, -1, -1, "", false, false, false, -1, "", "", false, null, -1, -1, null, null, -1L, null, null, false, 0L, null, null, null, new ArrayList(), null, false), InfiniPackDataKt.LIZIZ(packComposer2), new ArrayList(), null, null, null, new InfiniPackCoverModel(null, false, null, false, -1, "", "", false, new ArrayList(), new ArrayList(), false), null, new ArrayList(), new InfiniFilterData(CollectionsKt__CollectionsKt.emptyList()), new InfiniAdvanceEditEffectData(new ArrayList()), null, new ArrayList(), new InfiniPackSyntheticData(1080, 1920, 1080, 1920, false, 0, 0, 0, null, 0, false, false, -1, new UploadData.Image("", "", 0, 0, -1, null, null), new UploadData.Video("", "", 0, 0, -1, null, new UploadData.Image("", "", 0, 0, -1, null, null), 0, false, 0, 0, 0, 0), null), InfiniResourceMode.NONE, packComposer2.getType(), InfiniPackFrameMode.NONE, new InfiniPackStickerData(new ArrayList(), 0, null, new InteractStickerData(new CopyOnWriteArrayList()), new GrootStickerModel(), null, null, new ArrayList(), null), new InfiniAdvanceEditorData(null, null), null, null, new InfiniAdjustData(1.0f, 0.0f, 0.0f, 0), null, new InfiniEditStateData(false, false, false, false, false, false, false, false, false, false, false, false, false, false), null, new InfiniEditEffectData(new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null), "", "", new StickerInfo(), new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null), new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)), new SlideEffectMusicModel(false, false, null, false, 1.0f, null), new EditImageTemplateModel("", null, false, null, null), new AlbumAutoFilmCCGModel(false, "", null, null, false), new GeneralPostThemeCCGModel(false, "general_post", null, null, null), null, null, null, null, false, new DynamicTemplateInfo(null, 0L, -1L, null, false)), new InfiniBeautyData(new ArrayList(), false), null, null, null, null, new InfiniPackSecurityData(null, null, null), new InfiniPackBrushData(-1.0f, -1.0f, 0), new InfiniSmartBeautyData(false, false, null), new AIImageExpandData(0, null, null, null), InfiniPacType.NORMAL, null, null, new InfiniEraseData(false, false, false, false, false, "", "", "", null), new InfiniAiEnhanceData(1, -1.0f, null, null, null, null, null, null), new InfiniAiCommonData(new LinkedList(), new LinkedList(), "", "", 0.0f), null, null, null);
                                if (!CreationReviewerExtKt.LLLZ(creationDataA1)) {
                                    Pair<Integer, Integer> pairLIZIZ2 = C0LLV.LIZIZ();
                                    Pair pair2 = TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData4.getOriginDataList())).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData4.getOriginDataList())).getRotatedHeight()));
                                    infiniPackData4.getSyntheticData().setCanvasWidthOnSurface(pairLIZIZ2.getFirst().intValue());
                                    infiniPackData4.getSyntheticData().setCanvasHeightOnSurface(RangesKt___RangesKt.coerceAtMost((int) ((((Number) pair2.getSecond()).intValue() / ((Number) pair2.getFirst()).intValue()) * pairLIZIZ2.getFirst().floatValue()), pairLIZIZ2.getSecond().intValue()));
                                    infiniPackData4.getSyntheticData().setOriginalWidthOnSurface(((Number) pair2.getFirst()).intValue());
                                    infiniPackData4.getSyntheticData().setOriginalHeightOnSurface(((Number) pair2.getSecond()).intValue());
                                    infiniPackData4.getSyntheticData().setUseCanvasSize(true);
                                    infiniPackData4.getSyntheticData().setExportSizeType(1);
                                }
                                LivePhotoComposer livePhotoComposer3 = packComposer2.getLivePhotoComposer();
                                if (livePhotoComposer3 != null) {
                                    InfiniPackLivePhotoData.Companion.getClass();
                                    infiniPackData4.setLivePhotoData(C1880810yw0.LIZ(livePhotoComposer3));
                                }
                                C2268221DjV.LIZ().LJJIIJ().LJIL(packComposer2, infiniPackData4);
                                obj5 = infiniPackData4;
                            }
                            InfiniPackData infiniPackData5 = (InfiniPackData) obj5;
                            ImagesPublishCoverComponent.s0(imagesPublishCoverComponent.w, infiniComposer.getPacks().size(), infiniPackData5);
                            if (!imagesPublishCoverComponent.H) {
                                if (i4 < 0 || i4 >= packData2.size()) {
                                    imagesPublishCoverComponent.H = true;
                                } else {
                                    InfiniClipOriginalData infiniClipOriginalData3 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) packData2.get(i4).getOriginDataList());
                                    String originResourcePath4 = infiniClipOriginalData3 != null ? infiniClipOriginalData3.getOriginResourcePath() : null;
                                    InfiniClipOriginalData infiniClipOriginalData4 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData5.getOriginDataList());
                                    if (!TextUtils.equals(originResourcePath4, infiniClipOriginalData4 != null ? infiniClipOriginalData4.getOriginResourcePath() : null)) {
                                        imagesPublishCoverComponent.H = true;
                                    }
                                }
                            }
                            arrayList4.add(infiniPackData5);
                            i4 = i5;
                        }
                    }
                    int i6 = 0;
                    for (Object obj6 : creationDataA1.getEditorData().getPackData()) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        InfiniPackData infiniPackData6 = (InfiniPackData) obj6;
                        if (InfiniPackDataReviewerExtKt.LJJLIIIJ(infiniPackData6)) {
                            arrayList4.add(i6, infiniPackData6);
                        }
                        if (C760300TlJ.LIZIZ(infiniPackData6)) {
                            arrayList4.add(i6, infiniPackData6);
                        }
                        i6 = i7;
                    }
                    creationDataA1.getEditorData().syncPackData(arrayList4);
                    if (packData2.size() != arrayList4.size()) {
                        imagesPublishCoverComponent.H = true;
                    }
                    if (!TextUtils.equals(originResourcePath2, ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationDataA1.getEditorData().getPackData())).getOriginDataList())).getOriginResourcePath())) {
                        CoverPublishModel coverPublishModel = creationDataA1.getPublishModel().getCoverPublishModel();
                        if (coverPublishModel != null && (effectTextModel = coverPublishModel.getEffectTextModel()) != null) {
                            effectTextModel.reset();
                        }
                        creationDataA1.getPublishModel().setCoverChanged(true);
                        CoverExtKt.LJIJI(creationDataA1, creationDataA1.getEditorData().getPackData().get(0).getCoverUrl());
                    }
                    if (imagesPublishCoverComponent.H) {
                        C2268221DjV.LIZ().LJIIL().LIZ(creationDataA1);
                        C0TMB c0tmbP0 = imagesPublishCoverComponent.P0();
                        if (c0tmbP0 != null) {
                            c0tmbP0.fz0();
                        }
                        if (CoverExtKt.LIZLLL(creationDataA1) != null) {
                            InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationDataA1);
                            if (!Intrinsics.areEqual(infiniPackDataLIZLLL != null ? infiniPackDataLIZLLL.getUuid() : null, ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) arrayList4)).getUuid())) {
                                imagesPublishCoverComponent.b1(CoverExtKt.LIZLLL(creationDataA1), CoverExtKt.LJIIIZ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) arrayList4)), false, ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) arrayList4)).getUuid());
                            }
                        }
                    }
                    HashMap<String, List<String>> map = C0TXK.LIZ;
                    C0TXK.LIZIZ(creationDataA1, infiniComposer.getPacks());
                    imagesPublishCoverComponent.Q0(creationDataA1);
                    InterfaceC760050Tku interfaceC760050TkuD0 = imagesPublishCoverComponent.D0();
                    if (interfaceC760050TkuD0 != null) {
                        interfaceC760050TkuD0.Hl();
                    }
                    imagesPublishCoverComponent.U0();
                    if (imagesPublishCoverComponent.I) {
                        SceneExtensionsKt.LIZLLL(imagesPublishCoverComponent.N0(), new Runnable() { // from class: X.0Tkj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0TMB c0tmbP02 = imagesPublishCoverComponent.P0();
                                if (c0tmbP02 != null) {
                                    c0tmbP02.GX0(new C758990TjC(0));
                                }
                            }
                        }, 50L);
                    }
                    imagesPublishCoverComponent.B0().LIZLLL(imagesPublishCoverComponent.F0(), C760020Tkr.LIZ);
                }
                DraftAndPublishApi draftAndPublishApiA0 = this.LIZ.A0();
                if (draftAndPublishApiA0 != null) {
                    draftAndPublishApiA0.WX0();
                }
                ImagesPublishCoverComponent imagesPublishCoverComponent2 = this.LIZ;
                InterfaceC760270TlG interfaceC760270TlG = (InterfaceC760270TlG) imagesPublishCoverComponent2.g.getValue(imagesPublishCoverComponent2, ImagesPublishCoverComponent.f12598J[5]);
                if (interfaceC760270TlG != null) {
                    interfaceC760270TlG.u51();
                }
            }
        });
        B0().LJ(RequestToken.IMAGE_GROUP_CHOOSE_COVER, new InterfaceC761520TnH() { // from class: X.0Tkk
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJI(intent);
                this.LIZ.W0(i, intent);
            }
        });
        B0().LJ(RequestToken.IMAGE_GROUP_PREVIEW_MEDIA, new InterfaceC761520TnH() { // from class: X.0Tka
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) {
                CreationData creationData;
                InfiniProjectData editorData;
                if (i != 1000) {
                    if (i != 1001) {
                        if (i != 1004) {
                            if (i == 1005) {
                                LargeTransaction.LIZ.getClass();
                                LargeTransaction.LJI(intent);
                                InfiniAudioModel audioData = null;
                                if (intent != null) {
                                    creationData = (CreationData) intent.getParcelableExtra("video_edit_model_creation_data");
                                } else {
                                    creationData = null;
                                }
                                InfiniProjectData editorData2 = this.LIZ.a1().getEditorData();
                                if (creationData != null && (editorData = creationData.getEditorData()) != null) {
                                    audioData = editorData.getAudioData();
                                }
                                editorData2.syncAudioData(audioData);
                                return;
                            }
                            return;
                        }
                        if (C0T4D.LIZ()) {
                            ImagesPublishCoverComponent imagesPublishCoverComponent = this.LIZ;
                            C0TD2 c0td2 = (C0TD2) imagesPublishCoverComponent.o.getValue(imagesPublishCoverComponent, ImagesPublishCoverComponent.f12598J[13]);
                            if (c0td2 == null) {
                                return;
                            }
                            c0td2.bU0(QuickStoryPublishScene.PREVIEW_PAGE);
                            return;
                        }
                        DraftAndPublishApi draftAndPublishApiA0 = this.LIZ.A0();
                        if (draftAndPublishApiA0 == null) {
                            return;
                        }
                        draftAndPublishApiA0.xj0(DraftAndPublishApi.PublishFrom.PREVIEW_PAGE);
                        return;
                    }
                    LargeTransaction.LIZ.getClass();
                    LargeTransaction.LJI(intent);
                    this.LIZ.W0(-1, intent);
                    return;
                }
                C711550Ros.LIZ(intent, this.LIZ.a1());
                DraftAndPublishApi draftAndPublishApiA02 = this.LIZ.A0();
                if (draftAndPublishApiA02 == null) {
                    return;
                }
                draftAndPublishApiA02.zI(DraftAndPublishApi.PublishFrom.PREVIEW_PAGE);
            }
        });
        B0().LJ(RequestToken.IMAGE_GROUP_EDIT, new InterfaceC761520TnH() { // from class: X.0Tkn
            @Override // X.InterfaceC761520TnH
            public final void LIZ(int i, Intent intent) {
                this.LIZ.X0(i, intent);
            }
        });
        C759820TkX c759820TkXB02 = B0();
        Object value = this.x.getValue();
        if (value != null) {
            if (!c759820TkXB02.LJFF.contains(value)) {
                c759820TkXB02.LJFF.add(value);
            }
        } else {
            c759820TkXB02.getClass();
        }
        C680160QfL c680160QfL = this.j;
        KProperty<?>[] kPropertyArr = f12598J;
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) c680160QfL.getValue(this, kPropertyArr[8]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDIi1 = interfaceC429780GmT.ii1()) != null) {
            interfaceC429620GmDIi1.LIZIZ((InterfaceC429660GmH) this.y.getValue());
        }
        C759820TkX c759820TkXB03 = B0();
        InterfaceC760040Tkt interfaceC760040Tkt = new InterfaceC760040Tkt() { // from class: X.0Tkd
            @Override // X.InterfaceC760040Tkt
            public final void LIZ(Intent intent) {
                ImagesPublishCoverComponent imagesPublishCoverComponent = this.LIZ;
                imagesPublishCoverComponent.getClass();
                if (intent == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(imagesPublishCoverComponent), Dispatchers.getMain(), null, new ImagesPublishCoverComponent$onAddCameraMedias$1(imagesPublishCoverComponent, intent, null), 2, null);
            }
        };
        c759820TkXB03.getClass();
        Intrinsics.checkNotNullParameter(token, "token");
        if (c759820TkXB03.LIZLLL.get(token.getUniqueCode()) == null) {
            c759820TkXB03.LIZLLL.put(token.getUniqueCode(), interfaceC760040Tkt);
            if (F0().getBusinessType().LIZIZ && !this.q) {
                InterfaceC759730TkO interfaceC759730TkO = (InterfaceC759730TkO) this.l.getValue(this, kPropertyArr[10]);
                if (interfaceC759730TkO != null) {
                    interfaceC759730TkO.zS0(new InterfaceC370560EXz() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent$initCoverWhenReedit$1
                        @Override // X.InterfaceC370560EXz
                        public final void LIZIZ() {
                            if (EnableImageAlbumReeditEdit.LIZ()) {
                                this.LIZ.setState(AFLambdaS375S0000000_18.get$arr$(103));
                            }
                        }

                        @Override // X.InterfaceC370560EXz
                        public final void LIZJ(List<String> pathList) {
                            Intrinsics.checkNotNullParameter(pathList, "pathList");
                            this.LIZ.setState(new ALambdaS491S0200000_18((List) pathList, (List<String>) this.LIZ.a1(), (CreationData) 61));
                        }

                        @Override // X.InterfaceC370560EXz
                        public final void LIZ(int i, String path) {
                            Intrinsics.checkNotNullParameter(path, "path");
                            this.LIZ.setState(new ALambdaS16S1001000_18(i, path, 1));
                        }
                    });
                }
                this.E = true;
            } else {
                CreationData creationDataA1 = a1();
                if (creationDataA1.getPublishModel().getNleCoverEditDraftModel() != null) {
                    creationDataA1.getPublishModel().setCoverImageEdited(false);
                    creationDataA1.getPublishModel().setNleCoverEditDraftModel(null);
                    creationDataA1.getPublishModel().setCoverToolsInfo(null);
                    CoverExtKt.LJIJI(creationDataA1, null);
                }
                U0();
                x0();
                if (!CreationReviewerExtKt.i(a1()) && (c758340Ti9 = this.r) != null) {
                    c758340Ti9.LIZJ();
                }
                HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this);
                QmiHandler.setName2(handlerC276560Alv, "ImagesPublishCoverComponent_onCreate");
                handlerC276560Alv.postDelayed(new Runnable() { // from class: X.0Tkp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.E = true;
                    }
                }, PublishCoverProduceLimitTimeSwitch.LIZ());
            }
            this.w = a1().getEditorData().getPackData().size();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(token);
        sb.append('(');
        sb.append(token.getUniqueCode());
        sb.append(") 已经被注册");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final void t0() {
        List listV0;
        String str;
        IMetadataCacheManager$MediaType iMetadataCacheManager$MediaTypeLJJLIIIJLLLLLLLZ;
        ReeditData reeditData = F0().getReeditData();
        if (F0().getBusinessType().LIZIZ && reeditData != null && !reeditData.j) {
            return;
        }
        hideKeyboard();
        CreationData creationDataA1 = a1();
        if (!CreationReviewerExtKt.i(creationDataA1) && !CreationReviewerExtKt.LLLLZLLIL(creationDataA1) && !CreationReviewerExtKt.LLJLILLLLZIIL(creationDataA1)) {
            PublishData publishDataF0 = F0();
            if (this.F) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            MapsKt__MapsJVMKt.mapOf(TuplesKt.to("first_enter", str));
            PublishMobHelper.LJII(publishDataF0);
            this.F = true;
            if (CreationReviewerExtKt.H0(a1())) {
                InfiniPackData infiniPackData = creationDataA1.getEditorData().getPackData().get(0);
                if (infiniPackData != null && ((iMetadataCacheManager$MediaTypeLJJLIIIJLLLLLLLZ = InfiniPackDataReviewerExtKt.LJJLIIIJLLLLLLLZ(infiniPackData)) == IMetadataCacheManager$MediaType.LIVEPHOTO || iMetadataCacheManager$MediaTypeLJJLIIIJLLLLLLLZ == IMetadataCacheManager$MediaType.VIDEO)) {
                    C758380TiD.LIZ.LJ(C2274291DtI.LJ(this), 0, false, new InfiniCoverEditData(creationDataA1, 0), RequestToken.IMAGE_GROUP_CHOOSE_COVER.getUniqueCode());
                    return;
                } else {
                    C717980RzF.LIZ(C2274291DtI.LJ(this), creationDataA1, "video_post_page", RequestToken.IMAGE_GROUP_CHOOSE_COVER.getUniqueCode());
                    return;
                }
            }
            if (CoverExtKt.LIZ(creationDataA1)) {
                C717980RzF.LIZ(C2274291DtI.LJ(this), creationDataA1, "video_post_page", RequestToken.IMAGE_GROUP_CHOOSE_COVER.getUniqueCode());
                return;
            } else {
                C717990RzG.LIZIZ(C2274291DtI.LJ(this), creationDataA1, "video_post_page", RequestToken.IMAGE_GROUP_CHOOSE_COVER.getUniqueCode());
                return;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!creationDataA1.getEditorData().getPackData().isEmpty()) {
            creationDataA1.getEditorData().setTargetPackUUID(creationDataA1.getEditorData().getPackData().get(0).getUuid());
        }
        InfiniComposer.Companion companion = InfiniComposer.Companion;
        if (companion.getFirstFrameUltraBmpData().getBitmap() == null && (listV0 = V0(F0())) != null && !listV0.isEmpty() && listV0.size() > 0) {
            int iLIZ = C759970Tkm.LIZ(C2274291DtI.LJ(this));
            String str2 = ((C752010TVc) listV0.get(0)).LIZ;
            if (str2 == null) {
                str2 = "";
            }
            companion.setFirstFrameUltraBitmap("images_publish_cover_3", z0(iLIZ, iLIZ, str2));
        }
        creationDataA1.getEditorData().getTimeStamp().recordLaunchTime(jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis);
        creationDataA1.getEditorData().setEditorPrePage("infini_skip_edit_publish");
        C2268221DjV.LIZ().LJJIIJ().LIZ(C2274291DtI.LJ(this), creationDataA1, RequestToken.IMAGE_GROUP_EDIT.getUniqueCode());
        PublishMobHelper.LJFF(F0());
    }

    @Override // X.InterfaceC748890TJc
    public final Animator CA(boolean z) {
        float f;
        if (this.A) {
            View viewFindViewById = N0().findViewById(R.id.lh9);
            Property property = View.ALPHA;
            float[] fArr = new float[1];
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            fArr[0] = f;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById, (Property<View, Float>) property, fArr);
            objectAnimatorOfFloat.setAutoCancel(true);
            return objectAnimatorOfFloat;
        }
        return null;
    }

    @Override // X.InterfaceC748890TJc
    public final void xd1(boolean z) {
        if (((InterfaceC749380TKz) this.u.getValue()).gH0()) {
            if (this.A || C0T54.LIZJ(F0())) {
                setState(new ALambdaS28S0010000_18(z, 0));
            }
        }
    }

    public static boolean T0(InfiniPackData infiniPackData) {
        InfoStickerModel infoStickerModel;
        List<StickerItemModel> list;
        SlideGenericTemplateModel slideGenericTemplateModel;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        String genericTemplateStr = null;
        if (infiniPackData != null) {
            InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel2 = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                genericTemplateStr = slideGenericTemplateModel2.getGenericTemplateStr();
            }
            if (genericTemplateStr != null) {
                InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
                if (editPageEffectData2 != null && (slideGenericTemplateModel = editPageEffectData2.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getTemplateId() != null) {
                    return true;
                }
            } else if (infiniPackData != null) {
            }
            InfiniPackStickerData stickerData = infiniPackData.getStickerData();
            if (stickerData != null && (infoStickerModel = stickerData.getInfoStickerModel()) != null && (list = infoStickerModel.stickers) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                for (StickerItemModel stickerItemModel : list) {
                    if (stickerItemModel != null && stickerItemModel.isTextTemplateSticker()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void c1(int i) {
        EffectTextModel effectTextModel;
        if (F0().getBusinessType().LIZIZ) {
            return;
        }
        CreationData creationDataA1 = a1();
        CoverExtKt.LJIJ(creationDataA1, i);
        CoverExtKt.LJIJI(creationDataA1, creationDataA1.getEditorData().getPackData().get(i).getCoverUrl());
        CoverPublishModel coverPublishModel = creationDataA1.getPublishModel().getCoverPublishModel();
        if (coverPublishModel != null && (effectTextModel = coverPublishModel.getEffectTextModel()) != null) {
            effectTextModel.reset();
        }
        creationDataA1.getPublishModel().setCoverChanged(true);
    }

    public static List V0(PublishData publishData) throws UnsupportedBranchException {
        C752010TVc c752010TVc;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                List<InfiniPackData> packData = creationData.getEditorData().getPackData();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
                int i = 0;
                for (Object obj : packData) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    InfiniPackData infiniPackData = (InfiniPackData) obj;
                    CoverExtKt.LJIILIIL(infiniPackData);
                    int i3 = 4;
                    if (i == CoverExtKt.LIZJ(creationData)) {
                        if (infiniPackData.getCoverModel().getPickFrameInfo() != null) {
                            c752010TVc = new C752010TVc(CoverExtKt.LJIIIZ(infiniPackData), InfiniPackDataReviewerExtKt.LJJLIIIJLLLLLLLZ(infiniPackData), i3);
                        } else {
                            String strLJ = CoverExtKt.LJ(creationData);
                            if (strLJ == null) {
                                strLJ = CoverExtKt.LJIIJ(infiniPackData, true);
                            }
                            c752010TVc = new C752010TVc(strLJ, InfiniPackDataReviewerExtKt.LJJLIIIJLLLLLLLZ(infiniPackData), i3);
                        }
                    } else {
                        c752010TVc = new C752010TVc(CoverExtKt.LJIIJ(infiniPackData, false), InfiniPackDataReviewerExtKt.LJJLIIIJLLLLLLLZ(infiniPackData), i3);
                    }
                    arrayList.add(c752010TVc);
                    i = i2;
                }
                return CollectionsKt___CollectionsKt.toList(arrayList);
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r20) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent.Q0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):void");
    }

    public final void X0(int i, Intent intent) {
        PublishPageParams publishPageParamsLIZ;
        PublishPageParams publishPageParamsLIZ2;
        PublishData publishData;
        PublishData publishData2 = null;
        if (i != 3000) {
            if (i == 3001) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJI(intent);
                if (intent != null) {
                    publishPageParamsLIZ2 = C0TJX.LIZ(intent);
                } else {
                    publishPageParamsLIZ2 = null;
                }
                PublishData publishDataF0 = F0();
                if (publishPageParamsLIZ2 != null) {
                    publishData = publishPageParamsLIZ2.a;
                } else {
                    publishData = null;
                }
                C0TEN.LIZIZ(publishDataF0, publishData);
                PermissionWrapper permissionWrapper = F0().getEditPermissionModel().toPermissionWrapper(new C745370T5o(F0().getCreationId()));
                InterfaceC746870TBi interfaceC746870TBiO0 = O0();
                if (interfaceC746870TBiO0 != null) {
                    interfaceC746870TBiO0.F30(new Pair<>(permissionWrapper, new C1FTD(AwemePermissionModifierTag.IMAGE_PUBLISH_COVER, F0().getCreationId(), null)));
                }
                B0().LIZLLL(F0(), C730040Sdb.LIZ);
                return;
            }
            return;
        }
        if (intent != null) {
            publishPageParamsLIZ = C0TJX.LIZ(intent);
        } else {
            publishPageParamsLIZ = null;
        }
        PublishData publishDataF02 = F0();
        if (publishPageParamsLIZ != null) {
            publishData2 = publishPageParamsLIZ.a;
        }
        C0TEN.LIZIZ(publishDataF02, publishData2);
        B0().LIZLLL(F0(), C760030Tks.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesPublishCoverComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        boolean z;
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZ(diContainer, C759820TkX.class);
        this.d = C680170QfM.LIZ(diContainer, FloatManager.class);
        this.e = C680170QfM.LIZ(diContainer, C758940Tj7.class);
        this.f = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC760270TlG.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC746870TBi.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC748370THc.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC759730TkO.class);
        this.f12599m = C680170QfM.LIZIZ(diContainer, InterfaceC759760TkR.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC760050Tku.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(461));
        ReeditData reeditData = E0().a.getReeditData();
        boolean z2 = true;
        if (reeditData != null && reeditData.j) {
            z = true;
        } else {
            z = false;
        }
        this.q = z;
        this.f12600t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 171));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 170));
        this.w = -1;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 173));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 176));
        this.z = new ALambdaS849S0100000_18(this, 175);
        Lazy lazy = PublishNewPreviewStyleExperiment.LIZ;
        if (!PublishNewPreviewStyleExperiment.LIZ(F0()) && !CreationReviewerExtKt.H0(a1())) {
            z2 = false;
        }
        this.A = z2;
        this.B = new ALambdaS849S0100000_18(this, 172);
        this.C = new ALambdaS849S0100000_18(this, 174);
        this.D = "ImagesHorizontalMediaListComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0(int r14, android.content.Intent r15) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent.W0(int, android.content.Intent):void");
    }

    public final void u0(int i, boolean z) throws UnsupportedBranchException {
        List listV0;
        String string;
        boolean z2;
        String titleText;
        Object next;
        String second;
        C758580TiX c758580TiX;
        Map<String, C758240Thz> map;
        C758240Thz c758240Thz;
        Pair<Boolean, String> pairLIZ;
        C0TMB c0tmbP0;
        LiveState liveStateI01;
        C0TMB c0tmbP02;
        this.v = i;
        if (this.A && z) {
            if (PublishNewPreviewOptimizeExperiment.LIZ() && (c0tmbP0 = P0()) != null && (liveStateI01 = c0tmbP0.i01()) != null && Intrinsics.areEqual(liveStateI01.getValue(), Boolean.TRUE) && (c0tmbP02 = P0()) != null) {
                c0tmbP02.TF(C759010TjE.LIZ);
            }
            PublishMobHelper.LJJ(F0(), i + 1, false, false, 24);
            return;
        }
        InterfaceC759730TkO interfaceC759730TkO = (InterfaceC759730TkO) this.l.getValue(this, f12598J[10]);
        if (interfaceC759730TkO != null && !this.q && !interfaceC759730TkO.L0()) {
            return;
        }
        int i2 = i + 1;
        PublishMobHelper.LJJ(F0(), i2, false, false, 24);
        hideKeyboard();
        CreationData creationDataA1 = a1();
        if (i == 0 && CoverExtKt.LIZ(creationDataA1) && !this.A && ((InterfaceC759770TkS) this.f12600t.getValue()).Eq() && !F0().getBusinessType().LIZIZ) {
            t0();
            return;
        }
        if (!CreationReviewerExtKt.i(creationDataA1) && !CreationReviewerExtKt.LLJLILLLLZIIL(creationDataA1)) {
            PublishMobHelper.LJIIJ(F0(), i2);
            PublishData publishDataF0 = F0();
            if (!(publishDataF0 instanceof EditModelPublishData)) {
                if (publishDataF0 instanceof CreationDataPublishData) {
                    String contentText = null;
                    if (C767150TwM.LIZIZ(((CreationDataPublishData) publishDataF0).getCreationData())) {
                        InfiniPackData infiniPackData = creationDataA1.getEditorData().getPackData().get(i);
                        Iterator<T> it = C758540TiT.LIZ.LIZJ(creationDataA1).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof C758580TiX) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if ((next instanceof C758580TiX) && (c758580TiX = (C758580TiX) next) != null && (map = c758580TiX.LIZ) != null && (c758240Thz = map.get(infiniPackData.getUuid())) != null && !c758240Thz.LIZIZ && (pairLIZ = c758240Thz.LIZ.LIZ()) != null) {
                            second = pairLIZ.getSecond();
                        } else {
                            second = null;
                        }
                        if (FileUtils.LIZJ(second)) {
                            InfiniComposer.Companion companion = InfiniComposer.Companion;
                            Intrinsics.checkNotNull(second);
                            companion.setFirstFrameUltraBitmap("images_publish_cover_2", C421910GZm.LIZ(400, new File(second)));
                        }
                    }
                    ReeditData reeditData = F0().getReeditData();
                    Activity activityLJ = C2274291DtI.LJ(this);
                    String uuid = creationDataA1.getEditorData().getPackData().get(i).getUuid();
                    Lazy lazy = PublishPreviewFeedComponentsStyleExperiment.LIZ;
                    String str = (String) PublishPreviewFeedComponentsStyleExperiment.LIZIZ(new ALambdaS849S0100000_18(this, 169), true);
                    if (F0().getBusinessType().LIZIZ) {
                        string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f1171f3);
                    } else {
                        string = null;
                    }
                    if (F0().getBusinessType().LIZIZ && reeditData != null && !reeditData.j) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C0TMB c0tmbP03 = P0();
                    if (c0tmbP03 != null) {
                        titleText = c0tmbP03.getTitleText();
                    } else {
                        titleText = null;
                    }
                    C0TMB c0tmbP04 = P0();
                    if (c0tmbP04 != null) {
                        contentText = c0tmbP04.getContentText();
                    }
                    C718200Rzb.LIZ(activityLJ, new AlsBridgeActivity.Params.InfiniPreview(creationDataA1, uuid, str, "images", string, z2, reeditData, titleText, contentText), Integer.valueOf(RequestToken.IMAGE_GROUP_PREVIEW_MEDIA.getUniqueCode()), PublishPreviewPageAnimationExperiment.LIZ());
                    this.G = true;
                    return;
                }
                throw new IllegalStateException();
            }
            ((EditModelPublishData) publishDataF0).getEditModel();
            throw new UnsupportedBranchException();
        }
        Z0();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i3 = 0;
        for (Object obj : creationDataA1.getEditorData().getPackData()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfiniPackData infiniPackData2 = (InfiniPackData) obj;
            if (i == i3) {
                creationDataA1.getEditorData().setTargetPackUUID(infiniPackData2.getUuid());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if ((i3 != 0 || InfiniComposer.Companion.getFirstFrameUltraBmpData().getBitmap() == null) && (listV0 = V0(F0())) != null && !listV0.isEmpty() && i3 >= 0 && i3 < listV0.size()) {
                    int iLIZ = C759970Tkm.LIZ(C2274291DtI.LJ(this));
                    InfiniComposer.Companion companion2 = InfiniComposer.Companion;
                    String str2 = ((C752010TVc) listV0.get(i3)).LIZ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    companion2.setFirstFrameUltraBitmap("images_publish_cover_1", z0(iLIZ, iLIZ, str2));
                }
                ToolsLogUtil.i(C0GHI.LIZIZ, "skipEdit bitmap const: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            }
            i3 = i4;
        }
        creationDataA1.getEditorData().getTimeStamp().recordLaunchTime(jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis);
        creationDataA1.getEditorData().setEditorPrePage("infini_skip_edit_publish");
        C2268221DjV.LIZ().LJJIIJ().LIZ(C2274291DtI.LJ(this), creationDataA1, RequestToken.IMAGE_GROUP_EDIT.getUniqueCode());
        PublishMobHelper.LJFF(F0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap z0(int i, int i2, String str) throws InterruptedException {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        C757550Tgs c757550Tgs = C757550Tgs.LIZ;
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(str)).build(), c757550Tgs);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        dataSourceFetchDecodedImage.subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yqc
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                countDownLatch.countDown();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
            @Override // com.facebook.datasource.BaseDataSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNewResultImpl(com.facebook.datasource.DataSource<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r15) {
                /*
                    r14 = this;
                    java.lang.String r0 = "dataSource"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    boolean r0 = r15.isFinished()
                    if (r0 == 0) goto Le1
                    java.lang.Object r5 = r15.getResult()
                    com.facebook.common.references.CloseableReference r5 = (com.facebook.common.references.CloseableReference) r5
                    r6 = 0
                    if (r5 == 0) goto Lb0
                    java.lang.Object r0 = r5.get()
                    boolean r0 = r0 instanceof com.facebook.imagepipeline.image.CloseableBitmap
                    if (r0 == 0) goto L80
                    java.lang.Object r0 = r5.get()
                    boolean r0 = r0 instanceof com.bytedance.fresco.heif.HeifDecoder.HeifBitmap
                    if (r0 == 0) goto L70
                    java.lang.Object r3 = r5.get()
                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.fresco.heif.HeifDecoder.HeifBitmap"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                    com.facebook.imagepipeline.image.CloseableStaticBitmap r3 = (com.facebook.imagepipeline.image.CloseableStaticBitmap) r3
                    android.graphics.Bitmap r2 = r3.getUnderlyingBitmap()
                    android.graphics.Bitmap$Config r1 = r2.getConfig()
                    boolean r0 = r2.isMutable()
                    android.graphics.Bitmap r7 = r2.copy(r1, r0)
                    int r0 = r3.getRotationAngle()
                    float r0 = (float) r0
                    if (r7 == 0) goto Lb0
                    int r10 = r7.getWidth()
                    int r11 = r7.getHeight()
                    android.graphics.Matrix r12 = new android.graphics.Matrix
                    r12.<init>()
                    r12.setRotate(r0)
                    r8 = 0
                    r9 = r8
                    r13 = r8
                    android.graphics.Bitmap r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r7, r8, r9, r10, r11, r12, r13)
                    java.lang.String r0 = "createBitmap(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
                    if (r0 != 0) goto L6b
                    r7.recycle()
                L6b:
                    kotlin.jvm.internal.Ref$ObjectRef<android.graphics.Bitmap> r7 = r1
                    if (r2 == 0) goto Lce
                    goto Lb2
                L70:
                    java.lang.Object r1 = r5.get()
                    java.lang.String r0 = "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableBitmap"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    com.facebook.imagepipeline.image.CloseableBitmap r1 = (com.facebook.imagepipeline.image.CloseableBitmap) r1
                    android.graphics.Bitmap r2 = r1.getUnderlyingBitmap()
                    goto L6b
                L80:
                    java.lang.Object r0 = r5.get()
                    boolean r0 = r0 instanceof com.facebook.imagepipeline.image.CloseableAnimatedImage
                    if (r0 == 0) goto Lb0
                    java.lang.Object r1 = r5.get()
                    java.lang.String r0 = "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableAnimatedImage"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    com.facebook.imagepipeline.image.CloseableAnimatedImage r1 = (com.facebook.imagepipeline.image.CloseableAnimatedImage) r1
                    com.facebook.imagepipeline.animated.base.AnimatedImage r0 = r1.getImage()
                    if (r0 == 0) goto Lb0
                    int r0 = r0.getFrameCount()
                    if (r0 <= 0) goto Lb0
                    X.0zAU r0 = r1.getImageResult()
                    com.facebook.common.references.CloseableReference r0 = r0.getPreviewBitmap()
                    if (r0 == 0) goto Lb0
                    java.lang.Object r2 = r0.get()
                    android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
                    goto L6b
                Lb0:
                    r2 = r6
                    goto L6b
                Lb2:
                    android.graphics.Bitmap$Config r1 = r2.getConfig()     // Catch: java.lang.Throwable -> Lbf
                    boolean r0 = r2.isMutable()     // Catch: java.lang.Throwable -> Lbf
                    android.graphics.Bitmap r6 = r2.copy(r1, r0)     // Catch: java.lang.Throwable -> Lbf
                    goto Lce
                Lbf:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.imgtemplate.PreviewBitmapManager$fetchDecodedBitmap$1"
                    java.lang.String r0 = "oneresimp"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                Lce:
                    r7.element = r6
                    r15.close()     // Catch: java.lang.Throwable -> Ld4
                    goto Ld9
                Ld4:
                    r0 = move-exception
                    com.facebook.common.references.CloseableReference.closeSafely(r5)
                    throw r0
                Ld9:
                    com.facebook.common.references.CloseableReference.closeSafely(r5)
                    java.util.concurrent.CountDownLatch r0 = r2
                    r0.countDown()
                Le1:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1877470yqc.onNewResultImpl(com.facebook.datasource.DataSource):void");
            }
        }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool());
        countDownLatch.await();
        Bitmap bitmap = (Bitmap) objectRef.element;
        if (bitmap != null) {
            return bitmap;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(str));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(C673410QMu.LIZIZ(i, i2, false));
        imageRequestBuilderNewBuilderWithSource.setLowestPermittedRequestLevel(ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE);
        CloseableReference closeableReference = (CloseableReference) C1880780yvx.LIZIZ(Fresco.getImagePipeline().fetchImageFromBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), null));
        if (closeableReference == null || closeableReference.get() == null || !(closeableReference.get() instanceof CloseableBitmap)) {
            return null;
        }
        Object obj = closeableReference.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableBitmap");
        Bitmap underlyingBitmap = ((CloseableBitmap) obj).getUnderlyingBitmap();
        return underlyingBitmap.copy(Bitmap.Config.ARGB_8888, underlyingBitmap.isMutable());
    }

    public static void s0(int i, int i2, InfiniPackData infiniPackData) {
        String nleString;
        int mode;
        Object next;
        Object next2;
        InterfaceC732090Sgu interfaceC732090SguPrevious;
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[changePackMainTrackMode] preMediaSize:");
        sb.append(i);
        sb.append(" curMediaSize:");
        sb.append(i2);
        StringBuilderCache.release(sb);
        C1G59.LJFF(c0ghi, "ImagesPublishCoverComponent");
        if (i >= 0 && InfiniPackDataReviewerExtKt.LJJJLZIJ(infiniPackData) && StudioLivePhotoCompileSwitch.LIZ().getMoveUpArouseThumbnailPanel() && (nleString = infiniPackData.getNleString()) != null && nleString.length() != 0) {
            PackEditor packEditorLIZ = C0SR6.LIZ(nleString);
            InfiniPackLivePhotoData livePhotoData = infiniPackData.getLivePhotoData();
            if (livePhotoData != null) {
                mode = livePhotoData.getMode();
            } else {
                mode = 3;
            }
            Iterator<T> it = packEditorLIZ.LJIIJ().LLJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InterfaceC732090Sgu) next).getResourceInfo().getSecond().intValue() == 3) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) next;
            Iterator<T> it2 = packEditorLIZ.LJIIJ().LLJ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (((InterfaceC732090Sgu) next2).getResourceInfo().getSecond().intValue() == 1) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) next2;
            List<InterfaceC732090Sgu> listLLJ = packEditorLIZ.LJIIJ().LLJ();
            ListIterator<InterfaceC732090Sgu> listIterator = listLLJ.listIterator(listLLJ.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    interfaceC732090SguPrevious = listIterator.previous();
                    if (interfaceC732090SguPrevious.getResourceInfo().getSecond().intValue() == 3) {
                        break;
                    }
                } else {
                    interfaceC732090SguPrevious = null;
                    break;
                }
            }
            InterfaceC732090Sgu interfaceC732090Sgu3 = interfaceC732090SguPrevious;
            if (interfaceC732090Sgu2 != null && interfaceC732090Sgu != null && interfaceC732090Sgu3 != null) {
                if (mode != 1) {
                    if (mode != 2) {
                        if (mode == 3) {
                            PackEditor.LIZ(packEditorLIZ);
                            interfaceC732090Sgu.setEnable(false);
                            interfaceC732090Sgu2.setEnable(true);
                            interfaceC732090Sgu3.setEnable(false);
                            NLELivePhotoType nLELivePhotoType = NLELivePhotoType.LIVE_UNKOWN;
                            interfaceC732090Sgu.LJJIII(nLELivePhotoType, null);
                            interfaceC732090Sgu2.LJJIII(nLELivePhotoType, null);
                            interfaceC732090Sgu3.LJJIII(nLELivePhotoType, null);
                            packEditorLIZ.LIZIZ();
                        }
                    } else {
                        PackEditor.LIZ(packEditorLIZ);
                        if (i2 > 1) {
                            interfaceC732090Sgu.setEnable(true);
                            interfaceC732090Sgu2.setEnable(false);
                            interfaceC732090Sgu3.setEnable(true);
                        } else {
                            interfaceC732090Sgu.setEnable(true);
                            interfaceC732090Sgu2.setEnable(false);
                            interfaceC732090Sgu3.setEnable(false);
                        }
                        NLELivePhotoType nLELivePhotoType2 = NLELivePhotoType.LIVE_UNKOWN;
                        interfaceC732090Sgu.LJJIII(nLELivePhotoType2, null);
                        interfaceC732090Sgu2.LJJIII(nLELivePhotoType2, null);
                        interfaceC732090Sgu3.LJJIII(nLELivePhotoType2, null);
                        packEditorLIZ.LIZIZ();
                    }
                } else {
                    PackEditor.LIZ(packEditorLIZ);
                    if (i2 > 1) {
                        interfaceC732090Sgu.setEnable(true);
                        interfaceC732090Sgu2.setEnable(false);
                        interfaceC732090Sgu3.setEnable(false);
                        NLELivePhotoType nLELivePhotoType3 = NLELivePhotoType.LIVE_UNKOWN;
                        interfaceC732090Sgu.LJJIII(nLELivePhotoType3, null);
                        interfaceC732090Sgu2.LJJIII(nLELivePhotoType3, null);
                        interfaceC732090Sgu3.LJJIII(nLELivePhotoType3, null);
                    } else {
                        interfaceC732090Sgu.setEnable(true);
                        interfaceC732090Sgu2.setEnable(true);
                        interfaceC732090Sgu3.setEnable(false);
                        NLELivePhotoType nLELivePhotoType4 = NLELivePhotoType.LIVE_VIDEO;
                        interfaceC732090Sgu.LJJIII(nLELivePhotoType4, null);
                        interfaceC732090Sgu2.LJJIII(NLELivePhotoType.LIVE_IMAGE, null);
                        interfaceC732090Sgu3.LJJIII(nLELivePhotoType4, null);
                    }
                    packEditorLIZ.LIZIZ();
                }
                INLETrackEditor iNLETrackEditorLJIIJ = packEditorLIZ.LJIIJ();
                C760190Tl8 c760190Tl8 = LivePhotoRuntimeMode.Companion;
                Integer numValueOf = Integer.valueOf(mode);
                c760190Tl8.getClass();
                iNLETrackEditorLJIIJ.LLF(C760190Tl8.LIZ(numValueOf));
                ToolsExtKt.runInUIThread(new ALambdaS542S0200000_17(packEditorLIZ, infiniPackData, 36));
            }
        }
    }

    public final void b1(final InfiniPackData infiniPackData, String str, final boolean z, String str2) {
        String uuid;
        C0S6T c0s6t = C0S6T.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateThumbnailData updateCover: path:");
        sb.append(str);
        sb.append(" uuid = ");
        sb.append(str2);
        sb.append(" cover pack: ");
        if (infiniPackData != null) {
            uuid = infiniPackData.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
        if (infiniPackData == null || !CoverExtKt.LIZ(a1())) {
            return;
        }
        CoverExtKt.LJIILIIL(infiniPackData);
        CoverExtKt.LJIILJJIL(null, infiniPackData, str);
        if (str2 != null) {
            infiniPackData.setUuid(str2);
        }
        C758340Ti9 c758340Ti9 = this.s;
        if (c758340Ti9 != null) {
            c758340Ti9.LIZ();
        }
        infiniPackData.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(true);
        C758340Ti9 c758340Ti92 = new C758340Ti9(a1(), CollectionsKt__CollectionsKt.mutableListOf(infiniPackData));
        c758340Ti92.LIZ = new InterfaceC758280Ti3() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent$updateCover$3$1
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
                ImagesPublishCoverComponent imagesPublishCoverComponent = this.LIZ;
                InterfaceC759760TkR interfaceC759760TkR = (InterfaceC759760TkR) imagesPublishCoverComponent.f12599m.getValue(imagesPublishCoverComponent, ImagesPublishCoverComponent.f12598J[11]);
                if (interfaceC759760TkR != null) {
                    interfaceC759760TkR.I50();
                }
                ImagesPublishCoverComponent imagesPublishCoverComponent2 = this.LIZ;
                imagesPublishCoverComponent2.E = true;
                InterfaceC748370THc interfaceC748370THcI0 = imagesPublishCoverComponent2.I0();
                if (interfaceC748370THcI0 != null) {
                    interfaceC748370THcI0.VL();
                }
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZ(String coverPath) {
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                C0S6T c0s6t2 = C0S6T.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[updateCover] publishCoverPathProductSuccess :coverPath = ");
                sb2.append(coverPath);
                C1G59.LJIILIIL(c0s6t2, StringBuilderCache.release(sb2));
                CoverExtKt.LJIJI(this.LIZ.a1(), coverPath);
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZIZ(String uuid2, String coverPath, boolean z2) {
                Intrinsics.checkNotNullParameter(uuid2, "uuid");
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                C0S6T c0s6t2 = C0S6T.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[updateCover] singlePackCoverPathProductSuccess :coverPath = ");
                sb2.append(coverPath);
                C1G59.LJIILIIL(c0s6t2, StringBuilderCache.release(sb2));
                CreationData creationDataA1 = this.LIZ.a1();
                InfiniPackData infiniPackData2 = infiniPackData;
                ImagesPublishCoverComponent imagesPublishCoverComponent = this.LIZ;
                CoverExtKt.LJIJI(creationDataA1, coverPath);
                infiniPackData2.setCoverUrl(coverPath);
                imagesPublishCoverComponent.postState(new ALambdaS69S1000000_18(coverPath, 8));
                DraftAndPublishApi draftAndPublishApiA0 = this.LIZ.A0();
                if (draftAndPublishApiA0 != null) {
                    draftAndPublishApiA0.cancelPrePublish("choose_cover");
                }
                DraftAndPublishApi draftAndPublishApiA02 = this.LIZ.A0();
                if (draftAndPublishApiA02 != null) {
                    draftAndPublishApiA02.WX0();
                }
                if (z) {
                    infiniPackData.getCoverModel().setPickFrameInfo(null);
                }
            }
        };
        c758340Ti92.LIZJ();
        this.s = c758340Ti92;
    }
}
