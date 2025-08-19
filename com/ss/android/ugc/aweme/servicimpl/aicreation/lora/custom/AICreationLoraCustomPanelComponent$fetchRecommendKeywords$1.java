package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom;

import X.C0GE0;
import X.C1G59;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordPage;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordResponse;
import com.ss.android.ugc.aweme.property.AICreationLoraShowRecommendKeywordsByGender;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONArray;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent$fetchRecommendKeywords$1", f = "AICreationLoraCustomPanelComponent.kt", i = {0}, l = {247, 260}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class AICreationLoraCustomPanelComponent$fetchRecommendKeywords$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public long J$0;
    public int label;
    public final /* synthetic */ AICreationLoraCustomPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraCustomPanelComponent$fetchRecommendKeywords$1(AICreationLoraCustomPanelComponent aICreationLoraCustomPanelComponent, Continuation<? super AICreationLoraCustomPanelComponent$fetchRecommendKeywords$1> continuation) {
        super(2, continuation);
        this.this$0 = aICreationLoraCustomPanelComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraCustomPanelComponent$fetchRecommendKeywords$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent$fetchRecommendKeywords$1$2", f = "AICreationLoraCustomPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent$fetchRecommendKeywords$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<List<String>> $recommendKeywords;
        public final /* synthetic */ List<List<String>> $recommendKeywordsFemale;
        public final /* synthetic */ List<List<String>> $recommendKeywordsMale;
        public final /* synthetic */ long $startTime;
        public int label;
        public final /* synthetic */ AICreationLoraCustomPanelComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(long j, List<? extends List<String>> list, List<? extends List<String>> list2, List<? extends List<String>> list3, AICreationLoraCustomPanelComponent aICreationLoraCustomPanelComponent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$startTime = j;
            this.$recommendKeywords = list;
            this.$recommendKeywordsFemale = list2;
            this.$recommendKeywordsMale = list3;
            this.this$0 = aICreationLoraCustomPanelComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$startTime, this.$recommendKeywords, this.$recommendKeywordsFemale, this.$recommendKeywordsMale, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<List<String>> list;
            List<List<String>> list2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
                if (AICreationLoraShowRecommendKeywordsByGender.LIZ()) {
                    List<List<String>> list3 = this.$recommendKeywords;
                    if (list3 != null && !list3.isEmpty() && (list = this.$recommendKeywordsFemale) != null && !list.isEmpty() && (list2 = this.$recommendKeywordsMale) != null && !list2.isEmpty()) {
                        this.this$0.setState(new ALambdaS232S0300000_9(this.$recommendKeywords, this.$recommendKeywordsMale, this.$recommendKeywordsFemale, (List<? extends List<String>>) 33));
                        AIGCMobUtils.LJL(jCurrentTimeMillis, true);
                    } else {
                        AIGCMobUtils.LJL(jCurrentTimeMillis, false);
                    }
                } else {
                    List<List<String>> list4 = this.$recommendKeywords;
                    if (list4 != null && !list4.isEmpty()) {
                        this.this$0.setState(new ALambdaS893S0100000_9((List) this.$recommendKeywords, 385));
                        AIGCMobUtils.LJL(jCurrentTimeMillis, true);
                    } else {
                        AIGCMobUtils.LJL(jCurrentTimeMillis, false);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        ArrayList arrayList;
        Pair pair;
        List<AiLoraRecommendKeywordPage> ugcRecommendKeywordImpl;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            obj = AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZ.LJFF(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AiLoraRecommendKeywordResponse aiLoraRecommendKeywordResponse = (AiLoraRecommendKeywordResponse) obj;
        String ugcRecommendKeywordGenderImpl = null;
        if (aiLoraRecommendKeywordResponse != null && (ugcRecommendKeywordImpl = aiLoraRecommendKeywordResponse.getUgcRecommendKeywordImpl()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ugcRecommendKeywordImpl, 10));
            Iterator<T> it = ugcRecommendKeywordImpl.iterator();
            while (it.hasNext()) {
                List<String> onePageKeywordListImpl = ((AiLoraRecommendKeywordPage) it.next()).getOnePageKeywordListImpl();
                if (onePageKeywordListImpl == null) {
                    onePageKeywordListImpl = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.add(onePageKeywordListImpl);
            }
        } else {
            arrayList = null;
        }
        if (AICreationLoraShowRecommendKeywordsByGender.LIZ()) {
            if (aiLoraRecommendKeywordResponse != null) {
                ugcRecommendKeywordGenderImpl = aiLoraRecommendKeywordResponse.getUgcRecommendKeywordGenderImpl();
            }
            if (ugcRecommendKeywordGenderImpl != null) {
                this.this$0.getClass();
                try {
                    JSONObject jSONObject = new JSONObject(ugcRecommendKeywordGenderImpl);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("male");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    List listX0 = AICreationLoraCustomPanelComponent.x0(jSONArrayOptJSONArray);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("female");
                    if (jSONArrayOptJSONArray2 == null) {
                        jSONArrayOptJSONArray2 = new JSONArray();
                    }
                    pair = new Pair(listX0, AICreationLoraCustomPanelComponent.x0(jSONArrayOptJSONArray2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.cus2.aic9", "parseUgcRecommendKeywordGender", "java/lang/Exception", ProfileManager.VERSION);
                    C0GE0 c0ge0 = C0GE0.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse ugc_recommend_keyword_gender failed ");
                    sb.append(e.getMessage());
                    C1G59.LJII(c0ge0, "AICreationCustomLoraPanelComponent", StringBuilderCache.release(sb));
                    pair = new Pair(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                }
            } else {
                pair = TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
            }
        } else {
            pair = TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        List list = (List) pair.getFirst();
        List list2 = (List) pair.getSecond();
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(jCurrentTimeMillis, arrayList, list2, list, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
