package com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter;

import X.AbstractC870630Xys;
import X.C2038707ry;
import X.C861210Xjg;
import X.C861230Xji;
import X.C861500Xk9;
import X.C865660Xqr;
import X.C884870Ygk;
import X.InterfaceC1220540hl3;
import X.InterfaceC860390XiM;
import X.InterfaceC861590XkI;
import X.InterfaceC864550Xp4;
import X.ViewOnTouchListenerC1210960hVb;
import X.ViewTreeObserverOnGlobalLayoutListenerC865670Xqs;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS159S0100000_21;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.discover.absettings.SearchTitleTagsReportSettings;
import com.ss.android.ugc.aweme.discover.absettings.scope.SearchMixTitleWrapOptExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.ParagraphDisplayPresenter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class ParagraphDisplayPresenter<S> extends AbstractC870630Xys<S, C865660Xqr> {
    public final AObjectS159S0100000_21 d;
    public final Lazy e;
    public final String f;
    public ViewTreeObserverOnGlobalLayoutListenerC865670Xqs g;

    public final MaxLinesEllipsizeEndTextView V() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MaxLinesEllipsizeEndTextView) value;
    }

    public final void W() {
        QLiveData<C861230Xji> qLiveData;
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null && (qLiveData = c861500Xk9.a) != null) {
            qLiveData.postValue(new C861230Xji(V().getMisLongDesc(), V()));
        }
    }

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C861210Xjg> qLiveData;
        super.onUnBind();
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null && (qLiveData = c861500Xk9.j) != null) {
            qLiveData.removeObserver(this.d);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tv_desc).getViewTreeObserver(), this.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParagraphDisplayPresenter(InterfaceC864550Xp4<S, C865660Xqr> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = new AObjectS159S0100000_21(this, BalanceExecutionNormalLow.ID);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4((ParagraphDisplayPresenter) this, 178));
        this.f = LiveAudienceAvatarConfig.DEFAULT;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0Xqs, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
    @Override // X.AbstractC870630Xys
    public final void T(C865660Xqr c865660Xqr) {
        CharSequence charSequence;
        QLiveData<C861210Xjg> qLiveData;
        String str;
        String str2;
        String str3;
        final C865660Xqr moduleModel = c865660Xqr;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextViewV = V();
        CharSequence charSequence2 = moduleModel.c;
        int length = charSequence2.length() - 1;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) " \n\r\t", charSequence2.charAt(i), false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) " \n\r\t", charSequence2.charAt(i + 1), false, 2, (Object) null)) {
                if (Intrinsics.areEqual(moduleModel.a, this.f)) {
                    Map<String, String> map = moduleModel.p;
                    if (map != null) {
                        str = map.get("search_id");
                    } else {
                        str = null;
                    }
                    Map<String, String> map2 = moduleModel.p;
                    if (map2 != null) {
                        str2 = map2.get("enter_from");
                    } else {
                        str2 = null;
                    }
                    Map<String, String> map3 = moduleModel.p;
                    if (map3 != null) {
                        str3 = map3.get("group_id");
                    } else {
                        str3 = null;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("searchId", str).put("enterFrom", str2).put("gid", str3);
                        SearchTools.LJJII("search_general_title_area_spaces", null, null, 0, 0, jSONObject, 30);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.com7.paragraph.pre.ParagraphDisplayPresenter", "initParagraphStyle", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            } else {
                i++;
            }
        }
        SpannableString spannableString = new SpannableString(new Regex("[\\n\\r\\t]+").replace(charSequence2, AFLambdaS364S0000000_11.get$arr$(74)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TypefaceSpan((String) null), 0, spannableString.length(), 33);
        boolean z = SearchMixTitleWrapOptExperiment.LIZJ;
        if (z && Intrinsics.areEqual(moduleModel.a, this.f)) {
            X(moduleModel, !Intrinsics.areEqual(charSequence2.toString(), spannableString.toString()));
            charSequence = spannableString;
        } else {
            charSequence = charSequence2;
            if (!z && Intrinsics.areEqual(moduleModel.a, this.f)) {
                X(moduleModel, !Intrinsics.areEqual(charSequence.toString(), spannableString.toString()));
            }
        }
        final MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tv_desc);
        if (maxLinesEllipsizeEndTextView != null) {
            maxLinesEllipsizeEndTextView.setForceAddMore(moduleModel.j);
            maxLinesEllipsizeEndTextView.setOptLineBreak(moduleModel.i);
            maxLinesEllipsizeEndTextView.setTextViewWidth(moduleModel.h);
            maxLinesEllipsizeEndTextView.LJJIIJZLJL(3);
            maxLinesEllipsizeEndTextView.setLineHeight(moduleModel.q);
            maxLinesEllipsizeEndTextView.setMaxLines(moduleModel.g);
            maxLinesEllipsizeEndTextView.setTextSize(moduleModel.r);
            maxLinesEllipsizeEndTextView.setText(charSequence);
            maxLinesEllipsizeEndTextView.setSpanStyle(0);
            maxLinesEllipsizeEndTextView.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(maxLinesEllipsizeEndTextView.getContext().getResources(), moduleModel.f2466t));
            maxLinesEllipsizeEndTextView.setSpanSize(moduleModel.s);
            maxLinesEllipsizeEndTextView.setOnSpanClickListener(new InterfaceC1220540hl3(this) { // from class: X.0Xmw
                public final /* synthetic */ ParagraphDisplayPresenter<Object> LIZ;

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC1220540hl3
                public final void onClick(View view, TextExtraStruct textExtraStruct) {
                    QLiveData<C863190Xms> qLiveData2;
                    ParagraphDisplayPresenter<Object> paragraphDisplayPresenter = this.LIZ;
                    if (textExtraStruct != null) {
                        C861500Xk9 c861500Xk9 = (C861500Xk9) paragraphDisplayPresenter.getQContext().vmOfManager(C861500Xk9.class);
                        if (c861500Xk9 != null && (qLiveData2 = c861500Xk9.c) != null) {
                            qLiveData2.postValue(new C863190Xms(view, textExtraStruct, paragraphDisplayPresenter.getQContext().getUiManager().rootView()));
                            return;
                        }
                        return;
                    }
                    paragraphDisplayPresenter.getClass();
                }
            });
            List<TextExtraStruct> list = moduleModel.e;
            if (list != null && !list.isEmpty()) {
                if (moduleModel.k) {
                    List<TextExtraStruct> list2 = moduleModel.e;
                    InterfaceC861590XkI interfaceC861590XkI = moduleModel.f;
                    maxLinesEllipsizeEndTextView.j = false;
                    maxLinesEllipsizeEndTextView.LJJIFFI(list2, interfaceC861590XkI);
                } else {
                    maxLinesEllipsizeEndTextView.LJJIFFI(moduleModel.e, moduleModel.f);
                }
            }
            InterfaceC860390XiM interfaceC860390XiM = moduleModel.d;
            if (interfaceC860390XiM != null) {
                interfaceC860390XiM.LIZ(getQContext(), maxLinesEllipsizeEndTextView);
            }
            maxLinesEllipsizeEndTextView.setMovementMethod(moduleModel.n);
            maxLinesEllipsizeEndTextView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(maxLinesEllipsizeEndTextView.getContext().getResources(), R.color.SDQuaternary));
            maxLinesEllipsizeEndTextView.setEndText(moduleModel.l);
            maxLinesEllipsizeEndTextView.setEndImageSpan(moduleModel.f2465m);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJIILL(maxLinesEllipsizeEndTextViewV, CommentColorMode.MODE_DARK, moduleModel.u);
        }
        if (Intrinsics.areEqual(moduleModel.a, this.f)) {
            Intrinsics.checkNotNull(maxLinesEllipsizeEndTextView);
            final int i2 = moduleModel.g;
            final boolean z2 = !Intrinsics.areEqual(charSequence2.toString(), charSequence.toString());
            ?? r11 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Xqs
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Pair pair;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(maxLinesEllipsizeEndTextView.getViewTreeObserver(), this);
                    ParagraphDisplayPresenter<Object> paragraphDisplayPresenter = this;
                    MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView2 = maxLinesEllipsizeEndTextView;
                    int i3 = i2;
                    paragraphDisplayPresenter.getClass();
                    Layout layout = maxLinesEllipsizeEndTextView2.getLayout();
                    if (layout == null) {
                        pair = new Pair(Integer.valueOf(i3), Boolean.FALSE);
                    } else {
                        int lineCount = layout.getLineCount();
                        if (lineCount <= 2) {
                            pair = new Pair(Integer.valueOf(lineCount), Boolean.FALSE);
                        } else if (lineCount == 3) {
                            int lineCount2 = layout.getLineCount() - 1;
                            if (layout.getLineEnd(lineCount2) - layout.getLineStart(lineCount2) <= 3) {
                                pair = new Pair(2, Boolean.TRUE);
                            } else {
                                pair = new Pair(3, Boolean.FALSE);
                            }
                        } else if (lineCount == 4) {
                            int lineCount3 = layout.getLineCount() - 1;
                            if (layout.getLineEnd(lineCount3) - layout.getLineStart(lineCount3) <= 3) {
                                pair = new Pair(3, Boolean.TRUE);
                            } else {
                                pair = new Pair(4, Boolean.FALSE);
                            }
                        } else {
                            pair = new Pair(4, Boolean.TRUE);
                        }
                    }
                    boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
                    boolean z3 = true;
                    if (SearchMixTitleWrapOptExperiment.LIZLLL) {
                        if (zBooleanValue) {
                            maxLinesEllipsizeEndTextView.setMaxLines(((Number) pair.getFirst()).intValue());
                        }
                        ParagraphDisplayPresenter<Object> paragraphDisplayPresenter2 = this;
                        C865660Xqr c865660Xqr2 = moduleModel;
                        if (!z2 && !zBooleanValue) {
                            z3 = false;
                        }
                        paragraphDisplayPresenter2.X(c865660Xqr2, z3);
                        return;
                    }
                    if (SearchMixTitleWrapOptExperiment.LIZJ || !zBooleanValue) {
                        return;
                    }
                    this.X(moduleModel, true);
                }
            };
            this.g = r11;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(maxLinesEllipsizeEndTextView.getViewTreeObserver(), this.g);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(maxLinesEllipsizeEndTextView.getViewTreeObserver(), r11);
        } else {
            if (this.g != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(maxLinesEllipsizeEndTextView.getViewTreeObserver(), this.g);
            }
            maxLinesEllipsizeEndTextView.setMaxLines(moduleModel.g);
            X(moduleModel, !Intrinsics.areEqual(charSequence2.toString(), charSequence.toString()));
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextViewV2 = V();
        if (maxLinesEllipsizeEndTextViewV2.getEndText() != null) {
            maxLinesEllipsizeEndTextViewV2.setClickEndTextCallBack(new ALambdaS852S0100000_21(this, (ParagraphDisplayPresenter<Object>) 334));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(maxLinesEllipsizeEndTextViewV2, new ACListenerS40S0100000_2(this, 1852));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(maxLinesEllipsizeEndTextViewV2, new ViewOnTouchListenerC1210960hVb() { // from class: X.0Xqt
        });
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null && (qLiveData = c861500Xk9.j) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.d);
        }
    }

    public final void X(C865660Xqr c865660Xqr, boolean z) {
        String str;
        if (((Number) SearchTitleTagsReportSettings.LIZ.getValue()).intValue() == 1) {
            C884870Ygk c884870YgkLIZ = C2038707ry.LIZ(getQContext().getUiManager().getFragment());
            Map<String, String> map = c865660Xqr.p;
            String str2 = null;
            if (map != null) {
                str = map.get("search_id");
            } else {
                str = null;
            }
            Map<String, String> map2 = c865660Xqr.p;
            if (map2 != null) {
                str2 = map2.get("enter_from");
            }
            if (c884870YgkLIZ != null && str2 != null && str != null && z) {
                int i = c865660Xqr.b;
                if (i == 0) {
                    c884870YgkLIZ.Yk1(str2, str, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"key_strategy_top1_query_for_analysis", "key_strategy_top4_query_for_analysis"}));
                } else {
                    if (1 > i || i >= 4) {
                        return;
                    }
                    c884870YgkLIZ.Yk1(str2, str, CollectionsKt__CollectionsJVMKt.listOf("key_strategy_top4_query_for_analysis"));
                }
            }
        }
    }
}
