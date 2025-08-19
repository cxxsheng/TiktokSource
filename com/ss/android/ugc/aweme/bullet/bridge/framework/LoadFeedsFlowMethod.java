package com.ss.android.ugc.aweme.bullet.bridge.framework;

import X.AbstractC1506330pC0;
import X.C1215930hdc;
import X.C554890Lim;
import X.InterfaceC1215940hdd;
import X.InterfaceC537170KvI;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.fe.method.feeds.pojo.FeedsResponse;
import com.ss.android.ugc.aweme.feed.experiment.JXAppBannerExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.ugc.aweme.SelectUGBarInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class LoadFeedsFlowMethod extends AbstractC1506330pC0 implements InterfaceC1215940hdd {
    public final String a;
    public String b;
    public final Lazy c;
    public final Map<String, FEDataContainer> d;
    public boolean e;
    public final Lazy f;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Activity activity;
        Map map;
        super.release();
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, null);
            Object tag = activity.findViewById(R.id.content).getTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1347);
            if ((tag instanceof Map) && (map = (Map) tag) != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    ((FEDataContainer) ((Map.Entry) it.next()).getValue()).onDestroy();
                }
            }
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1347, null);
        }
    }

    @Override // X.InterfaceC1215940hdd
    public final void LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        sendEvent("notification", params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFeedsFlowMethod(ContextProviderFactory contextProviderFactory) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "loadFeedsFlow";
        this.b = "";
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 23));
        this.d = new LinkedHashMap();
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.f = LazyKt__LazyJVMKt.lazy(new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.bullet.bridge.framework.LoadFeedsFlowMethod$parser$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter(Boolean.TYPE, new JsonDeserializer<Boolean>() { // from class: com.ss.android.ugc.aweme.bullet.bridge.framework.LoadFeedsFlowMethod$parser$2.1
                    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
                    @Override // com.google.gson.JsonDeserializer
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Boolean deserialize(com.google.gson.JsonElement r7, java.lang.reflect.Type r8, com.google.gson.JsonDeserializationContext r9) {
                        /*
                            r6 = this;
                            r5 = 1
                            if (r7 == 0) goto Lb
                            int r0 = r7.getAsInt()     // Catch: java.lang.Exception -> L11
                            if (r0 != r5) goto Lb
                            r0 = 1
                            goto Lc
                        Lb:
                            r0 = 0
                        Lc:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L11
                            return r0
                        L11:
                            r0 = move-exception
                            java.lang.String r4 = "c.s.a.u.aw.bul.br.fra1.LoadFeedsFlowMethod$parser$2$1"
                            java.lang.String r3 = "des2"
                            java.lang.String r2 = "java/lang/Exception"
                            java.lang.String r1 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
                            if (r7 == 0) goto L20
                            goto L22
                        L20:
                            r5 = 0
                            goto L28
                        L22:
                            boolean r0 = r7.getAsBoolean()     // Catch: java.lang.Exception -> L2d
                            if (r0 != r5) goto L20
                        L28:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Exception -> L2d
                            return r0
                        L2d:
                            r0 = move-exception
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.framework.LoadFeedsFlowMethod$parser$2.AnonymousClass1.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
                    }
                });
                if (this.this$0.e) {
                    JsonDeserializer<Long> jsonDeserializer = new JsonDeserializer<Long>() { // from class: com.ss.android.ugc.aweme.bullet.bridge.framework.LoadFeedsFlowMethod$parser$2$2$longAdapter$1
                        /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
                        @Override // com.google.gson.JsonDeserializer
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Long deserialize(com.google.gson.JsonElement r9, java.lang.reflect.Type r10, com.google.gson.JsonDeserializationContext r11) throws java.lang.NumberFormatException {
                            /*
                                r8 = this;
                                r6 = 0
                                if (r9 == 0) goto L5
                                goto L8
                            L5:
                                r0 = 0
                                goto Lc
                            L8:
                                long r0 = r9.getAsLong()     // Catch: java.lang.Exception -> L11
                            Lc:
                                java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L11
                                return r0
                            L11:
                                r0 = move-exception
                                java.lang.String r5 = "c.s.a.u.aw.bul.br.fra1.LoadFeedsFlowMethod$parser$2$2$longAdapter$1"
                                java.lang.String r4 = "des2"
                                java.lang.String r3 = "java/lang/Exception"
                                java.lang.String r2 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r4, r3, r2)
                                if (r9 == 0) goto L20
                                goto L23
                            L20:
                                r0 = 0
                                goto L2d
                            L23:
                                java.lang.String r0 = r9.getAsString()     // Catch: java.lang.Exception -> L32
                                if (r0 == 0) goto L20
                                long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L32
                            L2d:
                                java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L32
                                return r0
                            L32:
                                r0 = move-exception
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r4, r3, r2)
                                java.lang.Long r0 = java.lang.Long.valueOf(r6)
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.framework.LoadFeedsFlowMethod$parser$2$2$longAdapter$1.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
                        }
                    };
                    Class cls = Long.TYPE;
                    gsonBuilder.registerTypeAdapter(cls, jsonDeserializer);
                    gsonBuilder.registerTypeAdapter(cls, jsonDeserializer);
                }
                return gsonBuilder.create();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        int i;
        Activity activity;
        List<? extends Aweme> listEmptyList;
        FragmentActivity fragmentActivity;
        SelectUGBarInfo selectUGBarInfo;
        FEDataContainer fEDataContainerRemove;
        Activity activity2;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        boolean z = false;
        if (params.optBoolean("useV2", false)) {
            Context context = getContext();
            if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (viewFindViewById = activity2.findViewById(R.id.content)) != null) {
                viewFindViewById.setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1347, this.d);
            }
            if (!params.has("react_id")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", -1);
                jSONObject.put("msg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params));
                iReturn.onRawSuccess(jSONObject);
                return;
            }
            String strOptString = params.optString("react_id");
            if (params.optBoolean("clearOldData", false) && (fEDataContainerRemove = this.d.remove(strOptString)) != null) {
                fEDataContainerRemove.onDestroy();
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
            Object fEDataContainer = linkedHashMap.get(strOptString);
            if (fEDataContainer == null) {
                Gson gson = (Gson) this.f.getValue();
                Intrinsics.checkNotNullExpressionValue(gson, "<get-parser>(...)");
                Context context2 = getContext();
                Intrinsics.checkNotNull(strOptString);
                fEDataContainer = new FEDataContainer(gson, context2, this, strOptString);
                linkedHashMap.put(strOptString, fEDataContainer);
            }
            ((FEDataContainer) fEDataContainer).LIZIZ(params, iReturn);
            return;
        }
        if (params.has("react_id") && params.has("has_more") && params.has("aweme_list") && params.has("page")) {
            String reactId = params.optString("react_id");
            if (!TextUtils.isEmpty(this.b) && !TextUtils.equals(this.b, reactId)) {
                C1215930hdc c1215930hdc = (C1215930hdc) this.c.getValue();
                Intrinsics.checkNotNull(reactId);
                c1215930hdc.getClass();
                Intrinsics.checkNotNullParameter(reactId, "reactId");
                c1215930hdc.a = reactId;
                List<Aweme> list = ((FeedsResponse) c1215930hdc.mData).getList();
                if (list != null) {
                    list.clear();
                }
            }
            Intrinsics.checkNotNull(reactId);
            this.b = reactId;
            this.e = params.optBoolean("parse_long_from_string", false);
            System.currentTimeMillis();
            if (TextUtils.equals(params.optString("enter_from"), "movie_details_page")) {
                listEmptyList = (List) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), params.optString("aweme_list"), new TypeToken<List<Aweme>>() { // from class: X.089y
                }.getType());
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                Object[] objArr = (Object[]) GsonProtectorUtils.fromJson((Gson) this.f.getValue(), params.optString("aweme_list"), Aweme[].class);
                if (objArr == null || (listEmptyList = ArraysKt___ArraysKt.toList(objArr)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            for (Aweme aweme : listEmptyList) {
                Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                if (JXAppBannerExp.LIZ() && params.optBoolean("show_select_ug_bar", false)) {
                    if (awemeLLIIIZ != null) {
                        if (aweme != null) {
                            selectUGBarInfo = aweme.selectUgBar;
                        } else {
                            selectUGBarInfo = null;
                        }
                        awemeLLIIIZ.selectUgBar = selectUGBarInfo;
                        arrayList.add(awemeLLIIIZ);
                    }
                } else if (awemeLLIIIZ != null) {
                    arrayList.add(awemeLLIIIZ);
                }
            }
            if (!params.optBoolean("fix_refresh_state", false) || !params.optBoolean("insert_before", false) || !listEmptyList.isEmpty()) {
                C1215930hdc c1215930hdc2 = (C1215930hdc) this.c.getValue();
                List<? extends Aweme> list2 = arrayList;
                if (!params.optBoolean("use_cache", false)) {
                    list2 = listEmptyList;
                }
                c1215930hdc2.LJIIJJI(list2, params.optInt("page", 0), params.optBoolean("has_more", false), params.optBoolean("insert_before", false), Integer.valueOf(params.optInt("previous_page", 0)), Boolean.valueOf(params.optBoolean("prev_has_more", false)));
            }
            if (params.optBoolean("fix_refresh_state", false)) {
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null && (fragmentActivity instanceof DetailActivity)) {
                    C554890Lim.LIZ(fragmentActivity).a.setValue(Boolean.valueOf(params.optBoolean("prev_has_more", false)));
                }
            }
            z = true;
        }
        Context context3 = getContext();
        if ((context3 instanceof Activity) && (activity = (Activity) context3) != null) {
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, this.c.getValue());
        }
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        jSONObject2.put("code", i);
        if (!z) {
            jSONObject2.put("msg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params));
        }
        iReturn.onRawSuccess(jSONObject2);
    }
}
