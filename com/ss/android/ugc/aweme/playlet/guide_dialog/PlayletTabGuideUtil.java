package com.ss.android.ugc.aweme.playlet.guide_dialog;

import X.AnonymousClass1017;
import X.C1697090u9g;
import X.C1919060zvh;
import X.C192230102f;
import X.InterfaceC2168508Uu;
import Y.AConsumerS125S0100000_38;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.playlet.guide_dialog.PlayletTabGuideUtil;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PlayletTabGuideUtil {
    public static final PlayletTabGuideUtil INSTANCE = new PlayletTabGuideUtil();
    public static Disposable backDialogDisposable;
    public static C1919060zvh backGuideDialogConfigData;
    public static Disposable collectDialogDisposable;
    public static C1919060zvh collectGuideDialogConfigData;

    public final boolean canShowCollectGuideDialog() {
        if (PlayletTabRevisitGuideStrategy.INSTANCE.canShowPlayletTabGuideDialog(RevisitGuideDialogType.COLLECT_TIPS_TYPE) && collectGuideDialogConfigData != null) {
            return true;
        }
        return false;
    }

    public final void preloadBackGuideConfigData() {
        Disposable disposableSubscribe;
        if (PlayletTabRevisitGuideStrategy.INSTANCE.canShowPlayletTabGuideDialog(RevisitGuideDialogType.SERIES_INNER_BACK_TIPS_TYPE) && backGuideDialogConfigData == null && backDialogDisposable == null) {
            ALog.i("PlayletTabGuideUtil", "preloadBackGuideConfigData");
            PlayletTabDataPreload playletTabDataPreload = PlayletTabDataPreload.LIZ;
            Observable observableLIZJ = PlayletTabDataPreload.LIZJ("series_tab_guide", "series_tab_guide_aweme");
            if (observableLIZJ != null) {
                disposableSubscribe = observableLIZJ.subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(320), 109), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(321), 109));
            } else {
                disposableSubscribe = null;
            }
            backDialogDisposable = disposableSubscribe;
        }
    }

    public final void preloadCollectGuideConfigData() {
        Disposable disposableSubscribe;
        if (PlayletTabRevisitGuideStrategy.INSTANCE.canShowPlayletTabGuideDialog(RevisitGuideDialogType.COLLECT_TIPS_TYPE) && collectGuideDialogConfigData == null && collectDialogDisposable == null) {
            ALog.i("PlayletTabGuideUtil", "preloadCollectGuideConfigData");
            PlayletTabDataPreload playletTabDataPreload = PlayletTabDataPreload.LIZ;
            Observable observableLIZJ = PlayletTabDataPreload.LIZJ("series_tab_guide", "series_tab_guide_collect");
            if (observableLIZJ != null) {
                disposableSubscribe = observableLIZJ.subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(322), 109), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(323), 109));
            } else {
                disposableSubscribe = null;
            }
            collectDialogDisposable = disposableSubscribe;
        }
    }

    public final String getFirstPageOpenWay(RevisitGuideDialogType revisitGuideDialogType) {
        int i = AnonymousClass1017.LIZ[revisitGuideDialogType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return "pop_up_favourite_playlet";
            }
            throw new NoWhenBranchMatchedException();
        }
        return "pop_up_playlet_back";
    }

    public final boolean canShowBackGuideDialog(String str, long j) {
        if (TextUtils.equals(str, "playlet") && j > 0 && System.currentTimeMillis() - j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT && PlayletTabRevisitGuideStrategy.INSTANCE.canShowPlayletTabGuideDialog(RevisitGuideDialogType.SERIES_INNER_BACK_TIPS_TYPE) && backGuideDialogConfigData != null) {
            return true;
        }
        return false;
    }

    public final void mobGuideDialogShow(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("popup_type", str3);
        C1697090u9g.LJIILJJIL(str, "playlet_tab_popup_guide_show", eventMapBuilderNewBuilder.builder(), null, null);
    }

    public final void mobGuideDialogClick(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("popup_type", str3);
        eventMapBuilderNewBuilder.appendParam("button_type", str4);
        C1697090u9g.LJIILJJIL(str, "playlet_tab_popup_guide_click", eventMapBuilderNewBuilder.builder(), null, null);
    }

    public final void showGuideDialog(FragmentActivity activity, String enterFrom, String str, String str2, RevisitGuideDialogType popupType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        int i = AnonymousClass1017.LIZ[popupType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C1919060zvh c1919060zvh = collectGuideDialogConfigData;
                if (c1919060zvh != null) {
                    INSTANCE.createGuideDialog(activity, enterFrom, str, str2, popupType, c1919060zvh);
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        C1919060zvh c1919060zvh2 = backGuideDialogConfigData;
        if (c1919060zvh2 == null) {
            return;
        }
        INSTANCE.createGuideDialog(activity, enterFrom, str, str2, popupType, c1919060zvh2);
    }

    private final DialogFragment createGuideDialog(final FragmentActivity activity, final String str, final String str2, final String str3, final RevisitGuideDialogType revisitGuideDialogType, C1919060zvh halfScreenGuideData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createGuideDialog, ");
        sb.append(revisitGuideDialogType.getValue());
        ALog.i("PlayletTabGuideUtil", StringBuilderCache.release(sb));
        PlayletTabRevisitGuideStrategy.INSTANCE.recordPlayletTabGuideDialogShown(revisitGuideDialogType);
        C192230102f c192230102f = PlayletHalfScreenGuideDialog.Companion;
        InterfaceC2168508Uu interfaceC2168508Uu = new InterfaceC2168508Uu() { // from class: X.102e
            @Override // X.InterfaceC2168508Uu
            public final void onGuideShow() {
                PlayletTabGuideUtil.INSTANCE.mobGuideDialogShow(str, str2, revisitGuideDialogType.getValue());
            }

            @Override // X.InterfaceC2168508Uu
            public final void LIZ(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                PlayletTabGuideUtil playletTabGuideUtil = PlayletTabGuideUtil.INSTANCE;
                playletTabGuideUtil.mobGuideDialogClick(str, str2, revisitGuideDialogType.getValue(), type);
                if (Intrinsics.areEqual(type, "look")) {
                    PlayletTabLogger.LJII.postValue(Boolean.TRUE);
                    FragmentActivity fragmentActivity = activity;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("aweme://land_tab?tabid=homepage_playlet_stream&from=");
                    sb2.append(playletTabGuideUtil.getFirstPageOpenWay(revisitGuideDialogType));
                    sb2.append("&guide_series_id_list=");
                    String str4 = str3;
                    if (str4 == null) {
                        str4 = "";
                    }
                    sb2.append(str4);
                    SmartRouter.buildRoute(fragmentActivity, StringBuilderCache.release(sb2)).open();
                }
            }
        };
        c192230102f.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(halfScreenGuideData, "halfScreenGuideData");
        PlayletHalfScreenGuideDialog playletHalfScreenGuideDialog = new PlayletHalfScreenGuideDialog();
        playletHalfScreenGuideDialog.popType = revisitGuideDialogType;
        playletHalfScreenGuideDialog.halfScreenGuideData = halfScreenGuideData;
        playletHalfScreenGuideDialog.listener = interfaceC2168508Uu;
        playletHalfScreenGuideDialog.show(activity.getSupportFragmentManager(), "");
        return playletHalfScreenGuideDialog;
    }
}
