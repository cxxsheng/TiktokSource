package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement;

import X.C1032520crn;
import X.C1033800ctr;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1831510xeU;
import X.C1836170xm0;
import X.C1836180xm1;
import X.C1846880y3H;
import X.C1860190yOk;
import X.C1860330yOy;
import X.C398060FcP;
import X.C577120MdX;
import X.InterfaceC1847080y3b;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.im.core.client.StrangerBoxModelImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.model.FilteredSessionDataModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.PrivateChatManagementApi;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.PrivateChatManagementConfigResponse;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.view.RecommendPrivateChatCardView;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class PrivateMessageManagementActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int k = 0;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 688));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 687));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 685));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 684));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 686));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 618));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "PrivateMessageManagementActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C1860190yOk.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C1836170xm0 c1836170xm0 = ((RecommendPrivateChatCardView) this.g.getValue()).g;
        if (c1836170xm0 != null) {
            c1836170xm0.notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Object value = this.i.getValue();
        value.getClass();
        C1860330yOy.LIZ().getClass();
        ((CopyOnWriteArraySet) StrangerBoxModelImpl.c.getValue()).remove(value);
        ImMonitorHelper.LIZJ("private_session_manage_event");
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.pri16.PrivateMessageManagementActivity", "com_ss_android_ugc_aweme_im_sdk_privatemessagemanagement_PrivateMessageManagementActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.pri16.PrivateMessageManagementActivity", "com_ss_android_ugc_aweme_im_sdk_privatemessagemanagement_PrivateMessageManagementActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = this.d.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Subscribe
    public final void onEvent(ChatRoomEvent event) {
        C1836170xm0 c1836170xm0;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.getEvent(), "event_closed") && (c1836170xm0 = ((RecommendPrivateChatCardView) this.g.getValue()).g) != null) {
            c1836170xm0.notifyDataSetChanged();
        }
    }

    public final void X3(List<? extends Object> list) {
        List<? extends Object> listSubList;
        int size;
        RecommendPrivateChatCardView recommendPrivateChatCardView = (RecommendPrivateChatCardView) this.g.getValue();
        recommendPrivateChatCardView.b.setVisibility(0);
        if (list == null) {
            listSubList = CollectionsKt__CollectionsKt.emptyList();
            size = 0;
        } else {
            if (list.size() > 5) {
                listSubList = list.subList(0, 5);
            } else {
                listSubList = list;
            }
            size = list.size();
        }
        if (listSubList != null && !listSubList.isEmpty()) {
            listSubList.size();
            recommendPrivateChatCardView.LIZ(false);
            C1836170xm0 c1836170xm0 = recommendPrivateChatCardView.g;
            if (c1836170xm0 != null) {
                c1836170xm0.setData(listSubList);
            }
            if (size > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Context context = recommendPrivateChatCardView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C577120MdX.LIZLLL(R.style.__res_0x7f1208f3, context, spannableStringBuilder, String.valueOf(size));
                Context context2 = recommendPrivateChatCardView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C577120MdX.LIZLLL(R.style.__res_0x7f1208f2, context2, spannableStringBuilder, recommendPrivateChatCardView.getResources().getString(R.string.__res_0x7f114750));
                recommendPrivateChatCardView.d.setText(spannableStringBuilder);
                recommendPrivateChatCardView.c.setVisibility(0);
            } else {
                recommendPrivateChatCardView.c.setVisibility(8);
            }
        } else {
            recommendPrivateChatCardView.LIZ(true);
        }
        ((DmtStatusView) this.f.getValue()).reset();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0kiK, X.0xm0, androidx.recyclerview.widget.RecyclerView$Adapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = PrivateMessageManagementActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        ImMonitorHelper.LIZIZ("private_session_manage_event");
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d165f);
        ((ViewGroup) findViewById(R.id.hkp)).addView(View.inflate(ZoomUtils.LJIILL(this, C1846880y3H.LIZ, true), R.layout.__res_0x7f0d1660, null));
        DmtStatusView dmtStatusView = (DmtStatusView) this.f.getValue();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        RecommendPrivateChatCardView recommendPrivateChatCardView = (RecommendPrivateChatCardView) this.g.getValue();
        final FilteredSessionDataModel provider = (FilteredSessionDataModel) this.i.getValue();
        PrivateMessageManagementActivity$initParams$1 privateMessageManagementActivity$initParams$1 = new PrivateMessageManagementActivity$initParams$1(this);
        recommendPrivateChatCardView.getClass();
        Intrinsics.checkNotNullParameter(provider, "provider");
        recommendPrivateChatCardView.h = privateMessageManagementActivity$initParams$1;
        recommendPrivateChatCardView.e.setLayoutManager(new WrapLinearLayoutManager(recommendPrivateChatCardView.getContext()));
        ?? r1 = new C1836180xm1(this, provider) { // from class: X.0xm0
            public final InterfaceC1838070xp4 H;

            @Override // X.C1836180xm1
            public final void LLLLZLLLI(AbstractC1859050yMu session) {
                Intrinsics.checkNotNullParameter(session, "session");
                if (session.LJIIIIZZ() == null) {
                    session.LJJJIL(new HashMap<>());
                }
                HashMap<String, String> mapLJIIIIZZ = session.LJIIIIZZ();
                if (mapLJIIIIZZ != null) {
                    mapLJIIIIZZ.put("enter_method", "chat_manage_recommend");
                }
            }

            @Override // X.C1836180xm1, com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter
            public final C1859030yMs LLLLZIL(final View view, final C0B7U callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                final InterfaceC1838070xp4 interfaceC1838070xp4 = this.H;
                return new C1838050xp2(view, callback, interfaceC1838070xp4) { // from class: X.0xp3
                    @Override // X.C1838050xp2
                    public final boolean K2() {
                        return true;
                    }

                    @Override // X.C1859030yMs
                    public final void C2() {
                        super.C2();
                    }

                    @Override // X.C1838050xp2, X.C1859030yMs, X.C1859020yMr
                    public final void j2(AbstractC1859050yMu abstractC1859050yMu, int i) {
                        this.W = true;
                        super.j2(abstractC1859050yMu, i);
                        H2(UnitUtils.sp2px(36.0d));
                        this.f3828t.setVisibility(4);
                    }

                    @Override // X.C1838050xp2, X.C1859020yMr
                    public final void r2(C1859600yNn params, LifecycleOwner lifecycleOwner) {
                        int iLJIILIIL;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                        params.LJIILIIL = C1850840y9f.LIZ;
                        params.LJIIJ = "chat_manage_recommend";
                        params.LJIILJJIL = o2();
                        AbstractC1859050yMu abstractC1859050yMu = this.y;
                        int iLJIJJLI = 0;
                        if (abstractC1859050yMu != null) {
                            iLJIILIIL = abstractC1859050yMu.LJIILIIL();
                        } else {
                            iLJIILIIL = 0;
                        }
                        params.LJIIJJI = iLJIILIIL;
                        AbstractC1859050yMu abstractC1859050yMu2 = this.y;
                        if (abstractC1859050yMu2 != null) {
                            iLJIJJLI = abstractC1859050yMu2.LJIJJLI();
                        }
                        params.LJIIL = iLJIJJLI;
                        SessionPageEventUtils.LJ(params);
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1838070xp4, "sessionManageDataProvider");
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, provider, null);
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(provider, "sessionManageDataProvider");
                this.H = provider;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                super.onBindViewHolder(holder, i, payloads);
                MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("private_session_manage_event");
                if (monitorDataLIZ != null) {
                    monitorDataLIZ.endInViewHolder(LLLLZLL(), i);
                }
            }
        };
        r1.LLLLZLLIL(recommendPrivateChatCardView.e);
        r1.LLLLL();
        r1.setShowFooter(false);
        recommendPrivateChatCardView.g = r1;
        recommendPrivateChatCardView.e.setAdapter(r1);
        ((DmtStatusView) this.f.getValue()).showLoading();
        ((LiveData) ((FilteredSessionDataModel) this.i.getValue()).o.getValue()).observe(this, new C398060FcP(new ALambdaS920S0100000_36(this, 338)));
        ((FilteredSessionDataModel) this.i.getValue()).al1(new ALambdaS920S0100000_36(this, 339));
        ((C1033800ctr) this.j.getValue()).a.observe(this, new C398060FcP(new ALambdaS908S0100000_24(this, 516)));
        ((ImTextTitleBar) this.e.getValue()).setTitle(R.string.__res_0x7f114667);
        ((ImTextTitleBar) this.e.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xlT
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                this.LIZ.finish();
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.jo5)).setLayoutManager(new GridLayoutManager(this, 3));
        ((RecyclerView) _$_findCachedViewById(R.id.jo5)).setAdapter(new C1032520crn());
        final C1033800ctr c1033800ctr = (C1033800ctr) this.j.getValue();
        c1033800ctr.getClass();
        PrivateChatManagementApi.LIZ.getClass();
        C1831510xeU.LIZJ(PrivateChatManagementApi.Companion.LIZIZ.getValue().getPrivateManagementConfig(), new ApiObserver<PrivateChatManagementConfigResponse>() { // from class: X.0xhA
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                IMLog.e(e);
                c1033800ctr.a.setValue(C1853530yE0.LIZ());
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(PrivateChatManagementConfigResponse privateChatManagementConfigResponse) {
                PrivateChatManagementConfigResponse privateChatManagementConfigResponse2 = privateChatManagementConfigResponse;
                if (privateChatManagementConfigResponse2 != null && privateChatManagementConfigResponse2.status_code == 0) {
                    c1033800ctr.a.setValue(privateChatManagementConfigResponse2.LJJLIIIJLJLI());
                    try {
                        C1754050vdY.LJ().LIZ.storeString("key_private_message_management_config_function_list", GsonUtil.LJIIJJI(privateChatManagementConfigResponse2.LJJLIIIJLJLI()));
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.mes6", "seprimeman3confun1li", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog.e("setPrivateMessageManagementConfigFunctionList:", e);
                        return;
                    }
                }
                c1033800ctr.a.setValue(C1853530yE0.LIZ());
            }
        }, null);
        MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("private_session_manage_event");
        if (monitorDataLIZ != null) {
            MonitorData.traceTag$default(monitorDataLIZ, "after_activity_create", null, 2, null);
        }
        EventBusWrapper.register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PrivateMessageManagementActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
