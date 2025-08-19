package kotlin.jvm.internal;

import X.AbstractC1852350yC6;
import X.C0BII;
import X.C0P0B;
import X.C0RSW;
import X.C10XR;
import X.C1668590tPi;
import X.C1814130xCS;
import X.C1814770xDU;
import X.C1814820xDZ;
import X.C1815250xEG;
import X.C1817510xHu;
import X.C1821510xOM;
import X.C1822560xQ3;
import X.C1822910xQc;
import X.C1822970xQi;
import X.C1823170xR2;
import X.C1824140xSb;
import X.C1824440xT5;
import X.C1825260xUP;
import X.C1826680xWh;
import X.C1826690xWi;
import X.C1829910xbu;
import X.C1833540xhl;
import X.C1840240xsZ;
import X.C1846380y2T;
import X.C1852440yCF;
import X.C575850MbU;
import X.C963210b40;
import X.InterfaceC1649706Rg;
import X.InterfaceC1821500xOL;
import X.InterfaceC1822790xQQ;
import X.InterfaceC1823710xRu;
import X.InterfaceC1825350xUY;
import X.InterfaceC1838970xqW;
import X.InterfaceC1852290yC0;
import Y.AUListenerS59S0400000_1;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.livecore.config.CommonParams;
import com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.business.newlivecore.XrOutputOperator;
import com.bytedance.android.xr.floating.XrFloatingWindow;
import com.bytedance.android.xr.fusion.view.GroupMemberDisplayDelegate;
import com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher;
import com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.VoipRoomCore;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.model.XRStickerActionType;
import com.bytedance.android.xr.interaction.model.XRStickerReplyReason;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentGroupChatHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentSelectPublicGroupOtherGroupItemView;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.ForceRefreshEvent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import com.ss.android.ugc.aweme.sticker.generic.view.page.GenericEffectCategoryPagerView;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.StickerCategoryPagerView;
import com.ss.android.ugc.aweme.vh.HViewHolder;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.bytertc.engine.VideoStreamDescription;
import com.ss.bytertc.engine.video.VideoCaptureConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS155S0400000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0400000_36(C1829910xbu c1829910xbu, List list, DiffUtil.DiffResult diffResult, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l3 = c1829910xbu;
        this.l2 = list;
        this.l1 = diffResult;
        this.l0 = runnable;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS155S0400000_36(android.view.View r3, com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI r4, android.view.View r5, android.view.View r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            switch(r7) {
                case 15: goto L13;
                case 16: goto L13;
                case 17: goto L5;
                case 18: goto L13;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l2 = r3
            r1.l3 = r4
            r1.l1 = r5
            r1.l0 = r6
            r0 = 0
        Lf:
            r1.<init>(r0)
            return
        L13:
            r1 = r2
            r1.l1 = r3
            r1.l3 = r4
            r1.l2 = r5
            r1.l0 = r6
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS155S0400000_36.<init>(android.view.View, com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI, android.view.View, android.view.View, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0400000_36(XrCallingCoreImpl xrCallingCoreImpl, Integer num, Integer num2, Integer num3, int i) {
        super(0);
        this.$t = i;
        this.l3 = xrCallingCoreImpl;
        this.l2 = num;
        this.l1 = num2;
        this.l0 = num3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0400000_36(XrFloatingWindow.ControllerView controllerView, XrFloatingWindow xrFloatingWindow, MotionEvent motionEvent, C1815250xEG c1815250xEG, int i) {
        super(0);
        this.$t = i;
        this.l2 = controllerView;
        this.l3 = xrFloatingWindow;
        this.l1 = motionEvent;
        this.l0 = c1815250xEG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher, XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher2, Integer num, C1821510xOM c1821510xOM, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = xrVoipFloatWindowSceneDispatcher;
        this.l2 = xrVoipFloatWindowSceneDispatcher2;
        this.l1 = num;
        this.l0 = c1821510xOM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0400000_36(VoipRoomCore voipRoomCore, XrRoomInfo xrRoomInfo, RoomUpdateReason roomUpdateReason, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l3 = voipRoomCore;
        this.l1 = xrRoomInfo;
        this.l2 = roomUpdateReason;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0400000_36(LabelTabSessionListLogic labelTabSessionListLogic, TraceLog traceLog, IMSessionInteract iMSessionInteract, UpdateConversationInfo updateConversationInfo, int i) {
        super(0);
        this.$t = i;
        this.l3 = labelTabSessionListLogic;
        this.l2 = traceLog;
        this.l1 = iMSessionInteract;
        this.l0 = updateConversationInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(SearchShareListAdapter searchShareListAdapter, SearchShareListAdapter searchShareListAdapter2, IMContact iMContact, View view, Ref.ObjectRef<Aweme> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l3 = searchShareListAdapter;
        this.l1 = searchShareListAdapter2;
        this.l2 = iMContact;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0400000_36(IMContact iMContact, C575850MbU c575850MbU, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW, int i) {
        super(0);
        this.$t = i;
        this.l2 = iMContact;
        this.l3 = c575850MbU;
        this.l1 = bottomSheetDialog;
        this.l0 = interfaceC1838970xqW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0400000_36(IMConversation iMConversation, C575850MbU c575850MbU, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMConversation;
        this.l3 = c575850MbU;
        this.l2 = bottomSheetDialog;
        this.l0 = interfaceC1838970xqW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(StickerCategoryPagerView stickerCategoryPagerView, StickerCategoryPagerView stickerCategoryPagerView2, FragmentManager fragmentManager, C0RSW c0rsw, InterfaceC1825350xUY<?, Fragment> interfaceC1825350xUY) {
        super(0);
        this.$t = interfaceC1825350xUY;
        this.l3 = stickerCategoryPagerView;
        this.l1 = stickerCategoryPagerView2;
        this.l2 = fragmentManager;
        this.l0 = c0rsw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(HViewHolder hViewHolder, HViewHolder hViewHolder2, Iterable<? extends C1852440yCF> iterable, C0BII c0bii, UpdateStateFrom updateStateFrom) {
        super(0);
        this.$t = updateStateFrom;
        this.l3 = hViewHolder;
        this.l1 = hViewHolder2;
        this.l2 = iterable;
        this.l0 = c0bii;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        CommentGroupChatHelper.LIZIZ((Ref.BooleanRef) aLambdaS155S0400000_36.l3, (CommentSelectPublicGroupOtherGroupItemView) aLambdaS155S0400000_36.l0, (C1833540xhl) aLambdaS155S0400000_36.l1, (ForceRefreshEvent) aLambdaS155S0400000_36.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        MangoContactSelectHelper.LJIIJJI((IMConversation) aLambdaS155S0400000_36.l1, (C575850MbU) aLambdaS155S0400000_36.l3, (BottomSheetDialog) aLambdaS155S0400000_36.l2, (InterfaceC1838970xqW) aLambdaS155S0400000_36.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        MangoContactSelectHelper.LJIIJJI((IMContact) aLambdaS155S0400000_36.l2, (C575850MbU) aLambdaS155S0400000_36.l3, (BottomSheetDialog) aLambdaS155S0400000_36.l1, (InterfaceC1838970xqW) aLambdaS155S0400000_36.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        InterfaceC1821500xOL interfaceC1821500xOLLJIJI = ((XrVoipFloatWindowSceneDispatcher) aLambdaS155S0400000_36.l3).LJIJI();
        if (interfaceC1821500xOLLJIJI != null) {
            interfaceC1821500xOLLJIJI.LIZIZ((Integer) aLambdaS155S0400000_36.l2, (C1821510xOM) aLambdaS155S0400000_36.l1, (Function0) aLambdaS155S0400000_36.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        Long l = (Long) aLambdaS155S0400000_36.l0;
        List<Pair<Long, String>> uidList = (List) aLambdaS155S0400000_36.l3;
        Object obj = aLambdaS155S0400000_36.l1;
        Function0<Unit> function0 = (Function0) aLambdaS155S0400000_36.l2;
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        C1817510xHu.LIZLLL.LJIJ(l, uidList, obj, function0, new Integer[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        C1829910xbu c1829910xbu = (C1829910xbu) aLambdaS155S0400000_36.l3;
        List<? extends T> listUnmodifiableList = Collections.unmodifiableList((List) aLambdaS155S0400000_36.l2);
        Intrinsics.checkExpressionValueIsNotNull(listUnmodifiableList, "Collections.unmodifiableList(newList)");
        c1829910xbu.LIZJ = listUnmodifiableList;
        ((DiffUtil.DiffResult) aLambdaS155S0400000_36.l1).dispatchUpdatesTo(((C1829910xbu) aLambdaS155S0400000_36.l3).LIZLLL);
        Runnable runnable = (Runnable) aLambdaS155S0400000_36.l0;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        List<SessionInteract> listAssembleListData = ((LabelTabSessionListLogic) aLambdaS155S0400000_36.l3).assembleListData();
        LabelTabSessionListLogic labelTabSessionListLogic = (LabelTabSessionListLogic) aLambdaS155S0400000_36.l3;
        NoticeSessionUtilsKt.runOnMain(labelTabSessionListLogic, new ALambdaS62S0500000_36((TraceLog) aLambdaS155S0400000_36.l2, (TraceLog) aLambdaS155S0400000_36.l1, (IMSessionInteract) listAssembleListData, (List<? extends SessionInteract>) labelTabSessionListLogic, (LabelTabSessionListLogic) aLambdaS155S0400000_36.l0, (UpdateConversationInfo) 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        View view = (View) aLambdaS155S0400000_36.l1;
        if (view != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view);
        }
        View view2 = (View) aLambdaS155S0400000_36.l2;
        if (view2 != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view2);
        }
        View view3 = (View) aLambdaS155S0400000_36.l0;
        if (view3 != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        View view = (View) aLambdaS155S0400000_36.l1;
        if (view != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view);
        }
        View view2 = (View) aLambdaS155S0400000_36.l2;
        if (view2 != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view2);
        }
        View view3 = (View) aLambdaS155S0400000_36.l0;
        if (view3 != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        View view = (View) aLambdaS155S0400000_36.l2;
        if (view != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view);
        }
        View view2 = (View) aLambdaS155S0400000_36.l1;
        if (view2 != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view2);
        }
        View view3 = (View) aLambdaS155S0400000_36.l0;
        if (view3 != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        View view = (View) aLambdaS155S0400000_36.l1;
        if (view != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view);
        }
        View view2 = (View) aLambdaS155S0400000_36.l2;
        if (view2 != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view2);
        }
        View view3 = (View) aLambdaS155S0400000_36.l0;
        if (view3 != null) {
            ((TopOnlineUI) aLambdaS155S0400000_36.l3).resetScaleAnim(view3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        GenericEffectCategoryPagerView genericEffectCategoryPagerView = (GenericEffectCategoryPagerView) aLambdaS155S0400000_36.l3;
        FragmentManager fragmentManager = (FragmentManager) aLambdaS155S0400000_36.l1;
        GenericEffectDependency$Required requiredDependency = (GenericEffectDependency$Required) aLambdaS155S0400000_36.l2;
        GenericEffectDependency$Optional genericEffectDependency$Optional = genericEffectCategoryPagerView.c;
        genericEffectDependency$Optional.LJI = genericEffectCategoryPagerView.i.hide();
        IGenericEffectCategoryViewProvider categoryProvider = (IGenericEffectCategoryViewProvider) aLambdaS155S0400000_36.l0;
        genericEffectCategoryPagerView.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(categoryProvider, "categoryProvider");
        return new C1826680xWh(genericEffectCategoryPagerView, fragmentManager, requiredDependency, genericEffectDependency$Optional, genericEffectCategoryPagerView.d, genericEffectCategoryPagerView.e, categoryProvider);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        ((AudioManager) aLambdaS155S0400000_36.l0).unregisterAudioDeviceCallback((C1824440xT5) aLambdaS155S0400000_36.l1);
        XrOutputOperator xrOutputOperator = (XrOutputOperator) aLambdaS155S0400000_36.l3;
        LifecycleObserver lifecycleObserver = (LifecycleObserver) aLambdaS155S0400000_36.l2;
        xrOutputOperator.getClass();
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(lifecycleObserver);
        XrRtcLogger.LIZ.LJI("XrOutputOperator", "getWiredHeadset unregisterAudioDeviceCallback");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        StickerCategoryPagerView stickerCategoryPagerView = (StickerCategoryPagerView) aLambdaS155S0400000_36.l3;
        FragmentManager fragmentManager = (FragmentManager) aLambdaS155S0400000_36.l1;
        C0RSW requiredDependency = (C0RSW) aLambdaS155S0400000_36.l2;
        C1825260xUP c1825260xUP = stickerCategoryPagerView.c;
        c1825260xUP.LJFF = stickerCategoryPagerView.j.hide();
        InterfaceC1825350xUY categoryProvider = (InterfaceC1825350xUY) aLambdaS155S0400000_36.l0;
        stickerCategoryPagerView.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(categoryProvider, "categoryProvider");
        return new C1826690xWi(stickerCategoryPagerView, fragmentManager, requiredDependency, c1825260xUP, stickerCategoryPagerView.e, stickerCategoryPagerView.f, categoryProvider);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        ((VoipRoomCore) aLambdaS155S0400000_36.l3).LJIIZILJ((XrRoomInfo) aLambdaS155S0400000_36.l1);
        ((VoipRoomCore) aLambdaS155S0400000_36.l3).LJIILJJIL((XrRoomInfo) aLambdaS155S0400000_36.l1, (RoomUpdateReason) aLambdaS155S0400000_36.l2, (Boolean) aLambdaS155S0400000_36.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        List<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> listH2 = ((HViewHolder) aLambdaS155S0400000_36.l3).h2((Iterable) aLambdaS155S0400000_36.l1, true);
        if (listH2 != null) {
            C0BII c0bii = (C0BII) aLambdaS155S0400000_36.l2;
            UpdateStateFrom from = (UpdateStateFrom) aLambdaS155S0400000_36.l0;
            Iterator it = ((ArrayList) listH2).iterator();
            while (it.hasNext()) {
                AbstractC1852350yC6 abstractC1852350yC6 = (AbstractC1852350yC6) it.next();
                if (abstractC1852350yC6.LJIIIIZZ) {
                    if (C963210b40.LIZ && abstractC1852350yC6.LIZ) {
                        abstractC1852350yC6.LJJLIIIJJIZ();
                        abstractC1852350yC6.LIZ = false;
                    }
                    abstractC1852350yC6.LJJLIIIJL(c0bii, from);
                } else {
                    Intrinsics.checkNotNullParameter(from, "from");
                    if (!abstractC1852350yC6.LJIIIIZZ) {
                        abstractC1852350yC6.LJJLIIIJILLIZJL(from);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        if (((XrFloatingWindow.ControllerView) aLambdaS155S0400000_36.l2).getLastSingleClickTime() != 0) {
            CopyOnWriteArrayList<InterfaceC1823710xRu> copyOnWriteArrayList = ((XrFloatingWindow) aLambdaS155S0400000_36.l3).LIZJ;
            MotionEvent motionEvent = (MotionEvent) aLambdaS155S0400000_36.l1;
            C1815250xEG c1815250xEG = (C1815250xEG) aLambdaS155S0400000_36.l0;
            Iterator<InterfaceC1823710xRu> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().LJ(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()), c1815250xEG);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        Iterable iterable = (Iterable) aLambdaS155S0400000_36.l1;
        if (iterable != null) {
            HViewHolder hViewHolder = (HViewHolder) aLambdaS155S0400000_36.l3;
            UpdateStateFrom updateStateFrom = (UpdateStateFrom) aLambdaS155S0400000_36.l0;
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                List<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> listH2 = hViewHolder.h2(CollectionsKt__CollectionsJVMKt.listOf(it.next()), false);
                if (listH2 != null) {
                    Iterator it2 = ((ArrayList) listH2).iterator();
                    while (it2.hasNext()) {
                        AbstractC1852350yC6 abstractC1852350yC6 = (AbstractC1852350yC6) it2.next();
                        if (abstractC1852350yC6.LJIIIIZZ) {
                            abstractC1852350yC6.LJJJLL(updateStateFrom);
                            if (abstractC1852350yC6.LIZ) {
                                abstractC1852350yC6.LJJLIIIJJIZ();
                                abstractC1852350yC6.LIZ = false;
                            }
                        }
                    }
                }
            }
        }
        Iterable iterable2 = (Iterable) aLambdaS155S0400000_36.l1;
        if (iterable2 != null) {
            HViewHolder hViewHolder2 = (HViewHolder) aLambdaS155S0400000_36.l3;
            C0BII c0bii = (C0BII) aLambdaS155S0400000_36.l2;
            UpdateStateFrom from = (UpdateStateFrom) aLambdaS155S0400000_36.l0;
            for (Object groupId : iterable2) {
                hViewHolder2.getClass();
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Set<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> set = hViewHolder2.c.get(groupId);
                if (set != null) {
                    Iterator<T> it3 = set.iterator();
                    while (it3.hasNext()) {
                        AbstractC1852350yC6 abstractC1852350yC62 = (AbstractC1852350yC6) it3.next();
                        if (abstractC1852350yC62.LJIIIIZZ) {
                            abstractC1852350yC62.LJJLIIIJL(c0bii, from);
                        } else {
                            Intrinsics.checkNotNullParameter(from, "from");
                            if (!abstractC1852350yC62.LJIIIIZZ) {
                                abstractC1852350yC62.LJJLIIIJILLIZJL(from);
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        String currentSticker;
        String unzipPath;
        C1823170xR2 operation = ((InterfaceC1822790xQQ) aLambdaS155S0400000_36.l1).getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        String unzipPath2 = null;
        if (((C1822970xQi) operation).LJIIJJI == XRStickerActionType.USE.getValue()) {
            C1814820xDZ c1814820xDZ = C1814770xDU.f3758Y.h;
            if (c1814820xDZ != null) {
                Effect effect = (Effect) ((Ref.ObjectRef) aLambdaS155S0400000_36.l2).element;
                if (effect != null) {
                    unzipPath2 = effect.getUnzipPath();
                }
                c1814820xDZ.LIZLLL(unzipPath2);
            }
        } else {
            C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
            C1814820xDZ c1814820xDZ2 = c1814770xDU.h;
            if (c1814820xDZ2 != null) {
                currentSticker = c1814820xDZ2.LIZ.getCurrentSticker();
            } else {
                currentSticker = null;
            }
            Effect effect2 = (Effect) ((Ref.ObjectRef) aLambdaS155S0400000_36.l2).element;
            if (effect2 != null) {
                unzipPath = effect2.getUnzipPath();
            } else {
                unzipPath = null;
            }
            if (TextUtils.equals(currentSticker, unzipPath)) {
                C1814820xDZ c1814820xDZ3 = c1814770xDU.h;
                if (c1814820xDZ3 != null) {
                    c1814820xDZ3.LIZLLL(null);
                }
            } else {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkIsFloat receive effect: ");
                sb.append(((C1822970xQi) aLambdaS155S0400000_36.l0).LJIILL);
                sb.append(" wait cancel but current is not use so dispose this operation");
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb), 1);
                ((C1822910xQc) aLambdaS155S0400000_36.l3).LJI((InterfaceC1822790xQQ) aLambdaS155S0400000_36.l1, XRStickerReplyReason.FAIL);
            }
        }
        ((InterfaceC1822790xQQ) aLambdaS155S0400000_36.l1).proceed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        CommonParams rtcBase;
        int videoEffectWidth;
        int videoEffectHeight;
        int fps;
        C0P0B c0p0b;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        C0P0B c0p0b2;
        C0P0B c0p0b3;
        C0P0B c0p0b4;
        if (((XrCallingCoreImpl) aLambdaS155S0400000_36.l3).U) {
            C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS155S0400000_36.l3).f7374m;
            if (c1824140xSb != null && (c0p0b4 = c1824140xSb.LIZ) != null && c0p0b4.LIZ != null) {
                c0p0b4.LIZ.stopVideoCapture();
            }
            Integer num = (Integer) aLambdaS155S0400000_36.l2;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = ((XrCallingCoreImpl) aLambdaS155S0400000_36.l3).b.LIZ;
            }
            Integer num2 = (Integer) aLambdaS155S0400000_36.l1;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = ((XrCallingCoreImpl) aLambdaS155S0400000_36.l3).b.LIZIZ;
            }
            Integer num3 = (Integer) aLambdaS155S0400000_36.l0;
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = ((XrCallingCoreImpl) aLambdaS155S0400000_36.l3).b.LIZJ;
            }
            if (iIntValue > 0 && iIntValue2 > 0 && iIntValue3 > 0) {
                C1824140xSb c1824140xSb2 = ((XrCallingCoreImpl) aLambdaS155S0400000_36.l3).f7374m;
                if (c1824140xSb2 != null && (c0p0b3 = c1824140xSb2.LIZ) != null) {
                    VideoCaptureConfig videoCaptureConfig = new VideoCaptureConfig(iIntValue, iIntValue2, iIntValue3);
                    if (c0p0b3.LIZ != null) {
                        c0p0b3.LIZ.setVideoCaptureConfig(videoCaptureConfig);
                    }
                }
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrCallingCoreImpl", "updateCaptureParams", 1);
                IMLog.i("xr/innerpush/camera, updateCaptureParams");
                C1824140xSb c1824140xSb3 = ((XrCallingCoreImpl) aLambdaS155S0400000_36.l3).f7374m;
                if (c1824140xSb3 != null && (c0p0b2 = c1824140xSb3.LIZ) != null && c0p0b2.LIZ != null) {
                    c0p0b2.LIZ.startVideoCapture();
                }
            }
        }
        NeptuneCoreSettings neptuneCoreSettings = ((XrCallingCoreImpl) aLambdaS155S0400000_36.l3).r;
        if (neptuneCoreSettings != null) {
            Integer num4 = (Integer) aLambdaS155S0400000_36.l2;
            Integer num5 = (Integer) aLambdaS155S0400000_36.l1;
            Integer num6 = (Integer) aLambdaS155S0400000_36.l0;
            XrCallingCoreImpl xrCallingCoreImpl = (XrCallingCoreImpl) aLambdaS155S0400000_36.l3;
            if (num4 != null) {
                videoEffectWidth = num4.intValue();
            } else {
                videoEffectWidth = neptuneCoreSettings.getVideoEffectWidth();
            }
            if (num5 != null) {
                videoEffectHeight = num5.intValue();
            } else {
                videoEffectHeight = neptuneCoreSettings.getVideoEffectHeight();
            }
            if (num6 != null) {
                fps = num6.intValue();
            } else {
                fps = neptuneCoreSettings.getRtcBase().getFps();
            }
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new VideoStreamDescription(videoEffectWidth, videoEffectHeight, fps, neptuneCoreSettings.getRtcBase().getRtcBitrate() / 1000, 0));
            C1824140xSb c1824140xSb4 = xrCallingCoreImpl.f7374m;
            if (c1824140xSb4 != null && (c0p0b = c1824140xSb4.LIZ) != null) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setVideoEncoderConfig in engine2--->");
                sb.append(listListOf.get(0));
                sb.append("      ");
                sb.append(c0p0b.LIZJ);
                xrRtcLogger.LJI("xr_economy_opt_strategy", StringBuilderCache.release(sb));
                if (c0p0b.LIZJ == 0) {
                    c0p0b.LJIIIZ(true, listListOf);
                }
            }
        }
        Integer num7 = (Integer) aLambdaS155S0400000_36.l2;
        if (num7 != null) {
            XrCallingCoreImpl xrCallingCoreImpl2 = (XrCallingCoreImpl) aLambdaS155S0400000_36.l3;
            num7.intValue();
            xrCallingCoreImpl2.b.LIZ = num7.intValue();
            NeptuneCoreSettings neptuneCoreSettings2 = xrCallingCoreImpl2.r;
            if (neptuneCoreSettings2 != null) {
                neptuneCoreSettings2.setVideoEffectWidth(num7.intValue());
            }
        }
        Integer num8 = (Integer) aLambdaS155S0400000_36.l1;
        if (num8 != null) {
            XrCallingCoreImpl xrCallingCoreImpl3 = (XrCallingCoreImpl) aLambdaS155S0400000_36.l3;
            num8.intValue();
            xrCallingCoreImpl3.b.LIZIZ = num8.intValue();
            NeptuneCoreSettings neptuneCoreSettings3 = xrCallingCoreImpl3.r;
            if (neptuneCoreSettings3 != null) {
                neptuneCoreSettings3.setVideoEffectHeight(num8.intValue());
            }
        }
        Integer num9 = (Integer) aLambdaS155S0400000_36.l0;
        if (num9 != null) {
            XrCallingCoreImpl xrCallingCoreImpl4 = (XrCallingCoreImpl) aLambdaS155S0400000_36.l3;
            num9.intValue();
            xrCallingCoreImpl4.b.LIZJ = num9.intValue();
            NeptuneCoreSettings neptuneCoreSettings4 = xrCallingCoreImpl4.r;
            if (neptuneCoreSettings4 != null && (rtcBase = neptuneCoreSettings4.getRtcBase()) != null) {
                rtcBase.setFps(num9.intValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        SharePackage sharePackageSl1;
        SharePackage sharePackageSl12;
        SharePackage sharePackageSl13;
        BaseContent baseContent;
        boolean zLLLZLL;
        String string;
        SearchShareListViewModel searchShareListViewModelLLLZZ;
        SharePackage sharePackageSl14;
        Map<String, String> extraLogParams;
        Callback<RelationPanelData> callback;
        SharePackage sharePackageSl15;
        SharePackage sharePackageSl16;
        Bundle extras;
        SearchShareListViewModel searchShareListViewModelLLLZZ2;
        SearchShareListAdapter searchShareListAdapter = (SearchShareListAdapter) aLambdaS155S0400000_36.l3;
        IMContact iMContact = (IMContact) aLambdaS155S0400000_36.l1;
        Intrinsics.checkNotNullExpressionValue(((View) aLambdaS155S0400000_36.l2).getContext(), "getContext(...)");
        SearchShareListViewModel searchShareListViewModelLLLZZ3 = searchShareListAdapter.LLLZZ();
        String itemType = null;
        if (searchShareListViewModelLLLZZ3 != null) {
            sharePackageSl1 = searchShareListViewModelLLLZZ3.sl1();
        } else {
            sharePackageSl1 = null;
        }
        if (C1840240xsZ.LIZ(sharePackageSl1)) {
            zLLLZLL = C1846380y2T.LIZIZ.LIZ().LIZ(sharePackageSl1, iMContact, new ALambdaS644S0200000_36(searchShareListAdapter, iMContact, 7));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vm:");
            sb.append(searchShareListAdapter.LLLZZ());
            sb.append(", sharePackage:");
            SearchShareListViewModel searchShareListViewModelLLLZZ4 = searchShareListAdapter.LLLZZ();
            if (searchShareListViewModelLLLZZ4 != null) {
                sharePackageSl12 = searchShareListViewModelLLLZZ4.sl1();
            } else {
                sharePackageSl12 = null;
            }
            sb.append(sharePackageSl12);
            IMLog.i(StringBuilderCache.release(sb));
            SearchShareListViewModel searchShareListViewModelLLLZZ5 = searchShareListAdapter.LLLZZ();
            if (searchShareListViewModelLLLZZ5 != null) {
                sharePackageSl13 = searchShareListViewModelLLLZZ5.sl1();
            } else {
                sharePackageSl13 = null;
            }
            SearchShareListViewModel searchShareListViewModelLLLZZ6 = searchShareListAdapter.LLLZZ();
            if (searchShareListViewModelLLLZZ6 != null) {
                baseContent = searchShareListViewModelLLLZZ6.y;
            } else {
                baseContent = null;
            }
            zLLLZLL = searchShareListAdapter.LLLZLL(iMContact, sharePackageSl13, baseContent, searchShareListAdapter.E, searchShareListAdapter.I);
        }
        if (zLLLZLL && (searchShareListViewModelLLLZZ2 = searchShareListAdapter.LLLZZ()) != null) {
            searchShareListViewModelLLLZZ2.ol1(iMContact);
        }
        SearchShareListViewModel searchShareListViewModelLLLZZ7 = ((SearchShareListAdapter) aLambdaS155S0400000_36.l3).LLLZZ();
        if (searchShareListViewModelLLLZZ7 == null || (sharePackageSl16 = searchShareListViewModelLLLZZ7.sl1()) == null || (extras = sharePackageSl16.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "";
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFamiliarFeed().LJIIIIZZ((Aweme) ((Ref.ObjectRef) aLambdaS155S0400000_36.l0).element, string);
        SearchShareListViewModel searchShareListViewModelLLLZZ8 = ((SearchShareListAdapter) aLambdaS155S0400000_36.l3).LLLZZ();
        if (searchShareListViewModelLLLZZ8 != null && (sharePackageSl15 = searchShareListViewModelLLLZZ8.sl1()) != null) {
            itemType = sharePackageSl15.getItemType();
        }
        if (Intrinsics.areEqual(itemType, "web") && (searchShareListViewModelLLLZZ = ((SearchShareListAdapter) aLambdaS155S0400000_36.l3).LLLZZ()) != null && (sharePackageSl14 = searchShareListViewModelLLLZZ.sl1()) != null && (extraLogParams = platformAbility.getShare().getExtraLogParams(sharePackageSl14)) != null && !extraLogParams.isEmpty() && (callback = ((SearchShareListAdapter) aLambdaS155S0400000_36.l3).H) != null) {
            RelationPanelData relationPanelData = new RelationPanelData();
            relationPanelData.setShareStatus(4);
            callback.run(relationPanelData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        ((GroupMemberDisplayDelegate) aLambdaS155S0400000_36.l3).LJIILL(null);
        final GroupMemberDisplayDelegate groupMemberDisplayDelegate = (GroupMemberDisplayDelegate) aLambdaS155S0400000_36.l3;
        List<C1821510xOM> list = groupMemberDisplayDelegate.b;
        final Ref.IntRef intRef = (Ref.IntRef) aLambdaS155S0400000_36.l1;
        Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS155S0400000_36.l2;
        final Function0 function0 = (Function0) aLambdaS155S0400000_36.l0;
        int size = list.size() - 1;
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    if (size != 4) {
                        if (size != 5) {
                            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("error, currentMemberList size = ");
                            sb.append(groupMemberDisplayDelegate.b.size());
                            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
                        } else {
                            View viewLJIILIIL = groupMemberDisplayDelegate.LJIILIIL(4);
                            View viewLJIILIIL2 = groupMemberDisplayDelegate.LJIILIIL(5);
                            viewLJIILIIL2.setScaleY(0.33333334f);
                            viewLJIILIIL2.setScaleX(0.5f);
                            viewLJIILIIL2.setTranslationY(intRef.element * 0.33333334f);
                            viewLJIILIIL2.setTranslationX(intRef2.element * 0.75f);
                            viewLJIILIIL2.setVisibility(0);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setDuration(300L);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS59S0400000_1(viewLJIILIIL2, intRef2, viewLJIILIIL, function0, 3));
                            valueAnimatorOfFloat.start();
                        }
                    } else {
                        final View viewLJIILIIL3 = groupMemberDisplayDelegate.LJIILIIL(4);
                        viewLJIILIIL3.setScaleY(0.33333334f);
                        viewLJIILIIL3.setTranslationY(intRef.element * 0.6666667f);
                        viewLJIILIIL3.setVisibility(0);
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat2.setDuration(300L);
                        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xOm
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                Object animatedValue = animator.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue = ((Float) animatedValue).floatValue();
                                int i = 0;
                                do {
                                    View viewLJIILIIL4 = groupMemberDisplayDelegate.LJIILIIL(i);
                                    if (viewLJIILIIL4 != null) {
                                        viewLJIILIIL4.setScaleY(0.5f - (0.16666667f * fFloatValue));
                                    }
                                    if (i < 2) {
                                        View viewLJIILIIL5 = groupMemberDisplayDelegate.LJIILIIL(i);
                                        if (viewLJIILIIL5 != null) {
                                            int i2 = intRef.element;
                                            viewLJIILIIL5.setTranslationY((i2 * (-0.25f)) - ((0.083333336f * fFloatValue) * i2));
                                        }
                                    } else {
                                        View viewLJIILIIL6 = groupMemberDisplayDelegate.LJIILIIL(i);
                                        if (viewLJIILIIL6 != null) {
                                            int i3 = intRef.element;
                                            viewLJIILIIL6.setTranslationY((i3 * 0.25f) - ((0.25f * fFloatValue) * i3));
                                        }
                                    }
                                    View view = viewLJIILIIL3;
                                    int i4 = intRef.element;
                                    view.setTranslationY((i4 * 0.6666667f) - ((i4 * 0.33333334f) * fFloatValue));
                                    i++;
                                } while (i < 4);
                                Object animatedValue2 = animator.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                                if (((Float) animatedValue2).floatValue() == 1.0f) {
                                    function0.invoke();
                                }
                            }
                        });
                        valueAnimatorOfFloat2.start();
                    }
                } else {
                    View viewLJIILIIL4 = groupMemberDisplayDelegate.LJIILIIL(2);
                    View viewLJIILIIL5 = groupMemberDisplayDelegate.LJIILIIL(3);
                    viewLJIILIIL5.setScaleY(0.5f);
                    viewLJIILIIL5.setScaleX(0.5f);
                    viewLJIILIIL5.setTranslationY(intRef.element * 0.25f);
                    viewLJIILIIL5.setTranslationX(intRef2.element * 0.75f);
                    viewLJIILIIL4.setScaleY(0.5f);
                    viewLJIILIIL4.setScaleX(1.0f);
                    viewLJIILIIL4.setTranslationY(intRef.element * 0.25f);
                    viewLJIILIIL5.setVisibility(0);
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat3.setDuration(300L);
                    valueAnimatorOfFloat3.addUpdateListener(new AUListenerS59S0400000_1(viewLJIILIIL5, intRef2, viewLJIILIIL4, function0, 2));
                    valueAnimatorOfFloat3.start();
                }
            } else {
                View viewLJIILIIL6 = groupMemberDisplayDelegate.LJIILIIL(0);
                View viewLJIILIIL7 = groupMemberDisplayDelegate.LJIILIIL(1);
                View viewLJIILIIL8 = groupMemberDisplayDelegate.LJIILIIL(2);
                viewLJIILIIL8.setScaleY(0.5f);
                viewLJIILIIL8.setTranslationY(intRef.element * 0.25f);
                viewLJIILIIL7.setScaleY(0.5f);
                viewLJIILIIL7.setScaleX(0.5f);
                viewLJIILIIL7.setTranslationY(intRef.element * (-0.25f));
                viewLJIILIIL7.setTranslationX(intRef2.element * 0.75f);
                viewLJIILIIL8.setVisibility(0);
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat4.setDuration(300L);
                valueAnimatorOfFloat4.addUpdateListener(new AUListenerS59S0400000_1(viewLJIILIIL7, intRef2, viewLJIILIIL6, function0, 1));
                valueAnimatorOfFloat4.start();
            }
        } else {
            View viewLJIILIIL9 = groupMemberDisplayDelegate.LJIILIIL(0);
            View viewLJIILIIL10 = groupMemberDisplayDelegate.LJIILIIL(1);
            viewLJIILIIL10.setScaleY(0.5f);
            viewLJIILIIL10.setTranslationY(intRef.element * 0.75f);
            viewLJIILIIL10.setVisibility(0);
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat5.setDuration(300L);
            valueAnimatorOfFloat5.addUpdateListener(new AUListenerS59S0400000_1(viewLJIILIIL10, intRef, viewLJIILIIL9, function0, 0));
            valueAnimatorOfFloat5.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS155S0400000_36 aLambdaS155S0400000_36) {
        int iLJI;
        int i;
        int iIntValue;
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3;
        C1668590tPi c1668590tPi = new C1668590tPi((Activity) aLambdaS155S0400000_36.l2);
        c1668590tPi.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).getResources(), R.color.ConstTextInverse);
        c1668590tPi.LJII = ((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).C * 1000;
        c1668590tPi.LJJIFFI = 20.0f;
        c1668590tPi.LJIJ = 3.0f;
        DmtTextView view = (DmtTextView) aLambdaS155S0400000_36.l0;
        Intrinsics.checkNotNullParameter(view, "view");
        c1668590tPi.LJIIIZ = view;
        c1668590tPi.LJIIIIZZ = false;
        c1668590tPi.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).getResources(), R.color.white);
        c1668590tPi.LJ = false;
        c1668590tPi.LJJII = true;
        c1668590tPi.LIZIZ = 8.0f;
        c1668590tPi.LJJ = false;
        final FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2 = (FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3;
        final DmtTextView dmtTextView = (DmtTextView) aLambdaS155S0400000_36.l0;
        c1668590tPi.LJIILJJIL = new InterfaceC1649706Rg() { // from class: X.0xRS
            @Override // X.InterfaceC1649706Rg
            public final void clickBubble() {
                feedShareMemberInfoDisplayView2.getChatBubbleClickEvent().invoke(dmtTextView);
            }
        };
        C10XR c10xr = new C10XR(c1668590tPi);
        final Function0 function0 = (Function0) aLambdaS155S0400000_36.l1;
        c10xr.setFocusable(false);
        c10xr.setOutsideTouchable(false);
        c10xr.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0xRT
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        feedShareMemberInfoDisplayView.setMChatMsgBubbleView(c10xr);
        ((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).getMemberList().size();
        int iIntValue2 = ((-((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).getMeasuredWidth()) / 2) + C1814130xCS.LIZ(8).intValue();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3, iArr);
        int i2 = iArr[0];
        int measuredWidth = ((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).getMeasuredWidth() - C1814130xCS.LIZ(8).intValue();
        C10XR mChatMsgBubbleView = ((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).getMChatMsgBubbleView();
        if (mChatMsgBubbleView != null) {
            iLJI = mChatMsgBubbleView.LJI();
        } else {
            iLJI = 0;
        }
        int screenWidth = ScreenUtils.getScreenWidth(((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).getContext());
        int i3 = measuredWidth / 2;
        int i4 = iLJI / 2;
        if (((i2 + i3) - C1814130xCS.LIZ(4).intValue() < i4 || ((screenWidth - i2) - i3) - C1814130xCS.LIZ(4).intValue() < i4) && iLJI > measuredWidth) {
            if (i2 < ScreenUtils.getScreenWidth((Activity) aLambdaS155S0400000_36.l2) / 2) {
                i = 0;
                iIntValue = i3 - C1814130xCS.LIZ(20).intValue();
            } else {
                i = -((iLJI - measuredWidth) + C1814130xCS.LIZ(10).intValue());
                iIntValue = i3 + (-i);
            }
            C10XR mChatMsgBubbleView2 = ((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).getMChatMsgBubbleView();
            if (mChatMsgBubbleView2 != null) {
                FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView3 = (FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3;
                mChatMsgBubbleView2.LJIIIIZZ = i;
                mChatMsgBubbleView2.LJIIIZ = iIntValue2;
                mChatMsgBubbleView2.LIZIZ = iIntValue;
                mChatMsgBubbleView2.LJIILIIL(feedShareMemberInfoDisplayView3, 80, false);
                return Unit.INSTANCE;
            }
            return null;
        }
        Iterator<C1821510xOM> it = ((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).s.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().LJFF == CameraState.OPEN) {
                    break;
                }
            } else {
                C1814130xCS.LIZ(3).intValue();
                break;
            }
        }
        C10XR mChatMsgBubbleView3 = ((FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3).getMChatMsgBubbleView();
        if (mChatMsgBubbleView3 != null) {
            FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView4 = (FeedShareMemberInfoDisplayView) aLambdaS155S0400000_36.l3;
            mChatMsgBubbleView3.LJIIIIZZ = 0;
            mChatMsgBubbleView3.LJIIIZ = iIntValue2;
            mChatMsgBubbleView3.LIZIZ = 0.0f;
            mChatMsgBubbleView3.LJIILIIL(feedShareMemberInfoDisplayView4, 80, true);
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView, FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2, Activity activity, DmtTextView dmtTextView, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = feedShareMemberInfoDisplayView;
        this.l2 = feedShareMemberInfoDisplayView2;
        this.l0 = activity;
        this.l1 = dmtTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0400000_36(AudioManager audioManager, C1824440xT5 c1824440xT5, XrOutputOperator xrOutputOperator, LifecycleObserver lifecycleObserver, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioManager;
        this.l1 = c1824440xT5;
        this.l3 = xrOutputOperator;
        this.l2 = lifecycleObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0400000_36(Ref.BooleanRef booleanRef, CommentSelectPublicGroupOtherGroupItemView commentSelectPublicGroupOtherGroupItemView, C1833540xhl c1833540xhl, ForceRefreshEvent forceRefreshEvent, int i) {
        super(0);
        this.$t = i;
        this.l3 = booleanRef;
        this.l0 = commentSelectPublicGroupOtherGroupItemView;
        this.l1 = c1833540xhl;
        this.l2 = forceRefreshEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(Long l, Long l2, List<Pair<Long, String>> list, Object obj, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = l;
        this.l3 = l2;
        this.l1 = list;
        this.l2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(Iterable iterable, Iterable<? extends C1852440yCF> iterable2, HViewHolder hViewHolder, UpdateStateFrom updateStateFrom, C0BII c0bii) {
        super(0);
        this.$t = c0bii;
        this.l1 = iterable;
        this.l3 = iterable2;
        this.l0 = hViewHolder;
        this.l2 = updateStateFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(InterfaceC1822790xQQ interfaceC1822790xQQ, InterfaceC1822790xQQ interfaceC1822790xQQ2, Ref.ObjectRef<Effect> objectRef, C1822970xQi c1822970xQi, C1822910xQc c1822910xQc) {
        super(0);
        this.$t = c1822910xQc;
        this.l1 = interfaceC1822790xQQ;
        this.l2 = interfaceC1822790xQQ2;
        this.l0 = objectRef;
        this.l3 = c1822970xQi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(GroupMemberDisplayDelegate groupMemberDisplayDelegate, GroupMemberDisplayDelegate groupMemberDisplayDelegate2, Ref.IntRef intRef, Ref.IntRef intRef2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = groupMemberDisplayDelegate;
        this.l1 = groupMemberDisplayDelegate2;
        this.l2 = intRef;
        this.l0 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S0400000_36(GenericEffectCategoryPagerView genericEffectCategoryPagerView, GenericEffectCategoryPagerView genericEffectCategoryPagerView2, FragmentManager fragmentManager, GenericEffectDependency$Required genericEffectDependency$Required, IGenericEffectCategoryViewProvider<?, Fragment> iGenericEffectCategoryViewProvider) {
        super(0);
        this.$t = iGenericEffectCategoryViewProvider;
        this.l3 = genericEffectCategoryPagerView;
        this.l1 = genericEffectCategoryPagerView2;
        this.l2 = fragmentManager;
        this.l0 = genericEffectDependency$Required;
    }
}
