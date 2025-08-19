package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C0HDD;
import X.C1655810t56;
import X.C1672530tW4;
import X.InterfaceC21593319Vw;
import Y.ACListenerS42S0100000_4;
import Y.ACallableS431S0100000_44;
import Y.AObserverS272S0100000_44;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomPushGuidePresenter extends FeedKtAsyncPresenter {
    public ValueAnimator r;
    public boolean s;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(112));

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f10026t = new CompositeDisposable();

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
    }

    public final InterfaceC21593319Vw LJJJJLI() {
        return (InterfaceC21593319Vw) this.q.getValue();
    }

    public final void LJJJJLL() {
        getQuery().LJIIJ(R.id.wc8).LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        LJJJJLI().LJIIJ();
        this.f10026t.dispose();
        LJJJJLI().dispose();
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        this.f10026t.dispose();
        LJJJJLI().dispose();
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            if (!LJJJJLI().LIZ(awemeLJJIJLIJ)) {
                LJJJJLL();
            } else {
                if (LJJJJLI().getVisibleType() != 1 || this.s) {
                    return;
                }
                getQuery().LJJ(new ALambdaS835S0100000_4(this, 275));
                LJJJJLI().LJII();
                LJJJJZ(LJJJJLI().LIZJ());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJIZL(int i) {
        if (C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
            LJJJJLL();
            LJJJJLI().LJIIIZ();
            LJJJJLI().LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QLiveData<C1672530tW4> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1655810t56 c1655810t56 = (C1655810t56) getQContext().asyncVmOfFragment(C1655810t56.class, fragment);
        if (c1655810t56 != null && (qLiveData = c1655810t56.e) != null) {
            qLiveData.observe(fragment, new AObserverS272S0100000_44(this, 21));
        }
    }

    public final void LJJJJZ(IPushPermissionGuideData iPushPermissionGuideData) {
        if (iPushPermissionGuideData == null) {
            return;
        }
        String title = iPushPermissionGuideData.getTitle();
        getQuery().LJIIJ(R.id.wc8).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id._22g_res_0x7f0abc88).LJJIJLIJ(0);
        if (title.length() > 0) {
            getQuery().LJIIJ(R.id._22g_res_0x7f0abc88).LJJIII(title);
        }
        String positiveBtnText = iPushPermissionGuideData.getPositiveBtnText();
        if (positiveBtnText != null) {
            getQuery().LJIIJ(R.id._2tk_res_0x7f0abb21).LJJIJLIJ(0);
            getQuery().LJIIJ(R.id._2tk_res_0x7f0abb21).LJJIII(positiveBtnText);
        }
        LJJJJLI().LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String eventType;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable drawable = ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f082b27);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060095));
            getQuery().LJIIJ(R.id.nec).LJIILL(drawableMutate);
        }
        getQuery().LJIIJ(R.id.wc8).LJFF(new ACListenerS42S0100000_4(this, 283));
        getQuery().LJIIJ(R.id.iv_close).LJFF(new ACListenerS42S0100000_4(this, 285));
        getQuery().LJIIJ(R.id.wc8).LJJIJIL().getLayoutParams().height = 0;
        InterfaceC21593319Vw interfaceC21593319VwLJJJJLI = LJJJJLI();
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        interfaceC21593319VwLJJJJLI.setEnterFrom(eventType);
        int visibleType = LJJJJLI().getVisibleType();
        if (visibleType != 0) {
            if (visibleType != 1) {
                LJJJJLL();
                return;
            } else {
                getQuery().LJIIJ(R.id.wc8).LJJIJIL().getLayoutParams().height = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 40.0f);
                LJJJJZ(LJJJJLI().LIZJ());
                return;
            }
        }
        Task.call(new ACallableS431S0100000_44(this, 6), Task.UI_THREAD_EXECUTOR);
    }
}
