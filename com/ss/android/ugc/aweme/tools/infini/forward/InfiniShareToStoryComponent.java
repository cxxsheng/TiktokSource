package com.ss.android.ugc.aweme.tools.infini.forward;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.AbstractC762950Tpa;
import X.C0TD2;
import X.C0U2F;
import X.C1373030lj0;
import X.C1776250wDM;
import X.C1G59;
import X.C542480L9f;
import X.C542500L9h;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C762930TpY;
import X.C762940TpZ;
import X.C762990Tpe;
import X.C763000Tpf;
import X.C763040Tpj;
import X.InterfaceC1882870yzK;
import X.InterfaceC1921570zzk;
import X.InterfaceC680210QfQ;
import X.InterfaceC729730Sd6;
import X.InterfaceC739630St4;
import X.InterfaceC741680SwN;
import X.InterfaceC756270Teo;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import X.InterfaceC762920TpX;
import X.InterfaceC767530Twy;
import android.app.Activity;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.group.CanvasStickerGroup;
import com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.forward.InfiniShareToStoryComponent;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import com.ss.ugc.aweme.creative.CanvasParam;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS1S2002000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class InfiniShareToStoryComponent extends UISlotComponent<InterfaceC729730Sd6, C0U2F, C763000Tpf, C762990Tpe> implements InterfaceC680210QfQ, InterfaceC729730Sd6, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final C679470QeE A;
    public final C762930TpY B;
    public final ObjectContainer a;
    public final Keva b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public CanvasStickerGroup k;
    public final C763040Tpj l;

    /* renamed from: m, reason: collision with root package name */
    public C762940TpZ f13340m;
    public String n;
    public VEFileDownloadListenerWrapper o;
    public volatile boolean p;
    public Boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f13341t;
    public final AtomicBoolean u;
    public final C680160QfL v;
    public final C692300Qyv<String> w;
    public final C692300Qyv x;
    public final InfiniShareToStoryComponent$firstFrameTimeoutTask$1 y;
    public final String z;

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.A;
    }

    @Override // X.InterfaceC729730Sd6
    public final C692300Qyv OB0() {
        return this.x;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.z;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC729730Sd6
    public final InterfaceC739630St4 lf() {
        return this.k;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C762990Tpe> getSceneActions() {
        return new ALambdaS849S0100000_18(this, 635);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        this.q = Boolean.FALSE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        this.q = Boolean.TRUE;
    }

    @Override // X.InterfaceC729730Sd6
    public final RectF Y80() {
        AbstractC762950Tpa abstractC762950Tpa;
        C762940TpZ c762940TpZ = this.f13340m;
        if (c762940TpZ == null || (abstractC762950Tpa = c762940TpZ.LJIIIIZZ) == null) {
            return null;
        }
        return abstractC762950Tpa.LIZJ();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, C[0]);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C763000Tpf> getDefaultStates() {
        return AFLambdaS316S0000000_18.get$arr$(615);
    }

    @Override // X.InterfaceC729730Sd6
    public final List<InteractStickerStruct> pb0() {
        AbstractC762950Tpa abstractC762950Tpa;
        C762940TpZ c762940TpZ = this.f13340m;
        if (c762940TpZ == null || (abstractC762950Tpa = c762940TpZ.LJIIIIZZ) == null) {
            return null;
        }
        return abstractC762950Tpa.LIZLLL();
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, C[1]);
    }

    public final boolean x0() {
        C1G59.LIZLLL(C1776250wDM.LIZIZ, "InfiniShareToStoryComponent", "startPlayer");
        if (Intrinsics.areEqual(this.q, Boolean.FALSE) || this.f13341t == 1) {
            return false;
        }
        this.f13341t = 1;
        s0().rW(C1373030lj0.LIZIZ);
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniShareToStoryComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniShareToStoryComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniShareToStoryComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniShareToStoryComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniShareToStoryComponent.class, "quickSaveApi", "getQuickSaveApi()Lcom/ss/android/ugc/aweme/tools/infini/quicksave/InfiniQuickSaveApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniShareToStoryComponent.class, "imShareApi", "getImShareApi()Lcom/ss/android/ugc/aweme/tools/infini/im/InfiniIMShareApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniShareToStoryComponent.class, "infiniNextApi", "getInfiniNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniShareToStoryComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniShareToStoryComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl9);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b A[Catch: Exception -> 0x006a, TRY_LEAVE, TryCatch #0 {Exception -> 0x006a, blocks: (B:6:0x0015, B:8:0x001f, B:10:0x0025, B:12:0x003c, B:15:0x0054, B:18:0x005b), top: B:32:0x0015 }] */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r6 = this;
            super.onDestroy()
            java.lang.String r2 = r6.n
            if (r2 == 0) goto L13
            java.util.concurrent.ExecutorService r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor()
            X.0KIZ r0 = new X.0KIZ
            r0.<init>()
            r1.submit(r0)
        L13:
            java.lang.String r5 = "InfiniShareToStoryComponent"
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.getCreationData()     // Catch: java.lang.Exception -> L6a
            com.ss.ugc.aweme.creative.ShareToStoryModel r0 = r0.getShareToStoryModel()     // Catch: java.lang.Exception -> L6a
            if (r0 == 0) goto L89
            java.lang.String r2 = r0.getOriginVideoResourceId()     // Catch: java.lang.Exception -> L6a
            if (r2 == 0) goto L89
            kotlin.Lazy<com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper> r0 = com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper.LJ     // Catch: java.lang.Exception -> L6a
            com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper r0 = X.C530480KkV.LIZ()     // Catch: java.lang.Exception -> L6a
            r0.LIZIZ(r2)     // Catch: java.lang.Exception -> L6a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.publish.InfiniPublishCloudCompileExperiment.LIZ     // Catch: java.lang.Exception -> L6a
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L6a
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L6a
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L6a
            if (r0 == 0) goto L5b
            X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Exception -> L6a
            X.0S2O r1 = r0.getPublishService()     // Catch: java.lang.Exception -> L6a
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.getCreationData()     // Catch: java.lang.Exception -> L6a
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()     // Catch: java.lang.Exception -> L6a
            java.lang.String r0 = r0.getCreationId()     // Catch: java.lang.Exception -> L6a
            if (r0 != 0) goto L54
            java.lang.String r0 = ""
        L54:
            boolean r0 = r1.LJIIJJI(r0)     // Catch: java.lang.Exception -> L6a
            if (r0 == 0) goto L5b
            goto L89
        L5b:
            X.0wDM r1 = X.C1776250wDM.LIZIZ     // Catch: java.lang.Exception -> L6a
            java.lang.String r0 = "cancelCouldCompiler"
            X.C1G59.LJIILJJIL(r1, r5, r0)     // Catch: java.lang.Exception -> L6a
            com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper r0 = X.C530480KkV.LIZ()     // Catch: java.lang.Exception -> L6a
            r0.LIZ(r2)     // Catch: java.lang.Exception -> L6a
            goto L89
        L6a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.t.inf.for1.inf51"
            java.lang.String r0 = "can1cou8com24"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.0wDM r2 = X.C1776250wDM.LIZIZ
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "cancelCouldCompiler error : "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            X.C1G59.LJII(r2, r5, r0)
        L89:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r6.s0()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            if (r0 == 0) goto Lac
            kotlin.jvm.functions.Function0<X.0SQl> r0 = r0.LJIJJ
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r0.invoke()
            X.0SQl r0 = (X.C725320SQl) r0
            if (r0 == 0) goto Lac
            com.bytedance.ies.nle.editor_jni.INLEEffectRuntime r0 = r0.LIZIZ()
            if (r0 == 0) goto Lac
            r0.LJJJJZ()
        Lac:
            com.ss.android.ugc.aweme.tools.infini.forward.InfiniShareToStoryComponent$firstFrameTimeoutTask$1 r0 = r6.y
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.forward.InfiniShareToStoryComponent.onDestroy():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02be  */
    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 951
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.forward.InfiniShareToStoryComponent.onCreate():void");
    }

    @Override // X.InterfaceC729730Sd6
    public final void H0(InterfaceC1921570zzk performer) {
        Intrinsics.checkNotNullParameter(performer, "performer");
        CanvasStickerGroup canvasStickerGroup = this.k;
        if (canvasStickerGroup != null) {
            canvasStickerGroup.H0(performer);
        }
    }

    public static final void u0(InfiniShareToStoryComponent infiniShareToStoryComponent) {
        String animationJson;
        DynamicLayout dynamicLayout;
        String strSerialize;
        Constraints constraints;
        Align top;
        LiveShareInfoStruct liveShareInfoStruct;
        String str;
        InterfaceC756950Tfu interfaceC756950Tfu;
        List<InterfaceC741680SwN> listLJJIJLIJ;
        InterfaceC741680SwN interfaceC741680SwN;
        PackEditorRuntime editor;
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL;
        BaseStickerParams baseStickerParamsLJIJI;
        InteractStickerStruct liveTagStruct = infiniShareToStoryComponent.getCreationData().getEditorData().getProjectStickerData().getLiveTagStruct();
        if (liveTagStruct != null && (liveShareInfoStruct = liveTagStruct.liveShareInfo) != null && (str = liveShareInfoStruct.uuid) != null && (interfaceC756950Tfu = (InterfaceC756950Tfu) infiniShareToStoryComponent.v.getValue(infiniShareToStoryComponent, C[8])) != null && (listLJJIJLIJ = interfaceC756950Tfu.LJJIJLIJ()) != null && (interfaceC741680SwN = listLJJIJLIJ.get(0)) != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEStickerEditorRuntimeLJIILJJIL = editor.LJIILJJIL()) != null && (baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(str)) != null) {
            baseStickerParamsLJIJI.setAlpha(0.0f);
            iNLEStickerEditorRuntimeLJIILJJIL.j5(baseStickerParamsLJIJI);
        }
        CreationData creationData = infiniShareToStoryComponent.getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null && (animationJson = shareToStoryModel.getAnimationJson()) != null && (dynamicLayout = SerializerUtilKt.toDynamicLayout(animationJson)) != null) {
            if (Intrinsics.areEqual(dynamicLayout.getPageID(), "feedSharePostscriptEnhanced") || Intrinsics.areEqual(dynamicLayout.getPageID(), "liveSharePostscriptEnhanced")) {
                View viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderContainer");
                if (viewFindViewById != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
                    top.setOffset(Float.valueOf(-100.0f));
                }
                C762940TpZ c762940TpZ = infiniShareToStoryComponent.f13340m;
                if (c762940TpZ != null && (strSerialize = SerializerUtilKt.serialize(dynamicLayout)) != null) {
                    c762940TpZ.LJIIIIZZ(strSerialize);
                }
            }
        }
    }

    @Override // X.InterfaceC729730Sd6
    public final PointF ec(PointF normalized) {
        AbstractC762950Tpa abstractC762950Tpa;
        float fFloatValue;
        float fFloatValue2;
        CanvasParam canvasParam;
        Float transformY;
        CanvasParam canvasParam2;
        Float transformX;
        CanvasParam canvasParam3;
        Float scaleFactor;
        Intrinsics.checkNotNullParameter(normalized, "normalized");
        C762940TpZ c762940TpZ = this.f13340m;
        if (c762940TpZ != null && (abstractC762950Tpa = c762940TpZ.LJIIIIZZ) != null) {
            ShareToStoryModel shareToStoryModel = abstractC762950Tpa.LIZIZ.getShareToStoryModel();
            if (shareToStoryModel != null && (canvasParam3 = shareToStoryModel.getCanvasParam()) != null && (scaleFactor = canvasParam3.getScaleFactor()) != null) {
                fFloatValue = scaleFactor.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            ShareToStoryModel shareToStoryModel2 = abstractC762950Tpa.LIZIZ.getShareToStoryModel();
            float fFloatValue3 = 0.0f;
            if (shareToStoryModel2 != null && (canvasParam2 = shareToStoryModel2.getCanvasParam()) != null && (transformX = canvasParam2.getTransformX()) != null) {
                fFloatValue2 = transformX.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            ShareToStoryModel shareToStoryModel3 = abstractC762950Tpa.LIZIZ.getShareToStoryModel();
            if (shareToStoryModel3 != null && (canvasParam = shareToStoryModel3.getCanvasParam()) != null && (transformY = canvasParam.getTransformY()) != null) {
                fFloatValue3 = transformY.floatValue();
            }
            RectF rectFLIZJ = abstractC762950Tpa.LIZJ();
            if (rectFLIZJ != null) {
                return new PointF((((rectFLIZJ.width() * fFloatValue) * (normalized.x - rectFLIZJ.centerX())) / rectFLIZJ.width()) + rectFLIZJ.centerX() + fFloatValue2, (((rectFLIZJ.height() * fFloatValue) * (normalized.y - rectFLIZJ.centerY())) / rectFLIZJ.height()) + rectFLIZJ.centerY() + fFloatValue3);
            }
            return null;
        }
        return null;
    }

    public final void t0(Function0<Unit> function0) {
        String draftDirFilePath;
        C542500L9h c542500L9h;
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper;
        synchronized (this) {
            if (this.u.get()) {
                return;
            }
            this.u.set(true);
            InfiniWindowsPreviewApi infiniWindowsPreviewApiS0 = s0();
            boolean zLIZ = false;
            if (infiniWindowsPreviewApiS0 != null && !infiniWindowsPreviewApiS0.isPlaying()) {
                x0();
            }
            function0.invoke();
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) s0().r5().getData().getOriginDataList());
            if (infiniClipOriginalData != null) {
                draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
            } else {
                draftDirFilePath = null;
            }
            if (!TextUtils.isEmpty(draftDirFilePath) && (vEFileDownloadListenerWrapper = C542480L9f.LIZ.get(draftDirFilePath)) != null) {
                this.n = draftDirFilePath;
                this.o = vEFileDownloadListenerWrapper;
            }
            VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper2 = this.o;
            if (vEFileDownloadListenerWrapper2 != null) {
                int iLIZIZ = vEFileDownloadListenerWrapper2.LIZIZ(0);
                if (!vEFileDownloadListenerWrapper2.LJ && (c542500L9h = vEFileDownloadListenerWrapper2.LIZJ) != null) {
                    zLIZ = c542500L9h.LIZ(0, iLIZIZ, this.s, this.r);
                }
                this.p = zLIZ;
                vEFileDownloadListenerWrapper2.LIZ(this.B);
                if (this.p) {
                    setState(AFLambdaS375S0000000_18.get$arr$(231));
                }
            }
        }
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            show();
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v27, types: [com.ss.android.ugc.aweme.tools.infini.forward.InfiniShareToStoryComponent$firstFrameTimeoutTask$1] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0TpY] */
    public InfiniShareToStoryComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("share_daily_new_style", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.b = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC762920TpX.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC756270Teo.class);
        this.i = C680170QfM.LIZIZ(diContainer, InfiniNextApi.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.l = new C763040Tpj();
        this.r = 1;
        this.s = -1;
        this.u = new AtomicBoolean(false);
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        C692300Qyv<String> c692300Qyv = new C692300Qyv<>(null);
        this.w = c692300Qyv;
        this.x = c692300Qyv;
        this.y = new Runnable() { // from class: com.ss.android.ugc.aweme.tools.infini.forward.InfiniShareToStoryComponent$firstFrameTimeoutTask$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InfiniShareToStoryComponent infiniShareToStoryComponent = this.a;
                infiniShareToStoryComponent.t0(new ALambdaS849S0100000_18(infiniShareToStoryComponent, 631));
            }
        };
        this.z = "InfiniShareToStoryComponent";
        this.A = new C679470QeE(AreaType.EDITOR_PUBLISH, PermanentType.ENABLE, AreaPriority.DEFAULT);
        this.B = new VEFileDownloadListener() { // from class: X.0TpY
            public long LIZ;

            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onConnected(String str) {
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onFinished(String str) {
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VEFileDownloadListener  onFinished url : ");
                sb.append(str);
                C1G59.LJIILJJIL(c1776250wDM, "InfiniShareToStoryComponent", StringBuilderCache.release(sb));
                this.LIZIZ.x0();
                InfiniShareToStoryComponent infiniShareToStoryComponent = this.LIZIZ;
                infiniShareToStoryComponent.getClass();
                infiniShareToStoryComponent.setState(AFLambdaS375S0000000_18.get$arr$(229));
                InfiniShareToStoryComponent infiniShareToStoryComponent2 = this.LIZIZ;
                infiniShareToStoryComponent2.getClass();
                CreativeMonitorExperiment.LJII("infini_share_download_finish", new ALambdaS902S0100000_18(infiniShareToStoryComponent2, 609));
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onOpenResult(String str, boolean z) {
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VEFileDownloadListener  onOpenResult url : ");
                sb.append(str);
                C1G59.LJIILJJIL(c1776250wDM, "InfiniShareToStoryComponent", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onProgress(String str, float f) {
                boolean z;
                int iLIZIZ;
                C542500L9h c542500L9h;
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VEFileDownloadListener  onProgress progress : ");
                sb.append(f);
                sb.append(" ,  url : ");
                sb.append(str);
                C1G59.LIZLLL(c1776250wDM, "InfiniShareToStoryComponent", StringBuilderCache.release(sb));
                PackEditorRuntime editor = this.LIZIZ.s0().r5().getEditor();
                if (editor != null) {
                    InfiniShareToStoryComponent infiniShareToStoryComponent = this.LIZIZ;
                    new Ref.ObjectRef();
                    if (editor.LJIJJ.invoke().LJIIJ().state() == NLEPlayerState.DESTROYING) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Boolean.valueOf(z).booleanValue()) {
                        return;
                    }
                    int currentPosition = (int) (editor.LJIJJ.invoke().LJIIJ().getCurrentPosition() / 1000);
                    VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = infiniShareToStoryComponent.o;
                    if (vEFileDownloadListenerWrapper != null) {
                        iLIZIZ = vEFileDownloadListenerWrapper.LIZIZ(currentPosition);
                    } else {
                        iLIZIZ = -1;
                    }
                    VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper2 = infiniShareToStoryComponent.o;
                    if (vEFileDownloadListenerWrapper2 != null && (c542500L9h = vEFileDownloadListenerWrapper2.LIZJ) != null && c542500L9h.LIZ(currentPosition, iLIZIZ, infiniShareToStoryComponent.s, infiniShareToStoryComponent.r)) {
                        infiniShareToStoryComponent.setState(AFLambdaS375S0000000_18.get$arr$(231));
                        C1G59.LIZLLL(c1776250wDM, "InfiniShareToStoryComponent", "pausePlayer");
                        if (infiniShareToStoryComponent.f13341t != 2) {
                            infiniShareToStoryComponent.f13341t = 2;
                            infiniShareToStoryComponent.s0().mj(C1373030lj0.LIZIZ);
                            infiniShareToStoryComponent.r++;
                            return;
                        }
                        return;
                    }
                    infiniShareToStoryComponent.setState(AFLambdaS375S0000000_18.get$arr$(229));
                    if (!infiniShareToStoryComponent.x0()) {
                        return;
                    }
                    infiniShareToStoryComponent.s = currentPosition + iLIZIZ;
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onError(String str, int i, int i2, String str2) {
                String str3 = str;
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VEFileDownloadListener  onError url : ");
                sb.append(str3);
                sb.append(" , error code : ");
                sb.append(i);
                sb.append(", msg : ");
                sb.append(str2);
                C1G59.LJII(c1776250wDM, "InfiniShareToStoryComponent", StringBuilderCache.release(sb));
                InfiniShareToStoryComponent infiniShareToStoryComponent = this.LIZIZ;
                if (str3 == null) {
                    str3 = "null";
                }
                infiniShareToStoryComponent.getClass();
                CreativeMonitorExperiment.LJII("infini_share_download_error", new ALambdaS1S2002000_18(str3, i, i2, str2, 0));
                if (i == 0) {
                    final Activity activityLJ = C2274291DtI.LJ(this.LIZIZ);
                    InfiniShareToStoryComponent infiniShareToStoryComponent2 = this.LIZIZ;
                    if (System.currentTimeMillis() - this.LIZ > 2000) {
                        TimonTransmit.android_app_Activity_runOnUiThread(activityLJ, new Runnable() { // from class: X.0JeP
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity activity = activityLJ;
                                CreativeStyleToastFactory.LIZJ(activity, activity.getString(R.string.__res_0x7f1186b6));
                            }
                        });
                        this.LIZ = System.currentTimeMillis();
                    }
                    infiniShareToStoryComponent2.getClass();
                    infiniShareToStoryComponent2.setState(AFLambdaS375S0000000_18.get$arr$(229));
                }
            }
        };
    }
}
