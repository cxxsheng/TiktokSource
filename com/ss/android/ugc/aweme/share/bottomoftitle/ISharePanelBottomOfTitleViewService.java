package com.ss.android.ugc.aweme.share.bottomoftitle;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewPriority;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;

/* loaded from: classes18.dex */
public interface ISharePanelBottomOfTitleViewService {
    View LIZ(SharePackage sharePackage, Context context, Dialog dialog);

    SharePanelBottomOfTitleViewPriority getPriority();

    SharePanelBottomOfTitleViewTag getTag();
}
