package com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz;

import X.C1030860cp7;
import X.C1241470iIo;
import X.C1318760kJT;
import X.C19RT;
import X.C19S0;
import X.C19S2;
import X.C19S5;
import X.C19S6;
import X.C19SF;
import X.C19SI;
import X.C19SL;
import X.C19SN;
import X.C21621719cq;
import X.C21629519e6;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.text.Layout;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.MensaEventPriority;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaObserverForwarder;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class PlatformDescEventListener extends C19S5 {
    public static final PlatformDescEventListener LIZ = new PlatformDescEventListener();
    public static final MensaEventPriority LIZIZ = MensaEventPriority.ORIGIN;
    public static final C19S6 LIZJ = C19SI.LIZJ(C19SI.LIZJ(C19S0.LIZIZ, C19S2.LIZIZ), C1030860cp7.LIZIZ);

    @Override // X.C19S5
    public final MensaEventPriority LIZ() {
        return LIZIZ;
    }

    @Override // X.C19S5
    public final C19SN LIZIZ() {
        return LIZJ;
    }

    @Override // X.C19S5
    public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
        Object tag;
        Intrinsics.checkNotNullParameter(mEvent, "mEvent");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        MensaParams mParams = mContext.getMParams();
        CharSequence charSequence = mParams.LJII;
        CharSequence charSequence2 = mParams.LJIIIZ;
        ViewGroup viewGroup = mParams.LIZIZ.LIZLLL;
        if (charSequence != null && charSequence2 != null) {
            if (viewGroup == null || (tag = viewGroup.getTag(mParams.LJFF())) == null) {
                tag = Boolean.FALSE;
            }
            if (Intrinsics.areEqual(tag, Boolean.FALSE)) {
                LJFF(mContext, charSequence, true);
            } else {
                LJFF(mContext, charSequence2, false);
            }
        }
        return MensaEventFunction.OTHER;
    }

    public static void LJ(ScrollMentionTextView scrollMentionTextView, View view, boolean z) {
        if (z) {
            scrollMentionTextView.setCanScroll(true);
            scrollMentionTextView.setLastLineFadeEnable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(scrollMentionTextView, new ACListenerS40S0100000_2(view, 2082));
        } else {
            scrollMentionTextView.setCanScroll(false);
            scrollMentionTextView.setLastLineFadeEnable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(scrollMentionTextView, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(final MensaContext mensaContext, final CharSequence charSequence, final boolean z) {
        final ViewGroup viewGroup;
        final TextView textView;
        final ViewGroup viewGroup2;
        final int i;
        boolean z2;
        MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData;
        String str;
        MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData2;
        float lineWidth;
        int iLIZLLL;
        boolean z3;
        int iRoundToInt;
        boolean z4;
        final MensaParams mParams = mensaContext.getMParams();
        C19SL c19sl = mParams.LIZIZ;
        final ScrollMentionTextView scrollMentionTextView = c19sl.LIZ;
        if (scrollMentionTextView == null || (viewGroup = c19sl.LIZIZ) == null || (textView = c19sl.LIZJ) == null || (viewGroup2 = c19sl.LIZLLL) == null) {
            return;
        }
        final ViewGroup viewGroup3 = c19sl.LJIIJ;
        final FeedItemFragmentVM feedItemFragmentVM = mensaContext.getFeedItemFragmentVM();
        if (!mensaContext.getMParams().LJIJJLI) {
            return;
        }
        mParams.LJIILL = z;
        viewGroup2.setTag(mParams.LJFF(), Boolean.valueOf(z));
        if (z) {
            mensaContext.setDescSafely("click", charSequence, true);
            mParams.LJIILLIIL++;
        }
        scrollMentionTextView.scrollTo(0, 0);
        if (z) {
            if (mParams.LJIILIIL == 0) {
                FragmentActivity fragmentActivityLIZJ = C19RT.LIZJ(mensaContext);
                MensaParams mParams2 = mensaContext.getMParams();
                Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
                QContext qContext = mensaContext.getQContext();
                FragmentActivity fragmentActivityLIZJ2 = C19RT.LIZJ(mensaContext);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(qContext.getUiManager().rootView(), R.id.user_avatar);
                float f = 0.5f;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(ScreenUtils.getScreenHeight(fragmentActivityLIZJ2) * 0.5f);
                } else {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                    iRoundToInt = iArr[1];
                    if (iRoundToInt <= 0) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(ScreenUtils.getScreenHeight(fragmentActivityLIZJ2) * 0.5f);
                    }
                }
                VideoItemParams videoItemParams = mensaContext.getMParams().LIZJ;
                if (videoItemParams != null && videoItemParams.LLIIIILZ()) {
                    f = 0.44f;
                    iRoundToInt = 0;
                }
                if (C21621719cq.LJIILLIIL(awemeLIZIZ)) {
                    f = 0.4f;
                    iRoundToInt = 0;
                }
                int screenHeight = ScreenUtils.getScreenHeight(fragmentActivityLIZJ);
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(screenHeight * f);
                int lineHeight = scrollMentionTextView.getLineHeight();
                if (lineHeight != 0) {
                    if (iRoundToInt == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("computeDescExpandedHeight error, top == 0, ");
                        sb.append(mParams2.LJIILJJIL);
                        sb.append(", ");
                        sb.append(iRoundToInt2);
                        C1241470iIo.LIZJ(mensaContext, 6, StringBuilderCache.release(sb));
                        iRoundToInt2 = Math.min(mParams2.LJIILJJIL, iRoundToInt2);
                        z4 = true;
                    } else {
                        int[] iArr2 = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(scrollMentionTextView, iArr2);
                        int height = iArr2[1] + scrollMentionTextView.getHeight();
                        int iAbs = Math.abs(height - iRoundToInt);
                        if (iAbs > screenHeight) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Oops, you got a super bigger approximateHeight[");
                            sb2.append(iAbs);
                            sb2.append(']');
                            C1241470iIo.LIZIZ(mensaContext, StringBuilderCache.release(sb2), false);
                            iAbs = iRoundToInt2;
                        }
                        if (iAbs < mParams2.LJIIJJI) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Oops, you got a smaller approximateHeight[");
                            sb3.append(iAbs);
                            sb3.append("] < descTruncatedTextHeight[");
                            sb3.append(mParams2.LJIIJJI);
                            sb3.append("], halfScreen: ");
                            sb3.append(iRoundToInt2);
                            C1241470iIo.LIZIZ(mensaContext, StringBuilderCache.release(sb3), false);
                            iAbs = iRoundToInt2;
                        }
                        if (C21629519e6.LJJJJI(awemeLIZIZ) && !C21629519e6.LJJJZ(awemeLIZIZ)) {
                            iAbs = (iAbs * 2) / 3;
                        }
                        float lineSpacingExtra = lineHeight + scrollMentionTextView.getLineSpacingExtra();
                        float fRoundToInt = ((MathKt__MathJVMKt.roundToInt(iAbs / lineSpacingExtra) * lineSpacingExtra) - MathKt__MathJVMKt.roundToInt(lineSpacingExtra / 2.0f)) - lineSpacingExtra;
                        int i2 = mParams2.LJIILJJIL;
                        if (i2 != 0 && i2 < fRoundToInt) {
                            iRoundToInt2 = i2;
                        } else {
                            int i3 = mParams2.LJIIJJI;
                            if (i3 != 0 && i3 > fRoundToInt) {
                                iRoundToInt2 = Math.min(iRoundToInt2, i2);
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("computeDescExpandedHeight: bottom[");
                                sb4.append(height);
                                sb4.append("] - top[");
                                sb4.append(iRoundToInt);
                                sb4.append("], approximateHeight[");
                                sb4.append(iAbs);
                                sb4.append("], lineHeightWithLineGap: ");
                                sb4.append(lineSpacingExtra);
                                sb4.append(", preciseHeight[");
                                sb4.append(fRoundToInt);
                                sb4.append(']');
                                String strRelease = StringBuilderCache.release(sb4);
                                z4 = true;
                                C1241470iIo.LIZIZ(mensaContext, strRelease, true);
                                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(fRoundToInt);
                            }
                        }
                    }
                    C1241470iIo.LIZIZ(mensaContext, "computeDescExpandedHeight result: " + iRoundToInt2, z4);
                }
                mParams.LJIILIIL = iRoundToInt2;
            }
            i = mParams.LJIILIIL;
        } else {
            i = mParams.LJIIJJI;
        }
        if (z && i != mParams.LJIILJJIL) {
            z2 = true;
        } else {
            z2 = false;
        }
        mParams.LJIIZILJ = z2;
        Ref.IntRef intRef = new Ref.IntRef();
        ALambdaS547S0200000_22 aLambdaS547S0200000_22 = null;
        if (z) {
            mParams.LJIIL = i;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("onToggleClick -> expand, descComputedExpandedHeight[");
            sb5.append(mParams.LJIILIIL);
            sb5.append("], descFullTextHeight[");
            sb5.append(mParams.LJIILJJIL);
            sb5.append("], descExpandTextHeight[");
            sb5.append(mParams.LJIIL);
            sb5.append("], descTruncatedTextHeight[");
            sb5.append(mParams.LJIIJJI);
            sb5.append("], descFinalHeight[");
            sb5.append(i);
            sb5.append(']');
            C1241470iIo.LIZIZ(mensaContext, StringBuilderCache.release(sb5), true);
            int lineCount = scrollMentionTextView.getLineCount();
            if (!mParams.LJIIZILJ) {
                LJ(scrollMentionTextView, viewGroup, false);
                float width = scrollMentionTextView.getWidth();
                Layout layout = scrollMentionTextView.getLayout();
                if (layout != null) {
                    lineWidth = layout.getLineWidth(lineCount - 1);
                } else {
                    lineWidth = 0.0f;
                }
                float f2 = width - lineWidth;
                if (!mParams.LJJ && !mParams.LJJI) {
                    iLIZLLL = textView.getWidth();
                } else {
                    MensaCommonHelper.LIZ.getClass();
                    iLIZLLL = MensaCommonHelper.LIZLLL(mParams, false, null);
                }
                if (f2 < iLIZLLL) {
                    intRef.element = textView.getMeasuredHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    aLambdaS547S0200000_22 = new ALambdaS547S0200000_22(viewGroup, intRef, 172);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("onToggleClick, prohibit scroll, should paddingBottom ");
                    sb6.append(intRef.element);
                    String strRelease2 = StringBuilderCache.release(sb6);
                    z3 = true;
                    C1241470iIo.LIZIZ(mensaContext, strRelease2, true);
                } else {
                    z3 = true;
                }
                C1241470iIo.LIZIZ(mensaContext, "onToggleClick, prohibit scroll", z3);
            } else {
                LJ(scrollMentionTextView, viewGroup, true);
                intRef.element = textView.getMeasuredHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                aLambdaS547S0200000_22 = new ALambdaS547S0200000_22(viewGroup, intRef, 173);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("onToggleClick, enable scroll, padding: ");
                sb7.append(intRef.element);
                C1241470iIo.LIZIZ(mensaContext, StringBuilderCache.release(sb7), true);
            }
            if (feedItemFragmentVM != null && (mutableLiveData2 = feedItemFragmentVM.L5) != null) {
                mutableLiveData2.postValue(TuplesKt.to(VideoDescConstants$Status.EXPAND_START, Integer.valueOf(mParams.LJIIL)));
            }
        } else {
            LJ(scrollMentionTextView, viewGroup, false);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("onToggleClick -> collapsed, descTruncatedTextHeight[");
            sb8.append(mParams.LJIIJJI);
            sb8.append(']');
            C1241470iIo.LIZIZ(mensaContext, StringBuilderCache.release(sb8), true);
            if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.L5) != null) {
                mutableLiveData.postValue(TuplesKt.to(VideoDescConstants$Status.COLLAPSE_START, Integer.valueOf(mParams.LJIIJJI)));
            }
        }
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.19Rn
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewGroup viewGroup4 = viewGroup3;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(4);
                }
                viewGroup2.setClickable(false);
                scrollMentionTextView.setClickable(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData3;
                MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData4;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    mensaContext.setDescSafely("click", charSequence, true);
                    ViewGroup viewGroup4 = viewGroup;
                    if (viewGroup4.getPaddingBottom() != 0) {
                        viewGroup4.setPadding(viewGroup4.getPaddingLeft(), viewGroup4.getPaddingTop(), viewGroup4.getPaddingRight(), 0);
                    }
                    textView.setText(mParams.LJJIIJZLJL);
                    ScrollMentionTextView scrollMentionTextView2 = scrollMentionTextView;
                    final MensaContext mensaContext2 = mensaContext;
                    TimonTransmit.android_view_View_post(scrollMentionTextView2, new Runnable() { // from class: X.19Ro
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MensaObserverForwarder observerForwarder = mensaContext2.getObserverForwarder();
                            if (observerForwarder != null) {
                                MensaContext mContext = mensaContext2;
                                Intrinsics.checkNotNullParameter(mContext, "mContext");
                                Iterator<C19TB> it = observerForwarder.LIZ.iterator();
                                while (it.hasNext()) {
                                    it.next().LJI(mContext);
                                }
                                C1241470iIo.LIZIZ(mContext, "onCollapse", false);
                            }
                        }
                    });
                    FeedItemFragmentVM feedItemFragmentVM2 = feedItemFragmentVM;
                    if (feedItemFragmentVM2 != null && (mutableLiveData4 = feedItemFragmentVM2.L5) != null) {
                        mutableLiveData4.postValue(TuplesKt.to(VideoDescConstants$Status.COLLAPSED, Integer.valueOf(mParams.LJIIJJI)));
                    }
                    TextView textView2 = textView;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append((Object) mParams.LJJIIJZLJL);
                    sb9.append("按钮");
                    textView2.setContentDescription(StringBuilderCache.release(sb9));
                } else {
                    MensaObserverForwarder observerForwarder = mensaContext.getObserverForwarder();
                    if (observerForwarder != null) {
                        MensaContext mContext = mensaContext;
                        Intrinsics.checkNotNullParameter(mContext, "mContext");
                        Iterator<C19TB> it = observerForwarder.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LJII(mContext);
                        }
                        C1241470iIo.LIZIZ(mContext, "onExpand", false);
                    }
                    FeedItemFragmentVM feedItemFragmentVM3 = feedItemFragmentVM;
                    if (feedItemFragmentVM3 != null && (mutableLiveData3 = feedItemFragmentVM3.L5) != null) {
                        mutableLiveData3.postValue(TuplesKt.to(VideoDescConstants$Status.EXPANDED, Integer.valueOf(mParams.LJIIL)));
                    }
                    TextView textView3 = textView;
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append((Object) mParams.LJJIIJ);
                    sb10.append("按钮");
                    textView3.setContentDescription(StringBuilderCache.release(sb10));
                }
                viewGroup2.setClickable(true);
                scrollMentionTextView.setClickable(true);
                TimonTransmit.android_animation_Animator_removeListener(animation, this);
            }
        };
        FeedLongDescAnimator feedLongDescAnimator = FeedLongDescAnimator.INSTANCE;
        PlatformDescEventListener$onToggleClick$heightAnimate$1 platformDescEventListener$onToggleClick$heightAnimate$1 = new PlatformDescEventListener$onToggleClick$heightAnimate$1(feedLongDescAnimator);
        PlatformDescEventListener$onToggleClick$paddingBottomAnimate$1 platformDescEventListener$onToggleClick$paddingBottomAnimate$1 = new PlatformDescEventListener$onToggleClick$paddingBottomAnimate$1(feedLongDescAnimator);
        PlatformDescEventListener$onToggleClick$playTogether$1 platformDescEventListener$onToggleClick$playTogether$1 = new PlatformDescEventListener$onToggleClick$playTogether$1(feedLongDescAnimator);
        if (z) {
            List<? extends Animator> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(platformDescEventListener$onToggleClick$heightAnimate$1.invoke(scrollMentionTextView, Integer.valueOf(mParams.LJIIJJI), Integer.valueOf(mParams.LJIIL), (Long) 300L, (AnimatorListenerAdapter) null));
            textView.setText(mParams.LJJIIJ);
            if (aLambdaS547S0200000_22 != null && intRef.element != 0) {
                listMutableListOf.add(platformDescEventListener$onToggleClick$paddingBottomAnimate$1.invoke((View) viewGroup, (Integer) 0, Integer.valueOf(intRef.element), (Long) 300L, (AnimatorListenerAdapter) null));
            }
            platformDescEventListener$onToggleClick$playTogether$1.invoke(listMutableListOf, animatorListenerAdapter);
            str = "spread";
        } else {
            List<? extends Animator> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(platformDescEventListener$onToggleClick$heightAnimate$1.invoke(scrollMentionTextView, Integer.valueOf(mParams.LJIIL), Integer.valueOf(mParams.LJIIJJI), (Long) 300L, (AnimatorListenerAdapter) null));
            int paddingBottom = viewGroup.getPaddingBottom();
            if (paddingBottom != 0) {
                listMutableListOf2.add(platformDescEventListener$onToggleClick$paddingBottomAnimate$1.invoke((View) viewGroup, Integer.valueOf(paddingBottom), (Integer) 0, (Long) 300L, (AnimatorListenerAdapter) null));
            }
            platformDescEventListener$onToggleClick$playTogether$1.invoke(listMutableListOf2, animatorListenerAdapter);
            str = "fold";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", (Map<String, String>) C19SF.LIZ(mensaContext, str, null, 12), "com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.PlatformDescEventListener", "com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.PlatformDescEventListener", "onToggleClick", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Ljava/lang/CharSequence;Z)V", "0");
        MensaCommonHelper.LIZ.getClass();
        MensaCommonHelper.LJIILJJIL(mensaContext, z);
        C1318760kJT dataCenter = mensaContext.getDataCenter();
        if (dataCenter != null) {
            dataCenter.bl1(Boolean.valueOf(z), "desc_layout_expand");
        }
        if (z) {
            final int lineHeight2 = scrollMentionTextView.getLineHeight();
            LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.19Pa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final float screenHeight2 = ScreenUtil.INSTANCE.getScreenHeight() * 0.667f;
                    int i4 = i;
                    if (i4 <= lineHeight2 || i4 > screenHeight2) {
                        ExecutorService executorServiceWorkExecutor = LegoExecutor.INSTANCE.workExecutor(false);
                        final MensaContext mensaContext2 = mensaContext;
                        final int i5 = i;
                        final int i6 = lineHeight2;
                        executorServiceWorkExecutor.submit(new Runnable() { // from class: X.19R2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String aid;
                                MensaContext mensaContext3 = mensaContext2;
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("ensureDescHeightOnExpand but value: ");
                                sb9.append(i5);
                                sb9.append(", [");
                                sb9.append(i6);
                                sb9.append(", ");
                                sb9.append(screenHeight2);
                                sb9.append(']');
                                C1241470iIo.LIZJ(mensaContext3, 6, StringBuilderCache.release(sb9));
                                Pair[] pairArr = new Pair[4];
                                Aweme awemeLIZIZ2 = C19RT.LIZIZ(mensaContext2);
                                if (awemeLIZIZ2 != null) {
                                    aid = awemeLIZIZ2.getAid();
                                } else {
                                    aid = null;
                                }
                                pairArr[0] = TuplesKt.to("aid: ", String.valueOf(aid));
                                pairArr[1] = TuplesKt.to("value", String.valueOf(i5));
                                pairArr[2] = TuplesKt.to("min", String.valueOf(i6));
                                pairArr[3] = TuplesKt.to("max", String.valueOf(screenHeight2));
                                EnsureManager.ensureNotReachHere("MensaCollapseHeight", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr));
                            }
                        });
                    }
                }
            });
        }
    }
}
