package com.ss.android.ugc.aweme.discover.ui;

import X.C1162650gFg;
import X.C1163020gGH;
import X.C1163530gH6;
import X.C1163880gHf;
import X.C1164410gIW;
import X.C1164630gIs;
import X.C1166390gLi;
import X.C1166810gMO;
import X.C1170560gSR;
import X.C1175810gau;
import X.C1214150hak;
import X.C880720Ya3;
import X.C938603ev;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.absettings.LifeSearch7PageRestoreBackButtonEnabled;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.partshow.widget.ShowState;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.GroupBuySearchResultPageBackToSugExp;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchResultPoiLifeMallFragment extends SearchResultFragment {
    public final Lazy K4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 157));
    public final Lazy L4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 158));
    public final Lazy M4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 159));
    public final Lazy N4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 156));
    public final Lazy O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, BalanceExecutionNormalLow.ID));

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchResultPoiLifeMallFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchResultPoiLifeMallFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void registerBtm() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void GX() {
        C1163020gGH c1163020gGH = GroupBuySearchResultPageBackToSugExp.LIZ;
        if (!GroupBuySearchResultPageBackToSugExp.LIZ(cX())) {
            super.GX();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void EW() {
        if (bY(this.f.getText().toString())) {
            vW(false);
        } else {
            super.EW();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final Map<String, Object> JW() {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((Fragment) NW());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createReportParams("a1128.b7968.c0.d0", pageFinderVia);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void eW() {
        super.eW();
        if (((Boolean) this.M4.getValue()).booleanValue()) {
            this.f.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0gGU
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (!NoDoubleClickUtils.isDoubleClick(textView) && i == 3) {
                        String strVV = BaseDiscoveryAndSearchFragment.VV(this.a.f.getText().toString());
                        this.a.oW(strVV, true);
                        this.a.AV("click_search_button");
                        C1163880gHf.LIZIZ(strVV, "normal_search", null, null);
                        FragmentActivity fragmentActivityRequireActivity = this.a.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                        C1163880gHf.LIZ(fragmentActivityRequireActivity);
                    }
                    return true;
                }
            });
            this.l.setVisibility(8);
            C1214150hak.LJII(this.d, (int) C938603ev.LIZ(16));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String TV(C1166810gMO c1166810gMO) {
        return C1164410gIW.LIZ(c1166810gMO, UV());
    }

    /* loaded from: classes45.dex */
    public static final class HintSpan extends StyleSpan {
        public final int a;
        public final Integer b;

        @Override // android.text.style.StyleSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            super.updateDrawState(textPaint);
            textPaint.setColor(this.a);
            Integer num = this.b;
            if (num != null) {
                textPaint.setAlpha(num.intValue());
            }
        }

        public HintSpan(int i, Integer num) {
            super(0);
            this.a = i;
            this.b = num;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void KW(SearchResultParam param) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(param, "param");
        if (((Boolean) this.M4.getValue()).booleanValue() && !TextUtils.isEmpty(param.getKeyword())) {
            this.f.setText(param.getKeyword());
            nW(3);
        } else {
            super.KW(param);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void PX(EditText it) {
        String keyword;
        Intrinsics.checkNotNullParameter(it, "it");
        C1163020gGH c1163020gGH = GroupBuySearchResultPageBackToSugExp.LIZ;
        if (GroupBuySearchResultPageBackToSugExp.LIZ(cX())) {
            SearchResultParam searchResultParamLJJ = LJJ();
            if (searchResultParamLJJ != null) {
                keyword = searchResultParamLJJ.getKeyword();
            } else {
                keyword = null;
            }
            it.setText(keyword);
            return;
        }
        super.PX(it);
    }

    public final boolean bY(String str) {
        C1164630gIs c1164630gIs;
        if (((Boolean) this.L4.getValue()).booleanValue() || !((Boolean) this.K4.getValue()).booleanValue() || !Intrinsics.areEqual(str, this.N4.getValue()) || (c1164630gIs = (C1164630gIs) this.O4.getValue()) == null || c1164630gIs.d) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final boolean handleTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (bY(this.f.getText().toString())) {
            this.f.setText("");
            C1164630gIs c1164630gIs = (C1164630gIs) this.O4.getValue();
            if (c1164630gIs != null) {
                c1164630gIs.d = true;
            }
        }
        return super.handleTouchEvent(event);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, X.InterfaceC1163280gGh
    public final void openVoiceSearch(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (((Boolean) this.M4.getValue()).booleanValue()) {
            ViewGroup viewGroup = this.f9497Y;
            if (viewGroup != null) {
                viewGroup.clearFocus();
            }
            C1163880gHf.LIZIZ(param.getKeyword(), "voice_input_middle_page", null, null);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C1163880gHf.LIZ(fragmentActivityRequireActivity);
            return;
        }
        super.openVoiceSearch(param);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final boolean eX(String str) {
        C1163020gGH c1163020gGH = GroupBuySearchResultPageBackToSugExp.LIZ;
        if (GroupBuySearchResultPageBackToSugExp.LIZ(cX())) {
            if (!this.k4 && !C1162650gFg.LIZ(getActivity()).b) {
                if (Intrinsics.areEqual(str, "normal_search") || Intrinsics.areEqual(str, "search_sug") || Intrinsics.areEqual(this.P3, "normal_search") || Intrinsics.areEqual(this.P3, "search_sug")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return super.eX(str);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final boolean kX(SearchResultParam searchResultParam) {
        String keyword;
        Context context;
        EditText editText;
        String keyword2;
        if (searchResultParam != null) {
            keyword = searchResultParam.getKeyword();
        } else {
            keyword = null;
        }
        if (!bY(keyword) || searchResultParam == null || (context = getContext()) == null || (editText = this.f) == null || (keyword2 = searchResultParam.getKeyword()) == null) {
            return false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(searchResultParam.getKeyword());
        spannableStringBuilder.setSpan(new HintSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198), 153), 0, keyword2.length(), 33);
        editText.setText(spannableStringBuilder);
        vW(false);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void xV(View view) {
        Context context;
        super.xV(view);
        if (!LifeSearch7PageRestoreBackButtonEnabled.LIZ() && C1170560gSR.LIZ(getContext()) && (context = getContext()) != null) {
            Integer value = this.A.yl1().getValue();
            if (value != null && value.intValue() != 0) {
                if (value.intValue() == 1 || value.intValue() == 2) {
                    this.f9480m.setImageDrawable(C1166390gLi.LIZIZ(R.drawable.__res_0x7f0829f6, 0, context));
                    return;
                }
                return;
            }
            this.f9480m.setImageDrawable(C1166390gLi.LIZIZ(R.drawable.__res_0x7f08305b, 0, context));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void YV(Long l, String str) {
        if (bY(str)) {
            Context context = getContext();
            if (context != null) {
                DuxToast.showText(context, this.K);
                return;
            }
            return;
        }
        super.YV(l, str);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!LifeSearch7PageRestoreBackButtonEnabled.LIZ() && C1170560gSR.LIZ(getContext()) && (activity = getActivity()) != null) {
            this.A.yl1().observe(activity, new AObjectS164S0100000_26((Object) this, 44));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final boolean hX(boolean z, boolean z2) {
        ShowState showStateInvoke;
        Function0<Unit> function0;
        Function0<? extends ShowState> function02;
        Function0<Unit> function03;
        Function0<? extends ShowState> function04;
        if (C1170560gSR.LIZ(getContext())) {
            C1163530gH6 c1163530gH6LIZ = C880720Ya3.LIZ(getActivity());
            ShowState showStateInvoke2 = null;
            if (c1163530gH6LIZ != null && (function04 = c1163530gH6LIZ.g) != null) {
                showStateInvoke = function04.invoke();
            } else {
                showStateInvoke = null;
            }
            if (showStateInvoke == ShowState.STATE_FULL) {
                C1175810gau c1175810gauVW = VW();
                if (c1175810gauVW != null) {
                    c1175810gauVW.LJJJJI();
                }
                if (c1163530gH6LIZ != null && (function03 = c1163530gH6LIZ.f) != null) {
                    function03.invoke();
                }
                return true;
            }
            if (c1163530gH6LIZ != null && (function02 = c1163530gH6LIZ.g) != null) {
                showStateInvoke2 = function02.invoke();
            }
            if (showStateInvoke2 == ShowState.STATE_PART) {
                if (c1163530gH6LIZ != null && (function0 = c1163530gH6LIZ.f) != null) {
                    function0.invoke();
                }
                return true;
            }
            return super.hX(z, z2);
        }
        return super.hX(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void sW(String str, SearchResultParam searchResultParam) {
        String json;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        if (searchResultParam != null) {
            String transEventExtra = searchResultParam.getTransEventExtra();
            if (str != null && str.length() != 0) {
                new JsonObject();
                try {
                    JsonElement jsonElement = new JsonParser().parse(str);
                    if (!(jsonElement instanceof JsonObject) || (jsonObject = (JsonObject) jsonElement) == null) {
                        jsonObject = new JsonObject();
                    }
                    if (transEventExtra != null && transEventExtra.length() != 0) {
                        JsonElement jsonElement2 = new JsonParser().parse(transEventExtra);
                        if (!(jsonElement2 instanceof JsonObject) || (jsonObject2 = (JsonObject) jsonElement2) == null) {
                            jsonObject2 = new JsonObject();
                        }
                    } else {
                        jsonObject2 = new JsonObject();
                    }
                    for (String str2 : jsonObject.keySet()) {
                        jsonObject2.add(str2, jsonObject.get(str2));
                    }
                    json = GsonUtil.getGson().toJson((JsonElement) jsonObject2);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchResultPoiLifeMallFragment", "ghinwotra5", "java/lang/Exception", ProfileManager.VERSION);
                    if (transEventExtra == null) {
                    }
                }
            } else {
                if (transEventExtra == null) {
                    transEventExtra = "";
                }
                json = transEventExtra;
            }
            searchResultParam.setTransEventExtra(json);
        }
    }
}
