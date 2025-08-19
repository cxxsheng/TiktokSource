package com.ss.android.ugc.aweme.im.internal;

import X.C06SB;
import X.C0FPO;
import X.C0FS5;
import X.C0FS6;
import X.C0FYB;
import X.C1082790eAs;
import X.C1261804px;
import X.C1294160jfn;
import X.C1297780jld;
import X.C15K9;
import X.C1672430tVu;
import X.C1723450uqC;
import X.C1746310vR4;
import X.C1746320vR5;
import X.C1748480vUZ;
import X.C1750770vYG;
import X.C1754050vdY;
import X.C1833580xhp;
import X.C1835270xkY;
import X.C1838280xpP;
import X.C1838840xqJ;
import X.C1838960xqV;
import X.C1839930xs4;
import X.C1840390xso;
import X.C1840470xsw;
import X.C1841940xvJ;
import X.C1844150xys;
import X.C1844160xyt;
import X.C1844170xyu;
import X.C1844780xzt;
import X.C1845010y0G;
import X.C1845760y1T;
import X.C1846380y2T;
import X.C1863130yTU;
import X.C194974119t;
import X.C20446214sj;
import X.C20543415Kb;
import X.C2304011F0i;
import X.C380920Epr;
import X.C394750FTa;
import X.C396430FZm;
import X.C398590FdG;
import X.C559780Lqf;
import X.C580120MiN;
import X.InterfaceC1746370vRA;
import X.InterfaceC1833140xh7;
import X.InterfaceC1838950xqU;
import X.InterfaceC1844140xyr;
import X.InterfaceC20446414sl;
import X.InterfaceC383400Etr;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import Y.AOSubscribeS34S1000000_13;
import Y.AOSubscribeS7S1110000_13;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.IMOneWayCFSettings;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForMultiChoose$enterParams$2$doSearch$2;
import com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForShare$enterParams$2$doSearch$2;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEnableCFColorPopupExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateNewGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.singlechat.actions.CloseFriendModifyBgDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.msg.ImDebugFragment;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic.ImPictureMsgMockFragment;
import com.ss.android.ugc.aweme.im.sdk.detail.FansGroupBadMembersManageActivity;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerAddContainerFragment;
import com.ss.android.ugc.aweme.im.sdk.group.addmember.InviteMemberRouteAction;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupNameEditDialog;
import com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$forceFullFetch$1;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.action.ShareChainAction;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.PickerTitleTagRender;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.MangoTopEntrance;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.sdk.widget.UploadDialog;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.AudioConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecuritySkyEyeConversationSettingsConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.CloseFriendRelationUtils;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LegacyService implements ILegacyService {
    public static volatile LegacyService LIZ;

    public static LegacyService LIZLLL() {
        if (LIZ == null) {
            synchronized (LegacyService.class) {
                if (LIZ == null) {
                    LIZ = new LegacyService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final boolean LJ() {
        return C1844170xyu.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final C559780Lqf LJIL() {
        return new C559780Lqf(false, true);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final boolean LIZ() {
        return PlatformAbility.LIZIZ.getFamiliarFeed().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final boolean LIZJ() {
        return PlatformAbility.LIZIZ.getFamiliarFeed().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final List<C1082790eAs> LJIJJ() {
        C1844780xzt c1844780xztLIZ = C1845010y0G.LIZ();
        if (c1844780xztLIZ != null) {
            return c1844780xztLIZ.LIZIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIJIIJIL() {
        RelationFetchManager.LJFF(RelationFetchManager.a, RelationFetchScene.COLDUP_FULL, true, new RelationFetchManager$forceFullFetch$1(), 4);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJJ() {
        SortWeightRelationModel sortWeightRelationModel = SearchShareListViewModel.N;
        BaseRelationModel.LJIIIZ(sortWeightRelationModel, AFLambdaS449S0000000_36.get$arr$(33), null, 14);
        sortWeightRelationModel.LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIJLIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final String LJJJJLL(Conversation conversation) {
        return ChatProfileLogger.LIZLLL(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJIIJJI(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        C1844170xyu.LIZIZ(status);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final long LJJJI(Conversation conversation) {
        C1863130yTU.LIZLLL().getClass();
        return C1863130yTU.LIZ(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJJIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SearchShareFragment.Companion.getClass();
        C1672430tVu.LIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJJJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C1748480vUZ.LIZIZ(conversation, 100147);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJJJI(List<? extends IMContact> list) {
        IMChatShareHelper.LIZ.getClass();
        IMChatShareHelper.LJIIIIZZ(list);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final boolean LJJJJL(Message message) {
        if (message == null) {
            return true;
        }
        return CommonExtKt.LJIJ(message);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJI(String str) {
        C1844170xyu c1844170xyu = C1844170xyu.a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (str == null) {
            IMLog.LIZJ("aid null");
        } else {
            C1844170xyu.j.put(str, Long.valueOf(jUptimeMillis));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIFFI(String str) {
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        if (str == null) {
            str = "push_remind_dialog";
        }
        pushGuideManager.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(str);
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIJ(String cid) {
        boolean zLIZLLL;
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (((Boolean) IMEnableCFColorPopupExp.LIZ.getValue()).booleanValue() && CloseFriendRelationUtils.LIZIZ()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
            if (IMOneWayCFSettings.LIZ()) {
                zLIZLLL = CloseFriendRelationUtils.LJ(ConversationExtKt.LJIL(conversationLJII));
            } else {
                zLIZLLL = CloseFriendRelationUtils.LIZLLL(ConversationExtKt.LJIL(conversationLJII));
            }
            if (zLIZLLL) {
                CloseFriendModifyBgDialog.Companion.getClass();
                C394750FTa.LIZ(cid, "bubble_change_notice");
                return;
            } else {
                Task.call(new Callable() { // from class: X.0Lks
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i;
                        Context topActivity = ActivityStack.getTopActivity();
                        if (topActivity == null) {
                            topActivity = C1740710vI2.LIZJ();
                        }
                        if (IMOneWayCFSettings.LIZ()) {
                            i = R.string.__res_0x7f113c0e;
                        } else {
                            i = R.string.__res_0x7f113c0c;
                        }
                        DuxToast.showText(topActivity, i);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
        }
        Task.call(new Callable() { // from class: X.05oE
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Context topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    topActivity = C1740710vI2.LIZJ();
                }
                DuxToast.showText(topActivity, R.string.__res_0x7f113c0d);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final boolean LJIJJLI(IMUser iMUser) {
        InterfaceC20446414sl interfaceC20446414slLJIIIZ;
        boolean z;
        IMContactAdaptDataLayer.LIZ.getClass();
        boolean z2 = false;
        if (!IMContactAdaptDataLayer.LJIIJ()) {
            C194974119t.LJIILLIIL().getClass();
            if (iMUser == null || IMUser.isInvalidUser(iMUser.getUid())) {
                return false;
            }
            try {
                interfaceC20446414slLJIIIZ = C20446214sj.LIZLLL().LJIIIZ();
                try {
                    IMUser iMUserLJIILJJIL = C194974119t.LJIILJJIL(iMUser.getUid());
                    if (iMUserLJIILJJIL == null) {
                        iMUser.setNeedBuildFtsIndex(1);
                        if (C20446214sj.LIZLLL().LJI("SIMPLE_USER", C194974119t.LIZJ(iMUser)) > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            if (iMUser.getNeedBuildFtsIndex() == 1) {
                                z2 = true;
                            }
                            if (z2) {
                                C1754050vdY.LJ().LIZ.storeBoolean("need_build_contact_index", true);
                            }
                            z2 = z;
                        } catch (Throwable th) {
                            th = th;
                            z2 = z;
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.da.imu", "insfakus", "java/lang/Throwable", ProfileManager.VERSION);
                                IMLog.LIZLLL("IMUserDao", "insertFakeUser " + iMUser.getUid() + ", error", th);
                                C20446214sj.LIZLLL().getClass();
                                C20446214sj.LIZIZ(interfaceC20446414slLJIIIZ);
                                IMLog.i("IMUserDao", "insertFakeUser " + iMUser.getUid() + ", result:" + z2);
                                return z2;
                            } catch (Throwable th2) {
                                C20446214sj.LIZLLL().getClass();
                                C20446214sj.LIZIZ(interfaceC20446414slLJIIIZ);
                                throw th2;
                            }
                        }
                    } else {
                        IMUserRepository.LJJIII(iMUserLJIILJJIL);
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                interfaceC20446414slLJIIIZ = null;
            }
            C20446214sj.LIZLLL().getClass();
            C20446214sj.LIZIZ(interfaceC20446414slLJIIIZ);
            IMLog.i("IMUserDao", "insertFakeUser " + iMUser.getUid() + ", result:" + z2);
            return z2;
        }
        C0FS5.LIZ.getClass();
        if (iMUser != null) {
            IMUser.Companion companion = IMUser.Companion;
            String uid = iMUser.getUid();
            companion.getClass();
            if (!IMUser.Companion.LIZIZ(uid)) {
                try {
                    IMUser iMUserLIZ = C0FS6.LIZ(IMContactAdaptDataLayer.LJIIL(C380920Epr.LIZIZ(iMUser.getUid(), iMUser.getSecUid(), "insertFakeUser")));
                    if (iMUserLIZ == null) {
                        iMUser.setNeedBuildFtsIndex(1);
                        C1754050vdY.LJ().LIZ.storeBoolean("need_build_contact_index_for_uc_migrate", true);
                    } else {
                        IMUserRepository.LJJIII(iMUserLIZ);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return true;
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.i.sd.sto1.da.UCIMUserDao", "insfakus", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th5));
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final boolean LJII(SharePackage sharePackage, IMContact iMContact) {
        return C1750770vYG.LIZJ(sharePackage, iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final PickerTitleTagRender LJIIL(String location, boolean z) {
        Intrinsics.checkNotNullParameter(location, "location");
        return new PickerTitleTagRender(location, z);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJJJLI(Activity activity, String conversationId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C0FYB.LIZ(activity, conversationId, Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final IUserActiveViewModel getUserViewModel(Fragment fragment, UserActiveFetchScene userActiveFetchScene) {
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        C396430FZm.LIZ().getClass();
        return ImUserActiveServiceImpl.LJIILJJIL(fragment, userActiveFetchScene, true, true);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void startRelationSelectActivity(Context context, EnterRelationParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        RelationSelectActivity.Z3(context, params);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final Observable LJIIIIZZ(List contactList, List list) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Observable observableLIZJ = C1845760y1T.LIZJ(null, null, "", contactList, list, true);
        Intrinsics.checkNotNullExpressionValue(observableLIZJ, "sendAsyncMultiShareMsg(...)");
        return observableLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIIZ(Context context, String cid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cid, "cid");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new GroupNameEditDialog(context, cid));
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJIILIIL(FragmentActivity fragmentActivity, Message message) {
        ImPictureMsgMockFragment imPictureMsgMockFragment;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(message, "message");
        ImPictureMsgMockFragment.Companion.getClass();
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String str = ImPictureMsgMockFragment.TAG;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if (!(fragmentFindFragmentByTag instanceof ImPictureMsgMockFragment) || (imPictureMsgMockFragment = (ImPictureMsgMockFragment) fragmentFindFragmentByTag) == null) {
            imPictureMsgMockFragment = new ImPictureMsgMockFragment();
        }
        imPictureMsgMockFragment.setMessage(message);
        if (!imPictureMsgMockFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(imPictureMsgMockFragment, str);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIII(FragmentActivity activity, String cid) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cid, "cid");
        GroupManagerAddContainerFragment groupManagerAddContainerFragment = new GroupManagerAddContainerFragment();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", cid);
        groupManagerAddContainerFragment.setArguments(bundle);
        groupManagerAddContainerFragment.show(activity.getSupportFragmentManager(), "GroupManagerAddContainerFragment");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJIIJ(SessionInfo sessionInfo, InterfaceC1844140xyr controller) {
        PushGuide pushGuideLJIIJ;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(controller, "controller");
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        pushGuideManager.getClass();
        if (!sessionInfo.isEnterpriseChat()) {
            if ((!sessionInfo.isSingleChat() && !sessionInfo.isGroupChat()) || !pushGuideManager.LIZJ("message_detail") || controller.getVisibility() == 0) {
                return;
            }
            controller.LIZ();
            if (!controller.LIZIZ() || (pushGuideLJIIJ = PushGuideManager.LJIIJ("message_detail")) == null) {
                return;
            }
            pushGuideLJIIJ.LJIILLIIL();
            PushGuideManager.LJIJJ(pushGuideLJIIJ.LJFF());
            System.currentTimeMillis();
            PushGuideManager.LJIILJJIL(pushGuideManager, pushGuideLJIIJ, "show", null, null, null, null, null, 124);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJIILJJIL(final FragmentActivity fragmentActivity, Object currentMsg) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        if (currentMsg instanceof Message) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("ext");
            arrayList.add("localExt");
            arrayList.add("attachments");
            arrayList.add("referenceInfo");
            arrayList.add("localKV");
            Field[] declaredFields = currentMsg.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            List mutableList = ArraysKt___ArraysKt.toMutableList(declaredFields);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : mutableList) {
                Field field = (Field) obj;
                if (((ArrayList) C1294160jfn.LIZ).contains(field.getType().getName()) || arrayList.contains(field.getName())) {
                    arrayList2.add(obj);
                }
            }
            C1844150xys c1844150xys = new C1844150xys("Message完整信息", "修改Message字段", "添加Message");
            C1844160xyt c1844160xyt = ImDebugFragment.Companion;
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            C06SB<Message> c06sb = new C06SB<Message>() { // from class: X.0yEE
                @Override // X.C06SB
                public final void LIZ(Message t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    String strLJIIJJI = GsonUtil.LJIIJJI(t2);
                    FragmentActivity context = fragmentActivity;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Options.copyToClipboard(context, strLJIIJJI, "im debug tools");
                    ToastUtils.showToast(fragmentActivity, "复制成功", 1);
                }

                @Override // X.C06SB
                public final void LIZIZ(Message t2, Map cacheData) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Intrinsics.checkNotNullParameter(cacheData, "cacheData");
                    if (C1733900v73.LIZ(t2, cacheData)) {
                        ToastUtils.showToast(C1740710vI2.LIZJ(), "添加成功", 1);
                    } else {
                        ToastUtils.showToast(C1740710vI2.LIZJ(), "添加失败", 1);
                    }
                }

                @Override // X.C06SB
                public final void LIZJ(Message message, Map cacheData) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(cacheData, "cacheData");
                    if (C1733900v73.LIZIZ(message, cacheData)) {
                        ToastUtils.showToast(C1740710vI2.LIZJ(), "修改字段成功", 1);
                    } else {
                        ToastUtils.showToast(C1740710vI2.LIZJ(), "修改失败，请检测修改字段", 1);
                    }
                }
            };
            c1844160xyt.getClass();
            C1844160xyt.LIZ(fragmentActivity, currentMsg, mutableList2, c1844150xys, c06sb);
            return;
        }
        if (currentMsg instanceof Conversation) {
            final String str = "IM Conversation 信息";
            new Object(str) { // from class: X.01JH
                public final String LIZ;

                public final int hashCode() {
                    return Objects.hash(this.LIZ);
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("DebugConfigInfo:%s", this.LIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(str, "title");
                    this.LIZ = str;
                }

                public final boolean equals(Object obj2) {
                    if (this == obj2) {
                        return true;
                    }
                    if (!(obj2 instanceof C01JH)) {
                        return false;
                    }
                    return CheckNpe.checkEqual(new Object[]{((C01JH) obj2).LIZ}, new Object[]{this.LIZ});
                }
            };
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add("ext");
            arrayList3.add("localExt");
            arrayList3.add("localKV");
            arrayList3.add("hasMore");
            arrayList3.add("settingInfo");
            arrayList3.add("unreadDemoteTime");
            arrayList3.add("localKV");
            arrayList3.add("lastMessageOrderIndex");
            arrayList3.add("isStranger");
            arrayList3.add("sortOrder");
            arrayList3.add("conversationType");
            arrayList3.add("inboxType");
            Field[] declaredFields2 = currentMsg.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
            List mutableList3 = ArraysKt___ArraysKt.toMutableList(declaredFields2);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : mutableList3) {
                if (arrayList3.contains(((Field) obj2).getName())) {
                    arrayList4.add(obj2);
                }
            }
            C1844150xys c1844150xys2 = new C1844150xys("Conversation完整信息", "修改Conversation字段", "添加Conversation");
            C1844160xyt c1844160xyt2 = ImDebugFragment.Companion;
            List mutableList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
            C06SB<Conversation> c06sb2 = new C06SB<Conversation>() { // from class: X.0yED
                @Override // X.C06SB
                public final void LIZ(Conversation t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    String strLJIIJJI = GsonUtil.LJIIJJI(t2);
                    FragmentActivity context = fragmentActivity;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Options.copyToClipboard(context, strLJIIJJI, "im debug tools");
                    ToastUtils.showToast(fragmentActivity, "复制成功", 1);
                }

                @Override // X.C06SB
                public final void LIZIZ(Conversation t2, Map cacheData) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Intrinsics.checkNotNullParameter(cacheData, "cacheData");
                    if (C1733900v73.LIZ(t2, cacheData)) {
                        ToastUtils.showToast(C1740710vI2.LIZJ(), "添加成功", 1);
                    } else {
                        ToastUtils.showToast(C1740710vI2.LIZJ(), "添加失败", 1);
                    }
                }

                @Override // X.C06SB
                public final void LIZJ(Conversation message, Map cacheData) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(cacheData, "cacheData");
                    if (C1733900v73.LIZIZ(message, cacheData)) {
                        ToastUtils.showToast(C1740710vI2.LIZJ(), "修改字段成功", 1);
                    } else {
                        ToastUtils.showToast(C1740710vI2.LIZJ(), "修改失败，请检测修改字段", 1);
                    }
                }
            };
            c1844160xyt2.getClass();
            C1844160xyt.LIZ(fragmentActivity, currentMsg, mutableList4, c1844150xys2, c06sb2);
            return;
        }
        final String str2 = "IM Message 信息";
        new Object(str2) { // from class: X.01JH
            public final String LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("DebugConfigInfo:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(str2, "title");
                this.LIZ = str2;
            }

            public final boolean equals(Object obj22) {
                if (this == obj22) {
                    return true;
                }
                if (!(obj22 instanceof C01JH)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C01JH) obj22).LIZ}, new Object[]{this.LIZ});
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final MangoTopEntrance LJJIJIL(String str, String str2, String str3) {
        return new MangoTopEntrance(str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final ActiveStatusViewHolderHolder LIZIZ(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Fragment fragment) {
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        return C396430FZm.LIZ().LIZIZ(imageView, userActiveFetchScene, fragment);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJII(SharePackage sharePackage, String str, List list) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(list, "list");
        C580120MiN.LIZIZ(sharePackage, str, list);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIZ(Dialog dialog, int i, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C2304011F0i.LIZ(dialog, "a1128.b865042", i, sharePackage, "ContactSelectFragment");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJ(Context context, String cid, Map<String, String> mobParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        new InviteMemberRouteAction().start(context, cid, mobParams);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJIIIZ(int i, FragmentActivity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == 0 && intent != null && intent.getBooleanExtra("key_need_dialog", false)) {
            C1261804px.LIZIZ = false;
            UploadDialog uploadDialog = new UploadDialog(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(uploadDialog);
            C1261804px.LIZ = new WeakReference<>(uploadDialog);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJJJZI(Context context, String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (context != null && str != null) {
            Intent intent = new Intent(context, (Class<?>) FansGroupBadMembersManageActivity.class);
            intent.putExtra("conversation_id", str);
            intent.putExtra("live_half_screen", false);
            intent.putExtra("enter_from", enterFrom);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJIJ(FragmentActivity fragmentActivity, Conversation conversation, String str) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        CreateNewGroupDialog.Companion.getClass();
        if (fragmentActivity.getSupportFragmentManager().findFragmentByTag("CreateNewGroupDialog") == null) {
            CreateNewGroupDialog createNewGroupDialog = new CreateNewGroupDialog();
            if (conversation != null) {
                Bundle bundle = new Bundle();
                bundle.putString("KEY_CONVERSATION_ID", conversation.getConversationId());
                bundle.putString("KEY_ENTER_FROM", str);
                createNewGroupDialog.setArguments(bundle);
            }
            createNewGroupDialog.show(fragmentActivity.getSupportFragmentManager(), "CreateNewGroupDialog");
            return;
        }
        Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("CreateNewGroupDialog");
        Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
        DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
        if (dialogFragment.isVisible() || dialogFragment.isAdded()) {
            return;
        }
        if (conversation != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("KEY_CONVERSATION_ID", conversation.getConversationId());
            bundle2.putString("KEY_ENTER_FROM", str);
            dialogFragment.setArguments(bundle2);
        }
        dialogFragment.show(fragmentActivity.getSupportFragmentManager(), "CreateNewGroupDialog");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final String LJIJI(Context context, IMContact contact, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contact, "contact");
        return C398590FdG.LIZIZ(context, contact, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final ShareChainAction LJJJJZ(ActionChain chain, Context context, ShareParams shareParams, Long l) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(context, "context");
        return new ShareChainAction(chain, context, shareParams, l);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJIIZILJ(String source, RelationFilterParams parameters, C0FPO callback, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SimpleRecommendIMContact.LIZIZ(source, parameters, callback, i, true);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJI(FragmentManager fragmentManager, Conversation conversation, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PublicGroupMsgReminderSettingDialog.Companion.getClass();
        C1835270xkY.LIZ(fragmentManager, conversation, z, enterFrom, "", null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIL(Context context, String enterFrom, String previousPage, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        C1297780jld.LIZ(context, enterFrom, previousPage, z);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJIILLIIL(FragmentActivity fragmentActivity, Conversation conversation, int i, int i2, Intent intent) {
        C1833580xhp c1833580xhp = new C1833580xhp(fragmentActivity, conversation);
        if (i == 10017 || i == 10018) {
            c1833580xhp.d = i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult  ");
        sb.append(c1833580xhp.d);
        IMLog.LIZ(StringBuilderCache.release(sb));
        ((InterfaceC1833140xh7) c1833580xhp.e.getValue()).onActivityResult(i, i2, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIIZI(Activity context, IMUser user, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        C1846380y2T.LIZIZ.LIZJ(context, user, z, z2, z3, z4, false);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJIILL(final Context context, SharePackage sharePackage, Map<String, String> map, ShowType showType, boolean z, final Function1<? super Boolean, Unit> multiChoosecallback) {
        IMContactSelectDataConfig iMContactSelectDataConfigLJI;
        Map<String, String> mapEmptyMap = map;
        ShowType showType2 = showType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(multiChoosecallback, "multiChoosecallback");
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        C1839930xs4.LJIILIIL(sharePackage, true);
        ContactParams.Builder builder = new ContactParams.Builder();
        SearchParams.Builder builder2 = new SearchParams.Builder();
        C1839930xs4.LJIIL(builder2, true, new ALambdaS867S0100000_36(builder2, 391));
        builder2.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lqx
            public Disposable LIZ;

            @Override // X.InterfaceC383400Etr
            public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                this.LIZ = Observable.create(new AOSubscribeS34S1000000_13(keyword, 4)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((LegacyService$startContactSelectFragmentForMultiChoose$enterParams$2$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForMultiChoose$enterParams$2$doSearch$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                        List<IMContact> list2 = list;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                    }
                }, 26)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForMultiChoose$enterParams$2$doSearch$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                        searchCallback.invoke(keyword, list, null);
                        return Unit.INSTANCE;
                    }
                }, 73), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForMultiChoose$enterParams$2$doSearch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        searchCallback.invoke(keyword, null, th);
                        return Unit.INSTANCE;
                    }
                }, 73));
            }
        };
        builder.LIZ.LJI = builder2.build();
        C1839930xs4.LJIIJ(builder, context);
        C1839930xs4.LJIIJJI(builder, true, new ALambdaS867S0100000_36(builder, 392));
        C1840470xsw.LIZ(builder, context, false, AFLambdaS394S0000000_36.get$arr$(74), AFLambdaS449S0000000_36.get$arr$(34), null, new ALambdaS867S0100000_36(builder, 393), 18);
        ListParams.Builder builder3 = new ListParams.Builder();
        if (showType2 == null) {
            showType2 = ShowType.SHORT;
        }
        builder3.showType(showType2);
        builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder3.chatIconLocation("more_share");
        if (ABTestSelectPanelUIRefactor.LIZ()) {
            ContactSelectHelper.LIZ.getClass();
            iMContactSelectDataConfigLJI = ShareConfigRepo.LIZLLL(ContactSelectHelper.LIZIZ, false, false, false, null, null, null, false, false, false, false, 4094);
        } else {
            ContactSelectHelper.LIZ.getClass();
            iMContactSelectDataConfigLJI = ShareConfigRepo.LJI(ContactSelectHelper.LIZIZ, false, z, null, null, 506);
        }
        builder3.contactListConfig(iMContactSelectDataConfigLJI);
        C1839930xs4.LJII(builder3, true, true);
        C1839930xs4.LIZIZ(builder3, true);
        builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xs9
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
                Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                C1839930xs4.LJFF(panelEvent, true);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                return C1839930xs4.LJI(context, panelEventBeforeInterceptor, false, 12);
            }
        });
        builder.LIZIZ(builder3.build());
        IContactSelectFragmentDismissListener iContactSelectFragmentDismissListener = new IContactSelectFragmentDismissListener() { // from class: X.0xrh
            @Override // com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener
            public final void LIZ(RelationPanelData relationPanelData, List<? extends IMContact> chooseModeBtnClickList, List<? extends IMContact> chooseModeSelectedList, C1840810xtU contactUIData) {
                Intrinsics.checkNotNullParameter(relationPanelData, "relationPanelData");
                Intrinsics.checkNotNullParameter(chooseModeBtnClickList, "chooseModeBtnClickList");
                Intrinsics.checkNotNullParameter(chooseModeSelectedList, "chooseModeSelectedList");
                Intrinsics.checkNotNullParameter(contactUIData, "contactUIData");
                Function1<Boolean, Unit> function1 = multiChoosecallback;
                boolean z2 = true;
                if (relationPanelData.getShareStatus() != 1) {
                    z2 = false;
                }
                function1.invoke(Boolean.valueOf(z2));
            }
        };
        ContactParams contactParams = builder.LIZ;
        contactParams.LJIILIIL = iContactSelectFragmentDismissListener;
        contactParams.LJIIZILJ = sharePackage;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        builder.LIZ.LJIIJJI = new HashMap<>(mapEmptyMap);
        ContactParams contactParamsBuild = builder.build();
        int i = ContactSelectFragment.L1;
        C1840390xso.LIZ((FragmentActivity) context, contactParamsBuild);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x02b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(com.ss.android.ugc.aweme.sharer.ui.SharePackage r35, com.ss.android.ugc.aweme.im.service.model.IMContact r36, boolean r37, boolean r38, java.lang.String r39, java.lang.String r40) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.internal.LegacyService.LJJIIJZLJL(com.ss.android.ugc.aweme.sharer.ui.SharePackage, com.ss.android.ugc.aweme.im.service.model.IMContact, boolean, boolean, java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final boolean LJJJJJL(List contactList, String str, SharePackage sharePackage, RefContent refContent, String str2, IImShareCallback iImShareCallback, ITipParams iTipParams) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        return C1845760y1T.LJFF(contactList, str, sharePackage, refContent, iImShareCallback, iTipParams);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIJL(Activity activity, String scene, String toastCode, long j, String extra, SkyEyeContentConfig config, String launchFrom) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        C20543415Kb.LIZ(activity, scene, toastCode, j, extra, config, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJIJIIJI(final Context context, long j, SharePackage sharePackage, ShowType showType, final boolean z, boolean z2, final EnterRelationParams.GroupTypeFilter groupTypeFilter, final String str, String str2) {
        final List listMutableListOf;
        char c;
        int i;
        IMContactSelectDataConfig iMContactSelectDataConfigLJI;
        Bundle extras;
        String string;
        SharePackage sharePackage2 = sharePackage;
        final String str3 = str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        C1839930xs4.LJIILIIL(sharePackage2, true);
        final ContactParams.Builder builder = new ContactParams.Builder();
        SearchParams.Builder builder2 = new SearchParams.Builder();
        C1839930xs4.LJIIL(builder2, true, new ALambdaS867S0100000_36(builder2, 394));
        builder2.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lqw
            public Disposable LIZ;

            @Override // X.InterfaceC383400Etr
            public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                this.LIZ = Observable.create(new AOSubscribeS7S1110000_13(groupTypeFilter, keyword, z, 0)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((LegacyService$startContactSelectFragmentForShare$enterParams$2$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForShare$enterParams$2$doSearch$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                        List<IMContact> list2 = list;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                    }
                }, 26)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForShare$enterParams$2$doSearch$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                        searchCallback.invoke(keyword, list, null);
                        return Unit.INSTANCE;
                    }
                }, 73), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForShare$enterParams$2$doSearch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        searchCallback.invoke(keyword, null, th);
                        return Unit.INSTANCE;
                    }
                }, 73));
            }
        };
        builder.LIZ.LJI = builder2.build();
        if (sharePackage2 != null && (extras = sharePackage2.getExtras()) != null && (string = extras.getString("im_share_notice_text")) != null && string.length() != 0) {
            DuxTextView duxTextView = new DuxTextView(context, null, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-1, (int) DuxUnitExtensionKt.dp2px(20.0f)));
            duxTextView.setText(string);
            IMViewExtKt.LJFF(duxTextView, (int) DuxUnitExtensionKt.dp2px(16.0f));
            duxTextView.setTextSize(1, 13.0f);
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) context).getResources(), R.color.__res_0x7f060198));
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Pair(duxTextView, 0));
        } else {
            listMutableListOf = null;
        }
        C1839930xs4.LJIIJ(builder, context);
        C1839930xs4.LJIIJJI(builder, true, new ALambdaS867S0100000_36(builder, 395));
        C1840470xsw.LIZ(builder, context, false, AFLambdaS394S0000000_36.get$arr$(75), new Function2<List<EnterRelationEntrance>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForShare$enterParams$3$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<EnterRelationEntrance> list, Boolean bool) {
                List<EnterRelationEntrance> list2 = list;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(list2, "list");
                if (!z) {
                    InterfaceC1838950xqU interfaceC1838950xqUCreate = C1838840xqJ.LIZIZ.create();
                    C1838280xpP c1838280xpP = new C1838280xpP();
                    c1838280xpP.LJIILIIL = ABTestSelectPanelUIRefactor.LIZ();
                    CreateGroupParams createGroupParamsLIZ = c1838280xpP.LIZ();
                    Pair[] pairArr = new Pair[2];
                    String str4 = str;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    pairArr[0] = TuplesKt.to("enter_from", str4);
                    String str6 = str3;
                    if (str6 != null) {
                        str5 = str6;
                    }
                    pairArr[1] = TuplesKt.to("enter_method", str5);
                    list2.add(C1838960xqV.LIZIZ(interfaceC1838950xqUCreate, createGroupParamsLIZ, null, null, zBooleanValue, MapsKt__MapsKt.hashMapOf(pairArr), 6));
                } else {
                    builder.LIZ.LJIJJLI = true;
                }
                return Unit.INSTANCE;
            }
        }, null, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.internal.LegacyService$startContactSelectFragmentForShare$enterParams$3$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (!z) {
                    ContactParams.Builder builder3 = builder;
                    EnterRelationEntrance[] enterRelationEntranceArr = new EnterRelationEntrance[1];
                    InterfaceC1838950xqU interfaceC1838950xqUCreate = C1838840xqJ.LIZIZ.create();
                    Pair[] pairArr = new Pair[2];
                    String str4 = str;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    pairArr[0] = TuplesKt.to("enter_from", str4);
                    String str6 = str3;
                    if (str6 != null) {
                        str5 = str6;
                    }
                    pairArr[1] = TuplesKt.to("enter_method", str5);
                    enterRelationEntranceArr[0] = C1838960xqV.LIZIZ(interfaceC1838950xqUCreate, null, null, null, false, MapsKt__MapsKt.hashMapOf(pairArr), 15);
                    builder3.LIZ(new EntranceParams(CollectionsKt__CollectionsKt.mutableListOf(enterRelationEntranceArr), listMutableListOf, false, 4, null));
                } else {
                    builder.LIZ(new EntranceParams(null, listMutableListOf, false, 5, null));
                }
                return Unit.INSTANCE;
            }
        }, 18);
        ListParams.Builder builder3 = new ListParams.Builder();
        ShowType showType2 = ShowType.SHORT_NEW;
        if (showType != showType2) {
            showType2 = ShowType.SHORT;
        }
        builder3.showType(showType2);
        builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder3.chatIconLocation("more_share");
        if (ABTestSelectPanelUIRefactor.LIZ()) {
            ContactSelectHelper.LIZ.getClass();
            c = 0;
            iMContactSelectDataConfigLJI = ShareConfigRepo.LIZLLL(ContactSelectHelper.LIZIZ, z, z2, false, null, groupTypeFilter, sharePackage2, false, false, false, false, 3992);
            i = 1;
        } else {
            c = 0;
            ContactSelectHelper.LIZ.getClass();
            i = 1;
            iMContactSelectDataConfigLJI = ShareConfigRepo.LJI(ContactSelectHelper.LIZIZ, z, z2, groupTypeFilter, sharePackage2, 408);
        }
        builder3.contactListConfig(iMContactSelectDataConfigLJI);
        C1839930xs4.LJII(builder3, true, true);
        C1839930xs4.LIZIZ(builder3, i);
        builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xsA
            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZJ(boolean z3) {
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
                Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                C1839930xs4.LJFF(panelEvent, true);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                return C1839930xs4.LJI(context, panelEventBeforeInterceptor, false, 12);
            }
        });
        builder.LIZIZ(builder3.build());
        if (sharePackage2 != null) {
            BaseContent.wrapForward(C1841940xvJ.LIZ(sharePackage2), j);
        } else {
            sharePackage2 = null;
        }
        builder.LIZ.LJIIZILJ = sharePackage2;
        Pair[] pairArr = new Pair[i];
        if (str3 == null) {
            str3 = "";
        }
        pairArr[c] = TuplesKt.to("enter_method", str3);
        builder.LIZJ(MapsKt__MapsKt.hashMapOf(pairArr));
        ContactParams contactParamsBuild = builder.build();
        int i2 = ContactSelectFragment.L1;
        C1840390xso.LIZ((FragmentActivity) context, contactParamsBuild);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.ILegacyService
    public final void LJJJJIZL(final Activity activity, final String interventionCode, final String bizScene, final ImSecurityInterventionConfig config, final ImSecuritySkyEyeConversationSettingsConfig skyEyeInfo, final String oppoUserId, final long j, final boolean z, final String str, String launchFrom) {
        Intrinsics.checkNotNullParameter(interventionCode, "interventionCode");
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(skyEyeInfo, "skyEyeInfo");
        Intrinsics.checkNotNullParameter(oppoUserId, "oppoUserId");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        final String str2 = "";
        if (config.LIZ() != null) {
            AudioConfig audioConfigLIZ = config.LIZ();
            Intrinsics.checkNotNull(audioConfigLIZ);
            if (!TextUtils.isEmpty(audioConfigLIZ.LIZIZ())) {
                AudioConfig audioConfigLIZ2 = config.LIZ();
                Intrinsics.checkNotNull(audioConfigLIZ2);
                String strLIZ = C1746310vR4.LIZ(audioConfigLIZ2.LIZIZ());
                if (new File(strLIZ).exists()) {
                    C15K9.LIZ(activity, interventionCode, bizScene, config, skyEyeInfo, oppoUserId, j, z, str, strLIZ);
                    return;
                }
                C1746320vR5 c1746320vR5LIZJ = C1746320vR5.LIZJ();
                AudioConfig audioConfigLIZ3 = config.LIZ();
                Intrinsics.checkNotNull(audioConfigLIZ3);
                c1746320vR5LIZJ.LIZIZ(audioConfigLIZ3.LIZIZ(), new InterfaceC1746370vRA(activity, interventionCode, bizScene, config, skyEyeInfo, oppoUserId, j, z, str, str2) { // from class: X.0xyq
                    public final /* synthetic */ Activity a;
                    public final /* synthetic */ String b;
                    public final /* synthetic */ String c;
                    public final /* synthetic */ ImSecurityInterventionConfig d;
                    public final /* synthetic */ ImSecuritySkyEyeConversationSettingsConfig e;
                    public final /* synthetic */ String f;
                    public final /* synthetic */ long g;
                    public final /* synthetic */ boolean h;
                    public final /* synthetic */ String i;

                    @Override // X.InterfaceC1746370vRA
                    public final void LIZIZ(double d) {
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void LIZJ(C558620Lon c558620Lon) {
                        C15K9.LIZ(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, null);
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void onSuccess(String str3, UrlModel urlModel) {
                        C15K9.LIZ(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, str3);
                    }
                });
                return;
            }
        }
        C15K9.LIZ(activity, interventionCode, bizScene, config, skyEyeInfo, oppoUserId, j, z, str, null);
    }
}
