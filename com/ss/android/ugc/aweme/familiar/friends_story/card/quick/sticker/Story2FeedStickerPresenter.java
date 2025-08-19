package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.sticker;

import X.AbstractC1078480e3v;
import X.AbstractC1665450tKe;
import X.C1078470e3u;
import X.C1665280tKN;
import X.C1665380tKX;
import X.C1668510tPa;
import X.C1972707hK;
import X.C987103mk;
import X.InterfaceC1665460tKf;
import X.InterfaceC987503mo;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.widget.InteractStickerWidget;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class Story2FeedStickerPresenter extends AbstractC1078480e3v implements InterfaceC1665460tKf {
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 759));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 760));
    public C1668510tPa p;
    public FrameLayout q;

    @Override // X.InterfaceC1665460tKf
    public final Function1<InteractStickerStruct, Boolean> getInteractStickerFilter() {
        return null;
    }

    public final FeedInteractStickerManager Y() {
        return (FeedInteractStickerManager) this.n.getValue();
    }

    @Override // X.InterfaceC1665460tKf
    public final AbstractC1665450tKe LLJJJIL() {
        InteractStickerWidget interactStickerWidgetLIZLLL = InteractStickerServiceImpl.LJII().LIZLLL();
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((WidgetManager) value).load(R.id.l3o, interactStickerWidgetLIZLLL);
        return interactStickerWidgetLIZLLL;
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pr2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0ff_res_0x7f0aac3f);
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        Y().LJIIJJI(this.j);
        Y().LIZJ();
        Y().LJIIJJI(this.j);
        Y().LIZ();
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        QArchLiveData<Pair<Integer, Integer>> qArchLiveDataQG;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.p = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (qArchLiveDataQG = interfaceC987503mo.QG()) != null) {
            qArchLiveDataQG.observe(fragment, new C987103mk(new ALambdaS885S0100000_1(this, 114)), true);
        }
        C1668510tPa c1668510tPa = this.p;
        if (c1668510tPa != null && (mutableLiveData2 = c1668510tPa.F) != null) {
            mutableLiveData2.observe(fragment, new C987103mk(new ALambdaS917S0100000_33(this, 230)));
        }
        C1668510tPa c1668510tPa2 = this.p;
        if (c1668510tPa2 != null && (mutableLiveData = c1668510tPa2.u) != null) {
            mutableLiveData.observe(fragment, new C987103mk(new ALambdaS917S0100000_33(this, 231)));
        }
    }

    public final void X(int i, int i2, int i3, int i4, Aweme aweme) {
        String str;
        if (aweme == null) {
            return;
        }
        C1665280tKN c1665280tKN = new C1665280tKN();
        c1665280tKN.LIZIZ = aweme.getAuthorUid();
        c1665280tKN.LIZ = this.h;
        c1665280tKN.LIZJ = aweme.getAid();
        c1665280tKN.LIZLLL = C1972707hK.LIZ.LIZIZ(aweme.getRequestId());
        Y().LJIIJJI(aweme);
        if (i > 0 && i2 > 0) {
            Y().LIZLLL = new C1665380tKX(i, i2, i3, i4);
        }
        Y().LJ = c1665280tKN;
        Y().LJIIIIZZ = false;
        Y().LJIILL = InteractStickerParams.InteractSceneType.VIEW;
        FeedInteractStickerManager feedInteractStickerManagerY = Y();
        C1668510tPa c1668510tPa = this.p;
        if (c1668510tPa == null || (str = c1668510tPa.E) == null) {
            str = "";
        }
        feedInteractStickerManagerY.getClass();
        feedInteractStickerManagerY.LJIILLIIL = str;
        Y().LIZIZ();
    }
}
