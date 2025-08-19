package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.C0FQF;
import X.C1840060xsH;
import X.C1840420xsr;
import X.InterfaceC1840840xtX;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelMuteGroupSortExp;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareIMContactConfigParser;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.LoadallType;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModel$load$1", f = "NewShareDataConfigModel.kt", i = {0}, l = {132, 137}, m = "invokeSuspend", n = {"monitor"}, s = {"L$0"})
/* loaded from: classes31.dex */
public final class NewShareDataConfigModel$load$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ C1840420xsr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewShareDataConfigModel$load$1(C1840420xsr c1840420xsr, Continuation<? super NewShareDataConfigModel$load$1> continuation) {
        super(2, continuation);
        this.this$0 = c1840420xsr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewShareDataConfigModel$load$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModel$load$1$1", f = "NewShareDataConfigModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModel$load$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C1840420xsr this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1840420xsr c1840420xsr, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c1840420xsr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                C1840420xsr c1840420xsr = this.this$0;
                c1840420xsr.l = false;
                if (c1840420xsr.LJI()) {
                    C1840420xsr c1840420xsr2 = this.this$0;
                    InterfaceC1840840xtX<IMContact> interfaceC1840840xtX = c1840420xsr2.a;
                    if (interfaceC1840840xtX != null) {
                        List<IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c1840420xsr2.i);
                        C1840420xsr c1840420xsr3 = this.this$0;
                        interfaceC1840840xtX.zi1(mutableList, c1840420xsr3.j, LoadallType.PAGE, c1840420xsr3.h.LJ);
                    }
                } else {
                    C1840420xsr c1840420xsr4 = this.this$0;
                    InterfaceC1840840xtX<IMContact> interfaceC1840840xtX2 = c1840420xsr4.a;
                    if (interfaceC1840840xtX2 != null) {
                        List<? extends IMContact> list = c1840420xsr4.i;
                        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.im.service.model.IMContact>");
                        interfaceC1840840xtX2.zi1(TypeIntrinsics.asMutableList(list), this.this$0.j, LoadallType.TOTAL, false);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0FQF c0fqf;
        String str;
        int i;
        ListParams listParams;
        C1840060xsH c1840060xsH;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0fqf = (C0FQF) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            IMContactSelectDataConfig iMContactSelectDataConfig = this.this$0.g;
            if (iMContactSelectDataConfig == null || (str = iMContactSelectDataConfig.LIZIZ) == null) {
                str = "";
            }
            c0fqf = new C0FQF("NewShareDataConfigModel", str);
            c0fqf.LIZ();
            if (this.this$0.LJI()) {
                ContactParams contactParams = this.this$0.e;
                if (contactParams != null && (listParams = contactParams.LJIIIZ) != null && (c1840060xsH = listParams.LJJIJIIJI) != null) {
                    i = c1840060xsH.LIZIZ;
                } else if (IMSharePanelMuteGroupSortExp.LIZIZ()) {
                    i = 30;
                } else {
                    i = 15;
                }
            } else {
                C1840420xsr c1840420xsr = this.this$0;
                c1840420xsr.h.LIZJ = new ALambdaS561S0200000_36(c1840420xsr, c0fqf, 143);
                i = 30000;
            }
            ShareIMContactConfigParser shareIMContactConfigParser = this.this$0.h;
            this.L$0 = c0fqf;
            this.label = 1;
            obj = shareIMContactConfigParser.LIZIZ(i, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<? extends List<IMContact>> list = (List) obj;
        C1840420xsr c1840420xsr2 = this.this$0;
        List<? extends IMContact> listFlatten = CollectionsKt__IterablesKt.flatten(list);
        c1840420xsr2.getClass();
        Intrinsics.checkNotNullParameter(listFlatten, "<set-?>");
        c1840420xsr2.i = listFlatten;
        this.this$0.LJFF(list);
        this.this$0.h.LIZ(c0fqf);
        c0fqf.LIZIZ(this.this$0.i.size());
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
        this.L$0 = null;
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
