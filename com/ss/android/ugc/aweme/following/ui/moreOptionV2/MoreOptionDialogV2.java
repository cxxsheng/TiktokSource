package com.ss.android.ugc.aweme.following.ui.moreOptionV2;

import X.C10VT;
import X.C10Z8;
import X.C1220130hkO;
import X.C1273204rn;
import X.C1309104xa;
import X.C19256310Fa;
import X.C19453210wx;
import X.C19512111Fk;
import X.C2256591DDy;
import X.InterfaceC19299710Vs;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MoreOptionDialogV2 extends BottomSheetDialogFragment implements C10VT, InterfaceC2256481DDn {
    public static final C10Z8 Companion = new Object() { // from class: X.10Z8
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy mProfileMoreViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 333));
    public User mUser;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.C10VT
    public LifecycleOwner getLifeCycleOwner() {
        return this;
    }

    public boolean isFromShareCard() {
        return false;
    }

    @Override // X.C10VT
    public boolean isProfileCancelFollowDialogFragment() {
        return false;
    }

    @Override // X.C10VT
    public void onClickCallBack() {
        dismissAllowingStateLoss();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.C10VT
    public HashMap<String, String> getExtra() {
        return new HashMap<>();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final InterfaceC19299710Vs getMProfileMoreViewModel() {
        return (InterfaceC19299710Vs) this.mProfileMoreViewModel$delegate.getValue();
    }

    @Override // X.C10VT
    public String getEnterFrom() {
        String enterFrom = getMProfileMoreViewModel().getEnterFrom();
        if (enterFrom == null) {
            return "personal_homepage";
        }
        return enterFrom;
    }

    @Override // X.C10VT
    public FragmentActivity getWindowContext() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.C10VT
    public Fragment getWindowPartentFragment() {
        Fragment fragmentRequireParentFragment = requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
        return fragmentRequireParentFragment;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        return (BottomSheetDialog) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(new ALambdaS869S0100000_38(this, 334), new ALambdaS869S0100000_38(this, 335));
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void initView(View view) {
        List<String> list = C19256310Fa.LIZ;
        List<String> list2 = C19256310Fa.LIZIZ;
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        c19512111Fk.createProfileMoreRectItems(list, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c4__res_0x7f0a186e), this, this.mUser);
        c19512111Fk.createProfileMoreListItems(list2, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oyk), this, this.mUser);
        User user = this.mUser;
        if (user != null) {
            setRemarkNameAuxText(view, user);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cancel_btn), new ACListenerS40S0100000_2(this, 2241));
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (isAdded()) {
            return;
        }
        if (manager.isStateSaved()) {
            CrashlyticsWrapper.log("more_option_dialog_v2 activity state saved");
        } else {
            super.show(manager, str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mUser = getMProfileMoreViewModel().getUser();
        getMProfileMoreViewModel().lR().observe(this, new C1309104xa(new ALambdaS511S0200000_38(this, view, 52)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tryShow(LifecycleOwner owner, View anchorView) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        boolean z = owner instanceof FragmentActivity;
        if (z) {
            C1220130hkO.LIZJ((Activity) owner, anchorView);
        }
        if (owner instanceof Fragment) {
            supportFragmentManager = ((Fragment) owner).getChildFragmentManager();
        } else if (!z) {
            return;
        } else {
            supportFragmentManager = ((FragmentActivity) owner).getSupportFragmentManager();
        }
        if (supportFragmentManager != null) {
            show(supportFragmentManager, "more_option_dialog_v2");
        }
    }

    private final void setRemarkNameAuxText(View view, User user) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyo)).setText(UserNameUtils.LIZIZ(user, ""));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f113a78));
        sb.append(C19453210wx.LIZIZ(user));
        String strRelease = StringBuilderCache.release(sb);
        if (TextUtils.isEmpty(UserNameUtils.LIZLLL(user))) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyq)).setText(strRelease);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp).setVisibility(8);
            return;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp)).setText(getString(R.string.__res_0x7f11322c, user.getNickname()));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyq);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("  |  ");
        sb2.append(strRelease);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f062425)), 2, 3, 33);
        textView.setText(spannableString);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp).setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aad, viewGroup, false);
    }
}
