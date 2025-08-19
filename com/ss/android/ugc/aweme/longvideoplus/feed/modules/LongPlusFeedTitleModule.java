package com.ss.android.ugc.aweme.longvideoplus.feed.modules;

import X.C098H;
import X.C1690990tzq;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.EpisodeTitle;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class LongPlusFeedTitleModule extends QUIModule {
    public final C098H a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPlusFeedTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.098H] */
    public LongPlusFeedTitleModule() {
        super(R.id._4ep_res_0x7f0ac566);
        this.a = new QPresenter() { // from class: X.098H
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                VideoItemParams videoItemParams;
                TextView textView;
                TextView textView2;
                String str;
                boolean z;
                String str2;
                Pair pair;
                EpisodeInfoStructNew episodeInfoStructNew;
                EpisodeTitle episodeTitle;
                String str3;
                EpisodeInfoStructNew episodeInfoStructNew2;
                EpisodeTitle episodeTitle2;
                LVideoBriefStruct lVideoBriefStruct;
                String strLJII;
                String strValueOf;
                int i;
                int i2;
                String string;
                String strRelease;
                LVideoBriefStruct lVideoBriefStruct2;
                AlbumInfoStruct albumInfoStruct;
                AlbumInfoStruct albumInfoStruct2;
                AlbumInfoStruct albumInfoStruct3;
                String string2;
                Integer num;
                AlbumInfoStruct albumInfoStruct4;
                EpisodeInfoStructNew episodeInfoStructNew3;
                EpisodeInfoStructNew episodeInfoStructNew4;
                String strRelease2;
                AlbumInfoStruct albumInfoStruct5;
                LVideoBriefStruct lVideoBriefStruct3;
                AlbumInfoStruct albumInfoStruct6;
                AlbumInfoStruct albumInfoStruct7;
                EpisodeInfoStructNew episodeInfoStructNew5;
                EpisodeTitle episodeTitle3;
                String str4;
                EpisodeInfoStructNew episodeInfoStructNew6;
                EpisodeTitle episodeTitle4;
                if (qModel == null || !(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (textView = (TextView) getQuery().find(R.id.p5m).viewNullable()) == null || (textView2 = (TextView) getQuery().find(R.id.p5n).viewNullable()) == null) {
                    return;
                }
                View viewViewNullable = getQuery().find(R.id.p5l).viewNullable();
                LVideoBriefStruct lVideoBriefStruct4 = videoItemParams.getAweme().lvideoBrief;
                if (lVideoBriefStruct4 != null && (episodeInfoStructNew6 = lVideoBriefStruct4.episodeInfo) != null && (episodeTitle4 = episodeInfoStructNew6.titleInfo) != null) {
                    str = episodeTitle4.coverTitleLeft;
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                String str5 = "";
                if (z && ((lVideoBriefStruct = videoItemParams.getAweme().lvideoBrief) == null || (episodeInfoStructNew5 = lVideoBriefStruct.episodeInfo) == null || (episodeTitle3 = episodeInfoStructNew5.titleInfo) == null || (str4 = episodeTitle3.coverTitleRight) == null || str4.length() == 0)) {
                    LVideoBriefStruct lVideoBriefStruct5 = videoItemParams.getAweme().lvideoBrief;
                    if (lVideoBriefStruct5 == null || (albumInfoStruct7 = lVideoBriefStruct5.albumInfo) == null || (strLJII = albumInfoStruct7.albumType) == null) {
                        strLJII = "";
                    }
                    if (strLJII.length() == 0 && ((lVideoBriefStruct3 = videoItemParams.getAweme().lvideoBrief) == null || (albumInfoStruct6 = lVideoBriefStruct3.albumInfo) == null || (strLJII = C1695730u7U.LJII(albumInfoStruct6)) == null)) {
                        strLJII = "";
                    }
                    StringExtKt.isNotNullOrEmpty(strLJII);
                    LVideoBriefStruct lVideoBriefStruct6 = videoItemParams.getAweme().lvideoBrief;
                    if (lVideoBriefStruct6 == null || (albumInfoStruct5 = lVideoBriefStruct6.albumInfo) == null || (strValueOf = albumInfoStruct5.title) == null) {
                        strValueOf = "";
                    }
                    if (StringExtKt.isNotNullOrEmpty(strValueOf)) {
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, "《", 0, false, 6, (Object) null);
                        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, "》", 0, false, 6, (Object) null) + 1;
                        if (iIndexOf$default >= 0 && iIndexOf$default < iIndexOf$default2 && iIndexOf$default2 <= strValueOf.length()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((char) 12298);
                            String strSubstring = strValueOf.substring(iIndexOf$default + 1, iIndexOf$default2 - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            strRelease2 = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append((char) 12298);
                            sb2.append(strValueOf);
                            strRelease2 = StringBuilderCache.release(sb2);
                        }
                        strValueOf = String.valueOf(strRelease2);
                    }
                    LVideoBriefStruct lVideoBriefStruct7 = videoItemParams.getAweme().lvideoBrief;
                    if (lVideoBriefStruct7 != null && (episodeInfoStructNew4 = lVideoBriefStruct7.episodeInfo) != null) {
                        i = episodeInfoStructNew4.rank;
                    } else {
                        i = 0;
                    }
                    LVideoBriefStruct lVideoBriefStruct8 = videoItemParams.getAweme().lvideoBrief;
                    if (lVideoBriefStruct8 != null && (episodeInfoStructNew3 = lVideoBriefStruct8.episodeInfo) != null) {
                        i2 = (int) episodeInfoStructNew3.episodeType;
                    } else {
                        i2 = 0;
                    }
                    LVideoBriefStruct lVideoBriefStruct9 = videoItemParams.getAweme().lvideoBrief;
                    if (lVideoBriefStruct9 == null || (albumInfoStruct4 = lVideoBriefStruct9.albumInfo) == null || (string = albumInfoStruct4.languageInfo) == null) {
                        string = "";
                    }
                    if (i2 == 2) {
                        string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1154ed);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else {
                        if (i <= 0) {
                            strRelease = "";
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append((char) 31532);
                            sb3.append(i);
                            LVideoBriefStruct lVideoBriefStruct10 = videoItemParams.getAweme().lvideoBrief;
                            if (lVideoBriefStruct10 != null) {
                                albumInfoStruct3 = lVideoBriefStruct10.albumInfo;
                            } else {
                                albumInfoStruct3 = null;
                            }
                            if (albumInfoStruct3 != null) {
                                List<Integer> list = albumInfoStruct3.typeList;
                                if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && num.intValue() == 4) {
                                    string2 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1154ec);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                }
                                sb3.append(string2);
                                strRelease = StringBuilderCache.release(sb3);
                            } else {
                                Intrinsics.checkNotNullExpressionValue(UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1154eb), "getString(...)");
                            }
                            string2 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1154eb);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            sb3.append(string2);
                            strRelease = StringBuilderCache.release(sb3);
                        }
                        LVideoBriefStruct lVideoBriefStruct11 = videoItemParams.getAweme().lvideoBrief;
                        if (((lVideoBriefStruct11 == null || (albumInfoStruct2 = lVideoBriefStruct11.albumInfo) == null || albumInfoStruct2.seqsCount <= 1 || (str5 = strRelease) != null) && str5.length() != 0) || !StringExtKt.isNotNullOrEmpty(string)) {
                            if (i <= 1 && ((lVideoBriefStruct2 = videoItemParams.getAweme().lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct2.albumInfo) == null || albumInfoStruct.seqsCount <= 1)) {
                                string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1154ee);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            } else if (str5 != null && str5.length() != 0) {
                                string = str5;
                            } else {
                                string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1154ee);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                        }
                    }
                    pair = TuplesKt.to(strLJII.concat(strValueOf), "》" + string);
                } else {
                    LVideoBriefStruct lVideoBriefStruct12 = videoItemParams.getAweme().lvideoBrief;
                    if (lVideoBriefStruct12 == null || (episodeInfoStructNew2 = lVideoBriefStruct12.episodeInfo) == null || (episodeTitle2 = episodeInfoStructNew2.titleInfo) == null || (str2 = episodeTitle2.coverTitleLeft) == null) {
                        str2 = "";
                    }
                    LVideoBriefStruct lVideoBriefStruct13 = videoItemParams.getAweme().lvideoBrief;
                    if (lVideoBriefStruct13 != null && (episodeInfoStructNew = lVideoBriefStruct13.episodeInfo) != null && (episodeTitle = episodeInfoStructNew.titleInfo) != null && (str3 = episodeTitle.coverTitleRight) != null) {
                        str5 = str3;
                    }
                    pair = TuplesKt.to(str2, str5);
                }
                textView.setText((CharSequence) pair.getFirst());
                textView2.setText((CharSequence) pair.getSecond());
                Float fLIZJ = C1080410e72.LIZJ(15.0f, 15.0f, 17.0f, 19.0f);
                if (fLIZJ != null) {
                    textView.setTextSize(1, fLIZJ.floatValue());
                    Float fLIZJ2 = C1080410e72.LIZJ(14.0f, 14.0f, 15.0f, 16.0f);
                    Intrinsics.checkNotNull(fLIZJ2);
                    textView2.setTextSize(1, fLIZJ2.floatValue());
                }
                if (viewViewNullable != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS18S0200000_4(this, videoItemParams, ReportExperiment.MASK_REPORT));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if ((qModel instanceof VideoItemParams) && !C1690990tzq.LIZ(((VideoItemParams) qModel).getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d22e9, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
