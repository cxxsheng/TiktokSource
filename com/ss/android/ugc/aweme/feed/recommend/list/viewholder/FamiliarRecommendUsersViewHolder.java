package com.ss.android.ugc.aweme.feed.recommend.list.viewholder;

import X.C019T;
import X.C1225270hsg;
import X.C1621630sBy;
import X.C19315810an;
import X.C19321610bj;
import X.C19391710n2;
import X.C19439710um;
import X.C19439810un;
import X.C19442610vF;
import X.C19444710va;
import X.C19447010vx;
import X.C19447210vz;
import X.C19447310w0;
import X.C19452010wl;
import X.C3181015c;
import X.C967230bAU;
import X.InterfaceC1082820eAv;
import X.InterfaceC19437710uS;
import X.InterfaceC19443510vO;
import X.InterfaceC19443610vP;
import X.InterfaceC19446610vt;
import X.InterfaceC781030Ude;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.feed.recommend.list.viewholder.FamiliarRecommendUsersViewHolder;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class FamiliarRecommendUsersViewHolder extends C19447310w0 {
    public static final /* synthetic */ int A = 0;
    public final LifecycleOwner a;
    public final AvatarImageView b;
    public final TextView c;
    public final TextView d;
    public final FollowUserButton e;
    public final ImageView f;
    public final InterfaceC19446610vt g;
    public final RelationUserNameBlock h;
    public final Context i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public User f10069m;
    public FriendRecommendLabelUserStruct n;
    public Object o;
    public Set<String> p;
    public Aweme q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f10070t;
    public String u;
    public final InterfaceC1082820eAv v;
    public final ImageView w;
    public final Lazy x;
    public boolean y;
    public final Lazy z;

    public final String i2() {
        if (IMProxy.get().getUserActiveStatusService().LJFF()) {
            if (this.r) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016 A[PHI: r1
      0x0016: PHI (r1v1 androidx.lifecycle.LifecycleOwner) = (r1v0 androidx.lifecycle.LifecycleOwner), (r1v6 androidx.lifecycle.LifecycleOwner) binds: [B:5:0x0006, B:9:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C19447310w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewDetachedFromWindow() {
        /*
            r2 = this;
            boolean r0 = r2.y
            if (r0 == 0) goto L31
            androidx.lifecycle.LifecycleOwner r1 = r2.a
            if (r1 != 0) goto L16
            android.view.View r0 = r2.itemView
            android.content.Context r1 = r0.getContext()
            boolean r0 = r1 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L25
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            if (r1 == 0) goto L25
        L16:
            androidx.lifecycle.Lifecycle r1 = r1.getLifecycle()
            kotlin.Lazy r0 = r2.z
            java.lang.Object r0 = r0.getValue()
            X.10vz r0 = (X.C19447210vz) r0
            r1.removeObserver(r0)
        L25:
            kotlin.Lazy r0 = r2.z
            java.lang.Object r1 = r0.getValue()
            X.10vz r1 = (X.C19447210vz) r1
            r0 = 0
            r1.LIZ(r0)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.list.viewholder.FamiliarRecommendUsersViewHolder.onViewDetachedFromWindow():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[PHI: r1
      0x0017: PHI (r1v5 androidx.lifecycle.LifecycleOwner) = (r1v4 androidx.lifecycle.LifecycleOwner), (r1v8 androidx.lifecycle.LifecycleOwner) binds: [B:5:0x0007, B:9:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C19447310w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow() {
        /*
            r6 = this;
            boolean r0 = r6.y
            r2 = 0
            if (r0 == 0) goto L26
            androidx.lifecycle.LifecycleOwner r1 = r6.a
            if (r1 != 0) goto L17
            android.view.View r0 = r6.itemView
            android.content.Context r1 = r0.getContext()
            boolean r0 = r1 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L26
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            if (r1 == 0) goto L26
        L17:
            androidx.lifecycle.Lifecycle r1 = r1.getLifecycle()
            kotlin.Lazy r0 = r6.z
            java.lang.Object r0 = r0.getValue()
            X.10vz r0 = (X.C19447210vz) r0
            r1.addObserver(r0)
        L26:
            java.util.Set<java.lang.String> r1 = r6.p
            if (r1 == 0) goto L3a
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.f10069m
            if (r0 == 0) goto L32
            java.lang.String r2 = r0.getUid()
        L32:
            boolean r1 = kotlin.collections.CollectionsKt.contains(r1, r2)
            r0 = 1
            if (r1 != r0) goto L3a
            return
        L3a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.q
            com.ss.ugc.aweme.FriendRecommendLabelUserStruct r1 = r6.n
            java.lang.String r2 = r6.i2()
            java.lang.String r3 = "show"
            java.lang.String r4 = r6.j
            java.lang.String r5 = r6.s
            com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils.LJIIIIZZ(r0, r1, r2, r3, r4, r5)
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.f10069m
            if (r0 == 0) goto L5c
            java.lang.String r1 = r0.getUid()
            if (r1 == 0) goto L5c
            java.util.Set<java.lang.String> r0 = r6.p
            if (r0 == 0) goto L5c
            r0.add(r1)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.list.viewholder.FamiliarRecommendUsersViewHolder.onViewAttachedToWindow():void");
    }

    public final void j2(String str) {
        String uid;
        Set<String> set = this.p;
        if (set != null) {
            StringBuilder sb = StringBuilderCache.get();
            User user = this.f10069m;
            if (user == null || (uid = user.getUid()) == null) {
                uid = null;
            }
            sb.append(uid);
            sb.append("_entrance");
            sb.append(str);
            if (set.add(StringBuilderCache.release(sb))) {
                FamiliarRecommendMobUtils.LJIIJ(this.q, this.n, str, this.k, this.s, "friends_like_list_head_button");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.10vv] */
    public FamiliarRecommendUsersViewHolder(LifecycleOwner lifecycleOwner, View view) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ;
        IImUserActiveService userActiveStatusService;
        super(view);
        this.a = lifecycleOwner;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.i = context;
        this.j = "";
        this.k = "";
        this.l = "";
        this.s = "";
        this.u = "";
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
            activeStatusViewHolderHolderLJ = userActiveStatusService.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ntz), UserActiveFetchScene.SHARE_PULL, view.getContext());
        } else {
            activeStatusViewHolderHolderLJ = null;
        }
        this.v = activeStatusViewHolderHolderLJ;
        this.x = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS563S0200000_38(view, this, 46));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 252));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = avatarImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3i7_res_0x7f0abfc9);
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C3181015c.LIZ()) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextPrimary));
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.c = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_description);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        FollowUserButton followUserButton = (FollowUserButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = followUserButton;
        followUserButton.getTextView().setTypeface(Typeface.defaultFromStyle(1));
        if (C3181015c.LIZ()) {
            followUserButton.setTheme(0);
        } else {
            followUserButton.setTheme(1);
        }
        followUserButton.LIZ(R.drawable.__res_0x7f081e95, R.drawable.__res_0x7f081e97, R.drawable.__res_0x7f081e96);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rku);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.w = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ntz);
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = c19439810un.LJ;
        c19439810un.LIZ = false;
        this.h = new RelationUserNameBlock(textView, null, new C19439710um(c19439810un));
        ?? r1 = new C19321610bj() { // from class: X.10vv
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 28;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return this.LIZ.k;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                return this.LIZ.j;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getTabName() {
                return this.LIZ.s;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                String str = this.LIZ.j;
                switch (str.hashCode()) {
                    case -1289597002:
                        if (!str.equals("homepage_familiar")) {
                            return -1;
                        }
                        return 24;
                    case -562830579:
                        if (!str.equals("personal_homepage")) {
                            return -1;
                        }
                        return 31;
                    case 809483594:
                        if (!str.equals("others_homepage")) {
                            return -1;
                        }
                        return 19;
                    case 1691937916:
                        if (!str.equals("homepage_hot")) {
                            return -1;
                        }
                        return 13;
                    default:
                        return -1;
                }
            }
        };
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        C19444710va c19444710vaLIZ = c19452010wl.LIZJ().LIZ(followUserButton, r1);
        c19444710vaLIZ.y = avatarImageView;
        c19444710vaLIZ.D = "friends_like_list";
        c19444710vaLIZ.LJIJJ("social_video_recommend");
        c19444710vaLIZ.L = AFLambdaS407S0000000_48.get$arr$(47);
        c19444710vaLIZ.e = new InterfaceC19443510vO() { // from class: X.10vs
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                boolean zAreEqual;
                if (this.LIZ.f10069m == null) {
                    return;
                }
                followStatus.getFollowStatus();
                InterfaceC19445010vd interfaceC19445010vdLIZJ = C19452010wl.LIZIZ.LIZJ();
                int followStatus2 = followStatus.getFollowStatus();
                this.LIZ.getClass();
                InterfaceC19446610vt interfaceC19446610vt = this.LIZ.g;
                if (interfaceC19446610vt != null) {
                    zAreEqual = Intrinsics.areEqual(interfaceC19446610vt.LIZLLL(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                interfaceC19445010vdLIZJ.LIZIZ(followStatus2, zAreEqual);
            }
        };
        c19444710vaLIZ.k = new InterfaceC19443610vP() { // from class: X.10vw
            @Override // X.InterfaceC19443610vP
            public final boolean LIZ(int i) {
                FamiliarRecommendUsersViewHolder familiarRecommendUsersViewHolder = this.LIZ;
                Aweme aweme = familiarRecommendUsersViewHolder.q;
                FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = familiarRecommendUsersViewHolder.n;
                String strI2 = familiarRecommendUsersViewHolder.i2();
                FamiliarRecommendUsersViewHolder familiarRecommendUsersViewHolder2 = this.LIZ;
                FamiliarRecommendMobUtils.LJIIIIZZ(aweme, friendRecommendLabelUserStruct, strI2, "click_send_message", familiarRecommendUsersViewHolder2.j, familiarRecommendUsersViewHolder2.s);
                return false;
            }
        };
        this.g = c19444710vaLIZ;
        c19452010wl.LIZ().LJI(textView, 15);
        c19452010wl.LIZ().LJI(textView2, 13);
    }

    public final void h2(int i, FriendRecommendLabelUserStruct data) {
        IAccountUserService iAccountUserServiceUserService;
        C19442610vF c19442610vF;
        Intrinsics.checkNotNullParameter(data, "data");
        this.n = data;
        Set<String> set = FRPostscriptUtils.LIZ;
        User userLJFF = FRPostscriptUtils.LJFF(data);
        this.f10069m = userLJFF;
        if (userLJFF != null) {
            FrescoHelper.LJIIJJI(userLJFF.getAvatarThumb(), this.b);
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtensionFunctionsKt.onDebounceClick(500L, itemView, new ALambdaS511S0200000_38(this, userLJFF, 39));
            this.h.LIZ(userLJFF);
            InterfaceC19446610vt interfaceC19446610vt = this.g;
            if (interfaceC19446610vt != null) {
                interfaceC19446610vt.LIZIZ(this.q, this.j, false, this.k);
                if (this.l.length() > 0) {
                    interfaceC19446610vt.LIZJ();
                }
            }
            Object obj = this.g;
            String curUserId = null;
            if ((obj instanceof C19442610vF) && (c19442610vF = (C19442610vF) obj) != null) {
                c19442610vF.LJ(userLJFF);
            }
            InterfaceC1082820eAv interfaceC1082820eAv = this.v;
            if (interfaceC1082820eAv != null) {
                interfaceC1082820eAv.LIZIZ(userLJFF.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.10vu
                    @Override // X.InterfaceC781030Ude
                    public final void LIZ(Pair<Boolean, String> pair) {
                        boolean z;
                        FamiliarRecommendUsersViewHolder familiarRecommendUsersViewHolder = this.LIZ;
                        boolean z2 = true;
                        if (pair.getFirst().booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        familiarRecommendUsersViewHolder.r = z;
                        FamiliarRecommendUsersViewHolder familiarRecommendUsersViewHolder2 = this.LIZ;
                        String second = pair.getSecond();
                        if (second == null) {
                            second = "";
                        }
                        familiarRecommendUsersViewHolder2.u = second;
                        ImageView imageView = this.LIZ.w;
                        if (imageView != null && IMExtKt.LJIIIIZZ(imageView)) {
                            TextView textView = this.LIZ.c;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((Object) this.LIZ.c.getText());
                            sb.append(',');
                            sb.append(this.LIZ.u);
                            textView.setContentDescription(StringBuilderCache.release(sb));
                        }
                        InterfaceC19446610vt interfaceC19446610vt2 = this.LIZ.g;
                        if (interfaceC19446610vt2 != null) {
                            if (!pair.getFirst().booleanValue()) {
                                z2 = false;
                            }
                            interfaceC19446610vt2.LIZ(z2);
                        }
                    }
                });
            }
            this.d.setClickable(false);
            this.d.setVisibility(8);
            this.d.setCompoundDrawables(null, null, null, null);
            this.d.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.i, R.color.__res_0x7f060bd4));
            TextView textView = this.d;
            ViewExtensionsKt.LIZIZ(textView, textView.getMeasuredWidth(), this.d.getMeasuredHeight(), false);
            this.d.setIncludeFontPadding(true);
            this.d.setMaxLines(3);
            this.y = false;
            boolean zAreEqual = Intrinsics.areEqual(userLJFF.getUid(), AccountProxyService.userService().getCurUserId());
            boolean zLIZ = C19447010vx.LIZ();
            boolean zLIZ2 = C019T.LIZ();
            String str = data.recommendPostscript;
            if (str == null || str.length() == 0) {
                str = "";
            }
            if ((!StringsKt__StringsKt.isBlank(str)) && zLIZ && (zAreEqual || zLIZ2)) {
                this.d.setVisibility(0);
                this.d.setText(str);
                this.d.setMaxLines(UserPublishActiveness.INVALID_VALUE);
            } else if (zLIZ && zAreEqual) {
                this.d.setVisibility(0);
                j2("show");
                Drawable drawable = ContextCompat.getDrawable(this.i, R.drawable.__res_0x7f082b0f);
                if (drawable != null) {
                    Drawable drawableMutate = drawable.mutate();
                    DrawableCompat.wrap(drawableMutate);
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "wrap(...)");
                    float f = 16;
                    drawableMutate.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.i, R.color.__res_0x7f060280));
                    this.d.setCompoundDrawables(drawableMutate, null, null, null);
                    this.d.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.i, R.color.__res_0x7f060280));
                this.d.setText(C967230bAU.LIZ());
                TextView textView2 = this.d;
                float f2 = 20;
                ViewExtensionsKt.LIZIZ(textView2, textView2.getMeasuredWidth() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.d.getMeasuredHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
                ViewExtensionFunctionsKt.onDebounceClick(500L, this.d, new ALambdaS922S0100000_38(this, 340));
            } else if (FamiliarRecommendLabelInfoUtils.LJI(this.q, zAreEqual)) {
                IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                if (iAccountServiceLIZLLL != null && (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) != null) {
                    curUserId = iAccountUserServiceUserService.getCurUserId();
                }
                if (FamiliarRecommendLabelInfoUtils.LJI(this.q, Intrinsics.areEqual(userLJFF.getUid(), curUserId))) {
                    if (JXBrandExposeServiceImpl.LJ().isEnable()) {
                        this.y = true;
                    }
                    TextView textView3 = this.d;
                    float f3 = 20;
                    ViewExtensionsKt.LIZIZ(textView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + textView3.getMeasuredWidth(), textView3.getMeasuredHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
                    textView3.setVisibility(0);
                    if (C19447010vx.LIZ()) {
                        UiSizeChangeExtKt.LJ(textView3, Float.valueOf(12.0f), Float.valueOf(4.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                    } else {
                        UiSizeChangeExtKt.LJ(textView3, Float.valueOf(0.0f), Float.valueOf(4.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                    }
                    textView3.setIncludeFontPadding(false);
                    textView3.setTextSize(13.0f);
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.i, R.color.__res_0x7f060187));
                    ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
                    layoutParams.width = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(C1621630sBy.LJJIII(R.string.__res_0x7f112dd2));
                    float f4 = 11;
                    Drawable drawableLIZ = C1225270hsg.LIZ(this.i, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), R.color.__res_0x7f060187);
                    if (drawableLIZ != null) {
                        spannableStringBuilder.setSpan(new ImageSpan(drawableLIZ, 1), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    textView3.setText(spannableStringBuilder);
                    ViewExtensionFunctionsKt.onDebounceClick(500L, textView3, new ALambdaS511S0200000_38(this, userLJFF, 40));
                }
            } else {
                String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(userLJFF);
                if (!StringsKt__StringsKt.isBlank(strLJJIIJ)) {
                    this.d.setVisibility(0);
                    this.d.setText(strLJJIIJ);
                }
            }
            InterfaceC19437710uS interfaceC19437710uS = (InterfaceC19437710uS) this.x.getValue();
            if (interfaceC19437710uS != null) {
                interfaceC19437710uS.LIZIZ(userLJFF);
            }
            if (TextUtils.equals(userLJFF.getUid(), AccountProxyService.userService().getCurUserId()) || !C19315810an.LIZJ(userLJFF)) {
                this.e.setVisibility(4);
            }
            this.f.setVisibility(8);
            CommentDisplayHelper.LIZ(this.f, 0, 0, 0, 0);
        }
        if (this.y) {
            ((C19447210vz) this.z.getValue()).LIZIZ();
        }
    }
}
