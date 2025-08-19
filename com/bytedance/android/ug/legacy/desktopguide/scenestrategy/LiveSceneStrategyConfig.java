package com.bytedance.android.ug.legacy.desktopguide.scenestrategy;

import X.AbstractC1110790eu2;
import X.C03OR;
import X.C1110340etJ;
import X.C1110350etK;
import X.C1110520etb;
import X.C1110580eth;
import X.C1110610etk;
import X.C1110660etp;
import X.C1117860f5R;
import X.C441330HCe;
import X.C441750HDu;
import X.C442040HEx;
import X.C928740aAP;
import X.InterfaceC1110450etU;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppInstallType;
import com.bytedance.dux.tools.ToolsExtKt;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class LiveSceneStrategyConfig extends AbstractC1110790eu2 {
    public LiveSceneStrategyConfig() {
        super("live_desktop_business");
    }

    @Override // X.AbstractC1110330etI
    public final InterfaceC1110450etU LIZ() {
        return new InterfaceC1110450etU() { // from class: com.bytedance.android.ug.legacy.desktopguide.scenestrategy.LiveSceneStrategyConfig$getShowInterceptor$1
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
                                    if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName7, (CharSequence) "detail.ui.LiveDetailActivity", false, 2, (Object) null)) {
                                        String localClassName8 = activity.getLocalClassName();
                                        Intrinsics.checkNotNullExpressionValue(localClassName8, "getLocalClassName(...)");
                                        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName8, (CharSequence) "live.LiveShortVideoActivity", false, 2, (Object) null)) {
                                            String localClassName9 = activity.getLocalClassName();
                                            Intrinsics.checkNotNullExpressionValue(localClassName9, "getLocalClassName(...)");
                                            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName9, (CharSequence) "live.LiveBgBroadcastActivity", false, 2, (Object) null) || C928740aAP.LIZIZ(-1L)) {
                                                return false;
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
                if (Intrinsics.areEqual(desktopInstallConfig.LIZLLL(), DesktopAppInstallType.WIDGET.getType())) {
                    AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(desktopInstallConfig.LIZIZ());
                    if (appWidgetKeyLIZIZ != null) {
                        AppWidgetUtils.LIZ.getClass();
                        AppWidgetUtils.LIZIZ().getClass();
                        return InstallStatusUtil.LJIIIIZZ(appWidgetKeyLIZIZ);
                    }
                    return false;
                }
                String str = "";
                if (Intrinsics.areEqual(desktopInstallConfig.LIZLLL(), DesktopAppInstallType.MICRO.getType())) {
                    if (desktopInstallConfig instanceof C1110580eth) {
                        C441750HDu c441750HDu = C442040HEx.LIZ;
                        String strLJIIIIZZ = ((C1110580eth) desktopInstallConfig).LJIIIIZZ();
                        if (strLJIIIIZZ != null) {
                            str = strLJIIIIZZ;
                        }
                        c441750HDu.getClass();
                        return C441750HDu.LIZ(str);
                    }
                    return false;
                }
                if (Build.VERSION.SDK_INT >= 26 && Intrinsics.areEqual(desktopInstallConfig.LIZLLL(), DesktopAppInstallType.SHORTCUT.getType())) {
                    C441330HCe c441330HCe = C442040HEx.LIZIZ;
                    String strLIZIZ = desktopInstallConfig.LIZIZ();
                    if (strLIZIZ != null) {
                        str = strLIZIZ;
                    }
                    c441330HCe.getClass();
                    return C441330HCe.LIZ(str);
                }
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
                int iHashCode = enterFrom.hashCode();
                if (iHashCode != -1841836858) {
                    if (iHashCode != -1619900752) {
                        if (iHashCode == -130212943 && enterFrom.equals("panel_desktop_item")) {
                            Activity topActivity = ActivityStack.getTopActivity();
                            if (topActivity == null) {
                                return false;
                            }
                            if (LJFF(sceneInfo.LIZLLL, desktopInstallConfig)) {
                                ToolsExtKt.runInUIThread(new ALambdaS856S0100000_25(topActivity, 15));
                            }
                            if (Intrinsics.areEqual(desktopInstallConfig.LIZJ(), "pip_window")) {
                                return true;
                            }
                            return LJI(topActivity);
                        }
                    } else if (enterFrom.equals("homepage_tablive")) {
                        Activity topActivity2 = ActivityStack.getTopActivity();
                        if (topActivity2 != null && !LJI(topActivity2) && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.ju0()) {
                            return true;
                        }
                        return false;
                    }
                } else if (enterFrom.equals("leave_live_room")) {
                    Activity topActivity3 = ActivityStack.getTopActivity();
                    if (topActivity3 == null) {
                        return false;
                    }
                    return LJI(topActivity3);
                }
                if (Math.abs(System.currentTimeMillis() - C03OR.b) >= 3000) {
                    return true;
                }
                return false;
            }
        };
    }
}
