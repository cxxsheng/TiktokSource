package com.ss.android.ugc.aweme.hotspot.discuss.view.discuss;

import X.AbstractC1073680dwB;
import X.AbstractC1073720dwF;
import X.C1044620dBJ;
import X.C1319970kLQ;
import X.C1655106Ti;
import X.C1HGI;
import X.C2227308hI;
import X.C786970UnE;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class HotSpotDiscussOriginDiscussViewHolder extends AbstractC1073680dwB {
    public static final int q;
    public final Lazy a;
    public final Lazy b;
    public int c;
    public int d;
    public Comment e;
    public final Lazy f;
    public final View g;
    public final double h;
    public final double i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10415m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    static {
        UnitUtils.dp2px(16.0d);
        q = UnitUtils.dp2px(32.0d);
    }

    public final ImageView j2() {
        return (ImageView) this.f10415m.getValue();
    }

    public final TextView k2() {
        return (TextView) this.n.getValue();
    }

    public final boolean l2() {
        String uid;
        User user;
        Comment comment = this.e;
        if (comment != null && (user = comment.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        return Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId());
    }

    public final void o2() {
        String uid;
        Integer numLJIILIIL;
        User user;
        int diggCount;
        Comment comment = this.e;
        int diggCount2 = 0;
        if (comment != null && comment.getUserDigged() == 1) {
            j2().setImageDrawable(this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f082515));
            k2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060097));
            Comment comment2 = this.e;
            if (comment2 != null) {
                comment2.setUserDigged(0);
            }
            Comment comment3 = this.e;
            if (comment3 != null) {
                diggCount = comment3.getDiggCount();
            } else {
                diggCount = 1;
            }
            Comment comment4 = this.e;
            if (comment4 != null) {
                comment4.setDiggCount(diggCount - 1);
            }
            k2().setText(C1HGI.LIZIZ(diggCount - 1));
        } else {
            j2().setImageDrawable(this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f082514));
            k2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060156));
            Comment comment5 = this.e;
            if (comment5 != null) {
                comment5.setUserDigged(1);
            }
            Comment comment6 = this.e;
            if (comment6 != null) {
                diggCount2 = comment6.getDiggCount();
            }
            Comment comment7 = this.e;
            if (comment7 != null) {
                comment7.setDiggCount(diggCount2 + 1);
            }
            k2().setText(C1HGI.LIZIZ(diggCount2 + 1));
            HotSpotParam hotSpotParam = (HotSpotParam) this.b.getValue();
            String strLIZLLL = C1319970kLQ.LIZLLL((FragmentActivity) this.a.getValue());
            Comment comment8 = this.e;
            String previousPage = null;
            if (comment8 != null && (user = comment8.getUser()) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            Comment comment9 = this.e;
            if (comment9 != null) {
                numLJIILIIL = C1044620dBJ.LJIILIIL(comment9);
            } else {
                numLJIILIIL = null;
            }
            Comment comment10 = this.e;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page_hot_comment");
            if (hotSpotParam != null) {
                previousPage = hotSpotParam.getPreviousPage();
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
            eventMapBuilderNewBuilder.appendParam("trending_topic", strLIZLLL);
            eventMapBuilderNewBuilder.appendParam("is_comment_card", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            eventMapBuilderNewBuilder.appendParam("parent_comment_id", C1044620dBJ.LJIJ(comment10));
            eventMapBuilderNewBuilder.appendParam("is_high_quality_comment", numLJIILIIL);
            eventMapBuilderNewBuilder.appendParam("contain_audio", C1044620dBJ.LJ(comment10));
            TrackerAttributionWrapper.mobClickHelperOnEventV3(DiggNotCheckLoginExperiment.LIZ(), eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "sendLikeComment", "(Lcom/ss/android/ugc/aweme/search/model/HotSpotParam;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
        }
        j2().animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.0dq5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.j2().animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
            }
        }).start();
    }

    public final void m2(Integer num) {
        Drawable drawable;
        if (C786970UnE.LIZIZ(this.e)) {
            drawable = this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f0824ff);
        } else if (num != null && num.intValue() == 1) {
            drawable = this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f0824fc);
        } else {
            drawable = this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f0824fd);
        }
        View view = this.g;
        if (view != null) {
            view.setBackground(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotDiscussOriginDiscussViewHolder(final View itemView) {
        new AbstractC1073720dwF(itemView) { // from class: X.0dwB
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
            }
        };
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(itemView, 744));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 600));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(itemView, 604));
        this.f = lazy;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f77);
        double fixedScreenWidth = ScreenUtils.getFixedScreenWidth(itemView.getContext()) - q;
        this.h = 0.5d * fixedScreenWidth;
        this.i = fixedScreenWidth * 0.78d;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(itemView, 602));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(itemView, 601));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 496));
        this.f10415m = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 494));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 495));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(itemView, 603));
        this.o = lazy2;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(itemView, this, 79));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS41S0100000_3(this, 343));
        Activity activity = ViewUtils.getActivity(itemView.getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((C1655106Ti) lazy.getValue()).b.observe((ComponentActivity) activity, new AObjectS162S0100000_24(this, 79));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy2.getValue(), new ACListenerS61S0100000_24(this, 91));
        getAdapterPosition();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1073720dwF
    public final void h2(Comment comment) {
        UrlModel avatarThumb;
        String nickname;
        if (comment != null && !Intrinsics.areEqual(this.e, comment)) {
            this.e = comment;
            m2((Integer) ((C1655106Ti) this.f.getValue()).b.getValue());
            User user = comment.getUser();
            String string = null;
            if (user != null) {
                avatarThumb = user.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
            lightenImageRequestBuilderLoad.into((SmartImageView) this.k.getValue());
            lightenImageRequestBuilderLoad.display();
            if (C786970UnE.LIZIZ(comment)) {
                ViewUtils.LJIILJJIL(false, k2(), j2());
            } else {
                ViewUtils.LJIILJJIL(true, k2(), j2());
            }
            TextView textView = (TextView) this.l.getValue();
            User user2 = comment.getUser();
            if (user2 != null) {
                nickname = user2.getNickname();
            } else {
                nickname = null;
            }
            textView.setText(nickname);
            k2().setText(C1HGI.LIZIZ(comment.getDiggCount()));
            TextView textView2 = (TextView) this.p.getValue();
            if (textView2 != null) {
                Context context = this.itemView.getContext();
                String text = comment.getText();
                if (text != null) {
                    string = StringsKt__StringsKt.trim((CharSequence) text).toString();
                }
                textView2.setText(EmojiViewHelper.convertToEmojiSpan(context, string, ((TextView) this.p.getValue()).getLineHeight()));
            }
            if (comment.isUserDigged()) {
                j2().setImageDrawable(this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f082514));
                k2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060156));
            } else {
                j2().setImageDrawable(this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f082515));
                k2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060097));
            }
        }
    }
}
