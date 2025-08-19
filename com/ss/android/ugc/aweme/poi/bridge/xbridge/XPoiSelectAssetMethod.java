package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C041T;
import X.C0KLP;
import X.C0KMP;
import X.C0KMQ;
import X.C0KMR;
import X.C0KMU;
import X.C520400KMh;
import X.C520480KMp;
import X.C520490KMq;
import X.C688270QsQ;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import com.ss.android.ugc.aweme.poi.model.UrlStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.utils.CommentCompileUtils;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.poi.utils.LifeRateVideoStruct;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS332S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class XPoiSelectAssetMethod extends C0KMQ implements StatefulMethod {
    public long d;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public static AVPublishInfo LIZ(IBDXBridgeContext iBDXBridgeContext) {
        C0KLP c0klp;
        ComponentCallbacks2 ownerActivity = iBDXBridgeContext.getOwnerActivity();
        if (!(ownerActivity instanceof C0KLP) || (c0klp = (C0KLP) ownerActivity) == null) {
            return null;
        }
        return c0klp.N();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod$handle$2", f = "XPoiSelectAssetMethod.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod$handle$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IBDXBridgeContext $bridgeContext;
        public final /* synthetic */ CompletionBlock<C0KMR> $callback;
        public final /* synthetic */ C0KMP $params;
        public final /* synthetic */ AVPublishInfo $publishInfo;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(IBDXBridgeContext iBDXBridgeContext, C0KMP c0kmp, CompletionBlock<C0KMR> completionBlock, AVPublishInfo aVPublishInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bridgeContext = iBDXBridgeContext;
            this.$params = c0kmp;
            this.$callback = completionBlock;
            this.$publishInfo = aVPublishInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XPoiSelectAssetMethod.this.new AnonymousClass2(this.$bridgeContext, this.$params, this.$callback, this.$publishInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod$handle$2$1", f = "XPoiSelectAssetMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod$handle$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ AVPublishInfo $publishInfo;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AVPublishInfo aVPublishInfo, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$publishInfo = aVPublishInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$publishInfo, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C520490KMq c520490KMq;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<C520490KMq> imageList = this.$publishInfo.getImageList();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : imageList) {
                        if (C041T.LIZ(((C520490KMq) obj2).LJIIZILJ)) {
                            arrayList.add(obj2);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C520490KMq c520490KMq2 = (C520490KMq) it.next();
                        Pair pair = TuplesKt.to(c520490KMq2.LJIIZILJ, c520490KMq2);
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C520490KMq c520490KMq3 = (C520490KMq) it2.next();
                        arrayList2.add(new Pair(c520490KMq3.LJIIZILJ, Boolean.valueOf(FileHelper.LIZ(c520490KMq3.LIZLLL))));
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        Pair pair2 = (Pair) it3.next();
                        if (!((Boolean) pair2.getSecond()).booleanValue() && (c520490KMq = (C520490KMq) linkedHashMap.get(pair2.getFirst())) != null) {
                            c520490KMq.LJIIZILJ = null;
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:54:0x00fe, code lost:
        
            r13 = false;
         */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00eb A[LOOP:2: B:48:0x00e5->B:50:0x00eb, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00f7  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00fc  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x012a  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0162  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01a1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 432
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C0KMP params = (C0KMP) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String containerID = bridgeContext.getContainerID();
        this.d = System.currentTimeMillis();
        C520400KMh.LJIILL(containerID, params, null, null, 28);
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ctx=");
            sb.append(ownerActivity);
            C520400KMh.LJIILL(containerID, params, null, StringBuilderCache.release(sb), 16);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ctx=");
            sb2.append(ownerActivity);
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb2), null, 4, null);
            return;
        }
        int iIntValue = params.getMaxImageCount().intValue();
        if (iIntValue < 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("maxCount=");
            sb3.append(iIntValue);
            C520400KMh.LJIILL(containerID, params, null, StringBuilderCache.release(sb3), 16);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("maxCount=");
            sb4.append(iIntValue);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb4), null, 4, null);
            return;
        }
        AVPublishInfo aVPublishInfoLIZ = LIZ(bridgeContext);
        if (aVPublishInfoLIZ == null) {
            C520400KMh.LJIILL(containerID, params, null, "publishInfo is null", 16);
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "publishInfo is null", null, 4, null);
        } else {
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IPoiService.class)).execute(AFLambdaS401S0000000_42.get$arr$(92));
            C688270QsQ.LIZ = "comment_album_panel";
            C688270QsQ.LIZIZ = "click_pic_add";
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(bridgeContext, params, callback, aVPublishInfoLIZ, null), 3, null);
        }
    }

    public static void LIZIZ(IBDXBridgeContext iBDXBridgeContext, List list, List list2) {
        Object next;
        String str;
        String videoId;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        UrlStruct cover;
        List<String> urlList;
        Object next2;
        AVPublishInfo aVPublishInfoLIZ = LIZ(iBDXBridgeContext);
        if (aVPublishInfoLIZ == null) {
            return;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C520480KMp c520480KMp = (C520480KMp) it.next();
                Iterator<T> it2 = aVPublishInfoLIZ.getImageList().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(((C520490KMq) next2).LIZIZ, c520480KMp.LIZ)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C520490KMq c520490KMq = (C520490KMq) next2;
                if (c520490KMq == null) {
                    c520490KMq = new C520490KMq();
                }
                c520490KMq.LIZ(c520480KMp.LIZ);
                String str2 = c520480KMp.LIZIZ;
                if (str2 == null) {
                    str2 = "";
                }
                c520490KMq.LIZJ = str2;
                String str3 = c520480KMp.LJII;
                if (str3 == null) {
                    str3 = c520490KMq.LIZLLL;
                }
                c520490KMq.LIZLLL = str3;
                c520490KMq.LJ = null;
                String str4 = c520480KMp.LJ;
                if (!Boolean.valueOf(C041T.LIZ(str4)).booleanValue() || str4 == null) {
                    str4 = "upload";
                }
                c520490KMq.LJFF = str4;
                c520490KMq.LJIIIZ = Intrinsics.areEqual(c520480KMp.LJ, "");
                c520490KMq.LJI = c520480KMp.LJI;
                c520490KMq.LJIIZILJ = c520480KMp.LJFF;
                c520490KMq.LJIIJ = c520480KMp.LJIIIIZZ;
                c520490KMq.LJIIJJI = c520480KMp.LJIIIZ;
                aVPublishInfoLIZ.addImageItem(c520490KMq);
            }
        }
        if (list2 != null) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Pair pair = (Pair) it3.next();
                Iterator<T> it4 = aVPublishInfoLIZ.getImageList().iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (Intrinsics.areEqual(((C520490KMq) next).LIZIZ, ((C520480KMp) pair.getFirst()).LIZ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C520490KMq c520490KMq2 = (C520490KMq) next;
                if (c520490KMq2 == null) {
                    c520490KMq2 = new C520490KMq();
                }
                c520490KMq2.LIZ = true;
                String str5 = ((C520480KMp) pair.getFirst()).LIZ;
                if (str5 == null) {
                    str5 = "";
                }
                c520490KMq2.LIZIZ = str5;
                String str6 = ((C520480KMp) pair.getFirst()).LIZIZ;
                if (str6 == null) {
                    str6 = "";
                }
                c520490KMq2.LIZJ = str6;
                String str7 = ((C520480KMp) pair.getFirst()).LJII;
                if (str7 == null) {
                    str7 = "";
                }
                c520490KMq2.LIZLLL = str7;
                String str8 = ((C520480KMp) pair.getFirst()).LIZJ;
                if (str8 == null) {
                    str8 = "";
                }
                c520490KMq2.LJ = str8;
                String str9 = ((C520480KMp) pair.getFirst()).LJ;
                if (!Boolean.valueOf(C041T.LIZ(str9)).booleanValue() || str9 == null) {
                    str9 = "upload";
                }
                c520490KMq2.LJFF = str9;
                c520490KMq2.LJIIIZ = Intrinsics.areEqual(((C520480KMp) pair.getFirst()).LJ, "");
                LifeRateVideoStruct lifeRateVideoStruct = (LifeRateVideoStruct) pair.getSecond();
                if (lifeRateVideoStruct == null || (cover = lifeRateVideoStruct.getCover()) == null || (urlList = cover.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                    str = "";
                }
                c520490KMq2.LJIILLIIL = str;
                LifeRateVideoStruct lifeRateVideoStruct2 = (LifeRateVideoStruct) pair.getSecond();
                if (lifeRateVideoStruct2 != null) {
                    videoId = lifeRateVideoStruct2.getVideoId();
                } else {
                    videoId = null;
                }
                c520490KMq2.LJIIL = videoId;
                LifeRateVideoStruct lifeRateVideoStruct3 = (LifeRateVideoStruct) pair.getSecond();
                if (lifeRateVideoStruct3 != null) {
                    numValueOf = Integer.valueOf(lifeRateVideoStruct3.getDuration());
                } else {
                    numValueOf = null;
                }
                c520490KMq2.LJIILIIL = numValueOf;
                LifeRateVideoStruct lifeRateVideoStruct4 = (LifeRateVideoStruct) pair.getSecond();
                if (lifeRateVideoStruct4 != null) {
                    numValueOf2 = Integer.valueOf(lifeRateVideoStruct4.getWidth());
                } else {
                    numValueOf2 = null;
                }
                c520490KMq2.LJIILJJIL = numValueOf2;
                LifeRateVideoStruct lifeRateVideoStruct5 = (LifeRateVideoStruct) pair.getSecond();
                if (lifeRateVideoStruct5 != null) {
                    numValueOf3 = Integer.valueOf(lifeRateVideoStruct5.getHeight());
                } else {
                    numValueOf3 = null;
                }
                c520490KMq2.LJIILL = numValueOf3;
                aVPublishInfoLIZ.addImageItem(c520490KMq2);
            }
        }
        PoiCommentImgKevaHelper.LIZ(aVPublishInfoLIZ);
    }

    public final void LIZJ(IBDXBridgeContext iBDXBridgeContext, C0KMP c0kmp, List<C520480KMp> list, CompletionBlock<C0KMR> completionBlock, String str) {
        int i;
        List<C520490KMq> imageList;
        int i2;
        int i3;
        String containerID = iBDXBridgeContext.getContainerID();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual((Object) ((C520480KMp) obj).LIZLLL, (Object) 1)) {
                arrayList3.add(obj);
            }
        }
        arrayList2.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual((Object) ((C520480KMp) next).LIZLLL, (Object) 2)) {
                arrayList5.add(next);
            }
        }
        arrayList4.addAll(arrayList5);
        AVPublishInfo aVPublishInfoLIZ = LIZ(iBDXBridgeContext);
        if (aVPublishInfoLIZ != null && (imageList = aVPublishInfoLIZ.getImageList()) != null) {
            for (C520490KMq c520490KMq : imageList) {
                Intrinsics.checkNotNullParameter(c520490KMq, "<this>");
                C0KMU c0kmu = (C0KMU) XBridgeKTXKt.createXModel(C0KMU.class);
                c0kmu.setId(c520490KMq.LIZIZ);
                if (c520490KMq.LIZ) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                c0kmu.setMediaType(Integer.valueOf(i2));
                c0kmu.setBase64(c520490KMq.LJ);
                String str2 = c520490KMq.LJFF;
                if (str2 == null) {
                    str2 = "";
                }
                c0kmu.setContentSource(str2);
                c0kmu.setPath(c520490KMq.LIZJ);
                c0kmu.setUri(c520490KMq.LJI);
                c0kmu.setVid(c520490KMq.LJIIL);
                c0kmu.setVideoCoverURL(c520490KMq.LJIILLIIL);
                c0kmu.setDuration(c520490KMq.LJIILIIL);
                arrayList.add(c0kmu);
                String str3 = c520490KMq.LJI;
                if ((str3 == null || str3.length() == 0) && !c520490KMq.LIZ) {
                    String str4 = c520490KMq.LIZIZ;
                    String str5 = c520490KMq.LIZJ;
                    String str6 = c520490KMq.LJ;
                    if (c520490KMq.LIZ) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    arrayList2.add(new C520480KMp(str4, str5, str6, Integer.valueOf(i3), c520490KMq.LJFF, c520490KMq.LJIIZILJ, c520490KMq.LJI, null, 896));
                }
                i = 2;
            }
        }
        if (Intrinsics.areEqual(str, "shoot") || Intrinsics.areEqual(str, "record")) {
            for (C520480KMp c520480KMp : list) {
                Intrinsics.checkNotNullParameter(c520480KMp, "<this>");
                C0KMU c0kmu2 = (C0KMU) XBridgeKTXKt.createXModel(C0KMU.class);
                c0kmu2.setId(c520480KMp.LIZ);
                c0kmu2.setMediaType(c520480KMp.LIZLLL);
                c0kmu2.setBase64(c520480KMp.LIZJ);
                c0kmu2.setContentSource(c520480KMp.LJ);
                c0kmu2.setPath(c520480KMp.LIZIZ);
                arrayList.add(c0kmu2);
            }
        }
        CommentUploadUtils.LJIJ(arrayList2, containerID, false, new ALambdaS485S0200000_12(this, iBDXBridgeContext, 251), 4);
        CommentCompileUtils.LIZJ(new ALambdaS332S0300000_12(this, (XPoiSelectAssetMethod) iBDXBridgeContext, (IBDXBridgeContext) arrayList4, (List<C520480KMp>) 6), containerID, arrayList4);
        LIZIZ(iBDXBridgeContext, list, null);
        C0KMR c0kmr = (C0KMR) XBridgeKTXKt.createXModel(C0KMR.class);
        c0kmr.setMaterials(arrayList);
        c0kmr.setNeedSave(Boolean.TRUE);
        c0kmr.setSelectedTab(str);
        C520400KMh.LJIILL(containerID, c0kmp, c0kmr, null, 24);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, c0kmr, null, i, null);
    }
}
