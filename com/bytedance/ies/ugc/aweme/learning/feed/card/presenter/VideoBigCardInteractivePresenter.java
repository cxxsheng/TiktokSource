package com.bytedance.ies.ugc.aweme.learning.feed.card.presenter;

import X.C0BEF;
import X.C10FX;
import X.C19321610bj;
import X.C19350610gP;
import X.C19442110vA;
import X.C19442610vF;
import X.C1AHQ;
import X.C1AIX;
import X.C207520162h;
import X.C2227308hI;
import X.C414000G5b;
import X.C556160Lkp;
import X.InterfaceC1382030lxW;
import X.InterfaceC19442410vD;
import X.InterfaceC19442910vI;
import X.InterfaceC19443510vO;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS75S0100000_38;
import Y.AObjectS175S0100000_38;
import android.animation.Animator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.learning.feed.card.presenter.VideoBigCardInteractivePresenter;
import com.bytedance.ies.ugc.aweme.learning.feed.card.view.FollowAnimationView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class VideoBigCardInteractivePresenter extends C10FX {
    public final C1AIX b;
    public int c;
    public final Lazy d;
    public SmartImageView e;
    public DuxTextView f;
    public FollowAnimationView g;
    public DuxTextView h;
    public ImageView i;
    public InterfaceC19442410vD j;
    public C19442610vF k;
    public final AObjectS175S0100000_38 l;

    /* renamed from: m, reason: collision with root package name */
    public C19442110vA f7726m;
    public C19350610gP n;

    public final C1AHQ a0() {
        return (C1AHQ) this.d.getValue();
    }

    public final Aweme getAweme() {
        if (this.c < ((ArrayList) a0().d).size()) {
            return ((C414000G5b) ((ArrayList) a0().d).get(this.c)).LIZIZ();
        }
        return null;
    }

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.j = null;
        this.f7726m = null;
        C19442610vF c19442610vF = this.k;
        if (c19442610vF != null) {
            IUserService iUserService = C556160Lkp.LIZ;
            Intrinsics.checkNotNull(c19442610vF);
            iUserService.LIZIZ(c19442610vF);
            C19442610vF c19442610vF2 = this.k;
            if (c19442610vF2 != null) {
                iUserService.LJJJLL(c19442610vF2.n);
            }
            C19442610vF c19442610vF3 = this.k;
            if (c19442610vF3 != null) {
                c19442610vF3.e = null;
            }
            this.k = null;
        }
        a0().f.removeObserver(this.l);
        FollowAnimationView followAnimationView = this.g;
        if (followAnimationView != null) {
            followAnimationView.setMLifecycleOwner(null);
        }
        this.n = null;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.10vA] */
    public final void Z() {
        final User author;
        final FollowAnimationView followAnimationView;
        Aweme aweme = getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null && (followAnimationView = this.g) != null) {
            followAnimationView.setMLifecycleOwner(getFragment().getViewLifecycleOwner());
            if (author.getFollowStatus() != 1 && author.getFollowStatus() != 3 && author.getFollowStatus() != 2) {
                followAnimationView.setImageResource(R.drawable.__res_0x7f0813eb);
                ViewExtensionsKt.LJIIIIZZ(followAnimationView);
                if (this.k == null) {
                    C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) followAnimationView, (InterfaceC19442910vI) this.n, false);
                    c19442610vF.i = true;
                    this.k = c19442610vF;
                }
                C19442610vF c19442610vF2 = this.k;
                if (c19442610vF2 != null) {
                    c19442610vF2.h = new C0BEF() { // from class: X.10vB
                        @Override // X.C0BEF
                        public final void onClick(View view) {
                            followAnimationView.setClickable(false);
                        }
                    };
                }
                if (this.f7726m == null) {
                    this.f7726m = new InterfaceC19443510vO() { // from class: X.10vA
                        @Override // X.InterfaceC19443510vO
                        public final void LIZ(FollowStatus followStatus) {
                            Boolean boolValueOf;
                            User user = author;
                            if (followStatus != null) {
                                user.setFollowStatus(followStatus.getFollowStatus());
                                if (author.getFollowStatus() == 1 || author.getFollowStatus() == 4 || author.getFollowStatus() == 2) {
                                    InterfaceC19442410vD interfaceC19442410vD = this.j;
                                    if (interfaceC19442410vD != null) {
                                        boolValueOf = Boolean.valueOf(interfaceC19442410vD.io());
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (CommonUtilsKt.LJIILJJIL(boolValueOf)) {
                                        return;
                                    }
                                    VideoBigCardInteractivePresenter videoBigCardInteractivePresenter = this;
                                    final FollowAnimationView followAnimationView2 = followAnimationView;
                                    videoBigCardInteractivePresenter.getClass();
                                    followAnimationView2.clearAnimation();
                                    followAnimationView2.setVisibility(0);
                                    followAnimationView2.setAnimation("anim_follow_people_style_new.json");
                                    followAnimationView2.removeAllAnimatorListeners();
                                    followAnimationView2.addAnimatorListener(new C845870X0c() { // from class: X.0X0d
                                        public DelegateAnimatorListener _d_p;

                                        @Override // X.C845870X0c, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            ViewExtensionsKt.makeGone(followAnimationView2);
                                        }
                                    });
                                    followAnimationView2.playAnimation();
                                }
                            }
                        }
                    };
                }
                if (c19442610vF2 != null) {
                    c19442610vF2.e = this.f7726m;
                    c19442610vF2.LJ(author);
                    return;
                }
                return;
            }
            FollowAnimationView followAnimationView2 = this.g;
            if (followAnimationView2 == null) {
                return;
            }
            ViewExtensionsKt.makeGone(followAnimationView2);
        }
    }

    @Override // X.C10FX
    public final void W() {
        Aweme awemeLIZIZ;
        Long lValueOf;
        String nickname;
        int length;
        String uid;
        String nickname2;
        this.e = (SmartImageView) V(R.id.omh);
        this.f = (DuxTextView) V(R.id.omm);
        this.i = (ImageView) V(R.id.oml);
        View view = getQuery().find(R.id.olk).view();
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.omi);
        this.g = (FollowAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.omk);
        List<C414000G5b> list = a0().d;
        int i = this.c;
        ArrayList arrayList = (ArrayList) list;
        if (i < arrayList.size() && (awemeLIZIZ = ((C414000G5b) arrayList.get(i)).LIZIZ()) != null) {
            DuxTextView duxTextView = this.f;
            if (duxTextView != null) {
                duxTextView.setText(awemeLIZIZ.simpleDesc);
            }
            AwemeStatistics statistics = awemeLIZIZ.getStatistics();
            UrlModel avatarThumb = null;
            if (statistics != null) {
                lValueOf = Long.valueOf(statistics.getPlayCount());
            } else {
                lValueOf = null;
            }
            String strLJFF = CommonUtilsKt.LJFF(lValueOf, AFLambdaS336S0000000_38.get$arr$(25));
            StringBuilder sb = StringBuilderCache.get();
            User author = awemeLIZIZ.getAuthor();
            if (author != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(" · ");
            sb.append(strLJFF);
            sb.append("次观看 · ");
            long createTime = awemeLIZIZ.getCreateTime();
            Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = AppContextManager.INSTANCE.getApplicationContext();
            }
            String strLIZ = C207520162h.LIZ(createTime * 1000, currentActivity);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "formatCommentCreateTimeDesc(...)");
            sb.append(strLIZ);
            String strRelease = StringBuilderCache.release(sb);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
            User author2 = awemeLIZIZ.getAuthor();
            if (author2 != null && (nickname2 = author2.getNickname()) != null) {
                length = nickname2.length();
            } else {
                length = 0;
            }
            DuxTextView duxTextView2 = this.h;
            if (duxTextView2 != null) {
                duxTextView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0Wzx
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view2) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    SmartImageView smartImageView = this.a.e;
                    if (smartImageView != null) {
                        smartImageView.performClick();
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                    ds.setUnderlineText(false);
                }
            }, 0, length, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823")), length, (strRelease.length() - length) + length, 17);
            DuxTextView duxTextView3 = this.h;
            if (duxTextView3 != null) {
                duxTextView3.setText(spannableStringBuilder);
            }
            if (this.b.getFragment().getContext() != null) {
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                User author3 = awemeLIZIZ.getAuthor();
                if (author3 != null) {
                    uid = author3.getUid();
                } else {
                    uid = null;
                }
                if (iAccountUserServiceUserService.isMe(uid)) {
                    avatarThumb = AccountProxyService.userService().getCurUser().getAvatarThumb();
                } else {
                    User author4 = awemeLIZIZ.getAuthor();
                    if (author4 != null) {
                        avatarThumb = author4.getAvatarThumb();
                    }
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.intoImageView(this.e);
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.roundAsCircle(true);
                builderNewBuilder.LIZIZ = 1.0f;
                builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823");
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.display();
                a0().f.observe(this.b.getFragment().getViewLifecycleOwner(), this.l);
                ImageView imageView = this.i;
                if (imageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS57S0100000_20(this, 48));
                }
            }
        }
        Z();
        ACListenerS75S0100000_38 aCListenerS75S0100000_38 = new ACListenerS75S0100000_38(this, 0);
        SmartImageView smartImageView = this.e;
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, aCListenerS75S0100000_38);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.10gP] */
    public VideoBigCardInteractivePresenter(C1AIX vhContext, int i) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.b = vhContext;
        this.c = i;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 33));
        this.l = new AObjectS175S0100000_38(this, 4);
        this.n = new C19321610bj() { // from class: X.10gP
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 88;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                return -1;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "homepage_learn";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterMethod() {
                return "follow_button";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                return "";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i2, User user) {
                String str;
                String aid;
                int awemeType;
                if (i2 == 0) {
                    str = "follow_cancel";
                } else {
                    str = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str);
                followUserEvent.LJIJJLI(this.LIZ.getAweme());
                followUserEvent.LIZJ = "homepage_learn";
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                Aweme aweme = this.LIZ.getAweme();
                String requestId = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                followUserEvent.LJJIIJZLJL = aid;
                followUserEvent.LJJJJZI = "";
                followUserEvent.LJLI = C192241102q.LIZIZ(user);
                followUserEvent.LJJLI = "follow_button";
                followUserEvent.LIZLLL("outer_type", "top_big_card");
                followUserEvent.LJLJLLL = "homepage_learn";
                Aweme aweme2 = this.LIZ.getAweme();
                if (aweme2 != null) {
                    awemeType = aweme2.getAwemeType();
                } else {
                    awemeType = 0;
                }
                followUserEvent.LJLJLJ = awemeType;
                Aweme aweme3 = this.LIZ.getAweme();
                if (aweme3 != null) {
                    requestId = aweme3.getRequestId();
                }
                followUserEvent.LJJJLZIJ = requestId;
                followUserEvent.post();
            }
        };
    }
}
