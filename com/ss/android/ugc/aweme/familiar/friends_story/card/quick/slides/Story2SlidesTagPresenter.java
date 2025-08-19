package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides;

import X.AbstractC1078480e3v;
import X.C1078470e3u;
import X.C1665740tL7;
import X.C21629519e6;
import X.C863803Iz;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2SlidesTagPresenter extends AbstractC1078480e3v {
    public DuxImageView n;
    public DuxTextView o;

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y9g);
        this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y9h);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1665740tL7 c1665740tL7 = (C1665740tL7) ViewModelProviders.of(fragment).get(C1665740tL7.class);
        if (c1665740tL7 != null && (mutableLiveData = c1665740tL7.f3601m) != null) {
            mutableLiveData.observe(fragment, new C863803Iz(new ALambdaS885S0100000_1(this, 113)));
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        List<ImageUrlStruct> list;
        super.T(c1078470e3u);
        if (C21629519e6.LJJJJI(this.j)) {
            View view = this.e;
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
            int iLJJLIL = PhotosService.LIZIZ.LJJLIL(this.j);
            DuxImageView duxImageView = this.n;
            if (duxImageView != null) {
                duxImageView.setImageResource(iLJJLIL);
            }
            DuxTextView duxTextView = this.o;
            if (duxTextView != null) {
                Context context = getQContext().context();
                Object[] objArr = new Object[2];
                int size = 0;
                objArr[0] = ProfileManager.VERSION;
                Aweme aweme = this.j;
                if (aweme != null && (list = aweme.images) != null) {
                    size = list.size();
                }
                objArr[1] = String.valueOf(size);
                duxTextView.setText(context.getString(R.string.__res_0x7f118689, objArr));
                return;
            }
            return;
        }
        View view2 = this.e;
        if (view2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(view2);
    }
}
