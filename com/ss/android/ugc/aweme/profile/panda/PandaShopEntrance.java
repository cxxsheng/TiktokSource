package com.ss.android.ugc.aweme.profile.panda;

import X.C10TV;
import X.C10TZ;
import X.C10UV;
import X.C10V9;
import X.C541101x0;
import X.InterfaceC1323930kRo;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.ProfileUpstairsShopEntrance;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.ProfileShopEntranceEnterThreshold;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PandaShopEntrance extends C10TV implements InterfaceC1323930kRo {
    public static final /* synthetic */ int s = 0;
    public View d;
    public C10UV e;
    public TextView h;
    public View i;
    public LottieAnimationView j;
    public int k;

    /* renamed from: m, reason: collision with root package name */
    public User f11819m;
    public boolean q;
    public final Set<View> f = new LinkedHashSet();
    public final Set<ViewGroup> g = new LinkedHashSet();
    public final Lazy l = LazyKt__LazyJVMKt.lazy((PandaShopEntrance$enterTranslationY$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.profile.panda.PandaShopEntrance$enterTranslationY$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(DuxUnitExtensionKt.dp2px(((Number) ProfileShopEntranceEnterThreshold.LIZ.getValue()).intValue()));
        }
    });
    public String n = "";
    public String o = "";
    public String p = "";
    public final String r = "PandaShopEntrance";

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.r;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        View view = this.d;
        Lazy lazy = PandaViewUtils.LIZ;
        ViewUtils.LJ(view);
        View view2 = this.i;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        C10UV c10uv = this.e;
        if (c10uv != null) {
            c10uv.Fl(this);
        }
        this.f.clear();
        this.f11819m = null;
    }

    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        ProfileUpstairsShopEntrance profileUpstairsShopEntrance;
        String gotoUrl;
        Context context;
        ProfileUpstairsShopEntrance profileUpstairsShopEntrance2;
        if ((-this.k) > ((Number) this.l.getValue()).intValue()) {
            User user = this.f11819m;
            String gotoUrl2 = null;
            if (user != null && (profileUpstairsShopEntrance = user.getProfileUpstairsShopEntrance()) != null && (gotoUrl = profileUpstairsShopEntrance.getGotoUrl()) != null && gotoUrl.length() != 0) {
                View view = this.d;
                if (view != null) {
                    context = view.getContext();
                } else {
                    context = null;
                }
                User user2 = this.f11819m;
                if (user2 != null && (profileUpstairsShopEntrance2 = user2.getProfileUpstairsShopEntrance()) != null) {
                    gotoUrl2 = profileUpstairsShopEntrance2.getGotoUrl();
                }
                LJJZ(context, gotoUrl2, "slide_upstairs_store", true);
                C10UV c10uv = this.e;
                if (c10uv != null) {
                    c10uv.qz(500L, new Runnable() { // from class: X.10V8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C10UV c10uv2 = this.a.e;
                            if (c10uv2 != null) {
                                c10uv2.Kx();
                            }
                        }
                    });
                }
                this.q = false;
                return true;
            }
        }
        if (this.q) {
            C10V9.LJ(LJJJLIIL(), "upstairs_entrance_click", this.f11819m, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "slide_cancel")));
            this.q = false;
            return false;
        }
        return false;
    }

    public final void LJJLJLI(String str) {
        Map<String, Object> ecomExtraDatas;
        ProfileUpstairsShopEntrance profileUpstairsShopEntrance;
        User user = this.f11819m;
        if (user != null && (profileUpstairsShopEntrance = user.getProfileUpstairsShopEntrance()) != null) {
            ecomExtraDatas = profileUpstairsShopEntrance.getEcomExtraDatas();
        } else {
            ecomExtraDatas = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        eventMapBuilderNewBuilder.appendParam("entrance_location", this.n);
        eventMapBuilderNewBuilder.appendParam("store_source_page", this.o);
        eventMapBuilderNewBuilder.appendParam("store_group_type", this.p);
        C541101x0.LIZ(ecomExtraDatas, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaShopEntrance", "com.ss.android.ugc.aweme.profile.panda.PandaShopEntrance", "mobEcoShopEntranceEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0186  */
    @Override // X.C10TV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(com.ss.android.ugc.aweme.profile.model.User r8) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaShopEntrance.LJJJZ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        TextView textView;
        Object parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C10UV c10uv;
        ProfileTabManager profileTabManagerLJIILJJIL;
        View view;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null) {
            viewGroup.addView(PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b93, LJJJLIIL()));
        }
        this.d = viewGroup;
        LottieAnimationView lottieAnimationView = null;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i2r);
        } else {
            textView = null;
        }
        this.h = textView;
        View view2 = this.d;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fdq);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C10TZ c10tzLJJIZ = LJJIZ();
        if (c10tzLJJIZ != null && (profileTabManagerLJIILJJIL = c10tzLJJIZ.LJIILJJIL()) != null) {
            c10uv = profileTabManagerLJIILJJIL.LJIIL;
        } else {
            c10uv = null;
        }
        this.e = c10uv;
        View view3 = this.d;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.htm);
        }
        View view4 = this.d;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.hti);
        }
        View view5 = this.d;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.htq);
        }
        View view6 = this.d;
        if (view6 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.htn);
        }
        this.j = lottieAnimationView;
        View view7 = this.d;
        Lazy lazy = PandaViewUtils.LIZ;
        ViewUtils.LJ(view7);
        return this.d;
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        int i3;
        boolean z;
        TextView textView;
        ProfileUpstairsShopEntrance profileUpstairsShopEntrance;
        Vibrator vibrator;
        Context context;
        String guideWordingPullingEffect;
        ProfileUpstairsShopEntrance profileUpstairsShopEntrance2;
        float fIntValue = ((i * 1.0f) / ((Number) this.l.getValue()).intValue()) + 1;
        if (fIntValue > 0.0f) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        for (View view : this.f) {
            if (view != null) {
                view.setAlpha(fIntValue);
                view.setVisibility(i3);
            }
        }
        for (ViewGroup viewGroup : this.g) {
            if (viewGroup != null) {
                Drawable background = viewGroup.getBackground();
                if (background != null) {
                    background.setAlpha((int) (255 * fIntValue));
                }
                viewGroup.setVisibility(i3);
            }
        }
        int i4 = -i;
        int i5 = -this.k;
        int iIntValue = ((Number) this.l.getValue()).intValue();
        if (i5 + 1 <= iIntValue && iIntValue <= i4) {
            z = true;
        } else {
            z = false;
        }
        String guideWordingNormal = null;
        systemService = null;
        Object systemService = null;
        guideWordingNormal = null;
        if (z) {
            TextView textView2 = this.h;
            if (textView2 != null) {
                User user = this.f11819m;
                if (user != null && (profileUpstairsShopEntrance2 = user.getProfileUpstairsShopEntrance()) != null) {
                    guideWordingPullingEffect = profileUpstairsShopEntrance2.getGuideWordingPullingEffect();
                } else {
                    guideWordingPullingEffect = null;
                }
                textView2.setText(guideWordingPullingEffect);
            }
            View view2 = this.d;
            if (view2 != null && (context = view2.getContext()) != null) {
                systemService = context.getSystemService("vibrator");
            }
            if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
                vibrator.vibrate(20L);
            }
        } else if (i4 <= iIntValue && iIntValue <= i5 && (textView = this.h) != null) {
            User user2 = this.f11819m;
            if (user2 != null && (profileUpstairsShopEntrance = user2.getProfileUpstairsShopEntrance()) != null) {
                guideWordingNormal = profileUpstairsShopEntrance.getGuideWordingNormal();
            }
            textView.setText(guideWordingNormal);
        }
        this.k = i;
        if (i < 0 && !this.q) {
            this.q = true;
        }
    }

    public static void LJJLJ(Set set, Set set2, ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        for (View view : ViewKt.getChildren(viewGroup)) {
            if (view.getVisibility() == 0) {
                if (view instanceof ViewGroup) {
                    set2.add(view);
                    LJJLJ(set, set2, (ViewGroup) view);
                } else {
                    set.add(view);
                }
            }
        }
    }

    public final void LJJZ(Context context, String str, String str2, boolean z) {
        if (context != null && str != null) {
            C10V9.LJ(LJJJLIIL(), "upstairs_entrance_click", this.f11819m, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", str2)));
            LJJLJLI("click_store_entrance");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, C10V9.LIZLLL(str, this.n, this.o, this.p, z));
            smartRouteBuildRoute.withAnimation(R.anim.__res_0x7f0101ce, R.anim.__res_0x7f0101cf);
            smartRouteBuildRoute.open();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("one param is null, open failed! context: ");
        sb.append(context);
        sb.append(", url: ");
        sb.append(str);
        PandaLog.LIZIZ("shopEntrance", StringBuilderCache.release(sb));
    }
}
