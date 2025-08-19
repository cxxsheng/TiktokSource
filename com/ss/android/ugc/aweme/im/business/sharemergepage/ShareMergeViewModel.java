package com.ss.android.ugc.aweme.im.business.sharemergepage;

import X.C02AA;
import X.C1730050v0q;
import X.C20433614qh;
import X.InterfaceC1703210uJY;
import X.InterfaceC20383014iX;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes29.dex */
public final class ShareMergeViewModel extends ViewModel implements InterfaceC20383014iX {
    public static final /* synthetic */ int k = 0;
    public Message f;
    public ShareMergeContent g;
    public volatile boolean i;
    public final MutableLiveData<List<Message>> a = new MutableLiveData<>();
    public final MutableLiveData<Message> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public boolean d = true;
    public boolean e = true;
    public int h = -1;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 724));

    public final void loadMore() {
        if (!this.d || this.i) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        String mergeShareCardConId;
        super.onCleared();
        InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
        Message message = this.f;
        if (message == null || (mergeShareCardConId = MsgExtKt.getMergeShareCardConId(message)) == null) {
            mergeShareCardConId = "";
        }
        interfaceC1703210uJYLIZ.getClass();
        C20433614qh.LJIJ().a3(mergeShareCardConId, this);
    }

    @Override // X.InterfaceC20383014iX
    public final void updateMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS559S0200000_34(this, msg, 65));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeViewModel$loadMore$1", f = "ShareMergeViewModel.kt", i = {0}, l = {79}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
    /* renamed from: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeViewModel$loadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public Object L$1;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShareMergeViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ShareMergeViewModel shareMergeViewModel;
            ShareMergeContent shareMergeContent;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z2 = true;
            try {
                if (i != 0) {
                    if (i == 1) {
                        shareMergeContent = (ShareMergeContent) this.L$1;
                        shareMergeViewModel = (ShareMergeViewModel) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    shareMergeViewModel = ShareMergeViewModel.this;
                    shareMergeContent = shareMergeViewModel.g;
                    if (shareMergeContent != null) {
                        if (shareMergeViewModel.j.getValue() == null) {
                            return Unit.INSTANCE;
                        }
                        if (shareMergeViewModel.i) {
                            return Unit.INSTANCE;
                        }
                        shareMergeViewModel.i = true;
                        int i2 = shareMergeViewModel.h + 1;
                        shareMergeViewModel.c.postValue("loading");
                        List<ShareMergeItem> listLIZ = C02AA.LIZ(i2, i2 + 15, shareMergeContent.getMsgids());
                        ShareMergeDataManager shareMergeDataManager = (ShareMergeDataManager) shareMergeViewModel.j.getValue();
                        Intrinsics.checkNotNull(shareMergeDataManager);
                        this.L$0 = shareMergeViewModel;
                        this.L$1 = shareMergeContent;
                        this.label = 1;
                        obj = shareMergeDataManager.LJIIIIZZ(i2, listLIZ, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                List<Message> list = (List) obj;
                if (shareMergeViewModel.e) {
                    if (list != null && !list.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    shareMergeViewModel.e = z;
                }
                int size = shareMergeViewModel.h + list.size();
                shareMergeViewModel.h = size;
                if (size >= shareMergeContent.getMsgids().size() - 1) {
                    z2 = false;
                }
                shareMergeViewModel.d = z2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadmore from ");
                sb.append(shareMergeViewModel.h - list.size());
                sb.append(" to ");
                sb.append(shareMergeViewModel.h);
                sb.append(" hasmore:");
                sb.append(shareMergeViewModel.d);
                IMLog.i(StringBuilderCache.release(sb));
                shareMergeViewModel.a.postValue(list);
                shareMergeViewModel.c.postValue("loading_finish");
                shareMergeViewModel.i = false;
                return Unit.INSTANCE;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.sharemergepage.ShareMergeViewModel$loadMore$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                shareMergeViewModel.i = false;
                shareMergeViewModel.c.postValue("error");
                return Unit.INSTANCE;
            }
        }
    }
}
