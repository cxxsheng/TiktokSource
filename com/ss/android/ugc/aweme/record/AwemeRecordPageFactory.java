package com.ss.android.ugc.aweme.record;

import X.AbstractC1386510m4k;
import X.AbstractC716790RxK;
import X.C0GRI;
import X.C0GW1;
import X.C0QR0;
import X.C0R1F;
import X.C0R9S;
import X.C0S0P;
import X.C1339120kqJ;
import X.C1369710lde;
import X.C1395420mJ7;
import X.C1826370xWC;
import X.C1G59;
import X.C2252381Cz3;
import X.C2269431DlS;
import X.C2274301DtJ;
import X.C682140QiX;
import X.C685860QoX;
import X.C686290QpE;
import X.C686960QqJ;
import X.C687860Qrl;
import X.C689640Qud;
import X.C690170QvU;
import X.C690850Qwa;
import X.C692300Qyv;
import X.C701330RWe;
import X.C716760RxH;
import X.C763150Tpu;
import X.InterfaceC1825350xUY;
import X.InterfaceC1825450xUi;
import X.InterfaceC420350GTm;
import X.InterfaceC420390GTq;
import X.InterfaceC424010GdA;
import X.InterfaceC424300Gdd;
import X.InterfaceC425300GfF;
import X.InterfaceC675780QVx;
import X.InterfaceC682730QjU;
import X.InterfaceC683150QkA;
import X.InterfaceC684770Qmm;
import X.InterfaceC685780QoP;
import X.InterfaceC686120Qox;
import X.InterfaceC686340QpJ;
import X.InterfaceC686350QpK;
import X.InterfaceC686360QpL;
import X.InterfaceC686370QpM;
import X.InterfaceC686390QpO;
import X.InterfaceC686860Qq9;
import X.InterfaceC688380Qsb;
import X.InterfaceC689670Qug;
import X.InterfaceC690700QwL;
import X.InterfaceC690730QwO;
import X.InterfaceC690920Qwh;
import X.InterfaceC691090Qwy;
import X.InterfaceC691100Qwz;
import X.InterfaceC691150Qx4;
import X.InterfaceC693610R2m;
import X.InterfaceC700250RSa;
import X.InterfaceC740100Stp;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.InspireBottomFusionCreateSwitchComponent;
import com.ss.android.ugc.aweme.camera.CameraLeakCheckLogicComponent;
import com.ss.android.ugc.aweme.closefriends.entrance.CloseFriendsInviteLogicComponent;
import com.ss.android.ugc.aweme.closefriends.entrance.MomentEntranceLogicComponent;
import com.ss.android.ugc.aweme.creationtool.StickerArbiterKt;
import com.ss.android.ugc.aweme.image.ImageAlbumUseTemplateAnchor;
import com.ss.android.ugc.aweme.orientation.RecordIconsRotateAnimComponent;
import com.ss.android.ugc.aweme.property.LoraPortraitSupportManage;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.SingleCreationLazyMaskView;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.record.AwemeRecordPageFactory;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.aweme.setting.EnableInfiniNativeText;
import com.ss.android.ugc.aweme.setting.InspirationTabSupportSearch;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHd;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.RecordingOperationPanel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordActivityDelegateComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.SupportRecordComponentsLoadOnDemand;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.TakePhotoModeComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.ToolsRecordPageComponentsLazyLoadFix;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.sub.record.RecordUIFrameLogComponents;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordFriendsDailyMaskComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerCategoryTabView;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel;
import com.ss.android.ugc.aweme.story.quickshoot.QuickShootControlProgressComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarScene;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotComponent;
import com.ss.android.ugc.gamora.recorder.inspire.InspireBottomAICreationEntranceComponent;
import com.ss.android.ugc.gamora.recorder.inspire.InspireLogicComponent;
import com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchComponent;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene;
import com.ss.android.ugc.gamora.recorder.note.NoteCreationComponent;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent;
import com.ss.android.ugc.gamora.recorder.progress.root.RecordControlProgressRootComponent;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent;
import com.ss.android.ugc.gamora.recorder.text.RecordTextInputUIComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.root.RecordToolbarRootComponent;
import com.ss.android.ugc.gamora.recorder.volumekeyrecord.VolumeKeyRecordLogicComponent;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class AwemeRecordPageFactory implements InterfaceC689670Qug {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(422));

    /* JADX WARN: Removed duplicated region for block: B:142:0x0e6f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0eaf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0174  */
    @Override // X.InterfaceC689670Qug
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.als.dsl.AlsComponentBuilder r30, X.C689640Qud r31, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r32, android.os.Bundle r33, X.C692300Qyv r34) {
        /*
            Method dump skipped, instructions count: 3830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.record.AwemeRecordPageFactory.LIZIZ(com.bytedance.als.dsl.AlsComponentBuilder, X.0Qud, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, android.os.Bundle, X.0Qyv):void");
    }

    @Override // X.InterfaceC689670Qug
    public final void LIZ(C2274301DtJ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZIZ = true;
        config.LIZ = SupportRecordComponentsLoadOnDemand.LIZ();
        config.LIZJ = Boolean.FALSE.booleanValue();
    }

    @Override // X.InterfaceC689670Qug
    public final void LIZLLL(C716760RxH builder, final C689640Qud parentScene, final ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(C0S0P.class, null, new AbstractC716790RxK<C0S0P>() { // from class: X.0Qpj
            @Override // X.AbstractC716790RxK
            public final C0S0P LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return C697650RIa.LIZ(SceneExtensionsKt.LJ(parentScene));
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(IRecordingOperationPanel.class, null, new AbstractC716790RxK<IRecordingOperationPanel>() { // from class: X.0Qpn
            @Override // X.AbstractC716790RxK
            public final IRecordingOperationPanel LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return new RecordingOperationPanel(container, parentScene);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(C1826370xWC.class, null, new AbstractC716790RxK<C1826370xWC>() { // from class: X.0Qpl
            @Override // X.AbstractC716790RxK
            public final C1826370xWC LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return StickerArbiterKt.LIZ((FragmentActivity) container.LJII(null, FragmentActivity.class), (InterfaceC687550QrG) container.LJII(null, InterfaceC687550QrG.class), container, shortVideoContext);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(InterfaceC1825450xUi.class, null, new AbstractC716790RxK<InterfaceC1825450xUi>() { // from class: X.0RGx
            @Override // X.AbstractC716790RxK
            public final InterfaceC1825450xUi LIZIZ(ObjectContainer container) {
                boolean zBooleanValue;
                FeatureConfig featureConfig;
                PageCamera pageCamera;
                FeatureCamera feature;
                FeatureCameraEffect effect;
                Boolean filterBusiness;
                Intrinsics.checkNotNullParameter(container, "container");
                LifecycleOwner lifecycleOwner = (LifecycleOwner) container.LJII(null, LifecycleOwner.class);
                InterfaceC700130RRo interfaceC700130RRoB = ((IStickerModule) container.LJII(null, C0RHL.class)).B();
                InterfaceC691960QyN interfaceC691960QyNZ = ((IStickerModule) container.LJII(null, C0RHL.class)).z();
                Object objLJII = container.LJII(null, C0GDR.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                C1370200leR c1370200leR = new C1370200leR((C0GDR) objLJII);
                C694510R5y c694510R5yKf = ((InterfaceC697230RGk) container.LJII(null, C0RHL.class)).Kf();
                Creation creation = shortVideoContext.U6;
                if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (effect = feature.getEffect()) != null && (filterBusiness = effect.getFilterBusiness()) != null) {
                    zBooleanValue = filterBusiness.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return new SearchStickerViewModel(lifecycleOwner, interfaceC700130RRoB, interfaceC691960QyNZ, c1370200leR, c694510R5yKf, true, zBooleanValue, null);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(InterfaceC700250RSa.class, null, new AbstractC716790RxK<InterfaceC700250RSa>() { // from class: X.0Qq1
            @Override // X.AbstractC716790RxK
            public final InterfaceC700250RSa LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return new C0RGU((LifecycleOwner) container.LJII(null, LifecycleOwner.class), ((IStickerModule) container.LJII(null, C0RHL.class)).B(), (C689270Qu2) this.LIZIZ.LIZ.getValue());
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(InterfaceC1825350xUY.class, null, new AbstractC716790RxK<InterfaceC1825350xUY<C1369710lde, Fragment>>() { // from class: X.0RHD
            @Override // X.AbstractC716790RxK
            public final InterfaceC1825350xUY<C1369710lde, Fragment> LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                C0RHG c0rhg = new C0RHG(AFLambdaS371S0000000_16.get$arr$(146));
                c0rhg.LIZ("sticker_category:favorite", new C1823360xRL((LifecycleOwner) container.LJII(null, LifecycleOwner.class), (InterfaceC288860BDt) container.LJII(null, InterfaceC288860BDt.class), ((IStickerModule) container.LJII(null, C0RHL.class)).B(), (C0G7D) container.LJIILIIL(null, C0G7D.class), (C0R3E) container.LJII(null, C0R3E.class)));
                Object objLJII = container.LJII(null, FragmentActivity.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                FragmentActivity fragmentActivity = (FragmentActivity) objLJII;
                LifecycleOwner lifecycleOwnerLJIIIIZZ = C0R66.LJIIIIZZ(container, fragmentActivity);
                InterfaceC1825450xUi interfaceC1825450xUi = (InterfaceC1825450xUi) container.LJII(null, InterfaceC1825450xUi.class);
                AwemeRecordPageFactory awemeRecordPageFactory = this.LIZIZ;
                awemeRecordPageFactory.getClass();
                c0rhg.LIZ("sticker_category:search", new SearchStickerCategoryTabView(fragmentActivity, lifecycleOwnerLJIIIIZZ, interfaceC1825450xUi, new C0RSW(((IStickerModule) container.LJII(null, C0RHL.class)).B(), ((IStickerModule) container.LJII(null, C0RHL.class)).z(), (IStickerMob) container.LJII(null, IStickerMob.class), (C689270Qu2) awemeRecordPageFactory.LIZ.getValue(), new C1370200leR((C0GDR) container.LJII(null, C0GDR.class)), ((C1826370xWC) container.LJII(null, C1826370xWC.class)).LJIIL), (C1826370xWC) container.LJII(null, C1826370xWC.class), new ALambdaS847S0100000_16(container, 407)));
                c0rhg.LIZ("diy", new C1825310xUU() { // from class: X.0xRP
                    @Override // X.C1825310xUU, X.InterfaceC1825340xUX
                    public final InterfaceC1826730xWm<Fragment> LIZIZ(int i, C0RSW requiredDependency, C1825260xUP optionalDependency, RecyclerView.RecycledViewPool viewPool) {
                        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
                        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
                        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
                        StickerCategoryFragment stickerCategoryFragment = new StickerCategoryFragment() { // from class: X.0xRO
                            public static final /* synthetic */ int z = 0;

                            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneFullName() {
                                return "com/ss/android/ugc/gamora/recorder/sticker/diy/DiyCategoryFragment";
                            }

                            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneSimpleName() {
                                return "DiyCategoryFragment";
                            }

                            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
                            public final InterfaceC1825220xUL<Effect> HV() {
                                return new C707800Rip(this, getStickerDataManager(), getClickController(), getTagHandler(), new C414410G6q(this, getStickerDataManager()), getRequiredDependency().LJFF.LJIILIIL) { // from class: X.0Rit
                                    public final C0G8D p;

                                    @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
                                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                        super.onStateChanged(lifecycleOwner, event);
                                    }

                                    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
                                    public final InterfaceC709010Rkm<Effect> Zk1() {
                                        return new C0G7A();
                                    }

                                    @Override // X.C707800Rip, X.InterfaceC1825220xUL
                                    public final void loadData(String categoryKey) {
                                        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
                                        if (StringsKt__StringsKt.isBlank(categoryKey)) {
                                            return;
                                        }
                                        this.p.loadData(categoryKey).observe(getLifecycleOwner(), this.o);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(this, stickerDataManager, clickController, tagHandler, null, z, 16);
                                        Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                                        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
                                        Intrinsics.checkNotNullParameter(clickController, "clickController");
                                        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
                                        Intrinsics.checkNotNullParameter(refactor, "refactor");
                                        this.p = refactor;
                                    }
                                };
                            }

                            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
                            public final CategoryStickerAdapter IV() {
                                InterfaceC700130RRo stickerDataManager = getStickerDataManager();
                                InterfaceC708930Rke tagHandler = getTagHandler();
                                InterfaceC1825220xUL<Effect> listViewModel = getListViewModel();
                                C1825290xUS c1825290xUS = getRequiredDependency().LJFF;
                                InterfaceC700110RRm interfaceC700110RRm = getOptionalDependency().LIZJ;
                                getOptionalDependency().getClass();
                                return new C1824910xTq(stickerDataManager, tagHandler, listViewModel, c1825290xUS, interfaceC700110RRm, getOptionalDependency(), getCurEffectCategory(), getPosition());
                            }
                        };
                        stickerCategoryFragment.setData(i, requiredDependency, optionalDependency, viewPool);
                        return stickerCategoryFragment;
                    }
                });
                return c0rhg;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
    }

    @Override // X.InterfaceC689670Qug
    public final void LIZJ(AlsComponentBuilder builder, C689640Qud parentScene, ShortVideoContext shortVideoContext, C692300Qyv c692300Qyv) {
        C692300Qyv c692300Qyv2;
        AttachOption attachOption;
        InterfaceC675780QVx interfaceC675780QVxLJFF;
        Ratio ratioLIZ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        C1G59.LJIILJJIL(c1339120kqJ, "DMTRecordPageFactory", "create start");
        Bundle arguments = parentScene.getArguments();
        long j = 0;
        if (arguments != null) {
            j = arguments.getLong("extra_start_record_time", 0L);
        }
        C690170QvU.LIZLLL("DMTRecordPageFactory_create", shortVideoContext.getEditReportModel(), shortVideoContext.F, j, System.currentTimeMillis());
        AttachOption attachOption2 = AttachOption.IMMEDIATE;
        if (ToolsRecordPageComponentsLazyLoadFix.LIZ()) {
            if (SupportRecordComponentsLoadOnDemand.LIZ() && c692300Qyv != null) {
                attachOption = AttachOption.LAZY;
            } else {
                attachOption = attachOption2;
            }
            c692300Qyv2 = c692300Qyv;
        } else {
            c692300Qyv2 = null;
            attachOption = attachOption2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(MainRecordActivityDelegateComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC683150QkA.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption2, null, InterfaceC683150QkA.class, MainRecordActivityDelegateComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 114));
        AbstractC1386510m4k abstractC1386510m4k = builder.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder = new FeatureDSLComponentBuilder(abstractC1386510m4k, "toolbar", abstractC1386510m4k.LJ().LIZIZ);
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, c692300Qyv2, InterfaceC686860Qq9.class, RecordToolbarRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder, 120));
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, c692300Qyv2, InterfaceC690920Qwh.class, OptimizedRecordToolbarComponent.class, new ALambdaS94S0400000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, shortVideoContext, 14));
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption2, null, InterfaceC691150Qx4.class, C690850Qwa.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, 91));
        AttachOption attachOption3 = AttachOption.LAZY;
        if (C686960QqJ.LIZ(shortVideoContext)) {
            featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption3, c692300Qyv, InterfaceC693610R2m.class, RecordSettingLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, 90));
        }
        if (ToolsRecordTakePhotoHd.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(TakePhotoModeComponent.class.getName());
            sb2.append(" api ");
            sb2.append(InterfaceC691100Qwz.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC691100Qwz.class, TakePhotoModeComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 115));
        }
        CreativePermissionManager.LJJIIJ();
        C2269431DlS.LIZ("register component " + RecordPermissionComponent.class.getName() + " api " + InterfaceC682730QjU.class.getName());
        builder.LIZ.LIZ(null, attachOption2, null, InterfaceC682730QjU.class, RecordPermissionComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 84));
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            Visibility visibility = Visibility.SHOW;
            C2269431DlS.LIZ("register slotUIComponent " + RecordDockBarSlotComponent.class.getName() + " api " + InterfaceC684770Qmm.class.getName());
            builder.LIZ.LIZIZ(null, attachOption2, null, InterfaceC684770Qmm.class, RecordDockBarSlotComponent.class, RecordDockBarScene.class, R.id.voi, visibility, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 89));
        }
        if (Intrinsics.areEqual(shortVideoContext.d5, "fast_story_trigger")) {
            C2269431DlS.LIZ("register component " + RecordFriendsDailyMaskComponent.class.getName() + " api " + InterfaceC691090Qwy.class.getName());
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC691090Qwy.class, RecordFriendsDailyMaskComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 85));
        }
        if (C701330RWe.LJJIII(shortVideoContext, true)) {
            C2269431DlS.LIZ("register component " + MomentEntranceLogicComponent.class.getName() + " api " + InterfaceC686350QpK.class.getName());
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC686350QpK.class, MomentEntranceLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 116));
            if (C701330RWe.LJJIIJZLJL(shortVideoContext)) {
                C2269431DlS.LIZ("register component " + CloseFriendsInviteLogicComponent.class.getName() + " api " + C0QR0.class.getName());
                builder.LIZ.LIZ(null, attachOption2, null, C0QR0.class, CloseFriendsInviteLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 86));
            }
        }
        AbstractC1386510m4k abstractC1386510m4k2 = builder.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder2 = new FeatureDSLComponentBuilder(abstractC1386510m4k2, "record_control_progress", abstractC1386510m4k2.LJ().LIZIZ);
        featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption2, null, InterfaceC690730QwO.class, RecordControlProgressRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder2, BuildConfig.VERSION_CODE));
        if (RecordCameraFlowRefactor.LIZ()) {
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption2, null, C0R1F.class, AllInOneRecordControlProgressComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder2, parentScene, 92));
        }
        if (!RecordCameraFlowRefactor.LIZ()) {
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption2, null, C0R1F.class, QuickShootControlProgressComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder2, parentScene, 93));
        }
        featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption, c692300Qyv2, InterfaceC690700QwL.class, VolumeKeyRecordLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder2, 122));
        if (!StudioCreateCameraSpecificationsRecord.LIZ() && !shortVideoContext.LJJIJ()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("register component ");
            sb3.append(C682140QiX.class.getName());
            sb3.append(" api ");
            sb3.append(InterfaceC688380Qsb.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb3));
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC688380Qsb.class, C682140QiX.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 87));
        }
        if (RecordRatioUtils.LIZIZ(shortVideoContext)) {
            CameraShootMode defaultShootMode = shortVideoContext.C2;
            Intrinsics.checkNotNullExpressionValue(defaultShootMode, "defaultShootMode");
            int i = C686290QpE.LIZ[defaultShootMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    ratioLIZ = C0R9S.LIZ(Ratio.RATIO_9_TO_16, AwemeCaptureSessionKey.RECORD_VIDEO.toString(), false);
                } else {
                    ratioLIZ = C0R9S.LIZ(Ratio.RATIO_9_TO_16, AwemeCaptureSessionKey.QUICK_SHOOT.toString(), false);
                }
            } else {
                ratioLIZ = C0R9S.LIZ(Ratio.RATIO_9_TO_16, AwemeCaptureSessionKey.TAKE_PHOTO.toString(), false);
            }
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS900S0100000_16(ratioLIZ, 349));
            if (SingleCreationLazyMaskView.LIZ() && ratioLIZ == Ratio.RATIO_9_TO_16) {
                C2269431DlS.LIZ("register component " + RecordRatioComponentV2.class.getName() + " api " + RecordRatioApiComponent.class.getName());
                builder.LIZ.LIZ(null, attachOption3, c692300Qyv, RecordRatioApiComponent.class, RecordRatioComponentV2.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 117));
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("register component ");
                sb4.append(RecordRatioComponentV2.class.getName());
                sb4.append(" api ");
                sb4.append(RecordRatioApiComponent.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb4));
                builder.LIZ.LIZ(null, attachOption2, null, RecordRatioApiComponent.class, RecordRatioComponentV2.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 118));
            }
        }
        if (AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            if (LoraPortraitSupportManage.LIZ()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("register component ");
                sb5.append(LoraPortraitManagerUIComponent.class.getName());
                sb5.append(" api ");
                sb5.append(C0GRI.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb5));
                builder.LIZ.LIZ(null, attachOption2, null, C0GRI.class, LoraPortraitManagerUIComponent.class, new ALambdaS232S0300000_9(new C0GW1(), builder, parentScene, 16));
            }
            C2269431DlS.LIZ("register component " + AICreationComponent.class.getName() + " api " + InterfaceC424010GdA.class.getName());
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC424010GdA.class, AICreationComponent.class, new ALambdaS482S0200000_9(new C0GW1(), builder, 56));
        }
        C2269431DlS.LIZ("register component " + InspireUIComponent.class.getName() + " api " + InterfaceC424300Gdd.class.getName());
        builder.LIZ.LIZ(null, attachOption2, null, InterfaceC424300Gdd.class, InspireUIComponent.class, new ALambdaS482S0200000_9(new C0GW1(), builder, 57));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("register component ");
        sb6.append(InspireLogicComponent.class.getName());
        sb6.append(" api ");
        sb6.append(InterfaceC420390GTq.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb6));
        builder.LIZ.LIZ(null, attachOption2, null, InterfaceC420390GTq.class, InspireLogicComponent.class, new ALambdaS482S0200000_9(new C0GW1(), builder, 58));
        if (EnableInfiniNativeText.getEnable()) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("register component ");
            sb7.append(RecordTextInputUIComponent.class.getName());
            sb7.append(" api ");
            sb7.append(InterfaceC686120Qox.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb7));
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC686120Qox.class, RecordTextInputUIComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 110));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("register component ");
            sb8.append(C1395420mJ7.class.getName());
            sb8.append(" api ");
            sb8.append(InterfaceC740100Stp.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb8));
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC740100Stp.class, C1395420mJ7.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 111));
        }
        boolean zEnable = InspirationTabSupportSearch.enable();
        Visibility visibility2 = Visibility.HIDE;
        if (zEnable) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("register slotUIComponent ");
            sb9.append(InspireSearchComponent.class.getName());
            sb9.append(" api ");
            sb9.append(InterfaceC420350GTm.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb9));
            builder.LIZ.LIZIZ(null, attachOption, c692300Qyv2, InterfaceC420350GTm.class, InspireSearchComponent.class, InspireSearchScene.class, R.id.vom, visibility2, new ALambdaS232S0300000_9(new C0GW1(), builder, parentScene, 17));
        }
        if (ImageAlbumUseTemplateAnchor.getEnable()) {
            C2269431DlS.LIZ("register component " + NoteCreationComponent.class.getName() + " api " + InterfaceC425300GfF.class.getName());
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC425300GfF.class, NoteCreationComponent.class, new ALambdaS482S0200000_9(new C0GW1(), builder, 59));
        }
        C685860QoX.LIZJ(attachOption2, builder, parentScene, shortVideoContext);
        C685860QoX.LIZIZ(attachOption2, builder, parentScene, shortVideoContext);
        if (AigcUgcFusionMainConfig.LIZ() && ((Boolean) InspireBottomFusionCreateSwitchComponent.LIZ.getValue()).booleanValue()) {
            C2269431DlS.LIZ("register component " + InspireBottomAICreationEntranceComponent.class.getName() + " api " + InterfaceC685780QoP.class.getName());
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC685780QoP.class, InspireBottomAICreationEntranceComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 88));
        }
        if (C2252381Cz3.LIZIZ.LIZIZ().LJI() && (interfaceC675780QVxLJFF = C763150Tpu.LIZIZ.LJFF()) != null) {
            interfaceC675780QVxLJFF.LJ(builder);
        }
        if (SupportRecordComponentsLoadOnDemand.LIZ()) {
            C2269431DlS.LIZ("register component " + RecordUIFrameLogComponents.class.getName() + " api " + InterfaceC686390QpO.class.getName());
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC686390QpO.class, RecordUIFrameLogComponents.class, new ALambdaS235S0300000_12(new C0GW1(), builder, parentScene, 58));
        }
        if (ABManager.getInstance().getBooleanValue(true, "enable_tab_camera_leak_check", 31744, false)) {
            C2269431DlS.LIZ("register component " + CameraLeakCheckLogicComponent.class.getName() + " api " + InterfaceC686340QpJ.class.getName());
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC686340QpJ.class, CameraLeakCheckLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 112));
        }
        if (((Boolean) RecordIconsRotateAnimComponent.RecordSupportLandscapeEnable.LIZ.getValue()).booleanValue() && shortVideoContext.h7 == null) {
            C2269431DlS.LIZ("register component " + RecordIconsRotateAnimComponent.class.getName() + " api " + InterfaceC686370QpM.class.getName());
            builder.LIZ.LIZ(null, attachOption, c692300Qyv2, InterfaceC686370QpM.class, RecordIconsRotateAnimComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 119));
        }
        C2269431DlS.LIZ("register component " + C687860Qrl.class.getName() + " api " + InterfaceC686360QpL.class.getName());
        builder.LIZ.LIZ(null, attachOption2, null, InterfaceC686360QpL.class, C687860Qrl.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 113));
        C1G59.LJIILJJIL(c1339120kqJ, "DMTRecordPageFactory", "create done");
    }
}
