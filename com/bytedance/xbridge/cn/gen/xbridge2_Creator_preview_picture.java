package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491450oo0;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_preview_picture {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491450oo0() { // from class: X.0onx
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                int iIntValue;
                XContextProviderFactory contextProviderFactory;
                Context context;
                String string;
                ContextProviderFactory contextProviderFactory2;
                Uri uri;
                ContextProviderFactory contextProviderFactory3;
                InterfaceC1491430ony params = (InterfaceC1491430ony) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    AbstractC1491450oo0 abstractC1491450oo0 = new AbstractC1491450oo0() { // from class: X.0onu
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                        public final void release() {
                        }

                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC1491430ony params2, CompletionBlock<InterfaceC1491400onv> callback2, XBridgePlatformType type2) {
                            int iIntValue2;
                            boolean zBooleanValue;
                            boolean zBooleanValue2;
                            String string2;
                            ContextProviderFactory contextProviderFactory4;
                            Uri uri2;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                            if (!((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZ(AbilityEnum.ALBUM_SERVICE)) {
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "no preview album ability", null, 4, null);
                                HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
                                return;
                            }
                            List<String> image_url_list = params2.getImage_url_list();
                            Number position = params2.getPosition();
                            if (position != null) {
                                iIntValue2 = position.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            List<String> title_list = params2.getTitle_list();
                            ArrayList arrayList = new ArrayList();
                            if (title_list != null && (!title_list.isEmpty())) {
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(title_list, 10));
                                Iterator<T> it = title_list.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(Boolean.valueOf(arrayList.add(it.next())));
                                }
                            }
                            Boolean enable_download = params2.getEnable_download();
                            if (enable_download != null) {
                                zBooleanValue = enable_download.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            Boolean enable_loop = params2.getEnable_loop();
                            if (enable_loop != null) {
                                zBooleanValue2 = enable_loop.booleanValue();
                            } else {
                                zBooleanValue2 = true;
                            }
                            Context contextLIZ = C1493410orA.LIZ(getContextProviderFactory());
                            if (contextLIZ != null) {
                                C1909230zfq c1909230zfq = new C1909230zfq();
                                XContextProviderFactory contextProviderFactory5 = getContextProviderFactory();
                                if (contextProviderFactory5 == null || (contextProviderFactory4 = (ContextProviderFactory) contextProviderFactory5.provideInstance(ContextProviderFactory.class)) == null || (uri2 = (Uri) contextProviderFactory4.provideInstance(Uri.class)) == null || (string2 = uri2.toString()) == null) {
                                    string2 = "";
                                }
                                c1909230zfq.LJ("url", string2);
                                Map<String, String> map = c1909230zfq.LIZ;
                                Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                                C1015280cPz.LIZJ("jsb_x_preview_picture", map);
                                HostServiceUtilsKt.LJJJ().LJIL(contextLIZ, arrayList, image_url_list, zBooleanValue, zBooleanValue2, iIntValue2);
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1491400onv.class), null, 2, null);
                        }
                    };
                    abstractC1491450oo0.setProviderFactory(getContextProviderFactory());
                    abstractC1491450oo0.handle(params, callback, type);
                    return;
                }
                List<String> image_url_list = params.getImage_url_list();
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = image_url_list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C207595165e(0, 0L, it.next(), 0, 0, null, null, null, 508));
                }
                Number position = params.getPosition();
                boolean zBooleanValue = false;
                if (position != null) {
                    iIntValue = position.intValue();
                } else {
                    iIntValue = 0;
                }
                List<String> title_list = params.getTitle_list();
                ArrayList arrayList2 = new ArrayList();
                boolean zBooleanValue2 = true;
                if (title_list != null && (!title_list.isEmpty())) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(title_list, 10));
                    Iterator<T> it2 = title_list.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(Boolean.valueOf(arrayList2.add(it2.next())));
                    }
                }
                Boolean enable_download = params.getEnable_download();
                if (enable_download != null) {
                    zBooleanValue = enable_download.booleanValue();
                }
                Boolean enable_loop = params.getEnable_loop();
                if (enable_loop != null) {
                    zBooleanValue2 = enable_loop.booleanValue();
                }
                Boolean enable_drag_dismiss = params.getEnable_drag_dismiss();
                if (enable_drag_dismiss != null) {
                    enable_drag_dismiss.booleanValue();
                }
                XContextProviderFactory contextProviderFactory4 = getContextProviderFactory();
                if ((contextProviderFactory4 != null && (contextProviderFactory3 = (ContextProviderFactory) contextProviderFactory4.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory3.provideInstance(Context.class)) != null) || ((contextProviderFactory = getContextProviderFactory()) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    XContextProviderFactory contextProviderFactory5 = getContextProviderFactory();
                    if (contextProviderFactory5 == null || (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory5.provideInstance(ContextProviderFactory.class)) == null || (uri = (Uri) contextProviderFactory2.provideInstance(Uri.class)) == null || (string = uri.toString()) == null) {
                        string = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("url", string);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("jsb_x_preview_picture", mapBuilder);
                    PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(context, new C165W(arrayList, null, null, null, false, null, null, null, 2046), true, R.drawable.__res_0x7f084d2d, null, null);
                    C0L25 c0l25 = new C0L25(context);
                    c0l25.LIZIZ(arrayList.size(), iIntValue, null, zBooleanValue, arrayList2);
                    poiPreviewDialog.addIndicatorView(c0l25);
                    poiPreviewDialog.setInfinityLoop(zBooleanValue2);
                    poiPreviewDialog.show(iIntValue);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1491400onv.class), null, 2, null);
            }
        };
    }
}
