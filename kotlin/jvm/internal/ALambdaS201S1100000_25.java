package kotlin.jvm.internal;

import X.C0XV2;
import X.C1025390cgI;
import X.C1096650eXE;
import X.C1104600ek3;
import X.C1104760ekJ;
import X.C1105140ekv;
import X.C1105170eky;
import X.C1105530elY;
import X.C1106260emj;
import X.C1127330fKi;
import X.C1128980fNN;
import X.C1129000fNP;
import X.C1131030fQg;
import X.C1133690fUy;
import X.C1134290fVw;
import X.C1134300fVx;
import X.C1134380fW5;
import X.C1134410fW8;
import X.C1134720fWd;
import X.C1139390feA;
import X.C1141290fhE;
import X.C817760Vvn;
import X.InterfaceC1125020fGz;
import X.InterfaceC1129050fNU;
import X.InterfaceC1132230fSc;
import X.TextureViewSurfaceTextureListenerC2349141Gqj;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.RemoteViews;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.vip.presenter.VipEmojiTemplatePresenter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.nlemediajava.nlesession.componentapiimpl.NLE2VEEditor;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.campaign_impl.CampaignBaseServiceImpl;
import com.ss.android.ugc.aweme.campaign_impl.audio.CampaignAudioManager;
import com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lottie.AnimationDelegate;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.rewarded_ad.pendant.Response;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRuleV2;
import com.ss.android.ugc.aweme.task.request.ContactFollowTaskRequest;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import com.ss.android.ugc.campaign.UGCaptionHelper;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.coin.task.share.CoinShareTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.feature.photoflow.PhotoFlowPlayerComponent;
import com.ss.android.ugc.pendant.core.manager.FloatLayerScheduler;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS201S1100000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(InterfaceC1129050fNU interfaceC1129050fNU, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC1129050fNU;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(VipEmojiTemplatePresenter vipEmojiTemplatePresenter, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = vipEmojiTemplatePresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(NewAnimationDelegate newAnimationDelegate, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = newAnimationDelegate;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS201S1100000_25(Response response, Response<C1131030fQg> response2, String str) {
        super(0);
        this.$t = str;
        this.l1 = response;
        this.s0 = response2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(PageRuleV2 pageRuleV2, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageRuleV2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(BaseCoinManager baseCoinManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseCoinManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(CoinTaskManager coinTaskManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = coinTaskManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(CoinShareTaskManager coinShareTaskManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = coinShareTaskManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(WatchVideoTaskComponent watchVideoTaskComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = watchVideoTaskComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS201S1100000_25(Ref.ObjectRef objectRef, Ref.ObjectRef<File> objectRef2, String str) {
        super(0);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        ((VipEmojiTemplatePresenter) aLambdaS201S1100000_25.l1).LIZ.dismissWithToast(aLambdaS201S1100000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        return new C1096650eXE(aLambdaS201S1100000_25.s0, ((NLE2VEEditor) aLambdaS201S1100000_25.l1).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        ((BaseCoinManager) aLambdaS201S1100000_25.l1).LJIILIIL(aLambdaS201S1100000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        C1131030fQg c1131030fQg = (C1131030fQg) ((Response) aLambdaS201S1100000_25.l1).getData();
        if (c1131030fQg != null) {
            c1131030fQg.LJIIL = new JSONObject(aLambdaS201S1100000_25.s0).optString("data");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        CampaignLogger.INSTANCE.d("CoinTaskManager", "reTryGetTask to getTaskFromRemote");
        ((CoinTaskManager) aLambdaS201S1100000_25.l1).LIZJ(aLambdaS201S1100000_25.s0, null, false, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        CoinTaskManager coinTaskManager = (CoinTaskManager) aLambdaS201S1100000_25.l1;
        coinTaskManager.LJII(coinTaskManager.x, aLambdaS201S1100000_25.s0, coinTaskManager.j, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        Context context = ((CoinShareTaskManager) aLambdaS201S1100000_25.l1).e;
        if (context != null) {
            String str = aLambdaS201S1100000_25.s0;
            C1106260emj c1106260emj = new C1106260emj();
            c1106260emj.LIZ = str;
            c1106260emj.LIZ(context);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(((CoinShareTaskManager) aLambdaS201S1100000_25.l1).e, aLambdaS201S1100000_25.s0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        String str;
        WatchVideoTaskComponent watchVideoTaskComponent = (WatchVideoTaskComponent) aLambdaS201S1100000_25.l1;
        InterfaceC1132230fSc interfaceC1132230fSc = watchVideoTaskComponent.f;
        if (interfaceC1132230fSc != null) {
            C1127330fKi c1127330fKi = watchVideoTaskComponent.e;
            if (c1127330fKi != null) {
                str = c1127330fKi.LIZIZ;
            } else {
                str = null;
            }
            interfaceC1132230fSc.LJJII(str, "text", aLambdaS201S1100000_25.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        LottieAnimationView lottieAnimationView = ((AnimationDelegate) aLambdaS201S1100000_25.l1).LIZIZ;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.setAnimation(aLambdaS201S1100000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = ((AnimationDelegate) aLambdaS201S1100000_25.l1).LIZJ;
        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2349141Gqj);
        textureViewSurfaceTextureListenerC2349141Gqj.setSrc(C1139390feA.LIZ(aLambdaS201S1100000_25.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        LottieAnimationView lottieAnimationView = ((AnimationDelegate) aLambdaS201S1100000_25.l1).LIZIZ;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.setImageAssetsFolder(aLambdaS201S1100000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = ((AnimationDelegate) aLambdaS201S1100000_25.l1).LIZJ;
        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2349141Gqj);
        textureViewSurfaceTextureListenerC2349141Gqj.setImageFolder(aLambdaS201S1100000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        LottieAnimationView lottieAnimationView = ((NewAnimationDelegate) aLambdaS201S1100000_25.l1).LIZJ;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.setImageAssetsFolder(aLambdaS201S1100000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = ((NewAnimationDelegate) aLambdaS201S1100000_25.l1).LIZLLL;
        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2349141Gqj);
        textureViewSurfaceTextureListenerC2349141Gqj.setImageFolder(aLambdaS201S1100000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        VirgoServiceImpl.LJIIIIZZ().LIZLLL(aLambdaS201S1100000_25.s0);
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS201S1100000_25.l1;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1125020fGz.class);
        ((InterfaceC1125020fGz) xBaseModelCreateXModel).setCode(1);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        Observable<C1104760ekJ> followTask;
        ContactFollowTaskRequest.API api = ContactFollowTaskRequest.LIZ;
        if (api != null && (followTask = api.getFollowTask(aLambdaS201S1100000_25.s0)) != null) {
            followTask.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25((Function1) aLambdaS201S1100000_25.l1, (Function1<? super RemoteViews, Unit>) 209), 115), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25((Function1) aLambdaS201S1100000_25.l1, (Function1<? super RemoteViews, Unit>) 210), 115));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        File file = (File) ((Ref.ObjectRef) aLambdaS201S1100000_25.l1).element;
        if (file == null || !file.exists()) {
            ALog.i("CampaignAudioManager", "DownloadTimeout");
            CampaignAudioManager.LIZJ("download sound timeout", aLambdaS201S1100000_25.s0, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        FloatLayerScheduler.g.remove((InterfaceC1129050fNU) aLambdaS201S1100000_25.l1);
        ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC1129050fNU>> concurrentHashMap = FloatLayerScheduler.f;
        CopyOnWriteArraySet<InterfaceC1129050fNU> copyOnWriteArraySet = concurrentHashMap.get(aLambdaS201S1100000_25.s0);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.remove((InterfaceC1129050fNU) aLambdaS201S1100000_25.l1);
        }
        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
        C1128980fNN c1128980fNN = FloatLayerScheduler.k;
        Intrinsics.checkNotNull(c1128980fNN);
        FloatLayerScheduler.LIZIZ(c1128980fNN, concurrentHashMap);
        C1128980fNN c1128980fNN2 = FloatLayerScheduler.k;
        InterfaceC1129050fNU interfaceC1129050fNU = (InterfaceC1129050fNU) aLambdaS201S1100000_25.l1;
        Intrinsics.checkNotNull(interfaceC1129050fNU);
        C1129000fNP.LJFF(c1128980fNN2, interfaceC1129050fNU, 3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        SimpleDraweeView simpleDraweeView;
        if (!TextUtils.isEmpty(aLambdaS201S1100000_25.s0)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS201S1100000_25.l1).c, R.id.nal);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RemoteImageView) {
                simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                simpleDraweeView = null;
            }
            C1141290fhE.LIZ("updateStaticCoinPacketImage", simpleDraweeView, aLambdaS201S1100000_25.s0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load bitmap fail, get local, level=");
        sb.append(aLambdaS201S1100000_25.s0);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Function1 function1 = (Function1) aLambdaS201S1100000_25.l1;
        if (function1 != null) {
            Map<String, String> map = ChatMilestoneUIManager.LIZ;
            function1.invoke(ChatMilestoneUIManager.LIZJ(aLambdaS201S1100000_25.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        String str;
        C1025390cgI c1025390cgI = ((PageRuleV2) aLambdaS201S1100000_25.l1).LJ;
        String str2 = null;
        if (c1025390cgI != null) {
            str = c1025390cgI.LIZ;
        } else {
            str = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(str, "detail", false, 2, null)) {
            PageRuleV2 pageRuleV2 = (PageRuleV2) aLambdaS201S1100000_25.l1;
            Function2<String, String, Boolean> function2 = pageRuleV2.LIZLLL;
            C1025390cgI c1025390cgI2 = pageRuleV2.LJ;
            if (c1025390cgI2 != null) {
                str2 = c1025390cgI2.LIZ;
            }
            ((PageRuleV2) aLambdaS201S1100000_25.l1).LIZIZ(Boolean.valueOf(function2.invoke(str2, aLambdaS201S1100000_25.s0).booleanValue()));
            String str3 = ((PageRuleV2) aLambdaS201S1100000_25.l1).LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" 2 current page is ");
            sb.append(((PageRuleV2) aLambdaS201S1100000_25.l1).LJ);
            sb.append("|refer:");
            sb.append(aLambdaS201S1100000_25.s0);
            ALog.d(str3, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        int iIntValue;
        List<C1105140ekv> listLIZJ;
        C1105140ekv c1105140ekv;
        Integer numLIZ;
        List<C1105140ekv> listLIZJ2;
        C1105140ekv c1105140ekv2;
        Integer numLIZIZ;
        C1105170eky c1105170eky = (C1105170eky) aLambdaS201S1100000_25.l1;
        int iIntValue2 = 0;
        if (c1105170eky != null && (listLIZJ2 = c1105170eky.LIZJ()) != null && (c1105140ekv2 = listLIZJ2.get(0)) != null && (numLIZIZ = c1105140ekv2.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        C1105170eky c1105170eky2 = (C1105170eky) aLambdaS201S1100000_25.l1;
        if (c1105170eky2 != null && (listLIZJ = c1105170eky2.LIZJ()) != null && (c1105140ekv = listLIZJ.get(0)) != null && (numLIZ = c1105140ekv.LIZ()) != null) {
            iIntValue2 = numLIZ.intValue();
        }
        C1105530elY.LIZIZ(iIntValue, iIntValue2, "snackbar", aLambdaS201S1100000_25.s0, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        String str;
        String str2 = aLambdaS201S1100000_25.s0;
        boolean z = true;
        if (str2 == null || str2.length() != 0) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            String str3 = aLambdaS201S1100000_25.s0;
            if (str3 != null && str3.length() != 0) {
                str = aLambdaS201S1100000_25.s0;
            } else {
                str = "任务完成";
            }
            DmtToast.makeNeutralToast(currentActivity, str).show();
        }
        String str4 = ((C1104600ek3) aLambdaS201S1100000_25.l1).LIZLLL;
        if (str4 != null && str4.length() != 0) {
            z = false;
        }
        if (!z) {
            ALog.i("VideoTaskHelper", "try show toast");
            DmtToast.makeNeutralToast(AppMonitor.INSTANCE.getCurrentActivity(), ((C1104600ek3) aLambdaS201S1100000_25.l1).LIZLLL).show();
        } else {
            ALog.i("VideoTaskHelper", "try show caption");
            UGCaptionHelper uGCaptionHelper = UGCaptionHelper.LIZ;
            C0XV2 c0xv2 = ((C1104600ek3) aLambdaS201S1100000_25.l1).LIZJ;
            uGCaptionHelper.getClass();
            UGCaptionHelper.LIZIZ(c0xv2);
        }
        if (StringUtilsKt.isNonNullOrEmpty(((C1104600ek3) aLambdaS201S1100000_25.l1).LJ)) {
            CampaignBaseServiceImpl.LJFF().LIZLLL(((C1104600ek3) aLambdaS201S1100000_25.l1).LJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS201S1100000_25 aLambdaS201S1100000_25) {
        ((PhotoFlowPlayerComponent) aLambdaS201S1100000_25.l1).LJIIL(aLambdaS201S1100000_25.s0, false);
        LuckyBirdServiceImpl.LIZ().LJIIZILJ("photo_scroll_stop", new C1134720fWd(new C1133690fUy(null, new C1134290fVw(null, null, new C1134300fVx(null, null, new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8(C817760Vvn.LJFF(R.string.__res_0x7f116b30), "#FFFFFF", true, null, 15.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), null, null, null, null, null, null), null, null, null, null, 0, 0), null, null, null, null, null, 0, null), (List) null, 6), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS201S1100000_25(String str, String str2, CompletionBlock<InterfaceC1125020fGz> completionBlock) {
        super(0);
        this.$t = completionBlock;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(String str, NLE2VEEditor nLE2VEEditor, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = nLE2VEEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS201S1100000_25(String str, String str2, Function1<? super Drawable, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(String str, EnhanceViewBlock enhanceViewBlock, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = enhanceViewBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(String str, C1104600ek3 c1104600ek3, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1104600ek3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(C1105170eky c1105170eky, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1105170eky;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(PhotoFlowPlayerComponent photoFlowPlayerComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = photoFlowPlayerComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S1100000_25(AnimationDelegate animationDelegate, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = animationDelegate;
        this.s0 = str;
    }
}
