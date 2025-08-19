package com.bytedance.locallife.page.live.share;

import X.C16IY;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.service.LocalLifeService;
import com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewPriority;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareCouponBottomSharePanelWidget implements ISharePanelBottomOfTitleViewService {
    public static volatile ShareCouponBottomSharePanelWidget LIZ;

    public static ShareCouponBottomSharePanelWidget LIZIZ() {
        if (LIZ == null) {
            synchronized (ShareCouponBottomSharePanelWidget.class) {
                if (LIZ == null) {
                    LIZ = new ShareCouponBottomSharePanelWidget();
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
        return SharePanelBottomOfTitleViewTag.LIVE_LIFE_SERVICE;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final View LIZ(SharePackage sharePackage, Context context, Dialog dialog) {
        JSONObject jSONObjectOptJSONObject;
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Object obj = sharePackage.getExtras().get("share_info");
        String strOptString = null;
        if (obj != null && (obj instanceof String) && (str = (String) obj) != null) {
            strOptString = str;
        } else {
            Object obj2 = sharePackage.getExtras().get("custom_params");
            if (obj2 != null && (obj2 instanceof String) && ((CharSequence) obj2).length() > 0 && (jSONObjectOptJSONObject = new JSONObject((String) obj2).optJSONObject("local_life_params")) != null) {
                strOptString = jSONObjectOptJSONObject.optString("share_info");
            }
        }
        LocalLifeService.LIZIZ().LJIILIIL();
        return C16IY.LIZ.LJIL(context, strOptString, dialog);
    }
}
