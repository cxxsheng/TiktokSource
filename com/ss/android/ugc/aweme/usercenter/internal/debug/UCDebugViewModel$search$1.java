package com.ss.android.ugc.aweme.usercenter.internal.debug;

import X.AbstractC380560EpH;
import X.C381400Eqd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel$search$1", f = "UCDebugViewModel.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UCDebugViewModel$search$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $word;
    public int label;
    public final /* synthetic */ UCDebugViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCDebugViewModel$search$1(UCDebugViewModel uCDebugViewModel, String str, Continuation<? super UCDebugViewModel$search$1> continuation) {
        super(2, continuation);
        this.this$0 = uCDebugViewModel;
        this.$word = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UCDebugViewModel$search$1(this.this$0, this.$word, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AbstractC380560EpH abstractC380560EpH;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        UCDebugViewModel uCDebugViewModel = this.this$0;
        String word = this.$word;
        uCDebugViewModel.getClass();
        Intrinsics.checkNotNullParameter(word, "word");
        if (word.length() == 0) {
            uCDebugViewModel.a.postValue(CollectionsKt___CollectionsKt.toMutableList((Collection) uCDebugViewModel.Yk1()));
        } else {
            String upperCase = word.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            List<AbstractC380560EpH> listYk1 = uCDebugViewModel.Yk1();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listYk1) {
                AbstractC380560EpH abstractC380560EpH2 = (AbstractC380560EpH) obj2;
                if (abstractC380560EpH2 instanceof AbstractC380560EpH) {
                    abstractC380560EpH = abstractC380560EpH2;
                } else {
                    abstractC380560EpH = null;
                }
                if (abstractC380560EpH == null || !StringsKt__StringsKt.contains$default((CharSequence) abstractC380560EpH.getPrimaryKey(), (CharSequence) upperCase, false, 2, (Object) null)) {
                    if ((abstractC380560EpH2 instanceof C381400Eqd) && (str = ((C381400Eqd) abstractC380560EpH2).LJII) != null) {
                        String upperCase2 = str.toUpperCase();
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) upperCase2, (CharSequence) upperCase, false, 2, (Object) null)) {
                        }
                    }
                }
                arrayList.add(obj2);
            }
            uCDebugViewModel.a.postValue(arrayList);
        }
        return Unit.INSTANCE;
    }
}
