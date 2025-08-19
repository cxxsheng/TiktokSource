package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.exview.ImImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharedAlbumLabelCellUI extends AbsCellUI<SharedAlbumLabelState> {
    public ImImageView icon;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.x67;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ImImageView imImageView = new ImImageView(context);
        imImageView.setImageResource(R.drawable.im_ic_shared_album_tag);
        this.icon = imImageView;
        return imImageView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SharedAlbumLabelState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SharedAlbumLabelState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        ImImageView imImageView = this.icon;
        if (imImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            imImageView = null;
        }
        ViewExtentionKt.LIZIZ(imImageView, state.getShow());
    }
}
