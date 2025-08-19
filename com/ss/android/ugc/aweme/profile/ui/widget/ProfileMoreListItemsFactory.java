package com.ss.android.ugc.aweme.profile.ui.widget;

import X.AnonymousClass1164;
import X.C10VO;
import X.C10VT;
import X.C19362310iI;
import X.C511470Juw;
import X.C564520LyJ;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileMoreListItemsFactory {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZLLL(C10VT c10vt) {
        int i;
        RoundedLinearLayout roundedLinearLayout = new RoundedLinearLayout(c10vt.getWindowContext(), null);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.leftMargin = UnitUtils.dp2px(12.0d);
        marginLayoutParams.rightMargin = UnitUtils.dp2px(12.0d);
        marginLayoutParams.setMarginStart(UnitUtils.dp2px(12.0d));
        marginLayoutParams.setMarginEnd(UnitUtils.dp2px(12.0d));
        roundedLinearLayout.setOrientation(1);
        roundedLinearLayout.setShowDividers(2);
        roundedLinearLayout.setDividerDrawable(c10vt.getWindowContext().getResources().getDrawable(R.drawable.__res_0x7f084f7d));
        roundedLinearLayout.setRadius(UnitUtils.dp2px(8.0d));
        if (PadCustomViewServiceImpl.LIZIZ().LJI()) {
            i = R.drawable.__res_0x7f085158;
        } else {
            i = R.drawable.__res_0x7f085157;
        }
        roundedLinearLayout.setBackgroundResource(i);
        return new Pair(roundedLinearLayout, marginLayoutParams);
    }

    public static void LJI(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CharSequence text;
        String string = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.right_switch);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtSettingSwitch != null && dmtSettingSwitch.isChecked()) {
            if (view != null) {
                Context context = view.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f1170b5);
                }
            } else {
                return;
            }
        } else {
            if (view == null) {
                return;
            }
            Context context2 = view.getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f1170b6);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lo__res_0x7f0a4f36);
        if (dmtTextView == null || (text = dmtTextView.getText()) == null) {
            text = "";
        }
        sb.append((Object) text);
        sb.append(string);
        view.setContentDescription(StringBuilderCache.release(sb));
    }

    public static void LJ(View view, C10VT c10vt) {
        ProfileMoreItemViewModel profileMoreItemViewModelLIZ;
        if (Intrinsics.areEqual(c10vt.getExtra().get("enter_from"), "profile_avatar_detail")) {
            ProfileMoreItemViewModel.Companion companion = ProfileMoreItemViewModel.Companion;
            FragmentActivity windowContext = c10vt.getWindowContext();
            companion.getClass();
            profileMoreItemViewModelLIZ = ProfileMoreItemViewModel.Companion.LIZIZ(windowContext);
        } else {
            ProfileMoreItemViewModel.Companion companion2 = ProfileMoreItemViewModel.Companion;
            Fragment windowPartentFragment = c10vt.getWindowPartentFragment();
            companion2.getClass();
            profileMoreItemViewModelLIZ = ProfileMoreItemViewModel.Companion.LIZ(windowPartentFragment);
        }
        if (!AnonymousClass1164.LIZIZ.LJIIJJI().LJIILJJIL()) {
            profileMoreItemViewModelLIZ.pl1().observe(c10vt.getWindowContext(), new AObjectS175S0100000_38(view, 179));
            profileMoreItemViewModelLIZ.ol1().observe(c10vt.getWindowContext(), new AObjectS175S0100000_38(view, 180));
        }
        profileMoreItemViewModelLIZ.il1().observe(c10vt.getWindowContext(), new AObjectS175S0100000_38(view, 181));
        profileMoreItemViewModelLIZ.hl1().observe(c10vt.getWindowContext(), new AObjectS175S0100000_38(view, 182));
        if (CloseFriendsRelationService.LIZIZ.getTwoWayCloseFriendEnable()) {
            profileMoreItemViewModelLIZ.Zk1().observe(c10vt.getWindowContext(), new C511470Juw(new ALambdaS922S0100000_38(view, 780)));
        } else {
            profileMoreItemViewModelLIZ.vl1().observe(c10vt.getWindowContext(), new C511470Juw(new ALambdaS922S0100000_38(view, 781)));
        }
        profileMoreItemViewModelLIZ.gl1().observe(c10vt.getWindowContext(), new AObjectS175S0100000_38(view, 183));
        profileMoreItemViewModelLIZ.Al1().observe(c10vt.getWindowContext(), new AObjectS175S0100000_38(view, 184));
        profileMoreItemViewModelLIZ.zl1().observe(c10vt.getWindowContext(), new AObjectS175S0100000_38(view, 185));
        profileMoreItemViewModelLIZ.yl1().observe(c10vt.getWindowContext(), new AObjectS175S0100000_38(view, 178));
    }

    public static void LIZJ(List viewList, ViewGroup viewGroup, C10VT helper, User user) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        Intrinsics.checkNotNullParameter(helper, "helper");
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        Pair pairLIZLLL = LIZLLL(helper);
        LinearLayout linearLayout = (LinearLayout) pairLIZLLL.getFirst();
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) pairLIZLLL.getSecond();
        Iterator it = viewList.iterator();
        while (it.hasNext()) {
            LJFF((String) it.next(), linearLayout, helper, user);
        }
        if (linearLayout.getChildCount() != 0) {
            if (viewGroup != null) {
                viewGroup.addView(linearLayout, layoutParams);
            }
            LJ(linearLayout, helper);
        }
    }

    public static void LIZ(List groupList, ViewGroup viewGroup, C10VT helper, User user) {
        Intrinsics.checkNotNullParameter(groupList, "groupList");
        Intrinsics.checkNotNullParameter(helper, "helper");
        if (!C19362310iI.LIZIZ.LJJII()) {
            LIZJ(CollectionsKt__IterablesKt.flatten(groupList), viewGroup, helper, user);
        }
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        LinearLayout linearLayout = new LinearLayout(helper.getWindowContext());
        linearLayout.setOrientation(1);
        Iterator it = groupList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            Pair pairLIZLLL = LIZLLL(helper);
            LinearLayout linearLayout2 = (LinearLayout) pairLIZLLL.getFirst();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pairLIZLLL.getSecond();
            for (Object obj : list) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                LJFF((String) obj, linearLayout2, helper, user);
            }
            if (linearLayout2.getChildCount() != 0) {
                if (linearLayout.getChildCount() > 0) {
                    marginLayoutParams.topMargin = UnitUtils.dp2px(12.0d);
                }
                linearLayout.addView(linearLayout2, marginLayoutParams);
            }
        }
        if (linearLayout.getChildCount() != 0) {
            if (viewGroup != null) {
                viewGroup.addView(linearLayout);
            }
            LJ(linearLayout, helper);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r7, android.widget.LinearLayout r8, X.C10VT r9, com.ss.android.ugc.aweme.profile.model.User r10) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.widget.ProfileMoreListItemsFactory.LJFF(java.lang.String, android.widget.LinearLayout, X.10VT, com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public static View LIZIZ(C10VT c10vt, LinearLayout linearLayout, Integer num, String str, C10VO c10vo) {
        String string;
        View viewInflate = null;
        if (c10vo.isViewVisible()) {
            viewInflate = View.inflate(c10vt.getWindowContext(), R.layout.__res_0x7f0d2bd6, null);
            if (num != null) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r0c)).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.right_switch).setVisibility(8);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r0c)).setImageResource(num.intValue());
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r0c)).setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.right_switch).setVisibility(0);
                ((DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.right_switch)).setEnableTouch(false);
                if (((DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.right_switch)).isChecked()) {
                    string = viewInflate.getContext().getString(R.string.__res_0x7f1170b5);
                } else {
                    string = viewInflate.getContext().getString(R.string.__res_0x7f1170b6);
                }
                Intrinsics.checkNotNull(string);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(string);
                viewInflate.setContentDescription(StringBuilderCache.release(sb));
            }
            C564520LyJ.LIZ(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, c10vo);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lo__res_0x7f0a4f36)).setText(str);
            viewInflate.setTag(c10vo.getTag());
            if (Intrinsics.areEqual(viewInflate.getTag(), "unfollow")) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lo__res_0x7f0a4f36)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c10vt.getWindowContext(), R.color.__res_0x7f0614dc));
            }
            linearLayout.addView(viewInflate, new LinearLayout.LayoutParams(-1, UnitUtils.dp2px(56.0d)));
        }
        return viewInflate;
    }
}
