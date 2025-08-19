package kotlin.jvm.internal;

import X.C04YG;
import X.C06XK;
import X.C0BPZ;
import X.C1621630sBy;
import X.C1876407Gl;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayManager;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.widget.ScreenShotShareDialog;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS58S0201000_3 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS58S0201000_3 aLambdaS58S0201000_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS58S0201000_3((View) aLambdaS58S0201000_3.l0, (ScreenShotShareDialog) aLambdaS58S0201000_3.l1, aLambdaS58S0201000_3.i2, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S0201000_3 aLambdaS58S0201000_3, Object obj) {
        Throwable th = (Throwable) obj;
        if (aLambdaS58S0201000_3.i2 == 5) {
            ((PaidReplayManager) aLambdaS58S0201000_3.l1).d.LIZJ.setValue(Boolean.TRUE);
        }
        ((Function0) aLambdaS58S0201000_3.l0).invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ping error! type : ");
        sb.append(aLambdaS58S0201000_3.i2);
        sb.append(" , ");
        sb.append(th.getMessage());
        ALogger.i("PaidReplayLogTag", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS58S0201000_3 aLambdaS58S0201000_3, Object obj) {
        C06XK c06xkProvideVSPlayerViewControlService;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1876407Gl c1876407Gl = (C1876407Gl) aLambdaS58S0201000_3.l1;
        int iLJIIIZ = aLambdaS58S0201000_3.i2;
        View view = (View) aLambdaS58S0201000_3.l0;
        c1876407Gl.getClass();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c1876407Gl.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null) {
            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
            if (iVSPlayerService != null) {
                c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(c1876407Gl.dataCenter);
            } else {
                c06xkProvideVSPlayerViewControlService = null;
            }
            if (zBooleanValue) {
                iLJIIIZ += (int) UtilityKotlinExtentionsKt.LJIIIZ(roomContextLIZLLL.P);
                if (c06xkProvideVSPlayerViewControlService != null) {
                    PlayerViewControl.KEY key = PlayerViewControl.KEY.PaidTempCardContainer;
                    PlayerViewControl.Type type = PlayerViewControl.Type.BOTTOM;
                    c06xkProvideVSPlayerViewControlService.LIZLLL(C1621630sBy.LJJIJ(iLJIIIZ) - roomContextLIZLLL.P, view, null, key, PlayerViewControl.Style.ATTACH, type, false, false, false);
                    if (c06xkProvideVSPlayerViewControlService != null && !c06xkProvideVSPlayerViewControlService.getVisibilityStatus()) {
                        c06xkProvideVSPlayerViewControlService.LIZ(PlayerViewControl.KEY.PaidTempCardContainer, false);
                    }
                }
            } else if (c06xkProvideVSPlayerViewControlService != null) {
                c06xkProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PaidTempCardContainer);
            }
            if (iLJIIIZ >= 0) {
                UIUtils.updateLayoutMargin(view, -3, -3, -3, iLJIIIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS58S0201000_3 aLambdaS58S0201000_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((View) aLambdaS58S0201000_3.l0));
        play.setStartDelay(((ScreenShotShareDialog) aLambdaS58S0201000_3.l1).firstEnterDelay.longValue() + (((ScreenShotShareDialog) aLambdaS58S0201000_3.l1).itemEnterInterval.longValue() * aLambdaS58S0201000_3.i2));
        Long l = ((ScreenShotShareDialog) aLambdaS58S0201000_3.l1).itemEnterDuration;
        Intrinsics.checkNotNullExpressionValue(l, "access$getItemEnterDuration$p(...)");
        play.setDuration(l.longValue());
        float f = (float) 0.25d;
        play.setInterpolator(new C0BPZ(f, (float) 0.1d, f, (float) 1.0d));
        play.alpha(new float[]{0.0f, 1.0f}, null);
        play.translationY(new float[]{UtilityKotlinExtentionsKt.LJIIJ(43), 0.0f}, null);
        play.scaleX(new float[]{0.8f, 1.0f}, null);
        play.scaleY(new float[]{0.8f, 1.0f}, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0201000_3(C1876407Gl c1876407Gl, int i, View view, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1876407Gl;
        this.i2 = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0201000_3(View view, ScreenShotShareDialog screenShotShareDialog, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = view;
        this.l1 = screenShotShareDialog;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS58S0201000_3(int i, int i2, PaidReplayManager paidReplayManager, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = paidReplayManager;
    }
}
