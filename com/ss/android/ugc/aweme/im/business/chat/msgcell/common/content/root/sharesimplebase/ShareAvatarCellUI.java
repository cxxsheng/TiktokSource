package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase;

import X.C05I4;
import X.C0MFH;
import X.C555440Ljf;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareAvatarCellUI extends AbsCellUI<ShareAvatarState> {
    public RemoteImageView avatarView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.bd__res_0x7f0a0d89;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Function0<Unit> reportListener;
        super.onAttachedToWindow();
        ShareAvatarState mState = getMState();
        if (mState != null && (reportListener = mState.getReportListener()) != null) {
            reportListener.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.avatarView = remoteImageView;
        return remoteImageView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareAvatarState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareAvatarState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        RemoteImageView remoteImageView = null;
        if (state.getShow()) {
            RemoteImageView remoteImageView2 = this.avatarView;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                remoteImageView2 = null;
            }
            ViewExtensionKt.LJI(remoteImageView2);
            Integer placeholerImage = state.getPlaceholerImage();
            if (placeholerImage != null) {
                int iIntValue = placeholerImage.intValue();
                RemoteImageView remoteImageView3 = this.avatarView;
                if (remoteImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                    remoteImageView3 = null;
                }
                GenericDraweeHierarchy hierarchy = remoteImageView3.getHierarchy();
                if (hierarchy != null) {
                    hierarchy.setPlaceholderImage(iIntValue);
                }
            }
            RemoteImageView remoteImageView4 = this.avatarView;
            if (remoteImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            } else {
                remoteImageView = remoteImageView4;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ("cause_ShareAvatarBaseCellHolder");
            if (state.getAvatarUrlModel() != null) {
                c555440Ljf.LIZJ(state.getAvatarUrlModel());
            } else {
                c555440Ljf.LIZ.LIZLLL = state.getAvatarUrl();
            }
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        } else {
            RemoteImageView remoteImageView5 = this.avatarView;
            if (remoteImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            } else {
                remoteImageView = remoteImageView5;
            }
            ViewExtensionKt.LJFF(remoteImageView);
        }
        C0MFH contentClick = state.getContentClick();
        if (contentClick != null) {
            getMHolderContext().LIZLLL(contentClick);
        }
    }
}
