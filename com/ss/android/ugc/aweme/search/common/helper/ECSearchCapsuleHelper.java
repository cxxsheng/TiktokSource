package com.ss.android.ugc.aweme.search.common.helper;

import X.C06UG;
import X.C0Z8X;
import X.C1164670gIw;
import X.C1174620gYz;
import X.C1195900h7J;
import X.C1209850hTo;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.helper.SearchSpanLinkMovementMethod;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchCapsuleHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, C1174620gYz c1174620gYz, final SearchResultParam searchResultParam, final ECSearchViewModel eCSearchViewModel, final C06UG c06ug, final ECSearchParam eCSearchParam, int i, int i2) {
        double d;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        int i3;
        int i4 = 0;
        if (context != null && searchResultParam != null && c1174620gYz != null) {
            try {
                final DmtEditText editView = c1174620gYz.getEditView();
                if (editView != null && searchResultParam.getKeywordList().size() != 1 && searchResultParam.getKeywordList().size() > 1) {
                    c1174620gYz.setFlagText(true);
                    editView.clearFocus();
                    editView.setCursorVisible(false);
                    SearchTool.LIZ(new ALambdaS857S0100000_26(editView, 803));
                    Editable text = editView.getText();
                    if (text != null) {
                        text.clearSpans();
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (SearchNewDesignEraAB.INSTANCE.enable()) {
                        d = 100.0d;
                    } else {
                        d = 6.0d;
                    }
                    float fDp2px = UnitUtils.dp2px(d);
                    int textSize = ((int) editView.getTextSize()) + (((int) editView.getLineSpacingExtra()) * 2);
                    if (i == 1) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061826);
                    } else if (i2 != 1) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = -1;
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061825);
                    }
                    List<String> keywordList = searchResultParam.getKeywordList();
                    Intrinsics.checkNotNullExpressionValue(keywordList, "getKeywordList(...)");
                    int length = 0;
                    int i5 = 0;
                    for (String str : keywordList) {
                        if (str != null && str.length() != 0) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(Integer.valueOf(UnitUtils.dp2px(12.0d)));
                            arrayList.add(Integer.valueOf(UnitUtils.dp2px(16.0d)));
                            int iDp2px = UnitUtils.dp2px(164.0d);
                            TextPaint paint = editView.getPaint();
                            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                            String strLIZJ = C1209850hTo.LIZJ(str, iDp2px, arrayList, paint);
                            if (i != 1 && (C0Z8X.LIZ(context) || i2 == 1)) {
                                i3 = R.drawable.__res_0x7f0854b8;
                            } else {
                                i3 = R.drawable.__res_0x7f0854b7;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strLIZJ);
                            sb.append(' ');
                            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                            spannableStringBuilder.append((CharSequence) "\u200b");
                            spannableStringBuilder.setSpan(new C1195900h7J(context, new C1164670gIw(i5, UnitUtils.dp2px(24.0d), textSize, i3, UnitUtils.dp2px(12.0d), UnitUtils.dp2px(12.0d), fDp2px, UnitUtils.dp2px(16.0d), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor)), length, strLIZJ.length() + length, 33);
                            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0gMg
                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public final void updateDrawState(TextPaint ds) {
                                    Intrinsics.checkNotNullParameter(ds, "ds");
                                    ds.setColor(0);
                                    ds.setUnderlineText(false);
                                }

                                @Override // android.text.style.ClickableSpan
                                public final void onClick(View widget) {
                                    SearchResultParam searchResultParam2;
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    Editable text2 = editView.getText();
                                    if (text2 != null) {
                                        SearchResultParam searchResultParam3 = searchResultParam;
                                        ECSearchViewModel eCSearchViewModel2 = eCSearchViewModel;
                                        ECSearchParam eCSearchParam2 = eCSearchParam;
                                        C06UG c06ug2 = c06ug;
                                        int spanStart = text2.getSpanStart(this);
                                        int spanEnd = text2.getSpanEnd(this);
                                        text2.removeSpan(this);
                                        Object[] spans = text2.getSpans(spanStart - 1, spanEnd + 1, C1195900h7J.class);
                                        Intrinsics.checkNotNull(spans);
                                        C1195900h7J c1195900h7J = (C1195900h7J) ArraysKt___ArraysKt.firstOrNull(spans);
                                        if (c1195900h7J != null) {
                                            if (c1195900h7J.b.LIZ == searchResultParam3.getKeywordList().size() - 1) {
                                                if (eCSearchParam2 != null && (searchResultParam2 = eCSearchParam2.getSearchResultParam()) != null) {
                                                    searchResultParam2.setSearchFrom("search_words_delete");
                                                }
                                                if (c06ug2 != null) {
                                                    c06ug2.back(true);
                                                    return;
                                                }
                                                return;
                                            }
                                            text2.removeSpan(c1195900h7J);
                                            searchResultParam3.getKeywordList().remove(c1195900h7J.b.LIZ);
                                        }
                                        SearchResultParam searchResultParamCopy = searchResultParam3.copy();
                                        StringBuilder sb2 = new StringBuilder();
                                        List<String> keywordList2 = searchResultParam3.getKeywordList();
                                        Intrinsics.checkNotNullExpressionValue(keywordList2, "getKeywordList(...)");
                                        int i6 = 0;
                                        for (Object obj : keywordList2) {
                                            int i7 = i6 + 1;
                                            if (i6 < 0) {
                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                            }
                                            String str2 = (String) obj;
                                            if (i6 != 0) {
                                                sb2.append(" ");
                                            }
                                            sb2.append(str2);
                                            i6 = i7;
                                        }
                                        searchResultParamCopy.setKeyword(sb2.toString());
                                        searchResultParamCopy.setSearchFrom("search_words_delete");
                                        if (eCSearchViewModel2 != null) {
                                            eCSearchViewModel2.al1(searchResultParamCopy);
                                        }
                                    }
                                }
                            }, length + 1, strLIZJ.length() + length + 1, 33);
                            length += strLIZJ.length() + 2;
                            i5++;
                        }
                        i4 = 0;
                    }
                    editView.setText(spannableStringBuilder);
                    editView.setHighlightColor(i4);
                    editView.setMovementMethod(SearchSpanLinkMovementMethod.LIZJ.getValue());
                    editView.setSelection(spannableStringBuilder.length());
                    return true;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.h.ecs71", "hcap4te", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ECSearchCapsuleHelper exception :");
                sb2.append(th);
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
                return false;
            }
        }
        return false;
    }
}
