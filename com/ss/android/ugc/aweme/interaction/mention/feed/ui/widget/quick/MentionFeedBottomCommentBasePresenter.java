package com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick;

import X.C1035290cwG;
import X.C1066510dkc;
import X.C1072850duq;
import X.C1072880dut;
import X.C1072910duw;
import X.C1072920dux;
import X.C1072950dv0;
import X.C1072960dv1;
import X.C817760Vvn;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.interaction.mention.feed.util.MentionFeedCommentManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class MentionFeedBottomCommentBasePresenter extends DetailFeedQPresenter<FeedParam> {
    public MentionEditText a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public ConstraintLayout e;
    public final C1072910duw f;

    public void Z() {
        MentionEditText mentionEditText = this.a;
        if (mentionEditText != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mentionEditText, null);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, null);
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, null);
        }
    }

    public final void a0() {
        DmtToast.makeNeutralToast(getDetailFeedContext().getActivity(), R.string.__res_0x7f11bbf8, 0).show();
    }

    public Map<String, String> T() {
        String string;
        MutableLiveData<C1072920dux> mutableLiveData;
        C1072920dux value;
        User userLJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", this.f.j.LIZ);
        linkedHashMap.put("mention_play_method", this.f.j.LIZIZ);
        linkedHashMap.put("account_type", "at");
        C1072910duw c1072910duw = this.f;
        if (c1072910duw == null || (mutableLiveData = c1072910duw.a) == null || (value = mutableLiveData.getValue()) == null || (userLJFF = value.LJFF()) == null || (string = Integer.valueOf(userLJFF.getFollowStatus()).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("reply_relation_tag", string);
        return linkedHashMap;
    }

    public void U() {
        final Aweme awemeLIZ;
        Comment commentLIZ;
        C1072920dux value = this.f.a.getValue();
        final String cid = null;
        if (value != null) {
            awemeLIZ = value.LIZ();
            Comment commentLIZJ = value.LIZJ();
            if (commentLIZJ != null && (commentLIZ = C1072850duq.LIZ(commentLIZJ)) != null) {
                cid = commentLIZ.getCid();
            }
        } else {
            awemeLIZ = null;
        }
        Function3<Boolean, Boolean, Boolean, Unit> function3 = new Function3<Boolean, Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter$initClickListener$clickLambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Boolean bool3) {
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                boolean zBooleanValue3 = bool3.booleanValue();
                C1072910duw c1072910duw = this.this$0.f;
                if (c1072910duw != null) {
                    c1072910duw.n = "mention_feed_bottom_reply_bar";
                }
                Aweme aweme = awemeLIZ;
                String str = cid;
                MentionFeedBottomCommentBasePresenter mentionFeedBottomCommentBasePresenter = this.this$0;
                if (aweme != null && !TextUtils.isEmpty(str)) {
                    C1072910duw c1072910duw2 = mentionFeedBottomCommentBasePresenter.f;
                    MentionFeedCommentManager mentionFeedCommentManager = c1072910duw2.f;
                    if (str == null) {
                        str = "";
                    }
                    mentionFeedCommentManager.LIZIZ(aweme, str, new C1066510dkc(zBooleanValue, zBooleanValue2, zBooleanValue3), c1072910duw2.n, mentionFeedBottomCommentBasePresenter.T());
                }
                return Unit.INSTANCE;
            }
        };
        MentionEditText mentionEditText = this.a;
        if (mentionEditText != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mentionEditText, new ACListenerS16S0200000_2(function3, this, 729));
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(function3, this, 730));
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS16S0200000_2(function3, this, 731));
        }
        ImageView imageView3 = this.d;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS16S0200000_2(function3, this, 732));
        }
    }

    public void V() {
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qq4);
        if (viewStub == null) {
            return;
        }
        viewStub.inflate();
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qqz);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qqy);
        this.a = (MentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qq1);
        this.e = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k4z);
        MentionEditText mentionEditText = this.a;
        if (mentionEditText != null) {
            mentionEditText.setFocusable(false);
            mentionEditText.setFocusableInTouchMode(false);
            mentionEditText.setInputType(0);
            mentionEditText.setKeyListener(null);
        }
    }

    public final void W() {
        C1072920dux value;
        String aid;
        String authorUid;
        String strLIZ;
        User userLJFF;
        User userLJFF2;
        String uid;
        Aweme awemeLIZ;
        Aweme awemeLIZ2;
        MutableLiveData<C1072920dux> mutableLiveData = this.f.a;
        if (mutableLiveData != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = "";
        if (value == null || (awemeLIZ2 = value.LIZ()) == null || (aid = awemeLIZ2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (value == null || (awemeLIZ = value.LIZ()) == null || (authorUid = awemeLIZ.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (value != null && (userLJFF2 = value.LJFF()) != null && (uid = userLJFF2.getUid()) != null) {
            str = uid;
        }
        eventMapBuilderNewBuilder.appendParam("from_user_id", str);
        if (value != null && (userLJFF = value.LJFF()) != null) {
            strLIZ = C1035290cwG.LIZ(userLJFF);
        } else {
            strLIZ = "0";
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", strLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mention_feed_bottom_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter", "com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter", "mobBarClick", "()V", "0");
    }

    public final void X() {
        C1072920dux value;
        String aid;
        User userLJFF;
        String uid;
        Aweme awemeLIZ;
        MutableLiveData<C1072920dux> mutableLiveData = this.f.a;
        String str = null;
        if (mutableLiveData != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        C1072950dv0 c1072950dv0 = this.f.j;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (value == null || (awemeLIZ = value.LIZ()) == null || (aid = awemeLIZ.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (value != null && (userLJFF = value.LJFF()) != null && (uid = userLJFF.getUid()) != null) {
            str2 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (c1072950dv0 != null) {
            str = c1072950dv0.LIZ;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.f.n);
        eventMapBuilderNewBuilder.appendParam("mention_play_method", c1072950dv0.LIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter", "com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter", "mobEnterText", "()V", "0");
    }

    public void b0() {
        String remarkName;
        User userLJFF;
        String nickname;
        User userLJFF2;
        User userLJFF3;
        C1072920dux value = this.f.a.getValue();
        if (value != null && (userLJFF3 = value.LJFF()) != null) {
            remarkName = userLJFF3.getRemarkName();
        } else {
            remarkName = null;
        }
        if (TextUtils.isEmpty(remarkName) ? value == null || (userLJFF = value.LJFF()) == null || (nickname = userLJFF.getNickname()) == null : value == null || (userLJFF2 = value.LJFF()) == null || (nickname = userLJFF2.getRemarkName()) == null) {
            nickname = "";
        }
        MentionEditText mentionEditText = this.a;
        if (mentionEditText != null) {
            mentionEditText.setText("");
        }
        MentionEditText mentionEditText2 = this.a;
        if (mentionEditText2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C817760Vvn.LJFF(R.string.__res_0x7f11bc1b));
            sb.append(" @");
            sb.append(nickname);
            mentionEditText2.setHint(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionFeedBottomCommentBasePresenter(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.f = (C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(detailFeedContext, 643)).getValue();
    }

    public void Y(C1072920dux item) {
        CommentInputManager commentInputManagerLJIILJJIL;
        CommentService commentServiceLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        FragmentActivity activity = getDetailFeedContext().getActivity();
        if (activity != null && (commentServiceLIZ = this.f.f.LIZ()) != null) {
            commentServiceLIZ.LLJJJJJIL(activity);
        }
        if (item.LIZ() != null && !Intrinsics.areEqual(item.LIZ().getAid(), "mention_feed_empty_aid")) {
            ConstraintLayout constraintLayout = this.e;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            Integer numLJ = item.LJ();
            if (numLJ != null) {
                if (numLJ.intValue() != 3 && numLJ.intValue() != 1) {
                    if (numLJ.intValue() == 2) {
                        if (item.LJIIIIZZ()) {
                            U();
                        } else {
                            a0();
                            if (item.LIZ() != null) {
                                ALambdaS497S0200000_24 aLambdaS497S0200000_24 = new ALambdaS497S0200000_24(this, item, 120);
                                MentionEditText mentionEditText = this.a;
                                if (mentionEditText != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mentionEditText, new ACListenerS40S0100000_2(aLambdaS497S0200000_24, (Function1<? super View, Unit>) 2988));
                                }
                                ImageView imageView = this.b;
                                if (imageView != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(aLambdaS497S0200000_24, (Function1<? super View, Unit>) 2988));
                                }
                                ImageView imageView2 = this.c;
                                if (imageView2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(aLambdaS497S0200000_24, (Function1<? super View, Unit>) 2988));
                                }
                            }
                        }
                    }
                } else if (item.LIZ() != null) {
                    MentionFeedCommentManager mentionFeedCommentManager = this.f.f;
                    MentionEditText mentionEditText2 = this.a;
                    ImageView imageView3 = this.c;
                    ImageView imageView4 = this.b;
                    ImageView imageView5 = this.d;
                    mentionFeedCommentManager.getClass();
                    final String str = "";
                    ICommentInputManager iCommentInputManager = mentionFeedCommentManager.LIZJ;
                    if (iCommentInputManager != null && (commentInputManagerLJIILJJIL = iCommentInputManager.LJIILJJIL()) != null) {
                        commentInputManagerLJIILJJIL.LJIIJ(mentionEditText2, "commentInputManager_edit");
                        commentInputManagerLJIILJJIL.LJIIJ(imageView3, "commentInputManager_at");
                        commentInputManagerLJIILJJIL.LJIIJ(imageView4, "commentInputManager_emoji");
                        commentInputManagerLJIILJJIL.LJIIJ(imageView5, "commentInputManager_image");
                        commentInputManagerLJIILJJIL.LJIILL(new ICmtInputManagerParam() { // from class: X.0dke
                            @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                            public final void updateParam(CommentInputParam commentInputParam) {
                                if (commentInputParam != null) {
                                    String str2 = str;
                                    String str3 = str;
                                    C1054510dRG c1054510dRG = commentInputParam.LJFF;
                                    c1054510dRG.LIZ = str2;
                                    c1054510dRG.LIZIZ = str3;
                                    commentInputParam.LJI.LIZ = false;
                                }
                            }
                        });
                        commentInputManagerLJIILJJIL.build();
                    }
                    ICommentInputManager iCommentInputManager2 = mentionFeedCommentManager.LIZJ;
                    if (iCommentInputManager2 != null) {
                        iCommentInputManager2.LIZJ(new C1072960dv1(this));
                        iCommentInputManager2.LIZJ(new C1072880dut(this));
                    }
                }
            }
            b0();
            return;
        }
        Z();
        ConstraintLayout constraintLayout2 = this.e;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            r6 = this;
            super.onBind(r7)
            boolean r0 = r6.hasBind()
            if (r0 != 0) goto L7b
            r6.V()
            X.0duw r0 = r6.f
            com.ss.android.ugc.aweme.interaction.mention.feed.util.MentionFeedCommentManager r5 = r0.f
            r5.getClass()
            X.0tB6 r0 = r5.LIZ
            r4 = 0
            if (r0 == 0) goto L82
            androidx.fragment.app.Fragment r3 = r0.getFragmentP()
            if (r3 == 0) goto L82
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.comment.services.CommentService r2 = r5.LIZ()
            r3.hashCode()
            X.0duy r1 = new X.0duy
            r1.<init>()
            com.ss.android.ugc.aweme.comment.param.CommentPublishScene r0 = com.ss.android.ugc.aweme.comment.param.CommentPublishScene.MENTION_FEED
            com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager r1 = r2.LLJLLIL(r3, r1, r0, r4)
            r5.LIZJ = r1
            if (r1 == 0) goto L48
            r1.LJIILJJIL()
            X.0dkd r0 = new X.0dkd
            r0.<init>()
            r1.LJIILL(r0)
            r1.build()
        L48:
            com.ss.android.ugc.aweme.comment.input.ICommentInputManager r1 = r5.LIZJ
            if (r1 == 0) goto L5c
            X.0dv1 r0 = new X.0dv1
            r0.<init>(r6)
            r1.LIZJ(r0)
            X.0dut r0 = new X.0dut
            r0.<init>(r6)
            r1.LIZJ(r0)
        L5c:
            X.0tB6 r0 = r6.getFeedContext()
            androidx.fragment.app.Fragment r3 = r0.getFragmentP()
            if (r3 == 0) goto L7b
            X.0duw r0 = r6.f
            androidx.lifecycle.MutableLiveData<X.0dux> r2 = r0.a
            if (r2 == 0) goto L7b
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 536(0x218, float:7.51E-43)
            r1.<init>(r6, r0)
            X.04xo r0 = new X.04xo
            r0.<init>(r1)
            r2.observe(r3, r0)
        L7b:
            return
        L7c:
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            if (r0 != 0) goto L5c
        L82:
            java.lang.String r0 = "mentionfeed comment manager fragment not attaching\n"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
