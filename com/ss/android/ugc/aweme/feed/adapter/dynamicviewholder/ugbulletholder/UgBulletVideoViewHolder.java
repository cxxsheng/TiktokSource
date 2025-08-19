package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.ugbulletholder;

import X.C1677200tdb;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UgBulletVideoViewHolder extends BulletVideoViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder
    public final BulletHolderContainerView LJLL() {
        Context context = this.I;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1677200tdb(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgBulletVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
