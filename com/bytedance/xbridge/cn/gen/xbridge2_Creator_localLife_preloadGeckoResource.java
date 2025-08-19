package com.bytedance.xbridge.cn.gen;

import X.AbstractC1012520cLX;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge2_Creator_localLife_preloadGeckoResource {
    public static IDLXBridgeMethod create() {
        return new AbstractC1012520cLX() { // from class: X.0cLW
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1012530cLY params = (InterfaceC1012530cLY) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    final String channel = params.getChannel();
                    final String accessKey = params.getAccessKey();
                    GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(accessKey);
                    HashMap map = new HashMap();
                    map.put(accessKey, CollectionsKt__CollectionsKt.mutableListOf(new CheckRequestBodyModel.TargetChannel(channel)));
                    if (geckoClientFromRegister != null) {
                        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                        optionCheckUpdateParams.setEnableThrottle(false);
                        optionCheckUpdateParams.setChannelUpdatePriority(3);
                        optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.0cLU
                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                                String channel2;
                                if (localPackageModel != null) {
                                    channel2 = localPackageModel.getChannel();
                                } else {
                                    channel2 = null;
                                }
                                if (TextUtils.equals(channel2, channel)) {
                                    CompletionBlock<InterfaceC1012500cLV> completionBlock = callback;
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012500cLV.class);
                                    ((InterfaceC1012500cLV) xBaseModelCreateXModel).setResult(Boolean.TRUE);
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                }
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                                String channel2;
                                if (updatePackage != null) {
                                    channel2 = updatePackage.getChannel();
                                } else {
                                    channel2 = null;
                                }
                                if (TextUtils.equals(channel2, channel)) {
                                    CompletionBlock<InterfaceC1012500cLV> completionBlock = callback;
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012500cLV.class);
                                    ((InterfaceC1012500cLV) xBaseModelCreateXModel).setResult(Boolean.TRUE);
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                }
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                                List<Pair<String, Long>> list;
                                String message;
                                if (map2 != null && (list = map2.get(accessKey)) != null) {
                                    String str = channel;
                                    for (Object obj : list) {
                                        if (Intrinsics.areEqual(((Pair) obj).first, str)) {
                                            if (obj != null) {
                                                CompletionBlock<InterfaceC1012500cLV> completionBlock = callback;
                                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012500cLV.class);
                                                InterfaceC1012500cLV interfaceC1012500cLV = (InterfaceC1012500cLV) xBaseModelCreateXModel;
                                                interfaceC1012500cLV.setResult(Boolean.FALSE);
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("checkServerVersionFail,");
                                                if (th != null) {
                                                    message = th.getMessage();
                                                } else {
                                                    message = null;
                                                }
                                                sb.append(message);
                                                interfaceC1012500cLV.setErrorMsg(StringBuilderCache.release(sb));
                                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map2, Map<String, List<UpdatePackage>> map3) {
                                List<UpdatePackage> list;
                                List<Pair<String, Long>> list2;
                                if (map2 != null && (list2 = map2.get(accessKey)) != null) {
                                    String str = channel;
                                    Iterator<T> it = list2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        if (Intrinsics.areEqual(((Pair) next).first, str)) {
                                            if (next != null) {
                                                return;
                                            }
                                        }
                                    }
                                }
                                if (map3 != null && (list = map3.get(accessKey)) != null) {
                                    String str2 = channel;
                                    Iterator<T> it2 = list.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        Object next2 = it2.next();
                                        if (Intrinsics.areEqual(((UpdatePackage) next2).getChannel(), str2)) {
                                            if (next2 != null) {
                                                return;
                                            }
                                        }
                                    }
                                }
                                CompletionBlock<InterfaceC1012500cLV> completionBlock = callback;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012500cLV.class);
                                InterfaceC1012500cLV interfaceC1012500cLV = (InterfaceC1012500cLV) xBaseModelCreateXModel;
                                interfaceC1012500cLV.setResult(Boolean.FALSE);
                                interfaceC1012500cLV.setErrorMsg("checkServerVersionSuccess, but not found channel");
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                                String channel2;
                                String message;
                                if (updatePackage != null) {
                                    channel2 = updatePackage.getChannel();
                                } else {
                                    channel2 = null;
                                }
                                if (TextUtils.equals(channel2, channel)) {
                                    CompletionBlock<InterfaceC1012500cLV> completionBlock = callback;
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012500cLV.class);
                                    InterfaceC1012500cLV interfaceC1012500cLV = (InterfaceC1012500cLV) xBaseModelCreateXModel;
                                    interfaceC1012500cLV.setResult(Boolean.FALSE);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("updateFailed,");
                                    if (th != null) {
                                        message = th.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    sb.append(message);
                                    interfaceC1012500cLV.setErrorMsg(StringBuilderCache.release(sb));
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                }
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                                List<Pair<String, Long>> list;
                                String message;
                                if (map2 != null && (list = map2.get(accessKey)) != null) {
                                    String str = channel;
                                    for (Object obj : list) {
                                        if (Intrinsics.areEqual(((Pair) obj).first, str)) {
                                            if (obj != null) {
                                                CompletionBlock<InterfaceC1012500cLV> completionBlock = callback;
                                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012500cLV.class);
                                                InterfaceC1012500cLV interfaceC1012500cLV = (InterfaceC1012500cLV) xBaseModelCreateXModel;
                                                interfaceC1012500cLV.setResult(Boolean.FALSE);
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("checkRequestIntercept,");
                                                if (th != null) {
                                                    message = th.getMessage();
                                                } else {
                                                    message = null;
                                                }
                                                sb.append(message);
                                                interfaceC1012500cLV.setErrorMsg(StringBuilderCache.release(sb));
                                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        });
                        geckoClientFromRegister.checkUpdateMulti((String) null, map, optionCheckUpdateParams);
                        return;
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012500cLV.class);
                    InterfaceC1012500cLV interfaceC1012500cLV = (InterfaceC1012500cLV) xBaseModelCreateXModel;
                    interfaceC1012500cLV.setResult(Boolean.FALSE);
                    interfaceC1012500cLV.setErrorMsg("geckoClient is null");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.XLocalLifePreloadGeckoResourceMethodIDL", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "catch exception";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
