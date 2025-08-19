package com.ss.android.ugc.aweme.chapter.detailbutton;

import X.C0CVR;
import X.C1051150dLq;
import X.C1075930dzo;
import X.C2082707z4;
import X.C808802z5;
import X.C870700Xyz;
import X.InterfaceC1051180dLt;
import Y.ACListenerS25S0300000_24;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class VideoChapterAdapter extends RecyclerView.Adapter<C1075930dzo> implements InterfaceC1051180dLt {
    public final SearchVideoChapterBottomBtnPresenter a;
    public final List<ChapterInfo> b;
    public Aweme c;
    public DmtToast d;
    public VideoItemParams e;
    public final Lazy f;
    public Function0<Unit> g;
    public boolean h;

    @Override // X.InterfaceC1051180dLt
    public final Function1<Boolean, Unit> LJJJJL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C1051150dLq, Unit> LLFZ() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLIIZ() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLLJIL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C0CVR, Unit> LLLLJ() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLLZZIL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLZL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> f() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C2082707z4, Unit> LL() {
        return new ALambdaS928S0100000_44(this, 55);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public VideoChapterAdapter(SearchVideoChapterBottomBtnPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        this.b = new ArrayList();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 193));
    }

    public final void LLLLIL(List<? extends ChapterInfo> list) {
        ((ArrayList) this.b).clear();
        if (list != null && !list.isEmpty()) {
            ((ArrayList) this.b).addAll(list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C1075930dzo holder = (C1075930dzo) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.a.s.removeObserver(holder.h);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        Fragment fragment;
        C1075930dzo holder = (C1075930dzo) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        VideoItemParams videoItemParams = this.e;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
            this.a.s.observe(fragment, holder.h);
        }
        holder.h2(this.a.s.getValue());
        holder.c.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fd9, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1075930dzo c1075930dzo = new C1075930dzo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c1075930dzo.e = this.c;
        if (getItemCount() == 1) {
            z = true;
        }
        c1075930dzo.l = z;
        c1075930dzo.d = new ACListenerS25S0300000_24(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1075930dzo, this, 2);
        return c1075930dzo;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        int iRoundToInt;
        Video video;
        int duration;
        int i2;
        final C1075930dzo holder = (C1075930dzo) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.f = i;
        ChapterInfo chapterInfo = (ChapterInfo) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ViewHolder bind] itemPos:");
        sb.append(holder.f);
        sb.append(" chapter:");
        if (chapterInfo != null) {
            str = chapterInfo.desc;
        } else {
            str = null;
        }
        sb.append(str);
        C808802z5.LIZ(StringBuilderCache.release(sb), C870700Xyz.LJFF(holder.e));
        ViewGroup.LayoutParams layoutParams = holder.c.getLayoutParams();
        int screenWidth = UIUtils.getScreenWidth(holder.a.getContext());
        if (holder.l) {
            iRoundToInt = screenWidth - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 106, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = -2;
        }
        layoutParams.width = iRoundToInt;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.c, layoutParams);
        holder.itemView.setVisibility(8);
        SmartImageView smartImageView = holder.b;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        holder.k = -1.0f;
        holder.n = 0;
        holder.c.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.c.getPaddingTop(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.c.getPaddingBottom());
        if (chapterInfo != null) {
            holder.f2916m = chapterInfo;
            Aweme aweme = holder.e;
            if (aweme != null && (video = aweme.getVideo()) != null && (duration = video.getDuration()) > 0 && (i2 = chapterInfo.timestamp) < duration) {
                holder.k = ((i2 + 300.0f) * 100.0f) / duration;
                holder.j = i2;
            }
            holder.itemView.setVisibility(0);
            holder.i2(chapterInfo, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(holder.a.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0dzm
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    C1075930dzo c1075930dzo = holder;
                    if (c1075930dzo.n == 0) {
                        c1075930dzo.n = c1075930dzo.a.getWidth();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(holder.a.getViewTreeObserver(), this);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.c, holder.d);
        }
    }
}
