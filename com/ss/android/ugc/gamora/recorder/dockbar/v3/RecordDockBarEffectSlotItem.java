package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import X.AbstractC2274651Dts;
import X.AbstractC682440Qj1;
import X.C0QNE;
import X.C0RE4;
import X.C0RHL;
import X.C0RQX;
import X.C0T61;
import X.C1015860cQv;
import X.C678570Qcm;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682580QjF;
import X.C683960QlT;
import X.C684830Qms;
import X.C687240Qql;
import X.C692300Qyv;
import X.C700060RRh;
import X.C701330RWe;
import X.C701360RWh;
import X.C701690RXo;
import X.C706930RhQ;
import X.InterfaceC419010GOi;
import X.InterfaceC681720Qhr;
import X.InterfaceC684500QmL;
import X.InterfaceC688630Qt0;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import Y.ACallableS0S1100100_16;
import Y.ACallableS0S1310100_16;
import Y.AObjectS286S0100000_16;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordBigText;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EffectIconPrefetchTask;
import com.ss.android.ugc.aweme.sticker.helper.DynamicStickerIconHelper;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.preset.EffectIconLoaderEarlyManager;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0331200_16;
import kotlin.jvm.internal.ALambdaS0S2120100_16;
import kotlin.jvm.internal.ALambdaS12S0300100_16;
import kotlin.jvm.internal.ALambdaS30S0200100_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordDockBarEffectSlotItem extends AbstractC682440Qj1 implements RecordDockBarSlotItemStyle.SingleSlotItemStyle {
    public static final C0QNE n;
    public static final /* synthetic */ KProperty<Object>[] o;
    public static boolean p;
    public final AbstractC2274651Dts c;
    public final ObjectContainer d;
    public final C680160QfL e;
    public final C680150QfK f;
    public SimpleDraweeView g;
    public ViewGroup h;
    public Effect i;
    public Effect j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public int f13991m;

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemStyle LJI() {
        return this;
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemId LJIIJJI() {
        return RecordDockBarSlotItemId.EFFECT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final RecordDockBarSlotItemStyle.LOCATION getLocation() {
        return RecordDockBarSlotItemStyle.LOCATION.LEFT;
    }

    public final ShortVideoContext LJIILLIIL() {
        return (ShortVideoContext) this.e.getValue(this, o[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC682440Qj1
    public final boolean LJII() {
        return ((C682580QjF) ((InterfaceC684500QmL) this.f.getValue(this, o[2])).RP().getValue()).LIZJ;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE getSize() {
        if (C687240Qql.LIZ() && StudioCreateCameraSpecificationsRecordBigText.LIZ()) {
            return RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.LARGE_FONT_SIZE;
        }
        return RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.NORMAL;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0QNE] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordDockBarEffectSlotItem.class, "recordControlComponent", "getRecordControlComponent()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordDockBarEffectSlotItem.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordDockBarEffectSlotItem.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        n = new Object() { // from class: X.0QNE
        };
        p = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC682440Qj1
    public final boolean LJIIL() {
        Object value;
        Object value2;
        Boolean boolValueOf;
        C692300Qyv c692300QyvRP;
        C682580QjF c682580QjF;
        C692300Qyv c692300QyvRP2;
        C682580QjF c682580QjF2;
        Creation creation;
        CameraComposer camera;
        com.ss.ugc.aweme.creation.camera.Effect effect;
        Creation creation2;
        CameraComposer camera2;
        com.ss.ugc.aweme.creation.camera.Effect effect2;
        C692300Qyv c692300QyvLLLLZLLLI;
        C692300Qyv c692300QyvLLLLZLLLI2;
        Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null && interfaceC688630Qt0.m2()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slideSlipStickerViewState: ");
        if (interfaceC688630Qt0 != null && (c692300QyvLLLLZLLLI2 = interfaceC688630Qt0.LLLLZLLLI()) != null) {
            value = c692300QyvLLLLZLLLI2.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        StringBuilderCache.release(sb);
        if (interfaceC688630Qt0 != null && (c692300QyvLLLLZLLLI = interfaceC688630Qt0.LLLLZLLLI()) != null) {
            value2 = c692300QyvLLLLZLLLI.getValue();
        } else {
            value2 = null;
        }
        if (value2 == SlipBottomStatus.EXPOSURE) {
            return false;
        }
        ShortVideoContext shortVideoContextLJIILLIIL = LJIILLIIL();
        if (shortVideoContextLJIILLIIL != null && (creation2 = shortVideoContextLJIILLIIL.U6) != null && (camera2 = creation2.getCamera()) != null && (effect2 = camera2.getEffect()) != null && Intrinsics.areEqual(effect2.getAlwaysShowPanel(), Boolean.TRUE)) {
            return false;
        }
        ShortVideoContext shortVideoContextLJIILLIIL2 = LJIILLIIL();
        if (shortVideoContextLJIILLIIL2 != null && (creation = shortVideoContextLJIILLIIL2.U6) != null && (camera = creation.getCamera()) != null && (effect = camera.getEffect()) != null && Intrinsics.areEqual(effect.getUiVisible(), Boolean.FALSE)) {
            return false;
        }
        ShortVideoContext shortVideoContextLJIILLIIL3 = LJIILLIIL();
        if (shortVideoContextLJIILLIIL3 != null && !C0RE4.LJIJJ(shortVideoContextLJIILLIIL3, true)) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("commonButtonsVisibleState: ");
        Object objLJII2 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC684500QmL.class);
        if (interfaceC684500QmL != null && (c692300QyvRP2 = interfaceC684500QmL.RP()) != null && (c682580QjF2 = (C682580QjF) c692300QyvRP2.getValue()) != null) {
            boolValueOf = Boolean.valueOf(c682580QjF2.LIZ);
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        StringBuilderCache.release(sb2);
        Object objLJII3 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC684500QmL interfaceC684500QmL2 = (InterfaceC684500QmL) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC684500QmL.class);
        if (interfaceC684500QmL2 == null || (c692300QyvRP = interfaceC684500QmL2.RP()) == null || (c682580QjF = (C682580QjF) c692300QyvRP.getValue()) == null || !c682580QjF.LIZ) {
            return false;
        }
        Object objLJII4 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt02 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII4).B41(InterfaceC688630Qt0.class);
        if (interfaceC688630Qt02 == null || !interfaceC688630Qt02.Z()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LJFF(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setText("特效");
    }

    @Override // X.AbstractC682440Qj1
    public final void LJIIIZ(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.b = provider;
        SimpleDraweeView simpleDraweeView = this.g;
        if (simpleDraweeView != null) {
            provider.invoke(CollectionsKt__CollectionsKt.mutableListOf(simpleDraweeView));
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LIZ(SimpleDraweeView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.g = imageView;
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(this.c.requireSceneContext().getResources());
        genericDraweeHierarchyBuilder.setPlaceholderImage(R.drawable.__res_0x7f083122);
        genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        imageView.setHierarchy(genericDraweeHierarchyBuilder.build());
        Function1<? super List<View>, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(CollectionsKt__CollectionsKt.mutableListOf(imageView));
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZLLL(ViewGroup container) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(container, "container");
        this.h = container;
        container.setAccessibilityTraversalBefore(R.id.r8w);
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_effect_icon_first_frame", "icon_wait_show", null, 4, null);
        EffectIconLoaderEarlyManager.LIZLLL = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(container, new RecordDockBarEffectSlotItem$bindView$1(this));
        ObjectContainerExtensionsKt.LIZIZ(this.d, C0RHL.class, new ALambdaS900S0100000_16(this, 1264));
        if (C684830Qms.LIZLLL) {
            ObjectContainerExtensionsKt.LIZIZ(this.d, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1265));
        }
        InterfaceC681720Qhr interfaceC681720Qhr = (InterfaceC681720Qhr) this.d.LJIILIIL(null, InterfaceC681720Qhr.class);
        if (interfaceC681720Qhr == null) {
            LJIL(this.g);
        } else {
            Effect effectYj1 = interfaceC681720Qhr.Yj1();
            if (effectYj1 != null) {
                LJIILLIIL();
                SimpleDraweeView simpleDraweeView = this.g;
                if (simpleDraweeView != null) {
                    LJIILIIL(simpleDraweeView, effectYj1);
                }
            } else {
                LJIL(this.g);
                interfaceC681720Qhr.EP0().observe(this.c, new AObjectS286S0100000_16(this, 715));
            }
        }
        ObjectContainerExtensionsKt.LIZIZ(this.d, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1266));
    }

    public final void LJIL(final SimpleDraweeView simpleDraweeView) throws Resources.NotFoundException {
        ShortVideoContext shortVideoContextLJIILLIIL;
        String string;
        Resources resources;
        if (!EnableRecordEffectIconOpti.LJIIJ || (shortVideoContextLJIILLIIL = LJIILLIIL()) == null) {
            return;
        }
        if (EnableRecordEffectIconOpti.LJIIJJI && !EffectIconLoaderEarlyManager.LIZIZ(shortVideoContextLJIILLIIL)) {
            return;
        }
        C706930RhQ c706930RhQ = SlideSlipBottomStickerExperiment.LIZ;
        int iIntValue = ((Number) EnableRecordEffectIconOpti.LJIIL.getValue()).intValue();
        if (iIntValue > 0) {
            Lazy<Keva> lazy = EffectIconPrefetchTask.LIZJ;
            long j = C678570Qcm.LIZJ().getLong("SAVE_TIME_KEY", -1L);
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (j > 0 && jCurrentTimeMillis > iIntValue) {
                return;
            }
        }
        Lazy<Keva> lazy2 = EffectIconPrefetchTask.LIZJ;
        Triple tripleLIZ = C678570Qcm.LIZ();
        final String str = (String) tripleLIZ.getFirst();
        Object second = tripleLIZ.getSecond();
        final String str2 = (String) tripleLIZ.getThird();
        if (str != null && second != null && str2 != null) {
            this.k = true;
            ViewGroup viewGroup = this.h;
            GenericDraweeHierarchy genericDraweeHierarchy = null;
            if (viewGroup != null) {
                if (simpleDraweeView != null && (resources = simpleDraweeView.getResources()) != null) {
                    string = resources.getString(R.string.__res_0x7f112a6a, second);
                } else {
                    string = null;
                }
                viewGroup.setContentDescription(string);
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            ImageRequest imageRequestLIZIZ = C678570Qcm.LIZIZ(uri);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestLIZIZ);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setImageOriginListener(new ImageOriginListener() { // from class: X.0Qhv
                @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                public final void onImageLoaded(String str3, int i, boolean z) {
                    this.LIZ.f13991m = i;
                }
            });
            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Qcg
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str3, Throwable th) {
                    String message;
                    RecordDockBarEffectSlotItem recordDockBarEffectSlotItem = this.LIZ;
                    recordDockBarEffectSlotItem.k = false;
                    recordDockBarEffectSlotItem.l = -1L;
                    recordDockBarEffectSlotItem.f13991m = -1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("default show failed error:");
                    String message2 = null;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    StringBuilderCache.release(sb);
                    RecordDockBarEffectSlotItem recordDockBarEffectSlotItem2 = this.LIZ;
                    String str4 = str2;
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Error:");
                    if (th != null) {
                        message2 = th.getMessage();
                    }
                    sb2.append(message2);
                    String strRelease = StringBuilderCache.release(sb2);
                    recordDockBarEffectSlotItem2.getClass();
                    CreativeMonitorExperiment.LJII("tool_performance_prop_icon_show_default", new ALambdaS0S2120100_16(str4, false, recordDockBarEffectSlotItem2, true, jCurrentTimeMillis3, strRelease, 1));
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (EnableRecordEffectIconOpti.LJIIIIZZ) {
                        RecordDockBarEffectSlotItem recordDockBarEffectSlotItem = this.LIZ;
                        String str4 = str;
                        SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                        recordDockBarEffectSlotItem.getClass();
                        RecordDockBarEffectSlotItem.LJIILL(imageInfo, str4, simpleDraweeView2);
                    }
                    this.LIZ.l = System.currentTimeMillis();
                    RecordDockBarEffectSlotItem recordDockBarEffectSlotItem2 = this.LIZ;
                    Task.callInBackground(new ACallableS0S1100100_16(recordDockBarEffectSlotItem2, str2, recordDockBarEffectSlotItem2.l - jCurrentTimeMillis2, 1));
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
            if (EnableRecordEffectIconOpti.LJIJJ) {
                if (simpleDraweeView != null) {
                    GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setFadeDuration(0);
                        hierarchy.setPlaceholderImage((Drawable) null);
                        genericDraweeHierarchy = hierarchy;
                    }
                    simpleDraweeView.setHierarchy(genericDraweeHierarchy);
                } else {
                    return;
                }
            } else if (simpleDraweeView == null) {
                return;
            }
            simpleDraweeView.setController(abstractDraweeControllerBuild);
        }
    }

    public final boolean LJIIZILJ(String str, String str2) {
        ShortVideoContext shortVideoContextLJIILLIIL;
        ReuseMobParamModel reuseMobParamModel;
        if (str2 == null || (shortVideoContextLJIILLIIL = LJIILLIIL()) == null || (reuseMobParamModel = shortVideoContextLJIILLIIL.G6) == null || !reuseMobParamModel.isEffectReady() || !Intrinsics.areEqual(str, str2)) {
            return false;
        }
        return true;
    }

    public RecordDockBarEffectSlotItem(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = parentScene;
        this.d = diContainer;
        C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.e = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.l = -1L;
        this.f13991m = -1;
        new CompositeDisposable();
    }

    public static void LJIJJLI(Context context, C0RHL c0rhl) {
        Effect effectLIZLLL;
        C701360RWh c701360RWh;
        List<String> children;
        if (c0rhl == null || (effectLIZLLL = C700060RRh.LIZLLL(c0rhl)) == null || (c701360RWh = C701690RXo.LJ().LJFF) == null || c701360RWh.LIZJ) {
            return;
        }
        if ((!C0RQX.LJJII(effectLIZLLL) || (children = effectLIZLLL.getChildren()) == null || !children.contains(c701360RWh.LIZIZ)) && !Intrinsics.areEqual(effectLIZLLL.getEffectId(), c701360RWh.LIZIZ)) {
            c701360RWh.LIZJ = true;
        } else {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116153, context);
            CreativeMonitorExperiment.LJII("show_task_activity_warn_toast", new ALambdaS900S0100000_16(c701360RWh, 1267));
        }
    }

    public final void LJIILIIL(final SimpleDraweeView simpleDraweeView, final Effect effect) {
        Uri imageUri;
        PropInfoData propInfoDataLJIILLIIL;
        PropInfoData propInfoDataLJIILLIIL2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ShortVideoContext shortVideoContextLJIILLIIL = LJIILLIIL();
        if (shortVideoContextLJIILLIIL != null && (propInfoDataLJIILLIIL = shortVideoContextLJIILLIIL.LJIILLIIL()) != null && Intrinsics.areEqual(propInfoDataLJIILLIIL.getIconShowMob(), Boolean.FALSE)) {
            booleanRef.element = true;
            ShortVideoContext shortVideoContextLJIILLIIL2 = LJIILLIIL();
            if (shortVideoContextLJIILLIIL2 != null) {
                PropInfoData propInfoDataLJIILLIIL3 = shortVideoContextLJIILLIIL2.LJIILLIIL();
                Intrinsics.checkNotNullExpressionValue(propInfoDataLJIILLIIL3, "getPropInfoData(...)");
                long firstFrameTime = jCurrentTimeMillis - shortVideoContextLJIILLIIL2.getEditReportModel().getFirstFrameTime();
                if (shortVideoContextLJIILLIIL2.getEditReportModel().getFirstFrameTime() != 0) {
                    CreativeMonitorExperiment.LJII("tool_performance_prop_icon_show", new ALambdaS12S0300100_16(effect, shortVideoContextLJIILLIIL2, propInfoDataLJIILLIIL3, firstFrameTime, 6));
                } else {
                    CreativeMonitorExperiment.LJII("tool_performance_prop_icon_show", new ALambdaS30S0200100_16(effect, firstFrameTime, shortVideoContextLJIILLIIL2, 8));
                }
            }
            ShortVideoContext shortVideoContextLJIILLIIL3 = LJIILLIIL();
            if (shortVideoContextLJIILLIIL3 != null && (propInfoDataLJIILLIIL2 = shortVideoContextLJIILLIIL3.LJIILLIIL()) != null) {
                propInfoDataLJIILLIIL2.setIconShowMob(Boolean.TRUE);
            }
        }
        DynamicStickerIconHelper dynamicStickerIconHelper = DynamicStickerIconHelper.LIZ;
        String path = null;
        final String dynamicIcon = dynamicStickerIconHelper.getDynamicIcon(effect, "dynamic_icon");
        if (dynamicIcon != null) {
            if (simpleDraweeView != null && (imageUri = simpleDraweeView.getImageUri()) != null) {
                path = imageUri.getPath();
            }
            if (LJIIZILJ(dynamicIcon, path)) {
                return;
            }
            AVFrescoHelper.bindGifImage(simpleDraweeView, dynamicIcon, -1, -1, new BaseControllerListener<ImageInfo>() { // from class: X.0Qcl
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    if (booleanRef.element) {
                        this.LJIJI(effect, false, jCurrentTimeMillis, false, -1, true, -1L);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (booleanRef.element) {
                        this.LJIJI(effect, true, jCurrentTimeMillis, false, -1, true, -1L);
                    }
                    RecordDockBarEffectSlotItem recordDockBarEffectSlotItem = this;
                    String str2 = dynamicIcon;
                    SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                    recordDockBarEffectSlotItem.getClass();
                    RecordDockBarEffectSlotItem.LJIILL(imageInfo, str2, simpleDraweeView2);
                }
            });
            dynamicStickerIconHelper.setShowDynamicIconEffectId(2, 0, effect.getId());
            return;
        }
        LJIILJJIL(simpleDraweeView, effect, booleanRef.element, jCurrentTimeMillis);
    }

    public final void LJIJ(String str, View view, Effect effect) {
        ShortVideoContext shortVideoContextLJIILLIIL = LJIILLIIL();
        if (shortVideoContextLJIILLIIL == null) {
            return;
        }
        CreativeMonitorExperiment.LJFF(MobUtilsKt.LJJJLL(shortVideoContextLJIILLIIL, "click_prop_entrance"), C0T61.LIZIZ(shortVideoContextLJIILLIIL), new ALambdaS98S1200000_16(shortVideoContextLJIILLIIL, str, effect, 41));
        if (C701330RWe.LJJIJIIJI(shortVideoContextLJIILLIIL)) {
            C1015860cQv.LIZ(view, shortVideoContextLJIILLIIL.I, "a1128.b27683.c9191.d2759", ProfileManager.VERSION);
        }
    }

    public static void LJIILL(ImageInfo imageInfo, String str, SimpleDraweeView simpleDraweeView) {
        if (imageInfo != null && simpleDraweeView != null) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            float f = 3;
            imageDecodeOptionsBuilder.setRegionToDecode(new Rect(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageInfo.getWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageInfo.getHeight() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
            if (hierarchy != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                hierarchy.setRoundingParams(roundingParams);
            }
        }
    }

    public final void LJIILJJIL(final SimpleDraweeView simpleDraweeView, final Effect effect, final boolean z, final long j) {
        String path;
        Uri imageUri;
        String path2;
        String string;
        Resources resources;
        Uri imageUri2;
        C706930RhQ c706930RhQ = SlideSlipBottomStickerExperiment.LIZ;
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList());
        GenericDraweeHierarchy genericDraweeHierarchy = null;
        if (simpleDraweeView != null && (imageUri2 = simpleDraweeView.getImageUri()) != null) {
            path = imageUri2.getPath();
        } else {
            path = null;
        }
        if (LJIIZILJ(str, path)) {
            return;
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            if (simpleDraweeView != null && (resources = simpleDraweeView.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f112a6a, effect.getName());
            } else {
                string = null;
            }
            viewGroup.setContentDescription(string);
        }
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_effect_icon_first_frame", "icon_start_show", null, 4, null);
        final String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList());
        if (str2 != null) {
            if (!z) {
                if (EnableRecordEffectIconOpti.LJIJI && simpleDraweeView != null && (imageUri = simpleDraweeView.getImageUri()) != null && (path2 = imageUri.getPath()) != null && Intrinsics.areEqual(Uri.parse(str2).getPath(), Uri.parse(path2).getPath())) {
                    return;
                }
            } else if (EnableRecordEffectIconOpti.LJI) {
                Lazy<Keva> lazy = EffectIconPrefetchTask.LIZJ;
                Pair pairLJ = C678570Qcm.LJ(str2);
                Uri uri = (Uri) pairLJ.getFirst();
                final boolean zBooleanValue = ((Boolean) pairLJ.getSecond()).booleanValue();
                if (this.k && zBooleanValue) {
                    LJIJI(effect, true, j, zBooleanValue, this.f13991m, false, this.l);
                    return;
                }
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = -1;
                ImageRequest imageRequestLIZIZ = C678570Qcm.LIZIZ(uri);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestLIZIZ);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                pipelineDraweeControllerBuilder.setImageOriginListener(new ImageOriginListener() { // from class: X.0Qhu
                    @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                    public final void onImageLoaded(String str3, int i, boolean z2) {
                        intRef.element = i;
                    }
                });
                pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Qck
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str3, Throwable th) {
                        String message;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("show failed error:");
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        StringBuilderCache.release(sb);
                        this.LIZ.LJIJI(effect, false, j, zBooleanValue, intRef.element, false, -1L);
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                        ImageInfo imageInfo = (ImageInfo) obj;
                        if (EnableRecordEffectIconOpti.LJIIIIZZ) {
                            RecordDockBarEffectSlotItem recordDockBarEffectSlotItem = this.LIZ;
                            String str4 = str2;
                            SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                            recordDockBarEffectSlotItem.getClass();
                            RecordDockBarEffectSlotItem.LJIILL(imageInfo, str4, simpleDraweeView2);
                        }
                        Task.callInBackground(new ACallableS0S1310100_16(this.LIZ, effect, j, zBooleanValue, intRef, str2, 1));
                    }
                });
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                if (EnableRecordEffectIconOpti.LJIJJ) {
                    if (simpleDraweeView == null) {
                        return;
                    }
                    GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setFadeDuration(0);
                        hierarchy.setPlaceholderImage((Drawable) null);
                        genericDraweeHierarchy = hierarchy;
                    }
                    simpleDraweeView.setHierarchy(genericDraweeHierarchy);
                } else if (simpleDraweeView == null) {
                    return;
                }
                simpleDraweeView.setController(abstractDraweeControllerBuild);
                return;
            }
            AVFrescoHelper.bindImage(simpleDraweeView, str2, -1, -1, (Bitmap.Config) null, (RequestListener) null, new BaseControllerListener<ImageInfo>() { // from class: X.0Qcz
                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onControllerStart(ImageRequest imageRequest, long j2) {
                    Uri sourceUri;
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onControllerStart: ");
                    if (imageRequest != null) {
                        sourceUri = imageRequest.getSourceUri();
                    } else {
                        sourceUri = null;
                    }
                    sb.append(sourceUri);
                    C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str3, Throwable th) {
                    if (z) {
                        this.LJIJI(effect, false, j, false, -1, false, -1L);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                    Integer numValueOf;
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (z) {
                        this.LJIJI(effect, true, j, false, -1, false, -1L);
                    }
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFinalImageSet: ");
                    Integer numValueOf2 = null;
                    if (imageInfo != null) {
                        numValueOf = Integer.valueOf(imageInfo.getWidth());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(' ');
                    if (imageInfo != null) {
                        numValueOf2 = Integer.valueOf(imageInfo.getHeight());
                    }
                    sb.append(numValueOf2);
                    C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                    RecordDockBarEffectSlotItem recordDockBarEffectSlotItem = this;
                    String str4 = str2;
                    SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                    recordDockBarEffectSlotItem.getClass();
                    RecordDockBarEffectSlotItem.LJIILL(imageInfo, str4, simpleDraweeView2);
                }
            });
        }
    }

    public final void LJIJI(Effect effect, boolean z, long j, boolean z2, int i, boolean z3, long j2) {
        ShortVideoContext shortVideoContextLJIILLIIL;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jCurrentTimeMillis = j2;
        Lazy lazy = EnableRecordEffectIconOpti.LIZ;
        if (!EnableRecordEffectIconOpti.LJII || (shortVideoContextLJIILLIIL = LJIILLIIL()) == null) {
            return;
        }
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        PropInfoData propInfoDataLJIILLIIL = shortVideoContextLJIILLIIL.LJIILLIIL();
        Intrinsics.checkNotNullExpressionValue(propInfoDataLJIILLIIL, "getPropInfoData(...)");
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_effect_icon_first_frame", new ALambdaS0S0331200_16(effect, shortVideoContextLJIILLIIL, z, z3, z2, i, propInfoDataLJIILLIIL, j, jCurrentTimeMillis, 1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("all:");
        sb.append(Math.max(jCurrentTimeMillis - C683960QlT.LIZLLL, 0L));
        sb.append(" ui_first_frame_dur:");
        sb.append(C683960QlT.LIZLLL - C683960QlT.LIZIZ);
        sb.append(" click_2_fetch_panel:");
        Long panelInfoInvokeTime1 = propInfoDataLJIILLIIL.getPanelInfoInvokeTime1();
        if (panelInfoInvokeTime1 != null) {
            jLongValue = panelInfoInvokeTime1.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append(jLongValue - C683960QlT.LIZIZ);
        sb.append(" fetch_panel:");
        Long receivePanelInfoTime3 = propInfoDataLJIILLIIL.getReceivePanelInfoTime3();
        if (receivePanelInfoTime3 != null) {
            jLongValue2 = receivePanelInfoTime3.longValue();
        } else {
            jLongValue2 = 0;
        }
        Long panelInfoInvokeTime12 = propInfoDataLJIILLIIL.getPanelInfoInvokeTime1();
        if (panelInfoInvokeTime12 != null) {
            jLongValue3 = panelInfoInvokeTime12.longValue();
        } else {
            jLongValue3 = 0;
        }
        sb.append(jLongValue2 - jLongValue3);
        sb.append(" to_bind_image:");
        Long receivePanelInfoTime32 = propInfoDataLJIILLIIL.getReceivePanelInfoTime3();
        if (receivePanelInfoTime32 != null) {
            jLongValue4 = receivePanelInfoTime32.longValue();
        } else {
            jLongValue4 = 0;
        }
        sb.append(j - jLongValue4);
        sb.append(" icon_show:");
        sb.append(jCurrentTimeMillis - j);
        StringBuilderCache.release(sb);
    }
}
