package com.tt.miniapp.map.adapter;

import X.C0XNL;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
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
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class SearchResultAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int VIEW_TYPE_NO_RESULT;
    public final int VIEW_TYPE_SEARCH_RESULT_ITEM;
    public String keyword;
    public List<? extends BdpPoiInfo> poiInfoList;
    public Function2<? super BdpPoiInfo, ? super List<? extends BdpPoiInfo>, Unit> selectPoiChangeListener;
    public BdpPoiInfo selectedPoi;
    public boolean showNoResult;

    public final class PoiItemVH extends RecyclerView.ViewHolder {
        public BdpPoiInfo poiInfo;
        public final /* synthetic */ SearchResultAdapter this$0;

        public final BdpPoiInfo getPoiInfo() {
            return this.poiInfo;
        }

        public final void setPoiInfo(BdpPoiInfo bdpPoiInfo) {
            this.poiInfo = bdpPoiInfo;
            if (bdpPoiInfo != null) {
                SearchResultAdapter searchResultAdapter = this.this$0;
                View view = this.itemView;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8).setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk7).setVisibility(8);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk9)).setVisibility(4);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk__res_0x7f0a5b3f);
                String poiName = bdpPoiInfo.poiName;
                Intrinsics.checkNotNullExpressionValue(poiName, "poiName");
                textView.setText(highlightKeyword(poiName, searchResultAdapter.getKeyword(), -12809985));
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk6);
                String poiAddress = bdpPoiInfo.poiAddress;
                Intrinsics.checkNotNullExpressionValue(poiAddress, "poiAddress");
                textView2.setText(highlightKeyword(poiAddress, searchResultAdapter.getKeyword(), -12809985));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PoiItemVH(final SearchResultAdapter searchResultAdapter, ViewGroup parent) {
            super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24c8, parent, false));
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = searchResultAdapter;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.tt.miniapp.map.adapter.SearchResultAdapter.PoiItemVH.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_map_adapter_SearchResultAdapter$PoiItemVH$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_map_adapter_SearchResultAdapter$PoiItemVH$1__onClick$___twin___(View view) {
                    searchResultAdapter.setSelectedPoi(this.getPoiInfo());
                }

                public static void com_tt_miniapp_map_adapter_SearchResultAdapter$PoiItemVH$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_map_adapter_SearchResultAdapter$PoiItemVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_map_adapter_SearchResultAdapter$PoiItemVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_map_adapter_SearchResultAdapter$PoiItemVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_map_adapter_SearchResultAdapter$PoiItemVH$1__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.map.ada.SearchResultAdapter$PoiItemVH$1", "com_tt_miniapp_map_adapter_SearchResultAdapter$PoiItemVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }

        private final SpannableStringBuilder highlightKeyword(String str, String str2, int i) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
            while (iIndexOf$default >= 0 && !TextUtils.isEmpty(str2)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i), iIndexOf$default, str2.length() + iIndexOf$default, 18);
                iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, iIndexOf$default + 1, false, 4, (Object) null);
            }
            return spannableStringBuilder;
        }
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final List<BdpPoiInfo> getPoiInfoList() {
        return this.poiInfoList;
    }

    public final Function2<BdpPoiInfo, List<? extends BdpPoiInfo>, Unit> getSelectPoiChangeListener() {
        return this.selectPoiChangeListener;
    }

    public final BdpPoiInfo getSelectedPoi() {
        return this.selectedPoi;
    }

    public final boolean getShowNoResult() {
        return this.showNoResult;
    }

    public final int getVIEW_TYPE_NO_RESULT() {
        return this.VIEW_TYPE_NO_RESULT;
    }

    public final int getVIEW_TYPE_SEARCH_RESULT_ITEM() {
        return this.VIEW_TYPE_SEARCH_RESULT_ITEM;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.showNoResult) {
            return 1;
        }
        return this.poiInfoList.size();
    }

    public final void setShowNoResult(boolean z) {
        this.showNoResult = z;
    }

    public final void setSelectPoiChangeListener(Function2<? super BdpPoiInfo, ? super List<? extends BdpPoiInfo>, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.selectPoiChangeListener = function2;
    }

    public static final class NoResultVH extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoResultVH(ViewGroup parent) {
            super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24ca, parent, false));
            Intrinsics.checkNotNullParameter(parent, "parent");
        }
    }

    public SearchResultAdapter(Function2<? super BdpPoiInfo, ? super List<? extends BdpPoiInfo>, Unit> selectPoiChangeListener) {
        Intrinsics.checkNotNullParameter(selectPoiChangeListener, "selectPoiChangeListener");
        this.selectPoiChangeListener = selectPoiChangeListener;
        this.VIEW_TYPE_SEARCH_RESULT_ITEM = 3;
        this.VIEW_TYPE_NO_RESULT = 4;
        this.keyword = "";
        this.poiInfoList = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.showNoResult) {
            return this.VIEW_TYPE_NO_RESULT;
        }
        if (i < this.poiInfoList.size()) {
            return this.VIEW_TYPE_SEARCH_RESULT_ITEM;
        }
        return this.VIEW_TYPE_NO_RESULT;
    }

    public final void setKeyword(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.keyword = value;
        if (TextUtils.isEmpty(value)) {
            List<? extends BdpPoiInfo> listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList()");
            setPoiInfoList(listEmptyList);
            notifyDataSetChanged();
        }
    }

    public final void setPoiInfoList(List<? extends BdpPoiInfo> value) {
        boolean z;
        Intrinsics.checkNotNullParameter(value, "value");
        this.poiInfoList = value;
        if (value.isEmpty() && !TextUtils.isEmpty(this.keyword)) {
            z = true;
        } else {
            z = false;
        }
        this.showNoResult = z;
        notifyDataSetChanged();
    }

    public final void setSelectedPoi(BdpPoiInfo bdpPoiInfo) {
        this.selectedPoi = bdpPoiInfo;
        notifyDataSetChanged();
        BdpPoiInfo bdpPoiInfo2 = this.selectedPoi;
        if (bdpPoiInfo2 != null) {
            Function2<? super BdpPoiInfo, ? super List<? extends BdpPoiInfo>, Unit> function2 = this.selectPoiChangeListener;
            Intrinsics.checkNotNull(bdpPoiInfo2);
            List<? extends BdpPoiInfo> list = this.poiInfoList;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(obj, this.selectedPoi)) {
                    arrayList.add(obj);
                }
            }
            function2.invoke(bdpPoiInfo2, arrayList);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof PoiItemVH) {
            ((PoiItemVH) holder).setPoiInfo(this.poiInfoList.get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == this.VIEW_TYPE_SEARCH_RESULT_ITEM) {
            return new PoiItemVH(this, parent);
        }
        if (i == this.VIEW_TYPE_NO_RESULT) {
            return new NoResultVH(parent);
        }
        return new NoResultVH(parent);
    }
}
