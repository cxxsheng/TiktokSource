package com.tt.miniapp.video.plugin.feature.debug;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.ttvideoengine.model.VideoRef;
import com.tt.miniapp.component.nativeview.api.DefinitionEntity;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.plugin.base.BaseVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPluginEvent;
import com.tt.miniapp.video.plugin.base.IVideoPluginHost;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoDebugPlugin extends BaseVideoPlugin {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public ViewGroup debugPanel;
    public final HashMap<Integer, Pair<RecyclerView, RowAdapter>> groupToRowRv;
    public boolean initialized;
    public View rootView;

    @JvmStatic
    public static final void notifyDebugInfoChanged(IVideoPluginHost iVideoPluginHost, int i, String str, String str2) {
        Companion.notifyDebugInfoChanged(iVideoPluginHost, i, str, str2);
    }

    @JvmStatic
    public static final void notifyDebugInfoChanged(IVideoPluginHost iVideoPluginHost, int i, String str, String str2, boolean z) {
        Companion.notifyDebugInfoChanged(iVideoPluginHost, i, str, str2, z);
    }

    @JvmStatic
    public static final void notifyDebugInfoChanged(IVideoPluginHost iVideoPluginHost, HashMap<Integer, List<DebugItem>> map) {
        Companion.notifyDebugInfoChanged(iVideoPluginHost, map);
    }

    @JvmStatic
    public static final void notifyResolutionDebugInfoChanged(IVideoPluginHost iVideoPluginHost, DefinitionEntity definitionEntity, VideoResolutionHelper.ResolutionInfo resolutionInfo) {
        Companion.notifyResolutionDebugInfoChanged(iVideoPluginHost, definitionEntity, resolutionInfo);
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return 214;
    }

    /* loaded from: classes12.dex */
    public static final class RowAdapter extends RecyclerView.Adapter<ViewHolder> {
        public ArrayList<DebugItem> data;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.data.size();
        }

        public static final class ViewHolder extends RecyclerView.ViewHolder {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
            }
        }

        public RowAdapter(ArrayList<DebugItem> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public final void updateData(List<DebugItem> newData) {
            Intrinsics.checkNotNullParameter(newData, "newData");
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.data, (Function1) new ALambdaS885S0100000_1(newData, (List<Long>) 345));
            this.data.addAll(newData);
            ArrayList<DebugItem> arrayList = this.data;
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator<DebugItem> it = arrayList.iterator();
            while (it.hasNext()) {
                DebugItem next = it.next();
                if (hashSet.add(next.getLabel())) {
                    arrayList2.add(next);
                }
            }
            this.data = new ArrayList<>(arrayList2);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            View view = holder.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.tt.miniapp.video.plugin.feature.debug.DebugLabelLayout");
            DebugItem debugItem = this.data.get(i);
            Intrinsics.checkNotNullExpressionValue(debugItem, "data[position]");
            ((DebugLabelLayout) view).setData(debugItem);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2504, parent, false);
            Intrinsics.checkNotNullExpressionValue(view, "view");
            return new ViewHolder(view);
        }
    }

    private final void initView() throws Throwable {
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        VideoGestureSupportViewGroup pluginMainContainer = getPluginMainContainer();
        Intrinsics.checkNotNull(pluginMainContainer, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2503, pluginMainContainer, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        this.rootView = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fqu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.debug_panel)");
        this.debugPanel = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        pluginMainContainer.addView(view);
    }

    public VideoDebugPlugin(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.groupToRowRv = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View] */
    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public boolean handleVideoEvent(IVideoPluginEvent iVideoPluginEvent) throws Throwable {
        Integer numValueOf;
        Serializable serializable;
        HashMap map;
        RowAdapter second;
        ViewGroup viewGroup = null;
        if (iVideoPluginEvent != null) {
            numValueOf = Integer.valueOf(iVideoPluginEvent.getType());
            if (numValueOf != null && numValueOf.intValue() == 200) {
                initView();
            }
            return super.handleVideoEvent(iVideoPluginEvent);
        }
        numValueOf = null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 901) {
                Bundle args = iVideoPluginEvent.getArgs();
                if (args != null) {
                    serializable = args.getSerializable("data");
                } else {
                    serializable = null;
                }
                if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                        int iIntValue = ((Number) key).intValue();
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "entry.value");
                        List<DebugItem> list = (List) value;
                        if (this.groupToRowRv.get(Integer.valueOf(iIntValue)) == null) {
                            RecyclerView recyclerView = new RecyclerView(getContext());
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams.topMargin = (int) UIUtils.dip2Px(recyclerView.getContext(), 2.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                            RowAdapter rowAdapter = new RowAdapter(new ArrayList());
                            recyclerView.setAdapter(rowAdapter);
                            ViewGroup viewGroup2 = this.debugPanel;
                            if (viewGroup2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("debugPanel");
                                viewGroup2 = null;
                            }
                            viewGroup2.addView(recyclerView);
                            this.groupToRowRv.put(Integer.valueOf(iIntValue), TuplesKt.to(recyclerView, rowAdapter));
                        }
                        Pair<RecyclerView, RowAdapter> pair = this.groupToRowRv.get(Integer.valueOf(iIntValue));
                        if (pair != null && (second = pair.getSecond()) != null) {
                            second.updateData(list);
                        }
                    }
                    ?? r0 = this.rootView;
                    if (r0 == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    } else {
                        viewGroup = r0;
                    }
                    viewGroup.setVisibility(0);
                }
                return true;
            }
            if (numValueOf.intValue() == 204) {
                View view = this.rootView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view = null;
                }
                view.setVisibility(8);
                ViewGroup viewGroup3 = this.debugPanel;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("debugPanel");
                } else {
                    viewGroup = viewGroup3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                this.groupToRowRv.clear();
                return true;
            }
        }
        return super.handleVideoEvent(iVideoPluginEvent);
    }

    public static final class Companion {
        @JvmStatic
        public final void notifyDebugInfoChanged(IVideoPluginHost host, HashMap<Integer, List<DebugItem>> map) {
            Intrinsics.checkNotNullParameter(host, "host");
            if (DebugUtil.isLocalTest() && map != null && !map.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("data", map);
                IVideoPlugin iVideoPluginFindPlugin = host.findPlugin(214);
                if (iVideoPluginFindPlugin != null) {
                    iVideoPluginFindPlugin.handleVideoEvent(new VideoCommonEvent(901, bundle));
                }
            }
        }

        @JvmStatic
        public final void notifyResolutionDebugInfoChanged(IVideoPluginHost host, DefinitionEntity definitionEntity, VideoResolutionHelper.ResolutionInfo resolutionInfo) {
            Intrinsics.checkNotNullParameter(host, "host");
            if (definitionEntity != null && resolutionInfo != null) {
                HashMap<Integer, List<DebugItem>> map = new HashMap<>();
                String string = resolutionInfo.resolution.toString(VideoRef.TYPE_VIDEO);
                Intrinsics.checkNotNullExpressionValue(string, "resolutionInfo.resolution.toString(TYPE_VIDEO)");
                String str = definitionEntity.format;
                str.toString();
                map.put(4, CollectionsKt__CollectionsKt.listOf((Object[]) new DebugItem[]{new DebugItem("resolution", string, false), new DebugItem("bitrate(kb/s)", String.valueOf((int) (resolutionInfo.bitrate / 1024.0f)), false), new DebugItem("file_size(kb)", String.valueOf((int) (resolutionInfo.fileSize / 1024.0f)), false), new DebugItem("format", str, false), new DebugItem("duration(s)", String.valueOf(definitionEntity.duration), false)}));
                notifyDebugInfoChanged(host, map);
            }
        }

        @JvmStatic
        public final void notifyDebugInfoChanged(IVideoPluginHost host, int i, String label, String value) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            notifyDebugInfoChanged(host, i, label, value, false);
        }

        @JvmStatic
        public final void notifyDebugInfoChanged(IVideoPluginHost host, int i, String label, String value, boolean z) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            HashMap<Integer, List<DebugItem>> map = new HashMap<>();
            map.put(Integer.valueOf(i), CollectionsKt__CollectionsJVMKt.listOf(new DebugItem(label, value, z)));
            notifyDebugInfoChanged(host, map);
        }
    }
}
