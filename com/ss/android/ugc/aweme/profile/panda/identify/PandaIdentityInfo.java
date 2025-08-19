package com.ss.android.ugc.aweme.profile.panda.identify;

import X.C098S;
import X.C0XM8;
import X.C10TV;
import X.C10W6;
import X.C820460W0j;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.flexbox.FlexboxLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.flowfeed.ui.CenterVerticalWithMarginImageSpan;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.model.ShowIdentifyAuthInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserProfileShowStruct;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.identify.PandaIdentityInfo;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS62S0210000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class PandaIdentityInfo extends C10TV {
    public final String d = "PandaIdentityInfo";
    public View e;
    public User f;
    public LinearLayout g;
    public FlexboxLayout h;
    public ViewGroup i;
    public DuxTextView j;
    public DuxTextView k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public View f11828m;
    public DuxTextView n;
    public List<ShowIdentifyAuthInfo> o;

    @Override // X.C10TV
    public final boolean LJJLIIIJ() {
        return true;
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        this.o = null;
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        DuxTextView duxTextView = this.n;
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f = user;
        LJJZ(user);
        LJL(user);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f = user;
        LJJZ(user);
        LJL(user);
    }

    @Subscribe
    public final void onPrivacyChange(C820460W0j c820460W0j) {
        if (!LJJJLIIL()) {
            return;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNull(curUser);
        LJJZZIII(curUser);
    }

    public final void LJJLJLI(User user) {
        String str;
        if (user == null) {
            return;
        }
        if (AccountProxyService.userService().isMe(user.getUid())) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C0XM8.LIZ(LJJIJIIJI(), str, user, TokenCert.Companion.with("bpea-profile_copy_user_id"));
    }

    public final void LJL(User user) {
        ShowIdentifyAuthInfo identifyAuthInfoBeforeDouyinId;
        FlexboxLayout flexboxLayout;
        if (ProfileNetworkErrorUIOptExp.LIZ() && !LJJJLIIL() && (flexboxLayout = this.h) != null) {
            flexboxLayout.setVisibility(0);
        }
        UserProfileShowStruct userProfileShowStruct = user.getUserProfileShowStruct();
        if (userProfileShowStruct != null && (identifyAuthInfoBeforeDouyinId = userProfileShowStruct.getIdentifyAuthInfoBeforeDouyinId()) != null) {
            if (!Intrinsics.areEqual(identifyAuthInfoBeforeDouyinId, (Object) null)) {
                DuxTextView duxTextView = this.n;
                if (duxTextView != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView);
                }
                DuxTextView duxTextView2 = this.n;
                if (duxTextView2 != null) {
                    LJJLJ(duxTextView2, identifyAuthInfoBeforeDouyinId, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.__res_0x7f060097));
                }
            }
        } else {
            DuxTextView duxTextView3 = this.n;
            if (duxTextView3 != null) {
                ViewExtensionsKt.makeGone(duxTextView3);
            }
        }
        LJJZZIII(user);
    }

    public final void LJJZ(User user) {
        List<ShowIdentifyAuthInfo> identifyAuthInfos;
        Context context;
        UserProfileShowStruct userProfileShowStruct = user.getUserProfileShowStruct();
        if (userProfileShowStruct != null) {
            identifyAuthInfos = userProfileShowStruct.getIdentifyAuthInfos();
        } else {
            identifyAuthInfos = null;
        }
        View view = this.e;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (identifyAuthInfos != null && !identifyAuthInfos.isEmpty() && context != null) {
            if (Intrinsics.areEqual(identifyAuthInfos, this.o)) {
                return;
            }
            this.o = identifyAuthInfos;
            LinearLayout linearLayout = this.g;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            }
            for (ShowIdentifyAuthInfo showIdentifyAuthInfo : identifyAuthInfos) {
                DuxTextView duxTextView = new DuxTextView(context, null, 0);
                duxTextView.setMaxLines(2);
                ProfileLargeFontModeUtil.LIZ.getClass();
                duxTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(12));
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
                duxTextView.setEllipsize(TextUtils.TruncateAt.END);
                LinearLayout linearLayout2 = this.g;
                if (linearLayout2 != null) {
                    linearLayout2.addView(duxTextView);
                }
                LJJLJ(duxTextView, showIdentifyAuthInfo, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            }
            return;
        }
        LinearLayout linearLayout3 = this.g;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
        }
        this.o = null;
    }

    public final void LJJZZIII(User user) {
        FlexboxLayout.LayoutParams layoutParams;
        FlexboxLayout.LayoutParams layoutParams2;
        String string;
        LinearLayout linearLayout;
        String strLIZLLL = C10W6.LIZLLL(user);
        if (TextUtils.isEmpty(strLIZLLL)) {
            ViewGroup viewGroup = this.i;
            if (viewGroup != null) {
                ViewExtensionsKt.makeGone(viewGroup);
                return;
            }
            return;
        }
        if (!LJJJLIIL() && (linearLayout = this.g) != null && linearLayout.getChildCount() > 0) {
            ViewGroup viewGroup2 = this.i;
            if (viewGroup2 != null) {
                ViewExtensionsKt.makeGone(viewGroup2);
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.i;
        if (viewGroup3 != null) {
            ViewExtensionsKt.LJIIIIZZ(viewGroup3);
        }
        DuxTextView duxTextView = this.k;
        if (duxTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            if (fragmentActivityLJJIJIIJI == null || (string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f113a77)) == null) {
                string = "";
            }
            sb.append(string);
            sb.append(strLIZLLL);
            duxTextView.setText(StringBuilderCache.release(sb));
        }
        ViewGroup.LayoutParams layoutParams3 = null;
        if (LJJJLIIL() && C098S.LIZIZ(Boolean.valueOf(user.isSecret()))) {
            DuxTextView duxTextView2 = this.j;
            if (duxTextView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView2);
            }
            ViewGroup viewGroup4 = this.i;
            if (viewGroup4 != null) {
                layoutParams3 = viewGroup4.getLayoutParams();
            }
            if ((layoutParams3 instanceof FlexboxLayout.LayoutParams) && (layoutParams2 = (FlexboxLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.j = true;
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.j;
        if (duxTextView3 != null) {
            ViewExtensionsKt.makeGone(duxTextView3);
        }
        ViewGroup viewGroup5 = this.i;
        if (viewGroup5 != null) {
            layoutParams3 = viewGroup5.getLayoutParams();
        }
        if (!(layoutParams3 instanceof FlexboxLayout.LayoutParams) || (layoutParams = (FlexboxLayout.LayoutParams) layoutParams3) == null) {
            return;
        }
        layoutParams.j = false;
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        LinearLayout linearLayout;
        FlexboxLayout flexboxLayout;
        DuxTextView duxTextView;
        ViewGroup viewGroup2;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxImageView duxImageView;
        FlexboxLayout flexboxLayout2;
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewLJII = PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b8c, LJJJLIIL());
        if (viewLJII != null) {
            this.e = viewLJII;
            if (viewGroup != null) {
                viewGroup.addView(viewLJII);
            }
        }
        View view = this.e;
        if (view != null) {
            LayoutParamExtensionsKt.LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
        }
        View view2 = this.e;
        if (view2 != null) {
            LayoutParamExtensionsKt.LJ(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view3 = this.e;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view3 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.i_l);
        } else {
            linearLayout = null;
        }
        this.g = linearLayout;
        View view4 = this.e;
        if (view4 != null) {
            flexboxLayout = (FlexboxLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.i_m);
        } else {
            flexboxLayout = null;
        }
        this.h = flexboxLayout;
        if (flexboxLayout != null) {
            flexboxLayout.setShowDividerVertical(2);
            final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060097);
            final float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 14;
            final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            flexboxLayout.setDividerDrawable(new Drawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, fRoundToInt, iRoundToInt2, iRoundToInt) { // from class: X.04Ap
                public final Paint LIZ;
                public final /* synthetic */ float LIZIZ;
                public final /* synthetic */ int LIZJ;
                public final /* synthetic */ int LIZLLL;

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -3;
                }

                @Override // android.graphics.drawable.Drawable
                public final int getIntrinsicHeight() {
                    return this.LIZJ;
                }

                @Override // android.graphics.drawable.Drawable
                public final int getIntrinsicWidth() {
                    return this.LIZLLL;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i2) {
                    this.LIZ.setAlpha(i2);
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                    this.LIZ.setColorFilter(colorFilter);
                }

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    canvas.drawCircle((getBounds().left + getBounds().right) / 2.0f, (getBounds().top + getBounds().bottom) / 2.0f, this.LIZIZ, this.LIZ);
                }

                {
                    this.LIZIZ = fRoundToInt;
                    this.LIZJ = iRoundToInt2;
                    this.LIZLLL = iRoundToInt;
                    Paint paint = new Paint();
                    this.LIZ = paint;
                    paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
            });
        }
        View view5 = this.e;
        if (view5 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.k3p);
        } else {
            duxTextView = null;
        }
        this.n = duxTextView;
        View view6 = this.e;
        if (view6 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.gcf);
        } else {
            viewGroup2 = null;
        }
        this.i = viewGroup2;
        View view7 = this.e;
        if (view7 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.uoy);
        } else {
            duxTextView2 = null;
        }
        this.j = duxTextView2;
        if (duxTextView2 != null) {
            final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060097);
            final float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f2 = 14;
            final int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            final int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Drawable drawable = new Drawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, fRoundToInt2, iRoundToInt4, iRoundToInt3) { // from class: X.04Ap
                public final Paint LIZ;
                public final /* synthetic */ float LIZIZ;
                public final /* synthetic */ int LIZJ;
                public final /* synthetic */ int LIZLLL;

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -3;
                }

                @Override // android.graphics.drawable.Drawable
                public final int getIntrinsicHeight() {
                    return this.LIZJ;
                }

                @Override // android.graphics.drawable.Drawable
                public final int getIntrinsicWidth() {
                    return this.LIZLLL;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i2) {
                    this.LIZ.setAlpha(i2);
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                    this.LIZ.setColorFilter(colorFilter);
                }

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    canvas.drawCircle((getBounds().left + getBounds().right) / 2.0f, (getBounds().top + getBounds().bottom) / 2.0f, this.LIZIZ, this.LIZ);
                }

                {
                    this.LIZIZ = fRoundToInt2;
                    this.LIZJ = iRoundToInt4;
                    this.LIZLLL = iRoundToInt3;
                    Paint paint = new Paint();
                    this.LIZ = paint;
                    paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
            };
            drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxTextView2.setCompoundDrawables(null, null, drawable, null);
        }
        DuxTextView duxTextView4 = this.j;
        if (duxTextView4 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView4, new ALambdaS492S0200000_19(this, activity, 95));
        }
        View view8 = this.e;
        if (view8 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._31c_res_0x7f0ac2ad);
        } else {
            duxTextView3 = null;
        }
        this.k = duxTextView3;
        if (duxTextView3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView3, new ALambdaS922S0100000_38(this, 711));
        }
        View view9 = this.e;
        if (view9 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.ky__res_0x7f0a4a63);
        } else {
            duxImageView = null;
        }
        this.l = duxImageView;
        View view10 = this.e;
        if (view10 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.k08);
        }
        this.f11828m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxImageView duxImageView2 = this.l;
        if (duxImageView2 != null) {
            if (LJJJLIIL() && !RelationService.INSTANCE.qrService().LIZLLL()) {
                z = true;
                i = R.drawable.__res_0x7f08507e;
            } else {
                z = false;
                i = R.drawable.__res_0x7f08506b;
            }
            float f3 = 18;
            duxImageView2.setImageDrawable(PandaViewUtils.LIZLLL(activity, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060097), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxImageView2, new ALambdaS62S0210000_38(z, this, activity, 3));
        }
        LJJLIIIJLJLI(ObserveUserType.FULL_USER, new AObjectS175S0100000_38(this, 135));
        DuxImageView duxImageView3 = this.l;
        if (duxImageView3 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            LayoutParamExtensionsKt.setLayoutWidth(duxImageView3, ProfileLargeFontModeUtil.LJIILIIL(18));
        }
        DuxImageView duxImageView4 = this.l;
        if (duxImageView4 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            LayoutParamExtensionsKt.LIZLLL(duxImageView4, ProfileLargeFontModeUtil.LJIILIIL(18));
        }
        View view11 = this.f11828m;
        if (view11 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            LayoutParamExtensionsKt.setLayoutWidth(view11, ProfileLargeFontModeUtil.LJIILIIL(18));
        }
        View view12 = this.f11828m;
        if (view12 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            LayoutParamExtensionsKt.LIZLLL(view12, ProfileLargeFontModeUtil.LJIILIIL(18));
        }
        DuxTextView duxTextView5 = this.j;
        if (duxTextView5 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            duxTextView5.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(12));
        }
        DuxTextView duxTextView6 = this.k;
        if (duxTextView6 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            duxTextView6.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(12));
        }
        if (ProfileNetworkErrorUIOptExp.LIZ() && !LJJJLIIL() && (flexboxLayout2 = this.h) != null) {
            flexboxLayout2.setVisibility(8);
        }
        return this.e;
    }

    public static void LJLI(Drawable drawable, String str, DuxTextView duxTextView) {
        int iLJIILIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
        CenterVerticalWithMarginImageSpan centerVerticalWithMarginImageSpan = new CenterVerticalWithMarginImageSpan(drawable, 0, 4);
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(14, 0, 2);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(14);
        }
        Drawable drawable2 = centerVerticalWithMarginImageSpan.getDrawable();
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, iLJIILIIL, iLJIILIIL);
        }
        spannableStringBuilder.setSpan(centerVerticalWithMarginImageSpan, 0, 1, 18);
        duxTextView.setText(spannableStringBuilder);
    }

    public final void LJJLJ(final DuxTextView duxTextView, ShowIdentifyAuthInfo showIdentifyAuthInfo, int i) {
        boolean z;
        String uid;
        String iconUrl = showIdentifyAuthInfo.getIconUrl();
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(showIdentifyAuthInfo.getTextColor());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.ide3.pan43", "biide1aut1i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        duxTextView.setTextColor(i);
        String accessibilityText = showIdentifyAuthInfo.getAccessibilityText();
        if (accessibilityText != null) {
            duxTextView.setContentDescription(accessibilityText);
        }
        if (iconUrl != null && iconUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        final String str = "";
        if (z) {
            String text = showIdentifyAuthInfo.getText();
            if (text != null) {
                str = text;
            }
            duxTextView.setText(str);
        } else {
            String text2 = showIdentifyAuthInfo.getText();
            if (text2 != null) {
                str = text2;
            }
            User user = this.f;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            duxTextView.setTag(uid);
            Lazy lazy = PandaViewUtils.LIZ;
            LJLI(new Drawable() { // from class: X.10Qd
                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                }

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -3;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i2) {
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                }
            }, str, duxTextView);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iconUrl);
            lightenImageRequestBuilderLoad.callerId(this.d);
            lightenImageRequestBuilderLoad.with(duxTextView.getContext());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0wP9
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th2) {
                    String uid2;
                    Object tag = duxTextView.getTag();
                    User user2 = this.f;
                    if (user2 != null) {
                        uid2 = user2.getUid();
                    } else {
                        uid2 = null;
                    }
                    if (Intrinsics.areEqual(tag, uid2)) {
                        duxTextView.setText(str);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    String uid2;
                    if (bitmap == null) {
                        return;
                    }
                    Object tag = duxTextView.getTag();
                    User user2 = this.f;
                    if (user2 != null) {
                        uid2 = user2.getUid();
                    } else {
                        uid2 = null;
                    }
                    if (Intrinsics.areEqual(tag, uid2)) {
                        PandaIdentityInfo pandaIdentityInfo = this;
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(duxTextView.getContext().getResources(), bitmap);
                        String str2 = str;
                        DuxTextView duxTextView2 = duxTextView;
                        pandaIdentityInfo.getClass();
                        PandaIdentityInfo.LJLI(bitmapDrawable, str2, duxTextView2);
                    }
                }
            });
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView, new ALambdaS261S0300000_38(duxTextView, showIdentifyAuthInfo, this, 24));
    }
}
