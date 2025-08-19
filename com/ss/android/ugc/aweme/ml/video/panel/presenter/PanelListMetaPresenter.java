package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C0XIK;
import X.C850300XHd;
import X.C850500XHx;
import Y.AObserverS250S0100000_20;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes14.dex */
public final class PanelListMetaPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;
    public AlbumQModel c;

    public final C850300XHd LLJJL() {
        return (C850300XHd) this.a.getValue();
    }

    public final void LLJL() {
        AlbumQModel albumQModel = this.c;
        if (albumQModel == null) {
            return;
        }
        MetaInfo2 metaInfo2HQ0 = C0XIK.LIZ(getQContext().activity()).HQ0(albumQModel.b);
        if (metaInfo2HQ0 != null) {
            LLJJL().d.postValue(metaInfo2HQ0);
            ((C850500XHx) this.b.getValue()).j.postValue(metaInfo2HQ0);
        } else {
            LLJJL().c.postValue(0);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(getQContext().lifecycleOwner()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PanelListMetaPresenter$requestMeta$1(albumQModel, this, null), 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelListMetaPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 524));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 525));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (!hasBind() && (qModel instanceof AlbumQModel)) {
            this.c = (AlbumQModel) qModel;
            LLJJL().b.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this, 28));
            LLJL();
            ((C850500XHx) this.b.getValue()).k.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this, 29));
        }
    }
}
