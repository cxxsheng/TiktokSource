package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api;

import X.C0GH9;
import X.C1GFP;
import X.C2321721Fnb;
import X.C2321751Fne;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.network.KmpNetworkManager;
import com.bytedance.kmp.network.NetError;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeManageDetailResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;

@DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1", f = "CommonSubscribeApi.kt", i = {}, l = {400, 419, 423}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1 $errorCallback;
    public final /* synthetic */ Map $header;
    public final /* synthetic */ Map $queries;
    public final /* synthetic */ Ref.ObjectRef $request;
    public final /* synthetic */ Function1 $successCallback;
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1(Map map, String str, Ref.ObjectRef objectRef, Map map2, Function1 function1, Function1 function12, Continuation continuation) {
        super(2, continuation);
        this.$queries = map;
        this.$url = str;
        this.$request = objectRef;
        this.$header = map2;
        this.$successCallback = function1;
        this.$errorCallback = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1(this.$queries, this.$url, this.$request, this.$header, this.$successCallback, this.$errorCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1$1", f = "CommonSubscribeApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Object $responseObj;
        public final /* synthetic */ Function1 $successCallback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1 function1, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$successCallback = function1;
            this.$responseObj = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$successCallback, this.$responseObj, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$successCallback.invoke(this.$responseObj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1$2", f = "CommonSubscribeApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Throwable $e;
        public final /* synthetic */ Function1 $errorCallback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Throwable th, Continuation continuation) {
            super(2, continuation);
            this.$errorCallback = function1;
            this.$e = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$errorCallback, this.$e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$errorCallback.invoke(this.$e);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [T, X.1Fnb] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String string;
        Object objDecodeFromString;
        String strLIZJ;
        Object objLIZ = obj;
        String str = "?";
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.km.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$errorCallback, th, null);
            this.label = 3;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    ResultKt.throwOnFailure(objLIZ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLIZ);
        } else {
            ResultKt.throwOnFailure(objLIZ);
            Map map = this.$queries;
            if (map != null && !map.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.$url);
                if (StringsKt__StringsKt.contains$default((CharSequence) this.$url, (CharSequence) "?", false, 2, (Object) null)) {
                    str = "&";
                }
                sb.append(str);
                Map map2 = this.$queries;
                ArrayList arrayList = new ArrayList(map2.size());
                for (Map.Entry entry : map2.entrySet()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) entry.getKey());
                    sb2.append('=');
                    sb2.append((String) entry.getValue());
                    arrayList.add(StringBuilderCache.release(sb2));
                }
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null));
                string = sb.toString();
            } else {
                string = this.$url;
            }
            Ref.ObjectRef objectRef = this.$request;
            Map mapEmptyMap = this.$header;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            objectRef.element = new C2321721Fnb(string, "GET", mapEmptyMap, null, new C0GH9());
            KmpNetworkManager kmpNetworkManager = KmpNetworkManager.LIZ;
            T t2 = this.$request.element;
            Intrinsics.checkNotNull(t2);
            this.label = 1;
            objLIZ = KmpNetworkManager.LIZ((C2321721Fnb) t2, this);
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C2321751Fne c2321751Fne = (C2321751Fne) objLIZ;
        NetError netError = c2321751Fne.LJI;
        if (netError == null) {
            if (SubscribeManageDetailResponse.class == C2321751Fne.class) {
                objDecodeFromString = (SubscribeManageDetailResponse) c2321751Fne;
            } else {
                C1GFP c1gfp = c2321751Fne.LJFF;
                if (c1gfp != null && (strLIZJ = c1gfp.LIZJ()) != 0) {
                    if (SubscribeManageDetailResponse.class == String.class) {
                        objDecodeFromString = (SubscribeManageDetailResponse) strLIZJ;
                    } else {
                        Json json = KmpNetworkManager.LIZJ;
                        json.getSerializersModule();
                        objDecodeFromString = json.decodeFromString(BuiltinSerializersKt.getNullable(SubscribeManageDetailResponse.Companion.serializer()), strLIZJ);
                    }
                } else {
                    objDecodeFromString = null;
                }
            }
            if (objDecodeFromString != null) {
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$successCallback, objDecodeFromString, null);
                this.label = 2;
                if (BuildersKt.withContext(main2, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            throw new Throwable("response cast to null");
        }
        throw netError;
    }
}
