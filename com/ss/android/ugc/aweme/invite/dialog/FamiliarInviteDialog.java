package com.ss.android.ugc.aweme.invite.dialog;

import X.AbstractC2250891Cwe;
import X.C1295650jiC;
import X.C14BS;
import X.C2000007lj;
import X.C2250901Cwf;
import X.C2250941Cwj;
import X.C2250951Cwk;
import X.C2250971Cwm;
import X.C2251091Cwy;
import X.InterfaceC2250921Cwh;
import Y.ACListenerS76S0100000_39;
import Y.AComparatorS97S0000000_48;
import Y.AConsumerS135S0100000_48;
import Y.ADListenerS727S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.AcquaintanceStatus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.invite.api.FamiliarInviteApi;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteReportParam;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.invite.model.RecInviteUserResp;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FamiliarInviteDialog extends BaseInviteDialog implements InterfaceC2250921Cwh {
    public final Lazy bottomPaddingDefault$delegate;
    public Disposable calDiffDis;
    public InvitePanelConfig config;
    public int cursor;
    public ViewGroup emptyViewContainer;
    public final Set<String> friendShowedInPanel;
    public Disposable getLastLinkDisposable;
    public Disposable getRecommendFriendsDis;
    public boolean hasMore;
    public int indexOfItemTitle;
    public Disposable inviteDisposable;
    public boolean isRequestOnGoing;
    public Map<Integer, Integer> itemHeightMap;
    public final Lazy itemMore$delegate;
    public final Lazy itemNoMore$delegate;
    public final Lazy itemShare$delegate;
    public final Lazy itemTitle$delegate;
    public int lastCountOfRecFriends;
    public RecInviteUserResp mResp;
    public final int maxCount;
    public final int pageSize;
    public String panelStatus;
    public final List<C2250971Cwm> recommendFriendList;
    public final Set<String> reportedUIdSet;
    public C2250951Cwk rvAdapter;
    public RecyclerView rvRoomMember;
    public boolean showMoreItem;
    public TextView txtPanelTitle;
    public ViewGroup vInviteContainer;
    public ViewGroup vLastLink;

    private final String getStatusValue(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    @Override // com.ss.android.ugc.aweme.invite.dialog.BaseInviteDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d1031;
    }

    public final InvitePanelConfig getConfig() {
        return this.config;
    }

    @Override // com.ss.android.ugc.aweme.invite.dialog.BaseInviteDialog
    public View getRootLayout() {
        return findViewById(R.id.wg1);
    }

    private final int getBottomPaddingDefault() {
        return ((Number) this.bottomPaddingDefault$delegate.getValue()).intValue();
    }

    private final C2250971Cwm getItemMore() {
        return (C2250971Cwm) this.itemMore$delegate.getValue();
    }

    private final C2250971Cwm getItemNoMore() {
        return (C2250971Cwm) this.itemNoMore$delegate.getValue();
    }

    private final C2250971Cwm getItemShare() {
        return (C2250971Cwm) this.itemShare$delegate.getValue();
    }

    private final C2250971Cwm getItemTitle() {
        return (C2250971Cwm) this.itemTitle$delegate.getValue();
    }

    public final C2250971Cwm getMoreItem() {
        C2250971Cwm c2250971Cwm = new C2250971Cwm();
        c2250971Cwm.LIZIZ = 50;
        return c2250971Cwm;
    }

    public final C2250971Cwm getNoMoreItem() {
        C2250971Cwm c2250971Cwm = new C2250971Cwm();
        c2250971Cwm.LIZIZ = 40;
        return c2250971Cwm;
    }

    public final C2250971Cwm getShareItem() {
        C2250971Cwm c2250971Cwm = new C2250971Cwm();
        c2250971Cwm.LIZIZ = 70;
        return c2250971Cwm;
    }

    public final C2250971Cwm getTitleItem() {
        C2250971Cwm c2250971Cwm = new C2250971Cwm();
        c2250971Cwm.LIZIZ = 20;
        return c2250971Cwm;
    }

    public final void release() {
        Disposable disposable = this.calDiffDis;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.getRecommendFriendsDis;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    private final void init() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS727S0100000_48(this, 7));
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1Cwr
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                InterfaceC20521715Bs interfaceC20521715Bs;
                int i;
                int i2;
                Integer numValueOf;
                List<C2251091Cwy> userList;
                List<C2251091Cwy> userList2;
                InterfaceC2251061Cwv interfaceC2251061Cwv;
                InvitePanelConfig invitePanelConfig = this.a.config;
                if (invitePanelConfig != null && (interfaceC2251061Cwv = invitePanelConfig.LJIILLIIL) != null) {
                    interfaceC2251061Cwv.onShow();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("panel_status", this.a.panelStatus);
                InvitePanelConfig invitePanelConfig2 = this.a.config;
                int i3 = 0;
                if (invitePanelConfig2 != null && invitePanelConfig2.LIZJ()) {
                    RecInviteUserResp recInviteUserResp = this.a.mResp;
                    if (recInviteUserResp != null && (userList2 = recInviteUserResp.getUserList()) != null) {
                        i = 0;
                        i2 = 0;
                        for (C2251091Cwy c2251091Cwy : userList2) {
                            Integer numLJIIIZ = c2251091Cwy.LJIIIZ();
                            if (numLJIIIZ != null && numLJIIIZ.intValue() == 1) {
                                i3++;
                            }
                            if (c2251091Cwy.LIZLLL() == 2) {
                                i++;
                            }
                            Integer numLJI = c2251091Cwy.LJI();
                            if (numLJI != null && numLJI.intValue() == 1) {
                                i2++;
                            }
                        }
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    RecInviteUserResp recInviteUserResp2 = this.a.mResp;
                    if (recInviteUserResp2 != null && (userList = recInviteUserResp2.getUserList()) != null) {
                        numValueOf = Integer.valueOf(userList.size());
                    } else {
                        numValueOf = null;
                    }
                    linkedHashMap.put("show_user_cnt", String.valueOf(numValueOf));
                    linkedHashMap.put("online_user_cnt", String.valueOf(i3));
                    linkedHashMap.put("mutual_user_cnt", String.valueOf(i));
                    linkedHashMap.put("together_user_cnt", String.valueOf(i2));
                }
                InvitePanelConfig invitePanelConfig3 = this.a.config;
                if (invitePanelConfig3 != null && (interfaceC20521715Bs = invitePanelConfig3.LJIIZILJ) != null) {
                    interfaceC20521715Bs.onShow(linkedHashMap);
                }
            }
        });
    }

    public final void initInviteData() {
        ViewGroup viewGroup = this.vLastLink;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.vInviteContainer;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        initList();
    }

    private final void checkFetchLastLinkData() {
        long acquaintanceStatus;
        Room room;
        Disposable disposable = this.getLastLinkDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        C14BS c14bs = C14BS.LIZIZ;
        InvitePanelConfig invitePanelConfig = this.config;
        if (invitePanelConfig != null && (room = invitePanelConfig.LJIIIIZZ) != null) {
            acquaintanceStatus = room.getAcquaintanceStatus();
        } else {
            acquaintanceStatus = 0;
        }
        this.getLastLinkDisposable = c14bs.LJIIIZ(acquaintanceStatus, new ALambdaS932S0100000_48(this, 248), new ALambdaS879S0100000_48(this, 330));
    }

    private final void initList() throws JSONException {
        RecyclerView recyclerView = this.rvRoomMember;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            C2250951Cwk c2250951Cwk = new C2250951Cwk(handleList(this.recommendFriendList));
            this.rvAdapter = c2250951Cwk;
            c2250951Cwk.b = this.config;
            c2250951Cwk.c = this;
            c2250951Cwk.d = new ALambdaS879S0100000_48(this, 331);
            measureItems(this.rvAdapter, 60, 20, 30);
            recyclerView.setAdapter(this.rvAdapter);
            tryShowEmptyLayout();
            report();
        }
    }

    private final void initView() {
        TextView textView;
        this.txtPanelTitle = (TextView) findViewById(R.id._3n__res_0x7f0ac099);
        this.rvRoomMember = (RecyclerView) findViewById(R.id.we5);
        this.emptyViewContainer = (ViewGroup) findViewById(R.id.hm7);
        this.vInviteContainer = (ViewGroup) findViewById(R.id.l68);
        this.vLastLink = (ViewGroup) findViewById(R.id.e_p_res_0x7f0a262e);
        InvitePanelConfig invitePanelConfig = this.config;
        if (invitePanelConfig != null && !TextUtils.isEmpty(invitePanelConfig.LIZLLL) && (textView = this.txtPanelTitle) != null) {
            textView.setText(invitePanelConfig.LIZLLL);
        }
    }

    public final void refreshList() {
        Disposable disposable = this.calDiffDis;
        if (disposable != null) {
            disposable.dispose();
        }
        List<C2250971Cwm> listHandleList = handleList(this.recommendFriendList);
        this.calDiffDis = Observable.just(listHandleList).map(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(this, 252), 16)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, (FamiliarInviteDialog) listHandleList, (List<C2250971Cwm>) 66), 41), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(423), 41));
    }

    public final void tryShowEmptyLayout() {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewFindViewWithTag;
        List<C2250971Cwm> list;
        ViewGroup viewGroup = this.emptyViewContainer;
        if (viewGroup != null) {
            C2250951Cwk c2250951Cwk = this.rvAdapter;
            if (c2250951Cwk != null && (list = c2250951Cwk.a) != null && ((ArrayList) list).size() > 0) {
                i = 8;
            } else {
                i = 0;
            }
            viewGroup.setVisibility(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            InvitePanelConfig invitePanelConfig = this.config;
            if (invitePanelConfig != null && Intrinsics.areEqual(invitePanelConfig.LJIIIZ, Boolean.TRUE)) {
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1072, viewGroup, false);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewFindViewWithTag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.findViewWithTag("familiarInviteShareBtn")) != null) {
                    C2000007lj.LIZ(viewFindViewWithTag);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewWithTag, new ACListenerS76S0100000_39(this, 20));
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1071, viewGroup, false);
            }
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    }

    private final void getOnLineFriends() {
        int i;
        Integer num;
        if (!this.isRequestOnGoing && this.hasMore) {
            InvitePanelConfig invitePanelConfig = this.config;
            int iIntValue = 0;
            if (invitePanelConfig != null && invitePanelConfig.LIZJ()) {
                i = 1;
            } else {
                i = 0;
            }
            this.isRequestOnGoing = true;
            Disposable disposable = this.getRecommendFriendsDis;
            if (disposable != null) {
                disposable.dispose();
            }
            FamiliarInviteApi familiarInviteApi = C1295650jiC.LIZ;
            int i2 = this.cursor;
            int i3 = this.pageSize;
            InvitePanelConfig invitePanelConfig2 = this.config;
            if (invitePanelConfig2 != null && (num = invitePanelConfig2.LJFF) != null) {
                iIntValue = num.intValue();
            }
            this.getRecommendFriendsDis = C1295650jiC.LIZ.getRecommendInviteFriends(i2, i3, iIntValue, i).onErrorReturn(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(85), 16)).map(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(this, 249), 16)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 250), 41), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 251), 41));
        }
    }

    private final void report() throws JSONException {
        Integer numValueOf;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        List<C2250971Cwm> list;
        int i;
        InvitePanelConfig invitePanelConfig = this.config;
        if (invitePanelConfig == null) {
            return;
        }
        FamiliarInviteReportParam familiarInviteReportParam = new FamiliarInviteReportParam(invitePanelConfig);
        C2250951Cwk c2250951Cwk = this.rvAdapter;
        if (c2250951Cwk != null && (list = c2250951Cwk.a) != null) {
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator<C2250971Cwm> it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (it.next().LIZ != null && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            InvitePanelConfig invitePanelConfig2 = this.config;
            jSONObject.put("mutual", numValueOf);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.di.fam35", "r", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        Intrinsics.checkNotNullParameter(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "<set-?>");
        familiarInviteReportParam.LJIILLIIL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) familiarInviteReportParam.LIZ());
        eventMapBuilderNewBuilder.appendParam("enter_from", familiarInviteReportParam.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("live_type", familiarInviteReportParam.LJ);
        eventMapBuilderNewBuilder.appendParam("anchor_id", familiarInviteReportParam.LIZJ);
        eventMapBuilderNewBuilder.appendParam("room_id", familiarInviteReportParam.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("function_type", familiarInviteReportParam.LJFF);
        eventMapBuilderNewBuilder.appendParam("action_type", familiarInviteReportParam.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", familiarInviteReportParam.LJII);
        eventMapBuilderNewBuilder.appendParam("enter_method", familiarInviteReportParam.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("request_id", familiarInviteReportParam.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("log_pb", familiarInviteReportParam.LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("video_id", familiarInviteReportParam.LJIIL);
        eventMapBuilderNewBuilder.appendParam("show_num", familiarInviteReportParam.LJIILLIIL);
        eventMapBuilderNewBuilder.appendParam("user_type", familiarInviteReportParam.LJIIZILJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_anchor_connection_invite_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "onInvitePanelShow", "(Lcom/ss/android/ugc/aweme/invite/model/FamiliarInviteReportParam;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.invite.dialog.BaseInviteDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        init();
        checkFetchLastLinkData();
    }

    @Override // X.InterfaceC2250921Cwh
    public boolean canReport(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !CollectionsKt___CollectionsKt.contains(this.reportedUIdSet, str);
    }

    @Override // X.InterfaceC2250921Cwh
    public void notifyReported(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Set<String> set = this.reportedUIdSet;
        if (str == null) {
            str = "";
        }
        set.add(str);
    }

    private final String getUserType(String str) {
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.equals(str, curUserId)) {
            return "anchor";
        }
        return "guest";
    }

    private final void changeHeightOfRv(int i) {
        RecyclerView recyclerView;
        ViewGroup.LayoutParams layoutParams;
        int bottomPaddingDefault;
        int iIntValue;
        int iIntValue2;
        Map<Integer, Integer> map = this.itemHeightMap;
        int iIntValue3 = 0;
        if (map == null || map.isEmpty() || (recyclerView = this.rvRoomMember) == null || (layoutParams = recyclerView.getLayoutParams()) == null || this.lastCountOfRecFriends == i) {
            return;
        }
        this.lastCountOfRecFriends = i;
        if (i > 0) {
            Integer num = this.itemHeightMap.get(60);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num2 = this.itemHeightMap.get(20);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            bottomPaddingDefault = iIntValue + iIntValue2;
        } else {
            bottomPaddingDefault = getBottomPaddingDefault();
        }
        int iMin = Math.min(3, i);
        Integer num3 = this.itemHeightMap.get(30);
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        }
        int i2 = bottomPaddingDefault + (iMin * iIntValue3);
        if (i2 == layoutParams.height) {
            return;
        }
        layoutParams.height = i2;
        RecyclerView recyclerView2 = this.rvRoomMember;
        if (recyclerView2 != null) {
            recyclerView2.requestLayout();
        }
    }

    private final String getPrivacy(Long l) {
        long value = AcquaintanceStatus.Friends.getValue();
        if (l != null && l.longValue() == value) {
            return "friends";
        }
        long value2 = AcquaintanceStatus.Private.getValue();
        if (l != null && l.longValue() == value2) {
            return "private";
        }
        long value3 = AcquaintanceStatus.Couples.getValue();
        if (l == null || l.longValue() != value3) {
            long value4 = AcquaintanceStatus.Bosom.getValue();
            if (l != null && l.longValue() == value4) {
                return "double";
            }
            return "";
        }
        return "double";
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<X.C2250971Cwm> handleList(java.util.List<X.C2250971Cwm> r8) {
        /*
            r7 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = r7.config
            r6 = 1
            if (r0 == 0) goto L5b
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L5b
            long r3 = r0.getAcquaintanceStatus()
            com.bytedance.android.livesdkapi.depend.model.live.AcquaintanceStatus r0 = com.bytedance.android.livesdkapi.depend.model.live.AcquaintanceStatus.Couples
            long r1 = r0.getValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L5b
        L1c:
            if (r8 == 0) goto L56
            boolean r0 = r8.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r6) goto L46
            X.1Cwm r1 = new X.1Cwm
            r1.<init>()
            r0 = 80
            r1.LIZIZ = r0
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = r7.config
            if (r0 == 0) goto L54
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L54
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
        L3b:
            X.1Cwy r0 = X.C2251101Cwz.LIZIZ(r0)
            r1.LIZ = r0
            r5.add(r1)
        L44:
            if (r8 == 0) goto L56
        L46:
            r5.addAll(r8)
            X.1Cwm r0 = r7.getItemTitle()
            int r0 = r5.indexOf(r0)
            r7.indexOfItemTitle = r0
            return r5
        L54:
            r0 = 0
            goto L3b
        L56:
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
            goto L46
        L5b:
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = r7.config
            if (r0 == 0) goto L44
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L44
            long r3 = r0.getAcquaintanceStatus()
            com.bytedance.android.livesdkapi.depend.model.live.AcquaintanceStatus r0 = com.bytedance.android.livesdkapi.depend.model.live.AcquaintanceStatus.Bosom
            long r1 = r0.getValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L44
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog.handleList(java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C2250971Cwm> convertResp(com.ss.android.ugc.aweme.invite.model.RecInviteUserResp r6) {
        /*
            r5 = this;
            java.lang.Integer r0 = r6.getCursor()
            r2 = 0
            if (r0 == 0) goto L62
            int r0 = r0.intValue()
        Lb:
            r5.cursor = r0
            java.lang.Boolean r0 = r6.getHasMore()
            if (r0 == 0) goto L60
            boolean r0 = r0.booleanValue()
        L17:
            r5.hasMore = r0
            if (r0 != 0) goto L29
            java.util.List r0 = r6.getUserList()
            if (r0 == 0) goto L5e
            int r1 = r0.size()
        L25:
            int r0 = r5.maxCount
            if (r1 <= r0) goto L2a
        L29:
            r2 = 1
        L2a:
            r5.showMoreItem = r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List r0 = r6.getUserList()
            if (r0 == 0) goto L64
            java.util.Iterator r3 = r0.iterator()
        L3b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r2 = r3.next()
            X.1Cwy r2 = (X.C2251091Cwy) r2
            int r1 = r4.size()
            int r0 = r5.maxCount
            if (r1 >= r0) goto L3b
            X.1Cwm r1 = new X.1Cwm
            r1.<init>()
            r1.LIZ = r2
            r0 = 30
            r1.LIZIZ = r0
            r4.add(r1)
            goto L3b
        L5e:
            r1 = 0
            goto L25
        L60:
            r0 = 1
            goto L17
        L62:
            r0 = 0
            goto Lb
        L64:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog.convertResp(com.ss.android.ugc.aweme.invite.model.RecInviteUserResp):java.util.List");
    }

    public final void refreshAfterInvite(C2250901Cwf user) {
        List<C2250971Cwm> list;
        String strLJIILIIL;
        List<C2250971Cwm> list2;
        C2250971Cwm c2250971Cwm;
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(user, "user");
        C2250951Cwk c2250951Cwk = this.rvAdapter;
        if (c2250951Cwk != null && (list = c2250951Cwk.a) != null) {
            Iterator it = ((ArrayList) list).iterator();
            int i = 0;
            while (it.hasNext()) {
                C2250971Cwm c2250971Cwm2 = (C2250971Cwm) it.next();
                String str = user.LIZ;
                C2251091Cwy c2251091Cwy = c2250971Cwm2.LIZ;
                if (c2251091Cwy != null) {
                    strLJIILIIL = c2251091Cwy.LJIILIIL();
                } else {
                    strLJIILIIL = null;
                }
                if (TextUtils.equals(str, strLJIILIIL)) {
                    if (i >= 0 && user.LJ != null) {
                        C2250951Cwk c2250951Cwk2 = this.rvAdapter;
                        if (c2250951Cwk2 != null && (list2 = c2250951Cwk2.a) != null && (c2250971Cwm = (C2250971Cwm) ((ArrayList) list2).get(i)) != null) {
                            C2250941Cwj c2250941Cwj = user.LJ;
                            if (c2250941Cwj != null && (bool = c2250941Cwj.LIZ) != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = c2250971Cwm.LIZJ;
                            }
                            c2250971Cwm.LIZJ = zBooleanValue;
                        }
                        C2250951Cwk c2250951Cwk3 = this.rvAdapter;
                        if (c2250951Cwk3 != null) {
                            c2250951Cwk3.notifyItemChanged(i, user.LJ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    public final void assembleData(List<C2250971Cwm> list) {
        String strLJIILJJIL;
        List<C2250971Cwm> list2 = this.recommendFriendList;
        list2.remove(getItemNoMore());
        list2.remove(getItemMore());
        list2.remove(getItemShare());
        list2.addAll(list);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            C2251091Cwy c2251091Cwy = ((C2250971Cwm) obj).LIZ;
            if (c2251091Cwy != null) {
                strLJIILJJIL = c2251091Cwy.LJIILJJIL();
            } else {
                strLJIILJJIL = null;
            }
            if (hashSet.add(strLJIILJJIL)) {
                arrayList.add(obj);
            }
        }
        InvitePanelConfig invitePanelConfig = this.config;
        if (invitePanelConfig != null && !invitePanelConfig.LIZJ() && list2.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list2, new AComparatorS97S0000000_48(2));
        }
        InvitePanelConfig invitePanelConfig2 = this.config;
        if (invitePanelConfig2 != null && Intrinsics.areEqual(invitePanelConfig2.LJIIIZ, Boolean.TRUE) && list2.size() > 0) {
            list2.add(0, getItemShare());
        }
        if (list2.size() > 0) {
            InvitePanelConfig invitePanelConfig3 = this.config;
            if (invitePanelConfig3 != null && invitePanelConfig3.LIZJ()) {
                list2.add(getItemMore());
            } else if (this.showMoreItem) {
                list2.add(getItemMore());
            } else {
                list2.add(getItemNoMore());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendIMMsg(X.C2251091Cwy r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L8
            java.lang.String r4 = r6.LJIILIIL()
            if (r4 != 0) goto La
        L8:
            java.lang.String r4 = ""
        La:
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = r5.config
            r1 = 0
            if (r0 == 0) goto L7c
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LJIIIIZZ
        L11:
            X.15oe r3 = com.bytedance.android.livehostapi.business.depend.share.ShareParams.buildUponRoom(r0)
            java.lang.String r0 = "buildUponRoom(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = r5.config
            if (r0 == 0) goto L26
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L26
            java.lang.String r1 = r0.getAnchorShareText()
        L26:
            r3.LJIIZILJ = r1
            r0 = 0
            r3.LJJIJIL = r0
            com.bytedance.android.livehostapi.business.depend.share.ShareScene r0 = com.bytedance.android.livehostapi.business.depend.share.ShareScene.LIVE
            r3.LJJIJL = r0
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = r5.config
            if (r0 == 0) goto L7a
            java.util.HashMap r1 = r0.LIZIZ()
            if (r1 == 0) goto L7a
            java.lang.String r0 = "function_type"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L7a
            int r1 = r2.hashCode()
            r0 = 106541(0x1a02d, float:1.49296E-40)
            if (r1 == r0) goto L6f
            r0 = 108270587(0x67413fb, float:4.590598E-35)
            if (r1 != r0) goto L7a
            java.lang.String r0 = "radio"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7a
            r2 = 2102(0x836, float:2.946E-42)
        L5b:
            android.os.Bundle r1 = r3.LIZIZ()
            java.lang.String r0 = "aweType"
            r1.putInt(r0, r2)
            com.bytedance.android.livehostapi.business.depend.share.ShareParams r3 = r3.LIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L7e
            return
        L6f:
            java.lang.String r0 = "ktv"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7a
            r2 = 2101(0x835, float:2.944E-42)
            goto L5b
        L7a:
            r2 = -1
            goto L5b
        L7c:
            r0 = r1
            goto L11
        L7e:
            com.ss.android.ugc.aweme.im.service.model.IMUser r4 = X.C2251101Cwz.LIZLLL(r6)
            com.ss.android.ugc.aweme.share.service.IShareUtilService r2 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage r3 = r2.parseLive(r3, r1)
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalShareService r2 = r0.getShareService()
            android.content.Context r1 = r5.getContext()
            X.038U<T> r0 = new com.ss.android.ugc.aweme.im.service.callbacks.Callback() { // from class: X.038U
                static {
                    /*
                        X.038U r0 = new X.038U
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.038U<T>) X.038U.LIZ X.038U
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C038U.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C038U.<init>():void");
                }

                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final /* bridge */ /* synthetic */ void run(java.lang.Object r1) {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C038U.run(java.lang.Object):void");
                }
            }
            r2.LJJIJ(r1, r4, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog.sendIMMsg(X.1Cwy):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logSendInvite(X.C2251091Cwy r8) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog.logSendInvite(X.1Cwy):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tryShowLastLink(X.C2251051Cwu r18) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog.tryShowLastLink(X.1Cwu):void");
    }

    public final void sendInvitation(long j, C2251091Cwy c2251091Cwy) {
        sendPush(c2251091Cwy, Long.valueOf(j));
    }

    private final void measureItems(C2250951Cwk c2250951Cwk, int... iArr) {
        View view;
        int i;
        int screenWidth = UIUtils.getScreenWidth(getContext());
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(screenWidth, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(screenWidth, 0);
        for (int i2 : iArr) {
            if (c2250951Cwk != null) {
                RecyclerView recyclerView = this.rvRoomMember;
                Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type android.view.ViewGroup");
                AbstractC2250891Cwe abstractC2250891CweCreateViewHolder = c2250951Cwk.createViewHolder(recyclerView, i2);
                if (abstractC2250891CweCreateViewHolder != null && (view = abstractC2250891CweCreateViewHolder.itemView) != null) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    ViewGroup.LayoutParams layoutParams = abstractC2250891CweCreateViewHolder.itemView.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        i = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    } else {
                        i = 0;
                    }
                    this.itemHeightMap.put(Integer.valueOf(i2), Integer.valueOf(abstractC2250891CweCreateViewHolder.itemView.getMeasuredHeight() + i));
                }
            }
        }
    }

    private final void sendPush(C2251091Cwy c2251091Cwy, Long l) {
        String strLJIIL;
        if (c2251091Cwy == null || (strLJIIL = c2251091Cwy.LJIIL()) == null) {
            strLJIIL = "";
        }
        if (!TextUtils.isEmpty(strLJIIL) && l != null) {
            Disposable disposable = this.inviteDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            FamiliarInviteApi familiarInviteApi = C1295650jiC.LIZ;
            this.inviteDisposable = C1295650jiC.LIZ.inviteFriend(l.longValue(), strLJIIL).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, c2251091Cwy, 67), 41), new AConsumerS135S0100000_48((Function1) new ALambdaS886S0100000_2(this, 274), 41));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarInviteDialog(Context context, InvitePanelConfig config, RecInviteUserResp recInviteUserResp) {
        int i;
        String str;
        List<C2251091Cwy> userList;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.recommendFriendList = new ArrayList();
        this.indexOfItemTitle = -1;
        this.itemTitle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 335));
        this.itemNoMore$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 333));
        this.itemMore$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 332));
        this.itemShare$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 334));
        this.hasMore = true;
        if (config.LIZJ()) {
            i = 150;
        } else {
            i = 20;
        }
        this.maxCount = i;
        this.panelStatus = "";
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.friendShowedInPanel = linkedHashSet;
        this.config = config;
        config.LJIJJLI = linkedHashSet;
        this.mResp = recInviteUserResp;
        if (recInviteUserResp != null && (userList = recInviteUserResp.getUserList()) != null && userList.size() > 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        this.panelStatus = str;
        if (recInviteUserResp != null) {
            assembleData(convertResp(recInviteUserResp));
        }
        this.pageSize = 100;
        this.itemHeightMap = new LinkedHashMap();
        this.bottomPaddingDefault$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 338));
        this.reportedUIdSet = new LinkedHashSet();
    }
}
