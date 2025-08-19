package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import X.C0Z4H;
import X.C0ZHL;
import X.C1181120gjT;
import X.C896660Yzl;
import X.C896690Yzo;
import X.InterfaceC881550YbO;
import X.InterfaceC896680Yzn;
import Y.AObjectS159S0100000_21;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SearchSseDataAppendModule;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchSseDataAppendModule extends BaseModule implements InterfaceC881550YbO {
    public static final /* synthetic */ int h = 0;
    public final C896660Yzl d;
    public final String e = "SseDataAppendModule";
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 861));
    public final HashMap<String, ArrayList<String>> g = new HashMap<>();

    @Override // X.InterfaceC881550YbO
    public final List<String> LJIILLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.g.get(id);
    }

    public SearchSseDataAppendModule(C896660Yzl c896660Yzl) {
        this.d = c896660Yzl;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZJ, new AObjectS159S0100000_21(this, 333));
        }
    }

    @Override // X.InterfaceC881550YbO
    public final void LLLLLLZZ(FeedStructModel feedStructModel, String keyword) throws JSONException {
        JsonObject log;
        JsonElement jsonElement;
        String asString;
        Iterator<String> itKeys;
        String string;
        Object data;
        String string2;
        DynamicCardData dynamicCardData;
        JsonObject realTimeReq;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C1181120gjT.LIZLLL(this.e, "request");
        if (feedStructModel != null && (log = feedStructModel.getFeedModel().getLog()) != null && (jsonElement = log.get("search_id")) != null && (asString = jsonElement.getAsString()) != null) {
            JSONObject jSONObject = null;
            try {
                BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if (!(data instanceof DynamicCardData) || (dynamicCardData = (DynamicCardData) data) == null || (realTimeReq = dynamicCardData.getRealTimeReq()) == null || (string2 = realTimeReq.toString()) == null) {
                    string2 = "";
                }
                jSONObject = new JSONObject(string2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.n.sea422", "re", "java/lang/Exception", ProfileManager.VERSION);
                SearchTool.LJIIL("SearchCommonCustomCrash", e);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(asString);
            sb.append('_');
            sb.append(feedStructModel.getId());
            final String strRelease = StringBuilderCache.release(sb);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ai_page_type", "ai_chat");
            linkedHashMap.put("cursor", 0);
            linkedHashMap.put("need_integration_card", 1);
            linkedHashMap.put("search_channel", "aweme_ai_chat");
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    if (obj != null && (string = obj.toString()) != null) {
                        Intrinsics.checkNotNull(next);
                        linkedHashMap.put(next, string);
                    }
                }
            }
            String str = this.e;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestMap = ");
            sb2.append(linkedHashMap);
            C1181120gjT.LIZLLL(str, StringBuilderCache.release(sb2));
            this.g.clear();
            C896690Yzo c896690Yzo = (C896690Yzo) this.f.getValue();
            if (c896690Yzo != null) {
                InterfaceC896680Yzn interfaceC896680Yzn = new InterfaceC896680Yzn<AiStreamCommandData>() { // from class: X.0Yzi
                    @Override // X.InterfaceC896680Yzn
                    public final void onFinish() {
                        C1181120gjT.LIZLLL(this.LIZ.e, "onFinish: ");
                    }

                    @Override // X.InterfaceC896680Yzn
                    public final void onStart() {
                        String str2 = this.LIZ.e;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onStart: ");
                        sb3.append(strRelease);
                        C1181120gjT.LIZLLL(str2, StringBuilderCache.release(sb3));
                    }

                    @Override // X.InterfaceC896680Yzn
                    public final void onError(Throwable th) {
                        String str2;
                        PageConfig pageConfig;
                        C1181120gjT.LIZJ(this.LIZ.e, "onError: ", th);
                        Lazy lazy = SearchTool.LIZ;
                        if (th == null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("SseDataAppendModule error, scene=");
                            C0ZHL c0zhlB0 = this.LIZ.B0();
                            if (c0zhlB0 != null && (pageConfig = c0zhlB0.LJ) != null) {
                                str2 = pageConfig.LIZ;
                            } else {
                                str2 = null;
                            }
                            sb3.append(str2);
                            th = new Exception(StringBuilderCache.release(sb3));
                        }
                        SearchTool.LJIIL("SearchCommonCustomCrash", th);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC896680Yzn
                    public final void LIZ(AiStreamCommandData aiStreamCommandData) throws JSONException {
                        C874120YAt c874120YAt;
                        Object next2;
                        List<CachalotCard<?>> listLLZZZZ;
                        InterfaceC896640Yzj interfaceC896640Yzj;
                        String string3;
                        AiStreamCommandData model = aiStreamCommandData;
                        Intrinsics.checkNotNullParameter(model, "model");
                        CopyOnWriteArrayList<AiStreamCommand> data2 = model.getData();
                        if (data2 != null) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<AiStreamCommand> it = data2.iterator();
                            while (it.hasNext()) {
                                AiStreamCommand next3 = it.next();
                                if (Intrinsics.areEqual(next3.getCmd(), "Append")) {
                                    arrayList.add(next3);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                JsonObject display = ((AiStreamCommand) it2.next()).getDisplay();
                                if (display != null && (string3 = display.toString()) != null) {
                                    arrayList2.add(string3);
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                HashMap<String, ArrayList<String>> map = this.LIZ.g;
                                String str2 = strRelease;
                                ArrayList<String> arrayList3 = map.get(str2);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList<>();
                                    map.put(str2, arrayList3);
                                }
                                ArrayList<String> arrayList4 = arrayList3;
                                arrayList4.addAll(arrayList2);
                                String str3 = this.LIZ.e;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onStream: id=");
                                sb3.append(strRelease);
                                sb3.append(", cacheSize=");
                                sb3.append(arrayList4.size());
                                C1181120gjT.LIZLLL(str3, StringBuilderCache.release(sb3));
                                C0ZHL c0zhlB0 = this.LIZ.B0();
                                if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                                    Iterator<T> it3 = c874120YAt.LIZIZ().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            next2 = it3.next();
                                            if (next2 instanceof InterfaceC891850Ys0) {
                                                break;
                                            }
                                        } else {
                                            next2 = null;
                                            break;
                                        }
                                    }
                                    if (!(next2 instanceof InterfaceC891850Ys0)) {
                                        next2 = null;
                                    }
                                    InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
                                    if (interfaceC891850Ys0 != null && (listLLZZZZ = interfaceC891850Ys0.LLZZZZ()) != null) {
                                        SearchSseDataAppendModule searchSseDataAppendModule = this.LIZ;
                                        Iterator<T> it4 = listLLZZZZ.iterator();
                                        while (it4.hasNext()) {
                                            CachalotCard cachalotCard = (CachalotCard) it4.next();
                                            if ((cachalotCard instanceof InterfaceC896640Yzj) && C894460YwD.LIZ(cachalotCard.getRenderInfo())) {
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put("data", new JSONArray((Collection) arrayList2));
                                                jSONObject2.put("cardID", cachalotCard.getModel().getId());
                                                String str4 = searchSseDataAppendModule.e;
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("onStream: append ");
                                                sb4.append(jSONObject2);
                                                C1181120gjT.LIZLLL(str4, StringBuilderCache.release(sb4));
                                                if ((cachalotCard instanceof InterfaceC896640Yzj) && (interfaceC896640Yzj = (InterfaceC896640Yzj) cachalotCard) != null) {
                                                    interfaceC896640Yzj.LJJJJLI("appendStreamContent", jSONObject2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                };
                c896690Yzo.c.LIZLLL();
                c896690Yzo.d = interfaceC896680Yzn;
                SseChunkStreamNetworkCore.LJFF(c896690Yzo.c, RequestType.REFRESH, linkedHashMap, null, new HashSet(), new HashMap(), new HashSet(), false, 0, null, null, false, null, 4032);
            }
        }
    }
}
