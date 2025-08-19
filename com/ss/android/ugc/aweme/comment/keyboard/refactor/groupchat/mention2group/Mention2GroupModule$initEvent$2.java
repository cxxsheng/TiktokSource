package com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group;

import X.AbstractC1049740dJZ;
import X.C1049750dJa;
import X.C1049760dJb;
import X.C1053070dOw;
import X.C1063100df7;
import X.C1063160dfD;
import X.C1063180dfF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.api.exp.IMComment2GroupCloseChatroomOpenKeyboard;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupModule$initEvent$2", f = "Mention2GroupModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class Mention2GroupModule$initEvent$2 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1063100df7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mention2GroupModule$initEvent$2(C1063100df7 c1063100df7, Continuation<? super Mention2GroupModule$initEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = c1063100df7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Mention2GroupModule$initEvent$2 mention2GroupModule$initEvent$2 = new Mention2GroupModule$initEvent$2(this.this$0, continuation);
        mention2GroupModule$initEvent$2.L$0 = obj;
        return mention2GroupModule$initEvent$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1063160dfD c1063160dfD = (C1063160dfD) this.L$0;
            if (c1063160dfD != null) {
                obj2 = c1063160dfD.LIZ;
            } else {
                obj2 = null;
            }
            if (Intrinsics.areEqual(obj2, C1049760dJb.LIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("zyh comment Mention2GroupModule InputPageEvent.UpdateView enter_from:");
                sb.append(this.this$0.e.q);
                C1053070dOw.LIZIZ(StringBuilderCache.release(sb)).LIZLLL();
                this.this$0.q = false;
                if (((Boolean) IMComment2GroupCloseChatroomOpenKeyboard.LIZ.getValue()).booleanValue()) {
                    EventBusWrapper.register(this.this$0);
                }
                Mention2GroupViewModel.ol1((Mention2GroupViewModel) this.this$0.a, "update_scene_update_view", null, null, null, 14);
            } else if (Intrinsics.areEqual(obj2, C1049750dJa.LIZ)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("zyh comment Mention2GroupModule InputPageEvent.OnInputHide enter_from:");
                sb2.append(this.this$0.e.q);
                C1053070dOw.LIZIZ(StringBuilderCache.release(sb2)).LIZLLL();
                Mention2GroupViewModel mention2GroupViewModel = (Mention2GroupViewModel) this.this$0.a;
                Job job = mention2GroupViewModel.k;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                mention2GroupViewModel.k = null;
                if (!Intrinsics.areEqual(this.this$0.p, "none")) {
                    C1063100df7 c1063100df7 = this.this$0;
                    if (!c1063100df7.q) {
                        c1063100df7.q = true;
                        String str = c1063100df7.e.q;
                        String buttonType = c1063100df7.p;
                        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                        C1063180dfF.LIZ("mention_to_group_panel", str, "show", buttonType);
                    }
                }
                if (((Boolean) IMComment2GroupCloseChatroomOpenKeyboard.LIZ.getValue()).booleanValue()) {
                    EventBusWrapper.unregister(this.this$0);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
