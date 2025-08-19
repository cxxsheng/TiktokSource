package com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel;

import X.C0XNL;
import X.C1373505Ja;
import X.C1748520vUd;
import X.C1749990vX0;
import X.C1843280xxT;
import X.C1844500xzR;
import X.C1844510xzS;
import X.C1855070yGU;
import X.C2010807nT;
import X.C396400FZj;
import X.C397360FbH;
import X.C559630LqQ;
import X.InterfaceC1844340xzB;
import Y.AActionS596S0100000_36;
import Y.ACListenerS35S0300000_36;
import Y.AConsumerS123S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.incentive_chat.api.model.InviteType;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS34S0000100_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class IncentiveListViewHolder extends SearchShareMemberListViewHolder {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f10635t = 0;
    public final int q;
    public final int r;
    public final C1843280xxT s;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
    public final SearchShareListViewModel l2() {
        return this.s;
    }

    public final String p2() {
        EnterRelationParams enterRelationParams;
        Bundle bundle;
        C1843280xxT c1843280xxT = this.s;
        if (c1843280xxT != null && (enterRelationParams = c1843280xxT.r) != null && (bundle = enterRelationParams.H0) != null) {
            return bundle.getString("enter_from_first");
        }
        return null;
    }

    public final String q2() {
        EnterRelationParams enterRelationParams;
        Bundle bundle;
        C1843280xxT c1843280xxT = this.s;
        if (c1843280xxT != null && (enterRelationParams = c1843280xxT.r) != null && (bundle = enterRelationParams.H0) != null) {
            return bundle.getString("enter_from_second");
        }
        return null;
    }

    public final void o2(IMUser iMUser) {
        ThreadExtensionKt.LIZ(new ALambdaS561S0200000_36(this, iMUser, 88));
    }

    public final void r2(Context context, String str) {
        if (str.length() == 0) {
            return;
        }
        C2010807nT.LIZ(new ALambdaS212S1100000_36(context, str, 24));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveListViewHolder(LifecycleOwner owner, ViewGroup parent) {
        C1843280xxT c1843280xxT;
        super(owner, parent, false, R.layout.__res_0x7f0d1a24);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.q = R.color.TextReverse;
        this.r = R.drawable.im_incentive_search_click_btn_bg_light;
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            this.q = R.color.ConstTextInverse;
            this.r = R.drawable.im_incentive_search_click_btn_bg_dark;
        } else {
            this.q = R.color.TextReverse;
            this.r = R.drawable.im_incentive_search_click_btn_bg_light;
        }
        try {
            c1843280xxT = (C1843280xxT) C396400FZj.LIZ(C1843280xxT.class, owner);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.inc30", "<i", "java/lang/Exception", ProfileManager.VERSION);
            c1843280xxT = null;
        }
        this.s = c1843280xxT;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
    public final void j2(IMContact item, List sharedList) {
        List listEmptyList;
        List listEmptyList2;
        HashMap<String, Integer> map;
        Integer num;
        Intrinsics.checkNotNullParameter(sharedList, "sharedList");
        Intrinsics.checkNotNullParameter(item, "item");
        C1843280xxT c1843280xxT = this.s;
        if (c1843280xxT == null || (listEmptyList = c1843280xxT.f3815O) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C1843280xxT c1843280xxT2 = this.s;
        if (c1843280xxT2 == null || (listEmptyList2 = c1843280xxT2.P) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        final String strLIZLLL = C1748520vUd.LIZLLL(item);
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        final IMUser iMUserLIZJ = C397360FbH.LIZJ(item, "SearchShareMemberListViewHolder-bind");
        final String uid = iMUserLIZJ.getUid();
        if (uid == null) {
            uid = "0";
        }
        final String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (listEmptyList.contains(strLIZLLL)) {
            objectRef.element = "inviting";
            DmtTextView dmtTextView = this.h;
            if (dmtTextView != null) {
                dmtTextView.setEnabled(true);
            }
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(C1855070yGU.LIZIZ.LJFF().LJJIFFI(1));
            }
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), this.q));
            }
            DmtTextView dmtTextView4 = this.h;
            if (dmtTextView4 != null) {
                dmtTextView4.setBackgroundResource(this.r);
            }
            DmtTextView dmtTextView5 = this.h;
            if (dmtTextView5 != null) {
                dmtTextView5.setContentDescription(C1855070yGU.LIZIZ.LJFF().LJJIFFI(1));
            }
            DmtTextView dmtTextView6 = this.h;
            if (dmtTextView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS35S0300000_36(this, iMUserLIZJ, objectRef, 1));
                return;
            }
            return;
        }
        if (listEmptyList2.contains(strLIZLLL)) {
            objectRef.element = "establish";
            DmtTextView dmtTextView7 = this.h;
            if (dmtTextView7 != null) {
                dmtTextView7.setEnabled(true);
            }
            DmtTextView dmtTextView8 = this.h;
            if (dmtTextView8 != null) {
                dmtTextView8.setText(C1855070yGU.LIZIZ.LJFF().LJJIFFI(2));
            }
            DmtTextView dmtTextView9 = this.h;
            if (dmtTextView9 != null) {
                dmtTextView9.setContentDescription(C1855070yGU.LIZIZ.LJFF().LJJIFFI(2));
            }
            DmtTextView dmtTextView10 = this.h;
            if (dmtTextView10 != null) {
                dmtTextView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView10.getContext(), this.q));
            }
            DmtTextView dmtTextView11 = this.h;
            if (dmtTextView11 != null) {
                dmtTextView11.setBackgroundResource(this.r);
            }
            DmtTextView dmtTextView12 = this.h;
            if (dmtTextView12 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView12, new ACListenerS35S0300000_36(this, iMUserLIZJ, objectRef, 2));
            return;
        }
        if (sharedList.contains(item)) {
            C1843280xxT c1843280xxT3 = this.s;
            if (c1843280xxT3 == null || (map = c1843280xxT3.S) == null || (num = map.get(uid)) == null) {
                return;
            }
            if (num.intValue() == 1) {
                objectRef.element = "inviting";
                DmtTextView dmtTextView13 = this.h;
                if (dmtTextView13 != null) {
                    dmtTextView13.setEnabled(true);
                }
                DmtTextView dmtTextView14 = this.h;
                if (dmtTextView14 != null) {
                    dmtTextView14.setText(C1855070yGU.LIZIZ.LJFF().LJJIFFI(1));
                }
                DmtTextView dmtTextView15 = this.h;
                if (dmtTextView15 != null) {
                    dmtTextView15.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView15.getContext(), this.q));
                }
                DmtTextView dmtTextView16 = this.h;
                if (dmtTextView16 != null) {
                    dmtTextView16.setBackgroundResource(this.r);
                }
                DmtTextView dmtTextView17 = this.h;
                if (dmtTextView17 != null) {
                    dmtTextView17.setContentDescription(C1855070yGU.LIZIZ.LJFF().LJJIFFI(1));
                }
                DmtTextView dmtTextView18 = this.h;
                if (dmtTextView18 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView18, new ACListenerS35S0300000_36(this, iMUserLIZJ, objectRef, 3));
                return;
            }
            if (num.intValue() == 2) {
                objectRef.element = "be_invited";
                DmtTextView dmtTextView19 = this.h;
                if (dmtTextView19 != null) {
                    dmtTextView19.setEnabled(true);
                }
                DmtTextView dmtTextView20 = this.h;
                if (dmtTextView20 != null) {
                    dmtTextView20.setText(C1855070yGU.LIZIZ.LJFF().LJJIFFI(1));
                }
                DmtTextView dmtTextView21 = this.h;
                if (dmtTextView21 != null) {
                    dmtTextView21.setContentDescription(C1855070yGU.LIZIZ.LJFF().LJJIFFI(1));
                }
                DmtTextView dmtTextView22 = this.h;
                if (dmtTextView22 != null) {
                    dmtTextView22.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView22.getContext(), this.q));
                }
                DmtTextView dmtTextView23 = this.h;
                if (dmtTextView23 != null) {
                    dmtTextView23.setBackgroundResource(this.r);
                }
                DmtTextView dmtTextView24 = this.h;
                if (dmtTextView24 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView24, new ACListenerS35S0300000_36(this, iMUserLIZJ, objectRef, 4));
                return;
            }
            if (num.intValue() != 3) {
                return;
            }
            objectRef.element = "establish";
            DmtTextView dmtTextView25 = this.h;
            if (dmtTextView25 != null) {
                dmtTextView25.setEnabled(true);
            }
            DmtTextView dmtTextView26 = this.h;
            if (dmtTextView26 != null) {
                dmtTextView26.setText(C1855070yGU.LIZIZ.LJFF().LJJIFFI(2));
            }
            DmtTextView dmtTextView27 = this.h;
            if (dmtTextView27 != null) {
                dmtTextView27.setContentDescription(C1855070yGU.LIZIZ.LJFF().LJJIFFI(2));
            }
            DmtTextView dmtTextView28 = this.h;
            if (dmtTextView28 != null) {
                dmtTextView28.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView28.getContext(), this.q));
            }
            DmtTextView dmtTextView29 = this.h;
            if (dmtTextView29 != null) {
                dmtTextView29.setBackgroundResource(this.r);
            }
            DmtTextView dmtTextView30 = this.h;
            if (dmtTextView30 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView30, new ACListenerS35S0300000_36(this, iMUserLIZJ, objectRef, 5));
            return;
        }
        objectRef.element = "invite";
        DmtTextView dmtTextView31 = this.h;
        if (dmtTextView31 != null) {
            dmtTextView31.setEnabled(true);
        }
        DmtTextView dmtTextView32 = this.h;
        if (dmtTextView32 != null) {
            dmtTextView32.setText(C1855070yGU.LIZIZ.LJFF().LJJIFFI(0));
        }
        DmtTextView dmtTextView33 = this.h;
        if (dmtTextView33 != null) {
            dmtTextView33.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView33.getContext(), R.color.ConstTextInverse));
        }
        DmtTextView dmtTextView34 = this.h;
        if (dmtTextView34 != null) {
            dmtTextView34.setBackgroundResource(R.drawable.im_search_share_btn_bg);
        }
        DmtTextView dmtTextView35 = this.h;
        if (dmtTextView35 != null) {
            dmtTextView35.setContentDescription(C1855070yGU.LIZIZ.LJFF().LJJIFFI(0));
        }
        DmtTextView dmtTextView36 = this.h;
        if (dmtTextView36 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView36, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveListViewHolder$bindShareBtn$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, IncentiveListViewHolder$bindShareBtn$6.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(IncentiveListViewHolder$bindShareBtn$6 incentiveListViewHolder$bindShareBtn$6, final View view) {
                String simpleName;
                boolean z;
                String str;
                Serializable serializable;
                PitayaTaskInfo pitayaTaskInfo;
                Observable observableObserveOn;
                Observable observableSubscribeOn;
                Observable observableDoFinally;
                EnterRelationParams enterRelationParams;
                Bundle bundle;
                incentiveListViewHolder$bindShareBtn$6.getClass();
                if (!C1373505Ja.LIZIZ(view, 500L)) {
                    try {
                        if (iMUserLIZJ != null) {
                            C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                            InterfaceC1844340xzB interfaceC1844340xzBLJFF = c1855070yGU.LJFF();
                            Integer numValueOf = Integer.valueOf(this.getAdapterPosition());
                            String str2 = objectRef.element;
                            String uid2 = iMUserLIZJ.getUid();
                            if (uid2 == null) {
                                uid2 = "";
                            }
                            interfaceC1844340xzBLJFF.LJIIZILJ("friend_bread", str2, uid2, true, this.p2(), this.q2(), null, numValueOf);
                            if (!NetworkUtils.isNetworkAvailable(PlatformAbility.LIZIZ.getApplication().getApplicationContext())) {
                                IncentiveListViewHolder incentiveListViewHolder = this;
                                Context context = incentiveListViewHolder.h.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                incentiveListViewHolder.r2(context, "当前无网络，请稍后重试");
                            } else {
                                final long jCurrentTimeMillis = System.currentTimeMillis();
                                this.h.setClickable(false);
                                C1843280xxT c1843280xxT4 = this.s;
                                if (c1843280xxT4 != null) {
                                    str = c1843280xxT4.D;
                                } else {
                                    str = null;
                                }
                                String strLIZLLL2 = C1749990vX0.LIZLLL(str);
                                if (strLIZLLL2 == null) {
                                    strLIZLLL2 = "invite_panel";
                                }
                                C1843280xxT c1843280xxT5 = this.s;
                                if (c1843280xxT5 == null || (enterRelationParams = c1843280xxT5.r) == null || (bundle = enterRelationParams.H0) == null) {
                                    serializable = null;
                                } else {
                                    serializable = bundle.getSerializable("im_incentive_task_info");
                                }
                                if (serializable instanceof PitayaTaskInfo) {
                                    pitayaTaskInfo = (PitayaTaskInfo) serializable;
                                } else {
                                    pitayaTaskInfo = null;
                                }
                                Observable observableLJIILIIL = c1855070yGU.LJFF().LJIILIIL(curUserId, uid, InviteType.ON_SITE_INVITED.getValue(), strLIZLLL2, this.p2(), this.q2(), pitayaTaskInfo);
                                if (observableLJIILIIL != null && (observableObserveOn = observableLJIILIIL.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null && (observableDoFinally = observableSubscribeOn.doFinally(new AActionS596S0100000_36(this, 2))) != null) {
                                    final IncentiveListViewHolder incentiveListViewHolder2 = this;
                                    final String str3 = uid;
                                    final IMUser iMUser = iMUserLIZJ;
                                    final String str4 = curUserId;
                                    final String str5 = strLIZLLL;
                                    z = false;
                                    try {
                                        observableDoFinally.subscribe(new AConsumerS123S0100000_36((Function1) new Function1<C1844510xzS<C1844500xzR>, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveListViewHolder$bindShareBtn$6$disposable$2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX WARN: Removed duplicated region for block: B:42:0x00c4 A[PHI: r1
                                              0x00c4: PHI (r1v19 java.lang.String) = (r1v12 java.lang.String), (r1v20 java.lang.String) binds: [B:41:0x00c2, B:39:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
                                            @Override // kotlin.jvm.functions.Function1
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                                To view partially-correct add '--show-bad-code' argument
                                            */
                                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1844510xzS<X.C1844500xzR> r14) {
                                                /*
                                                    Method dump skipped, instructions count: 561
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveListViewHolder$bindShareBtn$6$disposable$2.invoke(java.lang.Object):java.lang.Object");
                                            }
                                        }, 24), new AConsumerS123S0100000_36((Function1) new ALambdaS34S0000100_36(jCurrentTimeMillis, 6), 24));
                                    } catch (Exception e) {
                                        e = e;
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveListViewHolder$bindShareBtn$6", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveListViewHolder$bindShareBtn$6__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                        C559630LqQ.LJI(e, z, z, 14);
                                        int i = IncentiveListViewHolder.f10635t;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("shareBtn onclick error, error=");
                                        sb.append(e.getMessage());
                                        IMLog.i("IncentiveListViewHolder", StringBuilderCache.release(sb));
                                        if (!ReplayContext.LJFF.LIZIZ) {
                                        } else {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = false;
                    }
                }
                try {
                    if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(incentiveListViewHolder$bindShareBtn$6.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveListViewHolder$bindShareBtn$6", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveListViewHolder$bindShareBtn$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
