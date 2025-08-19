package com.ss.android.ugc.aweme.discover.helper;

import X.C21629519e6;
import X.C871870Y2c;
import X.C871920Y2h;
import X.InterfaceC860180Xi1;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.DoubleSpeedPlaybackExperiment;
import com.ss.android.ugc.aweme.discover.absettings.DoubleSpeedPlaybackExperimentV2;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DoubleSpeedPlaybackHelper {
    public static Boolean LIZ;
    public static float LIZIZ = 1.0f;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(214));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(213));
    public static final ArrayList<Integer> LJ;

    static {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(R.id.oe4));
        arrayList.add(Integer.valueOf(R.id._4cs_res_0x7f0ac519));
        arrayList.add(Integer.valueOf(R.id.ruu));
        arrayList.add(Integer.valueOf(R.id.rd1));
        arrayList.add(Integer.valueOf(R.id.xid));
        arrayList.add(Integer.valueOf(R.id.w88));
        DoubleSpeedPlaybackExperimentV2.LIZ();
        arrayList.add(Integer.valueOf(R.id.xdt));
        arrayList.add(Integer.valueOf(R.id.jm));
        arrayList.add(Integer.valueOf(R.id.xd4));
        arrayList.add(Integer.valueOf(R.id.xd_));
        LJ = arrayList;
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        Integer num;
        if (aweme.isAwemeFromXiGua()) {
            num = 24;
        } else if (C21629519e6.LJJLIIJ(aweme)) {
            num = 16;
        } else {
            num = null;
        }
        if (aweme.isAd() || num == null) {
            return false;
        }
        return true;
    }

    public static final String LIZLLL(Aweme aweme) {
        CharSequence charSequenceSubstringSafely;
        if (aweme == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        String desc = aweme.getDesc();
        if (desc != null) {
            charSequenceSubstringSafely = FeedDescExternalKt.substringSafely(desc, 0, 8);
        } else {
            charSequenceSubstringSafely = null;
        }
        sb.append((Object) charSequenceSubstringSafely);
        sb.append('_');
        sb.append(aweme.getAid());
        sb.append('_');
        sb.append(aweme.hashCode());
        sb.append((char) 9483);
        return StringBuilderCache.release(sb);
    }

    public static final String LJ(Object obj) {
        if (obj == null) {
            return "null";
        }
        String simpleName = obj.getClass().getSimpleName();
        if (obj instanceof View) {
            return LIZJ((View) obj);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotView_");
        sb.append(simpleName);
        sb.append('_');
        sb.append(obj.hashCode());
        return StringBuilderCache.release(sb);
    }

    public static final String LJFF(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 16) {
                return "TYPE_VIDEO";
            }
            if (num.intValue() == 17) {
                return "TYPE_IMAGE";
            }
            if (num.intValue() == 24) {
                return "TYPE_XIGUA";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown_");
            sb.append(num);
            return StringBuilderCache.release(sb);
        }
        return "null";
    }

    public static final String LIZJ(View view) {
        Object objCreateFailure;
        if (view == null) {
            return "null";
        }
        String simpleName = view.getClass().getSimpleName();
        try {
            objCreateFailure = view.getResources().getResourceEntryName(view.getId());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.h.dou50", "gstr2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(simpleName);
        sb.append('_');
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "0";
        }
        sb.append((String) objCreateFailure);
        sb.append('_');
        sb.append(view.hashCode());
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0118 A[ORIG_RETURN, RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJI(com.ss.android.ugc.aweme.feed.model.Aweme r11, android.view.View r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper.LJI(com.ss.android.ugc.aweme.feed.model.Aweme, android.view.View, android.view.View):void");
    }

    @JvmStatic
    public static final void LJII(IPlayerManager iPlayerManager, boolean z, View view, View view2) {
        float f;
        InterfaceC860180Xi1 interfaceC860180Xi1;
        boolean zIsPlaying = iPlayerManager.isPlaying();
        if (z) {
            if (!zIsPlaying) {
                iPlayerManager.resumePlay();
            }
            view.performHapticFeedback(0, 1);
        }
        Object tag = view2.getTag(R.id.w6y);
        if ((tag instanceof InterfaceC860180Xi1) && (interfaceC860180Xi1 = (InterfaceC860180Xi1) tag) != null) {
            interfaceC860180Xi1.LIZ(z);
        }
        if (z) {
            f = 2.0f;
        } else if (DoubleSpeedPlaybackExperimentV2.LIZ()) {
            f = LIZIZ;
        } else {
            f = 1.0f;
        }
        iPlayerManager.setSpeed(f);
    }

    @JvmStatic
    public static final ViewGroup LIZIZ(Aweme aweme, C871920Y2h ep, View itemView, LongPressLayout longPressLayout) {
        boolean zBooleanValue;
        ViewParent parent;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(ep, "ep");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (longPressLayout == null) {
            return null;
        }
        if ((!DoubleSpeedPlaybackExperimentV2.LIZ() || !LIZ(aweme)) && !DoubleSpeedPlaybackExperiment.INSTANCE.isOpen()) {
            return null;
        }
        LIZLLL(aweme);
        Boolean bool = LIZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = ((Boolean) LIZLLL.getValue()).booleanValue();
        }
        if (zBooleanValue) {
            return null;
        }
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.za7);
        if (viewStub != null) {
            parent = viewStub.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof ViewGroup) || parent == null) {
            return null;
        }
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2fac);
        View viewInflate = viewStub.inflate();
        if (viewInflate instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewInflate;
        } else {
            viewGroup = null;
        }
        LIZ = Boolean.TRUE;
        ((INativeStorage) LIZJ.getValue()).setStorageItem("search_video_speedy_hint_show", 1, null, "x.setStorageItem", "");
        if (viewGroup == null) {
            return null;
        }
        if (DoubleSpeedPlaybackExperimentV2.LIZ()) {
            C871870Y2c.LIZIZ(ep, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._16g_res_0x7f0ab6db);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = 0;
            layoutParams2.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        } else {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.n_u_res_0x7f0a5f41);
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageAssetsFolder("lottie/images");
                lottieAnimationView.setAnimation("lottie/search_double_speed_hint.json");
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.playAnimation();
                C871870Y2c.LIZIZ(ep, true);
            }
        }
        itemView.setTag(R.id.w63, viewGroup);
        return viewGroup;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0415  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIIIZZ(float r27, float r28, X.C0YWY r29, final com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum r30, final X.C1660070tBy r31, com.ss.android.ugc.aweme.feed.model.Aweme r32, X.C871920Y2h r33, com.ss.android.ugc.aweme.feed.ui.LongPressLayout r34, final android.view.View r35, int r36, X.InterfaceC860180Xi1 r37) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper.LJIIIIZZ(float, float, X.0YWY, com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum, X.0tBy, com.ss.android.ugc.aweme.feed.model.Aweme, X.0Y2h, com.ss.android.ugc.aweme.feed.ui.LongPressLayout, android.view.View, int, X.0Xi1):boolean");
    }
}
