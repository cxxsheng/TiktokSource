package com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment;

import X.C08CP;
import X.C1056340dUD;
import X.C19391710n2;
import X.C556160Lkp;
import X.C846420X2f;
import X.C847820X7p;
import X.InterfaceC19437710uS;
import X.RunnableC19446210vp;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS175S0100000_38;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.ui.view.CustomBgFollowUserBtn;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.CollectUserInfoViewHolder;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class CollectUserInfoViewHolder extends RecyclerView.ViewHolder {
    public final LifecycleOwner a;
    public final boolean b;
    public final AvatarImageView c;
    public final DuxTextView d;
    public final CustomBgFollowUserBtn e;
    public final View f;
    public final Lazy g;
    public final View h;
    public final Lazy i;
    public final int j;
    public final String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f11865m;
    public String n;
    public final List<String> o;
    public int p;
    public User q;
    public final ValueAnimator r;
    public final RunnableC19446210vp s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11866t;

    public final boolean i2() {
        if (this.itemView.getContext() instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJIJIL((FragmentActivity) context);
        }
        return false;
    }

    public final boolean j2() {
        if (this.itemView.getContext() instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJII((FragmentActivity) context);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (com.ss.android.ugc.aweme.service.RelationService.INSTANCE.lightInteractionService().LIZIZ(r2.getSecUid()) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(int r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.profile.model.User r2 = r5.q
            if (r2 != 0) goto L5
            return
        L5:
            boolean r0 = r5.b
            r4 = 0
            r3 = 1
            if (r0 != 0) goto L20
            if (r6 < 0) goto L45
            r0 = 2
            if (r6 != r0) goto L4c
        L10:
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10uQ r1 = r0.lightInteractionService()
            java.lang.String r0 = r2.getSecUid()
            boolean r0 = r1.LIZIZ(r0)
            if (r0 != 0) goto L4c
        L20:
            r1 = 1
        L21:
            android.view.View r0 = r5.f
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.utils.ViewExtentionKt.LIZIZ(r0, r1)
        L28:
            android.view.View r2 = r5.h
            if (r2 == 0) goto L44
            if (r1 == 0) goto L41
            r0 = 10
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            int r4 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        L41:
            com.ss.android.ugc.aweme.utils.ViewExKt.updateMarginRight(r2, r4)
        L44:
            return
        L45:
            boolean r0 = X.C19315810an.LJIIIZ(r2)
            if (r0 == 0) goto L4c
            goto L10
        L4c:
            r1 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.CollectUserInfoViewHolder.k2(int):void");
    }

    public final void h2(User user, String str) {
        if (NoDoubleClickUtils.isDoubleClick(this.itemView)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.k);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("account_type", this.n);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.LJFF("enter_personal_detail", eventMapBuilderNewBuilder.builder(), CollectionsKt__CollectionsJVMKt.listOf(new C1056340dUD(user.getUid(), this.f11865m)), "com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.CollectUserInfoViewHolder", "com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.CollectUserInfoViewHolder", "goToProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.itemView.getContext(), "aweme://user/profile/");
        smartRouteBuildRoute.withParam("uid", user.getUid());
        smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
        smartRouteBuildRoute.withParam("last_previous_page", this.l);
        smartRouteBuildRoute.withParam("enter_from", this.k);
        smartRouteBuildRoute.withParam("previous_recommend_reason", C19391710n2.LIZIZ.LJJIIJ(user));
        if (RelationService.INSTANCE.isAwemeFamiliar(this.f11865m)) {
            smartRouteBuildRoute.withParam("extra_previous_page_position", "other_places");
            smartRouteBuildRoute.withParam("extra_follow_from_familiar_path", 3);
        } else {
            smartRouteBuildRoute.withParam("extra_follow_from_familiar_path", 1);
        }
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.10vp] */
    public CollectUserInfoViewHolder(LifecycleOwner lifecycleOwner, ViewGroup parent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        int i2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2a49, parent, false));
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = lifecycleOwner;
        RelationService relationService = RelationService.INSTANCE;
        this.b = relationService.abService().LJJIII();
        this.c = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_avatar);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3i7_res_0x7f0abfc9);
        this.d = duxTextView;
        CustomBgFollowUserBtn customBgFollowUserBtn = (CustomBgFollowUserBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ch8);
        customBgFollowUserBtn.setShowFollowBackState(relationService.abService().LJIIIZ());
        this.e = customBgFollowUserBtn;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._37r_res_0x7f0ac3ad);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 614));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.puz);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mkq);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 613));
        this.j = 300138;
        this.k = "video_favourite_list";
        this.l = "";
        this.n = "";
        this.o = new ArrayList();
        this.p = Integer.MIN_VALUE;
        View view = this.itemView;
        int[] iArr = new int[2];
        Context context = view.getContext();
        if (j2()) {
            i = R.color.__res_0x7f060040;
        } else if (i2()) {
            i = R.color.__res_0x7f060091;
        } else {
            i = R.color.BGInputReverse;
        }
        iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.SDQuaternary);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view, "backgroundColor", iArr);
        objectAnimatorOfInt.setDuration(PageSessionHandleDelay.DEFAULT);
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        this.r = objectAnimatorOfInt;
        this.s = new Runnable() { // from class: X.10vp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int layoutPosition = this.a.getLayoutPosition();
                CollectUserInfoViewHolder collectUserInfoViewHolder = this.a;
                if (layoutPosition == collectUserInfoViewHolder.p) {
                    collectUserInfoViewHolder.r.start();
                }
            }
        };
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 615));
        this.f11866t = lazy;
        CommentService.LIZ.getClass();
        CommentColorMode commentColorModeLLIL = CommentServiceImpl.LLLL().LLIL(ObjectExtKt.tryAsFragmentActivity(this.itemView.getContext()));
        if (commentColorModeLLIL != null) {
            if (imageView != null) {
                Context context2 = imageView.getContext();
                int i3 = C846420X2f.LIZ[commentColorModeLLIL.ordinal()];
                if (i3 != 1) {
                    if (i3 != 3) {
                        Intrinsics.checkNotNull(context2);
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C847820X7p.LIZ(R.color.__res_0x7f060187, context2);
                    } else {
                        Intrinsics.checkNotNull(context2);
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C847820X7p.LIZJ(R.color.__res_0x7f060187, context2);
                    }
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060187);
                }
                imageView.setColorFilter(new PorterDuffColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, PorterDuff.Mode.SRC_IN));
            }
            int i4 = C846420X2f.LIZ[commentColorModeLLIL.ordinal()];
            if (i4 != 1) {
                if (i4 != 2) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
            } else {
                i2 = 0;
            }
            InterfaceC19437710uS interfaceC19437710uS = (InterfaceC19437710uS) lazy.getValue();
            if (interfaceC19437710uS != null) {
                interfaceC19437710uS.setupTheme(i2);
            }
        }
        if (j2()) {
            customBgFollowUserBtn.setColorMode(0);
            if (duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_description);
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
            }
        } else if (i2()) {
            customBgFollowUserBtn.setColorMode(1);
            if (duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060095));
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_description);
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060097));
            }
        } else {
            customBgFollowUserBtn.setColorMode(2);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExKt.updateMarginRight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        View view2 = this.itemView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3531));
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ViewGroup.LayoutParams buttonLayoutParams = customBgFollowUserBtn.getButtonLayoutParams();
        if (buttonLayoutParams != null && (layoutParams = customBgFollowUserBtn.getLayoutParams()) != null) {
            buttonLayoutParams.width = iRoundToInt;
            layoutParams.width = iRoundToInt;
            customBgFollowUserBtn.setForceWidth(iRoundToInt);
            customBgFollowUserBtn.setButtonLayoutParams(buttonLayoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customBgFollowUserBtn, layoutParams);
        }
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 740)), new AObjectS175S0100000_38(this, 162));
    }
}
