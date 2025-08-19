package com.ss.android.ugc.aweme.poi.search.searchbar;

import X.C0OES;
import X.C0XNL;
import X.C16K1;
import X.InterfaceC20797816Jx;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.KeyboardUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class PoiSearchBarView extends FrameLayout implements View.OnClickListener, TextWatcher, TextView.OnEditorActionListener {
    public boolean a;
    public final ViewGroup b;
    public final AppCompatImageView c;
    public final TextView d;
    public final EditText e;
    public final LinearLayout f;
    public final DmtTextView g;
    public final View h;
    public String i;
    public List<C0OES> j;
    public PoiSearchTypeSelectPop k;
    public InterfaceC20797816Jx l;

    /* renamed from: m, reason: collision with root package name */
    public C16K1 f11745m;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final InterfaceC20797816Jx getOnHideImmListener() {
        return this.l;
    }

    public final C16K1 getPoiSearchBarCallback() {
        return this.f11745m;
    }

    public final String getText() {
        String string;
        Editable text = this.e.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        this.i = string;
        return string;
    }

    public final void setOnHideImmListener(InterfaceC20797816Jx interfaceC20797816Jx) {
        this.l = interfaceC20797816Jx;
    }

    public final void setPoiSearchBarCallback(C16K1 c16k1) {
        this.f11745m = c16k1;
    }

    public final void setHint(String str) {
        this.e.setHint(str);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, PoiSearchBarView.class.getName());
            LIZ(this, view);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String string = s.toString();
        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "\n", false, 2, (Object) null)) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116341).show();
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "\n", 0, false, 6, (Object) null);
            s.replace(iIndexOf$default, iIndexOf$default + 1, "");
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.sea1.PoiSearchBarView", "com_ss_android_ugc_aweme_poi_search_searchbar_PoiSearchBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.util.List r4, boolean r5) {
        /*
            r3 = this;
            r3.j = r4
            android.view.ViewGroup r2 = r3.b
            if (r5 == 0) goto Lf
            r1 = 0
            if (r4 == 0) goto Lf
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L11
        Lf:
            r1 = 8
        L11:
            r2.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.search.searchbar.PoiSearchBarView.LIZIZ(java.util.List, boolean):void");
    }

    public final void LIZJ(float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.c, "rotation", f, f2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(0L);
        objectAnimatorOfFloat.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiSearchBarView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = "";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d28b8, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p6_res_0x7f0ac0e8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arrow);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xht);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t98);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.g = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.btn_clear);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, this);
        editText.addTextChangedListener(this);
        editText.setOnEditorActionListener(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.16K2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                C16K1 poiSearchBarCallback = this.a.getPoiSearchBarCallback();
                if (poiSearchBarCallback != null) {
                    poiSearchBarCallback.LIZJ(z);
                }
            }
        });
        editText.setHint(R.string.__res_0x7f117964);
    }

    public static void LIZ(final PoiSearchBarView poiSearchBarView, View v) {
        poiSearchBarView.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.t98) {
            C16K1 c16k1 = poiSearchBarView.f11745m;
            if (c16k1 != null) {
                c16k1.LIZLLL(true);
            }
            InterfaceC20797816Jx interfaceC20797816Jx = poiSearchBarView.l;
            if (interfaceC20797816Jx != null) {
                interfaceC20797816Jx.LJIIIZ();
            }
        } else if (id == R.id.btn_clear) {
            poiSearchBarView.e.setText("");
            C16K1 c16k12 = poiSearchBarView.f11745m;
            if (c16k12 != null) {
                c16k12.LIZLLL(true);
            }
        } else if (id == R.id._3p6_res_0x7f0ac0e8) {
            List<C0OES> list = poiSearchBarView.j;
            if (list != null) {
                if (poiSearchBarView.k == null) {
                    Context context = poiSearchBarView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    PoiSearchTypeSelectPop poiSearchTypeSelectPop = new PoiSearchTypeSelectPop(context, list, false, new ALambdaS979S0100000_42(poiSearchBarView, 56));
                    poiSearchBarView.k = poiSearchTypeSelectPop;
                    poiSearchTypeSelectPop.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.16K3
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            this.a.LIZJ(-180.0f, 0.0f);
                        }
                    });
                }
                PoiSearchTypeSelectPop poiSearchTypeSelectPop2 = poiSearchBarView.k;
                if (poiSearchTypeSelectPop2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(poiSearchTypeSelectPop2, poiSearchBarView.b);
                }
                poiSearchBarView.LIZJ(0.0f, -180.0f);
            }
        } else if (id == R.id.n_v) {
            poiSearchBarView.e.requestFocus();
            KeyboardUtil.INSTANCE.getClass();
            KeyboardUtil.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + poiSearchBarView.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.sea1.PoiSearchBarView", "com_ss_android_ugc_aweme_poi_search_searchbar_PoiSearchBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (3 == i) {
            InterfaceC20797816Jx interfaceC20797816Jx = this.l;
            if (interfaceC20797816Jx != null) {
                interfaceC20797816Jx.LJIIIZ();
            }
            C16K1 c16k1 = this.f11745m;
            if (c16k1 != null) {
                c16k1.LIZLLL(true);
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
        C16K1 c16k1;
        Intrinsics.checkNotNullParameter(s, "s");
        if (i3 == 1 && !TextUtils.isEmpty(s) && '\n' == s.toString().charAt(i)) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116341).show();
            this.e.getEditableText().delete(i, i + 1);
        }
        if (TextUtils.isEmpty(s)) {
            if (!StringUtils.isEmpty(this.i) && (c16k1 = this.f11745m) != null) {
                c16k1.LIZLLL(true);
            }
            this.h.setVisibility(8);
            return;
        }
        this.h.setVisibility(0);
        C16K1 c16k12 = this.f11745m;
        if (c16k12 != null) {
            c16k12.LIZ();
        }
        if (this.a) {
            return;
        }
        this.a = true;
        C16K1 c16k13 = this.f11745m;
        if (c16k13 == null) {
            return;
        }
        c16k13.LIZIZ();
    }
}
