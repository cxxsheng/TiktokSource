package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C1735640v9r;
import X.C1735670v9u;
import X.C1789570wYq;
import X.InterfaceC1735590v9m;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.AutoEmojiDatabase;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager$Companion$recordClick$1", f = "AutoEmojiCacheManager.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class AutoEmojiCacheManager$Companion$recordClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $keyword;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEmojiCacheManager$Companion$recordClick$1(String str, Continuation<? super AutoEmojiCacheManager$Companion$recordClick$1> continuation) {
        super(2, continuation);
        this.$keyword = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoEmojiCacheManager$Companion$recordClick$1(this.$keyword, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AutoEmojiDatabase autoEmojiDatabaseLIZIZ;
        boolean z;
        C1735670v9u c1735670v9u;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        try {
            autoEmojiDatabaseLIZIZ = C1789570wYq.LIZ.LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut20.AutoEmojiCacheManager$Companion$recordClick$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZLLL("AutoEmojiCache", "recordClick error,", e);
        }
        if (autoEmojiDatabaseLIZIZ == null) {
            return Unit.INSTANCE;
        }
        IMLog.LIZIZ("AutoEmojiCache", "recordClick");
        InterfaceC1735590v9m interfaceC1735590v9mLIZLLL = autoEmojiDatabaseLIZIZ.LIZLLL();
        List<C1735670v9u> listLIZJ = interfaceC1735590v9mLIZLLL.LIZJ(this.$keyword);
        int iIntValue = 0;
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            c1735670v9u = listLIZJ.get(0);
            IMLog.LIZIZ("AutoEmojiCache", "recordClick,have record");
        } else {
            c1735670v9u = null;
        }
        if (c1735670v9u == null) {
            c1735670v9u = new C1735670v9u();
            String str = this.$keyword;
            c1735670v9u.LIZIZ = Boxing.boxInt(0);
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1735670v9u.LIZ = str;
        }
        Integer num = c1735670v9u.LIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        }
        c1735670v9u.LIZIZ = Boxing.boxInt(iIntValue + 1);
        boolean z2 = AutoEmojiCacheManager.LIZIZ;
        c1735670v9u.LIZJ = Boxing.boxLong(C1735640v9r.LIZIZ());
        interfaceC1735590v9mLIZLLL.LJI(c1735670v9u);
        return Unit.INSTANCE;
    }
}
