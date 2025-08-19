package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank;

import X.C1212920hYl;
import X.C1212930hYm;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchSecondPagePreloadDepend$subscriber$1$onReceiveJsEvent$1", f = "SearchSecondPagePreloadDepend.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SearchSecondPagePreloadDepend$subscriber$1$onReceiveJsEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Object> $pitayaItem;
    public final /* synthetic */ XReadableArray $preloadParams;
    public final /* synthetic */ String $searchId;
    public int label;
    public final /* synthetic */ C1212920hYl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSecondPagePreloadDepend$subscriber$1$onReceiveJsEvent$1(C1212920hYl c1212920hYl, String str, Map<String, ? extends Object> map, XReadableArray xReadableArray, Continuation<? super SearchSecondPagePreloadDepend$subscriber$1$onReceiveJsEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = c1212920hYl;
        this.$searchId = str;
        this.$pitayaItem = map;
        this.$preloadParams = xReadableArray;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchSecondPagePreloadDepend$subscriber$1$onReceiveJsEvent$1(this.this$0, this.$searchId, this.$pitayaItem, this.$preloadParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$searchId, this.$pitayaItem, this.$preloadParams, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.SearchSecondPagePreloadDepend$subscriber$1$onReceiveJsEvent$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchSecondPagePreloadDepend$subscriber$1$onReceiveJsEvent$1$1", f = "SearchSecondPagePreloadDepend.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchSecondPagePreloadDepend$subscriber$1$onReceiveJsEvent$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Map<String, Object> $pitayaItem;
        public final /* synthetic */ XReadableArray $preloadParams;
        public final /* synthetic */ String $searchId;
        public int label;
        public final /* synthetic */ C1212920hYl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1212920hYl c1212920hYl, String str, Map<String, ? extends Object> map, XReadableArray xReadableArray, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c1212920hYl;
            this.$searchId = str;
            this.$pitayaItem = map;
            this.$preloadParams = xReadableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$searchId, this.$pitayaItem, this.$preloadParams, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            JSONObject jSONObject;
            List<Object> list;
            JSONObject jSONObject2;
            C1212930hYm c1212930hYm;
            String strLJI;
            JSONObject jSONObject3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Set set = (Set) ((LinkedHashMap) this.this$0.d).get(this.$searchId);
                if (set != null) {
                    Map<String, Object> map = this.$pitayaItem;
                    if (map != null && (jSONObject3 = FormatExtensionKtKt.toJSONObject(map)) != null) {
                        Boxing.boxBoolean(set.add(jSONObject3));
                    }
                } else {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Map<String, Object> map2 = this.$pitayaItem;
                    if (map2 != null && (jSONObject = FormatExtensionKtKt.toJSONObject(map2)) != null) {
                        Boxing.boxBoolean(linkedHashSet.add(jSONObject));
                    }
                    this.this$0.d.put(this.$searchId, linkedHashSet);
                }
                XReadableArray xReadableArray = this.$preloadParams;
                if (xReadableArray != null && (list = xReadableArray.toList()) != null) {
                    C1212920hYl c1212920hYl = this.this$0;
                    String str = this.$searchId;
                    for (Object obj2 : list) {
                        Map map3 = (Map) ((LinkedHashMap) c1212920hYl.e).get(str);
                        if (obj2 != null && (jSONObject2 = FormatExtensionKtKt.toJSONObject(obj2)) != null && (strLJI = (c1212930hYm = (C1212930hYm) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), C1212930hYm.class)).LJI()) != null) {
                            if (map3 != null) {
                                map3.put(strLJI, c1212930hYm);
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put(strLJI, c1212930hYm);
                                c1212920hYl.e.put(str, linkedHashMap);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
