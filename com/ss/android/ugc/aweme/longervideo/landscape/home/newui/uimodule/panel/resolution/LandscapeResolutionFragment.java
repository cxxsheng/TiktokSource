package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution;

import X.C05RQ;
import X.C20186113rs;
import X.C2302208tN;
import X.InterfaceC2300608t7;
import Y.ACListenerS18S0200000_4;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.XiguaGuide;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeResolutionFragment extends C2302208tN<InterfaceC2300608t7> {
    public static final int j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(UGFileUtilsKt.getContext().getResources(), R.color.__res_0x7f060156);
    public LandscapeFeedItem d;
    public int e = -1;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 399));
    public final LandscapeResolutionFragment$adapter$1 g = new LandscapeResolutionFragment$adapter$1(this);
    public final C05RQ h = new RecyclerView.ItemDecoration() { // from class: X.05RQ
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            int itemCount;
            double d;
            Number numberValueOf;
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int height = parent.getHeight();
            RecyclerView.Adapter adapter = parent.getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 1;
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(height, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            if (itemCount > 2) {
                d = 0.18d;
            } else {
                d = 0.3d;
                if (itemCount == 1) {
                    numberValueOf = Integer.valueOf((height - view.getMeasuredHeight()) / 2);
                }
                outRect.top = numberValueOf.intValue();
            }
            if (childAdapterPosition == 0) {
                numberValueOf = Double.valueOf(height * d);
            } else {
                numberValueOf = Double.valueOf(((height * (1 - (d * 2))) - (view.getMeasuredHeight() * itemCount)) / (itemCount - 1));
            }
            outRect.top = numberValueOf.intValue();
        }
    };

    @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/longervideo/landscape/home/newui/uimodule/panel/resolution/LandscapeResolutionFragment";
    }

    @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LandscapeResolutionFragment";
    }

    @Override // X.C2302208tN
    public final void onPanelShow() {
        LandscapeFeedItem landscapeFeedItemLLFZ;
        InterfaceC2300608t7 interfaceC2300608t7 = (InterfaceC2300608t7) this.c;
        if (interfaceC2300608t7 != null) {
            landscapeFeedItemLLFZ = interfaceC2300608t7.LLFZ();
        } else {
            landscapeFeedItemLLFZ = null;
        }
        this.d = landscapeFeedItemLLFZ;
        wV();
        updateSelectedItem();
    }

    public final XiguaGuide vV() {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        LandscapeFeedItem landscapeFeedItem = this.d;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
            return lVideoBriefStruct.xiguaGuide;
        }
        return null;
    }

    public final void updateSelectedItem() {
        String curResolution;
        List<String> list = this.g.a;
        InterfaceC2300608t7 interfaceC2300608t7 = (InterfaceC2300608t7) this.c;
        if (interfaceC2300608t7 != null) {
            curResolution = interfaceC2300608t7.getCurResolution();
        } else {
            curResolution = null;
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) list, curResolution);
        LandscapeResolutionFragment$adapter$1 landscapeResolutionFragment$adapter$1 = this.g;
        int i = landscapeResolutionFragment$adapter$1.b;
        landscapeResolutionFragment$adapter$1.b = iIndexOf;
        landscapeResolutionFragment$adapter$1.notifyItemChanged(i);
        landscapeResolutionFragment$adapter$1.notifyItemChanged(landscapeResolutionFragment$adapter$1.b);
    }

    public final void wV() {
        List<String> listLJIJJLI;
        XiguaGuide xiguaGuideVV;
        String str;
        XiguaGuide xiguaGuideVV2;
        String str2;
        String fromPage;
        String aid;
        long j2;
        String str3;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str4;
        Aweme aweme2;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew;
        Aweme aweme3;
        LVideoBriefStruct lVideoBriefStruct3;
        EpisodeInfoStructNew episodeInfoStructNew2;
        Aweme aweme4;
        InterfaceC2300608t7 interfaceC2300608t7 = (InterfaceC2300608t7) this.c;
        if (interfaceC2300608t7 != null && (listLJIJJLI = interfaceC2300608t7.LJIJJLI()) != null) {
            XiguaGuide xiguaGuideVV3 = vV();
            int i = 0;
            if (xiguaGuideVV3 != null && xiguaGuideVV3.guide && (xiguaGuideVV = vV()) != null && (str = xiguaGuideVV.minRatio) != null && StringUtilsKt.isNonNullOrEmpty(str) && (xiguaGuideVV2 = vV()) != null && (str2 = xiguaGuideVV2.minRatio) != null && StringUtilsKt.isNonNullOrEmpty(str2)) {
                for (Object obj : listLJIJJLI) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(C20186113rs.LIZIZ((String) obj).toString(), str)) {
                        this.e = i;
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        LandscapeFeedItem landscapeFeedItem = this.d;
                        String str5 = "";
                        if (landscapeFeedItem == null || (fromPage = landscapeFeedItem.getFromPage()) == null) {
                            fromPage = "";
                        }
                        eventMapBuilder.appendParam("enter_from", fromPage);
                        LandscapeFeedItem landscapeFeedItem2 = this.d;
                        if (landscapeFeedItem2 == null || (aweme4 = landscapeFeedItem2.getAweme()) == null || (aid = aweme4.getAid()) == null) {
                            aid = "";
                        }
                        eventMapBuilder.appendParam("group_id", aid);
                        LandscapeFeedItem landscapeFeedItem3 = this.d;
                        if (landscapeFeedItem3 != null && (aweme3 = landscapeFeedItem3.getAweme()) != null && (lVideoBriefStruct3 = aweme3.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct3.episodeInfo) != null) {
                            j2 = episodeInfoStructNew2.episodeType;
                        } else {
                            j2 = -1;
                        }
                        eventMapBuilder.appendParam("episode_type", j2);
                        LandscapeFeedItem landscapeFeedItem4 = this.d;
                        if (landscapeFeedItem4 == null || (aweme2 = landscapeFeedItem4.getAweme()) == null || (lVideoBriefStruct2 = aweme2.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) == null || (str3 = episodeInfoStructNew.episodeId) == null) {
                            str3 = "";
                        }
                        eventMapBuilder.appendParam("episode_id", str3);
                        LandscapeFeedItem landscapeFeedItem5 = this.d;
                        if (landscapeFeedItem5 != null && (aweme = landscapeFeedItem5.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str4 = albumInfoStruct.albumId) != null) {
                            str5 = str4;
                        }
                        eventMapBuilder.appendParam("album_id", str5);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("clarity_layer_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution.LandscapeResolutionFragment", "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution.LandscapeResolutionFragment", "updateXiguaGuideData", "(Ljava/util/List;)V", "0");
                    } else {
                        i = i2;
                    }
                }
                this.e = -1;
            } else {
                this.e = -1;
            }
            ((ArrayList) this.g.a).clear();
            ((ArrayList) this.g.a).addAll(listLJIJJLI);
            updateSelectedItem();
            this.g.notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v5c);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.g);
        recyclerView.addItemDecoration(this.h);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(view, this, 230));
        updateSelectedItem();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2329, viewGroup, false);
    }
}
