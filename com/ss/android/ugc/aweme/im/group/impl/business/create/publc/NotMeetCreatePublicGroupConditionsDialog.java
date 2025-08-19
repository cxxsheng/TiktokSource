package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C03U3;
import X.C05IB;
import X.C1866710yZG;
import X.C555440Ljf;
import X.C817760Vvn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS6S0110000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.common.utils.UExKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActiveFilterPopupModel;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class NotMeetCreatePublicGroupConditionsDialog extends BaseBottomDialogFragment {
    public static final C05IB Companion = new Object() { // from class: X.05IB
    };
    public GroupActiveFilterPopupModel checkInfo;
    public View closeImg;
    public LinearLayout conditionContainer;
    public DuxTextView desTv;
    public int floatModel;
    public boolean isSkipChecked;
    public DuxTextView mConfirmBtn;
    public Function0<Unit> openPublicGroupPageAction;
    public DuxTextView seeActiveBtn;
    public View skipCheckbox;
    public View skipContainer;
    public DuxTextView skipContent;
    public DuxTextView titleTv;

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bba;
    }

    private final void enlargeCheckBoxClickArea() {
        final View view;
        View view2 = this.skipCheckbox;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skipCheckbox");
            view2 = null;
        }
        Object parent = view2.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05RF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    View view3 = this.a.skipCheckbox;
                    View view4 = null;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("skipCheckbox");
                        view3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view3, rect);
                    int iLIZIZ = UExKt.LIZIZ(28);
                    rect.left -= iLIZIZ;
                    rect.top -= iLIZIZ;
                    rect.right += iLIZIZ;
                    rect.bottom += iLIZIZ;
                    View view5 = this.a.skipCheckbox;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("skipCheckbox");
                    } else {
                        view4 = view5;
                    }
                    view.setTouchDelegate(new TouchDelegate(rect, view4));
                }
            });
        }
    }

    private final void initConditionContainer(List<C03U3> list) {
        String strLIZJ;
        if (list != null) {
            for (C03U3 c03u3 : list) {
                LinearLayout linearLayout = this.conditionContainer;
                ViewGroup viewGroup = null;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("conditionContainer");
                    linearLayout = null;
                }
                LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.bottomMargin = UExKt.LIZIZ(14);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                if (TiktokSkinHelper.isNightMode()) {
                    strLIZJ = c03u3.LIZIZ();
                } else {
                    strLIZJ = c03u3.LIZJ();
                }
                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(linearLayout2.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new LinearLayout.LayoutParams(UExKt.LIZIZ(30), UExKt.LIZIZ(30)));
                C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
                c555440Ljf.LIZ("NotMeetCreatePublicGroupConditionsDialog initConditionContainer");
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = strLIZJ;
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER_INSIDE;
                Drawable drawableLIZLLL = C817760Vvn.LIZLLL(R.drawable.__res_0x7f082839);
                FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                frescoLoadParams2.LJJIIZ = drawableLIZLLL;
                ImFrescoHelper.loadFresco(frescoLoadParams2);
                Context context = linearLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxTextView duxTextView = new DuxTextView(context, null, 0);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.leftMargin = UExKt.LIZIZ(12);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
                duxTextView.setText(c03u3.LIZ());
                duxTextView.setTextSize(1, 16.0f);
                duxTextView.setTypeface(null, 1);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getResources(), R.color.__res_0x7f060ea4));
                linearLayout2.addView(simpleDraweeView);
                linearLayout2.addView(duxTextView);
                LinearLayout linearLayout3 = this.conditionContainer;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("conditionContainer");
                } else {
                    viewGroup = linearLayout3;
                }
                viewGroup.addView(linearLayout2);
            }
        }
    }

    public final void updateConfirmBtnStatus(boolean z) {
        boolean z2;
        String strLJFF;
        int i;
        int i2;
        DuxTextView duxTextView = this.mConfirmBtn;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            duxTextView = null;
        }
        Resources resources = duxTextView.getContext().getResources();
        DuxTextView duxTextView3 = this.mConfirmBtn;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            duxTextView3 = null;
        }
        if (z && !this.isSkipChecked) {
            z2 = false;
        } else {
            z2 = true;
        }
        duxTextView3.setEnabled(z2);
        DuxTextView duxTextView4 = this.mConfirmBtn;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            duxTextView4 = null;
        }
        if (z) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113db6);
        } else {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114284);
        }
        duxTextView4.setText(strLJFF);
        DuxTextView duxTextView5 = this.mConfirmBtn;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            duxTextView5 = null;
        }
        DuxTextView duxTextView6 = this.mConfirmBtn;
        if (duxTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            duxTextView6 = null;
        }
        if (duxTextView6.isEnabled()) {
            i = R.drawable.__res_0x7f080a73;
        } else {
            i = R.drawable.im_bg_bginput_radius_8;
        }
        duxTextView5.setBackground(resources.getDrawable(i));
        DuxTextView duxTextView7 = this.mConfirmBtn;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            duxTextView7 = null;
        }
        DuxTextView duxTextView8 = this.mConfirmBtn;
        if (duxTextView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            duxTextView8 = null;
        }
        if (duxTextView8.isEnabled()) {
            i2 = R.color.ConstTextInverse;
        } else {
            i2 = R.color.__res_0x7f060187;
        }
        duxTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
        DuxTextView duxTextView9 = this.mConfirmBtn;
        if (duxTextView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
        } else {
            duxTextView2 = duxTextView9;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS6S0110000_2(this, z, 19));
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        GroupActiveFilterPopupModel groupActiveFilterPopupModel;
        int i;
        String strLIZLLL;
        String strLIZJ;
        List<C03U3> listLIZ;
        int iIntValue;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sav);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.closeImg = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sa3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.titleTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.say);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.desTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.saw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.conditionContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sa1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.skipContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sa0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.skipCheckbox = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sa2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.skipContent = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.saz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.seeActiveBtn = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sax);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.mConfirmBtn = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        Bundle arguments = getArguments();
        if (arguments != null) {
            groupActiveFilterPopupModel = (GroupActiveFilterPopupModel) arguments.getParcelable("key_info");
        } else {
            groupActiveFilterPopupModel = null;
        }
        if (!(groupActiveFilterPopupModel instanceof GroupActiveFilterPopupModel)) {
            groupActiveFilterPopupModel = null;
        }
        this.checkInfo = groupActiveFilterPopupModel;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("float_mode", 0);
        } else {
            i = 0;
        }
        this.floatModel = i;
        if (this.checkInfo == null) {
            dismissAllowingStateLoss();
        }
        View view = this.closeImg;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeImg");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2573));
        DuxTextView duxTextView = this.titleTv;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            duxTextView = null;
        }
        GroupActiveFilterPopupModel groupActiveFilterPopupModel2 = this.checkInfo;
        if (groupActiveFilterPopupModel2 != null) {
            strLIZLLL = groupActiveFilterPopupModel2.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        duxTextView.setText(strLIZLLL);
        DuxTextView duxTextView2 = this.desTv;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("desTv");
            duxTextView2 = null;
        }
        GroupActiveFilterPopupModel groupActiveFilterPopupModel3 = this.checkInfo;
        if (groupActiveFilterPopupModel3 != null) {
            strLIZJ = groupActiveFilterPopupModel3.LIZJ();
        } else {
            strLIZJ = null;
        }
        duxTextView2.setText(strLIZJ);
        GroupActiveFilterPopupModel groupActiveFilterPopupModel4 = this.checkInfo;
        if (groupActiveFilterPopupModel4 != null) {
            listLIZ = groupActiveFilterPopupModel4.LIZ();
        } else {
            listLIZ = null;
        }
        initConditionContainer(listLIZ);
        GroupActiveFilterPopupModel groupActiveFilterPopupModel5 = this.checkInfo;
        if (groupActiveFilterPopupModel5 != null && (numLIZIZ2 = groupActiveFilterPopupModel5.LIZIZ()) != null) {
            iIntValue = numLIZIZ2.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            View view2 = this.skipContainer;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("skipContainer");
                view2 = null;
            }
            view2.setVisibility(0);
            DuxTextView duxTextView3 = this.skipContent;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("skipContent");
                duxTextView3 = null;
            }
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114aea);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            Object[] objArr = new Object[1];
            GroupActiveFilterPopupModel groupActiveFilterPopupModel6 = this.checkInfo;
            if (groupActiveFilterPopupModel6 != null) {
                numLIZIZ = groupActiveFilterPopupModel6.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            objArr[0] = numLIZIZ;
            String str = String.format(strLJFF, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            duxTextView3.setText(str);
            View view3 = this.skipCheckbox;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("skipCheckbox");
                view3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 2575));
            updateConfirmBtnStatus(true);
        } else {
            updateConfirmBtnStatus(false);
            View view4 = this.skipContainer;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("skipContainer");
                view4 = null;
            }
            view4.setVisibility(8);
        }
        DuxTextView duxTextView4 = this.seeActiveBtn;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seeActiveBtn");
            duxTextView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new ACListenerS40S0100000_2(this, 2574));
        enlargeCheckBoxClickArea();
        mobEvent("show", null);
    }

    public final void mobEvent(String str, String str2) {
        String str3;
        Integer numLIZIZ;
        HashMap map = new HashMap();
        map.put("popup_type", "under_group_active_limit");
        map.put("action_type", str);
        GroupActiveFilterPopupModel groupActiveFilterPopupModel = this.checkInfo;
        if (groupActiveFilterPopupModel != null && (numLIZIZ = groupActiveFilterPopupModel.LIZIZ()) != null && numLIZIZ.intValue() > 0) {
            if (this.isSkipChecked) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
        } else {
            str3 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map.put("is_exempt", str3);
        if (str2 != null) {
            map.put("button_name", str2);
        }
        C1866710yZG.LJFF("group_create_popup", map);
    }
}
