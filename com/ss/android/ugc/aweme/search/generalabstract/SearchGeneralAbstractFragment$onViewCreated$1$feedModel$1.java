package com.ss.android.ugc.aweme.search.generalabstract;

import X.C1193060h2j;
import X.C898510Z6o;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.chapter.VideoChapterOpenPanelAnchoringVideoItemExperiment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractFragment$onViewCreated$1$feedModel$1", f = "SearchGeneralAbstractFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class SearchGeneralAbstractFragment$onViewCreated$1$feedModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C898510Z6o>, Object> {
    public final /* synthetic */ String $generalAbstract;
    public int label;
    public final /* synthetic */ SearchGeneralAbstractFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchGeneralAbstractFragment$onViewCreated$1$feedModel$1(String str, SearchGeneralAbstractFragment searchGeneralAbstractFragment, Continuation<? super SearchGeneralAbstractFragment$onViewCreated$1$feedModel$1> continuation) {
        super(2, continuation);
        this.$generalAbstract = str;
        this.this$0 = searchGeneralAbstractFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchGeneralAbstractFragment$onViewCreated$1$feedModel$1(this.$generalAbstract, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C898510Z6o> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        LinkedTreeMap linkedTreeMap;
        Object obj2;
        String string;
        Object obj3;
        String string2;
        JSONObject jSONObjectOptJSONObject;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FeedModel feedModel = (FeedModel) GsonUtil.fromJson(this.$generalAbstract, C898510Z6o.class);
            SearchGeneralAbstractFragment searchGeneralAbstractFragment = this.this$0;
            Intrinsics.checkNotNull(feedModel);
            searchGeneralAbstractFragment.getClass();
            if (((Boolean) VideoChapterOpenPanelAnchoringVideoItemExperiment.LIZ.getValue()).booleanValue()) {
                ((ArrayList) searchGeneralAbstractFragment.C).clear();
                if (feedModel != null && (businessData = feedModel.getBusinessData()) != null) {
                    Iterator<BusinessDataItem> it = businessData.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        BusinessDataItem next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Object data = next.getData();
                        if ((data instanceof LinkedTreeMap) && (linkedTreeMap = (LinkedTreeMap) data) != null && (obj2 = linkedTreeMap.get("card_type_name")) != null && (string = obj2.toString()) != null && ((Intrinsics.areEqual(string, "general_video_chapters") || Intrinsics.areEqual(string, "general_video_notes")) && (obj3 = linkedTreeMap.get("raw_data")) != null && (string2 = obj3.toString()) != null && (jSONObjectOptJSONObject = new JSONObject(string2).optJSONObject("chapters")) != null)) {
                            int iOptInt = jSONObjectOptJSONObject.optInt("end_time");
                            int iOptInt2 = jSONObjectOptJSONObject.optInt("timestamp");
                            C1193060h2j c1193060h2j = new C1193060h2j();
                            c1193060h2j.LIZIZ = iOptInt2;
                            c1193060h2j.LIZJ = iOptInt;
                            c1193060h2j.LIZ = i;
                            ((ArrayList) searchGeneralAbstractFragment.C).add(c1193060h2j);
                        }
                        i = i2;
                    }
                }
            }
            return feedModel;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
