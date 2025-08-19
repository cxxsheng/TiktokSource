package com.ss.android.ugc.incentive_social.goldlike.adapter;

import X.C08CP;
import X.C19321610bj;
import X.C19442610vF;
import X.C1AW2;
import X.C1AW9;
import X.C20853916cI;
import X.C2184711AVm;
import X.C556160Lkp;
import X.InterfaceC19443110vK;
import Y.AConsumerS133S0100000_46;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.incentive_social.goldlike.adapter.GoldLikeViewHolder;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GoldLikeViewHolder extends RecyclerView.ViewHolder {
    public final Fragment a;
    public final String b;
    public final ViewGroup c;
    public final AvatarImageView d;
    public final ViewGroup e;
    public final DuxTextView f;
    public final DuxImageView g;
    public final ViewGroup h;
    public User i;
    public RotateAnimation j;
    public C1AW2 k;
    public final Context l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f14040m;
    public final Lazy n;
    public final Lazy o;
    public final C19442610vF p;

    public final C1AW9 h2() {
        return (C1AW9) this.f14040m.getValue();
    }

    /* renamed from: com.ss.android.ugc.incentive_social.goldlike.adapter.GoldLikeViewHolder$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass4(Object obj) {
            super(0, obj, GoldLikeViewHolder.class, "isFromFamiliarAweme", "isFromFamiliarAweme()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Aweme aweme;
            GoldLikeViewHolder goldLikeViewHolder = (GoldLikeViewHolder) this.receiver;
            goldLikeViewHolder.getClass();
            RelationService relationService = RelationService.INSTANCE;
            C1AW9 c1aw9H2 = goldLikeViewHolder.h2();
            if (c1aw9H2 != null) {
                aweme = c1aw9H2.c;
            } else {
                aweme = null;
            }
            return Boolean.valueOf(relationService.isAwemeFamiliar(aweme));
        }
    }

    public final boolean i2() {
        String uid;
        Aweme aweme;
        String authorUid;
        User curUser = AccountProxyService.userService().getCurUser();
        String str = "";
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        C1AW9 c1aw9H2 = h2();
        if (c1aw9H2 != null && (aweme = c1aw9H2.c) != null && (authorUid = aweme.getAuthorUid()) != null) {
            str = authorUid;
        }
        return TextUtils.equals(uid, str);
    }

    public final void j2(int i) {
        String str;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int i2;
        this.e.setClickable(true);
        this.g.clearAnimation();
        this.g.setVisibility(8);
        if (i == -1) {
            this.e.setVisibility(8);
            return;
        }
        this.e.setVisibility(0);
        DuxTextView duxTextView = this.f;
        switch (i) {
            case 1:
                str = "关注";
                break;
            case 2:
                str = "回关";
                break;
            case 3:
                str = "感谢Ta";
                break;
            case 4:
                str = "已关注";
                break;
            case 5:
                str = "已请求";
                break;
            case 6:
                str = "无法关注";
                break;
            default:
                str = "";
                break;
        }
        duxTextView.setText(str);
        DuxTextView duxTextView2 = this.f;
        switch (i) {
            case 1:
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
                break;
            case 2:
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
                break;
            case 3:
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                break;
            case 4:
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                break;
            case 5:
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                break;
            case 6:
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                break;
            default:
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                break;
        }
        duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        ViewGroup viewGroup = this.e;
        if (i != 1 && i != 2) {
            i2 = R.drawable.__res_0x7f0822f3;
        } else {
            i2 = R.drawable.__res_0x7f0822f1;
        }
        viewGroup.setBackgroundResource(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldLikeViewHolder(View view, Fragment fragment, String str, boolean z) {
        Context context;
        Drawable background;
        Drawable background2;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = fragment;
        this.b = str;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j5z);
        this.c = viewGroup;
        this.d = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l9z);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mfx);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_f_res_0x7f0a528d);
        this.e = viewGroup2;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_h_res_0x7f0a528f);
        this.f = duxTextView;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_g_res_0x7f0a528e);
        this.g = duxImageView;
        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jk_);
        this.h = viewGroup3;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jk__res_0x7f0a4194);
        this.l = this.itemView.getContext();
        this.f14040m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 1014));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 1013));
        this.n = lazy;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 1033));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Observable<Unit> observableThrottleClick = ViewKt.throttleClick(itemView, 1024L);
        if (observableThrottleClick != null) {
            observableThrottleClick.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 795), 126));
        }
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 989)), new AObjectS182S0100000_46(this, 234));
        C19442610vF c19442610vF = new C19442610vF((C2184711AVm) lazy.getValue(), new C19321610bj() { // from class: X.1AWH
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 206;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                return 18;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int getChannelId() {
                return 300126;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                String str2;
                C1AW9 c1aw9H2 = this.LIZ.h2();
                if (c1aw9H2 == null || (str2 = c1aw9H2.e) == null) {
                    return "";
                }
                return str2;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                String str2;
                C1AW9 c1aw9H2 = this.LIZ.h2();
                if (c1aw9H2 == null || (str2 = c1aw9H2.d) == null) {
                    return "";
                }
                return str2;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                String str2;
                String str3;
                Aweme aweme;
                String str4;
                String str5;
                String str6;
                Intrinsics.checkNotNullParameter(user, "user");
                Object value = this.LIZ.n.getValue();
                user.getFollowerStatus();
                value.getClass();
                if (i == 0) {
                    str2 = "follow_cancel";
                } else {
                    str2 = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str2);
                C1AW9 c1aw9H2 = this.LIZ.h2();
                String str7 = "";
                if (c1aw9H2 == null || (str3 = c1aw9H2.f) == null) {
                    str3 = "";
                }
                followUserEvent.LIZJ = str3;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                C1AW9 c1aw9H22 = this.LIZ.h2();
                if (c1aw9H22 != null && (str6 = c1aw9H22.d) != null) {
                    str7 = str6;
                }
                followUserEvent.LJJJJZI = str7;
                GoldLikeViewHolder goldLikeViewHolder = this.LIZ;
                goldLikeViewHolder.getClass();
                RelationService relationService = RelationService.INSTANCE;
                C1AW9 c1aw9H23 = goldLikeViewHolder.h2();
                if (c1aw9H23 != null) {
                    aweme = c1aw9H23.c;
                } else {
                    aweme = null;
                }
                followUserEvent.LJL = relationService.isAwemeFamiliar(aweme) ? 1 : 0;
                followUserEvent.LJLI = C192241102q.LIZIZ(user);
                followUserEvent.LJZI = this.LIZ.b;
                if (Intrinsics.areEqual(str2, "follow_cancel")) {
                    if (user.getFollowStatus() == 2) {
                        str5 = "be_followed";
                    } else {
                        str5 = "unfollow";
                    }
                    followUserEvent.LJJZ = str5;
                } else {
                    if (user.getFollowerStatus() == 1) {
                        str4 = "mutual";
                    } else {
                        str4 = "single";
                    }
                    followUserEvent.LJJZ = str4;
                }
                followUserEvent.post();
            }
        }, new AnonymousClass4(this));
        this.p = c19442610vF;
        c19442610vF.f = new InterfaceC19443110vK() { // from class: X.1AW1
            @Override // X.InterfaceC19443110vK
            public final void LIZ() {
            }

            @Override // X.InterfaceC19443110vK
            public final /* synthetic */ void LIZIZ() {
            }

            @Override // X.InterfaceC19443110vK
            public final void onFollowFail(Exception exc) {
                String message;
                Aweme aweme;
                String str2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Goldlike onFollowFail: ");
                if (exc == null || (message = exc.getMessage()) == null) {
                    message = "";
                }
                sb.append(message);
                C779860Ubl.LIZIZ("GoldLikeViewHolder", StringBuilderCache.release(sb));
                GoldLikeViewHolder goldLikeViewHolder = this.LIZ;
                goldLikeViewHolder.e.setClickable(true);
                goldLikeViewHolder.g.clearAnimation();
                goldLikeViewHolder.g.setVisibility(8);
                GoldLikeViewHolder goldLikeViewHolder2 = this.LIZ;
                C1AW2 c1aw2 = goldLikeViewHolder2.k;
                if (c1aw2 != null) {
                    boolean zI2 = goldLikeViewHolder2.i2();
                    String strLIZIZ = C1AW3.LIZIZ(C1AW3.LIZ(c1aw2.LIZ()), zI2);
                    C1AW9 c1aw9H2 = goldLikeViewHolder2.h2();
                    String str3 = null;
                    if (c1aw9H2 != null) {
                        aweme = c1aw9H2.c;
                    } else {
                        aweme = null;
                    }
                    User user = goldLikeViewHolder2.i;
                    C1AW9 c1aw9H22 = goldLikeViewHolder2.h2();
                    if (c1aw9H22 != null) {
                        str2 = c1aw9H22.f;
                    } else {
                        str2 = null;
                    }
                    C1AW9 c1aw9H23 = goldLikeViewHolder2.h2();
                    if (c1aw9H23 != null) {
                        str3 = c1aw9H23.g;
                    }
                    C1AWC.LJFF(aweme, user, zI2, false, str2, strLIZIZ, str3);
                }
            }

            @Override // X.InterfaceC19443110vK
            public final void onFollowSuccess(FollowStatus followStatus) {
                Aweme aweme;
                String str2;
                if (followStatus != null && followStatus.isFollowSuccess()) {
                    GoldLikeViewHolder goldLikeViewHolder = this.LIZ;
                    if (goldLikeViewHolder.k != null) {
                        int followStatus2 = followStatus.getFollowStatus();
                        int i = 4;
                        if (followStatus2 != 1) {
                            if (followStatus2 != 2) {
                                if (followStatus2 == 4) {
                                    i = 5;
                                } else {
                                    return;
                                }
                            } else {
                                i = 3;
                            }
                        }
                        boolean zI2 = goldLikeViewHolder.i2();
                        String strLIZIZ = C1AW3.LIZIZ(C1AW3.LIZ(i), zI2);
                        C1AW9 c1aw9H2 = goldLikeViewHolder.h2();
                        String str3 = null;
                        if (c1aw9H2 != null) {
                            aweme = c1aw9H2.c;
                        } else {
                            aweme = null;
                        }
                        User user = goldLikeViewHolder.i;
                        C1AW9 c1aw9H22 = goldLikeViewHolder.h2();
                        if (c1aw9H22 != null) {
                            str2 = c1aw9H22.f;
                        } else {
                            str2 = null;
                        }
                        C1AW9 c1aw9H23 = goldLikeViewHolder.h2();
                        if (c1aw9H23 != null) {
                            str3 = c1aw9H23.g;
                        }
                        C1AWC.LJFF(aweme, user, zI2, true, str2, strLIZIZ, str3);
                    }
                }
            }
        };
        if (fragment != null && (context = fragment.getContext()) != null) {
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(C20853916cI.LIZ(R.color.__res_0x7f060004, context, z));
            }
            if (textView != null) {
                textView.setTextColor(C20853916cI.LIZ(R.color.TextPrimary, context, z));
            }
            if (viewGroup2 != null && (background2 = viewGroup2.getBackground()) != null) {
                background2.setColorFilter(new PorterDuffColorFilter(C20853916cI.LIZ(R.color.BGInput, context, z), PorterDuff.Mode.SRC_ATOP));
            }
            if (duxTextView != null) {
                duxTextView.setTextColor(C20853916cI.LIZ(R.color.TextPrimary, context, z));
            }
            if (duxImageView != null) {
                duxImageView.setColorFilter(new PorterDuffColorFilter(C20853916cI.LIZ(R.color.TextPrimary, context, z), PorterDuff.Mode.DST_IN));
            }
            if (viewGroup3 != null && (background = viewGroup3.getBackground()) != null) {
                background.setColorFilter(new PorterDuffColorFilter(C20853916cI.LIZ(R.color.BGInput, context, z), PorterDuff.Mode.SRC_ATOP));
            }
            if (textView2 != null) {
                textView2.setTextColor(C20853916cI.LIZ(R.color.TextPrimary, context, z));
            }
        }
    }
}
