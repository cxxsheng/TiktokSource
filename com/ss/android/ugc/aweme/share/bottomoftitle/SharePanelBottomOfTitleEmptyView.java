package com.ss.android.ugc.aweme.share.bottomoftitle;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewPriority;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SharePanelBottomOfTitleEmptyView implements ISharePanelBottomOfTitleViewService {
    public static volatile SharePanelBottomOfTitleEmptyView LIZ;

    public static SharePanelBottomOfTitleEmptyView LIZIZ() {
        if (LIZ == null) {
            synchronized (SharePanelBottomOfTitleEmptyView.class) {
                if (LIZ == null) {
                    LIZ = new SharePanelBottomOfTitleEmptyView();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final View LIZ(SharePackage sharePackage, Context context, Dialog dialog) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final SharePanelBottomOfTitleViewPriority getPriority() {
        return SharePanelBottomOfTitleViewPriority.MIN;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final SharePanelBottomOfTitleViewTag getTag() {
        return SharePanelBottomOfTitleViewTag.EMPTY;
    }
}
