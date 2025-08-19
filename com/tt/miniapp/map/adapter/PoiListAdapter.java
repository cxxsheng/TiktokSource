package com.tt.miniapp.map.adapter;

import X.C0XNL;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpPoiInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PoiListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int VIEW_TYPE_CURRENT_LOCATION_HEADER;
    public final int VIEW_TYPE_FOOTER;
    public final int VIEW_TYPE_POI_ITEM;
    public BdpPoiInfo headerLocationInfo;
    public int placeHolderHeight;
    public List<? extends BdpPoiInfo> poiInfoList;
    public boolean poiOnly;
    public Function1<? super BdpPoiInfo, Unit> selectPoiChangeListener;
    public BdpPoiInfo selectedPoi;
    public boolean showCurrentLocationHeader;
    public boolean showFooter;

    public final class PoiItemVH extends RecyclerView.ViewHolder {
        public BdpPoiInfo poiInfo;
        public final /* synthetic */ PoiListAdapter this$0;

        public final BdpPoiInfo getPoiInfo() {
            return this.poiInfo;
        }

        public final void setPoiInfo(BdpPoiInfo bdpPoiInfo) {
            String string;
            int i;
            this.poiInfo = bdpPoiInfo;
            if (bdpPoiInfo != null) {
                PoiListAdapter poiListAdapter = this.this$0;
                View view = this.itemView;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk__res_0x7f0a5b3f);
                if (TextUtils.isEmpty(bdpPoiInfo.poiName)) {
                    string = this.itemView.getContext().getString(R.string.__res_0x7f115970);
                } else {
                    string = bdpPoiInfo.poiName;
                }
                textView.setText(string);
                String friendlyDistanceString = bdpPoiInfo.toFriendlyDistanceString(view.getContext());
                int i2 = 8;
                int i3 = 0;
                if (friendlyDistanceString != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8).setVisibility(0);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8)).setText(friendlyDistanceString);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8).setVisibility(8);
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk6)).setText(bdpPoiInfo.poiAddress);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk7);
                if (!TextUtils.isEmpty(friendlyDistanceString) && !TextUtils.isEmpty(bdpPoiInfo.poiAddress)) {
                    i2 = 0;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
                boolean zAreEqual = Intrinsics.areEqual(poiListAdapter.getSelectedPoi(), this.poiInfo);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk__res_0x7f0a5b3f)).setSelected(zAreEqual);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8)).setSelected(zAreEqual);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk6)).setSelected(zAreEqual);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk7);
                if (zAreEqual) {
                    i = 1715243263;
                } else {
                    i = 1711276032;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(i);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk9);
                if (!zAreEqual) {
                    i3 = 4;
                }
                imageView.setVisibility(i3);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PoiItemVH(final PoiListAdapter poiListAdapter, ViewGroup parent) {
            super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24c8, parent, false));
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = poiListAdapter;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.tt.miniapp.map.adapter.PoiListAdapter.PoiItemVH.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_map_adapter_PoiListAdapter$PoiItemVH$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_map_adapter_PoiListAdapter$PoiItemVH$1__onClick$___twin___(View view) {
                    poiListAdapter.setSelectedPoi(this.getPoiInfo());
                    if (this.getPoiInfo() != null) {
                        Function1<BdpPoiInfo, Unit> selectPoiChangeListener = poiListAdapter.getSelectPoiChangeListener();
                        BdpPoiInfo poiInfo = this.getPoiInfo();
                        Intrinsics.checkNotNull(poiInfo);
                        selectPoiChangeListener.invoke(poiInfo);
                    }
                }

                public static void com_tt_miniapp_map_adapter_PoiListAdapter$PoiItemVH$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_map_adapter_PoiListAdapter$PoiItemVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_map_adapter_PoiListAdapter$PoiItemVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_map_adapter_PoiListAdapter$PoiItemVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_map_adapter_PoiListAdapter$PoiItemVH$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.map.ada.PoiListAdapter$PoiItemVH$1", "com_tt_miniapp_map_adapter_PoiListAdapter$PoiItemVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final BdpPoiInfo getHeaderLocationInfo() {
        return this.headerLocationInfo;
    }

    public final int getPlaceHolderHeight() {
        return this.placeHolderHeight;
    }

    public final List<BdpPoiInfo> getPoiInfoList() {
        return this.poiInfoList;
    }

    public final boolean getPoiOnly() {
        return this.poiOnly;
    }

    public final Function1<BdpPoiInfo, Unit> getSelectPoiChangeListener() {
        return this.selectPoiChangeListener;
    }

    public final BdpPoiInfo getSelectedPoi() {
        return this.selectedPoi;
    }

    public final boolean getShowCurrentLocationHeader() {
        return this.showCurrentLocationHeader;
    }

    public final boolean getShowFooter() {
        return this.showFooter;
    }

    public final int getVIEW_TYPE_CURRENT_LOCATION_HEADER() {
        return this.VIEW_TYPE_CURRENT_LOCATION_HEADER;
    }

    public final int getVIEW_TYPE_FOOTER() {
        return this.VIEW_TYPE_FOOTER;
    }

    public final int getVIEW_TYPE_POI_ITEM() {
        return this.VIEW_TYPE_POI_ITEM;
    }

    public final void selectFirst() {
        setSelectedPoi((BdpPoiInfo) CollectionsKt___CollectionsKt.firstOrNull((List) this.poiInfoList));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.poiInfoList.isEmpty()) {
            if (this.showCurrentLocationHeader) {
                return 1;
            }
            return 0;
        }
        return this.poiInfoList.size() + (this.showCurrentLocationHeader ? 1 : 0) + (this.showFooter ? 1 : 0);
    }

    private final void checkAndAutoSelect() {
        if (this.poiOnly) {
            setSelectedPoi((BdpPoiInfo) CollectionsKt___CollectionsKt.firstOrNull((List) this.poiInfoList));
        } else {
            if (Intrinsics.areEqual(this.headerLocationInfo, this.selectedPoi) || CollectionsKt___CollectionsKt.contains(this.poiInfoList, this.selectedPoi)) {
                return;
            }
            setSelectedPoi(this.headerLocationInfo);
        }
    }

    private final int getRelativePositionForPoiItem(int i) {
        return i - (this.showCurrentLocationHeader ? 1 : 0);
    }

    public final void setPoiOnly(boolean z) {
        this.poiOnly = z;
    }

    public final void setShowCurrentLocationHeader(boolean z) {
        this.showCurrentLocationHeader = z;
    }

    public final void setShowFooter(boolean z) {
        this.showFooter = z;
    }

    public final void setPlaceHolderHeight(int i) {
        this.placeHolderHeight = i;
        notifyDataSetChanged();
    }

    public final void setSelectPoiChangeListener(Function1<? super BdpPoiInfo, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.selectPoiChangeListener = function1;
    }

    private final boolean isPositionForCurrentLocationHeader(int i) {
        if (this.showCurrentLocationHeader && i == 0) {
            return true;
        }
        return false;
    }

    public final void setPoiInfoList(List<? extends BdpPoiInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.poiInfoList = value;
        checkAndAutoSelect();
        notifyDataSetChanged();
    }

    public final void setSelectedPoi(BdpPoiInfo bdpPoiInfo) {
        if (!Intrinsics.areEqual(this.selectedPoi, bdpPoiInfo)) {
            this.selectedPoi = bdpPoiInfo;
            notifyDataSetChanged();
        }
    }

    public static final class FooterVH extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FooterVH(ViewGroup parent) {
            super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24c9, parent, false));
            Intrinsics.checkNotNullParameter(parent, "parent");
        }
    }

    private final boolean isPositionForPoiItem(int i) {
        int relativePositionForPoiItem = getRelativePositionForPoiItem(i);
        if (relativePositionForPoiItem >= 0 && relativePositionForPoiItem < this.poiInfoList.size()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (isPositionForCurrentLocationHeader(i)) {
            return this.VIEW_TYPE_CURRENT_LOCATION_HEADER;
        }
        if (isPositionForPoiItem(i)) {
            return this.VIEW_TYPE_POI_ITEM;
        }
        return this.VIEW_TYPE_FOOTER;
    }

    public final void setHeaderLocationInfo(BdpPoiInfo value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.headerLocationInfo = value;
        checkAndAutoSelect();
        notifyDataSetChanged();
        this.showCurrentLocationHeader = true;
    }

    public PoiListAdapter(Function1<? super BdpPoiInfo, Unit> selectPoiChangeListener) {
        Intrinsics.checkNotNullParameter(selectPoiChangeListener, "selectPoiChangeListener");
        this.selectPoiChangeListener = selectPoiChangeListener;
        this.VIEW_TYPE_CURRENT_LOCATION_HEADER = 2;
        this.VIEW_TYPE_POI_ITEM = 3;
        this.VIEW_TYPE_FOOTER = 4;
        this.showFooter = true;
        BdpPoiInfo bdpPoiInfo = new BdpPoiInfo();
        this.headerLocationInfo = bdpPoiInfo;
        this.selectedPoi = bdpPoiInfo;
        this.poiInfoList = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (isPositionForCurrentLocationHeader(i) && (holder instanceof PoiItemVH)) {
            ((PoiItemVH) holder).setPoiInfo(this.headerLocationInfo);
        } else {
            if (!isPositionForPoiItem(i) || !(holder instanceof PoiItemVH)) {
                return;
            }
            ((PoiItemVH) holder).setPoiInfo(this.poiInfoList.get(getRelativePositionForPoiItem(i)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == this.VIEW_TYPE_CURRENT_LOCATION_HEADER) {
            return new PoiItemVH(this, parent);
        }
        if (i == this.VIEW_TYPE_POI_ITEM) {
            return new PoiItemVH(this, parent);
        }
        if (i == this.VIEW_TYPE_FOOTER) {
            return new FooterVH(parent);
        }
        return new FooterVH(parent);
    }
}
