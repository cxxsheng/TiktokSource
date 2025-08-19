package com.ss.android.ugc.aweme.watchlater.fragment;

import X.C2199921Awd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterStruct;
import com.ss.android.ugc.aweme.watchlater.service.IWatchLaterNetApiService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment$requestRemoveVideo$1$watchLaterResp$1", f = "BaseListFragment.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BaseListFragment$requestRemoveVideo$1$watchLaterResp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WatchLaterStruct>, Object> {
    public final /* synthetic */ List<String> $invalidAidList;
    public final /* synthetic */ List<Aweme> $list;
    public final /* synthetic */ int $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseListFragment$requestRemoveVideo$1$watchLaterResp$1(int i, List<? extends Aweme> list, List<String> list2, Continuation<? super BaseListFragment$requestRemoveVideo$1$watchLaterResp$1> continuation) {
        super(2, continuation);
        this.$type = i;
        this.$list = list;
        this.$invalidAidList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseListFragment$requestRemoveVideo$1$watchLaterResp$1(this.$type, this.$list, this.$invalidAidList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WatchLaterStruct> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                IWatchLaterNetApiService iWatchLaterNetApiServiceLIZLLL = C2199921Awd.LIZIZ.LIZLLL();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i2 = this.$type;
                List<Aweme> list = this.$list;
                ?? EmptyList = this.$invalidAidList;
                linkedHashMap.put("remove_type", Boxing.boxInt(i2));
                if (i2 != 0) {
                    if (i2 == 2) {
                        if (list != null) {
                            EmptyList = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String aid = ((Aweme) it.next()).getAid();
                                if (aid != null) {
                                    EmptyList.add(aid);
                                }
                            }
                        } else if (EmptyList == 0) {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        linkedHashMap.put("exempt_item_ids", EmptyList);
                    }
                } else {
                    if (list != null) {
                        EmptyList = new ArrayList();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            String aid2 = ((Aweme) it2.next()).getAid();
                            if (aid2 != null) {
                                EmptyList.add(aid2);
                            }
                        }
                    } else if (EmptyList == 0) {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    linkedHashMap.put("remove_item_ids", EmptyList);
                }
                this.label = 1;
                obj = iWatchLaterNetApiServiceLIZLLL.LJ(linkedHashMap, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (WatchLaterStruct) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.fra.BaseListFragment$requestRemoveVideo$1$watchLaterResp$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
