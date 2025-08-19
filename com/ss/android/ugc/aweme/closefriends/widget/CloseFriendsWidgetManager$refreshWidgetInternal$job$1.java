package com.ss.android.ugc.aweme.closefriends.widget;

import X.C0LWM;
import android.content.Context;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager$refreshWidgetInternal$job$1", f = "CloseFriendsWidgetManager.kt", i = {0, 1}, l = {221, 229, 237}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes19.dex */
public final class CloseFriendsWidgetManager$refreshWidgetInternal$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $consumeAbleForceToEmpty;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List<Integer> $forceUpdateToEmptyWidgets;
    public final /* synthetic */ String $methodTag;
    public final /* synthetic */ C0LWM $refreshWidgetContext;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseFriendsWidgetManager$refreshWidgetInternal$job$1(String str, boolean z, Context context, List<Integer> list, C0LWM c0lwm, Continuation<? super CloseFriendsWidgetManager$refreshWidgetInternal$job$1> continuation) {
        super(2, continuation);
        this.$methodTag = str;
        this.$consumeAbleForceToEmpty = z;
        this.$context = context;
        this.$forceUpdateToEmptyWidgets = list;
        this.$refreshWidgetContext = c0lwm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CloseFriendsWidgetManager$refreshWidgetInternal$job$1 closeFriendsWidgetManager$refreshWidgetInternal$job$1 = new CloseFriendsWidgetManager$refreshWidgetInternal$job$1(this.$methodTag, this.$consumeAbleForceToEmpty, this.$context, this.$forceUpdateToEmptyWidgets, this.$refreshWidgetContext, continuation);
        closeFriendsWidgetManager$refreshWidgetInternal$job$1.L$0 = obj;
        return closeFriendsWidgetManager$refreshWidgetInternal$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b4 A[Catch: Exception -> 0x0253, TryCatch #1 {Exception -> 0x0253, blocks: (B:29:0x012f, B:31:0x0135, B:33:0x0141, B:35:0x014d, B:41:0x015b, B:43:0x0161, B:45:0x0169, B:47:0x016f, B:48:0x0173, B:50:0x0185, B:52:0x018b, B:59:0x0199, B:61:0x019f, B:63:0x01a5, B:65:0x01ab, B:78:0x01d0, B:79:0x01d5, B:81:0x01f7, B:82:0x01f9, B:68:0x01b4, B:70:0x01b8, B:72:0x01c0, B:74:0x01c4, B:83:0x0202, B:84:0x021b, B:28:0x0123), top: B:123:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x028f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 813
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager$refreshWidgetInternal$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
