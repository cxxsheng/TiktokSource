package com.tt.miniapp.cast;

import X.C0XNL;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CastDevicesAdapter extends RecyclerView.Adapter<CastDevicesViewHolder> {
    public final Function3<CastDevicesAdapter, Integer, ServiceInfoWrapper, Unit> callback;
    public List<ServiceInfoWrapper> mWrapperList;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ServiceInfoWrapper> list = this.mWrapperList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    private final ServiceInfoWrapper findSelectedItem() {
        List<ServiceInfoWrapper> list = this.mWrapperList;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ServiceInfoWrapper serviceInfoWrapper = (ServiceInfoWrapper) obj;
                if (serviceInfoWrapper.isSelected()) {
                    return serviceInfoWrapper;
                }
                i = i2;
            }
            return null;
        }
        return null;
    }

    public final void notifyItemUnSelected() {
        List<ServiceInfoWrapper> list = this.mWrapperList;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ServiceInfoWrapper serviceInfoWrapper = (ServiceInfoWrapper) obj;
                if (serviceInfoWrapper.isSelected()) {
                    serviceInfoWrapper.setSelected(false);
                    notifyItemChanged(i);
                    return;
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CastDevicesAdapter(Function3<? super CastDevicesAdapter, ? super Integer, ? super ServiceInfoWrapper, Unit> function3) {
        this.callback = function3;
    }

    public final void setWrapperData(List<ServiceInfoWrapper> list) {
        ServiceInfoWrapper serviceInfoWrapperFindSelectedItem;
        String str;
        if (list == null) {
            return;
        }
        if (this.mWrapperList == null || (serviceInfoWrapperFindSelectedItem = findSelectedItem()) == null) {
            this.mWrapperList = list;
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ServiceInfoWrapper serviceInfoWrapper = (ServiceInfoWrapper) it.next();
                ServiceInfo serviceInfo = serviceInfoWrapper.getServiceInfo();
                if (serviceInfo != null) {
                    String str2 = serviceInfo.ip;
                    String str3 = serviceInfo.name;
                    ServiceInfo serviceInfo2 = serviceInfoWrapperFindSelectedItem.getServiceInfo();
                    String str4 = null;
                    if (serviceInfo2 != null) {
                        str = serviceInfo2.ip;
                    } else {
                        str = null;
                    }
                    ServiceInfo serviceInfo3 = serviceInfoWrapperFindSelectedItem.getServiceInfo();
                    if (serviceInfo3 != null) {
                        str4 = serviceInfo3.name;
                    }
                    if (str2 != null && str2.length() != 0 && Intrinsics.areEqual(str2, str) && str3 != null && str3.length() != 0 && Intrinsics.areEqual(str3, str4)) {
                        serviceInfoWrapper.setSelected(true);
                        break;
                    }
                }
            }
            this.mWrapperList = list;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CastDevicesViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24c5, parent, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return new CastDevicesViewHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CastDevicesViewHolder holder, final int i) {
        List<ServiceInfoWrapper> list;
        final ServiceInfoWrapper serviceInfoWrapper;
        ServiceInfo serviceInfo;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<ServiceInfoWrapper> list2 = this.mWrapperList;
        if (list2 == null || list2.isEmpty() || (list = this.mWrapperList) == null || (serviceInfoWrapper = list.get(i)) == null || (serviceInfo = serviceInfoWrapper.getServiceInfo()) == null) {
            return;
        }
        boolean zIsSelected = serviceInfoWrapper.isSelected();
        holder.getVCastDeviceName().setText(serviceInfo.name);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: com.tt.miniapp.cast.CastDevicesAdapter.onBindViewHolder.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_cast_CastDevicesAdapter$onBindViewHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_cast_CastDevicesAdapter$onBindViewHolder$1__onClick$___twin___(View view) {
                CastDevicesAdapter castDevicesAdapter = CastDevicesAdapter.this;
                Function3<CastDevicesAdapter, Integer, ServiceInfoWrapper, Unit> function3 = castDevicesAdapter.callback;
                if (function3 != null) {
                    function3.invoke(castDevicesAdapter, Integer.valueOf(i), serviceInfoWrapper);
                }
            }

            public static void com_tt_miniapp_cast_CastDevicesAdapter$onBindViewHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_cast_CastDevicesAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_cast_CastDevicesAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_cast_CastDevicesAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_cast_CastDevicesAdapter$onBindViewHolder$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.cas.CastDevicesAdapter$onBindViewHolder$1", "com_tt_miniapp_cast_CastDevicesAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (zIsSelected) {
            holder.getVIvCastDeviceSelectedIcon().setVisibility(0);
            holder.getVCastDeviceName().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        } else {
            holder.getVIvCastDeviceSelectedIcon().setVisibility(8);
            holder.getVCastDeviceName().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
    }
}
