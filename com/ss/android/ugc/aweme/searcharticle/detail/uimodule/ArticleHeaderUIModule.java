package com.ss.android.ugc.aweme.searcharticle.detail.uimodule;

import X.AbstractC2377509De;
import X.C2245908kI;
import Y.ACListenerS37S0200000_24;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleTopInfoPresenter;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleHeaderUIModule extends BaseQUIModule {
    @Override // com.ss.android.ugc.aweme.searcharticle.detail.uimodule.BaseQUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d2f32;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ArticleHeaderUIModule";
    }

    public ArticleHeaderUIModule() {
        super(R.id.a4y);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new ArticleTopInfoPresenter());
        qGroupPresenter2.add(new C2245908kI());
        qGroupPresenter2.add(new AbstractC2377509De() { // from class: X.0doD
            @Override // X.AbstractC2377409Dd
            public final void U() {
                View view = getQuery().find(R.id.a45).view();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS37S0200000_24(this, view, 88));
            }
        });
        qGroupPresenter2.add(new AbstractC2377509De() { // from class: X.0XLl
            @Override // X.AbstractC2377409Dd
            public final void U() {
                final Aweme aweme;
                final User author;
                C2177108Yc c2177108Yc = this.a;
                if (c2177108Yc == null || (aweme = c2177108Yc.b) == null || (author = aweme.getAuthor()) == null) {
                    return;
                }
                final FollowUserButton followUserButton = (FollowUserButton) getQuery().find(R.id.a4z).view();
                C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) followUserButton, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10gQ
                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final int LIZ() {
                        return 692;
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final String getEnterMethod() {
                        return "follow_button";
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final int LIZIZ() {
                        RelationService.INSTANCE.followService().LIZ();
                        return C19358410hf.LIZ.LIZ(getEnterFrom());
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final String getEnterFrom() {
                        ArticleDetailParams articleDetailParams;
                        String enterFrom;
                        C2177108Yc c2177108Yc2 = this.a;
                        if (c2177108Yc2 == null || (articleDetailParams = c2177108Yc2.a) == null || (enterFrom = articleDetailParams.getEnterFrom()) == null) {
                            return "";
                        }
                        return enterFrom;
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final void LJ(int i, User user) throws Resources.NotFoundException {
                        String str;
                        String str2;
                        ArticleDetailParams articleDetailParams;
                        String str3;
                        followUserButton.LJIIIZ(i, user.getFollowerStatus());
                        if (i == 0) {
                            str = "follow_cancel";
                        } else {
                            str = "follow";
                        }
                        FollowUserEvent followUserEvent = new FollowUserEvent(str);
                        followUserEvent.LJIJJLI(aweme);
                        followUserEvent.LIZJ = getEnterFrom();
                        String uid = user.getUid();
                        followUserEvent.LJJJLL = uid;
                        followUserEvent.LLFII = uid;
                        followUserEvent.LJJIIJZLJL = aweme.getAid();
                        followUserEvent.LJJJJZI = "";
                        followUserEvent.LJLI = C192241102q.LIZIZ(user);
                        followUserEvent.LJJLI = "follow_button";
                        followUserEvent.LJLJLJ = aweme.getAwemeType();
                        followUserEvent.LJJJLZIJ = aweme.getRequestId();
                        if (Intrinsics.areEqual(str, "follow_cancel")) {
                            if (user.getFollowStatus() == 2) {
                                str3 = "be_followed";
                            } else {
                                str3 = "unfollow";
                            }
                            followUserEvent.LJJZ = str3;
                        } else {
                            if (user.getFollowerStatus() == 1) {
                                str2 = "mutual";
                            } else {
                                str2 = "single";
                            }
                            followUserEvent.LJJZ = str2;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                        C2177108Yc c2177108Yc2 = this.a;
                        if (c2177108Yc2 != null) {
                            articleDetailParams = c2177108Yc2.a;
                        } else {
                            articleDetailParams = null;
                        }
                        C1068830doM.LIZ(eventMapBuilderNewBuilder, articleDetailParams, aweme, "c306389.d0");
                        followUserEvent.LJIIIZ(eventMapBuilderNewBuilder.builder());
                        followUserEvent.post();
                    }
                }, false);
                c19442610vF.e = new InterfaceC19443510vO() { // from class: X.07qs
                    @Override // X.InterfaceC19443510vO
                    public final void LIZ(FollowStatus followStatus) {
                        author.setFollowStatus(followStatus.getFollowStatus());
                        C556160Lkp.LIZ.LJIJ(followStatus.getFollowStatus(), author);
                    }
                };
                c19442610vF.LJ(author);
            }
        });
        return qGroupPresenter2;
    }
}
