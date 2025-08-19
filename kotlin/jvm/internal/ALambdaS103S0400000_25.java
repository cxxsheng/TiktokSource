package kotlin.jvm.internal;

import X.AbstractC1098710eaY;
import X.C1108910er0;
import X.C1108960er5;
import X.C1113830eyw;
import X.C1120360f9T;
import X.C112J;
import X.C1135700fYD;
import X.C1135970fYe;
import X.C1136690fZo;
import X.C1137930fbo;
import X.C1139710feg;
import X.C1141870fiA;
import X.C1150310fvm;
import X.C1157360g79;
import X.C266440APn;
import X.C639802Uv;
import X.C853790XUo;
import X.C856600XcF;
import X.InterfaceC1098730eaa;
import X.InterfaceC1098740eab;
import X.InterfaceC1108980er7;
import X.InterfaceC1130430fPi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feed.WidgetGuide;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VEVideoStopMotionParam;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTask;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetGuideHelper;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetGuideHelper$requsetStreakWidgetInstallEvent$1;
import com.ss.android.ugc.aweme.jsb.xbridge.OpenRedPacketXBridge;
import com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameGamePlayEffectHelper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.filterparam.VEAmazingFilterParam;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS103S0400000_25 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0400000_25(RemoteViews remoteViews, SeriesStructV2 seriesStructV2, Context context, int[] iArr, int i) {
        super(1);
        this.$t = i;
        this.l2 = remoteViews;
        this.l1 = seriesStructV2;
        this.l0 = context;
        this.l3 = iArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S0400000_25(List list, List<MediaItem> list2, CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper, Ref.FloatRef floatRef, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = list;
        this.l3 = list2;
        this.l0 = cutSameGamePlayEffectHelper;
        this.l2 = floatRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S0400000_25(Ref.ObjectRef objectRef, Ref.ObjectRef<IDuxToastOperation> objectRef2, XReadableMap xReadableMap, JSONObject jSONObject, ImStreakPetWidgetGuideHelper$requsetStreakWidgetInstallEvent$1 imStreakPetWidgetGuideHelper$requsetStreakWidgetInstallEvent$1) {
        super(1);
        this.$t = imStreakPetWidgetGuideHelper$requsetStreakWidgetInstallEvent$1;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = xReadableMap;
        this.l3 = jSONObject;
    }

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) {
        ((Boolean) obj).booleanValue();
        String redirectSchema = C1157360g79.LIZ().getRedirectSchema(((C1108960er5) aLambdaS103S0400000_25.l3).LIZIZ);
        ILuckyBaseService iLuckyBaseServiceLIZ = C1157360g79.LIZ();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS103S0400000_25.l0;
        final C1108960er5 c1108960er5 = (C1108960er5) aLambdaS103S0400000_25.l3;
        final C856600XcF c856600XcF = (C856600XcF) aLambdaS103S0400000_25.l2;
        final InterfaceC1108980er7 interfaceC1108980er7 = (InterfaceC1108980er7) aLambdaS103S0400000_25.l1;
        iLuckyBaseServiceLIZ.openLynxDialog(fragmentActivity, redirectSchema, new ILynxPopupCallback() { // from class: X.0er8
            @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
            public final void onHide() {
            }

            @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
            public final void onStartLoad() {
            }

            @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
            public final void onLoadSucceed() {
                InterfaceC1108980er7 interfaceC1108980er72 = interfaceC1108980er7;
                if (interfaceC1108980er72 != null) {
                    interfaceC1108980er72.onSuccess();
                }
            }

            @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
            public final void onShow() {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                String str = c1108960er5.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pop show : ");
                sb.append(c1108960er5.LIZIZ);
                campaignLogger.i(str, StringBuilderCache.release(sb));
                C856600XcF c856600XcF2 = c856600XcF;
                if (c856600XcF2 != null) {
                    c856600XcF2.LJ();
                }
            }

            @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
            public final void onClose(int i) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                String str = c1108960er5.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pop close ");
                sb.append(c1108960er5.LIZIZ);
                campaignLogger.i(str, StringBuilderCache.release(sb));
                C856600XcF c856600XcF2 = c856600XcF;
                if (c856600XcF2 != null) {
                    c856600XcF2.LIZIZ();
                }
            }

            @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
            public final void onLoadFailed(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                String str = c1108960er5.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("popup show failed, ");
                sb.append(i);
                sb.append(' ');
                sb.append(errorMsg);
                sb.append("  ");
                sb.append(c1108960er5.LIZIZ);
                campaignLogger.i(str, StringBuilderCache.release(sb));
                C856600XcF c856600XcF2 = c856600XcF;
                if (c856600XcF2 != null) {
                    c856600XcF2.LIZJ();
                }
                InterfaceC1108980er7 interfaceC1108980er72 = interfaceC1108980er7;
                if (interfaceC1108980er72 != null) {
                    interfaceC1108980er72.onFail();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C1135970fYe c1135970fYeLIZIZ = ((C1135700fYD) aLambdaS103S0400000_25.l3).LIZIZ();
            if (c1135970fYeLIZIZ != null) {
                NewAnimationDelegate newAnimationDelegate = (NewAnimationDelegate) aLambdaS103S0400000_25.l1;
                InterfaceC1130430fPi interfaceC1130430fPi = (InterfaceC1130430fPi) aLambdaS103S0400000_25.l0;
                if (c1135970fYeLIZIZ.LIZ() != null) {
                    newAnimationDelegate.LJIIJ(c1135970fYeLIZIZ.LIZ());
                }
                if (c1135970fYeLIZIZ.LIZIZ() != null) {
                    newAnimationDelegate.LJIIIIZZ(c1135970fYeLIZIZ.LIZIZ(), new ALambdaS962S0100000_25(interfaceC1130430fPi, 2));
                }
            } else {
                InterfaceC1130430fPi interfaceC1130430fPi2 = (InterfaceC1130430fPi) aLambdaS103S0400000_25.l0;
                if (interfaceC1130430fPi2 != null) {
                    interfaceC1130430fPi2.invoke(false);
                }
            }
        } else {
            InterfaceC1130430fPi interfaceC1130430fPi3 = (InterfaceC1130430fPi) aLambdaS103S0400000_25.l0;
            if (interfaceC1130430fPi3 != null) {
                interfaceC1130430fPi3.invoke(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check sidebar result:");
        sb.append(zBooleanValue);
        ALog.d("CampaignPopupManager", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((Function0) aLambdaS103S0400000_25.l0).invoke();
        } else {
            C856600XcF c856600XcF = (C856600XcF) aLambdaS103S0400000_25.l2;
            if (c856600XcF != null) {
                c856600XcF.LIZJ();
            }
            C1108910er0 c1108910er0 = (C1108910er0) aLambdaS103S0400000_25.l3;
            c1108910er0.g = null;
            CopyOnWriteArrayList<C1108960er5> copyOnWriteArrayList = c1108910er0.k;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove((C1108960er5) aLambdaS103S0400000_25.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorMsg = ");
        sb.append(it);
        ALog.i("DyliteAssistantPopViewTask", StringBuilderCache.release(sb));
        C853790XUo.LIZIZ("DyliteAssistantPopViewTask", false);
        ((C856600XcF) aLambdaS103S0400000_25.l2).LIZJ();
        DyliteAssistantPopViewTask dyliteAssistantPopViewTask = (DyliteAssistantPopViewTask) aLambdaS103S0400000_25.l3;
        FragmentActivity fragmentActivityLIZJ = ((C112J) aLambdaS103S0400000_25.l1).LIZJ();
        C1136690fZo c1136690fZo = (C1136690fZo) aLambdaS103S0400000_25.l0;
        dyliteAssistantPopViewTask.getClass();
        DyliteAssistantPopViewTask.LJFF(fragmentActivityLIZJ, c1136690fZo);
        C1137930fbo.LIZJ(false, it, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        ((CutSameGamePlayEffectHelper) aLambdaS103S0400000_25.l3).LIZLLL = ((int) ((((Ref.FloatRef) aLambdaS103S0400000_25.l0).element / ((List) aLambdaS103S0400000_25.l1).size()) * 100)) + ((int) ((100 / ((List) aLambdaS103S0400000_25.l1).size()) * fFloatValue));
        ((Function1) aLambdaS103S0400000_25.l2).invoke(Integer.valueOf(((CutSameGamePlayEffectHelper) aLambdaS103S0400000_25.l3).LIZ()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS103S0400000_25 r14, java.lang.Object r15) {
        /*
            kotlin.Pair r15 = (kotlin.Pair) r15
            java.lang.Object r2 = r14.l2
            android.widget.RemoteViews r2 = (android.widget.RemoteViews) r2
            java.lang.Object r1 = r15.getFirst()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r0 = 2131368097(0x7f0a18a1, float:1.8356134E38)
            r2.setImageViewBitmap(r0, r1)
            java.lang.Object r2 = r14.l2
            android.widget.RemoteViews r2 = (android.widget.RemoteViews) r2
            java.lang.Object r1 = r15.getSecond()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r0 = 2131368096(0x7f0a18a0, float:1.8356132E38)
            r2.setImageViewBitmap(r0, r1)
            java.lang.Object r2 = r14.l2
            android.widget.RemoteViews r2 = (android.widget.RemoteViews) r2
            java.lang.Object r0 = r14.l1
            com.ss.ugc.aweme.SeriesStructV2 r0 = (com.ss.ugc.aweme.SeriesStructV2) r0
            java.lang.String r1 = r0.seriesName
            java.lang.String r6 = ""
            if (r1 != 0) goto L31
            r1 = r6
        L31:
            r0 = 2131413566(0x7f0aca3e, float:1.8448356E38)
            r2.setTextViewText(r0, r1)
            java.lang.Object r0 = r14.l1
            com.ss.ugc.aweme.SeriesStructV2 r0 = (com.ss.ugc.aweme.SeriesStructV2) r0
            java.lang.Long r0 = r0.watchedEpisode
            r4 = 0
            if (r0 == 0) goto Lf3
            long r2 = r0.longValue()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto Lf3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "已看至第"
            r1.append(r0)
            r1.append(r2)
            r0 = 38598(0x96c6, float:5.4087E-41)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L5f:
            java.lang.Object r1 = r14.l2
            android.widget.RemoteViews r1 = (android.widget.RemoteViews) r1
            if (r0 == 0) goto L66
            r6 = r0
        L66:
            r0 = 2131413565(0x7f0aca3d, float:1.8448354E38)
            r1.setTextViewText(r0, r6)
            java.lang.Object r2 = r14.l2
            android.widget.RemoteViews r2 = (android.widget.RemoteViews) r2
            com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action r5 = com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action.f
            java.lang.Object r7 = r14.l0
            android.content.Context r7 = (android.content.Context) r7
            com.example.ug.explore.api.widget.AppWidgetKey r8 = com.example.ug.explore.api.widget.AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_RANK_42
            java.lang.Object r4 = r14.l1
            com.ss.ugc.aweme.SeriesStructV2 r4 = (com.ss.ugc.aweme.SeriesStructV2) r4
            boolean r0 = r5.LJJIJL()
            if (r0 == 0) goto Lad
            java.lang.String r9 = "aweme://feed"
        L84:
            java.lang.String r10 = ""
            kotlin.jvm.functions.Function0<java.lang.String> r0 = com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action.p
            java.lang.Object r12 = r0.invoke()
            java.lang.String r12 = (java.lang.String) r12
            r13 = 0
            r6 = -1
            java.lang.String r11 = "widget"
            android.app.PendingIntent r1 = r5.LJIILLIIL(r6, r7, r8, r9, r10, r11, r12, r13)
            r0 = 2131368095(0x7f0a189f, float:1.835613E38)
            r2.setOnClickPendingIntent(r0, r1)
            r0 = 1
            com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action.j = r0
            java.lang.Object r1 = r14.l3
            int[] r1 = (int[]) r1
            java.lang.Object r0 = r14.l2
            android.widget.RemoteViews r0 = (android.widget.RemoteViews) r0
            X.C464620I3t.LJFF(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lad:
            java.lang.String r3 = r8.getValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aweme://playlet?playlet_id="
            r1.append(r0)
            java.lang.String r0 = r4.seriesId
            r1.append(r0)
            java.lang.String r0 = "&from=micro_end&from_order="
            r1.append(r0)
            java.lang.Long r0 = r4.watchedEpisode
            r1.append(r0)
            java.lang.String r0 = "&install_name="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r3 = r0.buildUpon()
            java.lang.String r1 = "playlet_widget_button_name"
            java.lang.String r0 = "continue_play"
            android.net.Uri$Builder r0 = r3.appendQueryParameter(r1, r0)
            android.net.Uri r0 = r0.build()
            java.lang.String r9 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            goto L84
        Lf3:
            r0 = r6
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS103S0400000_25.invoke$0(kotlin.jvm.internal.ALambdaS103S0400000_25, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) throws JSONException {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg == null) {
            XBridgeMethod.Callback callback = (XBridgeMethod.Callback) aLambdaS103S0400000_25.l0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("back_code", -3);
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "Response is null");
            C639802Uv.LIZ(callback, 0, "fail", jSONObject);
        } else if (!c1139710feg.LIZLLL()) {
            XBridgeMethod.Callback callback2 = (XBridgeMethod.Callback) aLambdaS103S0400000_25.l0;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("back_code", -3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request failed: ");
            sb.append(c1139710feg);
            jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, StringBuilderCache.release(sb));
            C639802Uv.LIZ(callback2, 0, "fail", jSONObject2);
        } else {
            C1141870fiA c1141870fiA = (C1141870fiA) c1139710feg.LIZ();
            if (c1141870fiA != null) {
                c1141870fiA.LJJIIZI();
                OpenRedPacketXBridge openRedPacketXBridge = (OpenRedPacketXBridge) aLambdaS103S0400000_25.l3;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS103S0400000_25.l1;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS103S0400000_25.l2;
                XBridgeMethod.Callback callback3 = (XBridgeMethod.Callback) aLambdaS103S0400000_25.l0;
                Context context = openRedPacketXBridge.a;
                if (context != null && (context instanceof Activity)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new BigRedPacketDialog((Activity) context, (String) objectRef.element, c1141870fiA, new ALambdaS856S0100000_25(callback3, 210), new ALambdaS856S0100000_25(callback3, 211), null, true, false, 0L, 0L));
                    C1150310fvm.LIZ().LJII((String) objectRef2.element, true);
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("back_code", -5);
                    jSONObject3.put(PushMessageHelper.ERROR_MESSAGE, "context is null or not activity");
                    C639802Uv.LIZ(callback3, 0, "fail", jSONObject3);
                }
            } else {
                XBridgeMethod.Callback callback4 = (XBridgeMethod.Callback) aLambdaS103S0400000_25.l0;
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("back_code", -3);
                jSONObject4.put(PushMessageHelper.ERROR_MESSAGE, "Response data is null");
                C639802Uv.LIZ(callback4, 0, "fail", jSONObject4);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab A[PHI: r6
      0x00ab: PHI (r6v5 java.lang.String) = (r6v2 java.lang.String), (r6v6 java.lang.String) binds: [B:26:0x00a9, B:24:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af A[PHI: r6
      0x00af: PHI (r6v4 java.lang.String) = (r6v2 java.lang.String), (r6v5 java.lang.String) binds: [B:26:0x00a9, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS103S0400000_25 r9, java.lang.Object r10) {
        /*
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            java.lang.Object r0 = r9.l3
            com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider r0 = (com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider) r0
            java.lang.Object r3 = r9.l0
            com.bytedance.android.live.base.model.feed.FeedItem r3 = (com.bytedance.android.live.base.model.feed.FeedItem) r3
            java.lang.Object r2 = r9.l2
            android.widget.RemoteViews r2 = (android.widget.RemoteViews) r2
            r0.getClass()
            r1 = 2131362224(0x7f0a01b0, float:1.8344223E38)
            r0 = 2131362220(0x7f0a01ac, float:1.8344214E38)
            com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider.LJII(r3, r2, r1, r0)
            java.lang.Object r1 = r9.l3
            com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider r1 = (com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider) r1
            java.lang.Object r2 = r9.l0
            com.bytedance.android.live.base.model.feed.FeedItem r2 = (com.bytedance.android.live.base.model.feed.FeedItem) r2
            java.lang.Object r3 = r9.l2
            android.widget.RemoteViews r3 = (android.widget.RemoteViews) r3
            r4 = 2131392899(0x7f0a7983, float:1.8406439E38)
            r5 = 0
            java.lang.Object r0 = r9.l1
            com.bytedance.android.live.base.model.feed.FeedItem r0 = (com.bytedance.android.live.base.model.feed.FeedItem) r0
            if (r0 == 0) goto Lc8
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r0.widgetGuide
            if (r0 == 0) goto Lc8
            java.lang.Boolean r0 = r0.isAnchor
            if (r0 == 0) goto Lc8
            boolean r6 = r0.booleanValue()
        L3c:
            r1.LIZLLL(r2, r3, r4, r5, r6)
            java.lang.Object r2 = r9.l2
            android.widget.RemoteViews r2 = (android.widget.RemoteViews) r2
            java.lang.Object r0 = r9.l1
            com.bytedance.android.live.base.model.feed.FeedItem r0 = (com.bytedance.android.live.base.model.feed.FeedItem) r0
            java.lang.String r4 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r0.widgetGuide
            if (r0 == 0) goto L54
            java.lang.String r1 = r0.guideText
            if (r1 != 0) goto L56
        L54:
            java.lang.String r1 = "你关注的主播正在直播"
        L56:
            r0 = 2131402656(0x7f0a9fa0, float:1.8426228E38)
            r2.setTextViewText(r0, r1)
            java.lang.Object r3 = r9.l2
            android.widget.RemoteViews r3 = (android.widget.RemoteViews) r3
            java.lang.Object r0 = r9.l1
            com.bytedance.android.live.base.model.feed.FeedItem r0 = (com.bytedance.android.live.base.model.feed.FeedItem) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            com.bytedance.android.live.base.model.feed.WidgetGuide r1 = r0.widgetGuide
            r0 = 0
            if (r1 == 0) goto L6e
            java.lang.String r0 = r1.buttonText
        L6e:
            r2 = 2131362208(0x7f0a01a0, float:1.834419E38)
            r3.setTextViewText(r2, r0)
            java.lang.Object r1 = r9.l2
            android.widget.RemoteViews r1 = (android.widget.RemoteViews) r1
            r0 = 2131361897(0x7f0a0069, float:1.834356E38)
            r1.setImageViewBitmap(r0, r10)
            java.lang.Object r0 = r9.l1
            com.bytedance.android.live.base.model.feed.FeedItem r0 = (com.bytedance.android.live.base.model.feed.FeedItem) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r0.widgetGuide
            if (r0 == 0) goto Lb8
            java.lang.String r5 = r0.buttonSchemaUrl
            if (r5 == 0) goto Lb8
            java.lang.Object r1 = r9.l2
            android.widget.RemoteViews r1 = (android.widget.RemoteViews) r1
            java.lang.Object r0 = r9.l3
            com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider r0 = (com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider) r0
            java.lang.Object r8 = r9.l0
            com.bytedance.android.live.base.model.feed.FeedItem r8 = (com.bytedance.android.live.base.model.feed.FeedItem) r8
            android.content.Context r3 = r0.LIZIZ
            int r4 = r0.hashCode()
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r8.widgetGuide
            if (r0 == 0) goto La7
            java.lang.String r6 = r0.buttonType
            if (r6 != 0) goto Lab
        La7:
            java.lang.String r6 = ""
            if (r0 == 0) goto Laf
        Lab:
            java.lang.String r7 = r0.guideTextTag
            if (r7 != 0) goto Lb1
        Laf:
            java.lang.String r7 = "default"
        Lb1:
            android.app.PendingIntent r0 = com.ss.android.ugc.aweme.live.widget.LiveAppWidgetJumpHelper.LIZJ(r3, r4, r5, r6, r7, r8)
            r1.setOnClickPendingIntent(r2, r0)
        Lb8:
            java.lang.Object r0 = r9.l3
            com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider r0 = (com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider) r0
            com.ss.android.ugc.aweme.live.ILiveWidgetRemoteViewCallback r1 = r0.LIZJ
            java.lang.Object r0 = r9.l2
            android.widget.RemoteViews r0 = (android.widget.RemoteViews) r0
            r1.onViewCallback(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc8:
            r6 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS103S0400000_25.invoke$5(kotlin.jvm.internal.ALambdaS103S0400000_25, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) {
        WidgetGuide widgetGuide;
        Boolean bool;
        boolean zBooleanValue;
        WidgetGuide widgetGuide2;
        Boolean bool2;
        Pair pair = (Pair) obj;
        boolean zBooleanValue2 = false;
        if (((List) aLambdaS103S0400000_25.l1).size() > 0 && ((List) aLambdaS103S0400000_25.l1).get(0) != null) {
            FeedItem feedItem = (FeedItem) ((List) aLambdaS103S0400000_25.l1).get(0);
            LiveAppWidgetProvider liveAppWidgetProvider = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews = (RemoteViews) aLambdaS103S0400000_25.l2;
            liveAppWidgetProvider.getClass();
            LiveAppWidgetProvider.LJII(feedItem, remoteViews, R.id.i6, R.id.i2);
            LiveAppWidgetProvider liveAppWidgetProvider2 = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews2 = (RemoteViews) aLambdaS103S0400000_25.l2;
            FeedItem feedItem2 = (FeedItem) aLambdaS103S0400000_25.l0;
            if (feedItem2 != null && (widgetGuide2 = feedItem2.widgetGuide) != null && (bool2 = widgetGuide2.isAnchor) != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            liveAppWidgetProvider2.LIZLLL(feedItem, remoteViews2, R.id.bu, false, zBooleanValue);
            ((RemoteViews) aLambdaS103S0400000_25.l2).setTextViewText(R.id.iw, C266440APn.LIZIZ(feedItem));
            ((RemoteViews) aLambdaS103S0400000_25.l2).setImageViewBitmap(R.id.b4, (Bitmap) pair.getFirst());
        }
        if (((List) aLambdaS103S0400000_25.l1).size() > 1 && ((List) aLambdaS103S0400000_25.l1).get(1) != null) {
            FeedItem feedItem3 = (FeedItem) ((List) aLambdaS103S0400000_25.l1).get(1);
            LiveAppWidgetProvider liveAppWidgetProvider3 = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews3 = (RemoteViews) aLambdaS103S0400000_25.l2;
            liveAppWidgetProvider3.getClass();
            LiveAppWidgetProvider.LJII(feedItem3, remoteViews3, R.id.i7, R.id.i3);
            LiveAppWidgetProvider liveAppWidgetProvider4 = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews4 = (RemoteViews) aLambdaS103S0400000_25.l2;
            FeedItem feedItem4 = (FeedItem) aLambdaS103S0400000_25.l0;
            if (feedItem4 != null && (widgetGuide = feedItem4.widgetGuide) != null && (bool = widgetGuide.isAnchor) != null) {
                zBooleanValue2 = bool.booleanValue();
            }
            liveAppWidgetProvider4.LIZLLL(feedItem3, remoteViews4, R.id.bv, false, zBooleanValue2);
            ((RemoteViews) aLambdaS103S0400000_25.l2).setTextViewText(R.id.ix, C266440APn.LIZIZ(feedItem3));
            ((RemoteViews) aLambdaS103S0400000_25.l2).setImageViewBitmap(R.id.b5, (Bitmap) pair.getSecond());
        }
        ((LiveAppWidgetProvider) aLambdaS103S0400000_25.l3).LIZJ.onViewCallback((RemoteViews) aLambdaS103S0400000_25.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((AbstractC1098710eaY) aLambdaS103S0400000_25.l3).LIZLLL = effect.getUnzipPath();
        VEVideoStopMotionParam vEVideoStopMotionParam = ((AbstractC1098710eaY) aLambdaS103S0400000_25.l3).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbstractC1098710eaY) aLambdaS103S0400000_25.l3).LIZLLL);
        sb.append("/algorithmConfig.json");
        vEVideoStopMotionParam.graphPath = StringBuilderCache.release(sb);
        AbstractC1098710eaY abstractC1098710eaY = (AbstractC1098710eaY) aLambdaS103S0400000_25.l3;
        abstractC1098710eaY.LIZIZ.init(abstractC1098710eaY.LIZ);
        final AbstractC1098710eaY abstractC1098710eaY2 = (AbstractC1098710eaY) aLambdaS103S0400000_25.l3;
        VEAlgorithm vEAlgorithm = abstractC1098710eaY2.LIZIZ;
        final Function1 function1 = (Function1) aLambdaS103S0400000_25.l1;
        final Function0 function0 = (Function0) aLambdaS103S0400000_25.l2;
        final Function2 function2 = (Function2) aLambdaS103S0400000_25.l0;
        vEAlgorithm.setProcessListener(new InterfaceC1098730eaa() { // from class: X.0eaV
            @Override // X.InterfaceC1098730eaa
            public final void LIZ(float f, boolean z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ProcessListener: process:");
                sb2.append(f);
                sb2.append(", bFinished:");
                sb2.append(z);
                C1113830eyw.LIZ("StopMotionAlgorithmHand_", StringBuilderCache.release(sb2));
                Function1<Float, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Float.valueOf(f));
                }
                if (f >= 1.0f || z) {
                    final AbstractC1098710eaY abstractC1098710eaY3 = abstractC1098710eaY2;
                    final Function0<Unit> function02 = function0;
                    final Function2<Integer, String, Unit> function22 = function2;
                    abstractC1098710eaY3.getClass();
                    C1098790eag.LIZ(new File(abstractC1098710eaY3.LIZJ()));
                    final ASVEEditor aSVEEditor = new ASVEEditor(C1097480eYZ.LIZ, C1096660eXF.LIZ());
                    Integer numValueOf = Integer.valueOf(aSVEEditor.LJZL(new C717080Rxn(new String[]{abstractC1098710eaY3.LIZ.videoPath})));
                    if (numValueOf.intValue() == 0 && 0 == 0) {
                        Integer numValueOf2 = Integer.valueOf(aSVEEditor.prepare());
                        if (numValueOf2.intValue() != 0) {
                            int iIntValue = numValueOf2.intValue();
                            if (function22 != null) {
                                function22.invoke(Integer.valueOf(iIntValue), "prepare ve fail");
                            }
                        } else {
                            VEAmazingFilterParam vEAmazingFilterParam = new VEAmazingFilterParam();
                            vEAmazingFilterParam.path = abstractC1098710eaY3.LIZLLL;
                            vEAmazingFilterParam.order = 0;
                            vEAmazingFilterParam.param = "{\"intensity\":1.0}";
                            vEAmazingFilterParam.amazingEngineType = 0;
                            vEAmazingFilterParam.algorithmResultDir = abstractC1098710eaY3.LIZ.saveDir;
                            int iLLJJ = aSVEEditor.LLJJ(vEAmazingFilterParam);
                            Integer numValueOf3 = Integer.valueOf(aSVEEditor.updateTrackFilterParam(iLLJJ, vEAmazingFilterParam));
                            if (numValueOf3.intValue() != 0) {
                                int iIntValue2 = numValueOf3.intValue();
                                if (function22 != null) {
                                    function22.invoke(Integer.valueOf(iIntValue2), "updateTrackFilterParam ve fail");
                                }
                            } else {
                                Integer numValueOf4 = Integer.valueOf(aSVEEditor.updateTrackFilterTime(iLLJJ, 0, aSVEEditor.getDuration()));
                                if (numValueOf4.intValue() != 0) {
                                    int iIntValue3 = numValueOf4.intValue();
                                    if (function22 != null) {
                                        function22.invoke(Integer.valueOf(iIntValue3), "updateTrackFilterTime ve fail");
                                    }
                                } else {
                                    boolean zLIZJ = C704590Rde.LIZJ();
                                    VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
                                    builder.setCompileType(VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_MP4);
                                    VEVideoStopMotionParam vEVideoStopMotionParam2 = abstractC1098710eaY3.LIZ;
                                    builder.setVideoRes(vEVideoStopMotionParam2.compileWidth, vEVideoStopMotionParam2.compileHeight);
                                    builder.setSupportHwEnc(zLIZJ);
                                    builder.setWatermarkParam(null);
                                    VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
                                    String strLIZJ = abstractC1098710eaY3.LIZJ();
                                    Intrinsics.checkNotNull(vEVideoEncodeSettingsBuild);
                                    aSVEEditor.LJLLILLLL(strLIZJ, null, vEVideoEncodeSettingsBuild, new VEListener.VEEditorCompileListener() { // from class: X.0eYM
                                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                        public final void onCompileDone() {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("onCompileDone,dir:");
                                            sb3.append(abstractC1098710eaY3.LIZJ());
                                            C1113830eyw.LIZLLL("StopMotionAlgorithmHand_", StringBuilderCache.release(sb3));
                                            C1098990eb0.LIZ.LIZ(abstractC1098710eaY3.LIZJ());
                                            function02.invoke();
                                            aSVEEditor.destroy();
                                        }

                                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                        public final void onCompileProgress(float f2) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("onCompileProgress, progress:");
                                            sb3.append(f2);
                                            C1113830eyw.LIZ("StopMotionAlgorithmHand_", StringBuilderCache.release(sb3));
                                        }

                                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                        public final void onCompileError(int i, int i2, float f2, String str) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("onCompileError: error:");
                                            sb3.append(i);
                                            sb3.append(", ext:");
                                            sb3.append(i2);
                                            sb3.append(", f:");
                                            sb3.append(f2);
                                            sb3.append(", msg:");
                                            sb3.append(str);
                                            C1113830eyw.LIZIZ("StopMotionAlgorithmHand_", StringBuilderCache.release(sb3));
                                            Function2<Integer, String, Unit> function23 = function22;
                                            if (function23 != null) {
                                                Integer numValueOf5 = Integer.valueOf(i);
                                                if (str == null) {
                                                    str = "";
                                                }
                                                function23.invoke(numValueOf5, str);
                                            }
                                            aSVEEditor.destroy();
                                        }
                                    });
                                }
                            }
                        }
                    } else {
                        int iIntValue4 = numValueOf.intValue();
                        if (function22 != null) {
                            function22.invoke(Integer.valueOf(iIntValue4), "init ve fail");
                        }
                    }
                    C1113830eyw.LIZLLL("StopMotionAlgorithmHand_", "veAlgorithm handle success，");
                    abstractC1098710eaY2.destroy();
                }
            }
        });
        final AbstractC1098710eaY abstractC1098710eaY3 = (AbstractC1098710eaY) aLambdaS103S0400000_25.l3;
        VEAlgorithm vEAlgorithm2 = abstractC1098710eaY3.LIZIZ;
        final Function2 function22 = (Function2) aLambdaS103S0400000_25.l0;
        vEAlgorithm2.setErrorListener(new InterfaceC1098740eab() { // from class: X.0eYO
            @Override // X.InterfaceC1098740eab
            public final void onError(int i, String str) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("veAlgorithm handle fail, code:");
                sb2.append(i);
                sb2.append(", msg:");
                sb2.append(str);
                C1113830eyw.LIZIZ("StopMotionAlgorithmHand_", StringBuilderCache.release(sb2));
                Function2<Integer, String, Unit> function23 = function22;
                if (function23 != null) {
                    Integer numValueOf = Integer.valueOf(i);
                    Intrinsics.checkNotNull(str);
                    function23.invoke(numValueOf, str);
                }
                abstractC1098710eaY3.destroy();
            }
        });
        ((AbstractC1098710eaY) aLambdaS103S0400000_25.l3).LIZIZ.start();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start stop motion algorithm, name = ");
        sb2.append(((AbstractC1098710eaY) aLambdaS103S0400000_25.l3).getAlgorithmName());
        sb2.append(", param = ");
        VEVideoStopMotionParam vEVideoStopMotionParam2 = ((AbstractC1098710eaY) aLambdaS103S0400000_25.l3).LIZ;
        Intrinsics.checkNotNullParameter(vEVideoStopMotionParam2, "<this>");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VEVideoStopMotionParam = {saveDir = ");
        sb3.append(vEVideoStopMotionParam2.saveDir);
        sb3.append(", videoPath = ");
        sb3.append(vEVideoStopMotionParam2.videoPath);
        sb3.append(", graphPath = ");
        sb3.append(vEVideoStopMotionParam2.graphPath);
        sb3.append(", compileWidth = ");
        sb3.append(vEVideoStopMotionParam2.compileWidth);
        sb3.append(", compileHeight = ");
        sb3.append(vEVideoStopMotionParam2.compileHeight);
        sb3.append(", startTime = ");
        sb3.append(vEVideoStopMotionParam2.startTime);
        sb3.append(", interval = ");
        sb3.append(vEVideoStopMotionParam2.interval);
        sb3.append('}');
        sb2.append(StringBuilderCache.release(sb3));
        C1113830eyw.LIZLLL("StopMotionAlgorithmHand_", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMModuleTag iMModuleTag = IMModuleTag.IM_WIDGET;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSelfCloseLoading ");
        sb.append(ImStreakPetWidgetGuideHelper.LIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        boolean zOptBoolean = false;
        if (ImStreakPetWidgetGuideHelper.LIZ) {
            ImStreakPetWidgetGuideHelper.LIZ = false;
        } else {
            IDuxToastOperation iDuxToastOperation = (IDuxToastOperation) ((Ref.ObjectRef) aLambdaS103S0400000_25.l1).element;
            if (iDuxToastOperation != null) {
                iDuxToastOperation.dismiss();
            }
            ImStreakPetWidgetGuideHelper.LIZ = false;
            if (zBooleanValue) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requsetStreakWidgetInstallEvent 数据拉取成功 sceneNamez: ");
                XReadableMap xReadableMap = (XReadableMap) aLambdaS103S0400000_25.l2;
                String str = "";
                if (xReadableMap != null) {
                    strOptString = XCollectionsKt.optString(xReadableMap, "scene_name", "");
                } else {
                    strOptString = null;
                }
                sb2.append(strOptString);
                sb2.append("  enterFrom");
                XReadableMap xReadableMap2 = (XReadableMap) aLambdaS103S0400000_25.l2;
                if (xReadableMap2 != null) {
                    strOptString2 = XCollectionsKt.optString(xReadableMap2, "enter_from", "");
                } else {
                    strOptString2 = null;
                }
                sb2.append(strOptString2);
                sb2.append("   ");
                sb2.append((JSONObject) aLambdaS103S0400000_25.l0);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                XReadableMap xReadableMap3 = (XReadableMap) aLambdaS103S0400000_25.l2;
                if (xReadableMap3 == null || (strOptString3 = XCollectionsKt.optString(xReadableMap3, "scene_name", "")) == null) {
                    strOptString3 = "";
                }
                XReadableMap xReadableMap4 = (XReadableMap) aLambdaS103S0400000_25.l2;
                if (xReadableMap4 != null && (strOptString7 = XCollectionsKt.optString(xReadableMap4, "enter_from", "")) != null) {
                    str = strOptString7;
                }
                XReadableMap xReadableMap5 = (XReadableMap) aLambdaS103S0400000_25.l2;
                String str2 = "none_guide";
                if (xReadableMap5 != null && (strOptString6 = XCollectionsKt.optString(xReadableMap5, "guide_style_type", "none_guide")) != null) {
                    str2 = strOptString6;
                }
                XReadableMap xReadableMap6 = (XReadableMap) aLambdaS103S0400000_25.l2;
                String str3 = "passAll";
                if (xReadableMap6 != null && (strOptString5 = XCollectionsKt.optString(xReadableMap6, "pass_control_level", "passAll")) != null) {
                    str3 = strOptString5;
                }
                XReadableMap xReadableMap7 = (XReadableMap) aLambdaS103S0400000_25.l2;
                if (xReadableMap7 == null || (strOptString4 = XCollectionsKt.optString(xReadableMap7, "need_loading", ProfileManager.VERSION)) == null) {
                    strOptString4 = "0";
                }
                C1120360f9T c1120360f9T = new C1120360f9T(strOptString3, str, str2, (JSONObject) aLambdaS103S0400000_25.l0, str3, strOptString4, null, null, null, 448);
                XReadableMap xReadableMap8 = (XReadableMap) aLambdaS103S0400000_25.l2;
                if (xReadableMap8 != null) {
                    zOptBoolean = XCollectionsKt.optBoolean(xReadableMap8, "need_frequency", false);
                }
                PlatformAbility.LIZIZ.getUg().LJIILL(c1120360f9T, zOptBoolean);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("requsetStreakWidgetInstallEvent 数据拉取失败 ");
                sb3.append((JSONObject) aLambdaS103S0400000_25.l0);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                MapModeKtxKt.runOnUiThread((ImStreakPetWidgetGuideHelper$requsetStreakWidgetInstallEvent$1) aLambdaS103S0400000_25.l3, 0L, AFLambdaS300S0000000_4.get$arr$(623));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS103S0400000_25 aLambdaS103S0400000_25, Object obj) {
        WidgetGuide widgetGuide;
        Boolean bool;
        boolean zBooleanValue;
        WidgetGuide widgetGuide2;
        Boolean bool2;
        boolean zBooleanValue2;
        WidgetGuide widgetGuide3;
        Boolean bool3;
        Triple triple = (Triple) obj;
        boolean zBooleanValue3 = false;
        if (((List) aLambdaS103S0400000_25.l1).size() > 0 && ((List) aLambdaS103S0400000_25.l1).get(0) != null) {
            FeedItem feedItem = (FeedItem) ((List) aLambdaS103S0400000_25.l1).get(0);
            LiveAppWidgetProvider liveAppWidgetProvider = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews = (RemoteViews) aLambdaS103S0400000_25.l2;
            liveAppWidgetProvider.getClass();
            LiveAppWidgetProvider.LJII(feedItem, remoteViews, R.id.i6, R.id.i2);
            LiveAppWidgetProvider liveAppWidgetProvider2 = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews2 = (RemoteViews) aLambdaS103S0400000_25.l2;
            FeedItem feedItem2 = (FeedItem) aLambdaS103S0400000_25.l0;
            if (feedItem2 != null && (widgetGuide3 = feedItem2.widgetGuide) != null && (bool3 = widgetGuide3.isAnchor) != null) {
                zBooleanValue2 = bool3.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            liveAppWidgetProvider2.LIZLLL(feedItem, remoteViews2, R.id.bu, false, zBooleanValue2);
            ((RemoteViews) aLambdaS103S0400000_25.l2).setTextViewText(R.id.iw, C266440APn.LIZIZ(feedItem));
            ((RemoteViews) aLambdaS103S0400000_25.l2).setImageViewBitmap(R.id.b4, (Bitmap) triple.getFirst());
        }
        if (((List) aLambdaS103S0400000_25.l1).size() > 1 && ((List) aLambdaS103S0400000_25.l1).get(1) != null) {
            FeedItem feedItem3 = (FeedItem) ((List) aLambdaS103S0400000_25.l1).get(1);
            LiveAppWidgetProvider liveAppWidgetProvider3 = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews3 = (RemoteViews) aLambdaS103S0400000_25.l2;
            liveAppWidgetProvider3.getClass();
            LiveAppWidgetProvider.LJII(feedItem3, remoteViews3, R.id.i7, R.id.i3);
            LiveAppWidgetProvider liveAppWidgetProvider4 = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews4 = (RemoteViews) aLambdaS103S0400000_25.l2;
            FeedItem feedItem4 = (FeedItem) aLambdaS103S0400000_25.l0;
            if (feedItem4 != null && (widgetGuide2 = feedItem4.widgetGuide) != null && (bool2 = widgetGuide2.isAnchor) != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            liveAppWidgetProvider4.LIZLLL(feedItem3, remoteViews4, R.id.bv, false, zBooleanValue);
            ((RemoteViews) aLambdaS103S0400000_25.l2).setTextViewText(R.id.ix, C266440APn.LIZIZ(feedItem3));
            ((RemoteViews) aLambdaS103S0400000_25.l2).setImageViewBitmap(R.id.b5, (Bitmap) triple.getSecond());
        }
        if (((List) aLambdaS103S0400000_25.l1).size() > 2 && ((List) aLambdaS103S0400000_25.l1).get(2) != null) {
            FeedItem feedItem5 = (FeedItem) ((List) aLambdaS103S0400000_25.l1).get(2);
            ((RemoteViews) aLambdaS103S0400000_25.l2).setViewVisibility(R.id.bw, 0);
            LiveAppWidgetProvider liveAppWidgetProvider5 = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews5 = (RemoteViews) aLambdaS103S0400000_25.l2;
            liveAppWidgetProvider5.getClass();
            LiveAppWidgetProvider.LJII(feedItem5, remoteViews5, R.id.i8, R.id.i4);
            LiveAppWidgetProvider liveAppWidgetProvider6 = (LiveAppWidgetProvider) aLambdaS103S0400000_25.l3;
            RemoteViews remoteViews6 = (RemoteViews) aLambdaS103S0400000_25.l2;
            FeedItem feedItem6 = (FeedItem) aLambdaS103S0400000_25.l0;
            if (feedItem6 != null && (widgetGuide = feedItem6.widgetGuide) != null && (bool = widgetGuide.isAnchor) != null) {
                zBooleanValue3 = bool.booleanValue();
            }
            liveAppWidgetProvider6.LIZLLL(feedItem5, remoteViews6, R.id.bw, false, zBooleanValue3);
            ((RemoteViews) aLambdaS103S0400000_25.l2).setTextViewText(R.id.iy, C266440APn.LIZIZ(feedItem5));
            ((RemoteViews) aLambdaS103S0400000_25.l2).setImageViewBitmap(R.id.b6, (Bitmap) triple.getThird());
        }
        ((LiveAppWidgetProvider) aLambdaS103S0400000_25.l3).LIZJ.onViewCallback((RemoteViews) aLambdaS103S0400000_25.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0400000_25(LiveAppWidgetProvider liveAppWidgetProvider, FeedItem feedItem, RemoteViews remoteViews, FeedItem feedItem2, int i) {
        super(1);
        this.$t = i;
        this.l3 = liveAppWidgetProvider;
        this.l0 = feedItem;
        this.l2 = remoteViews;
        this.l1 = feedItem2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S0400000_25(XBridgeMethod.Callback callback, XBridgeMethod.Callback callback2, OpenRedPacketXBridge openRedPacketXBridge, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l0 = callback;
        this.l3 = callback2;
        this.l1 = openRedPacketXBridge;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0400000_25(C1108960er5 c1108960er5, FragmentActivity fragmentActivity, C856600XcF c856600XcF, InterfaceC1108980er7 interfaceC1108980er7, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1108960er5;
        this.l0 = fragmentActivity;
        this.l2 = c856600XcF;
        this.l1 = interfaceC1108980er7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S0400000_25(Function0 function0, Function0<Unit> function02, C856600XcF c856600XcF, C1108910er0 c1108910er0, C1108960er5 c1108960er5) {
        super(1);
        this.$t = c1108960er5;
        this.l0 = function0;
        this.l2 = function02;
        this.l3 = c856600XcF;
        this.l1 = c1108910er0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S0400000_25(List list, List<? extends FeedItem> list2, LiveAppWidgetProvider liveAppWidgetProvider, RemoteViews remoteViews, FeedItem feedItem) {
        super(1);
        this.$t = feedItem;
        this.l1 = list;
        this.l3 = list2;
        this.l2 = liveAppWidgetProvider;
        this.l0 = remoteViews;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0400000_25(C1135700fYD c1135700fYD, LottieFileManager lottieFileManager, InterfaceC1130430fPi interfaceC1130430fPi, NewAnimationDelegate newAnimationDelegate, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1135700fYD;
        this.l2 = lottieFileManager;
        this.l0 = interfaceC1130430fPi;
        this.l1 = newAnimationDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S0400000_25(AbstractC1098710eaY abstractC1098710eaY, AbstractC1098710eaY abstractC1098710eaY2, Function1<? super Float, Unit> function1, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l3 = abstractC1098710eaY;
        this.l1 = abstractC1098710eaY2;
        this.l2 = function1;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0400000_25(C856600XcF c856600XcF, DyliteAssistantPopViewTask dyliteAssistantPopViewTask, C112J c112j, C1136690fZo c1136690fZo, int i) {
        super(1);
        this.$t = i;
        this.l2 = c856600XcF;
        this.l3 = dyliteAssistantPopViewTask;
        this.l1 = c112j;
        this.l0 = c1136690fZo;
    }
}
