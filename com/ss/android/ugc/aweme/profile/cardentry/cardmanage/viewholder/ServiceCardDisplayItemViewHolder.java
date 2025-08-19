package com.ss.android.ugc.aweme.profile.cardentry.cardmanage.viewholder;

import X.AbstractC19417710rE;
import X.C19412910qS;
import X.C19417410rB;
import X.InterfaceC19418310rK;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class ServiceCardDisplayItemViewHolder extends AbstractC19417710rE {
    public final FrameLayout a;
    public C19417410rB b;

    @Override // X.AbstractC19417710rE
    public final void i2() {
        C19417410rB c19417410rB = this.b;
        if (c19417410rB != null && c19417410rB.LIZIZ) {
            C19412910qS.LJII(this.a);
        }
    }

    @Override // X.AbstractC19417710rE
    public final void j2() {
        FrameLayout view = this.a;
        Intrinsics.checkNotNullParameter(view, "view");
        view.clearAnimation();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceCardDisplayItemViewHolder(FrameLayout container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC19417710rE
    public final void h2(C19417410rB model) {
        View second;
        FrameLayout.LayoutParams layoutParams;
        InterfaceC19418310rK interfaceC19418310rK;
        InterfaceC19418310rK interfaceC19418310rK2;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(model, "model");
        this.b = model;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        Pair<Integer, View> pair = model.LIZJ;
        if (pair != null && (second = pair.getSecond()) != 0) {
            second.clearAnimation();
            ViewParent parent = second.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, second);
            }
            this.a.addView(second);
            Drawable drawable = ContextCompat.getDrawable(this.a.getContext(), R.drawable.__res_0x7f084f52);
            if (drawable != null && (second instanceof InterfaceC19418310rK) && (interfaceC19418310rK2 = (InterfaceC19418310rK) second) != null) {
                Lazy lazy = PandaViewUtils.LIZ;
                interfaceC19418310rK2.LJIIJJI(drawable, PandaViewUtils.LJIIJJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060113)), false);
            }
            ViewGroup.LayoutParams layoutParams2 = second.getLayoutParams();
            if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            if ((second instanceof InterfaceC19418310rK) && (interfaceC19418310rK = (InterfaceC19418310rK) second) != null) {
                float f = 16;
                interfaceC19418310rK.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(second, layoutParams);
        }
        k2(model);
    }

    @Override // X.AbstractC19417710rE
    public final void k2(final C19417410rB model) {
        KeyEvent.Callback callback;
        View editIconView;
        InterfaceC19418310rK interfaceC19418310rK;
        Intrinsics.checkNotNullParameter(model, "model");
        this.b = model;
        Pair<Integer, View> pair = model.LIZJ;
        if (pair != null && (callback = (View) pair.getSecond()) != null) {
            if ((callback instanceof InterfaceC19418310rK) && (interfaceC19418310rK = (InterfaceC19418310rK) callback) != null) {
                editIconView = interfaceC19418310rK.getEditIconView();
            } else {
                editIconView = null;
            }
            if (model.LIZIZ) {
                model.LIZJ.getSecond().setClickable(false);
                ViewExtensionFunctionsKt.onDebounceClick(500L, this.a, new ALambdaS922S0100000_38(model, 654));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.a, new View.OnLongClickListener() { // from class: X.0QSa
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC674770QSa.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC674770QSa viewOnLongClickListenerC674770QSa, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC674770QSa.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.cardmanage.vie.ServiceCardDisplayItemViewHolder$updateEditState$2", "com_ss_android_ugc_aweme_profile_cardentry_cardmanage_viewholder_ServiceCardDisplayItemViewHolder$updateEditState$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        InterfaceC19418210rJ interfaceC19418210rJ = model.LIZLLL;
                        if (interfaceC19418210rJ != null) {
                            interfaceC19418210rJ.LIZ(this);
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
                if (editIconView != null) {
                    ViewExtensionsKt.LJIIIIZZ(editIconView);
                    ViewExtensionFunctionsKt.onDebounceClick(500L, editIconView, new ALambdaS922S0100000_38(model, 655));
                }
                C19412910qS.LJII(this.a);
                return;
            }
            model.LIZJ.getSecond().setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, null);
            if (editIconView != null) {
                ViewExtensionsKt.makeGone(editIconView);
            }
            FrameLayout view = this.a;
            Intrinsics.checkNotNullParameter(view, "view");
            view.clearAnimation();
        }
    }
}
