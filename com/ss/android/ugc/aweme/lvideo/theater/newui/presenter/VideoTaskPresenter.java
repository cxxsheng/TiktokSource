package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import X.C09HI;
import X.InterfaceC880270YYk;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.ab.VideoTaskFlowerAB;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.lvideo.videotask.flower.VideoTaskFlowerImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class VideoTaskPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        ((InterfaceC880270YYk) this.b.getValue()).gD();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTaskPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 566));
        this.b = LVTServiceImpl.LJJI().LJIIZILJ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        Intent intent;
        Uri data;
        InterfaceC880270YYk interfaceC880270YYk = (InterfaceC880270YYk) this.b.getValue();
        Pair[] pairArr = new Pair[3];
        String str = ((C09HI) this.a.getValue()).g;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str);
        String str3 = ((C09HI) this.a.getValue()).h;
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("previous_page", str2);
        pairArr[2] = TuplesKt.to("is_landscape_status", "0");
        interfaceC880270YYk.f00(MapsKt__MapsKt.mapOf(pairArr));
        FragmentActivity activity = getFragment().getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (data = intent.getData()) != null && data.toString() != null) {
            VideoTaskFlowerImpl.LIZIZ.getClass();
            Lazy lazy = VideoTaskFlowerAB.LIZ;
        }
        ((InterfaceC880270YYk) this.b.getValue()).vT();
    }
}
