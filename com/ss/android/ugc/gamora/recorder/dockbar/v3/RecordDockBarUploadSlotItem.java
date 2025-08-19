package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import O.O;
import X.AbstractC2274651Dts;
import X.AbstractC678180Qc9;
import X.AbstractC682440Qj1;
import X.AbstractViewOnClickListenerC1395280mIt;
import X.C0R1H;
import X.C0RQX;
import X.C1015860cQv;
import X.C1386110m46;
import X.C1386130m48;
import X.C14RO;
import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.C423810Gcq;
import X.C427150GiE;
import X.C513640JyR;
import X.C678950QdO;
import X.C679010QdU;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C681790Qhy;
import X.C682580QjF;
import X.C683960QlT;
import X.C687240Qql;
import X.C690170QvU;
import X.C692320Qyx;
import X.C699860RQn;
import X.C700390RSo;
import X.C701330RWe;
import X.InterfaceC1386040m3z;
import X.InterfaceC419010GOi;
import X.InterfaceC678110Qc2;
import X.InterfaceC681950QiE;
import X.InterfaceC684500QmL;
import X.InterfaceC685800QoR;
import X.InterfaceC686860Qq9;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC699930RQu;
import X.InterfaceC700400RSp;
import X.InterfaceC730710Seg;
import Y.ACallableS109S0200000_12;
import android.app.Activity;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.settings.EnterMainAlbumWhenSelectEffect;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.PartialAccessWhenEnterAlbumFromRecord;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.EnableAlbumIconShowAll;
import com.ss.android.ugc.aweme.property.RecordAlbumIconLoadOpti;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordBigText;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraAlbum;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarUploadSlotItem;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Feature;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class RecordDockBarUploadSlotItem extends AbstractC682440Qj1 implements RecordDockBarSlotItemStyle.SingleSlotItemStyle, InterfaceC678110Qc2 {
    public static final /* synthetic */ KProperty<Object>[] u;
    public static boolean v;
    public final AbstractC2274651Dts c;
    public final ObjectContainer d;
    public final boolean e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public SimpleDraweeView k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1386040m3z f13995m;
    public boolean n;
    public boolean o;
    public String p;
    public int q;
    public long r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13996t;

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
        return RecordDockBarSlotItemId.UPLOAD;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final RecordDockBarSlotItemStyle.LOCATION getLocation() {
        return RecordDockBarSlotItemStyle.LOCATION.RIGHT;
    }

    @Override // X.AbstractC682440Qj1
    public final void LJIIIIZZ() {
        InterfaceC1386040m3z interfaceC1386040m3z = this.f13995m;
        if (interfaceC1386040m3z != null) {
            interfaceC1386040m3z.dismiss();
        }
        this.f13995m = null;
    }

    public final ShortVideoContext LJIILIIL() {
        return (ShortVideoContext) this.f.getValue(this, u[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC682440Qj1
    public final boolean LJII() {
        return ((C682580QjF) ((InterfaceC684500QmL) this.g.getValue(this, u[2])).RP().getValue()).LIZJ;
    }

    public final void LJIILL() {
        SimpleDraweeView simpleDraweeView = this.k;
        if (simpleDraweeView == null) {
            return;
        }
        simpleDraweeView.getHierarchy().setPlaceholderImage(R.drawable.img_album_normal);
        AVFrescoHelper.bindDrawableResource(simpleDraweeView, R.drawable.img_album_normal);
        this.n = false;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE getSize() {
        if (C687240Qql.LIZ() && StudioCreateCameraSpecificationsRecordBigText.LIZ()) {
            return RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.LARGE_FONT_SIZE;
        }
        return RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.NORMAL;
    }

    public final void LJIILLIIL() {
        GenericDraweeHierarchy hierarchy;
        if (RecordAlbumIconLoadOpti.LIZLLL) {
            return;
        }
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(C427150GiE.LIZIZ(this.c.requireSceneContext(), 12.0d));
        SimpleDraweeView simpleDraweeView = this.k;
        if (simpleDraweeView != null && (hierarchy = simpleDraweeView.getHierarchy()) != null) {
            hierarchy.setRoundingParams(roundingParams);
            hierarchy.setPlaceholderImage(R.drawable.img_album_normal);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordDockBarUploadSlotItem.class, "recordControlComponent", "getRecordControlComponent()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordDockBarUploadSlotItem.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordDockBarUploadSlotItem.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordDockBarUploadSlotItem.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordDockBarUploadSlotItem.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordDockBarUploadSlotItem.class, "oldBottomTabRootApi", "getOldBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RecordDockBarUploadSlotItem.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
        v = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, kotlin.Unit] */
    @Override // X.AbstractC682440Qj1
    public final boolean LJIIL() {
        String strLIZ;
        Effect effect;
        ShortVideoContext shortVideoContextLJIILIIL = LJIILIIL();
        if (shortVideoContextLJIILIIL == null || Intrinsics.areEqual(this.s.getValue(), Boolean.FALSE) || !C2268221DjV.LIZ().LJLIIIL().LJIJJ(shortVideoContextLJIILIIL) || C692320Qyx.LIZ()) {
            return false;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordDockBarComponent -> setUploadVisibility: ");
        sb.append(EnableAlbumIconShowAll.LIZ());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (C701330RWe.LJIJI(shortVideoContextLJIILIIL) || shortVideoContextLJIILIIL.LJJIIJZLJL().booleanValue()) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C682580QjF c682580QjF = (C682580QjF) ((InterfaceC684500QmL) this.g.getValue(this, u[2])).RP().getValue();
        if (c682580QjF != null) {
            FaceStickerBean currentSticker = null;
            Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC700400RSp interfaceC700400RSp = (InterfaceC700400RSp) ((InterfaceC419010GOi) objLJII).B41(InterfaceC700400RSp.class);
            if (interfaceC700400RSp != null && (effect = (Effect) interfaceC700400RSp.tj1().getValue()) != null) {
                strLIZ = C700390RSo.LIZ(0, effect);
            } else {
                strLIZ = null;
            }
            Object objLJII2 = this.d.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC688630Qt0.class);
            if (c682580QjF.LIZ) {
                if (interfaceC688630Qt0 != null) {
                    currentSticker = interfaceC688630Qt0.getCurrentSticker();
                }
                if (!C699860RQn.LJIIJ(currentSticker) && shortVideoContextLJIILIIL.LJII() == 0 && (!shortVideoContextLJIILIIL.b.k) && (!shortVideoContextLJIILIIL.LJJIIJ()) && ((!shortVideoContextLJIILIIL.LJLLLL()) || (shortVideoContextLJIILIIL.LJLLLL() && ShortVideoContext.LJJIIZI(strLIZ)))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LJFF(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setText("相册");
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LIZ(SimpleDraweeView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.k = imageView;
        LJIILLIIL();
        Function1<? super List<View>, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(CollectionsKt__CollectionsKt.mutableListOf(imageView));
        }
    }

    @Override // X.AbstractC682440Qj1
    public final void LJIIIZ(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.b = provider;
        SimpleDraweeView simpleDraweeView = this.k;
        if (simpleDraweeView != null) {
            provider.invoke(CollectionsKt__CollectionsKt.mutableListOf(simpleDraweeView));
        }
    }

    @Override // X.AbstractC682440Qj1
    public final void LJIIJ(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        InterfaceC1386040m3z interfaceC1386040m3z = this.f13995m;
        if (interfaceC1386040m3z != null) {
            interfaceC1386040m3z.dismiss();
            this.f13995m = null;
        }
        if (this.c.getActivity() == null) {
            return;
        }
        Activity activityRequireActivity = this.c.requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        C1386130m48 c1386130m48 = new C1386130m48();
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LJIIL = desc;
        c1386110m46.LIZIZ = 5000L;
        c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#292929"));
        c1386130m48.LIZ.LJ = true;
        InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activityRequireActivity, 1110, c1386130m48);
        this.f13995m = interfaceC1386040m3zLIZ;
        if (interfaceC1386040m3zLIZ != null) {
            interfaceC1386040m3zLIZ.LJIILIIL(this.k, 48, true);
        }
    }

    public final void LJIIZILJ(View view) {
        ShortVideoContext shortVideoContextLJIILIIL;
        ShortVideoContext shortVideoContextLJIILIIL2;
        final String str = null;
        final boolean z = true;
        if (!((Boolean) EnterMainAlbumWhenSelectEffect.LIZ.getValue()).booleanValue()) {
            Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
            if (interfaceC688630Qt0 != null) {
                interfaceC688630Qt0.Dd(true);
                if ((C0RQX.LJJIJLIJ(interfaceC688630Qt0.getCurrentEffect()) || C0RQX.LJJIII(interfaceC688630Qt0.getCurrentEffect())) && !this.e && LJIILIIL() != null) {
                    interfaceC688630Qt0.dH0();
                    ShortVideoContext shortVideoContextLJIILIIL3 = LJIILIIL();
                    if (shortVideoContextLJIILIIL3 != null) {
                        Activity activityRequireActivity = this.c.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                        C681790Qhy.LIZ(activityRequireActivity, shortVideoContextLJIILIIL3, this.d, this.e);
                        return;
                    }
                    return;
                }
            }
        }
        IPM ipm = IPM.LIZ;
        ipm.LJFF("tool_perf_record_open_album", "click_cover", null, null, null, new ALambdaS900S0100000_16(this, 1291));
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(553));
        AVPerformance.a.start("tool_performance_open_album_panel", "DockV2#clickUploadBtn");
        this.r = System.currentTimeMillis();
        final boolean z2 = false;
        if (view != null && (shortVideoContextLJIILIIL = LJIILIIL()) != null && C701330RWe.LJJIJIIJI(shortVideoContextLJIILIIL) && (shortVideoContextLJIILIIL2 = LJIILIIL()) != null) {
            C1015860cQv.LIZ(view, shortVideoContextLJIILIIL2.I, "a1128.b27683.c9191.d4271", "2");
        }
        ObjectContainerExtensionsKt.LIZIZ(this.d, InterfaceC681950QiE.class, new ALambdaS900S0100000_16(this, 1292));
        InterfaceC686860Qq9 interfaceC686860Qq9 = (InterfaceC686860Qq9) this.d.LJIILIIL(null, InterfaceC686860Qq9.class);
        if (interfaceC686860Qq9 != null) {
            interfaceC686860Qq9.o9();
        }
        Object objLJII2 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0R1H c0r1h = (C0R1H) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC687550QrG.class);
        if (c0r1h != null) {
            IMediaController.DefaultImpls.stopPrePlay$default(c0r1h.l0().getMediaController(), null, 1, null);
            c0r1h.DM0(new VEListener.VECallListener(str, z2, z) { // from class: X.0Qi6
                public final /* synthetic */ String LIZIZ;
                public final /* synthetic */ boolean LIZJ;

                {
                    this.LIZJ = z;
                }

                /* JADX WARN: Removed duplicated region for block: B:224:0x0390  */
                /* JADX WARN: Removed duplicated region for block: B:228:0x039a  */
                /* JADX WARN: Removed duplicated region for block: B:245:0x03c4  */
                /* JADX WARN: Removed duplicated region for block: B:246:0x03c7  */
                /* JADX WARN: Removed duplicated region for block: B:248:0x03cd  */
                /* JADX WARN: Removed duplicated region for block: B:249:0x03d1  */
                /* JADX WARN: Removed duplicated region for block: B:250:0x03d8  */
                /* JADX WARN: Removed duplicated region for block: B:255:0x03e1 A[PHI: r6 r13
                  0x03e1: PHI (r6v3 int) = (r6v2 int), (r6v14 int) binds: [B:253:0x03dd, B:51:0x00fc] A[DONT_GENERATE, DONT_INLINE]
                  0x03e1: PHI (r13v3 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
                  (r13v2 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                  (r13v13 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                 binds: [B:253:0x03dd, B:51:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:258:0x03e6 A[PHI: r6 r10 r13
                  0x03e6: PHI (r6v4 int) = (r6v3 int), (r6v13 int) binds: [B:256:0x03e2, B:54:0x0106] A[DONT_GENERATE, DONT_INLINE]
                  0x03e6: PHI (r10v1 int) = (r10v0 int), (r10v9 int) binds: [B:256:0x03e2, B:54:0x0106] A[DONT_GENERATE, DONT_INLINE]
                  0x03e6: PHI (r13v4 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
                  (r13v3 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                  (r13v12 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                 binds: [B:256:0x03e2, B:54:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:261:0x03eb A[PHI: r5 r6 r10 r13
                  0x03eb: PHI (r5v7 int) = (r5v6 int), (r5v24 int) binds: [B:259:0x03e7, B:57:0x0110] A[DONT_GENERATE, DONT_INLINE]
                  0x03eb: PHI (r6v5 int) = (r6v4 int), (r6v12 int) binds: [B:259:0x03e7, B:57:0x0110] A[DONT_GENERATE, DONT_INLINE]
                  0x03eb: PHI (r10v2 int) = (r10v1 int), (r10v8 int) binds: [B:259:0x03e7, B:57:0x0110] A[DONT_GENERATE, DONT_INLINE]
                  0x03eb: PHI (r13v5 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
                  (r13v4 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                  (r13v11 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                 binds: [B:259:0x03e7, B:57:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:264:0x03f0 A[PHI: r5 r6 r9 r10 r13
                  0x03f0: PHI (r5v8 int) = (r5v7 int), (r5v23 int) binds: [B:262:0x03ec, B:60:0x011a] A[DONT_GENERATE, DONT_INLINE]
                  0x03f0: PHI (r6v6 int) = (r6v5 int), (r6v11 int) binds: [B:262:0x03ec, B:60:0x011a] A[DONT_GENERATE, DONT_INLINE]
                  0x03f0: PHI (r9v1 int) = (r9v0 int), (r9v5 int) binds: [B:262:0x03ec, B:60:0x011a] A[DONT_GENERATE, DONT_INLINE]
                  0x03f0: PHI (r10v3 int) = (r10v2 int), (r10v7 int) binds: [B:262:0x03ec, B:60:0x011a] A[DONT_GENERATE, DONT_INLINE]
                  0x03f0: PHI (r13v6 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
                  (r13v5 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                  (r13v10 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                 binds: [B:262:0x03ec, B:60:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:267:0x03f5 A[PHI: r1 r5 r6 r9 r10 r13
                  0x03f5: PHI (r1v29 int) = (r1v28 int), (r1v33 int) binds: [B:265:0x03f1, B:63:0x0124] A[DONT_GENERATE, DONT_INLINE]
                  0x03f5: PHI (r5v9 int) = (r5v8 int), (r5v22 int) binds: [B:265:0x03f1, B:63:0x0124] A[DONT_GENERATE, DONT_INLINE]
                  0x03f5: PHI (r6v7 int) = (r6v6 int), (r6v10 int) binds: [B:265:0x03f1, B:63:0x0124] A[DONT_GENERATE, DONT_INLINE]
                  0x03f5: PHI (r9v2 int) = (r9v1 int), (r9v4 int) binds: [B:265:0x03f1, B:63:0x0124] A[DONT_GENERATE, DONT_INLINE]
                  0x03f5: PHI (r10v4 int) = (r10v3 int), (r10v6 int) binds: [B:265:0x03f1, B:63:0x0124] A[DONT_GENERATE, DONT_INLINE]
                  0x03f5: PHI (r13v7 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
                  (r13v6 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                  (r13v9 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
                 binds: [B:265:0x03f1, B:63:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x0108  */
                /* JADX WARN: Removed duplicated region for block: B:58:0x0112  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x011c  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x0126  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x0139  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x0152  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x01a0  */
                @Override // com.ss.android.vesdk.VEListener.VECallListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onDone(int r19) {
                    /*
                        Method dump skipped, instructions count: 1150
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C681870Qi6.onDone(int):void");
                }
            });
        }
        ShortVideoContext shortVideoContextLJIILIIL4 = LJIILIIL();
        if (shortVideoContextLJIILIIL4 != null) {
            Activity activityRequireActivity2 = this.c.requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
            C681790Qhy.LIZ(activityRequireActivity2, shortVideoContextLJIILIIL4, this.d, this.e);
        }
        ipm.LJI("tool_perf_record_open_album", "album_scene_resume_end", null, null);
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZLLL(ViewGroup container) {
        EnableMode enable;
        int iIntValue;
        boolean z;
        int iRoundToInt;
        Integer numValueOf;
        Creation creation;
        CameraComposer camera;
        Feature feature;
        Integer albumSelectState;
        Creation creation2;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature2;
        FeatureCameraAlbum album;
        Intrinsics.checkNotNullParameter(container, "container");
        this.l = container;
        container.setAccessibilityTraversalAfter(R.id.r8w);
        container.setContentDescription("相册");
        ShortVideoContext shortVideoContextLJIILIIL = LJIILIIL();
        if (shortVideoContextLJIILIIL != null && (creation2 = shortVideoContextLJIILIIL.U6) != null && (featureConfig = creation2.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature2 = pageCamera.getFeature()) != null && (album = feature2.getAlbum()) != null) {
            enable = album.getEnable();
        } else {
            enable = null;
        }
        if (enable != EnableMode.ENABLEMOEE_FORCE_CLOSE) {
            ShortVideoContext shortVideoContextLJIILIIL2 = LJIILIIL();
            int i = 0;
            if (shortVideoContextLJIILIIL2 == null || !shortVideoContextLJIILIIL2.b.k) {
                Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) ((InterfaceC419010GOi) objLJII).B41(InterfaceC687510QrC.class);
                if (interfaceC687510QrC == null || interfaceC687510QrC.lD0()) {
                    ShortVideoContext shortVideoContextLJIILIIL3 = LJIILIIL();
                    if (shortVideoContextLJIILIIL3 != null && (creation = shortVideoContextLJIILIIL3.U6) != null && (camera = creation.getCamera()) != null && (feature = camera.getFeature()) != null && (albumSelectState = feature.getAlbumSelectState()) != null) {
                        iIntValue = albumSelectState.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (iIntValue != 3 && iIntValue != 4) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!C692320Qyx.LIZ() && (!this.n || !RecordAlbumIconLoadOpti.LJFF)) {
                        this.n = true;
                        if (CreativePermissionManager.LJIIJJI(17, this.c.requireSceneContext())) {
                            if (!RecordComponentsPerfExperiment.LIZ()) {
                                AVPerformance.a.step("tool_performance_record_album_cover_loaded_time", "loadImage");
                            }
                            if (this.o && !RecordAlbumIconLoadOpti.LJ) {
                                if (RecordAlbumIconLoadOpti.LIZLLL) {
                                    LJIILL();
                                }
                            } else {
                                LJIILLIIL();
                                String[] stringArray = Keva.getRepo("repo_album_cover_cache").getStringArray("key_album_cover_cache", null);
                                if (stringArray != null) {
                                    Iterator it = ArrayIteratorKt.iterator(stringArray);
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        String str = (String) it.next();
                                        if (FileUtils.LIZJ(str)) {
                                            if (str != null) {
                                                this.p = str;
                                                if (RecordAlbumIconLoadOpti.LIZJ) {
                                                    if (!Fresco.hasBeenInitialized()) {
                                                        Fresco.initialize(this.c.requireApplicationContext(), null, null);
                                                    }
                                                    int iLIZ = C423810Gcq.LIZ(50.0d);
                                                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(str));
                                                    imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(iLIZ, iLIZ));
                                                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
                                                    imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
                                                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
                                                    ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                                                    this.q = -1;
                                                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                                                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                                                    pipelineDraweeControllerBuilder.setImageOriginListener(new ImageOriginListener() { // from class: X.0QhV
                                                        @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                                                        public final void onImageLoaded(String str2, int i2, boolean z2) {
                                                            this.LIZ.q = i2;
                                                        }
                                                    });
                                                    pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QdW
                                                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                        public final void onSubmit(String id, Object callerContext) {
                                                            Intrinsics.checkNotNullParameter(id, "id");
                                                            Intrinsics.checkNotNullParameter(callerContext, "callerContext");
                                                            super.onSubmit(id, callerContext);
                                                        }

                                                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                        public final void onFailure(String id, Throwable throwable) {
                                                            Intrinsics.checkNotNullParameter(id, "id");
                                                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                                                            this.LIZ.n = false;
                                                            C1G59.LJIIIIZZ(C418110GKw.LIZIZ, "AlbumIconPreload load cache failed", throwable);
                                                        }

                                                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                        public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                                                            Intrinsics.checkNotNullParameter(id, "id");
                                                            RecordDockBarUploadSlotItem recordDockBarUploadSlotItem = this.LIZ;
                                                            recordDockBarUploadSlotItem.LJIILJJIL(recordDockBarUploadSlotItem.q, true);
                                                            AVPerformance.a.step("tool_performance_record_album_cover_loaded_time", "showCache");
                                                            if (RecordAlbumIconLoadOpti.LJII) {
                                                                final RecordDockBarUploadSlotItem recordDockBarUploadSlotItem2 = this.LIZ;
                                                                SimpleDraweeView simpleDraweeView = recordDockBarUploadSlotItem2.k;
                                                                if (simpleDraweeView != null) {
                                                                    TimonTransmit.android_view_View_postDelayed(simpleDraweeView, new Runnable() { // from class: X.0QdX
                                                                        public CallbackRunnable _d_p;

                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            recordDockBarUploadSlotItem2.n = false;
                                                                        }
                                                                    }, 500L);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            this.LIZ.n = false;
                                                        }
                                                    });
                                                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                                                    Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                                                    SimpleDraweeView simpleDraweeView = this.k;
                                                    if (simpleDraweeView != null) {
                                                        simpleDraweeView.setController(abstractDraweeControllerBuild);
                                                    }
                                                } else {
                                                    SimpleDraweeView simpleDraweeView2 = this.k;
                                                    if (simpleDraweeView2 != null && simpleDraweeView2.getMeasuredWidth() > 0 && (numValueOf = Integer.valueOf(simpleDraweeView2.getMeasuredWidth())) != null) {
                                                        iRoundToInt = numValueOf.intValue();
                                                    } else {
                                                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                                    }
                                                    if (!Fresco.hasBeenInitialized()) {
                                                        Fresco.initialize(this.c.requireApplicationContext(), null, null);
                                                    }
                                                    AVFrescoHelper.bindImage(this.k, FileAdapterUtils.LJII(str).toString(), iRoundToInt, iRoundToInt, (Bitmap.Config) null, (RequestListener) null, new BaseControllerListener<Object>() { // from class: X.0QdT
                                                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                        public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                                                            Intrinsics.checkNotNullParameter(id, "id");
                                                            this.LIZ.LJIILJJIL(-1, true);
                                                            AVPerformance.a.step("tool_performance_record_album_cover_loaded_time", "showCache");
                                                        }
                                                    });
                                                }
                                            }
                                        }
                                    }
                                    LJIILL();
                                } else {
                                    LJIILL();
                                }
                            }
                            if (z) {
                                C2268221DjV.LIZ().LIZJ().LJIIIZ(4, this);
                            } else {
                                if (!EnableAlbumIconShowAll.LIZ()) {
                                    i = 3;
                                }
                                C2268221DjV.LIZ().LIZJ().LJIIIZ(i, this);
                            }
                        } else {
                            if (RecordAlbumIconLoadOpti.LIZLLL) {
                                LJIILL();
                            }
                            Object sceneContext = this.c.getSceneContext();
                            if (sceneContext instanceof C14RO) {
                                sceneContext = ((ContextWrapper) sceneContext).getBaseContext();
                            }
                            if (sceneContext instanceof FragmentActivity) {
                                ((C678950QdO) ViewModelProviders.of((FragmentActivity) sceneContext).get(C678950QdO.class)).a.observe((LifecycleOwner) sceneContext, new C513640JyR(new ALambdaS900S0100000_16(this, 1290)));
                            }
                        }
                    }
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(container, new AbstractViewOnClickListenerC1395280mIt() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarUploadSlotItem$bindView$1
            {
                super(LivePhotoEditExperiments.DEFAULT, 2);
            }

            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(final View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
                Function0<Boolean> function0 = this.f.a;
                if (function0 != null && function0.invoke().booleanValue()) {
                    return;
                }
                Object objLJII2 = this.f.d.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC730710Seg.class);
                if (interfaceC730710Seg != null) {
                    interfaceC730710Seg.OA();
                }
                if (CreativePermissionManager.LJIJ(this.f.c.getSceneContext()) && ((Number) PartialAccessWhenEnterAlbumFromRecord.LIZ.getValue()).intValue() == 1) {
                    Activity activity = this.f.c.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    final RecordDockBarUploadSlotItem recordDockBarUploadSlotItem = this.f;
                    CreativePermissionManager.LJJI((FragmentActivity) activity, new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}, 2, new PermissionResultListener() { // from class: X.0Qcx
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z2, List<String> list, List<String> list2) {
                            Intrinsics.checkNotNullParameter(list, "<unused var>");
                            Intrinsics.checkNotNullParameter(list2, "<unused var>");
                            C2268221DjV.LIZ().LIZJ().LJIIIIZZ();
                            recordDockBarUploadSlotItem.LJIIZILJ(v2);
                        }
                    });
                    return;
                }
                CreativePermissionManager.LJJIIJ();
                CreativePermissionManager.LIZIZ(this.f.c.getSceneContext(), 1, new ALambdaS541S0200000_16(this.f, v2, 133), new ALambdaS489S0200000_16(this.f, v2, 419));
            }
        });
        C690170QvU.LJ(this, InterfaceC681950QiE.class, new ALambdaS900S0100000_16(this, 1289));
    }

    public final void LJIILJJIL(final int i, final boolean z) {
        if (this.f13996t) {
            return;
        }
        this.f13996t = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        long j = C683960QlT.LIZLLL;
        final long j2 = 0;
        if (j > 0) {
            j2 = jCurrentTimeMillis - j;
        }
        CreativeMonitorExperiment.LJII("tool_performance_operation_cost_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarUploadSlotItem$mobIconShowTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("type", "tool_performance_show_album_icon");
                creativeMobEvent.appendParam("totaltime", j2);
                creativeMobEvent.appendParam("use_cache", z ? 1 : 0);
                creativeMobEvent.appendParam("cold_start", RecordDockBarUploadSlotItem.v ? 1 : 0);
                creativeMobEvent.appendParam("show_image_origin", i);
                return Unit.INSTANCE;
            }
        });
        if (RecordAlbumIconLoadOpti.LJIIIIZZ) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_icon_first_frame", new Function1<IPerfStepMonitor.IBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarUploadSlotItem$mobIconShowTime$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IPerfStepMonitor.IBuilder iBuilder) {
                    IPerfStepMonitor.IBuilder path = iBuilder;
                    Intrinsics.checkNotNullParameter(path, "$this$path");
                    path.param("use_cache", z);
                    path.param("show_image_origin", i);
                    PerfStepMonitorAddParamHelperKt.LIZIZ(path, this.LJIILIIL());
                    path.step("icon_show", Long.valueOf(jCurrentTimeMillis));
                    path.pathEndWait("first_do_frame_end");
                    return Unit.INSTANCE;
                }
            });
        }
        v = false;
    }

    public RecordDockBarUploadSlotItem(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = parentScene;
        this.d = diContainer;
        this.e = z;
        C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.f = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC687550QrG.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.o = true;
        this.p = "";
        this.q = -1;
        this.r = -1L;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1226));
    }

    @Override // X.InterfaceC678110Qc2
    public final void LJJZZIII(boolean z, int i, List<MediaModel> list, AbstractC678180Qc9 mediaRefreshType) {
        final int iRoundToInt;
        MediaModel mediaModel;
        Intrinsics.checkNotNullParameter(mediaRefreshType, "mediaRefreshType");
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("tool_performance_record_album_cover_loaded_time", "bindImage");
        }
        if (z && (i == 1 || i == 5 || i == 3 || i == 4 || (i == 0 && EnableAlbumIconShowAll.LIZ()))) {
            if (list != null && !list.isEmpty()) {
                Task.callInBackground(new ACallableS109S0200000_12(this, list, 26));
            }
            LJIILLIIL();
            SimpleDraweeView simpleDraweeView = this.k;
            if (simpleDraweeView == null || (iRoundToInt = simpleDraweeView.getMeasuredWidth()) <= 0) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (list != null && list.size() > 0 && (mediaModel = list.get(0)) != null) {
                final String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                C1G59.LJIILIIL(C418110GKw.LIZIZ, O.C("AlbumIconPreload onMediaPageLoaded currentIconPath:", this.p, " uploadIconPath:", fileLocalUriPath));
                if (RecordAlbumIconLoadOpti.LJI) {
                    if (TextUtils.equals(fileLocalUriPath, this.p)) {
                        return;
                    }
                    Intrinsics.checkNotNull(fileLocalUriPath);
                    this.p = fileLocalUriPath;
                }
                if (this.n && RecordAlbumIconLoadOpti.LJII) {
                    SimpleDraweeView simpleDraweeView2 = this.k;
                    if (simpleDraweeView2 != null) {
                        TimonTransmit.android_view_View_postDelayed(simpleDraweeView2, new Runnable() { // from class: X.0QdV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecordDockBarUploadSlotItem recordDockBarUploadSlotItem = this.a;
                                String str = fileLocalUriPath;
                                Intrinsics.checkNotNull(str);
                                int i2 = iRoundToInt;
                                AVFrescoHelper.bindImage(recordDockBarUploadSlotItem.k, FileAdapterUtils.LJII(str).toString(), i2, i2, (Bitmap.Config) null, (RequestListener) null, new C679010QdU(recordDockBarUploadSlotItem));
                            }
                        }, 500L);
                        return;
                    }
                    return;
                }
                Intrinsics.checkNotNull(fileLocalUriPath);
                AVFrescoHelper.bindImage(this.k, FileAdapterUtils.LJII(fileLocalUriPath).toString(), iRoundToInt, iRoundToInt, (Bitmap.Config) null, (RequestListener) null, new C679010QdU(this));
                return;
            }
            LJIILL();
            return;
        }
        C1G59.LJI(C418110GKw.LIZIZ, "UploadButton onMediaPageLoaded failed");
    }
}
