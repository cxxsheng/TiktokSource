package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC397190Fb0;
import X.C0FED;
import X.C0XNL;
import X.C1164304aE;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1835800xlP;
import X.C1836420xmP;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C390820FDx;
import X.C396400FZj;
import X.C398470Fd4;
import X.C568800MCl;
import X.InterfaceC1836980xnJ;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberAddFragment;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.MultiTabAddManagerViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS630S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class GroupMemberAddFragment extends BaseGroupAddFragment {
    public int u;
    public int v;
    public List<? extends IMContact> w;
    public boolean x;
    public boolean y;
    public int z;

    /* renamed from: t, reason: collision with root package name */
    public final String f10701t = "GroupMemberAddFragment";
    public String A = LiveAudienceAvatarConfig.DEFAULT;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment, X.AbstractC1866010yY8
    public final String CV() {
        return "group_member_add";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean MV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupMemberAddFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupMemberAddFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        if (UV().sl1()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
        showRequestLoading();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null && enterRelationParams.N == 1) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
            builder.title(R.string.__res_0x7f1149a7);
            builder.desc(R.string.__res_0x7f1149a8);
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            dmtDefaultView.setStatus(builder.build());
            return dmtDefaultView;
        }
        return super.createEmptyView();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string;
        String string2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.s);
        if (!ConversationExtKt.LLILZ(conversationLJII) && !ConversationExtKt.LLD(conversationLJII) && !ConversationExtKt.LLIIIZ(conversationLJII)) {
            Context context = getContext();
            if (context != null && (string2 = context.getString(R.string.__res_0x7f114bd9)) != null) {
                return string2;
            }
        } else {
            Context context2 = getContext();
            if (context2 != null && (string = context2.getString(R.string.__res_0x7f114bd8)) != null) {
                return string;
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        List<? extends IMContact> list;
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            this.p = enterRelationParams.d;
            this.v = enterRelationParams.C;
            this.s = enterRelationParams.A;
            this.u = enterRelationParams.N;
            Cloneable cloneable = enterRelationParams.w;
            if (cloneable instanceof List) {
                list = (List) cloneable;
            } else {
                list = null;
            }
            this.w = list;
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(220);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initViews() {
        /*
            r5 = this;
            super.initViews()
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r5.s
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            if (r0 == 0) goto L69
            boolean r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJILLL(r0)
            r0 = 1
            if (r1 != r0) goto L69
        L16:
            r4 = -2
            r3 = -1
            r2 = 0
            if (r0 == 0) goto L52
            android.content.Context r0 = r5.getContext()
            if (r0 == 0) goto L44
            android.content.Context r1 = r5.getContext()
            r0 = 2131564745(0x7f0d18c9, float:1.8754984E38)
            android.view.View r2 = android.view.View.inflate(r1, r0, r2)
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r0.<init>(r3, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            Y.ACListenerS45S0100000_8 r1 = new Y.ACListenerS45S0100000_8
            r0 = 58
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            r5.addHeaderView(r2)
        L44:
            com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar r1 = r5.getTitleBar()
            if (r1 == 0) goto L51
            java.lang.String r0 = r5.getTitle()
            r1.setTitle(r0)
        L51:
            return
        L52:
            android.content.Context r1 = r5.getContext()
            r0 = 2131564787(0x7f0d18f3, float:1.875507E38)
            android.view.View r1 = android.view.View.inflate(r1, r0, r2)
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r0.<init>(r3, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r0)
            r5.addHeaderView(r1)
            goto L44
        L69:
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberAddFragment.initViews():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        Context contextLIZJ;
        DmtTextView rightTexView;
        ViewGroup rightView;
        Context contextLIZJ2;
        Context context;
        ViewGroup rightView2;
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setTitle(getTitle());
        }
        if (UV().y && UV().D > 0) {
            int iQl1 = UV().ql1();
            ImTextTitleBar titleBar2 = getTitleBar();
            if (titleBar2 != null) {
                titleBar2.setLeftIcon(R.drawable.__res_0x7f0873d2);
            }
            if (iQl1 == 0) {
                ImTextTitleBar titleBar3 = getTitleBar();
                if (titleBar3 != null) {
                    titleBar3.setRightText(R.string.__res_0x7f11433b);
                }
                ImTextTitleBar titleBar4 = getTitleBar();
                if (titleBar4 != null && (rightView2 = titleBar4.getRightView()) != null) {
                    rightView2.setEnabled(false);
                }
                ImTextTitleBar titleBar5 = getTitleBar();
                if (titleBar5 != null) {
                    ImTextTitleBar titleBar6 = getTitleBar();
                    if (titleBar6 == null || (context = titleBar6.getContext()) == null || (contextLIZJ2 = context.getApplicationContext()) == null) {
                        contextLIZJ2 = C1740710vI2.LIZJ();
                    }
                    titleBar5.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ2, R.color.__res_0x7f0601ce));
                    return;
                }
                return;
            }
            ImTextTitleBar titleBar7 = getTitleBar();
            if (titleBar7 != null) {
                titleBar7.setRightText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11435f, String.valueOf(iQl1)));
            }
            ImTextTitleBar titleBar8 = getTitleBar();
            if (titleBar8 != null && (rightView = titleBar8.getRightView()) != null) {
                rightView.setEnabled(true);
            }
            ImTextTitleBar titleBar9 = getTitleBar();
            if (titleBar9 == null) {
                return;
            }
            ImTextTitleBar titleBar10 = getTitleBar();
            if (titleBar10 == null || (rightTexView = titleBar10.getRightTexView()) == null || (contextLIZJ = rightTexView.getContext()) == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            titleBar9.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ, R.color.__res_0x7f060156));
            return;
        }
        super.updateTitleBar();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() throws NumberFormatException {
        List<IMContact> value;
        String str;
        Integer num;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        int size;
        String conversationId;
        String uid;
        IMUser iMUser;
        String uid2;
        IMUser iMUser2;
        String str2;
        ArrayList arrayList2;
        long j;
        IMLog.i(this.f10701t, "onTitleBarRightClick ");
        int size2 = 0;
        Integer numValueOf = null;
        if (UV().y && (value = UV().zl1().getValue()) != null && (!value.isEmpty())) {
            IMLog.i(this.f10701t, "inviteFansAndRecent ");
            showRequestLoading();
            EnterRelationParams enterRelationParams = this.k;
            if (enterRelationParams != null) {
                str = enterRelationParams.G;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "DynamicDomain")) {
                num = 7;
            } else if (Intrinsics.areEqual(str, "InviteJoinGroupGuideCard")) {
                num = 8;
            } else {
                num = null;
            }
            if (UV().zl1().getValue() != null && (!r0.isEmpty())) {
                z = true;
            } else {
                z = false;
            }
            String str3 = "";
            if (z) {
                this.z++;
                this.x = false;
                List<IMContact> value2 = UV().zl1().getValue();
                if (value2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : value2) {
                        if (obj instanceof IMUser) {
                            arrayList3.add(obj);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        String uid3 = ((IMUser) it.next()).getUid();
                        if (uid3 == null) {
                            uid3 = "";
                        }
                        arrayList4.add(uid3);
                    }
                    InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                    String str4 = this.s;
                    if (str4 == null) {
                        str4 = "";
                    }
                    interfaceC1836980xnJJoin.LIZIZ(str4, arrayList4, num, new ALambdaS630S0200000_8(this, (GroupMemberAddFragment) arrayList4, (List<String>) 6));
                }
            } else {
                this.x = true;
            }
            if (UV().f1555m.getValue() != null && (!r0.isEmpty())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                this.z++;
                this.y = false;
                InterfaceC1836980xnJ interfaceC1836980xnJJoin2 = C1838840xqJ.LIZIZ.join();
                AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(this.s);
                addGroupMemberParams.LIZ(C1836420xmP.LIZ(6, C568800MCl.LIZLLL(), null));
                addGroupMemberParams.LJII(this.f10701t);
                EnterRelationParams enterRelationParams2 = this.k;
                if (enterRelationParams2 == null || ((str2 = enterRelationParams2.F) == null && (str2 = enterRelationParams2.E) == null)) {
                    str2 = "";
                }
                addGroupMemberParams.LJI(str2);
                List<IMContact> value3 = UV().f1555m.getValue();
                if (value3 != null) {
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value3, 10));
                    for (IMContact iMContact : value3) {
                        Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                        String uid4 = ((IMUser) iMContact).getUid();
                        if (uid4 != null) {
                            j = Long.parseLong(uid4);
                        } else {
                            j = 0;
                        }
                        arrayList2.add(Long.valueOf(j));
                    }
                } else {
                    arrayList2 = null;
                }
                addGroupMemberParams.LIZJ(arrayList2);
                addGroupMemberParams.LJI = new IRequestListener2<List<? extends Member>>() { // from class: X.0FaH
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String str5 = this.a.f10701t;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invite fans with member result: member all success count ");
                        sb.append(this.a.z);
                        sb.append(" error ");
                        IMLog.i(str5, StringBuilderCache.release(sb));
                        GroupMemberAddFragment groupMemberAddFragment = this.a;
                        groupMemberAddFragment.y = false;
                        int i = groupMemberAddFragment.z - 1;
                        groupMemberAddFragment.z = i;
                        groupMemberAddFragment.sW(i, groupMemberAddFragment.x, false, iMError, null, true);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj2) {
                        String str5 = this.a.f10701t;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invite fans with member result: member all success count ");
                        sb.append(this.a.z);
                        IMLog.i(str5, StringBuilderCache.release(sb));
                        EventBusWrapper.post(new C1830460xcn(RefreshFrom.ADD_MEMBER.getValue(), this.a.s, null));
                        GroupMemberAddFragment groupMemberAddFragment = this.a;
                        groupMemberAddFragment.y = true;
                        int i = groupMemberAddFragment.z - 1;
                        groupMemberAddFragment.z = i;
                        groupMemberAddFragment.sW(i, groupMemberAddFragment.x, true, null, null, true);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener2
                    public final void onSuccessWithInfo(List<? extends Member> list, IMError iMError) throws Resources.NotFoundException {
                        String checkMsg;
                        CheckMsgInfo checkMsgInfo;
                        Integer statusCode;
                        Integer statusCode2;
                        String string;
                        List<? extends Member> list2 = list;
                        EventBusWrapper.post(new C1830460xcn(RefreshFrom.ADD_MEMBER.getValue(), this.a.s, null));
                        if (iMError == null) {
                            checkMsg = null;
                        } else {
                            try {
                                checkMsg = iMError.getCheckMsg();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupMemberAddFragment$inviteRecentParableWithFans$1$2", "onSuccessWithInfo", "java/lang/Exception", ProfileManager.VERSION);
                                checkMsgInfo = null;
                            }
                        }
                        checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, checkMsg);
                        if (checkMsgInfo == null || ((statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 0)) {
                            GroupMemberAddFragment groupMemberAddFragment = this.a;
                            groupMemberAddFragment.y = true;
                            int i = (-1) + groupMemberAddFragment.z;
                            groupMemberAddFragment.z = i;
                            boolean z3 = groupMemberAddFragment.x;
                            groupMemberAddFragment.sW(i, z3, z3, null, null, true);
                            return;
                        }
                        C1835800xlP.LJFF(iMError, checkMsgInfo.getStatusCode());
                        List<IMContact> value4 = this.a.UV().f1555m.getValue();
                        if (value4 == null) {
                            return;
                        }
                        GroupMemberAddFragment groupMemberAddFragment2 = this.a;
                        groupMemberAddFragment2.getClass();
                        ALambdaS945S0100000_8 aLambdaS945S0100000_8 = new ALambdaS945S0100000_8(groupMemberAddFragment2, 50);
                        Integer statusCode3 = checkMsgInfo.getStatusCode();
                        if (statusCode3 != null && statusCode3.intValue() == 7508) {
                            String string2 = groupMemberAddFragment2.getString(R.string.__res_0x7f11433a);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            groupMemberAddFragment2.mW(string2, value4, false, "member_agree", aLambdaS945S0100000_8);
                        } else {
                            Integer statusCode4 = checkMsgInfo.getStatusCode();
                            if (statusCode4 != null && statusCode4.intValue() == 7534) {
                                String statusMsg = checkMsgInfo.getStatusMsg();
                                if (statusMsg == null) {
                                    statusMsg = "本群已设置进群条件，添加好友入群将给对方发送邀请链接";
                                }
                                groupMemberAddFragment2.mW(statusMsg, value4, false, "member_threshold", aLambdaS945S0100000_8);
                            } else {
                                Integer statusCode5 = checkMsgInfo.getStatusCode();
                                if (statusCode5 != null && statusCode5.intValue() == 7602) {
                                    String statusMsg2 = checkMsgInfo.getStatusMsg();
                                    if (statusMsg2 == null) {
                                        statusMsg2 = "本群已设置进群审批，添加好友入群将给对方发送邀请链接";
                                    }
                                    groupMemberAddFragment2.mW(statusMsg2, value4, false, "member_threshold", aLambdaS945S0100000_8);
                                } else {
                                    Integer statusCode6 = checkMsgInfo.getStatusCode();
                                    if ((statusCode6 == null || statusCode6.intValue() != 7511) && ((statusCode2 = checkMsgInfo.getStatusCode()) == null || statusCode2.intValue() != 7504)) {
                                        aLambdaS945S0100000_8.invoke(-1, Boolean.FALSE);
                                    } else {
                                        List<IMUser> invalidMembers = checkMsgInfo.getInvalidMembers();
                                        if (invalidMembers != null) {
                                            StringBuilder sb = new StringBuilder();
                                            for (IMUser iMUser3 : invalidMembers) {
                                                C0FF8 c0ff8 = new C0FF8();
                                                c0ff8.LIZ.LIZ = iMUser3.getUid();
                                                c0ff8.LIZ.LIZIZ = iMUser3.getSecUid();
                                                c0ff8.LIZ.LJ = "GroupMemberAdd-parseCheckMsg";
                                                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                                                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
                                                if (iMUserLJJIFFI != null) {
                                                    sb.append(iMUserLJJIFFI.getDisplayName());
                                                    sb.append("、");
                                                } else {
                                                    sb.append(iMUser3.getDisplayName());
                                                    sb.append("、");
                                                }
                                            }
                                            if (sb.length() > 0) {
                                                sb.setLength(sb.length() - 1);
                                            }
                                            if (invalidMembers.size() > 1) {
                                                string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114128, sb.toString(), Integer.valueOf(invalidMembers.size()));
                                            } else {
                                                string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, sb.toString());
                                            }
                                            Intrinsics.checkNotNull(string);
                                            List<IMUser> invalidMembers2 = checkMsgInfo.getInvalidMembers();
                                            Intrinsics.checkNotNull(invalidMembers2);
                                            if (invalidMembers2.size() == value4.size()) {
                                                List<IMUser> invalidMembers3 = checkMsgInfo.getInvalidMembers();
                                                Intrinsics.checkNotNull(invalidMembers3);
                                                groupMemberAddFragment2.mW(string, invalidMembers3, false, "group_agree", aLambdaS945S0100000_8);
                                            } else {
                                                List<IMUser> invalidMembers4 = checkMsgInfo.getInvalidMembers();
                                                Intrinsics.checkNotNull(invalidMembers4);
                                                groupMemberAddFragment2.mW(string, invalidMembers4, true, "group_agree", aLambdaS945S0100000_8);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        groupMemberAddFragment2.oW(list2);
                    }
                };
                interfaceC1836980xnJJoin2.LJIIIIZZ(addGroupMemberParams);
            } else {
                this.y = true;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.s);
            List<? extends IMContact> list = UV().E;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    IMContact iMContact2 = (IMContact) it2.next();
                    if ((iMContact2 instanceof IMUser) && (iMUser2 = (IMUser) iMContact2) != null) {
                        uid2 = iMUser2.getUid();
                    } else {
                        uid2 = null;
                    }
                    arrayList.add(uid2);
                }
            } else {
                arrayList = null;
            }
            List<? extends IMContact> list2 = UV().K;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (IMContact iMContact3 : list2) {
                if ((iMContact3 instanceof IMUser) && (iMUser = (IMUser) iMContact3) != null) {
                    uid = iMUser.getUid();
                } else {
                    uid = null;
                }
                linkedHashSet.add(uid);
            }
            if (arrayList != null) {
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (linkedHashSet.contains(next)) {
                        arrayList5.add(next);
                    }
                }
                size = arrayList5.size();
            } else {
                size = 0;
            }
            String str5 = C1848800y6N.LIZ;
            Pair[] pairArr = new Pair[10];
            pairArr[0] = TuplesKt.to("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
            if (conversationLJII != null && (conversationId = conversationLJII.getConversationId()) != null) {
                str3 = conversationId;
            }
            pairArr[1] = TuplesKt.to("conversation_id", str3);
            pairArr[2] = TuplesKt.to("rec_join_fans_cnt", String.valueOf(UV().D));
            pairArr[3] = TuplesKt.to("rec_join_unavailable_fans_cnt", String.valueOf(size));
            pairArr[4] = TuplesKt.to("rec_join_available_fans_cnt", String.valueOf(UV().D - size));
            List<IMContact> value4 = UV().Bl1().getValue();
            if (value4 != null) {
                numValueOf = Integer.valueOf(value4.size());
            }
            pairArr[5] = TuplesKt.to("selected_fans_cnt", String.valueOf(numValueOf));
            pairArr[6] = TuplesKt.to("selected_highvalue_fans_cnt", String.valueOf(rW(1)));
            pairArr[7] = TuplesKt.to("selected_fans_group_cnt", String.valueOf(rW(2)));
            pairArr[8] = TuplesKt.to("selected_recent_order_cnt", String.valueOf(rW(3)));
            List<IMContact> value5 = UV().Bl1().getValue();
            if (value5 != null) {
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : value5) {
                    IMContact iMContact4 = (IMContact) obj2;
                    if ((iMContact4 instanceof IMUser) && iMContact4 != null && iMContact4.getType() == 1) {
                        arrayList6.add(obj2);
                    }
                }
                size2 = arrayList6.size();
            }
            pairArr[9] = TuplesKt.to("selected_mutual_follow_cnt", String.valueOf(size2));
            Map map = MapsKt__MapsKt.mapOf(pairArr);
            Intrinsics.checkNotNullParameter(map, "map");
            C1866710yZG.LJFF("group_add_complete_click", map);
            return;
        }
        IMLog.i(this.f10701t, "addMember normal");
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.s);
        if (!ConversationExtKt.LLJJ(C1723450uqC.LIZ().LJII(this.s)) && !ConversationExtKt.LLJILLL(conversationLJII2)) {
            if (ConversationExtKt.LLILZ(C1723450uqC.LIZ().LJII(this.s))) {
                final List<IMContact> value6 = UV().f1555m.getValue();
                final String str6 = this.s;
                final Conversation conversationLJII3 = C1723450uqC.LIZ().LJII(str6);
                if (conversationLJII3 != null && conversationLJII3.getMemberCount() >= ConversationExtKt.LJJJJIZL(conversationLJII3)) {
                    C1745020vOz.LJII(getContext(), R.string.__res_0x7f114151, 0, 12);
                    return;
                } else {
                    C398470Fd4.LIZIZ(getContext(), str6, new Runnable() { // from class: X.0FEc
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str7;
                            String uid5;
                            IMUser iMUser3;
                            ConversationCoreInfo coreInfo;
                            Map<String, String> ext;
                            String str8;
                            ConversationCoreInfo coreInfo2;
                            Map<String, String> ext2;
                            String str9;
                            List<IMContact> list3 = value6;
                            if (list3 != null && !list3.isEmpty() && (str7 = str6) != null && str7.length() != 0) {
                                this.showRequestLoading();
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                Conversation conversation = conversationLJII3;
                                if (conversation != null && (coreInfo2 = conversation.getCoreInfo()) != null && (ext2 = coreInfo2.getExt()) != null && (str9 = ext2.get("a:s_group_category")) != null) {
                                    linkedHashMap.put("group_category", str9);
                                }
                                Conversation conversation2 = conversationLJII3;
                                if (conversation2 != null && (coreInfo = conversation2.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str8 = ext.get("a:s_group_type")) != null) {
                                    linkedHashMap.put("group_create_type_new", str8);
                                }
                                List<IMContact> list4 = value6;
                                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                for (IMContact iMContact5 : list4) {
                                    if (!(iMContact5 instanceof IMUser) || (iMUser3 = (IMUser) iMContact5) == null || (uid5 = iMUser3.getUid()) == null) {
                                        uid5 = "";
                                    }
                                    arrayList7.add(uid5);
                                }
                                linkedHashMap.put("invite_user_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList7, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                                new C1854550yFe();
                                String str10 = str6;
                                int size3 = value6.size();
                                GroupMemberAddFragment groupMemberAddFragment = this;
                                groupMemberAddFragment.getClass();
                                C1854550yFe.LJJIJL(size3, str10, "chat_setting", "", "chat", linkedHashMap, ConversationExtKt.LJIILJJIL(C1723450uqC.LIZ().LJII(groupMemberAddFragment.s)));
                                InterfaceC1836980xnJ interfaceC1836980xnJJoin3 = C1838840xqJ.LIZIZ.join();
                                String str11 = str6;
                                final GroupMemberAddFragment groupMemberAddFragment2 = this;
                                interfaceC1836980xnJJoin3.LJIIIZ(str11, arrayList7, false, 0, null, new InterfaceC1709990uUU() { // from class: X.0FEd
                                    @Override // X.InterfaceC1754480veF
                                    public final /* synthetic */ void LIZJ(Conversation conversation3, List list5) {
                                    }

                                    @Override // X.InterfaceC1754480veF
                                    public final /* synthetic */ void LIZLLL(Conversation conversation3, Message message) {
                                    }

                                    @Override // X.InterfaceC1709990uUU
                                    public final /* synthetic */ void LJ(Conversation conversation3, List list5, Map map2) {
                                    }

                                    @Override // X.InterfaceC1709990uUU
                                    public final void LIZ(Conversation conversation3, Message message) {
                                        groupMemberAddFragment2.hideRequestLoading();
                                        C1745020vOz.LJII(groupMemberAddFragment2.getContext(), R.string.__res_0x7f11412e, 0, 12);
                                        FragmentActivity activity = groupMemberAddFragment2.getActivity();
                                        if (activity != null) {
                                            activity.setResult(220);
                                        }
                                        FragmentActivity activity2 = groupMemberAddFragment2.getActivity();
                                        if (activity2 != null) {
                                            activity2.finish();
                                        }
                                    }

                                    @Override // X.InterfaceC1709990uUU
                                    public final void LIZIZ(Conversation conversation3, Message message, IMError iMError) {
                                        groupMemberAddFragment2.hideRequestLoading();
                                        C1745020vOz.LJII(groupMemberAddFragment2.getContext(), R.string.__res_0x7f11412c, 0, 12);
                                    }
                                });
                            }
                        }
                    });
                    return;
                }
            }
            pW(null);
            return;
        }
        pW(null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final /* bridge */ /* synthetic */ AbstractC397190Fb0 IV(FragmentActivity fragmentActivity) {
        return IV(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment
    public final void jW(boolean z) {
        FragmentActivity activity;
        if (z && (activity = getActivity()) != null) {
            activity.setResult(220);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final void pW(final Function2<? super Integer, ? super Boolean, Unit> function2) {
        final List<IMContact> value = UV().f1555m.getValue();
        if (value != null) {
            C398470Fd4.LIZIZ(getContext(), this.s, new Runnable() { // from class: X.0FaD
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r8v0, types: [X.0FS1] */
                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    String str;
                    long j;
                    List<IMContact> list = value;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((IMContact) it.next()).getSingleId());
                    }
                    final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    final GroupMemberAddFragment groupMemberAddFragment = this;
                    ?? r8 = new C0FS3() { // from class: X.0FS1
                        @Override // X.InterfaceC396620Fa5
                        public final InterfaceC396760FaJ LJ() {
                            return null;
                        }

                        @Override // X.InterfaceC396620Fa5
                        public final void onFailure(IMError iMError) {
                        }

                        @Override // X.InterfaceC396620Fa5
                        public final boolean LIZLLL(CheckMsgInfo checkMsgInfo, IMError iMError, List list2) {
                            String str2;
                            List<IMUser> invalidMembers;
                            Map<String, String> ext;
                            String str3;
                            Map<String, String> ext2;
                            String str4;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupMemberAddFragment.s);
                            if (conversationLJII != null) {
                                ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                                if (coreInfo != null && (ext2 = coreInfo.getExt()) != null && (str4 = ext2.get("a:s_group_category")) != null) {
                                    linkedHashMap.put("group_category", str4);
                                }
                                ConversationCoreInfo coreInfo2 = conversationLJII.getCoreInfo();
                                if (coreInfo2 != null && (ext = coreInfo2.getExt()) != null && (str3 = ext.get("a:s_group_type")) != null) {
                                    linkedHashMap.put("group_create_type_new", str3);
                                }
                            }
                            if (checkMsgInfo != null && (invalidMembers = checkMsgInfo.getInvalidMembers()) != null) {
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(invalidMembers, 10));
                                Iterator<T> it2 = invalidMembers.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(((IMUser) it2.next()).getUid());
                                }
                                mutableList.removeAll(arrayList2);
                            }
                            linkedHashMap.put("add_user_id", CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                            String str5 = groupMemberAddFragment.s;
                            String strValueOf = String.valueOf(mutableList.size());
                            GroupMemberAddFragment groupMemberAddFragment2 = groupMemberAddFragment;
                            String str6 = groupMemberAddFragment2.A;
                            boolean zLJIILJJIL = ConversationExtKt.LJIILJJIL(C1723450uqC.LIZ().LJII(groupMemberAddFragment2.s));
                            EnterRelationParams enterRelationParams = groupMemberAddFragment.k;
                            if (enterRelationParams == null || (str2 = enterRelationParams.F) == null) {
                                str2 = "";
                            }
                            C396680FaB.LIZ(str5, strValueOf, str6, "group_detail_plus", str2, linkedHashMap, zLJIILJJIL);
                            return false;
                        }
                    };
                    List<IMContact> contactList = value;
                    Function2<Integer, Boolean, Unit> function22 = function2;
                    groupMemberAddFragment.getClass();
                    Intrinsics.checkNotNullParameter(contactList, "contactList");
                    groupMemberAddFragment.showRequestLoading();
                    InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                    AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(groupMemberAddFragment.s);
                    addGroupMemberParams.LIZ(C1836420xmP.LIZ(6, C568800MCl.LIZLLL(), null));
                    String name = groupMemberAddFragment.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    addGroupMemberParams.LJII(name);
                    EnterRelationParams enterRelationParams = groupMemberAddFragment.k;
                    if (enterRelationParams == null || (str = enterRelationParams.F) == null) {
                        str = "";
                    }
                    addGroupMemberParams.LJI(str);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contactList, 10));
                    for (IMContact iMContact : contactList) {
                        Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                        String uid = ((IMUser) iMContact).getUid();
                        if (uid != null) {
                            j = Long.parseLong(uid);
                        } else {
                            j = 0;
                        }
                        arrayList2.add(Long.valueOf(j));
                    }
                    addGroupMemberParams.LIZJ(arrayList2);
                    addGroupMemberParams.LJIILL = new C0FS3(groupMemberAddFragment, contactList, r8, function22, contactList, addGroupMemberParams) { // from class: X.0Fa4
                        public final C0FS2 LIZIZ;
                        public final /* synthetic */ BaseGroupAddFragment LIZJ;
                        public final /* synthetic */ List<IMContact> LIZLLL;
                        public final /* synthetic */ InterfaceC396620Fa5 LJ;
                        public final /* synthetic */ Function2<Integer, Boolean, Unit> LJFF;

                        @Override // X.InterfaceC396620Fa5
                        public final InterfaceC396760FaJ LJ() {
                            return this.LIZIZ;
                        }

                        @Override // X.C0FS3, X.InterfaceC396620Fa5
                        public final boolean LIZ(List<? extends IMUser> list2) {
                            Integer statusCode;
                            Integer statusCode2;
                            InterfaceC396620Fa5 interfaceC396620Fa5 = this.LJ;
                            if (interfaceC396620Fa5 != null && interfaceC396620Fa5.LIZ(list2)) {
                                return true;
                            }
                            CheckMsgInfo checkMsgInfo = this.LIZ;
                            if (checkMsgInfo != null && (statusCode2 = checkMsgInfo.getStatusCode()) != null && statusCode2.intValue() == 7511) {
                                return false;
                            }
                            CheckMsgInfo checkMsgInfo2 = this.LIZ;
                            if (checkMsgInfo2 != null && (statusCode = checkMsgInfo2.getStatusCode()) != null && statusCode.intValue() == 7504) {
                                return false;
                            }
                            Function2<Integer, Boolean, Unit> function23 = this.LJFF;
                            if (function23 != null) {
                                function23.invoke(-1, Boolean.FALSE);
                            }
                            return true;
                        }

                        @Override // X.InterfaceC396620Fa5
                        public final void onFailure(IMError iMError) {
                            List<Long> blockMembers;
                            String checkMsg;
                            JsonElement jsonElement;
                            this.LIZJ.hideRequestLoading();
                            BaseGroupAddFragment baseGroupAddFragment = this.LIZJ;
                            List<IMContact> userAddList = this.LIZLLL;
                            baseGroupAddFragment.getClass();
                            Intrinsics.checkNotNullParameter(userAddList, "userAddList");
                            Context context = baseGroupAddFragment.getContext();
                            CheckMsgInfo checkMsgInfoLIZJ = null;
                            asString = null;
                            String asString = null;
                            if (context != null) {
                                if (iMError != null) {
                                    checkMsg = iMError.getCheckMsg();
                                } else {
                                    checkMsg = null;
                                }
                                JsonObject jsonObject = (JsonObject) GsonUtil.LJII(JsonObject.class, checkMsg);
                                if (jsonObject != null && (jsonElement = jsonObject.get("status_code")) != null) {
                                    asString = jsonElement.getAsString();
                                }
                                checkMsgInfoLIZJ = C398470Fd4.LIZJ(context, iMError, !Intrinsics.areEqual(asString, "8405"));
                                C1835800xlP.LJ(checkMsgInfoLIZJ, iMError);
                            }
                            if (iMError != null && checkMsgInfoLIZJ != null) {
                                try {
                                    Integer statusCode = checkMsgInfoLIZJ.getStatusCode();
                                    if (statusCode != null && statusCode.intValue() == 7834 && (blockMembers = checkMsgInfoLIZJ.getBlockMembers()) != null) {
                                        baseGroupAddFragment.nW(baseGroupAddFragment.s, blockMembers, userAddList);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.bas108", "prfai1", "java/lang/Throwable", ProfileManager.VERSION);
                                    C559630LqQ.LJI(th, false, false, 12);
                                }
                            }
                            InterfaceC396620Fa5 interfaceC396620Fa5 = this.LJ;
                            if (interfaceC396620Fa5 != null) {
                                interfaceC396620Fa5.onFailure(iMError);
                            }
                        }

                        @Override // X.InterfaceC396620Fa5
                        public final boolean LIZLLL(CheckMsgInfo checkMsgInfo, IMError iMError, List list2) {
                            Integer statusCode;
                            EventBusWrapper.post(new C1830460xcn(RefreshFrom.ADD_MEMBER.getValue(), this.LIZJ.s, null));
                            this.LIZJ.hideRequestLoading();
                            InterfaceC396620Fa5 interfaceC396620Fa5 = this.LJ;
                            if (interfaceC396620Fa5 != null && interfaceC396620Fa5.LIZLLL(checkMsgInfo, iMError, list2)) {
                                return true;
                            }
                            if (checkMsgInfo == null || ((statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 0)) {
                                this.LIZJ.jW(true);
                                return true;
                            }
                            C1835800xlP.LJFF(iMError, checkMsgInfo.getStatusCode());
                            this.LIZJ.oW(list2);
                            return false;
                        }

                        /* JADX WARN: Type inference failed for: r0v0, types: [X.0FS2] */
                        {
                            this.LIZJ = groupMemberAddFragment;
                            this.LIZLLL = contactList;
                            this.LJ = r8;
                            this.LJFF = function22;
                            this.LIZIZ = new InterfaceC396760FaJ(groupMemberAddFragment, function22, this, contactList, addGroupMemberParams) { // from class: X.0FS2
                                public final Context LIZ;
                                public final /* synthetic */ BaseGroupAddFragment LIZIZ;
                                public final /* synthetic */ Function2<Integer, Boolean, Unit> LIZJ;
                                public final /* synthetic */ C396610Fa4 LIZLLL;
                                public final /* synthetic */ List<IMContact> LJ;
                                public final /* synthetic */ AddGroupMemberParams LJFF;

                                @Override // X.InterfaceC396760FaJ
                                public final void LIZJ() {
                                }

                                @Override // X.InterfaceC396760FaJ
                                public final List<String> LIZLLL(List<String> currentAllList) {
                                    Intrinsics.checkNotNullParameter(currentAllList, "currentAllList");
                                    return currentAllList;
                                }

                                @Override // X.InterfaceC396760FaJ
                                public final Context getContext() {
                                    return this.LIZ;
                                }

                                @Override // X.InterfaceC396760FaJ
                                public final void LIZIZ(List<? extends IMContact> list2) {
                                    ArrayList arrayList3;
                                    Function2<Integer, Boolean, Unit> function23 = this.LIZJ;
                                    if (function23 != null) {
                                        function23.invoke(0, Boolean.FALSE);
                                    }
                                    BaseGroupAddFragment baseGroupAddFragment = this.LIZIZ;
                                    CheckMsgInfo checkMsgInfo = this.LIZLLL.LIZ;
                                    List<IMContact> list3 = this.LJ;
                                    baseGroupAddFragment.getClass();
                                    String str2 = (String) BaseGroupAddFragment.kW(checkMsgInfo, list3).getSecond();
                                    if (list2 != null) {
                                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                        for (IMContact iMContact2 : list2) {
                                            Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                                            arrayList3.add(iMContact2);
                                        }
                                    } else {
                                        arrayList3 = null;
                                    }
                                    C1854550yFe.LJJLIIIJLJLI("add", str2, "cancel", this.LJFF.LIZ, arrayList3);
                                }

                                @Override // X.InterfaceC396760FaJ
                                public final void LIZ(List<? extends IMContact> list2) {
                                    ArrayList arrayList3;
                                    FragmentActivity activity;
                                    List<String> listLW = this.LIZIZ.lW(list2);
                                    BaseGroupAddFragment baseGroupAddFragment = this.LIZIZ;
                                    CheckMsgInfo checkMsgInfo = this.LIZLLL.LIZ;
                                    List<IMContact> list3 = this.LJ;
                                    baseGroupAddFragment.getClass();
                                    boolean zBooleanValue = ((Boolean) BaseGroupAddFragment.kW(checkMsgInfo, list3).getFirst()).booleanValue();
                                    BaseGroupAddFragment baseGroupAddFragment2 = this.LIZIZ;
                                    CheckMsgInfo checkMsgInfo2 = this.LIZLLL.LIZ;
                                    List<IMContact> list4 = this.LJ;
                                    baseGroupAddFragment2.getClass();
                                    String str2 = (String) BaseGroupAddFragment.kW(checkMsgInfo2, list4).getSecond();
                                    String str3 = this.LIZIZ.s;
                                    if (str3 != null && str3.length() != 0 && listLW != null && !((ArrayList) listLW).isEmpty()) {
                                        InterfaceC1836980xnJ interfaceC1836980xnJJoin2 = C1838840xqJ.LIZIZ.join();
                                        String str4 = this.LIZIZ.s;
                                        Intrinsics.checkNotNull(str4);
                                        interfaceC1836980xnJJoin2.LJIIIZ(str4, listLW, false, 0, null, null);
                                        if (list2 != null) {
                                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                            for (IMContact iMContact2 : list2) {
                                                Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                                                arrayList3.add(iMContact2);
                                            }
                                        } else {
                                            arrayList3 = null;
                                        }
                                        C1854550yFe.LJJLIIIJLJLI("add", str2, "confirm", this.LJFF.LIZ, arrayList3);
                                        Function2<Integer, Boolean, Unit> function23 = this.LIZJ;
                                        if (function23 != null) {
                                            function23.invoke(1, Boolean.valueOf(zBooleanValue));
                                            return;
                                        }
                                        C1745020vOz.LJII(this.LIZ, R.string.__res_0x7f11412e, 0, 12);
                                        if (zBooleanValue && (activity = this.LIZIZ.getActivity()) != null) {
                                            activity.setResult(220);
                                        }
                                        FragmentActivity activity2 = this.LIZIZ.getActivity();
                                        if (activity2 == null) {
                                            return;
                                        }
                                        activity2.finish();
                                        return;
                                    }
                                    Function2<Integer, Boolean, Unit> function24 = this.LIZJ;
                                    if (function24 != null) {
                                        function24.invoke(-1, Boolean.valueOf(zBooleanValue));
                                    }
                                }

                                {
                                    this.LIZIZ = groupMemberAddFragment;
                                    this.LIZJ = function22;
                                    this.LIZLLL = this;
                                    this.LJ = contactList;
                                    this.LJFF = addGroupMemberParams;
                                    this.LIZ = groupMemberAddFragment.getContext();
                                }
                            };
                        }
                    };
                    interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParams);
                }
            });
        } else {
            if (function2 == null) {
                return;
            }
            function2.invoke(0, Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment
    /* renamed from: hW */
    public final RelationMemberListViewModel IV(LifecycleOwner lifecycleOwner) throws IllegalAccessException {
        String str;
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            str = enterRelationParams.L;
        } else {
            str = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            lifecycleOwner = this;
        }
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 248);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of((FragmentActivity) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (RelationMemberListViewModel) viewModel;
    }

    public final int rW(int i) {
        RecommendFans.IMUserWithTag iMUserWithTag;
        List<C0FED> tagInfoNew;
        List<IMContact> value = UV().Bl1().getValue();
        int i2 = 0;
        if (value != null && (!(value instanceof Collection) || !value.isEmpty())) {
            i2 = 0;
            for (IMContact iMContact : value) {
                if ((iMContact instanceof RecommendFans.IMUserWithTag) && (iMUserWithTag = (RecommendFans.IMUserWithTag) iMContact) != null && (tagInfoNew = iMUserWithTag.getTagInfoNew()) != null && (!(tagInfoNew instanceof Collection) || !tagInfoNew.isEmpty())) {
                    Iterator<T> it = tagInfoNew.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Integer numLIZJ = ((C0FED) it.next()).LIZJ();
                        if (numLIZJ != null && numLIZJ.intValue() == i) {
                            i2++;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
            }
        }
        return i2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Fragment parentFragment;
        MultiTabAddManagerViewModel multiTabAddManagerViewModel;
        FragmentManager supportFragmentManager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        IMLog.i(this.f10701t, "onMemberLoaded");
        hideRequestLoading();
        if (((RelationMemberListViewModel) UV()).y) {
            IMLog.i(this.f10701t, "handleIfHasRecommendFans");
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (C390820FDx.LIZ((IMContact) obj)) {
                        arrayList2.add(obj);
                    }
                }
                int size = arrayList2.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    if (((IMContact) arrayList2.get(i)).getType() != 20 && ((IMContact) arrayList2.get(i)).getType() != 22) {
                        if (((IMContact) arrayList2.get(i)).getType() == 21) {
                            arrayList.add(arrayList2.get(i));
                            break;
                        }
                    } else {
                        arrayList.add(arrayList2.get(i));
                    }
                    i++;
                }
            }
            String str = this.f10701t;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add fans result is ");
            sb.append(arrayList);
            IMLog.i(str, StringBuilderCache.release(sb));
            if (list != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list) {
                    if (!C390820FDx.LIZ((IMContact) obj2)) {
                        arrayList3.add(obj2);
                    }
                }
                arrayList.addAll(arrayList3);
            }
            super.onMemberLoaded(arrayList);
            UV().f1555m.removeObservers(this);
            ((RelationMemberListViewModel) UV()).Bl1().removeObservers(this);
            ((RelationMemberListViewModel) UV()).Bl1().observe(this, new C1164304aE(new ALambdaS892S0100000_8(this, 249)));
            updateTitleBar();
        } else {
            super.onMemberLoaded(list);
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.s);
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LLILIL(conversationLJII)) {
            View view = this.g;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j7t)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberAddFragment.onMemberLoaded.2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, AnonymousClass2.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(AnonymousClass2 anonymousClass2, View view2) {
                        String str2;
                        String str3;
                        GroupMemberAddFragment groupMemberAddFragment = GroupMemberAddFragment.this;
                        Intrinsics.checkNotNull(view2);
                        GroupMemberAddFragment groupMemberAddFragment2 = GroupMemberAddFragment.this;
                        EnterRelationParams enterRelationParams = groupMemberAddFragment2.k;
                        String simpleName = null;
                        if (enterRelationParams != null) {
                            str2 = enterRelationParams.E;
                            str3 = enterRelationParams.A;
                        } else {
                            str2 = null;
                            str3 = null;
                        }
                        BaseSelectFragment.eW(groupMemberAddFragment, view2, "chat_setting", str2, str3, null, null, new ALambdaS939S0100000_2(groupMemberAddFragment2, 48), 48);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(anonymousClass2.toString());
                                sb2.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupMemberAddFragment$onMemberLoaded$2", "com_ss_android_ugc_aweme_im_sdk_group_GroupMemberAddFragment$onMemberLoaded$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View view2 = this.g;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j7t)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        } else {
            View view3 = this.g;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.j7t)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        EnterRelationParams enterRelationParams = this.k;
        String str2 = null;
        if (enterRelationParams != null) {
            str2 = enterRelationParams.L;
        }
        if (StringUtilKt.isNotNullOrEmpty(str2)) {
            FragmentActivity activity = getActivity();
            if (((activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (parentFragment = supportFragmentManager.findFragmentByTag("group_manager_add_fragment_multi")) != null) || (parentFragment = getParentFragment()) != null) && (multiTabAddManagerViewModel = (MultiTabAddManagerViewModel) C396400FZj.LIZ(MultiTabAddManagerViewModel.class, parentFragment)) != null && !multiTabAddManagerViewModel.f10745J) {
                if (StringUtilKt.isNotNullOrEmpty(multiTabAddManagerViewModel.H.getValue())) {
                    MutableLiveData<String> mutableLiveData = multiTabAddManagerViewModel.H;
                    mutableLiveData.postValue(mutableLiveData.getValue());
                    multiTabAddManagerViewModel.l.setValue(1);
                }
                if (C1748690vUu.LIZIZ(multiTabAddManagerViewModel.G.getValue())) {
                    MutableLiveData<List<IMContact>> mutableLiveData2 = multiTabAddManagerViewModel.G;
                    mutableLiveData2.postValue(mutableLiveData2.getValue());
                }
                multiTabAddManagerViewModel.f10745J = true;
            }
        }
    }

    public final void sW(int i, boolean z, boolean z2, IMError iMError, String str, boolean z3) {
        Context context;
        FragmentActivity activity;
        String str2 = this.f10701t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskCount ");
        sb.append(i);
        sb.append("  successInviteFans ");
        sb.append(z);
        sb.append(" successInviteRecent ");
        sb.append(z2);
        IMLog.i(str2, StringBuilderCache.release(sb));
        if (i > 0) {
            return;
        }
        hideRequestLoading();
        if (getContext() != null) {
            if (str != null) {
                C1745020vOz.LJIIIIZZ(getContext(), str, 0, 12);
            } else {
                C1745020vOz.LJII(getContext(), R.string.__res_0x7f1142f7, 0, 12);
            }
        }
        if (z) {
            if (z2) {
                if (z3 && (activity = getActivity()) != null) {
                    activity.setResult(220);
                }
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    activity2.finish();
                    return;
                }
                return;
            }
        } else if (z2) {
            return;
        }
        if (iMError == null || (context = getContext()) == null) {
            return;
        }
        C1835800xlP.LJ(C398470Fd4.LIZJ(context, iMError, true), iMError);
    }
}
