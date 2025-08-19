package com.ss.android.ugc.aweme.interaction.digg.vh;

import X.C01B9;
import X.C08CP;
import X.C1080000e6N;
import X.C19321610bj;
import X.C19439710um;
import X.C19439810un;
import X.C19442610vF;
import X.C19446310vq;
import X.C21629519e6;
import X.C556160Lkp;
import X.C846550X2s;
import X.InterfaceC1082820eAv;
import X.InterfaceC19437710uS;
import X.InterfaceC19443510vO;
import X.InterfaceC19443610vP;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.ui.view.CustomBgFollowUserBtn;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.interaction.digg.vh.LikeUsersViewHolder;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class LikeUsersViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int u = 0;
    public final LifecycleOwner a;
    public final Set<String> b;
    public final AvatarImageView c;
    public final TextView d;
    public final CustomBgFollowUserBtn e;
    public final View f;
    public final LinearLayout g;
    public final C19442610vF h;
    public final RelationUserNameBlock i;
    public final Context j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10946m;
    public User n;
    public Object o;
    public Aweme p;
    public final InterfaceC1082820eAv q;
    public final boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final View f10947t;

    public LikeUsersViewHolder() {
        throw null;
    }

    /* renamed from: com.ss.android.ugc.aweme.interaction.digg.vh.LikeUsersViewHolder$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass3(Object obj) {
            super(0, obj, LikeUsersViewHolder.class, "isFromFamiliarAweme", "isFromFamiliarAweme()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            LikeUsersViewHolder likeUsersViewHolder = (LikeUsersViewHolder) this.receiver;
            likeUsersViewHolder.getClass();
            return Boolean.valueOf(RelationService.INSTANCE.isAwemeFamiliar(likeUsersViewHolder.p));
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.interaction.digg.vh.LikeUsersViewHolder$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass5(Object obj) {
            super(0, obj, LikeUsersViewHolder.class, "isFromFamiliarAweme", "isFromFamiliarAweme()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            LikeUsersViewHolder likeUsersViewHolder = (LikeUsersViewHolder) this.receiver;
            likeUsersViewHolder.getClass();
            return Boolean.valueOf(RelationService.INSTANCE.isAwemeFamiliar(likeUsersViewHolder.p));
        }
    }

    public final boolean i2() {
        if (this.j instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = this.j;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJIJIL((FragmentActivity) context);
        }
        return false;
    }

    public final boolean j2() {
        if (this.j instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = this.j;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJII((FragmentActivity) context);
        }
        return false;
    }

    public final String h2() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.p;
        String uid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        User user = this.n;
        if (user != null) {
            uid = user.getUid();
        }
        sb.append(uid);
        return StringBuilderCache.release(sb);
    }

    public final void l2(C19442610vF c19442610vF) {
        String str;
        if (c19442610vF instanceof FollowAndMessageBlock) {
            if (C21629519e6.LJJJJLL(this.p) && !PrivacyPermissionService.LIZIZ.LIZ(this.p)) {
                str = "own_video_like_list";
            } else {
                str = "video_like_list";
            }
            ((FollowAndMessageBlock) c19442610vF).LJIJJ(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (X.C1080000e6N.LIZ(r1.getSecUid()) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(int r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.profile.model.User r1 = r5.n
            if (r1 != 0) goto L5
            return
        L5:
            boolean r0 = r5.r
            r4 = 0
            r3 = 1
            if (r0 != 0) goto L1a
            if (r6 < 0) goto L3f
            r0 = 2
            if (r6 != r0) goto L46
        L10:
            java.lang.String r0 = r1.getSecUid()
            boolean r0 = X.C1080000e6N.LIZ(r0)
            if (r0 == 0) goto L46
        L1a:
            r1 = 1
        L1b:
            android.view.View r0 = r5.f
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.utils.ViewExtentionKt.LIZIZ(r0, r1)
        L22:
            android.view.View r2 = r5.f10947t
            if (r2 == 0) goto L3e
            if (r1 == 0) goto L3b
            r0 = 10
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            int r4 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        L3b:
            com.ss.android.ugc.aweme.utils.ViewExKt.updateMarginRight(r2, r4)
        L3e:
            return
        L3f:
            boolean r0 = X.C19315810an.LJIIIZ(r1)
            if (r0 == 0) goto L46
            goto L10
        L46:
            r1 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.digg.vh.LikeUsersViewHolder.k2(int):void");
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [X.10bj, X.10vY] */
    public LikeUsersViewHolder(LifecycleOwner lifecycleOwner, final View view, Set set) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ;
        ViewGroup.LayoutParams layoutParams;
        int i;
        IImUserActiveService userActiveStatusService;
        super(view);
        this.a = lifecycleOwner;
        this.b = set;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._37r_res_0x7f0ac3ad);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.j = context;
        this.k = "";
        this.l = "";
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
            activeStatusViewHolderHolderLJ = userActiveStatusService.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ntz), UserActiveFetchScene.SHARE_PULL, view.getContext());
        } else {
            activeStatusViewHolderHolderLJ = null;
        }
        this.q = activeStatusViewHolderHolderLJ;
        RelationService relationService = RelationService.INSTANCE;
        boolean zLJJIII = relationService.abService().LJJIII();
        this.r = zLJJIII;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mkq);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, view, 63));
        this.s = lazy;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._35w_res_0x7f0ac362);
        this.f10947t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = avatarImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3i7_res_0x7f0abfc9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_description);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbq);
        CustomBgFollowUserBtn customBgFollowUserBtn = (CustomBgFollowUserBtn) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        customBgFollowUserBtn.setShowFollowBackState(relationService.abService().LJIIIZ());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "also(...)");
        this.e = customBgFollowUserBtn;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ey4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = lifecycleOwner;
        c19439810un.LIZ = false;
        C19442610vF c19442610vF = null;
        this.i = new RelationUserNameBlock(textView, null, new C19439710um(c19439810un));
        ?? r9 = new C19321610bj() { // from class: X.10vY
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 28;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return this.LIZ.l;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                return this.LIZ.k;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                if (Intrinsics.areEqual(this.LIZ.k, "homepage_hot")) {
                    return 13;
                }
                if (Intrinsics.areEqual(this.LIZ.k, "homepage_familiar")) {
                    return 24;
                }
                if (Intrinsics.areEqual(this.LIZ.k, "personal_homepage")) {
                    return 31;
                }
                if (Intrinsics.areEqual(this.LIZ.k, "others_homepage")) {
                    return 19;
                }
                return -1;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i2, User user) throws Resources.NotFoundException {
                String str;
                String str2;
                String str3;
                CharSequence string;
                FollowAndMessageBlock followAndMessageBlock;
                Intrinsics.checkNotNullParameter(user, "user");
                if (IMProxy.get().getExperimentService().LJJIJIIJI() && i2 == 2) {
                    C19442610vF c19442610vF2 = this.LIZ.h;
                    if (!(c19442610vF2 instanceof FollowAndMessageBlock) || (followAndMessageBlock = (FollowAndMessageBlock) c19442610vF2) == null || (string = followAndMessageBlock.LJIIZILJ()) == null) {
                        string = view.getResources().getString(R.string.__res_0x7f117ac6);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    this.LIZ.e.setFollowedText(string);
                } else {
                    this.LIZ.e.LJIIIZ(i2, user.getFollowerStatus());
                }
                if (i2 == 0) {
                    str = "follow_cancel";
                } else {
                    str = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str);
                followUserEvent.LIZJ = this.LIZ.l;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                LikeUsersViewHolder likeUsersViewHolder = this.LIZ;
                followUserEvent.LJJJJZI = likeUsersViewHolder.k;
                followUserEvent.LJL = RelationService.INSTANCE.isAwemeFamiliar(likeUsersViewHolder.p) ? 1 : 0;
                followUserEvent.LJLI = C192241102q.LIZIZ(user);
                followUserEvent.LJZI = this.LIZ.f10946m;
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
                followUserEvent.post();
            }
        };
        if (zLJJIII || C1080000e6N.LIZ("")) {
            if (IMProxy.get().getExperimentService().LJJIJIIJI()) {
                FollowAndMessageBlock followAndMessageBlock = new FollowAndMessageBlock(customBgFollowUserBtn, r9, new AnonymousClass3(this));
                followAndMessageBlock.y = avatarImageView;
                followAndMessageBlock.D = "video_like_list";
                l2(followAndMessageBlock);
                followAndMessageBlock.I = true;
                c19442610vF = followAndMessageBlock;
            } else {
                c19442610vF = new C19442610vF(customBgFollowUserBtn, (C19321610bj) r9, new AnonymousClass5(this));
            }
        }
        this.h = c19442610vF;
        if (c19442610vF != null) {
            c19442610vF.e = new InterfaceC19443510vO() { // from class: X.10ve
                @Override // X.InterfaceC19443510vO
                public final void LIZ(FollowStatus followStatus) {
                }
            };
            c19442610vF.k = new InterfaceC19443610vP() { // from class: X.10vj
                @Override // X.InterfaceC19443610vP
                public final boolean LIZ(int i2) {
                    return false;
                }
            };
        }
        CommentService.LIZ.getClass();
        CommentColorMode commentColorModeLLIL = CommentServiceImpl.LLLL().LLIL(ObjectExtKt.tryAsFragmentActivity(context));
        if (commentColorModeLLIL != null) {
            C1080000e6N.LIZIZ(duxImageView, commentColorModeLLIL);
            InterfaceC19437710uS interfaceC19437710uS = (InterfaceC19437710uS) lazy.getValue();
            if (interfaceC19437710uS != null) {
                int i2 = C846550X2s.LIZ[commentColorModeLLIL.ordinal()];
                if (i2 != 1) {
                    if (i2 != 3) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 0;
                }
                interfaceC19437710uS.setupTheme(i);
            }
        }
        if (j2()) {
            customBgFollowUserBtn.setColorMode(0);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
        } else if (i2()) {
            customBgFollowUserBtn.setColorMode(1);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060095));
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060097));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExKt.updateMarginRight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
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
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 554)), new AObjectS175S0100000_38(this, 108));
        if (C01B9.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz);
            C19446310vq c19446310vq = C19446310vq.LIZ;
            LargeFontRule largeFontRule = LargeFontRule.MAX_130;
            c19446310vq.LIZIZ(textView, 15, largeFontRule);
            if (textView2 != null) {
                c19446310vq.LIZIZ(textView2, 13, largeFontRule);
            }
            c19446310vq.LIZLLL(customBgFollowUserBtn, -1, 28, largeFontRule);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customBgFollowUserBtn, R.id.cdk);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                c19446310vq.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, -1, 28, largeFontRule);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customBgFollowUserBtn, R.id.ch_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                c19446310vq.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 14, largeFontRule);
            }
        }
    }
}
