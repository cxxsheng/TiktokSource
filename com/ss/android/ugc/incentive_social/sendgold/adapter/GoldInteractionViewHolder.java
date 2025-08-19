package com.ss.android.ugc.incentive_social.sendgold.adapter;

import X.C08CP;
import X.C19321610bj;
import X.C19442610vF;
import X.C2184711AVm;
import X.C2184721AVn;
import X.C2184741AVp;
import X.C2184761AVr;
import X.C556160Lkp;
import X.InterfaceC19443110vK;
import X.InterfaceC19443510vO;
import X.InterfaceC19443610vP;
import Y.AConsumerS133S0100000_46;
import Y.AObjectS182S0100000_46;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.incentive_social.experiment.UGSocialBigFontExperiment;
import com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionViewHolder;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GoldInteractionViewHolder extends RecyclerView.ViewHolder {
    public final Fragment a;
    public final String b;
    public final int c;
    public final Lazy d;
    public final Lazy e;
    public final AvatarImageView f;
    public final TextView g;
    public User h;
    public RotateAnimation i;
    public C2184761AVr j;
    public final ViewGroup k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f14042m;
    public final ViewGroup n;
    public final TextView o;
    public final ImageView p;
    public final C19442610vF q;
    public final Lazy r;

    public final C2184721AVn i2() {
        return (C2184721AVn) this.d.getValue();
    }

    /* renamed from: com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionViewHolder$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass4(Object obj) {
            super(0, obj, GoldInteractionViewHolder.class, "isFromFamiliarAweme", "isFromFamiliarAweme()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Aweme aweme;
            GoldInteractionViewHolder goldInteractionViewHolder = (GoldInteractionViewHolder) this.receiver;
            goldInteractionViewHolder.getClass();
            RelationService relationService = RelationService.INSTANCE;
            C2184721AVn c2184721AVnI2 = goldInteractionViewHolder.i2();
            if (c2184721AVnI2 != null) {
                aweme = c2184721AVnI2.g;
            } else {
                aweme = null;
            }
            return Boolean.valueOf(relationService.isAwemeFamiliar(aweme));
        }
    }

    public final void h2() {
        this.l.setClickable(true);
        this.f14042m.clearAnimation();
        this.f14042m.setVisibility(8);
    }

    public final boolean j2() {
        String uid;
        Aweme aweme;
        String authorUid;
        User curUser = AccountProxyService.userService().getCurUser();
        String str = "";
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        C2184721AVn c2184721AVnI2 = i2();
        if (c2184721AVnI2 != null && (aweme = c2184721AVnI2.g) != null && (authorUid = aweme.getAuthorUid()) != null) {
            str = authorUid;
        }
        return TextUtils.equals(uid, str);
    }

    public final void k2() {
        if (this.j == null) {
            return;
        }
        this.l.setClickable(false);
        this.l.setText("");
        C2184761AVr c2184761AVr = this.j;
        Intrinsics.checkNotNull(c2184761AVr);
        int iLJ = c2184761AVr.LJ();
        C2184761AVr c2184761AVr2 = this.j;
        Intrinsics.checkNotNull(c2184761AVr2);
        int iLIZ = C2184741AVp.LIZ(iLJ, c2184761AVr2.LIZIZ(), this.c);
        if (iLIZ != 3 && iLIZ != 4) {
            this.f14042m.setImageResource(R.drawable.__res_0x7f082378);
        } else {
            this.f14042m.setImageResource(R.drawable.__res_0x7f082377);
        }
        this.f14042m.setVisibility(0);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.i = rotateAnimation;
        rotateAnimation.setDuration(800L);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        this.f14042m.startAnimation(this.i);
    }

    public final void l2(int i) {
        h2();
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    this.l.setVisibility(8);
                    return;
                }
                this.l.setVisibility(0);
                this.l.setText("已过期");
                this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                this.l.setBackgroundResource(R.drawable.__res_0x7f0822f2);
                return;
            }
            this.l.setVisibility(0);
            this.l.setText("已领取");
            this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
            this.l.setBackgroundResource(R.drawable.__res_0x7f0822f2);
            return;
        }
        this.l.setVisibility(0);
        this.l.setText("领取金币");
        this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
        this.l.setBackgroundResource(R.drawable.__res_0x7f0822f1);
    }

    public final void m2(int i) {
        String str;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int i2;
        h2();
        if (i == 7) {
            this.l.setVisibility(8);
            return;
        }
        TextView textView = this.l;
        int i3 = this.c;
        switch (i) {
            case 1:
                str = "领取金币";
                break;
            case 2:
                if (i3 == 2) {
                    str = "回赠";
                    break;
                } else {
                    str = "回赠金币";
                    break;
                }
            case 3:
                str = "关注";
                break;
            case 4:
                str = "回关";
                break;
            case 5:
                str = "已回赠";
                break;
            case 6:
                str = "已过期";
                break;
            default:
                str = "";
                break;
        }
        textView.setText(str);
        TextView textView2 = this.l;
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
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823");
                break;
            case 6:
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823");
                break;
            default:
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823");
                break;
        }
        textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        TextView textView3 = this.l;
        if (i != 1 && i != 2) {
            if (i != 5 && i != 6) {
                i2 = R.drawable.__res_0x7f0822f0;
            } else {
                i2 = R.drawable.__res_0x7f0822f2;
            }
        } else {
            i2 = R.drawable.__res_0x7f0822f1;
        }
        textView3.setBackgroundResource(i2);
    }

    public final void o2(int i) {
        String str;
        int i2;
        this.n.setClickable(true);
        this.p.clearAnimation();
        this.p.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.k.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i == 0) {
            this.n.setVisibility(8);
            this.k.setVisibility(0);
            layoutParams2.width = UnitUtils.dp2px(82.0d);
            return;
        }
        this.n.setVisibility(0);
        if (this.c == 2) {
            this.k.setVisibility(0);
            marginLayoutParams.width = UnitUtils.dp2px(64.0d);
            layoutParams2.width = UnitUtils.dp2px(64.0d);
            marginLayoutParams.rightMargin = UnitUtils.dp2px(8.0d);
        } else {
            this.k.setVisibility(8);
            marginLayoutParams.width = UnitUtils.dp2px(82.0d);
            marginLayoutParams.rightMargin = 0;
        }
        TextView textView = this.o;
        int i3 = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "私信";
                    }
                } else if (i3 == 2) {
                    str = "感谢他";
                } else {
                    str = "感谢好友";
                }
            } else {
                str = "回关";
            }
        } else {
            str = "关注";
        }
        textView.setText(str);
        this.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        ViewGroup viewGroup = this.n;
        if (i != 3 && i != 4) {
            i2 = R.drawable.__res_0x7f0822f0;
        } else {
            i2 = R.drawable.__res_0x7f0822f3;
        }
        viewGroup.setBackgroundResource(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldInteractionViewHolder(View view, Fragment fragment, String str, int i) {
        TextView textView;
        TextView textView2;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = fragment;
        this.b = str;
        this.c = i;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 1020));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 1019));
        this.f = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8i);
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j5a);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k44);
        this.f14042m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712);
        this.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rl6);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rl7);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rme);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 1035));
        try {
            if (UGSocialBigFontExperiment.LIZIZ()) {
                float fLIZ = UGSocialBigFontExperiment.LIZ();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) {
                    textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                } else {
                    textView = null;
                }
                if (textView != null) {
                    textView.setTextSize(1, fLIZ * 15.0f);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                    textView2.setTextSize(1, fLIZ * 15.0f);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.sen7.ada.gol25", "suilarfon", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("InteractionViewHolder", "suitLargeFont " + th);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Observable<Unit> observableThrottleClick = ViewKt.throttleClick(itemView, 1024L);
        if (observableThrottleClick != null) {
            observableThrottleClick.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS906S0100000_22(this, 727), 130));
        }
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 991)), new AObjectS182S0100000_46(this, 235));
        C19442610vF c19442610vF = new C19442610vF((C2184711AVm) this.e.getValue(), new C19321610bj() { // from class: X.1AWI
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 28;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                String str2;
                C2184721AVn c2184721AVnI2 = this.LIZ.i2();
                if (c2184721AVnI2 == null || (str2 = c2184721AVnI2.h) == null) {
                    return "";
                }
                return str2;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                String str2;
                C2184721AVn c2184721AVnI2 = this.LIZ.i2();
                if (c2184721AVnI2 == null || (str2 = c2184721AVnI2.k) == null) {
                    return "";
                }
                return str2;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                String str2;
                C2184721AVn c2184721AVnI2 = this.LIZ.i2();
                if (c2184721AVnI2 == null || (str2 = c2184721AVnI2.k) == null) {
                    str2 = "";
                }
                switch (str2.hashCode()) {
                    case -1289597002:
                        if (!str2.equals("homepage_familiar")) {
                            return -1;
                        }
                        return 24;
                    case -562830579:
                        if (!str2.equals("personal_homepage")) {
                            return -1;
                        }
                        return 31;
                    case 809483594:
                        if (!str2.equals("others_homepage")) {
                            return -1;
                        }
                        return 19;
                    case 1691937916:
                        if (!str2.equals("homepage_hot")) {
                            return -1;
                        }
                        return 13;
                    default:
                        return -1;
                }
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i2, User user) {
                String str2;
                String str3;
                Aweme aweme;
                String str4;
                String str5;
                String str6;
                Intrinsics.checkNotNullParameter(user, "user");
                Object value = this.LIZ.e.getValue();
                user.getFollowerStatus();
                value.getClass();
                if (i2 == 0) {
                    str2 = "follow_cancel";
                } else {
                    str2 = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str2);
                C2184721AVn c2184721AVnI2 = this.LIZ.i2();
                String str7 = "";
                if (c2184721AVnI2 == null || (str3 = c2184721AVnI2.h) == null) {
                    str3 = "";
                }
                followUserEvent.LIZJ = str3;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                C2184721AVn c2184721AVnI22 = this.LIZ.i2();
                if (c2184721AVnI22 != null && (str6 = c2184721AVnI22.k) != null) {
                    str7 = str6;
                }
                followUserEvent.LJJJJZI = str7;
                GoldInteractionViewHolder goldInteractionViewHolder = this.LIZ;
                goldInteractionViewHolder.getClass();
                RelationService relationService = RelationService.INSTANCE;
                C2184721AVn c2184721AVnI23 = goldInteractionViewHolder.i2();
                if (c2184721AVnI23 != null) {
                    aweme = c2184721AVnI23.g;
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
        this.q = c19442610vF;
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.1AVg
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                if (this.LIZ.i2() != null) {
                    Intrinsics.checkNotNull(followStatus);
                    Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                }
            }
        };
        c19442610vF.k = new InterfaceC19443610vP() { // from class: X.1AVk
            @Override // X.InterfaceC19443610vP
            public final boolean LIZ(int i2) {
                return false;
            }
        };
        c19442610vF.f = new InterfaceC19443110vK() { // from class: X.1AVf
            @Override // X.InterfaceC19443110vK
            public final void LIZ() {
            }

            @Override // X.InterfaceC19443110vK
            public final /* synthetic */ void LIZIZ() {
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
            @Override // X.InterfaceC19443110vK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFollowFail(java.lang.Exception r14) {
                /*
                    r13 = this;
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onFollowFail, error = "
                    r1.append(r0)
                    r9 = 0
                    if (r14 == 0) goto L83
                    java.lang.String r0 = r14.getMessage()
                L10:
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "InteractionViewHolder"
                    com.ss.android.agilelogger.ALog.e(r0, r1)
                    com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionViewHolder r0 = r13.LIZ
                    r0.h2()
                    com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionViewHolder r3 = r13.LIZ
                    X.1AVr r5 = r3.j
                    if (r5 == 0) goto L73
                    int r0 = r3.c
                    r1 = 2
                    if (r0 != r1) goto L80
                    java.lang.String r11 = "left_button"
                L2e:
                    int r0 = r5.LIZIZ()
                    r4 = 1
                    if (r0 != r4) goto L7d
                    java.lang.String r8 = "follow"
                L37:
                    int r0 = r3.c
                    if (r0 != r1) goto L78
                    r12 = r8
                L3c:
                    int r2 = r5.LJ()
                    int r1 = r5.LIZIZ()
                    int r0 = r3.c
                    int r2 = X.C2184741AVp.LIZ(r2, r1, r0)
                    int r1 = r3.c
                    r0 = 0
                    java.lang.String r8 = X.C2184741AVp.LIZIZ(r2, r1, r0, r4)
                L51:
                    X.1AVn r0 = r3.i2()
                    if (r0 == 0) goto L76
                    com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.g
                L59:
                    X.1AVr r5 = r3.j
                    boolean r6 = r3.j2()
                    X.1AVn r0 = r3.i2()
                    if (r0 == 0) goto L74
                    java.lang.String r7 = r0.h
                L67:
                    X.1AVn r0 = r3.i2()
                    if (r0 == 0) goto L6f
                    java.lang.String r9 = r0.i
                L6f:
                    r10 = 0
                    X.C1AWD.LJIIIIZZ(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                L73:
                    return
                L74:
                    r7 = r9
                    goto L67
                L76:
                    r4 = r9
                    goto L59
                L78:
                    java.lang.String r12 = "null"
                    if (r0 != r1) goto L51
                    goto L3c
                L7d:
                    java.lang.String r8 = "follow_back"
                    goto L37
                L80:
                    java.lang.String r11 = "right_button"
                    goto L2e
                L83:
                    r0 = r9
                    goto L10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2184641AVf.onFollowFail(java.lang.Exception):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
            @Override // X.InterfaceC19443110vK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFollowSuccess(com.ss.android.ugc.aweme.profile.model.FollowStatus r13) {
                /*
                    r12 = this;
                    r5 = 1
                    r4 = 0
                    if (r13 == 0) goto L72
                    boolean r0 = r13.isFollowSuccess()
                    if (r0 != r5) goto L72
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onFollowSuccess, followStatus = "
                    r1.append(r0)
                    r1.append(r13)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "InteractionViewHolder"
                    com.ss.android.agilelogger.ALog.i(r0, r1)
                    com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionViewHolder r2 = r12.LIZ
                    X.1AVr r6 = r2.j
                    if (r6 == 0) goto L72
                    int r0 = r2.c
                    r1 = 2
                    if (r0 != r1) goto L7f
                    java.lang.String r10 = "left_button"
                L2c:
                    if (r13 == 0) goto L7c
                    int r0 = r13.getFollowStatus()
                    if (r0 != r5) goto L7c
                    java.lang.String r7 = "follow"
                L36:
                    int r0 = r2.c
                    if (r0 != r1) goto L77
                    r11 = r7
                L3b:
                    int r3 = r6.LJ()
                    int r1 = r6.LIZIZ()
                    int r0 = r2.c
                    int r1 = X.C2184741AVp.LIZ(r3, r1, r0)
                    int r0 = r2.c
                    java.lang.String r7 = X.C2184741AVp.LIZIZ(r1, r0, r4, r5)
                L4f:
                    X.1AVn r0 = r2.i2()
                    r8 = 0
                    if (r0 == 0) goto L75
                    com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.g
                L58:
                    X.1AVr r4 = r2.j
                    boolean r5 = r2.j2()
                    X.1AVn r0 = r2.i2()
                    if (r0 == 0) goto L73
                    java.lang.String r6 = r0.h
                L66:
                    X.1AVn r0 = r2.i2()
                    if (r0 == 0) goto L6e
                    java.lang.String r8 = r0.i
                L6e:
                    r9 = 1
                    X.C1AWD.LJIIIIZZ(r3, r4, r5, r6, r7, r8, r9, r10, r11)
                L72:
                    return
                L73:
                    r6 = r8
                    goto L66
                L75:
                    r3 = r8
                    goto L58
                L77:
                    java.lang.String r11 = "null"
                    if (r0 != r1) goto L4f
                    goto L3b
                L7c:
                    java.lang.String r7 = "follow_back"
                    goto L36
                L7f:
                    java.lang.String r10 = "right_button"
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2184641AVf.onFollowSuccess(com.ss.android.ugc.aweme.profile.model.FollowStatus):void");
            }
        };
    }
}
