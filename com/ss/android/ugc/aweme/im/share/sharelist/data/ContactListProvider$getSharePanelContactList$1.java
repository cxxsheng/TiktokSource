package com.ss.android.ugc.aweme.im.share.sharelist.data;

import X.C0FQH;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger;
import com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.ContactListProvider$getSharePanelContactList$1", f = "ContactListProvider.kt", i = {0, 0}, l = {21}, m = "invokeSuspend", n = {"monitor", "parser"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class ContactListProvider$getSharePanelContactList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<List<? extends IMContact>, Unit> $resultCallback;
    public final /* synthetic */ String $scene;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactListProvider$getSharePanelContactList$1(String str, Function1<? super List<? extends IMContact>, Unit> function1, Continuation<? super ContactListProvider$getSharePanelContactList$1> continuation) {
        super(2, continuation);
        this.$scene = str;
        this.$resultCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactListProvider$getSharePanelContactList$1(this.$scene, this.$resultCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0FQH c0fqh;
        ShareContactStrategyParser shareContactStrategyParser;
        IImShareService shareService;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                shareContactStrategyParser = (ShareContactStrategyParser) this.L$1;
                c0fqh = (C0FQH) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            c0fqh = new C0FQH(this.$scene);
            c0fqh.LIZJ = System.currentTimeMillis();
            IIMInternalService iIMInternalService = IMInternalProxy.get();
            if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
                shareService.LJLIIIL();
            }
            shareContactStrategyParser = new ShareContactStrategyParser(this.$scene, 0, 6);
            this.L$0 = c0fqh;
            this.L$1 = shareContactStrategyParser;
            this.label = 1;
            obj = shareContactStrategyParser.LIZ(null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Map<String, String> map = shareContactStrategyParser.LIZJ;
        c0fqh.getClass();
        Intrinsics.checkNotNullParameter(map, "map");
        c0fqh.LJ.putAll(map);
        c0fqh.LIZLLL = System.currentTimeMillis();
        ThreadExtensionKt.LIZ(new ALambdaS282S0300000_8(c0fqh, (C0FQH) obj, (List<? extends IMContact>) this.$resultCallback, (Function1<? super List<? extends IMContact>, Unit>) 36));
        ShareContactRequestTrigger.LIZJ(ShareContactRequestTrigger.TriggerSource.ShareAction);
        return Unit.INSTANCE;
    }
}
