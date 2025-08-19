package com.bytedance.ies.popviewmanager;

import Y.ACListenerS57S1200000_6;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.PopViewManagerDelegate$showDismissCheckDialog$isShowDialog$2", f = "PopViewManagerDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class PopViewManagerDelegate$showDismissCheckDialog$isShowDialog$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $id;
    public final /* synthetic */ Set<String> $ignoreCheckSet;
    public final /* synthetic */ String $message;
    public final /* synthetic */ String $title;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopViewManagerDelegate$showDismissCheckDialog$isShowDialog$2(Context context, String str, String str2, String str3, Set<String> set, Continuation<? super PopViewManagerDelegate$showDismissCheckDialog$isShowDialog$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$title = str;
        this.$message = str2;
        this.$id = str3;
        this.$ignoreCheckSet = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopViewManagerDelegate$showDismissCheckDialog$isShowDialog$2(this.$context, this.$title, this.$message, this.$id, this.$ignoreCheckSet, continuation);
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
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(this.$context).setTitle(this.$title).setMessage(this.$message).setPositiveButton("确认", new DialogInterface.OnClickListener() { // from class: X.0E3x
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            }).setNegativeButton("不再提示", new ACListenerS57S1200000_6(this.$context, this.$id, this.$ignoreCheckSet, 2)));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
