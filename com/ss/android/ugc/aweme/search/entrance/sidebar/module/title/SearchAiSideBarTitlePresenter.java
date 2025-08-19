package com.ss.android.ugc.aweme.search.entrance.sidebar.module.title;

import X.C0WRB;
import X.C0WY0;
import X.InterfaceC829820Wa9;
import Y.ACListenerS33S0200000_20;
import Y.AObserverS235S0100000_1;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.entrance.sidebar.model.SearchAiSideBarModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class SearchAiSideBarTitlePresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 669));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 670));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QLiveData<String> qLiveData;
        TextView textView;
        C0WY0 c0wy0LJIL;
        if (!(qModel instanceof SearchAiSideBarModel)) {
            return;
        }
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null && (c0wy0LJIL = homeSideBarAbility.LJIL()) != null && c0wy0LJIL.LIZ() > 1.0f) {
            c0wy0LJIL.LIZJ((DuxTextView) this.b.getValue());
            AppCompatTextView appCompatTextView = (AppCompatTextView) this.b.getValue();
            if (appCompatTextView != null) {
                appCompatTextView.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        View view = getView();
        if ((view instanceof DuxTextView) && (textView = (TextView) view) != null) {
            textView.setText(((SearchAiSideBarModel) qModel).LJFF());
        }
        C0WRB c0wrb = (C0WRB) this.a.getValue();
        if (c0wrb != null && (qLiveData = c0wrb.a) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(this, 35));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS33S0200000_20(this, qModel, 79));
    }
}
