package com.ss.android.ugc.aweme.following.group.groupDialog;

import X.C0G0B;
import X.C0XL2;
import X.C0XL3;
import X.C0XNL;
import X.C1273204rn;
import X.C1278404sd;
import X.C1302604wX;
import X.C1489270okU;
import X.C19460310y6;
import X.C2256591DDy;
import X.C2397141Ilx;
import X.C811450Vlc;
import X.InterfaceC1278304sc;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS107S0100000_20;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.group.FollowGroup;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import com.ss.android.ugc.aweme.following.group.QueryFollowingGroupListResponse;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.functions.Action;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes14.dex */
public final class ProfileAddGroupDialog extends BottomSheetDialog implements InterfaceC1278304sc, InterfaceC2256481DDn {
    public final String enterFrom;
    public final List<Long> extraAddGroupIds;
    public final List<Long> extraDelGroupIds;
    public final Lazy groupAdapter$delegate;
    public List<Long> originBelongGroupIds;
    public final String secUid;
    public final String uid;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    public final GroupAdapter getGroupAdapter() {
        return (GroupAdapter) this.groupAdapter$delegate.getValue();
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cancel_btn), new ACListenerS40S0100000_2(this, 2211));
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.following.group.groupDialog.ProfileAddGroupDialog$initListener$createGroupListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ProfileAddGroupDialog$initListener$createGroupListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ProfileAddGroupDialog$initListener$createGroupListener$1 profileAddGroupDialog$initListener$createGroupListener$1, View view) {
                String simpleName;
                profileAddGroupDialog$initListener$createGroupListener$1.getClass();
                Map<Integer, String> map = C19460310y6.LIZ;
                C19460310y6.LIZLLL(profileAddGroupDialog$initListener$createGroupListener$1.a.enterFrom);
                C1302604wX c1302604wX = C1302604wX.LIZ;
                Context context = profileAddGroupDialog$initListener$createGroupListener$1.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ProfileAddGroupDialog profileAddGroupDialog = profileAddGroupDialog$initListener$createGroupListener$1.a;
                String str = profileAddGroupDialog.enterFrom;
                ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(profileAddGroupDialog, 186);
                c1302604wX.getClass();
                C1302604wX.LIZ(context, "", str, 0, aLambdaS904S0100000_20);
                profileAddGroupDialog$initListener$createGroupListener$1.a.hide();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(profileAddGroupDialog$initListener$createGroupListener$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.gr.groupDialog.ProfileAddGroupDialog$initListener$createGroupListener$1", "com_ss_android_ugc_aweme_following_group_groupDialog_ProfileAddGroupDialog$initListener$createGroupListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.fef), onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.hnq), onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c_b), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.following.group.groupDialog.ProfileAddGroupDialog.initListener.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(ProfileAddGroupDialog.this.extraAddGroupIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(ProfileAddGroupDialog.this.extraDelGroupIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0 && strJoinToString$default2.length() == 0) {
                    DmtToast.makeNeutralToast(ProfileAddGroupDialog.this.getContext(), ProfileAddGroupDialog.this.getContext().getString(R.string.__res_0x7f116ee6), 1).show();
                } else {
                    FollowingGroupApi.LIZ.getClass();
                    C0G0B.LIZ(C1489270okU.LIZ().addUserToFollowingGroups(ProfileAddGroupDialog.this.secUid, strJoinToString$default, strJoinToString$default2)).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(ProfileAddGroupDialog.this, 183), 29), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(ProfileAddGroupDialog.this, 184), 29));
                }
                Map<Integer, String> map = C19460310y6.LIZ;
                ProfileAddGroupDialog profileAddGroupDialog = ProfileAddGroupDialog.this;
                String str = profileAddGroupDialog.enterFrom;
                List<C1278404sd> list = profileAddGroupDialog.getGroupAdapter().b;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C1278404sd) obj).LIZIZ) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C1278404sd) it.next()).LIZ.getName());
                }
                String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("follow_group_name", strJoinToString$default3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("join_follow_group_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logSetupGroupConfirmClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                ProfileAddGroupDialog.this.dismiss();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.gr.groupDialog.ProfileAddGroupDialog$initListener$2", "com_ss_android_ugc_aweme_following_group_groupDialog_ProfileAddGroupDialog$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void initData() {
        FollowingGroupApi.LIZ.getClass();
        C0G0B.LIZ(C1489270okU.LIZ().queryFollowingGroupList(0L, 50, 0, this.secUid, 1, 2, 0)).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 180), 29), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 181), 29), new Action() { // from class: X.0XL4
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 182), 29));
    }

    private final void initView() {
        Uri uriFromFile;
        C0XL2 c0xl2LIZ;
        SmartImageView smartImageView = (SmartImageView) findViewById(R.id.uyt);
        C0XL3 c0xl3LJJLIIIJLJLI = C2397141Ilx.LIZIZ.LJJLIIIJLJLI();
        String str = null;
        if (c0xl3LJJLIIIJLJLI != null && (c0xl2LIZ = c0xl3LJJLIIIJLJLI.LIZ()) != null) {
            String str2 = c0xl2LIZ.LIZ;
            if (str2 == null || (uriFromFile = Uri.fromFile(new File(str2))) == null) {
                str = c0xl2LIZ.LIZIZ;
                uriFromFile = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "parse(...)");
            }
        } else {
            uriFromFile = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "parse(...)");
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uriFromFile);
        lightenImageRequestBuilderLIZJ.into(smartImageView);
        lightenImageRequestBuilderLIZJ.display();
        View viewFindViewById = findViewById(R.id.root);
        Intrinsics.checkNotNull(viewFindViewById);
        C811450Vlc.LIZ(this, viewFindViewById, false, false);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.j_e);
        recyclerView.setAdapter(getGroupAdapter());
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2212));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setForceLightTheme(Boolean.TRUE);
        updateConfirmBtnStatus((TextView) findViewById(R.id.c_b), false);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2a4d);
        initView();
        initData();
        initListener();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    public final List<C1278404sd> handleGroupData(QueryFollowingGroupListResponse queryFollowingGroupListResponse) {
        ?? EmptyList;
        List<FollowGroup> groups = queryFollowingGroupListResponse.getGroups();
        if (groups != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(groups, 10));
            for (FollowGroup followGroup : groups) {
                List<Long> belongGroups = queryFollowingGroupListResponse.getBelongGroups();
                if (belongGroups == null) {
                    belongGroups = new ArrayList<>();
                }
                EmptyList.add(new C1278404sd(followGroup, belongGroups.contains(Long.valueOf(followGroup.getGroupId()))));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<Long> belongGroups2 = queryFollowingGroupListResponse.getBelongGroups();
        if (belongGroups2 == null) {
            belongGroups2 = new ArrayList<>();
        }
        this.originBelongGroupIds = TypeIntrinsics.asMutableList(belongGroups2);
        return CollectionsKt___CollectionsKt.toMutableList((Collection) EmptyList);
    }

    public final void setView(boolean z) {
        if (z) {
            findViewById(R.id.j_e).setVisibility(8);
            findViewById(R.id.ewt).setVisibility(8);
            findViewById(R.id.fef).setVisibility(8);
            findViewById(R.id.heh).setVisibility(0);
            return;
        }
        findViewById(R.id.j_e).setVisibility(0);
        findViewById(R.id.ewt).setVisibility(0);
        findViewById(R.id.fef).setVisibility(0);
        findViewById(R.id.heh).setVisibility(8);
    }

    @Override // X.InterfaceC1278304sc
    public void onItemClick(boolean z, long j) {
        updateSelectedCount(z, j);
    }

    private final void updateConfirmBtnStatus(TextView textView, boolean z) {
        float f;
        if (textView == null) {
            return;
        }
        textView.setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.34f;
        }
        textView.setAlpha(f);
    }

    public final void updateSelectedCount(boolean z, long j) {
        if (z) {
            if (this.originBelongGroupIds.contains(Long.valueOf(j))) {
                this.extraDelGroupIds.remove(Long.valueOf(j));
            } else {
                this.extraAddGroupIds.add(Long.valueOf(j));
            }
        } else if (this.originBelongGroupIds.contains(Long.valueOf(j))) {
            this.extraDelGroupIds.add(Long.valueOf(j));
        } else {
            this.extraAddGroupIds.remove(Long.valueOf(j));
        }
        updateConfirmBtnStatus((TextView) findViewById(R.id.c_b), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileAddGroupDialog(Context context, String str, String str2, String enterFrom) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120a3a, true));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.uid = str;
        this.secUid = str2;
        this.enterFrom = enterFrom;
        this.originBelongGroupIds = new ArrayList();
        this.extraAddGroupIds = new ArrayList();
        this.extraDelGroupIds = new ArrayList();
        this.groupAdapter$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS833S0100000_2(this, 262));
    }
}
