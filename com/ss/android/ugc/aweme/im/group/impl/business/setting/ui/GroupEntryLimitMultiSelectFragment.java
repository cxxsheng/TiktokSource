package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC1754990vf4;
import X.C0XNL;
import X.C1832920xgl;
import X.C1832960xgp;
import X.C1833040xgx;
import X.C1833070xh0;
import X.C678020Qbt;
import X.InterfaceC1847080y3b;
import Y.AObjectS326S0100000_36;
import Y.AObjectS824S0100000_16;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEntryLimitMultiSelectFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupEntryLimitHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupEntryLimitMultiSelectFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1833070xh0 Companion = new Object() { // from class: X.0xh0
    };
    public Function2<? super C1832960xgp, ? super String, Unit> changeCallback;
    public String conversationId;
    public final Lazy conversationModel$delegate;
    public GroupSettingDialog groupSettingDialog;
    public ImTextTitleBar imTitleBar;
    public boolean isLiveHalfScreen;
    public Function0<String> limitJsonStringProvider;
    public int parentHeight;
    public RecyclerView recyclerView;
    public C1833040xgx selectConfig;
    public C1832960xgp selectMenuGroup;
    public String selectMenuGroupKey;
    public String selectMenuValue;
    public DmtStatusView statusView;
    public DmtTextView tvDesc;
    public DmtTextView tvSelectTitle;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupEntryLimitMultiSelectFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GroupEntryLimitMultiSelectFragment";
    }

    private final AbstractC1754990vf4 getConversationModel() {
        return (AbstractC1754990vf4) this.conversationModel$delegate.getValue();
    }

    public GroupEntryLimitMultiSelectFragment() {
        this.conversationId = "";
        this.conversationModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 346));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new InnerDialog(this, context, R.style.__res_0x7f1208cb);
    }

    public final class InnerDialog extends BottomSheetDialog {
        public final /* synthetic */ GroupEntryLimitMultiSelectFragment this$0;

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                GroupEntryLimitMultiSelectFragment groupEntryLimitMultiSelectFragment = this.this$0;
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                if (bottomSheetBehaviorFrom != null) {
                    bottomSheetBehaviorFrom.setState(3);
                }
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                layoutParams.width = -1;
                int i = groupEntryLimitMultiSelectFragment.parentHeight;
                if (i != 0) {
                    layoutParams.height = i;
                } else {
                    layoutParams.height = -1;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(GroupEntryLimitMultiSelectFragment groupEntryLimitMultiSelectFragment, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = groupEntryLimitMultiSelectFragment;
        }
    }

    private final void initView(View view) {
        String strLIZ;
        String strLIZLLL;
        String strLIZIZ;
        final List<C1832960xgp> listLJ;
        String strLIZLLL2;
        String strLIZ2;
        ImTextTitleBar imTextTitleBar;
        this.imTitleBar = (ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        this.tvSelectTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._291_res_0x7f0abdb9);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.tvDesc = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.statusView = dmtStatusView;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        GroupSettingDialog groupSettingDialog = (GroupSettingDialog) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xpv);
        this.groupSettingDialog = groupSettingDialog;
        if (groupSettingDialog != null) {
            groupSettingDialog.setFragmentManager(getFragmentManager());
        }
        ImTextTitleBar imTextTitleBar2 = this.imTitleBar;
        if (imTextTitleBar2 != null) {
            imTextTitleBar2.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xgz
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
                    this.LIZ.dismissAllowingStateLoss();
                }
            });
        }
        if (this.isLiveHalfScreen && (imTextTitleBar = this.imTitleBar) != null) {
            imTextTitleBar.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the selectConfig value is ");
        sb.append(this.selectConfig);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        C1833040xgx c1833040xgx = this.selectConfig;
        String strLIZIZ2 = null;
        if (c1833040xgx != null) {
            strLIZ = c1833040xgx.LIZ();
        } else {
            strLIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            ImTextTitleBar imTextTitleBar3 = this.imTitleBar;
            if (imTextTitleBar3 != null) {
                C1833040xgx c1833040xgx2 = this.selectConfig;
                if (c1833040xgx2 != null) {
                    strLIZ2 = c1833040xgx2.LIZ();
                } else {
                    strLIZ2 = null;
                }
                imTextTitleBar3.setTitle(strLIZ2);
            }
        } else {
            IMLog.LIZJ("the selectConfig menuTitle is null or empty ");
        }
        C1833040xgx c1833040xgx3 = this.selectConfig;
        if (c1833040xgx3 != null) {
            strLIZLLL = c1833040xgx3.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (!TextUtils.isEmpty(strLIZLLL)) {
            DmtTextView dmtTextView = this.tvSelectTitle;
            if (dmtTextView != null) {
                C1833040xgx c1833040xgx4 = this.selectConfig;
                if (c1833040xgx4 != null) {
                    strLIZLLL2 = c1833040xgx4.LIZLLL();
                } else {
                    strLIZLLL2 = null;
                }
                dmtTextView.setText(strLIZLLL2);
            }
        } else {
            IMLog.LIZJ("the selectConfig selectTypeTitle is null or empty ");
        }
        C1833040xgx c1833040xgx5 = this.selectConfig;
        if (c1833040xgx5 != null) {
            strLIZIZ = c1833040xgx5.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            DmtTextView dmtTextView2 = this.tvDesc;
            if (dmtTextView2 != null) {
                C1833040xgx c1833040xgx6 = this.selectConfig;
                if (c1833040xgx6 != null) {
                    strLIZIZ2 = c1833040xgx6.LIZIZ();
                }
                dmtTextView2.setText(strLIZIZ2);
            }
        } else {
            IMLog.LIZJ("the selectConfig ruleDesc is null or empty ");
        }
        C1833040xgx c1833040xgx7 = this.selectConfig;
        if (c1833040xgx7 != null && (listLJ = c1833040xgx7.LJ()) != null) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.setAdapter(new RecyclerView.Adapter<C678020Qbt>(this, listLJ) { // from class: X.0Qbu
                    public final List<C1832960xgp> a;
                    public final /* synthetic */ GroupEntryLimitMultiSelectFragment b;

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        return this.a.size();
                    }

                    {
                        Intrinsics.checkNotNullParameter(listLJ, "list");
                        this.b = this;
                        this.a = listLJ;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1895, parent, false);
                        GroupEntryLimitMultiSelectFragment groupEntryLimitMultiSelectFragment = this.b;
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C678020Qbt(groupEntryLimitMultiSelectFragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                        final C678020Qbt holder = (C678020Qbt) viewHolder;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        C1832960xgp menuGroup = this.a.get(i);
                        holder.getClass();
                        Intrinsics.checkNotNullParameter(menuGroup, "menuGroup");
                        holder.b.setLeftText(menuGroup.LJI());
                        String strLJ = menuGroup.LJ();
                        if (strLJ == null) {
                            strLJ = "";
                        }
                        holder.c = strLJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("the currentKey is ");
                        sb2.append(holder.c);
                        IMLog.i(StringBuilderCache.release(sb2));
                        if (Intrinsics.areEqual(holder.d.selectMenuGroupKey, menuGroup.LJ())) {
                            holder.b.setRightIconRes(R.drawable.im_setting_list_selected);
                        } else {
                            holder.b.setRightIconRes(0);
                        }
                        holder.b.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.transparent));
                        CommonItemView commonItemView = holder.b;
                        final GroupEntryLimitMultiSelectFragment groupEntryLimitMultiSelectFragment = holder.d;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEntryLimitMultiSelectFragment$SelectMenuGroupViewHolder$bind$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ViewEventTracker.onViewClick(view2);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view2);
                                } else {
                                    OperateMonitor.onClick(view2, GroupEntryLimitMultiSelectFragment$SelectMenuGroupViewHolder$bind$1.class.getName());
                                    LIZ(this, view2);
                                }
                            }

                            public static void LIZ(GroupEntryLimitMultiSelectFragment$SelectMenuGroupViewHolder$bind$1 groupEntryLimitMultiSelectFragment$SelectMenuGroupViewHolder$bind$1, View view2) {
                                String simpleName;
                                if (!TextUtils.equals(holder.c, groupEntryLimitMultiSelectFragment.selectMenuGroupKey)) {
                                    DmtStatusView dmtStatusView2 = groupEntryLimitMultiSelectFragment.statusView;
                                    if (dmtStatusView2 != null) {
                                        dmtStatusView2.showLoading();
                                    }
                                    GroupEntryLimitMultiSelectFragment groupEntryLimitMultiSelectFragment2 = groupEntryLimitMultiSelectFragment;
                                    C678020Qbt c678020Qbt = holder;
                                    groupEntryLimitMultiSelectFragment2.update(c678020Qbt.c, "0", new ALambdaS541S0200000_16(groupEntryLimitMultiSelectFragment2, c678020Qbt, 36), new ALambdaS847S0100000_16(groupEntryLimitMultiSelectFragment, 311));
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ3 = v2.LIZ();
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(System.currentTimeMillis());
                                        sb3.append(",2,");
                                        sb3.append(groupEntryLimitMultiSelectFragment$SelectMenuGroupViewHolder$bind$1.toString());
                                        sb3.append(',');
                                        if (view2 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view2.getClass().getSimpleName();
                                        }
                                        sb3.append(simpleName);
                                        sb3.append(',');
                                        sb3.append(strLIZ3);
                                        C0XNL.LIZJ.LIZ(sb3.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupEntryLimitMultiSelectFragment$SelectMenuGroupViewHolder$bind$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupEntryLimitMultiSelectFragment$SelectMenuGroupViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                });
            }
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
            }
        } else {
            IMLog.LIZJ("this.selectConfig?.selectValue is null");
        }
        updateSelectKeyAndMenuGroup(this.selectMenuGroupKey, this.selectMenuValue);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    public final void updateSelectKeyAndMenuGroup(String str, String str2) {
        String strLIZJ;
        List<C1832960xgp> listLJ;
        this.selectMenuGroupKey = str;
        this.selectMenuValue = str2;
        C1833040xgx c1833040xgx = this.selectConfig;
        if (c1833040xgx != null && (listLJ = c1833040xgx.LJ()) != null) {
            for (C1832960xgp c1832960xgp : listLJ) {
                if (TextUtils.equals(c1832960xgp.LJ(), str)) {
                    this.selectMenuGroup = c1832960xgp;
                }
            }
        }
        C1832960xgp c1832960xgp2 = this.selectMenuGroup;
        if (c1832960xgp2 != null) {
            AObjectS824S0100000_16 aObjectS824S0100000_16 = new AObjectS824S0100000_16(this, 0);
            AObjectS326S0100000_36 aObjectS326S0100000_36 = new AObjectS326S0100000_36(this, 2);
            Function0<String> function0 = this.limitJsonStringProvider;
            if (function0 == null) {
                IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "limitJsonStringProvider is null");
            } else {
                GroupSettingDialog groupSettingDialog = this.groupSettingDialog;
                if (groupSettingDialog != null) {
                    Intrinsics.checkNotNull(c1832960xgp2);
                    groupSettingDialog.D1(c1832960xgp2, this.conversationId, aObjectS824S0100000_16, aObjectS326S0100000_36, function0);
                }
            }
        }
        GroupSettingDialog groupSettingDialog2 = this.groupSettingDialog;
        if (groupSettingDialog2 != null) {
            C1833040xgx c1833040xgx2 = this.selectConfig;
            if (c1833040xgx2 != null) {
                strLIZJ = c1833040xgx2.LIZJ();
            } else {
                strLIZJ = null;
            }
            groupSettingDialog2.setTitleText(strLIZJ);
        }
        Function2<? super C1832960xgp, ? super String, Unit> function2 = this.changeCallback;
        if (function2 != null) {
            function2.invoke(this.selectMenuGroup, this.selectMenuValue);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bad, viewGroup, false);
    }

    public final List<Pair<String, String>> update(final String str, final String str2, final Function0<Unit> function0, Function0<Unit> function02) {
        Conversation conversationLIZIZ;
        String strInvoke;
        List<C1832960xgp> listLJ;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the key is ");
        sb.append(str);
        sb.append(" the newValue ");
        sb.append(str2);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        final ArrayList arrayList = new ArrayList();
        C1833040xgx c1833040xgx = this.selectConfig;
        if (c1833040xgx != null && (listLJ = c1833040xgx.LJ()) != null) {
            for (C1832960xgp c1832960xgp : listLJ) {
                String str4 = "";
                if (Intrinsics.areEqual(str, c1832960xgp.LJ())) {
                    if (str == null) {
                        str3 = "";
                    } else {
                        str3 = str;
                    }
                    if (str2 != null) {
                        str4 = str2;
                    }
                    arrayList.add(new Pair(str3, str4));
                } else {
                    String strLJ = c1832960xgp.LJ();
                    if (strLJ != null) {
                        str4 = strLJ;
                    }
                    arrayList.add(new Pair(str4, "0"));
                }
            }
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final C1832920xgl c1832920xgl = (C1832920xgl) ViewModelProviders.of(activity).get(C1832920xgl.class);
        AbstractC1754990vf4 conversationModel = getConversationModel();
        if (conversationModel != null && (conversationLIZIZ = conversationModel.LIZIZ()) != null) {
            Function0<String> function03 = this.limitJsonStringProvider;
            if (function03 == null || (strInvoke = function03.invoke()) == null) {
                strInvoke = "{}";
            }
            GroupEntryLimitHelper.LIZIZ(conversationLIZIZ, strInvoke, arrayList, new IRequestListener<Void>() { // from class: X.0xgv
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Void r4) {
                    this.a.updateSelectKeyAndMenuGroup(str, str2);
                    Function0<Unit> function04 = function0;
                    if (function04 != null) {
                        function04.invoke();
                    }
                    c1832920xgl.cl1(str2, arrayList);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Context activity2 = this.a.getActivity();
                    if (activity2 == null) {
                        activity2 = C1740710vI2.LIZJ();
                    }
                    C398470Fd4.LIZJ(activity2, iMError, true);
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateConversationEntryLimit error = ");
                    sb2.append(iMError);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                }
            });
        } else {
            IMLog.i("the conversation id is empty update memory");
            updateSelectKeyAndMenuGroup(str, str2);
            c1832920xgl.cl1(str2, arrayList);
            if (function0 != null) {
                function0.invoke();
                return arrayList;
            }
        }
        return arrayList;
    }

    public GroupEntryLimitMultiSelectFragment(C1833040xgx c1833040xgx, String str, String str2, String str3, Function0<String> function0, boolean z, int i, Function2<? super C1832960xgp, ? super String, Unit> function2) {
        this();
        this.selectConfig = c1833040xgx;
        this.selectMenuGroupKey = str;
        this.selectMenuValue = str2;
        this.conversationId = str3;
        this.limitJsonStringProvider = function0;
        this.changeCallback = function2;
        this.parentHeight = i;
        this.isLiveHalfScreen = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the init selectKey ");
        sb.append(str);
        sb.append(" selectValue ");
        sb.append(str2);
        IMLog.i(StringBuilderCache.release(sb));
    }
}
