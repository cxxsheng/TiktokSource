package com.ss.android.ugc.aweme.interaction.quick;

import X.C03CV;
import X.C2267308nk;
import X.C2267408nl;
import X.C818150VwQ;
import Y.AObserverS238S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.interaction.quick.FeedStoryCommentBarragePresenter;
import com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryCommentBarrageTextView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class FeedStoryCommentBarragePresenter extends C818150VwQ {
    public FrameLayout a;
    public Aweme b;
    public final TransmitHandler c;
    public int d;
    public boolean e;
    public List<Comment> f;

    public FeedStoryCommentBarragePresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedStoryCommentBarragePresenter_<init>_handler");
        this.c = transmitHandler;
        this.f = new ArrayList();
    }

    public final void U() {
        String eventType;
        Aweme aweme;
        C03CV c03cv = C03CV.LIZIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        c03cv.LIZ(aweme, null, eventType, "comment_detail", "show");
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        EventBusWrapper.unregister(this);
        QmiHandler.removeCallbacksAndMessages2(this.c, null);
        this.b = null;
        this.f = null;
    }

    public final void T() {
        List<Comment> mutableList;
        int iLIZIZ;
        List<Comment> list = this.f;
        if (list != null && !list.isEmpty()) {
            getQuery().visible();
            List<Comment> list2 = this.f;
            Comment comment = null;
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (StringExtKt.isNotNullOrEmpty(((Comment) obj).getReplyId())) {
                        arrayList.add(obj);
                    }
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            } else {
                mutableList = null;
            }
            this.f = mutableList;
            if (mutableList != null) {
                comment = mutableList.get(0);
            }
            V(comment);
            List<Comment> list3 = this.f;
            if (list3 != null && list3.size() > 1) {
                C2267308nk c2267308nkLIZ = C2267408nl.LIZ();
                if (c2267308nkLIZ != null) {
                    iLIZIZ = c2267308nkLIZ.LIZIZ();
                } else {
                    iLIZIZ = 4;
                }
                final long j = iLIZIZ * 1000;
                if (this.f != null) {
                    this.c.postDelayed(new Runnable() { // from class: X.08nh
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int size;
                            Comment comment2;
                            List<Comment> list4 = this.a.f;
                            if (list4 != null && !list4.isEmpty()) {
                                FeedStoryCommentBarragePresenter feedStoryCommentBarragePresenter = this.a;
                                int i = feedStoryCommentBarragePresenter.d + 1;
                                List<Comment> list5 = feedStoryCommentBarragePresenter.f;
                                if (list5 != null) {
                                    size = list5.size();
                                } else {
                                    size = 1;
                                }
                                feedStoryCommentBarragePresenter.d = i % size;
                                FeedStoryCommentBarragePresenter feedStoryCommentBarragePresenter2 = this.a;
                                List<Comment> list6 = feedStoryCommentBarragePresenter2.f;
                                if (list6 != null) {
                                    comment2 = (Comment) CollectionsKt___CollectionsKt.getOrNull(list6, feedStoryCommentBarragePresenter2.d);
                                } else {
                                    comment2 = null;
                                }
                                feedStoryCommentBarragePresenter2.V(comment2);
                                List<Comment> list7 = this.a.f;
                                if (list7 != null && list7.size() == 1) {
                                    return;
                                }
                                this.a.c.postDelayed(this, j);
                            }
                        }
                    }, j);
                    return;
                }
                return;
            }
            return;
        }
        getQuery().gone();
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).s.observe(fragment, new AObserverS238S0100000_4(this, 49));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r4) {
        /*
            r3 = this;
            super.onBindSafe(r4)
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r3.getQuery()
            r0 = 2131365716(0x7f0a0f54, float:1.8351305E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r0 = r0.viewNullable()
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r3.a = r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r3.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r3.b = r0
            if (r0 == 0) goto L54
            com.ss.ugc.aweme.FriendInteractionInfoStruct r0 = r0.interactiveInfo
            if (r0 == 0) goto L54
            java.util.List<com.ss.ugc.aweme.CommonCommentStruct> r1 = r0.commentList
            if (r1 == 0) goto L54
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L37:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.CommonCommentStruct r0 = (com.ss.ugc.aweme.CommonCommentStruct) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.comment.model.Comment r0 = X.C1073080dvD.LIZ(r0)
            r2.add(r0)
            goto L37
        L4e:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r2)
            if (r0 != 0) goto L59
        L54:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L59:
            r3.f = r0
            r3.T()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.quick.FeedStoryCommentBarragePresenter.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void V(Comment comment) {
        int childCount;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (comment == null || this.e) {
            return;
        }
        this.e = true;
        FeedStoryCommentBarrageTextView feedStoryCommentBarrageTextView = new FeedStoryCommentBarrageTextView(getQContext().context());
        feedStoryCommentBarrageTextView.LJIJJLI(this.videoItemParams, comment);
        feedStoryCommentBarrageTextView.measure(View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 254, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0), 0);
        feedStoryCommentBarrageTextView.setTranslationY(feedStoryCommentBarrageTextView.getMeasuredHeight());
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            frameLayout.addView(feedStoryCommentBarrageTextView, new FrameLayout.LayoutParams(-2, -2, 80));
        }
        FrameLayout frameLayout2 = this.a;
        if (frameLayout2 != null) {
            childCount = frameLayout2.getChildCount();
        } else {
            childCount = 0;
        }
        if (childCount > 1) {
            FrameLayout frameLayout3 = this.a;
            final FeedStoryCommentBarrageTextView feedStoryCommentBarrageTextView2 = null;
            if (frameLayout3 != null) {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout3, 0);
            } else {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof FeedStoryCommentBarrageTextView) {
                feedStoryCommentBarrageTextView2 = (FeedStoryCommentBarrageTextView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(feedStoryCommentBarrageTextView2, "translationY", 0.0f, -feedStoryCommentBarrageTextView.getMeasuredHeight());
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(feedStoryCommentBarrageTextView2, "alpha", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(feedStoryCommentBarrageTextView, "translationY", feedStoryCommentBarrageTextView.getMeasuredHeight(), 0.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(feedStoryCommentBarrageTextView, "alpha", 0.5f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat2, objectAnimatorOfFloat4);
            animatorSet.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.08nj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FrameLayout frameLayout4 = this.a.a;
                    if (frameLayout4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout4, feedStoryCommentBarrageTextView2);
                    }
                    this.a.e = false;
                }
            });
            animatorSet.start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(feedStoryCommentBarrageTextView, "translationY", feedStoryCommentBarrageTextView.getMeasuredHeight(), 0.0f);
        objectAnimatorOfFloat5.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat5, new AnimatorListenerAdapter() { // from class: X.08nm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.e = false;
            }
        });
        objectAnimatorOfFloat5.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCommentEvent(X.C1051100dLl r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r3 = r7.LIZIZ
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r1 = r3.length
            r0 = 2
            if (r1 == r0) goto L13
            return
        L13:
            r0 = 0
            r1 = r3[r0]
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            r5 = 0
            if (r0 == 0) goto L2d
            java.lang.String r0 = r0.getAid()
        L26:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L2f
            return
        L2d:
            r0 = r5
            goto L26
        L2f:
            int r2 = r7.LIZ
            r0 = 3
            r1 = 1
            if (r2 == r0) goto L83
            r0 = 4
            if (r2 != r0) goto L6f
            r4 = r3[r1]
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L81
            r3 = r4
        L3f:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.comment.model.Comment
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.comment.model.Comment r4 = (com.ss.android.ugc.aweme.comment.model.Comment) r4
        L45:
            java.util.List<com.ss.android.ugc.aweme.comment.model.Comment> r0 = r6.f
            if (r0 == 0) goto L7c
            java.util.Iterator r2 = r0.iterator()
        L4d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.comment.model.Comment r0 = (com.ss.android.ugc.aweme.comment.model.Comment) r0
            java.lang.String r0 = r0.getCid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L4d
            r5 = r1
        L65:
            com.ss.android.ugc.aweme.comment.model.Comment r5 = (com.ss.android.ugc.aweme.comment.model.Comment) r5
            if (r5 == 0) goto L7c
            r4 = r5
        L6a:
            java.util.List<com.ss.android.ugc.aweme.comment.model.Comment> r0 = r6.f
            X.C2266908ng.LIZ(r4, r0)
        L6f:
            kotlin.jvm.internal.ALambdaS835S0100000_4 r2 = new kotlin.jvm.internal.ALambdaS835S0100000_4
            r0 = 342(0x156, float:4.79E-43)
            r2.<init>(r6, r0)
            r0 = 0
            com.ss.android.ugc.aweme.utils.ThreadExtensionKt.LIZLLL(r0, r2)
            return
        L7c:
            if (r4 != 0) goto L6a
            return
        L7f:
            r4 = r5
            goto L45
        L81:
            r3 = r5
            goto L3f
        L83:
            r2 = r3[r1]
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.comment.model.Comment
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.comment.model.Comment r2 = (com.ss.android.ugc.aweme.comment.model.Comment) r2
            if (r2 == 0) goto L9c
            com.ss.android.ugc.aweme.interaction.quick.utils.CommentLevel r1 = X.C2266908ng.LIZLLL(r2)
            com.ss.android.ugc.aweme.interaction.quick.utils.CommentLevel r0 = com.ss.android.ugc.aweme.interaction.quick.utils.CommentLevel.LEVEL1
            if (r1 == r0) goto L96
            return
        L96:
            java.util.List<com.ss.android.ugc.aweme.comment.model.Comment> r0 = r6.f
            X.C2266908ng.LIZJ(r2, r0)
            goto L6f
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.quick.FeedStoryCommentBarragePresenter.onCommentEvent(X.0dLl):void");
    }
}
