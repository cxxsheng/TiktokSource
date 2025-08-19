package com.ss.android.ugc.aweme.im.sdk.detail;

import X.AbstractC397400FbL;
import X.C0XKR;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754620veT;
import X.C1846890y3I;
import X.C1866710yZG;
import X.C20433414qf;
import X.C390620FDd;
import X.C397280Fb9;
import X.C397370FbI;
import X.C398280Fcl;
import X.InterfaceC1710110uUg;
import X.InterfaceC1847080y3b;
import X.InterfaceC397290FbA;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupManagerSettingActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerDetailNewFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public final class GroupManagerDetailNewFragment extends AbstractC397400FbL {
    public Conversation n;
    public ConversationModelImpl o;
    public C397370FbI r;
    public C397280Fb9 s;

    /* renamed from: t, reason: collision with root package name */
    public int f10676t;
    public String u;
    public boolean v;
    public boolean x;
    public C390620FDd y;
    public Map<Integer, View> g = new LinkedHashMap();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, ReportExperiment.MASK_REPORT));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 239));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 238));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 235));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10675m = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 236));
    public final ArrayList<IMMember> p = new ArrayList<>();
    public final ArrayList<InterfaceC397290FbA> q = new ArrayList<>();
    public int w = 3;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_manager_detail";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/GroupManagerDetailNewFragment";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupManagerDetailNewFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        JV();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.o;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    public final void JV() {
        String conversationId;
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        Conversation conversation = this.n;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        GroupMemberManager.LJFF(conversationId, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerDetailNewFragment$updateManagerList$1
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [X.0Fb9] */
            /* JADX WARN: Type inference failed for: r1v5, types: [X.0FbI] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                ArrayList arrayList;
                List<? extends IMMember> list2 = list;
                C390620FDd c390620FDd = null;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj : list2) {
                        Member member = ((IMMember) obj).getMember();
                        if (member == null || member.getRole() != GroupRole.OWNER.getValue()) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                GroupManagerDetailNewFragment groupManagerDetailNewFragment = this.this$0;
                groupManagerDetailNewFragment.p.clear();
                if (arrayList != null && !arrayList.isEmpty()) {
                    groupManagerDetailNewFragment.p.addAll(arrayList);
                }
                ArrayList<IMMember> arrayList2 = groupManagerDetailNewFragment.p;
                groupManagerDetailNewFragment.q.clear();
                int size = arrayList2.size();
                int i = groupManagerDetailNewFragment.w;
                if (size <= i) {
                    groupManagerDetailNewFragment.q.addAll(arrayList2);
                } else {
                    groupManagerDetailNewFragment.q.addAll(arrayList2.subList(0, i));
                }
                GroupManagerDetailNewFragment groupManagerDetailNewFragment2 = this.this$0;
                if (groupManagerDetailNewFragment2.r == null) {
                    Conversation conversation2 = groupManagerDetailNewFragment2.n;
                    if (conversation2 != null) {
                        conversation2.getConversationId();
                    }
                    groupManagerDetailNewFragment2.r = new InterfaceC397290FbA() { // from class: X.0FbI
                    };
                }
                if (groupManagerDetailNewFragment2.s == null) {
                    Conversation conversation3 = groupManagerDetailNewFragment2.n;
                    if (conversation3 != null) {
                        conversation3.getConversationId();
                    }
                    groupManagerDetailNewFragment2.s = new InterfaceC397290FbA() { // from class: X.0Fb9
                    };
                }
                ArrayList<InterfaceC397290FbA> arrayList3 = groupManagerDetailNewFragment2.q;
                C397280Fb9 c397280Fb9 = groupManagerDetailNewFragment2.s;
                Intrinsics.checkNotNull(c397280Fb9);
                arrayList3.add(0, c397280Fb9);
                C390620FDd c390620FDd2 = groupManagerDetailNewFragment2.y;
                if (c390620FDd2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarListAdapter");
                } else {
                    c390620FDd = c390620FDd2;
                }
                ArrayList<InterfaceC397290FbA> arrayList4 = groupManagerDetailNewFragment2.q;
                if (arrayList4 == null) {
                    c390620FDd.getClass();
                } else {
                    c390620FDd.h.clear();
                    c390620FDd.h.addAll(arrayList4);
                    c390620FDd.notifyDataSetChanged();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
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

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Serializable serializable;
        String conversationId;
        boolean z;
        String conversationId2;
        int iLJJIJIIJI;
        Map<String, String> localExt;
        String str;
        Integer intOrNull;
        FragmentManager fragmentManager;
        String conversationId3;
        String string;
        int i;
        String conversationId4;
        Resources resources;
        FragmentManager childFragmentManager;
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String conversationId5 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("conversation");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.bytedance.im.core.model.Conversation");
        this.n = (Conversation) serializable;
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.getStringExtra("enter_from");
        }
        Conversation conversation = this.n;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (conversationId != null && conversationId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null && (childFragmentManager = parentFragment.getChildFragmentManager()) != null) {
                childFragmentManager.popBackStack();
            }
        } else {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                this.f10676t = arguments2.getInt("fragment_container");
                this.v = arguments2.getBoolean("live_half_screen");
                String string2 = arguments2.getString("previous_page");
                if (string2 == null) {
                    string2 = "";
                }
                this.u = string2;
                this.x = arguments2.getBoolean("schema_redirect", false);
            }
            Conversation conversation2 = this.n;
            if (conversation2 != null) {
                conversationId2 = conversation2.getConversationId();
            } else {
                conversationId2 = null;
            }
            Intrinsics.checkNotNull(conversationId2);
            this.o = C1754620veT.LIZ(conversationId2);
            Conversation conversation3 = this.n;
            if (conversation3 != null && (localExt = conversation3.getLocalExt()) != null && (str = localExt.get("adminLimit")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                iLJJIJIIJI = intOrNull.intValue();
            } else {
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                iLJJIJIIJI = GroupConfigsManager.LJJIJIIJI(this.n);
            }
            this.w = iLJJIJIIJI;
        }
        RecyclerView recyclerView = (RecyclerView) this.k.getValue();
        Context activity2 = getActivity();
        if (activity2 == null) {
            activity2 = C1740710vI2.LIZJ();
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(activity2));
        if (this.v) {
            Fragment parentFragment2 = getParentFragment();
            if (parentFragment2 != null) {
                fragmentManager = parentFragment2.getChildFragmentManager();
            } else {
                fragmentManager = null;
            }
        } else {
            fragmentManager = getFragmentManager();
        }
        Conversation conversation4 = this.n;
        if (conversation4 == null || (conversationId3 = conversation4.getConversationId()) == null) {
            conversationId3 = "";
        }
        this.y = new C390620FDd(conversationId3, this.w, new ALambdaS839S0100000_8(this, 237), this.f10676t, fragmentManager, this.v, this.u);
        RecyclerView recyclerView2 = (RecyclerView) this.k.getValue();
        C390620FDd c390620FDd = this.y;
        if (c390620FDd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarListAdapter");
            c390620FDd = null;
        }
        recyclerView2.setAdapter(c390620FDd);
        if (this.v) {
            ((ImTextTitleBar) this.j.getValue()).LIZ();
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id._2dl_res_0x7f0ab89a);
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            string = resources.getString(R.string.__res_0x7f114147, Integer.valueOf(this.w));
        } else {
            string = null;
        }
        textView.setText(string);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Conversation conversation5 = this.n;
        if (conversation5 != null) {
            conversationId5 = conversation5.getConversationId();
        }
        if (ConversationExtKt.LLF(c20433414qfLIZ.LJII(conversationId5))) {
            _$_findCachedViewById(R.id._2dk_res_0x7f0ab899).setVisibility(0);
        } else {
            _$_findCachedViewById(R.id._2dk_res_0x7f0ab899).setVisibility(8);
        }
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.color.__res_0x7f060004;
        } else {
            i = R.color.__res_0x7f060123;
        }
        ((View) this.h.getValue()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i));
        if (ImSafeGroupBigFontSetting.LIZ()) {
            C398280Fcl.LIZ((ImTextTitleBar) this.j.getValue());
            IMViewExtKt.setTopMargin((View) this.l.getValue(), UExKt.LIZIZ(12));
            IMViewExtKt.setTopMargin((View) this.k.getValue(), UExKt.LIZIZ(24));
        }
        if (!this.v && getActivity() != null && (getActivity() instanceof GroupManagerSettingActivity)) {
            C0XKR.LIZ(this);
        }
        ((ImTextTitleBar) this.j.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0FbJ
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
                FragmentManager childFragmentManager2;
                GroupManagerDetailNewFragment groupManagerDetailNewFragment = this.LIZ;
                if (groupManagerDetailNewFragment.x) {
                    FragmentActivity activity3 = groupManagerDetailNewFragment.getActivity();
                    if (activity3 != null) {
                        activity3.finish();
                        return;
                    }
                    return;
                }
                if (groupManagerDetailNewFragment.v) {
                    Fragment parentFragment3 = groupManagerDetailNewFragment.getParentFragment();
                    if (parentFragment3 == null || (childFragmentManager2 = parentFragment3.getChildFragmentManager()) == null) {
                        return;
                    }
                    childFragmentManager2.popBackStack();
                    return;
                }
                FragmentManager fragmentManager2 = groupManagerDetailNewFragment.getFragmentManager();
                if (fragmentManager2 == null) {
                    return;
                }
                fragmentManager2.popBackStack();
            }
        });
        ConversationModelImpl conversationModelImpl = this.o;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJFF(new InterfaceC1710110uUg() { // from class: X.0uUf
                @Override // com.bytedance.im.core.model.IConversationObserver
                public final int getSortSeq() {
                    return 0;
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onAddMembers(List list) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onCreateConversation(Conversation conversation6) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onDeleteConversation(Conversation conversation6, DeleteConversationInfo deleteConversationInfo) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onDissolveConversation(Conversation conversation6) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onLeaveConversation(Conversation conversation6) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onLoadMember2(String str3, List list) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onPreloadMember(Map map) {
                    IConversationObserver.CC.$default$onPreloadMember(this, map);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onRemoveMembers(List list) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onTopMessageUpdate(Conversation conversation6) {
                    IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation6);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ boolean onUpdateConversation(Conversation conversation6, UpdateConversationInfo updateConversationInfo) {
                    return IConversationObserver.CC.$default$onUpdateConversation(this, conversation6, updateConversationInfo);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation6, int i2) {
                    IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation6, i2);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onUpdateMembers(List list) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation6, UpdateConversationInfo updateConversationInfo) {
                    IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation6, updateConversationInfo);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final void onUpdateConversation(Conversation conversation6, int i2) {
                    if (i2 != 5 && i2 != 7 && i2 != 8) {
                        return;
                    }
                    this.a.JV();
                }
            });
        }
        IV();
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String string3 = arguments3.getString("enter_from");
            if (string3 == null) {
                string3 = "";
            }
            linkedHashMap.put("enter_from", string3);
            String string4 = arguments3.getString("schema_link");
            if (string4 == null) {
                string4 = "";
            }
            linkedHashMap.put("schema_link", string4);
            Conversation conversation6 = this.n;
            if (conversation6 != null && (conversationId4 = conversation6.getConversationId()) != null) {
                str2 = conversationId4;
            }
            linkedHashMap.put("conversation_id", str2);
            linkedHashMap.put("group_type", ConversationExtKt.LJJJLZIJ(this.n));
            C1866710yZG.LJFF("group_manager_settings", linkedHashMap);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846890y3I.LIZ)), R.layout.__res_0x7f0d181b, viewGroup, false);
    }
}
