package com.ss.android.ugc.aweme.feed.mensa.behavior.transform;

import O.O;
import X.C19SD;
import X.C19SG;
import X.C21581319Rg;
import X.C21581819Rl;
import X.C547420LSf;
import X.InterfaceC21581719Rk;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ReplacementSpan;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.AdLabelRepeatOptSetting;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.desc.utils.SearchEntityTextExtraRepo;
import com.ss.android.ugc.aweme.feed.experiment.FeedDescInteractionUnifiedExperiment;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPhase;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.ChapterPrefixTransform;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.JxChapterLabelTransform;
import com.ss.android.ugc.aweme.feed.mensa.config.LineCountBrandHardAdAB;
import com.ss.android.ugc.aweme.feed.mensa.config.LineCountExemptionSoftAdAB;
import com.ss.android.ugc.aweme.feed.mensa.config.LineCountHardAdAB;
import com.ss.android.ugc.aweme.feed.mensa.config.MensaTailSpaceOpt;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaViewProperty;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedFormsDescTagBgColorOptimize;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.ab.JuggleCloudPileAb;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import com.ss.ugc.aweme.SeriesItemTitlePrefix;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.SharePostInfo;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS205S1100000_29;
import kotlin.jvm.internal.ALambdaS217S1100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import pl.droidsonroids.gif.GifDrawable;

/* loaded from: classes40.dex */
public final class MensaTransformFactory {
    public static final List<MensaTransformParent> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new MensaTransformParent[]{C19SD.b, new MensaTransformParent() { // from class: X.19RV
        public static final MensaTransformPriority c = MensaTransformPriority.DURATION;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return true;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            String eventType;
            TextView textView;
            InterfaceC1659530tB6 interfaceC1659530tB6;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            VideoItemParams videoItemParams = mContext.getMParams().LIZJ;
            IFeedViewHolder currentViewHolderP = null;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            try {
                VideoItemParams videoItemParams2 = mContext.getMParams().LIZJ;
                if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null) {
                    currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.beh.tra5.biz.tai2", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!C1682170tlc.LIZ(currentViewHolderP, aweme, eventType)) {
                mContext.getMParams().LJJ = false;
                return false;
            }
            String strLIZIZ = C037T.LIZIZ(aweme);
            if (strLIZIZ.length() == 0 || (textView = C19RT.LJFF(mContext).LJIIIZ) == null) {
                return false;
            }
            AsyncQuery query = mContext.getQuery();
            if (query != null) {
                query.LJJ(new ALambdaS205S1100000_29(textView, strLIZIZ, 4));
            }
            mContext.getMParams().LJJ = true;
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19RU
        public static final MensaTransformPriority c = MensaTransformPriority.DURATION;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            TextView textView;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            String strLIZIZ = C037T.LIZIZ(aweme);
            if (strLIZIZ.length() == 0 || (textView = C19RT.LJFF(mContext).LJIIL) == null) {
                return false;
            }
            AsyncQuery query = mContext.getQuery();
            if (query != null) {
                query.LJJ(new ALambdaS217S1100000_41(textView, strLIZIZ, 12));
            }
            mContext.getMParams().LJJI = true;
            return true;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            String eventType;
            Object objCreateFailure;
            InterfaceC1659530tB6 interfaceC1659530tB6;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            VideoItemParams videoItemParams = mContext.getMParams().LIZJ;
            Object obj = null;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            try {
                VideoItemParams videoItemParams2 = mContext.getMParams().LIZJ;
                if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null) {
                    objCreateFailure = interfaceC1659530tB6.getCurrentViewHolderP();
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.beh.tra5.biz.jx", "h", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            MensaCommonHelper.LIZ.getClass();
            if (!MensaCommonHelper.LJIILIIL((IFeedViewHolder) obj, aweme, eventType)) {
                mContext.getMParams().LJJI = false;
                return false;
            }
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19RR
        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return MensaTransformPhase.BEFORE_LAYOUT;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return MensaTransformPriority.COMMENT_SELF_PUBLISH_TEXT_EXTRA;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return C1066980dlN.LIZJ(aweme);
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            MatchResult matchResultFind$default = Regex.find$default(new Regex(C1066980dlN.LIZ(aweme)), mContext.getMParams().LJI, 0, 2, null);
            if (matchResultFind$default == null) {
                return false;
            }
            C1066980dlN.LIZIZ(aweme, mContext.getMParams().LJI, C19RT.LIZJ(mContext), R.color.white, matchResultFind$default.getValue(), C19RT.LJ(mContext));
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19RS
        public static final MensaTransformPriority c = MensaTransformPriority.TEXT_EXTRA;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        /* JADX WARN: Removed duplicated region for block: B:108:0x01ba  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x01bd  */
        /* JADX WARN: Removed duplicated region for block: B:124:0x022b  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x01c7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:141:0x00d0 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x011f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.util.List LJIIIIZZ(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r22) {
            /*
                Method dump skipped, instructions count: 591
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C19RS.LJIIIIZZ(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext):java.util.List");
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            boolean z;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            List<TextExtraStruct> textExtra = aweme.getTextExtra();
            if (textExtra != null && !textExtra.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            return !z;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) throws JSONException {
            Object objCreateFailure;
            Object objCreateFailure2;
            ScrollMentionTextView scrollMentionTextView;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            MensaParams mParams = mContext.getMParams();
            ScrollMentionTextView scrollMentionTextView2 = mParams.LIZIZ.LIZ;
            if (scrollMentionTextView2 == null) {
                return false;
            }
            SearchEntityTextExtraRepo.LIZ(aweme, C19RT.LJ(mContext));
            try {
                objCreateFailure = LJIIIIZZ(mContext);
                if (objCreateFailure == null) {
                    objCreateFailure = new ArrayList();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.beh.tra5.biz.tex18", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            List arrayList2 = (List) objCreateFailure;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            MensaCommonHelper.LIZ.getClass();
            MensaCommonHelper.LJIIIZ(mContext, scrollMentionTextView2, false);
            try {
                objCreateFailure2 = MentionTextView.LJJII(mParams.LJI, arrayList2, new C861070XjS(true), scrollMentionTextView2.getCustomSpanBuilder());
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.men1.beh.tra5.biz.tex18", "seteexliint1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            CharSequence charSequence = (CharSequence) objCreateFailure2;
            if (charSequence == null) {
                charSequence = mParams.LJI;
            }
            mContext.setSpannedDesc(this, charSequence);
            Aweme aweme2 = mContext.getMParams().LIZ;
            if (aweme2 != null && (scrollMentionTextView = mContext.getMParams().LIZIZ.LIZ) != null) {
                FragmentActivity fragmentActivityLIZJ = C19RT.LIZJ(mContext);
                synchronized (arrayList2) {
                    arrayList = new ArrayList(arrayList2);
                }
                Iterator it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                ArrayList arrayList3 = null;
                while (it.hasNext()) {
                    TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
                    if (textExtraStruct != null) {
                        if (textExtraStruct.getType() == 14 && (!TextUtils.isEmpty(textExtraStruct.getAwemeId()) || textExtraStruct.getSubtype() == 9)) {
                            DescCommonHelper descCommonHelper = DescCommonHelper.LIZ;
                            String string = mContext.getMParams().LJI.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            descCommonHelper.getClass();
                            if (StringUtilKt.isNotNullOrEmpty(string) && textExtraStruct.getStart() >= 0 && textExtraStruct.getEnd() >= 0 && textExtraStruct.getEnd() <= string.length() && textExtraStruct.getStart() < string.length() && textExtraStruct.getStart() < textExtraStruct.getEnd()) {
                                if (FeedFormsDescTagBgColorOptimize.LIZ() && textExtraStruct.getSubtype() == 9) {
                                    LJIIIZ(mContext, scrollMentionTextView, textExtraStruct.getStart(), textExtraStruct.getEnd(), new StyleSpan(1));
                                }
                                LJII(textExtraStruct, mContext, scrollMentionTextView);
                            }
                        }
                        if (textExtraStruct.getType() == 0 && (!TextUtils.isEmpty(textExtraStruct.getAwemeId()) || textExtraStruct.getSubtype() == 2 || textExtraStruct.getSubtype() == 5)) {
                            DescCommonHelper.LIZ.getClass();
                            if (DescCommonHelper.LJFF(aweme2, textExtraStruct)) {
                                LJII(textExtraStruct, mContext, scrollMentionTextView);
                            }
                        }
                        if (GifImageSpanUtilsKt.isLivingOfAtUser(textExtraStruct)) {
                            arrayList3 = new ArrayList();
                            Aweme aweme3 = mContext.getMParams().LIZ;
                            if (aweme3 != null) {
                                aweme3.liveAtStatusStart = 0;
                            }
                            Aweme awemeLIZIZ = C19RT.LIZIZ(mContext);
                            if (awemeLIZIZ != null) {
                                awemeLIZIZ.cantDrawLiveStatus = true;
                            }
                            if (TextUtils.isEmpty(textExtraStruct.getUserId())) {
                                CrashlyticsWrapper.log("gifSpanUtils", "userid is empty");
                            } else {
                                String userId = textExtraStruct.getUserId();
                                if (userId == null) {
                                    userId = "";
                                }
                                if (GifImageSpanUtilsKt.isUnLiveFromCache(userId)) {
                                    CrashlyticsWrapper.log("gifSpanUtils", "userid is not live from cache");
                                } else if (aweme2.getDesc() != null && textExtraStruct.getStart() >= 0 && textExtraStruct.getEnd() >= 0) {
                                    int end = textExtraStruct.getEnd();
                                    String desc = aweme2.getDesc();
                                    Intrinsics.checkNotNull(desc);
                                    if (end <= desc.length()) {
                                        int start = textExtraStruct.getStart();
                                        String desc2 = aweme2.getDesc();
                                        Intrinsics.checkNotNull(desc2);
                                        if (start < desc2.length() && textExtraStruct.getStart() < textExtraStruct.getEnd() && !TextUtils.isEmpty(textExtraStruct.getUserId()) && textExtraStruct.getType() == 0 && textExtraStruct.getSubtype() == 4) {
                                            C19U8 c19u8 = new C19U8(new GifDrawable(fragmentActivityLIZJ.getResources(), R.drawable.__res_0x7f0813b7), scrollMentionTextView, MathKt__MathJVMKt.roundToInt(UIUtils.getScreenWidth(fragmentActivityLIZJ) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + fragmentActivityLIZJ.getResources().getDimension(R.dimen.__res_0x7f070313))), TypedValue.applyDimension(1, 85, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), textExtraStruct, mContext.getDataCenter());
                                            LJIIIZ(mContext, scrollMentionTextView, textExtraStruct.getStart(), textExtraStruct.getEnd(), c19u8);
                                            arrayList3.add(new C21571919Nq(c19u8, textExtraStruct));
                                        }
                                    }
                                }
                            }
                            arrayList3.add(new C21571919Nq(null, textExtraStruct));
                        } else if (textExtraStruct.getType() == 20) {
                            ILongVideoPlusService.LIZ.getClass();
                            Drawable drawableLJIL = ILongVideoPlusService.Companion.LIZ().LJIL(fragmentActivityLIZJ);
                            textExtraStruct.setClickable(false);
                            LJIIIZ(mContext, scrollMentionTextView, textExtraStruct.getStart(), textExtraStruct.getEnd(), new CenterImageSpan(drawableLJIL));
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        TextExtraStruct gifExtraStruct = ((C21571919Nq) it2.next()).LIZJ;
                        Intrinsics.checkNotNullParameter(gifExtraStruct, "gifExtraStruct");
                        Aweme awemeLIZIZ2 = C19RT.LIZIZ(mContext);
                        if (awemeLIZIZ2 != null) {
                            GifImageSpanUtilsKt.liveVideoPointEvent(awemeLIZIZ2, gifExtraStruct, "show");
                            GifImageSpanUtilsKt.logLiveShow(awemeLIZIZ2, gifExtraStruct, C19RT.LJ(mContext));
                        }
                    }
                }
            }
            return true;
        }

        public final void LJII(TextExtraStruct textExtraStruct, MensaContext mensaContext, ScrollMentionTextView scrollMentionTextView) {
            int iRound;
            boolean z;
            int i;
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            float specialDipSize;
            float fDip2Px;
            FragmentActivity context = C19RT.LIZJ(mensaContext);
            if (scrollMentionTextView.getMeasuredWidth() > 0.0f) {
                iRound = scrollMentionTextView.getMeasuredWidth();
            } else {
                iRound = Math.round(UIUtils.getScreenWidth(context) - (UIUtils.dip2Px(context, 100.0f) + context.getResources().getDimension(R.dimen.__res_0x7f070313)));
            }
            float f = iRound;
            String strLJ = C19RT.LJ(mensaContext);
            if (FeedDescInteractionUnifiedExperiment.LIZIZ && (Intrinsics.areEqual(strLJ, "homepage_hot") || Intrinsics.areEqual(strLJ, "homepage_follow"))) {
                z = true;
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.transparent);
            } else {
                z = false;
                DescCommonHelper.LIZ.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(textExtraStruct, "textExtraStruct");
                int subtype = textExtraStruct.getSubtype();
                if (subtype != 2 && subtype != 5 && !FeedFormsDescTagBgColorOptimize.LIZ()) {
                    i = R.color.__res_0x7f06008e;
                } else {
                    i = R.color.__res_0x7f060078;
                }
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
            }
            C19U0 c19u0 = new C19U0(context, f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, textExtraStruct);
            if (z) {
                specialDipSize = 1.5f;
            } else {
                specialDipSize = 12.0f;
            }
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ != null) {
                specialDipSize = iLargeFontModeServiceLIZ.getSpecialDipSize(specialDipSize);
            }
            c19u0.g = UIUtils.dip2Px(context, specialDipSize);
            ILargeFontModeService iLargeFontModeServiceLIZ2 = LargeFontModeService.LIZ();
            float specialDipSize2 = 2.0f;
            if (iLargeFontModeServiceLIZ2 != null) {
                specialDipSize2 = iLargeFontModeServiceLIZ2.getSpecialDipSize(2.0f);
            }
            c19u0.h = UIUtils.dip2Px(context, specialDipSize2);
            DescCommonHelper.LIZ.getClass();
            if (DescCommonHelper.LIZLLL(false) != null) {
                fDip2Px = TypedValue.applyDimension(1, r0.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            } else {
                ILargeFontModeService iLargeFontModeServiceLIZ3 = LargeFontModeService.LIZ();
                float specialDipSize3 = 13.0f;
                if (iLargeFontModeServiceLIZ3 != null) {
                    specialDipSize3 = iLargeFontModeServiceLIZ3.getSpecialDipSize(13.0f);
                }
                fDip2Px = UIUtils.dip2Px(context, specialDipSize3);
            }
            if (z) {
                ILargeFontModeService iLargeFontModeServiceLIZ4 = LargeFontModeService.LIZ();
                float specialDipSize4 = 15.0f;
                if (iLargeFontModeServiceLIZ4 != null) {
                    specialDipSize4 = iLargeFontModeServiceLIZ4.getSpecialDipSize(15.0f);
                }
                fDip2Px = UIUtils.dip2Px(context, specialDipSize4);
            }
            c19u0.f = fDip2Px;
            if (z) {
                InterfaceC987230bgk interfaceC987230bgkLJFF = C21620319cc.LIZIZ.LJFF();
                if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_100) {
                    c19u0.f4508m = 14.0d;
                    c19u0.l = 2.0d;
                    c19u0.o = 12.0f;
                } else if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_115) {
                    c19u0.f4508m = 16.0d;
                    c19u0.l = 2.5d;
                    c19u0.o = 14.0f;
                } else if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_130) {
                    c19u0.f4508m = 18.0d;
                    c19u0.l = 3.0d;
                    c19u0.o = 16.0f;
                } else {
                    c19u0.f4508m = 14.0d;
                    c19u0.l = 2.0d;
                    c19u0.o = 12.0f;
                }
                c19u0.n = 0.0d;
            }
            C1241470iIo.LIZIZ(mensaContext, "drawDuetBgSpan, " + textExtraStruct.getStart() + ", " + textExtraStruct.getEnd(), false);
            LJIIIZ(mensaContext, scrollMentionTextView, textExtraStruct.getStart(), textExtraStruct.getEnd(), c19u0);
        }

        public final void LJIIIZ(MensaContext mensaContext, ScrollMentionTextView scrollMentionTextView, int i, int i2, Object obj) {
            Object obj2;
            Object obj3;
            MensaCommonHelper.LJIIIZ(mensaContext, scrollMentionTextView, false);
            Object obj4 = null;
            try {
                SpannableStringBuilder spannableStringBuilder = mensaContext.getMParams().LJI;
                if (spannableStringBuilder == null) {
                    obj3 = null;
                } else {
                    int length = spannableStringBuilder.length();
                    obj3 = spannableStringBuilder;
                    obj3 = spannableStringBuilder;
                    obj3 = spannableStringBuilder;
                    if (i <= length && i2 <= length && i <= i2) {
                        spannableStringBuilder.setSpan(obj, i, i2, 33);
                        obj3 = spannableStringBuilder;
                    }
                }
                Result.m1866constructorimpl(obj3);
                obj2 = obj3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.beh.tra5.biz.tex18", "seteexlisaf1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj2 = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(obj2)) {
                obj4 = obj2;
            }
            CharSequence charSequence = (CharSequence) obj4;
            if (charSequence == null) {
                charSequence = mensaContext.getMParams().LJI;
            }
            new StringBuilder();
            mensaContext.setSpannedDesc(O.C((String) this.a.getValue(), "_safe"), charSequence);
        }
    }, new MensaTransformParent() { // from class: X.19RL
        public static final MensaTransformPriority c = MensaTransformPriority.SHARE_STORY_DESC;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return C0TLJ.LIZ(aweme);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.CharSequence] */
        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            Object objCreateFailure;
            boolean z;
            boolean z2;
            float f;
            DisplayMetrics displayMetrics;
            int i;
            C1680000ti7 c1680000ti7;
            C1680000ti7 c1680000ti72;
            StringBuilder sb;
            String str;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
            if (scrollMentionTextViewLIZLLL == null) {
                return false;
            }
            SpannableStringBuilder spannableStringBuilder = mContext.getMParams().LJI;
            try {
                objCreateFailure = EmojiViewHelper.convertToEmojiSpan(scrollMentionTextViewLIZLLL.getContext(), spannableStringBuilder, scrollMentionTextViewLIZLLL.getLineHeight());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.beh.tra5.biz.ShareStoryTagTransform", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String str2 = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            ?? r5 = (CharSequence) objCreateFailure;
            String desc = aweme.getDesc();
            if (desc != null && desc.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (aweme.sharePostOriginComment != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            SharePostInfo sharePostInfo = aweme.sharePostInfo;
            if (sharePostInfo != null) {
                str2 = sharePostInfo.shareType;
            }
            boolean zAreEqual = Intrinsics.areEqual(str2, "live_room");
            String strRelease = "   转发";
            if (z) {
                if (z2) {
                    sb = StringBuilderCache.get();
                    sb.append("   转发");
                    str = "了评论";
                } else if (zAreEqual) {
                    sb = StringBuilderCache.get();
                    sb.append("   转发");
                    str = "了直播";
                } else {
                    sb = StringBuilderCache.get();
                    sb.append("   转发");
                    str = "了作品";
                }
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strRelease);
            Drawable drawable = ContextCompat.getDrawable(scrollMentionTextViewLIZLLL.getContext(), R.drawable.__res_0x7f08159a);
            if (drawable == null) {
                return false;
            }
            DescCommonHelper.LIZ.getClass();
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            C1679880thv c1679880thvLJI = c21620319cc.LIZJ().LJI();
            if (c1679880thvLJI != null && (c1680000ti72 = c1679880thvLJI.LJ) != null) {
                f = c1680000ti72.LIZIZ;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 20;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            drawable.setBounds(0, 0, iRoundToInt, iRoundToInt);
            spannableStringBuilder2.setSpan(new C2219308g0(drawable), 0, 2, 33);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(C555070Lj4.LIZ(R.color.__res_0x7f060095)), 0, strRelease.length(), 33);
            C1679880thv c1679880thvLJI2 = c21620319cc.LIZJ().LJI();
            if (c1679880thvLJI2 != null && (c1680000ti7 = c1679880thvLJI2.LJ) != null) {
                i = c1680000ti7.LIZ;
            } else {
                C1679930ti0 c1679930ti0LIZLLL = DescCommonHelper.LIZLLL(false);
                if (c1679930ti0LIZLLL != null) {
                    i = c1679930ti0LIZLLL.LIZIZ;
                } else {
                    i = 14;
                }
            }
            float fApplyDimension = TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            if (!z && StringsKt__StringsKt.trim(spannableStringBuilder).length() > 0) {
                spannableStringBuilder2.append((CharSequence) "  |  ");
                try {
                    spannableStringBuilder2.setSpan(new C2209308eO(fApplyDimension, C555070Lj4.LIZ(R.color.__res_0x7f060097)), strRelease.length() + 1, strRelease.length() + 2, 33);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.des2.ut.fee34", "sespasaf1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (r5 != 0) {
                spannableStringBuilder = r5;
            }
            mContext.setSpannedDesc(this, spannableStringBuilder2.append((CharSequence) spannableStringBuilder));
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19RH
        public static final MensaTransformPriority c = MensaTransformPriority.AD_TAIL_LINK;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return ((Boolean) mContext.getMParams().LJJJJJ.getValue()).booleanValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0070 A[PHI: r0
          0x0070: PHI (r0v47 X.0ti0) = (r0v46 X.0ti0), (r0v52 X.0ti0) binds: [B:16:0x0063, B:18:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00e5 A[PHI: r0
          0x00e5: PHI (r0v30 X.0ti0) = (r0v29 X.0ti0), (r0v40 X.0ti0) binds: [B:29:0x00b5, B:31:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0101 A[PHI: r0
          0x0101: PHI (r0v18 X.0ti0) = (r0v17 X.0ti0), (r0v24 X.0ti0) binds: [B:37:0x00f4, B:39:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r11, com.ss.android.ugc.aweme.feed.model.Aweme r12) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 301
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C19RH.LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
        }
    }, new MensaTransformParent() { // from class: X.19RD
        public static final MensaTransformPriority c = MensaTransformPriority.AD_FULL_TEXT_LABEL;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            if (!((Boolean) mContext.getMParams().LJJJJJ.getValue()).booleanValue() && ((Boolean) mContext.getMParams().LJJJJJL.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            int length;
            AwemeRawAd awemeRawAdLIZIZ;
            AwemeTextLabelModel label;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            MensaParams mParams = mContext.getMParams();
            SpannableStringBuilder spannableStringBuilderLIZ = mParams.LJI;
            if (((Boolean) AdLabelRepeatOptSetting.LIZ.getValue()).booleanValue()) {
                spannableStringBuilderLIZ = C19RG.LIZ(spannableStringBuilderLIZ, mParams.LIZIZ());
            }
            SpannableStringBuilder spannableStringBuilderAppend = FeedDescExternalKt.LJII(spannableStringBuilderLIZ, false).append((CharSequence) mParams.LIZIZ());
            C21538719Aw c21538719Aw = C21538719Aw.LIZ;
            int length2 = spannableStringBuilderLIZ.length();
            FragmentActivity context = C19RT.LIZJ(mContext);
            c21538719Aw.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            String strLJFF = C21538719Aw.LJFF(aweme);
            int length3 = strLJFF.length() + length2;
            if (spannableStringBuilderAppend != null && length2 >= 0 && spannableStringBuilderAppend.length() >= length3 && TextUtils.equals(spannableStringBuilderAppend.subSequence(length2, length3).toString(), C21538719Aw.LJFF(aweme)) && !SplashAdServices.LIZIZ().LIZ(aweme) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (label = awemeRawAdLIZIZ.getLabel()) != null) {
                Integer numLJIIIIZZ = C21620319cc.LIZIZ.LIZJ().LJIIIIZZ();
                if (numLJIIIIZZ == null) {
                    DescCommonHelper.LIZ.getClass();
                    C1679930ti0 c1679930ti0LIZLLL = DescCommonHelper.LIZLLL(true);
                    if (c1679930ti0LIZLLL != null) {
                        numLJIIIIZZ = Integer.valueOf(c1679930ti0LIZLLL.LIZIZ);
                    } else {
                        numLJIIIIZZ = null;
                    }
                }
                if (awemeRawAdLIZIZ.getAdLabelStyle() == 1) {
                    spannableStringBuilderAppend.setSpan(C21538719Aw.LIZLLL(label, context, numLJIIIIZZ), length2 + 1, length2 + strLJFF.length(), 17);
                } else {
                    spannableStringBuilderAppend.setSpan(C21538719Aw.LJI(aweme, label, context, numLJIIIIZZ), length2 + 1, length2 + strLJFF.length(), 17);
                }
            }
            SpannableStringBuilder spannableStringBuilderAppend2 = FeedDescExternalKt.LJII(spannableStringBuilderAppend, false).append((CharSequence) mParams.LJJJJLI.getValue());
            if (spannableStringBuilderAppend != null) {
                length = spannableStringBuilderAppend.length();
            } else {
                length = 0;
            }
            mContext.setSpannedDesc(this, C21538719Aw.LIZ(spannableStringBuilderAppend2, length, aweme, C19RT.LIZJ(mContext)));
            C1241470iIo.LIZIZ(mContext, "ADFullTextLabelTransform", false);
            return true;
        }
    }, JxChapterLabelTransform.b, new MensaTransformParent() { // from class: X.19RK
        public static final MensaTransformPriority c = MensaTransformPriority.MIX_NUM;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ITeenModeService iTeenModeServiceTeenModeService = ComplianceServiceProvider.teenModeService();
            C562730LvQ c562730LvQ = C1994307ko.b;
            FragmentActivity fragmentActivityLIZJ = C19RT.LIZJ(mContext);
            c562730LvQ.getClass();
            if (iTeenModeServiceTeenModeService.isTeenContentEpisodeFeedParams(C562730LvQ.LIZ(fragmentActivityLIZJ)) || C562730LvQ.LIZ(C19RT.LIZ(mContext)).isHotSpot()) {
                return false;
            }
            return C1699130uCy.LJJIII(aweme);
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) throws Resources.NotFoundException {
            Context applicationContext;
            MixStatisStruct mixStatisStruct;
            int i;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
            if (scrollMentionTextViewLIZLLL == null) {
                return false;
            }
            SpannableStringBuilder spannableStringBuilder = mContext.getMParams().LJI;
            if (scrollMentionTextViewLIZLLL.isAttachedToWindow()) {
                applicationContext = scrollMentionTextViewLIZLLL.getContext();
            } else {
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            }
            Resources resources = applicationContext.getResources();
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo == null || (mixStatisStruct = mixInfo.statis) == null) {
                return false;
            }
            String string = resources.getString(R.string.__res_0x7f111b15, String.valueOf(mixStatisStruct.currentEpisode));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(C555070Lj4.LIZ(R.color.__res_0x7f060095)), 0, string.length(), 33);
            DescCommonHelper.LIZ.getClass();
            C1679930ti0 c1679930ti0LIZLLL = DescCommonHelper.LIZLLL(false);
            if (c1679930ti0LIZLLL != null) {
                i = c1679930ti0LIZLLL.LIZIZ;
            } else {
                i = 14;
            }
            float fApplyDimension = TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            if (StringsKt__StringsKt.trim(spannableStringBuilder).length() > 0) {
                spannableStringBuilder2.append((CharSequence) " | ");
                try {
                    spannableStringBuilder2.setSpan(new C2209308eO(fApplyDimension, C555070Lj4.LIZ(R.color.__res_0x7f060097)), string.length() + 1, string.length() + 2, 33);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.des2.ut.fee34", "sespasaf1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            mContext.setSpannedDesc(this, spannableStringBuilder2.append((CharSequence) spannableStringBuilder));
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19RM
        public static final MensaTransformPriority c = MensaTransformPriority.SERIES_EPISODE;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return aweme.isSeriesAweme();
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) throws Resources.NotFoundException {
            SeriesStatsStruct seriesStatsStruct;
            boolean zIsEmpty;
            String string;
            Number numberValueOf;
            int i;
            boolean z;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            boolean zLJIJJLI = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIJJLI(C19RT.LJ(mContext));
            SpannableStringBuilder spannableStringBuilder = mContext.getMParams().LJI;
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            boolean z2 = false;
            if (seriesStructV2 == null || (seriesStatsStruct = seriesStructV2.stats) == null) {
                return false;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            try {
                String string2 = spannableStringBuilder.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                int length = string2.length() - 1;
                int i2 = 0;
                boolean z3 = false;
                while (i2 <= length) {
                    if (!z3) {
                        i = i2;
                    } else {
                        i = length;
                    }
                    if (Intrinsics.compare((int) string2.charAt(i), 32) <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z3) {
                        if (!z) {
                            z3 = true;
                        } else {
                            i2++;
                        }
                    } else {
                        if (!z) {
                            break;
                        }
                        length--;
                    }
                }
                zIsEmpty = TextUtils.isEmpty(string2.subSequence(i2, length + 1).toString());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.beh.tra5.biz.ser35", "tra2", "java/lang/Exception", ProfileManager.VERSION);
                zIsEmpty = false;
            }
            SeriesPlayDetailInfo seriesPlayDetailInfo = aweme.seriesPlayInfo;
            if (seriesPlayDetailInfo != null) {
                SeriesItemTitlePrefix seriesItemTitlePrefix = seriesPlayDetailInfo.itemTitlePrefix;
                if (seriesItemTitlePrefix == null || (string = seriesItemTitlePrefix.text) == null) {
                    string = "";
                }
            } else {
                string = C19RT.LIZJ(mContext).getResources().getString(R.string.__res_0x7f111bac, String.valueOf(seriesStatsStruct.currentEpisode));
                Intrinsics.checkNotNull(string);
            }
            if (!zIsEmpty && !zLJIJJLI && !TextUtils.isEmpty(string)) {
                new StringBuilder();
                string = O.C(string, " | ");
                z2 = true;
            }
            spannableStringBuilder2.append((CharSequence) string);
            if (!zLJIJJLI) {
                spannableStringBuilder2.append((CharSequence) mContext.getMParams().LJI);
                DescCommonHelper descCommonHelper = DescCommonHelper.LIZ;
                C1679930ti0 c1679930ti0LIZLLL = DescCommonHelper.LIZLLL(false);
                if (c1679930ti0LIZLLL != null) {
                    numberValueOf = Integer.valueOf(c1679930ti0LIZLLL.LIZIZ);
                } else {
                    numberValueOf = Float.valueOf(14.0f);
                }
                float fApplyDimension = TypedValue.applyDimension(1, numberValueOf.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                if (z2) {
                    spannableStringBuilder2.setSpan(new C2209308eO(fApplyDimension, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C19RT.LIZJ(mContext).getResources(), R.color.__res_0x7f060097)), string.length() - 2, string.length() - 1, 34);
                }
            }
            mContext.setSpannedDesc(this, spannableStringBuilder2);
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19RJ
        public static final MensaTransformPriority c = MensaTransformPriority.TEEN_EPISODE;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ITeenModeService iTeenModeServiceTeenModeService = ComplianceServiceProvider.teenModeService();
            C562730LvQ c562730LvQ = C1994307ko.b;
            FragmentActivity fragmentActivityLIZJ = C19RT.LIZJ(mContext);
            c562730LvQ.getClass();
            return iTeenModeServiceTeenModeService.isTeenContentEpisodeFeedParams(C562730LvQ.LIZ(fragmentActivityLIZJ));
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            int iIntValue;
            int i;
            TeenAlbumStatus status;
            Integer currentEpisode;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
            if (teenAlbumInfo != null && (status = teenAlbumInfo.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null) {
                iIntValue = currentEpisode.intValue();
            } else {
                iIntValue = 0;
            }
            String str = String.format("第%s集", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C555070Lj4.LIZ(R.color.__res_0x7f060095)), 0, str.length(), 33);
            DescCommonHelper.LIZ.getClass();
            C1679930ti0 c1679930ti0LIZLLL = DescCommonHelper.LIZLLL(false);
            if (c1679930ti0LIZLLL != null) {
                i = c1679930ti0LIZLLL.LIZIZ;
            } else {
                i = 14;
            }
            float fApplyDimension = TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) " | ");
            spannableStringBuilder.setSpan(new C04BS(fApplyDimension, C555070Lj4.LIZ(R.color.__res_0x7f060097)), length + 1, spannableStringBuilder.length(), 33);
            mContext.setSpannedDesc(this, spannableStringBuilder.append((CharSequence) mContext.getMParams().LJI));
            return true;
        }
    }, ChapterPrefixTransform.b, new MensaTransformParent() { // from class: X.19RZ
        public static final MensaTransformPriority c = MensaTransformPriority.EXPAND_MAX_LINE;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            int lineCount;
            Layout layout;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            if (aweme.searchHashtagLineBreaking <= 0 || aweme.isAd() || aweme.isLive() || aweme.isRelieve() || aweme.isOnTimeVideo() || aweme.getAwemeType() == 7000) {
                return false;
            }
            ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
            if (scrollMentionTextViewLIZLLL != null && (layout = scrollMentionTextViewLIZLLL.getLayout()) != null) {
                lineCount = layout.getLineCount();
            } else {
                lineCount = 0;
            }
            int iLIZJ = mContext.getMParams().LIZJ();
            if (((MensaParams.MaxLineParams) mContext.getMParams().LJJJJLL.getValue()).LIZIZ != MensaParams.MaxLineParams.Priority.PUBLISH_TITLE || iLIZJ >= lineCount || iLIZJ >= 4) {
                return false;
            }
            return true;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            Layout layout;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
            if (scrollMentionTextViewLIZLLL != null && (layout = scrollMentionTextViewLIZLLL.getLayout()) != null) {
                int iLIZJ = mContext.getMParams().LIZJ();
                SpannableStringBuilder spannableStringBuilder = mContext.getMParams().LJI;
                Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), InterfaceC1218460hhh.class);
                ArrayList arrayList = new ArrayList();
                for (Object obj : spans) {
                    TextExtraStruct textExtraStructLIZ = ((InterfaceC1218460hhh) obj).LIZ();
                    if (textExtraStructLIZ != null && textExtraStructLIZ.getType() == 1) {
                        arrayList.add(obj);
                    }
                }
                int iLIZ = FeedDescExternalKt.LIZ(layout, iLIZJ);
                int iLIZ2 = FeedDescExternalKt.LIZ(layout, Math.min(layout.getLineCount(), 4));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int spanStart = spannableStringBuilder.getSpanStart(next);
                    int spanEnd = spannableStringBuilder.getSpanEnd(next);
                    if ((iLIZ <= spanStart && spanStart < iLIZ2) || (iLIZ + 1 <= spanEnd && spanEnd <= iLIZ2)) {
                        mContext.getMParams().LJII().LIZIZ = true;
                        mContext.getMParams().LJIIIZ(4);
                        ScrollMentionTextView scrollMentionTextViewLIZLLL2 = C19RT.LIZLLL(mContext);
                        if (scrollMentionTextViewLIZLLL2 != null) {
                            scrollMentionTextViewLIZLLL2.setLines(4);
                        }
                        return true;
                    }
                }
            }
            return false;
        }
    }, new MensaTransformParent() { // from class: X.19RY
        public static final MensaTransformPriority c = MensaTransformPriority.AD_INCREASE_LINE;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            Layout layout;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
            if (scrollMentionTextViewLIZLLL != null && (layout = scrollMentionTextViewLIZLLL.getLayout()) != null) {
                int lineCount = layout.getLineCount();
                int iLIZJ = mContext.getMParams().LIZJ();
                if (lineCount > iLIZJ) {
                    int i = iLIZJ + 1;
                    mContext.getMParams().LJIIIZ(i);
                    scrollMentionTextViewLIZLLL.setLines(i);
                }
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            String desc;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            if (!aweme.isAd()) {
                return false;
            }
            boolean zLIZJ = C13E4.LIZJ(aweme, C19RT.LJ(mContext));
            if (!zLIZJ) {
                if (((Boolean) LineCountExemptionSoftAdAB.LIZ.getValue()).booleanValue()) {
                    return false;
                }
            } else if (!CommonAdUtilsKt.LJIIJ(aweme) && ((Boolean) LineCountHardAdAB.LIZIZ.getValue()).booleanValue()) {
                return false;
            }
            if (zLIZJ && CommonAdUtilsKt.LJIIJ(aweme) && (((desc = aweme.getDesc()) == null || SequencesKt___SequencesKt.count(Regex.findAll$default(new Regex("(\n)"), desc, 0, 2, null)) <= 0) && ((Boolean) LineCountBrandHardAdAB.LIZIZ.getValue()).booleanValue())) {
                return false;
            }
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19RQ
        public static final MensaTransformPriority c = MensaTransformPriority.REPLACE_NEW_LINE;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;
        public static final boolean e = true;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LIZLLL() {
            return e;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            int lineCount;
            Layout layout;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
            if (scrollMentionTextViewLIZLLL != null && (layout = scrollMentionTextViewLIZLLL.getLayout()) != null) {
                lineCount = layout.getLineCount();
            } else {
                lineCount = 0;
            }
            if (lineCount <= mContext.getMParams().LIZJ()) {
                return false;
            }
            MensaCommonHelper.LIZ.getClass();
            if (!(!PhotosService.LIZIZ.LJIIL(aweme))) {
                return false;
            }
            return true;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            SpannableStringBuilder spannableStringBuilder = mContext.getMParams().LJI;
            try {
                DescCommonHelper.LIZ.getClass();
                objCreateFailure = DescCommonHelper.LJIIIIZZ(spannableStringBuilder);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.beh.tra5.biz.rep94", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            CharSequence charSequence = (CharSequence) objCreateFailure;
            if (!TextUtils.equals(charSequence, spannableStringBuilder)) {
                mContext.setSpannedDesc(this, charSequence);
                return true;
            }
            return false;
        }
    }, new MensaTransformParent() { // from class: X.19Ra
        public static final MensaTransformPriority c = MensaTransformPriority.REDUCE_MAX_LINE;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return true;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LIZ(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return ((Boolean) mContext.getMParams().LJJJJIZL.getValue()).booleanValue();
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            MensaViewProperty mensaViewPropertyLJII = mContext.getMParams().LJII();
            if ((mensaViewPropertyLJII.LIZ || mensaViewPropertyLJII.LIZ(mContext)) && ((Boolean) mContext.getMParams().LJJJJIZL.getValue()).booleanValue()) {
                mContext.getMParams().LJIIIZ(C21580819Rb.LIZIZ.LIZ(aweme));
                ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
                if (scrollMentionTextViewLIZLLL != null) {
                    scrollMentionTextViewLIZLLL.setLines(mContext.getMParams().LIZJ());
                    return true;
                }
                return true;
            }
            return false;
        }
    }, new MensaTransformParent() { // from class: X.14Gr
        public static final MensaTransformPriority c = MensaTransformPriority.OCR_PILE_AVOID;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Layout layout;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            int iLJII = LJII(mContext, aweme);
            ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
            if (scrollMentionTextViewLIZLLL == null || (layout = scrollMentionTextViewLIZLLL.getLayout()) == null) {
                return false;
            }
            int lineCount = layout.getLineCount();
            if (1 > iLJII || iLJII >= lineCount || iLJII >= mContext.getMParams().LIZJ()) {
                return false;
            }
            return true;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, final Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            final int iLJII = LJII(mContext, aweme);
            if (iLJII > 0) {
                C1295110jhK.LIZ(new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.OCRPileAvoidTransform$transform$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fold target lines:");
                        sb.append(iLJII);
                        sb.append('/');
                        sb.append(aweme.getAid());
                        return StringBuilderCache.release(sb);
                    }
                });
                mContext.getMParams().LJIIIZ(iLJII);
                return false;
            }
            return false;
        }

        public static int LJII(MensaContext mensaContext, Aweme aweme) {
            InterfaceC20279714Gq interfaceC20279714GqLIZ;
            int i;
            Integer num;
            int iIntValue;
            RenamedLruCache<String, InterfaceC20278614Gf> renamedLruCache = C20278814Gh.LIZ;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (JuggleCloudPileAb.LIZ()) {
                String aid = aweme.getAid();
                if (aid == null) {
                    interfaceC20279714GqLIZ = null;
                } else {
                    interfaceC20279714GqLIZ = C20279014Gj.LIZ(aid, CollectionsKt__CollectionsJVMKt.listOf(aweme)).LIZJ(1);
                }
            } else {
                interfaceC20279714GqLIZ = C20278814Gh.LIZ(1, aweme);
            }
            if (interfaceC20279714GqLIZ != null && (interfaceC20279714GqLIZ instanceof C20174313py)) {
                i = C20174313py.LIZJ;
                Set<Integer> setLIZ = C20279614Gp.LIZIZ.LIZ(aweme);
                if (setLIZ != null) {
                    setLIZ.add(2);
                }
            } else {
                i = -1;
            }
            C1318760kJT dataCenter = mensaContext.getDataCenter();
            if (dataCenter != null && (num = (Integer) dataCenter.get("ocr_pile_avoid_max_lines", 0)) != null && (iIntValue = num.intValue()) > 0) {
                Set<Integer> setLIZ2 = C20279514Go.LIZIZ.LIZ(aweme);
                if (setLIZ2 != null) {
                    setLIZ2.add(2);
                }
                return iIntValue;
            }
            return i;
        }
    }, C21581819Rl.b, new MensaTransformParent() { // from class: X.14JK
        public static final MensaTransformPriority c = MensaTransformPriority.TOGGLE_WIDTH;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;
        public static final boolean e = true;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LIZLLL() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJ() {
            return e;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            if (mContext.getMParams().LJJIIJZLJL.length() > 2) {
                return true;
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            MensaParams mParams = mContext.getMParams();
            AsyncQuery query = mContext.getQuery();
            if (query != null) {
                AsyncQuery asyncQueryLJIIJ = query.LJIIJ(R.id._3gd_res_0x7f0abf59);
                if (mParams.LJJIIJZLJL.length() > 2) {
                    asyncQueryLJIIJ.LJIJJ(new Rect(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0));
                    mParams.LJJJLZIJ = true;
                }
            }
            return mParams.LJJJLZIJ;
        }
    }, new MensaTransformParent() { // from class: X.19Rd
        public static final MensaTransformPriority c = MensaTransformPriority.TRUNCATE_ROUGHLY;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;
        public static final boolean e = true;
        public static final boolean f = true;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return true;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LIZLLL() {
            return e;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJ() {
            return f;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            boolean z;
            boolean z2;
            boolean z3;
            int iCoerceAtLeast;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
            if (scrollMentionTextViewLIZLLL == null) {
                return false;
            }
            Layout layout = scrollMentionTextViewLIZLLL.getLayout();
            if (layout == null && (layout = mContext.getDescLayout()) == null) {
                layout = C19SI.LIZ(mContext, "TruncateRoughlyTransform", scrollMentionTextViewLIZLLL, mContext.getMParams().LJI);
            }
            MensaParams mParams = mContext.getMParams();
            int iLIZJ = mParams.LIZJ();
            int lineCount = layout.getLineCount();
            if (lineCount == 0) {
                C1241470iIo.LIZJ(mContext, 6, "TruncateRoughlyTransform, lineCount is 0");
                return false;
            }
            mParams.LJIJI = lineCount;
            if (lineCount > iLIZJ) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TruncateRoughlyTransform, curLineCount: ");
            sb.append(lineCount);
            sb.append(", maxLines: ");
            sb.append(iLIZJ);
            sb.append(", forceShowExpand: ");
            sb.append(((Boolean) mParams.LJJJJZI.getValue()).booleanValue());
            sb.append(", hasFoldTopic: ");
            sb.append(false);
            sb.append(", hasShowDurationView: ");
            sb.append(mParams.LJJ);
            sb.append("hasSHowJxDuration: ");
            sb.append(mParams.LJJI);
            C1241470iIo.LIZIZ(mContext, StringBuilderCache.release(sb), false);
            if (C10G3.LIZIZ.LIZJ() && mParams.LJJL && layout.getWidth() < FeedDescExternalKt.LIZJ(layout, 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !((Boolean) mParams.LJJJJZI.getValue()).booleanValue() && !z2) {
                z3 = false;
                if (!mParams.LJJ && !mParams.LJJI) {
                    return false;
                }
            } else {
                z3 = true;
            }
            mParams.LJIJI = iLIZJ;
            if (z3 && mParams.LJI.length() > 0) {
                mParams.LJIJJLI = true;
            }
            int iMin = Math.min(iLIZJ - 1, lineCount - 1);
            mParams.LJIJJ = iMin;
            SpannableStringBuilder spannableStringBuilder = mParams.LJI;
            float fLIZJ = FeedDescExternalKt.LIZJ(layout, iMin);
            Intrinsics.checkNotNullParameter(layout, "<this>");
            try {
                iCoerceAtLeast = layout.getLineEnd(iMin);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.des2.ut.fee34", "glin1endsaf1", "java/lang/Exception", ProfileManager.VERSION);
                Ensure.ensureNotReachHere(e2, "DescLayout.getLineEndSafely");
                iCoerceAtLeast = 0;
            }
            int iLIZ = iCoerceAtLeast - FeedDescExternalKt.LIZ(layout, iMin);
            float width = layout.getWidth() - fLIZJ;
            MensaCommonHelper.LIZ.getClass();
            float fLIZLLL = MensaCommonHelper.LIZLLL(mParams, true, null);
            if (width < fLIZLLL && ((width < 0.0f || !mParams.LJIIIIZZ() || lineCount >= iLIZJ) && ((!mParams.LJJ || lineCount >= iLIZJ) && (!mParams.LJJI || lineCount >= iLIZJ)))) {
                mParams.LJIJJLI = true;
                if (MensaTailSpaceOpt.LIZ() && mParams.LJJI) {
                    fLIZLLL = MensaCommonHelper.LIZLLL(mParams, true, null);
                }
                iCoerceAtLeast -= RangesKt___RangesKt.coerceAtLeast(MensaCommonHelper.LJIIIIZZ(mContext, scrollMentionTextViewLIZLLL, spannableStringBuilder, iCoerceAtLeast, iLIZ, MathKt__MathJVMKt.roundToInt(fLIZLLL - width)), 0);
            }
            CharSequence charSequenceSubstringSafely = FeedDescExternalKt.substringSafely(spannableStringBuilder, 0, iCoerceAtLeast);
            if (StringsKt__StringsKt.endsWith$default(charSequenceSubstringSafely, (CharSequence) "\n", false, 2, (Object) null) && iCoerceAtLeast > 1) {
                iCoerceAtLeast--;
                charSequenceSubstringSafely = FeedDescExternalKt.substringSafely(charSequenceSubstringSafely, 0, iCoerceAtLeast);
            }
            if (TextUtils.equals(charSequenceSubstringSafely, mContext.getMParams().LJI) && TextUtils.equals(charSequenceSubstringSafely, scrollMentionTextViewLIZLLL.getText())) {
                return false;
            }
            mParams.LJIIIZ = charSequenceSubstringSafely;
            mParams.LJIIIIZZ = iCoerceAtLeast;
            mParams.LJIIJ = spannableStringBuilder;
            mParams.LJJL = false;
            mContext.setSpannedDesc(this, charSequenceSubstringSafely);
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19Re
        public static boolean c;
        public static final MensaTransformPriority d = MensaTransformPriority.TRUNCATE_PRECISELY;
        public static final MensaTransformPhase e = MensaTransformPhase.INVOKE_LAYOUT;
        public static final boolean f = true;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return true;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return e;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LIZLLL() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJ() {
            return f;
        }

        /* JADX WARN: Removed duplicated region for block: B:111:0x026c  */
        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r32, com.ss.android.ugc.aweme.feed.model.Aweme r33) {
            /*
                Method dump skipped, instructions count: 1195
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C21581119Re.LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
        }
    }, new MensaTransformParent() { // from class: X.19RE
        public static final MensaTransformPriority c = MensaTransformPriority.AD_TRU_TEXT_LABEL;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            if (((Boolean) mContext.getMParams().LJJJJJL.getValue()).booleanValue() && mContext.getMParams().LJIIIZ != null) {
                return true;
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, final Aweme aweme) {
            final InterfaceC1220540hl3 onSpanClickListener;
            AwemeRawAd awemeRawAdLIZIZ;
            AwemeTextLabelModel label;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            CharSequence charSequence = mContext.getMParams().LJIIIZ;
            if (charSequence == null) {
                return false;
            }
            int length = mContext.getMParams().LIZIZ().length();
            int length2 = (charSequence.length() - length) - ((String) mContext.getMParams().LJJJJLI.getValue()).length();
            C21538719Aw c21538719Aw = C21538719Aw.LIZ;
            SpannableStringBuilder desc = FeedDescExternalKt.LJII(charSequence, true);
            FragmentActivity context = C19RT.LIZJ(mContext);
            ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
            Integer numValueOf = null;
            if (scrollMentionTextViewLIZLLL != null) {
                onSpanClickListener = scrollMentionTextViewLIZLLL.getOnSpanClickListener();
            } else {
                onSpanClickListener = null;
            }
            c21538719Aw.getClass();
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(context, "context");
            String strLJFF = C21538719Aw.LJFF(aweme);
            int length3 = strLJFF.length() + length2;
            if (length2 >= 0 && desc.length() >= length3 && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (label = awemeRawAdLIZIZ.getLabel()) != null) {
                int i = length2 + 1;
                int length4 = strLJFF.length() + length2;
                Integer numLJIIIIZZ = C21620319cc.LIZIZ.LIZJ().LJIIIIZZ();
                if (numLJIIIIZZ == null) {
                    DescCommonHelper.LIZ.getClass();
                    C1679930ti0 c1679930ti0LIZLLL = DescCommonHelper.LIZLLL(true);
                    if (c1679930ti0LIZLLL != null) {
                        numValueOf = Integer.valueOf(c1679930ti0LIZLLL.LIZIZ);
                    }
                } else {
                    numValueOf = numLJIIIIZZ;
                }
                if (awemeRawAdLIZIZ.getAdLabelStyle() == 1) {
                    desc.setSpan(C21538719Aw.LIZLLL(label, context, numValueOf), i, length4, 17);
                } else {
                    desc.setSpan(C21538719Aw.LJI(aweme, label, context, numValueOf), i, length4, 17);
                }
                desc.setSpan(new ClickableSpan() { // from class: X.19RI
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        InterfaceC1220540hl3 interfaceC1220540hl3 = onSpanClickListener;
                        if (interfaceC1220540hl3 != null) {
                            C21538719Aw c21538719Aw2 = C21538719Aw.LIZ;
                            Aweme aweme2 = aweme;
                            c21538719Aw2.getClass();
                            interfaceC1220540hl3.onClick(widget, C21538719Aw.LIZJ(aweme2));
                        }
                    }
                }, i, length4, 17);
            }
            mContext.setSpannedDesc(this, new SpannableStringBuilder(C21538719Aw.LIZ(desc, length2 + length, aweme, C19RT.LIZJ(mContext))));
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19RF
        public static final MensaTransformPriority c = MensaTransformPriority.AD_TEXT_LABEL_REPORT;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return ((Boolean) mContext.getMParams().LJJJJJL.getValue()).booleanValue();
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            int size;
            int size2;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            MensaParams mParams = mContext.getMParams();
            String desc = aweme.getDesc();
            if (desc != null) {
                size = StringsKt__StringsKt.split$default((CharSequence) desc, new String[]{StringsKt__StringsKt.trim((CharSequence) mParams.LIZIZ()).toString()}, false, 0, 6, (Object) null).size();
            } else {
                size = 0;
            }
            CharSequence charSequence = mParams.LJII;
            int length = -1;
            if (charSequence != null) {
                size2 = StringsKt__StringsKt.split$default(charSequence, new String[]{StringsKt__StringsKt.trim((CharSequence) mParams.LIZIZ()).toString()}, false, 0, 6, (Object) null).size() - size;
            } else {
                size2 = -1;
            }
            CharSequence charSequence2 = mParams.LJIIIZ;
            if (charSequence2 != null) {
                length = FeedDescExternalKt.LJII(charSequence2, true).getSpans(0, charSequence2.length(), ReplacementSpan.class).length;
            }
            SpannableStringBuilder spannableStringBuilderLJII = FeedDescExternalKt.LJII(mParams.LJII, true);
            int length2 = spannableStringBuilderLJII.getSpans(0, spannableStringBuilderLJII.length(), ReplacementSpan.class).length;
            if (size2 > 1 || length > 1) {
                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "ad_repeat_label", null);
                if (size2 > 1) {
                    c19818112ZcLJ.LIZJ(Integer.valueOf(length2), "full_label_span_num");
                    c19818112ZcLJ.LIZJ(Integer.valueOf(size2), "full_label_num");
                    c19818112ZcLJ.LIZJ(aweme.getDesc(), "desc");
                    c19818112ZcLJ.LIZJ(mParams.LJII, "full_label_desc");
                }
                if (length > 1) {
                    c19818112ZcLJ.LIZJ(Integer.valueOf(length), "tru_label_span_num");
                    c19818112ZcLJ.LIZJ(Integer.valueOf(length), "tru_label_num");
                    c19818112ZcLJ.LIZJ(aweme.getDesc(), "desc");
                    c19818112ZcLJ.LIZJ(mParams.LJIIIZ, "tru_label_desc");
                }
                c19818112ZcLJ.LJIIIZ();
            }
            return false;
        }
    }, C19SG.b, new MensaTransformParent() { // from class: X.19RN
        public static final MensaTransformPriority c = MensaTransformPriority.REEDIT_FULL_TEXT_LABEL;
        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            EditAwemeBarInfo editAwemeBarInfo;
            AwemeStatus status;
            EditAwemeBarInfo editAwemeBarInfo2;
            String eventType;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            AwemeStatus status2 = aweme.getStatus();
            if (status2 != null && (editAwemeBarInfo = status2.awemeEditInfo) != null && editAwemeBarInfo.hasModifiedAll && (status = aweme.getStatus()) != null && (editAwemeBarInfo2 = status.awemeEditInfo) != null && editAwemeBarInfo2.modifyAllEditSuccessTime > 0) {
                VideoItemParams videoItemParams = mContext.getMParams().LIZJ;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                if (!Intrinsics.areEqual(eventType, "others_homepage")) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) {
            Object relativeSizeSpan;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            SpannableStringBuilder spannableStringBuilder = mContext.getMParams().LJI;
            SpannableStringBuilder spannableStringBuilderLJII = FeedDescExternalKt.LJII(spannableStringBuilder, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(mContext.getQContext().context().getResources().getString(R.string.__res_0x7f111b1d));
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilderLJII.append((CharSequence) StringBuilderCache.release(sb));
            C1679880thv c1679880thvLJI = C21620319cc.LIZIZ.LIZJ().LJI();
            if (c1679880thvLJI != null) {
                relativeSizeSpan = new AbsoluteSizeSpan(c1679880thvLJI.LIZLLL, true);
            } else {
                relativeSizeSpan = new RelativeSizeSpan(0.75f);
            }
            spannableStringBuilderAppend.setSpan(relativeSizeSpan, spannableStringBuilder.length() + 1, spannableStringBuilderAppend.length(), 18);
            spannableStringBuilderAppend.setSpan(new ForegroundColorSpan(C555070Lj4.LIZ(R.color.__res_0x7f060096)), spannableStringBuilder.length() + 1, spannableStringBuilderAppend.length(), 18);
            mContext.setSpannedDesc(this, spannableStringBuilderAppend);
            C1241470iIo.LIZIZ(mContext, "ReeditFullTextLabelTransform", false);
            return true;
        }
    }, new MensaTransformParent() { // from class: X.19RO
        public static final MensaTransformPriority c = MensaTransformPriority.REEDIT_TRU_TEXT_LABEL;
        public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPhase LIZIZ() {
            return d;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final MensaTransformPriority LIZJ() {
            return c;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
            EditAwemeBarInfo editAwemeBarInfo;
            AwemeStatus status;
            EditAwemeBarInfo editAwemeBarInfo2;
            String eventType;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            AwemeStatus status2 = aweme.getStatus();
            if (status2 != null && (editAwemeBarInfo = status2.awemeEditInfo) != null && editAwemeBarInfo.hasModifiedAll && (status = aweme.getStatus()) != null && (editAwemeBarInfo2 = status.awemeEditInfo) != null && editAwemeBarInfo2.modifyAllEditSuccessTime > 0) {
                VideoItemParams videoItemParams = mContext.getMParams().LIZJ;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                if (!Intrinsics.areEqual(eventType, "others_homepage")) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
        public final boolean LJI(MensaContext mContext, Aweme aweme) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            CharSequence charSequence = mContext.getMParams().LJIIIZ;
            if (charSequence == null) {
                return false;
            }
            int length = charSequence.length() - mContext.getMParams().LJJJ.length();
            String string = mContext.getQContext().context().getResources().getString(R.string.__res_0x7f111b1d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int length2 = string.length() + length;
            if (length < 0 || FeedDescExternalKt.LJII(charSequence, true).length() < length2 || StringsKt__StringsKt.contains$default(charSequence, (CharSequence) string, false, 2, (Object) null)) {
                return false;
            }
            SpannableStringBuilder spannableStringBuilderAppend = FeedDescExternalKt.LJII(charSequence, true).append((CharSequence) string);
            spannableStringBuilderAppend.setSpan(new RelativeSizeSpan(0.75f), spannableStringBuilderAppend.length() - 3, spannableStringBuilderAppend.length(), 18);
            spannableStringBuilderAppend.setSpan(new ForegroundColorSpan(C555070Lj4.LIZ(R.color.__res_0x7f060096)), spannableStringBuilderAppend.length() - 3, spannableStringBuilderAppend.length(), 18);
            mContext.setSpannedDesc(this, spannableStringBuilderAppend);
            return true;
        }
    }});

    public static List LIZ(MensaContext context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        List<MensaTransformParent> list = LIZ;
        List listLIZ = C547420LSf.LIZ(context.getExtendEvents(), MensaTransformFactory$generateTransforms$1.INSTANCE, C21581319Rg.LIZ);
        ArrayList arrayList = new ArrayList();
        Iterator it = listLIZ.iterator();
        while (it.hasNext()) {
            try {
                objCreateFailure = ((InterfaceC21581719Rk) it.next()).provideTransforms(context);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.beh.tra5.men19", "getra30", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            if (objCreateFailure != null) {
                arrayList.add(objCreateFailure);
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt__IterablesKt.flatten(arrayList));
    }
}
