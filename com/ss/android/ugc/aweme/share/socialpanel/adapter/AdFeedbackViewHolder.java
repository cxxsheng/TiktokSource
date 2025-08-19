package com.ss.android.ugc.aweme.share.socialpanel.adapter;

import X.C197V;
import X.C215293197g;
import X.InterfaceC1083820eCX;
import X.InterfaceC1092580eQf;
import X.InterfaceC848470XAc;
import Y.ACallableS411S0100000_24;
import Y.AContinuationS60S0110000_24;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdFeedbackManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.socialpanel.adapter.AdFeedbackViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFeedbackViewHolder extends RecyclerView.ViewHolder {
    public final Aweme a;
    public final ActionsManager b;
    public final Lazy c;
    public final InterfaceC1092580eQf d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFeedbackViewHolder(ViewGroup parent, InterfaceC1083820eCX interfaceC1083820eCX, Aweme aweme, ActionsManager actionsManager) {
        String str;
        AwemeRawAd awemeRawAdLIZIZ;
        User author;
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3394, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = aweme;
        this.b = actionsManager;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 711));
        this.c = lazy;
        if (interfaceC1083820eCX != null) {
            if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive()) {
                str = "aweme_webcast";
            } else {
                str = "aweme_video";
            }
            View view = interfaceC1083820eCX.getView();
            ViewStub viewStub = (ViewStub) lazy.getValue();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            AdFeedbackManager adFeedbackManagerLIZIZ = C215293197g.LIZIZ.LJIILLIIL().LIZIZ(new C197V(view, viewStub, awemeRawAdLIZIZ, str));
            this.d = adFeedbackManagerLIZIZ;
            if (adFeedbackManagerLIZIZ != null) {
                String str2 = actionsManager != null ? actionsManager.e : null;
                if (!Intrinsics.areEqual(str2, "click_share_button") && !Intrinsics.areEqual(str2, "normal_share")) {
                    if (str2 == null) {
                        str2 = "";
                    }
                } else {
                    str2 = "more_button";
                }
                adFeedbackManagerLIZIZ.LJIIJJI(str2);
                adFeedbackManagerLIZIZ.V(new InterfaceC848470XAc() { // from class: X.0eQO
                    @Override // X.InterfaceC848470XAc
                    public final void LIZIZ() {
                        ActionsManager actionsManager2 = this.LIZ.b;
                        if (actionsManager2 != null) {
                            actionsManager2.LJJJJI();
                        }
                    }

                    @Override // X.InterfaceC848470XAc
                    public final void LIZ(boolean z) {
                        ActionsManager actionsManager2 = this.LIZ.b;
                        if (actionsManager2 != null) {
                            actionsManager2.LJJJJI();
                        }
                        AdFeedbackViewHolder adFeedbackViewHolder = this.LIZ;
                        if (adFeedbackViewHolder.d != null) {
                            Task.callInBackground(new ACallableS411S0100000_24(adFeedbackViewHolder, 23)).continueWith(new AContinuationS60S0110000_24(adFeedbackViewHolder, z, 1), Task.UI_THREAD_EXECUTOR);
                        }
                    }
                });
                adFeedbackManagerLIZIZ.LLJI();
            }
        }
    }
}
