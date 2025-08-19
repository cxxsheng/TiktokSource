package com.ss.android.ugc.aweme.music.uipack.panel.list.adapter;

import X.AbstractC2258921DMx;
import X.C1AOK;
import X.C1DSB;
import X.C2381809Ev;
import X.InterfaceC13449058a;
import Y.AConsumerS133S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.adapter.MusicPanelCollectAdapter;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicPanelCollectAdapter extends AbstractC2258921DMx<MusicBuzModel> implements InterfaceC13449058a {
    public final InterfaceC13449058a k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f11402m;
    public int n;
    public int o;
    public RecyclerView p;
    public ImageView q;
    public final MusicEditMobParams r;
    public final AnimatorSet s;

    /* renamed from: t, reason: collision with root package name */
    public final List<Animator> f11403t;
    public int u;
    public final Map<String, Boolean> v;

    @Override // X.AbstractC2258921DMx, X.C1D2B
    public final int getBasicItemCount() {
        if (C2381809Ev.LIZ(this.i)) {
            return 9;
        }
        return super.getBasicItemCount();
    }

    @Override // X.C1D2A
    public final int LLLLIL(View view) {
        Context context;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        return (int) UIUtils.dip2Px(context, 72.0f);
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.p = recyclerView;
    }

    @Override // X.C1D2B
    public final void setShowFooter(boolean z) {
        ImageView imageView;
        super.setShowFooter(z);
        if (!z && (imageView = this.q) != null) {
            imageView.clearAnimation();
        }
    }

    @Override // X.C1D2A, X.C1D2B
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        super.onBindFooterViewHolder(viewHolder);
        ImageView imageView = this.q;
        if (imageView != null) {
            imageView.startAnimation(AnimationUtils.loadAnimation(imageView.getContext(), R.anim.__res_0x7f010494));
        }
    }

    public MusicPanelCollectAdapter(C1AOK onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.k = onItemClickListener;
        this.l = true;
        this.n = -1;
        this.o = -1;
        this.r = new MusicEditMobParams.Builder().LIZ();
        this.s = new AnimatorSet();
        this.f11403t = new ArrayList();
        this.u = 1;
        this.v = new LinkedHashMap();
    }

    @Override // X.C1D2A, X.C1D2B
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1ff6, viewGroup, false);
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kf__res_0x7f0a4712);
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        dmtStatusView.setBuilder(builderNewBuilder);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(LLLLIL(viewGroup), LLLLIL(viewGroup));
        Integer numValueOf = Integer.valueOf(viewGroup.getHeight());
        Intrinsics.checkNotNull(numValueOf);
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = numValueOf.intValue() - LLLLIL(viewGroup);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, layoutParams);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        List<T> list;
        MusicBuzModel musicBuzModel;
        Music music;
        String mid;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof MusicPanelListItemViewHolder) {
            holder.getLayoutPosition();
            int i = this.n;
            int adapterPosition = holder.getAdapterPosition();
            Collection collection = this.i;
            if (collection != null && !collection.isEmpty() && (list = this.i) != 0 && (musicBuzModel = (MusicBuzModel) list.get(adapterPosition)) != null && (music = musicBuzModel.getMusic()) != null && (mid = music.getMid()) != null) {
                if (((LinkedHashMap) this.v).get(mid) == null || Intrinsics.areEqual(((LinkedHashMap) this.v).get(mid), Boolean.FALSE)) {
                    this.v.put(mid, Boolean.TRUE);
                    C1DSB.LJIIIIZZ(this.r, mid, -1, "favorite", adapterPosition + 1, null, null, null);
                }
            }
        }
    }

    @Override // X.InterfaceC13449058a
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC13449058a interfaceC13449058a = this.k;
        if (interfaceC13449058a != null) {
            interfaceC13449058a.LIZ(i, view);
        }
    }

    public final void LLLLLILLIL(final int i, Function1<? super MusicBuzModel, Unit> afterTransform) {
        Intrinsics.checkNotNullParameter(afterTransform, "afterTransform");
        Observable.create(new ObservableOnSubscribe() { // from class: X.1DRN
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<MusicBuzModel> it) {
                MusicBuzModel musicBuzModel;
                Intrinsics.checkNotNullParameter(it, "it");
                MusicPanelCollectAdapter musicPanelCollectAdapter = this.LIZ;
                int i2 = i;
                List<T> list = musicPanelCollectAdapter.i;
                if (list != null && (musicBuzModel = (MusicBuzModel) CollectionsKt___CollectionsKt.getOrNull(list, i2)) != null) {
                    IMusicExternalServiceKt.LIZ().LJIIIIZZ().LIZJ(musicBuzModel);
                    it.onNext(musicBuzModel);
                } else {
                    it.onError(new Throwable());
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS896S0100000_12((Function1) afterTransform, (Function1<? super Long, Unit>) 596), 106), new AConsumerS133S0100000_46((Function1) new ALambdaS896S0100000_12((Function1) afterTransform, (Function1<? super Long, Unit>) 597), 106));
    }

    @Override // X.C1D2B
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        int i3 = MusicPanelListItemViewHolder.g;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        if (this.l) {
            i2 = R.layout.__res_0x7f0d1da0;
        } else {
            i2 = R.layout.__res_0x7f0d1da1;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new MusicPanelListItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077 A[PHI: r1
      0x0077: PHI (r1v18 java.lang.String) = (r1v15 java.lang.String), (r1v20 java.lang.String) binds: [B:42:0x0075, B:40:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0146 A[PHI: r1
      0x0146: PHI (r1v16 java.lang.String) = (r1v15 java.lang.String), (r1v18 java.lang.String), (r1v18 java.lang.String) binds: [B:42:0x0075, B:44:0x007b, B:46:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1D2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r15, int r16) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.list.adapter.MusicPanelCollectAdapter.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
