package com.ss.android.ugc.aweme.discover.mixfeed.components.video.photo;

import X.AbstractC870630Xys;
import X.C21629519e6;
import X.C866630XsQ;
import X.C866660XsT;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PhotoAlbumTagPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public final Lazy e;
    public final AObjectS159S0100000_21 f;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Integer> qArchLiveData;
        super.onUnBind();
        View view = (View) this.e.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        C866630XsQ c866630XsQ = (C866630XsQ) this.d.getValue();
        if (c866630XsQ != null && (qArchLiveData = c866630XsQ.b) != null) {
            qArchLiveData.removeObserver(this.f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoAlbumTagPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 345));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 344));
        this.f = new AObjectS159S0100000_21(this, 177);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT c866660XsT) {
        List<ImageUrlStruct> list;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        List<ImageUrlStruct> list2;
        QArchLiveData<Integer> qArchLiveData;
        C866660XsT moduleModel = c866660XsT;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C866630XsQ c866630XsQ = (C866630XsQ) this.d.getValue();
        if (c866630XsQ != null && (qArchLiveData = c866630XsQ.b) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), this.f);
        }
        Aweme aweme = moduleModel.a;
        if (C21629519e6.LJJJIL(aweme)) {
            int size = 0;
            if (aweme != null && (list = aweme.images) != null && list.size() > 0) {
                PhotosService photosService = PhotosService.LIZIZ;
                View view = (View) this.e.getValue();
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xdu);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                photosService.LJJIJL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aweme);
                View view2 = (View) this.e.getValue();
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = (View) this.e.getValue();
                if (view3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.xdw)) != null) {
                    Context context = getQContext().context();
                    Object[] objArr = new Object[2];
                    objArr[0] = ProfileManager.VERSION;
                    if (aweme != null && (list2 = aweme.images) != null) {
                        size = list2.size();
                    }
                    objArr[1] = String.valueOf(size);
                    textView.setText(context.getString(R.string.__res_0x7f117959, objArr));
                }
            }
        }
    }
}
