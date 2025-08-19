package com.ss.android.ugc.aweme.poi.content.rank.ui.inner;

import X.C160M;
import X.C16D0;
import X.C16DD;
import X.C20779316Cu;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiTradeDouRankListAdapter extends BaseAdapter<PoiRankFeedPoiStruct> {
    public final Function0<Unit> A;
    public boolean C;
    public boolean D;
    public boolean E;
    public Function1<? super Integer, Unit> I;

    /* renamed from: J, reason: collision with root package name */
    public String f11684J;
    public C16DD K;
    public String L;
    public final String x;
    public final String y;
    public final String z;
    public final int B = 100;
    public final SparseIntArray F = new SparseIntArray();
    public final List<Integer> G = new ArrayList();
    public final SparseArray<List<Integer>> H = new SparseArray<>();

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        int basicItemCount = super.getBasicItemCount();
        if (this.C) {
            return basicItemCount + 1;
        }
        return basicItemCount;
    }

    public final Map<String, String> LLLLZIL() {
        PoiRankFeedResStruct poiRankFeedResStruct;
        String str;
        String rankTab;
        String rankGenre;
        String detailRank;
        Integer numValueOf;
        String ipName;
        String str2;
        C16DD c16dd = this.K;
        String ipTheme = null;
        if (c16dd != null) {
            poiRankFeedResStruct = c16dd.LJ;
        } else {
            poiRankFeedResStruct = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_video");
        eventMapBuilderNewBuilder.appendParam("button_location", "down");
        C16DD c16dd2 = this.K;
        if (c16dd2 != null) {
            str = c16dd2.LIZLLL;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("rank_code", str);
        if (poiRankFeedResStruct != null) {
            rankTab = poiRankFeedResStruct.getRankTab();
        } else {
            rankTab = null;
        }
        eventMapBuilderNewBuilder.appendParam("tab", rankTab);
        if (poiRankFeedResStruct != null) {
            rankGenre = poiRankFeedResStruct.getRankGenre();
        } else {
            rankGenre = null;
        }
        eventMapBuilderNewBuilder.appendParam("genre", rankGenre);
        if (poiRankFeedResStruct != null) {
            detailRank = poiRankFeedResStruct.getDetailRank();
        } else {
            detailRank = null;
        }
        eventMapBuilderNewBuilder.appendParam("detail_rank", detailRank);
        C16D0 c16d0 = PoiRankFeedResStruct.Companion;
        if (poiRankFeedResStruct != null) {
            numValueOf = Integer.valueOf(poiRankFeedResStruct.getRankType());
        } else {
            numValueOf = null;
        }
        c16d0.getClass();
        eventMapBuilderNewBuilder.appendParam("leaderboard_type", C16D0.LIZ(numValueOf));
        if (poiRankFeedResStruct != null) {
            ipName = poiRankFeedResStruct.getIpName();
        } else {
            ipName = null;
        }
        eventMapBuilderNewBuilder.appendParam("ip_name", ipName);
        if (poiRankFeedResStruct != null) {
            ipTheme = poiRankFeedResStruct.getIpTheme();
        }
        eventMapBuilderNewBuilder.appendParam("ip_theme", ipTheme);
        eventMapBuilderNewBuilder.appendParam("poi_city", this.L);
        if (C160M.LIZJ(this.L)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (this.C && i == getBasicItemCount() - 1) {
            return this.B;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (i == this.B) {
            final FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
            final ALambdaS567S0200000_42 aLambdaS567S0200000_42 = new ALambdaS567S0200000_42(context, this, 39);
            return new RecyclerView.ViewHolder(frameLayout, aLambdaS567S0200000_42) { // from class: X.05Km
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(frameLayout);
                    Intrinsics.checkNotNullParameter(frameLayout, "itemView");
                    Context context2 = frameLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    DmtTextView dmtTextView = new DmtTextView(context2);
                    dmtTextView.setTextSize(2, 15.0f);
                    dmtTextView.setText(R.string.__res_0x7f117328);
                    dmtTextView.setTypeface(null, 1);
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.__res_0x7f060245));
                    dmtTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, AppCompatResources.getDrawable(dmtTextView.getContext(), R.drawable.__res_0x7f084dee), (Drawable) null);
                    dmtTextView.setCompoundDrawablePadding(DimensUtilKt.getDp(2));
                    dmtTextView.setGravity(17);
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    frameLayout2.setBackgroundDrawable(AppCompatResources.getDrawable(frameLayout2.getContext(), R.drawable.__res_0x7f084e0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new DebounceOnClickListener() { // from class: X.05Kn
                        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                        public final void doClick(View view) {
                            Function0<Unit> function0 = aLambdaS567S0200000_42;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    frameLayout2.addView(dmtTextView, layoutParams);
                    int dp = DimensUtilKt.getDp(12);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, DimensUtilKt.getDp(44));
                    layoutParams2.leftMargin = dp;
                    layoutParams2.rightMargin = dp;
                    layoutParams2.topMargin = DimensUtilKt.getDp(12);
                    layoutParams2.bottomMargin = DimensUtilKt.getDp(40);
                    frameLayout.addView(frameLayout2, layoutParams2);
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d29b0, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C20779316Cu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.f11684J, this.x, this.y, this.z, this.G, this.H, this.F, this.I, this.A, new ALambdaS926S0100000_42(this, 399));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:144|241|145|146|(11:148|(1:154)|243|162|165|(1:167)|168|(1:170)(1:174)|171|(3:239|175|(1:180)(1:179))|183)(1:155)|(2:157|(1:159))|243|162|165|(0)|168|(0)(0)|171|(0)|183) */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x04ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x04cf, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.p.con4.ra.ui.inn1.poi41", "bid", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r4 = kotlin.ResultKt.createFailure(r0);
        kotlin.Result.m1866constructorimpl(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x052f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0193  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiTradeDouRankListAdapter.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public PoiTradeDouRankListAdapter(String str, String str2, String str3, Function0<Unit> function0) {
        this.x = str;
        this.y = str2;
        this.z = str3;
        this.A = function0;
    }
}
