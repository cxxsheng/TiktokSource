package com.ss.android.ugc.aweme.feed.cocreate;

import X.C097B;
import X.C1025120cfr;
import X.C1073000dv5;
import X.C10W6;
import X.C1318760kJT;
import X.C1670070tS6;
import X.C1670090tS8;
import X.C21620319cc;
import X.C809660Vij;
import X.C810870Vkg;
import X.InterfaceC1659530tB6;
import Y.ACListenerS42S0100000_4;
import Y.AObserverS238S0100000_4;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.ChapterTagPosition;
import com.ss.android.ugc.aweme.feed.denoise.FeedDenoiseCocreatorUIOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public final class FeedCocreateStatusTitlePresenter extends FeedKtAsyncPresenter {
    public static final /* synthetic */ int s = 0;
    public Drawable q;
    public Drawable[] r;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        if (!(qModel instanceof VideoItemParams)) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        LJJJJLL(aweme, videoItemParams.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1025120cfr c1025120cfr = LJJIZ().feedItemFragment;
        if (c1025120cfr == null) {
            return;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        Activity activityP = null;
        if (interfaceC1659530tB6 != null) {
            activityP = interfaceC1659530tB6.getActivityP();
        }
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            ((CoCreateVM) ViewModelProviders.of(fragmentActivity).get(CoCreateVM.class)).a.observe(c1025120cfr, new AObserverS238S0100000_4(this, 19));
        }
    }

    public final void LJJJJLL(Aweme aweme, String str) {
        C1318760kJT c1318760kJT;
        TextPaint paint;
        C1318760kJT c1318760kJT2;
        float f;
        View viewLJJIJL;
        C1318760kJT c1318760kJT3;
        String strRelease;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(aweme, 197));
        if (CoCreatorUtils.LJFF(aweme) && !((Boolean) lazy.getValue()).booleanValue() && C809660Vij.LIZ(aweme, str) != 8) {
            getQuery().LJJIJLIJ(0);
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.d1w);
            TextView textView = (TextView) asyncQueryLJIIJ.LJJIJL();
            if (textView != null) {
                paint = textView.getPaint();
            } else {
                paint = null;
            }
            int iLIZLLL = CoCreatorUtils.LIZLLL(aweme);
            if (iLIZLLL > 0) {
                if (iLIZLLL < 100) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iLIZLLL);
                    sb.append("人共创");
                    strRelease = StringBuilderCache.release(sb);
                } else if (iLIZLLL < 1000) {
                    strRelease = "百人共创";
                } else if (iLIZLLL < 10000) {
                    strRelease = "千人共创";
                } else {
                    strRelease = "万人共创";
                }
                Set<String> set = C097B.LIZ;
                if (!C097B.LIZIZ(LJJIZ().getEventType()) && C1073000dv5.LIZJ(aweme)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(" · 音乐");
                    strRelease = StringBuilderCache.release(sb2);
                }
                asyncQueryLJIIJ.LJJIII(strRelease);
                asyncQueryLJIIJ.LJII(strRelease);
                if (paint != null) {
                    paint.setFakeBoldText(true);
                }
                asyncQueryLJIIJ.LJJIIJ(ResUtilKt.getColor(R.color.ConstTextInverse));
                f = 12.0f;
            } else if (C10W6.LJJ(aweme.getAuthorUid())) {
                asyncQueryLJIIJ.LJJIII("共创邀请中");
                asyncQueryLJIIJ.LJII("共创邀请中");
                if (paint != null) {
                    paint.setFakeBoldText(false);
                }
                asyncQueryLJIIJ.LJJIIJ(ResUtilKt.getColor(R.color.__res_0x7f060096));
                f = 13.0f;
            } else {
                asyncQueryLJIIJ.LJIIL();
                VideoItemParams videoItemParamsLJJIZ = LJJIZ();
                if (videoItemParamsLJJIZ != null && (c1318760kJT2 = videoItemParamsLJJIZ.mDataCenter) != null) {
                    c1318760kJT2.bl1(Boolean.FALSE, "key_co_create_status_title_show_or_hide");
                    return;
                }
                return;
            }
            asyncQueryLJIIJ.LJJIJLIJ(0);
            VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
            if (videoItemParamsLJJIZ2 != null && (c1318760kJT3 = videoItemParamsLJJIZ2.mDataCenter) != null) {
                c1318760kJT3.bl1(Boolean.TRUE, "key_co_create_status_title_show_or_hide");
            }
            asyncQueryLJIIJ.LJJIJ(C1670090tS8.LIZLLL(Float.valueOf(f)), 1);
            C1670070tS6 c1670070tS6LJ = C21620319cc.LIZIZ.LIZJ().LJ();
            if (c1670070tS6LJ != null) {
                int i = c1670070tS6LJ.LIZJ;
                View viewLJJIJL2 = asyncQueryLJIIJ.LJJIJL();
                if (viewLJJIJL2 != null) {
                    viewLJJIJL2.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            asyncQueryLJIIJ.LJFF(new ACListenerS42S0100000_4(this, 251));
            DuxTextView duxTextView = (DuxTextView) asyncQueryLJIIJ.LJJIJL();
            Set<String> set2 = C097B.LIZ;
            if (C097B.LIZIZ(LJJIZ().getEventType())) {
                String eventType = LJJIZ().getEventType();
                if (((Number) FeedDenoiseCocreatorUIOpt.LIZ.getValue()).intValue() == 1 && CollectionsKt___CollectionsKt.contains(C097B.LIZ, eventType)) {
                    String eventType2 = LJJIZ().getEventType();
                    ChapterTagPosition position = ChapterTagPosition.NICKNAME_SUF;
                    Intrinsics.checkNotNullParameter(position, "position");
                    if (C810870Vkg.LIZ(aweme, eventType2, position) == 0) {
                        if (duxTextView != null) {
                            if (this.q == null) {
                                this.q = ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0812e8);
                            }
                            duxTextView.setBackground(this.q);
                            Drawable[] drawableArr = this.r;
                            if (drawableArr != null && drawableArr.length == 4) {
                                duxTextView.setCompoundDrawables(drawableArr[0], drawableArr[1], drawableArr[2], drawableArr[3]);
                            }
                            ImageView imageView = (ImageView) getQuery().LJIIJ(R.id.d1u).LJJIJL();
                            if (imageView != null && imageView.getVisibility() == 0 && (viewLJJIJL = getQuery().LJJIJL()) != null) {
                                imageView.setVisibility(8);
                                imageView.setImageDrawable(null);
                                viewLJJIJL.setBackground(null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (duxTextView == null) {
                    return;
                }
                C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(feedItemFragment), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FeedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1(aweme, this, duxTextView, null), 2, null);
                return;
            }
            return;
        }
        getQuery().LJIIL();
        VideoItemParams videoItemParamsLJJIZ3 = LJJIZ();
        if (videoItemParamsLJJIZ3 != null && (c1318760kJT = videoItemParamsLJJIZ3.mDataCenter) != null) {
            c1318760kJT.bl1(Boolean.FALSE, "key_co_create_status_title_show_or_hide");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJJLI(kotlinx.coroutines.CoroutineScope r25, java.util.List<com.ss.ugc.aweme.CoCreatorStruct> r26, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r27) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitlePresenter.LJJJJLI(kotlinx.coroutines.CoroutineScope, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
