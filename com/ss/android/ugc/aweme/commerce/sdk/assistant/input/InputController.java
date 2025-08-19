package com.ss.android.ugc.aweme.commerce.sdk.assistant.input;

import X.C0BJX;
import X.C1065340dij;
import X.C13448057z;
import X.C1365800lXL;
import X.C1B7M;
import X.C2272341Dq9;
import X.C2301781EwX;
import X.C2325021Fsv;
import X.C2325081Ft1;
import X.C2325231FtG;
import X.C2326401Fv9;
import X.C374220Ef3;
import X.C678490Qce;
import X.InterfaceC2325711Fu2;
import X.InterfaceC2326461FvF;
import X.InterfaceC556020Lkb;
import X.RunnableC1563905xa;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS654S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.BehaviorAIDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.InputController;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.InputViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget.SendImageView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget.SugSuggestListView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.keyboard.AdjustKeyboardHeightView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugRequest;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugResponse;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class InputController implements InterfaceC556020Lkb, C0BJX {
    public final Context a;
    public final Fragment b;
    public final EditText c;
    public final View d;
    public final SendImageView e;
    public final AdjustKeyboardHeightView f;
    public final SugSuggestListView g;
    public final InterfaceC2326461FvF h;
    public final ShoppingGuideViewModel i;
    public final Function0<String> j;
    public final Lazy k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9051m;
    public String n;
    public C2301781EwX o;
    public Map<String, ? extends Object> p;
    public final Lazy q;

    public final void LIZLLL() {
        this.p = null;
        EditText editText = this.c;
        if (editText != null) {
            editText.setText("");
        }
    }

    public final void LJFF() {
        String string;
        Editable text;
        String string2;
        final C2301781EwX c2301781EwX = this.o;
        if (c2301781EwX == null) {
            EditText editText = this.c;
            if (editText == null || (text = editText.getText()) == null || (string2 = text.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
                string = "";
            }
            if (string.length() == 0) {
                return;
            }
            Map<String, ? extends Object> map = this.p;
            this.p = null;
            c2301781EwX = new C2301781EwX(string, string, "manual", null, map);
        }
        if (this.f9051m) {
            C1365800lXL.LIZ(C1065340dij.LIZIZ(this.c), this.c);
            this.l.postDelayed(new Runnable() { // from class: X.1FvD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.h.LIZ(c2301781EwX, false)) {
                        this.a.LIZLLL();
                        this.a.o = null;
                    }
                }
            }, 350L);
        } else {
            if (!this.h.LIZ(c2301781EwX, false)) {
                return;
            }
            EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
            ecomModuleClickEvent.LJIILIIL = c2301781EwX.LIZIZ;
            ecomModuleClickEvent.LJI = "send_query";
            ecomModuleClickEvent.LIZLLL = this.j.invoke();
            ecomModuleClickEvent.LIZJ(this.i, null, null);
            LIZLLL();
            this.o = null;
        }
    }

    public final void LJ() {
        ShoppingGuideViewModel shoppingGuideViewModel = this.i;
        LifecycleOwner viewLifecycleOwner = this.b.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C374220Ef3.LIZJ(shoppingGuideViewModel, viewLifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.assistant.input.InputController$initController$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LIZJ;
            }
        }, new InputController$initController$2(this, null));
        AdjustKeyboardHeightView adjustKeyboardHeightView = this.f;
        if (adjustKeyboardHeightView != null) {
            adjustKeyboardHeightView.setKeyboardListener(this);
        }
        final EditText editText = this.c;
        if (editText != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText, new ATListenerS654S0100000_50(this, 0));
            editText.addTextChangedListener(new TextWatcher() { // from class: X.1Fv7
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    String string2;
                    if (editable == null || (string2 = editable.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
                        string = "";
                    }
                    boolean z = true;
                    if (string.length() == 0) {
                        View view = this.d;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    } else {
                        View view2 = this.d;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                    }
                    InputController inputController = this;
                    inputController.n = string;
                    C2301781EwX c2301781EwX = inputController.o;
                    String str = null;
                    if (c2301781EwX != null && !Intrinsics.areEqual(c2301781EwX.LIZIZ, string)) {
                        inputController.o = null;
                    }
                    C2301781EwX c2301781EwX2 = this.o;
                    if (c2301781EwX2 != null) {
                        str = c2301781EwX2.LIZIZ;
                    }
                    if (!Intrinsics.areEqual(string, str)) {
                        this.LJI(string);
                    }
                    SendImageView sendImageView = this.e;
                    if (sendImageView != null) {
                        if (string.length() <= 0) {
                            z = false;
                        }
                        sendImageView.setEnableState(z);
                    }
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    if (charSequence != null && editText.length() > 80) {
                        int length = 0;
                        editText.setText(charSequence.subSequence(0, 80));
                        EditText editText2 = editText;
                        Editable text = editText2.getText();
                        if (text != null) {
                            length = text.length();
                        }
                        editText2.setSelection(length);
                        InputController inputController = this;
                        C2325861FuH.LIZJ(inputController.i, inputController.a, R.string.__res_0x7f111813, inputController.j.invoke());
                    }
                }
            });
            editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1FvE
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        C2324781FsX.LIZ("input", "action: send");
                        this.a.LJFF();
                        return true;
                    }
                    return false;
                }
            });
        }
        ShoppingGuideViewModel shoppingGuideViewModel2 = this.i;
        LifecycleOwner viewLifecycleOwner2 = this.b.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C374220Ef3.LIZJ(shoppingGuideViewModel2, viewLifecycleOwner2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.assistant.input.InputController$initController$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LJI;
            }
        }, new InputController$initController$4(this, null));
        SendImageView sendImageView = this.e;
        if (sendImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(sendImageView, new ACListenerS16S0200000_2(sendImageView, this, 382));
        }
        View view = this.d;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 383));
        }
        ((InputViewModel) this.k.getValue()).b.observe(this.b.getViewLifecycleOwner(), new C13448057z(new ALambdaS890S0100000_6(this, 676)));
        SugSuggestListView sugSuggestListView = this.g;
        if (sugSuggestListView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(sugSuggestListView, new ACListenerS40S0100000_2(sugSuggestListView, 1638));
        }
        ShoppingGuideViewModel shoppingGuideViewModel3 = this.i;
        LifecycleOwner viewLifecycleOwner3 = this.b.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1B7M.LIZIZ(shoppingGuideViewModel3, viewLifecycleOwner3, Reflection.getOrCreateKotlinClass(C678490Qce.class), new ALambdaS900S0100000_16(this, 231));
        ShoppingGuideViewModel shoppingGuideViewModel4 = this.i;
        LifecycleOwner viewLifecycleOwner4 = this.b.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1B7M.LIZIZ(shoppingGuideViewModel4, viewLifecycleOwner4, Reflection.getOrCreateKotlinClass(C2325081Ft1.class), new ALambdaS934S0100000_50(this, 135));
    }

    @Override // X.C0BJX
    public final void LIZIZ(C2272341Dq9 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.o = new C2301781EwX(this.n, data.LIZIZ, "search_suggest", data.LIZ, this.p);
        String str = data.LIZIZ;
        this.n = str;
        LJI(str);
        EditText editText = this.c;
        if (editText != null) {
            editText.setText(data.LIZIZ);
        }
        EditText editText2 = this.c;
        if (editText2 != null) {
            editText2.setSelection(data.LIZIZ.length());
        }
        C2326401Fv9 c2326401Fv9 = new C2326401Fv9();
        c2326401Fv9.LJI = data.LIZ;
        c2326401Fv9.LIZLLL = data.LIZJ;
        c2326401Fv9.LJFF = data.LIZIZ;
        c2326401Fv9.LJ = data.LIZLLL;
        c2326401Fv9.LJII = Integer.valueOf(data.LJ);
        c2326401Fv9.LIZJ(this.i, null, null);
    }

    @Override // X.C0BJX
    public final void LIZJ(C2272341Dq9 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SugSuggestListView sugSuggestListView = this.g;
        if (sugSuggestListView != null) {
            sugSuggestListView.setVisibility(8);
        }
        C2301781EwX c2301781EwX = new C2301781EwX(this.n, data.LIZIZ, "search_suggest", data.LIZ, this.p);
        if (this.h.LIZ(c2301781EwX, false)) {
            LIZLLL();
            if (this.f9051m) {
                Activity activityLIZIZ = C1065340dij.LIZIZ(this.c);
                EditText editText = this.c;
                if (editText != null && activityLIZIZ != null) {
                    TimonTransmit.android_view_View_postDelayed(editText, new RunnableC1563905xa(activityLIZIZ, editText), 200L);
                }
            }
        } else {
            this.o = c2301781EwX;
            EditText editText2 = this.c;
            if (editText2 != null) {
                editText2.setText(data.LIZIZ);
            }
            C1365800lXL.LIZ(C1065340dij.LIZIZ(this.c), this.c);
        }
        C2326401Fv9 c2326401Fv9 = new C2326401Fv9();
        c2326401Fv9.LJI = data.LIZ;
        c2326401Fv9.LIZLLL = data.LIZJ;
        c2326401Fv9.LJFF = data.LIZIZ;
        c2326401Fv9.LJ = data.LIZLLL;
        c2326401Fv9.LJII = Integer.valueOf(data.LJ);
        c2326401Fv9.LIZJ(this.i, null, null);
    }

    public final void LJI(String str) {
        if (str.length() == 0) {
            SugSuggestListView sugSuggestListView = this.g;
            if (sugSuggestListView != null) {
                sugSuggestListView.setVisibility(8);
                return;
            }
            return;
        }
        String strInvoke = this.j.invoke();
        String strLIZJ = C2325021Fsv.LIZJ(this.i);
        String strLJFF = C2325021Fsv.LJFF(this.i);
        String strLIZIZ = C2325021Fsv.LIZIZ(this.i);
        final InputViewModel inputViewModel = (InputViewModel) this.k.getValue();
        final InputSuggestSugRequest inputSuggestSugRequest = new InputSuggestSugRequest(str, strInvoke, strLIZJ, new ExtRequestInfo(strLJFF, strLIZIZ));
        inputViewModel.getClass();
        Call<InputSuggestSugResponse> call = inputViewModel.c;
        if (call != null) {
            call.cancel();
        }
        inputViewModel.c = null;
        Call<InputSuggestSugResponse> sugList = ((InterfaceC2325711Fu2) inputViewModel.a.getValue()).getSugList(inputSuggestSugRequest);
        inputViewModel.c = sugList;
        if (sugList != null) {
            sugList.enqueue(new Callback<InputSuggestSugResponse>() { // from class: X.18gP
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<InputSuggestSugResponse> call2, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (!Intrinsics.areEqual(call2, inputViewModel.c)) {
                        return;
                    }
                    InputViewModel inputViewModel2 = inputViewModel;
                    inputViewModel2.c = null;
                    inputViewModel2.b.setValue(new Pair<>(inputSuggestSugRequest, null));
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<InputSuggestSugResponse> call2, SsResponse<InputSuggestSugResponse> response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (!Intrinsics.areEqual(call2, inputViewModel.c)) {
                        return;
                    }
                    InputViewModel inputViewModel2 = inputViewModel;
                    inputViewModel2.c = null;
                    inputViewModel2.b.setValue(new Pair<>(inputSuggestSugRequest, response.body()));
                }
            });
        }
    }

    @Override // X.InterfaceC556020Lkb
    public final void LIZ(int i, boolean z) {
        String string;
        Editable text;
        this.f9051m = z;
        this.h.LIZLLL(z);
        if (!z) {
            EditText editText = this.c;
            if (editText != null) {
                editText.clearFocus();
            }
            SugSuggestListView sugSuggestListView = this.g;
            if (sugSuggestListView != null) {
                sugSuggestListView.setVisibility(8);
                return;
            }
            return;
        }
        EditText editText2 = this.c;
        if (editText2 == null || (text = editText2.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        this.n = string;
        if (string.length() <= 0) {
            return;
        }
        LJI(string);
    }

    public InputController(Context context, Fragment fragment, EditText editText, View view, SendImageView sendImageView, AdjustKeyboardHeightView adjustKeyboardHeightView, SugSuggestListView sugSuggestListView, BehaviorAIDelegate handler, ShoppingGuideViewModel guideViewModel, Function0 sessionIdGetter) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(guideViewModel, "guideViewModel");
        Intrinsics.checkNotNullParameter(sessionIdGetter, "sessionIdGetter");
        this.a = context;
        this.b = fragment;
        this.c = editText;
        this.d = view;
        this.e = sendImageView;
        this.f = adjustKeyboardHeightView;
        this.g = sugSuggestListView;
        this.h = handler;
        this.i = guideViewModel;
        this.j = sessionIdGetter;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 184));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InputController_<init>_loopHandler");
        this.l = transmitHandler;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 183));
    }
}
