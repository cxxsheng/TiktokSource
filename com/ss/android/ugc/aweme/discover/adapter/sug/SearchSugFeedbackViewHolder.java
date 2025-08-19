package com.ss.android.ugc.aweme.discover.adapter.sug;

import X.InterfaceC1165160gJj;
import Y.ACListenerS36S1100000_26;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugFeedbackViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchSugFeedbackViewHolder extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final /* synthetic */ int h = 0;
    public final List<SearchSugEntity> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public String e;
    public final int f;
    public long g;

    public final SearchEnterParam j2() {
        return (SearchEnterParam) this.d.getValue();
    }

    public static final void h2(SearchSugFeedbackViewHolder searchSugFeedbackViewHolder, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = ((View) searchSugFeedbackViewHolder.b.getValue()).getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) searchSugFeedbackViewHolder.b.getValue(), layoutParams);
    }

    public static final void i2(SearchSugFeedbackViewHolder searchSugFeedbackViewHolder, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = ((View) searchSugFeedbackViewHolder.c.getValue()).getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) searchSugFeedbackViewHolder.c.getValue(), layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchSugFeedbackViewHolder(View itemView, SearchIntermediateViewModel intermediateViewModel, List<? extends SearchSugEntity> sugList) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(intermediateViewModel, "intermediateViewModel");
        Intrinsics.checkNotNullParameter(sugList, "sugList");
        this.a = sugList;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(itemView, 52));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 399));
        this.c = lazy;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(itemView, 51));
        this.e = "";
        this.f = 1000;
        DrawableCompat.setTint(((ImageView) lazy.getValue()).getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
        float fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
        if (fontScale >= 1.3f) {
            float f = 16;
            i2(this, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            h2(this, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else if (fontScale >= 1.15f) {
            float f2 = 12;
            i2(this, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            h2(this, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 66, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            float f3 = 12;
            i2(this, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            h2(this, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    @Override // X.InterfaceC1165160gJj
    public final void LLFZ(int i, SearchSugEntity searchSugEntity, String str, String str2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.b.getValue(), new ACListenerS36S1100000_26(this, str2, 0));
        TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0gKq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String enterSearchFrom;
                SearchSugFeedbackViewHolder searchSugFeedbackViewHolder = this.a;
                searchSugFeedbackViewHolder.getClass();
                JSONObject jSONObject = new JSONObject();
                SearchEnterParam searchEnterParamJ2 = searchSugFeedbackViewHolder.j2();
                String groupId = null;
                if (searchEnterParamJ2 != null) {
                    enterSearchFrom = searchEnterParamJ2.getEnterSearchFrom();
                } else {
                    enterSearchFrom = null;
                }
                jSONObject.put("enter_from", enterSearchFrom);
                SearchEnterParam searchEnterParamJ22 = searchSugFeedbackViewHolder.j2();
                if (searchEnterParamJ22 != null) {
                    groupId = searchEnterParamJ22.getGroupId();
                }
                jSONObject.put("group_id", groupId);
                jSONObject.put("page_name", "sug");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_recom_feedback_show", jSONObject, "com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugFeedbackViewHolder", "com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugFeedbackViewHolder", "sendShowLog", "()V", "0");
            }
        });
    }
}
