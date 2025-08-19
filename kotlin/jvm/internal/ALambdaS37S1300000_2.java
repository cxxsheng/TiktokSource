package kotlin.jvm.internal;

import X.C04CH;
import X.C1126770fJo;
import X.C1126800fJr;
import X.C1284704te;
import X.C1284804tf;
import X.C1328630kZO;
import X.C938603ev;
import X.InterfaceC1126790fJq;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.popup.gold.PendantClosedSignalCollectDialog;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ALambdaS37S1300000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S1300000_2 aLambdaS37S1300000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1328630kZO c1328630kZO = (C1328630kZO) aLambdaS37S1300000_2.l3;
        Map map = (Map) aLambdaS37S1300000_2.l2;
        c1328630kZO.getClass();
        C1328630kZO.LJFF(map, true);
        C1328630kZO c1328630kZO2 = (C1328630kZO) aLambdaS37S1300000_2.l3;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS37S1300000_2.l1;
        String str = aLambdaS37S1300000_2.s0;
        Map map2 = (Map) aLambdaS37S1300000_2.l2;
        c1328630kZO2.getClass();
        C1328630kZO.LJI(fragmentActivity, str, map2);
        DuxPopupNotice duxPopupNotice = ((C1328630kZO) aLambdaS37S1300000_2.l3).b;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S1300000_2 aLambdaS37S1300000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1328630kZO c1328630kZO = (C1328630kZO) aLambdaS37S1300000_2.l3;
        Map map = (Map) aLambdaS37S1300000_2.l2;
        c1328630kZO.getClass();
        C1328630kZO.LJFF(map, true);
        C1328630kZO c1328630kZO2 = (C1328630kZO) aLambdaS37S1300000_2.l3;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS37S1300000_2.l1;
        String str = aLambdaS37S1300000_2.s0;
        Map map2 = (Map) aLambdaS37S1300000_2.l2;
        c1328630kZO2.getClass();
        C1328630kZO.LJI(fragmentActivity, str, map2);
        DuxPopupNotice duxPopupNotice = ((C1328630kZO) aLambdaS37S1300000_2.l3).b;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S1300000_2 aLambdaS37S1300000_2, Object obj) {
        Intrinsics.checkNotNullParameter((DuxPopupNotice) obj, "<this>");
        C1328630kZO c1328630kZO = (C1328630kZO) aLambdaS37S1300000_2.l3;
        Map map = (Map) aLambdaS37S1300000_2.l2;
        c1328630kZO.getClass();
        C1328630kZO.LJFF(map, true);
        C1328630kZO c1328630kZO2 = (C1328630kZO) aLambdaS37S1300000_2.l3;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS37S1300000_2.l1;
        String str = aLambdaS37S1300000_2.s0;
        Map map2 = (Map) aLambdaS37S1300000_2.l2;
        c1328630kZO2.getClass();
        C1328630kZO.LJI(fragmentActivity, str, map2);
        DuxPopupNotice duxPopupNotice = ((C1328630kZO) aLambdaS37S1300000_2.l3).b;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S1300000_2 aLambdaS37S1300000_2, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText(aLambdaS37S1300000_2.s0);
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((FragmentActivity) aLambdaS37S1300000_2.l1, R.color.__res_0x7f060280));
        duxButton.setTextSize(2, 15.0f);
        IMExtKt.LJIIL((int) C938603ev.LIZ(12), duxButton);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2((Function0) aLambdaS37S1300000_2.l2, (DuxPopupNotice.Builder) aLambdaS37S1300000_2.l3, 926));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS37S1300000_2 aLambdaS37S1300000_2, Object obj) {
        List<C1284704te> listLIZIZ;
        C1284704te c1284704te;
        String strLIZJ;
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        final CoinPendantView coinPendantView = (CoinPendantView) aLambdaS37S1300000_2.l3;
        View view = (View) aLambdaS37S1300000_2.l2;
        final C04CH c04ch = (C04CH) aLambdaS37S1300000_2.l1;
        coinPendantView.getClass();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("CoinPendantView", "showSignalCollectedDialog");
        C1284804tf c1284804tfLIZJ = c04ch.LIZJ();
        if (c1284804tfLIZJ != null && (listLIZIZ = c1284804tfLIZJ.LIZIZ()) != null && (c1284704te = (C1284704te) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, 0)) != null && (strLIZJ = c1284704te.LIZJ()) != null && strLIZJ.length() != 0) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PendantClosedSignalCollectDialog(context, c04ch, new Function3<Integer, Integer, String, Unit>() { // from class: com.ss.android.ugc.campaign.coin.pendant.CoinPendantView$showSignalCollectedDialog$dialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, String str) {
                    Integer numLIZIZ;
                    int iIntValue = num.intValue();
                    int iIntValue2 = num2.intValue();
                    String toast = str;
                    Intrinsics.checkNotNullParameter(toast, "toast");
                    if (iIntValue != 0) {
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                coinPendantView.changePendantStatus(1, "snackbar");
                                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("showSignalCollectedDialog, optionAction=");
                                sb.append(iIntValue);
                                sb.append(", edge coin");
                                campaignLogger2.i("CoinPendantView", StringBuilderCache.release(sb));
                            } else {
                                if (toast.length() > 0) {
                                    InterfaceC1126790fJq.LIZ.getClass();
                                    InterfaceC1126790fJq interfaceC1126790fJqLIZ = C1126800fJr.LIZ();
                                    if (interfaceC1126790fJqLIZ != null) {
                                        ((C1126770fJo) interfaceC1126790fJqLIZ).LIZLLL(coinPendantView.getContext(), toast, false);
                                    }
                                    CoinHideManager.LIZLLL(toast);
                                }
                                Integer numLIZ = c04ch.LIZ();
                                if (numLIZ != null && numLIZ.intValue() == 1) {
                                    CoinHideManager.LIZ = true;
                                    CoinGlobalManager.LIZ().setUserClose(false, false, true);
                                } else {
                                    coinPendantView.changePendantStatus(0, "snackbar");
                                }
                                CampaignLogger.INSTANCE.i("CoinPendantView", "showSignalCollectedDialog, reShow pendant");
                            }
                        } else {
                            Integer numLIZ2 = c04ch.LIZ();
                            if (numLIZ2 != null && numLIZ2.intValue() == 1 && (numLIZIZ = c04ch.LIZIZ()) != null && numLIZIZ.intValue() == iIntValue2) {
                                if (toast.length() > 0) {
                                    InterfaceC1126790fJq.LIZ.getClass();
                                    InterfaceC1126790fJq interfaceC1126790fJqLIZ2 = C1126800fJr.LIZ();
                                    if (interfaceC1126790fJqLIZ2 != null) {
                                        ((C1126770fJo) interfaceC1126790fJqLIZ2).LIZLLL(coinPendantView.getContext(), toast, false);
                                    }
                                    CoinHideManager.LIZLLL(toast);
                                }
                                CampaignLogger.INSTANCE.i("CoinPendantView", "showSignalCollectedDialog, hide already");
                            } else {
                                CoinHideManager.LIZIZ(iIntValue2, null, true);
                                CampaignLogger.INSTANCE.i("CoinPendantView", "showSignalCollectedDialog, hide coin");
                            }
                        }
                    } else {
                        if (toast.length() > 0) {
                            InterfaceC1126790fJq.LIZ.getClass();
                            InterfaceC1126790fJq interfaceC1126790fJqLIZ3 = C1126800fJr.LIZ();
                            if (interfaceC1126790fJqLIZ3 != null) {
                                ((C1126770fJo) interfaceC1126790fJqLIZ3).LIZLLL(coinPendantView.getContext(), toast, false);
                            }
                            CoinHideManager.LIZLLL(toast);
                        }
                        Integer numLIZ3 = c04ch.LIZ();
                        if (numLIZ3 != null && numLIZ3.intValue() == 1) {
                            CoinHideManager.LIZIZ = true;
                            CoinHideManager.LIZ = true;
                            CoinGlobalManager.LIZ().setUserClose(false, false, true);
                        } else {
                            coinPendantView.changePendantStatus(1, "snackbar");
                            CampaignLogger.INSTANCE.i("CoinPendantView", "showSignalCollectedDialog, edge coin");
                        }
                    }
                    return Unit.INSTANCE;
                }
            }));
        } else {
            campaignLogger.e("CoinPendantView", "showSignalCollectedDialog, first option text is null or empty");
        }
        String snackBarName = aLambdaS37S1300000_2.s0;
        Intrinsics.checkNotNullParameter(snackBarName, "snackBarName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("snack_bar_name", snackBarName);
        eventMapBuilderNewBuilder.appendParam("position", "feed");
        eventMapBuilderNewBuilder.appendParam("click_target", "major");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("task_snack_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobTaskSnackBarCLick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S1300000_2(C1328630kZO c1328630kZO, C1328630kZO c1328630kZO2, Map<String, String> map, FragmentActivity fragmentActivity, String str) {
        super(1);
        this.$t = str;
        this.l3 = c1328630kZO;
        this.l2 = c1328630kZO2;
        this.l1 = map;
        this.s0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S1300000_2(String str, String str2, FragmentActivity fragmentActivity, Function0<Unit> function0, DuxPopupNotice.Builder builder) {
        super(1);
        this.$t = builder;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = fragmentActivity;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S1300000_2(CoinPendantView coinPendantView, View view, C04CH c04ch, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = coinPendantView;
        this.l2 = view;
        this.l1 = c04ch;
        this.s0 = str;
    }
}
