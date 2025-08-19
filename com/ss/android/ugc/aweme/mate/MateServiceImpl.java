package com.ss.android.ugc.aweme.mate;

import X.C01B1;
import X.C028G;
import X.C035V;
import X.C0G0D;
import X.C0VSS;
import X.C104F;
import X.C10YW;
import X.C118W;
import X.C11B7;
import X.C1363130lT2;
import X.C19357210hT;
import X.C19362310iI;
import X.C19391710n2;
import X.C1DCZ;
import X.C21629519e6;
import X.C786302vS;
import X.InterfaceC1291470jbS;
import X.InterfaceC19311610a7;
import X.InterfaceC19357410hV;
import X.InterfaceC19379810l7;
import X.InterfaceC19380410lD;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.AComparatorS55S0000000_1;
import Y.ADListenerS719S0100000_38;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.follow.AddButtonType;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.friends.experiment.MateExperimentSyncIntercept;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListFileCache;
import com.ss.android.ugc.aweme.friends.service.MateRelationBtn;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.mate.add.dialog.AddMateDialogPanel;
import com.ss.android.ugc.aweme.mate.add.dialog.AddMateEditText;
import com.ss.android.ugc.aweme.mate.add.dialog.AddMatePanelType;
import com.ss.android.ugc.aweme.mate.common.MPFMateHotSwitchComponent;
import com.ss.android.ugc.aweme.mate.experiment.EnableMateForMusicianSetting;
import com.ss.android.ugc.aweme.mate.experiment.MateDynamicStatusKeva;
import com.ss.android.ugc.aweme.mate.experiment.MateEnableExperiment;
import com.ss.android.ugc.aweme.mate.experiment.MateExpValueWsObserver;
import com.ss.android.ugc.aweme.mate.experiment.MateForwardAppliedStatusExp;
import com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene;
import com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider;
import com.ss.android.ugc.aweme.mate.managepage.MateManagePageActivity;
import com.ss.android.ugc.aweme.mate.repo.MateReportRepo;
import com.ss.android.ugc.aweme.mate.storytab.MateCustomDialogPanelView;
import com.ss.android.ugc.aweme.mate.storytab.StoryTabMateFooterSettings;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS115S0400000_38;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public final class MateServiceImpl implements IMateService {
    public static volatile MateServiceImpl LIZ;

    public static MateServiceImpl LJJIIJ() {
        if (LIZ == null) {
            synchronized (MateServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MateServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final InterfaceC19311610a7 LJI() {
        return new InterfaceC19311610a7() { // from class: X.10aU
            @Override // X.InterfaceC19311610a7
            public final boolean LIZIZ() {
                Lazy lazy = MateForwardAppliedStatusExp.LIZ;
                boolean zBooleanValue = ((Boolean) MateForwardAppliedStatusExp.LIZ.getValue()).booleanValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isMateForwardAppliedStatusEnable called, result: ");
                sb.append(zBooleanValue);
                RelationLog.i("Social_Friends_AddMateService", StringBuilderCache.release(sb));
                return zBooleanValue;
            }

            @Override // X.InterfaceC19311610a7
            public final void LIZJ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateApplyMsg called, msg: ");
                sb.append(msg);
                RelationLog.i("Social_Friends_AddMateService", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateApplyMsg, msg: ");
                sb2.append(msg);
                RelationLog.i("Social_Friends_MateApplyKeva", StringBuilderCache.release(sb2));
                Keva kevaLIZIZ = C391320FFv.LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("apply_msg_");
                sb3.append(AccountProxyService.userService().getCurUserId());
                kevaLIZIZ.storeString(StringBuilderCache.release(sb3), msg);
            }

            @Override // X.InterfaceC19311610a7
            public final void LIZ(FragmentActivity activity, User user, String enterFrom, C19312110aC c19312110aC) throws Resources.NotFoundException {
                String uid;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("triggerRemarkPanel called, user: ");
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                sb.append(uid);
                sb.append(", enterFrom: ");
                sb.append(enterFrom);
                RelationLog.i("Social_Friends_AddMateService", StringBuilderCache.release(sb));
                if (user == null) {
                    return;
                }
                C19313810aT c19313810aT = new C19313810aT(activity);
                c19313810aT.LIZIZ(user, enterFrom, null, null);
                RelationLog.i(c19313810aT.u, "setRemarkMode called");
                DuxTextView duxTextView = c19313810aT.h;
                if (duxTextView != null) {
                    ViewExtensionsKt.makeGone(duxTextView);
                }
                AddMateEditText addMateEditText = c19313810aT.i;
                if (addMateEditText != null) {
                    ViewExtensionsKt.makeGone(addMateEditText);
                }
                ViewGroup viewGroup = c19313810aT.b;
                if (viewGroup != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewGroup);
                }
                DuxTextView duxTextView2 = c19313810aT.f;
                if (duxTextView2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView2);
                }
                DuxTextView duxTextView3 = c19313810aT.g;
                if (duxTextView3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView3);
                }
                DuxTextView duxTextView4 = c19313810aT.j;
                if (duxTextView4 != null) {
                    duxTextView4.setText("设置备注");
                }
                MateButton mateButton = c19313810aT.n;
                if (mateButton != null) {
                    mateButton.setText("完成");
                }
                c19313810aT.LIZ();
                C1463705hQ c1463705hQ = new C1463705hQ(activity, AddMatePanelType.REMARK);
                c1463705hQ.setForceSupportSwipeToClose(true);
                AddMateDialogPanel addMateDialogPanel = new AddMateDialogPanel();
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                builder.LJ = c19313810aT;
                builder.LIZLLL = c1463705hQ;
                builder.LJIIJJI = new ADListenerS719S0100000_38(c19312110aC, 3);
                builder.LJIILL = true;
                builder.LJIIIZ = true;
                builder.LIZ = DuxUnitExtensionKt.LIZIZ(activity);
                if (ABManager.getInstance().getBooleanValue(true, "mate_apply_auto_show_keyboard", 31744, true)) {
                    RelationLog.i("Social_Friends_AddMateService", "triggerRemarkPanel AddMateKeyboardShowExp enabled");
                    addMateDialogPanel.setInitInputView(c19313810aT.getInitFocusView());
                }
                addMateDialogPanel.setPanelConfig(builder);
                addMateDialogPanel.setPanelHeader(builder.LIZLLL);
                addMateDialogPanel.setRemoveMinHeight(builder.LJIILL);
                addMateDialogPanel.setOnDismissListener(builder.LJIIJJI);
                addMateDialogPanel.setClipTopCorner(builder.LJIIIZ);
                addMateDialogPanel.setMaxPanelHeight(builder.LIZ);
                c19313810aT.setSubmitAction(new ALambdaS511S0200000_38(c19312110aC, addMateDialogPanel, 82));
                ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(addMateDialogPanel, 418);
                RelationLog.i(c1463705hQ.LJIIJJI, "setCloseClickAction called");
                View view = c1463705hQ.LJIIJ;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(view, c1463705hQ, aLambdaS869S0100000_38, 122));
                }
                addMateDialogPanel.setShowAction(new ALambdaS860S0100000_29(c19313810aT, 449));
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                if (!supportFragmentManager.isDestroyed()) {
                    RelationLog.i("Social_Friends_AddMateService", "triggerRemarkPanel showing panel");
                    addMateDialogPanel.show(supportFragmentManager, "remark_panel");
                    c19312110aC.LIZIZ();
                }
            }

            @Override // X.InterfaceC19311610a7
            public final void LIZLLL(FragmentActivity activity, User user, String enterFrom, String chatType, String conversationId, C19312010aB c19312010aB) throws Resources.NotFoundException {
                String uid;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(chatType, "chatType");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("triggerAddMatePanel called, user: ");
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                sb.append(uid);
                sb.append(", enterFrom: ");
                sb.append(enterFrom);
                sb.append(", chatType: ");
                sb.append(chatType);
                sb.append(", conversationId: ");
                sb.append(conversationId);
                RelationLog.i("Social_Friends_AddMateService", StringBuilderCache.release(sb));
                if (user == null) {
                    return;
                }
                C19313810aT c19313810aT = new C19313810aT(activity);
                c19313810aT.LIZIZ(user, enterFrom, chatType, conversationId);
                C1463705hQ c1463705hQ = new C1463705hQ(activity, AddMatePanelType.ADD);
                c1463705hQ.setForceSupportSwipeToClose(true);
                AddMateDialogPanel addMateDialogPanel = new AddMateDialogPanel();
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                builder.LJ = c19313810aT;
                builder.LIZLLL = c1463705hQ;
                builder.LJIIJJI = new ADListenerS719S0100000_38(c19312010aB, 2);
                builder.LJIILL = true;
                builder.LJIIIZ = true;
                builder.LIZ = DuxUnitExtensionKt.LIZIZ(activity);
                if (ABManager.getInstance().getBooleanValue(true, "mate_apply_auto_show_keyboard", 31744, true)) {
                    RelationLog.i("Social_Friends_AddMateService", "triggerAddMatePanel AddMateKeyboardShowExp enabled");
                    addMateDialogPanel.setInitInputView(c19313810aT.getInitFocusView());
                    addMateDialogPanel.setShowKeyboard(true);
                }
                addMateDialogPanel.setPanelConfig(builder);
                addMateDialogPanel.setPanelHeader(builder.LIZLLL);
                addMateDialogPanel.setRemoveMinHeight(builder.LJIILL);
                addMateDialogPanel.setOnDismissListener(builder.LJIIJJI);
                addMateDialogPanel.setClipTopCorner(builder.LJIIIZ);
                addMateDialogPanel.setMaxPanelHeight(builder.LIZ);
                c19313810aT.setSubmitAction(new ALambdaS511S0200000_38(c19312010aB, addMateDialogPanel, 81));
                ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(addMateDialogPanel, 417);
                RelationLog.i(c1463705hQ.LJIIJJI, "setCloseClickAction called");
                View view = c1463705hQ.LJIIJ;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(view, c1463705hQ, aLambdaS869S0100000_38, 122));
                }
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                if (!supportFragmentManager.isDestroyed()) {
                    RelationLog.i("Social_Friends_AddMateService", "triggerAddMatePanel showing panel");
                    addMateDialogPanel.show(supportFragmentManager, "add_mate_panel");
                    c19312010aB.LIZIZ();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final C104F LJIILL() {
        return MateReportRepo.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final C11B7 LJIJ() {
        return new C11B7() { // from class: X.11B5
            @Override // X.C11B7
            public final boolean LIZIZ(AddMateBannerScene scene) {
                boolean z;
                Intrinsics.checkNotNullParameter(scene, "scene");
                ServiceManager.get();
                Set setCom_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider = MonsterSingleTon.com_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider(false);
                if (setCom_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider == null) {
                    return false;
                }
                if ((setCom_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider instanceof Collection) && setCom_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = setCom_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider.iterator();
                    while (it.hasNext()) {
                        if (((ISocialTipBannerProvider) it.next()).LIZ(scene)) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
                if (Boolean.valueOf(z) == null) {
                    return false;
                }
                return true;
            }

            @Override // X.C11B7
            public final C11B6 LIZ(Context context, AddMateBannerScene scene) {
                List listSortedWith;
                Object next;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(scene, "scene");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createWidget ");
                sb.append(scene);
                RelationLog.i("add_mate_banner", StringBuilderCache.release(sb));
                ServiceManager.get();
                Set setCom_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider = MonsterSingleTon.com_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider(false);
                if (setCom_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider == null || (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(setCom_ss_android_ugc_aweme_mate_guide_ISocialTipBannerProvider, new AComparatorS55S0000000_1(26))) == null) {
                    return null;
                }
                Iterator it = listSortedWith.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ISocialTipBannerProvider) next).LIZ(scene)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ISocialTipBannerProvider iSocialTipBannerProvider = (ISocialTipBannerProvider) next;
                if (iSocialTipBannerProvider == null) {
                    return null;
                }
                return iSocialTipBannerProvider.LIZIZ(context, scene);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final InterfaceC19379810l7 LJJ() {
        return new InterfaceC19379810l7() { // from class: X.10l8
            @Override // X.InterfaceC19379810l7
            public final C19379610l5 getSettings() {
                return (C19379610l5) StoryTabMateFooterSettings.LIZIZ.getValue();
            }

            /* JADX WARN: Type inference failed for: r1v7, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
            @Override // X.InterfaceC19379810l7
            public final void LIZ(Context context, C19379710l6 config) {
                FragmentManager supportFragmentManager;
                String strLIZJ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                final C19380010l9 c19380010l9 = new C19380010l9();
                Function1<? super View, Unit> function1 = config.LIZ;
                FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
                if (fragmentActivityTryAsFragmentActivity != null && (supportFragmentManager = fragmentActivityTryAsFragmentActivity.getSupportFragmentManager()) != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    C19379610l5 c19379610l5 = (C19379610l5) StoryTabMateFooterSettings.LIZIZ.getValue();
                    if (TiktokSkinHelper.isNightMode()) {
                        strLIZJ = c19379610l5.LIZIZ();
                    } else {
                        strLIZJ = c19379610l5.LIZJ();
                    }
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    C19380210lB c19380210lB = new C19380210lB(c19379610l5.LJ(), BrandService.INSTANCE.getString(c19379610l5.LIZLLL()), strLIZJ);
                    MateCustomDialogPanelView mateCustomDialogPanelView = new MateCustomDialogPanelView(context);
                    mateCustomDialogPanelView.LIZIZ(new ALambdaS261S0300000_38(c19380010l9, (C19380010l9) booleanRef, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<DialogFragment>) 20));
                    String strLIZ = c19379610l5.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    mateCustomDialogPanelView.LIZJ(strLIZ, new ALambdaS115S0400000_38(c19380010l9, (C19380010l9) booleanRef, (Ref.BooleanRef) function1, (Function1<? super View, Unit>) objectRef, (Ref.ObjectRef<DialogFragment>) 10));
                    mateCustomDialogPanelView.LIZ(c19380210lB);
                    BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, new ACListenerS40S0100000_2(objectRef, 3101), null, true, false, 20, null);
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    builder.content(mateCustomDialogPanelView);
                    builder.autoSwitchDayNight(true);
                    builder.allowHeaderFloating(true);
                    builder.header(basicPanelDefaultHeader);
                    DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: X.10lA
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            RelationLog.i("mate_log", "onDismissListener");
                            if (!booleanRef.element) {
                                c19380010l9.getClass();
                                C19380010l9.LIZ("click_x");
                            }
                        }
                    };
                    builder.getClass();
                    builder.LJIIJJI = onDismissListener;
                    builder.LJJIIZ = new ACListenerS40S0100000_2(objectRef, 3100);
                    ?? Build = builder.build();
                    objectRef.element = Build;
                    Build.show(supportFragmentManager, "story_tab_add_mate");
                    C19380010l9.LIZ("show");
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final InterfaceC19357410hV LJJIFFI() {
        return new InterfaceC19357410hV() { // from class: X.10hS
            @Override // X.InterfaceC19357410hV
            public final void LIZ(C19357210hT mobParams, Function0<? extends Map<String, String>> block) {
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                Intrinsics.checkNotNullParameter(block, "block");
                LJI(mobParams, "impression", block);
            }

            @Override // X.InterfaceC19357410hV
            public final void LIZJ(C19357210hT mobParams, Function0<? extends Map<String, String>> block) {
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                Intrinsics.checkNotNullParameter(block, "block");
                LJI(mobParams, "delete", block);
            }

            @Override // X.InterfaceC19357410hV
            public final void LIZLLL(C19357210hT mobParams, Function0<? extends Map<String, String>> block) {
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                Intrinsics.checkNotNullParameter(block, "block");
                LJI(mobParams, "add_friend", block);
            }

            @Override // X.InterfaceC19357410hV
            public final void LIZIZ(C19357210hT mobParams, Function0<? extends Map<String, String>> block) {
                Object obj;
                String aid;
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                Intrinsics.checkNotNullParameter(block, "block");
                Pair[] pairArr = new Pair[13];
                pairArr[0] = TuplesKt.to("enter_from", "others_homepage");
                pairArr[1] = TuplesKt.to("previous_page", mobParams.LJFF);
                pairArr[2] = TuplesKt.to("card_type", mobParams.LJI);
                String uid = mobParams.LIZ.getUid();
                String str = "";
                if (uid == null) {
                    uid = "";
                }
                pairArr[3] = TuplesKt.to("rec_uid", uid);
                pairArr[4] = TuplesKt.to("impr_order", String.valueOf(mobParams.LJII));
                pairArr[5] = TuplesKt.to("recommend_type", String.valueOf(mobParams.LJIIIZ));
                boolean zLIZIZ = C1748690vUu.LIZIZ(mobParams.LIZ.getAwemeList());
                String str2 = ProfileManager.VERSION;
                if (!zLIZIZ) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[6] = TuplesKt.to("contains_post", obj);
                String recommendReason = mobParams.LIZ.getRecommendReason();
                if (recommendReason == null) {
                    recommendReason = "";
                }
                pairArr[7] = TuplesKt.to("rec_reason", recommendReason);
                pairArr[8] = TuplesKt.to("relation_tag", String.valueOf(C19315910ao.LIZ(mobParams.LIZ)));
                pairArr[9] = TuplesKt.to("hide_rec_follow_button", String.valueOf(mobParams.LJIIIIZZ));
                if (!FamiliarStoryFlowService.INSTANCE.isNewStoryFlowEnable()) {
                    str2 = "0";
                }
                pairArr[10] = TuplesKt.to("is_waterfall_flow", str2);
                String strLIZ = C19294910Tw.LIZ(mobParams.LIZ);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                pairArr[11] = TuplesKt.to("request_id", strLIZ);
                Aweme aweme = mobParams.LJIIJJI;
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    str = aid;
                }
                pairArr[12] = TuplesKt.to("group_id", str);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                mapMutableMapOf.putAll(block.invoke());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_from_card", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.mate.mob.MateMobHelper", "com.ss.android.ugc.aweme.mate.mob.MateMobHelper", "mobFriendFromCard", "(Lcom/ss/android/ugc/aweme/mate/mob/MateMobParams;Lkotlin/jvm/functions/Function0;)V", "0");
            }

            @Override // X.InterfaceC19357410hV
            public final void LJFF(C19357210hT mobParams, String enterMethod, Function0<? extends Map<String, String>> block) {
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(block, "block");
                LJI(mobParams, "enter_profile", block);
            }

            @Override // X.InterfaceC19357410hV
            public final void LJ(C19357210hT mobParams, String enterMethod, Function0<? extends Map<String, String>> block) {
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(block, "block");
                EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
                enterPersonalDetailEvent.LJJLI = mobParams.LIZ.getUid();
                enterPersonalDetailEvent.LJLJLLL = String.valueOf(mobParams.LIZ.nowIcon);
                enterPersonalDetailEvent.LJLJJLL = C19315910ao.LIZ(mobParams.LIZ);
                String str = mobParams.LIZJ;
                enterPersonalDetailEvent.LIZJ = str;
                enterPersonalDetailEvent.LLIIJI = str;
                enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = mobParams.LJFF;
                enterPersonalDetailEvent.LJLIIIL = mobParams.LJI;
                enterPersonalDetailEvent.LJJLIIIIJ = mobParams.LIZ.getUid();
                enterPersonalDetailEvent.LJJJJIZL(enterMethod);
                enterPersonalDetailEvent.LJJLIIIJ = mobParams.LIZ.getRequestId();
                enterPersonalDetailEvent.LJLIL = mobParams.LJII;
                enterPersonalDetailEvent.LJLJI = mobParams.LIZ.getFollowerCount();
                enterPersonalDetailEvent.LJLILLLLZI = mobParams.LIZ.getRecommendReason();
                enterPersonalDetailEvent.appendExtraParams(block.invoke());
                enterPersonalDetailEvent.post();
                LJI(mobParams, "enter_profile", block);
            }

            public static void LJI(C19357210hT c19357210hT, String str, Function0 function0) {
                Object obj;
                Object obj2;
                String aid;
                Object obj3;
                if (C786302vS.LIZ() && Intrinsics.areEqual(c19357210hT.LJI, "big_card") && c19357210hT.LIZ.getButtonType() != AddButtonType.ADD_FRIEND.getType()) {
                    return;
                }
                Pair[] pairArr = new Pair[14];
                pairArr[0] = TuplesKt.to("event_type", str);
                pairArr[1] = TuplesKt.to("enter_from", c19357210hT.LIZJ);
                pairArr[2] = TuplesKt.to("card_type", c19357210hT.LJI);
                String uid = c19357210hT.LIZ.getUid();
                if (uid == null) {
                    uid = "";
                }
                pairArr[3] = TuplesKt.to("rec_uid", uid);
                pairArr[4] = TuplesKt.to("impr_order", String.valueOf(c19357210hT.LJII));
                pairArr[5] = TuplesKt.to("recommend_type", String.valueOf(c19357210hT.LJIIIZ));
                String recommendReason = c19357210hT.LIZ.getRecommendReason();
                if (recommendReason == null) {
                    recommendReason = "";
                }
                pairArr[6] = TuplesKt.to("rec_reason", recommendReason);
                pairArr[7] = TuplesKt.to("relation_tag", String.valueOf(C19315910ao.LIZ(c19357210hT.LIZ)));
                String str2 = "0";
                if (!C1748690vUu.LIZIZ(c19357210hT.LIZ.getAwemeList())) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[8] = TuplesKt.to("contains_post", obj);
                pairArr[9] = TuplesKt.to("hide_rec_follow_button", String.valueOf(c19357210hT.LJIIIIZZ));
                pairArr[10] = TuplesKt.to("previous_page", c19357210hT.LJFF);
                if (!FamiliarStoryFlowService.INSTANCE.isNewStoryFlowEnable()) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                pairArr[11] = TuplesKt.to("is_waterfall_flow", obj2);
                String strLIZ = C19294910Tw.LIZ(c19357210hT.LIZ);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                pairArr[12] = TuplesKt.to("request_id", strLIZ);
                Aweme aweme = c19357210hT.LJIIJJI;
                User author = null;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                pairArr[13] = TuplesKt.to("group_id", aid);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                if (c19357210hT.LJIIJJI != null) {
                    InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
                    Aweme aweme2 = c19357210hT.LJIIJJI;
                    if (aweme2 != null) {
                        author = aweme2.getAuthor();
                    }
                    if (!interfaceC19380410lDLIZ.LIZJ(author, "mobFriendCardEvent")) {
                        obj3 = "0";
                    } else {
                        obj3 = ProfileManager.VERSION;
                    }
                    mapMutableMapOf.put("is_real_relation", obj3);
                    Aweme aweme3 = c19357210hT.LJIIJJI;
                    if (aweme3 != null && aweme3.isStrangerStory == 1) {
                        str2 = ProfileManager.VERSION;
                    }
                    mapMutableMapOf.put("is_stranger_story", str2);
                }
                mapMutableMapOf.putAll((Map) function0.invoke());
                String str3 = c19357210hT.LJIIL;
                if (str3 != null && str3.length() != 0) {
                    try {
                        for (Map.Entry<String, JsonElement> entry : ((JsonObject) new Gson().fromJson(str3, JsonObject.class)).entrySet()) {
                            Intrinsics.checkNotNull(entry);
                            String key = entry.getKey();
                            String asString = entry.getValue().getAsString();
                            Intrinsics.checkNotNull(key);
                            if (asString == null) {
                                asString = "";
                            }
                            mapMutableMapOf.put(key, asString);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.mob.MateMobHelper", "appendTrackInfo", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (!Intrinsics.areEqual(c19357210hT.LJI, "follow_card")) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_card", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.mate.mob.MateMobHelper", "com.ss.android.ugc.aweme.mate.mob.MateMobHelper", "mobFriendCardEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/mate/mob/MateMobParams;Lkotlin/jvm/functions/Function0;)V", "0");
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIIIIZZ() {
        Map<String, Integer> map = MateEnableExperiment.LIZ;
        return MateEnableExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIIJ() {
        Map<String, Integer> map = MateEnableExperiment.LIZ;
        return MateEnableExperiment.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIILIIL() {
        return C035V.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIILJJIL() {
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final BaseComponent<ViewModel> LJIIZILJ() {
        return new MPFMateHotSwitchComponent();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final InterfaceC1291470jbS LJJI() {
        Map<Integer, String> map = MateExperimentSyncIntercept.LIZ;
        return new MateExperimentSyncIntercept();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJFF() {
        return ((Boolean) EnableMateForMusicianSetting.LIZ.getValue()).booleanValue();
    }

    public static boolean LJJIII() {
        Boolean boolValueOf;
        Intent intent;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null && (intent = topActivity.getIntent()) != null) {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra("story_feed_can_show_btn", false));
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJII() {
        Map<String, Integer> map = MateEnableExperiment.LIZ;
        if (C035V.LIZ()) {
            return MateEnableExperiment.LIZJ;
        }
        return ((Boolean) MateEnableExperiment.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJJII() {
        Map<String, Integer> map = MateEnableExperiment.LIZ;
        if (MateEnableExperiment.LIZ() && SettingsManager.getInstance().getBooleanValue("enable_story_account_visibility", true)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LIZ() {
        if (!LJIIIIZZ() || C786302vS.LIZ() || !StoryExpService.INSTANCE.isNewStoryFullScreenEnable() || !C118W.LIZIZ.LJFF() || !ABManager.getInstance().getBooleanValue(true, "insert_familiar_feed_mate_list_enabled", 31744, false)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final File LIZLLL() {
        File fileLIZIZ = FriendListFileCache.LIZIZ();
        if (fileLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileLIZIZ.getPath());
            sb.append(File.separator);
            sb.append("mate_list_cache");
            return new File(StringBuilderCache.release(sb));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final void LJ() {
        if (SettingsManager.getInstance().getBooleanValue("mate_fission_local_read_enable", false)) {
            MateExpValueWsObserver.LIZ.getClass();
            WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData((PsmIdentifier) MateExpValueWsObserver.LIZIZ.getValue(), (WsDataReceiveListener) MateExpValueWsObserver.LIZJ.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final int LJIIJJI() {
        Lazy lazy = MateDynamicStatusKeva.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mate_fission");
        sb.append(AccountProxyService.userService().getCurUserId());
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Keva) MateDynamicStatusKeva.LIZ.getValue()).getInt(key, 0);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LIZIZ() {
        if (C786302vS.LIZ()) {
            return false;
        }
        if ((!LJIIIIZZ() || C786302vS.LIZ() || !StoryExpService.INSTANCE.isNewStoryFullScreenEnable() || !C118W.LIZIZ.LJFF() || !ABManager.getInstance().getBooleanValue(true, "insert_familiar_feed_mate_card_enabled", 31744, false)) && (LJIIIIZZ() || !ABManager.getInstance().getBooleanValue(true, "insert_familiar_feed_mate_card_enabled", 31744, false))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIJJLI(Activity activity) {
        return activity instanceof MateManagePageActivity;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final List<MateRelationBtn> LIZJ(User user) {
        return C10YW.LIZIZ(user);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final void LJIIIZ(int i) {
        Lazy lazy = MateDynamicStatusKeva.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mate_fission");
        sb.append(AccountProxyService.userService().getCurUserId());
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key, "key");
        ((Keva) MateDynamicStatusKeva.LIZ.getValue()).storeInt(key, i);
        MateEnableExperiment.LIZ.put(AccountProxyService.userService().getCurUserId(), Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final File LJIIL(String relationName) {
        Intrinsics.checkNotNullParameter(relationName, "relationName");
        File fileLIZIZ = FriendListFileCache.LIZIZ();
        if (fileLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileLIZIZ.getPath());
            sb.append(File.separator);
            sb.append(relationName);
            return new File(StringBuilderCache.release(sb));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (aweme.getAwemeType() != 4020 && aweme.getAwemeType() != 4021 && (!C01B1.LIZ() || aweme.getAwemeType() != 4000)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final void LJIJI(LottieAnimationView lottieAnimationView, AnimatorSet animatorSet) {
        C1363130lT2.LIZ(lottieAnimationView, animatorSet);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIJJ(Aweme aweme, String str, String str2) {
        if (!Intrinsics.areEqual(str, "homepage_familiar") && !Intrinsics.areEqual(str, "homepage_hot") && !Intrinsics.areEqual(str, "others_homepage") && !Intrinsics.areEqual(str, "close_friends_moment")) {
            return false;
        }
        if (Intrinsics.areEqual(str, "others_homepage") && (!LJJIII() || aweme == null || !aweme.showAddMateBtn)) {
            return false;
        }
        if (Intrinsics.areEqual(str, "close_friends_moment")) {
            if (!LJJIII() || aweme == null || !aweme.showAddMateBtn) {
                return false;
            }
        } else if (aweme == null) {
            return false;
        }
        if (C19362310iI.LIZIZ.LJIIIIZZ() && aweme.getAwemeType() != 4020 && !RelationService.INSTANCE.isRecUserBigCard(aweme) && !C21629519e6.LJJJJLL(aweme)) {
            InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
            if (str2 == null) {
                str2 = "isMateRecommendVideo";
            }
            if (!interfaceC19380410lDLIZ.LJI(aweme.getAuthor(), str2) && (aweme.showAddMateBtn || aweme.recommendMate)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final void LJIILLIIL(Context context, C19357210hT mobParams, String toProfileEnterMethod, boolean z) {
        int i;
        int order;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(toProfileEnterMethod, "toProfileEnterMethod");
        if (context == null) {
            return;
        }
        Boolean boolValueOf = null;
        if (!(context instanceof Activity)) {
            context = AppMonitor.INSTANCE.getCurrentActivity();
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/");
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("uid", mobParams.LIZ.getUid());
        c0vss.LIZ.putString("sec_user_id", mobParams.LIZ.getSecUid());
        c0vss.LIZ.putString("enter_from", mobParams.LIZJ);
        c0vss.LIZ.putString("extra_previous_page", mobParams.LIZJ);
        c0vss.LIZ.putString("extra_previous_page_position", mobParams.LJFF);
        c0vss.LIZ.putString("enter_method", toProfileEnterMethod);
        c0vss.LIZ.putString("second_previous_page", mobParams.LJFF);
        c0vss.LIZ.putInt("need_track_compare_recommend_reason", 1);
        c0vss.LIZ.putString("enter_from_request_id", mobParams.LIZ.getRequestId());
        User user = mobParams.LIZ;
        if (user != null && user.getRelationClientStruct().getRecommendUserCellType() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        c0vss.LIZ.putInt("from_recommend_card", i);
        c0vss.LIZ.putString("mate_card_type", mobParams.LJI);
        c0vss.LIZ.putString("previous_recommend_reason", C19391710n2.LIZIZ.LJJIIJ(mobParams.LIZ));
        c0vss.LIZ.putString("recommend_from_type", "list");
        c0vss.LIZ.putInt("follow_from_type_pre", mobParams.LIZLLL);
        c0vss.LIZ.putInt("follow_scene_from_type", mobParams.LJ);
        c0vss.LIZ.putString("card_type", mobParams.LJI);
        RecLargeCardUserExtra recLargeCardUserExtra = mobParams.LIZ.getRecLargeCardUserExtra();
        if (recLargeCardUserExtra != null) {
            boolValueOf = Boolean.valueOf(recLargeCardUserExtra.isNextCard());
        }
        c0vss.LIZ.putBoolean("is_next_card", C0G0D.LIZLLL(boolValueOf));
        RecLargeCardUserExtra recLargeCardUserExtra2 = mobParams.LIZ.getRecLargeCardUserExtra();
        if (recLargeCardUserExtra2 != null) {
            order = recLargeCardUserExtra2.getOrder();
        } else {
            order = 0;
        }
        c0vss.LIZ.putInt("impl_order_from_recommend_card", order);
        c0vss.LIZ.putInt("fans_count_from_recommend_card", mobParams.LIZ.getFollowerCount());
        c0vss.LIZ.putInt("is_now", mobParams.LIZ.nowIcon);
        if (z) {
            c0vss.LIZIZ("original_url", C028G.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("tpsa_biz_scene", "story_social"), TuplesKt.to("enter_method", toProfileEnterMethod))));
        }
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
    }
}
