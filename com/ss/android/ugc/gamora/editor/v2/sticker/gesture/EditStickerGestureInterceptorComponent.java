package com.ss.android.ugc.gamora.editor.v2.sticker.gesture;

import X.C0SX6;
import X.C2363421HWv;
import X.C567970M9g;
import X.C680150QfK;
import X.C680170QfM;
import X.C711610Roy;
import X.C728340Sar;
import X.C728730SbU;
import X.C732860Si9;
import X.C736190SnW;
import X.C736250Snc;
import X.C736370Sno;
import X.C736460Snx;
import X.C736810SoW;
import X.C736890Soe;
import X.C743850Szs;
import X.C743890Szw;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC732900SiD;
import X.InterfaceC733950Sju;
import X.InterfaceC734820SlJ;
import X.InterfaceC735130Slo;
import X.InterfaceC736910Sog;
import X.InterfaceC738070SqY;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.editSticker.interceptor.AdsorptionInterceptor;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS0S0000003_17;
import kotlin.jvm.internal.ALambdaS6S0002000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EditStickerGestureInterceptorComponent extends UISlotComponent<EditStickerGestureInterceptorApi, EditStickerGestureInterceptorScene, C736890Soe, C736810SoW> implements EditStickerGestureInterceptorApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final C680150QfK d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final HashSet<String> i;
    public final HashSet<String> j;
    public final String k;
    public final Function0<C736890Soe> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C736810SoW> f13924m;
    public final Lazy n;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C736890Soe> getDefaultStates() {
        return this.l;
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

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C736810SoW> getSceneActions() {
        return this.f13924m;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<EditStickerGestureInterceptorScene> getSceneInstance() {
        return (Function0) this.n.getValue();
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.h.getValue();
    }

    public final EditStickerAdaptApi s0() {
        return (EditStickerAdaptApi) this.d.getValue(this, o[0]);
    }

    public final InterfaceC732660Shp t0() {
        return (InterfaceC732660Shp) this.c.getValue();
    }

    public final EditStickerGestureInterceptorScene u0() {
        return (EditStickerGestureInterceptorScene) this.b.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditStickerGestureInterceptorComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
    }

    public final void x0() {
        boolean z;
        boolean z2 = false;
        if (!jy().LIZLLL().LJLLL().LJIIJJI() && !jy().LIZLLL().LJLLL().LJFF()) {
            z = false;
        } else {
            z = true;
        }
        if (jy().LIZLLL().LJLLL().LJLJJLL() || jy().LIZLLL().LJLLL().LJFF()) {
            z2 = true;
        }
        RectF rectFF91 = s0().F91(z);
        u0().LLJJL(rectFF91, z, z2);
        if (z2) {
            u0().LLJJJIL(rectFF91);
        }
        u0().LLJJIJIIJIL(null);
        u0().LLJJIJIL(null, z);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        View view;
        super.onStart();
        s0().Ak().observe(this, new AObjectS287S0100000_17(this, 181));
        s0().Qi0().observe(this, new AObjectS287S0100000_17(this, 182));
        s0().K71().observe(this, new AObjectS287S0100000_17(this, 183));
        s0().U71().observe(this, new AObjectS287S0100000_17(this, 184));
        C711610Roy c711610RoyF9 = s0().jy().LJFF().f9();
        if (c711610RoyF9 != null && (view = u0().getView()) != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (!s0().F41().LIZ() && s0().F41().LIZ != EditStickerAdaptApi.StickerEnvironmentConfig.PageType.COVER_CHANGE_PAGE && s0().F41().LIZ != EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_PUBLISH_PREVIEW_PAGE) {
                marginLayoutParams.topMargin = c711610RoyF9.LIZ;
                marginLayoutParams.bottomMargin = c711610RoyF9.LIZIZ;
            } else {
                marginLayoutParams.bottomMargin = c711610RoyF9.LIZIZ;
            }
            view.requestLayout();
        }
        if (!((C732860Si9) this.f.getValue()).LJIILL) {
            ty(true, EditStickerGestureInterceptorApi.GestureEventType.START, "StickerGestureInterceptor");
            ty(false, EditStickerGestureInterceptorApi.GestureEventType.END, "StickerGestureInterceptor");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0Sof] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0SoV, X.1HWv, android.view.View, java.lang.Object] */
    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi
    public final List<InterfaceC734820SlJ> Vo0() {
        int i;
        float fDip2Px;
        final EditStickerGestureInterceptorScene editStickerGestureInterceptorSceneU0 = u0();
        if (editStickerGestureInterceptorSceneU0.e) {
            return editStickerGestureInterceptorSceneU0.b;
        }
        final Activity activity = editStickerGestureInterceptorSceneU0.getActivity();
        if (activity != null) {
            C736190SnW c736190SnWEd = editStickerGestureInterceptorSceneU0.getUiActions().LIZLLL.invoke().LJIIJJI().Ed();
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = null;
            if (editStickerGestureInterceptorSceneU0.getUiStates().getState().LJ.LJIJ) {
                if (editStickerGestureInterceptorSceneU0.getUiActions().LJIIIIZZ.invoke().booleanValue()) {
                    fDip2Px = UIUtils.dip2Px(activity, -135.0f);
                } else if (AVScreenAdaptPresenter.LIZ.LIZIZ() > 0) {
                    fDip2Px = UIUtils.dip2Px(activity, -52.0f);
                } else {
                    fDip2Px = UIUtils.dip2Px(activity, 10.0f);
                }
                C728340Sar c728340SarLIZ = C0SX6.LIZ(activity, (int) fDip2Px, new ALambdaS848S0100000_17(editStickerGestureInterceptorSceneU0, 1158));
                c728340SarLIZ.i = editStickerGestureInterceptorSceneU0.getUiActions().LIZ;
                Function0<InterfaceC733950Sju> service = editStickerGestureInterceptorSceneU0.getUiActions().LIZIZ;
                Intrinsics.checkNotNullParameter(service, "service");
                c728340SarLIZ.j = service;
                c728340SarLIZ.k = editStickerGestureInterceptorSceneU0.getUiActions().LIZJ.invoke();
                Function2<Integer, Integer, Boolean> function2Invoke = editStickerGestureInterceptorSceneU0.getUiActions().LJIIJ.invoke();
                if (function2Invoke != null) {
                    ((ArrayList) c728340SarLIZ.l).add(function2Invoke);
                }
                c728340SarLIZ.setContainerOffsetX((ScreenUtils.getScreenWidth() - c736190SnWEd.LIZ) / 2);
                ViewGroup viewGroup2 = editStickerGestureInterceptorSceneU0.a;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup2 = null;
                }
                c728340SarLIZ.getView();
                viewGroup2.addView(c728340SarLIZ);
                arrayList.add(c728340SarLIZ);
            }
            if (editStickerGestureInterceptorSceneU0.getUiStates().getState().LJ.LJIIZILJ) {
                C728730SbU c728730SbU = new C728730SbU(activity);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c736190SnWEd.LIZ, -1);
                layoutParams.gravity = 1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c728730SbU, layoutParams);
                ViewGroup viewGroup3 = editStickerGestureInterceptorSceneU0.a;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup3 = null;
                }
                viewGroup3.addView(c728730SbU);
                arrayList.add(new C743890Szw(c728730SbU, editStickerGestureInterceptorSceneU0.getUiActions().LJ.invoke(), new ALambdaS848S0100000_17(editStickerGestureInterceptorSceneU0, 1156), new ALambdaS848S0100000_17(editStickerGestureInterceptorSceneU0, 1157), 32));
            }
            if (editStickerGestureInterceptorSceneU0.getUiStates().getState().LJ.LJIJI) {
                final C736370Sno c736370SnoInvoke = editStickerGestureInterceptorSceneU0.getUiActions().LJ.invoke();
                final Function1<BaseSticker, RectF> function1 = editStickerGestureInterceptorSceneU0.getUiActions().LJIIJJI;
                arrayList.add(new AdsorptionInterceptor(activity, c736370SnoInvoke, function1) { // from class: X.0SYY
                    public final Function1<BaseSticker, RectF> u;

                    @Override // com.ss.android.ugc.aweme.editSticker.interceptor.AdsorptionInterceptor, X.InterfaceC734820SlJ
                    public final boolean LJIIJJI(BaseSticker item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        if (item.LJJLI() == 29) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.editSticker.interceptor.AdsorptionInterceptor
                    public final RectF LIZ(ViewGroup parent, BaseSticker item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        RectF rectFInvoke = this.u.invoke(item);
                        rectFInvoke.offset(parent.getLeft(), 0.0f);
                        return rectFInvoke;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(activity, c736370SnoInvoke, null);
                        Intrinsics.checkNotNullParameter(activity, "context");
                        Intrinsics.checkNotNullParameter(function1, "stickerRectF");
                        this.u = function1;
                    }
                });
            }
            if (editStickerGestureInterceptorSceneU0.getUiStates().getState().LJ.LJIJJ) {
                final C736370Sno c736370SnoInvoke2 = editStickerGestureInterceptorSceneU0.getUiActions().LJ.invoke();
                ?? r10 = new C2363421HWv(activity, c736370SnoInvoke2) { // from class: X.0SoV
                    @Override // com.ss.android.ugc.tools.sticker.ui.AuxiliaryLineView, X.InterfaceC734820SlJ
                    public final boolean LJIIJJI(BaseSticker item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        if (item.LJJLI() == 29) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.C2363421HWv, com.ss.android.ugc.tools.sticker.ui.AuxiliaryLineView, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.ges.int2.NewStickerAuxiliaryLineView", "com_ss_android_ugc_gamora_editor_v2_sticker_gesture_interceptor_NewStickerAuxiliaryLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(activity, c736370SnoInvoke2, null, 0, null);
                        Intrinsics.checkNotNullParameter(activity, "context");
                    }

                    @Override // com.ss.android.ugc.tools.sticker.ui.AuxiliaryLineView, X.InterfaceC734820SlJ
                    public final C734800SlH LJIJ(BaseSticker item, int i2, float f, float f2, float f3, float f4, float f5) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        if (i2 == 1 && StickerHelpBoxBtnOpt.LIZ()) {
                            LJIIIIZZ(item);
                        }
                        C734830SlK.LIZ(this, item, i2, f, f2, f3, f4);
                        return null;
                    }

                    @Override // com.ss.android.ugc.tools.sticker.ui.AuxiliaryLineView, X.InterfaceC734820SlJ
                    public final C734800SlH LIZLLL(BaseSticker item, int i2, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        LIZJ(item, f, f2, f3, f4);
                        LJIIIIZZ(item);
                        return null;
                    }
                };
                C736460Snx c736460SnxLJ = editStickerGestureInterceptorSceneU0.getUiActions().LIZLLL.invoke().LJIIJJI().LJ();
                if (c736460SnxLJ != null) {
                    i = c736460SnxLJ.LJFF;
                } else {
                    i = 0;
                }
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(c736190SnWEd.LIZ, -1);
                layoutParams2.gravity = 1;
                layoutParams2.topMargin = i - StatusBarUtil.getStatusBarHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r10, layoutParams2);
                ViewGroup viewGroup4 = editStickerGestureInterceptorSceneU0.a;
                ViewGroup viewGroup5 = viewGroup4;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup5 = 0;
                }
                viewGroup5.addView(r10);
                arrayList.add(r10);
                if (editStickerGestureInterceptorSceneU0.f != null && ToolsVideoTemplateMainRatio.LIZ()) {
                    RectF rectF = editStickerGestureInterceptorSceneU0.f;
                    if (rectF != null) {
                        r10.LJJI(rectF.left, rectF.top, rectF.right, rectF.bottom);
                    }
                } else if (editStickerGestureInterceptorSceneU0.getUiActions().LJII.invoke().booleanValue()) {
                    RectF rectFInvoke = editStickerGestureInterceptorSceneU0.getUiActions().LJFF.invoke(Boolean.FALSE);
                    r10.LJJI(rectFInvoke.left, rectFInvoke.top, rectFInvoke.right, rectFInvoke.bottom);
                }
                editStickerGestureInterceptorSceneU0.d = r10;
            }
            if (editStickerGestureInterceptorSceneU0.getUiStates().getState().LJ.LJIJJLI) {
                if (!arrayList.contains(editStickerGestureInterceptorSceneU0.LLJJJ())) {
                    arrayList.add(editStickerGestureInterceptorSceneU0.LLJJJ());
                }
                try {
                    ViewParent parent = editStickerGestureInterceptorSceneU0.LLJJJ().getParent();
                    if (parent instanceof ViewGroup) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, editStickerGestureInterceptorSceneU0.LLJJJ());
                        C743850Szs c743850Szs = C743850Szs.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parent: ");
                        sb.append(parent);
                        c743850Szs.LJIIJJI("initStickerInterceptor", StringBuilderCache.release(sb));
                    }
                    ViewGroup viewGroup6 = editStickerGestureInterceptorSceneU0.a;
                    if (viewGroup6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    } else {
                        viewGroup = viewGroup6;
                    }
                    viewGroup.addView(editStickerGestureInterceptorSceneU0.LLJJJ());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.ges.edi55", "instiint5", "java/lang/Exception", ProfileManager.VERSION);
                    C743850Szs.LIZJ.LJI("initStickerInterceptor", e);
                }
                editStickerGestureInterceptorSceneU0.LLJJJ().LJJIJL(editStickerGestureInterceptorSceneU0.getUiActions().LJFF.invoke(Boolean.FALSE), false, editStickerGestureInterceptorSceneU0.getUiActions().LJII.invoke().booleanValue());
            }
            final IPreviewApiDelegate iPreviewApiDelegateLJIIJJI = editStickerGestureInterceptorSceneU0.getUiActions().LIZLLL.invoke().LJIIJJI();
            final InterfaceC732900SiD editor = editStickerGestureInterceptorSceneU0.getUiActions().LIZLLL.invoke().getEditor();
            final InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = editStickerGestureInterceptorSceneU0.getUiActions().LIZLLL.invoke().LJIIIIZZ();
            final ?? r0 = new InterfaceC735130Slo() { // from class: X.0Sof
                @Override // X.InterfaceC735130Slo
                public final Function0<Boolean> LIZ() {
                    return editStickerGestureInterceptorSceneU0.getUiActions().LJIIIZ;
                }
            };
            arrayList.add(new InterfaceC734820SlJ(iPreviewApiDelegateLJIIJJI, editor, interfaceC738070SqYLJIIIIZZ, r0) { // from class: X.0Sln
                public final IPreviewApiDelegate a;
                public final InterfaceC732900SiD b;
                public final InterfaceC738070SqY c;
                public final InterfaceC735130Slo d;
                public boolean e;
                public boolean f;

                @Override // X.InterfaceC734820SlJ
                public final void setCoordinateTransformer(C734710Sl8 c734710Sl8) {
                }

                @Override // X.InterfaceC734820SlJ
                public final boolean LJIIJJI(BaseSticker item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return false;
                }

                @Override // X.InterfaceC734820SlJ
                public final void LJIILJJIL(BaseSticker item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                }

                @Override // X.InterfaceC734820SlJ
                public final void LJI(BaseSticker item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (!this.e) {
                        return;
                    }
                    this.e = false;
                }

                @Override // X.InterfaceC734820SlJ
                public final void LJIIIZ(BaseSticker item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (!this.e) {
                        return;
                    }
                    this.e = false;
                }

                @Override // X.InterfaceC734820SlJ
                public final void LJIIIIZZ(BaseSticker item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (!this.e) {
                        this.e = true;
                        this.a.tc(false, true, false);
                    }
                }

                @Override // X.InterfaceC734820SlJ
                public final void LJIIZILJ(BaseSticker item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (!this.e) {
                        this.e = true;
                        this.a.tc(false, true, false);
                    }
                }

                public static boolean LIZ(BaseSticker baseSticker) {
                    if (ABManager.getInstance().getBooleanValue(true, "fix_template_feature_history_bug", 31744, true) && (baseSticker instanceof TextStickerV2) && ((TextStickerV2) baseSticker).LLIILII().LIZIZ.getMaxTBPadding() == -1000.0f) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC734820SlJ
                public final void LJ(BaseSticker item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (LIZ(item)) {
                        return;
                    }
                    this.e = false;
                    if (item.LJJJJL() && this.d.LIZ().invoke().booleanValue()) {
                        this.f = this.a.isPlaying();
                        this.b.LJLJJLL();
                    }
                }

                @Override // X.InterfaceC734820SlJ
                public final boolean LJIIL(BaseSticker item, float f, float f2) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return false;
                }

                @Override // X.InterfaceC734820SlJ
                public final void LJFF(BaseSticker item, float f, float f2) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (LIZ(item)) {
                        return;
                    }
                    if (this.f) {
                        this.b.LIZ(100);
                    }
                    this.a.tc(true, true, true);
                    this.e = true;
                }

                {
                    Intrinsics.checkNotNullParameter(iPreviewApiDelegateLJIIJJI, "editPreviewApi");
                    Intrinsics.checkNotNullParameter(editor, "editor");
                    Intrinsics.checkNotNullParameter(r0, "condition");
                    this.a = iPreviewApiDelegateLJIIJJI;
                    this.b = editor;
                    this.c = interfaceC738070SqYLJIIIIZZ;
                    this.d = r0;
                    this.e = true;
                    this.f = true;
                }

                @Override // X.InterfaceC734820SlJ
                public final boolean LIZJ(BaseSticker item, float f, float f2, float f3, float f4) {
                    float fLIZIZ;
                    Intrinsics.checkNotNullParameter(item, "item");
                    float fLJ = 0.0f;
                    if (C0S4R.LIZ()) {
                        C734710Sl8 c734710Sl8 = item.g;
                        if (c734710Sl8 != null) {
                            fLIZIZ = c734710Sl8.LJIIJJI(f);
                        } else {
                            fLIZIZ = 0.0f;
                        }
                    } else {
                        fLIZIZ = C734770SlE.LIZIZ(f, null);
                    }
                    if (C0S4R.LIZ()) {
                        C734710Sl8 c734710Sl82 = item.g;
                        if (c734710Sl82 != null) {
                            fLJ = c734710Sl82.LJIIIZ(f2);
                        }
                    } else {
                        fLJ = C734770SlE.LJ(f2, null);
                    }
                    if ((Math.abs(fLIZIZ) >= 0.005f || Math.abs(fLJ) >= 0.005f) && !this.e) {
                        this.e = true;
                        this.a.tc(false, true, false);
                    }
                    return false;
                }

                @Override // X.InterfaceC734820SlJ
                public final C734800SlH LJIJ(BaseSticker baseSticker, int i2, float f, float f2, float f3, float f4, float f5) {
                    C734830SlK.LIZ(this, baseSticker, i2, f, f2, f3, f4);
                    return null;
                }

                @Override // X.InterfaceC734820SlJ
                public final C734800SlH LIZLLL(BaseSticker item, int i2, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (!this.e) {
                        this.e = true;
                        this.a.tc(false, true, false);
                        return null;
                    }
                    return null;
                }
            });
            Function1<ArrayList<InterfaceC734820SlJ>, Unit> function12 = editStickerGestureInterceptorSceneU0.getUiActions().LJIIL;
            ArrayList<InterfaceC734820SlJ> arrayListLIZ = C567970M9g.LIZ(arrayList);
            Intrinsics.checkNotNull(arrayListLIZ);
            function12.invoke(arrayListLIZ);
            editStickerGestureInterceptorSceneU0.e = true;
            ((ArrayList) editStickerGestureInterceptorSceneU0.b).addAll(arrayList);
        }
        return editStickerGestureInterceptorSceneU0.b;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi
    public final void nv0(int i, int i2) {
        setState(new ALambdaS6S0002000_17(i, i2, 7));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerGestureInterceptorComponent(EditStickerSceneV2 parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(390));
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.d = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.e = GamoraAlsExtKt.LIZIZ(this, InterfaceC736910Sog.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1146));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1149));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1148));
        this.i = new HashSet<>();
        this.j = new HashSet<>();
        this.k = "EditStickerGestureInterceptorComponent";
        this.l = new ALambdaS848S0100000_17(this, 1147);
        this.f13924m = new ALambdaS848S0100000_17(this, 1153);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1155));
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi
    public final void Pw(float f, float f2, float f3) {
        setState(new ALambdaS0S0000003_17(f, f2, f3, 3));
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi
    public final void ty(boolean z, EditStickerGestureInterceptorApi.GestureEventType gestureType, String reason) {
        Intrinsics.checkNotNullParameter(gestureType, "gestureType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        int i = C736250Snc.LIZ[gestureType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (z) {
                    this.j.remove(reason);
                    return;
                } else {
                    this.j.add(reason);
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        if (z) {
            this.i.add(reason);
        } else {
            this.i.remove(reason);
        }
    }
}
