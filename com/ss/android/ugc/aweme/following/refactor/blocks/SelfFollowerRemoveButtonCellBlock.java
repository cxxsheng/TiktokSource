package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AbstractC19460410y7;
import X.C19312810aJ;
import X.C19460910yC;
import X.C19461010yD;
import X.C19463010yX;
import X.InterfaceC19458910xs;
import Y.ACListenerS50S0200000_38;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes33.dex */
public final class SelfFollowerRemoveButtonCellBlock extends AbstractC19460410y7<C19463010yX, InterfaceC19458910xs> {
    public final ImageView LJIIIZ;
    public SelfFollowerRelationViewModel LJIIJ;

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "remove_fans_block";
    }

    @Override // X.AbstractC19460410y7
    public final void LJ() {
        Drawable drawable = ContextCompat.getDrawable(this.LIZ.getContext(), R.drawable.__res_0x7f08302a);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f060198));
            ImageView imageView = this.LJIIIZ;
            if (imageView != null) {
                imageView.setImageDrawable(drawableMutate);
            }
        }
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        if (lifecycleOwner != null) {
            this.LJIIJ = (SelfFollowerRelationViewModel) ViewModelProviders.of((Fragment) lifecycleOwner).get(SelfFollowerRelationViewModel.class);
            C19461010yD c19461010yD = this.LJ;
            if (c19461010yD != null) {
                c19461010yD.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerRemoveButtonCellBlock$init$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LIZJ;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LIZJ = (C19312810aJ) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 391));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfFollowerRemoveButtonCellBlock(View view) {
        super(view, (InterfaceC19458910xs) null, 6);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.vza);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIZ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC19460410y7
    public final void LIZIZ(C19463010yX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        User user = data.LIZ;
        ImageView imageView = this.LJIIIZ;
        if (SharePrefCache.inst().getRemoveFollowerSwitch().getCache().booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0200000_38(user, this, 11));
            return;
        }
        imageView.getLayoutParams().width = UnitUtils.dp2px(15.0d);
        imageView.setVisibility(4);
        this.LJIIIZ.setClickable(false);
    }
}
