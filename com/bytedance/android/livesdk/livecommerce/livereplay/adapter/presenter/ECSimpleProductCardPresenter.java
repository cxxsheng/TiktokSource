package com.bytedance.android.livesdk.livecommerce.livereplay.adapter.presenter;

import X.C0E5M;
import X.C0OEQ;
import X.C0OHM;
import X.C1879040yt9;
import X.C1886380z4z;
import X.C2330211G3c;
import X.C321390Cc2;
import X.C620830OGo;
import X.C620920OGx;
import X.InterfaceC338530D8u;
import android.graphics.Rect;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.widget.ECPromotionImageView;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.facebook.common.util.UriUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECSimpleProductCardPresenter extends QPresenter implements ViewTreeObserver.OnPreDrawListener {
    public final String a;
    public final ViewModelProvider.Factory b;
    public C620830OGo c;
    public final Rect d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.c = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getQuery().view().getViewTreeObserver(), this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C620830OGo c620830OGo;
        AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModelLIZ;
        if (getQuery().view().getGlobalVisibleRect(this.d) && getQuery().view().isShown() && (c620830OGo = this.c) != null && (absECScrollProductCardBaseVideModelLIZ = C0OEQ.LIZ(getQContext(), this.a, this.b)) != null) {
            C2330211G3c.LIZLLL(absECScrollProductCardBaseVideModelLIZ, new C0OHM(c620830OGo, getView()));
        }
        if (C620920OGx.LIZIZ) {
            C620920OGx.LIZIZ = false;
            C0E5M c0e5m = C0E5M.LIZ;
            InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(C620920OGx.LIZ);
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.LIZ("render_end");
            }
            InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(C620920OGx.LIZ);
            if (interfaceC338530D8u2 != null) {
                interfaceC338530D8u2.report();
            }
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C620830OGo c620830OGo;
        TextView textView;
        C620830OGo c620830OGo2 = null;
        if (qModel instanceof C620830OGo) {
            c620830OGo2 = (C620830OGo) qModel;
        }
        this.c = c620830OGo2;
        if (qModel == null) {
            ECPromotionImageView eCPromotionImageView = (ECPromotionImageView) getQuery().find(R.id.te2).view();
            eCPromotionImageView.setForceRadius(10);
            eCPromotionImageView.setCallerContext(new C1886380z4z("ec_live", "ec_live_replay_simple_product_image"));
            ECUIPromotion eCUIPromotion = new ECUIPromotion();
            UriUtil.getUriForResourceId(R.drawable.__res_0x7f081a39).toString();
            ECLiveImageUtils.loadIronImageWithStatus(eCPromotionImageView, eCUIPromotion, 1, false, false, 0);
            ECLiveImageUtils.loadIronBorderImage(eCPromotionImageView, UriUtil.getUriForResourceId(R.drawable.__res_0x7f0818d2).toString());
            return;
        }
        if (!(qModel instanceof C620830OGo) || (c620830OGo = (C620830OGo) qModel) == null || c620830OGo.a == null) {
            return;
        }
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            eCLocalService.injectUIInfo(getQuery().view(), c620830OGo);
        }
        ECPromotionImageView eCPromotionImageView2 = (ECPromotionImageView) getQuery().find(R.id.te2).view();
        eCPromotionImageView2.setForceRadius(10);
        eCPromotionImageView2.setCallerContext(new C1886380z4z("ec_live", "ec_live_replay_simple_product_image"));
        ECUIPromotion eCUIPromotion2 = c620830OGo.a;
        ECLiveImageUtils.loadIronImageWithStatus(eCPromotionImageView2, eCUIPromotion2, eCUIPromotion2.getStatus(), false, false, 0);
        ECLiveImageUtils.loadIronBorderImage(eCPromotionImageView2, c620830OGo.a.getBorderImageUrl());
        Query queryFind = getQuery().find(R.id.wqe);
        if (c620830OGo.l) {
            queryFind.visible();
            queryFind.text(String.valueOf(c620830OGo.a.getIronIndex()));
            if ((queryFind instanceof TextView) && (textView = (TextView) queryFind) != null) {
                C1879040yt9.LIZIZ(LivePhotoEditExperiments.DEFAULT, textView);
            }
        } else {
            queryFind.gone();
        }
        AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModelLIZ = C0OEQ.LIZ(getQContext(), this.a, this.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getQuery().view().getViewTreeObserver(), this);
        C321390Cc2.LIZ(getQuery(), new ALambdaS237S0300000_14(absECScrollProductCardBaseVideModelLIZ, c620830OGo, this, 9));
    }

    public ECSimpleProductCardPresenter(String enterFrom, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = enterFrom;
        this.b = factory;
        this.d = new Rect();
    }
}
