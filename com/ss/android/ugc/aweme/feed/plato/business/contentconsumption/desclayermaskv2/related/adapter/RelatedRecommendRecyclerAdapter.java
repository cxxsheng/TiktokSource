package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.adapter;

import X.AbstractC1334170kiK;
import X.C1044620dBJ;
import X.C1229530hzY;
import X.C1230400i0x;
import X.C1230420i0z;
import X.C1230460i13;
import X.C1419105aE;
import X.C21629519e6;
import X.InterfaceC1230500i17;
import Y.AObserverS256S0100000_26;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelatedRecLabel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.adapter.RecycleViewParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.adapter.RelatedRecommendRecyclerAdapter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RelatedRecommendRecyclerAdapter extends AbstractC1334170kiK {
    public List<? extends Object> A;
    public int B;
    public int C;
    public List<? extends Object> D;
    public final C1230460i13 E;
    public final C1229530hzY v;
    public final C1230400i0x w;
    public final RecycleViewParams x;
    public final Fragment y;
    public InterfaceC1230500i17 z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.D.size();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (CollectionsKt___CollectionsKt.getOrNull(this.D, i) instanceof Aweme) {
            return 0;
        }
        return -2;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        InterfaceC1230500i17 interfaceC1230500i17 = this.z;
        if (interfaceC1230500i17 != null) {
            interfaceC1230500i17.LIZ(holder);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onShowFooterChanged(final boolean z) {
        super.onShowFooterChanged(z);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RelatedRecommendRecyclerAdapter_onShowFooterChanged");
        transmitHandler.post(new Runnable() { // from class: X.0i15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    this.notifyItemInserted(r1.getItemCount() - 1);
                } else {
                    RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter = this;
                    relatedRecommendRecyclerAdapter.notifyItemRemoved(relatedRecommendRecyclerAdapter.getItemCount());
                }
            }
        });
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof C1230420i0z) {
            ((C1230420i0z) holder).s.unBind();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0811, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C1230420i0z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y, this.x);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0811, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C1230420i0z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.y, this.x);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Aweme aweme;
        String nickname;
        String str;
        UrlModel avatarThumb;
        QLiveData<Integer> qLiveData;
        if (viewHolder instanceof C1230420i0z) {
            C1230420i0z c1230420i0z = (C1230420i0z) viewHolder;
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.D, i);
            RecycleViewParams.ColorStyle colorStyle = null;
            if (orNull instanceof Aweme) {
                aweme = (Aweme) orNull;
            } else {
                aweme = null;
            }
            RecycleViewParams params = this.x;
            C1229530hzY c1229530hzY = this.v;
            C1230400i0x c1230400i0x = this.w;
            c1230420i0z.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            RecycleViewParams recycleViewParams = c1230420i0z.b;
            if (recycleViewParams != null) {
                colorStyle = recycleViewParams.LIZIZ;
            }
            if (colorStyle == RecycleViewParams.ColorStyle.LIGHT) {
                c1230420i0z.c.setTextColor(C1044620dBJ.LJJJJLL(R.color.TextReverse));
                c1230420i0z.f.setTextColor(C1044620dBJ.LJJJJLL(R.color.__res_0x7f0601c0));
                c1230420i0z.j.setTextColor(C1044620dBJ.LJJJJLL(R.color.__res_0x7f0601c0));
                ImageView imageView = c1230420i0z.k;
                StateListDrawable stateListDrawable = new StateListDrawable();
                int iLJJJJLL = C1044620dBJ.LJJJJLL(R.color.__res_0x7f0601c0);
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                stateListDrawable.addState(new int[]{-16842913}, DrawableDslKt.tintDrawable(iLJJJJLL, ContextCompat.getDrawable(appContextManager.getApplicationContext(), R.drawable.__res_0x7f082cff)));
                stateListDrawable.addState(new int[]{android.R.attr.state_selected}, ContextCompat.getDrawable(appContextManager.getApplicationContext(), R.drawable.__res_0x7f0814bc));
                imageView.setImageDrawable(stateListDrawable);
            }
            c1230420i0z.o = aweme;
            c1230420i0z.p = c1229530hzY;
            c1230420i0z.q = c1230400i0x;
            c1230420i0z.n = params;
            if (aweme != null) {
                if (c1229530hzY != null && (qLiveData = c1229530hzY.j) != null) {
                    qLiveData.observe(c1230420i0z.a, new AObserverS256S0100000_26(c1230420i0z, 24), true);
                }
                TextView textView = c1230420i0z.f;
                User author = aweme.getAuthor();
                if (author == null || (nickname = author.getNickname()) == null) {
                    nickname = "";
                }
                textView.setText(nickname);
                User author2 = aweme.getAuthor();
                if (author2 != null && (avatarThumb = author2.getAvatarThumb()) != null) {
                    FrescoHelper.LJIIJJI(avatarThumb, c1230420i0z.d);
                }
                c1230420i0z.d.setContentDescription(c1230420i0z.f.getText());
                RelatedRecLabel relatedRecLabel = aweme.relatedRecLabel;
                if (relatedRecLabel != null && (str = relatedRecLabel.text) != null && str.length() != 0) {
                    ViewExtensionsKt.LJIIIIZZ(c1230420i0z.i);
                    ViewExtensionsKt.LJIIIIZZ(c1230420i0z.g);
                    c1230420i0z.g.setText(relatedRecLabel.text);
                    int i2 = relatedRecLabel.relationType;
                    if (i2 != 3) {
                        if (i2 != 4) {
                            ViewExtensionsKt.makeGone(c1230420i0z.h);
                        } else {
                            ViewExtensionsKt.LJIIIIZZ(c1230420i0z.h);
                            c1230420i0z.h.setImageResource(R.drawable.__res_0x7f082dbe);
                        }
                    } else {
                        ViewExtensionsKt.LJIIIIZZ(c1230420i0z.h);
                        c1230420i0z.h.setImageResource(R.drawable.__res_0x7f082f0c);
                    }
                } else {
                    ViewExtensionsKt.makeGone(c1230420i0z.i);
                }
                if (C21629519e6.LJJJIL(aweme)) {
                    c1230420i0z.l.setVisibility(0);
                }
                c1230420i0z.s.LIZ(aweme, Integer.valueOf(c1230420i0z.getAdapterPosition()));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0i13] */
    public RelatedRecommendRecyclerAdapter(C1229530hzY c1229530hzY, C1230400i0x c1230400i0x, RecycleViewParams params, Fragment fragment) {
        QLiveData<DetailPagePanelFlow> qLiveData;
        DetailPagePanelFlow value;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = c1229530hzY;
        this.w = c1230400i0x;
        this.x = params;
        this.y = fragment;
        this.A = CollectionsKt__CollectionsKt.emptyList();
        this.C = -1;
        this.D = CollectionsKt__CollectionsKt.emptyList();
        this.E = new DiffUtil.Callback() { // from class: X.0i13
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.a.D.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.A.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a.A, i);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.a.D, i2);
                if ((orNull instanceof Aweme) && (orNull2 instanceof Aweme)) {
                    if (Intrinsics.areEqual(orNull, orNull2)) {
                        return true;
                    }
                    String aid = ((Aweme) orNull).getAid();
                    if (aid == null) {
                        aid = null;
                    }
                    return Intrinsics.areEqual(aid, ((Aweme) orNull2).getAid());
                }
                return false;
            }
        };
        if (c1229530hzY != null && (qLiveData = c1229530hzY.l) != null && (value = qLiveData.getValue()) != null) {
            value.ol1().observe(fragment, new C1419105aE(new ALambdaS499S0200000_26(this, value, 31)));
        }
    }
}
