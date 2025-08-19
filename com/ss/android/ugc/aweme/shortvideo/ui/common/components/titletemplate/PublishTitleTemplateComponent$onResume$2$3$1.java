package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate;

import X.C2317371Fga;
import com.bytedance.fastgjson.FastJSONObject;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent;
import java.util.Collection;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.Deferred;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$onResume$2$3$1", f = "PublishTitleTemplateComponent.kt", i = {}, l = {281}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PublishTitleTemplateComponent$onResume$2$3$1 extends SuspendLambda implements Function2<Sequence<? extends PublishTitleTemplateComponent.TplList>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Deferred<Map<String, Float>> $result;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PublishTitleTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PublishTitleTemplateComponent$onResume$2$3$1(PublishTitleTemplateComponent publishTitleTemplateComponent, Deferred<? extends Map<String, Float>> deferred, Continuation<? super PublishTitleTemplateComponent$onResume$2$3$1> continuation) {
        super(2, continuation);
        this.this$0 = publishTitleTemplateComponent;
        this.$result = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PublishTitleTemplateComponent$onResume$2$3$1 publishTitleTemplateComponent$onResume$2$3$1 = new PublishTitleTemplateComponent$onResume$2$3$1(this.this$0, this.$result, continuation);
        publishTitleTemplateComponent$onResume$2$3$1.L$0 = obj;
        return publishTitleTemplateComponent$onResume$2$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Sequence<? extends PublishTitleTemplateComponent.TplList> sequence, Continuation<? super Unit> continuation) {
        return invoke2((Sequence<PublishTitleTemplateComponent.TplList>) sequence, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Sequence<PublishTitleTemplateComponent.TplList> sequence, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequence, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        PublishTitleTemplateComponent.ClientData clientData = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Sequence sequence = (Sequence) this.L$0;
            PublishTitleTemplateComponent.ClientData clientData2 = this.this$0.g;
            if (clientData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientData");
                clientData2 = null;
            }
            clientData2.setTplList(SequencesKt___SequencesKt.toList(sequence));
            PublishTitleTemplateComponent publishTitleTemplateComponent = this.this$0;
            Gson gson = C2317371Fga.LIZIZ;
            PublishTitleTemplateComponent.ClientData clientData3 = publishTitleTemplateComponent.g;
            if (clientData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientData");
                clientData3 = null;
            }
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(gson, clientData3);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            publishTitleTemplateComponent.f = jSONObjectAnyToJSONObject;
            Deferred<Map<String, Float>> deferred = this.$result;
            this.label = 1;
            obj = deferred.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Map map = (Map) obj;
        if (map != null) {
            PublishTitleTemplateComponent.ClientData clientData4 = this.this$0.g;
            if (clientData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientData");
                clientData4 = null;
            }
            Collection<PublishTitleTemplateComponent.TplList> tplList = clientData4.getTplList();
            PublishTitleTemplateComponent publishTitleTemplateComponent2 = this.this$0;
            for (PublishTitleTemplateComponent.TplList tplList2 : tplList) {
                publishTitleTemplateComponent2.getClass();
                PublishTitleTemplateComponent.u0(tplList2, map);
            }
            PublishTitleTemplateComponent publishTitleTemplateComponent3 = this.this$0;
            Gson gson2 = C2317371Fga.LIZIZ;
            PublishTitleTemplateComponent.ClientData clientData5 = publishTitleTemplateComponent3.g;
            if (clientData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientData");
            } else {
                clientData = clientData5;
            }
            JSONObject jSONObjectAnyToJSONObject2 = FastJSONObject.anyToJSONObject(gson2, clientData);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject2, "anyToJSONObject(...)");
            publishTitleTemplateComponent3.f = jSONObjectAnyToJSONObject2;
        }
        return Unit.INSTANCE;
    }
}
