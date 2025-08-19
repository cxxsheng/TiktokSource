package com.ss.android.ugc.aweme.header;

import X.C1041280d5v;
import X.C846540X2r;
import X.C951350aks;
import X.InterfaceC1057970dWq;
import Y.ACListenerS59S0100000_22;
import Y.AObjectS78S0200000_22;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes16.dex */
public final class RelatedSearchAdCommentHeaderView extends AbsCommentHeaderView {
    public static final /* synthetic */ int n = 0;
    public String j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10344m;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f25;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.RELATED_SEARCH;
    }

    public final LinearLayout LJJI() {
        return (LinearLayout) this.f10344m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        super.LJIJ();
        if (StringExtKt.isNotNullOrEmpty(this.j)) {
            LJJIFFI("trending_words_show");
        }
    }

    public final String LJJ() {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ != null) {
            if (awemeRawAdLIZIZ.getAdSourceType() == 1) {
                User author = LIZLLL().getAuthor();
                if (author != null && author.isAdFake()) {
                    return "ad_comment_related_search";
                }
                return "ad_comment_related_search_native";
            }
            if (awemeRawAdLIZIZ.isDoubleStock()) {
                return "ad_comment_related_double_stock";
            }
            return "ad_comment_related_dou_plus";
        }
        return "ad_comment_related_dou_plus";
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        FragmentActivity fragmentActivity;
        CommentColorMode commentColorModeYk1;
        int i;
        int i2;
        int i3;
        int i4;
        Context context = this.a;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJJI());
            LJJI().setVisibility(8);
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity);
            if (commentColorViewModelLIZIZ != null) {
                commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1();
            } else {
                commentColorModeYk1 = null;
            }
            DuxTextView duxTextView = new DuxTextView(this.a, null, 0);
            duxTextView.setTextSize(15.0f);
            if (commentColorModeYk1 == null) {
                i = -1;
            } else {
                i = C846540X2r.LIZ[commentColorModeYk1.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    i2 = R.color.__res_0x7f0601f4;
                } else {
                    i2 = R.color.Secondary;
                }
            } else {
                i2 = R.color.__res_0x7f0601f2;
            }
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), i2));
            Drawable drawable = ContextCompat.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f085584);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), i2));
                float f = 20;
                drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            duxTextView.setCompoundDrawables(null, null, drawable, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-2, (int) UIUtils.dip2Px(duxTextView.getContext(), 32.0f)));
            duxTextView.setGravity(17);
            duxTextView.setSingleLine(true);
            duxTextView.setMaxLines(1);
            duxTextView.setEllipsize(TextUtils.TruncateAt.END);
            ((C951350aks) ViewModelProviders.of(fragmentActivity).get(C951350aks.class)).a.observe(fragmentActivity, new AObjectS78S0200000_22(this, duxTextView, 10), true);
            LinearLayout linearLayoutLJJI = LJJI();
            DuxTextView duxTextView2 = new DuxTextView(this.a, null, 0);
            duxTextView2.setText("大家都在搜：");
            duxTextView2.setTextSize(15.0f);
            if (commentColorModeYk1 != null && (i4 = C846540X2r.LIZ[commentColorModeYk1.ordinal()]) != 1 && i4 == 2) {
                i3 = R.color.__res_0x7f060097;
            } else {
                i3 = R.color.__res_0x7f06028c;
            }
            Context context2 = duxTextView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (commentColorModeYk1 == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
            duxTextView2.setTextColor(CommentColorUtil.LIZ(context2, i3, commentColorModeYk1));
            duxTextView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
            linearLayoutLJJI.addView(duxTextView2);
            LJJI().addView(duxTextView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS59S0100000_22(this, 41));
        }
    }

    public final void LJJIFFI(String str) {
        Long creativeId;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("words_source", LJJ()), TuplesKt.to("words_content", this.j), TuplesKt.to("group_id", this.k), TuplesKt.to("search_position", LJIIIZ().getEventType()), TuplesKt.to("enter_group_id", LIZLLL().getGroupId()));
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            mapMutableMapOf.put("ad_creative_id", String.valueOf(creativeId.longValue()));
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ2 != null) {
            mapMutableMapOf.put("words_show_time", String.valueOf(awemeRawAdLIZIZ2.getSearchWordsSugSeconds()));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.header.RelatedSearchAdCommentHeaderView", "com.ss.android.ugc.aweme.header.RelatedSearchAdCommentHeaderView", "sendLog", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedSearchAdCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = "";
        this.k = "";
        this.f10344m = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 742));
    }
}
