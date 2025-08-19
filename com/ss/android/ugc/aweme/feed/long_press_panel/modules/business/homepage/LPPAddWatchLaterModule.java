package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C0VSS;
import X.C1090710eNe;
import X.C1090720eNf;
import X.C1450605fJ;
import X.C2199921Awd;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPIconOptimize;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPAddWatchLaterModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPAddWatchLaterModule$upsertWatchLater$1;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxWatchLaterIconOptExp;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes18.dex */
public final class LPPAddWatchLaterModule extends LongPressPanelAbsModule implements CoroutineScope {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_ADD_WATCH_LATER;
    public final CoroutineContext h = Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPAddWatchLaterModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String aid;
        String str = LJIL().b;
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        String str2 = "";
        if (aid == null) {
            aid = "";
        }
        Pair[] pairArr = new Pair[1];
        Aweme aweme2 = getAweme();
        if (aweme2 != null && aweme2.isCopyRightLongVideo()) {
            str2 = "long_video";
        }
        pairArr[0] = new Pair("ce_content_type", str2);
        C1450605fJ.LIZ(str, "long_press", aid, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) {
        String itemTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct == null || (itemTitle = lPPModuleItemStruct.getItemTitle()) == null) {
            itemTitle = "稍后再看";
        }
        c1090720eNfLIZ.L1(itemTitle);
        c1090720eNfLIZ.E1(R.drawable.__res_0x7f082e40);
        LJJIJIL(c1090720eNfLIZ, new ALambdaS908S0100000_24(this, 406));
        return c1090720eNfLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.b;
        C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
        boolean zLIZJ = c2199921Awd.LIZJ(getAweme());
        boolean z3 = true;
        if ((Intrinsics.areEqual(str, "general_search") || Intrinsics.areEqual(str, "search_result")) && (Intrinsics.areEqual("search_result_all_cover", params.i) || Intrinsics.areEqual("search_result_video_cover", params.i))) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(params.b, "watch_later_play") && !XrtcProxyServiceImpl.LJJIJ().LJIIJJI()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!SearchLongPressPanelExp.LIZ()) {
            if (!z2 || z) {
                z3 = false;
            }
            z2 = z3;
        }
        if (c2199921Awd.enable() && zLIZJ && z2) {
            return 0;
        }
        return 8;
    }

    public final void LJJIL(final View view) {
        final Aweme aweme = LJIL().getAweme();
        if (aweme == null) {
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
            String str = LJIL().b;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aweme.getAid());
            AccountProxyService.showLogin(fragmentActivityLIZIZ, str, "long_press", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0XD5
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    LPPAddWatchLaterModule lPPAddWatchLaterModule = this.a;
                    Aweme aweme2 = aweme;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    lPPAddWatchLaterModule.getClass();
                    BuildersKt__Builders_commonKt.launch$default(lPPAddWatchLaterModule, null, null, new LPPAddWatchLaterModule$upsertWatchLater$1(context, aweme2, lPPAddWatchLaterModule, null), 3, null);
                }
            });
            return;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new LPPAddWatchLaterModule$upsertWatchLater$1(context, aweme, this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.d2(R.string.__res_0x7f11199d);
        if (JxWatchLaterIconOptExp.LIZ() && !LJIL().LIZ()) {
            i = R.drawable.__res_0x7f0815eb;
        } else if (JxWatchLaterIconOptExp.LIZ() && LJIL().LIZ()) {
            i = R.drawable.__res_0x7f0815ec;
        } else if (LPPIconOptimize.LIZ() && !LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082e37;
        } else if (LPPIconOptimize.LIZ() && LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082e38;
        } else {
            i = R.drawable.__res_0x7f082e40;
        }
        longPressPanelCommonItemViewLIZ.T1(i, false);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJIL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 407));
        return longPressPanelCommonItemViewLIZ;
    }
}
