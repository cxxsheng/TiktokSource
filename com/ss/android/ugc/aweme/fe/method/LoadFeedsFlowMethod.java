package com.ss.android.ugc.aweme.fe.method;

import X.C1215930hdc;
import X.InterfaceC1215940hdd;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.fe.method.feeds.pojo.FeedsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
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
public final class LoadFeedsFlowMethod extends BaseCommonJavaMethod implements InterfaceC1215940hdd {
    public final Lazy a;
    public final Lazy b;
    public String c;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        View viewFindViewById;
        Activity activity = (Activity) getActContext();
        if (activity != null && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
            viewFindViewById.setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, null);
        }
    }

    @Override // X.InterfaceC1215940hdd
    public final void LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        sendEvent("notification", params, 3);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final BaseCommonJavaMethod attach(WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Object obj = (Context) contextRef.get();
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver(this);
        }
        super.attach(contextRef);
        return this;
    }

    public LoadFeedsFlowMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 249));
        this.b = LazyKt__LazyJVMKt.lazy((LoadFeedsFlowMethod$parser$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.fe.method.LoadFeedsFlowMethod$parser$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter(Boolean.TYPE, new JsonDeserializer<Boolean>() { // from class: com.ss.android.ugc.aweme.fe.method.LoadFeedsFlowMethod$parser$2.1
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
                            java.lang.String r4 = "c.s.a.u.aw.fe.met.LoadFeedsFlowMethod$parser$2$1"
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
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fe.method.LoadFeedsFlowMethod$parser$2.AnonymousClass1.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
                    }
                });
                return gsonBuilder.create();
            }
        });
        this.c = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        View viewFindViewById;
        List<? extends Aweme> listEmptyList;
        int i = 1;
        boolean z = false;
        if (jSONObject != null && jSONObject.has("react_id") && jSONObject.has("has_more") && jSONObject.has("aweme_list") && jSONObject.has("page") && jSONObject != null) {
            String reactId = jSONObject.optString("react_id");
            if (!TextUtils.isEmpty(this.c) && !TextUtils.equals(this.c, reactId)) {
                C1215930hdc c1215930hdc = (C1215930hdc) this.a.getValue();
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
            this.c = reactId;
            Object[] objArr = (Object[]) GsonProtectorUtils.fromJson((Gson) this.b.getValue(), jSONObject.optString("aweme_list"), Aweme[].class);
            if (objArr == null || (listEmptyList = ArraysKt___ArraysKt.toList(objArr)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                AwemeService.LJIJI().LLIIIZ((Aweme) it.next());
            }
            ((C1215930hdc) this.a.getValue()).LJIIJJI(listEmptyList, jSONObject.optInt("page", 0), jSONObject.optBoolean("has_more", false), jSONObject.optBoolean("insert_before", false), null, null);
            z = true;
        }
        Activity activity = (Activity) getActContext();
        if (activity != null && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
            viewFindViewById.setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, this.a.getValue());
        }
        if (iReturn != null) {
            JSONObject jSONObject2 = new JSONObject();
            if (!z) {
                i = -1;
            }
            jSONObject2.put("code", i);
            iReturn.onRawSuccess(jSONObject2);
        }
    }
}
