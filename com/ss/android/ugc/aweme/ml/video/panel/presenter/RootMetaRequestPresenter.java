package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C0XIK;
import X.C1694080u4p;
import X.C2384121IEl;
import X.C850500XHx;
import Y.AObjectS158S0100000_20;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.ugc.aweme.ContentChargeStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes14.dex */
public final class RootMetaRequestPresenter extends QFragmentPresenter {
    public final Lazy a;
    public EpisodePanelEnterParams b;
    public final AObjectS158S0100000_20 c;

    public final C850500XHx LLJJL() {
        return (C850500XHx) this.a.getValue();
    }

    public final void LLJL() {
        boolean z;
        String str;
        ContentChargeStruct contentChargeStruct;
        EpisodePanelEnterParams episodePanelEnterParams = this.b;
        if (episodePanelEnterParams == null) {
            return;
        }
        MetaInfo2 metaInfo2HQ0 = C0XIK.LIZ(getQContext().activity()).HQ0(episodePanelEnterParams.b);
        if (metaInfo2HQ0 != null) {
            C2384121IEl albumInfo = metaInfo2HQ0.getAlbumInfo();
            if (albumInfo != null && (contentChargeStruct = albumInfo.LJJIZ) != null) {
                z = contentChargeStruct.hasPaid;
            } else {
                z = false;
            }
            C1694080u4p c1694080u4p = C1694080u4p.LIZIZ;
            C2384121IEl albumInfo2 = metaInfo2HQ0.getAlbumInfo();
            if (albumInfo2 != null) {
                str = albumInfo2.LIZ;
            } else {
                str = null;
            }
            boolean zLIZJ = c1694080u4p.LIZJ(str);
            if (z || !zLIZJ) {
                LLJJL().e.postValue(metaInfo2HQ0);
                return;
            }
        }
        LLJJL().d.postValue(0);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(getQContext().lifecycleOwner()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RootMetaRequestPresenter$requestMeta$1(episodePanelEnterParams, this, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootMetaRequestPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 531));
        this.c = new AObjectS158S0100000_20(this, 68);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (!hasBind() && (qModel instanceof EpisodePanelEnterParams)) {
            this.b = (EpisodePanelEnterParams) qModel;
            LLJJL().c.observe(getQContext().lifecycleOwner(), this.c);
            LLJL();
        }
    }
}
