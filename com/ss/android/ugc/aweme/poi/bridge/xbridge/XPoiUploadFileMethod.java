package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.AbstractC520330KMa;
import X.C041T;
import X.C0KLP;
import X.C0KMW;
import X.C0KMX;
import X.C0KMY;
import X.C0KPX;
import X.C14RO;
import X.C520400KMh;
import X.C520480KMp;
import X.C520490KMq;
import X.C688270QsQ;
import X.InterfaceC520340KMb;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.crossplatform.business.PoiCommentImgAction;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import com.ss.android.ugc.aweme.poi.model.UrlStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.utils.CommentCompileUtils;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.poi.utils.LifeRateVideoStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.external.poi.content.CommentImageEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS22S0600000_12;
import kotlin.jvm.internal.ALambdaS332S0300000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes5.dex */
public final class XPoiUploadFileMethod extends AbstractC520330KMa implements ActivityResultListener, StatefulMethod {
    public CompletionBlock<C0KMY> d;
    public long e;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        EventBusWrapper.unregister(this);
    }

    public final AVPublishInfo LIZLLL() {
        C0KLP c0klp;
        Object context = getContext();
        if (!(context instanceof C0KLP) || (c0klp = (C0KLP) context) == null) {
            return null;
        }
        return c0klp.N();
    }

    public final Context getContext() {
        ContextProviderFactory contextProviderFactory;
        Context context;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
            return context;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (Context) contextProviderFactory3.provideInstance(Context.class);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onEvent(CommentImageEvent commentImageEvent) {
        String creationId;
        if (commentImageEvent != null && commentImageEvent.getAction() == 100) {
            String creationId2 = commentImageEvent.getCreationId();
            AVPublishInfo aVPublishInfoLIZLLL = LIZLLL();
            if (aVPublishInfoLIZLLL != null) {
                creationId = aVPublishInfoLIZLLL.getCreationId();
            } else {
                creationId = null;
            }
            if (Intrinsics.areEqual(creationId2, creationId)) {
                AVPublishInfo aVPublishInfoLIZLLL2 = LIZLLL();
                if (aVPublishInfoLIZLLL2 != null) {
                    aVPublishInfoLIZLLL2.setContributionImages(null);
                }
                EventBus.getDefault().removeStickyEvent(commentImageEvent);
            }
        }
    }

    public final void LIZJ(String str, List list) {
        List<C520480KMp> listLIZ = C0KMW.LIZ(list);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10)), 16));
        for (C520480KMp c520480KMp : listLIZ) {
            Pair pair = TuplesKt.to(c520480KMp.LIZ, c520480KMp);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        CommentCompileUtils.LIZJ(new ALambdaS332S0300000_12(list, (List<C0KMX>) this, (XPoiUploadFileMethod) linkedHashMap, (Map<String, C520480KMp>) 7), str, listLIZ);
    }

    public static void LJ(XPoiUploadFileMethod xPoiUploadFileMethod, List list, List list2) {
        String str;
        String videoId;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        UrlStruct cover;
        List<String> urlList;
        xPoiUploadFileMethod.getClass();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0KMX c0kmx = (C0KMX) it.next();
                AVPublishInfo aVPublishInfoLIZLLL = xPoiUploadFileMethod.LIZLLL();
                if (aVPublishInfoLIZLLL != null) {
                    C520490KMq c520490KMq = new C520490KMq();
                    String id = c0kmx.getId();
                    if (id == null) {
                        id = "";
                    }
                    c520490KMq.LIZIZ = id;
                    String path = c0kmx.getPath();
                    if (path == null) {
                        path = "";
                    }
                    c520490KMq.LIZJ = path;
                    String path2 = c0kmx.getPath();
                    if (path2 == null) {
                        path2 = "";
                    }
                    c520490KMq.LIZLLL = path2;
                    String base64 = c0kmx.getBase64();
                    if (base64 == null) {
                        base64 = "";
                    }
                    c520490KMq.LJ = base64;
                    String contentSource = c0kmx.getContentSource();
                    if (!Boolean.valueOf(C041T.LIZ(contentSource)).booleanValue() || contentSource == null) {
                        contentSource = "upload";
                    }
                    c520490KMq.LJFF = contentSource;
                    c520490KMq.LJIIIZ = Intrinsics.areEqual(c0kmx.getContentSource(), "");
                    aVPublishInfoLIZLLL.addImageItem(c520490KMq);
                }
            }
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                AVPublishInfo aVPublishInfoLIZLLL2 = xPoiUploadFileMethod.LIZLLL();
                if (aVPublishInfoLIZLLL2 != null) {
                    C520490KMq c520490KMq2 = new C520490KMq();
                    c520490KMq2.LIZ = true;
                    String id2 = ((C0KMX) pair.getFirst()).getId();
                    if (id2 == null) {
                        id2 = "";
                    }
                    c520490KMq2.LIZIZ = id2;
                    String path3 = ((C0KMX) pair.getFirst()).getPath();
                    if (path3 == null) {
                        path3 = "";
                    }
                    c520490KMq2.LIZJ = path3;
                    String path4 = ((C0KMX) pair.getFirst()).getPath();
                    if (path4 == null) {
                        path4 = "";
                    }
                    c520490KMq2.LIZLLL = path4;
                    String base642 = ((C0KMX) pair.getFirst()).getBase64();
                    if (base642 == null) {
                        base642 = "";
                    }
                    c520490KMq2.LJ = base642;
                    String contentSource2 = ((C0KMX) pair.getFirst()).getContentSource();
                    if (!Boolean.valueOf(C041T.LIZ(contentSource2)).booleanValue() || contentSource2 == null) {
                        contentSource2 = "upload";
                    }
                    c520490KMq2.LJFF = contentSource2;
                    c520490KMq2.LJIIIZ = Intrinsics.areEqual(((C0KMX) pair.getFirst()).getContentSource(), "");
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
                    aVPublishInfoLIZLLL2.addImageItem(c520490KMq2);
                }
            }
        }
        AVPublishInfo aVPublishInfoLIZLLL3 = xPoiUploadFileMethod.LIZLLL();
        if (aVPublishInfoLIZLLL3 != null) {
            PoiCommentImgKevaHelper.LIZ(aVPublishInfoLIZLLL3);
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC520340KMb params = (InterfaceC520340KMb) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strLIZ = C0KPX.LIZ(getContextProviderFactory());
        if (strLIZ == null) {
            strLIZ = "";
        }
        this.e = System.currentTimeMillis();
        C520400KMh.LJIILLIIL(strLIZ, params, null, null, 28);
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            int iIntValue = params.getMaxImageCount().intValue();
            if (iIntValue < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("maxCount=");
                sb.append(iIntValue);
                C520400KMh.LJIILLIIL(strLIZ, params, null, StringBuilderCache.release(sb), 16);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("maxCount=");
                sb2.append(iIntValue);
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb2), null, 4, null);
                return;
            }
            AVPublishInfo aVPublishInfoLIZLLL = LIZLLL();
            if (aVPublishInfoLIZLLL == null) {
                C520400KMh.LJIILLIIL(strLIZ, params, null, "publishInfo is null", 16);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "publishInfo is null", null, 4, null);
                return;
            }
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IPoiService.class)).execute(AFLambdaS401S0000000_42.get$arr$(93));
            this.d = callback;
            Object context2 = getContext();
            if (context2 instanceof IActivityResult) {
                ((IActivityResult) context2).setActivityResultListener(this);
            } else if (context2 instanceof C14RO) {
                Object baseContext = ((ContextWrapper) context2).getBaseContext();
                if (baseContext instanceof IActivityResult) {
                    ((IActivityResult) baseContext).setActivityResultListener(this);
                } else {
                    CrashlyticsWrapper.log("baseContext not IActivityResult");
                }
            } else {
                CrashlyticsWrapper.log("context can't handle activity result");
            }
            C688270QsQ.LIZ = "comment_album_panel";
            C688270QsQ.LIZIZ = "click_pic_add";
            aVPublishInfoLIZLLL.setCurrAction(PoiCommentImgAction.ACTION_UPLOAD_FILE);
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS896S0100000_12((Function1) new ALambdaS22S0600000_12(aVPublishInfoLIZLLL, (AVPublishInfo) this, (XPoiUploadFileMethod) params, (InterfaceC520340KMb) callback, (CompletionBlock<C0KMY>) type, (XBridgePlatformType) context, (Context) 8), (Function1<? super Long, Unit>) 708));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ctx=");
        sb3.append(context);
        C520400KMh.LJIILLIIL(strLIZ, params, null, StringBuilderCache.release(sb3), 16);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ctx=");
        sb4.append(context);
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb4), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0267  */
    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onActivityResult(int r21, int r22, android.content.Intent r23) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiUploadFileMethod.onActivityResult(int, int, android.content.Intent):boolean");
    }

    public final void LJFF(InterfaceC520340KMb params, CompletionBlock<C0KMY> callback, List<AlbumFlowItem> materials, String materialsSource) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(materialsSource, "materialsSource");
        String strLIZ = C0KPX.LIZ(getContextProviderFactory());
        if (strLIZ == null) {
            strLIZ = "";
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : materials) {
            if (true ^ ((AlbumFlowItem) obj).isVideo()) {
                arrayList3.add(obj);
            }
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            AlbumFlowItem albumFlowItem = (AlbumFlowItem) it.next();
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KMX.class);
            C0KMX c0kmx = (C0KMX) xBaseModelCreateXModel;
            c0kmx.setId(albumFlowItem.getUri());
            c0kmx.setMediaType(1);
            c0kmx.setContentSource(materialsSource);
            c0kmx.setPath(albumFlowItem.getUri());
            arrayList2.add(xBaseModelCreateXModel);
        }
        arrayList.addAll(arrayList2);
        CommentUploadUtils.LJIJ(C0KMW.LIZ(arrayList2), strLIZ, false, null, 12);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : materials) {
            if (((AlbumFlowItem) obj2).isVideo()) {
                arrayList5.add(obj2);
            }
        }
        Iterator it2 = arrayList5.iterator();
        while (it2.hasNext()) {
            AlbumFlowItem albumFlowItem2 = (AlbumFlowItem) it2.next();
            XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KMX.class);
            C0KMX c0kmx2 = (C0KMX) xBaseModelCreateXModel2;
            c0kmx2.setId(albumFlowItem2.getUri());
            c0kmx2.setMediaType(2);
            c0kmx2.setContentSource(materialsSource);
            c0kmx2.setPath(albumFlowItem2.getUri());
            arrayList4.add(xBaseModelCreateXModel2);
        }
        arrayList.addAll(arrayList4);
        LIZJ(strLIZ, arrayList4);
        LJ(this, arrayList2, null);
        C0KMY c0kmy = (C0KMY) XBridgeKTXKt.createXModel(C0KMY.class);
        c0kmy.setMaterials(arrayList);
        c0kmy.setNeedSave(Boolean.TRUE);
        C520400KMh.LJIILLIIL(strLIZ, params, c0kmy, null, 24);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, c0kmy, null, 2, null);
    }
}
