package com.minigame.merge.miniapp.livecast.view;

import X.C0JA3;
import X.C0JK0;
import X.C0JK1;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C488370Iym;
import X.C494300JJx;
import X.C496360JRv;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AUListenerS196S0100000_11;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Property;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastController;
import com.minigame.merge.miniapp.livecast.view.CastFloatMessageDialog;
import com.minigame.merge.miniapp.livecast.view.LiveMessageRecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class CastFloatMessageDialog extends AlertDialog {
    public static final C0JA3 Companion = new Object() { // from class: X.0JA3
    };
    public static int dialogX = (int) C496360JRv.LIZJ(10.0f);
    public static int dialogY;
    public static boolean fold;
    public final int animPaddingEnd;
    public final BdpAppContext appContext;
    public View castAudienceNumContainer;
    public DuxTextView castAudienceNumTv;
    public C0JK1 castFloatTextMessageView;
    public ImageView castFoldIV;
    public ViewGroup castIconContainer;
    public TextView castLiveManagerTipsTV;
    public View castTipsDivider;
    public TextView castTipsTV;
    public DuxTextView collapsedMessageView;
    public final Queue<C488370Iym> curCollapsedShowMessages;
    public FrameLayout detailContainer;
    public View dialogMessageAreaContainer;
    public int gravity;
    public boolean isAnimating;
    public boolean isCollapsedMessageAnimating;
    public final int messageAreaHeight;
    public final int messageAreaWidth;
    public final int messageFoldWidth;
    public LinearLayout rootLL;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final void unfold() {
        animateMessageArea(true);
    }

    @Override // android.app.Dialog
    public void show() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initTextMessage() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.castFloatTextMessageView = new C0JK1(context);
        FrameLayout frameLayout = this.detailContainer;
        C0JK1 c0jk1 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
            frameLayout = null;
        }
        C0JK1 c0jk12 = this.castFloatTextMessageView;
        if (c0jk12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castFloatTextMessageView");
        } else {
            c0jk1 = c0jk12;
        }
        frameLayout.addView(c0jk1, -1, -1);
    }

    public final void showNextCollapsedAnim() {
        Queue<C488370Iym> queue = this.curCollapsedShowMessages;
        if (!queue.isEmpty()) {
            C488370Iym c488370IymPoll = queue.poll();
            DuxTextView duxTextView = null;
            if (c488370IymPoll != null && c488370IymPoll.LIZIZ() != null && !TextUtils.isEmpty(c488370IymPoll.LIZIZ())) {
                DuxTextView duxTextView2 = this.collapsedMessageView;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collapsedMessageView");
                } else {
                    duxTextView = duxTextView2;
                }
                if (C494300JJx.LIZ(duxTextView, c488370IymPoll)) {
                    realShowCollapsedMessageAnim(!queue.isEmpty(), new ALambdaS842S0100000_11(this, 429));
                    return;
                }
                return;
            }
            return;
        }
        this.isCollapsedMessageAnimating = false;
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AlertDialog alertDialog) {
        super.show();
        DialogLancet.injectIfEnable(alertDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
        C1254790ieI.LIZ(alertDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AlertDialog alertDialog) {
        Intrinsics.checkNotNull(alertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(alertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(alertDialog);
        }
        INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(alertDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AlertDialog alertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        } else {
            ModalEventMonitor.record(3, alertDialog.getClass().getName());
            INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        }
    }

    public final void updateAudienceMessage(String displayAudienceNum) {
        Intrinsics.checkNotNullParameter(displayAudienceNum, "displayAudienceNum");
        MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
        MiniGameLiveCastController.LIZLLL = displayAudienceNum;
        DuxTextView duxTextView = this.castAudienceNumTv;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castAudienceNumTv");
            duxTextView = null;
        }
        duxTextView.setText(displayAudienceNum);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AlertDialog alertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(alertDialog);
        if (alertDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((alertDialog instanceof BottomSheetDialog) || (alertDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (alertDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(alertDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(alertDialog);
    }

    private final void showCollapsedMessages(List<C488370Iym> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show collapsed messages, list size=");
        sb.append(list.size());
        BdpLogger.i("CastFloatMessageDialog", StringBuilderCache.release(sb));
        this.isCollapsedMessageAnimating = true ^ this.curCollapsedShowMessages.isEmpty();
        this.curCollapsedShowMessages.addAll(list);
        if (!this.isCollapsedMessageAnimating) {
            showNextCollapsedAnim();
        }
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_livecast_view_CastFloatMessageDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((alertDialog instanceof Dialog) && alertDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(alertDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
                c2252541CzJ.LJIIIIZZ(alertDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(alertDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (alertDialog instanceof Dialog) && alertDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(alertDialog));
        }
    }

    public final void updateMessage(List<C488370Iym> msgList) {
        C0JK0 c0jk0;
        List<C488370Iym> list;
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        C0JK1 c0jk1 = this.castFloatTextMessageView;
        if (c0jk1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castFloatTextMessageView");
            c0jk1 = null;
        }
        c0jk1.getClass();
        if (!msgList.isEmpty() && (c0jk0 = c0jk1.b) != null && (list = c0jk0.b) != null) {
            ArrayList arrayList = (ArrayList) list;
            int size = arrayList.size();
            arrayList.addAll(msgList);
            int size2 = arrayList.size() - c0jk1.d;
            if (size2 > 0) {
                arrayList.subList(0, size2).clear();
                C0JK0 c0jk02 = c0jk1.b;
                if (c0jk02 != null) {
                    c0jk02.notifyDataSetChanged();
                }
            } else {
                C0JK0 c0jk03 = c0jk1.b;
                if (c0jk03 != null) {
                    c0jk03.notifyItemInserted(size);
                }
            }
            LinearLayoutManager linearLayoutManager = c0jk1.c;
            if (linearLayoutManager != null) {
                linearLayoutManager.scrollToPosition(arrayList.size() - 1);
            }
            ArrayList arrayList2 = (ArrayList) MiniGameLiveCastController.LIZJ;
            arrayList2.clear();
            arrayList2.addAll(list);
        }
        if (fold && (!msgList.isEmpty())) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : msgList) {
                C488370Iym c488370Iym = (C488370Iym) obj;
                if (c488370Iym.LIZLLL() >= 21 || c488370Iym.LIZLLL() < 0) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C488370Iym) next).LIZJ() > 0) {
                    arrayList4.add(next);
                }
            }
            showCollapsedMessages(arrayList4);
        }
    }

    public final void animateMessageArea(final boolean z) {
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        float f3;
        this.isAnimating = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start CastFloatMessageDialog animation: show=");
        sb.append(z);
        BdpLogger.d("CastFloatMessageDialog", StringBuilderCache.release(sb));
        View view = this.dialogMessageAreaContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogMessageAreaContainer");
            view = null;
        }
        Drawable background = view.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        if (z) {
            f = 12;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 15;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        final float f4 = 1.0f;
        float f5 = 0.0f;
        if (z) {
            f2 = 1.0f;
            f3 = 0.0f;
        } else {
            f2 = 0.0f;
            f4 = 0.0f;
            f3 = -180.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(background, "cornerRadius", fRoundToInt);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1 - f2, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS196S0100000_11(this, 0));
        FrameLayout frameLayout = this.detailContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
            frameLayout = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.ALPHA, f4);
        View view2 = this.castAudienceNumContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castAudienceNumContainer");
            view2 = null;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, f4);
        ImageView imageView = this.castFoldIV;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castFoldIV");
            imageView = null;
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ROTATION, f3);
        FrameLayout frameLayout2 = this.detailContainer;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
            frameLayout2 = null;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout2, 0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0JK2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                RecyclerView.Adapter adapter;
                C0JK1 c0jk1 = null;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(0);
                    FrameLayout frameLayout3 = this.detailContainer;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
                        frameLayout3 = null;
                    }
                    frameLayout3.setBackground(null);
                }
                if (z) {
                    C0JK1 c0jk12 = this.castFloatTextMessageView;
                    if (c0jk12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("castFloatTextMessageView");
                    } else {
                        c0jk1 = c0jk12;
                    }
                    LiveMessageRecyclerView liveMessageRecyclerView = c0jk1.a;
                    if (liveMessageRecyclerView != null && (adapter = liveMessageRecyclerView.getAdapter()) != null) {
                        liveMessageRecyclerView.smoothScrollToPosition(adapter.getItemCount());
                    }
                }
                this.isAnimating = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                CastFloatMessageDialog castFloatMessageDialog = this;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(castFloatMessageDialog.messageAreaWidth, castFloatMessageDialog.messageAreaHeight, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(messageArea… Bitmap.Config.ARGB_8888)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                FrameLayout frameLayout3 = this.detailContainer;
                FrameLayout frameLayout4 = null;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
                    frameLayout3 = null;
                }
                frameLayout3.draw(canvas);
                FrameLayout frameLayout5 = this.detailContainer;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
                } else {
                    frameLayout4 = frameLayout5;
                }
                frameLayout4.setBackground(new BitmapDrawable(this.getContext().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                }
            }
        });
        if (z) {
            f5 = 0.8f;
        }
        TextView textView = this.castLiveManagerTipsTV;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castLiveManagerTipsTV");
            textView = null;
        }
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, f5);
        View view3 = this.castTipsDivider;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castTipsDivider");
            view3 = null;
        }
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view3, (Property<View, Float>) View.ALPHA, f4);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        long j = 100;
        animatorSet2.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0JK4
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (f4 <= 0.0f) {
                    TextView textView2 = this.castLiveManagerTipsTV;
                    View view4 = null;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("castLiveManagerTipsTV");
                        textView2 = null;
                    }
                    textView2.setVisibility(8);
                    View view5 = this.castTipsDivider;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("castTipsDivider");
                    } else {
                        view4 = view5;
                    }
                    view4.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                TextView textView2 = this.castLiveManagerTipsTV;
                View view4 = null;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("castLiveManagerTipsTV");
                    textView2 = null;
                }
                textView2.setVisibility(0);
                View view5 = this.castTipsDivider;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("castTipsDivider");
                } else {
                    view4 = view5;
                }
                view4.setVisibility(0);
            }
        });
        if (!z) {
            j = 0;
        }
        BdpPool.postMain(j, new ALambdaS842S0100000_11(animatorSet2, 428));
        animatorSet.start();
    }

    @Override // com.bytedance.ies.uikit.dialog.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        WindowManager.LayoutParams attributes3;
        WindowManager.LayoutParams attributes4;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2542);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 8);
        }
        Window window4 = getWindow();
        TextView textView = null;
        if (window4 != null && (attributes4 = window4.getAttributes()) != null) {
            attributes4.x = dialogX;
        }
        if (dialogY == 0) {
            if (this.appContext.getAppInfo().isLandScape()) {
                Window window5 = getWindow();
                if (window5 != null && (attributes3 = window5.getAttributes()) != null) {
                    attributes3.y = (int) C496360JRv.LIZJ(44.0f);
                }
            } else {
                Window window6 = getWindow();
                if (window6 != null && (attributes2 = window6.getAttributes()) != null) {
                    attributes2.y = (int) C496360JRv.LIZJ(178.0f);
                }
            }
        } else {
            Window window7 = getWindow();
            if (window7 != null && (attributes = window7.getAttributes()) != null) {
                attributes.y = dialogY;
            }
        }
        if (this.gravity == 0) {
            this.gravity = 51;
        }
        Window window8 = getWindow();
        if (window8 != null) {
            window8.setGravity(this.gravity);
        }
        View viewFindViewById = findViewById(R.id.c7d);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.cast_ll)");
        this.rootLL = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rcd);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.minigame_float_icon_iv)");
        View viewFindViewById3 = findViewById(R.id.rcc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.minigame_float_icon_container)");
        this.castIconContainer = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rca);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.minigame_float_fold_iv)");
        this.castFoldIV = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rb9);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.miniga…float_audience_container)");
        this.castAudienceNumContainer = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.rb_);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(R.id.minigame_float_audience_num_tv)");
        this.castAudienceNumTv = (DuxTextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.c7s);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(R.id.cast_tips_divider)");
        this.castTipsDivider = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.c7c);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(R.id.cast_live_manager_tips_tv)");
        this.castLiveManagerTipsTV = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.rb__res_0x7f0a72f9);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(R.id.minigame_float_clear_tips_tv)");
        this.castTipsTV = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.rce);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(R.id.miniga…_float_message_container)");
        this.detailContainer = (FrameLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.rb__res_0x7f0a72fa);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(R.id.miniga…float_expanded_container)");
        this.dialogMessageAreaContainer = viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.rcb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(R.id.miniga…_float_fold_message_text)");
        this.collapsedMessageView = (DuxTextView) viewFindViewById12;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-723466);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.appContext.getAppInfo().getIcon());
        bdpLoadImageOptions.placeholder(gradientDrawable);
        bdpLoadImageOptions.into(viewFindViewById2);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        DuxTextView duxTextView = this.castAudienceNumTv;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castAudienceNumTv");
            duxTextView = null;
        }
        duxTextView.setText(MiniGameLiveCastController.LIZLLL);
        LinearLayout linearLayout = this.rootLL;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLL");
            linearLayout = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout, new View.OnTouchListener() { // from class: X.05CV
            public int a;
            public int b;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                WindowManager.LayoutParams attributes5;
                WindowManager.LayoutParams attributes6;
                if (motionEvent == null || view == null) {
                    return false;
                }
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 2) {
                        return false;
                    }
                    int rawX = (int) motionEvent.getRawX();
                    int rawY = (int) motionEvent.getRawY();
                    int i = rawX - this.a;
                    int i2 = rawY - this.b;
                    this.a = rawX;
                    this.b = rawY;
                    Window window9 = this.c.getWindow();
                    if (window9 != null && (attributes6 = window9.getAttributes()) != null) {
                        attributes6.x += i;
                        attributes6.y += i2;
                    }
                    Window window10 = this.c.getWindow();
                    if (window10 != null) {
                        Window window11 = this.c.getWindow();
                        if (window11 != null) {
                            attributes5 = window11.getAttributes();
                        } else {
                            attributes5 = null;
                        }
                        window10.setAttributes(attributes5);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.c);
                    return true;
                }
                this.a = (int) motionEvent.getRawX();
                this.b = (int) motionEvent.getRawY();
                motionEvent.getRawX();
                motionEvent.getRawY();
                return true;
            }
        });
        ViewGroup viewGroup = this.castIconContainer;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castIconContainer");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 1228));
        View view = this.castAudienceNumContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castAudienceNumContainer");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1229));
        TextView textView2 = this.castLiveManagerTipsTV;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castLiveManagerTipsTV");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 362));
        TextView textView3 = this.castTipsTV;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castTipsTV");
        } else {
            textView = textView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 1230));
        initTextMessage();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CastFloatMessageDialog(Context context, BdpAppContext appContext) {
        this(context, appContext, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    private final void realShowCollapsedMessageAnim(final boolean z, final Function0<Unit> function0) {
        DuxTextView duxTextView = this.collapsedMessageView;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsedMessageView");
            duxTextView = null;
        }
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxTextView, (Property<DuxTextView, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0JK5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                function0.invoke();
                if (!z) {
                    DuxTextView duxTextView3 = this.collapsedMessageView;
                    if (duxTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collapsedMessageView");
                        duxTextView3 = null;
                    }
                    duxTextView3.setVisibility(8);
                    this.isCollapsedMessageAnimating = false;
                }
            }
        });
        DuxTextView duxTextView3 = this.collapsedMessageView;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsedMessageView");
            duxTextView3 = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxTextView3, (Property<DuxTextView, Float>) View.TRANSLATION_Y, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f);
        DuxTextView duxTextView4 = this.collapsedMessageView;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsedMessageView");
        } else {
            duxTextView2 = duxTextView4;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(duxTextView2, (Property<DuxTextView, Float>) View.ALPHA, 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0JK3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                long j;
                DuxTextView duxTextView5 = this.a.collapsedMessageView;
                if (duxTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collapsedMessageView");
                    duxTextView5 = null;
                }
                final ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                Runnable runnable = new Runnable() { // from class: X.0JK7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        objectAnimator.start();
                    }
                };
                if (z) {
                    j = 500;
                } else {
                    j = 1000;
                }
                TimonTransmit.android_view_View_postDelayed(duxTextView5, runnable, j);
            }
        });
        animatorSet.setDuration(250L);
        animatorSet.start();
        this.isCollapsedMessageAnimating = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastFloatMessageDialog(Context context, BdpAppContext appContext, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.gravity = i;
        this.messageAreaWidth = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 230, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.messageFoldWidth = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 86, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.messageAreaHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 146, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.animPaddingEnd = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.curCollapsedShowMessages = new LinkedList();
    }
}
