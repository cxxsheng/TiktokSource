package com.ss.android.ugc.aweme.im.sdk.relations.viewholder;

import X.C0B7U;
import X.C0FF8;
import X.C1435805cv;
import X.C1729700v0H;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1850490y96;
import X.C1850600y9H;
import X.C1850630y9K;
import X.C1850920y9n;
import X.C1853250yDY;
import X.C1866710yZG;
import X.C482901nc;
import X.C504990JkU;
import Y.ACListenerS48S0200000_36;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Deprecated(message = "现有逻辑分拆到BaseUserViewHolder及其子类。如果有改动，BaseUserViewHolder也需要同步")
/* loaded from: classes31.dex */
public final class TopRecommendOnlineUserListViewHolder extends C1850630y9K {

    /* renamed from: t, reason: collision with root package name */
    public static HashMap<String, Pair<Boolean, String>> f10841t;
    public final C0B7U c;
    public final AvatarImageView d;
    public final AppCompatTextView e;
    public final ImageView f;
    public final AppCompatTextView g;
    public final AppCompatTextView h;
    public final FrameLayout i;
    public String j;
    public IMBaseSession k;
    public RecommendFriendsInfo l;

    /* renamed from: m, reason: collision with root package name */
    public final SessionListUserActiveViewModel f10842m;
    public final AObjectS173S0100000_36 n;
    public final Lazy o;
    public final Lazy p;
    public final C1850490y96 q;
    public final Lazy r;
    public final TopRecommendOnlineUserListViewHolder$toChatPage$1 s;

    public final int m2() {
        return ((Number) this.p.getValue()).intValue();
    }

    public final boolean p2() {
        RecommendFriendsInfo recommendFriendsInfo = this.l;
        if (recommendFriendsInfo == null || !recommendFriendsInfo.LJIJJ()) {
            return false;
        }
        return true;
    }

    @Override // X.C1850630y9K
    public final void detachView() {
        EventBusWrapper.unregister(this);
        this.f10842m.Zk1().removeObserver(this.n);
        C1850490y96 c1850490y96 = this.q;
        if (c1850490y96 != null) {
            c1850490y96.LIZJ = false;
            c1850490y96.LIZLLL();
        }
    }

    public final void j2() {
        RecommendFriendsInfo recommendFriendsInfo = this.l;
        if (recommendFriendsInfo != null && !recommendFriendsInfo.f10812t) {
            final ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 731);
            final ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 407);
            Callable callable = new Callable() { // from class: X.01TM
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return aLambdaS867S0100000_36.invoke();
                }
            };
            ExecutorService BACKGROUND_EXECUTOR = Task.BACKGROUND_EXECUTOR;
            Intrinsics.checkNotNullExpressionValue(BACKGROUND_EXECUTOR, "BACKGROUND_EXECUTOR");
            Task.call(callable, BACKGROUND_EXECUTOR).continueWith(new Continuation() { // from class: X.02eP
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    aLambdaS920S0100000_36.invoke(task.getResult());
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // X.C1850630y9K
    public final void n() {
        EventBusWrapper.register(this);
        if (this.itemView.getContext() instanceof FragmentActivity) {
            NextLiveData<Integer> nextLiveDataZk1 = this.f10842m.Zk1();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            nextLiveDataZk1.observe((ComponentActivity) context, this.n);
        }
        C1850490y96 c1850490y96 = this.q;
        if (c1850490y96 != null) {
            c1850490y96.LIZJ = true;
        }
    }

    public final String l2(Boolean bool) {
        String strLJIIIZ;
        RecommendFriendsInfo recommendFriendsInfo = this.l;
        if (recommendFriendsInfo == null) {
            return "recommend";
        }
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL = recommendFriendsInfo.LJIILJJIL();
        if (recommendFriendSubIconLJIILJJIL != null) {
            strLJIIIZ = recommendFriendSubIconLJIILJJIL.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(bool, this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        if (!TextUtils.isEmpty(strLJIIIZ)) {
            return strLJIIIZ;
        }
        if (p2()) {
            return "wish";
        }
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            return "recommend";
        }
        return "online";
    }

    public final void q2(int i) {
        long jLongValue = 0;
        if (i != 2) {
            RecommendFriendsInfo recommendFriendsInfo = this.l;
            if (recommendFriendsInfo != null) {
                recommendFriendsInfo.LJJII(0L);
            }
        } else {
            RecommendFriendsInfo recommendFriendsInfo2 = this.l;
            if (recommendFriendsInfo2 != null) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                String strLJIIL = recommendFriendsInfo2.LJIIL();
                if (strLJIIL == null) {
                    strLJIIL = "";
                }
                Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
                if (lLJIIJ != null) {
                    jLongValue = lLJIIJ.longValue();
                }
                recommendFriendsInfo2.LJJII(jLongValue);
            }
        }
        j2();
    }

    public final Pair<Boolean, String> k2(RecommendFriendsInfo recommendFriendsInfo) {
        long jLongValue;
        boolean online;
        if (recommendFriendsInfo.LJIJJLI()) {
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            recommendFriendsInfo.LJJIIJZLJL(UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SESSION_HEARTBEAT, recommendFriendsInfo.LJII()));
            GroupActiveInfo groupActiveInfoLJIIIZ = recommendFriendsInfo.LJIIIZ();
            if (groupActiveInfoLJIIIZ != null) {
                online = groupActiveInfoLJIIIZ.getOnline();
            } else {
                online = false;
            }
            return new Pair<>(Boolean.valueOf(online), null);
        }
        UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
        String strLJIIL = recommendFriendsInfo.LJIIL();
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
        if (lLJIIJ != null) {
            jLongValue = lLJIIJ.longValue();
        } else {
            jLongValue = 0;
        }
        recommendFriendsInfo.LJJII(jLongValue);
        return UserActiveStatusManager.LJJII(recommendFriendsInfo.LJ());
    }

    @Subscribe
    public final void onFollowSuccess(FollowStatus event) {
        String strLJIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.isEmpty(this.j) || !TextUtils.equals(this.j, event.getUserId())) {
            RecommendFriendsInfo recommendFriendsInfo = this.l;
            String strLJIIL2 = null;
            if (recommendFriendsInfo != null) {
                strLJIIL = recommendFriendsInfo.LJIIL();
            } else {
                strLJIIL = null;
            }
            if (!TextUtils.isEmpty(strLJIIL)) {
                RecommendFriendsInfo recommendFriendsInfo2 = this.l;
                if (recommendFriendsInfo2 != null) {
                    strLJIIL2 = recommendFriendsInfo2.LJIIL();
                }
                if (!TextUtils.equals(strLJIIL2, event.getSecUserId())) {
                    return;
                }
            } else {
                return;
            }
        }
        q2(event.getFollowStatus());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserUpdate(C1853250yDY event) {
        AppCompatTextView appCompatTextView;
        String strLJIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(this.j, event.LIZ)) {
            RecommendFriendsInfo recommendFriendsInfo = this.l;
            if (recommendFriendsInfo != null) {
                strLJIIL = recommendFriendsInfo.LJIIL();
            } else {
                strLJIIL = null;
            }
            if (!Intrinsics.areEqual(strLJIIL, event.LIZIZ)) {
                return;
            }
        }
        IMUser iMUser = event.LIZJ;
        if (iMUser != null && (appCompatTextView = this.e) != null) {
            String strLJIILIIL = C1729700v0H.LJIILIIL(iMUser);
            appCompatTextView.setText(strLJIILIIL);
            RecommendFriendsInfo recommendFriendsInfo2 = this.l;
            if (recommendFriendsInfo2 != null) {
                recommendFriendsInfo2.LJJIIZI(strLJIILIIL);
            }
            q2(event.LIZJ.getFollowStatus());
        }
    }

    public final void o2(String str) {
        String strLJIIIZ;
        String str2;
        String strLIZ;
        String strLJII;
        String str3;
        Long lLJIIIIZZ;
        String strLJII2;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL2;
        String str4;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL3;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL4;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL5;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL6;
        RecommendFriendsInfo recommendFriendsInfo = this.l;
        String strLIZ2 = null;
        if (recommendFriendsInfo != null && (recommendFriendSubIconLJIILJJIL6 = recommendFriendsInfo.LJIILJJIL()) != null) {
            strLJIIIZ = recommendFriendSubIconLJIILJJIL6.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        String str5 = "";
        if (!C1850600y9H.LIZ(strLJIIIZ)) {
            str2 = "";
        } else {
            str2 = "co_play_watch";
        }
        RecommendFriendsInfo recommendFriendsInfo2 = this.l;
        if (recommendFriendsInfo2 != null && (recommendFriendSubIconLJIILJJIL5 = recommendFriendsInfo2.LJIILJJIL()) != null) {
            strLIZ = recommendFriendSubIconLJIILJJIL5.LIZ();
        } else {
            strLIZ = null;
        }
        RecommendFriendsInfo recommendFriendsInfo3 = this.l;
        if (recommendFriendsInfo3 != null && (recommendFriendSubIconLJIILJJIL4 = recommendFriendsInfo3.LJIILJJIL()) != null) {
            strLJII = recommendFriendSubIconLJIILJJIL4.LJII();
        } else {
            strLJII = null;
        }
        if (Intrinsics.areEqual(strLIZ, strLJII)) {
            str3 = "anchor";
        } else {
            str3 = "chat_guest";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from_merge", "message");
        c1849320y7D.LJJIFFI("enter_method", "live_cover");
        c1849320y7D.LJJIFFI("enter_from", "message");
        RecommendFriendsInfo recommendFriendsInfo4 = this.l;
        if (recommendFriendsInfo4 != null && (recommendFriendSubIconLJIILJJIL3 = recommendFriendsInfo4.LJIILJJIL()) != null) {
            lLJIIIIZZ = recommendFriendSubIconLJIILJJIL3.LJIIIIZZ();
        } else {
            lLJIIIIZZ = null;
        }
        c1849320y7D.LJI(lLJIIIIZZ, "room_id");
        RecommendFriendsInfo recommendFriendsInfo5 = this.l;
        if (recommendFriendsInfo5 != null && (str4 = recommendFriendsInfo5.v) != null) {
            str5 = str4;
        }
        c1849320y7D.LJJIFFI("request_id", str5);
        c1849320y7D.LJJIFFI("action_type", "click");
        RecommendFriendsInfo recommendFriendsInfo6 = this.l;
        if (recommendFriendsInfo6 != null && (recommendFriendSubIconLJIILJJIL2 = recommendFriendsInfo6.LJIILJJIL()) != null) {
            strLJII2 = recommendFriendSubIconLJIILJJIL2.LJII();
        } else {
            strLJII2 = null;
        }
        c1849320y7D.LJJIFFI("anchor_id", strLJII2);
        c1849320y7D.LJJIFFI("function_type", str2);
        c1849320y7D.LJJIFFI("privacy_status", "friends");
        c1849320y7D.LJJIFFI("user_id", strLIZ);
        c1849320y7D.LJJIFFI("distribute_source", str3);
        c1849320y7D.LJJIFFI("open_status", "on");
        if (Intrinsics.areEqual(strLJIIIZ, "lianmai")) {
            RecommendFriendsInfo recommendFriendsInfo7 = this.l;
            if (recommendFriendsInfo7 != null && (recommendFriendSubIconLJIILJJIL = recommendFriendsInfo7.LJIILJJIL()) != null) {
                strLIZ2 = recommendFriendSubIconLJIILJJIL.LIZ();
            }
            c1849320y7D.LJJIFFI("link_user_id", strLIZ2);
        }
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopRecommendOnlineUserListViewHolder(View itemView, C0B7U c0b7u) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = c0b7u;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(673));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 322));
        ACListenerS48S0200000_36 aCListenerS48S0200000_36 = new ACListenerS48S0200000_36(this, itemView, 21);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 732));
        this.r = lazy;
        this.s = new TopRecommendOnlineUserListViewHolder$toChatPage$1(this);
        this.d = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bed);
        this.e = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4l4_res_0x7f0ac68f);
        this.g = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1w__res_0x7f0ab56c);
        this.h = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1ly_res_0x7f0ab3a0);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l90);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, aCListenerS48S0200000_36);
        C1850490y96 c1850490y96 = new C1850490y96();
        c1850490y96.LIZIZ = itemView;
        this.q = c1850490y96;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, (View.OnLongClickListener) lazy.getValue());
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f10842m = C504990JkU.LIZ((FragmentActivity) context);
        this.n = new AObjectS173S0100000_36(this, 60);
    }

    public final void i2(BaseInfo baseInfo, int i) {
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        if (!(baseInfo instanceof RecommendFriendsInfo)) {
            return;
        }
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) baseInfo;
        this.l = recommendFriendsInfo;
        Intrinsics.checkNotNull(recommendFriendsInfo);
        if (recommendFriendsInfo.f10812t) {
            AvatarImageView avatarImageView = this.d;
            if (avatarImageView != null) {
                avatarImageView.setImageResource(R.drawable.im_bg_im_online_list_cell_header);
            }
            AppCompatTextView appCompatTextView = this.e;
            if (appCompatTextView != null) {
                appCompatTextView.setText("");
            }
            AppCompatTextView appCompatTextView2 = this.e;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setBackgroundResource(R.drawable.im_bg_im_online_list_cell_name);
                return;
            }
            return;
        }
        C482901nc.LIZIZ(new ALambdaS561S0200000_36(baseInfo, this, 146));
        C0FF8 c0ff8 = new C0FF8();
        RecommendFriendsInfo recommendFriendsInfo2 = this.l;
        Intrinsics.checkNotNull(recommendFriendsInfo2);
        c0ff8.LIZ.LIZIZ = recommendFriendsInfo2.LJIIL();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "TopRecommendOnlineUserListViewHolder-bind";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS920S0100000_36(this, 406));
        boolean z = true;
        CharSequence text = null;
        if (TextUtils.isEmpty(recommendFriendsInfo.LJIIZILJ())) {
            AvatarImageView avatarImageView2 = this.d;
            if (avatarImageView2 != null && (hierarchy2 = avatarImageView2.getHierarchy()) != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setRoundAsCircle(true);
                hierarchy2.setRoundingParams(roundingParams);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url is null: ");
            sb.append(recommendFriendsInfo.LJII());
            sb.append(", ");
            sb.append(recommendFriendsInfo.LJIIL());
            IMLog.i("TopRecommendOnlineUserListViewHolder", StringBuilderCache.release(sb));
        } else {
            ImFrescoHelper.LIZIZ(this.d, recommendFriendsInfo.LJIIZILJ(), "ImFrescoHelper.bindAvatar0");
            AvatarImageView avatarImageView3 = this.d;
            boolean zLJIJJLI = recommendFriendsInfo.LJIJJLI();
            if (avatarImageView3 != null && (hierarchy = avatarImageView3.getHierarchy()) != null) {
                RoundingParams roundingParams2 = new RoundingParams();
                roundingParams2.setRoundAsCircle(!zLJIJJLI);
                hierarchy.setRoundingParams(roundingParams2);
            }
            AvatarImageView avatarImageView4 = this.d;
            if (avatarImageView4 != null) {
                avatarImageView4.setBackgroundDrawable(null);
            }
        }
        AppCompatTextView appCompatTextView3 = this.e;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(C1850920y9n.LIZJ(recommendFriendsInfo));
        }
        AppCompatTextView appCompatTextView4 = this.e;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setBackgroundDrawable(null);
        }
        j2();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        AppCompatTextView appCompatTextView5 = this.e;
        if (appCompatTextView5 != null) {
            text = appCompatTextView5.getText();
        }
        spannableStringBuilder.append(text);
        ImageView imageView = this.f;
        if (imageView != null && imageView.getVisibility() == 0) {
            RecommendFriendsInfo recommendFriendsInfo3 = this.l;
            if (recommendFriendsInfo3 == null || recommendFriendsInfo3.LJIJJLI()) {
                z = false;
            }
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa4));
                sb2.append(',');
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa5));
                sb3.append(',');
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb3));
            }
        }
        C1435805cv.LIZIZ(this.itemView, spannableStringBuilder.toString());
        C1850490y96 c1850490y96 = this.q;
        if (c1850490y96 != null) {
            c1850490y96.LIZ(recommendFriendsInfo);
        }
        this.a = baseInfo;
    }
}
