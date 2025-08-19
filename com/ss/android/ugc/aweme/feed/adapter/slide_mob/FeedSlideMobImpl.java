package com.ss.android.ugc.aweme.feed.adapter.slide_mob;

import android.graphics.Rect;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.IFeedSlideMobService;

/* loaded from: classes12.dex */
public final class FeedSlideMobImpl implements IFeedSlideMobService {
    public static FeedSlideMobImpl LIZIZ() {
        return new FeedSlideMobImpl();
    }

    @Override // com.ss.android.ugc.aweme.feed.IFeedSlideMobService
    public final Rect LIZ(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        int height;
        if (viewGroup == null) {
            return null;
        }
        try {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.v_3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.sli14.fee139", "griactrec16", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            viewGroup2 = null;
        }
        if (viewGroup2 == null) {
            return null;
        }
        try {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4ld_res_0x7f0ac674);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ada.sli14.fee139", "griactrec16", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            viewGroup3 = null;
        }
        if (viewGroup3 == null || viewGroup2.getVisibility() == 8) {
            return null;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup2, iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup3, iArr2);
        if (viewGroup3.getVisibility() == 8) {
            height = iArr[1] + viewGroup2.getHeight();
        } else {
            height = viewGroup3.getHeight() + iArr2[1];
        }
        int i = iArr[0];
        return new Rect(i, iArr[1], viewGroup2.getWidth() + i, height);
    }
}
