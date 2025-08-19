package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.C058W;
import X.C0SOJ;
import X.C0SON;
import X.C0SOO;
import X.C0SOP;
import X.C0SOQ;
import X.C0SOS;
import X.C2020207oz;
import X.C2146908Mm;
import X.C717220Ry1;
import X.C722910SHe;
import X.C722920SHf;
import X.C723210SIi;
import X.InterfaceC723030SHq;
import X.InterfaceC726420SUr;
import X.InterpolatorC729390ScY;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.Operation;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class DouyinResourcePanelFragment<VM extends BaseEditorViewModel> extends BaseResourcePanelFragment {
    public Map<Integer, View> f = new LinkedHashMap();
    public final C0SOJ g = new C722910SHe(this) { // from class: X.0SOJ
        public final /* synthetic */ DouyinResourcePanelFragment<VM> LIZ;

        {
            this.LIZ = this;
        }

        @Override // X.C0SM5
        public final void LIZIZ(Operation op, boolean z) {
            Intrinsics.checkNotNullParameter(op, "op");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BaseUndoRedoFragment::UndoRedoListener::succeed=");
            sb.append(z);
            sb.append(", Operation=");
            sb.append(op);
            C721270SAw.LIZ(StringBuilderCache.release(sb));
            if (z) {
                this.LIZ.PV();
            }
        }
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17((DouyinResourcePanelFragment) this, 45));
    public final C717220Ry1 j;
    public PopupWindow k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f9299m;
    public boolean n;
    public NLEModel o;
    public boolean p;

    public String BV() {
        return null;
    }

    public abstract String CV();

    public boolean EV() {
        return this instanceof AdjustVideoIntervalFragment;
    }

    public boolean FV() {
        return this instanceof AdjustVideoIntervalFragment;
    }

    public void MV() {
    }

    public abstract void PV();

    public abstract VM RV();

    public abstract int getContentViewLayoutId();

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/davinci/bottom/panel/DouyinResourcePanelFragment";
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DouyinResourcePanelFragment";
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final int uV() {
        return R.layout.__res_0x7f0d01e7;
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public C0SOS wV() {
        return null;
    }

    public int AV() {
        return (int) DuxUnitExtensionKt.dp2px(38.0f);
    }

    public int GV() {
        return (int) DuxUnitExtensionKt.dp2px(16.0f);
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public void _$_clearFindViewByIdCache() {
        this.f.clear();
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.n = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.n = true;
    }

    public final VM HV() {
        return (VM) this.h.getValue();
    }

    public final void IV() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.a19);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0SOJ] */
    public DouyinResourcePanelFragment() {
        C717220Ry1 resourceConfig;
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        InterfaceC726420SUr interfaceC726420SUr = C723210SIi.LIZ().LIZ().LIZ;
        if (interfaceC726420SUr != null) {
            resourceConfig = interfaceC726420SUr.getResourceConfig();
        } else {
            resourceConfig = null;
        }
        this.j = resourceConfig;
    }

    public final void JV() {
        PopupWindow popupWindow;
        View contentView;
        FragmentActivity activity = getActivity();
        if (activity != null && (popupWindow = this.k) != null && (contentView = popupWindow.getContentView()) != null) {
            contentView.animate().alpha(0.0f).translationYBy(UIUtils.dip2Px(activity, 2.0f)).setDuration(300L).setInterpolator(new InterpolatorC729390ScY(4.0f)).setListener(new Animator.AnimatorListener() { // from class: X.0SOW
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
        }
    }

    public void NV() {
        zV();
        HV().getNleEditorContext().getEditor().LJIIJJI();
        InterfaceC723030SHq player = HV().getNleEditorContext().getPlayer();
        player.LJIILJJIL();
        player.pause();
    }

    public void OV() {
        InterfaceC723030SHq player = HV().getNleEditorContext().getPlayer();
        player.LJIILJJIL();
        player.pause();
        HV().getNleEditorContext().getEditor().LJIILL(BV());
        zV();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDestroy() {
        /*
            r3 = this;
            super.onDestroy()
            android.widget.PopupWindow r0 = r3.k
            if (r0 == 0) goto L26
            boolean r1 = r0.isShowing()
            r0 = 1
            if (r1 != r0) goto L26
        Le:
            r2 = 0
            if (r0 == 0) goto L1a
            android.widget.PopupWindow r0 = r3.k
            if (r0 == 0) goto L18
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(r0)
        L18:
            r3.k = r2
        L1a:
            com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel r1 = r3.HV()
            X.0SOJ r0 = r3.g
            r1.removeUndoRedoListener(r0)
            r3.o = r2
            return
        L26:
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment.onDestroy():void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        ViewGroup viewGroupLIZ;
        super.onStop();
        View view = getView();
        if (view != null && (viewGroupLIZ = C2146908Mm.LIZ(view)) != null) {
            ViewParent parent = viewGroupLIZ.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            Iterator<View> it = new C0SON((ViewGroup) parent).iterator();
            while (true) {
                C0SOO c0soo = (C0SOO) it;
                if (c0soo.hasNext()) {
                    ((View) c0soo.next()).setImportantForAccessibility(0);
                } else {
                    return;
                }
            }
        }
    }

    public void zV() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        xV(false);
        PopupWindow popupWindow = this.k;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.gct);
        if (view_$_findCachedViewById != null && (viewPropertyAnimatorAnimate = view_$_findCachedViewById.animate()) != null && (viewPropertyAnimatorTranslationYBy = viewPropertyAnimatorAnimate.translationYBy(this.f9299m)) != null && (duration = viewPropertyAnimatorTranslationYBy.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new InterpolatorC729390ScY(4.0f))) != null) {
            interpolator.setListener(new Animator.AnimatorListener(this) { // from class: X.0SMm
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ DouyinResourcePanelFragment<VM> a;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                {
                    this.a = this;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C0SIW.LIZ(this.a);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C722920SHf.LJIJI(this.a.HV().getNleEditorContext(), "panel_bounce_event", new C723910SLa("", this.a.f9299m, false));
                    AdvancedEditMobHelperKt.LIZIZ = "";
                }
            });
        }
    }

    public void onConfirmClick() {
        InterfaceC723030SHq player = HV().getNleEditorContext().getPlayer();
        player.LJIILJJIL();
        player.pause();
        if (this.o != null) {
            NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(C722920SHf.LJIIJ(HV().getNleEditorContext()).getStage());
            NLEModel nLEModel = this.o;
            Intrinsics.checkNotNull(nLEModel);
            if (!nLEModel.unorderEquals(nLEModelLJJJJ, false)) {
                HV().getNleEditorContext().getEditor().LJIILL(BV());
            }
        }
        zV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        HV().addUndoRedoListener(this.g);
    }

    public final void SV(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        TextView textView = (TextView) _$_findCachedViewById(R.id.gca);
        if (textView != null) {
            textView.setText(name);
        }
    }

    public final void KV(View anchor) {
        View contentView;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (anchor.getWindowToken() != null) {
            PopupWindow popupWindow = this.k;
            if (popupWindow != null && (contentView = popupWindow.getContentView()) != null) {
                contentView.setAlpha(0.0f);
            }
            PopupWindow popupWindow2 = this.k;
            if (popupWindow2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow2, anchor, 0, 0);
            }
            this.p = true;
        }
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void xV(boolean z) {
        if (EV()) {
            if (z) {
                C722920SHf.LJIJI(HV().getNleEditorContext(), "switch_track_style", new C2020207oz(1));
            } else {
                if (!FV()) {
                    return;
                }
                C722920SHf.LJIJI(HV().getNleEditorContext(), "switch_track_style", new C2020207oz(null));
            }
        }
    }

    public final void UV(float f, View anchor) {
        PopupWindow popupWindow;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        FragmentActivity activity = getActivity();
        if (activity != null && (popupWindow = this.k) != null) {
            popupWindow.update(anchor, ((int) f) - ((int) UIUtils.dip2Px(activity, 24.0f)), -((int) this.l), (int) UIUtils.dip2Px(activity, 48.0f), (int) UIUtils.dip2Px(activity, 41.0f));
        }
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public void vV(LayoutInflater inflater, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getContentViewLayoutId(), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gcu), true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a1__res_0x7f0a0b04).getLayoutParams().height = GV();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a1__res_0x7f0a0b02).getLayoutParams().height = AV();
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ViewGroup viewGroupLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.gct), new View.OnTouchListener() { // from class: X.0SOY
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(_$_findCachedViewById(R.id.gct).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: X.0SOH
            public final /* synthetic */ DouyinResourcePanelFragment<VM> a;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.gct);
                if (view_$_findCachedViewById != null) {
                    DouyinResourcePanelFragment<VM> douyinResourcePanelFragment = this.a;
                    douyinResourcePanelFragment.f9299m = view_$_findCachedViewById.getHeight();
                    C722920SHf.LJIJI(douyinResourcePanelFragment.HV().getNleEditorContext(), "panel_bounce_event", new C723910SLa(douyinResourcePanelFragment.CV(), douyinResourcePanelFragment.f9299m, true));
                    String strCV = douyinResourcePanelFragment.CV();
                    Intrinsics.checkNotNullParameter(strCV, "<set-?>");
                    AdvancedEditMobHelperKt.LIZIZ = strCV;
                    view_$_findCachedViewById.setTranslationY(douyinResourcePanelFragment.f9299m);
                    view_$_findCachedViewById.animate().translationYBy(-douyinResourcePanelFragment.f9299m).setDuration(200L).setInterpolator(new InterpolatorC729390ScY(4.0f)).setListener(new Animator.AnimatorListener() { // from class: X.0SOI
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }
                    });
                }
                View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.gct);
                if (view_$_findCachedViewById2 != null && (viewTreeObserver = view_$_findCachedViewById2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                }
            }

            {
                this.a = this;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.gb__res_0x7f0a2d5c), new ACListenerS40S0100000_2(this, 1828));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.gb__res_0x7f0a2d5d), new ACListenerS40S0100000_2(this, 1829));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.a19), new ACListenerS40S0100000_2(this, 1830));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PopupWindow popupWindow = new PopupWindow(getLayoutInflater().inflate(R.layout.__res_0x7f0d01ed, (ViewGroup) null), (int) UIUtils.dip2Px(activity, 48.0f), (int) UIUtils.dip2Px(activity, 41.0f), false);
            this.k = popupWindow;
            popupWindow.setTouchable(false);
        }
        xV(true);
        C722920SHf.LIZIZ(HV().getNleEditorContext(), "common_close_panel_event").observe(getViewLifecycleOwner(), new C058W(new ALambdaS901S0100000_17(this, 40)));
        this.o = NLEModel.LJJJJ(C722920SHf.LJIIJ(HV().getNleEditorContext()).getStage());
        View view2 = getView();
        if (view2 != null && (viewGroupLIZ = C2146908Mm.LIZ(view2)) != null) {
            ViewParent parent = viewGroupLIZ.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            Iterator<View> it = new C0SOQ((ViewGroup) parent).iterator();
            while (true) {
                C0SOP c0sop = (C0SOP) it;
                if (c0sop.hasNext()) {
                    View view3 = (View) c0sop.next();
                    if (!Intrinsics.areEqual(view3, viewGroupLIZ)) {
                        view3.setImportantForAccessibility(4);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void TV(float f, float f2, View anchor) {
        View contentView;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.l = f2 + UIUtils.dip2Px(activity, 51.0f);
            if (!this.p) {
                KV(anchor);
            }
            PopupWindow popupWindow = this.k;
            if (popupWindow != null) {
                popupWindow.update(anchor, ((int) f) - ((int) UIUtils.dip2Px(activity, 24.0f)), -((int) this.l), (int) UIUtils.dip2Px(activity, 48.0f), (int) UIUtils.dip2Px(activity, 41.0f));
            }
            PopupWindow popupWindow2 = this.k;
            if (popupWindow2 != null && (contentView = popupWindow2.getContentView()) != null) {
                contentView.setTranslationY(UIUtils.dip2Px(activity, -2.0f));
                contentView.setAlpha(0.0f);
                contentView.animate().alpha(1.0f).setDuration(300L).setInterpolator(new InterpolatorC729390ScY(4.0f)).setListener(new Animator.AnimatorListener() { // from class: X.0SOX
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }
                }).start();
            }
        }
    }
}
