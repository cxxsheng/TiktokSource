package kotlin.jvm.internal;

import X.C0UZN;
import X.C1032550crq;
import X.C1105140ekv;
import X.C1105170eky;
import X.C1105530elY;
import X.C1105560elb;
import X.C1111820evh;
import X.C1132930fTk;
import X.C1132990fTq;
import X.C1133000fTr;
import X.C1133020fTt;
import X.C1133760fV5;
import X.C1134360fW3;
import X.C1134650fWW;
import X.C1137290fam;
import X.C1137350fas;
import X.C1137370fau;
import X.C1137390faw;
import X.C1139680fed;
import X.C1139690fee;
import X.C1144230fly;
import X.C1146020for;
import X.C1148410fsi;
import X.C464620I3t;
import X.InterfaceC1977607i7;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.RemoteViews;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.campaign_impl.FlowerRouterOpenHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl;
import com.ss.android.ugc.aweme.marketing.impl.preload.AbstractPreloadService;
import com.ss.android.ugc.aweme.playlet.service.PlayletAppWidgetGuideServiceImpl;
import com.ss.android.ugc.aweme.poi.widget.UserCouponDialog;
import com.ss.android.ugc.aweme.profile.widget.MyCollectionWidgetAction;
import com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetData;
import com.ss.android.ugc.aweme.promotion.campaign.bean.FamiliarActivityTriggerResponse;
import com.ss.android.ugc.aweme.promotion.campaign.task.GoldFamiliarFollowTask;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketShareDialog;
import com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite;
import com.ss.android.ugc.push.permission_dialog.pushnotification.RewardPushNotification;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class ALambdaS107S1200000_25 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1200000_25(C1105170eky c1105170eky, String str, RewardPushNotification rewardPushNotification, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1105170eky;
        this.s0 = str;
        this.l2 = rewardPushNotification;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1200000_25(Context context, ProfileCollectWidgetData profileCollectWidgetData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l2 = profileCollectWidgetData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1200000_25(Context context, Effect effect, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l2 = effect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1200000_25(String str, C1146020for c1146020for, C1148410fsi c1148410fsi, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c1146020for;
        this.l1 = c1148410fsi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1200000_25(String str, String str2, Context context, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1200000_25(String str, FlowerRouterOpenHelper flowerRouterOpenHelper, Context context, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = flowerRouterOpenHelper;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1200000_25(String str, String str2, LottieFileManager lottieFileManager, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = lottieFileManager;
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
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        C1137290fam c1137290fam = (C1137290fam) obj;
        PendantDataSourceForDylite pendantDataSourceForDylite = (PendantDataSourceForDylite) aLambdaS107S1200000_25.l2;
        String str = aLambdaS107S1200000_25.s0;
        pendantDataSourceForDylite.getClass();
        PendantDataSourceForDylite.LIZJ(str, c1137290fam);
        ((Function1) aLambdaS107S1200000_25.l1).invoke(c1137290fam);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        C1137290fam c1137290fam = (C1137290fam) obj;
        PendantDataSourceForDylite pendantDataSourceForDylite = (PendantDataSourceForDylite) aLambdaS107S1200000_25.l2;
        String str = aLambdaS107S1200000_25.s0;
        pendantDataSourceForDylite.getClass();
        PendantDataSourceForDylite.LIZJ(str, c1137290fam);
        ((Function1) aLambdaS107S1200000_25.l1).invoke(c1137290fam);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        C1137290fam c1137290fam = (C1137290fam) obj;
        PendantDataSourceForDylite pendantDataSourceForDylite = (PendantDataSourceForDylite) aLambdaS107S1200000_25.l2;
        String str = aLambdaS107S1200000_25.s0;
        pendantDataSourceForDylite.getClass();
        PendantDataSourceForDylite.LIZJ(str, c1137290fam);
        ((Function1) aLambdaS107S1200000_25.l1).invoke(c1137290fam);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        DuxAlertDialogBuilder applyIf = (DuxAlertDialogBuilder) obj;
        Intrinsics.checkNotNullParameter(applyIf, "$this$applyIf");
        applyIf.negativeButton(aLambdaS107S1200000_25.s0, new ALambdaS601S0200000_25((C1146020for) aLambdaS107S1200000_25.l2, (C1148410fsi) aLambdaS107S1200000_25.l1, 6));
        return applyIf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        Command command = (Command) obj;
        VideoRedPacketShareDialog videoRedPacketShareDialog = (VideoRedPacketShareDialog) aLambdaS107S1200000_25.l2;
        String commmandV2 = command.getCommmandV2();
        String str = "";
        if (commmandV2 == null) {
            commmandV2 = "";
        }
        videoRedPacketShareDialog.markLocalCommand(commmandV2);
        VideoRedPacketShareDialog videoRedPacketShareDialog2 = (VideoRedPacketShareDialog) aLambdaS107S1200000_25.l2;
        Context context = (Context) aLambdaS107S1200000_25.l1;
        String tokenTemplate = command.getTokenTemplate();
        if (tokenTemplate != null) {
            str = tokenTemplate;
        }
        videoRedPacketShareDialog2.copyContentToClipBoard(context, str, null);
        ((VideoRedPacketShareDialog) aLambdaS107S1200000_25.l2).goToShareAPP(aLambdaS107S1200000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap = (Bitmap) obj;
        RewardPushNotification rewardPushNotification = (RewardPushNotification) aLambdaS107S1200000_25.l2;
        C1105170eky c1105170eky = (C1105170eky) aLambdaS107S1200000_25.l1;
        if (bitmap != null) {
            bitmapDrawable = new BitmapDrawable(((RewardPushNotification) aLambdaS107S1200000_25.l2).getContext().getResources(), bitmap);
        } else {
            bitmapDrawable = null;
        }
        rewardPushNotification.showNotification(c1105170eky, bitmapDrawable, aLambdaS107S1200000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        if (!(((Activity) obj) instanceof InterfaceC1977607i7)) {
            ((VideoTaskFloatWindowImpl) aLambdaS107S1200000_25.l2).getLogger().log("backed to portrait activity", null);
            C1032550crq.LIZ(aLambdaS107S1200000_25.s0);
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS107S1200000_25.l1).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((AbstractPreloadService) aLambdaS107S1200000_25.l2).LIZJ(aLambdaS107S1200000_25.s0, (ConcurrentHashMap) aLambdaS107S1200000_25.l1);
        } else {
            ((AbstractPreloadService) aLambdaS107S1200000_25.l2).LIZLLL(aLambdaS107S1200000_25.s0, (ConcurrentHashMap) aLambdaS107S1200000_25.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            Function0 function0 = (Function0) aLambdaS107S1200000_25.l1;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            PlayletAppWidgetGuideServiceImpl playletAppWidgetGuideServiceImpl = (PlayletAppWidgetGuideServiceImpl) aLambdaS107S1200000_25.l2;
            String str = aLambdaS107S1200000_25.s0;
            playletAppWidgetGuideServiceImpl.getClass();
            PlayletAppWidgetGuideServiceImpl.LJI(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            Function0 function0 = (Function0) aLambdaS107S1200000_25.l1;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            PlayletAppWidgetGuideServiceImpl playletAppWidgetGuideServiceImpl = (PlayletAppWidgetGuideServiceImpl) aLambdaS107S1200000_25.l2;
            String str = aLambdaS107S1200000_25.s0;
            playletAppWidgetGuideServiceImpl.getClass();
            PlayletAppWidgetGuideServiceImpl.LJI(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ALog.d("PublishGuideWidget", "updateWidgetForNormalMode() bitmap.");
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        Context context = (Context) aLambdaS107S1200000_25.l1;
        PublishGuideWidgetAction.f.getClass();
        AppWidgetKey appWidgetKey = PublishGuideWidgetAction.g;
        installStatusUtilLIZIZ.getClass();
        int[] iArrLJ = InstallStatusUtil.LJ(context, appWidgetKey);
        Context context2 = (Context) aLambdaS107S1200000_25.l1;
        Effect effect = (Effect) aLambdaS107S1200000_25.l2;
        String str = aLambdaS107S1200000_25.s0;
        for (int i : iArrLJ) {
            RemoteViews remoteViews = new RemoteViews(context2.getPackageName(), R.layout.__res_0x7f0d0059);
            remoteViews.setTextViewText(R.id.az, effect.getName());
            remoteViews.setImageViewBitmap(R.id.ay, bitmap);
            PublishGuideWidgetAction publishGuideWidgetAction = PublishGuideWidgetAction.f;
            publishGuideWidgetAction.getClass();
            remoteViews.setOnClickPendingIntent(R.id.container, publishGuideWidgetAction.LJIILLIIL(i, context2, PublishGuideWidgetAction.g, str, String.valueOf(R.id.container), "widget", PublishGuideWidgetAction.i.invoke(), null));
            C464620I3t.LJ(i, remoteViews, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load lynx plugin failed: ");
        sb.append(it.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        ALog.d("LynxSchemaUtils", strRelease);
        UGAllLinksManager.INSTANCE.reportError(aLambdaS107S1200000_25.s0, strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) aLambdaS107S1200000_25.l2, R.string.__res_0x7f1136c5, 1));
        C1144230fly.LIZJ(String.valueOf(it.getMessage()), aLambdaS107S1200000_25.s0, false);
        Function1 function1 = (Function1) aLambdaS107S1200000_25.l1;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) throws JSONException {
        int iIntValue;
        List<C1105140ekv> listLIZJ;
        C1105140ekv c1105140ekv;
        Integer numLIZ;
        List<C1105140ekv> listLIZJ2;
        C1105140ekv c1105140ekv2;
        Integer numLIZIZ;
        String target = (String) obj;
        Intrinsics.checkNotNullParameter(target, "target");
        C1105170eky c1105170eky = (C1105170eky) aLambdaS107S1200000_25.l1;
        int iIntValue2 = 0;
        if (c1105170eky != null && (listLIZJ2 = c1105170eky.LIZJ()) != null && (c1105140ekv2 = listLIZJ2.get(0)) != null && (numLIZIZ = c1105140ekv2.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        C1105170eky c1105170eky2 = (C1105170eky) aLambdaS107S1200000_25.l1;
        if (c1105170eky2 != null && (listLIZJ = c1105170eky2.LIZJ()) != null && (c1105140ekv = listLIZJ.get(0)) != null && (numLIZ = c1105140ekv.LIZ()) != null) {
            iIntValue2 = numLIZ.intValue();
        }
        C1105530elY.LIZ(iIntValue, iIntValue2, target, aLambdaS107S1200000_25.s0, "");
        Function1<String, Unit> function1 = ((RewardPushNotification) aLambdaS107S1200000_25.l2).dismissCallback;
        if (function1 != null) {
            function1.invoke(target);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            String sessionId = aLambdaS107S1200000_25.s0;
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C1139690fee c1139690fee = C1139680fed.LIZ.get(sessionId);
            if (c1139690fee != null) {
                c1139690fee.LJFF = C1139680fed.LJIILJJIL;
            }
            C1139680fed.LIZIZ(sessionId);
        } else {
            C0UZN.LIZ(((LottieFileManager) aLambdaS107S1200000_25.l2).LIZJ, false);
        }
        ALog.i(((LottieFileManager) aLambdaS107S1200000_25.l2).LIZ, "downloadAndLoadLottie resource Valid");
        Function1 function1 = (Function1) aLambdaS107S1200000_25.l1;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (((UserCouponDialog) aLambdaS107S1200000_25.l2).isShowing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("加载CDN图片 ");
            sb.append(aLambdaS107S1200000_25.s0);
            sb.append(" 成功");
            ALog.d("UserCouponDialog", StringBuilderCache.release(sb));
            View view = (View) aLambdaS107S1200000_25.l1;
            if (view != null) {
                view.setBackground(new BitmapDrawable(((UserCouponDialog) aLambdaS107S1200000_25.l2).getContext().getResources(), bitmap));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        Context context = (Context) aLambdaS107S1200000_25.l1;
        MyCollectionWidgetAction.f.getClass();
        AppWidgetKey appWidgetKey = MyCollectionWidgetAction.g;
        installStatusUtilLIZIZ.getClass();
        int[] iArrLJ = InstallStatusUtil.LJ(context, appWidgetKey);
        Context context2 = (Context) aLambdaS107S1200000_25.l1;
        ProfileCollectWidgetData profileCollectWidgetData = (ProfileCollectWidgetData) aLambdaS107S1200000_25.l2;
        String str = aLambdaS107S1200000_25.s0;
        for (int i : iArrLJ) {
            RemoteViews remoteViews = new RemoteViews(context2.getPackageName(), R.layout.__res_0x7f0d0053);
            remoteViews.setTextViewText(R.id.uvg, profileCollectWidgetData.getSubTitle());
            remoteViews.setImageViewBitmap(R.id.avatar_iv, bitmap);
            MyCollectionWidgetAction myCollectionWidgetAction = MyCollectionWidgetAction.f;
            myCollectionWidgetAction.getClass();
            remoteViews.setOnClickPendingIntent(R.id.container, myCollectionWidgetAction.LJIILLIIL(i, context2, MyCollectionWidgetAction.g, str, String.valueOf(R.id.container), "widget", MyCollectionWidgetAction.h.invoke(), null));
            C464620I3t.LJ(i, remoteViews, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        C1133000fTr c1133000fTrLJ;
        C1133020fTt c1133020fTtLJFF;
        C1132930fTk c1132930fTkLJIIIIZZ;
        String strLJII;
        C1133000fTr c1133000fTrLJ2;
        C1133020fTt c1133020fTtLJFF2;
        C1133760fV5 c1133760fV5 = (C1133760fV5) obj;
        if (c1133760fV5 != null) {
            PendantDataSourceForDylite pendantDataSourceForDylite = (PendantDataSourceForDylite) aLambdaS107S1200000_25.l2;
            ALambdaS107S1200000_25 aLambdaS107S1200000_252 = new ALambdaS107S1200000_25(pendantDataSourceForDylite, (PendantDataSourceForDylite) aLambdaS107S1200000_25.s0, (String) aLambdaS107S1200000_25.l1, (Function1<? super C1137290fam, Unit>) 13);
            pendantDataSourceForDylite.getClass();
            C1132990fTq c1132990fTqLIZJ = c1133760fV5.LIZJ();
            if (c1132990fTqLIZJ != null && (c1133000fTrLJ = c1132990fTqLIZJ.LJ()) != null && (c1133020fTtLJFF = c1133000fTrLJ.LJFF()) != null && (c1132930fTkLJIIIIZZ = c1133020fTtLJFF.LJIIIIZZ()) != null && (strLJII = c1132930fTkLJIIIIZZ.LJII()) != null && ((StringsKt__StringsKt.contains$default((CharSequence) strLJII, (CharSequence) "{", false, 2, (Object) null) || Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) strLJII).toString(), "+0")) && (c1133000fTrLJ2 = c1133760fV5.LIZJ().LJ()) != null && (c1133020fTtLJFF2 = c1133000fTrLJ2.LJFF()) != null)) {
                c1133020fTtLJFF2.LJIIJ();
            }
            if (c1133760fV5.LIZ() != null) {
                C1134650fWW.LIZ.getClass();
                C1134650fWW.LJIIL = c1133760fV5.LIZ().intValue() * 1000;
            } else {
                C1134650fWW.LIZ.getClass();
                C1134650fWW.LJIIL = 0L;
            }
            aLambdaS107S1200000_252.invoke(new C1137290fam(new C1137390faw(null, "1478"), new C1137370fau(C1134360fW3.LIZJ, null), new C1137350fas("NORMAL_PLAY", pendantDataSourceForDylite.LIZ.LIZ(c1133760fV5), Boolean.FALSE, "playlet", 32)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS107S1200000_25 aLambdaS107S1200000_25, Object obj) {
        Set<Map.Entry<String, C1105560elb>> setEntrySet;
        C1105560elb c1105560elb;
        Map<String, C1105560elb> data = ((FamiliarActivityTriggerResponse) obj).getData();
        if (data != null && (setEntrySet = data.entrySet()) != null && !setEntrySet.isEmpty()) {
            GoldFamiliarFollowTask goldFamiliarFollowTask = (GoldFamiliarFollowTask) aLambdaS107S1200000_25.l2;
            Function0 function0 = (Function0) aLambdaS107S1200000_25.l1;
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                if (str != null && !StringsKt__StringsKt.isBlank(str) && (c1105560elb = (C1105560elb) entry.getValue()) != null) {
                    goldFamiliarFollowTask.LJFF().LJIIJ();
                    if (Intrinsics.areEqual(str, (Object) null)) {
                        if (c1105560elb.LIZIZ() == 0) {
                            goldFamiliarFollowTask.LJFF().LJIIIZ();
                            String strLJFF = c1105560elb.LJFF();
                            Integer numLIZ = c1105560elb.LIZ();
                            if (numLIZ != null && strLJFF != null && strLJFF.length() > 0) {
                                IGoldFamiliarFollowService iGoldFamiliarFollowServiceLJFF = goldFamiliarFollowTask.LJFF();
                                numLIZ.intValue();
                                iGoldFamiliarFollowServiceLJFF.LJ(strLJFF);
                            }
                            String enterFrom = goldFamiliarFollowTask.LJFF().getEnterFrom();
                            String scene = goldFamiliarFollowTask.LJFF().getScene();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("activity_name", "friend_recommend_incentive");
                            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("is_gold_coins_get_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.promotion.campaign.task.GoldFamiliarFollowTask", "com.ss.android.ugc.aweme.promotion.campaign.task.GoldFamiliarFollowTask", "mobIsGoldCoinsGetSuccessEvent", "()V", "0");
                        } else {
                            String strLJFF2 = c1105560elb.LJFF();
                            if (strLJFF2 != null && strLJFF2.length() > 0) {
                                goldFamiliarFollowTask.LJFF().LJFF(strLJFF2);
                            }
                        }
                        Boolean boolLIZJ = c1105560elb.LIZJ();
                        if (boolLIZJ == null || !boolLIZJ.booleanValue()) {
                            function0.invoke();
                        }
                        goldFamiliarFollowTask.LJFF().LJIIJ();
                        goldFamiliarFollowTask.LJFF().LJJJIL();
                        goldFamiliarFollowTask.LJ();
                    }
                }
            }
            GoldFamiliarFollowTask goldFamiliarFollowTask2 = (GoldFamiliarFollowTask) aLambdaS107S1200000_25.l2;
            if (!goldFamiliarFollowTask2.d) {
                goldFamiliarFollowTask2.LJFF().LIZ();
            }
        } else {
            GoldFamiliarFollowTask goldFamiliarFollowTask3 = (GoldFamiliarFollowTask) aLambdaS107S1200000_25.l2;
            goldFamiliarFollowTask3.LJ();
            goldFamiliarFollowTask3.LJFF().LJJJIL();
            goldFamiliarFollowTask3.LJFF().LJFF("网络错误");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS107S1200000_25 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS107S1200000_25.invoke$1(kotlin.jvm.internal.ALambdaS107S1200000_25, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1200000_25(RewardPushNotification rewardPushNotification, C1105170eky c1105170eky, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = rewardPushNotification;
        this.l1 = c1105170eky;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1200000_25(AbstractPreloadService abstractPreloadService, AbstractPreloadService abstractPreloadService2, ConcurrentHashMap<String, C1111820evh> concurrentHashMap, String str) {
        super(1);
        this.$t = str;
        this.l2 = abstractPreloadService;
        this.l1 = abstractPreloadService2;
        this.s0 = concurrentHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1200000_25(VideoRedPacketShareDialog videoRedPacketShareDialog, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoRedPacketShareDialog;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1200000_25(GoldFamiliarFollowTask goldFamiliarFollowTask, GoldFamiliarFollowTask goldFamiliarFollowTask2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = goldFamiliarFollowTask;
        this.s0 = goldFamiliarFollowTask2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1200000_25(VideoTaskFloatWindowImpl videoTaskFloatWindowImpl, VideoTaskFloatWindowImpl videoTaskFloatWindowImpl2, String str, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = videoTaskFloatWindowImpl;
        this.s0 = videoTaskFloatWindowImpl2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1200000_25(PendantDataSourceForDylite pendantDataSourceForDylite, PendantDataSourceForDylite pendantDataSourceForDylite2, String str, Function1<? super C1137290fam, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = pendantDataSourceForDylite;
        this.s0 = pendantDataSourceForDylite2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1200000_25(UserCouponDialog userCouponDialog, String str, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = userCouponDialog;
        this.s0 = str;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1200000_25(Function0 function0, Function0<Unit> function02, PlayletAppWidgetGuideServiceImpl playletAppWidgetGuideServiceImpl, String str) {
        super(1);
        this.$t = str;
        this.l1 = function0;
        this.l2 = function02;
        this.s0 = playletAppWidgetGuideServiceImpl;
    }
}
