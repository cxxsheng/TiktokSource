package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.module;

import X.AbstractC1230380i0v;
import X.C1230580i1F;
import X.C1230600i1H;
import X.C1230620i1J;
import X.C819040Vxr;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewVideoPlayer;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.ClickDescFeedLayerMaskScrollPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.ClickDescFeedLayerReturnBtnPresenter;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes13.dex */
public final class ClickDescFeedLayerMaskRootModule extends FeedEntryModule {
    public final FloatViewVideoPlayer b;

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "layer_mask_root";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ClickDescFeedLayerMaskRootModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 0;
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.LAYER_MASK_ROOT;
    }

    public ClickDescFeedLayerMaskRootModule() {
        this(-1, "", null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ClickDescLayerMaskPopViewAnchorModuleGroup(0));
        arrayList.add(new ClickDescFeedLayerMaskBarGroupModule(0));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        final Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            if (!ClickDescLayerMaskRelatedCommendExp.LIZIZ()) {
                qGroupPresenter.add(new C1230580i1F(fragment));
            }
            if (ClickDescLayerMaskRelatedCommendExp.LIZIZ()) {
                qGroupPresenter.add(new C1230620i1J(fragment));
            }
            qGroupPresenter.add(new C1230600i1H(fragment));
            qGroupPresenter.add(new AbstractC1230380i0v(fragment) { // from class: X.08df
                public static final /* synthetic */ int r = 0;
                public final ILargeFontModeService q;

                @Override // X.AbstractC1230380i0v, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
                public final QModel LJJIIJZLJL(QModel qModel) {
                    return qModel;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    this.q = LargeFontModeService.LIZ();
                }

                @Override // X.AbstractC1230380i0v
                public final void LJJIL(QModel qModel) {
                    User author;
                    TextView textView = (TextView) getQuery().LJIIJ(R.id._32s_res_0x7f0ac2e5).LJJIJL();
                    if (textView != null) {
                        Aweme aweme = this.h;
                        if (aweme != null && (author = aweme.getAuthor()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('@');
                            sb.append(UserNameUtils.LIZIZ(author, ""));
                            textView.setText(StringBuilderCache.release(sb));
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 272));
                    }
                }

                @Override // X.AbstractC1230380i0v
                public final void LJJIJL(View view, QModel qModel) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }
            });
            qGroupPresenter.add(new AbstractC1230380i0v(fragment) { // from class: X.0Vxh
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    new DisplayMetrics();
                }

                @Override // X.AbstractC1230380i0v
                public final void LJJIL(QModel qModel) {
                    C1025120cfr c1025120cfr;
                    String desc;
                    int iMax;
                    int iDp2px;
                    int iRoundToInt;
                    VideoItemParams videoItemParamsLJJIJIIJIL = LJJIJIIJIL();
                    if (videoItemParamsLJJIJIIJIL != null && (c1025120cfr = videoItemParamsLJJIJIIJIL.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
                        final C1229530hzY c1229530hzY = (C1229530hzY) ViewModelProviders.of(c1025120cfr).get(C1229530hzY.class);
                        CharSequence value = c1229530hzY.c.getValue();
                        if (value != null) {
                            SpannableString spannableString = new SpannableString(value);
                            Aweme aweme = LJJIJIIJIL().getAweme();
                            if (aweme == null || (desc = aweme.getDesc()) == null) {
                                desc = "";
                            }
                            if (C1699130uCy.LJJIII(LJJIJIIJIL().getAweme())) {
                                for (int i = 0; i < spannableString.length(); i++) {
                                    char cCharAt = spannableString.charAt(i);
                                    if (i >= 3) {
                                        break;
                                    }
                                    Character orNull = StringsKt___StringsKt.getOrNull(desc, i);
                                    if (orNull == null || cCharAt != orNull.charValue()) {
                                        int i2 = i + 1;
                                        if (i2 <= desc.length()) {
                                            String strSubstring = desc.substring(0, i2);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                            iMax = Math.max(0, StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, strSubstring, 0, false, 6, (Object) null));
                                        }
                                    }
                                }
                                iMax = 0;
                            } else {
                                iMax = 0;
                            }
                            Object[] spans = spannableString.getSpans(0, spannableString.length(), C1220550hl4.class);
                            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                            C1220550hl4[] c1220550hl4Arr = (C1220550hl4[]) spans;
                            InterfaceC1220540hl3 interfaceC1220540hl3 = new InterfaceC1220540hl3() { // from class: X.0Vxm
                                @Override // X.InterfaceC1220540hl3
                                public final void onClick(View view, TextExtraStruct textExtraStruct) {
                                    FragmentActivity activity;
                                    Map linkedHashMap;
                                    C1025120cfr c1025120cfr2 = LJJIJIIJIL().feedItemFragment;
                                    if (c1025120cfr2 == null || (activity = c1025120cfr2.getActivity()) == null || textExtraStruct == null) {
                                        return;
                                    }
                                    Map<String, Object> value2 = c1229530hzY.f.getValue();
                                    if (value2 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(value2)) == null) {
                                        linkedHashMap = new LinkedHashMap();
                                    }
                                    linkedHashMap.put("click_from_toast", ProfileManager.VERSION);
                                    linkedHashMap.put("enter_method", "click_toast_at");
                                    Aweme aweme2 = LJJIJIIJIL().getAweme();
                                    if (aweme2 != null) {
                                        C21593119Vu.LIZ(LJJIJIIJIL(), aweme2, activity, textExtraStruct, linkedHashMap, null);
                                    }
                                }
                            };
                            spannableString.removeSpan(AbsoluteSizeSpan.class);
                            MentionTextView mentionTextView = (MentionTextView) getQuery().LJIIJ(R.id.content).LJJIJL();
                            if (mentionTextView != null) {
                                for (C1220550hl4 c1220550hl4 : c1220550hl4Arr) {
                                    int spanStart = spannableString.getSpanStart(c1220550hl4);
                                    int spanEnd = spannableString.getSpanEnd(c1220550hl4);
                                    spannableString.removeSpan(c1220550hl4);
                                    C1220550hl4 c1220550hl42 = new C1220550hl4(mentionTextView, interfaceC1220540hl3, c1220550hl4.c, c1220550hl4.d, null);
                                    TextView textView = (TextView) getQuery().LJIIJ(R.id.content).LJJIJL();
                                    if (textView != null) {
                                        iRoundToInt = MathKt__MathJVMKt.roundToInt(textView.getTextSize());
                                    } else {
                                        iRoundToInt = 0;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(iRoundToInt), spanStart, spanEnd, 33);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1220550hl42, spanStart, spanEnd, 33);
                                }
                            }
                            AppCompatTextView appCompatTextView = (AppCompatTextView) getQuery().LJIIJ(R.id.content).LJJIJL();
                            if (appCompatTextView != null) {
                                appCompatTextView.setText(spannableString);
                                appCompatTextView.setMovementMethod(C1210830hVO.LIZ());
                                float textSize = appCompatTextView.getTextSize() / MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                if (textSize > 1.0f) {
                                    iDp2px = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.dp2px(24) * textSize);
                                } else {
                                    iDp2px = DuxUnitExtensionKt.dp2px(24);
                                }
                                appCompatTextView.setLineHeight(iDp2px);
                            }
                            if (iMax != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onBind: descOffset: ");
                                sb.append(iMax);
                                CrashlyticsWrapper.logExcludePoorDevice("CDLMPVDescPresenter", StringBuilderCache.release(sb));
                            }
                        }
                    }
                }

                @Override // X.AbstractC1230380i0v
                public final void LJJIJL(View view, QModel qModel) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }
            });
            if (Intrinsics.areEqual(ClickDescLayerMaskRelatedCommendExp.LJIIIZ.getValue(), Boolean.TRUE)) {
                qGroupPresenter.add(new ClickDescFeedLayerReturnBtnPresenter(fragment));
            }
            qGroupPresenter.add(new ClickDescFeedLayerMaskScrollPresenter(fragment, this.b));
        }
        return qGroupPresenter;
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return C819040Vxr.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d080c, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickDescFeedLayerMaskRootModule(int i, String eventType, FloatViewVideoPlayer floatViewVideoPlayer) {
        super(i);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.b = floatViewVideoPlayer;
    }
}
