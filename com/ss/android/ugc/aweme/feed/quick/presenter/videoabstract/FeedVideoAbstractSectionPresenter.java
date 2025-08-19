package com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract;

import X.C0W41;
import X.C1076070e02;
import X.C792870Uwk;
import X.C809480ViR;
import X.ViewTreeObserverOnGlobalLayoutListenerC809510ViU;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ImageSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS127S0400000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class FeedVideoAbstractSectionPresenter extends BaseFeedVideoAbstractPresenter {
    public RecyclerView A;
    public final NextLiveData<Integer> B = new NextLiveData<>();
    public final C809480ViR C = new C809480ViR(this);
    public ViewTreeObserverOnGlobalLayoutListenerC809510ViU D;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class SectionStatus {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ SectionStatus[] $VALUES;
            public static final SectionStatus LIVE;
            public static final SectionStatus PLAY;

            public static EnumEntries<SectionStatus> getEntries() {
                return $ENTRIES;
            }

            public static SectionStatus[] values() {
                return (SectionStatus[]) $VALUES.clone();
            }

            static {
                SectionStatus sectionStatus = new SectionStatus("PLAY", 0);
                PLAY = sectionStatus;
                SectionStatus sectionStatus2 = new SectionStatus("LIVE", 1);
                LIVE = sectionStatus2;
                SectionStatus[] sectionStatusArr = {sectionStatus, sectionStatus2};
                $VALUES = sectionStatusArr;
                $ENTRIES = EnumEntriesKt.enumEntries(sectionStatusArr);
            }

            public static SectionStatus valueOf(String str) {
                return (SectionStatus) Enum.valueOf(SectionStatus.class, str);
            }

            public SectionStatus(String str, int i) {
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        C1076070e02.LIZJ("search_abstract_section", null);
        RecyclerView recyclerView = this.A;
        if (recyclerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), this.D);
            this.D = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        final RecyclerView recyclerView;
        LJJJJLL("show");
        if (C0W41.LIZ(LJJIZ().getAweme()) && (recyclerView = (RecyclerView) getQuery().LJIIJ(R.id._4b3_res_0x7f0ac4fb).LJJIJL()) != null) {
            this.A = recyclerView;
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0ViT
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v1, types: [X.0ViU] */
                @Override // java.lang.Runnable
                public final void run() {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    FeedVideoAbstractSectionPresenter feedVideoAbstractSectionPresenter = this.a;
                    if (feedVideoAbstractSectionPresenter.D == null) {
                        final RecyclerView recyclerView2 = recyclerView;
                        feedVideoAbstractSectionPresenter.D = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ViU
                            /* JADX WARN: Type inference failed for: r2v0, types: [T, android.graphics.Rect, java.lang.Object] */
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                ?? LIZ = C1076070e02.LIZ(recyclerView2);
                                C1076070e02.LIZJ("search_abstract_section", LIZ);
                                Rect rect = objectRef.element;
                                if (rect != null && Intrinsics.areEqual(rect, (Object) LIZ)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(recyclerView2.getViewTreeObserver(), this);
                                    objectRef.element = null;
                                }
                                objectRef.element = LIZ;
                            }
                        };
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), this.a.D);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter
    public final void LJJJLIIL(FeedPlayProgressParam param) {
        VideoAbstract videoAbstract;
        List<VideoAbstractSections> sections;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(param, "param");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (videoAbstract = awemeLJJIJLIJ.videoAbstract) != null && (sections = videoAbstract.getSections()) != null) {
            float fLJFF = (param.LJFF() / 100) * param.LIZLLL();
            int size = sections.size();
            for (int i = 0; i < size; i++) {
                VideoAbstractSections videoAbstractSections = sections.get(i);
                if (fLJFF >= videoAbstractSections.getJumpTime() && fLJFF < videoAbstractSections.getEndTime()) {
                    Integer value = this.B.getValue();
                    if (value == null || value.intValue() != i) {
                        this.B.setValue(Integer.valueOf(i));
                        RecyclerView recyclerView = this.A;
                        final Context context = null;
                        if (recyclerView != null) {
                            layoutManager = recyclerView.getLayoutManager();
                        } else {
                            layoutManager = null;
                        }
                        if (!(layoutManager instanceof LinearLayoutManager)) {
                            layoutManager = null;
                        }
                        RecyclerView recyclerView2 = this.A;
                        if (recyclerView2 != null) {
                            context = recyclerView2.getContext();
                        }
                        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0ViW
                            @Override // androidx.recyclerview.widget.LinearSmoothScroller
                            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                                return i4 - i2;
                            }

                            @Override // androidx.recyclerview.widget.LinearSmoothScroller
                            public final int getVerticalSnapPreference() {
                                return -1;
                            }
                        };
                        linearSmoothScroller.setTargetPosition(i);
                        if (layoutManager != null) {
                            layoutManager.startSmoothScroll(linearSmoothScroller);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            Integer value2 = this.B.getValue();
            if (value2 != null && value2.intValue() == -1) {
                return;
            }
            this.B.setValue(-1);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme awemeLJJIJLIJ;
        Fragment fragment;
        VideoAbstract videoAbstract;
        List<VideoAbstractSections> sections;
        boolean z;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        this.z = 1;
        this.q = getQContext().context();
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (awemeLJJIJLIJ = LJJIJLIJ()) != null && (fragment = videoItemParams.fragment) != null && !fragment.isDetached() && fragment.isAdded() && (videoAbstract = awemeLJJIJLIJ.videoAbstract) != null && (sections = videoAbstract.getSections()) != null) {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            for (VideoAbstractSections videoAbstractSections : sections) {
                String strLIZ = C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) videoAbstractSections.getJumpTime()), false);
                String title = videoAbstractSections.getTitle();
                String contentText = videoAbstractSections.getContentText();
                if (title != null && title.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                String strRelease = "";
                if (!z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(StringsKt__StringsJVMKt.replace$default(title, "\n", " ", false, 4, (Object) null));
                    strRelease = StringBuilderCache.release(sb);
                    if (contentText != null && contentText.length() != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append((char) 65292);
                        sb2.append(StringsKt__StringsJVMKt.replace$default(contentText, "\n", " ", false, 4, (Object) null));
                        strRelease = StringBuilderCache.release(sb2);
                    }
                } else if (contentText != null && contentText.length() != 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("");
                    sb3.append(StringsKt__StringsJVMKt.replace$default(contentText, "\n", " ", false, 4, (Object) null));
                    strRelease = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strLIZ);
                sb4.append(' ');
                sb4.append(strRelease);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb4));
                spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new StyleSpan(1), 0, strLIZ.length(), 33);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(0);
                Rect rect = new Rect();
                rect.top = 0;
                rect.left = 0;
                rect.bottom = 0;
                rect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                shapeDrawable.setBounds(rect);
                spannableStringBuilder.setSpan(new ImageSpan(shapeDrawable), strLIZ.length(), strLIZ.length() + 1, 33);
                if (sections.size() == 1) {
                    iRoundToInt = UIUtils.getScreenWidth(this.q) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 125, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 197, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                this.z = Math.max(this.z, new StaticLayout(spannableStringBuilder, textPaint, iRoundToInt, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount());
            }
            this.z = Math.min(this.z, 2);
            C809480ViR c809480ViR = this.C;
            c809480ViR.c = awemeLJJIJLIJ;
            c809480ViR.d = videoItemParams;
            getQuery().LJJ(new ALambdaS127S0400000_4(fragment, (Fragment) this, (FeedVideoAbstractSectionPresenter) sections, (List<VideoAbstractSections>) videoItemParams, (VideoItemParams) 2));
        }
    }
}
