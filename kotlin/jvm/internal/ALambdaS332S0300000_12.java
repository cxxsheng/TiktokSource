package kotlin.jvm.internal;

import X.C0KDE;
import X.C0KMX;
import X.C0L46;
import X.C0L47;
import X.C0L48;
import X.C1EWE;
import X.C518020KDd;
import X.C519040KHb;
import X.C519800KJz;
import X.C520480KMp;
import X.C539420Kyv;
import X.C812820Vnp;
import X.C948730age;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.external.ecom.CommodityShareVideoComposerKt;
import com.ss.android.ugc.aweme.feed.data.AwemeModelManager;
import com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiUploadFileMethod;
import com.ss.android.ugc.aweme.poi.utils.LifeRateVideoStruct;
import com.ss.android.ugc.aweme.poi.utils.LifeVideoResponse;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.services.social.composer.slabs.BizData;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover.InfiniPublishVideoCoverProducer;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS332S0300000_12 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS332S0300000_12(Activity activity, AlbumComposer albumComposer, Creation creation, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
        this.l1 = albumComposer;
        this.l2 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS332S0300000_12(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, Function1<? super RecommendCoverBean, Unit> function1, InfiniPublishVideoCoverProducer infiniPublishVideoCoverProducer) {
        super(2);
        this.$t = infiniPublishVideoCoverProducer;
        this.l1 = lifecycleOwner;
        this.l0 = lifecycleOwner2;
        this.l2 = function1;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS332S0300000_12(kotlin.jvm.internal.Ref.ObjectRef r3, kotlin.jvm.internal.Ref.ObjectRef<com.ss.android.ttve.model.VEFrame> r4, kotlin.jvm.internal.Ref.IntRef r5, java.util.concurrent.CountDownLatch r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 9 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r0 = 2
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l1 = r3
            r1.l2 = r4
            r1.l0 = r5
            r0 = 2
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS332S0300000_12.<init>(kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$IntRef, java.util.concurrent.CountDownLatch, int):void");
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        InfiniPublishVideoCoverProducer.LJ((LifecycleOwner) aLambdaS332S0300000_12.l1, (Function1) aLambdaS332S0300000_12.l0, (InfiniPublishVideoCoverProducer) aLambdaS332S0300000_12.l2, (RecommendCoverBean) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String id = (String) obj2;
        Intrinsics.checkNotNullParameter(id, "id");
        ((Ref.IntRef) aLambdaS332S0300000_12.l0).element = 1;
        C948730age c948730age = (C948730age) aLambdaS332S0300000_12.l1;
        if (c948730age != null) {
            c948730age.LJIIIZ.invoke(AFLambdaS365S0000000_12.get$arr$(12));
        }
        ((Function2) aLambdaS332S0300000_12.l2).invoke(id, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, android.graphics.Bitmap] */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        boolean z;
        ?? r4 = (Bitmap) obj;
        int iIntValue = ((Number) obj2).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callbackBitmap get success. bitmap is null?:");
        if (r4 == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C519800KJz.LIZ("get effect bitmap success", StringBuilderCache.release(sb));
        ((Ref.ObjectRef) aLambdaS332S0300000_12.l0).element = r4;
        ((Ref.IntRef) aLambdaS332S0300000_12.l1).element = iIntValue;
        ((CountDownLatch) aLambdaS332S0300000_12.l2).countDown();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        ?? r5 = (String) obj2;
        ((Ref.ObjectRef) aLambdaS332S0300000_12.l1).element = r5;
        if (C519040KHb.LIZ.contains(r5)) {
            TicketGuardManager ticketGuardManager = (TicketGuardManager) aLambdaS332S0300000_12.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verify result ");
            sb.append((String) ((Ref.ObjectRef) aLambdaS332S0300000_12.l1).element);
            ticketGuardManager.LJJIJIIJI(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        List list = (List) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(list, "list");
        IMLog2.LJIIJ(IMModuleTag.RECOVER_MSG, "recovery verify success go to page", null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aLambdaS332S0300000_12.l1, new Intent((Context) aLambdaS332S0300000_12.l1, (Class<?>) ChatRecoverMsgActivity.class));
        ((Function1) aLambdaS332S0300000_12.l0).invoke(Boolean.TRUE);
        EventCenter.unregisterJsEventSubscriber("ucenter_verify_result", (C539420Kyv) aLambdaS332S0300000_12.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ttve.model.VEFrame] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        C519800KJz.LIZ("get origin frame", "success");
        ((Ref.ObjectRef) aLambdaS332S0300000_12.l1).element = (VEFrame) obj;
        ((Ref.IntRef) aLambdaS332S0300000_12.l2).element = iIntValue;
        ((CountDownLatch) aLambdaS332S0300000_12.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtils.LIZ();
        Activity activity = (Activity) aLambdaS332S0300000_12.l0;
        AlbumComposer albumComposer = (AlbumComposer) aLambdaS332S0300000_12.l1;
        Creation creation = (Creation) aLambdaS332S0300000_12.l2;
        C1EWE.LIZIZ(4, "HostCloudGameServiceImpl", "jumpAlbumAndEdit, startAlbum");
        loadServiceByUser.composerService().startAlbum(activity, albumComposer, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        VisitorNetworkApi.LIZ.clear().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS235S0300000_12((C0KDE) aLambdaS332S0300000_12.l2, (C0KDE) aLambdaS332S0300000_12.l1, (CompletionBlock<C0KDE>) aLambdaS332S0300000_12.l0, (Activity) 111), 115), new AConsumerS99S0100000_12((Function1) new ALambdaS235S0300000_12((C0KDE) aLambdaS332S0300000_12.l2, (C0KDE) aLambdaS332S0300000_12.l1, (CompletionBlock<C0KDE>) aLambdaS332S0300000_12.l0, (Activity) 112), 115));
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtils.LIZ();
        Function1 function1 = (Function1) aLambdaS332S0300000_12.l2;
        Context context = (Context) aLambdaS332S0300000_12.l0;
        Creation creation = (Creation) aLambdaS332S0300000_12.l1;
        C1EWE.LIZIZ(4, "HostCloudGameServiceImpl", "jumpToEditorPage, startEditor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(loadServiceByUser.infoService().getRecommendMobParams());
        AwemeModelManager.LIZ.getClass();
        String str = AwemeModelManager.LIZ().LIZ;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("last_group_id", str);
        function1.invoke(linkedHashMap);
        IComposerService iComposerServiceComposerService = loadServiceByUser.composerService();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        EditorComposer infiniEditor = creation.getInfiniEditor();
        Intrinsics.checkNotNull(infiniEditor);
        IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, (Activity) context, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback(), null, 256, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        LifeRateVideoStruct playInfo;
        LifeRateVideoStruct playInfo2;
        LifeVideoResponse lifeVideoResponse = (LifeVideoResponse) obj2;
        if (((Boolean) obj).booleanValue()) {
            XPoiSelectAssetMethod xPoiSelectAssetMethod = (XPoiSelectAssetMethod) aLambdaS332S0300000_12.l2;
            IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS332S0300000_12.l0;
            List list = (List) aLambdaS332S0300000_12.l1;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                String path = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = ((C520480KMp) next).LIZIZ;
                if (lifeVideoResponse != null && (playInfo2 = lifeVideoResponse.getPlayInfo()) != null) {
                    path = playInfo2.getPath();
                }
                if (Intrinsics.areEqual(str, path)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (lifeVideoResponse != null) {
                    playInfo = lifeVideoResponse.getPlayInfo();
                } else {
                    playInfo = null;
                }
                arrayList2.add(new Pair(next2, playInfo));
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            xPoiSelectAssetMethod.getClass();
            XPoiSelectAssetMethod.LIZIZ(iBDXBridgeContext, null, mutableList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        C0L46 storyInfo = (C0L46) obj;
        C0L47 finalDisplayCanvasArea = (C0L47) obj2;
        Intrinsics.checkNotNullParameter(storyInfo, "storyInfo");
        Intrinsics.checkNotNullParameter(finalDisplayCanvasArea, "finalDisplayCanvasArea");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Activity context = (Activity) aLambdaS332S0300000_12.l2;
        Lazy lazy = CommodityShareVideoComposerKt.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS485S0200000_12(storyInfo, finalDisplayCanvasArea, 92));
        CommodityShareVideoComposerKt.LIZ(videoComposer, (C0L48) aLambdaS332S0300000_12.l1);
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Mob mob = videoComposer.getMob();
        if (mob != null) {
            mob.setShootWay("shopping_comment");
        }
        BizData bizData = videoComposer.getBizData();
        if (bizData != null) {
            bizData.setSocialExpress(10);
        }
        BizData bizData2 = videoComposer.getBizData();
        if (bizData2 != null) {
            bizData2.setStorySourceType(Integer.valueOf(storyInfo.LJIIIZ));
        }
        BizData bizData3 = videoComposer.getBizData();
        if (bizData3 != null) {
            bizData3.setExtraUploadMedia(storyInfo.LJIIL);
        }
        C518020KDd c518020KDd = C518020KDd.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create videoComposer duration : ");
        sb.append((System.currentTimeMillis() - jCurrentTimeMillis) / 1000);
        ToolsLogUtil.d(c518020KDd, StringBuilderCache.release(sb));
        ((Function1) aLambdaS332S0300000_12.l0).invoke(videoComposer);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS332S0300000_12 aLambdaS332S0300000_12, Object obj, Object obj2) {
        LifeRateVideoStruct playInfo;
        LifeRateVideoStruct playInfo2;
        String path;
        LifeVideoResponse lifeVideoResponse = (LifeVideoResponse) obj2;
        if (((Boolean) obj).booleanValue()) {
            List<C0KMX> list = (List) aLambdaS332S0300000_12.l0;
            Map map = (Map) aLambdaS332S0300000_12.l1;
            for (C0KMX c0kmx : list) {
                C520480KMp c520480KMp = (C520480KMp) map.get(c0kmx.getId());
                if (c520480KMp == null || (path = c520480KMp.LIZIZ) == null) {
                    path = c0kmx.getPath();
                }
                c0kmx.setPath(path);
            }
            XPoiUploadFileMethod xPoiUploadFileMethod = (XPoiUploadFileMethod) aLambdaS332S0300000_12.l2;
            List list2 = (List) aLambdaS332S0300000_12.l0;
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (true) {
                String path2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String path3 = ((C0KMX) next).getPath();
                if (lifeVideoResponse != null && (playInfo2 = lifeVideoResponse.getPlayInfo()) != null) {
                    path2 = playInfo2.getPath();
                }
                if (Intrinsics.areEqual(path3, path2)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (lifeVideoResponse != null) {
                    playInfo = lifeVideoResponse.getPlayInfo();
                } else {
                    playInfo = null;
                }
                arrayList2.add(new Pair(next2, playInfo));
            }
            XPoiUploadFileMethod.LJ(xPoiUploadFileMethod, null, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS332S0300000_12(Context context, Context context2, Function1<? super Boolean, Unit> function1, C539420Kyv c539420Kyv) {
        super(2);
        this.$t = c539420Kyv;
        this.l1 = context;
        this.l0 = context2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS332S0300000_12(List list, List<C0KMX> list2, XPoiUploadFileMethod xPoiUploadFileMethod, Map<String, C520480KMp> map) {
        super(2);
        this.$t = map;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = xPoiUploadFileMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS332S0300000_12(Activity activity, Activity activity2, C0L48 c0l48, Function1<? super VideoComposer, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = activity;
        this.l1 = activity2;
        this.l0 = c0l48;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS332S0300000_12(Ref.IntRef intRef, Ref.IntRef intRef2, C948730age c948730age, Function2<? super String, ? super Boolean, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l0 = intRef;
        this.l1 = intRef2;
        this.l2 = c948730age;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS332S0300000_12(C0KDE c0kde, C0KDE c0kde2, CompletionBlock<C0KDE> completionBlock, Activity activity) {
        super(2);
        this.$t = activity;
        this.l2 = c0kde;
        this.l1 = c0kde2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS332S0300000_12(Function1 function1, Function1<? super Map<String, String>, Unit> function12, Context context, Creation creation) {
        super(2);
        this.$t = creation;
        this.l2 = function1;
        this.l0 = function12;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS332S0300000_12(XPoiSelectAssetMethod xPoiSelectAssetMethod, XPoiSelectAssetMethod xPoiSelectAssetMethod2, IBDXBridgeContext iBDXBridgeContext, List<C520480KMp> list) {
        super(2);
        this.$t = list;
        this.l2 = xPoiSelectAssetMethod;
        this.l0 = xPoiSelectAssetMethod2;
        this.l1 = iBDXBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS332S0300000_12(Ref.ObjectRef objectRef, TicketGuardManager ticketGuardManager, C812820Vnp c812820Vnp, int i) {
        super(2);
        this.$t = i;
        this.l1 = objectRef;
        this.l2 = ticketGuardManager;
        this.l0 = c812820Vnp;
    }
}
