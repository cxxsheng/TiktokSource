package com.ss.android.ugc.aweme.teen.commonfeed.flashmob;

import X.C1295300jhd;
import X.C1298460jmj;
import X.C1315704ye;
import X.C1380205Lp;
import X.C2227308hI;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FlashMobDetailRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final FlashMobDetailViewModel a;
    public final String b;
    public final ArrayList<Aweme> c;
    public Function0<Unit> d;
    public Function2<? super View, ? super Aweme, Unit> e;
    public C1380205Lp f;
    public boolean g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (!this.c.isEmpty()) {
            return this.c.size() + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof FlashMobDetailItemHolder) {
            ((FlashMobDetailItemHolder) holder).b = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof FlashMobDetailItemHolder) {
            FlashMobDetailItemHolder flashMobDetailItemHolder = (FlashMobDetailItemHolder) holder;
            if (!flashMobDetailItemHolder.b) {
                flashMobDetailItemHolder.b = true;
                C1298460jmj.LIZ.onEvent("teen_operation_creation_detail_video_show", new ALambdaS475S0200000_2((Aweme) CollectionsKt___CollectionsKt.getOrNull(this.c, flashMobDetailItemHolder.getAdapterPosition()), this, 58));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1380205Lp c1380205Lp = new C1380205Lp(context);
            this.f = c1380205Lp;
            if (this.g) {
                this.g = false;
                c1380205Lp.a.showEmpty();
            }
            return c1380205Lp;
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return new FlashMobDetailItemHolder(context2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        UrlModel cover;
        float f;
        FlashMobDetailViewModel flashMobDetailViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != 0) {
            if (itemViewType == 1 && (holder instanceof C1380205Lp) && (flashMobDetailViewModel = this.a) != null && (mutableLiveData = flashMobDetailViewModel.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (function0 = this.d) != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!(holder instanceof FlashMobDetailItemHolder)) {
            return;
        }
        Aweme aweme = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
        Aweme aweme2 = aweme;
        FlashMobDetailItemHolder flashMobDetailItemHolder = (FlashMobDetailItemHolder) holder;
        Video video = aweme2.getVideo();
        UrlModel avatarThumb = null;
        if (video != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        User author = aweme2.getAuthor();
        if (author != null) {
            avatarThumb = author.getAvatarThumb();
        }
        ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, aweme2, 1109);
        flashMobDetailItemHolder.getClass();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.into(flashMobDetailItemHolder.d);
        lightenImageRequestBuilderLoad.display();
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        builderNewBuilder.LIZJ = -1;
        Context context = flashMobDetailItemHolder.a;
        if (C1295300jhd.LIZ()) {
            f = 2.0f;
        } else {
            f = 1.5f;
        }
        builderNewBuilder.LIZIZ = UIUtils.dip2Px(context, f);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(avatarThumb));
        lightenImageRequestBuilderLoad2.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad2.into(flashMobDetailItemHolder.f);
        lightenImageRequestBuilderLoad2.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(flashMobDetailItemHolder.c, new ACListenerS40S0100000_2(aCListenerS16S0200000_2, 4109));
    }

    public FlashMobDetailRVAdapter(LifecycleOwner lifecycleOwner, FlashMobDetailViewModel flashMobDetailViewModel, String str) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = flashMobDetailViewModel;
        this.b = str;
        this.c = new ArrayList<>();
        if (flashMobDetailViewModel != null) {
            MutableLiveData<Boolean> mutableLiveData = flashMobDetailViewModel.c;
            if (mutableLiveData != null) {
                mutableLiveData.observe(lifecycleOwner, new C1315704ye(new ALambdaS886S0100000_2(this, 378)));
            }
            MutableLiveData<Integer> mutableLiveData2 = flashMobDetailViewModel.e;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observe(lifecycleOwner, new C1315704ye(new ALambdaS886S0100000_2(this, 379)));
            }
            MutableLiveData<Boolean> mutableLiveData3 = flashMobDetailViewModel.h;
            if (mutableLiveData3 != null) {
                mutableLiveData3.observe(lifecycleOwner, new C1315704ye(new ALambdaS886S0100000_2(this, 380)));
            }
            MutableLiveData<List<Aweme>> mutableLiveData4 = flashMobDetailViewModel.a;
            if (mutableLiveData4 != null) {
                mutableLiveData4.observe(lifecycleOwner, new C1315704ye(new ALambdaS886S0100000_2(this, 381)));
            }
        }
    }
}
