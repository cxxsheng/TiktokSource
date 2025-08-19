package com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz;

import X.C08XG;
import X.C097B;
import X.C19RT;
import X.C19U2;
import X.C1IUN;
import X.C21588119Tw;
import X.C21620319cc;
import X.C2209408eP;
import X.C810870Vkg;
import X.InterfaceC1058130dX6;
import X.InterfaceC1659530tB6;
import X.InterfaceC2209508eQ;
import Y.ACallableS137S0200000_44;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterTagPosition;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPhase;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.ChapterPrefixTransform;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.search.abtest.experiment.AvoidUserChapter;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes40.dex */
public final class ChapterPrefixTransform extends MensaTransformParent {
    public static final ChapterPrefixTransform b = new ChapterPrefixTransform();
    public static final MensaTransformPriority c = MensaTransformPriority.CHAPTER_PREFIX;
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
        Set<String> set = C097B.LIZ;
        if (!C097B.LIZ(C19RT.LJ(mContext))) {
            return false;
        }
        String strLJ = C19RT.LJ(mContext);
        ChapterTagPosition position = ChapterTagPosition.DESC_PRE;
        Intrinsics.checkNotNullParameter(position, "position");
        if (C810870Vkg.LIZ(aweme, strLJ, position) != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment] */
    public static void LJII(VideoItemParams videoItemParams, QContext qContext) {
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        OnShowHeightChangeListener onShowHeightChangeListener;
        IFeedViewHolder currentViewHolderP;
        SearchExtraStruct searchExtraStruct;
        C1IUN c1iun = C1IUN.LIZJ;
        if (c1iun.G(videoItemParams.getAweme()) && c1iun.d(videoItemParams.getEventType())) {
            String strLLJJIJIL = c1iun.LLJJIJIL();
            if (Intrinsics.areEqual(strLLJJIJIL, "panel_ai")) {
                c1iun.LLIIJLIL(qContext.activity(), videoItemParams, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_inner_chapter"), TuplesKt.to("content_type", "chapter")));
                c1iun.H(videoItemParams);
                return;
            }
            Intrinsics.areEqual(strLLJJIJIL, "panel_search");
        }
        InterfaceC2209508eQ onCommentTransYStartListener = null;
        if (!((Boolean) AvoidUserChapter.LIZIZ.getValue()).booleanValue() && c1iun.d(videoItemParams.getEventType()) && (searchExtraStruct = videoItemParams.getAweme().getSearchExtraStruct()) != null && searchExtraStruct.getGeneralAbstract() != null) {
            c1iun.LLLLLLLLLL(qContext.activity(), videoItemParams);
            return;
        }
        Aweme aweme = videoItemParams.getAweme();
        ChapterUtil.LIZJ(aweme, "");
        videoItemParams.LJJLIIIJJI(aweme);
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
            contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolderP.getDelegateP(ContentConsumptionViewHolderDelegate.class);
        } else {
            contentConsumptionViewHolderDelegate = null;
        }
        FragmentActivity fragmentActivityActivity = qContext.activity();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C19U2 c19u2 = ChapterListDialogFragment.Companion;
        FragmentManager supportFragmentManager = fragmentActivityActivity.getSupportFragmentManager();
        if (contentConsumptionViewHolderDelegate != null) {
            onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(142));
            onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(143));
            onCommentTransYStartListener = contentConsumptionViewHolderDelegate.getOnCommentTransYStartListener(null);
        } else {
            onPanelHeightChangeListener = null;
            onShowHeightChangeListener = null;
        }
        C21588119Tw c21588119Tw = new C21588119Tw(0, null, new ALambdaS970S0100000_33(videoItemParams, 31), 0, false, null, new ALambdaS102S0400000_24(booleanRef, (Ref.BooleanRef) videoItemParams, (VideoItemParams) qContext, (QContext) objectRef, (Ref.ObjectRef<ChapterListDialogFragment>) 3), 239);
        c19u2.getClass();
        objectRef.element = C19U2.LIZ(supportFragmentManager, c21588119Tw, videoItemParams, onShowHeightChangeListener, onCommentTransYStartListener, onPanelHeightChangeListener, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final boolean LJI(final MensaContext mContext, final Aweme aweme) {
        float fApplyDimension;
        Drawable drawable;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        SpannableStringBuilder spannableStringBuilder = mContext.getMParams().LJI;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("章节要点");
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        FeedFontMode feedFontModeLIZIZ = c21620319cc.LIZIZ();
        int[] iArr = C08XG.LIZ;
        int i = iArr[feedFontModeLIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    fApplyDimension = TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                fApplyDimension = TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
        } else {
            fApplyDimension = TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        Drawable drawable2 = ResourcesCompat.getDrawable(C19RT.LIZ(mContext).getResources(), R.drawable.__res_0x7f0813f9, null);
        if (drawable2 == null || (drawable = ResourcesCompat.getDrawable(C19RT.LIZ(mContext).getResources(), R.drawable.__res_0x7f0812e8, null)) == null) {
            return false;
        }
        int i2 = iArr[c21620319cc.LIZIZ().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        drawable2.setBounds(0, 0, iRoundToInt, iRoundToInt);
        spannableStringBuilder2.setSpan(new C2209408eP(drawable2, drawable, fApplyDimension, C19RT.LJFF(mContext).LIZ), 0, 4, 33);
        spannableStringBuilder2.setSpan(new ClickableSpan() { // from class: X.19RW
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                String str;
                String searchParams;
                FeedParam feedParamLJJ;
                Intrinsics.checkNotNullParameter(widget, "widget");
                ChapterPrefixTransform chapterPrefixTransform = ChapterPrefixTransform.b;
                Aweme aweme2 = aweme;
                MensaContext mensaContext = mContext;
                chapterPrefixTransform.getClass();
                if (aweme2.chapterGenType == 1) {
                    str = "aigc";
                } else {
                    str = "ugc";
                }
                String authorUid = aweme2.getAuthorUid();
                C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                String strLJ = C19RT.LJ(mensaContext);
                VideoItemParams videoItemParams = mensaContext.getMParams().LIZJ;
                if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                    searchParams = feedParamLJJ.getSearchParams();
                } else {
                    searchParams = null;
                }
                C21588019Tv.LJIIJJI(c21588019Tv, strLJ, aweme2, searchParams, MapsKt__MapsKt.hashMapOf(TuplesKt.to("chapter_type", str), TuplesKt.to("author_id", authorUid)), "chapter_key_point", null, 32);
                VideoItemParams videoItemParams2 = mensaContext.getMParams().LIZJ;
                if (videoItemParams2 != null) {
                    ChapterPrefixTransform.LJII(videoItemParams2, mensaContext.getQContext());
                }
            }
        }, 0, 4, 33);
        mContext.setSpannedDesc(this, spannableStringBuilder2.append((CharSequence) spannableStringBuilder));
        Task.call(new ACallableS137S0200000_44(aweme, mContext, 7), MobClickHelper.getExecutorService());
        return true;
    }
}
