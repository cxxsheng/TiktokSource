package kotlin.jvm.internal;

import X.AbstractC1754990vf4;
import X.C1702830uIw;
import X.C1707880uR5;
import X.C559630LqQ;
import Y.AUListenerS190S0100000_2;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImHighlightBgOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.oncesee.OnceSeeReadStateUI;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ALambdaS9S0211000_34 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0211000_34 aLambdaS9S0211000_34) {
        GroupSession.B.LJI((AbstractC1754990vf4) aLambdaS9S0211000_34.l1, aLambdaS9S0211000_34.z2, (Context) aLambdaS9S0211000_34.l0, "long_press", Integer.valueOf(aLambdaS9S0211000_34.i3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0211000_34 aLambdaS9S0211000_34) {
        DmtTextView dmtTextView;
        Message message;
        int i;
        C1707880uR5.LJI(((OnceSeeReadStateUI) aLambdaS9S0211000_34.l1).d);
        DmtTextView dmtTextView2 = ((OnceSeeReadStateUI) aLambdaS9S0211000_34.l1).k;
        if (dmtTextView2 != null) {
            C1707880uR5.LJI(dmtTextView2);
        }
        DmtTextView dmtTextView3 = ((OnceSeeReadStateUI) aLambdaS9S0211000_34.l1).l;
        if (dmtTextView3 != null) {
            C1707880uR5.LJI(dmtTextView3);
        }
        if (aLambdaS9S0211000_34.z2) {
            OnceSeeReadStateUI onceSeeReadStateUI = (OnceSeeReadStateUI) aLambdaS9S0211000_34.l1;
            DmtTextView dmtTextView4 = onceSeeReadStateUI.l;
            if (dmtTextView4 != null) {
                Message message2 = (Message) aLambdaS9S0211000_34.l0;
                ReadStateViewModelV2 readStateViewModelV2 = (ReadStateViewModelV2) onceSeeReadStateUI.f10495m.getValue();
                if (readStateViewModelV2 != null) {
                    message = readStateViewModelV2.Yk1().LIZ;
                } else {
                    message = null;
                }
                if (Intrinsics.areEqual(message, message2)) {
                    Context context = dmtTextView4.getContext();
                    if (onceSeeReadStateUI.j.isGroupChat()) {
                        i = R.string.__res_0x7f114718;
                    } else if (ConversationExtKt.LLJJJ(onceSeeReadStateUI.j)) {
                        i = R.string.__res_0x7f11471d;
                    } else {
                        i = R.string.__res_0x7f11471a;
                    }
                    dmtTextView4.setText(context.getString(i));
                } else {
                    C1707880uR5.LIZIZ(onceSeeReadStateUI.d);
                }
            }
            DmtTextView dmtTextView5 = ((OnceSeeReadStateUI) aLambdaS9S0211000_34.l1).k;
            if (dmtTextView5 != null) {
                dmtTextView5.setText("");
            }
        } else if (aLambdaS9S0211000_34.i3 > 0 && ((OnceSeeReadStateUI) aLambdaS9S0211000_34.l1).j.isGroupChat() && (dmtTextView = ((OnceSeeReadStateUI) aLambdaS9S0211000_34.l1).l) != null) {
            try {
                dmtTextView.setText(dmtTextView.getContext().getResources().getString(R.string.__res_0x7f11471b, Integer.valueOf(aLambdaS9S0211000_34.i3)));
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.sta12.rea21.oncesee.OnceSeeReadStateUI$attach$1", "inv1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0211000_34 aLambdaS9S0211000_34) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        RecyclerView.LayoutManager layoutManager;
        Integer numValueOf;
        boolean z;
        Integer numValueOf2;
        Integer numValueOf3;
        final C1702830uIw c1702830uIw;
        View view;
        View view2;
        ChatLinearLayoutManager chatLinearLayoutManager;
        RecyclerView mRecyclerView = ((ChatListLogic) aLambdaS9S0211000_34.l1).getMRecyclerView();
        if (mRecyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = mRecyclerView.findViewHolderForAdapterPosition(aLambdaS9S0211000_34.i3);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        RecyclerView mRecyclerView2 = ((ChatListLogic) aLambdaS9S0211000_34.l1).getMRecyclerView();
        if (mRecyclerView2 != null) {
            layoutManager = mRecyclerView2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof ChatLinearLayoutManager) && (chatLinearLayoutManager = (ChatLinearLayoutManager) layoutManager) != null) {
            numValueOf = Integer.valueOf(chatLinearLayoutManager.LJIJJ());
        } else {
            numValueOf = null;
        }
        int iLJIJI = ((ChatListLogic) aLambdaS9S0211000_34.l1).getMAdapterController().LJIJI(AdapterController.TypeEnum.IN_MEMORY) - 1;
        if (numValueOf != null && numValueOf.intValue() == iLJIJI) {
            ((ChatListLogic) aLambdaS9S0211000_34.l1).setInBottomFlag("findAndJumpToSpecifiedMsg");
        }
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("highlight: ");
        sb.append(numValueOf);
        sb.append(", rv == null? ");
        if (viewHolderFindViewHolderForAdapterPosition == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        if (viewHolderFindViewHolderForAdapterPosition != null && (view2 = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
            numValueOf2 = Integer.valueOf(view2.getTop());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(' ');
        if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
            numValueOf3 = Integer.valueOf(view.getBottom());
        } else {
            numValueOf3 = null;
        }
        sb.append(numValueOf3);
        sb.append(", adapter data size: ");
        sb.append(((ChatListLogic) aLambdaS9S0211000_34.l1).getMAdapterController().LJIJI(AdapterController.TypeEnum.IN_MEMORY));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (aLambdaS9S0211000_34.z2 && (viewHolderFindViewHolderForAdapterPosition instanceof C1702830uIw) && (c1702830uIw = (C1702830uIw) viewHolderFindViewHolderForAdapterPosition) != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
            valueAnimatorOfInt.setDuration(1000L);
            valueAnimatorOfInt.setRepeatMode(2);
            valueAnimatorOfInt.setRepeatCount(1);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(c1702830uIw, 24));
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0ucG
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Drawable drawableMutate;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    c1702830uIw.itemView.setBackgroundColor(0);
                    Drawable background = c1702830uIw.itemView.getBackground();
                    if (background != null && (drawableMutate = background.mutate()) != null) {
                        drawableMutate.setAlpha(0);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Drawable drawableMutate;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    if (((Boolean) ImHighlightBgOptExp.LIZ.getValue()).booleanValue()) {
                        View view3 = c1702830uIw.itemView;
                        view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view3.getResources(), R.color.__res_0x7f06002e));
                    } else {
                        c1702830uIw.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), R.color.__res_0x7f06002d));
                    }
                    Drawable background = c1702830uIw.itemView.getBackground();
                    if (background != null && (drawableMutate = background.mutate()) != null) {
                        drawableMutate.setAlpha(0);
                    }
                }
            });
            valueAnimatorOfInt.start();
        }
        Function2 function2 = (Function2) aLambdaS9S0211000_34.l0;
        if (function2 != null) {
            function2.invoke(Boolean.TRUE, null);
        }
        ((ChatListLogic) aLambdaS9S0211000_34.l1).findAndJumpToSpecifiedMsgRunnable = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S0211000_34(ChatListLogic chatListLogic, ChatListLogic chatListLogic2, int i, boolean z, Function2<? super Boolean, ? super IMError, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = chatListLogic;
        this.i3 = chatListLogic2;
        this.z2 = i;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0211000_34(AbstractC1754990vf4 abstractC1754990vf4, boolean z, Context context, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = abstractC1754990vf4;
        this.z2 = z;
        this.l0 = context;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0211000_34(OnceSeeReadStateUI onceSeeReadStateUI, boolean z, int i, Message message, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = onceSeeReadStateUI;
        this.z2 = z;
        this.i3 = i;
        this.l0 = message;
    }
}
