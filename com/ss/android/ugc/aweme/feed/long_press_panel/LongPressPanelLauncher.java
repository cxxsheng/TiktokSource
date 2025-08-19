package com.ss.android.ugc.aweme.feed.long_press_panel;

import X.C1090930eO0;
import X.C1091170eOO;
import X.C19452010wl;
import X.C21629419e5;
import X.C21629519e6;
import X.InterfaceC1091230eOU;
import X.InterfaceC2238708j8;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelLauncher {
    public static final LongPressPanelLauncher INSTANCE = new LongPressPanelLauncher();
    public static C1091170eOO LIZ;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if (r0.getRit() == 40016) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
    
        if (r4.isLive() == true) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.lang.String r5) {
        /*
            r3 = 0
            r2 = 1
            if (r4 == 0) goto L63
            boolean r0 = r4.isAd()
            if (r0 != r2) goto L19
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            if (r0 == 0) goto L17
            boolean r0 = r0.isSimilarAdShowing()
            if (r0 != r2) goto L17
            return r2
        L17:
            if (r4 == 0) goto L63
        L19:
            boolean r0 = r4.isAd()
            if (r0 != r2) goto L63
            boolean r0 = r4.isLive()
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils r0 = com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils.LIZ
            r0.getClass()
            boolean r0 = r4.isAd()
            if (r0 != r2) goto L63
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            if (r0 == 0) goto L54
            int r1 = r0.getRit()
            r0 = 40016(0x9c50, float:5.6074E-41)
            if (r1 != r0) goto L54
        L3f:
            boolean r0 = r4.isLive()
            if (r0 != r2) goto L63
        L45:
            com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher r0 = com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher.INSTANCE
            r0.getClass()
            com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger r3 = com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger.LIZ
            java.lang.String r1 = "LongPressPanelLauncher"
            java.lang.String r0 = "launch success because aweme is a ad"
            r3.i(r1, r0)
            return r2
        L54:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            if (r0 == 0) goto L63
            int r1 = r0.getRit()
            r0 = 28016(0x6d70, float:3.9259E-41)
            if (r1 != r0) goto L63
            goto L3f
        L63:
            boolean r0 = com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager.LJIIIZ(r4, r5)
            if (r0 == 0) goto L6a
            return r3
        L6a:
            if (r4 == 0) goto L98
            com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher r0 = com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher.INSTANCE
            r0.getClass()
            boolean r0 = r4.isLive()
            if (r0 == 0) goto L98
            java.lang.Class<com.bytedance.android.livesdkapi.ILiveLongPressPanelService> r0 = com.bytedance.android.livesdkapi.ILiveLongPressPanelService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.ILiveLongPressPanelService r1 = (com.bytedance.android.livesdkapi.ILiveLongPressPanelService) r1
            if (r1 == 0) goto L97
            boolean r0 = r1.isNewLiveLongPressPanelEnable()
            if (r0 != 0) goto L91
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L97
        L91:
            boolean r0 = r1.isUnloginPanelAlign2New()
            if (r0 != 0) goto L98
        L97:
            return r3
        L98:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }

    public static boolean LIZIZ(Context context, LongPressDialogConfig config, LongPressPanelOccasion longPressPanelOccasion) {
        Intrinsics.checkNotNullParameter(config, "config");
        LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
        return launch(context, LongPressPanelParams.Companion.LIZ(config, longPressPanelOccasion), (InterfaceC2238708j8<C21629419e5>) null);
    }

    @JvmStatic
    public static final boolean launch(Fragment fragment, LongPressPanelParams params, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8) {
        Context context;
        Intrinsics.checkNotNullParameter(params, "params");
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        return launch(context, params, interfaceC2238708j8);
    }

    @JvmStatic
    public static final boolean launch(Context context, LongPressPanelParams params, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8) {
        Context context2;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        String aid2 = null;
        if (context instanceof FragmentActivity) {
            context2 = context;
        } else {
            context2 = null;
        }
        if (context2 == null) {
            LongPressPanelLauncher longPressPanelLauncher = INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("launch failed because context isn't FragmentActivity ");
            sb.append(context);
            String strRelease = StringBuilderCache.release(sb);
            longPressPanelLauncher.getClass();
            FeedCommonLogger.LIZ.i("LongPressPanelLauncher", strRelease);
            return false;
        }
        if (!LIZ(params.getAweme(), params.b)) {
            return false;
        }
        if (interfaceC2238708j8 != null) {
            params.C = interfaceC2238708j8;
        } else {
            params.C = C1090930eO0.LIZJ((FragmentActivity) context);
        }
        LongPressPanelLauncher longPressPanelLauncher2 = INSTANCE;
        Aweme aweme = params.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        longPressPanelLauncher2.getClass();
        C1091170eOO c1091170eOO = LIZ;
        if (c1091170eOO != null && Intrinsics.areEqual(c1091170eOO.LIZ, aid) && System.currentTimeMillis() - c1091170eOO.LIZIZ < PageSessionHandleDelay.DEFAULT) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("launch failed because panel is showing ");
            Aweme aweme2 = params.getAweme();
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            sb2.append(aid2);
            FeedCommonLogger.LIZ.i("LongPressPanelLauncher", StringBuilderCache.release(sb2));
            return true;
        }
        Aweme aweme3 = params.getAweme();
        LongPressPanelOccasion longPressPanelOccasion = params.j;
        LongPressPanelOccasion longPressPanelOccasion2 = LongPressPanelOccasion.SEARCH_RESULT_AD;
        if (longPressPanelOccasion != longPressPanelOccasion2) {
            if (Intrinsics.areEqual(params.LIZJ(), "related_activity_enter_method")) {
                longPressPanelOccasion2 = LongPressPanelOccasion.RELATED_VIDEO;
            } else {
                Aweme aweme4 = params.getAweme();
                if (aweme4 != null && aweme4.isLifeSpuCard()) {
                    longPressPanelOccasion2 = LongPressPanelOccasion.EXTRA_LIFE_FOLLOW_GOODS_CARD;
                } else if (params.LJ()) {
                    longPressPanelOccasion2 = LongPressPanelOccasion.LIVE;
                } else if (C19452010wl.LIZIZ.LJFF().LJI(params.getAweme())) {
                    longPressPanelOccasion2 = LongPressPanelOccasion.STRANGER_STORY;
                } else {
                    Aweme aweme5 = params.getAweme();
                    if (aweme5 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (awemeRawAdLIZIZ.isInteractiveVideo() || awemeRawAdLIZIZ.isFeedPlayable())) {
                        longPressPanelOccasion2 = LongPressPanelOccasion.PLAYABLE_AD;
                    } else {
                        Aweme aweme6 = params.getAweme();
                        if (aweme6 != null && aweme6.isHotSpotRankCard()) {
                            longPressPanelOccasion2 = LongPressPanelOccasion.EXTRA_HOT_SPOT_RANK_CARD;
                        } else if (aweme3 != null && aweme3.isAwemeFromXiGua() && params.j != LongPressPanelOccasion.PROFILE_TAB) {
                            longPressPanelOccasion2 = LongPressPanelOccasion.EXTRA_XIGUA;
                        } else if (((Boolean) params.z.getValue()).booleanValue()) {
                            params.LJIIJ(LongPressPanelSubSceneEnum.LOCAL_MEDIA);
                            longPressPanelOccasion2 = LongPressPanelOccasion.EXTRA_MSG_FAKE;
                        } else if (C21629519e6.LJIJI(aweme3)) {
                            MomentService.INSTANCE.LJJJI().LIZLLL();
                            longPressPanelOccasion2 = LongPressPanelOccasion.EXTRA_CLOSE_FRIEND_MOMENT;
                        } else if (params.o != null) {
                            longPressPanelOccasion2 = LongPressPanelOccasion.EXTRA_TEMPLATE_EFFECTIVE_TAB;
                        } else {
                            longPressPanelOccasion2 = params.j;
                            LongPressPanelOccasion longPressPanelOccasion3 = LongPressPanelOccasion.STANDARD;
                            if (longPressPanelOccasion2 == longPressPanelOccasion3) {
                                longPressPanelOccasion2 = longPressPanelOccasion3;
                            }
                        }
                    }
                }
            }
        }
        params.setOccasion(longPressPanelOccasion2);
        LongPressPanelFragmentImpl longPressPanelFragmentImpl = new LongPressPanelFragmentImpl(params);
        longPressPanelFragmentImpl.showPanel(((FragmentActivity) context).getSupportFragmentManager(), "LongPressPanelFragment");
        Function1<? super InterfaceC1091230eOU, Unit> function1 = params.f9893m;
        if (function1 != null) {
            function1.invoke(longPressPanelFragmentImpl);
        }
        LPPConfigManager.LIZLLL(params);
        return true;
    }
}
