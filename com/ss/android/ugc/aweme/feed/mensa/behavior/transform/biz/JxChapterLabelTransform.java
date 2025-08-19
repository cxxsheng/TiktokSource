package com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz;

import X.C0CVR;
import X.C1051150dLq;
import X.C19RT;
import X.C19U2;
import X.C1IUN;
import X.C2082707z4;
import X.C21588119Tw;
import X.InterfaceC1051180dLt;
import X.InterfaceC1058130dX6;
import X.InterfaceC1659530tB6;
import X.InterfaceC2209508eQ;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPhase;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.JxChapterLabelTransform;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IChapterComponentServiceJX;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class JxChapterLabelTransform extends MensaTransformParent implements InterfaceC1051180dLt {
    public static boolean c;
    public static VideoItemParams d;
    public static final JxChapterLabelTransform b = new JxChapterLabelTransform();
    public static final MensaTransformPriority e = MensaTransformPriority.JINGXUAN_CHAPTER_NUM;
    public static final MensaTransformPhase f = MensaTransformPhase.BEFORE_LAYOUT;

    @Override // X.InterfaceC1051180dLt
    public final Function1<Boolean, Unit> LJJJJL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C1051150dLq, Unit> LLFZ() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLIIZ() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLLJIL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C0CVR, Unit> LLLLJ() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLLZZIL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLZL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> f() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final MensaTransformPhase LIZIZ() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final MensaTransformPriority LIZJ() {
        return e;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C2082707z4, Unit> LL() {
        return AFLambdaS382S0000000_24.get$arr$(84);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final boolean LJFF(MensaContext mContext, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            return false;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static void LJII(VideoItemParams videoItemParams, FragmentActivity fragmentActivity) {
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        OnShowHeightChangeListener onShowHeightChangeListener;
        IFeedViewHolder currentViewHolderP;
        SearchExtraStruct searchExtraStruct;
        C1IUN c1iun = C1IUN.LIZJ;
        InterfaceC2209508eQ onCommentTransYStartListener = null;
        if (c1iun.d(videoItemParams.getEventType()) && (searchExtraStruct = videoItemParams.getAweme().getSearchExtraStruct()) != null && searchExtraStruct.getGeneralAbstract() != null) {
            c1iun.LLLLLLLLLL(fragmentActivity, videoItemParams);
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
        C19U2 c19u2 = ChapterListDialogFragment.Companion;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        if (contentConsumptionViewHolderDelegate != null) {
            onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(144));
            onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(145));
            onCommentTransYStartListener = contentConsumptionViewHolderDelegate.getOnCommentTransYStartListener(null);
        } else {
            onPanelHeightChangeListener = null;
            onShowHeightChangeListener = null;
        }
        C21588119Tw c21588119Tw = new C21588119Tw(0, null, new ALambdaS970S0100000_33(videoItemParams, 32), 0, false, "click_chapter_tag", new ALambdaS497S0200000_24(videoItemParams, fragmentActivity, 96), 111);
        c19u2.getClass();
        C19U2.LIZ(supportFragmentManager, c21588119Tw, videoItemParams, onShowHeightChangeListener, onCommentTransYStartListener, onPanelHeightChangeListener, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final boolean LJI(final MensaContext mContext, final Aweme aweme) {
        Context applicationContext;
        float fontScale;
        boolean z;
        Triple triple;
        FontMode fontMode;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        final ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mContext);
        if (scrollMentionTextViewLIZLLL == null) {
            return false;
        }
        SpannableStringBuilder spannableStringBuilder = mContext.getMParams().LJI;
        if (!(!StringsKt__StringsKt.isBlank(spannableStringBuilder)) || spannableStringBuilder == null) {
            return false;
        }
        if (scrollMentionTextViewLIZLLL.isAttachedToWindow()) {
            applicationContext = scrollMentionTextViewLIZLLL.getContext();
        } else {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        Drawable drawable = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f084155);
        if (drawable == null) {
            return false;
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
        } else {
            fontScale = 1.0f;
        }
        if (0.0f <= fontScale && fontScale <= 1.15f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            triple = new Triple(50, 20, 3);
        } else if (1.15f <= fontScale && fontScale <= 1.3f) {
            triple = new Triple(57, 23, 5);
        } else if (fontScale >= 1.3f) {
            triple = new Triple(62, 25, 6);
        } else {
            triple = new Triple(50, 20, 3);
        }
        int iIntValue = ((Number) triple.getFirst()).intValue();
        int iIntValue2 = ((Number) triple.getSecond()).intValue();
        int iIntValue3 = ((Number) triple.getThird()).intValue();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        drawable.setBounds(0, iRoundToInt3, iRoundToInt, iRoundToInt2 + iRoundToInt3);
        ImageSpan imageSpan = new ImageSpan(drawable, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append((Object) spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(StringBuilderCache.release(sb));
        spannableStringBuilder2.setSpan(imageSpan, 0, 1, 33);
        spannableStringBuilder2.setSpan(new ClickableSpan() { // from class: X.19RX
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                String str;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                    return;
                }
                MensaParams mParams = mContext.getMParams();
                MensaContext mensaContext = mContext;
                final VideoItemParams videoItemParams = mParams.LIZJ;
                if (videoItemParams != null) {
                    JxChapterLabelTransform.d = videoItemParams;
                    final FragmentActivity fragmentActivityLIZJ = C19RT.LIZJ(mensaContext);
                    String searchParams = null;
                    if ((fragmentActivityLIZJ instanceof FragmentActivity) && fragmentActivityLIZJ != null) {
                        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                        String eventType = videoItemParams.getEventType();
                        Aweme aweme2 = videoItemParams.getAweme();
                        FeedParam feedParamLJJ = videoItemParams.LJJ();
                        if (feedParamLJJ != null) {
                            searchParams = feedParamLJJ.getSearchParams();
                        }
                        Pair[] pairArr = new Pair[7];
                        pairArr[0] = TuplesKt.to("author_id", videoItemParams.getAweme().getAuthorUid());
                        Aweme aweme3 = videoItemParams.getAweme();
                        Intrinsics.checkNotNullExpressionValue(aweme3, "getAweme(...)");
                        c21588019Tv.getClass();
                        pairArr[1] = TuplesKt.to("log_pb", C21588019Tv.LIZ(aweme3));
                        boolean zEquals = TextUtils.equals(videoItemParams.getEventType(), "homepage_mediumvideo");
                        String str2 = ProfileManager.VERSION;
                        if (zEquals) {
                            str = "2";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        pairArr[2] = TuplesKt.to("is_medium_video_page", str);
                        if (!videoItemParams.getAweme().isFirstVideo()) {
                            str2 = "0";
                        }
                        pairArr[3] = TuplesKt.to("is_first_video", str2);
                        pairArr[4] = TuplesKt.to("is_chapter_title_show", "0");
                        pairArr[5] = TuplesKt.to("chapter_sequence_num_impr", "null");
                        pairArr[6] = TuplesKt.to("enter_method", "chapter_tag");
                        C21588019Tv.LJIIJJI(c21588019Tv, eventType, aweme2, searchParams, MapsKt__MapsKt.hashMapOf(pairArr), "chapter_key_point", null, 32);
                        GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.0dwv
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                JxChapterLabelTransform jxChapterLabelTransform = JxChapterLabelTransform.b;
                                VideoItemParams videoItemParams2 = videoItemParams;
                                FragmentActivity fragmentActivity = fragmentActivityLIZJ;
                                jxChapterLabelTransform.getClass();
                                JxChapterLabelTransform.LJII(videoItemParams2, fragmentActivity);
                            }
                        });
                    }
                }
            }
        }, 0, 1, 33);
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, R.color.__res_0x7f060095)), 2, spannableStringBuilder2.length(), 33);
        mContext.setSpannedDesc(this, spannableStringBuilder2);
        GlobalHandler.getMainHandler().post(new Runnable(mContext, aweme) { // from class: X.19Tk
            public CallbackRunnable _d_p;
            public final /* synthetic */ Aweme b;

            {
                this.b = aweme;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setClickable(true);
                this.a.setMovementMethod(LinkMovementMethod.getInstance());
                this.a.setHighlightColor(0);
                JxChapterLabelTransform jxChapterLabelTransform = JxChapterLabelTransform.b;
                Aweme aweme2 = this.b;
                ScrollMentionTextView scrollMentionTextView = this.a;
                jxChapterLabelTransform.getClass();
                IChapterComponentServiceJX iChapterComponentServiceJX = (IChapterComponentServiceJX) ServiceManager.get().getService(IChapterComponentServiceJX.class);
                if (iChapterComponentServiceJX != null) {
                    iChapterComponentServiceJX.impressionChapter(aweme2.getAid(), scrollMentionTextView, new InterfaceC21587119Tm() { // from class: X.19Tl
                    });
                }
            }
        });
        return true;
    }
}
