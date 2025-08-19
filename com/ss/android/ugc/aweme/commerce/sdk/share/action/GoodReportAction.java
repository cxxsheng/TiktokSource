package com.ss.android.ugc.aweme.commerce.sdk.share.action;

import X.C0M60;
import X.C1027220cjF;
import X.C1440650nU4;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GoodReportAction implements SheetAction {
    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f080ec6;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "report_good";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f113792;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f080ec6;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(final Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DmtToast.makeNegativeToast(context, R.string.network_unavailable).show();
            return;
        }
        final String string = sharePackage.getExtras().getString("enter_from");
        final String string2 = sharePackage.getExtras().getString("enter_method");
        long j = sharePackage.getExtras().getLong("promotion_source");
        final String string3 = sharePackage.getExtras().getString("aweme_id");
        final String string4 = sharePackage.getExtras().getString("promotion_id");
        final String string5 = sharePackage.getExtras().getString("author_id");
        final String string6 = sharePackage.getExtras().getString("sec_author_id");
        C1027220cjF.LIZIZ().checkLawHint(context, j, new Function2<Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.share.action.GoodReportAction.execute.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                boolean zBooleanValue = bool.booleanValue();
                bool2.booleanValue();
                if (zBooleanValue) {
                    C1440650nU4 c1440650nU4 = new C1440650nU4(SharePrefCache.inst().getPreviewGoodReport().getCache());
                    String str = string3;
                    String str2 = string4;
                    String str3 = string5;
                    String str4 = string6;
                    String str5 = string;
                    String str6 = string2;
                    if (str == null) {
                        str = "";
                    }
                    c1440650nU4.LIZLLL("awemeId", str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    c1440650nU4.LIZLLL("promotionId", str2);
                    if (str3 == null) {
                        str3 = "";
                    }
                    c1440650nU4.LIZLLL("authorId", str3);
                    if (str4 == null) {
                        str4 = "";
                    }
                    c1440650nU4.LIZLLL("secAuthorId", str4);
                    c1440650nU4.LIZLLL("enterFrom", str5);
                    c1440650nU4.LIZLLL("enterMethod", str6);
                    SmartRouter.buildRoute(context, c1440650nU4.LJ()).open();
                }
                return Unit.INSTANCE;
            }
        });
    }
}
