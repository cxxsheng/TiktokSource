package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC1832210xfc;
import X.C0FDY;
import X.C0FQ7;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1749290vVs;
import X.C1749330vVw;
import X.C1749430vW6;
import X.C1749490vWC;
import X.C1755260vfV;
import X.C1755270vfW;
import X.C1831510xeU;
import X.C396080FYd;
import X.C568800MCl;
import X.C961680b1X;
import X.InterfaceC1847080y3b;
import X.InterfaceC375780EhZ;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.DisplayTagCategory;
import com.bd.im.model.group.tag.DisplayTagChooseKey;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.TagCustomizedType;
import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.TagLevelItem;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagBannerBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagCustomizedItemBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagSettingRuleItemBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagSettingRuleTipsBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagSettingSelectItemBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagUserInfoBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.DisplayTagSettingSource;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupTagSettingGetResponse;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class GroupMemberTagFragment extends IMBaseFragment {
    public static final /* synthetic */ int w = 0;
    public Map<Integer, View> g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public C0FDY l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f10622m;
    public List<TagItem> n;
    public boolean o;
    public String p;
    public Conversation q;
    public String r;
    public DisplayTagSetting s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10623t;
    public boolean u;
    public boolean v;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "GroupMemberTagFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d181e;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupMemberTagFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupMemberTagFragment";
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.k.getValue();
    }

    public GroupMemberTagFragment() {
        super(null, null);
        this.g = new LinkedHashMap();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 797));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 795));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 796));
        this.f10622m = new MutableLiveData<>();
        this.p = "";
        this.r = "";
    }

    public final void BV() {
        DisplayTagSetting displayTagSettingZV = zV();
        C0FDY c0fdy = this.l;
        C0FDY c0fdy2 = null;
        if (c0fdy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy = null;
        }
        c0fdy.LJIILLIIL().LJI("tag_switch", Boolean.valueOf(displayTagSettingZV.isTagSwitchOpen()));
        C0FDY c0fdy3 = this.l;
        if (c0fdy3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
        } else {
            c0fdy2 = c0fdy3;
        }
        c0fdy2.LJIILLIIL().LJI("tag_choose", displayTagSettingZV.getChoose());
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Lazy lazy = GroupMemberTagManager.LIZ;
        String conversationId = this.p;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Integer num = (Integer) GroupMemberTagManager.LJ().get(conversationId);
        if (num == null) {
            num = 0;
        }
        if (num.intValue() > 0) {
            GroupMemberTagManager.LJ().put(conversationId, Integer.valueOf(num.intValue() - 1));
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        String string3 = null;
        if (arguments != null) {
            string = arguments.getString("conversation_id");
        } else {
            string = null;
        }
        if (string != null && string.length() != 0) {
            this.p = string;
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("enter_from")) == null) {
                string2 = "";
            }
            this.r = string2;
            return;
        }
        IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "conversationId Is NullOrEmpty");
        Context context = getContext();
        Context context2 = getContext();
        if (context2 != null) {
            string3 = context2.getString(R.string.__res_0x7f113ed5);
        }
        C1745020vOz.LJIIIIZZ(context, string3, 0, 12);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void AV() {
        long conversationShortId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.p);
        this.q = conversationLJII;
        String string = null;
        if (conversationLJII == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "conversation Is Null");
            Context context = getContext();
            Context context2 = getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f113ed5);
            }
            C1745020vOz.LJIIIIZZ(context, string, 0, 12);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (ConversationExtKt.LLILL(conversationLJII)) {
            this.f10622m.setValue(Boolean.TRUE);
            IMLog2.LIZ(IMModuleTag.GROUP_MEMBER_TAG, "getGroupMemberTagInfo", null);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Conversation conversation = this.q;
            if (conversation != null) {
                conversationShortId = conversation.getConversationShortId();
            } else {
                conversationShortId = 0;
            }
            Observable<GroupTagSettingGetResponse> groupTagSetting = CommonNetApiUtil.LIZ.getGroupTagSetting(Long.valueOf(conversationShortId).longValue());
            final Context context3 = getContext();
            C1831510xeU.LIZJ(groupTagSetting, new ApiObserver<GroupTagSettingGetResponse>(jCurrentTimeMillis, context3) { // from class: X.0vVx
                public final /* synthetic */ long e;

                @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getGroupMemberTagInfo error:");
                    sb.append(e.getMessage());
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    this.d.f10622m.setValue(Boolean.FALSE);
                    this.d.getStatusView().showError();
                    String str = this.d.p;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    long j = this.e;
                    linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/aweme/v1/im/group_v2/tag/setting/get");
                    linkedHashMap.put("is_success", "0");
                    linkedHashMap.put("status_code", String.valueOf(ObjectExtKt.getErrorCode(-1, e)));
                    String errorMsg = ObjectExtKt.getErrorMsg(e.getMessage(), e);
                    if (errorMsg == null) {
                        errorMsg = "error";
                    }
                    linkedHashMap.put("status_message", errorMsg);
                    linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - j));
                    C1748790vV4.LJFF(str, linkedHashMap);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x00b1  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x00c2  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x00dd  */
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZJ(com.ss.android.ugc.aweme.im.sdk.group.model.GroupTagSettingGetResponse r7) {
                    /*
                        r6 = this;
                        com.ss.android.ugc.aweme.im.sdk.group.model.GroupTagSettingGetResponse r7 = (com.ss.android.ugc.aweme.im.sdk.group.model.GroupTagSettingGetResponse) r7
                        com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MEMBER_TAG
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "getGroupMemberTagInfo success obj:"
                        r1.append(r0)
                        r1.append(r7)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r4 = 0
                        com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r2, r0, r4)
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r0 = r6.d
                        androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.f10622m
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        r1.setValue(r0)
                        r3 = 0
                        if (r7 == 0) goto Le3
                        int r0 = r7.status_code
                        if (r0 != 0) goto Le3
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r1 = r6.d
                        java.util.List r0 = r7.LJJLIIIJLLLLLLLZ()
                        r1.n = r0
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r2 = r6.d
                        java.lang.Boolean r1 = r7.LJJLIIIJLJLI()
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        r2.o = r0
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r0 = r6.d
                        r0.EV()
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r0 = r6.d
                        X.0FDY r0 = r0.l
                        if (r0 != 0) goto Le0
                        java.lang.String r0 = "rootBlockGroup"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    L4e:
                        r4.LJJIIJ(r3)
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r0 = r6.d
                        com.bytedance.ies.dmt.ui.widget.DmtStatusView r1 = r0.getStatusView()
                        r0 = 8
                        r1.setVisibility(r0)
                    L5c:
                        java.util.List r2 = r7.LJJLIIIJLLLLLLLZ()
                        if (r2 == 0) goto L84
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r1 = r6.d
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager.LIZ
                        java.lang.String r1 = r1.p
                        java.lang.String r0 = "conversationId"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager.LIZIZ
                        java.lang.Object r0 = r0.getValue()
                        java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
                        r0.put(r1, r2)
                        X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
                        r0.getClass()
                        com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
                        r0.setGroupMemberTagItems(r1, r2)
                    L84:
                        X.0bFD r1 = new X.0bFD
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r0 = r6.d
                        java.lang.String r0 = r0.p
                        r1.<init>(r0)
                        com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r0 = r6.d
                        java.lang.String r5 = r0.p
                        java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                        r4.<init>()
                        long r2 = r6.e
                        java.lang.String r1 = "path"
                        java.lang.String r0 = "/aweme/v1/im/group_v2/tag/setting/get"
                        r4.put(r1, r0)
                        if (r7 == 0) goto Ldd
                        int r0 = r7.status_code
                        if (r0 != 0) goto Ldd
                        java.lang.String r1 = "1"
                    Laa:
                        java.lang.String r0 = "is_success"
                        r4.put(r0, r1)
                        if (r7 == 0) goto Ldb
                        int r0 = r7.status_code
                    Lb3:
                        java.lang.String r1 = java.lang.String.valueOf(r0)
                        java.lang.String r0 = "status_code"
                        r4.put(r0, r1)
                        if (r7 == 0) goto Lc2
                        java.lang.String r1 = r7.status_msg
                        if (r1 != 0) goto Lc4
                    Lc2:
                        java.lang.String r1 = ""
                    Lc4:
                        java.lang.String r0 = "status_message"
                        r4.put(r0, r1)
                        long r0 = java.lang.System.currentTimeMillis()
                        long r0 = r0 - r2
                        java.lang.String r1 = java.lang.String.valueOf(r0)
                        java.lang.String r0 = "duration"
                        r4.put(r0, r1)
                        X.C1748790vV4.LJFF(r5, r4)
                        return
                    Ldb:
                        r0 = -1
                        goto Lb3
                    Ldd:
                        java.lang.String r1 = "0"
                        goto Laa
                    Le0:
                        r4 = r0
                        goto L4e
                    Le3:
                        com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment r0 = r6.d
                        com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.getStatusView()
                        r0.showError()
                        if (r7 == 0) goto L84
                        goto L5c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1749340vVx.LIZJ(java.lang.Object):void");
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    FragmentActivity fragmentActivity;
                    if (context3 instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context3;
                    } else {
                        fragmentActivity = null;
                    }
                    super(fragmentActivity);
                }
            }, null);
            return;
        }
        this.f10622m.setValue(Boolean.TRUE);
        Lazy lazy = GroupMemberTagManager.LIZ;
        C1749290vVs c1749290vVs = new C1749290vVs();
        c1749290vVs.LIZ.LJIIL = getContext();
        c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.NET);
        c1749290vVs.LIZ(this.p);
        long jLIZLLL = C568800MCl.LIZLLL();
        String strLIZJ = C568800MCl.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getSecUid(...)");
        List<C1749330vVw> list = CollectionsKt__CollectionsJVMKt.listOf(new C1749330vVw(jLIZLLL, strLIZJ));
        Intrinsics.checkNotNullParameter(list, "list");
        c1749290vVs.LIZ.LJFF = list;
        GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
        groupMemberTagRequestParams.LJI = "GroupMemberTagFragment";
        groupMemberTagRequestParams.LJII = true;
        c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.MEMBER);
        c1749290vVs.LIZ.LJIIJJI = true;
        InterfaceC375780EhZ interfaceC375780EhZ = new InterfaceC375780EhZ() { // from class: X.0vW3
            @Override // X.InterfaceC375780EhZ
            public final void LIZ(C375840Ehf result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.f10622m.setValue(Boolean.FALSE);
                Lazy lazy2 = GroupMemberTagManager.LIZ;
                String string2 = null;
                TagItem tagItemLIZJ = GroupMemberTagManager.LIZJ(this.LIZ.p, null);
                if (tagItemLIZJ != null) {
                    GroupMemberTagFragment groupMemberTagFragment = this.LIZ;
                    groupMemberTagFragment.n = CollectionsKt__CollectionsKt.mutableListOf(tagItemLIZJ);
                    groupMemberTagFragment.EV();
                    return;
                }
                GroupMemberTagFragment groupMemberTagFragment2 = this.LIZ;
                Context contextLIZJ = C1740710vI2.LIZJ();
                Context context4 = groupMemberTagFragment2.getContext();
                if (context4 != null) {
                    string2 = context4.getString(R.string.__res_0x7f11452a);
                }
                C1745020vOz.LJIIIIZZ(contextLIZJ, string2, 0, 12);
                IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "getGroupMemberTagSetting error:tagItems is null");
                FragmentActivity activity2 = groupMemberTagFragment2.getActivity();
                if (activity2 == null) {
                    return;
                }
                activity2.finish();
            }
        };
        GroupMemberTagRequestParams groupMemberTagRequestParams2 = c1749290vVs.LIZ;
        groupMemberTagRequestParams2.LJIIIZ = interfaceC375780EhZ;
        GroupMemberTagManager.LIZ(groupMemberTagRequestParams2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        String string;
        ((ImTextTitleBar) this.h.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0vWE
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
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) this.h.getValue();
        Context context = getContext();
        C0FDY c0fdy = null;
        if (context != null) {
            string = context.getString(R.string.__res_0x7f114160);
        } else {
            string = null;
        }
        imTextTitleBar.setTitle(string);
        this.f10622m.observe(getViewLifecycleOwner(), new AObserverS264S0100000_34(this, 10));
        C0FDY c0fdy2 = new C0FDY();
        this.l = c0fdy2;
        Context context2 = ((View) this.j.getValue()).getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C396080FYd c396080FYd = new C396080FYd(c0fdy2, context2);
        c396080FYd.LIZLLL = this;
        c396080FYd.LIZIZ();
        C0FDY c0fdy3 = this.l;
        if (c0fdy3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy3 = null;
        }
        c0fdy3.LJIILLIIL().LJI("conversation_id", this.p);
        C0FDY c0fdy4 = this.l;
        if (c0fdy4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy4 = null;
        }
        c0fdy4.LJJIIJ(0);
        ViewGroup viewGroup = (ViewGroup) this.j.getValue();
        C0FDY c0fdy5 = this.l;
        if (c0fdy5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
        } else {
            c0fdy = c0fdy5;
        }
        viewGroup.addView(c0fdy.LJJIJIIJIL(), new FrameLayout.LayoutParams(-1, -1));
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.title(R.string.__res_0x7f11455a);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2631));
            statusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    public final DisplayTagSetting zV() {
        if (ConversationExtKt.LLILL(this.q)) {
            DisplayTagSetting displayTagSettingLJJIJIL = this.s;
            if (displayTagSettingLJJIJIL == null) {
                displayTagSettingLJJIJIL = ConversationExtKt.LJJIJIL(this.q, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT));
            }
            this.s = null;
            List<TagItem> list = this.n;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((TagItem) next).getTagKey(), displayTagSettingLJJIJIL.getChoose())) {
                        if (next != null) {
                            return displayTagSettingLJJIJIL;
                        }
                    }
                }
            }
            return new DisplayTagSetting("0", DisplayTagChooseKey.ACTIVE_INFO_ITEM.getKey(), "", "", Integer.valueOf(TagCustomizedType.DEFAULT.getType()));
        }
        return ConversationExtKt.LJJIJIL(this.q, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf A[PHI: r12
      0x00cf: PHI (r12v3 java.lang.String) = (r12v0 java.lang.String), (r12v4 java.lang.String) binds: [B:41:0x00cd, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0116 A[PHI: r12
      0x0116: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v3 java.lang.String) binds: [B:41:0x00cd, B:43:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV() {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment.CV():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.0vfW, X.0xfm, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0vfW, X.0xfm, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0xfm] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.0xfm] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final void EV() {
        String string;
        C0FDY c0fdy = this.l;
        if (c0fdy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy = null;
        }
        c0fdy.LJJIL();
        C0FDY c0fdy2 = this.l;
        if (c0fdy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy2 = null;
        }
        c0fdy2.LJIILLIIL().LJI("conversation_id", this.p);
        C0FDY c0fdy3 = this.l;
        if (c0fdy3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy3 = null;
        }
        c0fdy3.LJIILLIIL().LJI("conversation", this.q);
        DisplayTagSetting displayTagSettingZV = zV();
        C0FDY c0fdy4 = this.l;
        if (c0fdy4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy4 = null;
        }
        c0fdy4.LJIILLIIL().LJI("tag_switch", Boolean.valueOf(displayTagSettingZV.isTagSwitchOpen()));
        C0FDY c0fdy5 = this.l;
        if (c0fdy5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy5 = null;
        }
        c0fdy5.LJIILLIIL().LJI("tag_choose", displayTagSettingZV.getChoose());
        C0FDY c0fdy6 = this.l;
        if (c0fdy6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy6 = null;
        }
        c0fdy6.LJIILLIIL().LJI("tag_items", this.n);
        C0FDY c0fdy7 = this.l;
        if (c0fdy7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy7 = null;
        }
        c0fdy7.LJIILLIIL().LJI("support_customized_item", Boolean.valueOf(this.o));
        if (ConversationExtKt.LLILL(this.q)) {
            C0FDY c0fdy8 = this.l;
            ?? r5 = c0fdy8;
            if (c0fdy8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
                r5 = 0;
            }
            ?? c1755270vfW = new C1755270vfW();
            c1755270vfW.f = R.id.k95;
            C1755260vfV c1755260vfV = new C1755260vfV();
            C1749430vW6 c1749430vW6 = new C1749430vW6(0);
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f11416f);
            } else {
                string = null;
            }
            final C0FQ7 c0fq7 = new C0FQ7(string, null, 0, 62);
            CommonSettingSwitchBlock commonSettingSwitchBlock = new CommonSettingSwitchBlock(c0fq7) { // from class: X.0vWo
                @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
                public final void onDestroy() {
                    super.onDestroy();
                }

                @Override // X.AbstractC1755130vfI, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
                public final void LJIIJJI() {
                    super.LJIIJJI();
                    LJIJJLI("tag_switch", new AbstractC1832210xfc<Boolean>() { // from class: X.0vWp
                        {
                            super(true);
                        }

                        @Override // X.AbstractC1832210xfc
                        public final void LIZIZ(Boolean bool) {
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GroupMemberTagSettingSwitch onValue ");
                            sb.append(bool);
                            Object obj = null;
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                            C1749870vWo c1749870vWo = this.LIZIZ;
                            Object obj2 = c1749870vWo.LJIILLIIL().LIZ.get("tag_switch");
                            if (obj2 != null && (obj2 instanceof Boolean)) {
                                obj = obj2;
                            }
                            Boolean bool2 = (Boolean) obj;
                            if (bool2 != null) {
                                c1749870vWo.LJJIJL().setChecked(bool2.booleanValue());
                            }
                        }
                    });
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0fq7);
                    Intrinsics.checkNotNullParameter(c0fq7, "data");
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
                public final void LJJIZ(boolean z) {
                    LJIILLIIL().LJI("user_action_tag_switch", Boolean.valueOf(z));
                }
            };
            commonSettingSwitchBlock.f = R.id.k98;
            c1749430vW6.LJJIIJZLJL(commonSettingSwitchBlock, new LinearLayout.LayoutParams(-1, -2), true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = UExKt.LIZIZ(12);
            layoutParams.leftMargin = UExKt.LIZIZ(16);
            layoutParams.rightMargin = UExKt.LIZIZ(16);
            layoutParams.bottomMargin = UExKt.LIZIZ(16);
            c1755260vfV.LJJIIJZLJL(c1749430vW6, layoutParams, true);
            C1749430vW6 c1749430vW62 = new C1749430vW6() { // from class: X.0vW0
                @Override // X.C1749430vW6, X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
                public final void onCreate() {
                    String tagKey;
                    super.onCreate();
                    Object obj = LJIILLIIL().LIZ.get("conversation");
                    if (obj != null) {
                        boolean z = obj instanceof Conversation;
                    }
                    C1755210vfQ.LIZ(this, new GroupMemberTagUserInfoBlock(), new LinearLayout.LayoutParams(-1, -2));
                    Object obj2 = LJIILLIIL().LIZ.get("tag_items");
                    if (obj2 == null || !TypeIntrinsics.isMutableList(obj2)) {
                        obj2 = null;
                    }
                    List<TagItem> list = (List) obj2;
                    LJIILLIIL().LJI("customized_tag_item", null);
                    boolean zAreEqual = Intrinsics.areEqual(LJIILLIIL().LIZ("support_customized_item"), Boolean.TRUE);
                    boolean z2 = false;
                    if (list != null) {
                        for (TagItem tagItem : list) {
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GroupMemberTagSettingSelectSectionBlock, tagItem = ");
                            if (tagItem != null) {
                                tagKey = tagItem.getTagKey();
                            } else {
                                tagKey = null;
                            }
                            sb.append(tagKey);
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                            if (zAreEqual && Intrinsics.areEqual(tagItem.getTagCategory(), DisplayTagCategory.CUSTOMIZED_ITEM.getCategory())) {
                                C1755210vfQ.LIZ(this, new GroupMemberTagCustomizedItemBlock(tagItem), new LinearLayout.LayoutParams(-1, -2));
                                LJIILLIIL().LJI("customized_tag_item", tagItem);
                                z2 = true;
                            } else {
                                C1755210vfQ.LIZ(this, new GroupMemberTagSettingSelectItemBlock(tagItem), new LinearLayout.LayoutParams(-1, -2));
                            }
                        }
                    }
                    if (zAreEqual && !z2) {
                        C1755210vfQ.LIZ(this, new GroupMemberTagCustomizedItemBlock(null), new LinearLayout.LayoutParams(-1, -2));
                    }
                    String string2 = LJIILJJIL().getContext().getString(R.string.__res_0x7f11416e);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.leftMargin = UExKt.LIZIZ(16);
                    layoutParams2.rightMargin = UExKt.LIZIZ(16);
                    C1755210vfQ.LIZIZ(this, string2, layoutParams2);
                }
            };
            c1749430vW62.f = R.id.k97;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.leftMargin = UExKt.LIZIZ(16);
            layoutParams2.rightMargin = UExKt.LIZIZ(16);
            layoutParams2.bottomMargin = UExKt.LIZIZ(16);
            c1755260vfV.LJJIIJZLJL(c1749430vW62, layoutParams2, true);
            C1749430vW6 c1749430vW63 = new C1749430vW6() { // from class: X.0vW4
                @Override // X.C1749430vW6, X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
                public final void onCreate() {
                    super.onCreate();
                    LJIJJLI("tag_choose", new AbstractC1832210xfc<String>() { // from class: X.0vVg
                        {
                            super(true);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.AbstractC1832210xfc
                        public final void LIZIZ(String str) {
                            String str2 = str;
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GroupMemberTagSettingRuleSection onValue ");
                            sb.append(str2);
                            TagItem tagItem = null;
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                            Object obj = LJIILLIIL().LIZ.get("tag_items");
                            if (obj == null || !(obj instanceof List)) {
                                obj = null;
                            }
                            List list = (List) obj;
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (Intrinsics.areEqual(((TagItem) next).getTagKey(), str2)) {
                                        tagItem = next;
                                        break;
                                    }
                                }
                                tagItem = tagItem;
                            }
                            LJJIL();
                            if (tagItem != null) {
                                List<TagLevelItem> levelRuleIntroduction = tagItem.getLevelRuleIntroduction();
                                if (levelRuleIntroduction != null) {
                                    C1749410vW4 c1749410vW4 = this.LIZIZ;
                                    Iterator<T> it2 = levelRuleIntroduction.iterator();
                                    while (it2.hasNext()) {
                                        C1755210vfQ.LIZ(c1749410vW4, new GroupMemberTagSettingRuleItemBlock((TagLevelItem) it2.next()), new LinearLayout.LayoutParams(-1, -2));
                                    }
                                }
                                if (tagItem.getTips() != null) {
                                    IMViewExtKt.setBottomMargin(LJIILJJIL(), UExKt.LIZIZ(0));
                                    return;
                                }
                            }
                            IMViewExtKt.setBottomMargin(LJIILJJIL(), UExKt.LIZIZ(16));
                        }
                    });
                    String string2 = LJIILJJIL().getContext().getString(R.string.__res_0x7f11416b);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams3.leftMargin = UExKt.LIZIZ(16);
                    layoutParams3.rightMargin = UExKt.LIZIZ(16);
                    C1755210vfQ.LIZIZ(this, string2, layoutParams3);
                }
            };
            c1749430vW63.f = R.id.k96;
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.leftMargin = UExKt.LIZIZ(16);
            layoutParams3.rightMargin = UExKt.LIZIZ(16);
            layoutParams3.bottomMargin = UExKt.LIZIZ(16);
            c1755260vfV.LJJIIJZLJL(c1749430vW63, layoutParams3, true);
            GroupMemberTagSettingRuleTipsBlock groupMemberTagSettingRuleTipsBlock = new GroupMemberTagSettingRuleTipsBlock();
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.bottomMargin = UExKt.LIZIZ(26);
            c1755260vfV.LJJIIJZLJL(groupMemberTagSettingRuleTipsBlock, layoutParams4, true);
            C1749430vW6 c1749430vW64 = new C1749430vW6(0);
            GroupMemberTagBannerBlock groupMemberTagBannerBlock = new GroupMemberTagBannerBlock();
            groupMemberTagBannerBlock.f = R.id.k91;
            c1749430vW64.LJJIIJZLJL(groupMemberTagBannerBlock, new LinearLayout.LayoutParams(-1, -2), true);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.leftMargin = UExKt.LIZIZ(16);
            layoutParams5.rightMargin = UExKt.LIZIZ(16);
            layoutParams5.bottomMargin = UExKt.LIZIZ(16);
            c1755260vfV.LJJIIJZLJL(c1749430vW64, layoutParams5, true);
            c1755270vfW.LJJIIJZLJL(c1755260vfV, new FrameLayout.LayoutParams(-1, -1), true);
            ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(-1, 0);
            layoutParams6.topToTop = 0;
            layoutParams6.startToStart = 0;
            layoutParams6.endToEnd = 0;
            layoutParams6.bottomToBottom = R.id.k9_;
            r5.LJJIIJZLJL(c1755270vfW, layoutParams6, true);
        } else {
            C0FDY c0fdy9 = this.l;
            ?? r52 = c0fdy9;
            if (c0fdy9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
                r52 = 0;
            }
            ?? c1755270vfW2 = new C1755270vfW();
            c1755270vfW2.f = R.id.k95;
            C1755260vfV c1755260vfV2 = new C1755260vfV();
            C1749430vW6 c1749430vW65 = new C1749430vW6() { // from class: X.0vW2
                @Override // X.C1749430vW6, X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
                public final void onCreate() {
                    Object next;
                    super.onCreate();
                    LJJIIJZLJL(new GroupMemberTagUserInfoBlock(), new LinearLayout.LayoutParams(-1, -2), true);
                    String strLJ = LJIILLIIL().LJ("tag_choose");
                    Object obj = LJIILLIIL().LIZ.get("tag_items");
                    String name = null;
                    if (obj == null || !(obj instanceof List)) {
                        obj = null;
                    }
                    List list = (List) obj;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((TagItem) next).getTagKey(), strLJ)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        TagItem tagItem = (TagItem) next;
                        if (tagItem != null) {
                            name = tagItem.getName();
                        }
                    }
                    String string2 = LJIILJJIL().getContext().getString(R.string.__res_0x7f11416a, name);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams7.leftMargin = UExKt.LIZIZ(16);
                    layoutParams7.rightMargin = UExKt.LIZIZ(16);
                    C1755210vfQ.LIZIZ(this, string2, layoutParams7);
                }
            };
            c1749430vW65.f = R.id.k94;
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams7.leftMargin = UExKt.LIZIZ(16);
            layoutParams7.rightMargin = UExKt.LIZIZ(16);
            layoutParams7.bottomMargin = UExKt.LIZIZ(16);
            c1755260vfV2.LJJIIJZLJL(c1749430vW65, layoutParams7, true);
            C1749430vW6 c1749430vW66 = new C1749430vW6() { // from class: X.0vW4
                @Override // X.C1749430vW6, X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
                public final void onCreate() {
                    super.onCreate();
                    LJIJJLI("tag_choose", new AbstractC1832210xfc<String>() { // from class: X.0vVg
                        {
                            super(true);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.AbstractC1832210xfc
                        public final void LIZIZ(String str) {
                            String str2 = str;
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GroupMemberTagSettingRuleSection onValue ");
                            sb.append(str2);
                            TagItem tagItem = null;
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                            Object obj = LJIILLIIL().LIZ.get("tag_items");
                            if (obj == null || !(obj instanceof List)) {
                                obj = null;
                            }
                            List list = (List) obj;
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (Intrinsics.areEqual(((TagItem) next).getTagKey(), str2)) {
                                        tagItem = next;
                                        break;
                                    }
                                }
                                tagItem = tagItem;
                            }
                            LJJIL();
                            if (tagItem != null) {
                                List<TagLevelItem> levelRuleIntroduction = tagItem.getLevelRuleIntroduction();
                                if (levelRuleIntroduction != null) {
                                    C1749410vW4 c1749410vW4 = this.LIZIZ;
                                    Iterator<T> it2 = levelRuleIntroduction.iterator();
                                    while (it2.hasNext()) {
                                        C1755210vfQ.LIZ(c1749410vW4, new GroupMemberTagSettingRuleItemBlock((TagLevelItem) it2.next()), new LinearLayout.LayoutParams(-1, -2));
                                    }
                                }
                                if (tagItem.getTips() != null) {
                                    IMViewExtKt.setBottomMargin(LJIILJJIL(), UExKt.LIZIZ(0));
                                    return;
                                }
                            }
                            IMViewExtKt.setBottomMargin(LJIILJJIL(), UExKt.LIZIZ(16));
                        }
                    });
                    String string2 = LJIILJJIL().getContext().getString(R.string.__res_0x7f11416b);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    LinearLayout.LayoutParams layoutParams32 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams32.leftMargin = UExKt.LIZIZ(16);
                    layoutParams32.rightMargin = UExKt.LIZIZ(16);
                    C1755210vfQ.LIZIZ(this, string2, layoutParams32);
                }
            };
            c1749430vW66.f = R.id.k96;
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams8.leftMargin = UExKt.LIZIZ(16);
            layoutParams8.rightMargin = UExKt.LIZIZ(16);
            c1755260vfV2.LJJIIJZLJL(c1749430vW66, layoutParams8, true);
            GroupMemberTagSettingRuleTipsBlock groupMemberTagSettingRuleTipsBlock2 = new GroupMemberTagSettingRuleTipsBlock();
            LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams9.bottomMargin = UExKt.LIZIZ(26);
            c1755260vfV2.LJJIIJZLJL(groupMemberTagSettingRuleTipsBlock2, layoutParams9, true);
            C1749430vW6 c1749430vW67 = new C1749430vW6(0);
            GroupMemberTagBannerBlock groupMemberTagBannerBlock2 = new GroupMemberTagBannerBlock();
            groupMemberTagBannerBlock2.f = R.id.k91;
            c1749430vW67.LJJIIJZLJL(groupMemberTagBannerBlock2, new LinearLayout.LayoutParams(-1, -2), true);
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams10.leftMargin = UExKt.LIZIZ(16);
            layoutParams10.rightMargin = UExKt.LIZIZ(16);
            layoutParams10.bottomMargin = UExKt.LIZIZ(16);
            c1755260vfV2.LJJIIJZLJL(c1749430vW67, layoutParams10, true);
            c1755270vfW2.LJJIIJZLJL(c1755260vfV2, new FrameLayout.LayoutParams(-1, -1), true);
            ConstraintLayout.LayoutParams layoutParams11 = new ConstraintLayout.LayoutParams(-1, 0);
            layoutParams11.topToTop = 0;
            layoutParams11.startToStart = 0;
            layoutParams11.endToEnd = 0;
            layoutParams11.bottomToBottom = R.id.k9_;
            r52.LJJIIJZLJL(c1755270vfW2, layoutParams11, true);
        }
        if (!this.u) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "observeGroupMemberTagSetting", null);
            this.u = true;
            if (ConversationExtKt.LLILL(this.q)) {
                C0FDY c0fdy10 = this.l;
                if (c0fdy10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
                    c0fdy10 = null;
                }
                c0fdy10.LJIILLIIL().LJFF("user_action_tag_switch", new AbstractC1832210xfc<Boolean>() { // from class: X.0vW7
                    {
                        super(false);
                    }

                    @Override // X.AbstractC1832210xfc
                    public final void LIZIZ(Boolean bool) {
                        C0FDY c0fdy11 = this.LIZIZ.l;
                        if (c0fdy11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
                            c0fdy11 = null;
                        }
                        c0fdy11.LJIILLIIL().LJI("tag_switch", bool);
                        this.LIZIZ.CV();
                    }
                });
                C0FDY c0fdy11 = this.l;
                if (c0fdy11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
                    c0fdy11 = null;
                }
                c0fdy11.LJIILLIIL().LJFF("user_action_tag_choose", new AbstractC1832210xfc<String>() { // from class: X.0vW8
                    {
                        super(false);
                    }

                    @Override // X.AbstractC1832210xfc
                    public final void LIZIZ(String str) {
                        C0FDY c0fdy12 = this.LIZIZ.l;
                        if (c0fdy12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
                            c0fdy12 = null;
                        }
                        c0fdy12.LJIILLIIL().LJI("tag_choose", str);
                        this.LIZIZ.CV();
                    }
                });
            }
            C0FDY c0fdy12 = this.l;
            if (c0fdy12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
                c0fdy12 = null;
            }
            c0fdy12.LJIILLIIL().LJFF("apply_auth", new AbstractC1832210xfc<TagItem>() { // from class: X.0vVP
                {
                    super(false);
                }

                @Override // X.AbstractC1832210xfc
                public final void LIZIZ(TagItem tagItem) {
                    Set<String> set = GroupMemberTagHelper.LIZ;
                    GroupMemberTagHelper.LIZ(this.LIZIZ.p, tagItem, "group_member_label");
                }
            });
        }
        if (!this.f10623t) {
            this.f10623t = true;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new GroupMemberTagFragment$reportPageShow$1(this, null), 3, null);
        }
        if (!this.v && ConversationExtKt.LLILL(this.q)) {
            this.v = true;
            Lazy lazy = GroupMemberTagManager.LIZ;
            GroupMemberTagManager.LJFF(this.p, "GroupMemberTagFragment_Owner_Get");
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe
    public final void updateGroupOwnerSetting(C1749490vWC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGroupOwnerSetting event:");
        sb.append(event);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (Intrinsics.areEqual(event.LIZ, this.p)) {
            this.s = event.LIZIZ;
            AV();
        }
    }

    @Subscribe
    public final void onProfileMemberTagAuthChange(C961680b1X event) {
        String customizedId;
        Intrinsics.checkNotNullParameter(event, "event");
        AV();
        DisplayTagSetting displayTagSettingLJJIJIL = ConversationExtKt.LJJIJIL(this.q, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT));
        Lazy lazy = GroupMemberTagManager.LIZ;
        TagItem tagItemLIZJ = GroupMemberTagManager.LIZJ(this.p, displayTagSettingLJJIJIL.getChoose());
        if (ConversationExtKt.LLILL(this.q)) {
            String str = event.LIZ;
            if (tagItemLIZJ != null) {
                customizedId = tagItemLIZJ.getCustomizedId();
            } else {
                customizedId = null;
            }
            if (Intrinsics.areEqual(str, customizedId)) {
                GroupMemberTagManager.LJFF(this.p, "GroupMemberTagFragment_onProfileMemberTagAuthChange");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AV();
        Lazy lazy = GroupMemberTagManager.LIZ;
        String conversationId = this.p;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Integer num = (Integer) GroupMemberTagManager.LJ().get(conversationId);
        if (num == null) {
            num = 0;
        }
        GroupMemberTagManager.LJ().put(conversationId, Integer.valueOf(num.intValue() + 1));
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
