package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum;

import X.AbstractC1671740tUn;
import X.C556930Lm4;
import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.sdk.group.sharedalbum.SharedAlbumMediaBanStatusView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharedAlbumInvalidViewHolder extends AbstractC1671740tUn {
    public final Lazy c;

    @Override // X.AbstractC1671740tUn
    public final void LIZ(C556930Lm4 media) {
        Intrinsics.checkNotNullParameter(media, "media");
    }

    @Override // X.AbstractC1671740tUn
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d17e4;
    }

    @Override // X.AbstractC1671740tUn
    public final void LIZJ() {
        SharedAlbumMediaBanStatusView sharedAlbumMediaBanStatusView = (SharedAlbumMediaBanStatusView) this.c.getValue();
        if (sharedAlbumMediaBanStatusView != null) {
            sharedAlbumMediaBanStatusView.setRadius(0);
            sharedAlbumMediaBanStatusView.setBackgroundColor(sharedAlbumMediaBanStatusView.a);
            DuxTextView duxTextView = sharedAlbumMediaBanStatusView.c;
            if (duxTextView != null) {
                duxTextView.setTextColor(sharedAlbumMediaBanStatusView.b);
            }
            sharedAlbumMediaBanStatusView.setTextSize(18.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumInvalidViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 570));
    }
}
