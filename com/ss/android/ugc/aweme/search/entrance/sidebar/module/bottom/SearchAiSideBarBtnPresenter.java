package com.ss.android.ugc.aweme.search.entrance.sidebar.module.bottom;

import X.C0WE4;
import X.C0WY0;
import X.InterfaceC829820Wa9;
import Y.ACListenerS57S0100000_20;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.entrance.sidebar.model.SearchAiSideBarModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SearchAiSideBarBtnPresenter extends QPresenter {
    public final C0WE4 a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public SearchAiSideBarBtnPresenter(C0WE4 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 665));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 666));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 664));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        TextView textView;
        C0WY0 c0wy0LJIL;
        if (!(qModel instanceof SearchAiSideBarModel)) {
            return;
        }
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null && (c0wy0LJIL = homeSideBarAbility.LJIL()) != null && c0wy0LJIL.LIZ() > 1.0f) {
            c0wy0LJIL.LIZJ((DuxTextView) this.c.getValue());
            c0wy0LJIL.LIZIZ((ImageView) this.d.getValue());
        }
        Integer num = this.a.LIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            AppCompatImageView appCompatImageView = (AppCompatImageView) this.d.getValue();
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(iIntValue);
                DrawableCompat.setTint(appCompatImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.TextPrimary));
            }
        }
        String str = this.a.LIZIZ;
        if (str != null && (textView = (TextView) this.c.getValue()) != null) {
            textView.setText(str);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS57S0100000_20(this, 156));
    }
}
