package com.ss.android.ugc.aweme.miniapp.anchor.adapter;

import X.C0XNL;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes23.dex */
public class HistoryAdapter extends RecyclerView.Adapter<ViewHolder> {
    public final List<String> a = new ArrayList();
    public final SearchElementsFragment b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<String> list = this.a;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    public HistoryAdapter(SearchElementsFragment searchElementsFragment) {
        this.b = searchElementsFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        if (i >= 0 && i <= getItemCount() - 1) {
            viewHolder2.a.setText((String) ((ArrayList) this.a).get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1db4, viewGroup, false));
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public final DmtTextView a;

        public ViewHolder(View view) {
            super(view);
            this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.history_name);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.history_delete), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.adapter.HistoryAdapter.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, getClass().getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                    String simpleName;
                    ViewHolder viewHolder = ViewHolder.this;
                    SearchElementsFragment searchElementsFragment = HistoryAdapter.this.b;
                    int adapterPosition = viewHolder.getAdapterPosition();
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(searchElementsFragment.getContext(), searchElementsFragment.c, 0);
                    ArrayList arrayList = new ArrayList(Arrays.asList(sharedPreferences.getString(searchElementsFragment.c, "").split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
                    arrayList.remove(adapterPosition);
                    if (arrayList.size() > 0) {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < arrayList.size(); i++) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append((String) arrayList.get(i));
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            sb.append(StringBuilderCache.release(sb2));
                        }
                        sharedPreferences.edit().putString(searchElementsFragment.c, sb.toString()).apply();
                    } else {
                        sharedPreferences.edit().clear().apply();
                    }
                    if (arrayList.size() < 3) {
                        searchElementsFragment.o.setVisibility(8);
                    }
                    HistoryAdapter historyAdapter = HistoryAdapter.this;
                    ((ArrayList) historyAdapter.a).clear();
                    ((ArrayList) historyAdapter.a).addAll(arrayList);
                    historyAdapter.notifyDataSetChanged();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(anonymousClass1.toString());
                            sb3.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.ada.HistoryAdapter$ViewHolder$1", "com_ss_android_ugc_aweme_miniapp_anchor_adapter_HistoryAdapter$ViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.adapter.HistoryAdapter.ViewHolder.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, getClass().getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view2) {
                    String simpleName;
                    ViewHolder viewHolder = ViewHolder.this;
                    SearchElementsFragment searchElementsFragment = HistoryAdapter.this.b;
                    CharSequence text = viewHolder.a.getText();
                    searchElementsFragment.e.setText(text);
                    searchElementsFragment.e.setSelection(text.length());
                    searchElementsFragment.wV();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.ada.HistoryAdapter$ViewHolder$2", "com_ss_android_ugc_aweme_miniapp_anchor_adapter_HistoryAdapter$ViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
