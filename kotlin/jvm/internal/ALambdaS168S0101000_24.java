package kotlin.jvm.internal;

import X.C0UYS;
import X.C1033580ctV;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter;
import com.ss.android.ugc.aweme.search.visualsearch.adapter.VisualSearchHistorySubCardAdapter$deleteItem$1$1;
import com.ss.android.ugc.aweme.search.visualsearch.ui.SearchGridView;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintSpan;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class ALambdaS168S0101000_24 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS168S0101000_24 aLambdaS168S0101000_24) {
        ((CommentFeedImageVHPlayerPresenter) aLambdaS168S0101000_24.l0).k0();
        AssembleScaleView assembleScaleViewM0 = ((CommentFeedImageVHPlayerPresenter) aLambdaS168S0101000_24.l0).m0();
        if (assembleScaleViewM0 != null) {
            ((CommentFeedImageVHPlayerPresenter) aLambdaS168S0101000_24.l0).f0(assembleScaleViewM0, aLambdaS168S0101000_24.i1);
        }
        ((CommentFeedImageVHPlayerPresenter) aLambdaS168S0101000_24.l0).u0(aLambdaS168S0101000_24.i1 - 1);
        ((CommentFeedImageVHPlayerPresenter) aLambdaS168S0101000_24.l0).u0(aLambdaS168S0101000_24.i1 + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS168S0101000_24 aLambdaS168S0101000_24) {
        int iLIZ;
        int i;
        MentionHintHelper mentionHintHelper = (MentionHintHelper) aLambdaS168S0101000_24.l0;
        EditText editText = mentionHintHelper.LIZLLL;
        if (editText != null) {
            int i2 = aLambdaS168S0101000_24.i1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) mentionHintHelper.LIZ());
            if (mentionHintHelper.LIZJ) {
                Context context = editText.getContext();
                if (mentionHintHelper.LIZJ && TiktokSkinHelper.isNightMode()) {
                    i = R.color.__res_0x7f060187;
                } else {
                    i = R.color.__res_0x7f060192;
                }
                iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
            } else {
                Context context2 = editText.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iLIZ = CommentColorUtil.LIZ(context2, R.color.__res_0x7f060198, mentionHintHelper.LJIIIIZZ);
            }
            spannableStringBuilder.setSpan(new MentionHintSpan(iLIZ), 0, mentionHintHelper.LIZ().length(), 33);
            Editable text = editText.getText();
            if (text != null) {
                text.insert(i2 + 1, spannableStringBuilder);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS168S0101000_24 aLambdaS168S0101000_24) {
        if (((C1033580ctV) aLambdaS168S0101000_24.l0).getCount() == 1) {
            C1033580ctV c1033580ctV = (C1033580ctV) aLambdaS168S0101000_24.l0;
            VisualSearchHistoryViewModel visualSearchHistoryViewModel = c1033580ctV.e;
            if (visualSearchHistoryViewModel != null) {
                String id = c1033580ctV.a.get(aLambdaS168S0101000_24.i1).getId();
                Intrinsics.checkNotNull(id);
                int i = aLambdaS168S0101000_24.i1;
                Intrinsics.checkNotNullParameter(id, "id");
                visualSearchHistoryViewModel.b.setValue(new C0UYS(id, i));
            }
        } else {
            C1033580ctV c1033580ctV2 = (C1033580ctV) aLambdaS168S0101000_24.l0;
            String id2 = c1033580ctV2.a.get(aLambdaS168S0101000_24.i1).getId();
            Intrinsics.checkNotNull(id2);
            c1033580ctV2.g = id2;
            C1033580ctV c1033580ctV3 = (C1033580ctV) aLambdaS168S0101000_24.l0;
            c1033580ctV3.h = aLambdaS168S0101000_24.i1;
            if (c1033580ctV3.getCount() % c1033580ctV3.b.getNumColumns() == 1 && c1033580ctV3.h != c1033580ctV3.getCount() - 1) {
                c1033580ctV3.d = true;
                c1033580ctV3.a.add(new ScanHistory("blank", ((ScanHistory) CollectionsKt___CollectionsKt.first((List) c1033580ctV3.a)).getTimestamp(), "", CollectionsKt__CollectionsKt.emptyList(), null));
            }
            C1033580ctV c1033580ctV4 = (C1033580ctV) aLambdaS168S0101000_24.l0;
            c1033580ctV4.c = aLambdaS168S0101000_24.i1;
            c1033580ctV4.notifyDataSetChanged();
            C1033580ctV c1033580ctV5 = (C1033580ctV) aLambdaS168S0101000_24.l0;
            c1033580ctV5.a.remove(aLambdaS168S0101000_24.i1);
            c1033580ctV5.c = -1;
            C1033580ctV c1033580ctV6 = (C1033580ctV) aLambdaS168S0101000_24.l0;
            final SearchGridView searchGridView = c1033580ctV6.b;
            int i2 = aLambdaS168S0101000_24.i1;
            int count = c1033580ctV6.getCount();
            final VisualSearchHistorySubCardAdapter$deleteItem$1$1 visualSearchHistorySubCardAdapter$deleteItem$1$1 = new VisualSearchHistorySubCardAdapter$deleteItem$1$1((C1033580ctV) aLambdaS168S0101000_24.l0);
            searchGridView.getClass();
            ArrayList arrayList = new ArrayList();
            while (i2 < count) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(searchGridView, i2 - searchGridView.getFirstVisiblePosition());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                i2++;
                if (i2 % searchGridView.getNumColumns() == 0) {
                    arrayList.add(SearchGridView.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, (searchGridView.getNumColumns() - 1) * (-viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth()), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight()));
                } else {
                    arrayList.add(SearchGridView.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth(), 0.0f));
                }
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.setDuration(250L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.05Nv
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    searchGridView.setAnimEnd(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    searchGridView.setAnimEnd(true);
                    visualSearchHistorySubCardAdapter$deleteItem$1$1.invoke();
                }
            });
            animatorSet.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S0101000_24(CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = commentFeedImageVHPlayerPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S0101000_24(C1033580ctV c1033580ctV, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1033580ctV;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S0101000_24(MentionHintHelper mentionHintHelper, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = mentionHintHelper;
        this.i1 = i;
    }
}
