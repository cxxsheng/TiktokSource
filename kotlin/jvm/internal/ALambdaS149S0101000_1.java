package kotlin.jvm.internal;

import X.AbstractC1107270eoM;
import X.C04CS;
import X.C1040703vO;
import X.C1101304Ci;
import X.C444680HPb;
import X.InterfaceC1107500eoj;
import Y.AUListenerS161S0300000_1;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.api.FeedApi;
import com.ss.android.ugc.aweme.feed.double_column.guide.PinchEntranceGuideComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class ALambdaS149S0101000_1 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS149S0101000_1 aLambdaS149S0101000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) ((Function0) aLambdaS149S0101000_1.l0).invoke(), aLambdaS149S0101000_1.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS149S0101000_1 aLambdaS149S0101000_1) {
        final FpsRecyclerView fpsRecyclerView = (FpsRecyclerView) aLambdaS149S0101000_1.l0;
        final int i = aLambdaS149S0101000_1.i1;
        TimonTransmit.android_view_View_post(fpsRecyclerView, new Runnable() { // from class: X.03qf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int screenWidth;
                View view;
                Object parent = fpsRecyclerView.getParent();
                if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                    screenWidth = view.getWidth();
                } else {
                    screenWidth = ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                }
                float f = 0;
                fpsRecyclerView.setPadding((screenWidth - (i * UnitUtils.dp2px(59.0d))) / (i + 1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS149S0101000_1 aLambdaS149S0101000_1) {
        final FpsRecyclerView fpsRecyclerView = (FpsRecyclerView) aLambdaS149S0101000_1.l0;
        final int i = aLambdaS149S0101000_1.i1;
        TimonTransmit.android_view_View_post(fpsRecyclerView, new Runnable() { // from class: X.03qg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int screenWidth;
                View view;
                Object parent = fpsRecyclerView.getParent();
                if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                    screenWidth = view.getWidth();
                } else {
                    screenWidth = ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                }
                float f = 0;
                fpsRecyclerView.setPadding((screenWidth - (i * UnitUtils.dp2px(59.0d))) / (i + 1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS149S0101000_1 aLambdaS149S0101000_1) {
        C1040703vO c1040703vO;
        View view = (View) aLambdaS149S0101000_1.l0;
        if ((view instanceof C1040703vO) && (c1040703vO = (C1040703vO) view) != null) {
            c1040703vO.setSubContent(String.valueOf(aLambdaS149S0101000_1.i1));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(ALambdaS149S0101000_1 aLambdaS149S0101000_1) {
        Object value = ((PinchEntranceGuideComponent) aLambdaS149S0101000_1.l0).j.getValue();
        Bundle bundle = new Bundle();
        PinchEntranceGuideComponent pinchEntranceGuideComponent = (PinchEntranceGuideComponent) aLambdaS149S0101000_1.l0;
        int i = aLambdaS149S0101000_1.i1;
        bundle.putString("enterFrom", pinchEntranceGuideComponent.getEventType());
        bundle.putInt("showMethod", i);
        return new Pair(value, bundle);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS149S0101000_1 aLambdaS149S0101000_1) {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setProgress progress ");
        sb.append(aLambdaS149S0101000_1.i1);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        TextView textView = (TextView) aLambdaS149S0101000_1.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(aLambdaS149S0101000_1.i1);
        sb2.append('%');
        textView.setText(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0eoj, X.0eos] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS149S0101000_1 aLambdaS149S0101000_1) {
        final View view;
        AbstractC1107270eoM abstractC1107270eoM;
        if (aLambdaS149S0101000_1.i1 <= 0) {
            ((MutliScenceManager) aLambdaS149S0101000_1.l0).LIZ.LJIL(0.0f);
        } else {
            CoinTaskManager coinTaskManager = ((MutliScenceManager) aLambdaS149S0101000_1.l0).LIZ.h;
            if (coinTaskManager != null && (abstractC1107270eoM = coinTaskManager.b) != null) {
                abstractC1107270eoM.LJIILL(false);
            }
            C04CS<InterfaceC1107500eoj> c04cs = ((MutliScenceManager) aLambdaS149S0101000_1.l0).LIZJ;
            View view2 = null;
            if (c04cs != null) {
                InterfaceC1107500eoj interfaceC1107500eojLIZJ = c04cs.LIZJ();
                view2 = interfaceC1107500eojLIZJ;
                if (interfaceC1107500eojLIZJ != 0) {
                    interfaceC1107500eojLIZJ.setProgress(0.0f);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('+');
                    sb.append(aLambdaS149S0101000_1.i1);
                    interfaceC1107500eojLIZJ.LJIIJJI(StringBuilderCache.release(sb), new ALambdaS832S0100000_1((MutliScenceManager) aLambdaS149S0101000_1.l0, 535));
                    view2 = interfaceC1107500eojLIZJ;
                }
            }
            if ((view2 instanceof View) && (view = view2) != null) {
                final MutliScenceManager mutliScenceManager = (MutliScenceManager) aLambdaS149S0101000_1.l0;
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.04CU
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        AbstractC1107270eoM abstractC1107270eoM2;
                        Intrinsics.checkNotNullParameter(v, "v");
                        CoinTaskManager coinTaskManager2 = mutliScenceManager.LIZ.h;
                        if (coinTaskManager2 != null && (abstractC1107270eoM2 = coinTaskManager2.b) != null) {
                            abstractC1107270eoM2.LJIILL(true);
                        }
                        view.removeOnAttachStateChangeListener(this);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS149S0101000_1 aLambdaS149S0101000_1) {
        Pair pairLJJIJL = C1101304Ci.LJJIJL(((C1101304Ci) aLambdaS149S0101000_1.l0).f);
        FlipNumberView flipNumberView = ((C1101304Ci) aLambdaS149S0101000_1.l0).g;
        if (flipNumberView != null) {
            float f = aLambdaS149S0101000_1.i1;
            List<String> list = FlipNumberView.j;
            flipNumberView.LJFF(f, 0);
        }
        Pair pairLJJIJL2 = C1101304Ci.LJJIJL(((C1101304Ci) aLambdaS149S0101000_1.l0).g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        C1101304Ci c1101304Ci = (C1101304Ci) aLambdaS149S0101000_1.l0;
        valueAnimatorOfFloat.setDuration(334L);
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS161S0300000_1(pairLJJIJL, pairLJJIJL2, c1101304Ci, 4));
        valueAnimatorOfFloat.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS149S0101000_1 aLambdaS149S0101000_1) {
        String message = ((Throwable) aLambdaS149S0101000_1.l0).getMessage();
        if (message == null) {
            message = "";
        }
        String strLIZ = C444680HPb.LIZ(20, (Throwable) aLambdaS149S0101000_1.l0);
        ApmAgent.monitorEvent("client_extra_generate_state", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("message", message), TuplesKt.to("info", strLIZ))), new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 1), TuplesKt.to("pull_type", Integer.valueOf(aLambdaS149S0101000_1.i1)), TuplesKt.to("req_index", Integer.valueOf(FeedApi.LJIIIIZZ)))), null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("client_extra_generate_state", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("code", ProfileManager.VERSION), TuplesKt.to("message", message), TuplesKt.to("info", strLIZ), TuplesKt.to("pull_type", String.valueOf(aLambdaS149S0101000_1.i1)), TuplesKt.to("req_index", String.valueOf(FeedApi.LJIIIIZZ))), "com.ss.android.ugc.aweme.feed.utils.FeedApiParamsExtendHelper", "com.ss.android.ugc.aweme.feed.utils.FeedApiParamsExtendHelper$extendClientExtra$1$1", "invoke", "()V", "0");
        CrashlyticsWrapper.logException((Throwable) aLambdaS149S0101000_1.l0);
        Ensure.ensureNotReachHere((Throwable) aLambdaS149S0101000_1.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trycatch:");
        sb.append(message);
        sb.append('\n');
        String string = Arrays.toString(((Throwable) aLambdaS149S0101000_1.l0).getStackTrace());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        CrashlyticsWrapper.log("clientExtraExtend", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0101000_1(Throwable th, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = th;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0101000_1(View view, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = view;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0101000_1(FpsRecyclerView fpsRecyclerView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = fpsRecyclerView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS149S0101000_1(Function0 function0, Function0<? extends View> function02, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
        this.i1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0101000_1(C1101304Ci c1101304Ci, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1101304Ci;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0101000_1(PinchEntranceGuideComponent pinchEntranceGuideComponent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = pinchEntranceGuideComponent;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0101000_1(int i, TextView textView, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0101000_1(int i, MutliScenceManager mutliScenceManager, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = mutliScenceManager;
    }
}
