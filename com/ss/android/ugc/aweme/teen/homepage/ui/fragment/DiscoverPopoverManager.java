package com.ss.android.ugc.aweme.teen.homepage.ui.fragment;

import X.AbstractC1306500jzh;
import X.AbstractC1307960k23;
import X.C1305440jxz;
import X.C1305620jyH;
import X.C1307530k1M;
import X.C1308140k2L;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.utils.TeenPopoverConfigure;
import com.ss.android.ugc.aweme.teen.base.utils.TeenPopoverHelper;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.MainBottomTabView;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DiscoverPopoverManager {
    public final MainBottomTabView LIZ;
    public final Fragment LIZIZ;
    public C1308140k2L LIZJ;
    public TeenPopoverHelper LIZLLL;
    public boolean LJ;
    public Disposable LJFF;
    public final C1305440jxz LJI;

    public static String LIZIZ() {
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        if (c1305620jyH.hasLogin()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new_guide_show_key_");
            sb.append(c1305620jyH.getCurUserId());
            return StringBuilderCache.release(sb);
        }
        return "new_guide_show_key";
    }

    public final void LIZ(boolean z) {
        C1308140k2L c1308140k2L = this.LIZJ;
        if (c1308140k2L != null && c1308140k2L.d) {
            c1308140k2L.Yk1();
            MainBottomTabView mainBottomTabView = this.LIZ;
            mainBottomTabView.getClass();
            AbstractC1306500jzh abstractC1306500jzhLIZ = mainBottomTabView.LIZ("TEEN_TAB_DISCOVER");
            if (abstractC1306500jzhLIZ != null) {
                abstractC1306500jzhLIZ.LIZ();
            }
            C1307530k1M c1307530k1M = (C1307530k1M) this.LIZ.LIZ("TEEN_TAB_DISCOVER");
            if (c1307530k1M != null) {
                c1307530k1M.LJIIIIZZ();
            }
        } else if (z && c1308140k2L != null) {
            c1308140k2L.Yk1();
        }
        TeenPopoverHelper teenPopoverHelper = this.LIZLLL;
        if (teenPopoverHelper != null) {
            TeenPopoverHelper.dismiss$default(teenPopoverHelper, false, 1, null);
        }
    }

    public final void LIZJ(String str) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int top;
        if (!(!Intrinsics.areEqual(this.LIZ.getCurrentTab(), "TEEN_TAB_DISCOVER"))) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ.getMTabRootView(), 1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id._0we_res_0x7f0aaefe);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZIZ.getActivity(), 4.0f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop();
        } else {
            top = 0;
        }
        int i = iDip2Px + top;
        TeenPopoverConfigure.Builder builder = new TeenPopoverConfigure.Builder();
        builder.LIZ = this.LIZIZ.getActivity();
        builder.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (str == null) {
            str = "";
        }
        builder.LJI = str;
        builder.LIZJ = 48;
        builder.LJ = -i;
        builder.LJIIJJI = new ALambdaS859S0100000_28(this, 821);
        TeenPopoverHelper teenPopoverHelper = new TeenPopoverHelper(new TeenPopoverConfigure(builder), 600);
        teenPopoverHelper.LIZ(1000L);
        this.LIZLLL = teenPopoverHelper;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0jxz] */
    public DiscoverPopoverManager(MainBottomTabView mainBottomTabView, TeenMainPageFragment fragment) {
        Intrinsics.checkNotNullParameter(mainBottomTabView, "mainBottomTabView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = mainBottomTabView;
        this.LIZIZ = fragment;
        this.LJI = new AbstractC1307960k23() { // from class: X.0jxz
            @Override // X.AbstractC1307960k23
            public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
                Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
                Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
                if (oldUserSelf.getAge() != newUserSelf.getAge() && newUserSelf.getAge() >= 0) {
                    this.LIZ.LJ = true;
                }
            }
        };
    }
}
