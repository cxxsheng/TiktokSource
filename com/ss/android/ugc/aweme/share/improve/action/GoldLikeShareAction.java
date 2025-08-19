package com.ss.android.ugc.aweme.share.improve.action;

import X.C0M60;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GoldLikeShareAction implements SheetAction {
    public final Aweme a;
    public Disposable b;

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
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.goldLike.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        IGoldLikeInteraction.GoldLikeGiftType coinsLikeGiftType = GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(this.a);
        if (coinsLikeGiftType == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_LOOK) {
            return R.string.__res_0x7f1180de;
        }
        if (coinsLikeGiftType == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_FLOWER) {
            return R.string.__res_0x7f1180dd;
        }
        return R.string.__res_0x7f1180dc;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(this.a) == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT) {
            if (TiktokSkinHelper.isNightMode()) {
                return R.drawable.__res_0x7f083363;
            }
            return R.drawable.__res_0x7f083362;
        }
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f0830c0;
        }
        return R.drawable.__res_0x7f0830bf;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    public GoldLikeShareAction(Aweme aweme) {
        this.a = aweme;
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
    public final void execute(Context context, SharePackage sharePackage) {
        String authorUid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (iGoldLikeInteractionLIZ != null) {
            iGoldLikeInteractionLIZ.sendGoldLike(this.a, "share_borad", 1, new ALambdaS930S0100000_46(this, 746), null);
            Aweme aweme = this.a;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            iGoldLikeInteractionLIZ.goldCoinsLikeClickEvent(authorUid, this.a, "share_borad");
        }
    }
}
