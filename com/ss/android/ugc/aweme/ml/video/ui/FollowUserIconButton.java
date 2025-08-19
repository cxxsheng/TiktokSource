package com.ss.android.ugc.aweme.ml.video.ui;

import X.C0XNL;
import X.InterfaceC1382030lxW;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import defpackage.v2;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes23.dex */
public class FollowUserIconButton extends DuxButton implements InterfaceC1382030lxW {
    public int y;
    public Map<Integer, Integer> z;

    public final int getMCurrentStatus() {
        return this.y;
    }

    public void LJFF() {
        setVisibility(8);
    }

    public void LJIIIIZZ() {
        setVisibility(8);
    }

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        Activity activity = ViewUtils.getActivity(this);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (ComponentActivity) activity;
    }

    public void LJII() throws Resources.NotFoundException {
        setIcon(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0848c5));
        setIconSize(UnitUtils.dp2px(10.0d));
        LIZ(LJIIL(0));
    }

    public void LJIIJJI() throws Resources.NotFoundException {
        setIcon(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0848c5));
        setIconSize(UnitUtils.dp2px(10.0d));
        LIZ(LJIIL(0));
    }

    public final void setMCurrentStatus(int i) {
        this.y = i;
    }

    public void LJI(int i) {
        setVisibility(8);
    }

    public void LJIIJ(int i) {
        setVisibility(8);
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) {
        LJIIIZ(i, 0);
    }

    public final int LJIIL(int i) {
        Integer num = this.z.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return R.style.__res_0x7f120378;
    }

    @Override // com.bytedance.dux.button.DuxButton, com.google.android.material.button.MaterialButton, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.ui.FollowUserIconButton", "com_ss_android_ugc_aweme_ml_video_ui_FollowUserIconButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton$setFollowStatus$1", f = "FollowUserIconButton.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton$setFollowStatus$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $followStatus;
        public final /* synthetic */ int $followerStatus;
        public int label;
        public final /* synthetic */ FollowUserIconButton this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, FollowUserIconButton followUserIconButton, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$followStatus = i;
            this.this$0 = followUserIconButton;
            this.$followerStatus = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$followStatus, this.this$0, this.$followerStatus, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                int i = this.$followStatus;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (this.$followerStatus == 1) {
                                    this.this$0.LJII();
                                } else {
                                    this.this$0.LJIIJJI();
                                }
                            } else {
                                this.this$0.LJIIIIZZ();
                            }
                        } else {
                            this.this$0.LJIIJ(this.$followerStatus);
                        }
                    } else {
                        this.this$0.LJFF();
                    }
                } else {
                    this.this$0.LJI(this.$followerStatus);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) {
        this.y = i;
        setVisibility(0);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(i, this, i2, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowUserIconButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = Integer.valueOf(R.style.__res_0x7f120378);
        Integer numValueOf2 = Integer.valueOf(R.style.__res_0x7f120380);
        this.z = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, numValueOf), TuplesKt.to(1, numValueOf2), TuplesKt.to(2, numValueOf2), TuplesKt.to(4, numValueOf2), TuplesKt.to(5, numValueOf));
    }
}
