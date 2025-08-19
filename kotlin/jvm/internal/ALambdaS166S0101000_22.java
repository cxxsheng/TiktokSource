package kotlin.jvm.internal;

import X.C16EO;
import X.C947920afL;
import X.C948900agv;
import X.C948920agx;
import X.C948970ah2;
import X.C953000anX;
import X.C953020anZ;
import X.InterfaceC949790aiM;
import Y.ACallableS0S4201000_22;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.dislike.presenter.FeedBottomDislikeUIPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS166S0101000_22 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0101000_22(VHWidget vHWidget, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = vHWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS166S0101000_22(Function0 function0, Function0<Double> function02, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
        this.i1 = function02;
    }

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
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        ((IRoomLifecycleObserver) aLambdaS166S0101000_22.l0).onOrientationChangeV2(aLambdaS166S0101000_22.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJII(((Number) ((Function0) aLambdaS166S0101000_22.l0).invoke()).doubleValue() - aLambdaS166S0101000_22.i1));
        return c947920afL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        ((C953020anZ) aLambdaS166S0101000_22.l0).LIZLLL(aLambdaS166S0101000_22.i1);
        ((C953020anZ) aLambdaS166S0101000_22.l0).LIZJ(aLambdaS166S0101000_22.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        ((C953000anX) aLambdaS166S0101000_22.l0).LIZLLL(aLambdaS166S0101000_22.i1);
        ((C953000anX) aLambdaS166S0101000_22.l0).LIZJ(aLambdaS166S0101000_22.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        ITTLivePlayer iTTLivePlayer = ((LivePlayerClient) aLambdaS166S0101000_22.l0).getPlayerContext().f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setPreplayShow(aLambdaS166S0101000_22.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) aLambdaS166S0101000_22.l0;
        String str = absPreviewDelegateViewHolder.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        ((AbsPreviewDelegateViewHolder) aLambdaS166S0101000_22.l0).LJI();
        sb.append("RecommendDelegate");
        sb.append(".onHolderResumeP(");
        sb.append(aLambdaS166S0101000_22.i1);
        sb.append(')');
        absPreviewDelegateViewHolder.LJJIII(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((VHWidget) aLambdaS166S0101000_22.l0).getMergeTag());
        sb.append(".onHolderPause(");
        sb.append(aLambdaS166S0101000_22.i1);
        sb.append(')');
        ALogger.d("VHWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((VHWidget) aLambdaS166S0101000_22.l0).getMergeTag());
        sb.append(".onHolderPauseP(");
        sb.append(aLambdaS166S0101000_22.i1);
        sb.append(')');
        ALogger.d("VHWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((VHWidget) aLambdaS166S0101000_22.l0).getMergeTag());
        sb.append(".onHolderResume(");
        sb.append(aLambdaS166S0101000_22.i1);
        sb.append(')');
        ALogger.d("VHWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((VHWidget) aLambdaS166S0101000_22.l0).getMergeTag());
        sb.append(".onHolderResumeP(");
        sb.append(aLambdaS166S0101000_22.i1);
        sb.append(')');
        ALogger.d("VHWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJII(((((Number) ((Function0) aLambdaS166S0101000_22.l0).invoke()).doubleValue() - aLambdaS166S0101000_22.i1) - 29.0d) - 12.0d));
        return c947920afL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        if (!((PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class)).getUnusedLogOptV2()) {
            LivePlayerClient.log$default((LivePlayerClient) aLambdaS166S0101000_22.l0, "onAudioRenderStall", null, false, 6, null);
        }
        ((LivePlayerClient) aLambdaS166S0101000_22.l0).getPlayerContext().f.LJJIIJZLJL.setValue(Integer.valueOf(aLambdaS166S0101000_22.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        if (!((PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class)).getUnusedLogOptV2()) {
            LivePlayerClient.log$default((LivePlayerClient) aLambdaS166S0101000_22.l0, "onVideoRenderStall", null, false, 6, null);
        }
        ((LivePlayerClient) aLambdaS166S0101000_22.l0).getPlayerContext().f.LJJIII.setValue(Integer.valueOf(aLambdaS166S0101000_22.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) aLambdaS166S0101000_22.l0;
        String str = absPreviewDelegateViewHolder.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        ((AbsPreviewDelegateViewHolder) aLambdaS166S0101000_22.l0).LJI();
        sb.append("RecommendDelegate");
        sb.append(".onHolderPause(");
        sb.append(aLambdaS166S0101000_22.i1);
        sb.append(')');
        absPreviewDelegateViewHolder.LJJIII(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) aLambdaS166S0101000_22.l0;
        String str = absPreviewDelegateViewHolder.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        ((AbsPreviewDelegateViewHolder) aLambdaS166S0101000_22.l0).LJI();
        sb.append("RecommendDelegate");
        sb.append(".onHolderPauseP(");
        sb.append(aLambdaS166S0101000_22.i1);
        sb.append(')');
        absPreviewDelegateViewHolder.LJJIII(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) aLambdaS166S0101000_22.l0;
        String str = absPreviewDelegateViewHolder.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        ((AbsPreviewDelegateViewHolder) aLambdaS166S0101000_22.l0).LJI();
        sb.append("RecommendDelegate");
        sb.append(".onHolderResume(");
        sb.append(aLambdaS166S0101000_22.i1);
        sb.append(')');
        absPreviewDelegateViewHolder.LJJIII(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(aLambdaS166S0101000_22.i1));
        c947920afL.LJJIIJ(RelaxFrameworkKt.LJJIII(16));
        c947920afL.LJJIIZ(RelaxFrameworkKt.LJJIII(16));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c948900agvInvoke.LJIIL(new ALambdaS906S0100000_22((Function1) aLambdaS166S0101000_22.l0, (Function1<? super String, Unit>) 37));
        c948900agvInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(NitaOptAB.OPEN_ALL));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        boolean zBooleanValue;
        int i = aLambdaS166S0101000_22.i1;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS166S0101000_22.l0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((ArrayList) objectRef.element).get(i2);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.relax.relaxframework.RxMatchImpl");
            C948970ah2 c948970ah2 = (C948970ah2) obj;
            Boolean bool = c948970ah2.LIZIZ;
            Function0<Boolean> function0 = c948970ah2.LIZJ;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else if (function0 != null) {
                Boolean boolInvoke = function0.invoke();
                Intrinsics.checkNotNull(boolInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = boolInvoke.booleanValue();
            } else {
                continue;
            }
            if (zBooleanValue) {
                return Integer.valueOf(i2);
            }
        }
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS166S0101000_22 aLambdaS166S0101000_22) {
        Aweme awemeLJJIJLIJ;
        if (((FeedBottomDislikeUIPresenter) aLambdaS166S0101000_22.l0).getQuery().LJJIJIL().isShown() && (awemeLJJIJLIJ = ((FeedBottomDislikeUIPresenter) aLambdaS166S0101000_22.l0).LJJIJLIJ()) != null) {
            String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) ((FeedBottomDislikeUIPresenter) aLambdaS166S0101000_22.l0).getQuery().LJIIJ(R.id.b_o_res_0x7f0a1307).LJJIJIL());
            String strLJJIIZ = C16EO.LJJIIZ(((FeedBottomDislikeUIPresenter) aLambdaS166S0101000_22.l0).i, awemeLJJIJLIJ);
            String str = "";
            if (strLJJIIZ == null) {
                strLJJIIZ = "";
            }
            FeedBottomDislikeUIPresenter feedBottomDislikeUIPresenter = (FeedBottomDislikeUIPresenter) aLambdaS166S0101000_22.l0;
            String str2 = feedBottomDislikeUIPresenter.h;
            if (str2 != null) {
                str = str2;
            }
            Task.call(new ACallableS0S4201000_22(str, feedBottomDislikeUIPresenter.q, awemeLJJIJLIJ, strLIZLLL, strLJJIIZ, feedBottomDislikeUIPresenter, aLambdaS166S0101000_22.i1, 0), MobClickHelper.getExecutorService());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS166S0101000_22(int i, int i2, Function1<? super Function1<? super Double, Double>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS166S0101000_22(int i, int i2, Ref.ObjectRef<ArrayList<InterfaceC949790aiM>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0101000_22(IRoomLifecycleObserver iRoomLifecycleObserver, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = iRoomLifecycleObserver;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0101000_22(C953020anZ c953020anZ, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c953020anZ;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0101000_22(AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = absPreviewDelegateViewHolder;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0101000_22(C953000anX c953000anX, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c953000anX;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0101000_22(FeedBottomDislikeUIPresenter feedBottomDislikeUIPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = feedBottomDislikeUIPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0101000_22(LivePlayerClient livePlayerClient, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = livePlayerClient;
        this.i1 = i;
    }
}
