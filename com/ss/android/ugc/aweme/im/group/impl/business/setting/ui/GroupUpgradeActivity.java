package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1747150vSQ;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1831510xeU;
import X.InterfaceC1847080y3b;
import Y.ACListenerS0S0210000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import Y.AObjectS164S0100000_26;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ImGroupSettingApi;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupUpgradeActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.TaskListItem;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.TaskType;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.exview.ExTextView;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class GroupUpgradeActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int q = 0;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 364));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 359));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 360));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 361));
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 363));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 362));
    public Conversation l;

    /* renamed from: m, reason: collision with root package name */
    public ConversationModelImpl f10625m;
    public GroupUpgradeInfoResponse n;
    public int o;
    public boolean p;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "group_upgrade";
    }

    public final ExTextView Y3() {
        return (ExTextView) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        setResult(this.o, getIntent());
        super.finish();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.f10625m;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        X3();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void X3() {
        long conversationShortId;
        this.i.setValue(Boolean.TRUE);
        ImGroupSettingApi.LIZ.getClass();
        ImGroupSettingApi imGroupSettingApiLIZ = ImGroupSettingApi.Companion.LIZ();
        Conversation conversation = this.l;
        if (conversation != null) {
            conversationShortId = conversation.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        C1831510xeU.LIZJ(imGroupSettingApiLIZ.getGroupUpgradeInfoResponse(Long.valueOf(conversationShortId), null), new ApiObserver<GroupUpgradeInfoResponse>() { // from class: X.0xed
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGroupUpgradeInfo ");
                sb.append(e);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                this.d.i.setValue(Boolean.FALSE);
                ((View) this.d.k.getValue()).setVisibility(8);
                this.d.getStatusView().setVisibility(0);
                this.d.getStatusView().showError(false);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GroupUpgradeInfoResponse groupUpgradeInfoResponse) {
                boolean z;
                List<TaskListItem> arrayList;
                boolean z2;
                List<TaskListItem> taskList;
                Integer statusCode;
                GroupUpgradeInfoResponse groupUpgradeInfoResponse2 = groupUpgradeInfoResponse;
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGroupUpgradeInfo ");
                sb.append(groupUpgradeInfoResponse2);
                String conversationId = null;
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (groupUpgradeInfoResponse2 != null && (statusCode = groupUpgradeInfoResponse2.getStatusCode()) != null && statusCode.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    GroupUpgradeActivity groupUpgradeActivity = this.d;
                    groupUpgradeActivity.n = groupUpgradeInfoResponse2;
                    groupUpgradeActivity.i.setValue(Boolean.FALSE);
                    this.d.getStatusView().setVisibility(8);
                    ((View) this.d.k.getValue()).setVisibility(0);
                    GroupUpgradeActivity groupUpgradeActivity2 = this.d;
                    if (!groupUpgradeActivity2.p) {
                        groupUpgradeActivity2.p = true;
                        String str = C1848800y6N.LIZ;
                        Conversation conversation2 = groupUpgradeActivity2.l;
                        if (conversation2 != null) {
                            conversationId = conversation2.getConversationId();
                        }
                        GroupUpgradeActivity groupUpgradeActivity3 = this.d;
                        C1848800y6N.LJIJ(conversationId, groupUpgradeActivity3.n, GroupConfigsManager.LJJJJJ(groupUpgradeActivity3.l));
                    }
                    GroupUpgradeActivity groupUpgradeActivity4 = this.d;
                    groupUpgradeActivity4.getClass();
                    ((RecyclerView) groupUpgradeActivity4._$_findCachedViewById(R.id.k_e_res_0x7f0a4c43)).setLayoutManager(new LinearLayoutManager(groupUpgradeActivity4));
                    GroupUpgradeInfoResponse groupUpgradeInfoResponse3 = groupUpgradeActivity4.n;
                    if (groupUpgradeInfoResponse3 == null || (arrayList = groupUpgradeInfoResponse3.getTaskList()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    ((RecyclerView) groupUpgradeActivity4._$_findCachedViewById(R.id.k_e_res_0x7f0a4c43)).setAdapter(new RecyclerView.Adapter<C1223050hp6>(arrayList, groupUpgradeActivity4) { // from class: X.0hp7
                        public final List<TaskListItem> a;
                        public final boolean b;

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final int getItemCount() {
                            return this.a.size();
                        }

                        {
                            Intrinsics.checkNotNullParameter(arrayList, "groupUpgradeInfoList");
                            Intrinsics.checkNotNullParameter(groupUpgradeActivity4, "context");
                            this.a = arrayList;
                            this.b = false;
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d164e, parent, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return new C1223050hp6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                            C1223050hp6 holder = (C1223050hp6) viewHolder;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            TaskListItem taskListItem = this.a.get(i);
                            boolean z3 = this.b;
                            holder.getClass();
                            Intrinsics.checkNotNullParameter(taskListItem, "taskListItem");
                            ViewExtensionsKt.makeGone(holder.b);
                            ViewExtensionsKt.makeGone(holder.c);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, null);
                            holder.a.setText(taskListItem.getTaskName());
                            Integer taskType = taskListItem.getTaskType();
                            int value = TaskType.VERIFIED.getValue();
                            if (taskType != null && taskType.intValue() == value) {
                                Integer taskStatus = taskListItem.getTaskStatus();
                                if (taskStatus != null && taskStatus.intValue() == 1) {
                                    holder.i2();
                                    return;
                                }
                                holder.j2();
                                C1223050hp6.h2(holder, R.string.__res_0x7f114232, null, 2);
                                View itemView = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS0S0210000_2(holder, z3, taskListItem, 15));
                                return;
                            }
                            int value2 = TaskType.SCHEMA_COMMON.getValue();
                            if (taskType != null && taskType.intValue() == value2) {
                                Integer taskStatus2 = taskListItem.getTaskStatus();
                                if (taskStatus2 != null && taskStatus2.intValue() == 1) {
                                    holder.i2();
                                    return;
                                }
                                holder.j2();
                                C1223050hp6.h2(holder, 0, taskListItem.getTaskDesc(), 1);
                                View itemView2 = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView2, new ACListenerS40S0100000_2(taskListItem, 2707));
                                return;
                            }
                            Integer taskStatus3 = taskListItem.getTaskStatus();
                            if (taskStatus3 != null && taskStatus3.intValue() == 1) {
                                holder.i2();
                            } else {
                                C1223050hp6.h2(holder, 0, taskListItem.getTaskDesc(), 1);
                            }
                        }
                    });
                    GroupUpgradeInfoResponse groupUpgradeInfoResponse4 = groupUpgradeActivity4.n;
                    if (groupUpgradeInfoResponse4 != null && (taskList = groupUpgradeInfoResponse4.getTaskList()) != null) {
                        if (!(taskList instanceof Collection) || !taskList.isEmpty()) {
                            Iterator<T> it = taskList.iterator();
                            while (it.hasNext()) {
                                Integer taskStatus = ((TaskListItem) it.next()).getTaskStatus();
                                if (taskStatus == null || taskStatus.intValue() != 1) {
                                    z2 = false;
                                    break;
                                }
                            }
                        }
                        z2 = true;
                    } else {
                        z2 = false;
                        break;
                    }
                    ((View) groupUpgradeActivity4.g.getValue()).setVisibility(0);
                    ((ImageView) groupUpgradeActivity4.h.getValue()).setVisibility(0);
                    groupUpgradeActivity4.Y3().setVisibility(0);
                    if (ConversationExtKt.LJJJJIZL(groupUpgradeActivity4.l) < GroupConfigsManager.LJJJJJ(groupUpgradeActivity4.l) && groupUpgradeActivity4.o == 0) {
                        if (z2) {
                            groupUpgradeActivity4.Z3(R.string.__res_0x7f11422a, R.color.__res_0x7f060ea6, ContextCompat.getDrawable(groupUpgradeActivity4, R.drawable.im_bg_upgrade_group_submit), true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(groupUpgradeActivity4.Y3(), new ACListenerS73S0100000_36(groupUpgradeActivity4, 29));
                            return;
                        } else {
                            groupUpgradeActivity4.Z3(R.string.__res_0x7f11422a, R.color.__res_0x7f060ea6, ContextCompat.getDrawable(groupUpgradeActivity4, R.drawable.im_bg_upgrade_group_submit), false);
                            return;
                        }
                    }
                    groupUpgradeActivity4.Z3(R.string.__res_0x7f114224, R.color.__res_0x7f060ea6, ContextCompat.getDrawable(groupUpgradeActivity4, R.color.__res_0x7f06002e), false);
                    return;
                }
                this.d.i.setValue(Boolean.FALSE);
                ((View) this.d.k.getValue()).setVisibility(8);
                this.d.getStatusView().setVisibility(0);
                this.d.getStatusView().showError(false);
            }
        }, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupUpgradeActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupUpgradeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupUpgradeActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupUpgradeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String conversationId;
        String name = GroupUpgradeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d164d);
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        ((ImTextTitleBar) this.e.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xee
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
        this.i.observe(this, new AObjectS164S0100000_26(this, 97));
        String string = getResources().getString(R.string.__res_0x7f11422d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        C1747150vSQ c1747150vSQ = new C1747150vSQ(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0601f2));
        c1747150vSQ.d = "https://fe.amemv.com/social/page/social_stable/pages/im/index.html";
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "《抖音群聊服务协议》", 0, false, 6, (Object) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1747150vSQ, iIndexOf$default, iIndexOf$default + 10, 33);
        ((TextView) this.g.getValue()).setText(spannableString);
        ((TextView) this.g.getValue()).setMovementMethod(LinkMovementMethod.getInstance());
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.title(R.string.__res_0x7f11455a);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2624));
            statusView.setBuilder(builderCreateDefaultBuilder);
        }
        Intent intent = getIntent();
        Serializable serializableExtra = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("conversation");
        }
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.bytedance.im.core.model.Conversation");
        Conversation conversation = (Conversation) serializableExtra;
        this.l = conversation;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0) {
            Conversation conversation2 = this.l;
            Intrinsics.checkNotNull(conversation2);
            String conversationId2 = conversation2.getConversationId();
            Intrinsics.checkNotNull(conversationId2);
            this.f10625m = C1754620veT.LIZ(conversationId2);
            return;
        }
        IMLog.i("GroupUpgradeActivity", "conversationIdIsNullOrEmpty");
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupUpgradeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Z3(int i, int i2, Drawable drawable, boolean z) {
        Y3().setText(i);
        Y3().setBackground(drawable);
        Y3().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060ea6));
        Y3().setEnabled(z);
        if (!z) {
            Y3().setAlpha(0.4f);
        } else {
            Y3().setAlpha(1.0f);
        }
    }
}
