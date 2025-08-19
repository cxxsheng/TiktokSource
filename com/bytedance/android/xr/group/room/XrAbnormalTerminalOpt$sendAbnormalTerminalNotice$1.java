package com.bytedance.android.xr.group.room;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.group.room.XrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1", f = "XrAbnormalTerminalOpt.kt", i = {0, 0, 0}, l = {389}, m = "invokeSuspend", n = {"conversation", "extraMap", "realContent"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes31.dex */
public final class XrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $endReason;
    public final /* synthetic */ XrRoomInfo $roomInfo;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ XrAbnormalTerminalOpt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1(XrRoomInfo xrRoomInfo, XrAbnormalTerminalOpt xrAbnormalTerminalOpt, String str, Context context, Continuation<? super XrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1> continuation) {
        super(2, continuation);
        this.$roomInfo = xrRoomInfo;
        this.this$0 = xrAbnormalTerminalOpt;
        this.$endReason = str;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1 xrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1 = new XrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1(this.$roomInfo, this.this$0, this.$endReason, this.$context, continuation);
        xrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1.L$0 = obj;
        return xrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x012e, code lost:
    
        if (r1.equals("375") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0137, code lost:
    
        if (r1.equals("313") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0140, code lost:
    
        if (r1.equals("305") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0149, code lost:
    
        if (r1.equals("304") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0152, code lost:
    
        if (r1.equals("302") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x015b, code lost:
    
        if (r1.equals(com.bytedance.forest.chain.fetchers.GeckoXAdapter.INVALID_BUCKET_ID) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0164, code lost:
    
        if (r1.equals("371") != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0166, code lost:
    
        r1 = new java.util.ArrayList();
        r12 = r14.this$0;
        r10 = r14.$context;
        r2 = r11.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11b9bf);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "getString(...)");
        r1.add(new com.ss.android.ugc.aweme.im.sdk.chat.model.TextNoticePiece(r2, true));
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0182, code lost:
    
        if (r13 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0184, code lost:
    
        r12.getClass();
        r1.add(com.bytedance.android.xr.group.room.XrAbnormalTerminalOpt.LIZLLL(r10, r4));
        r1 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c7 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.XrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
