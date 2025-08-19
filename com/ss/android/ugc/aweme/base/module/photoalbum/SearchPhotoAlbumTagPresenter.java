package com.ss.android.ugc.aweme.base.module.photoalbum;

import X.C1167820gO1;
import X.C21629519e6;
import X.C860660Xin;
import Y.AObjectS141S0100000_1;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.photoalbum2.GeneralSearchSoAlbumExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbumTagPresenter extends SearchBasePresenter {
    public LinearLayout j;
    public TextView k;
    public int l;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 42));

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS141S0100000_1 f8628m = new AObjectS141S0100000_1(this, 13);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        String str;
        C860660Xin c860660Xin;
        QArchLiveData<Integer> qArchLiveData;
        super.X();
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            str = searchCardParams.q;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "dual") && (c860660Xin = (C860660Xin) this.i.getValue()) != null && (qArchLiveData = c860660Xin.c) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), this.f8628m);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        TextView textView;
        int size;
        int i;
        List<ImageUrlStruct> list;
        ViewGroup viewGroup;
        View viewInflate;
        Intrinsics.checkNotNullParameter(model, "model");
        if (Intrinsics.areEqual(model.q, "dual")) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (this.j == null) {
            if (GeneralSearchSoAlbumExp.LIZIZ(model)) {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.w3t);
                if (viewStub != null) {
                    viewStub.setLayoutInflater(new C1167820gO1(getQContext().context()));
                    viewStub.setLayoutResource(R.layout.__res_0x7f0d2fec);
                    viewInflate = viewStub.inflate();
                } else {
                    viewInflate = null;
                }
                if (viewInflate instanceof LinearLayout) {
                    this.j = (LinearLayout) viewInflate;
                } else {
                    Lazy lazy = SearchTool.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("photoAlbumTag not setup! view:");
                    sb.append(viewInflate);
                    SearchTool.LIZLLL(new Exception(StringBuilderCache.release(sb)));
                }
            } else {
                View viewW = SearchBasePresenter.W(R.layout.__res_0x7f0d2fec, getQContext().context());
                View viewFindViewByIdFromParent = getQuery().findViewByIdFromParent(R.id.lk0);
                if ((viewFindViewByIdFromParent instanceof ViewGroup) && (viewGroup = (ViewGroup) viewFindViewByIdFromParent) != null) {
                    viewGroup.addView(viewW);
                }
                this.j = (LinearLayout) getQuery().findViewByIdFromParent(R.id.w88);
            }
        }
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.xdw);
        } else {
            textView = null;
        }
        this.k = textView;
        if (C21629519e6.LJJJIL(getAweme())) {
            Aweme aweme = getAweme();
            if (aweme != null && (list = aweme.images) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            this.l = size;
            if (size <= 0) {
                return;
            }
            LinearLayout linearLayout2 = this.j;
            if (linearLayout2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.xdu);
            }
            if (PhotosService.LIZIZ.LJJIJL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, getAweme())) {
                i = 0;
            } else {
                i = 8;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
            }
            LinearLayout linearLayout3 = this.j;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setText(getQContext().context().getString(R.string.__res_0x7f117959, ProfileManager.VERSION, String.valueOf(this.l)));
            }
        }
    }
}
