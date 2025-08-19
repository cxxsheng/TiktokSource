package com.bytedance.ies.ugc.aweme.commercialize.splash.core.state;

import X.C1025120cfr;
import X.C1570200qr1;
import X.C1572940qvR;
import X.C18MI;
import X.C18NE;
import X.C18TJ;
import X.C18U6;
import X.C18UI;
import X.C18UK;
import X.C18UM;
import X.C18V1;
import X.C18V5;
import X.C18VD;
import X.C18VE;
import X.C21332718Tq;
import X.C304500zw;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashNpthTag;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashDisableLogReport;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewInitViewAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.DLiteFeedCacheExpAB;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class BaseInsertState extends AbsSplashState<C18UI> implements C18VD {
    public final SplashStateMachine.SplashState LJIIIZ;
    public final C18UM LJIIJ;
    public final Lazy LJIIJJI;

    public void onAppEnterBackground() {
    }

    public void LIZ() {
        LJIJI();
    }

    @Override // X.C18VP
    public final SplashStateMachine.SplashState LJII() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final C18UI LJIIL() {
        return this.LJIIJ;
    }

    public final void LJIJI() {
        C18U6 c18u6;
        long jLongValue;
        if (((Boolean) EnableSplashNpthTag.LIZIZ.getValue()).booleanValue() && (c18u6 = this.LIZJ.LIZIZ.LJIIL) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = ProfileManager.VERSION;
            linkedHashMap.put("is_splash", ProfileManager.VERSION);
            if (!this.LIZJ.LIZIZ.LIZIZ) {
                str = "0";
            }
            linkedHashMap.put("is_cold_boot", str);
            Long l = c18u6.LJ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            linkedHashMap.put("splash_id", String.valueOf(jLongValue));
            linkedHashMap.put("splash_type", String.valueOf(c18u6.LJIIJJI));
            Npth.addTags(linkedHashMap);
        }
    }

    public final boolean LJIJJ() {
        String str;
        AwemeSplashInfo splashInfo;
        AwemeSplashInfo splashInfo2;
        long jLongValue;
        int iIntValue;
        int iIntValue2;
        Fragment fragmentLIZIZ = this.LIZLLL.LIZIZ();
        if (fragmentLIZIZ == null) {
            SplashAdLogger.INSERT.i("SSM:BaseInsertState", "fragment null");
            C18NE.LIZ(new C18MI("insert", 21004));
        } else {
            FragmentActivity activity = fragmentLIZIZ.getActivity();
            if (activity == null) {
                SplashAdLogger.INSERT.i("SSM:BaseInsertState", "activity null");
                C18NE.LIZ(new C18MI("insert", 21001));
            } else {
                C18U6 c18u6 = this.LIZJ.LIZIZ.LJIIL;
                if (c18u6 != null && (str = c18u6.LIZJ) != null && str.length() != 0) {
                    Aweme awemeLJIILIIL = SplashAdDataManagerSelector.LIZ.LJIILIIL(str, true);
                    if (awemeLJIILIIL == null) {
                        C18NE.LIZ(new C18MI("insert", LivePhotoEditExperiments.DEFAULT));
                        SplashAdLogger.INSERT.i("SSM:BaseInsertState", "showOn aweme is null");
                    } else if (!SplashAdInterceptorManager.LIZJ(activity, fragmentLIZIZ, awemeLJIILIIL, false)) {
                        C18U6 c18u62 = this.LIZJ.LIZIZ.LJIIL;
                        if (c18u62 != null) {
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIILIIL);
                            if (awemeRawAdLIZIZ != null && (splashInfo2 = awemeRawAdLIZIZ.getSplashInfo()) != null) {
                                splashInfo2.isFromRealtimeV1 = c18u62.LIZ ? 1 : 0;
                                splashInfo2.splashLogExtra = c18u62.LIZLLL;
                                Long l = c18u62.LJ;
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = -1;
                                }
                                splashInfo2.splashCreateId = jLongValue;
                                Integer num = c18u62.LJFF;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = -1;
                                }
                                splashInfo2.splashLoadType = iIntValue;
                                Integer num2 = c18u62.LJI;
                                if (num2 != null) {
                                    iIntValue2 = num2.intValue();
                                } else {
                                    iIntValue2 = -2;
                                }
                                splashInfo2.splashShowType = iIntValue2;
                                splashInfo2.isFromColdStart = c18u62.LJII ? 1 : 0;
                                splashInfo2.isFromRealtime = c18u62.LJIIIIZZ ? 1 : 0;
                            }
                            if (C304500zw.LIZ() > 0 && c18u62.LJIILL && (c18u62.LJIILJJIL == null || c18u62.LJIIL)) {
                                User author = awemeLJIILIIL.getAuthor();
                                if (author != null) {
                                    author.roomId = c18u62.LJIILIIL;
                                }
                                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJIILIIL);
                                if (awemeRawAdLIZIZ2 != null && (splashInfo = awemeRawAdLIZIZ2.getSplashInfo()) != null) {
                                    splashInfo.hasUpdateLiving = true;
                                    AwemeSplashInfo.ClickArea clickArea = splashInfo.getClickArea();
                                    if (clickArea != null) {
                                        clickArea.hasUpdateLiving = true;
                                    }
                                    AwemeSplashInfo.ClickArea clickArea2 = splashInfo.getClickArea();
                                    if (clickArea2 != null) {
                                        clickArea2.roomId = c18u62.LJIILIIL;
                                    }
                                }
                            }
                        }
                        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(awemeLJIILIIL);
                        if (awemeSplashInfoLJIILLIIL != null) {
                            awemeSplashInfoLJIILLIIL.setEnd(false);
                        }
                        SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
                        splashAdLogger.i("SSM:BaseInsertState", "tryShowBrandTopView 尝试去插入品牌数据");
                        if (((ICommercializeGlueService) this.LJIIJJI.getValue()).LJIIZILJ(fragmentLIZIZ, awemeLJIILIIL)) {
                            if (!((Boolean) DLiteFeedCacheExpAB.LIZ.getValue()).booleanValue()) {
                                FeedCacheLoader.LIZ.getClass();
                                FeedCacheLoader.LJIIIIZZ = false;
                            }
                            if (!SplashDisableLogReport.LIZ()) {
                                C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C18TJ.LIZ(AwemeRawAdExtensions.LIZIZ(awemeLJIILIIL), "show_result"));
                                c1570200qr1LIZ.LJIILIIL.LIZJ(str, "splash_id");
                                c1570200qr1LIZ.LJIILIIL.LIZJ(null, "position");
                                c1570200qr1LIZ.LJIILIIL.LIZJ(0, "result");
                                c1570200qr1LIZ.LIZIZ();
                            }
                            splashAdLogger.i("SSM:BaseInsertState", "tryShowBrandTopView 品牌数据插入成功");
                            LJIJI();
                            return true;
                        }
                        splashAdLogger.i("SSM:BaseInsertState", "tryShowBrandTopView 品牌数据插入失败");
                    }
                } else {
                    C18NE.LIZ(new C18MI("insert", 20503));
                    SplashAdLogger.INSERT.e("SSM:BaseInsertState", "showOn id is null");
                }
            }
        }
        SplashAdServices.LJI().getPreloadManager();
        C21332718Tq.LIZJ = null;
        return false;
    }

    public void onActivityResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInsertState(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIIZ = SplashStateMachine.SplashState.INSERT;
        this.LJIIJ = AbsSplashState.LJIIIIZZ;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(22));
    }

    public void LJIIIIZZ(View rootView, Fragment feedItemFragment, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if ((awemeSplashInfoLJIILLIIL == null || !awemeSplashInfoLJIILLIIL.styleInitOnBind) && !TopViewInitViewAB.LIZ(aweme)) {
            LJIJ(aweme, feedItemFragment, rootView, null);
        }
    }

    @Override // X.C18VD
    public final void LIZLLL(Aweme aweme, View rootView, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if ((awemeSplashInfoLJIILLIIL != null && awemeSplashInfoLJIILLIIL.styleInitOnBind) || TopViewInitViewAB.LIZ(aweme)) {
            if (viewHolder.getVideoItemParams().feedItemFragment == null) {
                SplashAdLogger.INSERT.e("SSM:BaseInsertState", "feedItemFragment is null");
                this.LJ.LJ(new C18V1("error", (Integer) null, 6));
            } else {
                C1025120cfr feedItemFragment = viewHolder.getVideoItemParams().feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                LJIJ(aweme, feedItemFragment, rootView, viewHolder);
            }
        }
    }

    public final void LJIJ(Aweme aweme, Fragment fragment, View view, IFeedViewHolder iFeedViewHolder) {
        boolean zLJLJJL = CommonAdDataBaseUtils.LJLJJL(aweme);
        SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasSplashPeriod: no splash mode:");
        sb.append(zLJLJJL);
        splashAdLogger.i("SSM:BaseInsertState", StringBuilderCache.release(sb));
        C18UK c18uk = this.LIZJ.LIZIZ;
        c18uk.LJI = aweme;
        c18uk.LJIILJJIL = aweme;
        c18uk.LJIILIIL = new WeakReference<>(fragment);
        if (zLJLJJL) {
            this.LJ.LJFF(new C18V5(null, null, "no_show"));
        } else {
            this.LJ.LJFF(new C18V5(view, iFeedViewHolder, null, 4));
        }
    }
}
