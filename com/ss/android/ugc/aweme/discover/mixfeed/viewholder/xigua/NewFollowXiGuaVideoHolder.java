package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua;

import X.C0HHR;
import X.C0YE9;
import X.C0YR2;
import X.C0YRM;
import X.C1074360dxH;
import X.C1090860eNt;
import X.C1184410gom;
import X.C1345890l1E;
import X.C21629419e5;
import X.C433901fi;
import X.C8398039t;
import X.C860130Xhw;
import X.C860320XiF;
import X.C861980Xkv;
import X.C861990Xkw;
import X.C862750XmA;
import X.C863910Xo2;
import X.C863940Xo5;
import X.C872770Y5o;
import X.InterfaceC1992507kW;
import X.InterfaceC2238708j8;
import X.InterfaceC863920Xo3;
import X.InterfaceC868510XvS;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import X.RunnableC861000XjL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoRatioStyleExperiment;
import com.ss.android.ugc.aweme.discover.absettings.MixVideoSizeFixForDyLite;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderOtherOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua.NewFollowXiGuaVideoHolder;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.MpClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.MpShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class NewFollowXiGuaVideoHolder extends SearchMixVideoViewHolder {
    public ImageView g7;
    public final InterfaceC863920Xo3 h7;
    public boolean i7;

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void T3() {
        if (this.i7) {
            return;
        }
        super.T3();
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void onResume() {
        this.i7 = true;
        super.onResume();
        this.i7 = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void P2() {
        String str;
        if (this.V1.LJIILIIL) {
            str = "click_cancel_like";
        } else {
            str = "click_like";
        }
        J6("search_result_click", str);
        super.P2();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void U2() {
        super.U2();
        J6("search_result_click", "click_comment");
        MpShowMobEvent mpShowMobEvent = new MpShowMobEvent("click_comment_button");
        mpShowMobEvent.LJJIJIIJI("general_search");
        mpShowMobEvent.LJJLL(LJJJIL().LJIIL);
        mpShowMobEvent.LJLI(this.b.getAid());
        mpShowMobEvent.LJJI("is_fullscreen", "0");
        mpShowMobEvent.post();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final int c3() {
        Context context = getContext();
        if (MixVideoSizeFixForDyLite.LIZ() && (context instanceof FragmentActivity)) {
            return C860130Xhw.LIZ((FragmentActivity) context).Yk1(new ALambdaS852S0100000_21(this, 503));
        }
        return super.c3();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final int d3() {
        Context context = getContext();
        if (MixVideoSizeFixForDyLite.LIZ() && (context instanceof FragmentActivity)) {
            return C860130Xhw.LIZ((FragmentActivity) context).Zk1(new ALambdaS852S0100000_21(this, BuildConfig.VERSION_CODE));
        }
        return super.d3();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void L2() {
        if (this.b == null) {
            return;
        }
        k3();
        G2();
        x2();
        Y3();
        if (!C0HHR.LIZIZ(getContext())) {
            F5();
        }
        TextView textView = this.q4;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
        ImageView imageView = this.p4;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(8);
        ViewGroup viewGroup = this.n4;
        Aweme mAweme = this.b;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        u5(viewGroup, mAweme);
        if (GeneralSearchVideoRatioStyleExperiment.LIZ()) {
            A6(this.b, null);
        }
        ViewGroup viewGroup2 = this.n4;
        if (viewGroup2 != null) {
            TimonTransmit.android_view_View_post(viewGroup2, new RunnableC861000XjL(this));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 1867));
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void G2() {
        UrlModel avatarThumb;
        String strLIZLLL;
        CircleImageView circleImageView = this.k;
        if (this.b.getAuthor() == null) {
            avatarThumb = null;
        } else {
            User author = this.b.getAuthor();
            Intrinsics.checkNotNull(author);
            avatarThumb = author.getAvatarThumb();
        }
        int i = this.I;
        FrescoHelper.LIZLLL(circleImageView, avatarThumb, i, i, null);
        ImageView imageView = this.g7;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (this.b.getAuthor() != null) {
            if (this.b.getAuthor() == null) {
                strLIZLLL = "";
            } else {
                User author2 = this.b.getAuthor();
                Intrinsics.checkNotNull(author2);
                strLIZLLL = UserNameUtils.LIZLLL(author2);
            }
            if (!TextUtils.isEmpty(strLIZLLL)) {
                this.p.setText(strLIZLLL);
            } else {
                Context context = this.itemView.getContext();
                User author3 = this.b.getAuthor();
                Intrinsics.checkNotNull(author3);
                this.p.setText(C1345890l1E.LIZLLL(context, 0, this.b.getNicknamePosition(), author3.getNickname()));
                T2();
            }
            final boolean zLJI = C0YRM.LJI();
            final String strH6 = H6(zLJI);
            Uri.Builder builderBuildUpon = Uri.parse(strH6).buildUpon();
            builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
            builderBuildUpon.appendQueryParameter("launch_from", "ixigua_full_screen_player");
            builderBuildUpon.appendQueryParameter("location", "head");
            if (!zLJI) {
                final String string = builderBuildUpon.toString();
                if (SearchMixVideoViewHolderOtherOptimize.LIZ()) {
                    ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0Xpj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            NewFollowXiGuaVideoHolder newFollowXiGuaVideoHolder = this.a;
                            String str = string;
                            newFollowXiGuaVideoHolder.getClass();
                            if (!TextUtils.isEmpty(str)) {
                                BdpApiUtils.isAppBrandSchema(str);
                                MiniAppServiceProxy.inst().getService().preloadMiniApp(str);
                            }
                        }
                    });
                } else if (!TextUtils.isEmpty(string)) {
                    BdpApiUtils.isAppBrandSchema(string);
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(string);
                }
            }
            Function1<View, Unit> function1 = new Function1<View, Unit>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua.NewFollowXiGuaVideoHolder$bindHeaderView$listener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    View it = view;
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.this$0.I6(strH6, zLJI);
                    return Unit.INSTANCE;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, new ACListenerS40S0100000_2(function1, (Function1<? super View, Unit>) 1870));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS40S0100000_2(function1, (Function1<? super View, Unit>) 1870));
        }
        CircleImageView circleImageView2 = this.k;
        circleImageView2.setContentDescription(circleImageView2.getResources().getString(R.string.__res_0x7f110838, this.p.getText()));
        z5();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void G3(View view) {
        boolean zLJI = C0YRM.LJI();
        I6(H6(zLJI), zLJI);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        EventBusWrapper.unregister(this);
    }

    @Override // X.C868340XvB
    public final void C4(String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        if (this.z6) {
            buttonType = "click_container";
        }
        J6("search_result_click", buttonType);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void n3(FollowFeedLayout followFeedLayout) {
        ImageView imageView;
        super.n3(followFeedLayout);
        if (followFeedLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._1y6_res_0x7f0ab5b5);
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._33g_res_0x7f0ac301);
        } else {
            imageView = null;
        }
        this.g7 = imageView;
    }

    private final String H6(boolean z) {
        CircleImageView mAvatarView = this.k;
        Intrinsics.checkNotNullExpressionValue(mAvatarView, "mAvatarView");
        ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(mAvatarView);
        return C0YRM.LIZIZ(itemMobParamLIZ.LJIIL, this.b.getAid(), z, this.b.getXiguaAuthorUid(), this.b.getAuthorUid(), itemMobParamLIZ.LJFF, itemMobParamLIZ.LJII, this.b.getAid(), null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXigua(C0YE9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.b.getAid())) {
            this.h7.LJIJI(this.itemView.getContext(), this.b);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void U3(View view) {
        super.U3(view);
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ.LJZ("xigua_mp");
        searchResultClickMobEventLIZIZ.LJLLI("0");
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(l5()));
        searchResultClickMobEventLIZIZ.LJJIJIL(this.b.getAid());
        searchResultClickMobEventLIZIZ.LJJI("button_type", "click_share");
        searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(this.b, "search_result_click", LJJJIL().LJII, LJJJIL()));
        searchResultClickMobEventLIZIZ.post();
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void i3(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_k_res_0x7f0aa506);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d118e);
        o2(4.0f, 0.0f, viewStub.inflate());
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_5_res_0x7f0aa4f3);
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d118b);
        o2(12.0f, 0.0f, viewStub2.inflate());
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_e_res_0x7f0aa500);
        viewStub3.setLayoutResource(R.layout.__res_0x7f0d117d);
        o2(12.0f, 0.0f, viewStub3.inflate());
        ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zbq);
        viewStub4.setLayoutResource(R.layout.__res_0x7f0d3143);
        o2(12.0f, 0.0f, viewStub4.inflate());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXigua(C863940Xo5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ.getAid(), this.b.getAid()) && event.LIZIZ == 2) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Aweme aweme = this.b;
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C861980Xkv.LIZ(context, aweme, itemMobParamLJJJIL, new C861990Xkw(C1184410gom.LIZ(itemView).LJFF, event.LIZJ, Integer.valueOf(l5())));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXiguaMiniApp(C863910Xo2 event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ.getAid(), this.b.getAid())) {
            int i = event.LIZJ;
            if (i == 0) {
                CircleImageView mAvatarView = this.k;
                Intrinsics.checkNotNullExpressionValue(mAvatarView, "mAvatarView");
                ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(mAvatarView);
                boolean zLJI = C0YRM.LJI();
                String str = itemMobParamLIZ.LJIIL;
                String aid = this.b.getAid();
                String xiguaAuthorUid = event.LIZ.getXiguaAuthorUid();
                User user = event.LIZIZ;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                String strLIZIZ = C0YRM.LIZIZ(str, aid, zLJI, xiguaAuthorUid, uid, itemMobParamLIZ.LJFF, itemMobParamLIZ.LJII, this.b.getAid(), null);
                Uri.Builder builderBuildUpon = Uri.parse(strLIZIZ).buildUpon();
                String str2 = MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER;
                builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, str2);
                builderBuildUpon.appendQueryParameter("launch_from", "ixigua_full_screen_player");
                builderBuildUpon.appendQueryParameter("location", "head");
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0YRM.LJ(context, strLIZIZ, C0YRM.LJI());
                MpClickMobEvent mpClickMobEvent = new MpClickMobEvent();
                mpClickMobEvent.LJJI("mp_id", BdpApiUtils.getAppId(strLIZIZ));
                mpClickMobEvent.LJJIJIL(this.b.getAid());
                mpClickMobEvent.LJJI(Scene.SCENE_SERVICE, str2);
                mpClickMobEvent.LJJIJIIJI("general_search");
                mpClickMobEvent.LJJLIIJ(Integer.valueOf(getPosition()));
                mpClickMobEvent.LJJLL(LJJJIL().LJIIL);
                mpClickMobEvent.LJJZ(LJJJIL().LJFF);
                mpClickMobEvent.LJLI(this.b.getAid());
                mpClickMobEvent.LJJI("position", "head");
                mpClickMobEvent.post();
                J6("search_result_click", "click_user");
                return;
            }
            if (i != 1) {
                return;
            }
            J6("search_result_click", "click_comment");
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void m3(InterfaceC872300Y3t interfaceC872300Y3t, InterfaceC872790Y5q interfaceC872790Y5q) {
        if (this.v != null) {
            TextView textView = this.w;
            if (C433901fi.LIZIZ(this.p1)) {
                textView = new TextView(getContext());
            }
            Intrinsics.checkNotNull(interfaceC872300Y3t);
            this.V1 = new C872770Y5o(interfaceC872300Y3t.getContext(), this.v, textView, interfaceC872790Y5q, this.a5);
        }
    }

    public final void I6(String str, boolean z) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0YRM.LJ(context, str, z);
        MpClickMobEvent mpClickMobEvent = new MpClickMobEvent();
        mpClickMobEvent.LJJI("mp_id", "tt2bdc5d61b4f69b9e");
        mpClickMobEvent.LJJIJIL(this.b.getAid());
        mpClickMobEvent.LJJI(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
        mpClickMobEvent.LJJIJIIJI("general_search");
        mpClickMobEvent.LJJLIIJ(Integer.valueOf(getPosition()));
        mpClickMobEvent.LJJLL(LJJJIL().LJIIL);
        mpClickMobEvent.LJJZ(LJJJIL().LJFF);
        mpClickMobEvent.LJLI(this.b.getAid());
        mpClickMobEvent.LJJI("position", "head");
        mpClickMobEvent.post();
        J6("search_result_click", "click_user");
    }

    public final void J6(String str, String aladinButtonType) {
        int i;
        Intrinsics.checkNotNullParameter(aladinButtonType, "aladinButtonType");
        int iLIZ = C860320XiF.LIZ(this.b);
        int i2 = 1;
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) == 0) {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        if (TextUtils.equals("search_result_click", "search_result_click")) {
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
            searchResultClickMobEventLIZIZ.LJZ("xigua_mp");
            searchResultClickMobEventLIZIZ.LJLLI("0");
            searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(l5()));
            searchResultClickMobEventLIZIZ.LJJIFFI(this.b.getAuthorUid());
            searchResultClickMobEventLIZIZ.LJJIJIL(this.b.getAid());
            searchResultClickMobEventLIZIZ.LJJI("button_type", aladinButtonType);
            searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(this.b, "search_result_click", LJJJIL().LJII, LJJJIL()));
            String strValueOf = String.valueOf(i2);
            searchResultClickMobEventLIZIZ.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultClickMobEventLIZIZ.LJ("is_red", strValueOf, c8398039t);
            searchResultClickMobEventLIZIZ.LJ("is_bold", String.valueOf(i), c8398039t);
            searchResultClickMobEventLIZIZ.post();
            return;
        }
        if (!TextUtils.equals("search_result_show", "search_result_click")) {
            return;
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(LJJJIL());
        searchResultShowMobEventLIZJ.LJZ("xigua_mp");
        searchResultShowMobEventLIZJ.LJLLI("0");
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(l5()));
        searchResultShowMobEventLIZJ.LJJIFFI(this.b.getAuthorUid());
        searchResultShowMobEventLIZJ.LJJIJIL(this.b.getAid());
        searchResultShowMobEventLIZJ.appendExtraParams(C0YR2.LJ(this.b, "search_result_show", LJJJIL().LJII, LJJJIL()));
        String strValueOf2 = String.valueOf(i2);
        searchResultShowMobEventLIZJ.getClass();
        C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
        searchResultShowMobEventLIZJ.LJ("is_red", strValueOf2, c8398039t2);
        searchResultShowMobEventLIZJ.LJ("is_bold", String.valueOf(i), c8398039t2);
        searchResultShowMobEventLIZJ.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder
    public final void r5(C1090860eNt panelScene, LongPressDialogMobBean mobBean) {
        Intrinsics.checkNotNullParameter(panelScene, "panelScene");
        Intrinsics.checkNotNullParameter(mobBean, "mobBean");
        if (SearchLongPressPanelExp.LIZ()) {
            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
            builder.LIZJ(this.b);
            String str = this.p1;
            if (str == null) {
                str = "";
            }
            builder.LJII(str);
            builder.LIZ("search_result_all_cover");
            builder.LJJJLIIL(mobBean);
            Bundle bundle = panelScene.LJII;
            Intrinsics.checkNotNull(bundle);
            builder.LJIIJ(bundle);
            builder.LJIIJJI(MapsKt__MapsKt.mapOf(TuplesKt.to("is_inner", "0"), TuplesKt.to("search_params", MapsKt__MapsKt.mapOf(TuplesKt.to("search_id", LJJJIL().LJIIL), TuplesKt.to("search_result_id", ((LinkedHashMap) LJJJIL().LJJJIL).get("search_result_id"))))));
            LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
            LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
            LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, LongPressPanelOccasion.STANDARD);
            longPressPanelParamsLIZ.LJIIJ(LongPressPanelSubSceneEnum.SEARCH_OUTER);
            LongPressPanelLauncher.launch(this.O5, longPressPanelParamsLIZ, (InterfaceC2238708j8<C21629419e5>) null);
            return;
        }
        super.r5(panelScene, mobBean);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
        boolean z;
        super.t2(aweme, list, list2, interfaceC868510XvS);
        AwemeService.LJIJI().LLIIIZ(aweme);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        String str = C1184410gom.LIZ(itemView).LJJLIIIJ;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        l3(itemView, str, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewFollowXiGuaVideoHolder(FollowFeedLayout itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel) {
        super(itemView, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h7 = CommercializeGlueService.LJJIFFI().LJII();
    }
}
