package com.ss.android.ugc.aweme.im.group.impl.business.collect.view;

import X.C0LVG;
import X.C393520FOh;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.api.ICollectMedialApi;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatFileListFragment$getFileList$1", f = "ChatFileListFragment.kt", i = {}, l = {ReportExperiment.MASK_REPORT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChatFileListFragment$getFileList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ChatFileListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatFileListFragment$getFileList$1(ChatFileListFragment chatFileListFragment, Continuation<? super ChatFileListFragment$getFileList$1> continuation) {
        super(2, continuation);
        this.this$0 = chatFileListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatFileListFragment$getFileList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatFileListFragment$getFileList$1$1", f = "ChatFileListFragment.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatFileListFragment$getFileList$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0LVG>, Object> {
        public int label;
        public final /* synthetic */ ChatFileListFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ChatFileListFragment chatFileListFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chatFileListFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0LVG> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int statusCode;
            Object objCreateFailure;
            long j;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    ChatFileListFragment chatFileListFragment = this.this$0;
                    ICollectMedialApi.LIZ.getClass();
                    ICollectMedialApi value = ICollectMedialApi.Companion.LIZIZ.getValue();
                    String str = chatFileListFragment.g;
                    if (str != null) {
                        j = Long.parseLong(str);
                    } else {
                        j = 0;
                    }
                    long j2 = chatFileListFragment.j;
                    this.label = 1;
                    obj = value.getCollectFileList(j, j2, 20L, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return (C0LVG) obj;
            } catch (CancellationException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.col.v.ChatFileListFragment$getFileList$1$1", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.SHARED_ALBUM, " catch CancellationException", e);
                throw e;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.col.v.ChatFileListFragment$getFileList$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof NetworkNotAvailabeException) {
                    statusCode = -998;
                } else {
                    statusCode = ObjectExtKt.getStatusCode(-999, th);
                }
                try {
                    Object objNewInstance = C0LVG.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    C393520FOh c393520FOh = (C393520FOh) objNewInstance;
                    c393520FOh.LIZJ = th;
                    c393520FOh.LIZJ(statusCode);
                    objCreateFailure = (C393520FOh) objNewInstance;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.col.v.ChatFileListFragment$getFileList$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    return null;
                }
                return objCreateFailure;
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String strLIZIZ;
        Integer numBoxInt;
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C393520FOh c393520FOh = (C393520FOh) obj;
        ChatFileListFragment chatFileListFragment = this.this$0;
        if (c393520FOh != null && c393520FOh.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C0LVG c0lvg = (C0LVG) c393520FOh;
            DmtStatusView dmtStatusView = chatFileListFragment.e;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
            chatFileListFragment.h = false;
            chatFileListFragment.k = c0lvg.LJFF();
            chatFileListFragment.j = c0lvg.LJI();
            List<FileContent> listLJ = c0lvg.LJ();
            if (listLJ != null && !listLJ.isEmpty()) {
                Collection collection = chatFileListFragment.f.mItems;
                if (collection != null && !collection.isEmpty()) {
                    List<T> list = chatFileListFragment.f.mItems;
                    List<FileContent> listLJ2 = c0lvg.LJ();
                    if (listLJ2 == null) {
                        listLJ2 = new ArrayList<>();
                    }
                    list.addAll(listLJ2);
                    chatFileListFragment.f.LLLLZI(list);
                } else {
                    chatFileListFragment.f.setData(c0lvg.LJ());
                }
                if (chatFileListFragment.k) {
                    chatFileListFragment.f.resetLoadMoreState();
                } else {
                    chatFileListFragment.f.LLLLJI();
                }
            } else {
                Collection collection2 = chatFileListFragment.f.mItems;
                if (collection2 != null && !collection2.isEmpty()) {
                    chatFileListFragment.f.LLLLJI();
                } else {
                    DmtStatusView dmtStatusView2 = chatFileListFragment.e;
                    if (dmtStatusView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    } else {
                        dmtStatusView2.showEmpty();
                    }
                }
            }
        }
        ChatFileListFragment chatFileListFragment2 = this.this$0;
        if (c393520FOh == null || !c393520FOh.LIZLLL()) {
            chatFileListFragment2.h = false;
            DmtStatusView dmtStatusView3 = chatFileListFragment2.e;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView3 = null;
            }
            dmtStatusView3.reset();
            if (chatFileListFragment2.j <= 0) {
                chatFileListFragment2.f.LLLLJI();
                DmtStatusView dmtStatusView4 = chatFileListFragment2.e;
                if (dmtStatusView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    dmtStatusView4.showEmpty();
                }
            }
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_COLLECT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collect file list getList error msg: ");
            if (c393520FOh != null) {
                strLIZIZ = c393520FOh.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb.append(strLIZIZ);
            sb.append(" code: ");
            if (c393520FOh != null) {
                numBoxInt = Boxing.boxInt(c393520FOh.LIZ());
            } else {
                numBoxInt = null;
            }
            sb.append(numBoxInt);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }
}
