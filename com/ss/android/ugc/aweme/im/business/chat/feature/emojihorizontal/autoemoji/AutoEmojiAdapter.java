package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C08TK;
import X.C1435805cv;
import X.C1734760v8R;
import X.C1735370v9Q;
import X.C1735400v9T;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1752580vbB;
import X.C1752590vbC;
import X.C2143108La;
import X.C555440Ljf;
import Y.ASListenerS23S0100000_34;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiAdapter;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class AutoEmojiAdapter extends RecyclerView.Adapter<AutoEmojiViewHolder> {
    public Function0<Unit> a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(314));
    public boolean c;
    public RecyclerView d;
    public C1735400v9T e;
    public C1735370v9Q f;
    public int g;
    public C08TK h;
    public int i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 0;
    }

    public final List<C1734760v8R> getData() {
        return (List) this.b.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getData().size();
    }

    public final List<C1734760v8R> LLLLIL() {
        int i = this.g;
        if (i > 0 && i + 1 <= getData().size()) {
            return getData().subList(0, this.g + 1);
        }
        return new ArrayList();
    }

    public final String LLLLJI() {
        if (C1748690vUu.LIZIZ(getData()) && getData().size() > 0) {
            return getData().get(0).LJIIL;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new ASListenerS23S0100000_34(this, 4));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AutoEmojiViewHolder holder = (AutoEmojiViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C08TK c08tk = holder.a;
        if (c08tk != null) {
            c08tk.LIZ(holder.c, holder.getAdapterPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = AutoEmojiViewHolder.e;
        C08TK c08tk = this.h;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18ff, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new AutoEmojiViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c08tk);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) throws Resources.NotFoundException {
        final String str;
        int iIntValue;
        int iIntValue2;
        int i2;
        C1752580vbB c1752580vbBLJFF;
        GenericDraweeHierarchy hierarchy;
        AutoEmojiViewHolder viewHolder2 = (AutoEmojiViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        C1734760v8R data = getData().get(i);
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        viewHolder2.c = data;
        viewHolder2.d = this;
        UrlModel urlModelLJFF = data.LJFF();
        if (urlModelLJFF != null) {
            Context context = viewHolder2.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            int dimensionPixelSize = ((ContextThemeWrapper) context).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706e3);
            Integer width = urlModelLJFF.getWidth();
            if (width != null) {
                iIntValue = width.intValue();
            } else {
                iIntValue = 0;
            }
            Integer height = urlModelLJFF.getHeight();
            if (height != null) {
                iIntValue2 = height.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (iIntValue != 0 && iIntValue2 != 0) {
                i2 = (iIntValue * dimensionPixelSize) / iIntValue2;
            } else {
                i2 = dimensionPixelSize;
            }
            Pair pair = new Pair(Integer.valueOf(i2), Integer.valueOf(dimensionPixelSize));
            ViewGroup.LayoutParams layoutParams = viewHolder2.h2().getLayoutParams();
            layoutParams.height = ((Number) pair.getSecond()).intValue();
            layoutParams.width = ((Number) pair.getFirst()).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder2.h2(), layoutParams);
            Pair pair2 = new Pair(urlModelLJFF.getWidth(), urlModelLJFF.getHeight());
            if (EmojiServiceProxy.get().LJIIJ("emoji_search")) {
                c1752580vbBLJFF = EmojiServiceProxy.get().LJFF(new C1752590vbC("emoji_search", data.LJII(), Boolean.FALSE, "gif", false, null, false, null, null, 1008));
            } else {
                c1752580vbBLJFF = null;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(viewHolder2.h2());
            c555440Ljf.LIZ.setUrlModel(urlModelLJFF);
            c555440Ljf.LIZ.setFrescoDisplayListener(c1752580vbBLJFF);
            Object first = pair2.getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
            c555440Ljf.LIZ.LJFF = ((Number) first).intValue();
            Object second = pair2.getSecond();
            Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
            int iIntValue3 = ((Number) second).intValue();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = iIntValue3;
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ("emoji_search");
            c555440Ljf.LIZ.setAutoPlayAnimations(true);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            float fLJ = DuxUnitExtensionKt.LJ(6);
            C2143108La.LIZ(fLJ, viewHolder2.h2(), true);
            RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(fLJ);
            RemoteImageView remoteImageViewH2 = viewHolder2.h2();
            if (remoteImageViewH2 != null && (hierarchy = remoteImageViewH2.getHierarchy()) != null) {
                hierarchy.setRoundingParams(roundingParamsFromCornersRadius);
            }
            RemoteImageView remoteImageViewH22 = viewHolder2.h2();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114045));
            sb.append(i + 1);
            C1435805cv.LIZIZ(remoteImageViewH22, StringBuilderCache.release(sb));
        }
        C1735400v9T c1735400v9T = this.e;
        if (c1735400v9T != null && !c1735400v9T.LIZIZ && (str = c1735400v9T.LIZ) != null) {
            TimonTransmit.android_view_View_post(viewHolder2.itemView, new Runnable() { // from class: X.0v9E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager;
                    LinearLayoutManager linearLayoutManager;
                    C1735400v9T c1735400v9T2;
                    RecyclerView recyclerView = this.a.d;
                    String str2 = null;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        int i3 = i;
                        String str3 = str;
                        AutoEmojiAdapter autoEmojiAdapter = this.a;
                        if (linearLayoutManager.findLastVisibleItemPosition() == i3) {
                            C1735400v9T c1735400v9T3 = autoEmojiAdapter.e;
                            if (c1735400v9T3 != null) {
                                str2 = c1735400v9T3.LIZ;
                            }
                            if (Intrinsics.areEqual(str3, str2) && (c1735400v9T2 = autoEmojiAdapter.e) != null && !c1735400v9T2.LIZIZ) {
                                c1735400v9T2.LIZIZ = true;
                                C1735370v9Q c1735370v9Q = autoEmojiAdapter.f;
                                if (c1735370v9Q != null) {
                                    c1735370v9Q.LIZIZ(autoEmojiAdapter.LLLLJI());
                                }
                            }
                        }
                    }
                }
            });
        }
    }
}
