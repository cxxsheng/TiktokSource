package com.ss.android.ugc.aweme.feedliveshare.screen.fragment;

import X.AnonymousClass0945;
import X.C10L4;
import X.C2316708vi;
import X.InterfaceC23475091q;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsProfileAwemeListFragment$initViewModel$1$3", f = "FlsProfileAwemeListFragment.kt", i = {}, l = {292, 293, 304}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FlsProfileAwemeListFragment$initViewModel$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $albumId;
    public final /* synthetic */ Map<String, String> $trackerParams;
    public final /* synthetic */ InterfaceC23475091q $vm;
    public int label;
    public final /* synthetic */ C10L4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlsProfileAwemeListFragment$initViewModel$1$3(InterfaceC23475091q interfaceC23475091q, String str, C10L4 c10l4, Map<String, String> map, Continuation<? super FlsProfileAwemeListFragment$initViewModel$1$3> continuation) {
        super(2, continuation);
        this.$vm = interfaceC23475091q;
        this.$albumId = str;
        this.this$0 = c10l4;
        this.$trackerParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlsProfileAwemeListFragment$initViewModel$1$3(this.$vm, this.$albumId, this.this$0, this.$trackerParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsProfileAwemeListFragment$initViewModel$1$3$2", f = "FlsProfileAwemeListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsProfileAwemeListFragment$initViewModel$1$3$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C10L4 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C10L4 c10l4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = c10l4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                this.this$0.e.dismissAllowingStateLoss();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.this$0.getContext(), R.string.__res_0x7f116154, 0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsProfileAwemeListFragment$initViewModel$1$3$1", f = "FlsProfileAwemeListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsProfileAwemeListFragment$initViewModel$1$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ Map<String, String> $trackerParams;
        public int label;
        public final /* synthetic */ C10L4 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Aweme aweme, C10L4 c10l4, Map<String, String> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$aweme = aweme;
            this.this$0 = c10l4;
            this.$trackerParams = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$aweme, this.this$0, this.$trackerParams, continuation);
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
                Aweme aweme = this.$aweme;
                if (aweme == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.this$0.getContext(), R.string.__res_0x7f116154, 0));
                } else {
                    String aid = aweme.getAid();
                    Map<String, String> map = this.$trackerParams;
                    if (aid != null && map != null) {
                        C2316708vi.LIZ.put(aid, map);
                    }
                    String aid2 = this.$aweme.getAid();
                    if (aid2 != null) {
                        this.this$0.wV(this.$aweme, aid2);
                    }
                }
                this.this$0.e.dismissAllowingStateLoss();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.scr1.fra.FlsProfileAwemeListFragment$initViewModel$1$3", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 3;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            InterfaceC23475091q interfaceC23475091q = this.$vm;
            AnonymousClass0945 anonymousClass0945 = new AnonymousClass0945(this.$albumId, null, null, null, null, 1022);
            this.label = 1;
            obj = interfaceC23475091q.St(anonymousClass0945, 0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main2 = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((Aweme) obj, this.this$0, this.$trackerParams, null);
        this.label = 2;
        if (BuildersKt.withContext(main2, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
