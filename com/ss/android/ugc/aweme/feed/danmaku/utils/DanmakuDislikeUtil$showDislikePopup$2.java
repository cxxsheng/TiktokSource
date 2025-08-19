package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.InterfaceC21314718Ms;
import android.app.Activity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuDislikeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuDislikeUtil$showDislikePopup$2", f = "DanmakuDislikeUtil.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuDislikeUtil$showDislikePopup$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DanmakuDislikeUtil.DislikeResult>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ boolean $isLandscape;
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuDislikeUtil$showDislikePopup$2(Aweme aweme, Activity activity, boolean z, Continuation<? super DanmakuDislikeUtil$showDislikePopup$2> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$activity = activity;
        this.$isLandscape = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuDislikeUtil$showDislikePopup$2(this.$aweme, this.$activity, this.$isLandscape, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DanmakuDislikeUtil.DislikeResult> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.bytedance.dux.popupNotice.DuxPopupNotice] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, com.bytedance.dux.popupNotice.DuxPopupNotice] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        Keva keva;
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Aweme aweme = this.$aweme;
            Activity activity = this.$activity;
            boolean z = this.$isLandscape;
            this.L$0 = aweme;
            this.L$1 = activity;
            this.Z$0 = z;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            DanmakuDislikeUtil.LIZLLL++;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid, DanmakuDislikeUtil.LIZJ)) {
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                DanmakuDislikeUtil.LIZJ = aid2;
                DanmakuDislikeUtil.LIZLLL = 1;
            }
            if (DanmakuDislikeUtil.LIZLLL == 3 && (i = (keva = DanmakuDislikeUtil.LIZIZ).getInt("show_jump_notice", 0)) < 3) {
                DanmakuDislikeUtil.LIZ.getClass();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.19DL
                });
                builder.setAutoSwitchDayNight(false);
                builder.setLeftIconAttrs(AFLambdaS356S0000000_4.get$arr$(288));
                builder.setOutsideTouchable(true);
                builder.setUseDefaultAnchorView(!z);
                builder.setLeftTitle("不喜欢此类弹幕？可以去屏蔽关键词");
                builder.setRightTitle("去屏蔽");
                builder.setRightTextAttrs(new ALambdaS904S0100000_20(builder, 159));
                builder.setRightIconAttrs(new ALambdaS904S0100000_20(builder, BalanceExecutionNormalLow.ID));
                builder.setCloseLastNotice(true);
                builder.setRightAction(new ALambdaS897S0100000_13(booleanRef, 155));
                builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.0Xax
                    @Override // X.InterfaceC21314718Ms
                    public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                        C1460505gu.LIZ(duxPopupNotice, hideReason);
                    }

                    @Override // X.InterfaceC21314718Ms
                    public final void LIZ(DuxPopupNotice obj2, DuxPopupNotice.HideReason reason) {
                        Intrinsics.checkNotNullParameter(obj2, "obj");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        if (booleanRef.element) {
                            CancellableContinuation<DanmakuDislikeUtil.DislikeResult> cancellableContinuation = cancellableContinuationImpl;
                            DanmakuDislikeUtil.DislikeResult dislikeResult = DanmakuDislikeUtil.DislikeResult.GO_BLOCKING_WORDS;
                            Result.m1866constructorimpl(dislikeResult);
                            cancellableContinuation.resumeWith(dislikeResult);
                            return;
                        }
                        CancellableContinuation<DanmakuDislikeUtil.DislikeResult> cancellableContinuation2 = cancellableContinuationImpl;
                        DanmakuDislikeUtil.DislikeResult dislikeResult2 = DanmakuDislikeUtil.DislikeResult.NOP;
                        Result.m1866constructorimpl(dislikeResult2);
                        cancellableContinuation2.resumeWith(dislikeResult2);
                    }
                });
                ?? Build = builder.build();
                objectRef.element = Build;
                Build.show();
                cancellableContinuationImpl.invokeOnCancellation(new ALambdaS904S0100000_20(objectRef, (Ref.ObjectRef<DuxPopupNotice>) 161));
                keva.storeInt("show_jump_notice", i + 1);
            } else {
                DanmakuDislikeUtil.LIZ.getClass();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                DuxPopupNotice.Companion companion2 = DuxPopupNotice.Companion;
                DuxPopupNotice.Builder builder2 = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.19DM
                });
                builder2.setAutoSwitchDayNight(false);
                builder2.setLeftTitle("该弹幕已隐藏");
                builder2.setLeftIcon(R.drawable.__res_0x7f082ef6);
                builder2.setOutsideTouchable(true);
                builder2.setLeftTextAttrs(new ALambdaS493S0200000_20(booleanRef2, (Ref.BooleanRef) objectRef2, (Ref.ObjectRef<DuxPopupNotice>) 46));
                builder2.setUseDefaultAnchorView(!z);
                builder2.setCloseLastNotice(true);
                builder2.setRightIconAttrs(new ALambdaS886S0100000_2(objectRef2, (Ref.ObjectRef<CompositeDisposable>) 218));
                builder2.setEnableAutoDismiss(true);
                builder2.setHideCallback(new InterfaceC21314718Ms() { // from class: X.0Xaw
                    @Override // X.InterfaceC21314718Ms
                    public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                        C1460505gu.LIZ(duxPopupNotice, hideReason);
                    }

                    @Override // X.InterfaceC21314718Ms
                    public final void LIZ(DuxPopupNotice obj2, DuxPopupNotice.HideReason reason) {
                        Intrinsics.checkNotNullParameter(obj2, "obj");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        if (booleanRef2.element) {
                            CancellableContinuation<DanmakuDislikeUtil.DislikeResult> cancellableContinuation = cancellableContinuationImpl;
                            DanmakuDislikeUtil.DislikeResult dislikeResult = DanmakuDislikeUtil.DislikeResult.REVOKE;
                            Result.m1866constructorimpl(dislikeResult);
                            cancellableContinuation.resumeWith(dislikeResult);
                            return;
                        }
                        CancellableContinuation<DanmakuDislikeUtil.DislikeResult> cancellableContinuation2 = cancellableContinuationImpl;
                        DanmakuDislikeUtil.DislikeResult dislikeResult2 = DanmakuDislikeUtil.DislikeResult.NOP;
                        Result.m1866constructorimpl(dislikeResult2);
                        cancellableContinuation2.resumeWith(dislikeResult2);
                    }
                });
                ?? Build2 = builder2.build();
                objectRef2.element = Build2;
                Build2.show();
                cancellableContinuationImpl.invokeOnCancellation(new ALambdaS904S0100000_20(objectRef2, (Ref.ObjectRef<DuxPopupNotice>) 158));
            }
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
