package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC1834280xix;
import X.AbstractC397190Fb0;
import X.C0XKR;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C397250Fb6;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.BatchUpdateConversationParticipantResponseBody;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerAddContainerFragment;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerContainerFragment;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final class GroupManagerAddFragment extends BaseSelectFragment<GroupMemberListViewModel> {

    /* renamed from: t, reason: collision with root package name */
    public String f10700t;
    public boolean v;
    public Map<Integer, View> s = new LinkedHashMap();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 274));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_manager_add";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean MV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.im_ic_titlebar_close;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupManagerAddFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupManagerAddFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        hW();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f114071);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        String str;
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            str = enterRelationParams.L;
        } else {
            str = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str) && UV().sl1()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            this.p = enterRelationParams.d;
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            this.f10700t = enterRelationParams2.A;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.v = enterRelationParams3.R;
            return;
        }
        hW();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f1149a9);
        float f = 80;
        builder.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.LIZLLL(R.drawable.__res_0x7f083487);
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    public final void hW() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        FragmentManager childFragmentManager;
        if (this.v) {
            Fragment parentFragment = getParentFragment();
            if ((parentFragment != null && !parentFragment.isAdded()) || !isAdded()) {
                return;
            }
            Fragment parentFragment2 = getParentFragment();
            if (parentFragment2 != null && (childFragmentManager = parentFragment2.getChildFragmentManager()) != null) {
                childFragmentManager.popBackStack();
            }
            if (getParentFragment() instanceof GroupManagerAddContainerFragment) {
                Fragment parentFragment3 = getParentFragment();
                Intrinsics.checkNotNull(parentFragment3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerAddContainerFragment");
                ((DialogFragment) parentFragment3).dismiss();
                return;
            } else {
                if (!(getParentFragment() instanceof GroupManagerContainerFragment)) {
                    return;
                }
                Fragment parentFragment4 = getParentFragment();
                Intrinsics.checkNotNull(parentFragment4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerContainerFragment");
                Dialog dialog = ((DialogFragment) parentFragment4).getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                }
                KeyboardUtils.dismissKeyboard(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                return;
            }
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.popBackStack();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        String str;
        if (getActivity() != null && C1838840xqJ.LIZIZ.LJFF().LJIIIZ(getActivity())) {
            C0XKR.LIZ(this);
        }
        TV().LIZ(CollectionsKt__CollectionsKt.mutableListOf("live_admin"));
        super.initViews();
        if (!Intrinsics.areEqual(this.u.getValue(), "source_chat_room")) {
            _$_findCachedViewById(R.id.bqj).setBackgroundResource(R.drawable.im_group_manager_container_fragment_bg_v2);
        }
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            str = enterRelationParams.L;
        } else {
            str = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            _$_findCachedViewById(R.id.bqj).setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        Context contextLIZJ;
        DmtTextView rightTexView;
        Context contextLIZJ2;
        DmtTextView rightTexView2;
        ViewGroup rightView;
        super.updateTitleBar();
        if (UV().rl1()) {
            if (UV().ql1() == 0) {
                ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightText(R.string.__res_0x7f113af2);
                ImTextTitleBar titleBar = getTitleBar();
                if (titleBar != null && (rightView = titleBar.getRightView()) != null) {
                    rightView.setEnabled(false);
                }
                ImTextTitleBar titleBar2 = getTitleBar();
                if (titleBar2 != null) {
                    ImTextTitleBar titleBar3 = getTitleBar();
                    if (titleBar3 == null || (rightTexView2 = titleBar3.getRightTexView()) == null || (contextLIZJ2 = rightTexView2.getContext()) == null) {
                        contextLIZJ2 = C1740710vI2.LIZJ();
                    }
                    titleBar2.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ2, R.color.__res_0x7f0601ce));
                    return;
                }
                return;
            }
            if (UV().ql1() <= 0) {
                return;
            }
            ImTextTitleBar imTextTitleBar = (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113af2));
            sb.append('(');
            sb.append(UV().ql1());
            sb.append(')');
            imTextTitleBar.setRightText(StringBuilderCache.release(sb));
            ViewGroup rightView2 = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView();
            if (rightView2 != null) {
                rightView2.setEnabled(true);
            }
            ImTextTitleBar imTextTitleBar2 = (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
            ImTextTitleBar titleBar4 = getTitleBar();
            if (titleBar4 == null || (rightTexView = titleBar4.getRightTexView()) == null || (contextLIZJ = rightTexView.getContext()) == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            imTextTitleBar2.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ, R.color.__res_0x7f06175d));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        String strLJJJLZIJ;
        String str;
        Member member;
        List<IMContact> value = UV().f1555m.getValue();
        if (value != null) {
            final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (IMContact iMContact : value) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
                arrayList.add(iMContact);
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (arrayList.size() == 1) {
                String str2 = this.f10700t;
                long uid = ((IMMember) arrayList.get(0)).getUid();
                int value2 = GroupRole.MANAGER.getValue();
                final String str3 = this.f10700t;
                C397250Fb6.LJFF(str2, uid, value2, new AbstractC1834280xix<Member>(str3) { // from class: X.0FeR
                    @Override // X.AbstractC1834280xix
                    public final C1834290xiy LIZ() {
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("role", String.valueOf(GroupRole.MANAGER.getValue()));
                        List<IMMember> list = arrayList;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Long.valueOf(((IMMember) it.next()).getUid()));
                        }
                        pairArr[1] = TuplesKt.to("members", C01NS.LIZ(arrayList2));
                        return new C1834290xiy("v1/conversation/update_participant", jCurrentTimeMillis, "set_single_manager", "GroupManagerAddFragment", MapsKt__MapsKt.mapOf(pairArr));
                    }

                    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj) {
                        super.onSuccess(obj);
                        this.b.hW();
                    }

                    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        super.onFailure(iMError);
                        Context context = this.b.getContext();
                        if (context != null) {
                            C398470Fd4.LIZJ(context, iMError, true);
                        }
                        this.b.hW();
                    }
                });
            } else {
                String str4 = this.f10700t;
                int value3 = GroupRole.MANAGER.getValue();
                final String str5 = this.f10700t;
                C397250Fb6.LIZ(str4, arrayList, value3, new AbstractC1834280xix<BatchUpdateConversationParticipantResponseBody>(str5) { // from class: X.0FeQ
                    @Override // X.AbstractC1834280xix
                    public final C1834290xiy LIZ() {
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("role", String.valueOf(GroupRole.MANAGER.getValue()));
                        List<IMMember> list = arrayList;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Long.valueOf(((IMMember) it.next()).getUid()));
                        }
                        pairArr[1] = TuplesKt.to("members", C01NS.LIZ(arrayList2));
                        return new C1834290xiy("v1/conversation/batch_update_participant", jCurrentTimeMillis, "set_managers", "GroupManagerAddFragment", MapsKt__MapsKt.mapOf(pairArr));
                    }

                    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        super.onFailure(iMError);
                        Context context = this.b.getContext();
                        if (context != null) {
                            C398470Fd4.LIZJ(context, iMError, true);
                        }
                        this.b.hW();
                    }

                    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj) {
                        String str6;
                        CheckMsgInfo checkMsgInfo;
                        BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody = (BatchUpdateConversationParticipantResponseBody) obj;
                        super.onSuccess(batchUpdateConversationParticipantResponseBody);
                        Context context = this.b.getContext();
                        if (context != null) {
                            if (batchUpdateConversationParticipantResponseBody != null) {
                                str6 = batchUpdateConversationParticipantResponseBody.check_message;
                            } else {
                                str6 = null;
                            }
                            if (!TextUtils.isEmpty(str6) && (checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, str6)) != null && !TextUtils.isEmpty(checkMsgInfo.getStatusMsg())) {
                                C1745020vOz.LIZJ(context, checkMsgInfo.getStatusMsg(), 12);
                            }
                        }
                        this.b.hW();
                    }
                });
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f10700t);
            if (conversationLJII != null) {
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    IMMember iMMember = (IMMember) it.next();
                    IMUser imUser = iMMember.getImUser();
                    if (imUser != null && imUser.getType() == 18) {
                        i++;
                    }
                    new C1854550yFe();
                    String strValueOf = String.valueOf(iMMember.getUid());
                    HashMap map = new HashMap();
                    map.put("enter_from", "admin_page");
                    map.put("to_user_id", strValueOf);
                    map.put("conversation_id", conversationLJII.getConversationId());
                    map.put("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
                    C1866710yZG.LJFF("chat_admin_add_click", map);
                }
                if (Intrinsics.areEqual(this.u.getValue(), "source_chat_room")) {
                    int size = value.size() - i;
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJIL(i, "admin_check");
                    c1849320y7D.LJIL(size, "nonadmin_check");
                    C1866710yZG.LJFF("livesdk_fansgroup_adminpanel_save", c1849320y7D.builder());
                }
            }
            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.f10700t);
            if (ConversationExtKt.LLLIIIIL(conversationLJII2)) {
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("enter_from", "group_management_page");
                Integer numValueOf = null;
                if (conversationLJII2 != null) {
                    strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII2);
                } else {
                    strLJJJLZIJ = null;
                }
                pairArr[1] = TuplesKt.to("group_type", strLJJJLZIJ);
                pairArr[2] = TuplesKt.to("conversation_id", this.f10700t);
                if (conversationLJII2 != null && (member = conversationLJII2.getMember()) != null) {
                    numValueOf = Integer.valueOf(member.getRole());
                }
                int value4 = GroupRole.OWNER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value4) {
                    str = "owner";
                } else {
                    int value5 = GroupRole.MANAGER.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value5) {
                        str = "admin";
                    } else {
                        str = "";
                    }
                }
                pairArr[3] = TuplesKt.to("user_role", str);
                pairArr[4] = TuplesKt.to("action_type", "add");
                C1866710yZG.LJFF("set_group_admin_complete", MapsKt__MapsKt.mapOf(pairArr));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 246);
        ViewModel viewModel = ViewModelProviders.of(this, this.f10833m).get(GroupMemberListViewModel.class.getName(), (Class<ViewModel>) GroupMemberListViewModel.class);
        aLambdaS892S0100000_8.invoke(viewModel);
        return (AbstractC397190Fb0) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View _$_findCachedViewById(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.s.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.s.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
