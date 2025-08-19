package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh;

import X.AbstractC1860840yPn;
import X.C0FEA;
import X.C0FF8;
import X.C0ISB;
import X.C1435805cv;
import X.C1474605jB;
import X.C1511405p7;
import X.C1706850uPQ;
import X.C1707880uR5;
import X.C1709920uUN;
import X.C1714990ucY;
import X.C1720520ulT;
import X.C1721360ump;
import X.C1723450uqC;
import X.C1744080vNT;
import X.C1749930vWu;
import X.C1851590yAs;
import X.C1853240yDX;
import X.C1857620yKb;
import X.C1857630yKc;
import X.C1857660yKf;
import X.C1857700yKj;
import X.C1857720yKl;
import X.C1857740yKn;
import X.C1857780yKr;
import X.C1858640yMF;
import X.C1859550yNi;
import X.C1860180yOj;
import X.C1860750yPe;
import X.C1860770yPg;
import X.C1860780yPh;
import X.C1860790yPi;
import X.C1861100yQD;
import X.C1861110yQE;
import X.C1861120yQF;
import X.C1861130yQG;
import X.C1861140yQH;
import X.C1861150yQI;
import X.C1861160yQJ;
import X.C1861170yQK;
import X.C1861180yQL;
import X.C1861190yQM;
import X.C1861200yQN;
import X.C1861230yQQ;
import X.C1862280yS7;
import X.C1866710yZG;
import X.C2030107qa;
import X.InterfaceC1721510un4;
import X.InterfaceC1851510yAk;
import X.InterfaceC1857730yKm;
import X.InterfaceC1860950yPy;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.view.WorkAroundAvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionRedDotViewStub;
import com.ss.android.ugc.aweme.im.sdk.setting.IMLiveStaticBorderExp;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.sdk.widget.SessionStatusImageView;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.EnableIMLiveShowLogRefactor;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.exview.ExViewStub;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS125S0201000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public class NewRipsSessionViewHolder extends BaseSessionViewHolder {
    public final ViewStub A;
    public final ViewStub B;
    public final ViewGroup C;
    public final ViewStub D;
    public ImageView E;
    public View F;
    public final ViewStub G;
    public TextView H;
    public final ViewStub I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f10763J;
    public final ViewStub K;
    public SessionStatusImageView L;
    public final ViewStub M;
    public TextView N;

    /* renamed from: O, reason: collision with root package name */
    public final ViewStub f10764O;
    public ImageView P;
    public final ViewGroup Q;
    public final SessionRedDotViewStub R;
    public InterfaceC1861020yQ5 S;
    public final ViewGroup T;
    public final C1857780yKr U;
    public final Lazy V;
    public final Map<String, String> W;

    /* renamed from: X, reason: collision with root package name */
    public String f10765X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f10766Y;
    public final ViewStub s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f10767t;
    public final ViewStub u;
    public final View v;
    public FrameLayout w;
    public TextView x;
    public InterfaceC1721510un4 y;
    public final Lazy z;
    public static final int Z = UnitUtils.dp2px(2.0d);
    public static final int H0 = UnitUtils.dp2px(3.0d);

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public String r2() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public String s2() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void u2() {
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.S;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.LIZJ();
        }
    }

    public final ExViewStub S2() {
        return (ExViewStub) this.z.getValue();
    }

    public final void V2() {
        TextView textView = this.N;
        if (textView != null) {
            C1707880uR5.LIZLLL(textView);
        }
        SessionStatusImageView sessionStatusImageView = this.L;
        if (sessionStatusImageView != null) {
            C1707880uR5.LIZLLL(sessionStatusImageView);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final GestureDetector p2() {
        return (GestureDetector) this.f10766Y.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void x2() {
        super.x2();
        BaseSessionViewHolder.w2(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xvy), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xvu));
    }

    public final void U2() {
        ImageView imageView = this.f10767t;
        if (imageView != null) {
            C1707880uR5.LIZLLL(imageView);
        }
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            C1707880uR5.LIZLLL(frameLayout);
        }
        View view = this.v;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        TextView textView = this.f10763J;
        if (textView != null) {
            C1707880uR5.LIZLLL(textView);
        }
        if (IMMsgTabUIOptExp.LIZ()) {
            ViewGroup viewGroup = this.T;
            if (viewGroup != null) {
                C1707880uR5.LIZLLL(viewGroup);
            }
            ViewGroup viewGroup2 = this.Q;
            if (viewGroup2 != null) {
                C1707880uR5.LJFF(viewGroup2);
            }
        }
        LinearLayout linearLayout = this.U.a;
        if (linearLayout != null) {
            C1707880uR5.LIZLLL(linearLayout);
        }
    }

    public static boolean T2(InterfaceC1857730yKm interfaceC1857730yKm) {
        UnreadState unreadStateLIZIZ = interfaceC1857730yKm.LIZIZ();
        if (unreadStateLIZIZ == null || unreadStateLIZIZ.LJ() <= 0 || !(interfaceC1857730yKm instanceof C1857630yKc) || !ConversationExtKt.LLJZ(C1723450uqC.LIZ().LJII(((C1857660yKf) interfaceC1857730yKm).getId()), null)) {
            return false;
        }
        return true;
    }

    public final void K2(InterfaceC1857730yKm interfaceC1857730yKm) {
        ExViewStub exViewStubS2 = S2();
        if (exViewStubS2 != null) {
            exViewStubS2.setVisibility(8);
        }
        this.g.setVisibility(0);
        AvatarImageView avatarImageView = this.g;
        AppImageUri avatar = interfaceC1857730yKm.getAvatar();
        String title = interfaceC1857730yKm.getTitle();
        if (title == null) {
            title = "";
        }
        ImFrescoHelper.LJIIL(avatarImageView, avatar, title, R.drawable.__res_0x7f082898);
    }

    public final void P2(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.H == null && this.G.getParent() != null) {
                View viewInflate = this.G.inflate();
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                if (viewInflate instanceof TextView) {
                    this.H = (TextView) viewInflate;
                }
            }
            TextView textView = this.H;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.H;
            if (textView2 != null) {
                C1707880uR5.LJFF(textView2);
                return;
            }
            return;
        }
        TextView textView3 = this.H;
        if (textView3 == null) {
            return;
        }
        C1707880uR5.LIZLLL(textView3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void v2(InterfaceC1857730yKm sessionState) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SessionRedDotViewStub sessionRedDotViewStub = this.R;
        if (sessionRedDotViewStub != null && sessionRedDotViewStub.LIZLLL() == 0) {
            z = true;
        } else {
            z = false;
        }
        SessionRedDotViewStub sessionRedDotViewStub2 = this.R;
        if (sessionRedDotViewStub2 != null && sessionRedDotViewStub2.LJ() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1857740yKn.LIZIZ(sessionState, itemView, z, z2, this.f.getText(), this.h);
    }

    public final void z2(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
            if (entry.getValue() != null) {
                this.W.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
    }

    public final void M2(boolean z) {
        if (z && this.P == null && this.f10764O.getParent() != null) {
            View viewInflate = this.f10764O.inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            if (viewInflate instanceof ImageView) {
                this.P = (ImageView) viewInflate;
            }
        }
        ImageView imageView = this.P;
        if (imageView == null) {
            return;
        }
        if (z) {
            C1707880uR5.LJFF(imageView);
            if (!IMMsgTabUIOptExp.LIZ()) {
                ImageView imageView2 = this.P;
                if (imageView2 != null) {
                    imageView2.setAlpha(0.25f);
                    return;
                }
                return;
            }
            ImageView imageView3 = this.P;
            if (imageView3 == null) {
                return;
            }
            imageView3.setImageResource(R.drawable.im_ic_mute_new_25);
            return;
        }
        C1707880uR5.LIZLLL(imageView);
    }

    public void N2(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f10763J == null && this.I.getParent() != null) {
                View viewInflate = this.I.inflate();
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                if (viewInflate instanceof TextView) {
                    this.f10763J = (TextView) viewInflate;
                }
            }
            TextView textView = this.f10763J;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.f10763J;
            if (textView2 != null) {
                textView2.setEllipsize(null);
            }
            TextView textView3 = this.f10763J;
            if (textView3 != null) {
                C1707880uR5.LJFF(textView3);
                return;
            }
            return;
        }
        TextView textView4 = this.f10763J;
        if (textView4 == null) {
            return;
        }
        C1707880uR5.LIZLLL(textView4);
    }

    public final void D2(boolean z) {
        int i;
        Drawable drawableMutate;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Drawable background;
        if (z) {
            if (this.f10767t == null && this.s.getParent() != null) {
                View viewInflate = this.s.inflate();
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                if (viewInflate instanceof ImageView) {
                    this.f10767t = (ImageView) viewInflate;
                    if (Intrinsics.areEqual(this.c, "mode_night")) {
                        if (Intrinsics.areEqual(this.a, "top_window")) {
                            i = R.drawable.im_bg_global_plane_list_user_active_night;
                        } else {
                            i = R.drawable.im_bg_session_list_user_active_night;
                        }
                        ImageView imageView = this.f10767t;
                        if (imageView != null) {
                            imageView.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), i));
                        }
                        ImageView imageView2 = this.f10767t;
                        GradientDrawable gradientDrawable = null;
                        if (imageView2 != null && (background = imageView2.getBackground()) != null) {
                            drawableMutate = background.mutate();
                        } else {
                            drawableMutate = null;
                        }
                        if (drawableMutate instanceof GradientDrawable) {
                            gradientDrawable = (GradientDrawable) drawableMutate;
                        }
                        if (Intrinsics.areEqual(this.a, "top_window")) {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.k.getContext(), R.color.__res_0x7f061113);
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C1720520ulT.LIZLLL;
                        }
                        if (gradientDrawable != null) {
                            gradientDrawable.setStroke((int) UIUtils.dip2Px(this.itemView.getContext(), 4.0f), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        }
                    } else {
                        String str = C1720520ulT.LIZ;
                        C1720520ulT.LJ(4.0f, this.f10767t);
                    }
                }
            }
            ImageView imageView3 = this.f10767t;
            if (imageView3 != null) {
                C1707880uR5.LJFF(imageView3);
            }
            ImageView imageView4 = this.f10767t;
            if (imageView4 != null) {
                ViewGroup.LayoutParams layoutParams = imageView4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                Float fValueOf = Float.valueOf(22.0f);
                C2030107qa.LIZ(imageView4, fValueOf, fValueOf);
                int i2 = Z;
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, i2, i2);
                int i3 = H0;
                imageView4.setPadding(i3, i3, i3, i3);
                imageView4.requestLayout();
                return;
            }
            return;
        }
        ImageView imageView5 = this.f10767t;
        if (imageView5 == null) {
            return;
        }
        C1707880uR5.LIZLLL(imageView5);
    }

    public final void F2(InterfaceC1857730yKm interfaceC1857730yKm) {
        InterfaceC1721510un4 interfaceC1721510un4;
        C1857660yKf c1857660yKf;
        IMUser iMUserLJIJJ;
        String uid;
        String uid2;
        int iDip2Px;
        if (!C1721360ump.LIZ()) {
            return;
        }
        if ((interfaceC1857730yKm instanceof C1857620yKb) && (c1857660yKf = (C1857660yKf) interfaceC1857730yKm) != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1857660yKf.getId());
            if (conversationLJII != null) {
                iMUserLJIJJ = ConversationExtKt.LJIJJ(conversationLJII, "bind_color_ring");
            } else {
                iMUserLJIJJ = null;
            }
            if (C1851590yAs.LIZJ(iMUserLJIJJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("yyyyyyyyyyyy bind color ring ");
                if (iMUserLJIJJ != null) {
                    uid = iMUserLJIJJ.getUid();
                } else {
                    uid = null;
                }
                sb.append(uid);
                IMLog.LIZ(StringBuilderCache.release(sb));
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                if (this.y == null) {
                    ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._44u_res_0x7f0ac985);
                    InterfaceC1851510yAk moment = PlatformAbility.LIZIZ.getMoment();
                    Context context = this.g.getContext();
                    if (context == null) {
                        iDip2Px = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iDip2Px = (int) UIUtils.dip2Px(context, 56.0f);
                    }
                    this.y = moment.LIZIZ(viewStub, true, iDip2Px, false);
                }
                InterfaceC1721510un4 interfaceC1721510un42 = this.y;
                if (interfaceC1721510un42 != null) {
                    if (iMUserLJIJJ != null) {
                        uid2 = iMUserLJIJJ.getUid();
                    } else {
                        uid2 = null;
                    }
                    interfaceC1721510un42.LIZ(uid2, c1857660yKf.LJIILL, 0.0f, 360.0f, null);
                    return;
                }
                return;
            }
            IMLog iMLog = IMLog.LIZ;
        }
        if (this == null || (interfaceC1721510un4 = this.y) == null) {
            return;
        }
        interfaceC1721510un4.unbind();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L2(X.C1860800yPj r6) {
        /*
            r5 = this;
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vNB r0 = r0.getHostEnv()
            X.0yMF r0 = r0.LJIIZILJ()
            r0.getClass()
            boolean r0 = X.C1858640yMF.LJIILL
            if (r0 != 0) goto L12
            return
        L12:
            android.view.View r0 = r5.itemView
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto Lb2
            if (r6 == 0) goto Lb2
            boolean r0 = r6.LIZIZ()
            if (r0 == 0) goto Lb2
            android.view.View r0 = r5.F
            if (r0 != 0) goto L56
            android.view.ViewStub r1 = r5.B
            r0 = 2131564751(0x7f0d18cf, float:1.8754996E38)
            r1.setLayoutResource(r0)
            android.view.ViewStub r0 = r5.B
            android.view.View r3 = r0.inflate()
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.view.growth.IMGrowthLabelView
            if (r0 == 0) goto L56
            r2 = r3
            com.ss.android.ugc.aweme.im.sdk.view.growth.IMGrowthLabelView r2 = (com.ss.android.ugc.aweme.im.sdk.view.growth.IMGrowthLabelView) r2
            X.15Nm r0 = X.C20552415Nn.LIZ()
            X.0OCa r1 = r0.LIZ()
            r2.getClass()
            java.lang.String r0 = "viewConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.h = r1
            com.ss.android.ugc.aweme.im.sdk.view.growth.NumberSlipTextView r0 = r2.c
            if (r0 == 0) goto L54
            X.C1707880uR5.LIZLLL(r0)
        L54:
            r5.F = r3
        L56:
            com.ss.android.ugc.aweme.base.model.AppImageUri r2 = r6.LIZ()
            if (r2 == 0) goto Laa
            android.view.View r4 = r5.F
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.view.growth.IMGrowthLabelView
            r1 = 0
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.im.sdk.view.growth.IMGrowthLabelView r4 = (com.ss.android.ugc.aweme.im.sdk.view.growth.IMGrowthLabelView) r4
            if (r4 == 0) goto La8
            com.facebook.drawee.view.SimpleDraweeView r1 = r4.b
            com.ss.android.ugc.aweme.im.sdk.view.growth.NumberSlipTextView r3 = r4.c
            X.C1707880uR5.LJFF(r4)
        L6e:
            if (r1 == 0) goto L75
            java.lang.String r0 = "NewRipsSessionViewHolder"
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LJJIIZ(r1, r2, r0)
        L75:
            java.lang.String r2 = r6.LIZJ()
            if (r2 == 0) goto L9c
            if (r3 == 0) goto L9c
            X.C1707880uR5.LJFF(r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 32
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.setText(r0)
            if (r4 == 0) goto La3
            r4.LIZIZ()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto La6
        L9c:
            if (r4 == 0) goto La1
            r4.LIZ()
        La1:
            if (r3 == 0) goto La6
        La3:
            X.C1707880uR5.LIZLLL(r3)
        La6:
            return
        La7:
            r4 = r1
        La8:
            r3 = r1
            goto L6e
        Laa:
            android.view.View r0 = r5.F
            if (r0 == 0) goto Lb1
            X.C1707880uR5.LIZLLL(r0)
        Lb1:
            return
        Lb2:
            java.lang.String r0 = "resetIncentiveChatIcon"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            android.view.View r0 = r5.F
            if (r0 == 0) goto Lbe
            X.C1707880uR5.LIZLLL(r0)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder.L2(X.0yPj):void");
    }

    public final void J2(InterfaceC1857730yKm interfaceC1857730yKm) {
        int iLIZLLL;
        boolean z;
        Integer numValueOf;
        boolean z2;
        CharSequence text;
        int iRoundToInt;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup;
        int iLIZLLL2;
        Integer numValueOf2;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        UnreadState unreadStateLIZIZ = interfaceC1857730yKm.LIZIZ();
        String id = interfaceC1857730yKm.getId();
        if (id == null) {
            id = "";
        }
        if (C1862280yS7.LJFF) {
            this.R.LJIIJJI(8);
            this.R.LJI(8);
            this.R.LJIIJ(8);
            return;
        }
        if (unreadStateLIZIZ != null) {
            iLIZLLL = unreadStateLIZIZ.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        ViewGroup.LayoutParams layoutParams = null;
        if (iLIZLLL > 0) {
            this.R.tryInflate();
            if (unreadStateLIZIZ != null) {
                unreadStyleLIZJ = unreadStateLIZIZ.LIZJ();
            } else {
                unreadStyleLIZJ = null;
            }
            UnreadState.UnreadStyle unreadStyle = UnreadState.UnreadStyle.Number;
            if (unreadStyleLIZJ == unreadStyle) {
                IMLog.i("number show");
                this.R.LJIIJJI(8);
                this.R.LJI(8);
                this.R.LJIIJ(0);
                this.R.LJII(unreadStateLIZIZ.LIZLLL());
                SessionRedDotViewStub.Companion.LIZIZ(id, unreadStyle.toString());
            } else {
                IMLog.i("red dot show unreadcount>0");
                this.R.LJIIJJI(0);
                this.R.LJI(8);
                this.R.LJIIJ(8);
                SessionRedDotViewStub.Companion.LIZIZ(id, UnreadState.UnreadStyle.Dot.toString());
            }
        } else if ((!C1714990ucY.LIZ.LJI() || !BaseSessionViewHolder.q2(interfaceC1857730yKm, unreadStateLIZIZ)) && !T2(interfaceC1857730yKm)) {
            this.R.LJIIJJI(8);
            this.R.LJI(8);
            this.R.LJIIJ(8);
        } else {
            IMLog.i("red dot show");
            this.R.tryInflate();
            this.R.LJIIJJI(0);
            this.R.LJI(8);
            this.R.LJIIJ(8);
        }
        if (this.R.LIZLLL() == 0 && unreadStateLIZIZ != null && unreadStateLIZIZ.LIZLLL() > 0) {
            RedPointReporter redPointReporter = RedPointReporter.a;
            if (unreadStateLIZIZ != null) {
                iLIZLLL2 = unreadStateLIZIZ.LIZLLL();
            } else {
                iLIZLLL2 = 0;
            }
            z = true;
            int type = interfaceC1857730yKm.getType();
            if (unreadStateLIZIZ != null) {
                numValueOf2 = Integer.valueOf(unreadStateLIZIZ.LIZIZ());
            } else {
                numValueOf2 = null;
            }
            redPointReporter.LJIIIZ(id, iLIZLLL2, true, type, numValueOf2);
        } else {
            RedPointReporter redPointReporter2 = RedPointReporter.a;
            z = true;
            int type2 = interfaceC1857730yKm.getType();
            if (unreadStateLIZIZ != null) {
                numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZIZ());
            } else {
                numValueOf = null;
            }
            redPointReporter2.LJIIIZ(id, 0, true, type2, numValueOf);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SessionRedDotViewStub sessionRedDotViewStub = this.R;
        if (sessionRedDotViewStub != null && sessionRedDotViewStub.LIZLLL() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        SessionRedDotViewStub sessionRedDotViewStub2 = this.R;
        if (sessionRedDotViewStub2 == null || sessionRedDotViewStub2.LJ() != 0) {
            z = false;
        }
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            text = appCompatTextView.getText();
        } else {
            text = null;
        }
        C1857740yKn.LIZIZ(interfaceC1857730yKm, itemView, z2, z, text, this.h);
        if (IMMsgTabUIOptExp.LIZ()) {
            if (this.R.LJFF() || ((viewGroup = this.T) != null && IMExtKt.LJIIIIZZ(viewGroup))) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            EllipsizeLayout ellipsizeLayout = this.e;
            if (ellipsizeLayout != null) {
                layoutParams = ellipsizeLayout.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(iRoundToInt);
                EllipsizeLayout ellipsizeLayout2 = this.e;
                if (ellipsizeLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ellipsizeLayout2, marginLayoutParams);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x01ee  */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(X.InterfaceC1857730yKm r9) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder.i2(X.0yKm):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void t2(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        super.t2(v, event);
    }

    public final void A2(boolean z, boolean z2) {
        if (IMLiveStaticBorderExp.LIZ() && z2) {
            if (z) {
                View view = this.v;
                if (view != null) {
                    C1707880uR5.LJFF(view);
                    return;
                }
                return;
            }
            View view2 = this.v;
            if (view2 == null) {
                return;
            }
            C1707880uR5.LIZLLL(view2);
            return;
        }
        View view3 = this.v;
        if (view3 != null) {
            C1707880uR5.LIZLLL(view3);
        }
    }

    public final void C2(WorkAroundAvatarImageView workAroundAvatarImageView, Long l) {
        if (l != null && l.longValue() > 0) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            c0ff8.LIZ.LJ = simpleName;
            String string = l.toString();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = string;
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(workAroundAvatarImageView, this, 105));
            return;
        }
        if (workAroundAvatarImageView != null) {
            workAroundAvatarImageView.setActualImageResource(R.drawable.__res_0x7f082894);
        }
    }

    public final void I2(C1860780yPh c1860780yPh, String str) {
        TextView textView;
        ViewStub viewStub;
        if (!TextUtils.isEmpty(c1860780yPh.LJ()) && this.N == null && (viewStub = this.M) != null && viewStub.getParent() != null) {
            View viewInflate = this.M.inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            if (viewInflate instanceof TextView) {
                this.N = (TextView) viewInflate;
            }
        }
        if (c1860780yPh.LIZIZ() != 0 && this.L == null && this.K.getParent() != null) {
            View viewInflate2 = this.K.inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            if (viewInflate2 instanceof SessionStatusImageView) {
                this.L = (SessionStatusImageView) viewInflate2;
            }
        }
        TextView textView2 = this.N;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f0d));
        }
        if (Intrinsics.areEqual(this.c, "mode_night") && (textView = this.N) != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f0f));
        }
        if (!TextUtils.isEmpty(c1860780yPh.LJ())) {
            TextView textView3 = this.N;
            if (textView3 != null) {
                textView3.setText(c1860780yPh.LJ());
            }
            TextView textView4 = this.N;
            if (textView4 != null) {
                C1707880uR5.LJFF(textView4);
            }
            C1706850uPQ.LIZLLL(this.N, str);
        } else {
            TextView textView5 = this.N;
            if (textView5 != null) {
                C1707880uR5.LIZLLL(textView5);
            }
        }
        if (c1860780yPh.LIZIZ() != 0) {
            SessionStatusImageView sessionStatusImageView = this.L;
            if (sessionStatusImageView != null) {
                sessionStatusImageView.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), c1860780yPh.LIZIZ()));
            }
            C1474605jB.LIZIZ(this.L, c1860780yPh.LIZ());
            SessionStatusImageView sessionStatusImageView2 = this.L;
            if (sessionStatusImageView2 != null) {
                C1707880uR5.LJFF(sessionStatusImageView2);
                return;
            }
            return;
        }
        SessionStatusImageView sessionStatusImageView3 = this.L;
        if (sessionStatusImageView3 == null) {
            return;
        }
        C1707880uR5.LIZLLL(sessionStatusImageView3);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(X.InterfaceC1857730yKm r9, android.content.Context r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sessionState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.k2(r9, r10)
            com.ss.android.ugc.aweme.im.service.rips.ContentState r1 = r9.getContent()
            android.widget.TextView r2 = r8.N
            if (r2 == 0) goto L8b
            X.0ucy r0 = X.C1714990ucY.LIZ
            boolean r0 = r0.LIZJ()
            r7 = 0
            if (r0 == 0) goto L8c
            boolean r0 = r1 instanceof X.C1859540yNh
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.im.service.rips.ContentState r5 = r9.getContent()
            boolean r0 = r5 instanceof X.C1859540yNh
            if (r0 == 0) goto L8c
            X.0yNh r5 = (X.C1859540yNh) r5
            r6 = 1
            if (r5 == 0) goto L8c
            java.util.List r0 = r5.LIZJ()
            java.util.Iterator r4 = r0.iterator()
        L37:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r4.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hint  "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            goto L37
        L5b:
            java.util.List r1 = r5.LIZJ()
            r0 = 5
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L84
            java.util.List r1 = r5.LIZJ()
            r0 = 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L84
            com.ss.android.ugc.aweme.im.service.rips.UnreadState r0 = r9.LIZIZ()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder.q2(r9, r0)
            if (r0 == 0) goto L8c
        L84:
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r6)
        L88:
            r2.setTypeface(r0)
        L8b:
            return
        L8c:
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r7)
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder.k2(X.0yKm, android.content.Context):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public void h2(InterfaceC1857730yKm sessionState, int i) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        if (C1862280yS7.LJFF) {
            C1862280yS7.LIZJ.add(Integer.valueOf(i));
        }
        super.h2(sessionState, i);
        AvatarImageView avatarImageView = this.g;
        int type = sessionState.getType();
        if (avatarImageView != null) {
            if (type != 0) {
                if (type != 20 && type != 50) {
                    C1749930vWu.LIZ(avatarImageView, false);
                } else {
                    C1749930vWu.LIZ(avatarImageView, true);
                }
            } else {
                C1749930vWu.LIZ(avatarImageView, false);
            }
        }
        if (sessionState instanceof InterfaceC1860950yPy) {
            List<Long> list = ImDropMonitor.LIZ;
            ImDropMonitor.LJFF(ActionType.TAB_BIND_STICKY_STYLE, new ALambdaS561S0200000_36(this, sessionState, 129), null);
            ImDropMonitor.LJFF(ActionType.TAB_BIND_MUTES_TATUS, new ALambdaS561S0200000_36(this, sessionState, 130), null);
        } else {
            C1511405p7.LIZIZ(this.k);
            ImageView imageView = this.P;
            if (imageView != null) {
                C1707880uR5.LIZLLL(imageView);
            }
        }
        if (sessionState instanceof C1857660yKf) {
            C1857660yKf c1857660yKf = (C1857660yKf) sessionState;
            this.f10765X = c1857660yKf.getId();
            List<Long> list2 = ImDropMonitor.LIZ;
            ImDropMonitor.LJFF(ActionType.TAB_BIND_ACTIVE_STATUS, new ALambdaS561S0200000_36(this, sessionState, 131), null);
            DefaultFlavorService.LIZIZ().LJJIJIIJI();
            ImDropMonitor.LJFF(ActionType.TAB_BIND_LIVE_STATUS, new ALambdaS561S0200000_36(this, sessionState, 132), null);
            boolean z = sessionState instanceof C1857620yKb;
            N2(c1857660yKf.LJIIIZ());
            String str = c1857660yKf.LJIJ;
            TextView textView = (TextView) this.V.getValue();
            if (textView != null) {
                textView.setText(str);
            }
            ImDropMonitor.LJFF(ActionType.TAB_BIND_FAST_MEDIA, new ALambdaS125S0201000_36(this, sessionState, i, 12), null);
        } else {
            U2();
        }
        List<Long> list3 = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.TAB_BIND_ROLE_TAG, new ALambdaS561S0200000_36(sessionState, this, 133), null);
        if (!(sessionState instanceof C1857620yKb) && !(sessionState instanceof C1857630yKc)) {
            IMLog.i("resetContinueChatState");
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.S;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(8);
            }
            ViewGroup viewGroup = this.C;
            if (viewGroup != null) {
                C1707880uR5.LIZLLL(viewGroup);
            }
        } else {
            ImDropMonitor.LJFF(ActionType.TAB_BIND_STREAK, new ALambdaS561S0200000_36(this, sessionState, 134), null);
        }
        ImDropMonitor.LJFF(ActionType.TAB_BIND_INCENTIVE_CHAT, new ALambdaS561S0200000_36(sessionState, this, 135), null);
        ImDropMonitor.LJFF(ActionType.TAB_BIND_TAG, new ALambdaS561S0200000_36(sessionState, this, 136), null);
        ImDropMonitor.LJFF(ActionType.TAB_BIND_READ_STATUS, new ALambdaS561S0200000_36(sessionState, this, 126), null);
        ImDropMonitor.LJFF(ActionType.TAB_BIND_UNREAD, new ALambdaS561S0200000_36(this, sessionState, NitaOptAB.OPEN_ALL), null);
        ImDropMonitor.LJFF(ActionType.TAB_BIND_COLOR_RING, new ALambdaS561S0200000_36(this, sessionState, 128), null);
        if (sessionState instanceof C1860790yPi) {
            C1860790yPi c1860790yPi = (C1860790yPi) sessionState;
            D2(c1860790yPi.LJIIIZ);
            N2(c1860790yPi.LJIILL);
        }
    }

    public final void R2(C1860750yPe c1860750yPe, boolean z, C1857720yKl c1857720yKl) {
        if (!C1862280yS7.LJFF) {
            if (c1860750yPe != null && c1860750yPe.LIZLLL()) {
                Integer numLIZIZ = c1860750yPe.LIZIZ();
                Integer numLIZ = c1860750yPe.LIZ();
                if (numLIZIZ != null && numLIZ != null) {
                    View view = this.k;
                    int iLIZ = C1859550yNi.LIZ(numLIZIZ.intValue(), true);
                    numLIZ.intValue();
                    C1511405p7.LIZ(iLIZ, view);
                    return;
                }
                C1511405p7.LIZIZ(this.k);
                return;
            }
            if (z) {
                if (c1857720yKl != null) {
                    Integer num = c1857720yKl.LIZIZ;
                    Integer num2 = c1857720yKl.LIZ;
                    if (num != null && num2 != null) {
                        View view2 = this.k;
                        int iIntValue = num.intValue();
                        num2.intValue();
                        view2.setBackground(view2.getContext().getResources().getDrawable(iIntValue));
                        return;
                    }
                }
                C1511405p7.LIZIZ(this.k);
                return;
            }
            C1511405p7.LIZIZ(this.k);
            return;
        }
        C1511405p7.LIZIZ(this.k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewRipsSessionViewHolder(final View itemView, String str, String str2) {
        AvatarImageView avatarImageView;
        super(itemView, str, str2);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.s = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_w_res_0x7f0a660b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.u = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o2d);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 911));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._30u_res_0x7f0ac297);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.A = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lo5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.B = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.C = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y_m);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e6w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.D = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k5y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.G = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.we0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.I = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.K = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k_a);
        this.M = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k___res_0x7f0a4c66);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k___res_0x7f0a4c65);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.f10764O = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.Q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0j__res_0x7f0aad02);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.R = new SessionRedDotViewStub((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        this.T = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xvr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.U = new C1857780yKr((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 621));
        this.W = new LinkedHashMap();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(itemView.getContext());
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "get(...)");
        viewConfiguration.getScaledTouchSlop();
        this.f10766Y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 622));
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        QmiHandler.setName2(new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0LxM
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                boolean z = true;
                if (msg.what == 1) {
                    QmiHandler.removeMessages2(this, 1);
                    this.r.getClass();
                    String str3 = this.r.f10765X;
                    if (str3 == null) {
                        IMLog.LIZJ("sessionId null");
                        return;
                    }
                    long jLJ = C1754620veT.LJ(str3);
                    IMUser iMUserLJJ = null;
                    int i = 0;
                    if (jLJ != -1 || StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                        z = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handling early preload, isGroupChat=");
                    sb.append(z);
                    IMLog.LIZIZ("ljs_test", StringBuilderCache.release(sb));
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    itemView.getContext();
                    if (z) {
                        i = 3;
                    } else {
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LJ = "IMSessionViewHolder-gestureDetector-onSingleTapUp";
                        iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                    }
                    iChatRoomServiceLIZIZ.LLILLL(new ChatEarlyPreloadParam(str3, i, iMUserLJJ, 0L));
                }
            }
        }, "NewRipsSessionViewHolder_<init>_earlyPreloadHandler");
        if (!C0ISB.LIZIZ.LJ() && (avatarImageView = this.g) != null) {
            if (Intrinsics.areEqual(this.c, "mode_night")) {
                avatarImageView.getHierarchy().setFailureImage(R.drawable.im_ic_img_signin_defaultavatar_dark);
            } else {
                avatarImageView.getHierarchy().setFailureImage(R.drawable.im_ic_img_signin_defaultavatar);
            }
            avatarImageView.getHierarchy().setPlaceholderImage(R.drawable.im_header_loading);
        }
    }

    public final void H2(boolean z, C1860180yOj c1860180yOj, boolean z2) {
        TextView textView;
        if (z && this.w == null && this.u.getParent() != null) {
            View viewInflate = this.u.inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            if (viewInflate instanceof FrameLayout) {
                this.w = (FrameLayout) viewInflate;
                this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4o6_res_0x7f0ac709);
            }
        }
        if (z) {
            A2(true, z2);
            FrameLayout frameLayout = this.w;
            if (frameLayout != null) {
                C1707880uR5.LJFF(frameLayout);
            }
            if (c1860180yOj != null) {
                if (c1860180yOj.LIZ != PlatformAbility.LIZIZ.getLive().LJI() && c1860180yOj.LIZ != PlatformAbility.LIZIZ.getLive().LJIJJLI()) {
                    if (c1860180yOj.LIZ == PlatformAbility.LIZIZ.getLive().LJIIL() && (textView = this.x) != null) {
                        textView.setText("连线中");
                    }
                } else {
                    TextView textView2 = this.x;
                    if (textView2 != null) {
                        textView2.setText("直播中");
                    }
                }
            }
            if (!EnableIMLiveShowLogRefactor.LIZ() && c1860180yOj != null && c1860180yOj.LIZJ.length() != 0 && !Intrinsics.areEqual(c1860180yOj.LIZJ, "0")) {
                HashMap map = new HashMap();
                map.put("room_id", c1860180yOj.LIZJ);
                map.put("anchor_id", c1860180yOj.LIZLLL);
                map.put("action_type", "click");
                map.put("enter_from_merge", "message");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("im_list_");
                sb.append(c1860180yOj.LJ);
                map.put("enter_method", StringBuilderCache.release(sb));
                if (c1860180yOj.LIZ == PlatformAbility.LIZIZ.getLive().LJI()) {
                    map.put("livehead_status", "live");
                } else {
                    map.put("livehead_status", "connect");
                }
                map.putAll(this.W);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("a1128.b4809.c81657.d058443_i");
                sb2.append(getLayoutPosition());
                map.put("btm", StringBuilderCache.release(sb2));
                C1866710yZG.LJFF("livesdk_live_show", map);
                return;
            }
            return;
        }
        A2(false, z2);
        FrameLayout frameLayout2 = this.w;
        if (frameLayout2 == null) {
            return;
        }
        C1707880uR5.LIZLLL(frameLayout2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public void o2(InterfaceC1857730yKm sessionState, int i, List<? extends AbstractC1860840yPn> payloads) {
        C1857660yKf c1857660yKf;
        C1857620yKb c1857620yKb;
        C1857660yKf c1857660yKf2;
        C1857660yKf c1857660yKf3;
        C1857660yKf c1857660yKf4;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.o2(sessionState, i, payloads);
        if (payloads.contains(C1861200yQN.LIZ) || payloads.contains(C1861130yQG.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with sticky");
            if (sessionState instanceof InterfaceC1860950yPy) {
                InterfaceC1860950yPy interfaceC1860950yPy = (InterfaceC1860950yPy) sessionState;
                R2(interfaceC1860950yPy.LJ(), interfaceC1860950yPy.isSelected(), interfaceC1860950yPy.LIZJ());
            } else {
                C1511405p7.LIZIZ(this.k);
            }
        }
        if (payloads.contains(C1861160yQJ.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with online point");
            if ((sessionState instanceof C1857660yKf) && (c1857660yKf4 = (C1857660yKf) sessionState) != null) {
                D2(c1857660yKf4.LJIIJJI());
            }
        }
        if (payloads.contains(C1861140yQH.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with live tag");
            if ((sessionState instanceof C1857660yKf) && (c1857660yKf3 = (C1857660yKf) sessionState) != null) {
                DefaultFlavorService.LIZIZ().LJJIJIIJI();
                H2(c1857660yKf3.LJIILL, c1857660yKf3.LJIILLIIL, c1857660yKf3 instanceof C1857620yKb);
                F2(sessionState);
            }
        }
        if (payloads.contains(C1861110yQE.LIZ) && (sessionState instanceof C1857660yKf)) {
            F2(sessionState);
        }
        if (payloads.contains(C1861190yQM.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with session tag");
            if ((sessionState instanceof C1857660yKf) && (c1857660yKf2 = (C1857660yKf) sessionState) != null) {
                P2(c1857660yKf2.LJIIJ());
            }
        }
        if (payloads.contains(C1861120yQF.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with incentive chat");
            if (sessionState instanceof C1857620yKb) {
                L2(((C1857620yKb) sessionState).LJIILL());
            } else if (sessionState instanceof C1857630yKc) {
                L2(((C1857630yKc) sessionState).LJIIL());
            }
        }
        if (payloads.contains(C1861170yQK.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with read state");
            if (sessionState instanceof C1857660yKf) {
                C1857660yKf c1857660yKf5 = (C1857660yKf) sessionState;
                I2(c1857660yKf5.LJIIIIZZ(), c1857660yKf5.getId());
            } else if (sessionState instanceof C1857700yKj) {
                C1857700yKj c1857700yKj = (C1857700yKj) sessionState;
                C1860780yPh c1860780yPhLJIIIIZZ = c1857700yKj.LJIIIIZZ();
                if (c1860780yPhLJIIIIZZ != null) {
                    I2(c1860780yPhLJIIIIZZ, c1857700yKj.getId());
                } else {
                    V2();
                }
            }
        }
        if (payloads.contains(C1861150yQI.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with mute");
            if (sessionState instanceof InterfaceC1860950yPy) {
                M2(((InterfaceC1860950yPy) sessionState).LJI());
            }
        }
        C1861230yQQ c1861230yQQ = C1861230yQQ.LIZ;
        if (payloads.contains(c1861230yQQ) || payloads.contains(C1861100yQD.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with fast media");
            if ((sessionState instanceof C1857660yKf) && (c1857660yKf = (C1857660yKf) sessionState) != null) {
                G2(this, c1857660yKf.getId(), i, c1857660yKf);
            }
        }
        if (payloads.contains(c1861230yQQ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with unread");
            J2(sessionState);
        }
        if (payloads.contains(C1861180yQL.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with role tag style");
            if ((sessionState instanceof C1857620yKb) && (c1857620yKb = (C1857620yKb) sessionState) != null) {
                N2(c1857620yKb.LJIIIZ());
                O2(c1857620yKb.LJIIJ(), c1857620yKb.getId(), c1857620yKb.LJIJI(), c1857620yKb.LJIJJ(), c1857620yKb.LJIJJLI());
            }
        }
    }

    public static void G2(NewRipsSessionViewHolder newRipsSessionViewHolder, String conversationId, int i, C1857660yKf c1857660yKf) {
        FastMediaState fastMediaStateLJII = c1857660yKf.LJII();
        newRipsSessionViewHolder.getClass();
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LIZIZ) {
            LinearLayout linearLayout = newRipsSessionViewHolder.U.a;
            if (linearLayout != null) {
                C1707880uR5.LIZLLL(linearLayout);
                return;
            }
            return;
        }
        UnreadState unreadStateLIZIZ = c1857660yKf.LIZIZ();
        if ((!BaseSessionViewHolder.q2(c1857660yKf, unreadStateLIZIZ) || !C1714990ucY.LIZ.LJI()) && ((unreadStateLIZIZ == null || unreadStateLIZIZ.LIZLLL() <= 0) && !T2(c1857660yKf))) {
            if (fastMediaStateLJII != null && fastMediaStateLJII.LJ) {
                newRipsSessionViewHolder.U.tryInflate();
                if (IMMsgTabUIOptExp.LIZ()) {
                    ViewGroup viewGroup = newRipsSessionViewHolder.T;
                    if (viewGroup != null) {
                        C1707880uR5.LJFF(viewGroup);
                    }
                    ViewGroup viewGroup2 = newRipsSessionViewHolder.Q;
                    if (viewGroup2 != null) {
                        C1707880uR5.LIZLLL(viewGroup2);
                    }
                }
                LinearLayout linearLayout2 = newRipsSessionViewHolder.U.a;
                if (linearLayout2 != null) {
                    C1707880uR5.LJFF(linearLayout2);
                }
                switch (C1860770yPg.LIZ[fastMediaStateLJII.LIZ().ordinal()]) {
                    case 1:
                    case 2:
                        C1857780yKr c1857780yKr = newRipsSessionViewHolder.U;
                        Context context = newRipsSessionViewHolder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        String string = newRipsSessionViewHolder.itemView.getContext().getString(R.string.__res_0x7f1112cf);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c1857780yKr.LJFF(context, fastMediaStateLJII, string);
                        break;
                    case 3:
                        C1857780yKr c1857780yKr2 = newRipsSessionViewHolder.U;
                        Context context2 = newRipsSessionViewHolder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String string2 = newRipsSessionViewHolder.itemView.getContext().getString(R.string.__res_0x7f113bb7);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        c1857780yKr2.LJFF(context2, fastMediaStateLJII, string2);
                        break;
                    case 4:
                        C1857780yKr c1857780yKr3 = newRipsSessionViewHolder.U;
                        Context context3 = newRipsSessionViewHolder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        c1857780yKr3.getClass();
                        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                        c1857780yKr3.LJ();
                        c1857780yKr3.LJI(context3, fastMediaStateLJII);
                        ImageView imageView = c1857780yKr3.b;
                        String string3 = context3.getString(R.string.__res_0x7f113d9c);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        if (imageView != null) {
                            C1435805cv.LIZIZ(imageView, C1857740yKn.LIZ(string3));
                            break;
                        }
                        break;
                    case 5:
                        C1857780yKr c1857780yKr4 = newRipsSessionViewHolder.U;
                        Context context4 = newRipsSessionViewHolder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        c1857780yKr4.getClass();
                        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                        c1857780yKr4.LJI(context4, fastMediaStateLJII);
                        C1857740yKn.LIZJ(c1857780yKr4.b, conversationId);
                        break;
                    case 6:
                        C1857780yKr c1857780yKr5 = newRipsSessionViewHolder.U;
                        Context context5 = newRipsSessionViewHolder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        c1857780yKr5.getClass();
                        c1857780yKr5.LJ();
                        c1857780yKr5.LIZLLL(context5, C1853240yDX.LIZ(48, context5), C1853240yDX.LIZ(34, context5), C1853240yDX.LIZ(8, context5), 0);
                        C1857780yKr.LIZJ(c1857780yKr5, C1853240yDX.LIZ(34, context5), C1853240yDX.LIZ(34, context5), C1853240yDX.LIZ(7, context5), null, R.drawable.im_reply_media_shoot, C0FEA.LIZ(R.string.__res_0x7f113d99), null, 136);
                        break;
                    case 7:
                        C1857780yKr c1857780yKr6 = newRipsSessionViewHolder.U;
                        Context context6 = newRipsSessionViewHolder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        c1857780yKr6.getClass();
                        c1857780yKr6.LJ();
                        c1857780yKr6.LIZLLL(context6, C1853240yDX.LIZ(48, context6), C1853240yDX.LIZ(34, context6), C1853240yDX.LIZ(8, context6), 0);
                        C1857780yKr.LIZJ(c1857780yKr6, C1853240yDX.LIZ(34, context6), C1853240yDX.LIZ(34, context6), C1853240yDX.LIZ(7, context6), null, R.drawable.im_ic_change_picture_in_session_list, CommonExtKt.LJIIJJI(R.string.__res_0x7f113c46), null, 136);
                        break;
                    default:
                        return;
                }
                NoticeSessionUtilsKt.LIZJ("NewRipsSessionViewHolder_logFastMediaShow", new ALambdaS212S1100000_36(fastMediaStateLJII, conversationId, 28), true);
                View itemView = newRipsSessionViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                C1744080vNT.LIZJ(itemView, conversationId);
                Function1<Integer, Unit> function1 = fastMediaStateLJII.LIZIZ;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i));
                }
                C1857780yKr c1857780yKr7 = newRipsSessionViewHolder.U;
                ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(newRipsSessionViewHolder, 264);
                c1857780yKr7.getClass();
                LinearLayout linearLayout3 = c1857780yKr7.a;
                if (linearLayout3 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 2805));
                return;
            }
            if (IMMsgTabUIOptExp.LIZ()) {
                ViewGroup viewGroup3 = newRipsSessionViewHolder.T;
                if (viewGroup3 != null) {
                    C1707880uR5.LIZLLL(viewGroup3);
                }
                ViewGroup viewGroup4 = newRipsSessionViewHolder.Q;
                if (viewGroup4 != null) {
                    C1707880uR5.LJFF(viewGroup4);
                }
            }
            LinearLayout linearLayout4 = newRipsSessionViewHolder.U.a;
            if (linearLayout4 == null) {
                return;
            }
            C1707880uR5.LIZLLL(linearLayout4);
            return;
        }
        IMLog iMLog = IMLog.LIZ;
        LinearLayout linearLayout5 = newRipsSessionViewHolder.U.a;
        if (linearLayout5 != null) {
            C1707880uR5.LIZLLL(linearLayout5);
        }
        if (!IMMsgTabUIOptExp.LIZ()) {
            return;
        }
        ViewGroup viewGroup5 = newRipsSessionViewHolder.T;
        if (viewGroup5 != null) {
            C1707880uR5.LIZLLL(viewGroup5);
        }
        ViewGroup viewGroup6 = newRipsSessionViewHolder.Q;
        if (viewGroup6 == null) {
            return;
        }
        C1707880uR5.LJFF(viewGroup6);
    }

    public void O2(String str, String id, boolean z, boolean z2, Integer num) {
        Intrinsics.checkNotNullParameter(id, "id");
        if ((z || z2) && num != null && this.E == null && this.A.getParent() != null) {
            View viewInflate = this.A.inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            if (viewInflate instanceof ImageView) {
                this.E = (ImageView) viewInflate;
            }
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            C1707880uR5.LIZLLL(imageView);
        }
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        if (num != null) {
            ImageView imageView2 = this.E;
            if (imageView2 != null) {
                imageView2.setImageResource(num.intValue());
            }
            ImageView imageView3 = this.E;
            if (imageView3 != null) {
                C1707880uR5.LJFF(imageView3);
            }
        }
        String strLJIL = null;
        if (z) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(id);
            if (conversationLJII != null) {
                strLJIL = ConversationExtKt.LJIL(conversationLJII);
            }
            C1709920uUN.LIZIZ(strLJIL, "blue_v");
            return;
        }
        if (!z2) {
            return;
        }
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(id);
        if (conversationLJII2 != null) {
            strLJIL = ConversationExtKt.LJIL(conversationLJII2);
        }
        C1709920uUN.LIZIZ(strLJIL, "yellow_v");
    }
}
