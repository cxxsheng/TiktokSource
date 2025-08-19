package com.ss.android.ugc.aweme.lvideo.theater.block;

import X.C09HI;
import X.C09IS;
import X.C09IT;
import X.C09IW;
import X.C09IX;
import X.C09L0;
import X.C2398109Lc;
import X.C2398209Ld;
import X.C939703f6;
import Y.ACListenerS2S1200000_4;
import Y.ACListenerS6S0300000_4;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.lvideo.theater.model.HistoryInfo;
import com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class HistoryBlock extends C09L0 {
    public final Fragment e;
    public final LifecycleOwner f;
    public final Lazy g;
    public final HistoryAdapter h;
    public OScrollStateHelper i;
    public final RecyclerView j;

    public static final class HistoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public final Fragment a;
        public final Lazy b;
        public List<? extends Object> c;
        public String d;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.c.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            if (this.c.get(i) instanceof C09IW) {
                return 1;
            }
            return 0;
        }

        public HistoryAdapter(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.a = fragment;
            this.b = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID), (Function0<Unit>) 936), null);
            this.c = new ArrayList();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (i == 1) {
                return new RecyclerView.ViewHolder(parent) { // from class: X.09IU
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(C19405010pB.LIZJ(R.layout.__res_0x7f0d2370, parent));
                        Intrinsics.checkNotNullParameter(parent, "parent");
                    }
                };
            }
            return new C09IX(parent, this.a, this.d);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
            String str;
            String str2;
            String lookAt;
            int progress;
            boolean z;
            int labelV2;
            EpisodeInfoStructNew episodeInfoStruct;
            String updateAt;
            String title;
            List listSplit$default;
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (this.a.isAdded()) {
                str = ((C09HI) this.b.getValue()).g;
            } else {
                str = "lvideo_page";
            }
            if (holder instanceof C09IX) {
                C09IX c09ix = (C09IX) holder;
                Object obj = this.c.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem");
                BlockItem blockItem = (BlockItem) obj;
                c09ix.getClass();
                Intrinsics.checkNotNullParameter(blockItem, "blockItem");
                c09ix.j = blockItem;
                HistoryInfo episodeHistory = blockItem.getEpisodeHistory();
                View itemView = c09ix.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS6S0300000_4(itemView, episodeHistory, c09ix, 47));
                DuxTextView duxTextView = c09ix.d;
                String coverUrl = null;
                String str3 = "";
                if (episodeHistory == null || (title = episodeHistory.getTitle()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) title, new String[]{" "}, false, 1, 2, (Object) null)) == null || !(!listSplit$default.isEmpty()) || (str2 = (String) listSplit$default.get(0)) == null) {
                    str2 = "";
                }
                duxTextView.setText(str2);
                DuxTextView duxTextView2 = c09ix.e;
                if (episodeHistory == null || (lookAt = episodeHistory.getLookAt()) == null) {
                    lookAt = "";
                }
                duxTextView2.setText(lookAt);
                DuxTextView duxTextView3 = c09ix.f;
                if (episodeHistory != null && (updateAt = episodeHistory.getUpdateAt()) != null) {
                    str3 = updateAt;
                }
                duxTextView3.setText(str3);
                ProgressBar progressBar = c09ix.g;
                if (episodeHistory != null) {
                    progress = episodeHistory.getProgress();
                } else {
                    progress = 0;
                }
                progressBar.setProgress(progress);
                if (episodeHistory != null) {
                    coverUrl = episodeHistory.getCoverUrl();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) coverUrl);
                DisplayMetrics displayMetrics = C09IS.LIZ;
                DuxImageView cover = c09ix.i;
                Intrinsics.checkNotNullExpressionValue(cover, "cover");
                lightenImageRequestBuilderLoad.LIZLLL(C09IT.LIZIZ(cover));
                lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060091);
                lightenImageRequestBuilderLoad.intoImageView(c09ix.i);
                C2398109Lc c2398109Lc = new C2398109Lc(LVImageScene.THEATER_HISTORY);
                c2398109Lc.LIZIZ = blockItem.getAlbumId();
                c2398109Lc.LIZLLL = true;
                C2398209Ld.LIZ(lightenImageRequestBuilderLoad, c2398109Lc);
                if (episodeHistory != null && episodeHistory.getLabelV2() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((z || (episodeHistory != null && episodeHistory.getLabelV2() == 1)) && episodeHistory.getHasUpdate()) {
                    DuxTextView duxTextView4 = c09ix.h;
                    duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView4.getContext(), R.color.ConstTextInverse));
                    DuxTextView duxTextView5 = c09ix.h;
                    duxTextView5.setBackgroundTintList(ContextCompat.getColorStateList(duxTextView5.getContext(), R.color.__res_0x7f060035));
                    c09ix.h.setText("有更新");
                    c09ix.h.setVisibility(0);
                    return;
                }
                DuxTextView duxTextView6 = c09ix.h;
                if (episodeHistory != null) {
                    labelV2 = episodeHistory.getLabelV2();
                } else {
                    labelV2 = -1;
                }
                C939703f6.LIZ(labelV2, duxTextView6);
                if (c09ix.h.getVisibility() == 0 || blockItem.getItemType() != 1 || (episodeInfoStruct = blockItem.getEpisodeInfoStruct()) == null || episodeInfoStruct.cornerMarkV2 != 8) {
                    return;
                }
                DuxTextView duxTextView7 = c09ix.h;
                duxTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView7.getContext(), R.color.ConstTextInverse));
                DuxTextView duxTextView8 = c09ix.h;
                duxTextView8.setBackground(ContextCompat.getDrawable(duxTextView8.getContext(), R.drawable.__res_0x7f0843eb));
                c09ix.h.setText("已解锁");
                c09ix.h.setVisibility(0);
                return;
            }
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView2, new ACListenerS2S1200000_4(itemView2, this, str, 2));
        }
    }

    public final C09HI h2() {
        return (C09HI) this.g.getValue();
    }

    @Override // X.C09L0
    public final void onDetached() {
        OScrollStateHelper oScrollStateHelper = this.i;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LJIILIIL();
        }
        this.i = null;
    }

    @Override // X.C09L0
    public final void LLJILJIL() {
        OScrollStateHelper oScrollStateHelper = new OScrollStateHelper(0, null, this.f, 2);
        RecyclerView mRecyclerView = this.j;
        Intrinsics.checkNotNullExpressionValue(mRecyclerView, "mRecyclerView");
        oScrollStateHelper.LIZJ(mRecyclerView);
        this.i = oScrollStateHelper;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HistoryBlock(androidx.fragment.app.Fragment r6, android.view.ViewGroup r7, androidx.lifecycle.LifecycleOwner r8) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "rvLifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.content.Context r1 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.content.Context r0 = X.C19405010pB.LIZIZ(r1)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131567490(0x7f0d2382, float:1.8760551E38)
            r4 = 0
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r7, r4)
            java.lang.String r0 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r5.<init>(r1)
            r5.e = r6
            r5.f = r8
            kotlin.jvm.internal.ALambdaS835S0100000_4 r3 = new kotlin.jvm.internal.ALambdaS835S0100000_4
            r0 = 515(0x203, float:7.22E-43)
            r3.<init>(r6, r0)
            java.lang.Class<X.09HI> r0 = X.C09HI.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            kotlin.jvm.internal.ALambdaS845S0100000_14 r1 = new kotlin.jvm.internal.ALambdaS845S0100000_14
            r0 = 938(0x3aa, float:1.314E-42)
            r1.<init>(r3, r0)
            r0 = 0
            kotlin.Lazy r0 = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(r6, r2, r1, r0)
            r5.g = r0
            com.ss.android.ugc.aweme.lvideo.theater.block.HistoryBlock$HistoryAdapter r3 = new com.ss.android.ugc.aweme.lvideo.theater.block.HistoryBlock$HistoryAdapter
            r3.<init>(r6)
            r5.h = r3
            android.view.View r1 = r5.itemView
            r0 = 2131380367(0x7f0a488f, float:1.838102E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            com.ss.android.ugc.aweme.views.WrapLinearLayoutManager r1 = new com.ss.android.ugc.aweme.views.WrapLinearLayoutManager
            android.content.Context r0 = r2.getContext()
            r1.<init>(r0, r4)
            r2.setLayoutManager(r1)
            r2.setAdapter(r3)
            r5.j = r2
            boolean r0 = r6.isAdded()
            java.lang.String r3 = "lvideo_page"
            if (r0 == 0) goto L97
            X.09HI r0 = r5.h2()
            java.lang.String r0 = r0.g
            if (r0 != 0) goto L98
        L82:
            android.view.View r1 = r5.itemView
            r0 = 2131380323(0x7f0a4863, float:1.8380932E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r2 == 0) goto L96
            Y.ACListenerS2S1200000_4 r1 = new Y.ACListenerS2S1200000_4
            r0 = 3
            r1.<init>(r2, r5, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L96:
            return
        L97:
            r0 = r3
        L98:
            r3 = r0
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.block.HistoryBlock.<init>(androidx.fragment.app.Fragment, android.view.ViewGroup, androidx.lifecycle.LifecycleOwner):void");
    }
}
