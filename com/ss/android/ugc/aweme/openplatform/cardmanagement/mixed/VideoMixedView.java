package com.ss.android.ugc.aweme.openplatform.cardmanagement.mixed;

import X.C059R;
import X.C059S;
import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VideoMixedView extends FrameLayout {
    public View a;
    public RecyclerView b;
    public DuxButton c;
    public ConstraintLayout d;
    public DuxCheckBox e;
    public DmtTextView f;
    public DuxButton g;
    public int h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11475m;
    public C059S n;
    public C059R o;
    public boolean p;

    public final View.OnClickListener getConfirmClickListener() {
        return (View.OnClickListener) this.f11475m.getValue();
    }

    public final int getDp16() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final int getDp6() {
        return ((Number) this.i.getValue()).intValue();
    }

    public final RecyclerView getSelectRecyclerView() {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectRecyclerView");
            return null;
        }
        return recyclerView;
    }

    public final void setConfirmListener(C059S c059s) {
        this.n = c059s;
    }

    public final void setSelectListener(C059R c059r) {
        this.o = c059r;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.car30.mix7.VideoMixedView", "com_ss_android_ugc_aweme_openplatform_cardmanagement_mixed_VideoMixedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMode(int i) {
        this.h = i;
        ConstraintLayout constraintLayout = null;
        if (i != 0) {
            if (i == 1) {
                DuxButton duxButton = this.c;
                if (duxButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
                    duxButton = null;
                }
                duxButton.setVisibility(8);
                ConstraintLayout constraintLayout2 = this.d;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedLL");
                } else {
                    constraintLayout = constraintLayout2;
                }
                constraintLayout.setVisibility(0);
                return;
            }
            return;
        }
        DuxButton duxButton2 = this.c;
        if (duxButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
            duxButton2 = null;
        }
        duxButton2.setVisibility(0);
        ConstraintLayout constraintLayout3 = this.d;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedLL");
        } else {
            constraintLayout = constraintLayout3;
        }
        constraintLayout.setVisibility(8);
    }

    public final void LIZ(int i, boolean z) {
        int i2 = this.h;
        DuxButton duxButton = null;
        if (i2 == 0) {
            if (i > 0) {
                DuxButton duxButton2 = this.c;
                if (duxButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
                    duxButton2 = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("确认(");
                sb.append(i);
                sb.append(')');
                duxButton2.setText(StringBuilderCache.release(sb));
                DuxButton duxButton3 = this.c;
                if (duxButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
                    duxButton3 = null;
                }
                duxButton3.setAlpha(1.0f);
                this.l = true;
            } else {
                DuxButton duxButton4 = this.c;
                if (duxButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
                    duxButton4 = null;
                }
                duxButton4.setText("确认");
                DuxButton duxButton5 = this.c;
                if (duxButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
                    duxButton5 = null;
                }
                duxButton5.setAlpha(0.4f);
                this.l = false;
            }
            if (this.k) {
                DuxButton duxButton6 = this.c;
                if (duxButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
                } else {
                    duxButton = duxButton6;
                }
                duxButton.setAlpha(0.4f);
                this.l = false;
                return;
            }
            return;
        }
        if (i2 != 1) {
            return;
        }
        if (i > 0) {
            DuxButton duxButton7 = this.g;
            if (duxButton7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightConfirmBtn");
                duxButton7 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("确认(");
            sb2.append(i);
            sb2.append(')');
            duxButton7.setText(StringBuilderCache.release(sb2));
            DuxButton duxButton8 = this.g;
            if (duxButton8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightConfirmBtn");
                duxButton8 = null;
            }
            duxButton8.setAlpha(1.0f);
            this.l = true;
        } else {
            DuxButton duxButton9 = this.g;
            if (duxButton9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightConfirmBtn");
                duxButton9 = null;
            }
            duxButton9.setText("确认");
            DuxButton duxButton10 = this.g;
            if (duxButton10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightConfirmBtn");
                duxButton10 = null;
            }
            duxButton10.setAlpha(0.4f);
            this.l = false;
        }
        this.p = z;
        if (z) {
            DuxCheckBox duxCheckBox = this.e;
            if (duxCheckBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectImage");
                duxCheckBox = null;
            }
            duxCheckBox.setChecked(true);
            DmtTextView dmtTextView = this.f;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectText");
                dmtTextView = null;
            }
            dmtTextView.setText("已选");
        } else {
            DuxCheckBox duxCheckBox2 = this.e;
            if (duxCheckBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectImage");
                duxCheckBox2 = null;
            }
            duxCheckBox2.setChecked(false);
            DmtTextView dmtTextView2 = this.f;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectText");
                dmtTextView2 = null;
            }
            dmtTextView2.setText("选择");
        }
        if (!this.k) {
            return;
        }
        DuxButton duxButton11 = this.g;
        if (duxButton11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightConfirmBtn");
        } else {
            duxButton = duxButton11;
        }
        duxButton.setAlpha(0.4f);
        this.l = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMixedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2744, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.by__res_0x7f0a10e5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxButton duxButton = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = duxButton;
        RecyclerView recyclerView = null;
        if (duxButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
            duxButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 3288));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.xp5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.xoz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxCheckBox duxCheckBox = (DuxCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = duxCheckBox;
        if (duxCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectImage");
            duxCheckBox = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxCheckBox, new ACListenerS40S0100000_2(this, 3289));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.xpp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f = dmtTextView;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectText");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 3290));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.yl7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxButton duxButton2 = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = duxButton2;
        if (duxButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightConfirmBtn");
            duxButton2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS40S0100000_2(this, 3291));
        LIZ(0, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id._4ih_res_0x7f0ac600);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.b = recyclerView2;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05RD
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.top = this.a.getDp16();
                outRect.bottom = this.a.getDp16();
                outRect.left = this.a.getDp6();
                outRect.right = this.a.getDp6();
            }
        });
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setAddDuration(250L);
        defaultItemAnimator.setMoveDuration(250L);
        defaultItemAnimator.setRemoveDuration(250L);
        defaultItemAnimator.setChangeDuration(250L);
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectRecyclerView");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.setItemAnimator(defaultItemAnimator);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 349));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 348));
        this.f11475m = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 347));
    }
}
