package kotlin.jvm.internal;

import X.AbstractC1587520rIx;
import X.AbstractC1625090sHY;
import X.C1449970nj6;
import X.C1558305wg;
import X.C1587060rID;
import X.C1599270rbu;
import X.C1600430rdm;
import X.C1600910reY;
import X.C1617590s5S;
import X.C1623620sFB;
import X.C1644710snC;
import X.C1651220sxh;
import X.InterfaceC1581150r8g;
import X.InterfaceC1587490rIu;
import X.InterfaceC1587600rJ5;
import X.InterfaceC1591530rPQ;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.model.data.LinkerGuestInviteContent;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.livesdk.arch.lifecycle.ITbLifecycle;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.IPSHighlightCompLifecycle$State;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelAnimManager;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionEnum;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class AFLambdaS445S0000000_32 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(32);
    public final int $t;

    public static AFLambdaS445S0000000_32 get$arr$(int i) {
        AFLambdaS445S0000000_32 aFLambdaS445S0000000_32 = (AFLambdaS445S0000000_32) arr$.get(i);
        if (aFLambdaS445S0000000_32 != null) {
            return aFLambdaS445S0000000_32;
        }
        arr$.compareAndSet(i, null, new AFLambdaS445S0000000_32(i));
        return (AFLambdaS445S0000000_32) arr$.get(i);
    }

    public static final Object invoke$0(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object newValue) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return newValue;
    }

    public static final Object invoke$2(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object newValue) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return newValue;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS445S0000000_32(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        return (Boolean) obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        return Integer.valueOf((int) (((C1599270rbu) obj2).LIZLLL - ((C1599270rbu) obj).LIZLLL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        AbstractC1587520rIx absTextMessage = (AbstractC1587520rIx) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(absTextMessage, "absTextMessage");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        C1558305wg data = (C1558305wg) obj2;
        Intrinsics.checkNotNullParameter((Unit) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        int i;
        long j = ((C1651220sxh) obj2).LJFF - ((C1651220sxh) obj).LJFF;
        if (j > 0) {
            i = 1;
        } else if (j == 0) {
            i = 0;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        C1644710snC o1 = (C1644710snC) obj;
        C1644710snC o2 = (C1644710snC) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Integer.valueOf(o1.LIZ - o2.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        int i;
        long j = ((C1651220sxh) obj2).LJFF - ((C1651220sxh) obj).LJFF;
        if (j > 0) {
            i = 1;
        } else if (j == 0) {
            i = 0;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        IPSHighlightCompLifecycle$State old = (IPSHighlightCompLifecycle$State) obj;
        IPSHighlightCompLifecycle$State iPSHighlightCompLifecycle$State = (IPSHighlightCompLifecycle$State) obj2;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(iPSHighlightCompLifecycle$State, "new");
        if (old == iPSHighlightCompLifecycle$State) {
            return null;
        }
        return iPSHighlightCompLifecycle$State;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        return Integer.valueOf(((ChatChannelAnimManager.AnimTask) obj2).LIZIZ.LIZIZ - ((ChatChannelAnimManager.AnimTask) obj).LIZIZ.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        return Integer.valueOf(Intrinsics.compare(((InputFunctionEnum) obj2).getPriority(), ((InputFunctionEnum) obj).getPriority()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        return Integer.valueOf(Intrinsics.compare(((InputFunctionEnum) obj2).getPriority(), ((InputFunctionEnum) obj).getPriority()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        long jLongValue = ((AbstractC1587520rIx) obj).LJIIZILJ().longValue();
        Long lLJIIZILJ = ((AbstractC1587520rIx) obj2).LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(lLJIIZILJ, "getMessageReceiveTime(...)");
        return Integer.valueOf((int) (jLongValue - lLJIIZILJ.longValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        return Integer.valueOf(Intrinsics.compare(((InterfaceC1591530rPQ) obj).getPriority(), ((InterfaceC1591530rPQ) obj2).getPriority()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        ICardLifecycle$State old = (ICardLifecycle$State) obj;
        ICardLifecycle$State iCardLifecycle$State = (ICardLifecycle$State) obj2;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(iCardLifecycle$State, "new");
        if (old == iCardLifecycle$State) {
            return null;
        }
        return iCardLifecycle$State;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        ICardLifecycle$State old = (ICardLifecycle$State) obj;
        ICardLifecycle$State iCardLifecycle$State = (ICardLifecycle$State) obj2;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(iCardLifecycle$State, "new");
        if (old == iCardLifecycle$State) {
            return null;
        }
        return iCardLifecycle$State;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        C1623620sFB c1623620sFB = (C1623620sFB) obj;
        C1623620sFB c1623620sFB2 = (C1623620sFB) obj2;
        int i = ((AbstractC1625090sHY) c1623620sFB2.LIZ).c - ((AbstractC1625090sHY) c1623620sFB.LIZ).c;
        if (i == 0) {
            i = (int) (c1623620sFB2.LIZIZ - c1623620sFB.LIZIZ);
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        C1623620sFB c1623620sFB = (C1623620sFB) obj;
        C1623620sFB c1623620sFB2 = (C1623620sFB) obj2;
        int i = ((AbstractC1625090sHY) c1623620sFB2.LIZ).c - ((AbstractC1625090sHY) c1623620sFB.LIZ).c;
        if (i == 0) {
            i = (int) (c1623620sFB2.LIZIZ - c1623620sFB.LIZIZ);
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        LivePushInfo.Env env = (LivePushInfo.Env) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(env, "env");
        if (zBooleanValue) {
            ToastUtil.centerToast("已取消自动切换");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        ITbLifecycle.State old = (ITbLifecycle.State) obj;
        ITbLifecycle.State state = (ITbLifecycle.State) obj2;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(state, "new");
        if (old == state) {
            return null;
        }
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        boolean z;
        RoomDataSync old = (RoomDataSync) obj;
        RoomDataSync roomDataSync = (RoomDataSync) obj2;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(roomDataSync, "new");
        if (old.getVersion() == roomDataSync.getVersion()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        final C1617590s5S wrapped = (C1617590s5S) obj;
        final ViewGroup container = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(wrapped, "wrapped");
        Intrinsics.checkNotNullParameter(container, "container");
        wrapped.onViewWillAttach(C1449970nj6.LIZ(container));
        container.addView(wrapped.getView());
        container.requestLayout();
        TimonTransmit.android_view_View_post(container, new Runnable() { // from class: X.0s5U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                wrapped.onViewAttached(C1449970nj6.LIZ(container));
            }
        });
        if (container.getVisibility() != 0) {
            container.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        View view = (View) obj;
        InterfaceC1581150r8g renderAction = (InterfaceC1581150r8g) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(renderAction, "renderAction");
        Object tag = view.getTag(R.id._1d__res_0x7f0ab26b);
        if (tag instanceof AbstractC1587520rIx) {
            AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) tag;
            if (abstractC1587520rIx.LIZIZ instanceof IChatMessage) {
                abstractC1587520rIx.LJJIL("default");
            }
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        boolean z;
        View view = (View) obj;
        InterfaceC1581150r8g renderAction = (InterfaceC1581150r8g) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(renderAction, "renderAction");
        Object tag = view.getTag(R.id._1d__res_0x7f0ab26b);
        if (tag instanceof AbstractC1587520rIx) {
            ((AbstractC1587520rIx) tag).LJJIL("schema");
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        int i;
        C1600910reY c1600910reY = (C1600910reY) obj;
        C1600430rdm c1600430rdm = (C1600430rdm) ((C1600910reY) obj2).LIZIZ().LJ(C1600430rdm.class);
        int i2 = 0;
        if (c1600430rdm != null) {
            i = c1600430rdm.e;
        } else {
            i = 0;
        }
        C1600430rdm c1600430rdm2 = (C1600430rdm) c1600910reY.LIZIZ().LJ(C1600430rdm.class);
        if (c1600430rdm2 != null) {
            i2 = c1600430rdm2.e;
        }
        return Integer.valueOf(i - i2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        boolean z;
        AbstractC1587520rIx abstractC1587520rIx;
        View view = (View) obj;
        InterfaceC1581150r8g renderAction = (InterfaceC1581150r8g) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(renderAction, "renderAction");
        Object tag = view.getTag(R.id._1d__res_0x7f0ab26b);
        if ((renderAction instanceof InterfaceC1587600rJ5) && (tag instanceof InterfaceC1587490rIu)) {
            if ((tag instanceof AbstractC1587520rIx) && (abstractC1587520rIx = (AbstractC1587520rIx) tag) != null) {
                C1587060rID.LIZJ(abstractC1587520rIx, "nickname");
            }
            IBaseUser user = ((InterfaceC1587600rJ5) renderAction).getUser();
            Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
            z = true;
            ((InterfaceC1587490rIu) tag).LIZ(user, ReportObject.User, true);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$28(kotlin.jvm.internal.AFLambdaS445S0000000_32 r1, java.lang.Object r2, java.lang.Object r3) {
        /*
            android.view.View r2 = (android.view.View) r2
            X.0r8g r3 = (X.InterfaceC1581150r8g) r3
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "renderAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 2131407467(0x7f0ab26b, float:1.8435986E38)
            java.lang.Object r1 = r2.getTag(r0)
            boolean r0 = r3 instanceof X.C1587910rJa
            if (r0 == 0) goto L40
            boolean r0 = r1 instanceof X.AbstractC1587520rIx
            if (r0 == 0) goto L40
            X.0rIx r1 = (X.AbstractC1587520rIx) r1
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r1.LIZIZ
            boolean r0 = r0 instanceof X.InterfaceC1587830rJS
            if (r0 == 0) goto L40
            com.bytedance.android.livesdk.rxbus.RxBus r3 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            X.0rJ4 r2 = new X.0rJ4
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r1 = r1.LIZIZ
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.ITopAggregateChatMessage"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0rJS r1 = (X.InterfaceC1587830rJS) r1
            r2.<init>(r1)
            r3.LIZ(r2)
            r0 = 1
        L3b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L40:
            r0 = 0
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS445S0000000_32.invoke$28(kotlin.jvm.internal.AFLambdaS445S0000000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$29(kotlin.jvm.internal.AFLambdaS445S0000000_32 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            android.view.View r4 = (android.view.View) r4
            X.0r8g r5 = (X.InterfaceC1581150r8g) r5
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "renderAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 2131407467(0x7f0ab26b, float:1.8435986E38)
            java.lang.Object r1 = r4.getTag(r0)
            boolean r0 = r1 instanceof X.AbstractC1587520rIx
            if (r0 == 0) goto L79
            X.0rIx r1 = (X.AbstractC1587520rIx) r1
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r5 = r1.LIZIZ
            boolean r0 = r5 instanceof com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
            if (r0 == 0) goto L79
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge r5 = (com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge) r5
            long r3 = r5.getType()
            r1 = 29
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L79
            com.bytedance.android.live.base.model.data.LinkerGuestInviteContent r0 = r5.getGuestInviteContent()
            if (r0 == 0) goto L79
            com.bytedance.android.live.base.model.data.LinkerGuestInviteContent r0 = r5.getGuestInviteContent()
            r2 = 1
            if (r0 == 0) goto L77
            com.bytedance.android.live.base.model.message.IText r0 = r0.getInviteContent()
            if (r0 == 0) goto L77
            java.util.List r0 = r0.getPieces()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r0.get(r2)
            com.bytedance.android.live.base.model.message.ITextPiece r0 = (com.bytedance.android.live.base.model.message.ITextPiece) r0
            if (r0 == 0) goto L77
            com.bytedance.android.live.base.model.message.ITextPieceUser r0 = r0.getUserValue()
            if (r0 == 0) goto L77
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
        L5d:
            com.bytedance.android.livesdk.chatroom.event.UserProfileEvent r1 = new com.bytedance.android.livesdk.chatroom.event.UserProfileEvent
            r1.<init>(r0)
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.PROFILE_PUBLIC_SCREEN
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r1.setExtraFollowParams(r0)
            com.bytedance.android.livesdk.rxbus.RxBus r0 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            r0.LIZ(r1)
        L72:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L77:
            r0 = 0
            goto L5d
        L79:
            r2 = 0
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS445S0000000_32.invoke$29(kotlin.jvm.internal.AFLambdaS445S0000000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS445S0000000_32 aFLambdaS445S0000000_32, Object obj, Object obj2) {
        IBaseUser user;
        IText inviteContent;
        List<ITextPiece> pieces;
        ITextPiece iTextPiece;
        ITextPieceUser userValue;
        View view = (View) obj;
        InterfaceC1581150r8g renderAction = (InterfaceC1581150r8g) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(renderAction, "renderAction");
        Object tag = view.getTag(R.id._1d__res_0x7f0ab26b);
        boolean z = false;
        if (tag instanceof AbstractC1587520rIx) {
            T t2 = ((AbstractC1587520rIx) tag).LIZIZ;
            if (t2 instanceof ILinkerMessageBridge) {
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge");
                ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) t2;
                if (iLinkerMessageBridge.getType() == 29 && iLinkerMessageBridge.getGuestInviteContent() != null) {
                    LinkerGuestInviteContent guestInviteContent = iLinkerMessageBridge.getGuestInviteContent();
                    if (guestInviteContent != null && (inviteContent = guestInviteContent.getInviteContent()) != null && (pieces = inviteContent.getPieces()) != null && (iTextPiece = pieces.get(0)) != null && (userValue = iTextPiece.getUserValue()) != null) {
                        user = userValue.getUser();
                    } else {
                        user = null;
                    }
                    UserProfileEvent userProfileEvent = new UserProfileEvent(user);
                    userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
                    RxBus.LIZJ().LIZ(userProfileEvent);
                    z = true;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
