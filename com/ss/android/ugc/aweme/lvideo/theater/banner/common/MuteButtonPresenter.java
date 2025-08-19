package com.ss.android.ugc.aweme.lvideo.theater.banner.common;

import X.C09DR;
import X.C19405010pB;
import X.InterfaceC1684230tow;
import Y.ACListenerS42S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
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
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class MuteButtonPresenter extends OBasePlayerPresenter {
    public final Fragment b;
    public final LVTPlayerViewModel c;
    public Job d;

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.a = null;
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        getQuery().clickListener(new ACListenerS42S0100000_4(this, 410));
        this.d = CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(this.c.a, new AnonymousClass2(null)), LifecycleOwnerKt.getLifecycleScope(this.b));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.banner.common.MuteButtonPresenter$onBind$2", f = "MuteButtonPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.banner.common.MuteButtonPresenter$onBind$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = MuteButtonPresenter.this.new AnonymousClass2(continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C09DR player;
            C09DR player2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.Z$0) {
                    Query queryFind = MuteButtonPresenter.this.getQuery().find(R.id.p_p_res_0x7f0a6c25);
                    queryFind.image(R.drawable.__res_0x7f082edb);
                    C19405010pB.LIZ(queryFind, "取消静音");
                    InterfaceC1684230tow interfaceC1684230tow = MuteButtonPresenter.this.a;
                    if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
                        player2.mute();
                    }
                } else {
                    Query queryFind2 = MuteButtonPresenter.this.getQuery().find(R.id.p_p_res_0x7f0a6c25);
                    queryFind2.image(R.drawable.__res_0x7f082ee2);
                    C19405010pB.LIZ(queryFind2, "静音");
                    InterfaceC1684230tow interfaceC1684230tow2 = MuteButtonPresenter.this.a;
                    if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
                        player.unMute();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public MuteButtonPresenter(Fragment fragment, LVTPlayerViewModel playerVM) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        this.b = fragment;
        this.c = playerVM;
    }
}
