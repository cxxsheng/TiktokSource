package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.AbstractC520560KMx;
import X.C041T;
import X.C0KLP;
import X.C0KN7;
import X.C0KNJ;
import X.C0KNK;
import X.C1002310c54;
import X.C15MR;
import X.C427220GiL;
import X.C520400KMh;
import X.C520480KMp;
import X.C520490KMq;
import X.C520870KOc;
import X.InterfaceC520550KMw;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.poi.utils.PoiConstantsKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.poi.content.CommentImageEvent;
import com.ss.android.ugc.aweme.services.external.poi.content.XBridgeBeanPoiGetPresetData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.ALambdaS64S0201000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class XPoiGetPresetDataMethod extends AbstractC520560KMx implements StatefulMethod {
    public String d = "";
    public final List<PoiCommentImage> e = new ArrayList();
    public boolean f;

    public final AVPublishInfo LJFF() {
        C0KLP c0klp;
        Object context = getContext();
        if (!(context instanceof C0KLP) || (c0klp = (C0KLP) context) == null) {
            return null;
        }
        return c0klp.N();
    }

    public final Activity LIZLLL() {
        Context context;
        ContextProviderFactory contextProviderFactory;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
            XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
            if (contextProviderFactory3 != null) {
                context = (Context) contextProviderFactory3.provideInstance(Context.class);
            } else {
                context = null;
            }
        }
        if (!(context instanceof Activity)) {
            return null;
        }
        return (Activity) context;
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

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        C0KLP c0klp;
        AVPublishInfo aVPublishInfoN;
        final String creationId;
        PoiContentSetting.LIZ.getClass();
        if (PoiContentSetting.LIZJ()) {
            if (this.f) {
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(AFLambdaS365S0000000_12.get$arr$(580));
            } else {
                Object context = getContext();
                if ((context instanceof C0KLP) && (c0klp = (C0KLP) context) != null && (aVPublishInfoN = c0klp.N()) != null && (creationId = aVPublishInfoN.getCreationId()) != null) {
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod$deleteDraftWhenQuit$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS137S1100000_12(creationId, this, 70));
                        }
                    });
                }
            }
        }
        EventBusWrapper.unregister(this);
    }

    public final void LJIIIZ(int i) {
        Intent intent;
        Activity activityLIZLLL = LIZLLL();
        if (activityLIZLLL != null) {
            intent = activityLIZLLL.getIntent();
        } else {
            intent = null;
        }
        if (((ArrayList) this.e).isEmpty()) {
            C520870KOc.LJ(i, intent);
            LJIIIIZZ(i, i, 0, 0);
        } else {
            PoiImageDownloadHelper.LJIIJJI(LJFF(), this.d, this.e, new ALambdaS64S0201000_12(intent, i, this, 11));
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onEvent(CommentImageEvent commentImageEvent) {
        String creationId;
        AVPublishInfo aVPublishInfoLJFF;
        String creationId2;
        if (commentImageEvent != null && (creationId = commentImageEvent.getCreationId()) != null && !StringsKt__StringsKt.isBlank(creationId)) {
            String creationId3 = null;
            if (commentImageEvent.getAction() == 100) {
                String creationId4 = commentImageEvent.getCreationId();
                AVPublishInfo aVPublishInfoLJFF2 = LJFF();
                if (aVPublishInfoLJFF2 != null) {
                    creationId2 = aVPublishInfoLJFF2.getCreationId();
                } else {
                    creationId2 = null;
                }
                if (Intrinsics.areEqual(creationId4, creationId2)) {
                    AVPublishInfo aVPublishInfoLJFF3 = LJFF();
                    if (aVPublishInfoLJFF3 != null) {
                        aVPublishInfoLJFF3.setContributionImages(null);
                    }
                    EventBus.getDefault().removeStickyEvent(commentImageEvent);
                }
            }
            if (this.f && commentImageEvent.getAction() == 101 && C041T.LIZ(commentImageEvent.getCreationId())) {
                String creationId5 = commentImageEvent.getCreationId();
                AVPublishInfo aVPublishInfoLJFF4 = LJFF();
                if (aVPublishInfoLJFF4 != null) {
                    creationId3 = aVPublishInfoLJFF4.getCreationId();
                }
                if (Intrinsics.areEqual(creationId5, creationId3) && (aVPublishInfoLJFF = LJFF()) != null) {
                    PoiCommentImgKevaHelper.LIZ(aVPublishInfoLJFF);
                }
            }
        }
    }

    public static C520490KMq LJ(String str, PoiCommentImage poiCommentImage, String str2) {
        C520490KMq c520490KMq = new C520490KMq();
        c520490KMq.LIZ(poiCommentImage.getId());
        c520490KMq.LJI = poiCommentImage.getUri();
        if (str != null && str.length() != 0) {
            c520490KMq.LIZJ = str;
            c520490KMq.LIZLLL = str;
            c520490KMq.LJ = str2;
            return c520490KMq;
        }
        c520490KMq.LIZLLL = poiCommentImage.getId();
        return c520490KMq;
    }

    public final void LIZJ(String str, CompletionBlock<C0KNJ> completionBlock, InterfaceC520550KMw interfaceC520550KMw) {
        boolean z;
        ArrayList arrayList;
        boolean zBooleanValue;
        String vid;
        String uri;
        int i;
        String assetId;
        AVPublishInfo aVPublishInfoLJFF = LJFF();
        if (aVPublishInfoLJFF == null) {
            C520400KMh.LJIIJJI(this.d, interfaceC520550KMw, null, "publish Info is null!", 16);
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "publish Info is null!", null, 4, null);
            return;
        }
        if (Intrinsics.areEqual(interfaceC520550KMw.getUseOpenCreation(), Boolean.TRUE)) {
            ALambdaS90S0400000_12 aLambdaS90S0400000_12 = new ALambdaS90S0400000_12(this, (XPoiGetPresetDataMethod) aVPublishInfoLJFF, (AVPublishInfo) interfaceC520550KMw, (InterfaceC520550KMw) completionBlock, (CompletionBlock<C0KNJ>) 12);
            AVPublishInfo aVPublishInfoLJFF2 = LJFF();
            if (aVPublishInfoLJFF2 == null) {
                aLambdaS90S0400000_12.invoke(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String str2 = "";
            if (z) {
                arrayList = new ArrayList();
            } else {
                arrayList = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(Keva.getRepo("poi_repo").getString(PoiConstantsKt.genImgInfoKevaKey(str), ""));
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject != null) {
                            XBridgeBeanPoiGetPresetData xBridgeBeanPoiGetPresetData = new XBridgeBeanPoiGetPresetData();
                            xBridgeBeanPoiGetPresetData.setId(jSONObjectOptJSONObject.optString("id"));
                            xBridgeBeanPoiGetPresetData.setImagePath(jSONObjectOptJSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH));
                            xBridgeBeanPoiGetPresetData.setOriginFilePath(jSONObjectOptJSONObject.optString("original_path"));
                            xBridgeBeanPoiGetPresetData.setAssetId(jSONObjectOptJSONObject.optString("asset_id"));
                            xBridgeBeanPoiGetPresetData.setBase64(jSONObjectOptJSONObject.optString("base64"));
                            xBridgeBeanPoiGetPresetData.setUri(jSONObjectOptJSONObject.optString("uri"));
                            xBridgeBeanPoiGetPresetData.setRawUri(jSONObjectOptJSONObject.optString("raw_uri"));
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("custom_stickers_uri");
                            if (jSONArrayOptJSONArray == null) {
                                jSONArrayOptJSONArray = new JSONArray();
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int length2 = jSONArrayOptJSONArray.length();
                            for (int i3 = 0; i3 < length2; i3++) {
                                String strOptString = jSONArrayOptJSONArray.optString(i2);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                arrayList3.add(strOptString);
                            }
                            xBridgeBeanPoiGetPresetData.setCustomStickersUri(arrayList3);
                            xBridgeBeanPoiGetPresetData.setFromShoot(jSONObjectOptJSONObject.optBoolean("is_from_shoot"));
                            double dOptDouble = jSONObjectOptJSONObject.optDouble("latitude");
                            double dOptDouble2 = jSONObjectOptJSONObject.optDouble("longitude");
                            if (dOptDouble != 0.0d && !Double.isNaN(dOptDouble) && dOptDouble2 != 0.0d && !Double.isNaN(dOptDouble2)) {
                                xBridgeBeanPoiGetPresetData.setLatitude(Double.valueOf(dOptDouble));
                                xBridgeBeanPoiGetPresetData.setLongitude(Double.valueOf(dOptDouble2));
                            }
                            xBridgeBeanPoiGetPresetData.setVideo(jSONObjectOptJSONObject.optBoolean("is_video"));
                            xBridgeBeanPoiGetPresetData.setVid(jSONObjectOptJSONObject.optString("vid"));
                            xBridgeBeanPoiGetPresetData.setHeight(Integer.valueOf(jSONObjectOptJSONObject.optInt("video_height")));
                            xBridgeBeanPoiGetPresetData.setWidth(Integer.valueOf(jSONObjectOptJSONObject.optInt("video_width")));
                            xBridgeBeanPoiGetPresetData.setVideoCoverURL(jSONObjectOptJSONObject.optString("video_cover"));
                            xBridgeBeanPoiGetPresetData.setDuration(Integer.valueOf(jSONObjectOptJSONObject.optInt("video_duration")));
                            arrayList.add(xBridgeBeanPoiGetPresetData);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.com34", "gimlifke", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            for (XBridgeBeanPoiGetPresetData xBridgeBeanPoiGetPresetData2 : CollectionsKt___CollectionsKt.take(arrayList, 35)) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KN7.class);
                C0KN7 c0kn7 = (C0KN7) xBaseModelCreateXModel;
                String id = xBridgeBeanPoiGetPresetData2.getId();
                if (id == null) {
                    id = "";
                }
                c0kn7.setId(id);
                c0kn7.setPath(xBridgeBeanPoiGetPresetData2.getImagePath());
                c0kn7.setIndex(xBridgeBeanPoiGetPresetData2.getIndex());
                String uri2 = xBridgeBeanPoiGetPresetData2.getUri();
                if (uri2 == null) {
                    uri2 = "";
                }
                c0kn7.setUri(uri2);
                String contentSource = xBridgeBeanPoiGetPresetData2.getContentSource();
                if (contentSource == null) {
                    contentSource = "";
                }
                c0kn7.setContentSource(contentSource);
                if (C15MR.LIZ(xBridgeBeanPoiGetPresetData2.getLatitude(), xBridgeBeanPoiGetPresetData2.getLongitude())) {
                    c0kn7.setLatitude(xBridgeBeanPoiGetPresetData2.getLatitude());
                    c0kn7.setLongitude(xBridgeBeanPoiGetPresetData2.getLongitude());
                }
                if (xBridgeBeanPoiGetPresetData2.isVideo()) {
                    i = 2;
                } else {
                    i = 1;
                }
                c0kn7.setMediaType(i);
                c0kn7.setVid(xBridgeBeanPoiGetPresetData2.getVid());
                c0kn7.setHeight(xBridgeBeanPoiGetPresetData2.getHeight());
                c0kn7.setWidth(xBridgeBeanPoiGetPresetData2.getWidth());
                c0kn7.setVideoCoverURL(xBridgeBeanPoiGetPresetData2.getVideoCoverURL());
                c0kn7.setDuration(xBridgeBeanPoiGetPresetData2.getDuration());
                arrayList2.add(xBaseModelCreateXModel);
                C520490KMq c520490KMq = new C520490KMq();
                c520490KMq.LIZ = xBridgeBeanPoiGetPresetData2.isVideo();
                String strValueOf = String.valueOf(xBridgeBeanPoiGetPresetData2.getId());
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c520490KMq.LIZIZ = strValueOf;
                c520490KMq.LIZJ = xBridgeBeanPoiGetPresetData2.getImagePath();
                if (xBridgeBeanPoiGetPresetData2.isVideo()) {
                    assetId = null;
                } else {
                    assetId = xBridgeBeanPoiGetPresetData2.getAssetId();
                }
                c520490KMq.LJIIZILJ = assetId;
                c520490KMq.LIZLLL = xBridgeBeanPoiGetPresetData2.getOriginFilePath();
                c520490KMq.LJ = xBridgeBeanPoiGetPresetData2.getBase64();
                c520490KMq.LJFF = xBridgeBeanPoiGetPresetData2.getContentSource();
                c520490KMq.LJI = xBridgeBeanPoiGetPresetData2.getUri();
                c520490KMq.LJII = xBridgeBeanPoiGetPresetData2.getRawUri();
                c520490KMq.LJIIIIZZ = xBridgeBeanPoiGetPresetData2.getCustomStickersUri();
                c520490KMq.LJIIIZ = xBridgeBeanPoiGetPresetData2.isFromShoot();
                if (C15MR.LIZ(xBridgeBeanPoiGetPresetData2.getLatitude(), xBridgeBeanPoiGetPresetData2.getLongitude())) {
                    c520490KMq.LJIIJ = xBridgeBeanPoiGetPresetData2.getLatitude();
                    c520490KMq.LJIIJJI = xBridgeBeanPoiGetPresetData2.getLongitude();
                }
                c520490KMq.LJIIL = xBridgeBeanPoiGetPresetData2.getVid();
                c520490KMq.LJIILL = xBridgeBeanPoiGetPresetData2.getHeight();
                c520490KMq.LJIILJJIL = xBridgeBeanPoiGetPresetData2.getWidth();
                c520490KMq.LJIILLIIL = xBridgeBeanPoiGetPresetData2.getVideoCoverURL();
                c520490KMq.LJIILIIL = xBridgeBeanPoiGetPresetData2.getDuration();
                aVPublishInfoLJFF2.addImageItem(c520490KMq);
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                XBridgeBeanPoiGetPresetData xBridgeBeanPoiGetPresetData3 = (XBridgeBeanPoiGetPresetData) next;
                if (!xBridgeBeanPoiGetPresetData3.isVideo() && ((uri = xBridgeBeanPoiGetPresetData3.getUri()) == null || uri.length() == 0)) {
                    arrayList4.add(next);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                XBridgeBeanPoiGetPresetData xBridgeBeanPoiGetPresetData4 = (XBridgeBeanPoiGetPresetData) it2.next();
                arrayList5.add(new C520480KMp(String.valueOf(xBridgeBeanPoiGetPresetData4.getId()), xBridgeBeanPoiGetPresetData4.getImagePath(), xBridgeBeanPoiGetPresetData4.getBase64(), 1, xBridgeBeanPoiGetPresetData4.getContentSource(), null, null, null, 992));
            }
            String str3 = this.d;
            if (str3 == null) {
                str3 = "";
            }
            Boolean needEXIF = interfaceC520550KMw.getNeedEXIF();
            if (needEXIF != null) {
                zBooleanValue = needEXIF.booleanValue();
            } else {
                zBooleanValue = true;
            }
            CommentUploadUtils.LJIJ(arrayList5, str3, zBooleanValue, null, 8);
            ArrayList arrayList6 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                XBridgeBeanPoiGetPresetData xBridgeBeanPoiGetPresetData5 = (XBridgeBeanPoiGetPresetData) next2;
                if (xBridgeBeanPoiGetPresetData5.isVideo() && ((vid = xBridgeBeanPoiGetPresetData5.getVid()) == null || vid.length() == 0)) {
                    arrayList6.add(next2);
                }
            }
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it4 = arrayList6.iterator();
            while (it4.hasNext()) {
                XBridgeBeanPoiGetPresetData xBridgeBeanPoiGetPresetData6 = (XBridgeBeanPoiGetPresetData) it4.next();
                arrayList7.add(new C520480KMp(String.valueOf(xBridgeBeanPoiGetPresetData6.getId()), xBridgeBeanPoiGetPresetData6.getImagePath(), xBridgeBeanPoiGetPresetData6.getBase64(), 2, xBridgeBeanPoiGetPresetData6.getContentSource(), null, null, null, 992));
            }
            String str4 = this.d;
            if (str4 != null) {
                str2 = str4;
            }
            CommentUploadUtils.LJIJI(arrayList7, str2, MapsKt__MapsKt.emptyMap(), AFLambdaS425S0000000_12.get$arr$(21));
            aLambdaS90S0400000_12.invoke(arrayList2);
            return;
        }
        ALambdaS90S0400000_12 aLambdaS90S0400000_122 = new ALambdaS90S0400000_12(this, (XPoiGetPresetDataMethod) interfaceC520550KMw, (InterfaceC520550KMw) completionBlock, (CompletionBlock<C0KNJ>) aVPublishInfoLJFF, (AVPublishInfo) 13);
        AVPublishInfo aVPublishInfoLJFF3 = LJFF();
        if (aVPublishInfoLJFF3 == null) {
            aLambdaS90S0400000_122.invoke(CollectionsKt__CollectionsKt.emptyList());
        } else {
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS44S1300000_12(str, (String) this, (XPoiGetPresetDataMethod) aLambdaS90S0400000_122, (Function1<? super List<? extends C0KNK>, Unit>) aVPublishInfoLJFF3, (AVPublishInfo) 17));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0231  */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r30, com.bytedance.ies.xbridge.model.idl.CompletionBlock r31, com.bytedance.ies.xbridge.XBridgePlatformType r32) {
        /*
            Method dump skipped, instructions count: 1224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }

    public static C0KNK LJI(PoiCommentImage poiCommentImage, int i, String str, String str2) {
        C0KNK c0knk = (C0KNK) XBridgeKTXKt.createXModel(C0KNK.class);
        c0knk.setId(poiCommentImage.getId());
        c0knk.setIndex(Integer.valueOf(i));
        c0knk.setPath(str);
        PoiContentSetting.LIZ.getClass();
        if (!PoiContentSetting.LIZLLL()) {
            c0knk.setBase64(str2);
        }
        c0knk.setUri(poiCommentImage.getUri());
        c0knk.setContentSource("");
        c0knk.setTextCnt(0);
        c0knk.setTagCnt(0);
        c0knk.setTagContent(CollectionsKt__CollectionsKt.emptyList());
        c0knk.setStickerText(CollectionsKt__CollectionsKt.emptyList());
        c0knk.setStickerCnt(0);
        Boolean bool = Boolean.FALSE;
        c0knk.setFiltered(bool);
        c0knk.setBeautified(bool);
        c0knk.setQualityEnhanced(bool);
        c0knk.setCustomStickersUri(CollectionsKt__CollectionsKt.emptyList());
        c0knk.setRawUri("");
        c0knk.setReadyTime(-1);
        return c0knk;
    }

    public static void LJIIIIZZ(int i, int i2, int i3, int i4) {
        C1002310c54.LIZJ("poi_comment_sync_image_from_work", MapsKt__MapsKt.mapOf(TuplesKt.to("pic_cnt", String.valueOf(i)), TuplesKt.to("success_pic_cnt", String.valueOf(i2)), TuplesKt.to("fail_pic_cnt", String.valueOf(i3)), TuplesKt.to("download_pic_cnt", String.valueOf(i4))));
    }

    public static void LJII(int i, String str, String str2, String str3, boolean z) {
        C1002310c54.LIZJ("poi_comment_draft_pic_action", MapsKt__MapsKt.mapOf(TuplesKt.to("update_status", C427220GiL.LIZ(z)), TuplesKt.to("action_type", str), TuplesKt.to("pic_count", String.valueOf(i)), TuplesKt.to("music_id", str3), TuplesKt.to("comment_id", str2)));
    }
}
