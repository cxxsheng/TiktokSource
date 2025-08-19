package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C0XAI;
import X.C847920X7z;
import X.InterfaceC830620WbR;
import Y.AObjectS158S0100000_20;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuActionBubbleLightStyleAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuActionBubbleLightStyleMultipleLineAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuActionBubbleStyle;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DanmakuActionBubble {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final IDanmakuController LIZ;
    public final InterfaceC830620WbR LIZIZ;
    public final PointF LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public DuxPopover LJI;
    public final Rect LJII;
    public final Lazy LJIIIIZZ;
    public DuxPopover LJIIIZ;
    public final AObjectS158S0100000_20 LJIIJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Direct {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Direct[] $VALUES;
        public static final Direct BOTTOM_LEFT;
        public static final Direct BOTTOM_MID;
        public static final Direct BOTTOM_RIGHT;
        public static final Direct TOP_LEFT;
        public static final Direct TOP_MID;
        public static final Direct TOP_RIGHT;

        public static EnumEntries<Direct> getEntries() {
            return $ENTRIES;
        }

        public static Direct[] values() {
            return (Direct[]) $VALUES.clone();
        }

        static {
            Direct direct = new Direct("TOP_LEFT", 0);
            TOP_LEFT = direct;
            Direct direct2 = new Direct("TOP_RIGHT", 1);
            TOP_RIGHT = direct2;
            Direct direct3 = new Direct("TOP_MID", 2);
            TOP_MID = direct3;
            Direct direct4 = new Direct("BOTTOM_LEFT", 3);
            BOTTOM_LEFT = direct4;
            Direct direct5 = new Direct("BOTTOM_RIGHT", 4);
            BOTTOM_RIGHT = direct5;
            Direct direct6 = new Direct("BOTTOM_MID", 5);
            BOTTOM_MID = direct6;
            Direct[] directArr = {direct, direct2, direct3, direct4, direct5, direct6};
            $VALUES = directArr;
            $ENTRIES = EnumEntriesKt.enumEntries(directArr);
        }

        public static Direct valueOf(String str) {
            return (Direct) Enum.valueOf(Direct.class, str);
        }

        public Direct(String str, int i) {
        }
    }

    public final void LIZJ() {
        DuxPopover duxPopover = this.LJI;
        if (duxPopover != null) {
            if (duxPopover.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            this.LJI = null;
        }
    }

    public final boolean LIZ() {
        FragmentActivity activity;
        C0XAI c0xaiLIZIZ = this.LIZ.LIZIZ();
        if (c0xaiLIZIZ == null || (activity = c0xaiLIZIZ.getActivity()) == null) {
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            String eventType = c0xaiLIZIZ.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            AccountProxyService.showLogin(activity, eventType, "bubble", null, null);
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        String authorUid;
        Aweme aweme;
        C0XAI c0xaiLIZIZ = this.LIZ.LIZIZ();
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null || curUserId.length() == 0) {
            return false;
        }
        if (c0xaiLIZIZ != null && (aweme = c0xaiLIZIZ.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (!Intrinsics.areEqual(curUserId, authorUid)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(DanmakuActionBubble danmakuActionBubble, IDanmakuController iDanmakuController, InterfaceC830620WbR interfaceC830620WbR, int i) {
        String eventType;
        Aweme aweme;
        String eventType2;
        Aweme aweme2;
        if (danmakuActionBubble.LIZ()) {
            Fragment fragment = null;
            if (i != 0) {
                if (i == 1) {
                    iDanmakuController.LIZJ(IDanmakuController.Command.DIGG, interfaceC830620WbR);
                    C0XAI c0xaiLIZIZ = danmakuActionBubble.LIZ.LIZIZ();
                    if (c0xaiLIZIZ != null) {
                        eventType2 = c0xaiLIZIZ.getEventType();
                    } else {
                        eventType2 = null;
                    }
                    if (c0xaiLIZIZ != null) {
                        aweme2 = c0xaiLIZIZ.getAweme();
                    } else {
                        aweme2 = null;
                    }
                    String strLIZLLL = danmakuActionBubble.LIZIZ.LIZLLL();
                    String strLJFF = danmakuActionBubble.LIZIZ.LJFF();
                    boolean z = danmakuActionBubble.LJ;
                    boolean zLIZIZ = danmakuActionBubble.LIZIZ.LIZIZ();
                    String str = danmakuActionBubble.LIZLLL;
                    if (c0xaiLIZIZ != null) {
                        fragment = c0xaiLIZIZ.getFragment();
                    }
                    TrackUtils.LJIILLIIL(eventType2, "bubble", aweme2, strLIZLLL, strLJFF, z, zLIZIZ, str, fragment, danmakuActionBubble.LIZLLL());
                    return;
                }
                return;
            }
            iDanmakuController.LIZJ(IDanmakuController.Command.CANCEL_DIGG, interfaceC830620WbR);
            C0XAI c0xaiLIZIZ2 = danmakuActionBubble.LIZ.LIZIZ();
            if (c0xaiLIZIZ2 != null) {
                eventType = c0xaiLIZIZ2.getEventType();
            } else {
                eventType = null;
            }
            if (c0xaiLIZIZ2 != null) {
                aweme = c0xaiLIZIZ2.getAweme();
            } else {
                aweme = null;
            }
            String strLIZLLL2 = danmakuActionBubble.LIZIZ.LIZLLL();
            String strLJFF2 = danmakuActionBubble.LIZIZ.LJFF();
            boolean z2 = danmakuActionBubble.LJ;
            boolean zLIZIZ2 = danmakuActionBubble.LIZIZ.LIZIZ();
            String str2 = danmakuActionBubble.LIZLLL;
            if (c0xaiLIZIZ2 != null) {
                fragment = c0xaiLIZIZ2.getFragment();
            }
            TrackUtils.LIZLLL(eventType, "bubble", aweme, strLIZLLL2, strLJFF2, z2, zLIZIZ2, str2, fragment, danmakuActionBubble.LIZLLL());
        }
    }

    public static DuxTextView LJ(FragmentActivity context, Integer num, String str, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        boolean z2;
        if (DanmakuActionBubbleLightStyleAB.LIZ()) {
            if (num != null) {
                int iIntValue = num.intValue();
                AhaUtil.Companion.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                drawable2 = ContextCompat.getDrawable(context, iIntValue);
            } else {
                drawable2 = null;
            }
            AhaUtil.Companion.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse);
            if (drawable2 != null) {
                if (z) {
                    DrawableCompat.setTint(drawable2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
                float f = 24;
                drawable2.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxTextView duxTextView = new DuxTextView(context, null, 0);
            if (DanmakuActionBubbleLightStyleMultipleLineAB.LIZ()) {
                duxTextView.setCompoundDrawables(null, drawable2, null, null);
                float f2 = 10;
                float f3 = (float) 6.5d;
                duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                duxTextView.setGravity(1);
                duxTextView.setText(str);
                duxTextView.setTextSize(2, 9.0f);
            } else {
                duxTextView.setCompoundDrawables(drawable2, null, null, null);
                float f4 = 9;
                float f5 = 8;
                duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                duxTextView.setGravity(16);
                if (num != null && num.intValue() == R.drawable.__res_0x7f082cfd) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!Boolean.valueOf(z2).booleanValue() || str == null) {
                    str = "";
                }
                duxTextView.setText(str);
                duxTextView.setTextSize(2, 10.0f);
            }
            duxTextView.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            ViewExtensionFunctionsKt.setBold(duxTextView, true, false);
            return duxTextView;
        }
        if (num != null) {
            int iIntValue2 = num.intValue();
            AhaUtil.Companion.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            drawable = ContextCompat.getDrawable(context, iIntValue2);
        } else {
            drawable = null;
        }
        AhaUtil.Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse);
        if (drawable != null) {
            if (z) {
                DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
            if (DanmakuActionBubbleStyle.LIZ()) {
                float f6 = 24;
                drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                float f7 = 20;
                drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        DuxTextView duxTextView2 = new DuxTextView(context, null, 0);
        if (DanmakuActionBubbleStyle.LIZ()) {
            duxTextView2.setCompoundDrawables(null, drawable, null, null);
            float f8 = 6;
            duxTextView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            duxTextView2.setMinWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxTextView2.setGravity(1);
        } else {
            duxTextView2.setCompoundDrawables(drawable, null, null, null);
            float f9 = 9;
            duxTextView2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        duxTextView2.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        duxTextView2.setText(str);
        duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        duxTextView2.setTextSize(2, 14.0f);
        ViewExtensionFunctionsKt.setBold(duxTextView2, true, false);
        return duxTextView2;
    }

    public DanmakuActionBubble(IDanmakuController ctl, C847920X7z data, PointF clickPoint, String str, boolean z, String enterMethod) {
        Intrinsics.checkNotNullParameter(ctl, "ctl");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = ctl;
        this.LIZIZ = data;
        this.LIZJ = clickPoint;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = enterMethod;
        this.LJII = new Rect();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS318S0000000_20.get$arr$(303));
        this.LJIIJ = new AObjectS158S0100000_20(this, 28);
    }
}
