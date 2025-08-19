package com.ss.android.ugc.aweme.social;

import X.C0TYL;
import X.C757540Tgr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$parseChallenge$2", f = "InfiniComposerConfigParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class InfiniComposerConfigParser$parseChallenge$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public int label;
    public final /* synthetic */ InfiniComposerConfigParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniComposerConfigParser$parseChallenge$2(InfiniComposerConfigParser infiniComposerConfigParser, CreationData creationData, Continuation<? super InfiniComposerConfigParser$parseChallenge$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniComposerConfigParser;
        this.$creationData = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniComposerConfigParser$parseChallenge$2(this.this$0, this.$creationData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PublishComposer publish = this.this$0.LIZIZ.getPublish();
            if (publish != null) {
                ComposerExt.LIZ(publish, this.$creationData, AFLambdaS425S0000000_12.get$arr$(28));
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = this.$creationData.getPublishModel().getText();
            ArrayList arrayList = new ArrayList();
            for (AVChallenge aVChallenge : this.$creationData.getEditChallengeModel().getChallengeList()) {
                C757540Tgr c757540TgrLIZ = C0TYL.LIZ((String) objectRef.element, aVChallenge.getChallengeName());
                if (objectRef.element == 0) {
                    objectRef.element = "";
                }
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setType(1);
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                textExtraStruct.setStart(((String) t2).length());
                T t3 = objectRef.element;
                Intrinsics.checkNotNull(t3);
                textExtraStruct.setEnd(((String) t3).length() + aVChallenge.getChallengeName().length() + 1);
                textExtraStruct.setHashTagName(aVChallenge.getChallengeName());
                arrayList.add(textExtraStruct);
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) objectRef.element);
                sb.append(c757540TgrLIZ.LIZJ);
                objectRef.element = StringBuilderCache.release(sb);
            }
            this.$creationData.getPublishModel().setText((String) objectRef.element);
            this.$creationData.getPublishModel().setTextExtra(arrayList);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
