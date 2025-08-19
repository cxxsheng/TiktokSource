package com.ss.android.ugc.aweme.account.business.trusted;

import X.C0VD0;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.ui.theme.legou.LegouLoginNewStyleExp;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public class TrustedEnvLoginFragment extends BaseTrustedEnvLogicFragment {

    /* renamed from: Y, reason: collision with root package name */
    public Map<Integer, View> f8443Y = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public String getFragmentName() {
        return "TrustedEnvLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public int getLayout() {
        return R.layout.__res_0x7f0d0386;
    }

    @Override // com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/trusted/TrustedEnvLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TrustedEnvLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void _$_clearFindViewByIdCache() {
        this.f8443Y.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 347);
    }

    public C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id._08b_res_0x7f0ab0df, R.id._08d_res_0x7f0ab0e1, R.id.e88, R.id.p0_, R.id.p0__res_0x7f0a6a55);
    }

    @Override // com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment
    public final void initViews() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.LayoutParams layoutParams3;
        super.initViews();
        ViewGroup.LayoutParams layoutParams4 = null;
        if (!BV().LIZ()) {
            NV((TextView) _$_findCachedViewById(R.id._08d_res_0x7f0ab0e1), null);
        } else if (LegouLoginNewStyleExp.LIZ() && !((Boolean) this.V.getValue()).booleanValue()) {
            _$_findCachedViewById(R.id.e88).setVisibility(8);
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.p0_);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.p0__res_0x7f0a6a55);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            SmartImageView smartImageViewLIZIZ = BV().LIZIZ();
            if (smartImageViewLIZIZ != null && (layoutParams3 = smartImageViewLIZIZ.getLayoutParams()) != null) {
                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 370, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.p0_);
            if (view_$_findCachedViewById != null) {
                layoutParams = view_$_findCachedViewById.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._08b_res_0x7f0ab0df);
            if (view_$_findCachedViewById2 != null) {
                layoutParams2 = view_$_findCachedViewById2.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.avatar);
            if (view_$_findCachedViewById3 != null) {
                layoutParams4 = view_$_findCachedViewById3.getLayoutParams();
            }
            if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone((ConstraintLayout) _$_findCachedViewById(R.id._08f_res_0x7f0ab0e3));
            constraintSet.clear(R.id._08d_res_0x7f0ab0e1, 3);
            constraintSet.connect(R.id._08d_res_0x7f0ab0e1, 3, 0, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 173, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.applyTo((ConstraintLayout) _$_findCachedViewById(R.id._08f_res_0x7f0ab0e3));
        }
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id._43f_res_0x7f0ac94a);
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS885S0100000_1(this, 50));
    }

    @Override // com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public View _$_findCachedViewById(int i) {
        if (this.f8443Y == null) {
            this.f8443Y = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f8443Y.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f8443Y.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
