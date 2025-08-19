package com.ss.android.ugc.aweme.search.component.ui.input.content;

import X.C08RM;
import X.C0K2J;
import X.C1201500hGL;
import X.C1201820hGr;
import X.C1202650hIC;
import X.C1202880hIZ;
import X.C2014707o6;
import X.C938603ev;
import X.C972450bIu;
import X.InterfaceC1202820hIT;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.content.AiInputContentPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiViewUtils;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class AiInputContentPresenter extends BaseAiInputPresenter implements InterfaceC1202820hIT {
    public final BaseAiInputConfig i;
    public SearchEditText j;
    public boolean k = true;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 855));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12081m = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(349));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 853));

    @Override // X.InterfaceC1202820hIT
    public final void LLIIIZ() {
        SearchEditText searchEditText = this.j;
        if (searchEditText != null) {
            searchEditText.clearFocus();
        }
    }

    @Override // X.InterfaceC1202820hIT
    public final Boolean LJJJLIIL() {
        SearchEditText searchEditText = this.j;
        if (searchEditText != null) {
            return Boolean.valueOf(searchEditText.hasFocus());
        }
        return null;
    }

    @Override // X.InterfaceC1202820hIT
    public final void clearText() {
        SearchEditText searchEditText = this.j;
        if (searchEditText != null) {
            searchEditText.setText("");
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null) {
            c1202650hICZ.a = null;
        }
    }

    @Override // X.InterfaceC1202820hIT
    public final void LLII() {
        NextLiveData<Boolean> nextLiveData;
        C1201500hGL c1201500hGLW;
        NextLiveData<Unit> nextLiveData2;
        C1201500hGL c1201500hGLW2 = W();
        if (c1201500hGLW2 != null && (nextLiveData = c1201500hGLW2.a) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) && (c1201500hGLW = W()) != null && (nextLiveData2 = c1201500hGLW.e) != null) {
            nextLiveData2.setValue(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC1202820hIT
    public final void r() {
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Unit> nextLiveData3;
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (nextLiveData3 = c1201500hGLW.f) != null) {
            nextLiveData3.setValue(Unit.INSTANCE);
        }
        C1201820hGr c1201820hGrA0 = a0();
        if (c1201820hGrA0 != null) {
            c1201820hGrA0.Yk1(InputMode.MANUAL, false);
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData2 = c1202650hICZ.g) != null) {
            nextLiveData2.setValue(Boolean.FALSE);
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData = c1202650hICZ2.q) != null) {
            nextLiveData.setValue(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC1202820hIT
    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SearchEditText searchEditText = this.j;
        if (searchEditText != null) {
            searchEditText.setText(text);
        }
        SearchEditText searchEditText2 = this.j;
        if (searchEditText2 != null) {
            searchEditText2.setSelection(text.length());
        }
    }

    public AiInputContentPresenter(BaseAiInputConfig baseAiInputConfig) {
        this.i = baseAiInputConfig;
    }

    @Override // X.InterfaceC1202820hIT
    public final void LLIL(boolean z) {
        C1202650hIC c1202650hICZ;
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Unit> nextLiveData3;
        SearchEditText searchEditText;
        if (z && (searchEditText = this.j) != null) {
            searchEditText.setText("");
        }
        SearchEditText searchEditText2 = this.j;
        if (searchEditText2 != null) {
            searchEditText2.clearFocus();
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData3 = c1202650hICZ2.p) != null) {
            nextLiveData3.setValue(Unit.INSTANCE);
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData2 = c1202650hICZ3.g) != null) {
            nextLiveData2.setValue(Boolean.FALSE);
        }
        C1202650hIC c1202650hICZ4 = Z();
        if (c1202650hICZ4 != null && c1202650hICZ4.Yk1() && (c1202650hICZ = Z()) != null && (nextLiveData = c1202650hICZ.s) != null) {
            nextLiveData.setValue(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        NextLiveData<Unit> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null) {
            c1202650hICZ.a = this;
        }
        SearchEditText searchEditText = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwm);
        this.j = searchEditText;
        if (searchEditText != null) {
            searchEditText.setFilters(new InputFilter[]{this.f12081m.getValue(), this.l.getValue()});
        }
        if (C08RM.LIZ() || C08RM.LIZIZ()) {
            SearchEditText searchEditText2 = this.j;
            if (searchEditText2 != null) {
                Lazy lazy = SearchAiViewUtils.LIZ;
                searchEditText2.setTextSize(0, SearchAiViewUtils.LIZLLL(C938603ev.LIZ(15)));
            }
            SearchEditText searchEditText3 = this.j;
            if (searchEditText3 != null) {
                searchEditText3.setMinHeight((int) C938603ev.LIZ(56));
            }
            SearchEditText searchEditText4 = this.j;
            if (searchEditText4 != null) {
                searchEditText4.setPadding((int) C938603ev.LIZ(16), (int) C938603ev.LIZ(17), (int) C938603ev.LIZ(16), (int) C938603ev.LIZ(17));
            }
        }
        SearchEditText searchEditText5 = this.j;
        if (searchEditText5 != null) {
            searchEditText5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0hIY
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    MutableLiveData<C1202310hHe> mutableLiveData;
                    MutableLiveData<Boolean> mutableLiveData2;
                    MutableLiveData<Boolean> mutableLiveData3;
                    C1203040hIp c1203040hIpV = this.a.V();
                    if (c1203040hIpV != null && (mutableLiveData = c1203040hIpV.d) != null && mutableLiveData.getValue() != null) {
                        C1202270hHa c1202270hHaY = this.a.Y();
                        if (c1202270hHaY != null && (mutableLiveData3 = c1202270hHaY.g) != null) {
                            mutableLiveData3.setValue(Boolean.FALSE);
                        }
                        C1202270hHa c1202270hHaY2 = this.a.Y();
                        if (c1202270hHaY2 != null && (mutableLiveData2 = c1202270hHaY2.g) != null) {
                            mutableLiveData2.setValue(Boolean.TRUE);
                        }
                    }
                }
            });
        }
        SearchEditText searchEditText6 = this.j;
        if (searchEditText6 != null) {
            searchEditText6.addTextChangedListener(new TextWatcher() { // from class: X.0hIa
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    NextLiveData<String> nextLiveData5;
                    Intrinsics.checkNotNullParameter(s, "s");
                    String string = StringsKt__StringsKt.trim((CharSequence) s.toString()).toString();
                    C1202650hIC c1202650hICZ2 = this.a.Z();
                    if (c1202650hICZ2 != null && (nextLiveData5 = c1202650hICZ2.d) != null) {
                        nextLiveData5.setValue(string);
                    }
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    CharSequence charSequenceSubSequence;
                    if (charSequence != null && charSequence.length() > 600) {
                        AiInputContentPresenter aiInputContentPresenter = this.a;
                        if (aiInputContentPresenter.k) {
                            aiInputContentPresenter.k = false;
                            DuxToast.showText(aiInputContentPresenter.getQContext().context(), "最多不超过 600 字", 0);
                        }
                        SearchEditText searchEditText7 = this.a.j;
                        if (searchEditText7 != null) {
                            if (charSequence != null) {
                                charSequenceSubSequence = charSequence.subSequence(0, 600);
                            } else {
                                charSequenceSubSequence = null;
                            }
                            searchEditText7.setText(charSequenceSubSequence);
                        }
                        SearchEditText searchEditText8 = this.a.j;
                        if (searchEditText8 != null) {
                            searchEditText8.setSelection(600);
                            return;
                        }
                        return;
                    }
                    AiInputContentPresenter aiInputContentPresenter2 = this.a;
                    aiInputContentPresenter2.k = true;
                    C1202650hIC c1202650hICZ2 = aiInputContentPresenter2.Z();
                    if (c1202650hICZ2 == null) {
                        return;
                    }
                    c1202650hICZ2.c = false;
                }
            });
        }
        SearchEditText searchEditText7 = this.j;
        if (searchEditText7 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(searchEditText7, new View.OnTouchListener() { // from class: com.ss.android.ugc.aweme.search.component.ui.input.content.AiInputContentPresenter$initListener$3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    Integer numValueOf;
                    C1202650hIC c1202650hICZ2;
                    NextLiveData<Boolean> nextLiveData5;
                    boolean shouldInterceptLogin;
                    if (motionEvent != null) {
                        numValueOf = Integer.valueOf(motionEvent.getActionMasked());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null && ((numValueOf.intValue() == 1 || numValueOf.intValue() == 6) && (c1202650hICZ2 = this.a.Z()) != null && (nextLiveData5 = c1202650hICZ2.o) != null && Intrinsics.areEqual(nextLiveData5.getValue(), Boolean.FALSE) && motionEvent != null && motionEvent.getY() > 0.0f)) {
                        C972450bIu.LIZ("AiInputContentPresenter", "onTouch: 触发弹起键盘事件");
                        BaseAiInputConfig baseAiInputConfig = this.a.i;
                        if (baseAiInputConfig != null) {
                            shouldInterceptLogin = baseAiInputConfig.getShouldInterceptLogin();
                        } else {
                            shouldInterceptLogin = false;
                        }
                        C2014707o6.LIZ(QPresenterKt.getActivity(this.a), shouldInterceptLogin, new ALambdaS857S0100000_26(this.a, 854));
                    }
                    return false;
                }
            });
        }
        SearchEditText searchEditText8 = this.j;
        if (searchEditText8 != null) {
            searchEditText8.LIZIZ((C1202880hIZ) this.n.getValue());
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData4 = c1202650hICZ2.o) != null) {
            nextLiveData4.observe(getQContext().lifecycleOwner(), new C0K2J(new ALambdaS910S0100000_26(this, 449)));
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData3 = c1202650hICZ3.p) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C0K2J(new ALambdaS910S0100000_26(this, 450)));
        }
        C1202650hIC c1202650hICZ4 = Z();
        if (c1202650hICZ4 != null && (nextLiveData2 = c1202650hICZ4.q) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K2J(new ALambdaS910S0100000_26(this, 451)));
        }
        C1202650hIC c1202650hICZ5 = Z();
        if (c1202650hICZ5 != null && (nextLiveData = c1202650hICZ5.o) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K2J(new ALambdaS910S0100000_26(this, 452)));
        }
    }
}
