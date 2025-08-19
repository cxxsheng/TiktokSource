package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.C1741070vIc;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl;
import com.ss.android.ugc.aweme.emoji.utils.EmojiKevaHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observePageEvent$1", f = "EmoticonPanelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class EmoticonPanelImpl$observePageEvent$1 extends SuspendLambda implements Function2<C1741070vIc, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EmoticonPanelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmoticonPanelImpl$observePageEvent$1(EmoticonPanelImpl emoticonPanelImpl, Continuation<? super EmoticonPanelImpl$observePageEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = emoticonPanelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmoticonPanelImpl$observePageEvent$1 emoticonPanelImpl$observePageEvent$1 = new EmoticonPanelImpl$observePageEvent$1(this.this$0, continuation);
        emoticonPanelImpl$observePageEvent$1.L$0 = obj;
        return emoticonPanelImpl$observePageEvent$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1741070vIc c1741070vIc, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1741070vIc, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final C1741070vIc c1741070vIc = (C1741070vIc) this.L$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pageSelectedEvent:");
            sb.append(c1741070vIc);
            IMLog.LIZIZ("EmoticonPanelImpl", StringBuilderCache.release(sb));
            if (c1741070vIc == null) {
                return Unit.INSTANCE;
            }
            if (this.this$0.LIZ.isIMScene()) {
                String str = EmoticonPanelImpl.LJIJI;
                String value = c1741070vIc.LIZ.LIZJ();
                Lazy lazy = EmojiKevaHelper.LIZ;
                Intrinsics.checkNotNullParameter(value, "value");
                EmojiKevaHelper.LIZIZ().storeString("last_landing_emoji_type_key", value);
                EmoticonPanelImpl.LJIJI = value;
            }
            this.this$0.LJII.LJIILLIIL = null;
            if (c1741070vIc.LIZJ.LIZ) {
                Handler mainThreadHandler = ThreadUtils.getMainThreadHandler();
                final EmoticonPanelImpl emoticonPanelImpl = this.this$0;
                AsyncStackHandler.postAtFrontOfQueue(mainThreadHandler, new Runnable() { // from class: X.0vIh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2;
                        EmoticonPanelImpl emoticonPanelImpl2 = emoticonPanelImpl;
                        C1741070vIc c1741070vIc2 = c1741070vIc;
                        AbsEmoticonPage<?> absEmoticonPage = c1741070vIc2.LIZ;
                        AbstractC1741400vJ9 abstractC1741400vJ9 = c1741070vIc2.LIZJ;
                        abstractC1741400vJ9.getClass();
                        if (abstractC1741400vJ9 instanceof C1741760vJj) {
                            str2 = ((C1741760vJj) abstractC1741400vJ9).LIZIZ;
                        } else {
                            str2 = null;
                        }
                        emoticonPanelImpl2.LJ(absEmoticonPage, abstractC1741400vJ9, str2);
                        if (C1740790vIA.LIZ()) {
                            C1740790vIA.LIZ.LIZJ = System.currentTimeMillis();
                        }
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
