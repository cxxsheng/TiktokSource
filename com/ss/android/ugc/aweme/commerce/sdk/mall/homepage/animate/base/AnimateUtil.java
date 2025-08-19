package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.base;

import X.InterfaceC1659530tB6;
import X.InterfaceC1676750tcs;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public final class AnimateUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            return Intrinsics.areEqual(Uri.parse(str).getQueryParameter("enter_mall_animation_type"), "feed_product_card");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.ba.ani4", "enafepro5carani4", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap LIZIZ(View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            new ALambdaS526S0200000_1(view, (View) objectRef, (Ref.ObjectRef<Bitmap>) 21).invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.ba.ani4", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
            if (!HybridAppInfoService.INSTANCE.isLocalTest()) {
                EnsureManager.ensureNotReachHere(e);
            } else {
                throw e;
            }
        }
        return (Bitmap) objectRef.element;
    }

    public static LynxView LIZJ(String str) {
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        IFeedViewHolder viewHolderByAwemeId = null;
        if (iMFPageAbility != null) {
            ActivityResultCaller activityResultCallerCq0 = iMFPageAbility.cq0(iMFPageAbility.vU());
            if (activityResultCallerCq0 instanceof InterfaceC1676750tcs) {
                InterfaceC1659530tB6 interfaceC1659530tB6Ie = ((InterfaceC1676750tcs) activityResultCallerCq0).Ie();
                if ((interfaceC1659530tB6Ie instanceof InterfaceC1659530tB6) && interfaceC1659530tB6Ie != null) {
                    viewHolderByAwemeId = interfaceC1659530tB6Ie.getViewHolderByAwemeId(str);
                }
                return LIZLLL(viewHolderByAwemeId);
            }
        }
        return null;
    }

    public static LynxView LIZLLL(IFeedViewHolder iFeedViewHolder) {
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        HunterContainerView hunterContainerView;
        if (iFeedViewHolder instanceof SimplePlayerViewHolder) {
            iFeedViewHolder.getClass();
        } else {
            if ((iFeedViewHolder instanceof VideoViewHolder) && (frameLayout = ((VideoViewHolder) iFeedViewHolder).C) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.kwe)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            }
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof HunterContainerView) && (hunterContainerView = (HunterContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                return hunterContainerView.getLynxView();
            }
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        return !(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof HunterContainerView) ? null : null;
    }
}
