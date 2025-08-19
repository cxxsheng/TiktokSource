package com.ss.android.ugc.aweme.base.module.videoabstract;

import X.C0G0D;
import X.C501060Je9;
import X.C871440Y0l;
import X.C871480Y0p;
import X.InterfaceC871450Y0m;
import android.text.SpannableStringBuilder;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.Prefix;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes15.dex */
public final class SearchVideoAbstractSummaryDelegate implements InterfaceC871450Y0m {
    public final FragmentActivity LIZ;

    @Override // X.InterfaceC871450Y0m
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC871450Y0m
    public final C501060Je9 LIZLLL() {
        return new C501060Je9(new ALambdaS958S0100000_21(this, 1));
    }

    @Override // X.InterfaceC871450Y0m
    public final void LIZ(SearchCardParams searchCardParams) {
        LJI(searchCardParams, true);
    }

    public SearchVideoAbstractSummaryDelegate(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.LIZ = qContext.activity();
    }

    @Override // X.InterfaceC871450Y0m
    public final String LIZJ(SearchCardParams searchCardParams) {
        Aweme aweme;
        VideoAbstract videoAbstract;
        Prefix prefix;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (videoAbstract = aweme.videoAbstract) != null && (prefix = videoAbstract.getPrefix()) != null) {
            return prefix.getIconUrl();
        }
        return null;
    }

    @Override // X.InterfaceC871450Y0m
    public final C871480Y0p LJ(SearchCardParams searchCardParams, Function0<? extends IPlayerManager> playerProvider) {
        String text;
        Aweme aweme;
        VideoAbstract videoAbstract;
        Prefix prefix;
        Intrinsics.checkNotNullParameter(playerProvider, "playerProvider");
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || (videoAbstract = aweme.videoAbstract) == null || (prefix = videoAbstract.getPrefix()) == null || (text = prefix.getText()) == null) {
            text = "提炼";
        }
        return new C871480Y0p(R.color.TextPrimary, text, null);
    }

    public static void LJI(SearchCardParams searchCardParams, boolean z) {
        ItemMobParam itemMobParamLIZJ;
        String str;
        String str2;
        String str3;
        String aid;
        Integer numValueOf;
        String aid2;
        String str4;
        String str5;
        Aweme aweme;
        Aweme aweme2;
        String str6 = null;
        if (searchCardParams != null) {
            itemMobParamLIZJ = searchCardParams.LIZJ();
        } else {
            itemMobParamLIZJ = null;
        }
        if (z) {
            str = "abstract_show";
        } else {
            str = "abstract_click";
        }
        VideoAbstractMobEvent videoAbstractMobEvent = new VideoAbstractMobEvent(str);
        if (itemMobParamLIZJ != null) {
            str2 = itemMobParamLIZJ.LJIIL;
        } else {
            str2 = null;
        }
        videoAbstractMobEvent.LJIL(str2);
        if (itemMobParamLIZJ != null) {
            str3 = itemMobParamLIZJ.LJFF;
        } else {
            str3 = null;
        }
        videoAbstractMobEvent.searchKeyword(str3);
        if (searchCardParams != null && (aweme2 = searchCardParams.f8617m) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        videoAbstractMobEvent.LJJ(aid);
        if (itemMobParamLIZJ != null) {
            numValueOf = Integer.valueOf(itemMobParamLIZJ.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        videoAbstractMobEvent.rank(numValueOf);
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        videoAbstractMobEvent.groupId(aid2);
        if (itemMobParamLIZJ != null) {
            str4 = itemMobParamLIZJ.LJII;
        } else {
            str4 = null;
        }
        videoAbstractMobEvent.enterFrom(str4);
        VideoAbstractMobEvent videoAbstractMobEvent2 = videoAbstractMobEvent;
        if (itemMobParamLIZJ != null) {
            str5 = itemMobParamLIZJ.LJIILJJIL;
        } else {
            str5 = null;
        }
        videoAbstractMobEvent2.imprId(str5);
        if (itemMobParamLIZJ != null) {
            str6 = itemMobParamLIZJ.LJIILJJIL;
        }
        videoAbstractMobEvent2.appendCustomParams("request_id", str6);
        videoAbstractMobEvent2.post();
    }

    @Override // X.InterfaceC871450Y0m
    public final C871440Y0l LJFF(SearchCardParams searchCardParams, Function0<? extends IPlayerManager> playerProvider) {
        Aweme aweme;
        VideoAbstract videoAbstract;
        VideoAbstract videoAbstract2;
        String contentText;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(playerProvider, "playerProvider");
        List<VideoAbstractSections> sections = null;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (aweme != null && (videoAbstract2 = aweme.videoAbstract) != null && (contentText = videoAbstract2.getContentText()) != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(contentText, "\n", " ", false, 4, (Object) null)) != null && strReplace$default.length() != 0) {
            spannableStringBuilder2.append((CharSequence) strReplace$default);
            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
        } else if (spannableStringBuilder2.length() > 0) {
            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
        }
        if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
            sections = videoAbstract.getSections();
        }
        for (VideoAbstractSections videoAbstractSections : C0G0D.LIZ(sections)) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            if (StringUtilsKt.isNonNullOrEmpty(videoAbstractSections.getTitle())) {
                spannableStringBuilder3.append((CharSequence) videoAbstractSections.getTitle());
            }
            String contentText2 = videoAbstractSections.getContentText();
            if (contentText2 != null && contentText2.length() != 0) {
                if (spannableStringBuilder3.length() > 0) {
                    spannableStringBuilder3.append((CharSequence) "，");
                }
                spannableStringBuilder3.append((CharSequence) contentText2);
            }
            if (spannableStringBuilder3.length() != 0) {
                int length = spannableStringBuilder3.length();
                for (int i = 0; i < length; i++) {
                    if (spannableStringBuilder3.charAt(i) == '\n') {
                        spannableStringBuilder3.replace(i, i + 1, (CharSequence) " ");
                    }
                }
                spannableStringBuilder.append((CharSequence) spannableStringBuilder3);
            }
        }
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new C871440Y0l(string);
    }
}
