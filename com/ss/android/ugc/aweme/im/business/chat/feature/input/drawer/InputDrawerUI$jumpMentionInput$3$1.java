package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI$jumpMentionInput$3$1", f = "InputDrawerUI.kt", i = {0, 0, 0}, l = {1662, 1681}, m = "invokeSuspend", n = {"placeholderIndex", "part", "index$iv"}, s = {"L$0", "L$6", "I$0"})
/* loaded from: classes29.dex */
public final class InputDrawerUI$jumpMentionInput$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMUser> $imUserList;
    public final /* synthetic */ List<String> $parts;
    public final /* synthetic */ String $placeHolder;
    public final /* synthetic */ boolean $requestFocus;
    public final /* synthetic */ String $source;
    public final /* synthetic */ Map<Integer, String> $uidIndexMap;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public final /* synthetic */ InputDrawerUI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InputDrawerUI$jumpMentionInput$3$1(InputDrawerUI inputDrawerUI, List<String> list, boolean z, String str, String str2, Map<Integer, String> map, List<? extends IMUser> list2, Continuation<? super InputDrawerUI$jumpMentionInput$3$1> continuation) {
        super(2, continuation);
        this.this$0 = inputDrawerUI;
        this.$parts = list;
        this.$requestFocus = z;
        this.$source = str;
        this.$placeHolder = str2;
        this.$uidIndexMap = map;
        this.$imUserList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InputDrawerUI$jumpMentionInput$3$1(this.this$0, this.$parts, this.$requestFocus, this.$source, this.$placeHolder, this.$uidIndexMap, this.$imUserList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005d -> B:25:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0077 -> B:25:0x0099). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI$jumpMentionInput$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
