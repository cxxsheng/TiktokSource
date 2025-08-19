package com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework;

import X.C0ERO;
import X.C394760FTb;
import X.C394950FTu;
import X.C394960FTv;
import X.C395020FUb;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.model.SubscribeChannelType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeMobThreadOpt;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeOptimizeConfig;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework.CommonSubscribeServiceAccountAdapter;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.viewmodel.CommonSubscribeManageViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes54.dex */
public final class CommonSubscribeServiceAccountAdapter extends RecyclerView.Adapter<C394950FTu> {
    public final RecyclerView a;
    public final List<ServiceAccount> b;
    public final CommonSubscribeManageViewModel c;
    public final Set<String> d;
    public final CoroutineDispatcher e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final void LLLLL() {
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.c.d.getValue(), this.e, null, new CommonSubscribeServiceAccountAdapter$tryMobInSightItemShow$1(this, null), 2, null);
    }

    public final void LLLLJI(ServiceAccount serviceAccount) {
        Iterator<ServiceAccount> it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), serviceAccount.getId())) {
                if (i >= 0) {
                    this.b.set(i, serviceAccount);
                    notifyItemChanged(i, 1);
                    return;
                }
                return;
            }
            i++;
        }
    }

    public static String LLLLIL(ServiceAccount serviceAccount) {
        List<Subcategory> subcategoryList;
        SubscribeChannel subscribeChannel;
        if (C394760FTb.LIZIZ(serviceAccount)) {
            if (((C0ERO) CommonSubscribeOptimizeConfig.LIZIZ.getValue()).LIZ() && (subcategoryList = serviceAccount.getSubcategoryList()) != null && !subcategoryList.isEmpty()) {
                for (Subcategory subcategory : subcategoryList) {
                    List<SubscribeChannel> channelList = subcategory.getChannelList();
                    if (channelList != null && channelList.size() == 1) {
                        List<SubscribeChannel> channelList2 = subcategory.getChannelList();
                        String id = null;
                        if (channelList2 != null) {
                            subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) channelList2);
                            if (subscribeChannel != null) {
                                id = subscribeChannel.getId();
                            }
                        } else {
                            subscribeChannel = null;
                        }
                        if (!Intrinsics.areEqual(id, SubscribeChannelType.CARD.getValue()) || C394760FTb.LIZLLL(subscribeChannel)) {
                        }
                    }
                }
                return "不接收";
            }
            List<Subcategory> subcategoryList2 = serviceAccount.getSubcategoryList();
            if (subcategoryList2 != null && (!(subcategoryList2 instanceof Collection) || !subcategoryList2.isEmpty())) {
                Iterator<T> it = subcategoryList2.iterator();
                while (it.hasNext()) {
                    if (!C394760FTb.LIZJ((Subcategory) it.next())) {
                        return "部分接收";
                    }
                }
            }
            if (C394760FTb.LJFF(serviceAccount)) {
                return "免打扰";
            }
            return "接收";
        }
        return "不接收";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1546, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C394950FTu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        View view;
        final C394950FTu holder = (C394950FTu) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i + 1 == getItemCount() && (view = holder.d) != null) {
            view.setVisibility(8);
        }
        ServiceAccount serviceAccount = this.b.get(i);
        DuxTextView duxTextView = holder.b;
        if (duxTextView != null) {
            duxTextView.setText(serviceAccount.getName());
        }
        DuxTextView duxTextView2 = holder.c;
        if (duxTextView2 != null) {
            duxTextView2.setText(LLLLIL(serviceAccount));
        }
        SmartImageView smartImageView = holder.a;
        if (smartImageView != null) {
            C395020FUb c395020FUb = C395020FUb.LIZ;
            Integer numValueOf = Integer.valueOf(serviceAccount.getServiceAccountIconType());
            c395020FUb.getClass();
            C395020FUb.LJ(smartImageView, numValueOf);
            C395020FUb.LJFF(smartImageView, true);
            C395020FUb.LIZJ(smartImageView, serviceAccount.getIconUrl(), "common_subscribe_manage");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.0FTs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC394930FTs.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC394930FTs viewOnClickListenerC394930FTs, View view2) {
                String string;
                CharSequence text;
                FragmentActivity fragmentActivity;
                ServiceAccount serviceAccount2 = viewOnClickListenerC394930FTs.a.b.get(i);
                final CommonSubscribeServiceAccountAdapter commonSubscribeServiceAccountAdapter = viewOnClickListenerC394930FTs.a;
                WeakReference<FragmentActivity> weakReference = commonSubscribeServiceAccountAdapter.c.a;
                if (weakReference != null && (fragmentActivity = weakReference.get()) != null) {
                    String str = commonSubscribeServiceAccountAdapter.c.b;
                    if (str == null) {
                        str = "notice_manage_page";
                    }
                    String id = serviceAccount2.getId();
                    String name = serviceAccount2.getName();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("service_account", serviceAccount2);
                    OnActivityResultCallback onActivityResultCallback = new OnActivityResultCallback() { // from class: X.0FTt
                        @Override // com.bytedance.router.OnActivityResultCallback
                        public final void onActivityResult(int i2, int i3, Intent intent) {
                            ServiceAccount serviceAccount3;
                            if (i3 == -1) {
                                Serializable serializableExtra = null;
                                if (intent != null) {
                                    serializableExtra = intent.getSerializableExtra("service_account");
                                }
                                if ((serializableExtra instanceof ServiceAccount) && (serviceAccount3 = (ServiceAccount) serializableExtra) != null) {
                                    commonSubscribeServiceAccountAdapter.LLLLJI(serviceAccount3);
                                }
                            }
                        }
                    };
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//common/subscribe/manage/detail");
                    smartRouteBuildRoute.withParam("enter_from", str);
                    smartRouteBuildRoute.withParam("service_account_id", id);
                    smartRouteBuildRoute.withParam("service_account_name", name);
                    smartRouteBuildRoute.withParam("bundle", bundle);
                    smartRouteBuildRoute.withParam("trigger_time", SystemClock.elapsedRealtime());
                    smartRouteBuildRoute.open(0, onActivityResultCallback);
                }
                String id2 = serviceAccount2.getId();
                String name2 = serviceAccount2.getName();
                DuxTextView duxTextView3 = holder.c;
                String simpleName = null;
                if (duxTextView3 != null && (text = duxTextView3.getText()) != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("notice_id", id2);
                eventMapBuilderNewBuilder.appendParam("notice_name", name2);
                eventMapBuilderNewBuilder.appendParam("notice_status", string);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_manage_cell_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "trackNoticeManageCellClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC394930FTs.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.ui.fra1.CommonSubscribeServiceAccountAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_framework_CommonSubscribeServiceAccountAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C394950FTu holder = (C394950FTu) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        DuxTextView duxTextView = holder.c;
        if (duxTextView == null) {
            return;
        }
        duxTextView.setText(LLLLIL(this.b.get(i)));
    }

    public CommonSubscribeServiceAccountAdapter(RecyclerView recyclerView, List<ServiceAccount> data, CommonSubscribeManageViewModel viewModel) {
        CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = recyclerView;
        this.b = data;
        this.c = viewModel;
        this.d = Collections.synchronizedSet(new LinkedHashSet());
        if (((Boolean) CommonSubscribeMobThreadOpt.LIZ.getValue()).booleanValue()) {
            coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = Dispatchers.getMain();
        } else {
            coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        }
        this.e = coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO;
        WeakReference<FragmentActivity> weakReference = viewModel.a;
        if (weakReference != null && (fragmentActivity = weakReference.get()) != null) {
            ((LiveData) viewModel.h.getValue()).observe(fragmentActivity, new C394960FTv(new ALambdaS892S0100000_8(this, 163)));
            ((LiveData) viewModel.g.getValue()).observe(fragmentActivity, new C394960FTv(new ALambdaS892S0100000_8(this, 164)));
            ((LiveData) viewModel.i.getValue()).observe(fragmentActivity, new C394960FTv(new ALambdaS892S0100000_8(this, 165)));
        }
    }
}
