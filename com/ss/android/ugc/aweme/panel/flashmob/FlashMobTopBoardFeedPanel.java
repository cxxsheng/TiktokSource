package com.ss.android.ugc.aweme.panel.flashmob;

import O.O;
import X.AbstractC1338620kpV;
import X.C1024360ced;
import X.C418520GMl;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobTopBoardFeedPanel extends AbstractC1338620kpV {
    public final Lazy C3;
    public final Lazy G3;
    public int H3;
    public final FeedParam P2;
    public ViewGroup T2;
    public final Lazy V2;
    public final Lazy o3;

    @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8 A[Catch: Exception -> 0x00d6, TryCatch #0 {Exception -> 0x00d6, blocks: (B:4:0x0008, B:6:0x0011, B:8:0x0020, B:9:0x0032, B:11:0x003e, B:12:0x0056, B:14:0x005c, B:16:0x0062, B:17:0x0066, B:19:0x006c, B:21:0x0077, B:23:0x007b, B:25:0x0081, B:29:0x008a, B:31:0x008e, B:33:0x0092, B:35:0x0096, B:36:0x0098, B:38:0x009e, B:40:0x00a2, B:42:0x00a6, B:44:0x00b0, B:45:0x00b8, B:47:0x00c2, B:48:0x00c7), top: B:71:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B() {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.panel.flashmob.FlashMobTopBoardFeedPanel.B():void");
    }

    @Override // X.AbstractC1338620kpV
    public final void u(View view) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FlashMobFeedUtils.LIZ(context, getCurrentAweme(), this.P2, "flash_mob_topboard_feed", "flash_mob_topboard", null);
    }

    public FlashMobTopBoardFeedPanel(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.P2 = feedParam;
        this.V2 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 524));
        this.o3 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 525));
        this.C3 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 523));
        this.G3 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 526));
    }

    public final String A(String str) {
        try {
            String strReplaceAll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\r|\n").matcher(str).replaceAll("");
            Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
            return strReplaceAll;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pa.fla1.fla14", "remnelin1", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(C418520GMl.LIZIZ, O.C("[RecordFlashMobStickerScene.kt removeBlankChar] crash: ", th.getMessage()), th);
            return str;
        }
    }

    @Override // X.AbstractC1338620kpV
    public final View z(RelativeLayout relativeLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0b24, relativeLayout, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.T2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        TextView textView = (TextView) this.G3.getValue();
        if (textView != null) {
            textView.setText("加入挑战");
        }
        this.mAdapter.u = true;
        return this.T2;
    }

    @Override // X.C0LMC, X.C0XH9
    public final void onRefreshResult(List<Object> list, boolean z) throws NumberFormatException {
        super.onRefreshResult(list, z);
        B();
    }

    @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mViewPager.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0koc
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                super.onPageSelected(i);
                this.a.B();
            }
        });
    }
}
