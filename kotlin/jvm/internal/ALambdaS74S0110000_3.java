package kotlin.jvm.internal;

import X.C07IR;
import X.C07RS;
import X.C1428350nAE;
import X.C1567305y8;
import X.C1610470rty;
import X.C1619206Fn;
import X.C1621630sBy;
import X.C1673606aB;
import X.C1696306dq;
import X.C1700406eV;
import X.C1703106ew;
import X.C1726906im;
import X.C1886307Kg;
import X.C1886407Kh;
import X.C1963307fo;
import X.C849740XEz;
import Y.AActionS571S0100000_3;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.setting.PreviewAudioSubtitleSettingItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.admin.presenter.AdminPresenter;
import com.bytedance.android.livesdk.chatroom.model.interact.AudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentPresenter;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuInputWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuSendWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_inject_api.model.SendReplayTextEvent;
import com.bytedance.android.livesdk.dislike.action.RecommendToFriendsAction;
import com.bytedance.android.livesdk.microom.enhance.MicRoomAnchorFollowEnhance;
import com.bytedance.android.livesdk.microom.enhance.MicRoomRowOneFollowEnhance;
import com.bytedance.android.livesdk.microom.enhance.NormalRoomMicListWidget;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes34.dex */
public class ALambdaS74S0110000_3 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(boolean z, C1567305y8 c1567305y8, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c1567305y8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(boolean z, ReplayDanmakuInputWidget replayDanmakuInputWidget, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = replayDanmakuInputWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(boolean z, ReplayDanmakuSendWidget replayDanmakuSendWidget, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = replayDanmakuSendWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(boolean z, MicRoomAnchorFollowEnhance micRoomAnchorFollowEnhance, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = micRoomAnchorFollowEnhance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(boolean z, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = dataCenter;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        Throwable th = (Throwable) obj;
        C07IR c07ir = ((AdminPresenter) aLambdaS74S0110000_3.l0).LIZ;
        if (c07ir != null) {
            c07ir.a1(aLambdaS74S0110000_3.z1, (Exception) th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        C1726906im param = (C1726906im) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        if (aLambdaS74S0110000_3.z1) {
            ((ReplayDanmakuSendWidget) aLambdaS74S0110000_3.l0).f.onSendMessage(param.LIZ, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        RecommendToFriendsAction recommendToFriendsAction = (RecommendToFriendsAction) aLambdaS74S0110000_3.l0;
        recommendToFriendsAction.LJFF = aLambdaS74S0110000_3.z1;
        recommendToFriendsAction.LIZIZ(v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        ((PreviewAudioSubtitleSettingItem) aLambdaS74S0110000_3.l0).f5641t = false;
        if (aLambdaS74S0110000_3.z1) {
            LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ().setStatus(AudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue());
        } else {
            LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ().setStatus(AudioSubtitleContent.SwitchStatus.SWITCH_OFF.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        String strLJJIII;
        Throwable th = (Throwable) obj;
        ((PreviewAudioSubtitleSettingItem) aLambdaS74S0110000_3.l0).f5641t = false;
        if (th == null || (strLJJIII = C1428350nAE.LIZIZ(th)) == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2e2);
        }
        ToastUtil.centerToast(strLJJIII);
        C849740XEz c849740XEzListAdapter = ((PreviewAudioSubtitleSettingItem) aLambdaS74S0110000_3.l0).s.listAdapter();
        if (c849740XEzListAdapter != null) {
            C07RS.LIZIZ(c849740XEzListAdapter, (PreviewAudioSubtitleSettingItem) aLambdaS74S0110000_3.l0, !aLambdaS74S0110000_3.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.setDuration(250L);
        together.play(new ALambdaS887S0100000_3((MicRoomAnchorFollowEnhance) aLambdaS74S0110000_3.l0, 822));
        together.play(new ALambdaS74S0110000_3(aLambdaS74S0110000_3.z1, (MicRoomAnchorFollowEnhance) aLambdaS74S0110000_3.l0, 9));
        together.play(new ALambdaS74S0110000_3((MicRoomAnchorFollowEnhance) aLambdaS74S0110000_3.l0, aLambdaS74S0110000_3.z1, 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        float f;
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        View view = ((MicRoomRowOneFollowEnhance) aLambdaS74S0110000_3.l0).LIZJ;
        if (view != null) {
            boolean z = aLambdaS74S0110000_3.z1;
            float f2 = 1.0f;
            if (z) {
                f = 1.0f;
                f2 = 0.8f;
            } else {
                f = 0.8f;
            }
            play.setTargets(CollectionsKt__CollectionsJVMKt.listOf(view));
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            play.scale(new float[]{f, f2}, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.play(new ALambdaS74S0110000_3((MicRoomRowOneFollowEnhance) aLambdaS74S0110000_3.l0, aLambdaS74S0110000_3.z1, 12));
        together.play(new ALambdaS74S0110000_3((MicRoomRowOneFollowEnhance) aLambdaS74S0110000_3.l0, aLambdaS74S0110000_3.z1, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.setOnStart(new ALambdaS118S0110000_3((MicRoomRowOneFollowEnhance) aLambdaS74S0110000_3.l0, aLambdaS74S0110000_3.z1, 6));
        quickAnimate.setOnEnd(new ALambdaS118S0110000_3(aLambdaS74S0110000_3.z1, (MicRoomRowOneFollowEnhance) aLambdaS74S0110000_3.l0, 7));
        quickAnimate.setDuration(1000L);
        quickAnimate.together(new ALambdaS74S0110000_3((MicRoomRowOneFollowEnhance) aLambdaS74S0110000_3.l0, aLambdaS74S0110000_3.z1, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        MicRoomRowOneFollowEnhance micRoomRowOneFollowEnhance = (MicRoomRowOneFollowEnhance) aLambdaS74S0110000_3.l0;
        boolean z = aLambdaS74S0110000_3.z1;
        micRoomRowOneFollowEnhance.getClass();
        ALambdaS74S0110000_3 aLambdaS74S0110000_32 = new ALambdaS74S0110000_3(micRoomRowOneFollowEnhance, z, 15);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS74S0110000_32, C1610470rty.LIZ());
        CompositeDisposable compositeDisposable = micRoomRowOneFollowEnhance.LJ;
        if (compositeDisposable != null) {
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS571S0100000_3(controllerLIZIZ, 15)), compositeDisposable);
        }
        controllerLIZIZ.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        float f;
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        NormalRoomMicListWidget normalRoomMicListWidget = (NormalRoomMicListWidget) aLambdaS74S0110000_3.l0;
        View view = normalRoomMicListWidget.c;
        if (view != null) {
            boolean z = aLambdaS74S0110000_3.z1;
            float fJg = normalRoomMicListWidget.Jg();
            if (z) {
                f = 0.0f;
            } else {
                f = fJg;
                fJg = 0.0f;
            }
            play.setTargets(CollectionsKt__CollectionsJVMKt.listOf(view));
            play.width(new float[]{f, fJg}, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        Episode episodeLJI;
        IRoomAuthStatus roomAuthStatus;
        C1700406eV it = (C1700406eV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1673606aB c1673606aB = it.LIZ;
        boolean z = true;
        if (c1673606aB instanceof C1673606aB) {
            Intrinsics.checkNotNull(c1673606aB, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.LocalIcon");
            if (C1703106ew.LIZ[c1673606aB.i.ordinal()] == 1 && (aLambdaS74S0110000_3.z1 || ((episodeLJI = DataCenterExtensionsKt.LJI((DataCenter) aLambdaS74S0110000_3.l0)) != null && (roomAuthStatus = episodeLJI.getRoomAuthStatus()) != null && roomAuthStatus.isDisableSelectionAlbum()))) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        int i;
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        int i2 = 70;
        if (aLambdaS74S0110000_3.z1) {
            i = 0;
        } else {
            i = 70;
            i2 = 0;
        }
        final int iLJ = C1621630sBy.LJ(R.color.__res_0x7f0620c6);
        final int iLJ2 = C1621630sBy.LJ(R.color.__res_0x7f0620c5);
        final MicRoomAnchorFollowEnhance micRoomAnchorFollowEnhance = (MicRoomAnchorFollowEnhance) aLambdaS74S0110000_3.l0;
        play.intValues(new int[]{i, i2}, null, new Function2<View, Integer, Unit>() { // from class: com.bytedance.android.livesdk.microom.enhance.MicRoomAnchorFollowEnhance$startAnimation$animator$1$3$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num) {
                GradientDrawable gradientDrawable;
                int iIntValue = num.intValue();
                View view2 = micRoomAnchorFollowEnhance.LIZIZ;
                Drawable background = null;
                if (view2 != null) {
                    background = view2.getBackground();
                }
                if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                    MicRoomAnchorFollowEnhance micRoomAnchorFollowEnhance2 = micRoomAnchorFollowEnhance;
                    int i3 = iLJ;
                    int i4 = iLJ2;
                    gradientDrawable.mutate();
                    micRoomAnchorFollowEnhance2.getClass();
                    gradientDrawable.setColors(new int[]{MicRoomAnchorFollowEnhance.LIZ(iIntValue, i3), MicRoomAnchorFollowEnhance.LIZ(iIntValue, i4)});
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        int width;
        float f;
        int width2;
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        MicRoomAnchorFollowEnhance micRoomAnchorFollowEnhance = (MicRoomAnchorFollowEnhance) aLambdaS74S0110000_3.l0;
        View view = micRoomAnchorFollowEnhance.LIZJ;
        if (view != null) {
            float f2 = 0.0f;
            if (aLambdaS74S0110000_3.z1) {
                f = 0.0f;
                View view2 = micRoomAnchorFollowEnhance.LIZLLL;
                if (view2 != null) {
                    width2 = view2.getWidth();
                } else {
                    width2 = 0;
                }
                f2 = width2;
            } else {
                View view3 = micRoomAnchorFollowEnhance.LIZLLL;
                if (view3 != null) {
                    width = view3.getWidth();
                } else {
                    width = 0;
                }
                f = width;
            }
            play.setTargets(CollectionsKt__CollectionsJVMKt.listOf(view));
            play.width(new float[]{f, f2}, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        float f;
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        TextView textView = ((MicRoomRowOneFollowEnhance) aLambdaS74S0110000_3.l0).LIZLLL;
        if (textView != null) {
            boolean z = aLambdaS74S0110000_3.z1;
            float f2 = 1.0f;
            if (z) {
                f = 1.0f;
                f2 = 1.2f;
            } else {
                f = 1.2f;
            }
            play.setTargets(CollectionsKt__CollectionsJVMKt.listOf(textView));
            textView.setPivotX(0.0f);
            textView.setPivotY(textView.getHeight());
            play.scale(new float[]{f, f2}, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        CompositeDisposable compositeDisposable;
        if (((C1886407Kh) aLambdaS74S0110000_3.l0).f1249m.isEmpty()) {
            CompositeDisposable compositeDisposable2 = ((C1886407Kh) aLambdaS74S0110000_3.l0).k;
            if (compositeDisposable2 != null && !compositeDisposable2.isDisposed() && (compositeDisposable = ((C1886407Kh) aLambdaS74S0110000_3.l0).k) != null) {
                compositeDisposable.dispose();
            }
        } else {
            ALogger.i(((C1886407Kh) aLambdaS74S0110000_3.l0).g, "schedule load annie in interval task.");
            C1886307Kg c1886307KgPop = ((C1886407Kh) aLambdaS74S0110000_3.l0).f1249m.pop();
            if (aLambdaS74S0110000_3.z1 && c1886307KgPop.LJ) {
                String str = ((C1886407Kh) aLambdaS74S0110000_3.l0).g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("skip preload ");
                sb.append(c1886307KgPop.LIZJ);
                sb.append(" due to disablePreload");
                ALogger.i(str, StringBuilderCache.release(sb));
                ((C1886407Kh) aLambdaS74S0110000_3.l0).LJJII();
            } else {
                ((C1886407Kh) aLambdaS74S0110000_3.l0).LJJIFFI(c1886307KgPop.LIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        ElementConstraint constraint = (ElementConstraint) obj;
        Intrinsics.checkNotNullParameter(constraint, "$this$constraint");
        constraint.LJIIJ(AFLambdaS355S0000000_3.get$arr$(52));
        constraint.LJIIL(((MiddlewareBaseLayerContext) aLambdaS74S0110000_3.l0).getElementList().getShadowPlayer(), new ALambdaS14S0010000_3(aLambdaS74S0110000_3.z1, 0));
        constraint.LJI(((MiddlewareBaseLayerContext) aLambdaS74S0110000_3.l0).getElementList().getShadowPlayer(), AFLambdaS355S0000000_3.get$arr$(53));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        ElementConstraint constraint = (ElementConstraint) obj;
        Intrinsics.checkNotNullParameter(constraint, "$this$constraint");
        constraint.LJIIJ(new ALambdaS887S0100000_3((MiddlewareBaseLayerContext) aLambdaS74S0110000_3.l0, 131));
        constraint.LJI(((MiddlewareBaseLayerContext) aLambdaS74S0110000_3.l0).getElementList().getLandscapeNavigator(), new ALambdaS887S0100000_3((MiddlewareBaseLayerContext) aLambdaS74S0110000_3.l0, 132));
        if (C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) aLambdaS74S0110000_3.l0)) {
            constraint.LJIIL(((MiddlewareBaseLayerContext) aLambdaS74S0110000_3.l0).getElementList().getLandscapeNavigator(), null);
        } else {
            constraint.LJIIL(ElementType.LIZLLL, new ALambdaS14S0010000_3(aLambdaS74S0110000_3.z1, 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS74S0110000_3 r2, java.lang.Object r3) {
        /*
            com.bytedance.android.live.core.tetris.layer.view.ElementConstraint r3 = (com.bytedance.android.live.core.tetris.layer.view.ElementConstraint) r3
            java.lang.String r0 = "$this$constraint"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 662(0x296, float:9.28E-43)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r0 = kotlin.jvm.internal.AFLambdaS355S0000000_3.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r0 = (kotlin.jvm.internal.AFLambdaS355S0000000_3) r0
            r3.LJIIJ(r0)
            boolean r0 = r2.z1
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r2.l0
            X.05y8 r0 = (X.C1567305y8) r0
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext$MiddlewareElements r0 = r0.getElementList()
            com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r1 = r0.getMatchLandPlayControl()
            r0 = 663(0x297, float:9.29E-43)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r0 = kotlin.jvm.internal.AFLambdaS355S0000000_3.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r0 = (kotlin.jvm.internal.AFLambdaS355S0000000_3) r0
            r3.LJII(r1, r0)
        L2d:
            java.lang.Object r0 = r2.l0
            X.05y8 r0 = (X.C1567305y8) r0
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext$MiddlewareElements r0 = r0.getElementList()
            com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType r1 = r0.getShadowPlayer()
            r0 = 665(0x299, float:9.32E-43)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r0 = kotlin.jvm.internal.AFLambdaS355S0000000_3.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r0 = (kotlin.jvm.internal.AFLambdaS355S0000000_3) r0
            r3.LIZ(r1, r0)
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 != 0) goto L77
            com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil r1 = com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil.INSTANCE
            java.lang.Class<X.06FZ> r0 = X.C06FZ.class
            java.lang.Object r1 = r1.provideService(r0)
            X.06FZ r1 = (X.C06FZ) r1
            if (r1 == 0) goto L8a
            java.lang.Object r0 = r2.l0
            X.05y8 r0 = (X.C1567305y8) r0
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.getDataCenter()
            boolean r1 = r1.LIZJ(r0)
            r0 = 1
            if (r1 != r0) goto L8a
        L65:
            r1 = 0
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r2.l0
            X.05y8 r0 = (X.C1567305y8) r0
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext$MiddlewareElements r0 = r0.getElementList()
            com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r0 = r0.getVsLandscapeResetPlayerView()
            r3.LJIIIIZZ(r0, r1)
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7a:
            java.lang.Object r0 = r2.l0
            X.05y8 r0 = (X.C1567305y8) r0
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext$MiddlewareElements r0 = r0.getElementList()
            com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r0 = r0.getToolbar()
            r3.LJIIIIZZ(r0, r1)
            goto L77
        L8a:
            r0 = 0
            goto L65
        L8c:
            java.lang.Object r0 = r2.l0
            X.05y8 r0 = (X.C1567305y8) r0
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext$MiddlewareElements r0 = r0.getElementList()
            com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType r1 = r0.getShadowPlayer()
            r0 = 664(0x298, float:9.3E-43)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r0 = kotlin.jvm.internal.AFLambdaS355S0000000_3.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r0 = (kotlin.jvm.internal.AFLambdaS355S0000000_3) r0
            r3.LJI(r1, r0)
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS74S0110000_3.invoke$19(kotlin.jvm.internal.ALambdaS74S0110000_3, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS74S0110000_3 aLambdaS74S0110000_3, Object obj) {
        ReplayCommentPresenter replayCommentPresenter;
        C1726906im param = (C1726906im) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        if (aLambdaS74S0110000_3.z1) {
            ReplayDanmakuInputWidget replayDanmakuInputWidget = (ReplayDanmakuInputWidget) aLambdaS74S0110000_3.l0;
            String str = param.LIZ;
            replayDanmakuInputWidget.getClass();
            if (!C1696306dq.LIZ().isLogin()) {
                VideoContext videoContext = VideoContext.getVideoContext(replayDanmakuInputWidget.context);
                if (videoContext != null && videoContext.isFullScreen()) {
                    videoContext.exitFullScreen();
                }
                C1696306dq.LIZ().LIZLLL(replayDanmakuInputWidget.context, C1621630sBy.LJJIII(R.string.__res_0x7f11ad97), "comment_live", null, null, null, -1).compose(replayDanmakuInputWidget.getAutoUnbindTransformer()).subscribe(new LiveEmptyObserver());
            } else if (!C1696306dq.LIZ().LJIILIIL() && (replayCommentPresenter = replayDanmakuInputWidget.h) != null) {
                SendReplayTextEvent.Sender sender = SendReplayTextEvent.Sender.CommentWidget;
                String str2 = replayDanmakuInputWidget.i;
                replayDanmakuInputWidget.j.getClass();
                HashMap map = new HashMap();
                map.put("live.intent.extra.ENTER_LIVE_SOURCE", str2);
                map.put("vs_welcome_comment", Boolean.FALSE);
                SendReplayTextEvent sendReplayTextEvent = new SendReplayTextEvent();
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                sendReplayTextEvent.LIZ = str;
                Intrinsics.checkNotNull(sender);
                Intrinsics.checkNotNullParameter(sender, "<set-?>");
                sendReplayTextEvent.LIZIZ = sender;
                sendReplayTextEvent.LIZJ = map;
                replayCommentPresenter.LJII(sendReplayTextEvent);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(MicRoomRowOneFollowEnhance micRoomRowOneFollowEnhance, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = micRoomRowOneFollowEnhance;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(MicRoomAnchorFollowEnhance micRoomAnchorFollowEnhance, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = micRoomAnchorFollowEnhance;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(NormalRoomMicListWidget normalRoomMicListWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = normalRoomMicListWidget;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(AdminPresenter adminPresenter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = adminPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(RecommendToFriendsAction recommendToFriendsAction, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = recommendToFriendsAction;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(PreviewAudioSubtitleSettingItem previewAudioSubtitleSettingItem, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = previewAudioSubtitleSettingItem;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(C1886407Kh c1886407Kh, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1886407Kh;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0110000_3(MiddlewareBaseLayerContext middlewareBaseLayerContext, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = middlewareBaseLayerContext;
        this.z1 = z;
    }
}
