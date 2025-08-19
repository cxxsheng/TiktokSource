package com.ss.android.ugc.aweme.poi.couponshare;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewPriority;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes18.dex */
public final class SharePanelBottomOfTitleView implements ISharePanelBottomOfTitleViewService {
    public static volatile SharePanelBottomOfTitleView LIZ;

    public static SharePanelBottomOfTitleView LIZIZ() {
        if (LIZ == null) {
            synchronized (SharePanelBottomOfTitleView.class) {
                if (LIZ == null) {
                    LIZ = new SharePanelBottomOfTitleView();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final SharePanelBottomOfTitleViewPriority getPriority() {
        return SharePanelBottomOfTitleViewPriority.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final SharePanelBottomOfTitleViewTag getTag() {
        return SharePanelBottomOfTitleViewTag.LIFE_SERVICE;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final View LIZ(SharePackage sharePackage, Context context, Dialog dialog) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FrameLayout frameLayout = new FrameLayout(context);
        String string = sharePackage.getExtras().getString("extra_data");
        if (string == null) {
            return null;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new SharePanelBottomOfTitleView$getView$1(string, new LifeServiceShareTemplateView(context, null, 0), sharePackage, frameLayout, null), 2, null);
        return frameLayout;
    }
}
