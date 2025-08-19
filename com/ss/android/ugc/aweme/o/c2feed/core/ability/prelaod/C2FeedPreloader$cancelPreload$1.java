package com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod;

import X.C13KQ;
import X.C13S7;
import X.InterfaceC942300aWH;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader$cancelPreload$1", f = "C2FeedPreloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class C2FeedPreloader$cancelPreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2FeedPreloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2FeedPreloader$cancelPreload$1(C2FeedPreloader c2FeedPreloader, Continuation<? super C2FeedPreloader$cancelPreload$1> continuation) {
        super(2, continuation);
        this.this$0 = c2FeedPreloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2FeedPreloader$cancelPreload$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Aweme aweme;
        Aweme awemeLJFF;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList((Collection) this.this$0.LJ.getValue());
            ((Collection) this.this$0.LJ.getValue()).clear();
            this.this$0.getClass();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C13KQ c13kq = (C13KQ) it.next();
                if (c13kq != null && (awemeLJFF = c13kq.LJFF()) != null) {
                    C13S7.LJ(awemeLJFF);
                }
            }
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList((Collection) this.this$0.LIZLLL.getValue());
            ((Collection) this.this$0.LIZLLL.getValue()).clear();
            this.this$0.getClass();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC942300aWH interfaceC942300aWH = (InterfaceC942300aWH) it2.next();
                if (interfaceC942300aWH != null && (aweme = interfaceC942300aWH.getAweme()) != null) {
                    C13S7.LJ(aweme);
                }
            }
            arrayList2.clear();
            C2FeedPreloader c2FeedPreloader = this.this$0;
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            c2FeedPreloader.LJFF(listEmptyList);
            c2FeedPreloader.LJ(listEmptyList);
            if (IPadUIService.LIZ.getInstance().LJI().LIZ()) {
                ((Collection) this.this$0.LJFF.getValue()).clear();
                ((Collection) this.this$0.LJI.getValue()).clear();
                ((Map) this.this$0.LJII.getValue()).clear();
                ((Map) this.this$0.LJIIIIZZ.getValue()).clear();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
