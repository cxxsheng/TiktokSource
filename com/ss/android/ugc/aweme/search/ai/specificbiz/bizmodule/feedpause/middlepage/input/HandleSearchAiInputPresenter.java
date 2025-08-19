package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input;

import X.C1201420hGD;
import X.C1201600hGV;
import X.C14HI;
import X.C957703i0;
import X.InterfaceC1201440hGF;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextWatcher;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.BaseAiPauseMiddlePresenter;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class HandleSearchAiInputPresenter extends BaseAiPauseMiddlePresenter implements InterfaceC1201440hGF {
    public SearchEditText b;
    public boolean c = true;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 601));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(348));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null) {
            c1201600hGVT.d = null;
        }
    }

    @Override // X.InterfaceC1201440hGF
    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SearchEditText searchEditText = this.b;
        if (searchEditText != null) {
            searchEditText.setText(text);
        }
        SearchEditText searchEditText2 = this.b;
        if (searchEditText2 != null) {
            searchEditText2.setSelection(text.length());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        String strRelease;
        C1201420hGD c1201420hGD;
        int iMeasureText;
        TextPaint paint;
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null) {
            c1201600hGVT.d = this;
        }
        SearchEditText searchEditText = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwm);
        this.b = searchEditText;
        if (searchEditText != null) {
            C1201600hGV c1201600hGVT2 = T();
            if (c1201600hGVT2 != null && (c1201420hGD = c1201600hGVT2.a) != null && (strRelease = c1201420hGD.LIZ) != null && strRelease.length() != 0) {
                SearchEditText searchEditText2 = this.b;
                if (searchEditText2 != null) {
                    searchEditText2.measure(0, 0);
                }
                float fLIZIZ = C14HI.LIZIZ(getQContext().context(), null, null) * 0.8f;
                boolean z = false;
                while (true) {
                    SearchEditText searchEditText3 = this.b;
                    if (searchEditText3 != null && (paint = searchEditText3.getPaint()) != null) {
                        iMeasureText = (int) paint.measureText(strRelease);
                    } else {
                        iMeasureText = 0;
                    }
                    if (iMeasureText <= fLIZIZ) {
                        break;
                    }
                    if (strRelease != null) {
                        strRelease = strRelease.substring(0, strRelease.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                    } else {
                        strRelease = null;
                    }
                    z = true;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append("...");
                    strRelease = StringBuilderCache.release(sb);
                }
            } else {
                strRelease = "";
            }
            searchEditText.setHint(strRelease);
        }
        SearchEditText searchEditText4 = this.b;
        if (searchEditText4 != null) {
            searchEditText4.setFilters(new InputFilter[]{this.e.getValue(), this.d.getValue()});
        }
        SearchEditText searchEditText5 = this.b;
        if (searchEditText5 != null) {
            searchEditText5.setMaxHeight((int) (UIUtils.getScreenHeight(getQContext().context()) * 0.13d));
        }
        SearchEditText searchEditText6 = this.b;
        if (searchEditText6 != null) {
            searchEditText6.addTextChangedListener(new TextWatcher() { // from class: X.0hHC
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    NextLiveData<String> nextLiveData4;
                    Intrinsics.checkNotNullParameter(s, "s");
                    String string = StringsKt__StringsKt.trim((CharSequence) s.toString()).toString();
                    C1201600hGV c1201600hGVT3 = this.a.T();
                    if (c1201600hGVT3 != null && (nextLiveData4 = c1201600hGVT3.f) != null) {
                        nextLiveData4.setValue(string);
                    }
                }
            });
        }
        C1201600hGV c1201600hGVT3 = T();
        if (c1201600hGVT3 != null && (nextLiveData3 = c1201600hGVT3.f3059m) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C957703i0(new ALambdaS885S0100000_1(this, 261)));
        }
        C1201600hGV c1201600hGVT4 = T();
        if (c1201600hGVT4 != null && (nextLiveData2 = c1201600hGVT4.n) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C957703i0(new ALambdaS910S0100000_26(this, 324)));
        }
        C1201600hGV c1201600hGVT5 = T();
        if (c1201600hGVT5 != null && (nextLiveData = c1201600hGVT5.o) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C957703i0(new ALambdaS910S0100000_26(this, 325)));
        }
    }
}
