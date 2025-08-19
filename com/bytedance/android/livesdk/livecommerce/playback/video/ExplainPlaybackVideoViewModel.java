package com.bytedance.android.livesdk.livecommerce.playback.video;

import X.C0OF2;
import X.C0OF4;
import X.C0OF7;
import X.C2330211G3c;
import X.C624970OWm;
import X.C625010OWq;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ExplainPlaybackVideoViewModel extends QStateViewModel<C0OF2> {
    public int d;
    public final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackVideoViewModel() {
        C625010OWq c625010OWq;
        Boolean boolLJI;
        super(new C0OF2(0));
        boolean z = false;
        if (ECSettingKeys.getLIVE_REPLAY_OPTIMIZE() == 1 || ECSettingKeys.getLIVE_REPLAY_OPTIMIZE() == 3 || ((c625010OWq = C624970OWm.LIZ.LIZ) != null && (boolLJI = c625010OWq.LJI()) != null && boolLJI.booleanValue())) {
            z = true;
        }
        this.e = z;
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OF7.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass1(this));
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OF4.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass2(this));
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoViewModel$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C0OF7, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ExplainPlaybackVideoViewModel.class, "updateProgress", "updateProgress(Lcom/bytedance/android/livesdk/livecommerce/playback/video/ExplainPlaybackVideoEvent$ProgressEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OF7 c0of7) {
            invoke2(c0of7);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OF7 p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            QStateViewModel qStateViewModel = (QStateViewModel) this.receiver;
            qStateViewModel.getClass();
            qStateViewModel.setState(new ALambdaS898S0100000_14(p0, 123));
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoViewModel$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C0OF4, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, ExplainPlaybackVideoViewModel.class, "changeSpeed", "changeSpeed(Lcom/bytedance/android/livesdk/livecommerce/playback/video/ExplainPlaybackVideoEvent$ChangeSpeedEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OF4 c0of4) {
            invoke2(c0of4);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke2(X.C0OF4 r6) {
            /*
                r5 = this;
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.Object r3 = r5.receiver
                com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel r3 = (com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel) r3
                r3.getClass()
                float r1 = r6.LIZ
                r4 = 1065353216(0x3f800000, float:1.0)
                int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r0 == 0) goto L32
                r2 = 1069547520(0x3fc00000, float:1.5)
                int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r0 == 0) goto L51
                r0 = 1073741824(0x40000000, float:2.0)
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 == 0) goto L30
                X.0Eek r0 = r3.Yk1()
                X.0OF2 r0 = (X.C0OF2) r0
                float r1 = r0.LIZJ
                int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r0 == 0) goto L51
                int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r0 != 0) goto L32
            L30:
                r4 = 1073741824(0x40000000, float:2.0)
            L32:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "changeSpeed:"
                r1.append(r0)
                r1.append(r4)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "ExplainPlaybackVideoViewModel"
                X.C620210OEe.LIZIZ(r0, r1)
                kotlin.jvm.internal.ALambdaS6S0000001_14 r1 = new kotlin.jvm.internal.ALambdaS6S0000001_14
                r0 = 2
                r1.<init>(r4, r0)
                r3.setState(r1)
                return
            L51:
                r4 = 1069547520(0x3fc00000, float:1.5)
                goto L32
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoViewModel.AnonymousClass2.invoke2(X.0OF4):void");
        }
    }
}
