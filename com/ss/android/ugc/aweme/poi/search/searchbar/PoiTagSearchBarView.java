package com.ss.android.ugc.aweme.poi.search.searchbar;

import X.C0OES;
import X.C0XNL;
import X.C16K0;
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
import com.ss.android.ugc.aweme.setting.EnableEditCreationNewCustomTag;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class PoiTagSearchBarView extends FrameLayout implements View.OnClickListener, TextWatcher, TextView.OnEditorActionListener {
    public boolean a;
    public final ViewGroup b;
    public final AppCompatImageView c;
    public final TextView d;
    public final EditText e;
    public final DmtTextView f;
    public final View g;
    public String h;
    public List<C0OES> i;
    public PoiSearchTypeSelectPop j;
    public InterfaceC20797816Jx k;
    public C16K0 l;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final InterfaceC20797816Jx getOnHideImmListener() {
        return this.k;
    }

    public final C16K0 getPoiSearchBarCallback() {
        return this.l;
    }

    public final String getText() {
        String string;
        Editable text = this.e.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        this.h = string;
        return string;
    }

    public final void setOnHideImmListener(InterfaceC20797816Jx interfaceC20797816Jx) {
        this.k = interfaceC20797816Jx;
    }

    public final void setPoiSearchBarCallback(C16K0 c16k0) {
        this.l = c16k0;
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
            OperateMonitor.onClick(view, PoiTagSearchBarView.class.getName());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.sea1.PoiTagSearchBarView", "com_ss_android_ugc_aweme_poi_search_searchbar_PoiTagSearchBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.c, "rotation", f, f2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(0L);
        objectAnimatorOfFloat.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiTagSearchBarView(Context context, AttributeSet attributeSet) throws Throwable {
        int i;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = "";
        if (EnableEditCreationNewCustomTag.getValue()) {
            i = R.layout.__res_0x7f0d28bd;
        } else {
            i = R.layout.__res_0x7f0d28bc;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, this, true);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t99);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.btn_clear);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, this);
        editText.addTextChangedListener(this);
        editText.setOnEditorActionListener(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, this);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.16Jz
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    this.a.f.setVisibility(0);
                }
                C16K0 poiSearchBarCallback = this.a.getPoiSearchBarCallback();
                if (poiSearchBarCallback != null) {
                    poiSearchBarCallback.LIZJ(z);
                }
            }
        });
        editText.setHint(R.string.__res_0x7f117964);
    }

    public static void LIZ(final PoiTagSearchBarView poiTagSearchBarView, View v) {
        poiTagSearchBarView.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.t99) {
            poiTagSearchBarView.e.clearFocus();
            poiTagSearchBarView.f.setVisibility(8);
            poiTagSearchBarView.e.setText("");
            InterfaceC20797816Jx interfaceC20797816Jx = poiTagSearchBarView.k;
            if (interfaceC20797816Jx != null) {
                interfaceC20797816Jx.LJIIIZ();
            }
        } else if (id == R.id.btn_clear) {
            poiTagSearchBarView.e.setText("");
            if (EnableEditCreationNewCustomTag.getValue()) {
                poiTagSearchBarView.e.requestFocus();
                KeyboardUtil.INSTANCE.getClass();
                KeyboardUtil.LIZLLL();
            } else {
                C16K0 c16k0 = poiTagSearchBarView.l;
                if (c16k0 != null) {
                    c16k0.LIZLLL(true);
                }
            }
        } else if (id == R.id._3p6_res_0x7f0ac0e8) {
            if (EnableEditCreationNewCustomTag.getValue()) {
                poiTagSearchBarView.e.clearFocus();
                InterfaceC20797816Jx interfaceC20797816Jx2 = poiTagSearchBarView.k;
                if (interfaceC20797816Jx2 != null) {
                    interfaceC20797816Jx2.LJIIIZ();
                }
            }
            List<C0OES> list = poiTagSearchBarView.i;
            if (list != null) {
                if (poiTagSearchBarView.j == null) {
                    Context context = poiTagSearchBarView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    PoiSearchTypeSelectPop poiSearchTypeSelectPop = new PoiSearchTypeSelectPop(context, list, true, new ALambdaS979S0100000_42(poiTagSearchBarView, 57));
                    poiTagSearchBarView.j = poiSearchTypeSelectPop;
                    poiSearchTypeSelectPop.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.16K4
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            this.a.LIZIZ(-180.0f, 0.0f);
                        }
                    });
                }
                PoiSearchTypeSelectPop poiSearchTypeSelectPop2 = poiTagSearchBarView.j;
                if (poiSearchTypeSelectPop2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(poiSearchTypeSelectPop2, poiTagSearchBarView.b);
                }
                poiTagSearchBarView.LIZIZ(0.0f, -180.0f);
            }
        } else if (id == R.id.n_v) {
            poiTagSearchBarView.e.requestFocus();
            KeyboardUtil.INSTANCE.getClass();
            KeyboardUtil.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + poiTagSearchBarView.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.sea1.PoiTagSearchBarView", "com_ss_android_ugc_aweme_poi_search_searchbar_PoiTagSearchBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (3 == i) {
            InterfaceC20797816Jx interfaceC20797816Jx = this.k;
            if (interfaceC20797816Jx != null) {
                interfaceC20797816Jx.LJIIIZ();
            }
            C16K0 c16k0 = this.l;
            if (c16k0 != null) {
                c16k0.LIZLLL(true);
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
        C16K0 c16k0;
        Intrinsics.checkNotNullParameter(s, "s");
        if (i3 == 1 && !TextUtils.isEmpty(s) && '\n' == s.toString().charAt(i)) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116341).show();
            this.e.getEditableText().delete(i, i + 1);
        }
        if (TextUtils.isEmpty(s)) {
            if (!StringUtils.isEmpty(this.h) && (c16k0 = this.l) != null) {
                c16k0.LIZLLL(true);
            }
            this.g.setVisibility(8);
            if (!EnableEditCreationNewCustomTag.getValue()) {
                this.f.setVisibility(8);
                return;
            }
            return;
        }
        this.g.setVisibility(0);
        this.f.setVisibility(0);
        C16K0 c16k02 = this.l;
        if (c16k02 != null) {
            c16k02.LIZ();
        }
        if (this.a) {
            return;
        }
        this.a = true;
        C16K0 c16k03 = this.l;
        if (c16k03 == null) {
            return;
        }
        c16k03.LIZIZ();
    }
}
