package com.bytedance.xbridge.cn.gen;

import X.AbstractC878860YSz;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes15.dex */
public class xbridge2_Creator_enterHotspotVideo {
    public static IDLXBridgeMethod create() {
        return new AbstractC878860YSz() { // from class: X.0YSy
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                ArrayList arrayList;
                String strValueOf;
                boolean zBooleanValue;
                int iIntValue;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                C0YT0 params = (C0YT0) xBaseParamModel;
                String str = "";
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    Context context = (Context) provideContext(Context.class);
                    if (context != null) {
                        List<Object> aweme_list = params.getAweme_list();
                        if (aweme_list != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(aweme_list, 10));
                            for (Object obj : aweme_list) {
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                                arrayList.add((Aweme) obj);
                            }
                        } else {
                            arrayList = null;
                        }
                        C1321460kNp.LIZJ = arrayList;
                        Map<String, Object> log = params.getLog();
                        if (log == null) {
                            strValueOf = "";
                        } else {
                            strValueOf = String.valueOf(C600602Ft.LIZ(log, "search_result_id"));
                        }
                        Boolean boolIs_commerce = params.is_commerce();
                        if (boolIs_commerce != null) {
                            zBooleanValue = boolIs_commerce.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        String current_item_id = params.getCurrent_item_id();
                        String react_id = params.getReact_id();
                        HotSpotParam hotSpotParam = new HotSpotParam();
                        hotSpotParam.setKeyword(params.getSentence());
                        hotSpotParam.setRealSearchWord(params.getSentence());
                        Number type2 = params.getType();
                        if (type2 != null) {
                            iIntValue = type2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        hotSpotParam.setWordType(iIntValue);
                        hotSpotParam.setSearchFrom(2);
                        hotSpotParam.setAd(zBooleanValue);
                        hotSpotParam.setPreviousPage(params.getEnter_from());
                        hotSpotParam.setEnterFrom("general_search_aladdin");
                        hotSpotParam.setReactId(react_id);
                        hotSpotParam.setSearchResultId(strValueOf);
                        if (log == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600602Ft.LIZIZ(log));
                        }
                        hotSpotParam.setLogExtraStr(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        Intrinsics.checkNotNull(hotSpotParam);
                        SearchInternal.LJFF(context, hotSpotParam, current_item_id);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0YT1.class)), null, 2, null);
                        if (react_id != null && react_id.length() != 0) {
                            EventBusWrapper.post(new C892840Ytb(react_id));
                            return;
                        }
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xen", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "EnterHotSpotVideoMethod");
                    String message = e.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, str, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
