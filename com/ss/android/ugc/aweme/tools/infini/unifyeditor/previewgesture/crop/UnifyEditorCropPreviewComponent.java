package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop;

import X.AbstractC2274651Dts;
import X.C09BR;
import X.C1G59;
import X.C2082407z1;
import X.C2274291DtI;
import X.C2276561Dwx;
import X.C422670Gb0;
import X.C430870GoE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C706770RhA;
import X.C736770SoS;
import X.C760310TlK;
import X.C760440TlX;
import X.C761230Tmo;
import X.C766790Tvm;
import X.C767030TwA;
import X.C767040TwB;
import X.C767050TwC;
import X.C767060TwD;
import X.C767570Tx2;
import X.C767610Tx6;
import X.C767620Tx7;
import X.C767630Tx8;
import X.C767640Tx9;
import X.C767650TxA;
import X.C767710TxG;
import X.C768970TzI;
import X.C769070TzS;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC764340Trp;
import X.InterfaceC768210Ty4;
import Y.AObjectS288S0100000_18;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.SurfaceView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.EditBasicUEI;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.UnifyEditorCropPanelComponent$onCreate$2$1;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.UnifyEditorCropPanelComponent$onCreate$2$2;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS23S0000100_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS7S0100200_16;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS96S0400000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorCropPreviewComponent extends UISlotComponent<UnifyEditorCropPreviewApi, UnifyEditorCropPreviewScene, C768970TzI, C767710TxG> implements UnifyEditorCropPreviewApi, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] D;
    public final Lazy A;
    public final Lazy B;
    public final MutableLiveData<Pair<Integer, Integer>> C;
    public final ObjectContainer a;
    public final C2082407z1 b;
    public final Function0<C768970TzI> c;
    public final Function0<C767710TxG> d;
    public final Lazy e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final Map<String, C767610Tx6> k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13595m;
    public int n;
    public boolean o;
    public C767570Tx2 p;
    public PackEditor q;
    public SurfaceView r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13596t;
    public final C692300Qyv<Boolean> u;
    public final C692300Qyv<Boolean> v;
    public final Lazy w;
    public boolean x;
    public boolean y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final MutableLiveData Ab1() {
        return this.C;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final C692300Qyv Z21() {
        return this.v;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C768970TzI> getDefaultStates() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C767710TxG> getSceneActions() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final C692300Qyv nj1() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final int E() {
        return getState().LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final boolean IY() {
        if (getState().LJ == ToolsSeekBarState.Action.DRAG) {
            return true;
        }
        return false;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.i.getValue(this, D[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (isPlaying()) {
            pause();
            this.x = true;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (this.x) {
            this.x = false;
            resume();
        }
    }

    public final InfiniWindowsPreviewApi x0() {
        return (InfiniWindowsPreviewApi) this.g.getValue(this, D[1]);
    }

    public final UnifyEditorApi z0() {
        return (UnifyEditorApi) this.f.getValue(this, D[0]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final void LX() {
        setState(AFLambdaS375S0000000_18.get$arr$(312));
        UnifyEditorMobHelper.LJIIJJI(getCreationData());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final void fZ0() {
        setState(AFLambdaS375S0000000_18.get$arr$(311));
        UnifyEditorMobHelper.LJIIIZ(getCreationData());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final boolean isPlaying() {
        NLEPlayerState nLEPlayerStateState;
        NLEPlayerPublic nLEPlayerPublicLIZ;
        C767570Tx2 c767570Tx2 = this.p;
        if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
            nLEPlayerStateState = nLEPlayerPublicLIZ.state();
        } else {
            nLEPlayerStateState = null;
        }
        if (nLEPlayerStateState == NLEPlayerState.STARTED) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final void pause() {
        NLEPlayerPublic nLEPlayerPublicLIZ;
        C767570Tx2 c767570Tx2 = this.p;
        if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
            nLEPlayerPublicLIZ.pause();
        }
        setState(AFLambdaS375S0000000_18.get$arr$(318));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final void reset() {
        if (this.l.contains(z0().w61())) {
            setState(new ALambdaS902S0100000_18(this, 885));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final void resume() {
        NLEPlayerPublic nLEPlayerPublicLIZ;
        C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "tlogi UnifyEditorCropPreviewComponent-resume: ");
        C767570Tx2 c767570Tx2 = this.p;
        if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
            nLEPlayerPublicLIZ.play();
        }
        setState(AFLambdaS375S0000000_18.get$arr$(319));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final int getResourceType() {
        INLETrackEditor iNLETrackEditorLJIIJ;
        List<InterfaceC732090Sgu> listLLJ;
        InterfaceC732090Sgu interfaceC732090Sgu;
        Pair<String, Integer> resourceInfo;
        PackEditor packEditor = this.q;
        if (packEditor != null && (iNLETrackEditorLJIIJ = packEditor.LJIIJ()) != null && (listLLJ = iNLETrackEditorLJIIJ.LLJ()) != null && (interfaceC732090Sgu = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) listLLJ)) != null && (resourceInfo = interfaceC732090Sgu.getResourceInfo()) != null) {
            return resourceInfo.getSecond().intValue();
        }
        return -1;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        super.show();
        setState(AFLambdaS375S0000000_18.get$arr$(320));
        z0().aV().observe(this, (Observer) this.w.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorCropPreviewComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyEditorCropPreviewComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyEditorCropPreviewComponent.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/services/component/InfiniBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyEditorCropPreviewComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyEditorCropPreviewComponent.class, "eraseSourceInfoApi", "getEraseSourceInfoApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseSourceInfoApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyEditorCropPreviewComponent.class, "cropSupportDataApi", "getCropSupportDataApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/utils/CropSupportDataApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        setState(AFLambdaS375S0000000_18.get$arr$(313));
        z0().aV().removeObserver((Observer) this.w.getValue());
        ((LinkedHashMap) this.k).clear();
        this.l.clear();
        this.f13595m = false;
        this.o = false;
        C767570Tx2 c767570Tx2 = this.p;
        if (c767570Tx2 != null) {
            ((NLEPlayerPublic) c767570Tx2.LIZ.LJIIIIZZ()).destroy();
        }
        if (EditBasicUEI.LIZ()) {
            this.p = null;
        }
        super.hide();
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        z0().yf0().observe(this, new AObjectS288S0100000_18(this, 203));
        z0().Y6().observe(this, new AObjectS288S0100000_18(this, 204));
        z0().tc0().observe(this, new C09BR(new ALambdaS902S0100000_18(this, 884)));
        if (this.s) {
            x0().Vs0().observe(this, new AObjectS288S0100000_18(this, 205));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final void kw0(UnifyEditorCropPreviewApi.SaveCropInfoFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        setState(new ALambdaS902S0100000_18(from, 886));
    }

    public final void D0(long j) {
        CreativeMonitorExperiment.LJII("tool_performance_crop_apply", new ALambdaS7S0100200_16(SystemClock.elapsedRealtime(), j, this, 6));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final void ik1(C767620Tx7 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setState(new ALambdaS902S0100000_18(item, 887));
        UnifyEditorMobHelper.LIZIZ(getCreationData(), item.LJ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final void nW(UnifyEditorCropPanelComponent$onCreate$2$1 listener) {
        NLEPlayerPublic nLEPlayerPublicLIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C767570Tx2 c767570Tx2 = this.p;
        if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
            nLEPlayerPublicLIZ.LJIILL = listener;
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi
    public final void un(UnifyEditorCropPanelComponent$onCreate$2$2 listener) {
        NLEPlayerPublic nLEPlayerPublicLIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C767570Tx2 c767570Tx2 = this.p;
        if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
            nLEPlayerPublicLIZ.LLILLIZIL(listener);
        }
    }

    public final void A0(String str) {
        SurfaceView surfaceView = this.r;
        if (surfaceView != null) {
            Intrinsics.checkNotNull(surfaceView);
            if (surfaceView.getHolder().getSurface().isValid()) {
                SurfaceView surfaceView2 = this.r;
                Intrinsics.checkNotNull(surfaceView2);
                B0(str, surfaceView2);
                return;
            }
        }
        this.y = true;
    }

    public final void E0(C767610Tx6 c767610Tx6) {
        if (!this.f13595m) {
            return;
        }
        String strW61 = z0().w61();
        RectF rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        Pair<Integer, Integer> pair = C767640Tx9.LIZ().LIZJ;
        Boolean bool = Boolean.FALSE;
        C767610Tx6 c767610Tx62 = new C767610Tx6(strW61, rectF, 0.0f, pair, TuplesKt.to(bool, bool));
        if (c767610Tx62.LIZJ == c767610Tx6.LIZJ) {
            RectF rect1 = c767610Tx62.LIZIZ;
            RectF rect2 = c767610Tx6.LIZIZ;
            Intrinsics.checkNotNullParameter(rect1, "rect1");
            Intrinsics.checkNotNullParameter(rect2, "rect2");
            if (C422670Gb0.LJII(rect1.left, rect2.left) && C422670Gb0.LJII(rect1.top, rect2.top) && C422670Gb0.LJII(rect1.right, rect2.right) && C422670Gb0.LJII(rect1.bottom, rect2.bottom) && c767610Tx62.LJ.getFirst().booleanValue() == c767610Tx6.LJ.getFirst().booleanValue() && c767610Tx62.LJ.getSecond().booleanValue() == c767610Tx6.LJ.getSecond().booleanValue()) {
                this.l.remove(strW61);
                this.v.LJFF(bool);
                return;
            }
        }
        this.l.add(strW61);
        this.v.LJFF(Boolean.TRUE);
    }

    public static void t0(C767610Tx6 c767610Tx6, InterfaceC732090Sgu interfaceC732090Sgu) {
        float functionRotation = interfaceC732090Sgu.LJIL().getFunctionRotation();
        float f = c767610Tx6.LIZJ;
        if (functionRotation == f) {
            interfaceC732090Sgu.LJJIIJZLJL(interfaceC732090Sgu.LJIL().getRotation(), Float.valueOf(c767610Tx6.LIZJ));
        } else {
            interfaceC732090Sgu.LJJIIJZLJL(0.0f, Float.valueOf(f));
        }
    }

    public static void s0(C767610Tx6 c767610Tx6, InterfaceC732090Sgu interfaceC732090Sgu) {
        RectF rectF = c767610Tx6.LIZIZ;
        if (rectF.top != 0.0f || rectF.left != 0.0f || rectF.right != 1.0f || rectF.bottom != 1.0f || C760310TlK.LIZ(interfaceC732090Sgu.LJJJ())) {
            interfaceC732090Sgu.LJIIIIZZ(TuplesKt.to(Float.valueOf(c767610Tx6.LIZIZ.left), Float.valueOf(c767610Tx6.LIZIZ.top)), TuplesKt.to(Float.valueOf(c767610Tx6.LIZIZ.right), Float.valueOf(c767610Tx6.LIZIZ.bottom)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v72, types: [X.0Tx2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r25v1, types: [X.0Tor] */
    /* JADX WARN: Type inference failed for: r5v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.0Tx2] */
    public final void B0(String str, SurfaceView surfaceView) throws Resources.NotFoundException {
        boolean z;
        int i;
        Pair pair;
        String str2;
        boolean z2;
        NLECanvasClip nLECanvasClipLIZ;
        boolean z3;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        Pair pair2;
        Pair pair3;
        int iDip2Px;
        Pair pair4;
        float fFloatValue5;
        float fFloatValue6;
        float fFloatValue7;
        Pair pair5;
        for (InterfaceC741680SwN interfaceC741680SwN : x0().Ae().LJJIJLIJ()) {
            int i2 = 0;
            for (Object obj : interfaceC741680SwN.getEditor().LJIIJ().LLJ()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
                if (Intrinsics.areEqual(interfaceC732090Sgu.LJJIJIIJI(), str) && i2 < interfaceC741680SwN.getData().getOriginDataList().size()) {
                    InfiniClipOriginalData data = interfaceC741680SwN.getData().getOriginDataList().get(i2);
                    CreationData creationData = getCreationData();
                    Pair surfaceSize = TuplesKt.to(Integer.valueOf(surfaceView.getWidth()), Integer.valueOf(surfaceView.getHeight()));
                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
                    float fFloatValue8 = 0.0f;
                    if (data.getOriginRotation() > 0 && ((data.getOriginRotation() / 90.0f) + 1) % 2 == 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = C430870GoE.LIZ[data.getType().ordinal()];
                    if (i4 != 1) {
                        if (i4 == 2) {
                            if (z) {
                                pair5 = TuplesKt.to(Integer.valueOf(data.getOriginHeight()), Integer.valueOf(data.getOriginWidth()));
                            } else {
                                pair5 = TuplesKt.to(Integer.valueOf(data.getOriginWidth()), Integer.valueOf(data.getOriginHeight()));
                            }
                            String draftDirFilePath = data.getDraftDirFilePath();
                            String draftDirFilePath2 = data.getDraftDirFilePath();
                            int duration = data.getDuration();
                            int duration2 = data.getDuration();
                            if (((Number) pair5.getFirst()).intValue() == 0 || ((Number) pair5.getSecond()).intValue() == 0) {
                                pair5 = surfaceSize;
                            }
                            z2 = 0;
                            i = 1;
                            str2 = null;
                            nLECanvasClipLIZ = C767030TwA.LIZ(new C767060TwD(draftDirFilePath, draftDirFilePath2, 1, pair5, surfaceSize, duration, 0, duration2, data.getOriginResourcePath(), false, data.getOriginRotation(), null, null, null, null, null, null, null, null, null, 0, 0, null, 0, 0, null, null, null, 536868864));
                        } else {
                            throw new IllegalArgumentException("unsupported composer type");
                        }
                    } else {
                        i = 1;
                        if (z) {
                            pair = TuplesKt.to(Integer.valueOf(data.getOriginHeight()), Integer.valueOf(data.getOriginWidth()));
                        } else {
                            pair = TuplesKt.to(Integer.valueOf(data.getOriginWidth()), Integer.valueOf(data.getOriginHeight()));
                        }
                        String draftDirFilePath3 = data.getDraftDirFilePath();
                        if (draftDirFilePath3.length() == 0) {
                            draftDirFilePath3 = data.getOriginResourcePath();
                        }
                        int duration3 = data.getDuration();
                        int duration4 = data.getDuration();
                        if (((Number) pair.getFirst()).intValue() == 0 || ((Number) pair.getSecond()).intValue() == 0) {
                            pair = surfaceSize;
                        }
                        str2 = null;
                        z2 = 0;
                        nLECanvasClipLIZ = C767040TwB.LIZ(new C767050TwC(draftDirFilePath3, duration3, 0, duration4, pair, surfaceSize, data.getOriginBitrate(), data.getOriginFps(), data.getOriginCodeId(), data.getOriginResourcePath(), false, null, null, null, null, null, null, null, 0.0f, null, null, 0, 0, null, 0, 0, null, null, null, 1073738752));
                    }
                    C760440TlX c760440TlX = C760440TlX.LIZ;
                    CanvasClip[] canvasClipArr = new CanvasClip[i];
                    canvasClipArr[z2] = nLECanvasClipLIZ;
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(canvasClipArr);
                    CreationReviewerExtKt.LLLZ(creationData);
                    InfiniTrackModel infiniTrackModelLIZLLL = C760440TlX.LIZLLL(c760440TlX, arrayListArrayListOf, surfaceSize, z2, z2, str2, str2, z2, 688);
                    NLEModel nLEModelLIZ = new C766790Tvm(infiniTrackModelLIZLLL).LIZ();
                    NLEEditor nLEEditor = new NLEEditor();
                    nLEEditor.LJIILLIIL(nLEModelLIZ);
                    nLEEditor.LIZJ();
                    PackEditor packEditor = new PackEditor(nLEEditor);
                    this.q = packEditor;
                    Intrinsics.checkNotNull(packEditor);
                    packEditor.LJIJI();
                    ClipCropDecoration clipCropDecorationLJJJ = interfaceC732090Sgu.LJJJ();
                    if (!InfiniPackDataReviewerExtKt.LJJJLL(interfaceC741680SwN.getData()) && !InfiniPackDataReviewerExtKt.LJJL(interfaceC741680SwN.getData())) {
                        z3 = false;
                    } else {
                        z3 = true;
                        if (1 != 0) {
                            Pair<Float, Float> rightBottomPoint = clipCropDecorationLJJJ.getRightBottomPoint();
                            if (rightBottomPoint != null) {
                                fFloatValue = rightBottomPoint.getFirst().floatValue();
                            } else {
                                fFloatValue = 1.0f;
                            }
                            Pair<Float, Float> leftTopPoint = clipCropDecorationLJJJ.getLeftTopPoint();
                            if (leftTopPoint != null) {
                                fFloatValue2 = leftTopPoint.getFirst().floatValue();
                            } else {
                                fFloatValue2 = 0.0f;
                            }
                            float f = fFloatValue - fFloatValue2;
                            Pair<Float, Float> rightBottomPoint2 = clipCropDecorationLJJJ.getRightBottomPoint();
                            if (rightBottomPoint2 != null) {
                                fFloatValue3 = rightBottomPoint2.getSecond().floatValue();
                            } else {
                                fFloatValue3 = 1.0f;
                            }
                            Pair<Float, Float> leftTopPoint2 = clipCropDecorationLJJJ.getLeftTopPoint();
                            if (leftTopPoint2 != null) {
                                fFloatValue4 = leftTopPoint2.getSecond().floatValue();
                            } else {
                                fFloatValue4 = 0.0f;
                            }
                            float f2 = fFloatValue3 - fFloatValue4;
                            Pair<Float, Float> leftTopPoint3 = clipCropDecorationLJJJ.getLeftTopPoint();
                            if (C422670Gb0.LJ() == 1.0f && C422670Gb0.LJFF() == 1.0f) {
                                pair2 = TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f));
                            } else {
                                float f3 = 2;
                                float f4 = 1;
                                float fLJ = (C422670Gb0.LJ() * f) / ((f4 - C422670Gb0.LJ()) * f3);
                                float fLJFF = (C422670Gb0.LJFF() * f2) / (f3 * (f4 - C422670Gb0.LJFF()));
                                if (leftTopPoint3 == null || (pair2 = TuplesKt.to(Float.valueOf(leftTopPoint3.getFirst().floatValue() - fLJ), Float.valueOf(leftTopPoint3.getSecond().floatValue() - fLJFF))) == null) {
                                    pair2 = TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f));
                                }
                            }
                            Pair<Float, Float> rightBottomPoint3 = clipCropDecorationLJJJ.getRightBottomPoint();
                            float fLJ2 = C422670Gb0.LJ();
                            Float fValueOf = Float.valueOf(1.0f);
                            if (fLJ2 == 1.0f && C422670Gb0.LJFF() == 1.0f) {
                                pair3 = TuplesKt.to(fValueOf, fValueOf);
                            } else {
                                float f5 = 2;
                                float f6 = 1;
                                float fLJ3 = (f * C422670Gb0.LJ()) / ((f6 - C422670Gb0.LJ()) * f5);
                                float fLJFF2 = (f2 * C422670Gb0.LJFF()) / (f5 * (f6 - C422670Gb0.LJFF()));
                                if (rightBottomPoint3 == null || (pair3 = TuplesKt.to(Float.valueOf(rightBottomPoint3.getFirst().floatValue() + fLJ3), Float.valueOf(rightBottomPoint3.getSecond().floatValue() + fLJFF2))) == null) {
                                    pair3 = TuplesKt.to(fValueOf, fValueOf);
                                }
                            }
                            clipCropDecorationLJJJ = new ClipCropDecoration(pair2, pair3);
                        }
                    }
                    INLEDecoration decoration = ((CanvasClip) CollectionsKt___CollectionsKt.first((List) infiniTrackModelLIZLLL.getTrack().mo982getClipList())).getDecoration(ClipTransformDecoration.class);
                    Intrinsics.checkNotNull(decoration);
                    ClipTransformDecoration clipTransformDecoration = (ClipTransformDecoration) decoration;
                    float fitScale = clipTransformDecoration.getFitScale();
                    int iLJIIIZ = C706770RhA.LJIIIZ(C2274291DtI.LJ(this));
                    if (this.s) {
                        iLJIIIZ = this.n;
                    }
                    float f7 = iLJIIIZ;
                    float fIntValue = f7 - (((Number) this.z.getValue()).intValue() * 2.0f);
                    float fIntValue2 = ((InfiniBusinessRootApi) this.h.getValue(this, D[2])).getRootSize().getSecond().intValue();
                    Resources resources = C2274291DtI.LJ(this).getResources();
                    Object value = x0().f9().getValue();
                    Intrinsics.checkNotNull(value);
                    int i5 = ((C736770SoS) value).LIZLLL;
                    try {
                        iDip2Px = resources.getDimensionPixelSize(R.dimen.__res_0x7f070e94);
                    } catch (Resources.NotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pre172.cro2.uni32", "gbasloc1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                        iDip2Px = (int) UIUtils.dip2Px(44.0f);
                    }
                    int i6 = i5 + iDip2Px;
                    float f8 = i6;
                    float fIntValue3 = ((fIntValue2 - f8) - ((Number) this.A.getValue()).intValue()) - ((Number) this.B.getValue()).intValue();
                    if (data.getRotatedWidth() / data.getRotatedHeight() > fIntValue / fIntValue3) {
                        pair4 = TuplesKt.to(Float.valueOf(fIntValue), Float.valueOf((fIntValue / data.getRotatedWidth()) * data.getRotatedHeight()));
                    } else {
                        pair4 = TuplesKt.to(Float.valueOf((fIntValue3 / data.getRotatedHeight()) * data.getRotatedWidth()), Float.valueOf(fIntValue3));
                    }
                    C767650TxA c767650TxA = new C767650TxA(((((((fIntValue2 - ((Number) this.A.getValue()).intValue()) + ((Number) this.B.getValue()).intValue()) - f8) / 2) + f8) / fIntValue2) - 0.5f, (((Number) pair4.getFirst()).floatValue() * fitScale) / f7, ((Number) this.B.getValue()).intValue() + i6, ((Number) this.A.getValue()).intValue(), ((Number) this.z.getValue()).intValue());
                    String strLJJIJIIJI = interfaceC732090Sgu.LJJIJIIJI();
                    ClipTransformDecoration clipTransformDecorationLJIL = interfaceC732090Sgu.LJIL();
                    Pair<Integer, Integer> unifyRatio = null;
                    for (InterfaceC741680SwN interfaceC741680SwN2 : x0().Ae().LJJIJLIJ()) {
                        int i7 = 0;
                        for (Object obj2 : interfaceC741680SwN2.getEditor().LJIIJ().LLJ()) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (Intrinsics.areEqual(((InterfaceC732090Sgu) obj2).LJJIJIIJI(), strLJJIJIIJI) && i7 < interfaceC741680SwN2.getData().getOriginDataList().size()) {
                                unifyRatio = interfaceC741680SwN2.getData().getOriginDataList().get(i7).getUnifyRatio();
                            }
                            i7 = i8;
                        }
                    }
                    Pair<Float, Float> leftTopPoint4 = clipCropDecorationLJJJ.getLeftTopPoint();
                    if (leftTopPoint4 != null) {
                        fFloatValue5 = leftTopPoint4.getFirst().floatValue();
                    } else {
                        fFloatValue5 = 0.0f;
                    }
                    Pair<Float, Float> leftTopPoint5 = clipCropDecorationLJJJ.getLeftTopPoint();
                    if (leftTopPoint5 != null) {
                        fFloatValue8 = leftTopPoint5.getSecond().floatValue();
                    }
                    Pair<Float, Float> rightBottomPoint4 = clipCropDecorationLJJJ.getRightBottomPoint();
                    if (rightBottomPoint4 != null) {
                        fFloatValue6 = rightBottomPoint4.getFirst().floatValue();
                    } else {
                        fFloatValue6 = 1.0f;
                    }
                    Pair<Float, Float> rightBottomPoint5 = clipCropDecorationLJJJ.getRightBottomPoint();
                    if (rightBottomPoint5 != null) {
                        fFloatValue7 = rightBottomPoint5.getSecond().floatValue();
                    } else {
                        fFloatValue7 = 1.0f;
                    }
                    RectF rectF = new RectF(fFloatValue5, fFloatValue8, fFloatValue6, fFloatValue7);
                    float functionRotation = clipTransformDecorationLJIL.getFunctionRotation();
                    if (unifyRatio == null) {
                        unifyRatio = C767640Tx9.LIZ().LIZJ;
                    }
                    C767610Tx6 c767610Tx6 = new C767610Tx6(strLJJIJIIJI, rectF, functionRotation, unifyRatio, TuplesKt.to(Boolean.valueOf(clipTransformDecorationLJIL.isMirrorX()), Boolean.valueOf(clipTransformDecorationLJIL.isMirrorY())));
                    C767630Tx8 c767630Tx8 = new C767630Tx8(c767650TxA, c767610Tx6, data, (UnifyEditorCropPreviewComponent$resultDelegate$2$1) this.f13596t.getValue());
                    PackEditor packEditor2 = this.q;
                    Intrinsics.checkNotNull(packEditor2);
                    ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) packEditor2.LJIIJ().LLJ())).LJIILJJIL(0.0f, c767650TxA.LIZ, c767650TxA.LIZIZ, clipTransformDecoration.getFitScale(), clipTransformDecoration.getRotation());
                    PackEditor packEditor3 = this.q;
                    Intrinsics.checkNotNull(packEditor3);
                    ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) packEditor3.LJIIJ().LLJ())).LIZLLL(c767610Tx6.LJ.getFirst().booleanValue(), c767610Tx6.LJ.getSecond().booleanValue());
                    ClipTrimDecoration clipTrimDecorationLJJIJ = interfaceC732090Sgu.LJJIJ();
                    PackEditor packEditor4 = this.q;
                    Intrinsics.checkNotNull(packEditor4);
                    ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) packEditor4.LJIIJ().LLJ())).LJIIJJI(clipTrimDecorationLJJIJ.getSpeedInTrack(), clipTrimDecorationLJJIJ.getResourceStartTime(), clipTrimDecorationLJJIJ.getResourceEndTime(), 0L, (long) ((clipTrimDecorationLJJIJ.getResourceEndTime() - clipTrimDecorationLJJIJ.getResourceStartTime()) / clipTrimDecorationLJJIJ.getSpeedInTrack()), "UnifyCropInitNLEHelper");
                    if (z3) {
                        Pair<Float, Float> pairLJI = C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ()));
                        Pair<Float, Float> pairLJI2 = C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL()));
                        if (pairLJI != null && pairLJI2 != null) {
                            PackEditor packEditor5 = this.q;
                            Intrinsics.checkNotNull(packEditor5);
                            ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) packEditor5.LJIIJ().LLJ())).LJIIIIZZ(pairLJI, pairLJI2);
                        }
                    }
                    if (EditBasicUEI.LIZ() && this.p != null) {
                        setState(new ALambdaS241S0300000_18(this, data, c767630Tx8, 124));
                        C767570Tx2 c767570Tx2 = this.p;
                        Intrinsics.checkNotNull(c767570Tx2);
                        c767570Tx2.LIZ().pause();
                        ?? r1 = this.p;
                        Intrinsics.checkNotNull(r1);
                        r1.LIZIZ(z2, nLEEditor, z2);
                        setState(new ALambdaS902S0100000_18(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
                    } else {
                        setState(AFLambdaS375S0000000_18.get$arr$(314));
                        C767570Tx2 c767570Tx22 = this.p;
                        if (c767570Tx22 != null) {
                            ((NLEPlayerPublic) c767570Tx22.LIZ.LJIIIIZZ()).destroy();
                        }
                        ?? c767570Tx23 = new C767570Tx2((String) this.e.getValue(), getCreationData());
                        ((NLEPlayerPublic) c767570Tx23.LIZ.LJIIIIZZ()).LLILLIZIL(new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewComponent$initNLEHelper$1$1$4$1
                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void LIZIZ() {
                                Intrinsics.checkNotNullParameter(this, "this");
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void onPlayEnd() {
                                Intrinsics.checkNotNullParameter(this, "this");
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void onPrepared() {
                                Intrinsics.checkNotNullParameter(this, "this");
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void LJI() {
                                Intrinsics.checkNotNullParameter(this, "this");
                                this.LIZ.setState(AFLambdaS375S0000000_18.get$arr$(315));
                                UnifyEditorCropPreviewComponent unifyEditorCropPreviewComponent = this.LIZ;
                                Long l = unifyEditorCropPreviewComponent.b.LIZ;
                                if (l != null) {
                                    CreativeMonitorExperiment.LJII("tool_performance_crop_panel_enter", new ALambdaS7S0100200_16(SystemClock.elapsedRealtime(), l.longValue(), unifyEditorCropPreviewComponent, 7));
                                }
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void LIZ(int i9, long j) {
                                this.LIZ.setState(new ALambdaS23S0000100_18(j, 10));
                            }
                        });
                        c767570Tx23.LIZ.LJIIIIZZ().LLILII(surfaceView, NLESurfaceFlag.PREVIEW_DEFAULT);
                        c767570Tx23.LIZIZ(z2, nLEEditor, true);
                        setState(new ALambdaS96S0400000_18((C767570Tx2) c767570Tx23, data, this, c767630Tx8, 28));
                        this.p = c767570Tx23;
                    }
                    this.u.LJFF(Boolean.TRUE);
                }
                i2 = i3;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyEditorCropPreviewComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, C2082407z1 unifyEditorPerfMobParams) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(unifyEditorPerfMobParams, "unifyEditorPerfMobParams");
        this.a = diContainer;
        this.b = unifyEditorPerfMobParams;
        this.c = AFLambdaS316S0000000_18.get$arr$(679);
        this.d = new ALambdaS849S0100000_18(this, 871);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 870));
        this.f = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.g = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniBusinessRootApi.class);
        this.i = C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC768210Ty4.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC764340Trp.class);
        this.k = new LinkedHashMap();
        this.l = new LinkedHashSet();
        this.n = C706770RhA.LJIIIZ(C2274291DtI.LJ(this));
        this.s = PhotosScaleService.INSTANCE.isFlexibleScreen(C2274291DtI.LJFF(this));
        this.f13596t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 869));
        Boolean bool = Boolean.FALSE;
        this.u = new C692300Qyv<>(bool);
        this.v = new C692300Qyv<>(bool);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 866));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(794));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 702));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 703));
        this.C = new MutableLiveData<>();
    }

    public final float u0(C767610Tx6 c767610Tx6, InterfaceC732090Sgu interfaceC732090Sgu, InterfaceC741680SwN interfaceC741680SwN, InfiniClipOriginalData infiniClipOriginalData) {
        float f;
        float fFloatValue;
        if (interfaceC732090Sgu.LJIL().getRotation() != 0.0f) {
            return 0.0f;
        }
        RectF rectF = c767610Tx6.LIZIZ;
        float rotatedWidth = (rectF.right - rectF.left) * infiniClipOriginalData.getRotatedWidth();
        RectF rectF2 = c767610Tx6.LIZIZ;
        float rotatedHeight = (rectF2.bottom - rectF2.top) * infiniClipOriginalData.getRotatedHeight();
        Pair pairLIZIZ = C2276561Dwx.LIZIZ(getCreationData());
        RatioUtils ratioUtils = RatioUtils.INSTANCE;
        float f2 = rotatedWidth / rotatedHeight;
        boolean zIs9to16 = ratioUtils.is9to16(f2);
        x0().H50(interfaceC741680SwN, false, "UnifyEditorCropPreviewComponent.doScale", C761230Tmo.LIZ(RenderBuz.CROP, RenderOp.UPDATE));
        float canvasHeightOnSurface = interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface() * 1.0f;
        float canvasWidthOnSurface = interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface() * 1.0f;
        if (f2 > canvasWidthOnSurface / canvasHeightOnSurface) {
            f = canvasWidthOnSurface / rotatedWidth;
        } else {
            f = canvasHeightOnSurface / rotatedHeight;
        }
        C769070TzS c769070TzS = C769070TzS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("crop: veScale[");
        sb.append(f);
        sb.append(']');
        ToolsLogUtil.i(c769070TzS, StringBuilderCache.release(sb));
        float functionRotation = (interfaceC732090Sgu.LJIL().getFunctionRotation() + 360.0f) % 360.0f;
        if (functionRotation == 270.0f || functionRotation == 90.0f) {
            zIs9to16 = ratioUtils.is9to16(rotatedHeight / rotatedWidth);
            rotatedWidth = rotatedHeight;
            rotatedHeight = rotatedWidth;
        }
        if (zIs9to16) {
            fFloatValue = (((Number) pairLIZIZ.getSecond()).floatValue() * 1.0f) / rotatedHeight;
        } else {
            fFloatValue = (((Number) pairLIZIZ.getFirst()).floatValue() * 1.0f) / rotatedWidth;
        }
        float f3 = fFloatValue / f;
        ToolsLogUtil.i(c769070TzS, "crop re-scale called: cropResourceWidth[" + rotatedWidth + "], cropResourceHeight[" + rotatedHeight + "], surfaceSize[" + ((Number) pairLIZIZ.getFirst()).intValue() + ", " + ((Number) pairLIZIZ.getSecond()).intValue() + "], is9to16[" + zIs9to16 + "], newScale[" + f3 + ']');
        interfaceC732090Sgu.LIZ(f3, f3);
        return f3;
    }
}
