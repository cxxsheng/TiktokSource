package kotlin.jvm.internal;

import X.AbstractC2354141Gyn;
import X.C0OP6;
import X.C0OQ3;
import X.C0OQA;
import X.C1559180qZF;
import X.C1559190qZG;
import X.C1748690vUu;
import X.C2336421GQz;
import X.C2336491GRg;
import X.C2339041GaR;
import X.C2339071GaU;
import X.C2339091GaW;
import X.C2339241Gal;
import X.C2340041Gc3;
import X.C2340461Gcj;
import X.C2345421Gkj;
import X.C2345431Gkk;
import X.C2345441Gkl;
import X.C2348651Gpw;
import X.C2349571GrQ;
import X.C2349611GrU;
import X.C2349701Grd;
import X.C2353921GyR;
import X.C2353931GyS;
import X.C2353941GyT;
import X.C2353971GyW;
import X.C2354061Gyf;
import X.C2354081Gyh;
import X.C2354101Gyj;
import X.C2354111Gyk;
import X.C2354121Gyl;
import X.C2354131Gym;
import X.C440110H7m;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2336471GRe;
import X.InterfaceC2336481GRf;
import X.InterfaceC2345491Gkq;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetFileDescriptor;
import android.os.Debug;
import android.os.Process;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.marketing.sdk.impl.data.TrackData;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.api.XResourceType;
import com.bytedance.ies.xelement.audiott.bean.XAudioSrc;
import com.bytedance.ies.xelement.audiott.transform.ResourceLoaderTTTransformer;
import com.bytedance.ies.xelement.defaultimpl.player.impl.ResourceLoaderPlayableTransformer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.sdk.media.process.MediaProcessor;
import com.ss.android.ugc.aweme.im.sdk.media.process.livePhoto.LivePhotoPermissionCheckProcess;
import com.ss.android.ugc.aweme.im.sdk.media.process.pic.PicPermissionCheckProcess;
import com.ss.android.ugc.aweme.im.sdk.media.process.video.VideoPermissionCheckProcess;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.TicketInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.viewholder.LiveLocalLifeGoodsShelvesViewHolder;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.model.AutoCollectCouponResponse;
import com.ss.android.ugc.aweme.miniapp.entrance.IServiceInstanceCreator;
import com.ss.android.ugc.aweme.miniapp.entrance.PluginServiceWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;

/* loaded from: classes48.dex */
public class ALambdaS273S0300000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS273S0300000_51(C2336421GQz c2336421GQz, IMessage iMessage, IBDXBridgeContext iBDXBridgeContext, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2336421GQz;
        this.l1 = iMessage;
        this.l0 = iBDXBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(C2353931GyS c2353931GyS, C2353931GyS c2353931GyS2, C2353971GyW c2353971GyW, Function1<? super C2354121Gyl, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = c2353931GyS;
        this.l2 = c2353931GyS2;
        this.l1 = c2353971GyW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(C2353931GyS c2353931GyS, C2353931GyS c2353931GyS2, C2354081Gyh c2354081Gyh, Function1<? super C2354121Gyl, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = c2353931GyS;
        this.l2 = c2353931GyS2;
        this.l1 = c2354081Gyh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(C2353941GyT c2353941GyT, C2353941GyT c2353941GyT2, Function0<Unit> function0, Function1<? super C2354121Gyl, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = c2353941GyT;
        this.l1 = c2353941GyT2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(LivePromotionListPagingDataSource livePromotionListPagingDataSource, LivePromotionListPagingDataSource livePromotionListPagingDataSource2, List<String> list, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = livePromotionListPagingDataSource;
        this.l1 = livePromotionListPagingDataSource2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(CompletionBlock completionBlock, CompletionBlock<InterfaceC2336471GRe> completionBlock2, C440110H7m c440110H7m, InterfaceC2336481GRf interfaceC2336481GRf) {
        super(1);
        this.$t = interfaceC2336481GRf;
        this.l0 = completionBlock;
        this.l2 = completionBlock2;
        this.l1 = c440110H7m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(ResourceLoaderPlayableTransformer resourceLoaderPlayableTransformer, ResourceLoaderPlayableTransformer resourceLoaderPlayableTransformer2, InterfaceC2200501AxZ interfaceC2200501AxZ, Function1<? super C2349611GrU, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = resourceLoaderPlayableTransformer;
        this.l1 = resourceLoaderPlayableTransformer2;
        this.l0 = interfaceC2200501AxZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS273S0300000_51(LiveLocalLifeGoodsShelvesViewHolder liveLocalLifeGoodsShelvesViewHolder, LiveGoodsShelvesCard liveGoodsShelvesCard, TicketInfo ticketInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveLocalLifeGoodsShelvesViewHolder;
        this.l0 = liveGoodsShelvesCard;
        this.l1 = ticketInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(PluginServiceWrapper pluginServiceWrapper, PluginServiceWrapper<Object> pluginServiceWrapper2, Function2<? super String, ? super Integer, Unit> function2, Function2<Object, ? super String, Unit> function22) {
        super(1);
        this.$t = function22;
        this.l2 = pluginServiceWrapper;
        this.l0 = pluginServiceWrapper2;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(Function1 function1, Function1<? super String, Unit> function12, DanmuEmojiEditDialog danmuEmojiEditDialog, Ref.LongRef longRef) {
        super(1);
        this.$t = longRef;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = danmuEmojiEditDialog;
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
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        C2336421GQz c2336421GQz = (C2336421GQz) aLambdaS273S0300000_51.l2;
        IMessage iMessage = (IMessage) aLambdaS273S0300000_51.l1;
        Intrinsics.checkNotNull(iMessage);
        String messageMethod = ((IMessage) aLambdaS273S0300000_51.l1).getMessageMethod();
        Intrinsics.checkNotNullExpressionValue(messageMethod, "getMessageMethod(...)");
        IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS273S0300000_51.l0;
        c2336421GQz.getClass();
        C2336421GQz.LIZ(iMessage, messageMethod, iBDXBridgeContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        C2354131Gym it = (C2354131Gym) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<String, String> mapLIZ = C2354061Gyf.LIZ(it, (C2353921GyR) aLambdaS273S0300000_51.l1);
        MediaProcessor.LIZIZ(it, (C2353921GyR) aLambdaS273S0300000_51.l1);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene save_to_album saveStoryVideoToAlbum VideoProcessResult: ");
        sb.append(it);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!((C2353921GyR) aLambdaS273S0300000_51.l1).LJI) {
            Function0 function0 = (Function0) aLambdaS273S0300000_51.l0;
            if (function0 != null) {
                function0.invoke();
            }
            ((Function1) aLambdaS273S0300000_51.l2).invoke(new Pair(it, mapLIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            Function1 function1 = (Function1) aLambdaS273S0300000_51.l1;
            C2354121Gyl c2354121Gyl = new C2354121Gyl();
            LivePhotoPermissionCheckProcess livePhotoPermissionCheckProcess = (LivePhotoPermissionCheckProcess) aLambdaS273S0300000_51.l2;
            c2354121Gyl.LIZ = false;
            c2354121Gyl.LIZLLL = "checkPermission failed";
            c2354121Gyl.LIZJ = -4;
            c2354121Gyl.LIZIZ = livePhotoPermissionCheckProcess.LIZ;
            function1.invoke(c2354121Gyl);
        } else {
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((LivePhotoPermissionCheckProcess) aLambdaS273S0300000_51.l2).LIZIZ;
            if (abstractC2354141Gyn != 0) {
                abstractC2354141Gyn.LIZ((C2353941GyT) aLambdaS273S0300000_51.l0, (Function1) aLambdaS273S0300000_51.l1);
            } else {
                Function1 function12 = (Function1) aLambdaS273S0300000_51.l1;
                C2354121Gyl c2354121Gyl2 = new C2354121Gyl();
                LivePhotoPermissionCheckProcess livePhotoPermissionCheckProcess2 = (LivePhotoPermissionCheckProcess) aLambdaS273S0300000_51.l2;
                c2354121Gyl2.LIZ = true;
                c2354121Gyl2.LIZIZ = livePhotoPermissionCheckProcess2.LIZ;
                function12.invoke(c2354121Gyl2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            Function1 function1 = (Function1) aLambdaS273S0300000_51.l1;
            C2354121Gyl c2354121Gyl = new C2354121Gyl();
            PicPermissionCheckProcess picPermissionCheckProcess = (PicPermissionCheckProcess) aLambdaS273S0300000_51.l2;
            c2354121Gyl.LIZ = false;
            c2354121Gyl.LIZLLL = "checkPermission failed";
            c2354121Gyl.LIZJ = -4;
            c2354121Gyl.LIZIZ = picPermissionCheckProcess.LIZ;
            function1.invoke(c2354121Gyl);
        } else {
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((PicPermissionCheckProcess) aLambdaS273S0300000_51.l2).LIZIZ;
            if (abstractC2354141Gyn != 0) {
                abstractC2354141Gyn.LIZ((C2353931GyS) aLambdaS273S0300000_51.l0, (Function1) aLambdaS273S0300000_51.l1);
            } else {
                Function1 function12 = (Function1) aLambdaS273S0300000_51.l1;
                C2354121Gyl c2354121Gyl2 = new C2354121Gyl();
                PicPermissionCheckProcess picPermissionCheckProcess2 = (PicPermissionCheckProcess) aLambdaS273S0300000_51.l2;
                c2354121Gyl2.LIZ = true;
                c2354121Gyl2.LIZIZ = picPermissionCheckProcess2.LIZ;
                function12.invoke(c2354121Gyl2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = (String) it.getFirst();
        String str2 = (String) it.getSecond();
        if (C1748690vUu.LIZ(str)) {
            C2353931GyS c2353931GyS = (C2353931GyS) aLambdaS273S0300000_51.l0;
            c2353931GyS.LJIIIIZZ = str;
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2354081Gyh) aLambdaS273S0300000_51.l2).LIZIZ;
            if (abstractC2354141Gyn == 0) {
                Function1 function1 = (Function1) aLambdaS273S0300000_51.l1;
                C2354121Gyl c2354121Gyl = new C2354121Gyl();
                C2354081Gyh c2354081Gyh = (C2354081Gyh) aLambdaS273S0300000_51.l2;
                c2354121Gyl.LIZ = true;
                c2354121Gyl.LIZIZ = c2354081Gyh.LIZ;
                c2354121Gyl.LJFF = str;
                function1.invoke(c2354121Gyl);
            } else {
                abstractC2354141Gyn.LIZ(c2353931GyS, (Function1) aLambdaS273S0300000_51.l1);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS273S0300000_51.l1;
            C2354121Gyl c2354121Gyl2 = new C2354121Gyl();
            C2354081Gyh c2354081Gyh2 = (C2354081Gyh) aLambdaS273S0300000_51.l2;
            c2354121Gyl2.LIZ = false;
            c2354121Gyl2.LIZLLL = str2;
            c2354121Gyl2.LIZIZ = c2354081Gyh2.LIZ;
            c2354121Gyl2.LIZJ = -2;
            function12.invoke(c2354121Gyl2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            Function1 function1 = (Function1) aLambdaS273S0300000_51.l1;
            C2354131Gym c2354131Gym = new C2354131Gym(0);
            VideoPermissionCheckProcess videoPermissionCheckProcess = (VideoPermissionCheckProcess) aLambdaS273S0300000_51.l2;
            c2354131Gym.LIZ = false;
            c2354131Gym.LIZLLL = "checkPermission failed";
            c2354131Gym.LIZJ = -4;
            c2354131Gym.LIZIZ = videoPermissionCheckProcess.LIZ;
            function1.invoke(c2354131Gym);
        } else {
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((VideoPermissionCheckProcess) aLambdaS273S0300000_51.l2).LIZIZ;
            if (abstractC2354141Gyn != 0) {
                abstractC2354141Gyn.LIZ((C2353921GyR) aLambdaS273S0300000_51.l0, (Function1) aLambdaS273S0300000_51.l1);
            } else {
                Function1 function12 = (Function1) aLambdaS273S0300000_51.l1;
                C2354131Gym c2354131Gym2 = new C2354131Gym(0);
                VideoPermissionCheckProcess videoPermissionCheckProcess2 = (VideoPermissionCheckProcess) aLambdaS273S0300000_51.l2;
                c2354131Gym2.LIZ = true;
                c2354131Gym2.LIZIZ = videoPermissionCheckProcess2.LIZ;
                function12.invoke(c2354131Gym2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        String str;
        String string;
        LiveLocalLifeGoodsShelvesViewHolder liveLocalLifeGoodsShelvesViewHolder = (LiveLocalLifeGoodsShelvesViewHolder) aLambdaS273S0300000_51.l2;
        LiveGoodsShelvesCard liveGoodsShelvesCard = (LiveGoodsShelvesCard) aLambdaS273S0300000_51.l0;
        int i = LiveLocalLifeGoodsShelvesViewHolder.T;
        liveLocalLifeGoodsShelvesViewHolder.j2(liveGoodsShelvesCard, false);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((LiveLocalLifeGoodsShelvesViewHolder) aLambdaS273S0300000_51.l2).a;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TicketInfo ticketInfo = (TicketInfo) aLambdaS273S0300000_51.l1;
        String ticketMerchantId = ticketInfo.getTicketMerchantId();
        if (ticketMerchantId != null) {
            linkedHashMap.put("coupon_id", ticketMerchantId);
        }
        Integer couponTypeNumber = ticketInfo.getCouponTypeNumber();
        if (couponTypeNumber != null && (string = couponTypeNumber.toString()) != null) {
            linkedHashMap.put("coupon_type", string);
        }
        C2340041Gc3.LIZIZ(str, "project_card", "card", "3002", "fail", "error", linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        String track = (String) obj;
        Intrinsics.checkNotNullParameter(track, "track");
        Hive hive = Hive.INSTANCE;
        Class clsLIZIZ = ((PluginServiceWrapper) aLambdaS273S0300000_51.l2).LIZIZ();
        hive.getClass();
        IServiceInstanceCreator iServiceInstanceCreator = (IServiceInstanceCreator) Hive.LIZIZ(clsLIZIZ);
        if (iServiceInstanceCreator != null) {
            ?? serviceInstance = iServiceInstanceCreator.getServiceInstance();
            PluginServiceWrapper pluginServiceWrapper = (PluginServiceWrapper) aLambdaS273S0300000_51.l2;
            Function2 function2 = (Function2) aLambdaS273S0300000_51.l1;
            pluginServiceWrapper.LIZ = serviceInstance;
            function2.invoke(serviceInstance, track);
        } else {
            BdpLogger.w("PluginServiceWrapper", "Plugin loaded async but get service failed, check mira logs to find reason");
            Function2 function22 = (Function2) aLambdaS273S0300000_51.l0;
            if (function22 != null) {
                function22.invoke(track, 10001);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        String message = (String) obj;
        Intrinsics.checkNotNullParameter(message, "message");
        ((C2339091GaW) aLambdaS273S0300000_51.l1).LJII = true;
        TrackData trackData = new TrackData();
        ServiceBuilder serviceBuilder = (ServiceBuilder) aLambdaS273S0300000_51.l2;
        trackData.setEnterFrom(C2339071GaU.LIZIZ(serviceBuilder));
        trackData.setPageName(C2339071GaU.LJ(serviceBuilder));
        C2339041GaR.LIZIZ(trackData, C2339071GaU.LIZJ((ServiceBuilder) aLambdaS273S0300000_51.l2), CollectionsKt__CollectionsKt.emptyList(), 2, message);
        IECHostALogService iECHostALogService = C2339241Gal.LIZ;
        C2339241Gal.LIZ("requestError");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorMessage ==>  ");
        sb.append(message);
        C2339241Gal.LIZ(StringBuilderCache.release(sb));
        Function2 function2 = (Function2) aLambdaS273S0300000_51.l0;
        if (function2 != null) {
            function2.invoke("errorRequest", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Function1 function1 = (Function1) aLambdaS273S0300000_51.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadEmojiImage failed: ");
        sb.append(throwable.getMessage());
        function1.invoke(StringBuilderCache.release(sb));
        ((DanmuEmojiEditDialog) aLambdaS273S0300000_51.l2).danmuEmojiMob.LJII = Long.valueOf(System.currentTimeMillis() - ((Ref.LongRef) aLambdaS273S0300000_51.l1).element);
        DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aLambdaS273S0300000_51.l2;
        C2348651Gpw c2348651Gpw = danmuEmojiEditDialog.danmuEmojiMob;
        c2348651Gpw.LIZIZ = 0;
        c2348651Gpw.LIZJ = "upload_image";
        danmuEmojiEditDialog.logDanmuEmojiTech(c2348651Gpw);
        return Observable.empty();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        Function1 function1 = (Function1) aLambdaS273S0300000_51.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload sticker failed: ");
        sb.append(((Throwable) obj).getMessage());
        function1.invoke(StringBuilderCache.release(sb));
        ((DanmuEmojiEditDialog) aLambdaS273S0300000_51.l2).danmuEmojiMob.LJIIIIZZ = Long.valueOf(System.currentTimeMillis() - ((Ref.LongRef) aLambdaS273S0300000_51.l1).element);
        DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aLambdaS273S0300000_51.l2;
        C2348651Gpw c2348651Gpw = danmuEmojiEditDialog.danmuEmojiMob;
        c2348651Gpw.LIZIZ = 0;
        c2348651Gpw.LIZJ = "create_emoticon";
        danmuEmojiEditDialog.logDanmuEmojiTech(c2348651Gpw);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        C2354121Gyl it = (C2354121Gyl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2354061Gyf.LIZ(it, (C2353941GyT) aLambdaS273S0300000_51.l0);
        MediaProcessor.LIZIZ(it, (C2353941GyT) aLambdaS273S0300000_51.l0);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePhotoProcessContext: ");
        sb.append(it);
        sb.append(" currentThread ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!((C2353941GyT) aLambdaS273S0300000_51.l0).LJI) {
            Function0 function0 = (Function0) aLambdaS273S0300000_51.l1;
            if (function0 != null) {
                function0.invoke();
            }
            ((Function1) aLambdaS273S0300000_51.l2).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        Map mapLIZIZ;
        Collection collectionValues;
        String uniqueIndex;
        C0OQA c0oqa = (C0OQA) obj;
        if (c0oqa != null && c0oqa.statusCode == 0) {
            if (((Boolean) ((LivePromotionListPagingDataSource) aLambdaS273S0300000_51.l2).LJIIZILJ.getValue()).booleanValue()) {
                mapLIZIZ = c0oqa.LIZJ();
            } else {
                mapLIZIZ = c0oqa.LIZIZ();
            }
            if (mapLIZIZ != null && (collectionValues = mapLIZIZ.values()) != null && (!collectionValues.isEmpty())) {
                PromotionCategory promotionCategoryLJII = ((LivePromotionListPagingDataSource) aLambdaS273S0300000_51.l2).LIZLLL.LJII();
                LivePromotionListPagingDataSource livePromotionListPagingDataSource = (LivePromotionListPagingDataSource) aLambdaS273S0300000_51.l2;
                InterfaceC2345491Gkq interfaceC2345491Gkq = livePromotionListPagingDataSource.LIZLLL;
                C2345431Gkk c2345431Gkk = livePromotionListPagingDataSource.LIZJ;
                Pair<List<C0OP6>, List<C0OQ3>> pairLJIIL = interfaceC2345491Gkq.LJIIL(c2345431Gkk.LJIJI, c2345431Gkk.LIZJ, C2345441Gkl.LIZ(c0oqa), 0);
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) pairLJIIL.getFirst());
                ArrayList arrayList = new ArrayList();
                C0OP6 c0op6 = (C0OP6) CollectionsKt___CollectionsKt.firstOrNull(mutableList);
                if (c0op6 != null && c0op6.isOnTopExplaining()) {
                    arrayList.add(CollectionsKt___CollectionsKt.first(mutableList));
                    CollectionsKt__MutableCollectionsKt.removeFirstOrNull(mutableList);
                }
                List list = (List) aLambdaS273S0300000_51.l1;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    Iterator it = mutableList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (Intrinsics.areEqual(((C0OP6) next).getProductId(), obj2)) {
                                if (next != null) {
                                    arrayList2.add(next);
                                }
                            }
                        }
                    }
                }
                arrayList.addAll(arrayList2);
                InterfaceC2345491Gkq interfaceC2345491Gkq2 = ((LivePromotionListPagingDataSource) aLambdaS273S0300000_51.l2).LIZLLL;
                if (promotionCategoryLJII == null || (uniqueIndex = promotionCategoryLJII.getUniqueIndex()) == null) {
                    uniqueIndex = "";
                }
                interfaceC2345491Gkq2.LJIIIIZZ(uniqueIndex, arrayList, 0, RangesKt___RangesKt.coerceAtLeast(arrayList.size() - 1, 0), -1, pairLJIIL.getSecond());
            }
            ((Function0) aLambdaS273S0300000_51.l0).invoke();
        } else {
            ((Function0) aLambdaS273S0300000_51.l0).invoke();
            LivePromotionListPagingDataSource livePromotionListPagingDataSource2 = (LivePromotionListPagingDataSource) aLambdaS273S0300000_51.l2;
            livePromotionListPagingDataSource2.LJIILL(livePromotionListPagingDataSource2.LIZJ.LJIJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = (String) it.getFirst();
        String str2 = (String) it.getSecond();
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PictureUrlObtainProcess url: ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PictureUrlObtainProcess msg: ");
        sb2.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (C1748690vUu.LIZ(str)) {
            C2353931GyS c2353931GyS = (C2353931GyS) aLambdaS273S0300000_51.l0;
            c2353931GyS.LJII = str;
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2353971GyW) aLambdaS273S0300000_51.l2).LIZIZ;
            if (abstractC2354141Gyn == 0) {
                Function1 function1 = (Function1) aLambdaS273S0300000_51.l1;
                C2354121Gyl c2354121Gyl = new C2354121Gyl();
                c2354121Gyl.LIZ = true;
                function1.invoke(c2354121Gyl);
            } else {
                abstractC2354141Gyn.LIZ(c2353931GyS, (Function1) aLambdaS273S0300000_51.l1);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PictureUrlObtainProcess errorMsg: ");
            sb3.append(str2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            Function1 function12 = (Function1) aLambdaS273S0300000_51.l1;
            C2354121Gyl c2354121Gyl2 = new C2354121Gyl();
            c2354121Gyl2.LIZ = false;
            c2354121Gyl2.LIZLLL = str2;
            c2354121Gyl2.LIZJ = -1;
            function12.invoke(c2354121Gyl2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        Triple it = (Triple) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zBooleanValue = ((Boolean) it.getFirst()).booleanValue();
        String str = (String) it.getSecond();
        String str2 = (String) it.getThird();
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SavePictureToAlbumProcess isSuc ");
        sb.append(zBooleanValue);
        sb.append(" msg ");
        sb.append(str);
        sb.append(" saveToAlbumPathName ");
        sb.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!zBooleanValue) {
            Function1 function1 = (Function1) aLambdaS273S0300000_51.l1;
            C2354121Gyl c2354121Gyl = new C2354121Gyl();
            C2354101Gyj c2354101Gyj = (C2354101Gyj) aLambdaS273S0300000_51.l2;
            c2354121Gyl.LIZ = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SavePictureToAlbumProcess failed ");
            sb2.append(str);
            c2354121Gyl.LIZLLL = StringBuilderCache.release(sb2);
            c2354121Gyl.LIZJ = -5;
            c2354121Gyl.LIZIZ = c2354101Gyj.LIZ;
            function1.invoke(c2354121Gyl);
        } else {
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2354101Gyj) aLambdaS273S0300000_51.l2).LIZIZ;
            if (abstractC2354141Gyn != 0) {
                abstractC2354141Gyn.LIZ((C2353931GyS) aLambdaS273S0300000_51.l0, (Function1) aLambdaS273S0300000_51.l1);
            } else {
                Function1 function12 = (Function1) aLambdaS273S0300000_51.l1;
                C2354121Gyl c2354121Gyl2 = new C2354121Gyl();
                C2354101Gyj c2354101Gyj2 = (C2354101Gyj) aLambdaS273S0300000_51.l2;
                c2354121Gyl2.LIZ = true;
                c2354121Gyl2.LJ = str2;
                c2354121Gyl2.LIZIZ = c2354101Gyj2.LIZ;
                function12.invoke(c2354121Gyl2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        Triple it = (Triple) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zBooleanValue = ((Boolean) it.getFirst()).booleanValue();
        String str = (String) it.getSecond();
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveToAlbumProcess isSuc ");
        sb.append(zBooleanValue);
        sb.append(" msg ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!zBooleanValue) {
            Function1 function1 = (Function1) aLambdaS273S0300000_51.l1;
            C2354131Gym c2354131Gym = new C2354131Gym(0);
            C2354111Gyk c2354111Gyk = (C2354111Gyk) aLambdaS273S0300000_51.l2;
            c2354131Gym.LIZ = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SaveVideoToAlbumProcess failed ");
            sb2.append(str);
            c2354131Gym.LIZLLL = StringBuilderCache.release(sb2);
            c2354131Gym.LIZJ = -5;
            c2354131Gym.LIZIZ = c2354111Gyk.LIZ;
            function1.invoke(c2354131Gym);
        } else {
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2354111Gyk) aLambdaS273S0300000_51.l2).LIZIZ;
            if (abstractC2354141Gyn != 0) {
                abstractC2354141Gyn.LIZ((C2353921GyR) aLambdaS273S0300000_51.l0, (Function1) aLambdaS273S0300000_51.l1);
            } else {
                Function1 function12 = (Function1) aLambdaS273S0300000_51.l1;
                C2354131Gym c2354131Gym2 = new C2354131Gym(0);
                C2354111Gyk c2354111Gyk2 = (C2354111Gyk) aLambdaS273S0300000_51.l2;
                c2354131Gym2.LIZ = true;
                c2354131Gym2.LIZIZ = c2354111Gyk2.LIZ;
                function12.invoke(c2354131Gym2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        String statusMsg;
        String str;
        String str2;
        String string;
        Integer statusCode;
        AutoCollectCouponResponse autoCollectCouponResponse = (AutoCollectCouponResponse) obj;
        if (autoCollectCouponResponse != null) {
            statusMsg = autoCollectCouponResponse.getStatusMsg();
        } else {
            statusMsg = null;
        }
        if (autoCollectCouponResponse != null && (statusCode = autoCollectCouponResponse.getStatusCode()) != null && statusCode.intValue() == 0) {
            ((LiveLocalLifeGoodsShelvesViewHolder) aLambdaS273S0300000_51.l2).j2((LiveGoodsShelvesCard) aLambdaS273S0300000_51.l0, true);
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Context context = ((LiveLocalLifeGoodsShelvesViewHolder) aLambdaS273S0300000_51.l2).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            toastUtils.showToast(context, C2340461Gcj.LIZIZ(R.string.__res_0x7f115273), 1);
            str = "success";
        } else {
            LiveLocalLifeGoodsShelvesViewHolder liveLocalLifeGoodsShelvesViewHolder = (LiveLocalLifeGoodsShelvesViewHolder) aLambdaS273S0300000_51.l2;
            LiveGoodsShelvesCard liveGoodsShelvesCard = (LiveGoodsShelvesCard) aLambdaS273S0300000_51.l0;
            int i = LiveLocalLifeGoodsShelvesViewHolder.T;
            liveLocalLifeGoodsShelvesViewHolder.j2(liveGoodsShelvesCard, false);
            str = "fail";
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((LiveLocalLifeGoodsShelvesViewHolder) aLambdaS273S0300000_51.l2).a;
        if (liveGoodsShelvesViewModel == null || (str2 = liveGoodsShelvesViewModel.a) == null) {
            str2 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TicketInfo ticketInfo = (TicketInfo) aLambdaS273S0300000_51.l1;
        String ticketMerchantId = ticketInfo.getTicketMerchantId();
        if (ticketMerchantId != null) {
            linkedHashMap.put("coupon_id", ticketMerchantId);
        }
        Integer couponTypeNumber = ticketInfo.getCouponTypeNumber();
        if (couponTypeNumber != null && (string = couponTypeNumber.toString()) != null) {
            linkedHashMap.put("coupon_type", string);
        }
        C2340041Gc3.LIZIZ(str2, "project_card", "card", "3002", str, statusMsg, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        XResourceLoadInfo loadInfo = (XResourceLoadInfo) obj;
        Intrinsics.checkNotNullParameter(loadInfo, "loadInfo");
        XResourceType resourceType = loadInfo.getResourceType();
        if (resourceType != null) {
            int i = C1559180qZF.LIZ[resourceType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    String resourcePath = loadInfo.getResourcePath();
                    if (new File(resourcePath).exists()) {
                        Function1 function1 = (Function1) aLambdaS273S0300000_51.l0;
                        if (function1 != null) {
                            function1.invoke(new C2349571GrQ(((XAudioSrc) aLambdaS273S0300000_51.l1).getPlayUrl(), resourcePath, null, null, ((XAudioSrc) aLambdaS273S0300000_51.l1).getPlayModel(), 12));
                        }
                    } else {
                        super/*X.1GrS*/.LIZ((XAudioSrc) aLambdaS273S0300000_51.l1, (Function1) aLambdaS273S0300000_51.l0);
                    }
                }
            } else {
                String resourcePath2 = loadInfo.getResourcePath();
                if (resourcePath2 != null) {
                    try {
                        AssetFileDescriptor assetFileDescriptorOpenFd = ((ResourceLoaderTTTransformer) aLambdaS273S0300000_51.l2).LIZIZ.getAssets().openFd(resourcePath2);
                        Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "context.assets.openFd(path)");
                        Function1 function12 = (Function1) aLambdaS273S0300000_51.l0;
                        if (function12 != null) {
                            function12.invoke(new C2349571GrQ(((XAudioSrc) aLambdaS273S0300000_51.l1).getPlayUrl(), null, null, assetFileDescriptorOpenFd, ((XAudioSrc) aLambdaS273S0300000_51.l1).getPlayModel(), 6));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.xe.aud31.tra5.ResourceLoaderTTTransformer$transform$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        super/*X.1GrS*/.LIZ((XAudioSrc) aLambdaS273S0300000_51.l1, (Function1) aLambdaS273S0300000_51.l0);
                    }
                } else {
                    super/*X.1GrS*/.LIZ((XAudioSrc) aLambdaS273S0300000_51.l1, (Function1) aLambdaS273S0300000_51.l0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        XResourceLoadInfo loadInfo = (XResourceLoadInfo) obj;
        Intrinsics.checkNotNullParameter(loadInfo, "loadInfo");
        XResourceType resourceType = loadInfo.getResourceType();
        if (resourceType != null) {
            int i = C1559190qZG.LIZ[resourceType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    String resourcePath = loadInfo.getResourcePath();
                    if (new File(resourcePath).exists()) {
                        Function1 function1 = (Function1) aLambdaS273S0300000_51.l0;
                        if (function1 != null) {
                            function1.invoke(new C2349611GrU(((InterfaceC2200501AxZ) aLambdaS273S0300000_51.l1).getPlayUrl(), resourcePath, null, null, 28));
                        }
                    } else {
                        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
                        String tag = ((ResourceLoaderPlayableTransformer) aLambdaS273S0300000_51.l2).getTag();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ResourceLoader::resolve::disk::file is not exists::file=");
                        sb.append(resourcePath);
                        c2349701Grd.LIZIZ(tag, StringBuilderCache.release(sb));
                        super/*X.1GrV*/.transformAsync((InterfaceC2200501AxZ) aLambdaS273S0300000_51.l1, (Function1<? super C2349611GrU, Unit>) aLambdaS273S0300000_51.l0);
                    }
                }
            } else {
                String resourcePath2 = loadInfo.getResourcePath();
                if (resourcePath2 != null) {
                    try {
                        AssetFileDescriptor assetFileDescriptorOpenFd = ((ResourceLoaderPlayableTransformer) aLambdaS273S0300000_51.l2).context.getAssets().openFd(resourcePath2);
                        Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "context.assets.openFd(path)");
                        Function1 function12 = (Function1) aLambdaS273S0300000_51.l0;
                        if (function12 != null) {
                            function12.invoke(new C2349611GrU(((InterfaceC2200501AxZ) aLambdaS273S0300000_51.l1).getPlayUrl(), null, assetFileDescriptorOpenFd, null, 22));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.im.ResourceLoaderPlayableTransformer$transformAsync$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        C2349701Grd c2349701Grd2 = C2349701Grd.LIZ;
                        String tag2 = ((ResourceLoaderPlayableTransformer) aLambdaS273S0300000_51.l2).getTag();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ResourceLoader::resolve::assets::openFd=");
                        sb2.append(resourcePath2);
                        sb2.append(", msg=");
                        sb2.append(th.getMessage());
                        c2349701Grd2.LIZIZ(tag2, StringBuilderCache.release(sb2));
                        super/*X.1GrV*/.transformAsync((InterfaceC2200501AxZ) aLambdaS273S0300000_51.l1, (Function1<? super C2349611GrU, Unit>) aLambdaS273S0300000_51.l0);
                    }
                } else {
                    super/*X.1GrV*/.transformAsync((InterfaceC2200501AxZ) aLambdaS273S0300000_51.l1, (Function1<? super C2349611GrU, Unit>) aLambdaS273S0300000_51.l0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS273S0300000_51 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS273S0300000_51.invoke$2(kotlin.jvm.internal.ALambdaS273S0300000_51, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS273S0300000_51 aLambdaS273S0300000_51, Object obj) {
        Object systemService;
        float f;
        float f2;
        Float fValueOf;
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        float fFloatValue = ((Number) obj).floatValue();
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS273S0300000_51.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC2336471GRe.class));
        C440110H7m c440110H7m = (C440110H7m) aLambdaS273S0300000_51.l2;
        InterfaceC2336481GRf interfaceC2336481GRf = (InterfaceC2336481GRf) aLambdaS273S0300000_51.l1;
        InterfaceC2336471GRe interfaceC2336471GRe = (InterfaceC2336471GRe) xBaseModelCreateXModel;
        c440110H7m.getClass();
        Context context = (Context) c440110H7m.provideContext(Context.class);
        if (context != null) {
            systemService = context.getSystemService("activity");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        C2336491GRg c2336491GRg = new C2336491GRg();
        activityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
        Boolean memory_all = interfaceC2336481GRf.getMemory_all();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(memory_all, bool)) {
            f = r13.totalMem / 1048576.0f;
        } else {
            f = -2.0f;
        }
        c2336491GRg.LIZ = f;
        if (Intrinsics.areEqual(interfaceC2336481GRf.getMemory_rest(), bool)) {
            f2 = r13.availMem / 1048576.0f;
        } else {
            f2 = -2.0f;
        }
        c2336491GRg.LIZJ = f2;
        float intExtra = -1.0f;
        if (Intrinsics.areEqual(interfaceC2336481GRf.getMemory_use(), bool)) {
            Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()});
            Intrinsics.checkNotNullExpressionValue(processMemoryInfo, "activityManager.getProce…ArrayOf(Process.myPid()))");
            if (processMemoryInfo.length == 0) {
                c2336491GRg.LIZIZ = -1.0f;
            } else {
                c2336491GRg.LIZIZ = processMemoryInfo[0].getTotalPss() / 1024.0f;
            }
        } else {
            c2336491GRg.LIZIZ = -2.0f;
        }
        if (Intrinsics.areEqual(interfaceC2336481GRf.getMemory_limit(), bool)) {
            c2336491GRg.LIZLLL = activityManager.getLargeMemoryClass();
        } else {
            c2336491GRg.LIZLLL = -2.0f;
        }
        interfaceC2336471GRe.setMemory_all(Float.valueOf(c2336491GRg.LIZ));
        interfaceC2336471GRe.setMemory_use(Float.valueOf(c2336491GRg.LIZIZ));
        interfaceC2336471GRe.setMemory_rest(Float.valueOf(c2336491GRg.LIZJ));
        interfaceC2336471GRe.setMemory_limit(Float.valueOf(c2336491GRg.LIZLLL));
        interfaceC2336471GRe.setCpu_usage(Float.valueOf(fFloatValue));
        if (Intrinsics.areEqual(interfaceC2336481GRf.getTemperature(), bool)) {
            Context context2 = (Context) c440110H7m.provideContext(Context.class);
            if (context2 != null && (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
                intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("temperature", 0) / 10.0f;
            }
            fValueOf = Float.valueOf(intExtra);
        } else {
            fValueOf = Float.valueOf(-2.0f);
        }
        interfaceC2336471GRe.setTemperature(fValueOf);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(Function1 function1, Function1<? super C2354121Gyl, Unit> function12, PicPermissionCheckProcess picPermissionCheckProcess, C2353931GyS c2353931GyS) {
        super(1);
        this.$t = c2353931GyS;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = picPermissionCheckProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(Function1 function1, Function1<? super C2354121Gyl, Unit> function12, C2354101Gyj c2354101Gyj, C2353931GyS c2353931GyS) {
        super(1);
        this.$t = c2353931GyS;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = c2354101Gyj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(C2339091GaW c2339091GaW, C2339091GaW c2339091GaW2, ServiceBuilder serviceBuilder, Function2<? super String, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = c2339091GaW;
        this.l2 = c2339091GaW2;
        this.l0 = serviceBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(C2345421Gkj c2345421Gkj, C2345421Gkj c2345421Gkj2, LivePromotionListViewModel livePromotionListViewModel, List<PromotionCategory> list) {
        super(1);
        this.$t = list;
        this.l1 = c2345421Gkj;
        this.l2 = c2345421Gkj2;
        this.l0 = livePromotionListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(Function1 function1, Function1<? super C2354131Gym, Unit> function12, VideoPermissionCheckProcess videoPermissionCheckProcess, C2353921GyR c2353921GyR) {
        super(1);
        this.$t = c2353921GyR;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = videoPermissionCheckProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(Function1 function1, Function1<? super C2354131Gym, Unit> function12, C2354111Gyk c2354111Gyk, C2353921GyR c2353921GyR) {
        super(1);
        this.$t = c2353921GyR;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = c2354111Gyk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(Function1 function1, Function1<? super C2354121Gyl, Unit> function12, LivePhotoPermissionCheckProcess livePhotoPermissionCheckProcess, C2353941GyT c2353941GyT) {
        super(1);
        this.$t = c2353941GyT;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = livePhotoPermissionCheckProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(C2353921GyR c2353921GyR, C2353921GyR c2353921GyR2, Function0<Unit> function0, Function1<? super Pair<C2354131Gym, ? extends Map<String, String>>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c2353921GyR;
        this.l0 = c2353921GyR2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS273S0300000_51(ResourceLoaderTTTransformer resourceLoaderTTTransformer, ResourceLoaderTTTransformer resourceLoaderTTTransformer2, XAudioSrc xAudioSrc, Function1<? super C2349571GrQ, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = resourceLoaderTTTransformer;
        this.l1 = resourceLoaderTTTransformer2;
        this.l0 = xAudioSrc;
    }
}
