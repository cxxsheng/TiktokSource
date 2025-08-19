package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate;

import X.C2317371Fga;
import com.bytedance.fastgjson.FastJSONObject;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent;
import java.util.Collection;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$onResume$2$3$2", f = "PublishTitleTemplateComponent.kt", i = {0}, l = {296}, m = "invokeSuspend", n = {"scanResult"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PublishTitleTemplateComponent$onResume$2$3$2 extends SuspendLambda implements Function2<Map<String, ? extends Float>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Deferred<Sequence<PublishTitleTemplateComponent.TplList>> $template;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PublishTitleTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PublishTitleTemplateComponent$onResume$2$3$2(PublishTitleTemplateComponent publishTitleTemplateComponent, Deferred<? extends Sequence<PublishTitleTemplateComponent.TplList>> deferred, Continuation<? super PublishTitleTemplateComponent$onResume$2$3$2> continuation) {
        super(2, continuation);
        this.this$0 = publishTitleTemplateComponent;
        this.$template = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PublishTitleTemplateComponent$onResume$2$3$2 publishTitleTemplateComponent$onResume$2$3$2 = new PublishTitleTemplateComponent$onResume$2$3$2(this.this$0, this.$template, continuation);
        publishTitleTemplateComponent$onResume$2$3$2.L$0 = obj;
        return publishTitleTemplateComponent$onResume$2$3$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends Float> map, Continuation<? super Unit> continuation) {
        return invoke2((Map<String, Float>) map, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Map<String, Float> map, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(map, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        PublishTitleTemplateComponent.ClientData clientData = null;
        if (i != 0) {
            if (i == 1) {
                map = (Map) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            map = (Map) this.L$0;
            if (map != null) {
                PublishTitleTemplateComponent.ClientData clientData2 = this.this$0.g;
                if (clientData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clientData");
                    clientData2 = null;
                }
                Collection<PublishTitleTemplateComponent.TplList> tplList = clientData2.getTplList();
                PublishTitleTemplateComponent publishTitleTemplateComponent = this.this$0;
                for (PublishTitleTemplateComponent.TplList tplList2 : tplList) {
                    publishTitleTemplateComponent.getClass();
                    PublishTitleTemplateComponent.u0(tplList2, map);
                }
                PublishTitleTemplateComponent publishTitleTemplateComponent2 = this.this$0;
                Gson gson = C2317371Fga.LIZIZ;
                PublishTitleTemplateComponent.ClientData clientData3 = publishTitleTemplateComponent2.g;
                if (clientData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clientData");
                    clientData3 = null;
                }
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(gson, clientData3);
                Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
                publishTitleTemplateComponent2.f = jSONObjectAnyToJSONObject;
            }
            Deferred<Sequence<PublishTitleTemplateComponent.TplList>> deferred = this.$template;
            this.L$0 = map;
            this.label = 1;
            obj = deferred.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<PublishTitleTemplateComponent.TplList> list = SequencesKt___SequencesKt.toList((Sequence) obj);
        if (map != null) {
            PublishTitleTemplateComponent publishTitleTemplateComponent3 = this.this$0;
            for (PublishTitleTemplateComponent.TplList tplList3 : list) {
                publishTitleTemplateComponent3.getClass();
                PublishTitleTemplateComponent.u0(tplList3, map);
            }
        }
        PublishTitleTemplateComponent.ClientData clientData4 = this.this$0.g;
        if (clientData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clientData");
            clientData4 = null;
        }
        clientData4.setTplList(list);
        PublishTitleTemplateComponent publishTitleTemplateComponent4 = this.this$0;
        Gson gson2 = C2317371Fga.LIZIZ;
        PublishTitleTemplateComponent.ClientData clientData5 = publishTitleTemplateComponent4.g;
        if (clientData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clientData");
        } else {
            clientData = clientData5;
        }
        JSONObject jSONObjectAnyToJSONObject2 = FastJSONObject.anyToJSONObject(gson2, clientData);
        Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject2, "anyToJSONObject(...)");
        publishTitleTemplateComponent4.f = jSONObjectAnyToJSONObject2;
        return Unit.INSTANCE;
    }
}
