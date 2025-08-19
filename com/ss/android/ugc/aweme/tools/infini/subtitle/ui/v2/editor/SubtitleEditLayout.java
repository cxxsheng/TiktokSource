package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor;

import X.C05TW;
import X.C0LWQ;
import X.C0XNL;
import X.C1363400lTT;
import X.C1372310lhq;
import X.InterfaceC1372250lhk;
import X.InterfaceC1372350lhu;
import X.InterfaceC1372370lhw;
import Y.ACListenerS66S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.TypeToken;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.view.style.StyleLinearLayout;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import defpackage.v2;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class SubtitleEditLayout extends StyleLinearLayout {
    public View d;
    public View e;
    public StyleRecyclerView f;
    public C1372310lhq g;
    public InterfaceC1372250lhk h;
    public C1363400lTT i;
    public C05TW j;
    public boolean k;
    public ArrayList<UtteranceWithWords> l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<UtteranceWithWords> f13523m;

    public final void LIZIZ() {
        Intrinsics.checkNotNullParameter(this, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", 0.0f, getHeight());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.setDuration(300L);
        animatorSet.start();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lHc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.setVisibility(8);
            }
        });
        C1363400lTT c1363400lTT = this.i;
        if (c1363400lTT != null) {
            c1363400lTT.LIZ();
        }
    }

    public final void setKeyBoardListener(C1363400lTT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    public final void setListener(InterfaceC1372250lhk listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    @Override // com.ss.android.ugc.tools.view.style.StyleLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.ed.SubtitleEditLayout", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_editor_SubtitleEditLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(ArrayList<UtteranceWithWords> subtitleList) {
        Intrinsics.checkNotNullParameter(subtitleList, "subtitleList");
        C1372310lhq c1372310lhq = this.g;
        if (c1372310lhq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleAdapter");
            c1372310lhq = null;
        }
        c1372310lhq.getClass();
        c1372310lhq.c = subtitleList;
        c1372310lhq.notifyDataSetChanged();
        this.f13523m = subtitleList;
        Type type = new TypeToken<ArrayList<UtteranceWithWords>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleEditLayout$setData$$inlined$deepCopyArrayList$1
        }.getType();
        Intrinsics.checkNotNull(type);
        this.l = (ArrayList) C0LWQ.LIZ(subtitleList, type);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleEditLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new ArrayList<>();
        this.f13523m = new ArrayList<>();
        LinearLayout.inflate(getContext(), R.layout.__res_0x7f0d35b1, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b5b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zjx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hhb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        StyleRecyclerView styleRecyclerView = (StyleRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = styleRecyclerView;
        View view = null;
        if (styleRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleRv");
            styleRecyclerView = null;
        }
        styleRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.g = new C1372310lhq();
        StyleRecyclerView styleRecyclerView2 = this.f;
        if (styleRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleRv");
            styleRecyclerView2 = null;
        }
        C1372310lhq c1372310lhq = this.g;
        if (c1372310lhq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleAdapter");
            c1372310lhq = null;
        }
        styleRecyclerView2.setAdapter(c1372310lhq);
        C1372310lhq c1372310lhq2 = this.g;
        if (c1372310lhq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleAdapter");
            c1372310lhq2 = null;
        }
        InterfaceC1372370lhw interfaceC1372370lhw = new InterfaceC1372370lhw() { // from class: X.0lhl
            @Override // X.InterfaceC1372370lhw
            public final void pause() {
                InterfaceC1372250lhk interfaceC1372250lhk = this.LIZ.h;
                if (interfaceC1372250lhk != null) {
                    interfaceC1372250lhk.pause();
                }
            }

            @Override // X.InterfaceC1372370lhw
            public final void LIZ(long j, long j2) {
                InterfaceC1372250lhk interfaceC1372250lhk = this.LIZ.h;
                if (interfaceC1372250lhk != null) {
                    interfaceC1372250lhk.LJFF(j, j2);
                }
            }
        };
        c1372310lhq2.getClass();
        c1372310lhq2.e = interfaceC1372370lhw;
        C1372310lhq c1372310lhq3 = this.g;
        if (c1372310lhq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleAdapter");
            c1372310lhq3 = null;
        }
        InterfaceC1372350lhu interfaceC1372350lhu = new InterfaceC1372350lhu() { // from class: X.0lhj
            @Override // X.InterfaceC1372350lhu
            public final void LIZ(UtteranceWithWords line) {
                Intrinsics.checkNotNullParameter(line, "line");
                InterfaceC1372250lhk interfaceC1372250lhk = this.LIZ.h;
                if (interfaceC1372250lhk != null) {
                    interfaceC1372250lhk.LIZ(line);
                }
                this.LIZ.k = true;
            }

            @Override // X.InterfaceC1372350lhu
            public final void LIZJ(UtteranceWithWords line) {
                Intrinsics.checkNotNullParameter(line, "line");
                InterfaceC1372250lhk interfaceC1372250lhk = this.LIZ.h;
                if (interfaceC1372250lhk != null) {
                    interfaceC1372250lhk.LIZJ(line);
                }
                this.LIZ.k = true;
            }

            @Override // X.InterfaceC1372350lhu
            public final void LIZIZ(UtteranceWithWords preItem, UtteranceWithWords currentItem) {
                Intrinsics.checkNotNullParameter(preItem, "preItem");
                Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                InterfaceC1372250lhk interfaceC1372250lhk = this.LIZ.h;
                if (interfaceC1372250lhk != null) {
                    interfaceC1372250lhk.LIZIZ(preItem, currentItem);
                }
                this.LIZ.k = true;
            }
        };
        c1372310lhq3.getClass();
        c1372310lhq3.f = interfaceC1372350lhu;
        View view2 = this.d;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS66S0100000_29(this, 71));
        View view3 = this.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveView");
        } else {
            view = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS66S0100000_29(this, 72));
    }
}
