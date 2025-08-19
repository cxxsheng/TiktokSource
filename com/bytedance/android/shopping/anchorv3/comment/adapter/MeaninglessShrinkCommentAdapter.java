package com.bytedance.android.shopping.anchorv3.comment.adapter;

import X.AbstractC342640DOp;
import X.C15T2;
import X.C15TG;
import X.C15TZ;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.abtest.SettingKeys;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.adapter.MeaninglessShrinkCommentAdapter;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class MeaninglessShrinkCommentAdapter extends AbstractC342640DOp {
    public final Function0<Unit> A;

    /* renamed from: t, reason: collision with root package name */
    public final RecyclerView f7004t;
    public final CommentViewModel u;
    public final List<Object> v;
    public int w;
    public final Function2<Integer, Integer, Unit> x;
    public Function0<Unit> y;
    public boolean z;

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.v).size() + 1;
    }

    @Override // X.AbstractC342640DOp, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        C15T2 c15t2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof C15T2) && (c15t2 = (C15T2) holder) != null) {
            c15t2.onViewDetachedFromWindow();
        }
    }

    public MeaninglessShrinkCommentAdapter(RecyclerView recyclerView, CommentViewModel viewModel) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f7004t = recyclerView;
        this.u = viewModel;
        this.v = new ArrayList();
        this.w = -1;
        this.x = new ALambdaS979S0100000_42(this, 2);
        this.A = new ALambdaS873S0100000_42(this, 12);
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d0a, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.15UI
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.haj);
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.g7r);
                    JSONObject jsonObject = JsonUtilKt.toJsonObject(SettingKeys.getSHRINK_MEANINGLESS_COMMENT_EXPLAIN());
                    textView.setText(JSONObjectProtectorUtils.getString(jsonObject, "why"));
                    textView2.setText(JSONObjectProtectorUtils.getString(jsonObject, "explain"));
                }
            };
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C15T2(new C15TZ(context));
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, final int i) throws Exception {
        C15T2 c15t2;
        C15T2 c15t22;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i != 0) {
            boolean z = holder instanceof C15T2;
            if (z && (c15t22 = (C15T2) holder) != null) {
                Object obj = ((ArrayList) this.v).get(i - 1);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO");
                CommentNodeVO commentNodeVO = (CommentNodeVO) obj;
                CommentViewModel mViewModel = this.u;
                Function2<Integer, Integer, Unit> function2 = this.x;
                Function0<Unit> function0 = this.A;
                int i2 = C15T2.b;
                Intrinsics.checkNotNullParameter(commentNodeVO, "commentNodeVO");
                Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
                c15t22.a.LIZIZ(commentNodeVO, mViewModel, function2, function0, null);
            }
            if (this.w == -1 && z && (c15t2 = (C15T2) holder) != null && TimonTransmit.android_view_View_post(c15t2.a, new C15TG(c15t2))) {
                this.w = i;
            }
        }
        if (!this.z) {
            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.15TA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayoutManager linearLayoutManager;
                    RecyclerView.LayoutManager layoutManager = this.a.f7004t.getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        int i3 = i;
                        MeaninglessShrinkCommentAdapter meaninglessShrinkCommentAdapter = this.a;
                        if (linearLayoutManager.findLastVisibleItemPosition() == i3 && !meaninglessShrinkCommentAdapter.z) {
                            meaninglessShrinkCommentAdapter.z = true;
                            Function0<Unit> function02 = meaninglessShrinkCommentAdapter.y;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    }
                }
            });
        }
    }
}
