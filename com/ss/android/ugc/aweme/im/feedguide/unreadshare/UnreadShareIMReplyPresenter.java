package com.ss.android.ugc.aweme.im.feedguide.unreadshare;

import X.C08XL;
import X.C1072340du1;
import X.C1073000dv5;
import X.C1074500dxV;
import X.C1079510e5a;
import X.C1079540e5d;
import X.C1653190t0s;
import X.C1752380var;
import X.C1754140vdh;
import X.C1848030y58;
import X.C21620319cc;
import X.C412060Fyz;
import X.InterfaceC1733310v66;
import Y.AObjectS162S0100000_24;
import Y.AObserverS254S0100000_24;
import Y.AObserverS393S0200000_24;
import Y.AUListenerS209S0100000_24;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.comment.model.IMFastChatEmoji;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.FeedExposureStatusManager;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMFeedGuideBigFontV2Exp;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.MentionData;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.MaxWidthFrameLayout;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class UnreadShareIMReplyPresenter extends CommentBottomInputPresenter {
    public static final List<String> N = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[赞]", "[比心]", "[看]"});
    public final IFeedBottomBtnAbility C;
    public final int D;
    public final List<String> E;
    public final String F;
    public final Set<String> G;
    public final Context H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10587J;
    public final Lazy K;
    public boolean L;
    public final Lazy M;

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter
    public final String X() {
        return "message";
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter
    public final void c0() {
        b0("click_box", null);
    }

    @Override // X.AbstractC816780VuD
    public final boolean enableInterceptFirstHandleVisibility() {
        return !a0();
    }

    public final boolean k0() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    public final void q0() {
        MentionEditText mentionEditText = this.r;
        if (mentionEditText != null) {
            TimonTransmit.android_view_View_post(mentionEditText, new Runnable() { // from class: X.0dwV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!IMProxy.get().getExperimentService().LJJIZ()) {
                        this.a.getClass();
                    } else {
                        this.a.Y();
                    }
                    Lazy lazy = FeedExposureStatusManager.LIZ;
                    UnreadShareIMReplyPresenter unreadShareIMReplyPresenter = this.a;
                    FeedExposureStatusManager.LIZIZ(unreadShareIMReplyPresenter.j, unreadShareIMReplyPresenter.h);
                    UnreadShareIMReplyPresenter unreadShareIMReplyPresenter2 = this.a;
                    unreadShareIMReplyPresenter2.y = null;
                    unreadShareIMReplyPresenter2.w = 0;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter
    public final boolean a0() {
        if (ArraysKt___ArraysKt.contains((String[]) IMFeedBottomBtnMigrateExp.LIZIZ.getValue(), "unread_video_im") && this.C != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter, X.C818380Vwn
    public final void unBind() {
        IFeedBottomBtnAbility iFeedBottomBtnAbility;
        super.unBind();
        if (a0() && (iFeedBottomBtnAbility = this.C) != null) {
            iFeedBottomBtnAbility.LIZIZ();
        }
    }

    public final void n0() {
        View view;
        if (k0()) {
            if (this.L && hasBind() && (view = this.q) != null && view.getVisibility() == 0) {
                this.L = false;
                o0("friend_share_section_show", null, null);
                return;
            }
            return;
        }
        o0("friend_share_section_show", null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f0() {
        /*
            r3 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.interaction.api.unreadshare.ABIMBottomInputCheckHintSetting.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.interaction.api.unreadshare.ABIMBottomInputCheckHintSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 1
            if (r0 != 0) goto L12
            return r2
        L12:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.j
            r1 = 0
            if (r0 == 0) goto L2e
            com.ss.ugc.aweme.IMShareStruct r0 = r0.imShare
            if (r0 == 0) goto L2e
            java.util.List<com.ss.ugc.aweme.IMShareRecordStruct> r0 = r0.shareRecords
            if (r0 == 0) goto L2e
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            com.ss.ugc.aweme.IMShareRecordStruct r0 = (com.ss.ugc.aweme.IMShareRecordStruct) r0
            if (r0 == 0) goto L2e
            boolean r0 = X.C1079540e5d.LIZ(r0)
            if (r0 != r2) goto L2e
            return r2
        L2e:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.j
            r2 = 0
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r0 = r0.getRelationLabel()
            if (r0 == 0) goto L71
            java.util.List r0 = r0.getUserList()
            if (r0 == 0) goto L71
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            com.ss.android.ugc.aweme.feed.model.RelationLabelUser r1 = (com.ss.android.ugc.aweme.feed.model.RelationLabelUser) r1
            if (r1 == 0) goto L72
            java.lang.String r0 = r1.getRemarkName()
        L4b:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6a
            kotlin.Lazy r0 = r3.M
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6a
            if (r1 == 0) goto L65
            java.lang.String r2 = r1.getRemarkName()
        L65:
            boolean r2 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r2)
            return r2
        L6a:
            if (r1 == 0) goto L65
            java.lang.String r2 = r1.getNickName()
            goto L65
        L71:
            r1 = r2
        L72:
            r0 = r2
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter.f0():boolean");
    }

    public final boolean i0() {
        RelationLabelUser relationLabelUser;
        IExternalExperimentService experimentService;
        Long lValueOf;
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        Aweme aweme = this.j;
        String secUid = null;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null) {
            relationLabelUser = (RelationLabelUser) CollectionsKt___CollectionsKt.getOrNull(userList, 0);
        } else {
            relationLabelUser = null;
        }
        IIMService iIMService = IMProxy.get();
        if (iIMService == null || (experimentService = iIMService.getExperimentService()) == null) {
            return false;
        }
        if (relationLabelUser != null) {
            lValueOf = Long.valueOf(relationLabelUser.getUid());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        if (relationLabelUser != null) {
            secUid = relationLabelUser.getSecUid();
        }
        if (!experimentService.LJIIZILJ(strValueOf, secUid)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0137  */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0() {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter.d0():void");
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter
    public final void Z(AvatarImageView avatarImageView) {
        if (avatarImageView != null) {
            avatarImageView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter, X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qArchLiveData = feedItemFragmentVM.C3) != null) {
            qArchLiveData.observe(fragment, new AObjectS162S0100000_24(this, 80));
        }
    }

    public final Map<String, String> m0(String replyType) {
        String str;
        Intrinsics.checkNotNullParameter(replyType, "replyType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_method", "friends_share_fast_reply");
        linkedHashMap.put("enter_from", this.h);
        linkedHashMap.put("fast_reply_type", replyType);
        if (Intrinsics.areEqual(replyType, "text")) {
            str = "ref_message";
        } else {
            str = "notice_emoji_lite_interaction";
        }
        linkedHashMap.put("light_interaction_type", str);
        String strW = CommentBottomInputPresenter.W(this.j);
        if (strW == null) {
            strW = "";
        }
        linkedHashMap.put("share_id", strW);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter
    public final void e0(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QContext qContext = getQContext();
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        final C1079510e5a c1079510e5a = new C1079510e5a(fragment, qContext, videoItemParams, this, this.e);
        Fragment fragment2 = c1079510e5a.LIZ;
        final CommentBottomInputPresenter commentBottomInputPresenter = c1079510e5a.LIZLLL;
        final VideoItemParams videoItemParams2 = c1079510e5a.LIZJ;
        FeedItemFragmentVM feedItemFragmentVM2 = c1079510e5a.LJ;
        if (feedItemFragmentVM2 != null) {
            QLiveData<Pair<Float, String>> qLiveData2 = feedItemFragmentVM2.v2;
            if (qLiveData2 != null) {
                qLiveData2.observe(fragment2, new AObserverS393S0200000_24(videoItemParams2, commentBottomInputPresenter, 4));
            }
            QLiveData<String> qLiveData3 = feedItemFragmentVM2.p;
            if (qLiveData3 != null) {
                qLiveData3.observe(fragment2, new Observer() { // from class: X.0e5b
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object it) {
                        boolean zZk1;
                        String aid;
                        Aweme aweme;
                        Intrinsics.checkNotNullParameter(it, "it");
                        AutoPlayViewModel autoPlayViewModelLIZ = C1093450eS4.LIZ(c1079510e5a.LIZIZ.context());
                        if (autoPlayViewModelLIZ != null) {
                            zZk1 = autoPlayViewModelLIZ.Zk1();
                        } else {
                            zZk1 = false;
                        }
                        VideoItemParams videoItemParams3 = videoItemParams2;
                        if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(it, aid) && !zZk1) {
                            CommentBottomInputPresenter commentBottomInputPresenter2 = commentBottomInputPresenter;
                            VideoItemParams videoItemParams4 = videoItemParams2;
                            commentBottomInputPresenter2.getClass();
                            C816770VuC.LIZLLL(commentBottomInputPresenter2, videoItemParams4);
                        }
                    }
                });
            }
            QLiveData<C1074500dxV> qLiveData4 = feedItemFragmentVM2.z4;
            if (qLiveData4 != null) {
                qLiveData4.observe(fragment2, new AObserverS393S0200000_24(videoItemParams2, commentBottomInputPresenter, 5));
            }
        }
        if (k0() && (feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS254S0100000_24(this, 27));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f4  */
    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter, X.C818380Vwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r7) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    @Override // X.AbstractC816780VuD, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        boolean z;
        String aid;
        if (i != 0) {
            return false;
        }
        if (C1653190t0s.LIZIZ.LIZIZ() > 0 && !k0()) {
            z = false;
        } else {
            z = true;
        }
        if (a0()) {
            String str = this.h;
            Aweme aweme = this.j;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = this.k;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            C412060Fyz.LIZIZ(0, str, aid, aid2);
            IFeedBottomBtnAbility iFeedBottomBtnAbility = this.C;
            if (iFeedBottomBtnAbility != null) {
                iFeedBottomBtnAbility.showBtn(AFLambdaS382S0000000_24.get$arr$(94));
            }
        }
        View view = this.q;
        if (view != null && view.getVisibility() == 0) {
            if (!this.I) {
                n0();
            }
        } else {
            if (!z) {
                IFeedBottomBtnAbility iFeedBottomBtnAbility2 = this.o;
                if (iFeedBottomBtnAbility2 != null) {
                    iFeedBottomBtnAbility2.showBtn(AFLambdaS382S0000000_24.get$arr$(93));
                }
                View view2 = this.q;
                if (view2 == null || view2.getVisibility() != 0) {
                    View view3 = this.q;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 33));
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.q, "alpha", 0.0f, 1.0f);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(300L);
                    animatorSet.play(valueAnimatorOfFloat).with(objectAnimatorOfFloat);
                    animatorSet.start();
                }
            } else {
                View view4 = this.q;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
            }
            n0();
        }
        this.I = true;
        tryMobFeedButtonShow(false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHalfChatReplied(X.C1079530e5c r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r2 = "UnreadShareIMReplyPresenter"
            java.lang.String r0 = "onHalfChatReplied() called"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZIZ(r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r6.j
            r4 = 0
            if (r5 == 0) goto L5c
            java.lang.String r0 = r7.LIZ
            if (r0 == 0) goto L5f
            int r0 = r0.length()
            if (r0 == 0) goto L5f
            java.lang.String r1 = r7.LIZ
            com.ss.ugc.aweme.IMShareStruct r0 = r5.imShare
            if (r0 == 0) goto L5d
            java.util.List<com.ss.ugc.aweme.IMShareRecordStruct> r0 = r0.shareRecords
            if (r0 == 0) goto L5d
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            com.ss.ugc.aweme.IMShareRecordStruct r0 = (com.ss.ugc.aweme.IMShareRecordStruct) r0
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.convId
        L2f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5f
        L35:
            android.view.View r0 = r6.q
            if (r0 == 0) goto L5c
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L5c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onHalfChatReplied,"
            r1.append(r0)
            java.lang.String r0 = r7.LIZIZ
            r1.append(r0)
            java.lang.String r0 = " handled"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r2, r0)
            r6.q0()
        L5c:
            return
        L5d:
            r0 = 0
            goto L2f
        L5f:
            java.lang.String r0 = r7.LIZIZ
            if (r0 == 0) goto L5c
            int r0 = r0.length()
            if (r0 == 0) goto L5c
            java.lang.String r3 = r7.LIZIZ
            com.ss.ugc.aweme.IMShareStruct r0 = r5.imShare
            if (r0 == 0) goto L87
            java.util.List<com.ss.ugc.aweme.IMShareRecordStruct> r0 = r0.shareRecords
            if (r0 == 0) goto L87
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            com.ss.ugc.aweme.IMShareRecordStruct r0 = (com.ss.ugc.aweme.IMShareRecordStruct) r0
            if (r0 == 0) goto L87
            long r0 = r0.fromUid
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L89
        L87:
            java.lang.String r0 = ""
        L89:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L5c
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter.onHalfChatReplied(X.0e5c):void");
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter, X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String secUid;
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        RelationLabelUser relationLabelUser;
        RelationDynamicLabel relationLabel2;
        List<RelationLabelUser> userList2;
        RelationLabelUser relationLabelUser2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (a0()) {
            Aweme aweme = this.j;
            Long lValueOf = null;
            if (aweme != null && (relationLabel2 = aweme.getRelationLabel()) != null && (userList2 = relationLabel2.getUserList()) != null && (relationLabelUser2 = (RelationLabelUser) CollectionsKt___CollectionsKt.getOrNull(userList2, 0)) != null) {
                secUid = relationLabelUser2.getSecUid();
            } else {
                secUid = null;
            }
            if (C1754140vdh.LIZIZ(secUid)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unreadshare can't show hit IMFastPanelInteractionReverse, fromUserId: ");
                Aweme aweme2 = this.j;
                if (aweme2 != null && (relationLabel = aweme2.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null && (relationLabelUser = (RelationLabelUser) CollectionsKt___CollectionsKt.getOrNull(userList, 0)) != null) {
                    lValueOf = Long.valueOf(relationLabelUser.getUid());
                }
                sb.append(lValueOf);
                IMLog.LIZIZ("UnreadShareIMReplyPresenter", StringBuilderCache.release(sb));
                return false;
            }
            if (!C412060Fyz.LIZ(videoItemParams.getEventType(), videoItemParams.getAweme().getAid()) && IMProxy.get().getExperimentService().LJIIIIZZ(videoItemParams.getAweme(), videoItemParams.getEventType(), null, true, true) && !i0() && f0()) {
                return true;
            }
            return false;
        }
        if (!C412060Fyz.LIZ(videoItemParams.getEventType(), videoItemParams.getAweme().getAid()) && !C1073000dv5.LIZJ(videoItemParams.getAweme()) && IMProxy.get().getExperimentService().LJIIIIZZ(videoItemParams.getAweme(), videoItemParams.getEventType(), null, false, true) && !i0() && f0()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter
    public final void V(CommentEmoji commentEmoji) {
        Aweme aweme;
        boolean z;
        int i;
        String strLJIIIIZZ;
        String strLJIIIIZZ2;
        Long lValueOf;
        RelationLabelUser relationLabelUser;
        boolean zLJJIJIIJIL;
        String str;
        String str2;
        String nickName;
        String string;
        IMShareStruct iMShareStruct;
        List<IMShareRecordStruct> list;
        IMShareRecordStruct iMShareRecordStruct;
        IMShareStruct iMShareStruct2;
        List<IMShareRecordStruct> list2;
        IMShareRecordStruct iMShareRecordStruct2;
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        IMShareStruct iMShareStruct3;
        List<IMShareRecordStruct> list3;
        IMShareRecordStruct iMShareRecordStruct3;
        IMFastChatEmoji iMFastChatEmoji;
        IMFastChatEmoji iMFastChatEmoji2;
        List<IMShareRecordStruct> list4;
        IMShareRecordStruct iMShareRecordStruct4;
        Intrinsics.checkNotNullParameter(commentEmoji, "commentEmoji");
        String strLIZIZ = commentEmoji.LIZIZ();
        if (strLIZIZ != null && (aweme = this.j) != null) {
            IMShareStruct iMShareStruct4 = aweme.imShare;
            if (iMShareStruct4 != null && (list4 = iMShareStruct4.shareRecords) != null && (iMShareRecordStruct4 = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list4, 0)) != null && C1079540e5d.LIZ(iMShareRecordStruct4)) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC1733310v66 interfaceC1733310v66LJZL = IMProxy.get().getShareService().LJZL(1);
            if (interfaceC1733310v66LJZL != null) {
                if (z) {
                    i = 15;
                } else {
                    i = 13;
                }
                C1752380var c1752380var = new C1752380var(interfaceC1733310v66LJZL, i);
                C1848030y58 c1848030y58 = new C1848030y58();
                c1848030y58.LIZ = this.j;
                c1848030y58.LIZIZ.setEditTextStr(strLIZIZ);
                Map<String, String> mapM0 = m0("inner_emoji");
                boolean z2 = commentEmoji instanceof IMFastChatEmoji;
                if (!z2 || (iMFastChatEmoji2 = (IMFastChatEmoji) commentEmoji) == null || (strLJIIIIZZ = iMFastChatEmoji2.LJIIIIZZ()) == null) {
                    strLJIIIIZZ = "";
                }
                mapM0.put("emoji_log_id", strLJIIIIZZ);
                c1848030y58.LJFF = mapM0;
                c1848030y58.LIZJ = c1752380var;
                if (z2 && (iMFastChatEmoji = (IMFastChatEmoji) commentEmoji) != null) {
                    strLJIIIIZZ2 = iMFastChatEmoji.LJIIIIZZ();
                } else {
                    strLJIIIIZZ2 = null;
                }
                o0("friend_share_section_click", "click_emoji", strLJIIIIZZ2);
                Aweme aweme2 = this.j;
                if (aweme2 != null && (iMShareStruct3 = aweme2.imShare) != null && (list3 = iMShareStruct3.shareRecords) != null && (iMShareRecordStruct3 = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) != null) {
                    lValueOf = Long.valueOf(iMShareRecordStruct3.fromUid);
                } else {
                    lValueOf = null;
                }
                Aweme aweme3 = this.j;
                if (aweme3 != null && (relationLabel = aweme3.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null) {
                    relationLabelUser = (RelationLabelUser) CollectionsKt___CollectionsKt.getOrNull(userList, 0);
                } else {
                    relationLabelUser = null;
                }
                if (z) {
                    IExternalShareService shareService = IMProxy.get().getShareService();
                    Aweme aweme4 = this.j;
                    if (aweme4 != null && (iMShareStruct2 = aweme4.imShare) != null && (list2 = iMShareStruct2.shareRecords) != null && (iMShareRecordStruct2 = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
                        str = iMShareRecordStruct2.convId;
                    } else {
                        str = null;
                    }
                    IMConversation iMConversationLJJIZ = shareService.LJJIZ(str);
                    if (iMConversationLJJIZ != null) {
                        Lazy lazy = IMSendMessageLinkUtils.LIZ;
                        IMSendMessageLinkUtils.LIZ(this.q, iMConversationLJJIZ, LinkScene.FAST_CHAT);
                        Bundle bundle = new Bundle();
                        Aweme aweme5 = this.j;
                        if (aweme5 != null && (iMShareStruct = aweme5.imShare) != null && (list = iMShareStruct.shareRecords) != null && (iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                            str2 = iMShareRecordStruct.convId;
                        } else {
                            str2 = null;
                        }
                        if (relationLabelUser != null) {
                            nickName = relationLabelUser.getNickName();
                        } else {
                            nickName = null;
                        }
                        if (lValueOf != null) {
                            string = lValueOf.toString();
                        } else {
                            string = null;
                        }
                        bundle.putSerializable("mention_data", new MentionData(str2, nickName, string, 0));
                        c1848030y58.LJ = bundle;
                        zLJJIJIIJIL = IMProxy.get().getShareService().LJJZZI(c1848030y58, iMConversationLJJIZ, null);
                    } else {
                        return;
                    }
                } else {
                    Lazy lazy2 = IMSendMessageLinkUtils.LIZ;
                    IMSendMessageLinkUtils.LIZ(this.q, c1848030y58, LinkScene.FAST_CHAT);
                    zLJJIJIIJIL = IMProxy.get().getShareService().LJJIJIIJIL(this.H, String.valueOf(lValueOf), c1848030y58);
                }
                if (zLJJIJIIJIL) {
                    q0();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter, X.C818380Vwn
    public final void initView(View rootView) {
        View viewViewNullable;
        MaxWidthFrameLayout maxWidthFrameLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float fApplyDimension;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.initView(rootView);
        MentionEditText mentionEditText = this.r;
        if (mentionEditText != null) {
            C1072340du1.LIZJ(mentionEditText, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (IMFeedGuideBigFontV2Exp.LIZ()) {
            int i = C08XL.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        fApplyDimension = TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    fApplyDimension = TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }
            } else {
                fApplyDimension = TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
            MentionEditText mentionEditText2 = this.r;
            if (mentionEditText2 != null) {
                mentionEditText2.setTextSize(0, fApplyDimension);
            }
        }
        if (IMFeedGuideBigFontV2Exp.LIZ()) {
            float f = 46;
            this.v = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            CommentBottomInputPresenter.B = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            Query queryFind = getQuery().find(R.id.content);
            if (queryFind != null && (viewViewNullable = queryFind.viewNullable()) != null) {
                ViewGroup.LayoutParams layoutParams = viewViewNullable.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.height = (int) CommentBottomInputPresenter.B;
                }
                if ((viewViewNullable instanceof MaxWidthFrameLayout) && (maxWidthFrameLayout = (MaxWidthFrameLayout) viewViewNullable) != null) {
                    maxWidthFrameLayout.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 260, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
        }
        ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 515);
        if (!IMFeedGuideBigFontV2Exp.LIZ() && IMProxy.get().getFeedService().LIZJ()) {
            float fLIZLLL = IMProxy.get().getFeedService().LIZLLL();
            if (fLIZLLL > 1.0f) {
                aLambdaS908S0100000_24.invoke(Float.valueOf(fLIZLLL));
            }
        }
    }

    public UnreadShareIMReplyPresenter(String str, IFeedBottomBtnAbility iFeedBottomBtnAbility) {
        super(str, iFeedBottomBtnAbility);
        this.C = iFeedBottomBtnAbility;
        this.D = 3;
        this.E = N;
        this.F = "share_feed";
        this.G = new LinkedHashSet();
        this.H = AppContextManager.INSTANCE.getApplicationContext();
        this.f10587J = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(554));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 616));
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(553));
    }

    public final void o0(String event, String str, String str2) {
        Long lValueOf;
        String str3;
        String aid;
        String str4;
        IMShareStruct iMShareStruct;
        List<IMShareRecordStruct> list;
        IMShareRecordStruct iMShareRecordStruct;
        String string;
        IMShareStruct iMShareStruct2;
        List<IMShareRecordStruct> list2;
        IMShareRecordStruct iMShareRecordStruct2;
        IMShareStruct iMShareStruct3;
        List<IMShareRecordStruct> list3;
        IMShareRecordStruct iMShareRecordStruct3;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.j;
        boolean zEquals = false;
        String authorUid = null;
        if (aweme != null && (iMShareStruct3 = aweme.imShare) != null && (list3 = iMShareStruct3.shareRecords) != null && (iMShareRecordStruct3 = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) != null) {
            lValueOf = Long.valueOf(iMShareRecordStruct3.fromUid);
        } else {
            lValueOf = null;
        }
        boolean zLJIIIIZZ = IMProxy.get().getExperimentService().LJIIIIZZ(this.j, this.h, null, a0(), true);
        Aweme aweme2 = this.j;
        if (aweme2 != null && (iMShareStruct2 = aweme2.imShare) != null && (list2 = iMShareStruct2.shareRecords) != null && (iMShareRecordStruct2 = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
            str3 = iMShareRecordStruct2.convId;
        } else {
            str3 = null;
        }
        Aweme aweme3 = this.j;
        if (aweme3 != null && (iMShareStruct = aweme3.imShare) != null && (list = iMShareStruct.shareRecords) != null && (iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (string = Long.valueOf(iMShareRecordStruct.convShortId).toString()) != null) {
            zEquals = string.equals(str3);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        Aweme aweme4 = this.j;
        if (aweme4 != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme5 = this.j;
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("is_unread_share", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("from_user_id", String.valueOf(lValueOf));
        eventMapBuilderNewBuilder.appendParam("enter_method", "friends_share_fast_reply");
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("event_type", str);
        }
        if (zLJIIIIZZ) {
            eventMapBuilderNewBuilder.appendParam("conversation_id", str3);
            if (zEquals) {
                str4 = "group";
            } else {
                str4 = "private";
            }
            eventMapBuilderNewBuilder.appendParam("chat_type", str4);
        }
        if (Intrinsics.areEqual(str, "click_emoji") && str2 != null) {
            eventMapBuilderNewBuilder.appendParam("emoji_log_id", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter", "com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter", "logSection", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
