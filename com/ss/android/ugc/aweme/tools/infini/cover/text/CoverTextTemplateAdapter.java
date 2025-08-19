package com.ss.android.ugc.aweme.tools.infini.cover.text;

import X.C08QO;
import X.C08QP;
import X.C0UB5;
import X.C2290308rS;
import X.C703150RbK;
import X.C772240UAx;
import Y.ACListenerS2S0301000_4;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CoverTextTemplateAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int e = 0;
    public final LiveData<Integer> a;
    public final C08QO b;
    public final List<Effect> c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 1001;
        }
        if (i == ((ArrayList) this.c).size() - 1) {
            return 1002;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0UB4
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.getItemViewType(i) == 1001) {
                        return ((GridLayoutManager) layoutManager).getSpanCount();
                    }
                    return 1;
                }
            });
        }
    }

    public CoverTextTemplateAdapter(LiveData<Integer> selectPosition, C08QO listener) {
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = selectPosition;
        this.b = listener;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1001) {
            if (i != 1002) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dd2, parent, false);
                int i2 = C772240UAx.LIZ;
                int i3 = ((parent.getResources().getDisplayMetrics().widthPixels - (C772240UAx.LIZ * 5)) - C772240UAx.LIZJ) / 4;
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                layoutParams.width = i3;
                layoutParams.height = i3;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C08QP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            final LinearLayout linearLayout = new LinearLayout(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, 80));
            return new RecyclerView.ViewHolder(linearLayout) { // from class: X.0UB5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(linearLayout);
                    Intrinsics.checkNotNullParameter(linearLayout, "view");
                }
            };
        }
        final LinearLayout linearLayout2 = new LinearLayout(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new ViewGroup.LayoutParams(-1, 50));
        return new RecyclerView.ViewHolder(linearLayout2) { // from class: X.0UB5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(linearLayout2);
                Intrinsics.checkNotNullParameter(linearLayout2, "view");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String str;
        UrlModel icon_url;
        List<String> url_list;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof C0UB5) && (holder instanceof C08QP)) {
            Effect effect = (Effect) ((ArrayList) this.c).get(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS2S0301000_4(i, this, effect, holder, 22));
            C08QP c08qp = (C08QP) holder;
            c08qp.a.setVisibility(0);
            if (effect != null && (icon_url = effect.getIcon_url()) != null && (url_list = icon_url.getUrl_list()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list);
            } else {
                str = null;
            }
            AVFrescoHelper.bindImage(c08qp.a, str);
            SimpleDraweeView simpleDraweeView = c08qp.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(effect.getName());
            sb.append(holder.itemView.getContext().getString(R.string.__res_0x7f110e92));
            simpleDraweeView.setContentDescription(StringBuilderCache.release(sb));
            LiveData<Integer> liveData = this.a;
            Context context = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZJ = C703150RbK.LIZJ(context);
            Intrinsics.checkNotNull(activityLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            liveData.observe((ComponentActivity) activityLIZJ, new C2290308rS(new ALambdaS110S0101000_4(i, holder, 16)));
        }
    }

    public final void LLLLIL(List<? extends Effect> list, boolean z) {
        if (list != null && (!list.isEmpty())) {
            ((ArrayList) this.c).clear();
            ((ArrayList) this.c).add(new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null));
            ((ArrayList) this.c).addAll(list);
            ((ArrayList) this.c).add(new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null));
            this.d = z;
        }
    }
}
