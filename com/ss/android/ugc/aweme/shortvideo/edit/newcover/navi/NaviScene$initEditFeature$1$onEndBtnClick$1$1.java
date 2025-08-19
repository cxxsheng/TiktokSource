package com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$initEditFeature$1$onEndBtnClick$1$1", f = "NaviScene.kt", i = {}, l = {718, 725}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class NaviScene$initEditFeature$1$onEndBtnClick$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $code;
    public final /* synthetic */ NleCoverEditExportModel $nleCoverEditExportModel;
    public final /* synthetic */ View $view;
    public int label;
    public final /* synthetic */ NaviScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NaviScene$initEditFeature$1$onEndBtnClick$1$1(NaviScene naviScene, NleCoverEditExportModel nleCoverEditExportModel, Integer num, View view, Continuation<? super NaviScene$initEditFeature$1$onEndBtnClick$1$1> continuation) {
        super(2, continuation);
        this.this$0 = naviScene;
        this.$nleCoverEditExportModel = nleCoverEditExportModel;
        this.$code = num;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NaviScene$initEditFeature$1$onEndBtnClick$1$1(this.this$0, this.$nleCoverEditExportModel, this.$code, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$initEditFeature$1$onEndBtnClick$1$1$1", f = "NaviScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$initEditFeature$1$onEndBtnClick$1$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $view;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$view, continuation);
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
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1186a5, this.$view.getContext());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            NaviScene naviScene = this.this$0;
            NleCoverEditExportModel nleCoverEditExportModel = this.$nleCoverEditExportModel;
            this.label = 1;
            naviScene.getClass();
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new NaviScene$updateDiagnoseCoverOptimization$2(naviScene, nleCoverEditExportModel, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.LLLIIIIL(this.$nleCoverEditExportModel);
            this.this$0.LLJLIL(false, null);
            this.this$0.LLLIZZ(this.$nleCoverEditExportModel, this.$code);
            this.this$0.LLJJL();
        } else {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
