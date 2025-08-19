package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C848220X9d;
import X.InterfaceC21314718Ms;
import android.app.Activity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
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
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuArchiveVideoUtil$showArchivePopup$2", f = "DanmakuArchiveVideoUtil.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuArchiveVideoUtil$showArchivePopup$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ boolean $isLandscape;
    public Object L$0;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuArchiveVideoUtil$showArchivePopup$2(Activity activity, boolean z, Continuation<? super DanmakuArchiveVideoUtil$showArchivePopup$2> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$isLandscape = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuArchiveVideoUtil$showArchivePopup$2(this.$activity, this.$isLandscape, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
            Activity activity = this.$activity;
            boolean z = this.$isLandscape;
            this.L$0 = activity;
            this.Z$0 = z;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            Keva keva = C848220X9d.LIZ;
            keva.storeInt("key_show_count", keva.getInt("key_show_count", 0) + 1);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.18fT
            });
            builder.setAutoSwitchDayNight(false);
            if (z) {
                str = "存档一下再看？也可点击右上角...把视频加入「稍后再看」";
            } else if (PadLongPressSpeedExperiment.LIZ().LIZ()) {
                str = "存档再看？点击更多按钮加入「稍后再看」吧";
            } else {
                str = "存档再看？长按视频加入「稍后再看」吧";
            }
            builder.setLeftTitle(str);
            builder.setRightTextAttrs(AFLambdaS378S0000000_20.get$arr$(124));
            builder.setRightAction(new ALambdaS904S0100000_20(booleanRef, 157));
            builder.setOutsideTouchable(true);
            builder.setUseDefaultAnchorView(!z);
            builder.setUseButtonStyleAtEnd(true);
            builder.setEnableAutoDismiss(true);
            builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.0Xaz
                @Override // X.InterfaceC21314718Ms
                public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                    C1460505gu.LIZ(duxPopupNotice, hideReason);
                }

                @Override // X.InterfaceC21314718Ms
                public final void LIZ(DuxPopupNotice obj2, DuxPopupNotice.HideReason reason) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Boolean boolValueOf = Boolean.valueOf(booleanRef.element);
                    Result.m1866constructorimpl(boolValueOf);
                    cancellableContinuation.resumeWith(boolValueOf);
                }
            });
            DuxPopupNotice duxPopupNoticeBuild = builder.build();
            duxPopupNoticeBuild.show();
            cancellableContinuationImpl.invokeOnCancellation(new ALambdaS904S0100000_20(duxPopupNoticeBuild, 156));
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
