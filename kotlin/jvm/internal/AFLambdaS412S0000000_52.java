package kotlin.jvm.internal;

import X.AbstractC1025460cgP;
import X.AbstractC1441070nUk;
import X.AbstractC1625410sI4;
import X.AbstractC2383831IDi;
import X.C1441000nUd;
import X.C1441020nUf;
import X.C1441060nUj;
import X.C1608560rqt;
import X.C1608580rqv;
import X.C1608590rqw;
import X.C1626420sJh;
import X.C1I2B;
import X.C1I2C;
import X.C1I40;
import X.C1I45;
import X.C1I46;
import X.C1I47;
import X.C1I8E;
import X.C1I8G;
import X.C1I8H;
import X.C1I8I;
import X.C1I9N;
import X.C1IB4;
import X.C1ICR;
import X.C1IDX;
import X.C1IQR;
import X.C1IQS;
import X.C2209831BUc;
import X.C2371251HlI;
import X.C2371271HlK;
import X.C2371281HlL;
import X.C2371291HlM;
import X.C2371301HlN;
import X.C2371311HlO;
import X.C2371321HlP;
import X.C2371331HlQ;
import X.C2371341HlR;
import X.C2380571I0u;
import X.C2381311I3q;
import X.C2382821I9l;
import X.C2382861I9p;
import X.C2383821IDh;
import X.C2387401IRb;
import X.C268930AZc;
import X.C659610PnI;
import X.InterfaceC2254961D7r;
import android.app.Activity;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveScenario;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveTrigger;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fps.ActivityFinishFpsReporter;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnManager;
import com.ss.android.ugc.aweme.modules.hotspot.card.RelatedVideoHotspotNormalCardModel;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.photo.TakePhotoSize;
import com.ss.android.ugc.aweme.player.sdk.v3.GlobalPlayerHandlerThreadPool;
import com.ss.android.ugc.aweme.player.sdk.v3.PlayerHandlerThreadWrapper;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontStatus;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class AFLambdaS412S0000000_52 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(100);
    public final int $t;

    public static AFLambdaS412S0000000_52 get$arr$(int i) {
        AFLambdaS412S0000000_52 aFLambdaS412S0000000_52 = (AFLambdaS412S0000000_52) arr$.get(i);
        if (aFLambdaS412S0000000_52 != null) {
            return aFLambdaS412S0000000_52;
        }
        arr$.compareAndSet(i, null, new AFLambdaS412S0000000_52(i));
        return (AFLambdaS412S0000000_52) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS412S0000000_52(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        final C1I45 it = (C1I45) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1I46(it) { // from class: X.1I4H
            public final String toString() {
                return "New";
            }

            @Override // X.C1I46, X.InterfaceC2381371I3w
            public final void start() {
                C1I45<C1I46> c1i45 = this.LIZ;
                c1i45.LIZIZ(new C1I4E(c1i45) { // from class: X.1I4C
                    public final String toString() {
                        return "Runnable-Running";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new C1I46(c1i45) { // from class: X.1I4E
                            @Override // X.C1I46, X.InterfaceC2381371I3w
                            public final void LIZLLL(AbstractC745160T4t cause) {
                                Intrinsics.checkNotNullParameter(cause, "cause");
                                C1I45<C1I46> c1i452 = this.LIZ;
                                c1i452.LIZIZ(new C1I4N(c1i452, cause) { // from class: X.1I4A
                                    public final AbstractC745160T4t LIZJ;

                                    public final String toString() {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Finish-Canceled cause:");
                                        sb.append(this.LIZJ);
                                        return StringBuilderCache.release(sb);
                                    }

                                    @Override // X.C1I46, X.InterfaceC2381371I3w
                                    public final void LJFF(final Object obj2) {
                                        final C1I45<C1I46> c1i453 = this.LIZ;
                                        c1i453.LIZIZ(new C1I4O(c1i453, obj2) { // from class: X.1I4K
                                            public final Object LIZJ;

                                            public final String toString() {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("Finish-CancelFinish info:");
                                                sb.append(this.LIZJ);
                                                return StringBuilderCache.release(sb);
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(c1i453);
                                                Intrinsics.checkNotNullParameter(c1i453, "context");
                                                this.LIZJ = obj2;
                                            }
                                        });
                                        this.LIZ.LIZ(obj2);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(c1i452);
                                        Intrinsics.checkNotNullParameter(c1i452, "context");
                                        Intrinsics.checkNotNullParameter(cause, "cause");
                                        this.LIZJ = cause;
                                    }
                                });
                                this.LIZ.LIZJ(cause);
                            }
                        };
                        Intrinsics.checkNotNullParameter(c1i45, "context");
                    }

                    @Override // X.C1I46, X.InterfaceC2381371I3w
                    public final void LJ(WaveException e, C0T5O happenTime) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
                        C1I45<C1I46> c1i452 = this.LIZ;
                        c1i452.LIZIZ(new C1I4N(c1i452, e) { // from class: X.1I4B
                            public final WaveException LIZJ;

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Finish-Failed exception:");
                                sb.append(this.LIZJ);
                                return StringBuilderCache.release(sb);
                            }

                            @Override // X.C1I46, X.InterfaceC2381371I3w
                            public final void LJFF(final Object obj2) {
                                final C1I45<C1I46> c1i453 = this.LIZ;
                                c1i453.LIZIZ(new C1I4O(c1i453, obj2) { // from class: X.1I4L
                                    public final Object LIZJ;

                                    public final String toString() {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Finish-FailedFinish info:");
                                        sb.append(this.LIZJ);
                                        return StringBuilderCache.release(sb);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(c1i453);
                                        Intrinsics.checkNotNullParameter(c1i453, "context");
                                        this.LIZJ = obj2;
                                    }
                                });
                                this.LIZ.LIZ(obj2);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c1i452);
                                Intrinsics.checkNotNullParameter(c1i452, "context");
                                Intrinsics.checkNotNullParameter(e, "exception");
                                this.LIZJ = e;
                            }
                        });
                        this.LIZ.LJI(e, false, happenTime);
                    }

                    @Override // X.C1I46, X.InterfaceC2381371I3w
                    public final void LJII(final Object obj2, boolean z, C0T5O happenTime) {
                        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
                        final C1I45<C1I46> c1i452 = this.LIZ;
                        c1i452.LIZIZ(new C1I4O(c1i452, obj2) { // from class: X.1I4M
                            public final Object LIZJ;

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Finish-Success result:");
                                sb.append(this.LIZJ);
                                return StringBuilderCache.release(sb);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c1i452);
                                Intrinsics.checkNotNullParameter(c1i452, "context");
                                this.LIZJ = obj2;
                            }
                        });
                        this.LIZ.LJIIIIZZ(obj2, z, false, happenTime);
                    }
                });
                this.LIZ.onStart();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it, false);
                Intrinsics.checkNotNullParameter(it, "context");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        final C1I45 it = (C1I45) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1I47(it) { // from class: X.1I4I
            public final String toString() {
                return "New";
            }

            @Override // X.C1I47, X.InterfaceC2381371I3w
            public final void start() {
                C1I45<C1I47> c1i45 = this.LIZ;
                c1i45.LIZIZ(new C1I4F(c1i45) { // from class: X.1I4D
                    public final String toString() {
                        return "Runnable-Running";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new C1I47(c1i45) { // from class: X.1I4F
                            @Override // X.C1I47, X.InterfaceC2381371I3w
                            public final void LIZLLL(AbstractC745160T4t cause) {
                                Intrinsics.checkNotNullParameter(cause, "cause");
                                C1I45<C1I47> c1i452 = this.LIZ;
                                c1i452.LIZIZ(new C1I4P(c1i452, cause) { // from class: X.1I49
                                    public final AbstractC745160T4t LIZJ;

                                    public final String toString() {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Finish-Canceled cause:");
                                        sb.append(this.LIZJ);
                                        return StringBuilderCache.release(sb);
                                    }

                                    @Override // X.C1I47, X.InterfaceC2381371I3w
                                    public final void LJFF(Object obj2) {
                                        C1I45<C1I47> c1i453 = this.LIZ;
                                        c1i453.LIZIZ(new C1I48(c1i453, obj2));
                                        this.LIZ.LIZ(obj2);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(c1i452);
                                        Intrinsics.checkNotNullParameter(c1i452, "context");
                                        Intrinsics.checkNotNullParameter(cause, "cause");
                                        this.LIZJ = cause;
                                    }

                                    @Override // X.C1I47, X.InterfaceC2381371I3w
                                    public final void LJ(WaveException e, C0T5O happenTime) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
                                        C1I45<C1I47> c1i453 = this.LIZ;
                                        c1i453.LIZIZ(new C1I48(c1i453, null));
                                        this.LIZ.LJI(e, true, happenTime);
                                    }

                                    @Override // X.C1I47, X.InterfaceC2381371I3w
                                    public final void LJII(Object obj2, boolean z, C0T5O happenTime) {
                                        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
                                        C1I45<C1I47> c1i453 = this.LIZ;
                                        c1i453.LIZIZ(new C1I48(c1i453, null));
                                        this.LIZ.LJIIIIZZ(obj2, z, true, happenTime);
                                    }
                                });
                                this.LIZ.LIZJ(cause);
                            }
                        };
                        Intrinsics.checkNotNullParameter(c1i45, "context");
                    }

                    @Override // X.C1I47, X.InterfaceC2381371I3w
                    public final void LJ(final WaveException e, C0T5O happenTime) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
                        final C1I45<C1I47> c1i452 = this.LIZ;
                        c1i452.LIZIZ(new C1I4G(c1i452, e) { // from class: X.1I4J
                            public final WaveException LIZJ;

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("TotalFinish-Failed exception:");
                                sb.append(this.LIZJ);
                                return StringBuilderCache.release(sb);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c1i452);
                                Intrinsics.checkNotNullParameter(c1i452, "context");
                                Intrinsics.checkNotNullParameter(e, "exception");
                                this.LIZJ = e;
                            }
                        });
                        this.LIZ.LJI(e, false, happenTime);
                    }

                    @Override // X.C1I47, X.InterfaceC2381371I3w
                    public final void LJII(Object obj2, boolean z, C0T5O happenTime) {
                        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
                        C1I45<C1I47> c1i452 = this.LIZ;
                        c1i452.LIZIZ(new C1I44(c1i452, obj2));
                        this.LIZ.LJIIIIZZ(obj2, z, false, happenTime);
                    }
                });
                this.LIZ.onStart();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it, false);
                Intrinsics.checkNotNullParameter(it, "context");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        LowInteractiveScenario lowInteractiveScenario = LowInteractiveTrigger.LIZ;
        if (lowInteractiveScenario != null) {
            lowInteractiveScenario.LJJJJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        ((Number) obj).intValue();
        return new C2387401IRb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        ((Number) obj).intValue();
        return new Object() { // from class: X.1IRa

            @SerializedName("total_memory")
            public long LIZ;

            @SerializedName("max_memory")
            public long LIZIZ;

            @SerializedName("free_memory")
            public long LIZJ;

            @SerializedName("used_memory")
            public long LIZLLL;

            @SerializedName("pss")
            public long LJ;

            @SerializedName("total_minor_faults")
            public long LJFF;

            @SerializedName("total_major_faults")
            public long LJI;

            @SerializedName("is_background")
            public int LJII;

            @SerializedName("app_time")
            public long LJIIIZ;

            @SerializedName("total_gc_count")
            public long LJIIJJI;

            @SerializedName("total_block_gc_count")
            public long LJIIL;

            @SerializedName("total_gc_time")
            public long LJIILIIL;

            @SerializedName("total_block_gc_time")
            public long LJIILJJIL;

            @SerializedName("total_freed_bytes")
            public long LJIILL;

            @SerializedName("total_allocated_bytes")
            public long LJIILLIIL;

            @SerializedName("total_wait_time")
            public long LJIIZILJ;

            @SerializedName("total_paused_time")
            public long LJIJ;

            @SerializedName("last_gc_type")
            public int LJIJI;

            @SerializedName("last_gc_cause")
            public String LJIJJ;

            @SerializedName("last_gc_time")
            public long LJIJJLI;

            @SerializedName("last_freed_bytes")
            public long LJIL;

            @SerializedName("last_allocated_bytes")
            public long LJJ;

            @SerializedName("last_gc_interval")
            public long LJJI;

            @SerializedName("last_minor_faults")
            public long LJJIFFI;

            @SerializedName("last_major_faults")
            public long LJJII;

            @SerializedName("last_wait_time")
            public long LJJIII;

            @SerializedName("last_paused_time")
            public long LJJIIJ;

            @SerializedName("next_gc_type")
            public int LJJIIJZLJL;

            @SerializedName("allocated_bytes")
            public long LJJIIZ;

            @SerializedName("gc_idle_duration")
            public long LJJIIZI;

            @SerializedName("minor_faults")
            public long LJJIJ;

            @SerializedName("major_faults")
            public long LJJIJIIJI;

            @SerializedName("thread_nice")
            public int LJJIJIIJIL;

            @SerializedName("activity")
            public String LJIIIIZZ = "";

            @SerializedName("network_state")
            public String LJIIJ = "";
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        ((Number) obj).intValue();
        return new C2387401IRb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1025460cgP it = (AbstractC1025460cgP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1025460cgP it = (AbstractC1025460cgP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1025460cgP it = (AbstractC1025460cgP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1025460cgP it = (AbstractC1025460cgP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1025460cgP it = (AbstractC1025460cgP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1025460cgP it = (AbstractC1025460cgP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1025460cgP it = (AbstractC1025460cgP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        RelatedVideoHotspotNormalCardModel appendIfFieldDiff = (RelatedVideoHotspotNormalCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return appendIfFieldDiff.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        RelatedVideoHotspotNormalCardModel appendIfFieldDiff = (RelatedVideoHotspotNormalCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return appendIfFieldDiff.b;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        RelatedVideoHotspotNormalCardModel appendIfFieldDiff = (RelatedVideoHotspotNormalCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return appendIfFieldDiff.c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        RelatedVideoHotspotNormalCardModel appendIfFieldDiff = (RelatedVideoHotspotNormalCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return Boolean.valueOf(appendIfFieldDiff.d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        RelatedVideoHotspotNormalCardModel appendIfFieldDiff = (RelatedVideoHotspotNormalCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return appendIfFieldDiff.e;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2380571I0u it = (C2380571I0u) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2380571I0u it = (C2380571I0u) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZIZ;
        if (str == null) {
            return it.LIZ;
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        Intrinsics.checkNotNullParameter((C1626420sJh) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ(C1I40.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        final C1I2B preStrategy = (C1I2B) obj;
        Intrinsics.checkNotNullParameter(preStrategy, "preStrategy");
        return new C1I2C<C2382861I9p>(preStrategy) { // from class: X.1I9q
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(preStrategy);
                Intrinsics.checkNotNullParameter(preStrategy, "strategy");
                this.LIZIZ = "Setting";
            }

            @Override // X.C1I2C
            public final void LIZ(BaseVideoQualityParams baseVideoQualityParams) {
                int i;
                int i2;
                C2382861I9p baseParams = (C2382861I9p) baseVideoQualityParams;
                Intrinsics.checkNotNullParameter(baseParams, "baseParams");
                int[] iArrLJII = C704590Rde.LJII();
                if (iArrLJII != null && iArrLJII.length == 2 && (i = iArrLJII[0]) > 0 && (i2 = iArrLJII[1]) > 0) {
                    baseParams.LIZJ.setValue(baseParams, C2382861I9p.LIZLLL[0], new CompileConfigResolution(i, i2));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        final C1I2B preStrategy = (C1I2B) obj;
        Intrinsics.checkNotNullParameter(preStrategy, "preStrategy");
        return new C1I2C<C1I9N>(preStrategy) { // from class: X.1I9P
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(preStrategy);
                Intrinsics.checkNotNullParameter(preStrategy, "strategy");
                this.LIZIZ = "PhotoMV";
            }

            @Override // X.C1I2C
            public final void LIZ(BaseVideoQualityParams baseVideoQualityParams) {
                C1I9N baseParams = (C1I9N) baseVideoQualityParams;
                Intrinsics.checkNotNullParameter(baseParams, "baseParams");
                int width = baseParams.getOutputSize().getWidth();
                int height = baseParams.getOutputSize().getHeight();
                if (width > 0) {
                    if (height > 0) {
                        return;
                    }
                } else {
                    width = ((Number) TakePhotoSize.LIZ.getValue()).intValue();
                    if (height <= 0) {
                    }
                    baseParams.LIZJ.setValue(baseParams, C1I9N.LIZLLL[0], new CompileConfigResolution(width, height));
                }
                height = ((Number) TakePhotoSize.LIZIZ.getValue()).intValue();
                baseParams.LIZJ.setValue(baseParams, C1I9N.LIZLLL[0], new CompileConfigResolution(width, height));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        final C1I2B preStrategy = (C1I2B) obj;
        Intrinsics.checkNotNullParameter(preStrategy, "preStrategy");
        return new C1I2C<C2382821I9l>(preStrategy) { // from class: X.1I9k
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(preStrategy);
                Intrinsics.checkNotNullParameter(preStrategy, "strategy");
                this.LIZIZ = "Setting";
            }

            @Override // X.C1I2C
            public final void LIZ(BaseVideoQualityParams baseVideoQualityParams) {
                int i;
                int i2;
                C2382821I9l baseParams = (C2382821I9l) baseVideoQualityParams;
                Intrinsics.checkNotNullParameter(baseParams, "baseParams");
                int[] iArrLJIIJJI = C704590Rde.LJIIJJI();
                if (iArrLJIIJJI != null && iArrLJIIJJI.length == 2 && (i = iArrLJIIJJI[0]) > 0 && (i2 = iArrLJIIJJI[1]) > 0) {
                    baseParams.LIZJ.setValue(baseParams, C2382821I9l.LIZLLL[0], new CompileConfigResolution(i, i2));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1I8G.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 46));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1608580rqv.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 51));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1625410sI4 cardShowFailure = (AbstractC1625410sI4) obj;
        Intrinsics.checkNotNullParameter(cardShowFailure, "cardShowFailure");
        ALogger.e("EcommerceCommonCard", "onFail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        LowInteractiveScenario lowInteractiveScenario = LowInteractiveTrigger.LIZ;
        if (lowInteractiveScenario != null) {
            lowInteractiveScenario.LJJJIL().LIZIZ().post(new C1IB4(lowInteractiveScenario));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        String name = (String) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        PlayerHandlerThreadWrapper playerHandlerThreadWrapper = new PlayerHandlerThreadWrapper(name);
        GlobalPlayerHandlerThreadPool globalPlayerHandlerThreadPool = GlobalPlayerHandlerThreadPool.LIZIZ;
        GlobalPlayerHandlerThreadPool.LIZLLL.add(playerHandlerThreadWrapper);
        return playerHandlerThreadWrapper;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1ICR modifyData = (C1ICR) obj;
        Intrinsics.checkNotNullParameter(modifyData, "$this$modifyData");
        return C1ICR.LIZ(modifyData, 0, 0, 0, modifyData.LIZLLL + 1, 0, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1ICR modifyData = (C1ICR) obj;
        Intrinsics.checkNotNullParameter(modifyData, "$this$modifyData");
        return C1ICR.LIZ(modifyData, 0, 0, modifyData.LIZJ + 1, 0, 0, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1ICR modifyData = (C1ICR) obj;
        Intrinsics.checkNotNullParameter(modifyData, "$this$modifyData");
        return C1ICR.LIZ(modifyData, 0, modifyData.LIZIZ + 1, 0, 0, 0, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1ICR modifyData = (C1ICR) obj;
        Intrinsics.checkNotNullParameter(modifyData, "$this$modifyData");
        return C1ICR.LIZ(modifyData, 0, 0, 0, 0, modifyData.LJ + 1, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        ToolbarBubbleManager.BubbleInfo.State it = (ToolbarBubbleManager.BubbleInfo.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isAtLeast(ToolbarBubbleManager.BubbleInfo.State.SHOWING));
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1ICR modifyData = (C1ICR) obj;
        Intrinsics.checkNotNullParameter(modifyData, "$this$modifyData");
        return C1ICR.LIZ(modifyData, modifyData.LIZ + 1, 0, 0, 0, 0, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "限制系统倍率字号实验组";
        item.LIZIZ = "true";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "大字号全局优化实验";
        item.LIZIZ = "false";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "大字号归一化1.3以下";
        item.LIZIZ = "true";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "大字号归一化1.3以上";
        item.LIZIZ = ProfileManager.VERSION;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "当前字号档位";
        Keva keva = FontUserSetting.LIZ;
        item.LIZIZ(FontUserSetting.LJIIIIZZ.name());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "当前系统字号倍率";
        item.LIZIZ(String.valueOf(SystemFontStatus.LIZJ()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "是否开启长辈模式";
        Keva keva = FontUserSetting.LIZ;
        item.LIZIZ(String.valueOf(FontUserSetting.LJFF));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1441000nUd.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 0));
        state.LIZIZ(C659610PnI.LIZ(C1441020nUf.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 1));
        state.LIZIZ(C659610PnI.LIZ(C1441060nUj.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1626420sJh initLifeCycleCallback = (C1626420sJh) obj;
        Intrinsics.checkNotNullParameter(initLifeCycleCallback, "$this$initLifeCycleCallback");
        initLifeCycleCallback.LIZ = AFLambdaS350S0000000_52.get$arr$(97);
        initLifeCycleCallback.LIZIZ = AFLambdaS350S0000000_52.get$arr$(98);
        initLifeCycleCallback.LIZJ = AFLambdaS328S0000000_30.get$arr$(333);
        initLifeCycleCallback.LIZLLL = AFLambdaS328S0000000_30.get$arr$(334);
        initLifeCycleCallback.LJ = AFLambdaS350S0000000_52.get$arr$(99);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1I8H.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 47));
        state.LIZIZ(C659610PnI.LIZ(C1I8I.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 48));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1I8E.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 49));
        state.LIZIZ(C659610PnI.LIZ(C1I8H.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1608560rqt.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 52));
        state.LIZIZ(C659610PnI.LIZ(C1608580rqv.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 53));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1608580rqv.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 54));
        state.LIZIZ(C659610PnI.LIZ(C1608590rqw.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 55));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1626420sJh initLifeCycleCallback = (C1626420sJh) obj;
        Intrinsics.checkNotNullParameter(initLifeCycleCallback, "$this$initLifeCycleCallback");
        initLifeCycleCallback.LIZ = AFLambdaS350S0000000_52.get$arr$(172);
        initLifeCycleCallback.LIZIZ = AFLambdaS350S0000000_52.get$arr$(173);
        initLifeCycleCallback.LIZJ = AFLambdaS350S0000000_52.get$arr$(174);
        initLifeCycleCallback.LIZLLL = AFLambdaS350S0000000_52.get$arr$(175);
        initLifeCycleCallback.LJ = AFLambdaS350S0000000_52.get$arr$(176);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2371281HlL.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 56));
        state.LIZIZ(C659610PnI.LIZ(C2371251HlI.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 57));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2371291HlM.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 58));
        state.LIZIZ(C659610PnI.LIZ(C2371271HlK.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 59));
        state.LIZIZ(C659610PnI.LIZ(C2371321HlP.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 60));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1625410sI4 cardShowFailure = (AbstractC1625410sI4) obj;
        Intrinsics.checkNotNullParameter(cardShowFailure, "cardShowFailure");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("explain card show failed, reason: ");
        sb.append(cardShowFailure.LIZ);
        sb.append(", msg: ");
        sb.append(cardShowFailure.LIZIZ);
        C268930AZc.LIZJ("AnchorExplainCardContextService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2371271HlK.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 66));
        state.LIZIZ(C659610PnI.LIZ(C2371341HlR.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 67));
        state.LIZIZ(C659610PnI.LIZ(C2371321HlP.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 68));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            LowInteractiveScenario lowInteractiveScenario = LowInteractiveTrigger.LIZ;
            if (lowInteractiveScenario != null) {
                lowInteractiveScenario.LJJJIL().LIZIZ().post(new C1IB4(lowInteractiveScenario));
            }
        } else {
            LowInteractiveScenario lowInteractiveScenario2 = LowInteractiveTrigger.LIZ;
            if (lowInteractiveScenario2 != null) {
                lowInteractiveScenario2.LJJJJI();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1626420sJh initLifeCycleCallback = (C1626420sJh) obj;
        Intrinsics.checkNotNullParameter(initLifeCycleCallback, "$this$initLifeCycleCallback");
        initLifeCycleCallback.LIZ = AFLambdaS350S0000000_52.get$arr$(102);
        initLifeCycleCallback.LIZIZ = AFLambdaS350S0000000_52.get$arr$(103);
        initLifeCycleCallback.LIZJ = AFLambdaS350S0000000_52.get$arr$(104);
        initLifeCycleCallback.LIZLLL = AFLambdaS350S0000000_52.get$arr$(105);
        initLifeCycleCallback.LJ = AFLambdaS350S0000000_52.get$arr$(106);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1625410sI4 cardShowFailure = (AbstractC1625410sI4) obj;
        Intrinsics.checkNotNullParameter(cardShowFailure, "cardShowFailure");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("important card show failed, reason: ");
        sb.append(cardShowFailure.LIZ);
        sb.append(", msg: ");
        sb.append(cardShowFailure.LIZIZ);
        C268930AZc.LIZJ("AudienceImportantCardContextService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1626420sJh initLifeCycleCallback = (C1626420sJh) obj;
        Intrinsics.checkNotNullParameter(initLifeCycleCallback, "$this$initLifeCycleCallback");
        initLifeCycleCallback.LIZ = AFLambdaS350S0000000_52.get$arr$(107);
        initLifeCycleCallback.LIZIZ = AFLambdaS350S0000000_52.get$arr$(108);
        initLifeCycleCallback.LIZJ = AFLambdaS350S0000000_52.get$arr$(109);
        initLifeCycleCallback.LIZLLL = AFLambdaS350S0000000_52.get$arr$(110);
        initLifeCycleCallback.LJ = AFLambdaS350S0000000_52.get$arr$(111);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1625410sI4 cardShowFailure = (AbstractC1625410sI4) obj;
        Intrinsics.checkNotNullParameter(cardShowFailure, "cardShowFailure");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("minigame explain card show fail, reason: ");
        sb.append(cardShowFailure.LIZ);
        sb.append(", msg: ");
        sb.append(cardShowFailure.LIZIZ);
        C268930AZc.LIZJ("AudienceExplainCardContextService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "是否展示过大字简明模式弹窗";
        item.LIZIZ(String.valueOf(C1IQS.LIZ.getBoolean("fontDialogHasShowed", false)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "抖音超大字号策略优化收益回捞";
        item.LIZIZ(String.valueOf(ABManager.getInstance().getIntValue(true, "large_font_scale_classify_from", 31744, 0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        String str;
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "设备屏幕类型";
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            str = "平板";
        } else {
            str = "普通手机";
        }
        item.LIZIZ = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "分辨率";
        int[] screenSize = ScreenUtils.getScreenSize();
        Intrinsics.checkNotNullExpressionValue(screenSize, "getScreenSize(...)");
        item.LIZIZ(ArraysKt___ArraysKt.joinToString$default(screenSize, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS356S0000000_4.get$arr$(664), 30, (Object) null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "宽高dp";
        int[] screenSize = ScreenUtils.getScreenSize();
        Intrinsics.checkNotNullExpressionValue(screenSize, "getScreenSize(...)");
        item.LIZIZ(ArraysKt___ArraysKt.joinToString$default(screenSize, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS353S0000000_1.get$arr$(LivePhotoEditExperiments.DEFAULT), 30, (Object) null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        AbstractC1625410sI4 cardShowFailure = (AbstractC1625410sI4) obj;
        Intrinsics.checkNotNullParameter(cardShowFailure, "cardShowFailure");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFail ");
        sb.append(cardShowFailure.LIZIZ);
        ALogger.e("WelfareCommonCard", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "Density";
        item.LIZIZ(String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "当前端内字号倍率";
        Keva keva = FontUserSetting.LIZ;
        item.LIZIZ(String.valueOf(FontUserSetting.LJIIIIZZ.getFontScale()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "当前端内视图倍率";
        Keva keva = FontUserSetting.LIZ;
        item.LIZIZ(String.valueOf(FontUserSetting.LJIIIIZZ.getViewZoom()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "当前系统视图倍率";
        item.LIZIZ(String.valueOf(((Number) SystemFontStatus.LIZIZ.getValue()).floatValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "个别场景差异化倍率";
        Keva keva = FontUserSetting.LIZ;
        item.LIZIZ(String.valueOf(FontUserSetting.LJIIIIZZ.getSpecialScale()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "大字简明模式档位";
        Keva keva = FontUserSetting.LIZ;
        String strValueOf = String.valueOf(FontUserSetting.LJI);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        item.LIZIZ = strValueOf;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        C1IQR item = (C1IQR) obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        item.getClass();
        item.LIZ = "字体大小档位";
        Keva keva = FontUserSetting.LIZ;
        String strValueOf = String.valueOf(FontUserSetting.LJII);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        item.LIZIZ = strValueOf;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2371271HlK.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 61));
        state.LIZIZ(C659610PnI.LIZ(C2371331HlQ.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 62));
        state.LIZIZ(C659610PnI.LIZ(C2371311HlO.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 63));
        state.LIZIZ(C659610PnI.LIZ(C2371301HlN.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 64));
        state.LIZIZ(C659610PnI.LIZ(C2371321HlP.class), new ALambdaS988S0100000_52(state, (StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh>) 65));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        Activity activity = (Activity) obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ActivityFinishFpsReporter.LIZIZ && ActivityFinishFpsReporter.LIZ == null) {
            ActivityFinishFpsReporter.LIZ = activity.getClass().getSimpleName();
            ActivityFinishFpsReporter.LIZLLL = activity.hashCode();
            int i = ActivityFinishFpsReporter.LIZLLL;
            String str = ActivityFinishFpsReporter.LIZ;
            if (i == ActivityFinishFpsReporter.LIZLLL && ActivityFinishFpsReporter.LIZIZ) {
                FpsMonitorFactory.Companion.getClass();
                FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("activity_finish");
                if (fpsMonitorLIZ != null) {
                    Intrinsics.checkNotNull("to_activity");
                    fpsMonitorLIZ.LIZ(str, "to_activity");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS412S0000000_52 aFLambdaS412S0000000_52, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Keva keva = ScreenInBurnManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("POSTION_$");
        sb.append(ScreenInBurnManager.LIZLLL);
        long j = keva.getLong(StringBuilderCache.release(sb), 0L) + jLongValue;
        long[] jArr = ScreenInBurnManager.LIZJ;
        int i = ScreenInBurnManager.LIZLLL;
        jArr[i] = jArr[i] + j;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("POSTION_$");
        sb2.append(ScreenInBurnManager.LIZLLL);
        keva.storeLong(StringBuilderCache.release(sb2), j);
        int iLIZIZ = ScreenInBurnManager.LIZIZ();
        InterfaceC2254961D7r interfaceC2254961D7rLJIIIZ = C2209831BUc.LJIIIZ();
        if (interfaceC2254961D7rLJIIIZ != null) {
            interfaceC2254961D7rLJIIIZ.lw0(iLIZIZ);
        }
        return Unit.INSTANCE;
    }
}
