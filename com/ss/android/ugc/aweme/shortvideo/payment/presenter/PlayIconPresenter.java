package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.C1389190m94;
import X.C1399990mQU;
import X.C23550094n;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.TouchDelegate;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class PlayIconPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayIconPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 650));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 649));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(911));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(910));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        final DuxImageView duxImageView;
        if (hasBind() || (duxImageView = (DuxImageView) getQuery().find(R.id.nbg).viewNullable()) == null) {
            return;
        }
        ((C1399990mQU) this.b.getValue()).b.observe(getQContext().lifecycleOwner(), new C23550094n(new ALambdaS477S0200000_4(this, duxImageView, 107)));
        ((C1399990mQU) this.b.getValue()).c.observe(getQContext().lifecycleOwner(), new C23550094n(new ALambdaS477S0200000_4(this, duxImageView, 108)));
        ((C1389190m94) this.a.getValue()).p.observe(getQContext().lifecycleOwner(), new C23550094n(new ALambdaS477S0200000_4(this, duxImageView, 109)));
        final View view = (View) duxImageView.getParent();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04E6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(duxImageView, rect);
                    int dpInt = UtilityKotlinExtentionsKt.getDpInt(4);
                    rect.left -= dpInt;
                    rect.top -= dpInt;
                    rect.bottom += dpInt;
                    view.setTouchDelegate(new TouchDelegate(rect, duxImageView));
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 325));
    }

    public static final void LLJJL(PlayIconPresenter playIconPresenter, DuxImageView duxImageView, int i, boolean z) {
        int i2;
        Drawable drawable = ContextCompat.getDrawable(playIconPresenter.getQContext().context(), i);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            Context context = playIconPresenter.getQContext().context();
            if (z) {
                i2 = R.color.TextPrimary;
            } else {
                i2 = R.color.__res_0x7f060187;
            }
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
            duxImageView.setImageDrawable(drawableMutate);
        }
    }
}
