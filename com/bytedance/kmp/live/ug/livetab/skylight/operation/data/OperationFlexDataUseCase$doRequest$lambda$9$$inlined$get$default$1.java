package com.bytedance.kmp.live.ug.livetab.skylight.operation.data;

import X.C0GH9;
import X.C1GFP;
import X.C2321721Fnb;
import X.C2321751Fne;
import com.bytedance.kmp.live.bean.feed.FeedExtra;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.live_tab.landing.LiveTabOperationLandingResponse;
import com.bytedance.kmp.network.KmpNetworkManager;
import com.bytedance.kmp.network.NetError;
import com.bytedance.memoryx.StringBuilderCache;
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
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;

@DebugMetadata(c = "com.bytedance.kmp.network.KmpNetworkManager$get$2", f = "KmpNetworkManager.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class OperationFlexDataUseCase$doRequest$lambda$9$$inlined$get$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveTabOperationLandingResponse<FeedItem, FeedExtra>>, Object> {
    public final /* synthetic */ Map $header;
    public final /* synthetic */ Map $queries;
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationFlexDataUseCase$doRequest$lambda$9$$inlined$get$default$1(Map map, String str, Map map2, Continuation continuation) {
        super(2, continuation);
        this.$queries = map;
        this.$url = str;
        this.$header = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OperationFlexDataUseCase$doRequest$lambda$9$$inlined$get$default$1(this.$queries, this.$url, this.$header, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveTabOperationLandingResponse<FeedItem, FeedExtra>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        String strLIZJ;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objLIZ);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZ);
            Map map = this.$queries;
            if (map != null && !map.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.$url);
                String str = "?";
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
            Map mapEmptyMap = this.$header;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C2321721Fnb c2321721Fnb = new C2321721Fnb(string, "GET", mapEmptyMap, null, new C0GH9());
            KmpNetworkManager kmpNetworkManager = KmpNetworkManager.LIZ;
            this.label = 1;
            objLIZ = KmpNetworkManager.LIZ(c2321721Fnb, this);
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C2321751Fne c2321751Fne = (C2321751Fne) objLIZ;
        NetError netError = c2321751Fne.LJI;
        if (netError == null) {
            if (LiveTabOperationLandingResponse.class == C2321751Fne.class) {
                return c2321751Fne;
            }
            C1GFP c1gfp = c2321751Fne.LJFF;
            if (c1gfp == null || (strLIZJ = c1gfp.LIZJ()) == null) {
                return null;
            }
            if (LiveTabOperationLandingResponse.class != String.class) {
                Json json = KmpNetworkManager.LIZJ;
                json.getSerializersModule();
                return json.decodeFromString(BuiltinSerializersKt.getNullable(LiveTabOperationLandingResponse.Companion.serializer(FeedItem.Companion.serializer(), FeedExtra.Companion.serializer())), strLIZJ);
            }
            return strLIZJ;
        }
        throw netError;
    }
}
