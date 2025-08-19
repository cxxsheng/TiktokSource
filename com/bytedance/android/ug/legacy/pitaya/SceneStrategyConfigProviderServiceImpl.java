package com.bytedance.android.ug.legacy.pitaya;

import X.AbstractC1110330etI;
import X.AbstractC1110790eu2;
import X.C1110210et6;
import X.C1110630etm;
import X.C1110760etz;
import X.C1111350euw;
import X.C1268960j19;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ug.legacy.api.ISceneStrategyConfigProviderService;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.experiment.FamiliarDesktopIconStyleExperiment;
import com.bytedance.android.ug.legacy.desktopguide.scenestrategy.LiveSceneStrategyConfig;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition;
import com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuideType;
import com.ss.android.ugc.aweme.homepage.tab.HomeTabServiceImpl;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXFollowWidgetInstallExp;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.marketing.api.IMarketingUGProviderService;
import com.ss.android.ugc.aweme.marketing.impl.service.MarketingUGProviderService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLVideoChannelDesktopGuideExp;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletAppWidgetGuideServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletHelperService;
import com.ss.android.ugc.aweme.playlet.widget.IPlayletAppWidgetGuideService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class SceneStrategyConfigProviderServiceImpl implements ISceneStrategyConfigProviderService {
    public static volatile SceneStrategyConfigProviderServiceImpl LIZ;

    public static SceneStrategyConfigProviderServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (SceneStrategyConfigProviderServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SceneStrategyConfigProviderServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ug.legacy.api.ISceneStrategyConfigProviderService
    public final C1110760etz LIZIZ() {
        return new C1110760etz();
    }

    @Override // com.bytedance.android.ug.legacy.api.ISceneStrategyConfigProviderService
    public final C1110210et6 LIZJ() {
        return new C1110210et6();
    }

    @Override // com.bytedance.android.ug.legacy.api.ISceneStrategyConfigProviderService
    public final C1110630etm LIZLLL() {
        return new C1110630etm();
    }

    public static ISceneStrategyConfigProviderService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISceneStrategyConfigProviderService.class, false);
        if (serviceFromMap != null) {
            return (ISceneStrategyConfigProviderService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.bytedance.android.ug.legacy.api.ISceneStrategyConfigProviderService
    public final List<AbstractC1110330etI> LIZ() {
        IMarketingUGProviderService iMarketingUGProviderServiceLIZJ;
        List<AbstractC1110330etI> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1110790eu2() { // from class: X.0ev6
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0ev7
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }
                };
            }
        }, new AbstractC1110790eu2() { // from class: X.0euq
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0euv
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }
                };
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:4:0x0020  */
            @Override // X.AbstractC1110790eu2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1110980euL LJ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r5, com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "sceneDesktopRequestData"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r3 = r5.getEnterFrom()
                    r2 = 2
                    java.lang.String r1 = "_"
                    r0 = 0
                    java.lang.String r1 = kotlin.text.StringsKt.substringAfter$default(r3, r1, r0, r2, r0)
                    com.ss.android.ugc.aweme.homepage.api.IHomeTabService r0 = com.ss.android.ugc.aweme.homepage.tab.HomeTabServiceImpl.LIZ()
                    java.lang.String r1 = r0.LJIJJLI(r1)
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case -1385390180: goto L45;
                        case -1188378498: goto L39;
                        case 910467728: goto L30;
                        case 910948814: goto L27;
                        default: goto L20;
                    }
                L20:
                    com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r0 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition.OTHERS
                L22:
                    X.0euL r0 = super.LJ(r5, r0)
                    return r0
                L27:
                    java.lang.String r0 = "homepage_xtab"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L42
                    goto L20
                L30:
                    java.lang.String r0 = "homepage_home"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L42
                    goto L20
                L39:
                    java.lang.String r0 = "homepage_hot_container"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L42
                    goto L20
                L42:
                    com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r0 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition.TOP_BAR
                    goto L22
                L45:
                    java.lang.String r0 = "homepage_bottom"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L20
                    com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r0 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition.BOTTOM_BAR
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1111290euq.LJ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData, com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition):X.0euL");
            }
        }, new AbstractC1110790eu2() { // from class: X.0ev8
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0ev9
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                        if (iMFPageAbility != null) {
                            return iMFPageAbility.G01();
                        }
                        return false;
                    }
                };
            }
        }, new AbstractC1110790eu2() { // from class: X.0eux
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0euy
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        String strCurrentShowTab;
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        boolean z = !MomentService.INSTANCE.LJJIFFI();
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null) {
                            strCurrentShowTab = bottomTabAbility.currentShowTab();
                        } else {
                            strCurrentShowTab = null;
                        }
                        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_notification") && z) {
                            return true;
                        }
                        return false;
                    }
                };
            }
        }, new LiveSceneStrategyConfig(), new AbstractC1110790eu2() { // from class: X.0euQ
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0euM
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    public final boolean LJI(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        String localClassName = activity.getLocalClassName();
                        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "detail.ui.DetailActivity", false, 2, (Object) null)) {
                            return true;
                        }
                        String localClassName2 = activity.getLocalClassName();
                        Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "live.LivePlayActivity", false, 2, (Object) null)) {
                            String localClassName3 = activity.getLocalClassName();
                            Intrinsics.checkNotNullExpressionValue(localClassName3, "getLocalClassName(...)");
                            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName3, (CharSequence) "live.LivePlayActivityV2", false, 2, (Object) null)) {
                                String localClassName4 = activity.getLocalClassName();
                                Intrinsics.checkNotNullExpressionValue(localClassName4, "getLocalClassName(...)");
                                if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName4, (CharSequence) "live.multitask.LivePlayShadowActivity", false, 2, (Object) null)) {
                                    String localClassName5 = activity.getLocalClassName();
                                    Intrinsics.checkNotNullExpressionValue(localClassName5, "getLocalClassName(...)");
                                    if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName5, (CharSequence) "live.LiveBroadcastActivity", false, 2, (Object) null)) {
                                        String localClassName6 = activity.getLocalClassName();
                                        Intrinsics.checkNotNullExpressionValue(localClassName6, "getLocalClassName(...)");
                                        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName6, (CharSequence) "live.TransparentLiveBroadcastActivity", false, 2, (Object) null)) {
                                            String localClassName7 = activity.getLocalClassName();
                                            Intrinsics.checkNotNullExpressionValue(localClassName7, "getLocalClassName(...)");
                                            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName7, (CharSequence) "fusion.XrAvCallActivity", false, 2, (Object) null)) {
                                                String localClassName8 = activity.getLocalClassName();
                                                Intrinsics.checkNotNullExpressionValue(localClassName8, "getLocalClassName(...)");
                                                if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName8, (CharSequence) "detail.ui.LiveDetailActivity", false, 2, (Object) null)) {
                                                    String localClassName9 = activity.getLocalClassName();
                                                    Intrinsics.checkNotNullExpressionValue(localClassName9, "getLocalClassName(...)");
                                                    if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName9, (CharSequence) "live.LiveShortVideoActivity", false, 2, (Object) null)) {
                                                        String localClassName10 = activity.getLocalClassName();
                                                        Intrinsics.checkNotNullExpressionValue(localClassName10, "getLocalClassName(...)");
                                                        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName10, (CharSequence) "live.LiveBgBroadcastActivity", false, 2, (Object) null) || C928740aAP.LIZIZ(-1L)) {
                                                            return false;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        IMFPageAbility iMFPageAbility;
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        String enterFrom = sceneInfo.LIZLLL.getEnterFrom();
                        if (Intrinsics.areEqual(enterFrom, "back_homepage_tablive")) {
                            Activity topActivity = ActivityStack.getTopActivity();
                            if (topActivity != null && !LJI(topActivity) && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.ju0()) {
                                return true;
                            }
                            return false;
                        }
                        if (Intrinsics.areEqual(enterFrom, "follow_leave_living_room")) {
                            Activity topActivity2 = ActivityStack.getTopActivity();
                            if (topActivity2 == null) {
                                return false;
                            }
                            return LJI(topActivity2);
                        }
                        if (Math.abs(System.currentTimeMillis() - C03OR.b) >= 3000) {
                            return true;
                        }
                        return false;
                    }
                };
            }
        }, new AbstractC1110790eu2() { // from class: X.0eus
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0evJ
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        String strCurrentShowTab;
                        boolean z;
                        boolean z2;
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        String enterFrom = sceneInfo.LIZLLL.getEnterFrom();
                        String strCurrentShowTab2 = null;
                        if (StringsKt__StringsKt.contains$default((CharSequence) enterFrom, (CharSequence) "homepage_playlet_tab", false, 2, (Object) null)) {
                            Activity topActivity = ActivityStack.getTopActivity();
                            if (topActivity == null) {
                                return false;
                            }
                            boolean z3 = topActivity instanceof IMainActivity;
                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                            if (topTabAbility != null) {
                                strCurrentShowTab = topTabAbility.currentShowTab(true);
                            } else {
                                strCurrentShowTab = null;
                            }
                            if (!TextUtils.equals(strCurrentShowTab, "homepage_playlet_stream") && !TextUtils.equals(strCurrentShowTab, "homepage_playlet_cinema")) {
                                z = false;
                            } else {
                                z = true;
                            }
                            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility != null) {
                                strCurrentShowTab2 = bottomTabAbility.currentShowTab();
                            }
                            boolean zAreEqual = Intrinsics.areEqual(strCurrentShowTab2, "homepage_home");
                            InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
                            if (homeSideBarAbility != null && homeSideBarAbility.LJIILIIL()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z3 || !zAreEqual || !z || z2) {
                                return false;
                            }
                            return true;
                        }
                        if (StringsKt__StringsKt.contains$default((CharSequence) enterFrom, (CharSequence) "playlet_center_page", false, 2, (Object) null)) {
                            IPlayletHelperService iPlayletHelperServiceLJJJI = PlayletHelperService.LJJJI();
                            if (iPlayletHelperServiceLJJJI == null) {
                                return false;
                            }
                            return iPlayletHelperServiceLJJJI.LJJIFFI();
                        }
                        if (!Intrinsics.areEqual(enterFrom, "leave_playlet_page_with_purchase_or_unlock_ads") && !StringsKt__StringsKt.contains$default((CharSequence) enterFrom, (CharSequence) "playlet_series", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) enterFrom, (CharSequence) "gd_label", false, 2, (Object) null)) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) enterFrom, (CharSequence) "personal_homepage_playlet_collection_tab", false, 2, (Object) null)) {
                                IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ();
                                if (iPlayletAppWidgetGuideServiceLJ == null) {
                                    return false;
                                }
                                return iPlayletAppWidgetGuideServiceLJ.LIZ();
                            }
                            if (!StringsKt__StringsKt.contains$default((CharSequence) enterFrom, (CharSequence) "widget_coin_task", false, 2, (Object) null) || ActivityStack.getTopActivity() == null) {
                                return false;
                            }
                            return true;
                        }
                        IPlayletHelperService iPlayletHelperServiceLJJJI2 = PlayletHelperService.LJJJI();
                        if (iPlayletHelperServiceLJJJI2 == null) {
                            return false;
                        }
                        return iPlayletHelperServiceLJJJI2.LJJIZ();
                    }
                };
            }

            @Override // X.AbstractC1110790eu2
            public final C1110980euL LJ(DesktopRequestData sceneDesktopRequestData, ChannelGuidePosition channelGuidePosition) {
                Intrinsics.checkNotNullParameter(sceneDesktopRequestData, "sceneDesktopRequestData");
                if (Intrinsics.areEqual(sceneDesktopRequestData.getEnterFrom(), "homepage_playlet_tab")) {
                    ChannelGuideType channelGuideType = ChannelGuideType.DESKTOP_GUIDE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(sceneDesktopRequestData.LIZ);
                    sb.append('_');
                    sb.append(sceneDesktopRequestData.getEnterFrom());
                    sb.append('_');
                    sb.append(sceneDesktopRequestData.LIZJ);
                    return new C1110980euL(channelGuideType, StringBuilderCache.release(sb), ChannelGuidePosition.TOP_BAR, "homepage_playlet_stream");
                }
                return super.LJ(sceneDesktopRequestData, channelGuidePosition);
            }
        }, new AbstractC1110790eu2() { // from class: X.0euo
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0evI
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        if (TextUtils.equals(sceneInfo.LIZLLL.getEnterFrom(), "finish_payment_page")) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Fragment fragmentPc1;
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        EzHomePage ezHomePage = EzHomePage.INSTANCE;
                        IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
                        if (iMFPageAbility != null) {
                            fragmentPc1 = iMFPageAbility.Pc1();
                        } else {
                            fragmentPc1 = null;
                        }
                        if (TextUtils.equals(sceneInfo.LIZLLL.getEnterFrom(), "homepage_fresh")) {
                            IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
                            if (iMFPageAbility2 != null && iMFPageAbility2.z70() && C2401111IsM.LIZIZ.LLLLIL(fragmentPc1, NearbyPageType.TAB_NEARBY)) {
                                return true;
                            }
                            return false;
                        }
                        if (TextUtils.equals(sceneInfo.LIZLLL.getEnterFrom(), "homepage_life")) {
                            IMFPageAbility iMFPageAbility3 = ezHomePage.getIMFPageAbility();
                            if (iMFPageAbility3 != null && iMFPageAbility3.F80() && C2401111IsM.LIZIZ.LLLLIL(fragmentPc1, NearbyPageType.TAB_GROUP_BUY)) {
                                return true;
                            }
                            return false;
                        }
                        if (TextUtils.equals(sceneInfo.LIZLLL.getEnterFrom(), "finish_payment_page")) {
                            return true;
                        }
                        return false;
                    }
                };
            }

            @Override // X.AbstractC1110790eu2
            public final C1110980euL LJ(DesktopRequestData sceneDesktopRequestData, ChannelGuidePosition channelGuidePosition) {
                String str;
                ChannelGuidePosition channelGuidePosition2;
                Intrinsics.checkNotNullParameter(sceneDesktopRequestData, "sceneDesktopRequestData");
                String enterFrom = sceneDesktopRequestData.getEnterFrom();
                if (!Intrinsics.areEqual(enterFrom, "finish_payment_page")) {
                    if (Intrinsics.areEqual(enterFrom, "homepage_fresh")) {
                        str = "homepage_nearby";
                    } else {
                        str = "homepage_groupon";
                    }
                    String strLJIJJLI = HomeTabServiceImpl.LIZ().LJIJJLI(str);
                    int iHashCode = strLJIJJLI.hashCode();
                    if (iHashCode != -1385390180) {
                        channelGuidePosition2 = iHashCode != 910467728 ? ChannelGuidePosition.TOP_BAR : ChannelGuidePosition.TOP_BAR;
                    } else if (!strLJIJJLI.equals("homepage_bottom")) {
                        channelGuidePosition2 = ChannelGuidePosition.OTHERS;
                    } else {
                        channelGuidePosition2 = ChannelGuidePosition.BOTTOM_BAR;
                    }
                    ChannelGuideType channelGuideType = ChannelGuideType.DESKTOP_GUIDE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(sceneDesktopRequestData.LIZ);
                    sb.append('_');
                    sb.append(sceneDesktopRequestData.getEnterFrom());
                    sb.append('_');
                    sb.append(sceneDesktopRequestData.LIZJ);
                    return new C1110980euL(channelGuideType, StringBuilderCache.release(sb), channelGuidePosition2, str);
                }
                return super.LJ(sceneDesktopRequestData, null);
            }
        }, new AbstractC1110790eu2() { // from class: X.0ev4
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0ev5
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }
                };
            }
        }, new AbstractC1110790eu2() { // from class: X.0eur
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0eut
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        DesktopRequestData desktopRequestData = sceneInfo.LIZLLL;
                        return C1BKS.b.LIZLLL(desktopRequestData.getEnterFrom(), desktopRequestData.LJI);
                    }
                };
            }

            {
                Bundle bundle = new Bundle();
                C1BKS.b.LJIIIZ(bundle);
                this.LJI = bundle;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
            @Override // X.AbstractC1110790eu2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1110980euL LJ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r8, com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "sceneDesktopRequestData"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r3 = r8.getEnterFrom()
                    int r1 = r3.hashCode()
                    r0 = 434833952(0x19eb0a20, float:2.430252E-23)
                    java.lang.String r2 = "homepage_hangout"
                    if (r1 == r0) goto Lc5
                    r0 = 625896011(0x254e6a4b, float:1.7903665E-16)
                    if (r1 == r0) goto Lce
                    r0 = 1861296810(0x6ef122aa, float:3.7313897E28)
                    if (r1 != r0) goto Ld4
                    java.lang.String r0 = "hangout_slide_stay"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto Ld4
                L26:
                    org.json.JSONObject r3 = r8.LJI
                    r1 = 1
                    if (r3 == 0) goto Lc0
                    java.lang.String r0 = "client_is_in_homepage"
                    boolean r0 = r3.optBoolean(r0)
                    if (r0 != r1) goto Lc0
                    java.lang.String r0 = "mob_page_enter_from"
                    java.lang.String r1 = r3.optString(r0)
                    int r0 = r1.length()
                    if (r0 == 0) goto L40
                    r2 = r1
                L40:
                    com.ss.android.ugc.aweme.homepage.api.IHomeTabService r0 = com.ss.android.ugc.aweme.homepage.tab.HomeTabServiceImpl.LIZ()
                    java.lang.String r1 = r0.LJIJJLI(r2)
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case -1385390180: goto Lb5;
                        case -1188378498: goto La9;
                        case 910467728: goto La0;
                        case 910948814: goto L97;
                        default: goto L4f;
                    }
                L4f:
                    com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r6 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition.OTHERS
                L51:
                    X.0euL r5 = new X.0euL
                    com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuideType r4 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuideType.DESKTOP_GUIDE
                    java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = r8.LIZ
                    r3.append(r0)
                    r1 = 95
                    r3.append(r1)
                    java.lang.String r0 = r8.getEnterFrom()
                    r3.append(r0)
                    r3.append(r1)
                    java.lang.String r0 = r8.LIZJ
                    r3.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
                    r5.<init>(r4, r0, r6, r2)
                L79:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "getChannelGuideConfig: requestData="
                    r1.append(r0)
                    r1.append(r8)
                    java.lang.String r0 = ", guideConfig="
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "hangout_widget"
                    com.bytedance.android.ug.Log.d(r0, r1)
                    return r5
                L97:
                    java.lang.String r0 = "homepage_xtab"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto Lb2
                    goto L4f
                La0:
                    java.lang.String r0 = "homepage_home"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto Lb2
                    goto L4f
                La9:
                    java.lang.String r0 = "homepage_hot_container"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto Lb2
                    goto L4f
                Lb2:
                    com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r6 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition.TOP_BAR
                    goto L51
                Lb5:
                    java.lang.String r0 = "homepage_bottom"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L4f
                    com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r6 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition.BOTTOM_BAR
                    goto L51
                Lc0:
                    X.0euL r5 = super.LJ(r8, r9)
                    goto L79
                Lc5:
                    java.lang.String r0 = "homepage_hangout_exit_inflow"
                    boolean r0 = r3.equals(r0)
                    if (r0 != 0) goto L26
                    goto Ld4
                Lce:
                    boolean r0 = r3.equals(r2)
                    if (r0 != 0) goto L26
                Ld4:
                    r0 = 0
                    X.0euL r5 = super.LJ(r8, r0)
                    goto L79
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1111300eur.LJ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData, com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition):X.0euL");
            }
        }, new AbstractC1110790eu2() { // from class: X.0euh
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0eug
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }
                };
            }
        }, new AbstractC1110790eu2() { // from class: X.0eun
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0evF
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Activity currentActivity;
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        String enterFrom = sceneInfo.LIZLLL.getEnterFrom();
                        switch (enterFrom.hashCode()) {
                            case -1858221346:
                                if (!enterFrom.equals("hotspot_tab_half_screen")) {
                                    return false;
                                }
                                break;
                            case -1521551398:
                                if (!enterFrom.equals("hot_search_combine")) {
                                    return false;
                                }
                                return true;
                            case -32900925:
                                if (!enterFrom.equals("hotspot_tab_image_snackbar")) {
                                    return false;
                                }
                                break;
                            case 1215664375:
                                if (!enterFrom.equals("hot_trending_page")) {
                                    return false;
                                }
                                return true;
                            case 1791383498:
                                if (!enterFrom.equals("hot_search_combine_snackbar") || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
                                    return false;
                                }
                                return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJLLL(currentActivity);
                            case 1910314069:
                                if (!enterFrom.equals("hot_search_combine_card")) {
                                    return false;
                                }
                                return true;
                            default:
                                return false;
                        }
                        IHotSpotFeedService.Companion.getClass();
                        return C1331610keC.LIZIZ.isHotSpotChannelShowing();
                    }
                };
            }

            @Override // X.AbstractC1110790eu2
            public final C1110980euL LJ(DesktopRequestData sceneDesktopRequestData, ChannelGuidePosition channelGuidePosition) {
                ChannelGuidePosition channelGuidePosition2;
                Intrinsics.checkNotNullParameter(sceneDesktopRequestData, "sceneDesktopRequestData");
                String enterFrom = sceneDesktopRequestData.getEnterFrom();
                if (!Intrinsics.areEqual(enterFrom, "hotspot_tab_image_snackbar") && !Intrinsics.areEqual(enterFrom, "hotspot_tab_half_screen")) {
                    return super.LJ(sceneDesktopRequestData, null);
                }
                String strLJIJJLI = HomeTabServiceImpl.LIZ().LJIJJLI("homepage_pad_hot");
                int iHashCode = strLJIJJLI.hashCode();
                if (iHashCode != -1385390180) {
                    channelGuidePosition2 = iHashCode != 910467728 ? ChannelGuidePosition.TOP_BAR : ChannelGuidePosition.TOP_BAR;
                } else if (!strLJIJJLI.equals("homepage_bottom")) {
                    channelGuidePosition2 = ChannelGuidePosition.OTHERS;
                } else {
                    channelGuidePosition2 = ChannelGuidePosition.BOTTOM_BAR;
                }
                ChannelGuideType channelGuideType = ChannelGuideType.DESKTOP_GUIDE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(sceneDesktopRequestData.LIZ);
                sb.append('_');
                sb.append(sceneDesktopRequestData.getEnterFrom());
                sb.append('_');
                sb.append(sceneDesktopRequestData.LIZJ);
                return new C1110980euL(channelGuideType, StringBuilderCache.release(sb), channelGuidePosition2, "homepage_pad_hot");
            }
        }, new AbstractC1110790eu2() { // from class: X.0euU
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0evG
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK sceneInfo, C1110610etk c1110610etk) {
                        String strOptString;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        JSONObject jSONObject = sceneInfo.LIZLLL.LJI;
                        if (jSONObject != null && (strOptString = jSONObject.optString("conversation_id")) != null && strOptString.length() != 0) {
                            return C20553215Nv.LIZIZ.LJJIII().LJIIIZ(context, strOptString);
                        }
                        C20553215Nv.LIZIZ.LJJIIZI("ImStreakPetSceneStrategyConfig getSceneInjectViewInfo conversationId is empty");
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        String strOptString;
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        JSONObject jSONObject = sceneInfo.LIZLLL.LJI;
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString("conversation_id");
                        } else {
                            strOptString = null;
                        }
                        String str = sceneInfo.LIZLLL.LIZLLL;
                        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ImStreakPetSceneStrategyConfig canExecute start passControlLevel:");
                        sb.append(str);
                        c20553215Nv.LJJIIZI(StringBuilderCache.release(sb));
                        if (strOptString != null && strOptString.length() != 0) {
                            if (Intrinsics.areEqual(str, "passAll") || c20553215Nv.LJJIII().LJII(strOptString, false)) {
                                return true;
                            }
                            c20553215Nv.LJJIIZI("ImStreakPetSceneStrategyConfig canExecute canShowStreakPetWidgetGuide is false");
                            return false;
                        }
                        c20553215Nv.LJJIIZI("ImStreakPetSceneStrategyConfig canExecute conversationId is empty");
                        return false;
                    }
                };
            }

            @Override // X.AbstractC1110790eu2
            public final C1110980euL LJ(DesktopRequestData sceneDesktopRequestData, ChannelGuidePosition channelGuidePosition) {
                ChannelGuidePosition channelGuidePosition2;
                Intrinsics.checkNotNullParameter(sceneDesktopRequestData, "sceneDesktopRequestData");
                String strLJIJJLI = HomeTabServiceImpl.LIZ().LJIJJLI("homepage_notification");
                if (Intrinsics.areEqual(sceneDesktopRequestData.getEnterFrom(), "im_streak_pet_widget_guide_lynx")) {
                    channelGuidePosition2 = ChannelGuidePosition.OTHERS;
                } else {
                    int iHashCode = strLJIJJLI.hashCode();
                    if (iHashCode == -1385390180) {
                        if (!strLJIJJLI.equals("homepage_bottom")) {
                            channelGuidePosition2 = ChannelGuidePosition.OTHERS;
                        } else {
                            channelGuidePosition2 = ChannelGuidePosition.BOTTOM_BAR;
                        }
                    } else {
                        channelGuidePosition2 = iHashCode != 910467728 ? ChannelGuidePosition.TOP_BAR : ChannelGuidePosition.TOP_BAR;
                    }
                }
                return new C1110980euL(ChannelGuideType.DESKTOP_GUIDE, sceneDesktopRequestData.LIZ + '_' + sceneDesktopRequestData.getEnterFrom() + '_' + sceneDesktopRequestData.LIZJ, channelGuidePosition2, "homepage_notification");
            }
        }, new AbstractC1110790eu2() { // from class: X.0euz
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0ev0
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }
                };
            }
        }, new AbstractC1110790eu2() { // from class: X.0evC
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0evD
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }
                };
            }
        });
        if (((Number) FamiliarDesktopIconStyleExperiment.LIZ.getValue()).intValue() > 0) {
            listMutableListOf.add(new C1111350euw());
        }
        listMutableListOf.add(new AbstractC1110790eu2() { // from class: X.0euj
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0eui
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }
                };
            }
        });
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMarketingUGProviderService.class, false);
        if (serviceFromMap != null) {
            iMarketingUGProviderServiceLIZJ = (IMarketingUGProviderService) serviceFromMap;
        } else {
            iMarketingUGProviderServiceLIZJ = MarketingUGProviderService.LIZJ();
        }
        if (iMarketingUGProviderServiceLIZJ != null) {
            listMutableListOf.add(iMarketingUGProviderServiceLIZJ.LIZ());
        }
        IMLVideoChannelService.LIZ.getClass();
        if (C1268960j19.LIZ().LJJIJ() && ((Boolean) MLVideoChannelDesktopGuideExp.LIZ.getValue()).booleanValue()) {
            listMutableListOf.add(new AbstractC1110790eu2() { // from class: X.0eup
                @Override // X.AbstractC1110330etI
                public final InterfaceC1110450etU LIZ() {
                    return new InterfaceC1110450etU() { // from class: X.0euu
                        @Override // X.InterfaceC1110450etU
                        public final void LJ(DesktopRequestData desktopRequestData) {
                            Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                        }

                        @Override // X.InterfaceC1110450etU
                        public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                            Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                            return false;
                        }

                        @Override // X.InterfaceC1110450etU
                        public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                            C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                        }

                        @Override // X.InterfaceC1110450etU
                        public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                            C1110660etp.LIZJ(context, c1110350etK);
                            return null;
                        }

                        @Override // X.InterfaceC1110450etU
                        public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                            C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                            return false;
                        }

                        @Override // X.InterfaceC1110450etU
                        public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                            Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                            Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                            IMLVideoChannelService.LIZ.getClass();
                            return C1268960j19.LIZ().LJJIJLIJ();
                        }
                    };
                }

                @Override // X.AbstractC1110790eu2
                public final C1110980euL LJ(DesktopRequestData sceneDesktopRequestData, ChannelGuidePosition channelGuidePosition) {
                    ChannelGuidePosition channelGuidePosition2;
                    Intrinsics.checkNotNullParameter(sceneDesktopRequestData, "sceneDesktopRequestData");
                    String strLJIJJLI = HomeTabServiceImpl.LIZ().LJIJJLI("homepage_mediumvideo");
                    int iHashCode = strLJIJJLI.hashCode();
                    if (iHashCode != -1385390180) {
                        channelGuidePosition2 = iHashCode != 910467728 ? ChannelGuidePosition.TOP_BAR : ChannelGuidePosition.TOP_BAR;
                    } else if (!strLJIJJLI.equals("homepage_bottom")) {
                        channelGuidePosition2 = ChannelGuidePosition.OTHERS;
                    } else {
                        channelGuidePosition2 = ChannelGuidePosition.BOTTOM_BAR;
                    }
                    ChannelGuideType channelGuideType = ChannelGuideType.DESKTOP_GUIDE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(sceneDesktopRequestData.LIZ);
                    sb.append('_');
                    sb.append(sceneDesktopRequestData.getEnterFrom());
                    sb.append('_');
                    sb.append(sceneDesktopRequestData.LIZJ);
                    String strRelease = StringBuilderCache.release(sb);
                    if (channelGuidePosition == null) {
                        channelGuidePosition = channelGuidePosition2;
                    }
                    return new C1110980euL(channelGuideType, strRelease, channelGuidePosition, "homepage_mediumvideo");
                }
            });
        }
        listMutableListOf.add(new AbstractC1110790eu2() { // from class: X.0ev3
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0evE
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        getClass();
                        if (!Intrinsics.areEqual(sceneInfo.LIZLLL.getEnterFrom(), "search_page") || !ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZI(sceneInfo.LIZLLL.getEnterFrom())) {
                            if (Intrinsics.areEqual(sceneInfo.LIZLLL.getEnterFrom(), "search_result_page") && ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZI(sceneInfo.LIZLLL.getEnterFrom())) {
                                return true;
                            }
                            return false;
                        }
                        return true;
                    }
                };
            }
        });
        listMutableListOf.add(new AbstractC1110790eu2() { // from class: X.0ev1
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0ev2
                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        getClass();
                        if (!Intrinsics.areEqual(sceneInfo.LIZLLL.getEnterFrom(), "ai_message") && !Intrinsics.areEqual(sceneInfo.LIZLLL.getEnterFrom(), "ai_chat_setting")) {
                            return false;
                        }
                        return true;
                    }
                };
            }
        });
        listMutableListOf.add(new AbstractC1110790eu2() { // from class: X.0euf
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0eue
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }
                };
            }
        });
        listMutableListOf.add(new AbstractC1110790eu2() { // from class: X.0eul
            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                return new InterfaceC1110450etU() { // from class: X.0euk
                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return true;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }
                };
            }
        });
        if (JXFollowWidgetInstallExp.LIZ()) {
            listMutableListOf.add(new AbstractC1110790eu2() { // from class: X.0evA
                @Override // X.AbstractC1110330etI
                public final InterfaceC1110450etU LIZ() {
                    return new InterfaceC1110450etU() { // from class: X.0evB
                        @Override // X.InterfaceC1110450etU
                        public final void LJ(DesktopRequestData desktopRequestData) {
                            Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                        }

                        @Override // X.InterfaceC1110450etU
                        public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                            Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                            return false;
                        }

                        @Override // X.InterfaceC1110450etU
                        public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                            C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
                        }

                        @Override // X.InterfaceC1110450etU
                        public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                            C1110660etp.LIZJ(context, c1110350etK);
                            return null;
                        }

                        @Override // X.InterfaceC1110450etU
                        public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                            C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                            return false;
                        }

                        @Override // X.InterfaceC1110450etU
                        public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                            Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                            Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                            if (JXFollowWidgetInstallExp.LIZ() && Intrinsics.areEqual(sceneInfo.LIZLLL.getEnterFrom(), "homepage_follow")) {
                                return true;
                            }
                            return false;
                        }
                    };
                }
            });
        }
        return listMutableListOf;
    }
}
