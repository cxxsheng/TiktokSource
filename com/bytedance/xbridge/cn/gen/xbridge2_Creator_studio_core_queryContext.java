package com.bytedance.xbridge.cn.gen;

import X.AbstractC1019860cXN;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi;
import com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApiImpl;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApiImpl;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_studio_core_queryContext {
    public static IDLXBridgeMethod create() {
        return new AbstractC1019860cXN() { // from class: X.0m80
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory is null", null, 4, null);
                    return;
                }
                BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) contextProviderFactory.provideInstance(VideoPublishEditModel.class);
                String str = "";
                if (baseShortVideoContext != null) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1019870cXO.class);
                    InterfaceC1019870cXO interfaceC1019870cXO = (InterfaceC1019870cXO) xBaseModelCreateXModel;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("enter_from", "video_edit_page");
                    String creationId = baseShortVideoContext.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = "";
                    }
                    linkedHashMap.put("creation_id", creationId);
                    String shootWay = baseShortVideoContext.getEditReportModel().getShootWay();
                    if (shootWay == null) {
                        shootWay = "";
                    }
                    linkedHashMap.put("shoot_way", shootWay);
                    String shootEnterFrom = baseShortVideoContext.getEditReportModel().getShootEnterFrom();
                    if (shootEnterFrom != null) {
                        str = shootEnterFrom;
                    }
                    linkedHashMap.put("shoot_enter_from", str);
                    interfaceC1019870cXO.setContext(linkedHashMap);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                BaseShortVideoContext baseShortVideoContext2 = (BaseShortVideoContext) contextProviderFactory.provideInstance(CreationData.class);
                if (baseShortVideoContext2 != null) {
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1019870cXO.class);
                    InterfaceC1019870cXO interfaceC1019870cXO2 = (InterfaceC1019870cXO) xBaseModelCreateXModel2;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("enter_from", "video_edit_page");
                    String creationId2 = baseShortVideoContext2.getEditContextModel().getCreationId();
                    if (creationId2 == null) {
                        creationId2 = "";
                    }
                    linkedHashMap2.put("creation_id", creationId2);
                    String shootWay2 = baseShortVideoContext2.getEditReportModel().getShootWay();
                    if (shootWay2 == null) {
                        shootWay2 = "";
                    }
                    linkedHashMap2.put("shoot_way", shootWay2);
                    String shootEnterFrom2 = baseShortVideoContext2.getEditReportModel().getShootEnterFrom();
                    if (shootEnterFrom2 != null) {
                        str = shootEnterFrom2;
                    }
                    linkedHashMap2.put("shoot_enter_from", str);
                    interfaceC1019870cXO2.setContext(linkedHashMap2);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                    return;
                }
                ShortVideoContext shortVideoContext = (ShortVideoContext) contextProviderFactory.provideInstance(ShortVideoContext.class);
                if (shortVideoContext != null) {
                    XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1019870cXO.class);
                    InterfaceC1019870cXO interfaceC1019870cXO3 = (InterfaceC1019870cXO) xBaseModelCreateXModel3;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.put("enter_from", shortVideoContext.getEditReportModel().getEnterFrom());
                    String str2 = shortVideoContext.F;
                    if (str2 == null) {
                        str2 = "";
                    }
                    linkedHashMap3.put("creation_id", str2);
                    String shootWay3 = shortVideoContext.getEditReportModel().getShootWay();
                    if (shootWay3 == null) {
                        shootWay3 = "";
                    }
                    linkedHashMap3.put("shoot_way", shootWay3);
                    String shootEnterFrom3 = shortVideoContext.getEditReportModel().getShootEnterFrom();
                    if (shootEnterFrom3 != null) {
                        str = shootEnterFrom3;
                    }
                    linkedHashMap3.put("shoot_enter_from", str);
                    interfaceC1019870cXO3.setContext(linkedHashMap3);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
                }
                EditRedPacketApi editRedPacketApiLIZIZ = EditRedPacketApiImpl.LIZIZ();
                if (editRedPacketApiLIZIZ != null && editRedPacketApiLIZIZ.pi()) {
                    XBaseModel xBaseModelCreateXModel4 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1019870cXO.class);
                    ((InterfaceC1019870cXO) xBaseModelCreateXModel4).setContext(editRedPacketApiLIZIZ.Pg());
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel4, null, 2, null);
                }
                InfiniRedPacketApi infiniRedPacketApiLIZIZ = InfiniRedPacketApiImpl.LIZIZ();
                if (infiniRedPacketApiLIZIZ != null && infiniRedPacketApiLIZIZ.pi()) {
                    XBaseModel xBaseModelCreateXModel5 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1019870cXO.class);
                    ((InterfaceC1019870cXO) xBaseModelCreateXModel5).setContext(infiniRedPacketApiLIZIZ.Pg());
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel5, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ShortVideoContext is null", null, 4, null);
            }
        };
    }
}
