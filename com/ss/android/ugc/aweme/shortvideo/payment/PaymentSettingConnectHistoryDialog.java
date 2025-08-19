package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C0TIK;
import X.C1323304zs;
import X.C1364405Fn;
import X.C1389190m94;
import X.C2317371Fga;
import X.C841190WsU;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.payment.view.PaymentSettingHistoryItemAdapter;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS173S0101000_29;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes24.dex */
public final class PaymentSettingConnectHistoryDialog extends DuxBasicPanelFragment {
    public static final C1364405Fn Companion = new Object() { // from class: X.05Fn
    };
    public final CoroutineScope _coroutineDefaultScope;
    public final CoroutineScope _coroutineMainScope;
    public final FragmentActivity fragmentActivity;
    public PaymentSettingHistoryItemAdapter mAdapter;
    public volatile String mCurrentRequestingCursor;
    public volatile String mCursor;
    public volatile boolean mHasMore;
    public final MutableLiveData<Set<String>> mSelectAidSet;
    public View paymentSettingHistoryAction;
    public ConstraintLayout paymentSettingHistoryBottomArea;
    public DuxButton paymentSettingHistoryBtnSubmit;
    public View paymentSettingHistoryError;
    public DuxTextView paymentSettingHistoryErrorMsg;
    public DuxTextView paymentSettingHistoryErrorTitle;
    public LinearLayout paymentSettingHistoryHintArea;
    public DuxTextView paymentSettingHistoryHintText;
    public RecyclerView paymentSettingHistoryItemList;
    public View paymentSettingHistoryRoot;
    public DuxTextView paymentSettingHistorySelectText;
    public final Lazy viewModel$delegate;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog", f = "PaymentSettingConnectHistoryDialog.kt", i = {0}, l = {289}, m = "getUserItemList", n = {"initAids"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$getUserItemList$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaymentSettingConnectHistoryDialog.this.getUserItemList(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog", f = "PaymentSettingConnectHistoryDialog.kt", i = {0, 0}, l = {265}, m = "loadAwemeData", n = {"this", "awemeList"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$loadAwemeData$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433781 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C2433781(Continuation<? super C2433781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaymentSettingConnectHistoryDialog.this.loadAwemeData(this);
        }
    }

    public final FragmentActivity getFragmentActivity() {
        return this.fragmentActivity;
    }

    private final C1389190m94 getViewModel() {
        return (C1389190m94) this.viewModel$delegate.getValue();
    }

    private final String getCurrentUid() {
        String uid;
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser == null || (uid = currentUser.getUid()) == null) {
            return "";
        }
        return uid;
    }

    public final void onConfirmClick() {
        getViewModel().B.setValue(this.mSelectAidSet.getValue());
        dismiss();
    }

    private final void initHistoryData() {
        Set<String> linkedHashSet;
        MutableLiveData<Set<String>> mutableLiveData;
        String currentUid = getCurrentUid();
        if (currentUid != null && currentUid.length() != 0 && 0 != 1) {
            this.mCursor = "";
            this.mSelectAidSet.setValue(new LinkedHashSet());
            Set<String> value = this.mSelectAidSet.getValue();
            if (value != null) {
                C1389190m94 viewModel = getViewModel();
                if (viewModel == null || (mutableLiveData = viewModel.B) == null || (linkedHashSet = mutableLiveData.getValue()) == null) {
                    linkedHashSet = new LinkedHashSet<>();
                }
                value.addAll(linkedHashSet);
            }
            BuildersKt__Builders_commonKt.launch$default(this._coroutineMainScope, null, null, new C2433771(null), 3, null);
            return;
        }
        showError(-1);
    }

    public final void log(String str) {
        ALog.i("PaymentSettingConnectHistoryDialog", str);
    }

    public final void showError(int i) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS173S0101000_29(this, i, 5));
    }

    public PaymentSettingConnectHistoryDialog(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.fragmentActivity = fragmentActivity;
        this.viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 407));
        this._coroutineMainScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        this._coroutineDefaultScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
        this.mCursor = "0";
        this.mSelectAidSet = new MutableLiveData<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUserItemList(kotlin.coroutines.Continuation<? super java.lang.String> r12) throws java.lang.NumberFormatException {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog.AnonymousClass1
            if (r0 == 0) goto L6b
            r3 = r12
            com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$getUserItemList$1 r3 = (com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog.AnonymousClass1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6b
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 1
            if (r0 == 0) goto L29
            if (r0 != r4) goto L71
            java.lang.Object r5 = r3.L$0
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            T r0 = r5.element
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI.LIZ
            r6 = 10
            java.lang.String r7 = r11.mCursor
            java.lang.String r0 = r11.getCurrentUid()
            long r8 = java.lang.Long.parseLong(r0)
            java.lang.String r0 = "cursor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI$getPaidUserItems$1 r5 = new com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI$getPaidUserItems$1
            r10 = 0
            r5.<init>(r6, r7, r8, r10)
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.flow(r5)
            com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI$getPaidUserItems$2 r0 = new com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI$getPaidUserItems$2
            r0.<init>(r10)
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.m3542catch(r1, r0)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            java.lang.String r0 = ""
            r5.element = r0
            com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$getUserItemList$2 r0 = new com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$getUserItemList$2
            r0.<init>()
            r3.L$0 = r5
            r3.label = r4
            java.lang.Object r0 = r1.collect(r0, r3)
            if (r0 != r2) goto L26
            return r2
        L6b:
            com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$getUserItemList$1 r3 = new com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$getUserItemList$1
            r3.<init>(r12)
            goto L12
        L71:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog.getUserItemList(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadAwemeData(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog.C2433781
            if (r0 == 0) goto L4c
            r6 = r8
            com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$loadAwemeData$1 r6 = (com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog.C2433781) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4c
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L2c
            if (r0 != r3) goto L52
            java.lang.Object r2 = r6.L$1
            java.lang.Object r0 = r6.L$0
            com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog r0 = (com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L29:
            r0.mCurrentRequestingCursor = r4
            return r2
        L2c:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$loadAwemeData$2 r0 = new com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$loadAwemeData$2
            r0.<init>(r2, r4)
            r6.L$0 = r7
            r6.L$1 = r2
            r6.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r0 != r5) goto L4a
            return r5
        L4a:
            r0 = r7
            goto L29
        L4c:
            com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$loadAwemeData$1 r6 = new com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$loadAwemeData$1
            r6.<init>(r8)
            goto L12
        L52:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog.loadAwemeData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$initHistoryData$1", f = "PaymentSettingConnectHistoryDialog.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$initHistoryData$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433771(Continuation<? super C2433771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentSettingConnectHistoryDialog.this.new C2433771(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog = PaymentSettingConnectHistoryDialog.this;
                paymentSettingConnectHistoryDialog.mAdapter = new PaymentSettingHistoryItemAdapter(paymentSettingConnectHistoryDialog.mSelectAidSet, new ALambdaS858S0100000_27(paymentSettingConnectHistoryDialog, 220));
                PaymentSettingHistoryItemAdapter paymentSettingHistoryItemAdapter = PaymentSettingConnectHistoryDialog.this.mAdapter;
                if (paymentSettingHistoryItemAdapter != null) {
                    paymentSettingHistoryItemAdapter.LLLLIL(CollectionsKt__CollectionsKt.emptyList(), true);
                }
                PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog2 = PaymentSettingConnectHistoryDialog.this;
                RecyclerView recyclerView = paymentSettingConnectHistoryDialog2.paymentSettingHistoryItemList;
                if (recyclerView != null) {
                    recyclerView.setLayoutManager(new LinearLayoutManager(paymentSettingConnectHistoryDialog2.requireContext(), 1, false));
                }
                RecyclerView recyclerView2 = PaymentSettingConnectHistoryDialog.this.paymentSettingHistoryItemList;
                if (recyclerView2 != null) {
                    recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05RS
                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                            Intrinsics.checkNotNullParameter(outRect, "outRect");
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(state, "state");
                            try {
                                if (parent.getChildAdapterPosition(view) > 0) {
                                    outRect.top = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.PaymentSettingConnectHistoryDialog$initHistoryData$1$2", "getItemOffsets", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog3 = PaymentSettingConnectHistoryDialog.this;
                RecyclerView recyclerView3 = paymentSettingConnectHistoryDialog3.paymentSettingHistoryItemList;
                if (recyclerView3 != null) {
                    recyclerView3.setAdapter(paymentSettingConnectHistoryDialog3.mAdapter);
                }
                PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog4 = PaymentSettingConnectHistoryDialog.this;
                this.label = 1;
                obj = paymentSettingConnectHistoryDialog4.loadAwemeData(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List<? extends Aweme> list = (List) obj;
            if (list.isEmpty()) {
                PaymentSettingConnectHistoryDialog.this.showError(-1);
                return Unit.INSTANCE;
            }
            PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog5 = PaymentSettingConnectHistoryDialog.this;
            PaymentSettingHistoryItemAdapter paymentSettingHistoryItemAdapter2 = paymentSettingConnectHistoryDialog5.mAdapter;
            if (paymentSettingHistoryItemAdapter2 != null) {
                paymentSettingHistoryItemAdapter2.LLLLIL(list, paymentSettingConnectHistoryDialog5.mHasMore);
            }
            LinearLayout linearLayout = PaymentSettingConnectHistoryDialog.this.paymentSettingHistoryHintArea;
            if (linearLayout != null) {
                com.ixigua.utility.UtilityKotlinExtentionsKt.setVisibilityVisible(linearLayout);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$loadAwemeData$2", f = "PaymentSettingConnectHistoryDialog.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$loadAwemeData$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes21.dex */
    public static final class C2433792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Aweme> $awemeList;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433792(List<Aweme> list, Continuation<? super C2433792> continuation) {
            super(2, continuation);
            this.$awemeList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentSettingConnectHistoryDialog.this.new C2433792(this.$awemeList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws NumberFormatException {
            List<Aweme> listEmptyList;
            String strRelease;
            BatchDetailList batchDetailListQueryBatchAweme;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog = PaymentSettingConnectHistoryDialog.this;
                paymentSettingConnectHistoryDialog.mCurrentRequestingCursor = paymentSettingConnectHistoryDialog.mCursor;
                PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog2 = PaymentSettingConnectHistoryDialog.this;
                this.label = 1;
                obj = paymentSettingConnectHistoryDialog2.getUserItemList(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            if (str.length() != 0) {
                z = false;
            }
            if (z) {
                PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog3 = PaymentSettingConnectHistoryDialog.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPaidUserItems load Aweme for ");
                sb.append(str);
                sb.append(" error: empty queryAwmeIds 1");
                paymentSettingConnectHistoryDialog3.log(StringBuilderCache.release(sb));
                PaymentSettingConnectHistoryDialog.this.showError(-1);
                return Unit.INSTANCE;
            }
            Lazy lazy = PaymentSettingAPI.LIZ;
            try {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, '[', false, 2, (Object) null)) {
                    strRelease = str;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(str);
                    sb2.append(']');
                    strRelease = StringBuilderCache.release(sb2);
                }
                DetailFeedService detailFeedServiceLIZ = DetailFeedServiceImpl.LIZ();
                if (detailFeedServiceLIZ == null || (batchDetailListQueryBatchAweme = detailFeedServiceLIZ.queryBatchAweme(strRelease, "", "", "")) == null || (listEmptyList = batchDetailListQueryBatchAweme.getItems()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pay.PaymentSettingAPI", "loaw", "java/lang/Throwable", ProfileManager.VERSION);
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog4 = PaymentSettingConnectHistoryDialog.this;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getPaidUserItems load Aweme for ");
                sb3.append(str);
                sb3.append(" error: empty AwemeList 2");
                paymentSettingConnectHistoryDialog4.log(StringBuilderCache.release(sb3));
                PaymentSettingConnectHistoryDialog.this.showError(-1);
                return Unit.INSTANCE;
            }
            this.$awemeList.addAll(listEmptyList);
            return Unit.INSTANCE;
        }
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8h);
        this.paymentSettingHistoryRoot = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            LayoutParamsExtKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 545, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        this.paymentSettingHistoryAction = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s7_);
        this.paymentSettingHistoryHintArea = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8e);
        this.paymentSettingHistoryHintText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8f);
        LinearLayout linearLayout = this.paymentSettingHistoryHintArea;
        if (linearLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(linearLayout);
        }
        SpannableString spannableString = new SpannableString("请选择与 当前视频内容相关 的作品，否则可能挂载失败");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) "请选择与 当前视频内容相关 的作品，否则可能挂载失败", "当前视频内容相关", 0, false, 6, (Object) null);
        int i = iIndexOf$default + 8;
        if (iIndexOf$default != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), iIndexOf$default, i, 33);
        }
        DuxTextView duxTextView = this.paymentSettingHistoryHintText;
        if (duxTextView != null) {
            duxTextView.setText(spannableString);
        }
        this.paymentSettingHistoryItemList = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8g);
        this.paymentSettingHistoryBottomArea = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s7__res_0x7f0a7e3f);
        this.paymentSettingHistorySelectText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8i);
        this.mSelectAidSet.observe(this, new C1323304zs(new ALambdaS888S0100000_4(this, 692)));
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8j);
        this.paymentSettingHistoryBtnSubmit = duxButton;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 3936));
        }
        this.paymentSettingHistoryError = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8a);
        this.paymentSettingHistoryErrorTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8d);
        this.paymentSettingHistoryErrorMsg = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8b);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        float f = 593;
        setExpandedHeight(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        setCollapsedHeight(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        setMaxPanelHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setExpandable(false);
        setRemoveMinHeight(true);
        setFixedPanelHeight(true);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C841190WsU c841190WsU = new C841190WsU(contextRequireContext);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3937);
        DuxImageView duxImageView = c841190WsU.LJIIJ;
        if (duxImageView != null) {
            ViewExtensionsKt.expandTouchArea(duxImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        DuxImageView duxImageView2 = c841190WsU.LJIIJ;
        if (duxImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, aCListenerS40S0100000_2);
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_22 = new ACListenerS40S0100000_2(this, 3938);
        DuxImageView duxImageView3 = c841190WsU.LJIIIZ;
        if (duxImageView3 != null) {
            ViewExtensionsKt.expandTouchArea(duxImageView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        DuxImageView duxImageView4 = c841190WsU.LJIIIZ;
        if (duxImageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView4, aCListenerS40S0100000_22);
        }
        setPanelHeader(c841190WsU);
        return super.onCreateDialog(bundle);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mCurrentRequestingCursor = null;
        initView(view);
        initHistoryData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2784, viewGroup, false);
    }
}
