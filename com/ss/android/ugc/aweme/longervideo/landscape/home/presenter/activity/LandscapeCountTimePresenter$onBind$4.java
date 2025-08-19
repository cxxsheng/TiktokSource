package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C2312708v4;
import X.C2312808v5;
import X.C2313008v7;
import X.C2327808xV;
import X.C2328108xY;
import X.C2328208xZ;
import X.C23668099b;
import X.InterfaceC2327708xU;
import Y.AComparatorS58S0000000_4;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.gestureguide.GestureType;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapePcResumeExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeSupportPiPExp;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeCountTimePresenter$onBind$4", f = "LandscapeCountTimePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeCountTimePresenter$onBind$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LandscapeCountTimePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeCountTimePresenter$onBind$4(LandscapeCountTimePresenter landscapeCountTimePresenter, Continuation<? super LandscapeCountTimePresenter$onBind$4> continuation) {
        super(2, continuation);
        this.this$0 = landscapeCountTimePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeCountTimePresenter$onBind$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.getClass();
            List<InterfaceC2327708xU> list = C2328208xZ.LIZ;
            List guides = CollectionsKt__CollectionsKt.mutableListOf(C2328108xY.LIZ, C2312808v5.LIZ, C2327808xV.LIZ, new InterfaceC2327708xU() { // from class: X.08xR
                public static final C2327508xS LIZIZ = new InterfaceC2329608xn() { // from class: X.08xS
                    @Override // X.InterfaceC2329608xn
                    public final int LIZ() {
                        return R.string.__res_0x7f11554e;
                    }

                    @Override // X.InterfaceC2329608xn
                    public final int LJ() {
                        return 0;
                    }

                    @Override // X.InterfaceC2329608xn
                    public final String LJII() {
                        return "";
                    }

                    @Override // X.InterfaceC2329608xn
                    public final int LJIIIIZZ() {
                        return -1;
                    }

                    @Override // X.InterfaceC2329608xn
                    public final int type() {
                        return 1;
                    }

                    @Override // X.InterfaceC2329608xn
                    public final GestureType LJFF() {
                        return GestureType.Tap;
                    }

                    @Override // X.InterfaceC2329608xn
                    public final int LJIIIZ(int i) {
                        return (int) ((i / 2.0f) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 178, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }

                    @Override // X.InterfaceC2329608xn
                    public final int LJIIJ(int i) {
                        return (int) ((i / 2.0f) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                };

                @Override // X.InterfaceC2327708xU
                public final boolean LIZ(QModel qModel) {
                    return false;
                }

                @Override // X.InterfaceC2327708xU
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.InterfaceC2327708xU
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC2327708xU
                public final int getPriority() {
                    return 35;
                }

                @Override // X.InterfaceC2327708xU
                public final int getTrigger() {
                    return 0;
                }

                @Override // X.InterfaceC2327708xU
                public final InterfaceC2312308v0 getView() {
                    return LIZIZ;
                }

                @Override // X.InterfaceC2327708xU
                public final void onShow() {
                    if (ConstantsKt.LIZ().contains("key_mix_next_guide_show")) {
                        return;
                    }
                    ConstantsKt.LIZ().storeInt("key_mix_next_guide_show", 1);
                }
            }, C23668099b.LIZ, C2312708v4.LIZ, C2313008v7.LIZ, new InterfaceC2327708xU() { // from class: X.08vR
                public static final C2314908vQ LIZIZ = new InterfaceC2312508v2() { // from class: X.08vQ
                    @Override // X.InterfaceC2312508v2
                    public final int LIZIZ() {
                        return -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }

                    @Override // X.InterfaceC2312508v2
                    public final String LIZLLL() {
                        AhaUtil.Companion.getClass();
                        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115581);
                        if (strLJFF == null) {
                            return "";
                        }
                        return strLJFF;
                    }

                    @Override // X.InterfaceC2312508v2
                    public final float LJI() {
                        return TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    }
                };

                @Override // X.InterfaceC2327708xU
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC2327708xU
                public final int getPriority() {
                    return 50;
                }

                @Override // X.InterfaceC2327708xU
                public final int getTrigger() {
                    return 0;
                }

                @Override // X.InterfaceC2327708xU
                public final InterfaceC2312308v0 getView() {
                    return LIZIZ;
                }

                @Override // X.InterfaceC2327708xU
                public final boolean LIZIZ() {
                    return !ConstantsKt.LIZ().getBoolean("playback_mode_guide_show", false);
                }

                @Override // X.InterfaceC2327708xU
                public final void onShow() {
                    ConstantsKt.LIZ().storeBoolean("playback_mode_guide_show", true);
                }

                @Override // X.InterfaceC2327708xU
                public final boolean LIZ(QModel qModel) {
                    if (LIZIZ() && C2315108vS.LJII(qModel)) {
                        return true;
                    }
                    return false;
                }
            }, new InterfaceC2327708xU() { // from class: X.08vP
                public static final C2314708vO LIZIZ = new InterfaceC2312508v2() { // from class: X.08vO
                    @Override // X.InterfaceC2312508v2
                    public final int LIZIZ() {
                        return -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 110, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }

                    @Override // X.InterfaceC2312508v2
                    public final String LIZLLL() {
                        AhaUtil.Companion.getClass();
                        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115578);
                        if (strLJFF == null) {
                            return "";
                        }
                        return strLJFF;
                    }

                    @Override // X.InterfaceC2312508v2
                    public final float LJI() {
                        return TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    }
                };

                @Override // X.InterfaceC2327708xU
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC2327708xU
                public final int getPriority() {
                    return 60;
                }

                @Override // X.InterfaceC2327708xU
                public final int getTrigger() {
                    return 0;
                }

                @Override // X.InterfaceC2327708xU
                public final InterfaceC2312308v0 getView() {
                    return LIZIZ;
                }

                @Override // X.InterfaceC2327708xU
                public final void onShow() {
                    ConstantsKt.LIZ().storeBoolean("pip_guide_show", true);
                }

                @Override // X.InterfaceC2327708xU
                public final boolean LIZIZ() {
                    if (!LandscapeSupportPiPExp.LIZ() || ConstantsKt.LIZ().getBoolean("pip_guide_show", false)) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC2327708xU
                public final boolean LIZ(QModel qModel) {
                    if (LIZIZ() && C2315108vS.LJI(qModel)) {
                        return true;
                    }
                    return false;
                }
            }, new InterfaceC2327708xU() { // from class: X.08vN
                public static final C2314508vM LIZIZ = new InterfaceC2312508v2() { // from class: X.08vM
                    @Override // X.InterfaceC2312508v2
                    public final int LIZIZ() {
                        return -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 110, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }

                    @Override // X.InterfaceC2312508v2
                    public final String LIZLLL() {
                        AhaUtil.Companion.getClass();
                        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115574);
                        if (strLJFF == null) {
                            return "";
                        }
                        return strLJFF;
                    }

                    @Override // X.InterfaceC2312508v2
                    public final float LJI() {
                        return TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    }
                };

                @Override // X.InterfaceC2327708xU
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC2327708xU
                public final int getPriority() {
                    return 75;
                }

                @Override // X.InterfaceC2327708xU
                public final int getTrigger() {
                    return 0;
                }

                @Override // X.InterfaceC2327708xU
                public final InterfaceC2312308v0 getView() {
                    return LIZIZ;
                }

                @Override // X.InterfaceC2327708xU
                public final void onShow() {
                    ConstantsKt.LIZ().storeBoolean("pc_resume_guide_show", true);
                }

                @Override // X.InterfaceC2327708xU
                public final boolean LIZIZ() {
                    if (!((Boolean) LandscapePcResumeExperiment.LIZ.getValue()).booleanValue() || ConstantsKt.LIZ().getBoolean("pc_resume_guide_show", false)) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC2327708xU
                public final boolean LIZ(QModel qModel) {
                    LandscapeFeedItem landscapeFeedItem;
                    if (LIZIZ()) {
                        Lazy lazy = LandscapePcResumeExperiment.LIZ;
                        if (qModel instanceof LandscapeFeedItem) {
                            landscapeFeedItem = (LandscapeFeedItem) qModel;
                        } else {
                            landscapeFeedItem = null;
                        }
                        if (LandscapePcResumeExperiment.LIZ(landscapeFeedItem)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            });
            Intrinsics.checkNotNullParameter(guides, "guides");
            ((CopyOnWriteArrayList) C2328208xZ.LIZ).clear();
            if (Math.abs(ConstantsKt.LIZ().getLong("key_any_guide_show_time", 0L) - System.currentTimeMillis()) <= 86400000) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            for (InterfaceC2327708xU interfaceC2327708xU : CollectionsKt___CollectionsKt.sortedWith(guides, new AComparatorS58S0000000_4(9))) {
                if (interfaceC2327708xU.LIZJ()) {
                    if (interfaceC2327708xU.LIZIZ()) {
                        ((CopyOnWriteArrayList) C2328208xZ.LIZ).add(interfaceC2327708xU);
                    }
                } else if (z2 && interfaceC2327708xU.LIZIZ()) {
                    ((CopyOnWriteArrayList) C2328208xZ.LIZ).add(interfaceC2327708xU);
                    z2 = false;
                }
            }
            ((CopyOnWriteArrayList) C2328208xZ.LIZ).isEmpty();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
