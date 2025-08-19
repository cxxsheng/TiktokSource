package com.ss.android.ugc.aweme.tools.external.parse;

import X.C0VSS;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.parse.ComposerDownloadHelper$handleUnLoginInMain$1", f = "ComposerDownloadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ComposerDownloadHelper$handleUnLoginInMain$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ComposerDownloadHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerDownloadHelper$handleUnLoginInMain$1(ComposerDownloadHelper composerDownloadHelper, Continuation<? super ComposerDownloadHelper$handleUnLoginInMain$1> continuation) {
        super(2, continuation);
        this.this$0 = composerDownloadHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerDownloadHelper$handleUnLoginInMain$1(this.this$0, continuation);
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
            String string = this.this$0.LIZJ().getString(R.string.__res_0x7f116b69);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Activity activityLIZJ = this.this$0.LIZJ();
            this.this$0.getClass();
            this.this$0.getClass();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            Bundle bundle = c0vss.LIZ;
            final ComposerDownloadHelper composerDownloadHelper = this.this$0;
            AccountProxyService.showLogin(activityLIZJ, "publish_video", "schema", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0l60
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    composerDownloadHelper.LIZ();
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    composerDownloadHelper.LIZLLL().downloadFailed("login cancel");
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
