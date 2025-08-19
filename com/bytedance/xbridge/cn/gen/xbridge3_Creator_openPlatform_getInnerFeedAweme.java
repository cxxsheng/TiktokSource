package com.bytedance.xbridge.cn.gen;

import X.AbstractC1698750uCM;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes28.dex */
public class xbridge3_Creator_openPlatform_getInnerFeedAweme {
    public static IDLXBridgeMethod create() {
        return new AbstractC1698750uCM() { // from class: X.0uCK
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Integer intOrNull;
                AmeActivity ameActivity;
                String string;
                Object next;
                Aweme aweme;
                Map<String, ? extends Object> mapEmptyMap;
                Map<String, String> mapEmptyMap2;
                Object next2;
                Bundle extras;
                InterfaceC1698740uCL params = (InterfaceC1698740uCL) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String seriesId = params.getSeriesId();
                String awemeId = params.getAwemeId();
                String type = params.getType();
                String tagId = params.getTagId();
                if (tagId != null) {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(tagId);
                } else {
                    intOrNull = null;
                }
                boolean needAwemeModel = params.getNeedAwemeModel();
                boolean needLogParams = params.getNeedLogParams();
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof PlayletVideoPlayActivity) && (ameActivity = (AmeActivity) ownerActivity) != null) {
                    Intent intent = ameActivity.getIntent();
                    if (intent != null && (extras = intent.getExtras()) != null) {
                        string = extras.getString("previous_page", "");
                    } else {
                        string = null;
                    }
                    boolean zEquals = TextUtils.equals(string, "playlet_detail");
                    C857520Xdj.LIZ.getClass();
                    SeriesViewModel seriesViewModel = (SeriesViewModel) C857520Xdj.LJ(ameActivity, null, zEquals).get(SeriesViewModel.class);
                    if (Intrinsics.areEqual(type, "relative") && intOrNull != null) {
                        Iterator it = ((ArrayList) seriesViewModel.Tl1(intOrNull.intValue(), seriesId).nl1()).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next2 = it.next();
                                if (Intrinsics.areEqual(((Aweme) next2).getAid(), awemeId)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        aweme = (Aweme) next2;
                    } else {
                        Iterator it2 = ((ArrayList) seriesViewModel.nl1()).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (Intrinsics.areEqual(((Aweme) next).getAid(), awemeId)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        aweme = (Aweme) next;
                    }
                    if (aweme != null) {
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1698760uCN.class);
                        InterfaceC1698760uCN interfaceC1698760uCN = (InterfaceC1698760uCN) xBaseModelCreateXModel;
                        if (needAwemeModel) {
                            try {
                                mapEmptyMap = C01ZO.LIZIZ(FormatExtensionKtKt.toJSONObject(aweme));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.js.id.get120", "h", "java/lang/Exception", ProfileManager.VERSION);
                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                        } else {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        interfaceC1698760uCN.setAwemeModel(mapEmptyMap);
                        if (!needLogParams || (mapEmptyMap2 = C1697090u9g.LJII("playlet", "openPlatform.getInnerFeedAweme", null, aweme, null, Boolean.FALSE)) == null) {
                            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                        }
                        interfaceC1698760uCN.setLogParams(mapEmptyMap2);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "aweme not found", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "not in playlet page", null, 4, null);
            }
        };
    }
}
