package com.bytedance.android.window.shop.holder.presenter;

import X.C0NM4;
import Y.ACListenerS27S0200000_14;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowAnchorCardPresenter extends ECWindowHolderBaseFragmentPresenter implements ByteXGenericLifecycleObserver {
    public final Lazy d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowAnchorCardPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 126));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C0NM4 c0nm4;
        if ((qModel instanceof C0NM4) && (c0nm4 = (C0NM4) qModel) != null) {
            ((TextView) getQuery().find(R.id.hav).view()).setText(c0nm4.f1831m);
            LLJLILLLLZIIL("window_end_button_show");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS27S0200000_14(this, c0nm4, 12));
        }
    }

    public final void LLJLILLLLZIIL(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LLJJL().doEventAction(eventName, TuplesKt.to("tab_name", ((BaseWindowTabViewModel) this.d.getValue()).f), TuplesKt.to("tab_name_second", ((BaseWindowTabViewModel) this.d.getValue()).g), TuplesKt.to("ecom_entrance_form", ((BaseWindowTabViewModel) this.d.getValue()).f), TuplesKt.to("ecom_entrance_form_second", ((BaseWindowTabViewModel) this.d.getValue()).g));
    }
}
