package com.bytedance.android.xr.ringtone.ui.select.page;

import X.C1305304wy;
import X.C1740710vI2;
import X.C1828160xZ5;
import X.C1828190xZ8;
import X.C1828310xZK;
import X.C438850H2q;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.IBinder;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.xr.ringtone.ui.select.XrRingToneSelectRootPageFragment;
import com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneSearchPage;
import com.bytedance.android.xr.ringtone.ui.select.page.enumm.XrRingTonePageState;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneSearchPageViewModel;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrRingToneSearchPage {
    public final XrRingToneSelectRootPageFragment LIZ;
    public final ViewGroup LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final RecyclerView LJFF;
    public final EditText LJI;
    public final DoubleColorBallAnimationView LJII;
    public final View LJIIIIZZ;
    public final DuxTextView LJIIIZ;
    public final DuxTextView LJIIJ;
    public final DuxImageView LJIIJJI;
    public final DuxTextView LJIIL;
    public final XrRingToneSearchPageViewModel LJIILIIL;
    public final C1828190xZ8 LJIILJJIL;
    public final Lazy LJIILL;

    public final C1828310xZK LIZ() {
        return (C1828310xZK) this.LJIILL.getValue();
    }

    public final void LIZIZ() {
        InputMethodManager inputMethodManager;
        Object systemService = C1740710vI2.LIZJ().getSystemService("input_method");
        IBinder windowToken = null;
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            EditText editText = this.LJI;
            if (editText != null) {
                windowToken = editText.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    public final void LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() == 0) {
            UIUtils.displayToast(this.LIZ.requireContext(), R.string.__res_0x7f11bb38);
            return;
        }
        LIZIZ();
        Context contextRequireContext = this.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!C438850H2q.LIZ(contextRequireContext)) {
            this.LJIILJJIL.Yk1(XrRingTonePageState.ERROR);
        } else {
            this.LJIILJJIL.Yk1(XrRingTonePageState.LOADING);
            this.LJIILIIL.search(key);
        }
    }

    public XrRingToneSearchPage(XrRingToneSelectRootPageFragment fragment, ViewGroup rootView) throws Throwable {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxImageView duxImageView;
        EditText editText;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = fragment;
        this.LIZIZ = rootView;
        XrRingToneMediatorViewModel xrRingToneMediatorViewModelLIZ = C1828160xZ5.LIZ(fragment);
        XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel = (XrRingToneSearchPageViewModel) ViewModelProviders.of(fragment).get(XrRingToneSearchPageViewModel.class);
        this.LJIILIIL = xrRingToneSearchPageViewModel;
        C1828190xZ8 c1828190xZ8 = (C1828190xZ8) ViewModelProviders.of(fragment).get(C1828190xZ8.class);
        this.LJIILJJIL = c1828190xZ8;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 212));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(rootView.getContext()), R.layout.__res_0x7f0d4567, rootView, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r_5_res_0x7f0a78f3);
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pyh);
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hvt);
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.wog);
        this.LJFF = recyclerView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.ek7);
        } else {
            doubleColorBallAnimationView = null;
        }
        this.LJII = doubleColorBallAnimationView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id._18v_res_0x7f0ab73a);
        } else {
            duxTextView = null;
        }
        this.LJIIIZ = duxTextView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id._18u_res_0x7f0ab739);
        } else {
            duxTextView2 = null;
        }
        this.LJIIJ = duxTextView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.bl9);
        } else {
            duxTextView3 = null;
        }
        this.LJIIL = duxTextView3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.mxr);
        } else {
            duxImageView = null;
        }
        this.LJIIJJI = duxImageView;
        View view = fragment.getView();
        if (view != null) {
            editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hx__res_0x7f0a3718);
        } else {
            editText = null;
        }
        this.LJI = editText;
        View view2 = fragment.getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = view2 != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cf4) : null;
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (duxTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS40S0100000_2(this, 1013));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 1014));
        }
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcherAdapter() { // from class: X.0rER
                @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    super.afterTextChanged(editable);
                    View view3 = this.a.LJIIIIZZ;
                    if (view3 != null) {
                        int i = 0;
                        if (editable == null || editable.length() == 0) {
                            i = 8;
                        }
                        view3.setVisibility(i);
                    }
                }
            });
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(rootView.getContext()));
            recyclerView.setAdapter(LIZ());
        }
        if (editText != null) {
            editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.04qp
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                    Editable text;
                    if (keyEvent.getAction() != 0) {
                        return false;
                    }
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode != 66 && keyCode != 84) {
                        return false;
                    }
                    XrRingToneSearchPage xrRingToneSearchPage = this.a;
                    EditText editText2 = xrRingToneSearchPage.LJI;
                    if (editText2 != null) {
                        text = editText2.getText();
                    } else {
                        text = null;
                    }
                    xrRingToneSearchPage.LIZJ(String.valueOf(text));
                    return true;
                }
            });
        }
        xrRingToneMediatorViewModelLIZ.e.observe(fragment, new C1305304wy(new ALambdaS920S0100000_36(this, 60)));
        c1828190xZ8.d.observe(fragment, new C1305304wy(new ALambdaS920S0100000_36(this, 61)));
        xrRingToneSearchPageViewModel.g.observe(fragment, new C1305304wy(new ALambdaS920S0100000_36(this, 62)));
    }
}
