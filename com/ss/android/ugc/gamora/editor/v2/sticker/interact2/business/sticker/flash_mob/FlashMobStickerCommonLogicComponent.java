package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import O.O;
import X.C0S4R;
import X.C1395270mIs;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C373640Ee7;
import X.C418520GMl;
import X.C680150QfK;
import X.C680170QfM;
import X.C706770RhA;
import X.C734720Sl9;
import X.C734770SlE;
import X.C736350Snm;
import X.C737430SpW;
import X.C738840Srn;
import X.C739020Ss5;
import X.C739310SsY;
import X.C739360Ssd;
import X.C739390Ssg;
import X.C739520Sst;
import X.C743300Syz;
import X.C743850Szs;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC739180SsL;
import X.InterfaceC739320SsZ;
import X.InterfaceC739380Ssf;
import X.InterfaceC739530Ssu;
import Y.AObjectS155S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import com.ss.android.ugc.aweme.sticker.flash.gather.FlashMobGatherTitleResponse;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.restore.FlashStickerMeasureUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.flash_mob.FlashMobStickerModel;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS430S0000000_17;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes10.dex */
public final class FlashMobStickerCommonLogicComponent extends LogicComponent<InterfaceC739530Ssu> implements InterfaceC739530Ssu, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;
    public final Lazy f;
    public final HashMap<String, FlashMobGatherTitleResponse> g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final String k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    public final IEditDataDelegate t0() {
        return (IEditDataDelegate) this.d.getValue(this, l[2]);
    }

    public final EditStickerAdaptApi u0() {
        return (EditStickerAdaptApi) this.b.getValue(this, l[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((IEditPageEventsDelegate) this.c.getValue(this, l[1])).LJFF().LIZ(this, new AObjectS155S0100000_17(this, 193));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FlashMobStickerCommonLogicComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FlashMobStickerCommonLogicComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FlashMobStickerCommonLogicComponent.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final RectF s0() {
        StickerContainer container;
        Pair pair;
        float leftBorderMarginDp;
        float topBorderMarginDp;
        float rightBorderMarginDp;
        float bottomBorderMarginDp;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        InterfaceC733950Sju interfaceC733950SjuInvoke2;
        Activity activityLJ = C2274291DtI.LJ(this);
        Function0<InterfaceC733950Sju> value = u0().ce().getValue();
        if (value != null && (interfaceC733950SjuInvoke2 = value.invoke()) != null) {
            container = interfaceC733950SjuInvoke2.getContainer();
        } else {
            container = null;
        }
        if (C0S4R.LIZ()) {
            Function0<InterfaceC733950Sju> value2 = u0().ce().getValue();
            if (value2 != null && (interfaceC733950SjuInvoke = value2.invoke()) != null) {
                pair = TuplesKt.to(Integer.valueOf(interfaceC733950SjuInvoke.LJJIIZI().LIZJ()), Integer.valueOf(interfaceC733950SjuInvoke.LJJIIZI().LIZ()));
            } else {
                pair = TuplesKt.to(0, 0);
            }
        } else {
            C736350Snm.LIZ.getClass();
            pair = TuplesKt.to(Integer.valueOf(C736350Snm.LJIIJJI(container)), Integer.valueOf(C736350Snm.LJIIJJI(container)));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (container != null) {
            leftBorderMarginDp = container.getLeftBorderMarginDp();
        } else {
            leftBorderMarginDp = 8.0f;
        }
        float fX0 = x0(UIUtils.dip2Px(activityLJ, leftBorderMarginDp), container);
        if (container != null) {
            topBorderMarginDp = container.getTopBorderMarginDp();
        } else {
            topBorderMarginDp = 86.0f;
        }
        float fDip2Px = UIUtils.dip2Px(activityLJ, topBorderMarginDp);
        float f = iIntValue;
        if (container != null) {
            rightBorderMarginDp = container.getRightBorderMarginDp();
        } else {
            rightBorderMarginDp = 56.0f;
        }
        float fX02 = f - x0(UIUtils.dip2Px(activityLJ, rightBorderMarginDp), container);
        float f2 = iIntValue2;
        if (container != null) {
            bottomBorderMarginDp = container.getBottomBorderMarginDp();
        } else {
            bottomBorderMarginDp = 201.0f;
        }
        return new RectF(fX0, fDip2Px, fX02, f2 - UIUtils.dip2Px(activityLJ, bottomBorderMarginDp));
    }

    public FlashMobStickerCommonLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.c = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.d = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC739180SsL.class);
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC739320SsZ.class);
        this.g = new HashMap<>();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1170));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(915));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1028));
        this.k = "FlashMobStickerCommonLogicComponent";
    }

    @Override // X.InterfaceC739530Ssu
    public final void VS0(InteractStickerStruct interactStickerStruct) {
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
        FlashMobInfoStruct flashMobInfoStruct3 = interactStickerStruct.flashMobInfo;
        if (flashMobInfoStruct3 == null) {
            return;
        }
        String str = flashMobInfoStruct3.text;
        if (str == null) {
            str = "";
        }
        try {
            String strReplaceAll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\r|\n").matcher(str).replaceAll("");
            Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
            str = strReplaceAll;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.v2.st.int9.bu.st.fla2.fla12", "remnelin1", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(C418520GMl.LIZIZ, O.C("[FlashMobStickerCommonLogicComponent.kt removeBlankChar] crash: ", th.getMessage()), th);
        }
        flashMobInfoStruct3.text = str;
        C739020Ss5 value = ((InterfaceC739180SsL) this.e.getValue()).Kp0().getValue();
        if (value != null) {
            ((InterfaceC739320SsZ) this.f.getValue()).ch1(value, flashMobInfoStruct3);
            InteractStickerStruct interactStickerStructLJ = t0().LJZ().LJ();
            if (interactStickerStructLJ != null) {
                interactStickerStructLJ.flashMobInfo = flashMobInfoStruct3;
            }
            InteractStickerStruct interactStickerStructLJ2 = t0().LJZ().LJ();
            if (interactStickerStructLJ2 != null) {
                interactStickerStructLJ2.setTextStruct(interactStickerStruct.getTextStruct());
            }
            InteractStickerStruct interactStickerStructLJ3 = t0().LJZ().LJ();
            if (interactStickerStructLJ3 != null && (flashMobInfoStruct2 = interactStickerStructLJ3.flashMobInfo) != null) {
                flashMobInfoStruct2.isJoinMode = true;
            }
            value.M.getBizModel().isJoinMode = true;
        }
        InteractStickerStruct interactStickerStructLJ4 = t0().LJZ().LJ();
        if (interactStickerStructLJ4 != null && (flashMobInfoStruct = interactStickerStructLJ4.flashMobInfo) != null) {
            flashMobInfoStruct.id = flashMobInfoStruct3.id;
        }
    }

    public final float x0(float f, StickerContainer stickerContainer) {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        if (C0S4R.LIZ()) {
            Function0<InterfaceC733950Sju> value = u0().ce().getValue();
            if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
                return interfaceC733950SjuInvoke.LJJIIZI().LJII(f);
            }
            return 0.0f;
        }
        return C734770SlE.LIZJ(f, stickerContainer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, android.view.View, com.bytedance.dux.text.DuxTextView] */
    @Override // X.InterfaceC739530Ssu
    public final Pair qN0(View view, String tipsText) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(tipsText, "tipsText");
        if (!C743300Syz.LIZ().getFlashMobStickerConfig().getHasFlashTips() || view == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup) || (viewGroup = (ViewGroup) parent) == null) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bbt);
        objectRef.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == 0) {
            Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            ?? duxTextView = new DuxTextView(applicationContext, null, 0);
            objectRef.element = duxTextView;
            duxTextView.setId(R.id.bbt);
            SceneContextHookUtil.setViewInvokePoint(duxTextView, "com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCommonLogicComponent.showRenderTipsView()");
        }
        try {
            ViewParent parent2 = ((DuxTextView) objectRef.element).getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, (View) objectRef.element);
            }
            viewGroup.addView((View) objectRef.element);
            FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
            DuxTextView duxTextView2 = (DuxTextView) objectRef.element;
            flashMobUtils.getClass();
            FlashMobUtils.LJIILIIL(duxTextView2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.fla2.fla12", "srentipv", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FlashMobStickerEditScene.kt showTipsView1 ");
            sb.append(e.getMessage());
            C737430SpW.LIZIZ(StringBuilderCache.release(sb));
        }
        ((View) objectRef.element).setVisibility(4);
        ((TextView) objectRef.element).setText(tipsText);
        return TuplesKt.to(objectRef.element, BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.j.getValue(), null, null, new FlashMobStickerCommonLogicComponent$showRenderTipsView$job$1(objectRef, view, null), 3, null));
    }

    @Override // X.InterfaceC739530Ssu
    public final C739520Sst Wf0(int i, int i2) {
        int iPx2dip;
        float fFloatValue;
        float fLJIIIZ;
        int iLJIIJJI;
        float fLIZ;
        int iLJII;
        InterfaceC732660Shp editStickerServiceApi = u0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi == null) {
            return new C739520Sst(0.0f, 0.35f, 0.0f, 0.0f, 29);
        }
        int i3 = 0;
        if (AVScreenAdaptPresenter.LIZ.LJIIIZ() == 0 || (iPx2dip = UIUtils.px2dip(C2274291DtI.LJ(this), (C706770RhA.LJIIIZ(C2274291DtI.LJ(this)) - ((IEditPageEventsDelegate) this.c.getValue(this, l[1])).getEditor().LJJIIJ(null).width) / 2.0f)) < 0) {
            iPx2dip = 0;
        }
        if (C0S4R.LIZ()) {
            C734720Sl9 c734720Sl9 = editStickerServiceApi.Xw0().LJJIIZI().LIZIZ;
            if (c734720Sl9 != null) {
                i3 = (int) c734720Sl9.LJII;
            }
            iPx2dip = i3;
        }
        Float f = editStickerServiceApi.Lv().LJIIJJI;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 86.0f;
        }
        FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
        float actualDefaultScale = i * companion.getActualDefaultScale();
        float actualDefaultScale2 = i2 * companion.getActualDefaultScale();
        if (C0S4R.LIZ()) {
            fLJIIIZ = ((actualDefaultScale * 0.5f) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + iPx2dip;
            iLJIIJJI = editStickerServiceApi.Xw0().LJJIIZI().LIZJ();
        } else {
            fLJIIIZ = iPx2dip + ((actualDefaultScale * 0.5f) - C736350Snm.LJIIIZ(C736350Snm.LIZ)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            iLJIIJJI = C736350Snm.LJIIJJI(null);
        }
        float f2 = fLJIIIZ / iLJIIJJI;
        if (C0S4R.LIZ()) {
            fLIZ = (0.5f * actualDefaultScale2) + C739390Ssg.LIZ(fFloatValue) + 30.0f;
            iLJII = editStickerServiceApi.Xw0().LJJIIZI().LIZ();
        } else {
            fLIZ = (0.5f * actualDefaultScale2) + C739390Ssg.LIZ(fFloatValue) + 30.0f;
            C736350Snm.LIZ.getClass();
            iLJII = C736350Snm.LJII(null);
        }
        float f3 = fLIZ / iLJII;
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" stickerWidth:");
        sb.append(actualDefaultScale);
        sb.append(" stickerHeight:");
        sb.append(actualDefaultScale2);
        sb.append(" centerX:");
        sb.append(f2);
        sb.append(" centerY:");
        sb.append(f3);
        c743850Szs.LJIILIIL("FlashMobStickerEditScene", "calculateTargetPosition", StringBuilderCache.release(sb));
        return new C739520Sst(f2, f3, 0.0f, 0.0f, 28);
    }

    @Override // X.InterfaceC739530Ssu
    public final void kX0(String title, Function1 onSuccess, Function1 onFailed) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        FlashMobGatherTitleResponse flashMobGatherTitleResponse = this.g.get(title);
        if (flashMobGatherTitleResponse != null) {
            C1395270mIs.LIZJ(0L, new ALambdaS279S0300000_4(flashMobGatherTitleResponse, (FlashMobGatherTitleResponse) this, (FlashMobStickerCommonLogicComponent) onSuccess, (Function1<? super InteractStickerStruct, Unit>) 42));
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C373640Ee7(CoroutineExceptionHandler.Key, onFailed)), null, new FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2(this, title, null, onFailed, onSuccess, null), 2, null);
        }
    }

    @Override // X.InterfaceC739530Ssu
    public final FlashMobInfoStruct VC(KMutableProperty0<InteractStickerStruct> flashMobStructProperty, String flashMobTitle, Integer num, String str) {
        FlashMobInfoStruct flashMobInfoStruct;
        Intrinsics.checkNotNullParameter(flashMobStructProperty, "flashMobStructProperty");
        Intrinsics.checkNotNullParameter(flashMobTitle, "flashMobTitle");
        if (flashMobStructProperty.get() == null) {
            C739020Ss5 value = ((InterfaceC739180SsL) this.e.getValue()).Kp0().getValue();
            InteractStickerStruct interactStickerStructLIZ = null;
            if (value != null) {
                interactStickerStructLIZ = C739310SsY.LIZ(value, AFLambdaS430S0000000_17.get$arr$(14), AFLambdaS430S0000000_17.get$arr$(15), null);
            }
            flashMobStructProperty.set(interactStickerStructLIZ);
        }
        InteractStickerStruct interactStickerStruct = flashMobStructProperty.get();
        if (interactStickerStruct != null) {
            interactStickerStruct.setTextStruct(flashMobTitle);
            FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
            if (flashMobInfoStruct2 != null) {
                flashMobInfoStruct2.text = flashMobTitle;
                if (!TextUtils.isEmpty(str)) {
                    flashMobInfoStruct2.id = str;
                }
                if (num != null) {
                    flashMobInfoStruct2.type = num.intValue();
                }
            }
        }
        InteractStickerStruct interactStickerStruct2 = flashMobStructProperty.get();
        if (interactStickerStruct2 == null || (flashMobInfoStruct = interactStickerStruct2.flashMobInfo) == null) {
            flashMobInfoStruct = new FlashMobInfoStruct();
            flashMobInfoStruct.text = flashMobTitle;
            if (!TextUtils.isEmpty(str)) {
                flashMobInfoStruct.id = str;
            }
            if (num != null) {
                flashMobInfoStruct.type = num.intValue();
            }
        }
        return flashMobInfoStruct;
    }

    @Override // X.InterfaceC739530Ssu
    public final void pL0(final C739020Ss5 sticker, final String title, Integer num, final Function0 afterOnLayout) {
        final InterfaceC739180SsL flashMobStickerEditApi;
        int iIntValue;
        FlashMobInteractCommonStickerView flashMobInteractCommonStickerView;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(afterOnLayout, "afterOnLayout");
        final InterfaceC739320SsZ flashMobStickerApi = u0().hf0().getFlashMobStickerApi();
        if (flashMobStickerApi == null || (flashMobStickerEditApi = u0().hf0().getFlashMobStickerEditApi()) == null) {
            return;
        }
        FlashMobInfoStruct bizModel = sticker.M.getBizModel();
        bizModel.text = title;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        bizModel.type = iIntValue;
        C738840Srn.LIZ(sticker);
        TuplesKt.to(Float.valueOf(sticker.N.LJ.getCoreView().getPivotX()), Float.valueOf(sticker.N.LJ.getCoreView().getPivotY()));
        flashMobStickerApi.ch1(sticker, bizModel);
        u0().onStickerEvent(sticker, "project", EditStickerAdaptApi.StickerEventType.TEXT_CHANGE);
        View coreView = sticker.N.LJ.getCoreView();
        if ((coreView instanceof FlashMobInteractCommonStickerView) && (flashMobInteractCommonStickerView = (FlashMobInteractCommonStickerView) coreView) != null) {
            flashMobInteractCommonStickerView.e2(title);
        }
        sticker.N.LJ.getCoreView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Ssb
            public final /* synthetic */ boolean f = false;

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C739020Ss5 value;
                FlashMobStickerModel flashMobStickerModel;
                FlashMobInfoStruct bizModel2;
                String str;
                view.removeOnLayoutChangeListener(this);
                if (flashMobStickerApi.Ar0() && (value = flashMobStickerEditApi.Kp0().getValue()) != null && (flashMobStickerModel = value.M) != null && (bizModel2 = flashMobStickerModel.getBizModel()) != null && (str = bizModel2.text) != null && Intrinsics.areEqual(str, title)) {
                    FlashStickerMeasureUtils flashStickerMeasureUtils = FlashStickerMeasureUtils.LIZ;
                    String str2 = title;
                    C739020Ss5 c739020Ss5 = sticker;
                    RectF rectF = (RectF) this.h.getValue();
                    flashStickerMeasureUtils.getClass();
                    FlashStickerMeasureUtils.LIZ(str2, c739020Ss5, rectF);
                    if (this.f) {
                        sticker.N.setVisible(true);
                    }
                    afterOnLayout.invoke();
                }
            }
        });
        C739360Ssd c739360Ssd = sticker.N.LJ;
        if ((c739360Ssd instanceof C739360Ssd) && c739360Ssd != null) {
            c739360Ssd.setOnFlashStickerLayoutChangeListener(new InterfaceC739380Ssf() { // from class: X.0Ssc
                @Override // X.InterfaceC739380Ssf
                public final void LIZ() {
                    FlashStickerMeasureUtils flashStickerMeasureUtils = FlashStickerMeasureUtils.LIZ;
                    String str = title;
                    C739020Ss5 c739020Ss5 = sticker;
                    RectF rectF = (RectF) this.h.getValue();
                    flashStickerMeasureUtils.getClass();
                    FlashStickerMeasureUtils.LIZ(str, c739020Ss5, rectF);
                }
            });
        }
    }
}
