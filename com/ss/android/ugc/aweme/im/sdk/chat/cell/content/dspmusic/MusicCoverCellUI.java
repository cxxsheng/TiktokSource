package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C05I4;
import X.C1746200vQt;
import X.C2234501CQz;
import X.C555440Ljf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicCoverCellUI extends AbsCellUI<MusicCoverCellState> {
    public RemoteImageView coverView;
    public boolean showIng;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.rqz;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d171b, itemView, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.RemoteImageView");
        RemoteImageView remoteImageView = (RemoteImageView) viewLIZIZ;
        this.coverView = remoteImageView;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverView");
            return null;
        }
        return remoteImageView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((MusicCoverCellState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(MusicCoverCellState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow() == this.showIng) {
            return;
        }
        this.showIng = state.getShow();
        RemoteImageView remoteImageView = null;
        if (state.getShow()) {
            RemoteImageView remoteImageView2 = this.coverView;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverView");
                remoteImageView2 = null;
            }
            ViewExtensionKt.LJI(remoteImageView2);
            C1746200vQt preLoadPicData = state.getPreLoadPicData();
            if (preLoadPicData != null) {
                RemoteImageView remoteImageView3 = this.coverView;
                if (remoteImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverView");
                    remoteImageView3 = null;
                }
                ImFrescoHelper.LJIIIZ(preLoadPicData, remoteImageView3, null, null, null, false);
                return;
            }
            RemoteImageView remoteImageView4 = this.coverView;
            if (remoteImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverView");
            } else {
                remoteImageView = remoteImageView4;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.setUrlModel(state.getCoverModel());
            c555440Ljf.LIZ("cause_MusicCoverCellHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        RemoteImageView remoteImageView5 = this.coverView;
        if (remoteImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverView");
        } else {
            remoteImageView = remoteImageView5;
        }
        ViewExtensionKt.LJFF(remoteImageView);
    }
}
