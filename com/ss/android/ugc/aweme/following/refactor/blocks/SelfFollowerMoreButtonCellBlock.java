package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AbstractC19460410y7;
import X.C05XK;
import X.C19312810aJ;
import X.C19459010xt;
import X.C19460910yC;
import X.C19461010yD;
import X.C19463010yX;
import Y.ACListenerS50S0200000_38;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes33.dex */
public final class SelfFollowerMoreButtonCellBlock extends AbstractC19460410y7<C19463010yX, C19459010xt> {
    public final ImageView LJIIIZ;
    public SelfFollowerRelationViewModel LJIIJ;

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "self_follower_more_button_block";
    }

    @Override // X.AbstractC19460410y7
    public final void LJ() {
        ImageView imageView = this.LJIIIZ;
        if (imageView != null) {
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.TextPrimary));
        }
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        if (lifecycleOwner != null) {
            this.LJIIJ = (SelfFollowerRelationViewModel) ViewModelProviders.of((Fragment) lifecycleOwner).get(SelfFollowerRelationViewModel.class);
            C19461010yD c19461010yD = this.LJ;
            if (c19461010yD != null) {
                c19461010yD.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerMoreButtonCellBlock$init$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LIZJ;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LIZJ = (C19312810aJ) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 390));
            }
        }
    }

    @Override // X.AbstractC19460410y7
    public final void LIZIZ(C19463010yX data) {
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        ImageView imageView = this.LJIIIZ;
        Intrinsics.checkNotNull(imageView);
        ViewExtensionsKt.LJIIIIZZ(imageView);
        C05XK.LIZ(imageView, UnitUtils.dp2px(26.0d), UnitUtils.dp2px(26.0d), UnitUtils.dp2px(12.0d), UnitUtils.dp2px(16.0d));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0200000_38(imageView, this, 9));
        View view = this.LIZ;
        if (data.LIZ.isUserCancelled()) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfFollowerMoreButtonCellBlock(View view, C19459010xt config) {
        super(view, config, 4);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.n3t);
    }
}
