package com.ss.android.ugc.aweme.im.group.impl.business.join.dialog;

import X.C0LKR;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1831510xeU;
import X.C1835810xlQ;
import X.C1836420xmP;
import X.C1836610xmi;
import X.C1836790xn0;
import X.C1836810xn2;
import X.C1836830xn4;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C522410KUa;
import X.C559630LqQ;
import X.C568800MCl;
import X.InterfaceC1836820xn3;
import X.InterfaceC1836980xnJ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import Y.AContinuationS681S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.FansGroupReserveResponse;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.like.bottom.InnerDialog;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EntryInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.android.ugc.rxretrofit.RequestControl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class GroupEntryLimitUnReachBottomDialog extends BottomSheetDialogFragment {
    public static final C1836810xn2 Companion = new Object() { // from class: X.0xn2
    };
    public CheckMsgInfo checkMsgInfo;
    public Function4<? super C1835810xlQ, ? super CheckMsgInfo, ? super OtherPublicGroup, ? super Integer, Unit> enterGroupCallback;
    public OtherPublicGroup fansGroup;
    public String groupOwnerSecUid;
    public String groupOwnerUid;
    public boolean hasResume;
    public int position;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public List<EntryInfo> entryLimitInfoList = new ArrayList();
    public String showText = "";
    public int statusCode = 7670;
    public String enterFrom = "";
    public String groupId = "";
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 319));

    private final void isFansGroup() {
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final InterfaceC1836820xn3 getViewModel() {
        return (InterfaceC1836820xn3) this.viewModel$delegate.getValue();
    }

    private final void logEnterFansGroupReserveDialogShow() {
        int i = this.statusCode;
        if (i == 7819 || i == 7821 || i == 7840) {
            String str = this.enterFrom;
            HashMap map = new HashMap();
            map.put("enter_from", str);
            C1866710yZG.LJFF("enter_fans_group_reserve_show", map);
        }
    }

    public final void startGroupChat() {
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = getContext();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
        c0lkr.LIZLLL = this.groupId;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
    }

    private final Context requireContextNoException() {
        Context contextRequireContext;
        try {
            contextRequireContext = requireContext();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.di.gro56", "req2con5noexc", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            IMLog.e(e);
            contextRequireContext = null;
        }
        if (contextRequireContext == null) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
            return contextLIZJ;
        }
        return contextRequireContext;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        int i;
        super.onResume();
        if (this.hasResume && ((i = this.statusCode) == 9007 || i == 9008)) {
            requestCommunityStatus(this.groupId);
        } else {
            RecyclerView.Adapter adapter = ((RecyclerView) _$_findCachedViewById(R.id.j_y_res_0x7f0a459b)).getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
        this.hasResume = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateOtherGroupBtn() {
        /*
            r2 = this;
            int r1 = r2.statusCode
            r0 = 7507(0x1d53, float:1.052E-41)
            if (r1 == r0) goto L29
            r0 = 7601(0x1db1, float:1.0651E-41)
            if (r1 == r0) goto L1c
            r0 = 7633(0x1dd1, float:1.0696E-41)
            if (r1 == r0) goto L29
        Le:
            com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup r0 = r2.fansGroup
            if (r0 == 0) goto L1b
            X.0xn3 r0 = r2.getViewModel()
            if (r0 == 0) goto L1b
            r0.af0()
        L1b:
            return
        L1c:
            com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup r1 = r2.fansGroup
            if (r1 == 0) goto Le
            r0 = 4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJIL(r0)
            goto Le
        L29:
            com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup r1 = r2.fansGroup
            if (r1 == 0) goto Le
            r0 = 5
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJIL(r0)
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog.updateOtherGroupBtn():void");
    }

    private final void logShow() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        for (Object obj : this.entryLimitInfoList) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            EntryInfo entryInfo = (EntryInfo) obj;
            Integer status = entryInfo.getStatus();
            if (status == null || status.intValue() != 1) {
                i2++;
                sb.append(entryInfo.getTaskName());
                if (i != this.entryLimitInfoList.size() - 1) {
                    sb.append(";");
                }
            }
            i = i3;
        }
        String str = this.groupOwnerUid;
        String str2 = this.groupId;
        String string = sb.toString();
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", str2);
            c1849320y7D.LJJIFFI("author_id", str);
            c1849320y7D.LJIL(i2, "item_cnt");
            c1849320y7D.LJJIFFI("item_name", string);
            C1866710yZG.LJFF("show_fan_group_apply_failure_popup", c1849320y7D.builder());
        }
    }

    public final void enterGroup() {
        InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
        AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(this.groupId);
        HashMap mapLIZ = C1836420xmP.LIZ(14, C568800MCl.LIZLLL(), null);
        mapLIZ.put("only_follow_status", ProfileManager.VERSION);
        addGroupMemberParams.LIZ(mapLIZ);
        addGroupMemberParams.LJI(this.enterFrom);
        addGroupMemberParams.LJII("JoinGroupUnReachBottomDialog");
        addGroupMemberParams.LIZIZ(Long.valueOf(C568800MCl.LIZLLL()));
        addGroupMemberParams.LJI = new IRequestListener2<List<? extends Member>>() { // from class: X.0xmd
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                this.a.startGroupChat();
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog;
                Function4<? super C1835810xlQ, ? super CheckMsgInfo, ? super OtherPublicGroup, ? super Integer, Unit> function4;
                int iIntValue;
                CheckMsgInfo checkMsgInfoLIZJ = C398470Fd4.LIZJ(this.a.getContext(), iMError, true);
                C1835800xlP.LJ(checkMsgInfoLIZJ, iMError);
                if (checkMsgInfoLIZJ != null) {
                    GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog2 = this.a;
                    try {
                        Integer statusCode = checkMsgInfoLIZJ.getStatusCode();
                        if (statusCode != null) {
                            iIntValue = statusCode.intValue();
                        } else {
                            iIntValue = 7819;
                        }
                        groupEntryLimitUnReachBottomDialog2.updateConfirmBtn(iIntValue);
                        groupEntryLimitUnReachBottomDialog2.updateOtherGroupBtn();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.di.GroupEntryLimitUnReachBottomDialog$enterGroup$1$1", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                        IMLog.e(e);
                    }
                }
                if (iMError != null && (function4 = (groupEntryLimitUnReachBottomDialog = this.a).enterGroupCallback) != null) {
                    function4.invoke(C1835800xlP.LJI(iMError), checkMsgInfoLIZJ, groupEntryLimitUnReachBottomDialog.fansGroup, Integer.valueOf(groupEntryLimitUnReachBottomDialog.position));
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                Function4<? super C1835810xlQ, ? super CheckMsgInfo, ? super OtherPublicGroup, ? super Integer, Unit> function42 = this.a.enterGroupCallback;
                if (function42 != null) {
                    function42.invoke(null, null, null, -1);
                }
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener2
            public final void onSuccessWithInfo(List<? extends Member> list, IMError iMError) {
                this.a.startGroupChat();
                C1835800xlP.LIZLLL(iMError);
            }
        };
        interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParams);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        logEnterFansGroupReserveDialogShow();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new InnerDialog(requireContextNoException(), R.style.__res_0x7f1208cc, false);
    }

    private final void requestCommunityStatus(String str) {
        C1836790xn0.LIZ.groupShareVerification("", 50, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()), 0, "").continueWith(new AContinuationS681S0100000_36(this, 15), Task.UI_THREAD_EXECUTOR);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void handleResp(FansGroupReserveResponse fansGroupReserveResponse) throws Resources.NotFoundException {
        Integer numLJJLIIIJLJLI;
        if (fansGroupReserveResponse != null) {
            numLJJLIIIJLJLI = fansGroupReserveResponse.LJJLIIIJLJLI();
        } else {
            numLJJLIIIJLJLI = null;
        }
        if (numLJJLIIIJLJLI != null) {
            if (numLJJLIIIJLJLI.intValue() == 0) {
                C1745020vOz.LJII(getContext(), R.string.__res_0x7f113f75, 0, 12);
                updateConfirmBtn(7820);
                return;
            } else if (numLJJLIIIJLJLI.intValue() == 2) {
                C1745020vOz.LJII(getContext(), R.string.__res_0x7f113f6f, 0, 12);
                return;
            }
        }
        C1745020vOz.LJII(getContext(), R.string.__res_0x7f113f70, 0, 12);
    }

    public final void reserveGroup(boolean z) {
        RequestControl.ControlType controlType;
        if (z) {
            controlType = RequestControl.ControlType.CancelLast;
        } else {
            controlType = RequestControl.ControlType.CancelThis;
        }
        C1831510xeU.LIZJ(C1836790xn0.LIZ.groupReserve(this.groupOwnerSecUid, C522410KUa.LJ(this.groupId), 2), new ApiObserver<FansGroupReserveResponse>() { // from class: X.0xmz
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(FansGroupReserveResponse fansGroupReserveResponse) throws Resources.NotFoundException {
                this.d.handleResp(fansGroupReserveResponse);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                C1745020vOz.LJII(this.d.getContext(), R.string.__res_0x7f116154, 0, 12);
            }
        }, new RequestControl("GroupEntryLimitUnReachBottomDialog", controlType));
    }

    public final GroupEntryLimitUnReachBottomDialog initParams(C1836610xmi c1836610xmi) {
        int iIntValue;
        String showText;
        String groupCreateType;
        List<EntryInfo> arrayList;
        CheckMsgInfo checkMsgInfo;
        List<EntryInfo> entryLimitInfos;
        Integer statusCode;
        CheckMsgInfo checkMsgInfo2 = c1836610xmi.LIZIZ;
        this.checkMsgInfo = checkMsgInfo2;
        if (checkMsgInfo2 != null && (statusCode = checkMsgInfo2.getStatusCode()) != null) {
            iIntValue = statusCode.intValue();
        } else {
            iIntValue = 7670;
        }
        this.statusCode = iIntValue;
        CheckMsgInfo checkMsgInfo3 = c1836610xmi.LIZIZ;
        if (checkMsgInfo3 == null || (showText = checkMsgInfo3.getShowText()) == null) {
            showText = "";
        }
        this.showText = showText;
        this.groupId = c1836610xmi.LIZ;
        this.groupOwnerUid = c1836610xmi.LIZJ;
        this.groupOwnerSecUid = c1836610xmi.LIZLLL;
        this.fansGroup = c1836610xmi.LJ;
        this.enterFrom = c1836610xmi.LJFF;
        this.enterGroupCallback = c1836610xmi.LJI;
        this.position = c1836610xmi.LJII;
        CheckMsgInfo checkMsgInfo4 = c1836610xmi.LIZIZ;
        String groupCreateType2 = null;
        if (checkMsgInfo4 != null) {
            groupCreateType = checkMsgInfo4.getGroupCreateType();
        } else {
            groupCreateType = null;
        }
        if (!Intrinsics.areEqual(groupCreateType, "25")) {
            CheckMsgInfo checkMsgInfo5 = c1836610xmi.LIZIZ;
            if (checkMsgInfo5 != null) {
                groupCreateType2 = checkMsgInfo5.getGroupCreateType();
            }
            if (Intrinsics.areEqual(groupCreateType2, "18") || (checkMsgInfo = c1836610xmi.LIZIZ) == null || (entryLimitInfos = checkMsgInfo.getEntryLimitInfos()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) entryLimitInfos)) == null) {
                arrayList = new ArrayList<>();
            }
        } else {
            arrayList = new ArrayList<>();
        }
        this.entryLimitInfoList = arrayList;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateConfirmBtn(int r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog.updateConfirmBtn(int):void");
    }

    private final void setConfirmBtn(boolean z, String str) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.k9n);
        if (textView != null) {
            textView.setEnabled(z);
            if (str == null) {
                str = "";
            }
            textView.setText(str);
            textView.setBackgroundResource(R.drawable.im_group_enter_confirm_button_bg);
            textView.setTextColor(ContextCompat.getColorStateList(textView.getContext(), R.color.__res_0x7f060faf));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        updateConfirmBtn(this.statusCode);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.j_y_res_0x7f0a459b);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.j_y_res_0x7f0a459b);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(new C1836830xn4(this, this.entryLimitInfoList));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.k9n);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS73S0100000_36(this, 26));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.iv_close);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 2589));
        }
        logShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1894, viewGroup, false);
    }

    private final void updateDialogTitle(String str, String str2, int i) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) _$_findCachedViewById(R.id.k9p);
        if (appCompatImageView != null) {
            appCompatImageView.setBackgroundResource(i);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.k9r);
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.k9q);
        if (textView2 != null) {
            textView2.setText(str2);
        }
    }
}
