package com.ss.android.ugc.aweme.search.component.ui.input.core;

import X.C0K2K;
import X.C1202650hIC;
import X.C1203170hJ2;
import X.C14HI;
import android.text.Editable;
import android.text.TextPaint;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class AiInputExtendLinePresenter extends BaseAiInputPresenter {
    public View i;
    public SearchEditText j;

    public static boolean b0(AiInputExtendLinePresenter aiInputExtendLinePresenter) {
        Editable text;
        float fMeasureText;
        TextPaint paint;
        SearchEditText searchEditText = aiInputExtendLinePresenter.j;
        if (searchEditText != null) {
            text = searchEditText.getText();
        } else {
            text = null;
        }
        String strValueOf = String.valueOf(text);
        aiInputExtendLinePresenter.getClass();
        float fLIZIZ = C14HI.LIZIZ(QPresenterKt.getActivity(aiInputExtendLinePresenter), null, null) * 0.67f;
        if (!StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "\n", false, 2, (Object) null)) {
            SearchEditText searchEditText2 = aiInputExtendLinePresenter.j;
            if (searchEditText2 != null && (paint = searchEditText2.getPaint()) != null) {
                fMeasureText = paint.measureText(strValueOf);
            } else {
                fMeasureText = 0.0f;
            }
            if (fMeasureText <= fLIZIZ) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        NextLiveData<Boolean> nextLiveData5;
        NextLiveData<Boolean> nextLiveData6;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ph4);
        this.j = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwm);
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData6 = c1202650hICZ.h) != null) {
            nextLiveData6.observe(getQContext().lifecycleOwner(), new C0K2K(new ALambdaS910S0100000_26(this, 455)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData5 = c1202650hICZ2.o) != null) {
            nextLiveData5.observe(getQContext().lifecycleOwner(), new C0K2K(new ALambdaS910S0100000_26(this, 456)));
        }
        C1203170hJ2 c1203170hJ2U = U();
        if (c1203170hJ2U != null && (nextLiveData4 = c1203170hJ2U.b) != null) {
            nextLiveData4.observe(getQContext().lifecycleOwner(), new C0K2K(new ALambdaS910S0100000_26(this, 457)));
        }
        C1203170hJ2 c1203170hJ2U2 = U();
        if (c1203170hJ2U2 != null && (nextLiveData3 = c1203170hJ2U2.c) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C0K2K(new ALambdaS910S0100000_26(this, 458)));
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData2 = c1202650hICZ3.i) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K2K(new ALambdaS910S0100000_26(this, 459)));
        }
        C1202650hIC c1202650hICZ4 = Z();
        if (c1202650hICZ4 != null && (nextLiveData = c1202650hICZ4.i) != null) {
            nextLiveData.setValue(Unit.INSTANCE);
        }
    }
}
