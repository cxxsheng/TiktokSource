package com.ss.android.ugc.aweme.im.business.awemereplypage.view;

import X.C0MZW;
import X.C0MZZ;
import X.C1362860lSb;
import X.C1712620uYj;
import X.C1729600v07;
import X.C1731290v2q;
import X.C1731300v2r;
import X.C1732790v5G;
import X.C1745320vPT;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C424370Gdk;
import X.C530160Kjz;
import X.C559510LqE;
import X.C562450Luy;
import X.C568800MCl;
import X.InterpolatorC827910WTa;
import X.RunnableC1732310v4U;
import Y.ACListenerS50S0100000_13;
import Y.AUListenerS30S0101000_34;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class ShowImCameraAnimHelper {
    public static final Set<Integer> LJJIIZI = SetsKt__SetsJVMKt.setOf(1002);
    public final View LIZ;
    public final ReplyInputManager LIZIZ;
    public final LinearLayout LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final TextView LJFF;
    public final ImageView LJI;
    public final View LJII;
    public final View LJIIIIZZ;
    public final View LJIIIZ;
    public final ImImageView LJIIJ;
    public final TextView LJIIJJI;
    public final ImageView LJIIL;
    public int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public boolean LJIJJLI;
    public final int LJIL;
    public RunnableC1732310v4U LJJ;
    public Animator LJJI;
    public final Lazy LJJIFFI;
    public boolean LJJII;
    public final Lazy LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;
    public final Lazy LJJIIZ;

    public final boolean LIZJ() {
        if (LJ()) {
            C1732790v5G c1732790v5G = C1732790v5G.LIZ;
            Aweme awemeLIZ = C559510LqE.LIZ(this.LIZIZ.LJIIIIZZ());
            c1732790v5G.getClass();
            if (C1732790v5G.LIZ(awemeLIZ) == 0) {
                return false;
            }
        }
        Message messageLJIIL = this.LIZIZ.LJIIL();
        if (messageLJIIL == null) {
            return false;
        }
        if (!C1729600v07.LJJJIL(messageLJIIL) && !C1729600v07.LJJJJ(messageLJIIL)) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        boolean z;
        AnchorInfo anchorInfo;
        int iIntValue;
        String id;
        Integer type;
        Message messageLJIIL = this.LIZIZ.LJIIL();
        if (messageLJIIL != null && messageLJIIL.isSelf()) {
            return false;
        }
        Context context = this.LIZ.getContext();
        if (context != null && C1748690vUu.LIZ(C1731290v2q.LIZ(context, messageLJIIL, C559510LqE.LIZ(this.LIZIZ.LJIIIIZZ())))) {
            z = true;
        } else {
            z = false;
        }
        Aweme awemeLIZ = C559510LqE.LIZ(this.LIZIZ.LJIIIIZZ());
        BaseContent baseContent = null;
        Object obj = null;
        if ((awemeLIZ instanceof Aweme) && awemeLIZ != null) {
            anchorInfo = awemeLIZ.getAnchorInfo();
        } else {
            anchorInfo = null;
        }
        Set<Integer> set = LJJIIZI;
        if (anchorInfo != null && (type = anchorInfo.getType()) != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = -1;
        }
        if (set.contains(Integer.valueOf(iIntValue)) || z) {
            if (anchorInfo != null) {
                id = anchorInfo.getId();
            } else {
                id = null;
            }
            if (!C1731300v2r.LIZ(messageLJIIL, id)) {
                if (messageLJIIL != null) {
                    Object contentObj = messageLJIIL.getContentObj();
                    if (contentObj == null) {
                        contentObj = C1754270vdu.LIZIZ().LJLIL(messageLJIIL, true);
                    }
                    if (contentObj instanceof BaseContent) {
                        obj = contentObj;
                    }
                    baseContent = (BaseContent) obj;
                }
                if (C0MZZ.LIZ(messageLJIIL, baseContent)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIZ() {
        Message messageLJIIL;
        TextView textView;
        boolean zLJ = LJ();
        Message messageLJIIL2 = this.LIZIZ.LJIIL();
        BaseContent baseContent = null;
        Object obj = null;
        if (messageLJIIL2 != null) {
            Object contentObj = messageLJIIL2.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(messageLJIIL2, true);
            }
            if (contentObj instanceof BaseContent) {
                obj = contentObj;
            }
            baseContent = (BaseContent) obj;
        }
        Pair<String, Integer> pairLIZJ = C0MZW.LIZJ(baseContent);
        if (zLJ && (textView = this.LJFF) != null) {
            textView.setText(pairLIZJ.getFirst());
        }
        C1362860lSb.LIZJ(this.LJ);
        View view = this.LJ;
        if (view != null) {
            view.setBackgroundResource(R.drawable.im_bg_ffffff_49dp);
        }
        TextView textView2 = this.LJFF;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f060ea7));
        }
        ImageView imageView = this.LJI;
        if (imageView != null) {
            imageView.setImageResource(pairLIZJ.getSecond().intValue());
        }
        LJIIJJI(this.LJFF);
        if (zLJ && (messageLJIIL = this.LIZIZ.LJIIL()) != null) {
            C562450Luy.LIZJ(messageLJIIL, this.LIZIZ.f10442m, baseContent);
        }
    }

    public static boolean LIZLLL(SessionInfo sessionInfo) {
        if (sessionInfo != null) {
            if (sessionInfo.isGroupChat()) {
                if (sessionInfo.groupDisableVoipEntranceReason() != NoEntranceReason.ENABLE) {
                    return false;
                }
            } else if (sessionInfo.isThreadChat()) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJFF(AnchorInfo anchorInfo) {
        if (anchorInfo == null || !C424370Gdk.LIZJ(anchorInfo) || !PlatformAbility.LIZIZ.getAvTools().LJIILIIL("im")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(final Function1<? super Message, Unit> function1) {
        Message messageLJIIL = this.LIZIZ.LJIIL();
        if (messageLJIIL != null) {
            C1745320vPT.LIZ().LJ(CollectionsKt__CollectionsKt.arrayListOf(Long.valueOf(messageLJIIL.getMsgId())), "ShowImCameraAnimHelper.loadLatestMsg", new IRequestListener<List<? extends Message>>() { // from class: X.0Ehv
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMLog.LIZJ("refreshDiggState:can't find target message");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends Message> list) {
                    Long lValueOf;
                    Object objFirstOrNull;
                    Message message;
                    List<? extends Message> list2 = list;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("find target message: ");
                    if (list2 != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                        lValueOf = Long.valueOf(message.getMsgId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (list2 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                        function1.invoke(objFirstOrNull);
                    }
                }
            });
        }
    }

    public final Animator LIZ(final boolean z) {
        final int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LinearLayout linearLayout = this.LIZJ;
        ViewGroup.LayoutParams layoutParams = null;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i = marginLayoutParams.width;
        } else {
            i = 0;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator((InterpolatorC827910WTa) this.LJJIFFI.getValue());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0v4X
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ShowImCameraAnimHelper showImCameraAnimHelper = this;
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                showImCameraAnimHelper.LJIIL(((Float) animatedValue).floatValue(), i, z);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0v4W
            public DelegateAnimatorListener _d_p;

            public final void LIZ() {
                View view;
                if (z) {
                    ImImageView imImageView = this.LJIIJ;
                    if (imImageView != null) {
                        imImageView.setVisibility(4);
                    }
                } else {
                    View view2 = this.LJ;
                    if (view2 != null) {
                        view2.setVisibility(4);
                    }
                }
                if (!z) {
                    View view3 = this.LJII;
                    if (view3 != null) {
                        view3.setVisibility(4);
                    }
                    ShowImCameraAnimHelper showImCameraAnimHelper = this;
                    if (showImCameraAnimHelper.LJIL == 0 && (view = showImCameraAnimHelper.LIZLLL) != null) {
                        view.setVisibility(0);
                    }
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                LIZ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.LJIIL(0.0f, i, z);
                LIZ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                if (z) {
                    ImImageView imImageView = this.LJIIJ;
                    if (imImageView != null) {
                        imImageView.setAlpha(1.0f);
                    }
                    ImImageView imImageView2 = this.LJIIJ;
                    if (imImageView2 != null) {
                        imImageView2.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view = this.LJ;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
                View view2 = this.LJ;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(0);
            }
        });
        valueAnimatorOfFloat.start();
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final void LJII(Message message) {
        boolean zIsSelected;
        OPERATION_TYPE operation_type;
        String str;
        String str2;
        String str3;
        ImImageView imImageView = this.LJIIJ;
        if (imImageView != null) {
            zIsSelected = imImageView.isSelected();
        } else {
            zIsSelected = false;
        }
        ImImageView imImageView2 = this.LJIIJ;
        if (imImageView2 != null) {
            imImageView2.setSelected(!zIsSelected);
        }
        if (zIsSelected) {
            operation_type = OPERATION_TYPE.REMOVE_PROPERTY_ITEM;
        } else {
            operation_type = OPERATION_TYPE.ADD_PROPERTY_ITEM;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", "chat_video_detail");
        pairArr[1] = TuplesKt.to("fast_reply_type", "like");
        Message messageLJIIL = this.LIZIZ.LJIIL();
        if (messageLJIIL != null && C1729600v07.LJJJIL(messageLJIIL)) {
            str = "pic";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        pairArr[2] = TuplesKt.to("reply_message_type", str);
        C1712620uYj.LIZJ(operation_type, "[爱心]", message, "chat_video_detail", "im_message_bottom_reply_bar", MapsKt__MapsKt.mutableMapOf(pairArr));
        if (zIsSelected) {
            str2 = "like_cancel";
        } else {
            str2 = "like_button";
        }
        SessionInfo sessionInfo = this.LIZIZ.f10442m;
        if (sessionInfo != null && sessionInfo.isSingleChat()) {
            str3 = "private_chat";
        } else {
            str3 = "group_chat";
        }
        C1848800y6N.LLFII(str3, "click", str2);
    }

    public final Animator LIZIZ(boolean z) {
        final int width;
        LinearLayout linearLayout = this.LIZJ;
        if (linearLayout != null) {
            width = linearLayout.getWidth();
        } else {
            width = 0;
        }
        View view = this.LJIIIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = this.LJIIJJI;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (LIZJ()) {
            View view2 = this.LJ;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.LIZLLL;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.LIZLLL;
            if (view4 != null) {
                IMViewExtKt.LJIIIZ(view4, this.LJIILJJIL);
            }
            View view5 = this.LIZLLL;
            if (view5 != null) {
                IMViewExtKt.LIZJ(view5, this.LJIILL);
            }
        } else {
            ImImageView imImageView = this.LJIIJ;
            if (imImageView != null) {
                imImageView.setVisibility(8);
            }
        }
        if (z && !LIZJ()) {
            LJIILIIL(1.0f, width);
            View view6 = this.LJ;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.LIZJ;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            if (this.LJIL == 0) {
                View view7 = this.LJII;
                if (view7 != null) {
                    view7.setVisibility(4);
                }
                View view8 = this.LIZLLL;
                if (view8 != null) {
                    view8.setVisibility(8);
                    return null;
                }
                return null;
            }
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator((InterpolatorC827910WTa) this.LJJIFFI.getValue());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS30S0101000_34(this, width, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0v4V
            public DelegateAnimatorListener _d_p;

            public final void LIZ() {
                if (this.a.LIZJ()) {
                    ImImageView imImageView2 = this.a.LJIIJ;
                    if (imImageView2 != null) {
                        imImageView2.setVisibility(0);
                    }
                } else {
                    View view9 = this.a.LJ;
                    if (view9 != null) {
                        view9.setVisibility(0);
                    }
                }
                if (!this.a.LIZJ()) {
                    ShowImCameraAnimHelper showImCameraAnimHelper = this.a;
                    if (showImCameraAnimHelper.LJIL == 0) {
                        View view10 = showImCameraAnimHelper.LJII;
                        if (view10 != null) {
                            view10.setVisibility(4);
                        }
                        View view11 = this.a.LIZLLL;
                        if (view11 != null) {
                            view11.setVisibility(8);
                        }
                    }
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                LIZ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIILIIL(1.0f, width);
                LIZ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                LinearLayout linearLayout3 = this.a.LIZJ;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                if (this.a.LIZJ()) {
                    ImImageView imImageView2 = this.a.LJIIJ;
                    if (imImageView2 != null) {
                        imImageView2.setAlpha(0.0f);
                    }
                    ImImageView imImageView3 = this.a.LJIIJ;
                    if (imImageView3 != null) {
                        imImageView3.setVisibility(0);
                    }
                } else {
                    View view9 = this.a.LJ;
                    if (view9 != null) {
                        view9.setAlpha(0.0f);
                    }
                    View view10 = this.a.LJ;
                    if (view10 != null) {
                        view10.setVisibility(0);
                    }
                }
                if (!this.a.LIZJ()) {
                    ShowImCameraAnimHelper showImCameraAnimHelper = this.a;
                    if (showImCameraAnimHelper.LJIL == 0) {
                        View view11 = showImCameraAnimHelper.LIZLLL;
                        if (view11 != null) {
                            view11.setVisibility(4);
                        }
                        View view12 = this.a.LJII;
                        if (view12 != null) {
                            view12.setVisibility(0);
                        }
                        View view13 = this.a.LJII;
                        if (view13 != null) {
                            view13.setAlpha(1.0f);
                        }
                    }
                }
            }
        });
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0v4U, java.lang.Runnable] */
    public final void LJIIJ(boolean z) {
        ImImageView imImageView;
        this.LJIJJLI = true;
        LJIIIZ();
        if (this.LIZIZ.LJFF()) {
            if (!this.LJJIIJZLJL) {
                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                C530160Kjz observer = (C530160Kjz) this.LJJIII.getValue();
                messageOperatorImplLIZ.getClass();
                Intrinsics.checkNotNullParameter(observer, "observer");
                GlobalMsgObserver.a.addObserver(observer);
                this.LJJIIJZLJL = true;
            }
            if (((Boolean) this.LJJIIZ.getValue()).booleanValue() && this.LJJIIJ) {
                LJI(new ALambdaS918S0100000_34(this, 36));
            } else {
                LJIIIIZZ(this.LIZIZ.LJIIL(), false);
            }
        }
        if (this.LJJII && z && LIZJ() && (imImageView = this.LJIIJ) != null && imImageView.getVisibility() != 0) {
            ImImageView imImageView2 = this.LJIIJ;
            if (imImageView2 != null) {
                imImageView2.setVisibility(0);
            }
            LJIILIIL(1.0f, 0);
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJJ);
        Animator animator = this.LJJI;
        if (animator != null) {
            animator.cancel();
        }
        ?? r1 = new Runnable() { // from class: X.0v4U
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper r2 = r5.a
                    boolean r0 = r2.LIZJ()
                    r4 = 1
                    r1 = 0
                    if (r0 != 0) goto L25
                    boolean r0 = r2.LJ()
                    if (r0 == 0) goto L6b
                    X.0v5G r3 = X.C1732790v5G.LIZ
                    com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager r0 = r2.LIZIZ
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIIIZZ()
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C559510LqE.LIZ(r0)
                    r3.getClass()
                    int r0 = X.C1732790v5G.LIZ(r0)
                    if (r0 != 0) goto L6b
                L25:
                    boolean r0 = r2.LIZJ()
                    if (r0 != 0) goto L37
                    android.widget.LinearLayout r0 = r2.LIZJ
                    r3 = 8
                    if (r0 == 0) goto L63
                    int r0 = r0.getVisibility()
                    if (r0 != r3) goto L63
                L37:
                    boolean r0 = r2.LIZJ()
                    if (r0 == 0) goto L52
                    com.ss.android.ugc.exview.ImImageView r0 = r2.LJIIJ
                    if (r0 == 0) goto L89
                    int r0 = r0.getVisibility()
                    if (r0 == 0) goto L89
                    boolean r0 = r2.LJJII
                    android.animation.Animator r0 = r2.LIZIZ(r0)
                L4d:
                    r2.LJJII = r1
                    r2.LJJI = r0
                    return
                L52:
                    android.view.View r0 = r2.LJ
                    if (r0 == 0) goto L89
                    int r0 = r0.getVisibility()
                    if (r0 == 0) goto L89
                    boolean r0 = r2.LJJII
                    android.animation.Animator r0 = r2.LIZIZ(r0)
                    goto L4d
                L63:
                    android.widget.LinearLayout r0 = r2.LIZJ
                    if (r0 == 0) goto L37
                    r0.setVisibility(r3)
                    goto L37
                L6b:
                    com.ss.android.ugc.exview.ImImageView r0 = r2.LJIIJ
                    if (r0 == 0) goto L7a
                    int r0 = r0.getVisibility()
                    if (r0 != 0) goto L7a
                    android.animation.Animator r0 = r2.LIZ(r4)
                    goto L4d
                L7a:
                    android.view.View r0 = r2.LJ
                    if (r0 == 0) goto L89
                    int r0 = r0.getVisibility()
                    if (r0 != 0) goto L89
                    android.animation.Animator r0 = r2.LIZ(r1)
                    goto L4d
                L89:
                    r0 = 0
                    goto L4d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1732310v4U.run():void");
            }
        };
        this.LJJ = r1;
        TimonTransmit.android_view_View_post(this.LIZ, r1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(android.widget.TextView r6) {
        /*
            r5 = this;
            int r0 = r5.LJIILIIL
            r3 = 1
            int r0 = r0 + 1
            r5.LJIILIIL = r0
            com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager r0 = r5.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIIIZZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = X.C559510LqE.LIZ(r0)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            r1 = 0
            if (r0 == 0) goto L29
            if (r2 != 0) goto L2b
        L18:
            int r4 = r5.LJIILIIL
            r0 = 3
            if (r4 >= r0) goto L2b
            kotlin.jvm.internal.ALambdaS559S0200000_34 r2 = new kotlin.jvm.internal.ALambdaS559S0200000_34
            r0 = 6
            r2.<init>(r5, r6, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r5, r0, r2)
            return
        L29:
            r2 = r1
            goto L18
        L2b:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ShowImCameraAnimHelper [tryGetAwemeAndSetText]: isImageTemplate = "
            r4.append(r0)
            if (r2 == 0) goto L8e
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r2.getAnchorInfo()
        L3a:
            boolean r0 = LJFF(r0)
            r4.append(r0)
            java.lang.String r0 = " titleTag = "
            r4.append(r0)
            if (r2 == 0) goto L8c
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r2.getAnchorInfo()
            if (r0 == 0) goto L8c
            java.lang.String r0 = r0.getTitleTag()
        L52:
            r4.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r4)
            if (r2 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r2.getAnchorInfo()
        L5e:
            boolean r0 = LJFF(r0)
            if (r0 == 0) goto L89
            if (r2 == 0) goto L89
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r2.getAnchorInfo()
            if (r0 == 0) goto L89
            java.lang.String r0 = r0.getTitleTag()
            if (r0 == 0) goto L89
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 != r3) goto L89
            if (r6 == 0) goto L89
            if (r2 == 0) goto L86
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r2.getAnchorInfo()
            if (r0 == 0) goto L86
            java.lang.String r1 = r0.getTitleTag()
        L86:
            r6.setText(r1)
        L89:
            return
        L8a:
            r0 = r1
            goto L5e
        L8c:
            r0 = r1
            goto L52
        L8e:
            r0 = r1
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper.LJIIJJI(android.widget.TextView):void");
    }

    public final void LJIIIIZZ(Message message, boolean z) {
        boolean zIsSelected;
        ImImageView imImageView;
        String str;
        ImImageView imImageView2 = this.LJIIJ;
        if (imImageView2 != null) {
            zIsSelected = imImageView2.isSelected();
        } else {
            zIsSelected = false;
        }
        if (message != null) {
            ImImageView imImageView3 = this.LJIIJ;
            if (imImageView3 != null) {
                imImageView3.setSelected(C1712620uYj.LIZIZ(C568800MCl.LIZLLL(), message));
            }
            if (!zIsSelected && (imImageView = this.LJIIJ) != null && imImageView.isSelected() && z) {
                SessionInfo sessionInfo = this.LIZIZ.f10442m;
                if (sessionInfo != null && sessionInfo.isSingleChat()) {
                    str = "private_chat";
                } else {
                    str = "group_chat";
                }
                C1848800y6N.LLFII(str, "click", "quick_click_like");
                return;
            }
            return;
        }
        ImImageView imImageView4 = this.LJIIJ;
        if (imImageView4 == null) {
            return;
        }
        imImageView4.setSelected(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(float r6, int r7) {
        /*
            r5 = this;
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r6
            boolean r0 = r5.LIZJ()
            if (r0 == 0) goto L89
            com.ss.android.ugc.exview.ImImageView r0 = r5.LJIIJ
            if (r0 == 0) goto L10
            r0.setAlpha(r6)
        L10:
            boolean r0 = r5.LIZJ()
            if (r0 == 0) goto L86
            int r0 = r5.LJIJ
        L18:
            float r0 = (float) r0
            float r0 = r0 * r6
            int r4 = (int) r0
            android.view.View r1 = r5.LJIIIIZZ
            int r0 = r5.LJIILLIIL
            int r0 = r0 + r4
            r3 = -3
            com.bytedance.common.utility.UIUtils.updateLayoutMargin(r1, r3, r3, r0, r3)
            boolean r0 = r5.LJIJJLI
            if (r0 == 0) goto L53
            boolean r0 = r5.LIZJ()
            if (r0 != 0) goto L4c
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0upJ r0 = r0.getFeedLiveShare()
            boolean r0 = r0.canCreateFlsRoom()
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager r0 = r5.LIZIZ
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.f10442m
        L40:
            boolean r0 = LIZLLL(r0)
            if (r0 != 0) goto L4c
        L46:
            android.widget.LinearLayout r0 = r5.LIZJ
            int r7 = r7 - r4
            com.bytedance.common.utility.UIUtils.updateLayout(r0, r7, r3)
        L4c:
            android.widget.LinearLayout r0 = r5.LIZJ
            if (r0 == 0) goto L53
            r0.setAlpha(r2)
        L53:
            boolean r0 = r5.LIZJ()
            if (r0 != 0) goto L83
            android.widget.LinearLayout r1 = r5.LIZJ
            if (r1 == 0) goto L62
            r0 = 8
            r1.setVisibility(r0)
        L62:
            int r0 = r5.LJIL
            if (r0 != 0) goto L83
            android.view.View r0 = r5.LJII
            if (r0 == 0) goto L6d
            r0.setAlpha(r2)
        L6d:
            int r0 = r5.LJIILJJIL
            float r0 = (float) r0
            float r0 = r0 * r2
            int r1 = (int) r0
            if (r1 == 0) goto L79
            android.view.View r0 = r5.LIZLLL
            com.bytedance.common.utility.UIUtils.updateLayout(r0, r1, r3)
        L79:
            android.view.View r1 = r5.LIZLLL
            int r0 = r5.LJIILL
            float r0 = (float) r0
            float r0 = r0 * r2
            int r0 = (int) r0
            com.bytedance.common.utility.UIUtils.updateLayoutMargin(r1, r0, r3, r3, r3)
        L83:
            return
        L84:
            r0 = 0
            goto L40
        L86:
            int r0 = r5.LJIIZILJ
            goto L18
        L89:
            android.view.View r0 = r5.LJ
            if (r0 == 0) goto L10
            r0.setAlpha(r6)
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper.LJIILIIL(float, int):void");
    }

    public ShowImCameraAnimHelper(View vgCommentContainer, ReplyInputManager replyInputManager) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        ViewGroup.LayoutParams layoutParams2;
        int i2;
        ViewGroup.LayoutParams layoutParams3;
        int i3;
        TextView textView;
        ImageView imageView;
        ViewGroup.LayoutParams layoutParams4;
        int i4;
        ViewGroup.LayoutParams layoutParams5;
        int i5;
        ViewGroup.LayoutParams layoutParams6;
        ViewGroup.LayoutParams layoutParams7;
        ViewGroup.LayoutParams layoutParams8;
        int i6;
        int iIntValue;
        Integer num;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        Intrinsics.checkNotNullParameter(vgCommentContainer, "vgCommentContainer");
        Intrinsics.checkNotNullParameter(replyInputManager, "replyInputManager");
        this.LIZ = vgCommentContainer;
        this.LIZIZ = replyInputManager;
        this.LJIJJLI = true;
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(295));
        this.LJJII = true;
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 97));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(296));
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.d_i);
        this.LIZJ = linearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.msg_et);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.c00);
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.x7n);
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.oda);
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.c04);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.x7p);
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJIIJJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.x7q);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.kz9);
        this.LJIIL = imageView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            i = marginLayoutParams.leftMargin;
        } else {
            i = 0;
        }
        this.LJIILL = i;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i2 = marginLayoutParams6.rightMargin;
        } else {
            i2 = 0;
        }
        this.LJIILLIIL = i2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        } else {
            layoutParams3 = null;
        }
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            i3 = marginLayoutParams5.width;
        } else {
            i3 = 0;
        }
        this.LJIILJJIL = i3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.x76);
        } else {
            textView = null;
        }
        this.LJFF = textView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.kzl);
        } else {
            imageView = null;
        }
        this.LJI = imageView;
        LJIIIZ();
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        } else {
            layoutParams4 = null;
        }
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            i4 = marginLayoutParams4.width;
        } else {
            i4 = 0;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        } else {
            layoutParams5 = null;
        }
        if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
            i5 = marginLayoutParams3.rightMargin;
        } else {
            i5 = 0;
        }
        this.LJIIZILJ = i4 + i5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            layoutParams6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
        } else {
            layoutParams6 = null;
        }
        boolean z = layoutParams6 instanceof ViewGroup.MarginLayoutParams;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
        } else {
            layoutParams7 = null;
        }
        boolean z2 = layoutParams7 instanceof ViewGroup.MarginLayoutParams;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            layoutParams8 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
        } else {
            layoutParams8 = null;
        }
        if ((layoutParams8 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams8) != null) {
            i6 = marginLayoutParams2.width;
        } else {
            i6 = 0;
        }
        this.LJIJI = i6;
        Comparable comparableValueOf = imageView2 != null ? Float.valueOf(imageView2.getTranslationX()) : null;
        if ((comparableValueOf instanceof Integer) && (num = (Integer) comparableValueOf) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.LJIJJ = iIntValue;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS50S0100000_13(this, 105));
        }
        this.LJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() : 8;
        this.LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ImImageView imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vgCommentContainer, R.id.or3);
        this.LJIIJ = imImageView;
        final Message messageLJIIL = replyInputManager.LJIIL();
        LJIIIIZZ(messageLJIIL, false);
        if (imImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper.AnonymousClass2 r4, android.view.View r5) {
                    /*
                        r4.getClass()
                        r0 = 10
                        X.C559490LqC.LIZIZ(r0)
                        com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper r0 = com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper.this
                        kotlin.Lazy r0 = r0.LJJIIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L29
                        com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper r2 = com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper.this
                        boolean r0 = r2.LJJIIJ
                        if (r0 == 0) goto L29
                        kotlin.jvm.internal.ALambdaS890S0100000_6 r1 = new kotlin.jvm.internal.ALambdaS890S0100000_6
                        r0 = 692(0x2b4, float:9.7E-43)
                        r1.<init>(r2, r0)
                        r2.LJI(r1)
                        goto L30
                    L29:
                        com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper r1 = com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper.this
                        com.bytedance.im.core.model.Message r0 = r2
                        r1.LJII(r0)
                    L30:
                        X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7f
                        boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7f
                        if (r0 == 0) goto L8b
                        X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7f
                        boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7f
                        if (r0 == 0) goto L8b
                        java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L7f
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7f
                        r2.<init>()     // Catch: java.lang.Exception -> L7f
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L7f
                        r2.append(r0)     // Catch: java.lang.Exception -> L7f
                        java.lang.String r0 = ",2,"
                        r2.append(r0)     // Catch: java.lang.Exception -> L7f
                        java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L7f
                        r2.append(r0)     // Catch: java.lang.Exception -> L7f
                        r1 = 44
                        r2.append(r1)     // Catch: java.lang.Exception -> L7f
                        if (r5 == 0) goto L62
                        goto L64
                    L62:
                        r0 = 0
                        goto L6c
                    L64:
                        java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L7f
                        java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L7f
                    L6c:
                        r2.append(r0)     // Catch: java.lang.Exception -> L7f
                        r2.append(r1)     // Catch: java.lang.Exception -> L7f
                        r2.append(r3)     // Catch: java.lang.Exception -> L7f
                        java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L7f
                        X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L7f
                        r0.LIZ(r1)     // Catch: java.lang.Exception -> L7f
                        return
                    L7f:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.i.bu.awemereplypage.v.ShowImCameraAnimHelper$2"
                        java.lang.String r2 = "com_ss_android_ugc_aweme_im_business_awemereplypage_view_ShowImCameraAnimHelper$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    L8b:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper.AnonymousClass2.LIZ(com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper$2, android.view.View):void");
                }
            });
        }
    }

    public final void LJIIL(float f, int i, boolean z) {
        LinearLayout linearLayout;
        ImageView imageView;
        LinearLayout linearLayout2;
        float f2 = 1.0f - f;
        if (z) {
            ImImageView imImageView = this.LJIIJ;
            if (imImageView != null) {
                imImageView.setAlpha(f);
            }
        } else {
            View view = this.LJ;
            if (view != null) {
                view.setAlpha(f);
            }
            View view2 = this.LJII;
            if (view2 != null) {
                view2.setAlpha(f2);
            }
        }
        if (!z) {
            int i2 = (int) (this.LJIILJJIL * f2);
            if (i2 != 0) {
                UIUtils.updateLayout(this.LIZLLL, i2, -3);
            }
            UIUtils.updateLayoutMargin(this.LIZLLL, (int) (this.LJIILL * f2), -3, -3, -3);
        }
        SessionInfo sessionInfo = null;
        if (z) {
            if (LJ()) {
                C1732790v5G c1732790v5G = C1732790v5G.LIZ;
                Aweme awemeLIZ = C559510LqE.LIZ(this.LIZIZ.LJIIIIZZ());
                if (!(awemeLIZ instanceof Aweme)) {
                    awemeLIZ = null;
                }
                c1732790v5G.getClass();
                C1732790v5G.LIZ(awemeLIZ);
            }
            if (!LJ() && PlatformAbility.LIZIZ.getFeedLiveShare().canCreateFlsRoom()) {
                ReplyInputManager replyInputManager = this.LIZIZ;
                if (replyInputManager != null) {
                    sessionInfo = replyInputManager.f10442m;
                }
                LIZLLL(sessionInfo);
            }
            if (!LIZJ()) {
                UIUtils.updateLayoutMargin(this.LJIIIIZZ, -3, -3, ((int) (this.LJIJ * f)) + this.LJIILLIIL, -3);
                if (this.LJIJJLI && (linearLayout2 = this.LIZJ) != null) {
                    linearLayout2.setAlpha(f2);
                    return;
                }
                return;
            }
            return;
        }
        if (PlatformAbility.LIZIZ.getFeedLiveShare().canCreateFlsRoom()) {
            ReplyInputManager replyInputManager2 = this.LIZIZ;
            if (replyInputManager2 != null) {
                sessionInfo = replyInputManager2.f10442m;
            }
            if (LIZLLL(sessionInfo)) {
                if (LIZJ()) {
                    int i3 = this.LJIIZILJ;
                    UIUtils.updateLayoutMargin(this.LJIIIIZZ, -3, -3, ((int) ((i3 - r5) * f)) + this.LJIJ + this.LJIILLIIL, -3);
                } else {
                    UIUtils.updateLayoutMargin(this.LJIIIIZZ, -3, -3, ((int) (this.LJIIZILJ * f)) + this.LJIILLIIL, -3);
                }
                LinearLayout linearLayout3 = this.LIZJ;
                if (linearLayout3 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.iaf)) != null) {
                    imageView.setVisibility(0);
                }
                UIUtils.updateLayout(this.LJIIIZ, this.LJIJI, -3);
                ImageView imageView2 = this.LJIIL;
                if (imageView2 != null) {
                    imageView2.setTranslationX(this.LJIJJ);
                }
                if (!this.LJIJJLI || (linearLayout = this.LIZJ) == null) {
                    return;
                }
                linearLayout.setAlpha(f2);
                return;
            }
        }
        UIUtils.updateLayoutMargin(this.LJIIIIZZ, -3, -3, ((int) (this.LJIIZILJ * f)) + this.LJIILLIIL, -3);
        if (this.LJIJJLI) {
            LinearLayout linearLayout4 = this.LIZJ;
            if (linearLayout4 != null) {
                linearLayout4.setAlpha(f2);
            }
            UIUtils.updateLayout(this.LIZJ, i + ((int) (this.LJIIZILJ * f2)), -3);
        }
        if (!LIZJ()) {
            return;
        }
        int i4 = this.LJIIZILJ;
        UIUtils.updateLayoutMargin(this.LJIIIIZZ, -3, -3, ((int) ((i4 - r3) * f)) + this.LJIJ + this.LJIILLIIL, -3);
    }
}
