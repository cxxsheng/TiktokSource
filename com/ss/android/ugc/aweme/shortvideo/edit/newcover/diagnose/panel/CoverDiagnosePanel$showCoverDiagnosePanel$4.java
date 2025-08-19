package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel;

import X.C617950O5m;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel$showCoverDiagnosePanel$4", f = "CoverDiagnosePanel.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoverDiagnosePanel$showCoverDiagnosePanel$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ DuxBasicPanel $diagnosePanel;
    public final /* synthetic */ boolean $isFromBottomBar;
    public final /* synthetic */ Long $itemId;
    public final /* synthetic */ Function0<Unit> $onDialogShowed;
    public final /* synthetic */ Ref.ObjectRef<Integer> $type;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverDiagnosePanel$showCoverDiagnosePanel$4(Aweme aweme, boolean z, Context context, Ref.ObjectRef<Integer> objectRef, DuxBasicPanel duxBasicPanel, Function0<Unit> function0, Long l, Continuation<? super CoverDiagnosePanel$showCoverDiagnosePanel$4> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$isFromBottomBar = z;
        this.$context = context;
        this.$type = objectRef;
        this.$diagnosePanel = duxBasicPanel;
        this.$onDialogShowed = function0;
        this.$itemId = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoverDiagnosePanel$showCoverDiagnosePanel$4(this.$aweme, this.$isFromBottomBar, this.$context, this.$type, this.$diagnosePanel, this.$onDialogShowed, this.$itemId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel$showCoverDiagnosePanel$4$1", f = "CoverDiagnosePanel.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel$showCoverDiagnosePanel$4$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        public final /* synthetic */ Long $itemId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Long l, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$itemId = l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$itemId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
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
                Long l = this.$itemId;
                if (l == null) {
                    return null;
                }
                long jLongValue = l.longValue();
                GenerateCoverDiagnoseWithHelper generateCoverDiagnoseWithHelper = CoverDiagnosePanel.LIZJ;
                this.label = 1;
                obj = generateCoverDiagnoseWithHelper.LIZIZ(jLongValue, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C617950O5m c617950O5m = (C617950O5m) obj;
            if (c617950O5m == null) {
                return null;
            }
            return c617950O5m.LJII();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<Integer> objectRef;
        AwemeStatus status;
        EditAwemeBarInfo editAwemeBarInfo;
        AwemeStatus status2;
        EditAwemeBarInfo editAwemeBarInfo2;
        T t2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Aweme aweme = this.$aweme;
            boolean z = false;
            if (aweme != null && (status2 = aweme.getStatus()) != null && (editAwemeBarInfo2 = status2.awemeEditInfo) != null && editAwemeBarInfo2.buttonStatus == 0) {
                z = true;
            }
            String str = null;
            if (!z && this.$isFromBottomBar) {
                Aweme aweme2 = this.$aweme;
                if (aweme2 != null && (status = aweme2.getStatus()) != null && (editAwemeBarInfo = status.awemeEditInfo) != null) {
                    str = editAwemeBarInfo.buttonToast;
                }
                Context context = this.$context;
                if (str == null) {
                    str = "暂时无法修改";
                }
                CreativeStyleToastFactory.LIZJ(context, str);
                return Unit.INSTANCE;
            }
            objectRef = this.$type;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$itemId, null);
            this.L$0 = objectRef;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
            t2 = objWithContext;
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objectRef.element = t2;
        Integer num = this.$type.element;
        if (num != null && num.intValue() == 0 && this.$isFromBottomBar) {
            CreativeStyleToastFactory.LIZJ(this.$context, "封面已提交，正在审核中");
            return Unit.INSTANCE;
        }
        if (this.$type.element == null && this.$isFromBottomBar) {
            CreativeStyleToastFactory.LIZJ(this.$context, "加载失败，请重试");
            return Unit.INSTANCE;
        }
        if (!((FragmentActivity) this.$context).getSupportFragmentManager().isStateSaved()) {
            this.$diagnosePanel.show(((FragmentActivity) this.$context).getSupportFragmentManager(), "CoverDiagnosePanel");
            DuxBasicPanel duxBasicPanel = CoverDiagnosePanel.LIZ;
            this.$onDialogShowed.invoke();
        }
        return Unit.INSTANCE;
    }
}
