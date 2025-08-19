package com.bytedance.xbridge.cn.gen;

import X.C18G4;
import android.os.SystemClock;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public class xbridge3_Creator_mainArch_requestCommonSubscribePopup {
    public static IDLXBridgeMethod create() {
        return new C18G4() { // from class: X.0FV2
            /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.Object> LIZ(java.lang.String r7, java.lang.String r8, java.lang.String r9) {
                /*
                    r6 = this;
                    r4 = 0
                    if (r7 == 0) goto Lb
                    int r0 = r7.length()     // Catch: java.lang.Exception -> L18
                    if (r0 == 0) goto Lb
                    r0 = 0
                    goto Lc
                Lb:
                    r0 = 1
                Lc:
                    if (r0 != 0) goto L4e
                    org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L18
                    r0.<init>(r7)     // Catch: java.lang.Exception -> L18
                    java.util.Map r0 = X.C01ZO.LIZIZ(r0)     // Catch: java.lang.Exception -> L18
                    return r0
                L18:
                    r5 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.ho.com60.br.MainArchRequestCommonSubscribePopupMethodIDL"
                    java.lang.String r2 = "generateMobParams"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0 = 91
                    r1.append(r0)
                    r1.append(r8)
                    java.lang.String r0 = ", "
                    r1.append(r0)
                    r1.append(r9)
                    java.lang.String r0 = "] generateMobParams error. "
                    r1.append(r0)
                    java.lang.String r0 = r5.getMessage()
                    r1.append(r0)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r1 = 6
                    java.lang.String r0 = "MainArchRequestCommonSubscribePopupMethodIDL"
                    X.C0FV4.LIZ(r1, r0, r2, r4)
                L4e:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0FV2.LIZ(java.lang.String, java.lang.String, java.lang.String):java.util.Map");
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                int iIntValue;
                boolean z;
                int iIntValue2;
                boolean z2;
                C0FV3 params = (C0FV3) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C390120FBf.LIZ()) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    String popId = params.getPopId();
                    String enterFrom = params.getEnterFrom();
                    Number themeMode = params.getThemeMode();
                    if (themeMode != null) {
                        iIntValue2 = themeMode.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    Map<String, Object> mapLIZ = LIZ(params.getMobParams(), popId, enterFrom);
                    InterfaceC389710F9q interfaceC389710F9q = new InterfaceC389710F9q() { // from class: X.18G9
                        @Override // X.InterfaceC389710F9q
                        public final void onFailure(int i, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            CompletionBlock.DefaultImpls.onFailure$default(callback, i, msg, null, 4, null);
                        }

                        @Override // X.InterfaceC389710F9q
                        public final void LIZ(C0F9S changeInfo, boolean z3, boolean z4) {
                            ArrayList arrayList;
                            Intrinsics.checkNotNullParameter(changeInfo, "changeInfo");
                            getClass();
                            if (changeInfo.LIZLLL != null) {
                                arrayList = new ArrayList();
                            } else {
                                arrayList = null;
                            }
                            List<C389860FAf> list = changeInfo.LIZLLL;
                            if (list != null) {
                                for (C389860FAf c389860FAf : list) {
                                    if (arrayList != null) {
                                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C18GA.class);
                                        C18GA c18ga = (C18GA) xBaseModelCreateXModel;
                                        c18ga.setSubcategoryId(c389860FAf.LIZ);
                                        c18ga.setSubcategoryName(c389860FAf.LIZIZ);
                                        c18ga.setChannelId(c389860FAf.LIZJ);
                                        c18ga.setSubscribeStatus(Boolean.valueOf(c389860FAf.LIZLLL));
                                        arrayList.add(xBaseModelCreateXModel);
                                    }
                                }
                            }
                            C18G5 c18g5 = (C18G5) XBridgeKTXKt.createXModel(C18G5.class);
                            C18G7 c18g7 = (C18G7) XBridgeKTXKt.createXModel(C18G7.class);
                            c18g7.setServiceAccountId(changeInfo.LIZ);
                            c18g7.setSubscribeStatus(Boolean.valueOf(z3));
                            c18g7.setDisturbStatus(Boolean.valueOf(z4));
                            c18g7.setSubcategorySubscribeInfos(arrayList);
                            c18g5.setServiceSubscribeInfo(c18g7);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, c18g5, null, 2, null);
                        }
                    };
                    if (iIntValue2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C389610F9g c389610F9g = new C389610F9g(popId, enterFrom, z2, mapLIZ, interfaceC389710F9q);
                    c389610F9g.LJFF = Long.valueOf(jElapsedRealtime);
                    ICommonSubscribePanelService iCommonSubscribePanelService = (ICommonSubscribePanelService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePanelService.class));
                    if (iCommonSubscribePanelService != null) {
                        iCommonSubscribePanelService.LJJLIIIJLJLI(c389610F9g);
                        return;
                    }
                    return;
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                String popId2 = params.getPopId();
                String enterFrom2 = params.getEnterFrom();
                Number themeMode2 = params.getThemeMode();
                if (themeMode2 != null) {
                    iIntValue = themeMode2.intValue();
                } else {
                    iIntValue = 0;
                }
                Map<String, Object> mapLIZ2 = LIZ(params.getMobParams(), popId2, enterFrom2);
                C0FUZ c0fuz = new C0FUZ() { // from class: X.18G8
                    @Override // X.C0FUZ
                    public final void onFailure(int i, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, i, msg, null, 4, null);
                    }

                    @Override // X.C0FUZ
                    public final void LIZ(C389910FAk changeInfo, boolean z3, boolean z4) {
                        ArrayList arrayList;
                        Intrinsics.checkNotNullParameter(changeInfo, "changeInfo");
                        getClass();
                        if (changeInfo.LIZLLL != null) {
                            arrayList = new ArrayList();
                        } else {
                            arrayList = null;
                        }
                        List<C389930FAm> list = changeInfo.LIZLLL;
                        if (list != null) {
                            for (C389930FAm c389930FAm : list) {
                                if (arrayList != null) {
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C18GA.class);
                                    C18GA c18ga = (C18GA) xBaseModelCreateXModel;
                                    c18ga.setSubcategoryId(c389930FAm.LIZ);
                                    c18ga.setSubcategoryName(c389930FAm.LIZIZ);
                                    c18ga.setChannelId(c389930FAm.LIZJ);
                                    c18ga.setSubscribeStatus(Boolean.valueOf(c389930FAm.LIZLLL));
                                    arrayList.add(xBaseModelCreateXModel);
                                }
                            }
                        }
                        C18G5 c18g5 = (C18G5) XBridgeKTXKt.createXModel(C18G5.class);
                        C18G7 c18g7 = (C18G7) XBridgeKTXKt.createXModel(C18G7.class);
                        c18g7.setServiceAccountId(changeInfo.LIZ);
                        c18g7.setSubscribeStatus(Boolean.valueOf(z3));
                        c18g7.setDisturbStatus(Boolean.valueOf(z4));
                        c18g7.setSubcategorySubscribeInfos(arrayList);
                        c18g5.setServiceSubscribeInfo(c18g7);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, c18g5, null, 2, null);
                    }
                };
                if (iIntValue == 0) {
                    z = true;
                } else {
                    z = false;
                }
                C0FUU c0fuu = new C0FUU(popId2, enterFrom2, z, mapLIZ2, c0fuz);
                c0fuu.LJFF = Long.valueOf(jElapsedRealtime2);
                C0FVR.LIZIZ.LJFF().LIZIZ(c0fuu);
            }
        };
    }
}
