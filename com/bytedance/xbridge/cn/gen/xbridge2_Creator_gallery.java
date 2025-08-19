package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491190ona;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.GalleryPreviewParams;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_gallery {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491190ona() { // from class: X.0onW
            public final String c = "gallery";

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
            public final String getName() {
                return this.c;
            }

            /* JADX WARN: Type inference failed for: r1v17, types: [X.0onb, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                int iIntValue;
                int iIntValue2;
                Context context;
                boolean zBooleanValue;
                boolean zBooleanValue2;
                boolean zBooleanValue3;
                String string;
                boolean z;
                ContextProviderFactory contextProviderFactory;
                Uri uri;
                ContextProviderFactory contextProviderFactory2;
                InterfaceC1491160onX params = (InterfaceC1491160onX) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new AbstractC1491190ona() { // from class: X.0onb
                        public final String c = "gallery";

                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                        public final void release() {
                        }

                        @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
                        public final String getName() {
                            return this.c;
                        }

                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC1491160onX params2, CompletionBlock<InterfaceC1491170onY> callback2, XBridgePlatformType type2) {
                            int iIntValue3;
                            int iIntValue4;
                            Context contextLIZ;
                            boolean zBooleanValue4;
                            boolean zBooleanValue5;
                            boolean zBooleanValue6;
                            String string2;
                            ContextProviderFactory contextProviderFactory3;
                            Uri uri2;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            try {
                                ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                                if (!((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZ(AbilityEnum.ALBUM_SERVICE)) {
                                    CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "no preview album ability", null, 4, null);
                                    HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
                                    return;
                                }
                                List<String> images = params2.getImages();
                                ArrayList arrayList = new ArrayList();
                                for (String str : images) {
                                    if (!TextUtils.isEmpty(str)) {
                                        arrayList.add(str);
                                    }
                                }
                                List<String> description_list = params2.getDescription_list();
                                ArrayList arrayList2 = new ArrayList();
                                if (description_list != null) {
                                    for (String str2 : description_list) {
                                        if (!TextUtils.isEmpty(str2)) {
                                            arrayList2.add(str2);
                                        }
                                    }
                                }
                                Number index = params2.getIndex();
                                boolean z2 = false;
                                if (index != null) {
                                    iIntValue3 = index.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                Number needDownload = params2.getNeedDownload();
                                if (needDownload != null) {
                                    iIntValue4 = needDownload.intValue();
                                } else {
                                    iIntValue4 = 0;
                                }
                                if (arrayList.size() == 0 || (contextLIZ = C1493410orA.LIZ(getContextProviderFactory())) == null) {
                                    return;
                                }
                                Boolean loop = params2.getLoop();
                                if (loop != null) {
                                    zBooleanValue4 = loop.booleanValue();
                                } else {
                                    zBooleanValue4 = false;
                                }
                                Boolean show_close_button = params2.getShow_close_button();
                                if (show_close_button != null) {
                                    zBooleanValue5 = show_close_button.booleanValue();
                                } else {
                                    zBooleanValue5 = false;
                                }
                                Boolean drag_dismiss = params2.getDrag_dismiss();
                                if (drag_dismiss != null) {
                                    zBooleanValue6 = drag_dismiss.booleanValue();
                                } else {
                                    zBooleanValue6 = true;
                                }
                                String tracker_data = params2.getTracker_data();
                                String uniqueId = params2.getUniqueId();
                                Boolean androidUseHighQuality = params2.getAndroidUseHighQuality();
                                Boolean enableShield = params2.getEnableShield();
                                C1909230zfq c1909230zfq = new C1909230zfq();
                                XContextProviderFactory contextProviderFactory4 = getContextProviderFactory();
                                if (contextProviderFactory4 == null || (contextProviderFactory3 = (ContextProviderFactory) contextProviderFactory4.provideInstance(ContextProviderFactory.class)) == null || (uri2 = (Uri) contextProviderFactory3.provideInstance(Uri.class)) == null || (string2 = uri2.toString()) == null) {
                                    string2 = "";
                                }
                                c1909230zfq.LJ("url", string2);
                                Map<String, String> map = c1909230zfq.LIZ;
                                Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                                C1015280cPz.LIZJ("jsb_x_gallery", map);
                                InterfaceC1493690orc interfaceC1493690orcLJJJ = HostServiceUtilsKt.LJJJ();
                                if (iIntValue4 == 1) {
                                    z2 = true;
                                }
                                interfaceC1493690orcLJJJ.LJJI(contextLIZ, arrayList, arrayList2, iIntValue3, z2, zBooleanValue4, zBooleanValue5, zBooleanValue6, tracker_data, uniqueId, androidUseHighQuality, enableShield);
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1491170onY.class);
                                ((InterfaceC1491170onY) xBaseModelCreateXModel).setCode(1);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (InterfaceC1491170onY) xBaseModelCreateXModel, null, 2, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.br.com.met.xga", "h", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                String message = e.getMessage();
                                if (message != null) {
                                    CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, message, null, 4, null);
                                }
                            }
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                try {
                    List<String> images = params.getImages();
                    ArrayList arrayList = new ArrayList();
                    for (String str : images) {
                        if (!TextUtils.isEmpty(str)) {
                            arrayList.add(str);
                        }
                    }
                    List<String> description_list = params.getDescription_list();
                    ArrayList arrayList2 = new ArrayList();
                    if (description_list != null) {
                        for (String str2 : description_list) {
                            if (!TextUtils.isEmpty(str2)) {
                                arrayList2.add(str2);
                            }
                        }
                    }
                    Number index = params.getIndex();
                    if (index != null) {
                        iIntValue = index.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Number needDownload = params.getNeedDownload();
                    if (needDownload != null) {
                        iIntValue2 = needDownload.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (arrayList.size() == 0) {
                        return;
                    }
                    XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                    if (contextProviderFactory3 == null || (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory2.provideInstance(Context.class)) == null) {
                        XContextProviderFactory contextProviderFactory4 = getContextProviderFactory();
                        if (contextProviderFactory4 == null) {
                            return;
                        } else {
                            context = (Context) contextProviderFactory4.provideInstance(Context.class);
                        }
                    }
                    if (context == null) {
                        return;
                    }
                    Boolean loop = params.getLoop();
                    if (loop != null) {
                        zBooleanValue = loop.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    Boolean show_close_button = params.getShow_close_button();
                    if (show_close_button != null) {
                        zBooleanValue2 = show_close_button.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    Boolean drag_dismiss = params.getDrag_dismiss();
                    if (drag_dismiss != null) {
                        zBooleanValue3 = drag_dismiss.booleanValue();
                    } else {
                        zBooleanValue3 = true;
                    }
                    String tracker_data = params.getTracker_data();
                    String uniqueId = params.getUniqueId();
                    Boolean androidUseHighQuality = params.getAndroidUseHighQuality();
                    Boolean enableShield = params.getEnableShield();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    XContextProviderFactory contextProviderFactory5 = getContextProviderFactory();
                    if (contextProviderFactory5 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory5.provideInstance(ContextProviderFactory.class)) == null || (uri = (Uri) contextProviderFactory.provideInstance(Uri.class)) == null || (string = uri.toString()) == null) {
                        string = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("url", string);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("jsb_x_gallery", mapBuilder);
                    List<String> listLIZ = C1492300opN.LIZ(arrayList);
                    if (iIntValue2 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1492300opN.LIZIZ(context, new GalleryPreviewParams(listLIZ, arrayList2, null, z, zBooleanValue, zBooleanValue3, iIntValue, zBooleanValue2, null, tracker_data, null, null, uniqueId, androidUseHighQuality, enableShield, null, null, null, 232708, null));
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1491170onY.class);
                    ((InterfaceC1491170onY) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (InterfaceC1491170onY) xBaseModelCreateXModel, null, 2, null);
                    ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIIJ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.xga", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    String message = e.getMessage();
                    if (message == null) {
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
