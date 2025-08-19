package com.ss.android.ugc.aweme.flowfeed.ui;

import X.C0XNL;
import X.C0YV6;
import X.C0YVK;
import X.C1050820dLJ;
import X.C193I;
import X.C1HGI;
import X.InterfaceC868510XvS;
import Y.ACListenerS7S0300000_6;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class FollowFeedCommentLayout extends LinearLayout {
    public RecyclerView a;
    public LinearLayout b;
    public CircleImageView c;
    public DmtTextView d;
    public int e;
    public View f;
    public CommentLikeListView g;
    public int h;
    public String i;
    public List<Comment> j;
    public Aweme k;
    public List<User> l;

    /* renamed from: m, reason: collision with root package name */
    public long f10211m;
    public boolean n;
    public C0YVK o;

    public interface a {
        void LIZLLL(Aweme aweme, List<User> list, Comment comment, String str, Map<String, Object> map);

        void LJIILJJIL();

        void LJJIIJ(View view, Aweme aweme, boolean z, String str, Map map);

        void LJJIIJZLJL(Aweme aweme, Comment comment, int i);

        void LJJIIZI(Aweme aweme);

        void LJJIJIIJI(Aweme aweme, User user, Comment comment, Map map);

        void LJJIJL(Aweme aweme, Comment comment, String str, Map map, View view);

        void LJJJJI(String str, String str2);
    }

    public long getFirstFrameTime() {
        return this.f10211m;
    }

    public CommentLikeListView getLayoutLikes() {
        return this.g;
    }

    public final void LIZIZ() {
        long diggCount;
        if (!this.n) {
            return;
        }
        Aweme aweme = this.k;
        if (aweme != null && aweme.getStatistics() != null) {
            diggCount = this.k.getStatistics().getDiggCount();
        } else {
            diggCount = 0;
        }
        this.g.LIZ(this.l, diggCount, this.k);
    }

    public final void LJII() {
        if (this.b.getVisibility() == 0) {
            return;
        }
        this.b.setVisibility(0);
        LinearLayout linearLayout = this.b;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.c.getLayoutParams().height);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((View) linearLayout, 161));
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.start();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        new FollowFeedCommentLayout_ViewBinding(this, this);
        this.a.setFocusableInTouchMode(false);
        C0YVK c0yvk = new C0YVK();
        this.o = c0yvk;
        c0yvk.setShowFooter(false);
        this.a.setAdapter(this.o);
        this.a.setLayoutManager(new c(getContext()));
    }

    public final void LIZJ() {
        long commentCount;
        List<Comment> list;
        if (!this.n) {
            return;
        }
        Aweme aweme = this.k;
        if (aweme != null && aweme.getStatistics() != null) {
            commentCount = this.k.getStatistics().getCommentCount();
        } else {
            commentCount = 0;
        }
        if (commentCount > 0 && (list = this.j) != null && commentCount > list.size()) {
            this.d.setVisibility(0);
            this.d.setText(String.format(getResources().getString(R.string.__res_0x7f118394), C1HGI.LIZ(commentCount)));
            this.b.setPadding(0, UnitUtils.dp2px(10.0d), 0, UnitUtils.dp2px(12.0d));
        } else {
            this.d.setVisibility(8);
            this.b.setPadding(0, UnitUtils.dp2px(12.0d), 0, UnitUtils.dp2px(12.0d));
        }
    }

    public final void LJFF() {
        List<Comment> list;
        if (this.a.getVisibility() == 8) {
            this.a.setVisibility(0);
        }
        if (!this.n && (list = this.j) != null && list.size() > 1) {
            if (this.k.isAd()) {
                return;
            }
            Comment comment = this.j.get(1);
            if (AccountProxyService.userService().getCurUser() != null && comment.getUser() != null && TextUtils.equals(AccountProxyService.userService().getCurUser().getUid(), comment.getUser().getUid())) {
                this.j.remove(1);
            }
        }
        C0YVK c0yvk = this.o;
        if (c0yvk != null) {
            c0yvk.notifyDataSetChanged();
        }
    }

    public void setEventType(String str) {
        this.i = str;
    }

    public void setPageType(int i) {
        this.h = i;
    }

    public void setCommentBackground(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        this.a.setBackground(drawable);
    }

    public void setFirstFrameTime(long j) {
        this.f10211m = j;
        C0YVK c0yvk = this.o;
        if (c0yvk != null) {
            c0yvk.H = j;
        }
    }

    public final void LJ(int i) {
        C0YVK c0yvk = this.o;
        if (c0yvk != null) {
            c0yvk.notifyItemRemoved(i);
            if (CollectionUtils.isEmpty(this.o.mItems)) {
                this.a.setVisibility(8);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ui.FollowFeedCommentLayout", "com_ss_android_ugc_aweme_flowfeed_ui_FollowFeedCommentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setDisplayType(boolean z) {
        this.n = z;
        if (z) {
            int iDp2px = UnitUtils.dp2px(8.0d);
            setBackgroundResource(R.drawable.__res_0x7f081f61);
            this.f.setVisibility(0);
            this.g.setVisibility(0);
            this.b.setVisibility(0);
            this.d.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.a.getLayoutParams();
            layoutParams.topMargin = 0;
            layoutParams.rightMargin = iDp2px;
            layoutParams.leftMargin = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams2.topMargin = 0;
            layoutParams2.rightMargin = iDp2px;
            layoutParams2.leftMargin = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams2);
            DmtTextView dmtTextView = this.d;
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) dmtTextView.getLayoutParams();
            layoutParams3.rightMargin = iDp2px;
            layoutParams3.leftMargin = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams3);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.g.getLayoutParams();
            layoutParams4.topMargin = iDp2px;
            layoutParams4.rightMargin = iDp2px;
            layoutParams4.leftMargin = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams4);
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.c.getLayoutParams();
            layoutParams5.width = UnitUtils.dp2px(16.0d);
            layoutParams5.height = UnitUtils.dp2px(16.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams5);
            CircleImageView circleImageView = this.c;
            circleImageView.p = false;
            circleImageView.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f081f67).build().getSourceUri());
            return;
        }
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.b.setVisibility(8);
        this.d.setVisibility(8);
    }

    public FollowFeedCommentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public final void LIZLLL(int i, Boolean bool) {
        List<Comment> list;
        if (bool != null && i >= 0 && (list = this.j) != null && i < list.size()) {
            this.j.get(i).setUserDigged(bool.booleanValue() ? 1 : 0);
        }
        C0YVK c0yvk = this.o;
        if (c0yvk != null) {
            c0yvk.notifyItemChanged(i, CmtVhUiUpdateEvent.DIGG);
        }
    }

    public final void LJI(int i, boolean z) {
        C0YVK c0yvk = this.o;
        RecyclerView root = this.a;
        c0yvk.getClass();
        Intrinsics.checkNotNullParameter(root, "root");
        C0YV6 c0yv6 = c0yvk.x;
        c0yv6.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            c0yv6.LIZIZ.add(c0yv6.LIZ.LJLJI(root, z));
        }
    }

    public final void LIZ(final Aweme aweme, List list, final List list2, final InterfaceC868510XvS interfaceC868510XvS) {
        List<Comment> list3;
        String uid;
        String secUid;
        this.j = list;
        this.k = aweme;
        this.l = list2;
        if (aweme.isAd()) {
            AwemeStatistics statistics = this.k.getStatistics();
            CommentStruct commentArea = AwemeRawAdExtensions.LIZIZ(this.k).getCommentArea();
            if (commentArea != null && (commentArea.getShowCommentNumber() != -1 ? statistics == null || statistics.getCommentCount() + statistics.getDiggCount() + statistics.getShareCount() >= commentArea.getShowCommentNumber() : statistics == null || statistics.getCommentCount() > 0) && AwemeRawAdExtensions.LIZIZ(this.k).isCommentAreaSwitch() && commentArea.getType() != 1 && (CollectionUtils.isEmpty(this.j) || !(this.j.get(0) instanceof CommentStruct))) {
                if ((!this.n && C193I.LJIIJJI(this.i)) || this.j == null) {
                    this.j = new ArrayList();
                }
                commentArea.setAid(this.k.getAid());
                commentArea.setAwemeId(this.k.getAid());
                User user = new User();
                if (this.k.getAuthor() == null) {
                    uid = "";
                } else {
                    uid = this.k.getAuthor().getUid();
                }
                user.setUid(uid);
                if (this.k.getAuthor() == null) {
                    secUid = "";
                } else {
                    secUid = this.k.getAuthor().getSecUid();
                }
                user.setSecUid(secUid);
                user.setAvatarThumb(commentArea.getAvatarIcon());
                commentArea.setUser(user);
                this.j.add(0, commentArea);
            }
        }
        if (!this.n && (list3 = this.j) != null && list3.size() > 2) {
            Comment comment = this.j.get(0);
            Comment comment2 = this.j.get(1);
            this.j.clear();
            this.j.add(comment);
            this.j.add(comment2);
        }
        if (this.n) {
            LIZJ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS7S0300000_6(interfaceC868510XvS, aweme, this, 33));
            this.g.setDiggCountCallback(new e(this));
            LIZIZ();
            this.g.setEventType(this.i);
            this.g.setAuthorId(this.k.getAuthorUid());
            this.g.setAwemeId(this.k.getAid());
        } else if (AccountProxyService.userService().getCurUser().getAvatarThumb() != null) {
            CircleImageView circleImageView = this.c;
            UrlModel avatarThumb = AccountProxyService.userService().getCurUser().getAvatarThumb();
            int i = this.e;
            FrescoHelper.LIZLLL(circleImageView, avatarThumb, i, i, null);
        } else {
            CircleImageView circleImageView2 = this.c;
            int i2 = this.e;
            FrescoHelper.LJIILIIL(circleImageView2, "", i2, i2);
        }
        if (CollectionUtils.isEmpty(this.j)) {
            this.a.setVisibility(8);
        } else {
            this.a.setVisibility(0);
        }
        this.a.setLayoutManager(new f(getContext()));
        this.a.setFocusable(false);
        final boolean z = this.n;
        final String str = this.i;
        final int i3 = this.h;
        new Object(aweme, list2, interfaceC868510XvS, z, str, i3) { // from class: X.0YV7
            public final List<User> LIZ;
            public final FollowFeedCommentLayout.a LIZIZ;

            {
                this.LIZ = list2;
                this.LIZIZ = interfaceC868510XvS;
            }
        };
        C0YVK c0yvk = this.o;
        c0yvk.getClass();
        c0yvk.y = aweme;
        c0yvk.z = list2;
        c0yvk.A = interfaceC868510XvS;
        c0yvk.B = z;
        c0yvk.C = str;
        c0yvk.D = i3;
        c0yvk.E = C1050820dLJ.LIZ(aweme);
        this.o.setData(this.j);
        this.o.notifyDataSetChanged();
        if (!aweme.isCmtSwt()) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }
}
