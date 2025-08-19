package kotlin.jvm.internal;

import X.AnonymousClass1258;
import X.C0HF5;
import X.C0WUC;
import X.C124W;
import X.C12XM;
import X.C19602411fv;
import X.C19688311tm;
import X.C197347123a;
import X.C197349123c;
import X.C2546809rj;
import X.C826900WPd;
import X.C959200axX;
import X.InterfaceC197421125w;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.CloudGameQueueBanner;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.CloudGameQueueBannerInfo;
import com.bytedance.android.gamecp_business_impl.service.model.GameCpInnerPushInfo;
import com.bytedance.android.gamecp_business_impl.service.ui.GameCpInnerPushView;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public class ALambdaS1024S0100000_39 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1024S0100000_39(Function4 function4, Function4<? super Integer, ? super C959200axX, ? super String, ? super String, Unit> function42) {
        super(3);
        this.$t = function42;
        this.l0 = function4;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1024S0100000_39(OtherAnchor otherAnchor, int i) {
        super(3);
        this.$t = i;
        this.l0 = otherAnchor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1024S0100000_39(DebugPanelManager debugPanelManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = debugPanelManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1024S0100000_39(Function3 function3, Function3<? super GameIntroduceCardItem, ? super Boolean, ? super Pair<Long, Long>, Unit> function32) {
        super(3);
        this.$t = function32;
        this.l0 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1024S0100000_39(CloudGamePlayEventHelper cloudGamePlayEventHelper, int i) {
        super(3);
        this.$t = i;
        this.l0 = cloudGamePlayEventHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1024S0100000_39(SwitchNetNoticeBannerNB switchNetNoticeBannerNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = switchNetNoticeBannerNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1024S0100000_39(GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2, int i) {
        super(3);
        this.$t = i;
        this.l0 = gamePromoteCommentDetailAdapterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1024S0100000_39(CloudGameQueueBanner cloudGameQueueBanner, int i) {
        super(3);
        this.$t = i;
        this.l0 = cloudGameQueueBanner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1024S0100000_39(GameCpInnerPushView gameCpInnerPushView, int i) {
        super(3);
        this.$t = i;
        this.l0 = gameCpInnerPushView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Pair preloadDuration = (Pair) obj3;
        Intrinsics.checkNotNullParameter(preloadDuration, "preloadDuration");
        ((Function3) aLambdaS1024S0100000_39.l0).invoke((GameIntroduceCardItem) obj, Boolean.valueOf(zBooleanValue), preloadDuration);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        IMergeMiniGameService service = MiniGameServiceProxy.inst().getService();
        if (service != null) {
            service.preloadMiniApp(str3);
        }
        ((OtherAnchor) aLambdaS1024S0100000_39.l0).LJJJLL("mp_show", str, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        ((OtherAnchor) aLambdaS1024S0100000_39.l0).LJJJLL("mp_click", (String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        Function0<Unit> bannerClickListener;
        CloudGameQueueBanner cloudGameQueueBanner = (CloudGameQueueBanner) aLambdaS1024S0100000_39.l0;
        CloudGameQueueBannerInfo cloudGameQueueBannerInfo = cloudGameQueueBanner.a;
        if (cloudGameQueueBannerInfo != null && (bannerClickListener = cloudGameQueueBannerInfo.getBannerClickListener()) != null) {
            bannerClickListener.invoke();
        }
        BaseBannerView.dismiss$default(cloudGameQueueBanner, false, false, null, 7, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        C12XM c12xm = GameCpInnerPushView.Companion;
        GameCpInnerPushInfo gameCpInnerPushInfo = ((GameCpInnerPushView) aLambdaS1024S0100000_39.l0).mInfo;
        c12xm.getClass();
        C12XM.LIZ(gameCpInnerPushInfo);
        Intent intent = new Intent("android.settings.INTERNAL_STORAGE_SETTINGS");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
        }
        ((GameCpInnerPushView) aLambdaS1024S0100000_39.l0).logInnerPush("click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        C959200axX c959200axX = (C959200axX) obj;
        String str = (String) obj2;
        String str2 = (String) obj3;
        if (c959200axX == null) {
            C197347123a.LIZ("CGLocationProvider", "location == null");
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11107e), 0);
        }
        ((Function4) aLambdaS1024S0100000_39.l0).invoke(1, c959200axX, str, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        C0WUC.LJFF = fFloatValue;
        TextView textView = ((DebugPanelManager) aLambdaS1024S0100000_39.l0).LJIJI;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Main内存：\r");
            sb.append(fFloatValue);
            sb.append("MB");
            textView.setText(StringBuilderCache.release(sb));
        }
        TextView textView2 = ((DebugPanelManager) aLambdaS1024S0100000_39.l0).LJIJ;
        if (textView2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("剩余内存：\r");
            sb2.append(C0HF5.LIZ());
            sb2.append("MB");
            textView2.setText(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        ((SwitchNetNoticeBannerNB) aLambdaS1024S0100000_39.l0).LIZ();
        Boolean boolShowUserCellularEnable = PlatformAbility.LIZIZ.getLive().showUserCellularEnable();
        if (boolShowUserCellularEnable != null && boolShowUserCellularEnable.booleanValue()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("weak_network_notification_click", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_page", "live")), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB$bindBannerContent$1", "invoke", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "0");
        } else {
            TrackerAttributionWrapper.LIZLLL("weak_network_notification_click", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB$bindBannerContent$1", "invoke", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        int i;
        boolean z;
        String str;
        String str2;
        String str3;
        GameCpInfo gameCpInfo;
        C2546809rj c2546809rj;
        String tagId = (String) obj;
        String tagName = (String) obj2;
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        GamePromoteCommentViewModel gamePromoteCommentViewModel = ((GamePromoteCommentDetailAdapterV2) aLambdaS1024S0100000_39.l0).f5481m;
        String str4 = null;
        if (gamePromoteCommentViewModel != null) {
            if (tagId.length() == 0) {
                c2546809rj = null;
            } else {
                c2546809rj = new C2546809rj();
                c2546809rj.a = tagId;
                c2546809rj.b = tagName;
                c2546809rj.c = Long.valueOf(jLongValue);
            }
            gamePromoteCommentViewModel.r = c2546809rj;
        }
        ((GamePromoteCommentDetailAdapterV2) aLambdaS1024S0100000_39.l0).v.invoke(tagId);
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = (GamePromoteCommentDetailAdapterV2) aLambdaS1024S0100000_39.l0;
        GamePromoteCommentViewModel gamePromoteCommentViewModel2 = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel2 != null) {
            i = gamePromoteCommentViewModel2.e;
            z = gamePromoteCommentViewModel2.f;
        } else {
            i = 0;
            z = false;
        }
        String strLJFF = C19688311tm.LJFF("livesdk_game_promote_user_comment_keyword_click", z);
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("user_id", GameDetailTrackV2.LIZ());
        GamePromoteCommentViewModel gamePromoteCommentViewModel3 = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel3 != null) {
            str = gamePromoteCommentViewModel3.l;
        } else {
            str = null;
        }
        pairArr[1] = TuplesKt.to("anchor_id", str);
        GamePromoteCommentViewModel gamePromoteCommentViewModel4 = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel4 != null) {
            str2 = gamePromoteCommentViewModel4.f5385m;
        } else {
            str2 = null;
        }
        pairArr[2] = TuplesKt.to("room_id", str2);
        GamePromoteCommentViewModel gamePromoteCommentViewModel5 = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel5 != null) {
            str3 = gamePromoteCommentViewModel5.h;
        } else {
            str3 = null;
        }
        pairArr[3] = TuplesKt.to("game_id", str3);
        GamePromoteCommentViewModel gamePromoteCommentViewModel6 = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel6 != null && (gameCpInfo = gamePromoteCommentViewModel6.g) != null) {
            str4 = gameCpInfo.b;
        }
        pairArr[4] = TuplesKt.to("game_name", str4);
        pairArr[5] = TuplesKt.to("comment_keyword", tagName);
        pairArr[6] = TuplesKt.to("comment_count", String.valueOf(jLongValue));
        C19602411fv.LIZIZ(z, i, strLJFF, MapsKt__MapsKt.mutableMapOf(pairArr), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, android.app.Dialog] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1024S0100000_39 aLambdaS1024S0100000_39, Object obj, Object obj2, Object obj3) {
        Context context;
        C124W c124wLIZJ;
        int iIntValue = ((Number) obj).intValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clientLaunchAuthIfNeed launch auth -> code: ");
        sb.append(iIntValue);
        sb.append(", message: ");
        sb.append(message);
        C197347123a.LIZLLL("PlayEvent", StringBuilderCache.release(sb));
        if (iIntValue == 0) {
            InterfaceC197421125w interfaceC197421125w = ((CloudGamePlayEventHelper) aLambdaS1024S0100000_39.l0).a.LIZ;
            if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
                c124wLIZJ.h.LIZ.LJL("livesdk_cg_register_login", MapsKt__MapsKt.emptyMap());
            }
        } else if (iIntValue == -7) {
            InterfaceC197421125w interfaceC197421125w2 = ((CloudGamePlayEventHelper) aLambdaS1024S0100000_39.l0).a.LIZ;
            if (interfaceC197421125w2 != null) {
                interfaceC197421125w2.LJJIIZ(new CloudGameCloseReason(CloudGameCloseStatus.SUCCESS.getStatus(), "reject authorization", "", false, true));
            }
        } else if (iIntValue != -5) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clientLaunchAuthIfNeed launch failed -> curAuthRetryTimes=");
            sb2.append(((CloudGamePlayEventHelper) aLambdaS1024S0100000_39.l0).k);
            sb2.append(", maxAuthRetryTimes=");
            sb2.append(((CloudGamePlayEventHelper) aLambdaS1024S0100000_39.l0).l);
            C197347123a.LIZLLL("PlayEvent", StringBuilderCache.release(sb2));
            CloudGamePlayEventHelper cloudGamePlayEventHelper = (CloudGamePlayEventHelper) aLambdaS1024S0100000_39.l0;
            int i = cloudGamePlayEventHelper.k;
            if (i < cloudGamePlayEventHelper.l) {
                cloudGamePlayEventHelper.k = i + 1;
                cloudGamePlayEventHelper.LJIIJ();
            } else {
                AnonymousClass1258 anonymousClass1258 = cloudGamePlayEventHelper.a;
                final CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258.LJ;
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258.LIZ;
                if (interfaceC197421125w3 != null) {
                    context = interfaceC197421125w3.context();
                } else {
                    context = null;
                }
                cloudGameDialogHelper.getClass();
                if (context != null) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ?? LJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(context, "游戏启动失败", "游戏启动失败，请退出游戏后重试", "退出游戏", new DialogInterface.OnClickListener() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper$showAuthFailDialog$1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            Dialog dialog = objectRef.element;
                            if (dialog != null) {
                                dialog.dismiss();
                            }
                            UtilityKotlinExtentionsKt.LJI(300L, false, false, new ALambdaS870S0100000_39(cloudGameDialogHelper, 198));
                        }
                    }, "", null);
                    cloudGameDialogHelper.LJIIL(LJIIJJI);
                    objectRef.element = LJIIJJI;
                    if (LJIIJJI != 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LJIIJJI);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
