package com.ss.android.ugc.aweme.modules.topBar.more;

import X.C16EO;
import X.C21629419e5;
import X.C841600Wt9;
import X.InterfaceC2238708j8;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RelatedShareMoreModule extends LongPressPanelAbsModule implements InterfaceC2238708j8<C21629419e5> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RelatedShareMoreModule";
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return RelatedPriority.SHARE_MORE;
    }

    public final void LJJIL() {
        Aweme aweme = getAweme();
        if (aweme == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("event_type", LJIL().b);
        boolean z = false;
        bundle.putInt("page_type", 0);
        bundle.putString("enter_method", "click_share_button");
        bundle.putString("from", LJIL().b);
        bundle.putInt("share_aweme_dialog_style", 0);
        bundle.putString("from_page", LJIL().b);
        Fragment parentFragment = LJIJ().LIZJ().getParentFragment();
        if (parentFragment == null) {
            return;
        }
        ShareService shareService = ShareProxyService.shareService();
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        if (SharePrefCache.inst().getIsPrivateAvailable().getCache().booleanValue() && !PrivacyPermissionService.LIZIZ.LJJJIL(aweme) && aweme.getAuthor() != null && StringUtils.equal(AccountProxyService.userService().getCurUserId(), C16EO.LIZJ(aweme))) {
            z = true;
        }
        shareService.shareAweme(fragmentActivityLIZIZ, parentFragment, aweme, z, this, bundle);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        String string = context.getResources().getString(R.string.__res_0x7f11756d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelCommonItemViewLIZ.e2(string);
        longPressPanelCommonItemViewLIZ.setContentDescription(context.getResources().getString(R.string.__res_0x7f11756d));
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082c3f, false);
        longPressPanelCommonItemViewLIZ.H1();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 553));
        return longPressPanelCommonItemViewLIZ;
    }
}
