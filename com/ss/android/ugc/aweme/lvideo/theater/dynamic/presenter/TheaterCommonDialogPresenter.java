package com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter;

import X.C1311704y0;
import X.C1697090u9g;
import X.C2227308hI;
import X.C410370FwG;
import Y.ACListenerS2S2300000_2;
import Y.ACListenerS5S2200000_2;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.TheaterGuidBarConfig;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TheaterCommonDialogPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public final TheaterDataVM LLJJL() {
        return (TheaterDataVM) this.c.getValue();
    }

    public final TheaterDynamicDataVM LLJL() {
        return (TheaterDynamicDataVM) this.b.getValue();
    }

    public final boolean LLJLIL() {
        Boolean boolValueOf;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        EntTheaterResp entTheaterResp;
        TheaterGuidBarConfig guideBarConfig;
        TheaterDataVM theaterDataVMLLJJL = LLJJL();
        Boolean boolValueOf2 = null;
        if (theaterDataVMLLJJL != null && (entTheaterResp = theaterDataVMLLJJL.k) != null && (guideBarConfig = entTheaterResp.getGuideBarConfig()) != null) {
            boolValueOf = Boolean.valueOf(!C410370FwG.LIZ(((SharedPrefHelper) this.a.getValue()).LJIIIIZZ(guideBarConfig.getDialogName(), SetsKt__SetsKt.emptySet())));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        TheaterDynamicDataVM theaterDynamicDataVMLLJL = LLJL();
        if (theaterDynamicDataVMLLJL != null && theaterDynamicDataVMLLJL.k != null) {
            try {
                TheaterDynamicDataVM theaterDynamicDataVMLLJL2 = LLJL();
                if (theaterDynamicDataVMLLJL2 != null && (jSONObject = theaterDynamicDataVMLLJL2.k) != null && (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "guide_bar_config")) != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                if (((TheaterGuidBarConfig) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, TheaterGuidBarConfig.class)) != null) {
                    boolValueOf2 = Boolean.valueOf(!C410370FwG.LIZ(((SharedPrefHelper) this.a.getValue()).LJIIIIZZ(r1.getDialogName(), SetsKt__SetsKt.emptySet())));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.dy.pre.the19", "hasho7dibe", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterCommonDialogPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(609));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragment, 525));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragment, 524));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragment, 526));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<PageState> mutableLiveData;
        MutableLiveData<PageState> mutableLiveData2;
        TheaterDataVM theaterDataVMLLJJL = LLJJL();
        if (theaterDataVMLLJJL != null && (mutableLiveData2 = theaterDataVMLLJJL.h) != null) {
            mutableLiveData2.observe(getQContext().lifecycleOwner(), new C1311704y0(new ALambdaS888S0100000_4(this, 550)));
        }
        TheaterDynamicDataVM theaterDynamicDataVMLLJL = LLJL();
        if (theaterDynamicDataVMLLJL != null && (mutableLiveData = theaterDynamicDataVMLLJL.h) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C1311704y0(new ALambdaS888S0100000_4(this, 551)));
        }
    }

    public static void LLJLILLLLZIIL(String str, String str2, String str3) {
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", "lvideo");
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("previous_page", str2);
        pairArr[2] = TuplesKt.to("button_type", str3);
        C1697090u9g.LJIILJJIL(str, "novice_guide_popup_click", MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11, types: [T, com.bytedance.dux.panel.DuxBasicPanel] */
    public final void LLJLLL(String str, String str2, TheaterGuidBarConfig theaterGuidBarConfig) {
        String str3 = str2;
        if (!LLJLIL() && theaterGuidBarConfig != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(getQContext().context(), 0);
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(getQContext().context(), DuxInfoPanelSingleBtnActionView.Style.SECONDARY);
            ACListenerS2S2300000_2 aCListenerS2S2300000_2 = new ACListenerS2S2300000_2(theaterGuidBarConfig, str, str3, this, objectRef, 3);
            duxInfoPanelSingleBtnActionView.setBtnText(String.valueOf(theaterGuidBarConfig.getButtonText()));
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(aCListenerS2S2300000_2);
            duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
            ImageView topBannerView = duxInfoPanelView.getTopBannerView();
            ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = -1;
                Context context = duxInfoPanelView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                marginLayoutParams.height = DuxUnitExtensionKt.LIZJ(context) / 2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBannerView, marginLayoutParams);
                ImageView topBannerView2 = duxInfoPanelView.getTopBannerView();
                topBannerView2.getLayoutParams().width = -1;
                ViewGroup.LayoutParams layoutParams2 = topBannerView2.getLayoutParams();
                Context context2 = topBannerView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams2.height = DuxUnitExtensionKt.LIZJ(context2) / 2;
                topBannerView2.setBackground(topBannerView2.getContext().getDrawable(R.drawable.__res_0x7f0844a4));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(theaterGuidBarConfig.getBackground()));
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.intoImageView(topBannerView2);
                lightenImageRequestBuilderLoad.callerId("TheaterCommonDialogPresenter");
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0844a4);
                ScaleType scaleType = ScaleType.CENTER_CROP;
                lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f0844a4;
                lightenImageRequestBuilderLoad.LJIJJLI = scaleType;
                lightenImageRequestBuilderLoad.display();
                if (!TextUtils.isEmpty(theaterGuidBarConfig.getTitle())) {
                    duxInfoPanelView.setTitle(String.valueOf(theaterGuidBarConfig.getTitle()));
                }
                if (!TextUtils.isEmpty(theaterGuidBarConfig.getSubTitle())) {
                    duxInfoPanelView.setDesc(String.valueOf(theaterGuidBarConfig.getSubTitle()));
                }
                builder.content(duxInfoPanelView);
                builder.allowHeaderFloating(true);
                ACListenerS5S2200000_2 aCListenerS5S2200000_2 = new ACListenerS5S2200000_2(this, str, str3, objectRef, 1);
                builder.getClass();
                builder.LJJIIZ = aCListenerS5S2200000_2;
                BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(getQContext().context(), null, null, false, false, 30, null);
                basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS5S2200000_2(this, str, str3, objectRef, 2));
                builder.header(basicPanelDefaultHeader);
                objectRef.element = builder.build();
                FragmentManager fragmentManager = getFragment().getFragmentManager();
                if (fragmentManager != null) {
                    ((DialogFragment) objectRef.element).show(fragmentManager, "TheaterCommonDialogPresenter");
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("enter_from", "lvideo");
                    String curUserId = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    pairArr[1] = TuplesKt.to("previous_page", str3);
                    C1697090u9g.LJIILJJIL(str, "novice_guide_popup_show", MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
                    SharedPreferences.Editor editorEdit = ((SharedPrefHelper) this.a.getValue()).LIZ.edit();
                    Set<String> setLJIIIIZZ = ((SharedPrefHelper) this.a.getValue()).LJIIIIZZ(theaterGuidBarConfig.getDialogName(), new LinkedHashSet());
                    if (AccountProxyService.userService().isLogin()) {
                        curUserId = AccountProxyService.userService().getCurUserId();
                    }
                    setLJIIIIZZ.add(curUserId);
                    editorEdit.putStringSet(theaterGuidBarConfig.getDialogName(), setLJIIIIZZ).commit();
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }
}
