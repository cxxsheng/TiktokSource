package com.bytedance.minigame.merge.app.minigame.live.module.living.view;

import X.C0XNL;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.data.MessageEntity;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class GLiveUIPanel implements View.OnClickListener, ValueAnimator.AnimatorUpdateListener {
    public static final Companion Companion = new Companion();
    public final Runnable mCloseFloatMsgRun;
    public final GLiveUIContainer mContainer;
    public final Context mContext;
    public final TextView mFloatMsgContent;
    public final long mFloatMsgDelay;
    public final Runnable mFloatMsgGoneRun;
    public final LinearLayout mFloatMsgLayout;
    public final int mInteractHideBottom;
    public final int mInteractHideHeight;
    public final TextView mInteractMsgButton;
    public final LinearLayout mInteractMsgLayout;
    public final TextView mInteractMsgText;
    public boolean mIsLastScrolledByUser;
    public boolean mIsScrollingByUser;
    public final FrameLayout mListLayout;
    public final ResizeViewWrapper mListLayoutWrapper;
    public final GLiveMessageAdapter mMessageAdapter;
    public final FrameLayout mPanelLayout;
    public final GLiveMessageRecyclerView mRecyclerView;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public static final class ResizeViewWrapper {
        public final View view;

        public final View getView() {
            return this.view;
        }

        public final int getHeight() {
            return this.view.getLayoutParams().height;
        }

        public final int getWidth() {
            return this.view.getLayoutParams().width;
        }

        public ResizeViewWrapper(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
        }

        public final void setHeight(int i) {
            this.view.getLayoutParams().height = i;
            this.view.requestLayout();
        }

        public final void setWidth(int i) {
            this.view.getLayoutParams().width = i;
            this.view.requestLayout();
        }
    }

    public final GLiveUIContainer getMContainer() {
        return this.mContainer;
    }

    public final FrameLayout getMPanelLayout() {
        return this.mPanelLayout;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    private final void createFoldAnim() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        GLiveMessageRecyclerView gLiveMessageRecyclerView = this.mRecyclerView;
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        gLiveMessageRecyclerView.setTag(gLiveUIUtil.getFOLD_ANIM_TAG(), alphaAnimation);
        Path path = new Path();
        path.moveTo(this.mContainer.getMPanelWidth$minigame_ext_live_stream_release(), this.mContainer.getMPanelHeight$minigame_ext_live_stream_release());
        path.lineTo(this.mContainer.getMBarFoldWidth$minigame_ext_live_stream_release(), 0.0f);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.mListLayoutWrapper, "width", "height", path);
        objectAnimatorOfInt.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfInt, new GLiveUIUtil.AnimatorListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIPanel.createFoldAnim.2
            public DelegateAnimatorListener _d_p;

            @Override // com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil.AnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GLiveUIPanel.this.mListLayout.setVisibility(8);
                GLiveUIPanel.this.onAnimationUpdate((ValueAnimator) animation);
            }
        });
        objectAnimatorOfInt.addUpdateListener(this);
        this.mListLayout.setTag(gLiveUIUtil.getFOLD_ANIM_TAG(), objectAnimatorOfInt);
    }

    private final void createUnfoldAnim() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setStartOffset(250L);
        alphaAnimation.setDuration(200L);
        GLiveMessageRecyclerView gLiveMessageRecyclerView = this.mRecyclerView;
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        gLiveMessageRecyclerView.setTag(gLiveUIUtil.getUNFOLD_ANIM_TAG(), alphaAnimation);
        Path path = new Path();
        path.moveTo(this.mContainer.getMBarFoldWidth$minigame_ext_live_stream_release(), 0.0f);
        path.lineTo(this.mContainer.getMPanelWidth$minigame_ext_live_stream_release(), this.mContainer.getMPanelHeight$minigame_ext_live_stream_release());
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.mListLayoutWrapper, "width", "height", path);
        objectAnimatorOfInt.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfInt, new GLiveUIUtil.AnimatorListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIPanel.createUnfoldAnim.2
            public DelegateAnimatorListener _d_p;

            @Override // com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil.AnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GLiveUIPanel.this.onAnimationUpdate((ValueAnimator) animation);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil.AnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GLiveUIPanel.this.mListLayout.setVisibility(0);
            }
        });
        objectAnimatorOfInt.addUpdateListener(this);
        this.mListLayout.setTag(gLiveUIUtil.getUNFOLD_ANIM_TAG(), objectAnimatorOfInt);
    }

    public final void updateInteractMessage() {
        MessageEntity topNoticeMessage;
        if (this.mInteractMsgLayout.getTag() != null || (topNoticeMessage = this.service.getMDataHelper$minigame_ext_live_stream_release().getTopNoticeMessage()) == null) {
            return;
        }
        this.mInteractMsgLayout.setTag(topNoticeMessage);
        TextView textView = this.mInteractMsgText;
        textView.setText(GLiveUIUtil.INSTANCE.fromHtml(this.service, textView, topNoticeMessage.getContent()));
        this.mInteractMsgButton.setText(topNoticeMessage.getButton());
        this.mInteractMsgLayout.setVisibility(0);
        TimonTransmit.android_view_View_post(this.mInteractMsgText, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIPanel.updateInteractMessage.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                TextView textView2 = GLiveUIPanel.this.mInteractMsgText;
                int measuredHeight = textView2.getMeasuredHeight();
                GLiveUIPanel gLiveUIPanel = GLiveUIPanel.this;
                if (measuredHeight >= gLiveUIPanel.mInteractHideHeight) {
                    i = gLiveUIPanel.mInteractHideBottom;
                } else {
                    i = 0;
                }
                textView2.setPadding(0, 0, 0, i);
            }
        });
    }

    public void com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIPanel__onClick$___twin___(View view) {
        Object tag = this.mInteractMsgLayout.getTag();
        if (tag instanceof MessageEntity) {
            this.service.getMDataHelper$minigame_ext_live_stream_release().clickMessage((MessageEntity) tag);
        }
        this.mInteractMsgLayout.setTag(null);
        this.mInteractMsgLayout.setVisibility(8);
        updateInteractMessage();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue("height");
        if (animatedValue instanceof Integer) {
            this.mContainer.onPanelWidthChanged(Intrinsics.areEqual(this.mListLayout.getTag(GLiveUIUtil.INSTANCE.getFOLD_ANIM_TAG()), anim), ((Number) animatedValue).intValue());
        }
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GLiveUIPanel gLiveUIPanel, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveUIPanel, view);
        } else {
            OperateMonitor.onClick(view, gLiveUIPanel.getClass().getName());
            com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveUIPanel, view);
        }
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GLiveUIPanel gLiveUIPanel, View view) {
        String simpleName;
        gLiveUIPanel.com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIPanel__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(gLiveUIPanel.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.v.GLiveUIPanel", "com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final long updateFoldState(boolean z, boolean z2) {
        int i;
        int mPanelWidth$minigame_ext_live_stream_release;
        int mPanelHeight$minigame_ext_live_stream_release;
        if (!z2) {
            FrameLayout frameLayout = this.mListLayout;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            frameLayout.setVisibility(i);
            ResizeViewWrapper resizeViewWrapper = this.mListLayoutWrapper;
            if (z) {
                mPanelWidth$minigame_ext_live_stream_release = 0;
            } else {
                mPanelWidth$minigame_ext_live_stream_release = this.mContainer.getMPanelWidth$minigame_ext_live_stream_release();
            }
            resizeViewWrapper.setWidth(mPanelWidth$minigame_ext_live_stream_release);
            ResizeViewWrapper resizeViewWrapper2 = this.mListLayoutWrapper;
            if (z) {
                mPanelHeight$minigame_ext_live_stream_release = 0;
            } else {
                mPanelHeight$minigame_ext_live_stream_release = this.mContainer.getMPanelHeight$minigame_ext_live_stream_release();
            }
            resizeViewWrapper2.setHeight(mPanelHeight$minigame_ext_live_stream_release);
            if (!z) {
                updateNormalMessage(0L, false);
            }
            return 0L;
        }
        if (z) {
            GLiveMessageRecyclerView gLiveMessageRecyclerView = this.mRecyclerView;
            GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
            Object tag = gLiveMessageRecyclerView.getTag(gLiveUIUtil.getFOLD_ANIM_TAG());
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.view.animation.Animation");
            Animation animation = (Animation) tag;
            this.mRecyclerView.setAnimation(animation);
            animation.start();
            long jMax = Math.max(0L, animation.computeDurationHint());
            Object tag2 = this.mListLayout.getTag(gLiveUIUtil.getFOLD_ANIM_TAG());
            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type android.animation.Animator");
            Animator animator = (Animator) tag2;
            animator.start();
            return Math.max(jMax, animator.getDuration());
        }
        GLiveMessageRecyclerView gLiveMessageRecyclerView2 = this.mRecyclerView;
        GLiveUIUtil gLiveUIUtil2 = GLiveUIUtil.INSTANCE;
        Object tag3 = gLiveMessageRecyclerView2.getTag(gLiveUIUtil2.getUNFOLD_ANIM_TAG());
        Intrinsics.checkNotNull(tag3, "null cannot be cast to non-null type android.view.animation.Animation");
        Animation animation2 = (Animation) tag3;
        this.mRecyclerView.setAnimation(animation2);
        animation2.start();
        long jMax2 = Math.max(0L, animation2.computeDurationHint());
        Object tag4 = this.mListLayout.getTag(gLiveUIUtil2.getUNFOLD_ANIM_TAG());
        Intrinsics.checkNotNull(tag4, "null cannot be cast to non-null type android.animation.Animator");
        Animator animator2 = (Animator) tag4;
        animator2.start();
        long jMax3 = Math.max(jMax2, animator2.getDuration());
        updateNormalMessage(jMax3, false);
        return jMax3;
    }

    public final void updateNormalMessage(long j, boolean z) {
        long messageSum = this.service.getMDataHelper$minigame_ext_live_stream_release().getMessageSum();
        List<MessageEntity> messageList = this.service.getMDataHelper$minigame_ext_live_stream_release().getMessageList();
        boolean z2 = false;
        if (this.mContainer.isPanelFold$minigame_ext_live_stream_release() && !z) {
            if (messageList != null && !messageList.isEmpty()) {
                Object tag = this.mFloatMsgContent.getTag();
                if ((tag instanceof Long) && messageSum == ((Number) tag).longValue()) {
                    return;
                }
                this.mFloatMsgContent.setTag(Long.valueOf(messageSum));
                MessageEntity messageEntity = (MessageEntity) CollectionsKt___CollectionsKt.last((List) messageList);
                TextView textView = this.mFloatMsgContent;
                GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
                textView.setText(gLiveUIUtil.fromHtml(this.service, textView, messageEntity.getContent()));
                BdpPool.cancelRunnable(this.mCloseFloatMsgRun);
                if (this.mFloatMsgLayout.getVisibility() != 0) {
                    Object tag2 = this.mFloatMsgLayout.getTag(gLiveUIUtil.getUNFOLD_ANIM_TAG());
                    if (tag2 instanceof Animation) {
                        this.mFloatMsgLayout.startAnimation((Animation) tag2);
                    }
                } else {
                    this.mFloatMsgLayout.clearAnimation();
                }
                this.mFloatMsgLayout.setVisibility(0);
                BdpPool.postMain(5000L, this.mCloseFloatMsgRun);
                return;
            }
            this.mFloatMsgGoneRun.run();
            return;
        }
        this.mCloseFloatMsgRun.run();
        BdpPool.cancelRunnable(this.mCloseFloatMsgRun);
        if (messageSum != this.mMessageAdapter.getDataSum()) {
            if (messageList != null && !messageList.isEmpty()) {
                this.mMessageAdapter.setDataList(new ArrayList(messageList), messageSum);
            } else {
                this.mMessageAdapter.setDataList(new ArrayList(), messageSum);
            }
        }
        if (this.mRecyclerView.getScrollState() != 0 ? !(1 == this.mRecyclerView.getScrollState() || this.mIsScrollingByUser) : !(this.mIsLastScrolledByUser && this.mRecyclerView.canScrollVertically(1))) {
            z2 = true;
        }
        if (j >= 0 || z2) {
            TimonTransmit.android_view_View_postDelayed(this.mRecyclerView, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIPanel.updateNormalMessage.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GLiveUIPanel gLiveUIPanel = GLiveUIPanel.this;
                    gLiveUIPanel.mRecyclerView.smoothScrollToPosition(gLiveUIPanel.mMessageAdapter.getItemCount());
                }
            }, Math.max(j, 0L));
        }
    }

    public GLiveUIPanel(GameLiveServiceImpl service, GLiveUIContainer mContainer, FrameLayout mPanelLayout) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        Intrinsics.checkNotNullParameter(mPanelLayout, "mPanelLayout");
        this.service = service;
        this.mContainer = mContainer;
        this.mPanelLayout = mPanelLayout;
        Context context = mPanelLayout.getContext();
        this.mContext = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mPanelLayout, R.id.qz__res_0x7f0a7078);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "mPanelLayout.findViewByI…_message_interact_layout)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mInteractMsgLayout = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.qz__res_0x7f0a7077);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "mInteractMsgLayout.findV…message_interact_content)");
        this.mInteractMsgText = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.qz__res_0x7f0a7075);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "mInteractMsgLayout.findV…_message_interact_button)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.mInteractMsgButton = textView;
        this.mInteractHideHeight = (int) UIUtils.dip2Px(context, 48.0f);
        this.mInteractHideBottom = (int) UIUtils.dip2Px(context, 4.0f);
        FrameLayout mListLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mPanelLayout, R.id.q0__res_0x7f0a70a0);
        this.mListLayout = mListLayout;
        Intrinsics.checkNotNullExpressionValue(mListLayout, "mListLayout");
        this.mListLayoutWrapper = new ResizeViewWrapper(mListLayout);
        GLiveMessageRecyclerView gLiveMessageRecyclerView = (GLiveMessageRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mPanelLayout, R.id.q0__res_0x7f0a709f);
        this.mRecyclerView = gLiveMessageRecyclerView;
        GLiveMessageAdapter gLiveMessageAdapter = new GLiveMessageAdapter(service, mContainer);
        this.mMessageAdapter = gLiveMessageAdapter;
        LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mPanelLayout, R.id.qz9);
        this.mFloatMsgLayout = linearLayout2;
        this.mFloatMsgContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mPanelLayout, R.id.qz8);
        this.mFloatMsgGoneRun = new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIPanel$mFloatMsgGoneRun$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.mFloatMsgLayout.setVisibility(8);
            }
        };
        this.mCloseFloatMsgRun = new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIPanel$mCloseFloatMsgRun$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.this$0.mFloatMsgLayout.getVisibility() != 0) {
                    return;
                }
                Object tag = this.this$0.mFloatMsgLayout.getTag(GLiveUIUtil.INSTANCE.getFOLD_ANIM_TAG());
                if (tag instanceof Animation) {
                    Animation animation = (Animation) tag;
                    this.this$0.mFloatMsgLayout.startAnimation(animation);
                    GLiveUIPanel gLiveUIPanel = this.this$0;
                    TimonTransmit.android_view_View_postDelayed(gLiveUIPanel.mFloatMsgLayout, gLiveUIPanel.mFloatMsgGoneRun, animation.getDuration());
                    return;
                }
                this.this$0.mFloatMsgGoneRun.run();
            }
        };
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        linearLayout.setBackground(gLiveUIUtil.createRoundedBg(Integer.MIN_VALUE, new float[]{UIUtils.dip2Px(context, 16.0f)}, 872415231, (int) UIUtils.dip2Px(context, 0.5f)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout2, mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout, mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.qz_), mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, mContainer);
        textView.setBackground(gLiveUIUtil.createRoundedBg(-119723, new float[]{UIUtils.dip2Px(context, 2.0f)}));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        linearLayout.setVisibility(8);
        gLiveMessageRecyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        gLiveMessageRecyclerView.setVerticalScrollBarEnabled(false);
        gLiveMessageRecyclerView.setVerticalFadingEdgeEnabled(true);
        gLiveMessageRecyclerView.setOverScrollMode(2);
        gLiveMessageRecyclerView.setAdapter(gLiveMessageAdapter);
        float fDip2Px = UIUtils.dip2Px(context, 16.0f);
        gLiveMessageRecyclerView.setBackground(new ColorDrawable(0));
        gLiveMessageRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIPanel.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (1 == GLiveUIPanel.this.mRecyclerView.getScrollState()) {
                    GLiveUIPanel gLiveUIPanel = GLiveUIPanel.this;
                    gLiveUIPanel.mIsScrollingByUser = true;
                    gLiveUIPanel.mIsLastScrolledByUser = true;
                } else if (GLiveUIPanel.this.mRecyclerView.getScrollState() == 0) {
                    GLiveUIPanel.this.mIsScrollingByUser = false;
                } else {
                    GLiveUIPanel gLiveUIPanel2 = GLiveUIPanel.this;
                    gLiveUIPanel2.mIsLastScrolledByUser = gLiveUIPanel2.mIsScrollingByUser;
                }
            }
        });
        mListLayout.setBackground(gLiveUIUtil.createRoundedBg(Integer.MIN_VALUE, new float[]{0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px}));
        GLiveConfigHelper mCfgHelper$minigame_ext_live_stream_release = service.getMCfgHelper$minigame_ext_live_stream_release();
        Intrinsics.checkNotNullExpressionValue(GameSettings.BdpGameLiveConfig.FLOAT_MSG_DELAY.toString(), "FLOAT_MSG_DELAY.toString()");
        this.mFloatMsgDelay = mCfgHelper$minigame_ext_live_stream_release.getInt(r1, 5) * 1000;
        createUnfoldAnim();
        createFoldAnim();
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(250L);
        linearLayout2.setTag(gLiveUIUtil.getFOLD_ANIM_TAG(), alphaAnimation);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(250L);
        linearLayout2.setTag(gLiveUIUtil.getUNFOLD_ANIM_TAG(), alphaAnimation2);
        if (!mContainer.isPanelFold$minigame_ext_live_stream_release()) {
            updateNormalMessage(0L, true);
        }
    }
}
