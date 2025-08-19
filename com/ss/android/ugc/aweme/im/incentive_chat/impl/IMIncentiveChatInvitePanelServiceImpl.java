package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C08ZX;
import X.C0KA0;
import X.C0LKR;
import X.C0UTC;
import X.C1737530vCu;
import X.C1740710vI2;
import X.C1754620veT;
import X.C1835810xlQ;
import X.C1836420xmP;
import X.C1837460xo5;
import X.C1839570xrU;
import X.C1839600xrX;
import X.C1839610xrY;
import X.C1839890xs0;
import X.C1843280xxT;
import X.C1843550xxu;
import X.C1843660xy5;
import X.C1844350xzC;
import X.C1844390xzG;
import X.C1844460xzN;
import X.C1844500xzR;
import X.C1844510xzS;
import X.C1844720xzn;
import X.C1844750xzq;
import X.C1847250y3s;
import X.C1847420y49;
import X.C1849320y7D;
import X.C1855030yGQ;
import X.C1855070yGU;
import X.C1855180yGf;
import X.C1855640yHP;
import X.C1855750yHa;
import X.C2010807nT;
import X.C396400FZj;
import X.C501000Je3;
import X.C559630LqQ;
import X.C963190b3y;
import X.C970180bFF;
import X.CallableC1844380xzF;
import X.InterfaceC1838970xqW;
import X.InterfaceC1844340xzB;
import X.InterfaceC1866720yZH;
import X.InterfaceC396580Fa1;
import Y.AActionS596S0100000_36;
import Y.AConsumerS123S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.ImThreadSetting;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings.IncentiveChatSelectGroupPanelSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.model.InviteType;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.settings.BackFlowNoticeSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.settings.IMIncentiveInviteShowHalfChatRoomExp;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABImIncentivePanelBtnInfoSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveChatSearchShareFragment;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.adapter.IncentiveGroupSelectListAdapter;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatRequest;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.task.IncentiveTaskHelper;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.ui.IncentiveShareView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS34S0000100_36;
import kotlin.jvm.internal.ALambdaS60S0100100_36;
import kotlin.jvm.internal.ALambdaS612S0200000_36;
import kotlin.jvm.internal.ALambdaS74S0001000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class IMIncentiveChatInvitePanelServiceImpl implements InterfaceC1844340xzB {
    public static Disposable LIZIZ;
    public static Disposable LIZJ;
    public static Disposable LIZLLL;
    public static boolean LJI;
    public static volatile boolean LJII;
    public static final IMIncentiveChatInvitePanelServiceImpl LIZ = new IMIncentiveChatInvitePanelServiceImpl();
    public static final String LJ = "inspire_chat";
    public static final String LJFF = "inspire_chat";
    public static volatile boolean LJIIIIZZ = true;
    public static final HashMap<String, Integer> LJIIIZ = new HashMap<>();

    @Override // X.InterfaceC1844340xzB
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1844340xzB
    public final void LJ() {
        C1847250y3s.LJI(true);
    }

    @Override // X.InterfaceC1844340xzB
    public final IncentiveChatSearchShareFragment LJIILLIIL() {
        return new IncentiveChatSearchShareFragment();
    }

    @Override // X.InterfaceC1844340xzB
    public final List<String> LJIJI() {
        return CollectionsKt__CollectionsJVMKt.listOf("incentive_chat_group_panel_alpha_video");
    }

    @Override // X.InterfaceC1844340xzB
    public final String LJIIJJI() {
        return C1844750xzq.LIZ().LJIIL();
    }

    @Override // X.InterfaceC1844340xzB
    public final String LJIILL() {
        return C1844750xzq.LIZ().LJIILJJIL();
    }

    @Override // X.InterfaceC1844340xzB
    public final String getPanelTitle() {
        return C1844750xzq.LIZ().LJIILIIL();
    }

    @Override // X.InterfaceC1844340xzB
    public final boolean LIZJ() {
        Boolean boolLJIL = C1844750xzq.LIZ().LJIL();
        if (boolLJIL != null) {
            return boolLJIL.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1844340xzB
    public final boolean LJIJJLI() {
        Boolean boolLJJ = C1844750xzq.LIZ().LJJ();
        if (boolLJJ != null) {
            return boolLJJ.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1844340xzB
    public final int LJJIII() {
        Integer numLJIJ = C1844750xzq.LIZ().LJIJ();
        if (numLJIJ != null) {
            return numLJIJ.intValue();
        }
        return 20;
    }

    @Override // X.InterfaceC1844340xzB
    public final boolean LJJIIZI() {
        Boolean boolLJIJJLI = C1844750xzq.LIZ().LJIJJLI();
        if (boolLJIJJLI != null) {
            return boolLJIJJLI.booleanValue();
        }
        return true;
    }

    @Override // X.InterfaceC1844340xzB
    public final Integer LJFF(String str) {
        if (str == null) {
            return null;
        }
        return LJIIIZ.get(str);
    }

    @Override // X.InterfaceC1844340xzB
    public final int LJI(String str) {
        ChatRelation chatRelationLJJIJIL = C1855070yGU.LIZIZ.LJI().LJJIJIL(C1754620veT.LIZJ(str));
        if (chatRelationLJJIJIL == null) {
            return 1;
        }
        int relationStatus = chatRelationLJJIJIL.getRelationStatus();
        if (relationStatus == 1) {
            return 2;
        }
        if (relationStatus != 2) {
            return 1;
        }
        return 4;
    }

    public static int LJJIJIIJI(String str) {
        ChatRelation chatRelationLJJIJIL;
        int i;
        if (str == null || (chatRelationLJJIJIL = C1855070yGU.LIZIZ.LJI().LJJIJIL(str)) == null) {
            return 0;
        }
        if (C1855640yHP.LIZLLL(chatRelationLJJIJIL)) {
            i = 2;
        } else if (C1855640yHP.LJ(chatRelationLJJIJIL)) {
            i = 1;
        } else {
            i = 0;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJJIJLIJ(Context context) {
        C1855750yHa c1855750yHa;
        IncentiveChatSelectGroupPanelSettings incentiveChatSelectGroupPanelSettings = IncentiveChatSelectGroupPanelSettings.INSTANCE;
        boolean z = false;
        if (incentiveChatSelectGroupPanelSettings.getEnableHasNoQuotaToast() && (c1855750yHa = (C1855750yHa) C1855070yGU.LIZIZ.LJI().LJJIIZI(true).getValue()) != null && !c1855750yHa.LIZLLL(true)) {
            z = true;
            IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl = LIZ;
            String hasNoQuotaToastStr = incentiveChatSelectGroupPanelSettings.getHasNoQuotaToastStr();
            if (hasNoQuotaToastStr == null) {
                hasNoQuotaToastStr = "";
            }
            iMIncentiveChatInvitePanelServiceImpl.getClass();
            LJJIL(context, hasNoQuotaToastStr);
        }
        return z;
    }

    @Override // X.InterfaceC1844340xzB
    public final String LJII(String str) {
        ChatRelation chatRelationLJJIJIL = C1855070yGU.LIZIZ.LJI().LJJIJIL(C1754620veT.LIZJ(str));
        if (chatRelationLJJIJIL != null) {
            int relationStatus = chatRelationLJJIJIL.getRelationStatus();
            if (relationStatus != 1) {
                if (relationStatus != 2) {
                    return LIZ.LJJIFFI(0);
                }
                return LIZ.LJJIFFI(2);
            }
            return LIZ.LJJIFFI(1);
        }
        return LJJIFFI(0);
    }

    public static PitayaTaskInfo LJJIJIIJIL(Fragment fragment) {
        Object objCreateFailure;
        Serializable serializable;
        EnterRelationParams enterRelationParams;
        Bundle bundle;
        if (!IMIncentiveMangoControlSettings.LIZ.LIZLLL()) {
            return null;
        }
        try {
            objCreateFailure = (C1843280xxT) C396400FZj.LIZ(C1843280xxT.class, fragment);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.IMIncentiveChatInvitePanelServiceImpl", "gtai", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        SearchShareListViewModel searchShareListViewModel = (SearchShareListViewModel) objCreateFailure;
        if (searchShareListViewModel != null && (enterRelationParams = searchShareListViewModel.r) != null && (bundle = enterRelationParams.H0) != null) {
            serializable = bundle.getSerializable("im_incentive_task_info");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof PitayaTaskInfo)) {
            return null;
        }
        return (PitayaTaskInfo) serializable;
    }

    @Override // X.InterfaceC1844340xzB
    public final String LJJIFFI(int i) {
        String strLIZJ;
        String strLIZJ2;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZ;
        String strLIZ2;
        String[] strArr = C1844750xzq.LIZ;
        C1855180yGf c1855180yGfLJIIJ = C1855070yGU.LIZIZ.storage().LJIIJ(false);
        C1844390xzG c1844390xzGLJFF = null;
        if (c1855180yGfLJIIJ != null) {
            c1844390xzGLJFF = c1855180yGfLJIIJ.LJFF();
        }
        C1844390xzG c1844390xzGLJIIIZ = C1844750xzq.LIZ().LJIIIZ();
        if (i != 1) {
            if (i != 2) {
                if (ABImIncentivePanelBtnInfoSetting.LIZ()) {
                    if (c1844390xzGLJFF == null || (strLIZ2 = c1844390xzGLJFF.LIZ()) == null) {
                        if (c1844390xzGLJIIIZ == null || (strLIZ = c1844390xzGLJIIIZ.LIZ()) == null) {
                            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1136a6);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }
                        return strLIZ;
                    }
                    return strLIZ2;
                }
                String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1136a6);
                Intrinsics.checkNotNull(string2);
                return string2;
            }
            if (ABImIncentivePanelBtnInfoSetting.LIZ()) {
                if (c1844390xzGLJFF != null && (strLIZIZ2 = c1844390xzGLJFF.LIZIZ()) != null) {
                    return strLIZIZ2;
                }
                if (c1844390xzGLJIIIZ != null && (strLIZIZ = c1844390xzGLJIIIZ.LIZIZ()) != null) {
                    return strLIZIZ;
                }
                String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1136a7);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
            String string4 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1136a7);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        if (ABImIncentivePanelBtnInfoSetting.LIZ()) {
            if (c1844390xzGLJFF != null && (strLIZJ2 = c1844390xzGLJFF.LIZJ()) != null) {
                return strLIZJ2;
            }
            if (c1844390xzGLJIIIZ != null && (strLIZJ = c1844390xzGLJIIIZ.LIZJ()) != null) {
                return strLIZJ;
            }
            String string5 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1136a8);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        }
        String string6 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1136a8);
        Intrinsics.checkNotNull(string6);
        return string6;
    }

    @Override // X.InterfaceC1844340xzB
    public final void LJIIIIZZ(int i, String str) {
        if (str == null) {
            return;
        }
        LJIIIZ.put(str, Integer.valueOf(i));
    }

    public static void LJJIL(Context context, String str) {
        if (str.length() == 0) {
            return;
        }
        C2010807nT.LIZ(new ALambdaS212S1100000_36(context, str, 23));
    }

    @Override // X.InterfaceC1844340xzB
    public final void LJJII(String str, String str2) {
        Task.call(new CallableC1844380xzF(true, str, str2), PlatformAbility.LIZIZ.getMobEvent().LIZ());
    }

    public static void LJJIJ(Context context, String str) {
        try {
            IImConversationService conversationService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getConversationService();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZIZ = str;
            c0lkr.LJI = "incentive_chat_after_recommend";
            c0lkr.LJII = "incentive_chat_after_recommend";
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setNeedHalfScreen(true);
            c0lkr.LJIIIIZZ = businessExtra;
            conversationService.LJIILL(context, c0lkr.LIZ(), null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.IMIncentiveChatInvitePanelServiceImpl", "encha3ro", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterChatRoom fail, message=");
            sb.append(e.getMessage());
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1844340xzB
    public final void LJIIIZ(String uid, List list, Function1 function1) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        IncentiveChatColdStartManager incentiveChatColdStartManager = IncentiveChatColdStartManager.LIZ;
        IncentiveChatColdStartManager.LIZJ(uid, list, function1);
    }

    @Override // X.InterfaceC1844340xzB
    public final IncentiveGroupSelectListAdapter LIZLLL(LifecycleOwner owner, Fragment currentFragment, InterfaceC396580Fa1 interfaceC396580Fa1) {
        EnterRelationParams enterRelationParams;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(currentFragment, "currentFragment");
        if (interfaceC396580Fa1 instanceof EnterRelationParams) {
            enterRelationParams = (EnterRelationParams) interfaceC396580Fa1;
        } else {
            enterRelationParams = null;
        }
        return new IncentiveGroupSelectListAdapter(owner, enterRelationParams);
    }

    @Override // X.InterfaceC1844340xzB
    public final void LJJIIJZLJL(int i, String str, String str2) {
        String str3;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                str3 = "";
                            } else {
                                str3 = "douyin_code";
                            }
                        } else {
                            str3 = "face_to_face_scan";
                        }
                    } else {
                        str3 = "password";
                    }
                } else {
                    str3 = "microblog";
                }
            } else {
                str3 = "qq";
            }
        } else {
            str3 = "wei_chat";
        }
        C1847250y3s.LIZIZ(str3, null, null, true, str, str2, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1844340xzB
    public final void LJIL(final int i, final int i2, final Context context) {
        String str;
        C1855750yHa c1855750yHa;
        IImGroupService groupService;
        long jLongValue;
        String uid;
        Long longOrNull;
        Boolean boolLIZLLL;
        if (!LJIIIIZZ) {
            return;
        }
        LJIIIIZZ = false;
        if (context != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!NetworkUtils.isNetworkAvailable(platformAbility.getApplication().getApplicationContext())) {
                LJJIL(context, "当前无网络，请稍后重试");
                LJIIIIZZ = true;
                return;
            }
            final String str2 = "incentive_share";
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final String str3 = "";
            objectRef.element = "";
            String channelForIncentive = platformAbility.getShare().getChannelForIncentive(i);
            if (channelForIncentive != null) {
                str3 = channelForIncentive;
            }
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i2 == ShareScene.PRIVATE.getValue()) {
                linkedHashMap.put(Scene.SCENE_SERVICE, "private");
                linkedHashMap.put("device_platform", "android");
                LJJIJL(context, "incentive_share", platformAbility.getAccount().getCurUserId(), linkedHashMap, i, i2, str3);
                return;
            }
            if (i2 != ShareScene.GROUP.getValue()) {
                return;
            }
            if (LJII) {
                String strLJI = C1844750xzq.LIZ().LJI();
                if (strLJI == null) {
                    strLJI = "已复制口令，去粘贴给朋友吧";
                }
                LJJIL(context, strLJI);
                LJIIIIZZ = true;
                return;
            }
            if (LJI || ((c1855750yHa = (C1855750yHa) C1855070yGU.LIZIZ.LJI().LJJIIZI(true).getValue()) != null && !c1855750yHa.LIZLLL(true) && ((boolLIZLLL = C1844750xzq.LIZ().LIZLLL()) == null || boolLIZLLL.booleanValue()))) {
                String strLJIIJ = C1844750xzq.LIZ().LJIIJ();
                if (strLJIIJ == null) {
                    strLJIIJ = context.getString(R.string.__res_0x7f113763);
                    Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                }
                LJJIL(context, strLJIIJ);
                if (LJI) {
                    str = "current_session_forbid_create_group";
                } else {
                    str = "group_already_invite_quota_limit";
                }
                C1847250y3s.LJ(-1, null, "error", "group", str, "has no invite quota");
                LJIIIIZZ = true;
                return;
            }
            Disposable disposable = LIZLLL;
            if (disposable != null && !disposable.isDisposed()) {
                LJIIIIZZ = true;
                return;
            }
            Function3<Boolean, String, String, Unit> function3 = new Function3<Boolean, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$tryShareOffSite$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str4, String str5) {
                    final String str6 = str4;
                    String str7 = str5;
                    if (bool.booleanValue() && str6 != null && !Intrinsics.areEqual(str6, "")) {
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        IncentiveChatRequest incentiveChatRequest = C1844350xzC.LIZ;
                        Observable observableDoFinally = C1844350xzC.LIZ(InviteType.OUT_SITE_INVITED.getValue(), str6, str7, "token_share").observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doFinally(new Action() { // from class: X.0xzJ
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                                Disposable disposable2;
                                Disposable disposable3 = IMIncentiveChatInvitePanelServiceImpl.LIZLLL;
                                if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = IMIncentiveChatInvitePanelServiceImpl.LIZLLL) != null) {
                                    disposable2.dispose();
                                }
                                IMIncentiveChatInvitePanelServiceImpl.LIZLLL = null;
                            }
                        });
                        final Map<String, String> map = linkedHashMap;
                        final Ref.ObjectRef<String> objectRef2 = objectRef;
                        final Context context2 = context;
                        final String str8 = str2;
                        final int i3 = i;
                        final int i4 = i2;
                        final String str9 = str3;
                        IMIncentiveChatInvitePanelServiceImpl.LIZLLL = observableDoFinally.subscribe(new AConsumerS123S0100000_36((Function1) new Function1<C1844510xzS<C1844500xzR>, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$tryShareOffSite$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.String] */
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C1844510xzS<C1844500xzR> c1844510xzS) {
                                String strLIZJ;
                                String strLJ;
                                String strLJ2;
                                C1844510xzS<C1844500xzR> c1844510xzS2 = c1844510xzS;
                                if (c1844510xzS2.LIZLLL()) {
                                    map.put(Scene.SCENE_SERVICE, "group");
                                    map.put("conv_short_id", str6);
                                    map.put("device_platform", "android");
                                    Ref.ObjectRef<String> objectRef3 = objectRef2;
                                    ?? r7 = str6;
                                    objectRef3.element = r7;
                                    IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl = IMIncentiveChatInvitePanelServiceImpl.LIZ;
                                    Context context3 = context2;
                                    String str10 = str8;
                                    Map<String, String> map2 = map;
                                    int i5 = i3;
                                    int i6 = i4;
                                    String str11 = str9;
                                    iMIncentiveChatInvitePanelServiceImpl.getClass();
                                    IMIncentiveChatInvitePanelServiceImpl.LJJIJL(context3, str10, r7, map2, i5, i6, str11);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("send group invite success, try to shareCommand, convShortId=");
                                    sb.append(str6);
                                    IMLog.i("IncentiveChatService", StringBuilderCache.release(sb));
                                    C1847250y3s.LJ(0, null, "token", "group", "send_invite", "");
                                } else {
                                    IMIncentiveChatInvitePanelServiceImpl.LJIIIIZZ = true;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("send group invite fail, error=");
                                    C1844500xzR c1844500xzRLIZ = c1844510xzS2.LIZ();
                                    if (c1844500xzRLIZ != null) {
                                        strLIZJ = c1844500xzRLIZ.LIZJ();
                                    } else {
                                        strLIZJ = null;
                                    }
                                    sb2.append(strLIZJ);
                                    IMLog.i("IncentiveChatService", StringBuilderCache.release(sb2));
                                    C1844500xzR c1844500xzRLIZ2 = c1844510xzS2.LIZ();
                                    if (c1844500xzRLIZ2 != null && (strLJ2 = c1844500xzRLIZ2.LJ()) != null) {
                                        Context context4 = context2;
                                        IMIncentiveChatInvitePanelServiceImpl.LIZ.getClass();
                                        IMIncentiveChatInvitePanelServiceImpl.LJJIL(context4, strLJ2);
                                    }
                                    Integer numValueOf = Integer.valueOf(c1844510xzS2.LIZJ());
                                    C1844500xzR c1844500xzRLIZ3 = c1844510xzS2.LIZ();
                                    if (c1844500xzRLIZ3 != null) {
                                        strLJ = c1844500xzRLIZ3.LJ();
                                    } else {
                                        strLJ = null;
                                    }
                                    C1847250y3s.LJ(numValueOf, null, "token", "group", "send_invite", strLJ);
                                }
                                C1855070yGU.LIZIZ.LIZIZ().LIZ("group_invite_send", null, new ALambdaS60S0100100_36(c1844510xzS2, (C1844510xzS<C1844500xzR>) jCurrentTimeMillis, 9), true);
                                if (c1844510xzS2.LIZJ() == 1700002 || c1844510xzS2.LIZJ() == 1700003) {
                                    IMIncentiveChatInvitePanelServiceImpl.LJI = true;
                                }
                                return Unit.INSTANCE;
                            }
                        }, 22), new AConsumerS123S0100000_36((Function1) new ALambdaS34S0000100_36(jCurrentTimeMillis, 5), 22));
                    } else {
                        IMIncentiveChatInvitePanelServiceImpl.LJIIIIZZ = true;
                    }
                    return Unit.INSTANCE;
                }
            };
            IIMInternalService iIMInternalService = IMInternalProxy.get();
            if (iIMInternalService == null || (groupService = iIMInternalService.getGroupService()) == null) {
                return;
            }
            CreateGroupParams createGroupParams = new CreateGroupParams();
            User curUser = platformAbility.getAccount().getCurUser();
            if (curUser != null && (uid = curUser.getUid()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            createGroupParams.addUserIdList(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jLongValue)));
            createGroupParams.setGroupCreateType(0);
            createGroupParams.getExtParams().put("create_source", GeckoXAdapter.DEFAULT_BUCKET_ID);
            createGroupParams.setCallbackForOut(new ALambdaS612S0200000_36((Function3) function3, (Function3<? super Boolean, ? super String, ? super String, Unit>) context, (Context) 4));
            groupService.LJIIIZ(createGroupParams);
            return;
        }
        LJIIIIZZ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9 A[Catch: Exception -> 0x0202, TryCatch #3 {Exception -> 0x0202, blocks: (B:6:0x0027, B:8:0x0065, B:10:0x0073, B:12:0x007b, B:14:0x0094, B:17:0x009e, B:21:0x00ac, B:23:0x00b2, B:28:0x00cc, B:30:0x00d4, B:34:0x00e0, B:37:0x00fd, B:39:0x0105, B:41:0x0110, B:44:0x011a, B:47:0x0122, B:48:0x0124, B:50:0x012c, B:53:0x0133, B:72:0x018c, B:73:0x0195, B:77:0x01a7, B:80:0x01ae, B:25:0x00c0, B:27:0x00c6, B:24:0x00b9), top: B:94:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d4 A[Catch: Exception -> 0x0202, TryCatch #3 {Exception -> 0x0202, blocks: (B:6:0x0027, B:8:0x0065, B:10:0x0073, B:12:0x007b, B:14:0x0094, B:17:0x009e, B:21:0x00ac, B:23:0x00b2, B:28:0x00cc, B:30:0x00d4, B:34:0x00e0, B:37:0x00fd, B:39:0x0105, B:41:0x0110, B:44:0x011a, B:47:0x0122, B:48:0x0124, B:50:0x012c, B:53:0x0133, B:72:0x018c, B:73:0x0195, B:77:0x01a7, B:80:0x01ae, B:25:0x00c0, B:27:0x00c6, B:24:0x00b9), top: B:94:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0105 A[Catch: Exception -> 0x0202, TryCatch #3 {Exception -> 0x0202, blocks: (B:6:0x0027, B:8:0x0065, B:10:0x0073, B:12:0x007b, B:14:0x0094, B:17:0x009e, B:21:0x00ac, B:23:0x00b2, B:28:0x00cc, B:30:0x00d4, B:34:0x00e0, B:37:0x00fd, B:39:0x0105, B:41:0x0110, B:44:0x011a, B:47:0x0122, B:48:0x0124, B:50:0x012c, B:53:0x0133, B:72:0x018c, B:73:0x0195, B:77:0x01a7, B:80:0x01ae, B:25:0x00c0, B:27:0x00c6, B:24:0x00b9), top: B:94:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0110 A[Catch: Exception -> 0x0202, TRY_LEAVE, TryCatch #3 {Exception -> 0x0202, blocks: (B:6:0x0027, B:8:0x0065, B:10:0x0073, B:12:0x007b, B:14:0x0094, B:17:0x009e, B:21:0x00ac, B:23:0x00b2, B:28:0x00cc, B:30:0x00d4, B:34:0x00e0, B:37:0x00fd, B:39:0x0105, B:41:0x0110, B:44:0x011a, B:47:0x0122, B:48:0x0124, B:50:0x012c, B:53:0x0133, B:72:0x018c, B:73:0x0195, B:77:0x01a7, B:80:0x01ae, B:25:0x00c0, B:27:0x00c6, B:24:0x00b9), top: B:94:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ac  */
    /* JADX WARN: Type inference failed for: r10v10, types: [T, com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo] */
    @Override // X.InterfaceC1844340xzB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(final android.content.Context r26, com.ss.android.ugc.aweme.share.command.Schema r27, final kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super androidx.appcompat.app.AppCompatDialog, kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl.LJJIIZ(android.content.Context, com.ss.android.ugc.aweme.share.command.Schema, kotlin.jvm.functions.Function2):void");
    }

    @Override // X.InterfaceC1844340xzB
    public final Observable LJJ(int i, String str, String str2, String str3) {
        return C1844350xzC.LIZ(i, str, str2, str3);
    }

    @Override // X.InterfaceC1844340xzB
    public final IncentiveShareView LIZ(Context context, String[] shareList, Integer num, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareList, "shareList");
        return new IncentiveShareView(context, num, null, shareList, function1, 22);
    }

    @Override // X.InterfaceC1844340xzB
    public final Observable<C1844510xzS<C0KA0>> LJJI(String str, String str2, String str3, String str4) {
        IncentiveChatRequest incentiveChatRequest = C1844350xzC.LIZ;
        JsonObject jsonObject = new JsonObject();
        if (str == null) {
            str = "";
        }
        jsonObject.addProperty("inviter_uid", str);
        if (str2 == null) {
            str2 = "";
        }
        jsonObject.addProperty("invitee_uid", str2);
        if (str3 == null) {
            str3 = "";
        }
        jsonObject.addProperty("relation_id", str3);
        if (str4 == null) {
            str4 = "";
        }
        jsonObject.addProperty("conversation_short_id", str4);
        return C1844350xzC.LIZ.cancelInvite(jsonObject);
    }

    public static void LJJIJIL(String str, String str2, String str3, String str4, String str5) {
        HashMap map = new HashMap();
        map.put("conversation_id", str);
        map.put("chat_type", "group");
        map.put("status", str2);
        map.put("enter_from", str4);
        map.put("enter_method", str3);
        map.put("group_type", LiveAudienceAvatarConfig.DEFAULT);
        map.put("group_name", str5);
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("create_group", map);
    }

    @Override // X.InterfaceC1844340xzB
    public final boolean LJIJJ(FollowUserButton view, String str, String str2, int i, String str3) {
        String str4;
        Intrinsics.checkNotNullParameter(view, "view");
        if (str == null) {
            return false;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LJJIJ(context, str);
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    str4 = "";
                } else {
                    str4 = "establish";
                }
            } else {
                str4 = "be_invited";
            }
        } else {
            str4 = "inviting";
        }
        LJIIZILJ("friend_recommend", str4, str, true, str2, str3, null, 0);
        return true;
    }

    @Override // X.InterfaceC1844340xzB
    public final View LJIIJ(final Context context, final int i, final String str, final String str2, Integer num) {
        C08ZX c08zx = null;
        if (context == null) {
            return null;
        }
        Boolean boolLJIL = C1844750xzq.LIZ().LJIL();
        int i2 = 0;
        if (boolLJIL != null && boolLJIL.booleanValue()) {
            return new C1844720xzn(context, i, str, str2, num);
        }
        Boolean boolLJJ = C1844750xzq.LIZ().LJJ();
        if (boolLJJ != null && boolLJJ.booleanValue() && !TiktokSkinHelper.isNightMode()) {
            c08zx = new C08ZX(C1844750xzq.LIZ().LJ(), Integer.valueOf(R.drawable.__res_0x7f08237a));
        }
        C08ZX c08zx2 = c08zx;
        String[] strArrLJIJJ = C1844750xzq.LIZ().LJIJJ();
        String[] strArr = C1844750xzq.LIZ;
        if (strArrLJIJJ == null) {
            strArrLJIJJ = strArr;
        }
        if (strArrLJIJJ.length == 4) {
            int length = strArrLJIJJ.length;
            while (true) {
                if (i2 < length) {
                    if (!ArraysKt___ArraysKt.contains(strArr, strArrLJIJJ[i2])) {
                        break;
                    }
                    i2++;
                } else {
                    strArr = strArrLJIJJ;
                    break;
                }
            }
        }
        return new IncentiveShareView(context, num, c08zx2, strArr, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$provideShareModule$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num2) {
                boolean z;
                String str3;
                int iIntValue = num2.intValue();
                IMIncentiveChatInvitePanelServiceImpl.LIZ.LJIL(iIntValue, i, context);
                if (i == ShareScene.PRIVATE.getValue()) {
                    z = true;
                } else {
                    z = false;
                }
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue != 3) {
                                str3 = "";
                            } else {
                                str3 = "password";
                            }
                        } else {
                            str3 = "microblog";
                        }
                    } else {
                        str3 = "qq";
                    }
                } else {
                    str3 = "wei_chat";
                }
                C1847250y3s.LIZIZ(str3, null, null, z, str, str2, null, null);
                return Unit.INSTANCE;
            }
        }, 6);
    }

    @Override // X.InterfaceC1844340xzB
    public final boolean LIZIZ(LifecycleOwner lifecycleOwner, final FollowUserButton view, final String str, String str2, String str3, final Function1 function1) {
        Observable observableObserveOn;
        Observable observableSubscribeOn;
        Observable observableDoFinally;
        Fragment fragment;
        int relationStatus;
        String str4;
        Intrinsics.checkNotNullParameter(view, "view");
        String strLIZJ = C1754620veT.LIZJ(str);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        final String curUserId = platformAbility.getAccount().getCurUserId();
        ChatRelation chatRelationLJJIJIL = C1855070yGU.LIZIZ.LJI().LJJIJIL(strLIZJ);
        String str5 = "";
        if (chatRelationLJJIJIL == null || ((relationStatus = chatRelationLJJIJIL.getRelationStatus()) != 1 && relationStatus != 2)) {
            if (str != null) {
                str5 = str;
            }
            PitayaTaskInfo pitayaTaskInfoLJJIJIIJIL = null;
            LJIIZILJ("friend_recommend", "invite", str5, true, str2, str3, null, 0);
            try {
                if (!NetworkUtils.isNetworkAvailable(platformAbility.getApplication().getApplicationContext())) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    LJJIL(context, "当前无网络，请稍后重试");
                    return true;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                view.setClickable(false);
                if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null) {
                    LIZ.getClass();
                    pitayaTaskInfoLJJIJIIJIL = LJJIJIIJIL(fragment);
                }
                Observable observableLJIILIIL = LJIILIIL(curUserId, str, InviteType.ON_SITE_INVITED.getValue(), "private_invite_user_recommend", str2, str3, pitayaTaskInfoLJJIJIIJIL);
                if (observableLJIILIIL != null && (observableObserveOn = observableLJIILIIL.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null && (observableDoFinally = observableSubscribeOn.doFinally(new AActionS596S0100000_36(view, 1))) != null) {
                    final PitayaTaskInfo pitayaTaskInfo = pitayaTaskInfoLJJIJIIJIL;
                    observableDoFinally.subscribe(new AConsumerS123S0100000_36((Function1) new Function1<C1844510xzS<C1844500xzR>, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$onClickNotInvite$disposable$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C1844510xzS<C1844500xzR> c1844510xzS) {
                            String conversationId;
                            String taskId;
                            String scene;
                            String taskGroupId;
                            String taskToken;
                            ChatRelation chatRelationLIZLLL;
                            String strLJ;
                            String strLJ2;
                            String strLJ3;
                            C1844510xzS<C1844500xzR> c1844510xzS2 = c1844510xzS;
                            if (!c1844510xzS2.LIZLLL() && c1844510xzS2.LIZJ() != 1700001) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("recommend sendPrivateInvite fail, message=");
                                C1844500xzR c1844500xzRLIZ = c1844510xzS2.LIZ();
                                if (c1844500xzRLIZ != null) {
                                    strLJ2 = c1844500xzRLIZ.LJ();
                                } else {
                                    strLJ2 = null;
                                }
                                sb.append(strLJ2);
                                IMLog.i(StringBuilderCache.release(sb));
                                C1844500xzR c1844500xzRLIZ2 = c1844510xzS2.LIZ();
                                if (c1844500xzRLIZ2 != null && (strLJ3 = c1844500xzRLIZ2.LJ()) != null) {
                                    View view2 = view;
                                    IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl = IMIncentiveChatInvitePanelServiceImpl.LIZ;
                                    Context context2 = view2.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                    iMIncentiveChatInvitePanelServiceImpl.getClass();
                                    IMIncentiveChatInvitePanelServiceImpl.LJJIL(context2, strLJ3);
                                }
                                String str6 = curUserId;
                                String str7 = str;
                                C1855030yGQ.LJFF(str6, str7, C1754620veT.LIZJ(str7), String.valueOf(c1844510xzS2.LIZJ()), true);
                            } else {
                                if (c1844510xzS2.LIZJ() == 1700001) {
                                    C1844500xzR c1844500xzRLIZ3 = c1844510xzS2.LIZ();
                                    if (c1844500xzRLIZ3 != null && (strLJ = c1844500xzRLIZ3.LJ()) != null) {
                                        View view3 = view;
                                        IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl2 = IMIncentiveChatInvitePanelServiceImpl.LIZ;
                                        Context context3 = view3.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                        iMIncentiveChatInvitePanelServiceImpl2.getClass();
                                        IMIncentiveChatInvitePanelServiceImpl.LJJIL(context3, strLJ);
                                    }
                                    Function1<Integer, Unit> function12 = function1;
                                    if (function12 != null) {
                                        function12.invoke(3);
                                    }
                                } else {
                                    Function1<Integer, Unit> function13 = function1;
                                    if (function13 != null) {
                                        function13.invoke(2);
                                    }
                                }
                                if (((C963190b3y) IMIncentiveInviteShowHalfChatRoomExp.LIZIZ.getValue()).LIZIZ()) {
                                    IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl3 = IMIncentiveChatInvitePanelServiceImpl.LIZ;
                                    Context context4 = view.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                    String str8 = str;
                                    iMIncentiveChatInvitePanelServiceImpl3.getClass();
                                    IMIncentiveChatInvitePanelServiceImpl.LJJIJ(context4, str8);
                                }
                                IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl4 = IMIncentiveChatInvitePanelServiceImpl.LIZ;
                                PitayaTaskInfo pitayaTaskInfo2 = pitayaTaskInfo;
                                C1844500xzR c1844500xzRLIZ4 = c1844510xzS2.LIZ();
                                if (c1844500xzRLIZ4 == null || (chatRelationLIZLLL = c1844500xzRLIZ4.LIZLLL()) == null || (conversationId = chatRelationLIZLLL.getConversationId()) == null) {
                                    conversationId = "";
                                }
                                iMIncentiveChatInvitePanelServiceImpl4.getClass();
                                if (IMIncentiveMangoControlSettings.LIZ.LIZLLL() && pitayaTaskInfo2 != null && (taskId = pitayaTaskInfo2.getTaskId()) != null && (scene = pitayaTaskInfo2.getScene()) != null && (taskGroupId = pitayaTaskInfo2.getTaskGroupId()) != null && (taskToken = pitayaTaskInfo2.getTaskToken()) != null) {
                                    IncentiveTaskHelper.LIZ.getClass();
                                    IncentiveTaskHelper.LIZIZ(taskGroupId, scene, taskId, taskToken, conversationId);
                                }
                            }
                            C1855030yGQ.LIZ.LIZ("private_invite_send", null, new ALambdaS60S0100100_36(c1844510xzS2, (C1844510xzS<C1844500xzR>) jCurrentTimeMillis, 2), true);
                            return Unit.INSTANCE;
                        }
                    }, 22), new AConsumerS123S0100000_36((Function1) new ALambdaS34S0000100_36(jCurrentTimeMillis, 4), 22));
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.IMIncentiveChatInvitePanelServiceImpl", "oclnot1inv3", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recomand shareBtn onclick error, error=");
                sb.append(e.getMessage());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return false;
            }
        }
        IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl = LIZ;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        iMIncentiveChatInvitePanelServiceImpl.getClass();
        LJJIJ(context2, str);
        if (relationStatus == 1) {
            str4 = "inviting";
        } else {
            str4 = "establish";
        }
        if (str != null) {
            str5 = str;
        }
        iMIncentiveChatInvitePanelServiceImpl.LJIIZILJ("friend_recommend", str4, str5, true, str3, str3, null, 0);
        return true;
    }

    @Override // X.InterfaceC1844340xzB
    public final Observable LJIILIIL(String str, String str2, int i, String str3, String str4, String str5, PitayaTaskInfo pitayaTaskInfo) {
        return C1844350xzC.LIZIZ(str, str2, i, str3, str4, str5, "android", null, pitayaTaskInfo);
    }

    public static void LJJIJL(Context context, String str, String str2, Map map, int i, int i2, String str3) {
        PlatformAbility.LIZIZ.getReflow().LJ(context, str, str2, map, i, i2, str3, new ALambdaS74S0001000_36(i2, 1), AFLambdaS334S0000000_36.get$arr$(387));
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$openSearchShareFragment$f2fCreateGroupEntrance$2] */
    @Override // X.InterfaceC1844340xzB
    public final void LJIILJJIL(boolean z, Integer num, final String str, final String str2, final String str3, final PitayaTaskInfo pitayaTaskInfo, String str4) {
        Object objCreateFailure;
        F2fCreateGroupEntrance f2fCreateGroupEntrance;
        float fFloatValue;
        DisplayMetrics displayMetrics;
        LJII = false;
        LJIIIIZZ = true;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        User curUser = platformAbility.getAccount().getCurUser();
        final Activity currentActivity = platformAbility.getApplication().getCurrentActivity();
        if (curUser != null && Intrinsics.areEqual(curUser.isBaned, Boolean.TRUE)) {
            if (currentActivity != null) {
                IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl = LIZ;
                String string = currentActivity.getString(R.string.__res_0x7f113765);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                iMIncentiveChatInvitePanelServiceImpl.getClass();
                LJJIL(currentActivity, string);
                return;
            }
            return;
        }
        if (currentActivity instanceof FragmentActivity) {
            Bundle bundle = new Bundle();
            if (str4 != null) {
                bundle.putString("im_face_to_face_tips", str4);
            }
            if (pitayaTaskInfo != null) {
                bundle.putSerializable("im_incentive_task_info", pitayaTaskInfo);
            }
            if (str2 != null) {
                bundle.putSerializable("enter_from_first", str2);
            }
            if (str3 != null) {
                bundle.putSerializable("enter_from_second", str3);
            }
            if (z) {
                EnterRelationParams.V2.getClass();
                EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(47, null);
                EnterRelationParams enterRelationParams = builderLIZ.LIZ;
                enterRelationParams.p = true;
                enterRelationParams.f10896t = true;
                enterRelationParams.r = true;
                builderLIZ.setUseNewDialogStyle(true);
                builderLIZ.LIZLLL(bundle);
                builderLIZ.LIZ.F = "inspire_chat";
                builderLIZ.setEnterMethod("inspire_chat");
                if (str != null) {
                    builderLIZ.LIZIZ(str, "intentive_chat_task_from");
                }
                if (num != null) {
                    builderLIZ.LIZ.P = (int) UIUtils.dip2Px(currentActivity, num.intValue());
                }
                IMInternalProxy.get().getContactSelectPanelService().enterChooseContact(currentActivity, builderLIZ.LIZ);
                return;
            }
            LJI = false;
            final IncentiveChatSelectGroupPanelTitleView customizeView = platformAbility.getIncentive().LIZJ(currentActivity);
            final IncentiveChatSelectGroupPanelSettings incentiveChatSelectGroupPanelSettings = IncentiveChatSelectGroupPanelSettings.INSTANCE;
            try {
                String itemNameColor = incentiveChatSelectGroupPanelSettings.getItemNameColor();
                if (itemNameColor == null) {
                    itemNameColor = "#161823";
                }
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(itemNameColor));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.IMIncentiveChatInvitePanelServiceImpl", "opseashfr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            final Integer num2 = (Integer) objCreateFailure;
            if (incentiveChatSelectGroupPanelSettings.getEnableF2FCreateGroup()) {
                final ?? r0 = new Function3<View, Context, InterfaceC1838970xqW, Boolean>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$openSearchShareFragment$f2fCreateGroupEntrance$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Boolean invoke(View view, Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
                        Intrinsics.checkNotNullParameter(view, "<unused var>");
                        Intrinsics.checkNotNullParameter(context, "<unused var>");
                        C1847250y3s.LIZIZ("face_to_face", null, null, false, str2, str3, null, null);
                        IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl2 = IMIncentiveChatInvitePanelServiceImpl.LIZ;
                        Context context2 = currentActivity;
                        iMIncentiveChatInvitePanelServiceImpl2.getClass();
                        return Boolean.valueOf(IMIncentiveChatInvitePanelServiceImpl.LJJIJLIJ(context2));
                    }
                };
                f2fCreateGroupEntrance = new F2fCreateGroupEntrance(r0) { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$openSearchShareFragment$f2fCreateGroupEntrance$1
                    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
                    public Integer getNameColorInt() {
                        return num2;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
                    public Typeface getNameTypeFace() {
                        return Typeface.DEFAULT_BOLD;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance, com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
                    public Integer getAvatarResource() {
                        return Integer.valueOf(R.drawable.__res_0x7f082345);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
                    public String getDetailNameString() {
                        return incentiveChatSelectGroupPanelSettings.getF2fCellSubTitleText();
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance, com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
                    public String getNameString() {
                        return incentiveChatSelectGroupPanelSettings.getF2fCellTitleText();
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance
                    public HashMap<String, String> fillExtParams(HashMap<String, String> params) {
                        String jSONString;
                        Intrinsics.checkNotNullParameter(params, "params");
                        super.fillExtParams(params);
                        PitayaTaskInfo pitayaTaskInfo2 = pitayaTaskInfo;
                        if (pitayaTaskInfo2 == null || (jSONString = FormatExtensionKtKt.toJSONString(pitayaTaskInfo2)) == null) {
                            jSONString = "";
                        }
                        params.put("mango_2025_task_info", jSONString);
                        return params;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance, com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
                    public void bindContentView(View view, InterfaceC1838970xqW interfaceC1838970xqW) {
                        String str5 = str2;
                        String str6 = str3;
                        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                        InterfaceC1866720yZH mobEvent = platformAbility2.getMobEvent();
                        C1849320y7D c1849320y7DLJI = platformAbility2.getMobEvent().LJI();
                        c1849320y7DLJI.LJJIFFI("invite_type", "group");
                        if (IMExtensionsKt.isNonNullOrEmpty(str5)) {
                            c1849320y7DLJI.LJJIFFI("enter_from_first", str5);
                        }
                        if (IMExtensionsKt.isNonNullOrEmpty(str6)) {
                            c1849320y7DLJI.LJJIFFI("enter_from_second", str6);
                        }
                        mobEvent.onEventV3("invite_friends_module_show", c1849320y7DLJI.builder());
                        super.bindContentView(view, interfaceC1838970xqW);
                    }
                };
            } else {
                f2fCreateGroupEntrance = null;
            }
            final FragmentActivity fragmentActivityLIZIZ = C1837460xo5.LIZIZ(currentActivity);
            if (fragmentActivityLIZIZ == null) {
                return;
            }
            IIMContactSelectPanelService contactSelectPanelService = IMInternalProxy.get().getContactSelectPanelService();
            ContactParams.Builder builder = new ContactParams.Builder();
            C1839890xs0 c1839890xs0 = new C1839890xs0();
            Intrinsics.checkNotNullParameter(customizeView, "customizeView");
            c1839890xs0.LJ = customizeView;
            c1839890xs0.LJFF = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.LIZ.LJ = c1839890xs0.LIZ();
            if (num != null && num.intValue() > 0) {
                fFloatValue = num.floatValue();
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                fFloatValue = 593;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            C1839570xrU c1839570xrU = new C1839570xrU(null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, displayMetrics))), false, true, false, false, false, 245);
            ContactParams contactParams = builder.LIZ;
            contactParams.LIZ = c1839570xrU;
            contactParams.LJI = null;
            if (f2fCreateGroupEntrance != null) {
                builder.LIZ(new EntranceParams(CollectionsKt__CollectionsJVMKt.listOf(f2fCreateGroupEntrance), null, true, 2, null));
                builder.LIZ.LJIJJ = true;
            }
            C1839600xrX c1839600xrX = new C1839600xrX();
            GradientDrawable gradientDrawable = new GradientDrawable();
            String panelBgColor = IncentiveChatSelectGroupPanelSettings.INSTANCE.getPanelBgColor();
            if (panelBgColor == null) {
                panelBgColor = "#FFFFFF";
            }
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(panelBgColor));
            float f = 20;
            gradientDrawable.setCornerRadii(new float[]{TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, 0.0f, 0.0f, 0.0f});
            c1839600xrX.LIZJ = gradientDrawable;
            c1839600xrX.LIZ = gradientDrawable;
            AFLambdaS394S0000000_36 block = AFLambdaS394S0000000_36.get$arr$(67);
            Intrinsics.checkNotNullParameter(block, "block");
            c1839600xrX.LIZIZ = block;
            C1839610xrY backgroundParams = c1839600xrX.LIZ();
            Intrinsics.checkNotNullParameter(backgroundParams, "backgroundParams");
            builder.LIZ.LIZIZ = backgroundParams;
            ListParams.Builder builder2 = new ListParams.Builder();
            builder2.chooseMode(new C1843660xy5(new C501000Je3(new ALambdaS920S0100000_36(incentiveChatSelectGroupPanelSettings, 206), AFLambdaS394S0000000_36.get$arr$(68), AFLambdaS394S0000000_36.get$arr$(69))));
            builder2.showType(ShowType.SHORT);
            C1843550xxu c1843550xxu = new C1843550xxu(56, 14, 13, 72, 72, null, 80);
            builder2.getClass();
            builder2.LJIIL = c1843550xxu;
            builder2.LJJI = true;
            builder2.LJJIII = true;
            builder2.LJJIIJ = num2;
            builder2.showGroupMemberCount(true);
            builder2.contactListConfig(IMInternalProxy.get().getContactSelectPanelService().groupListForIncentive());
            builder2.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$openSearchShareFragment$4$7
                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZJ(boolean z2) {
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                public void onPanelEvent(PanelEvent panelEvent) {
                    ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void onShow(BottomSheetDialog bottomSheetDialog) {
                    ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZ(DmtStatusView statusView) {
                    Intrinsics.checkNotNullParameter(statusView, "statusView");
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LJ(PanelEvent panelEvent) {
                    Object objValueOf;
                    String str5;
                    IMConversation iMConversation;
                    Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                    Integer num3 = panelEvent.LJII;
                    String conversationId = null;
                    if (num3 != null) {
                        objValueOf = Integer.valueOf(num3.intValue() + 1);
                    } else {
                        objValueOf = null;
                    }
                    IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl2 = IMIncentiveChatInvitePanelServiceImpl.LIZ;
                    IMContact imContact = panelEvent.getImContact();
                    if ((imContact instanceof IMConversation) && (iMConversation = (IMConversation) imContact) != null) {
                        conversationId = iMConversation.getConversationId();
                    }
                    iMIncentiveChatInvitePanelServiceImpl2.getClass();
                    int iLJJIJIIJI = IMIncentiveChatInvitePanelServiceImpl.LJJIJIIJI(conversationId);
                    if (iLJJIJIIJI != 1) {
                        if (iLJJIJIIJI != 2) {
                            str5 = "chose";
                        } else {
                            str5 = "chat";
                        }
                    } else {
                        str5 = "chosen";
                    }
                    String str6 = str2;
                    String str7 = str3;
                    PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                    InterfaceC1866720yZH mobEvent = platformAbility2.getMobEvent();
                    C1849320y7D c1849320y7DLJI = platformAbility2.getMobEvent().LJI();
                    c1849320y7DLJI.LJJIFFI("invite_type", "group");
                    if (objValueOf == null) {
                        objValueOf = "";
                    }
                    c1849320y7DLJI.LJJIFFI("cell_order", String.valueOf(objValueOf));
                    c1849320y7DLJI.LJJIFFI("invite_button_content", str5);
                    if (IMExtensionsKt.isNonNullOrEmpty(str6)) {
                        c1849320y7DLJI.LJJIFFI("enter_from_first", str6);
                    }
                    if (IMExtensionsKt.isNonNullOrEmpty(str7)) {
                        c1849320y7DLJI.LJJIFFI("enter_from_second", str7);
                    }
                    mobEvent.onEventV3("invite_friends_cell_show", c1849320y7DLJI.builder());
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x00e0  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0194  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x01b5  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x01ed  */
                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZLLL(android.view.View r89, com.ss.android.ugc.aweme.im.service.model.PanelEvent r90, com.google.android.material.bottomsheet.BottomSheetDialog r91, X.InterfaceC1838970xqW r92) {
                    /*
                        Method dump skipped, instructions count: 552
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$openSearchShareFragment$4$7.LIZLLL(android.view.View, com.ss.android.ugc.aweme.im.service.model.PanelEvent, com.google.android.material.bottomsheet.BottomSheetDialog, X.0xqW):boolean");
                }
            });
            FrameLayout frameLayout = new FrameLayout(fragmentActivityLIZIZ) { // from class: X.08KO
                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.ui.IncentiveChatSelectGroupPanelEmptyView", "com_ss_android_ugc_aweme_im_incentive_chat_impl_ui_IncentiveChatSelectGroupPanelEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    int i;
                    TextView textView;
                    TextView textView2;
                    super(fragmentActivityLIZIZ, null, 0);
                    Intrinsics.checkNotNullParameter(fragmentActivityLIZIZ, "context");
                    IncentiveChatSelectGroupPanelSettings incentiveChatSelectGroupPanelSettings2 = IncentiveChatSelectGroupPanelSettings.INSTANCE;
                    if (incentiveChatSelectGroupPanelSettings2.getEnableF2FCreateGroup()) {
                        i = R.layout.__res_0x7f0d14ef;
                    } else {
                        i = R.layout.__res_0x7f0d14ee;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivityLIZIZ), i, this, true);
                    String emptyPanelText = incentiveChatSelectGroupPanelSettings2.getEmptyPanelText();
                    if (emptyPanelText != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0_8_res_0x7f0ab1a0)) != null) {
                        textView2.setText(emptyPanelText);
                    }
                    String emptyPanelSubTitleText = incentiveChatSelectGroupPanelSettings2.getEmptyPanelSubTitleText();
                    if (emptyPanelSubTitleText != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4s5_res_0x7f0ac7ab)) != null) {
                        textView.setText(emptyPanelSubTitleText);
                    }
                }
            };
            builder2.getClass();
            builder2.LJIJ = frameLayout;
            builder.LIZIZ(builder2.build());
            builder.LIZ.LJIIL = new IPanelEventListener() { // from class: X.0xzE
                @Override // com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                public void onPanelEvent(PanelEvent panelEvent) {
                    Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                    Task.call(new CallableC1844380xzF(false, str2, str3), PlatformAbility.LIZIZ.getMobEvent().LIZ());
                }
            };
            builder.LIZ.LJIILIIL = new IContactSelectFragmentDismissListener() { // from class: X.0xwo
                @Override // com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener
                public final void LIZ(RelationPanelData relationPanelData, List<? extends IMContact> chooseModeBtnClickList, List<? extends IMContact> chooseModeSelectedList, C1840810xtU contactUIData) {
                    InterfaceC1842900xwr interfaceC1842900xwr;
                    Intrinsics.checkNotNullParameter(relationPanelData, "relationPanelData");
                    Intrinsics.checkNotNullParameter(chooseModeBtnClickList, "chooseModeBtnClickList");
                    Intrinsics.checkNotNullParameter(chooseModeSelectedList, "chooseModeSelectedList");
                    Intrinsics.checkNotNullParameter(contactUIData, "contactUIData");
                    if (relationPanelData.getExtra().getInt("im_contact_select_panel_dismiss_state") == 5) {
                        C1847250y3s.LIZIZ("draw", null, null, false, str2, str3, null, null);
                    } else {
                        C1847250y3s.LIZIZ("click", null, null, false, str2, str3, null, null);
                    }
                    KeyEvent.Callback callback = customizeView;
                    if ((callback instanceof InterfaceC1842900xwr) && (interfaceC1842900xwr = (InterfaceC1842900xwr) callback) != null) {
                        interfaceC1842900xwr.onDestroy();
                    }
                }
            };
            builder.LIZJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "inspire_chat"), TuplesKt.to("enter_method", "inspire_chat")));
            contactSelectPanelService.startContactSelectPanel(fragmentActivityLIZIZ, builder.build());
        }
    }

    @Override // X.InterfaceC1844340xzB
    public final void LJIIZILJ(String clickLocation, String str, String str2, boolean z, String str3, String str4, String str5, Integer num) {
        Intrinsics.checkNotNullParameter(clickLocation, "clickLocation");
        C1847250y3s.LIZIZ(clickLocation, str, str2, z, str3, str4, str5, num);
    }

    @Override // X.InterfaceC1844340xzB
    public final Observable LJJIIJ(String str, boolean z, String str2, String str3, Integer num, String str4, String str5, int i) {
        int iIntValue;
        IncentiveChatRequest incentiveChatRequest = C1844350xzC.LIZ;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        jsonObject.addProperty("inviter_uid", str);
        if (str2 == null) {
            str2 = "";
        }
        jsonObject.addProperty("invitee_uid", str2);
        if (str3 == null) {
            str3 = "";
        }
        jsonObject.addProperty("relation_id", str3);
        if (str4 == null) {
            str4 = "";
        }
        jsonObject.addProperty("conversation_short_id", str4);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        jsonObject.addProperty("follow_status", Integer.valueOf(iIntValue));
        jsonObject.addProperty("is_client_followed_req", Boolean.valueOf(z));
        jsonObject.addProperty("enter_from", str5);
        jsonObject.addProperty("click_time", String.valueOf(C1737530vCu.LIZ()));
        return C1844350xzC.LIZ.approveIncentive("", jsonObject);
    }

    @Override // X.InterfaceC1844340xzB
    public final void LJIJ(final Context context, int i, final C1847420y49 c1847420y49, final C1844460xzN c1844460xzN, String str, final String str2, String str3, PitayaTaskInfo pitayaTaskInfo, final Function0<Unit> function0, final Function1<? super Integer, Unit> function1) throws NumberFormatException {
        final Context contextLIZIZ;
        String str4;
        IImGroupService groupService;
        String strLIZJ;
        String strLIZJ2;
        C970180bFF c970180bFFLJII;
        C970180bFF c970180bFFLJII2;
        Intrinsics.checkNotNullParameter(context, "context");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!NetworkUtils.isNetworkAvailable(platformAbility.getApplication().getApplicationContext())) {
            LJJIL(context, "当前无网络，请稍后重试");
            return;
        }
        final String curUserId = platformAbility.getAccount().getCurUserId();
        if (ImThreadSetting.LIZ()) {
            contextLIZIZ = C1837460xo5.LIZIZ(context);
        } else {
            contextLIZIZ = context;
        }
        if (i == ShareScene.PRIVATE.getValue()) {
            if (c1847420y49 == null || (c970180bFFLJII2 = c1847420y49.LJII()) == null || (strLIZJ = c970180bFFLJII2.LIZJ()) == null) {
                strLIZJ = "";
            }
            if (c1847420y49 != null && Intrinsics.areEqual(c1847420y49.LIZLLL(), Boolean.TRUE)) {
                if (c1847420y49 != null && (c970180bFFLJII = c1847420y49.LJII()) != null) {
                    strLIZJ2 = c970180bFFLJII.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                String strLIZJ3 = C1754620veT.LIZJ(strLIZJ2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has invite before,start chat directly, convId=");
                sb.append(strLIZJ3);
                IMLog.i("IncentiveChatService", StringBuilderCache.release(sb));
                ThreadExtensionKt.LIZ(new IMIncentiveChatInvitePanelServiceImpl$enterChat$1(((C963190b3y) IMIncentiveInviteShowHalfChatRoomExp.LIZIZ.getValue()).LIZ(), contextLIZIZ, strLIZJ3, new ALambdaS161S1100000_36(str2, (String) function0, (Function0<Unit>) 10)));
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Disposable disposable = LIZJ;
            if (disposable != null && !disposable.isDisposed()) {
                return;
            }
            IncentiveChatRequest incentiveChatRequest = C1844350xzC.LIZ;
            final Context context2 = contextLIZIZ;
            LIZJ = C1844350xzC.LIZIZ(strLIZJ, curUserId, InviteType.OUT_SITE_INVITED.getValue(), "reflow", null, null, str, str3, pitayaTaskInfo).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doFinally(new Action() { // from class: X.0xzI
                @Override // io.reactivex.functions.Action
                public final void run() {
                    Disposable disposable2;
                    Disposable disposable3 = IMIncentiveChatInvitePanelServiceImpl.LIZJ;
                    if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = IMIncentiveChatInvitePanelServiceImpl.LIZJ) != null) {
                        disposable2.dispose();
                    }
                    IMIncentiveChatInvitePanelServiceImpl.LIZJ = null;
                }
            }).subscribe(new AConsumerS123S0100000_36((Function1) new Function1<C1844510xzS<C1844500xzR>, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$onClickShareDialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1844510xzS<C1844500xzR> c1844510xzS) {
                    String strLIZJ4;
                    String strLIZJ5;
                    String strLJ;
                    String strLJ2;
                    C970180bFF c970180bFFLJII3;
                    C1844510xzS<C1844500xzR> c1844510xzS2 = c1844510xzS;
                    C1847420y49 c1847420y492 = c1847420y49;
                    if (c1847420y492 != null && (c970180bFFLJII3 = c1847420y492.LJII()) != null) {
                        strLIZJ4 = c970180bFFLJII3.LIZJ();
                    } else {
                        strLIZJ4 = null;
                    }
                    String strLIZJ6 = C1754620veT.LIZJ(strLIZJ4);
                    if ((c1844510xzS2.LIZLLL() || c1844510xzS2.LIZJ() == 1700001) && StringUtilKt.isNotNullOrEmpty(strLIZJ6)) {
                        ALambdaS161S1100000_36 aLambdaS161S1100000_36 = new ALambdaS161S1100000_36(str2, (String) function0, (Function0<Unit>) 8);
                        IMIncentiveChatInvitePanelServiceImpl.LIZ.getClass();
                        Lazy lazy = BackFlowNoticeSettings.LIZIZ;
                        if (((C0UTC) lazy.getValue()).LIZIZ().length() > 0 && c1844510xzS2.LIZLLL()) {
                            C1855070yGU.LIZIZ.LIZ().LIZ(4, ((C0UTC) lazy.getValue()).LIZIZ(), strLIZJ6, ((C0UTC) lazy.getValue()).LIZ());
                        }
                        ThreadExtensionKt.LIZ(new IMIncentiveChatInvitePanelServiceImpl$enterChat$1(((C963190b3y) IMIncentiveInviteShowHalfChatRoomExp.LIZIZ.getValue()).LIZ(), context2, strLIZJ6, aLambdaS161S1100000_36));
                        C1847250y3s.LJ(Integer.valueOf(c1844510xzS2.LIZJ()), null, "reflow", "private", "send_invite", "");
                    } else {
                        Function1<Integer, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(-1);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("send private invite fail, convId=");
                        sb2.append(strLIZJ6);
                        sb2.append(", message=");
                        C1844500xzR c1844500xzRLIZ = c1844510xzS2.LIZ();
                        if (c1844500xzRLIZ != null) {
                            strLIZJ5 = c1844500xzRLIZ.LIZJ();
                        } else {
                            strLIZJ5 = null;
                        }
                        sb2.append(strLIZJ5);
                        IMLog.i("IncentiveChatService", StringBuilderCache.release(sb2));
                        C1844500xzR c1844500xzRLIZ2 = c1844510xzS2.LIZ();
                        if (c1844500xzRLIZ2 != null && (strLJ2 = c1844500xzRLIZ2.LJ()) != null) {
                            Context context3 = context;
                            IMIncentiveChatInvitePanelServiceImpl.LIZ.getClass();
                            IMIncentiveChatInvitePanelServiceImpl.LJJIL(context3, strLJ2);
                        }
                        Integer numValueOf = Integer.valueOf(c1844510xzS2.LIZJ());
                        C1844500xzR c1844500xzRLIZ3 = c1844510xzS2.LIZ();
                        if (c1844500xzRLIZ3 != null) {
                            strLJ = c1844500xzRLIZ3.LJ();
                        } else {
                            strLJ = null;
                        }
                        C1847250y3s.LJ(numValueOf, null, "reflow", "private", "send_invite", strLJ);
                    }
                    C1855070yGU.LIZIZ.LIZIZ().LIZ("private_invite_send", null, new ALambdaS60S0100100_36(c1844510xzS2, (C1844510xzS<C1844500xzR>) jCurrentTimeMillis, 4), true);
                    return Unit.INSTANCE;
                }
            }, 22), new AConsumerS123S0100000_36((Function1) new ALambdaS60S0100100_36(function1, (Function1<? super Integer, Unit>) jCurrentTimeMillis, 6), 22));
            return;
        }
        if (i != ShareScene.GROUP.getValue()) {
            return;
        }
        if (StringUtilKt.isNotNullOrEmpty(str2)) {
            if (str2 != null) {
                str4 = str2;
            } else {
                str4 = "0";
            }
            try {
                long j = Long.parseLong(str4);
                final ALambdaS161S1100000_36 aLambdaS161S1100000_36 = new ALambdaS161S1100000_36(str2, (String) function0, (Function0<Unit>) 11);
                final IIMInternalService iIMInternalService = IMInternalProxy.get();
                if (iIMInternalService == null || (groupService = iIMInternalService.getGroupService()) == null) {
                    return;
                }
                try {
                    groupService.LIZLLL(j, str2, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$onClickShareDialog$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws NumberFormatException {
                            String strLIZJ4;
                            String strLJ;
                            IImGroupService groupService2;
                            if (bool.booleanValue()) {
                                IImConversationService conversationService = iIMInternalService.getConversationService();
                                Context context3 = contextLIZIZ;
                                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                                c0lkr.LIZLLL = str2;
                                conversationService.LJIILL(context3, c0lkr.LIZ(), aLambdaS161S1100000_36);
                                C1847250y3s.LJ(0, null, "reflow", "group", "enter_group", "already in group");
                            } else {
                                C1844460xzN c1844460xzN2 = c1844460xzN;
                                if (c1844460xzN2 == null || (strLIZJ4 = c1844460xzN2.LIZJ()) == null) {
                                    strLIZJ4 = "0";
                                }
                                long j2 = Long.parseLong(strLIZJ4);
                                AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(str2);
                                C1844460xzN c1844460xzN3 = c1844460xzN;
                                String str5 = curUserId;
                                final String str6 = str2;
                                final IIMInternalService iIMInternalService2 = iIMInternalService;
                                final Context context4 = contextLIZIZ;
                                final Function1<C1835810xlQ, Unit> function12 = aLambdaS161S1100000_36;
                                final Function1<Integer, Unit> function13 = function1;
                                final Function0<Unit> function02 = function0;
                                final Context context5 = context;
                                if (c1844460xzN3 != null) {
                                    strLJ = c1844460xzN3.LJ();
                                } else {
                                    strLJ = null;
                                }
                                addGroupMemberParams.LIZ(C1836420xmP.LIZ(53, j2, strLJ));
                                addGroupMemberParams.LIZIZ(Long.valueOf(Long.parseLong(str5)));
                                addGroupMemberParams.LJII("IncentiveChatService");
                                addGroupMemberParams.LJI("group_incentive_share_back");
                                addGroupMemberParams.LJII = new Function1<C1835810xlQ, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$onClickShareDialog$4$addGroupParams$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
                                    /* JADX WARN: Removed duplicated region for block: B:34:0x00d3  */
                                    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1  */
                                    /* JADX WARN: Removed duplicated region for block: B:39:0x00f1  */
                                    @Override // kotlin.jvm.functions.Function1
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1835810xlQ r13) {
                                        /*
                                            Method dump skipped, instructions count: 283
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$onClickShareDialog$4$addGroupParams$1$1.invoke(java.lang.Object):java.lang.Object");
                                    }
                                };
                                IIMInternalService iIMInternalService3 = IMInternalProxy.get();
                                if (iIMInternalService3 != null && (groupService2 = iIMInternalService3.getGroupService()) != null) {
                                    groupService2.LJIIIIZZ(addGroupMemberParams);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.IMIncentiveChatInvitePanelServiceImpl", "oclshdi", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start group chat error, error = ");
                    sb2.append(e.getMessage());
                    IMLog.e("IncentiveChatService", StringBuilderCache.release(sb2));
                    C1847250y3s.LJ(-1, null, "reflow", "group", "enter_group", e.getMessage());
                }
            } catch (Exception e2) {
                e = e2;
            }
        } else {
            IMLog.e("IncentiveChatService", "start group chat fail, convShortId is empty");
            C1847250y3s.LJ(-1, null, "reflow", "group", "enter_group", "convShortId is empty");
        }
    }
}
