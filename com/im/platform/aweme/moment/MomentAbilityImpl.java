package com.im.platform.aweme.moment;

import X.C1406900mbd;
import X.C1407050mbs;
import X.C1759510vmM;
import X.C1760170vnQ;
import X.C1760210vnU;
import X.C1851220yAH;
import X.C1851580yAr;
import X.C1852280yBz;
import X.C1852470yCI;
import X.C1852480yCJ;
import X.C1853000yD9;
import X.C1853010yDA;
import X.C1853020yDB;
import X.C1853030yDC;
import X.C1853050yDE;
import X.C1853500yDx;
import X.C19362310iI;
import X.C194921117s;
import X.C1BQH;
import X.C1ISK;
import X.C2319041FjH;
import X.C8284035j;
import X.C845930X0i;
import X.C958870ax0;
import X.InterfaceC1390080mAV;
import X.InterfaceC1658650t9g;
import X.InterfaceC1851510yAk;
import X.InterfaceC1853080yDH;
import X.InterfaceC1853090yDI;
import X.InterfaceC1853100yDJ;
import X.InterfaceC1853200yDT;
import X.InterfaceC1853210yDU;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.moment.wrapper.NotesInfoStub;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsRouterConstant$EnterMethod;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingChangeReason;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsFeatureExperiment;
import com.ss.android.ugc.aweme.closefriends.experiment.NewMomentNotesAnimDur;
import com.ss.android.ugc.aweme.closefriends.notes.EnableBubbleExp;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.messagepageactivity.MessagePageActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil;
import com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.OnlineListPrivacySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.setting.IMLiveStaticBorderExp;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MomentAbilityImpl implements InterfaceC1851510yAk {
    public static final MomentAbilityImpl LIZ = new MomentAbilityImpl();
    public static final String LIZIZ = CloseFriendsRouterConstant$EnterMethod.IM_CLICK_CARD_CLOSE_FRIEND.getValue();
    public static final String LIZJ = CloseFriendsRouterConstant$EnterMethod.IM_CLICK_OLD_CARD.getValue();

    @Override // X.InterfaceC1851510yAk
    public final void LJJIIZ() {
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJIJ() {
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJIJLIJ() {
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJJIL() {
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJLL() {
    }

    @Override // X.InterfaceC1851510yAk
    public final String LJJIZ() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1851510yAk
    public final String LJJLIIIJL() {
        return LIZJ;
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJLIIJ() {
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LIZLLL() {
        return CloseFriendsRelationService.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJFF() {
        return MomentService.INSTANCE.LJFF();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJI() {
        return C1407050mbs.LIZIZ.LJI();
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJIIJJI() {
        C1853500yDx.LIZIZ.LJIIJJI();
    }

    @Override // X.InterfaceC1851510yAk
    public final String LJIIZILJ() {
        return C1853500yDx.LIZIZ.LJIIZILJ();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJIJL() {
        return C1853050yDE.LIZ();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJJLZIJ() {
        return EnableBubbleExp.LIZ();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJL() {
        return C8284035j.LIZ();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJLIIIJJI() {
        return C8284035j.LIZ();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJLIIIJJIZ() {
        return CloseFriendsFeatureExperiment.LIZ();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJIIIZ() {
        return MomentService.INSTANCE.LJJJI().LJIIIZ();
    }

    @Override // X.InterfaceC1851510yAk
    public final int LJIILJJIL() {
        MomentService.INSTANCE.LJJJI().LJIILJJIL();
        return R.layout.__res_0x7f0d10ac;
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJIILL() {
        return MomentService.INSTANCE.LJJJI().LJIILL();
    }

    @Override // X.InterfaceC1851510yAk
    public final int LJIJJLI() {
        return C1853010yDA.LIZ().LIZ();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJIL() {
        return ABManager.getInstance().getBooleanValue(true, "enable_new_moment", 31744, true);
    }

    @Override // X.InterfaceC1851510yAk
    public final int LJJIIJZLJL() {
        return C1ISK.LIZIZ.LJIIJ().LIZ(MomentVersionScene.PATH_IM_USER_FRIEND_RECOMMEND);
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJIJIIJIL() {
        return PlatformAbility.LIZIZ.getFriends().isExperimentOn();
    }

    @Override // X.InterfaceC1851510yAk
    public final int LJJIJIL() {
        return C1853010yDA.LIZ().LIZJ();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJIL() {
        return FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL();
    }

    @Override // X.InterfaceC1851510yAk
    public final long LJJJJ() {
        Lazy lazy = NewMomentNotesAnimDur.LIZ;
        return ((Number) NewMomentNotesAnimDur.LIZ.getValue()).intValue();
    }

    @Override // X.InterfaceC1851510yAk
    public final int LJJLIIIJILLIZJL() {
        return C1ISK.LIZIZ.LJIIJ().LIZ(MomentVersionScene.PATH_AWEME_V1_SOCIAL_COUNT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1851510yAk
    public final boolean LJJLI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJIIIIZZ(Aweme aweme) {
        return C1ISK.LIZIZ.LJIIIIZZ(aweme);
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJIILLIIL(Aweme aweme) {
        return C1ISK.LIZIZ.LJIILLIIL(aweme);
    }

    @Override // X.InterfaceC1851510yAk
    public final int LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return C1853500yDx.LIZIZ.LIZ(uid);
    }

    @Override // X.InterfaceC1851510yAk
    public final String LIZJ(String str) {
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL != null) {
            return interfaceC1658650t9gLJIILIIL.LIZJ(str);
        }
        return null;
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJII(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        C1853500yDx.LIZIZ.LJII(aid);
    }

    @Override // X.InterfaceC1851510yAk
    public final String LJIIJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return C1853500yDx.LIZIZ.getMobService().LJIIJ(uid);
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJJI(InterfaceC1853090yDI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1853500yDx.LIZIZ.LJIILJJIL(new C1853020yDB(listener));
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJJJJ(Object obj) {
        InterfaceC1853100yDJ interfaceC1853100yDJ;
        if ((obj instanceof InterfaceC1853100yDJ) && (interfaceC1853100yDJ = (InterfaceC1853100yDJ) obj) != null) {
            interfaceC1853100yDJ.detach();
        }
    }

    @Override // X.InterfaceC1851510yAk
    public final int LJJJJJL(InterfaceC1390080mAV interfaceC1390080mAV) {
        Map<String, Integer> map = StoryColorRingUtil.LIZ;
        return StoryColorRingUtil.LIZIZ((BaseInfo) interfaceC1390080mAV);
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJJJZI(boolean z) {
        if (C8284035j.LIZ() && z) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJJLL(InterfaceC1853090yDI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1853500yDx.LIZIZ.LIZJ(new C1853020yDB(listener));
    }

    @Override // X.InterfaceC1851510yAk
    public final Map<String, String> LJJJZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return C1853500yDx.LIZIZ.getMobService().LIZ(uid);
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJLIIIJLLLLLLLZ(InterfaceC1390080mAV interfaceC1390080mAV) {
        Map<String, Integer> map = StoryColorRingUtil.LIZ;
        if (StoryColorRingUtil.LIZIZ((BaseInfo) interfaceC1390080mAV) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1851510yAk
    public final String getCircleType(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return C1853500yDx.LIZIZ.getMobService().getCircleType(uid);
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJ(Aweme aweme) {
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(aweme)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1851510yAk
    public final Integer LJIILIIL(String str) {
        C1760210vnU c1760210vnULJIILIIL;
        if (str == null || (c1760210vnULJIILIIL = C1853500yDx.LIZIZ.LJIILIIL(str)) == null || !(!c1760210vnULJIILIIL.LIZIZ)) {
            return null;
        }
        return Integer.valueOf(c1760210vnULJIILIIL.LIZLLL);
    }

    @Override // X.InterfaceC1851510yAk
    public final String LJIJJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 7) {
                return "notes";
            }
            if (num.intValue() == 9) {
                return "voice_moment";
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1851510yAk
    public final Integer LJJJJIZL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C1760210vnU c1760210vnULJIILL = C1853500yDx.LIZIZ.LJIILL(uid);
        if (c1760210vnULJIILL != null) {
            return Integer.valueOf(c1760210vnULJIILL.LIZLLL);
        }
        return null;
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJJJLL(Integer num) {
        if (num != null) {
            if (num.intValue() == 9 || num.intValue() == 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static InterfaceC1853210yDU LJJZZI(View view) throws Throwable {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (!(view instanceof FrameLayout) || (viewGroup = (ViewGroup) view) == null) {
            return null;
        }
        if (viewGroup.getChildCount() == 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d172a, viewGroup, false);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC1853210yDU)) {
            return null;
        }
        return (InterfaceC1853210yDU) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJIIL(List<? extends InterfaceC1390080mAV> list) {
        RecommendFriendsInfo recommendFriendsInfo;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            BaseInfo baseInfo = (BaseInfo) it.next();
            if ((baseInfo instanceof RecommendFriendsInfo) && (recommendFriendsInfo = (RecommendFriendsInfo) baseInfo) != null) {
                arrayList.add(new C958870ax0(recommendFriendsInfo.LJIILLIIL(false), StoryColorRingUtil.LIZIZ(recommendFriendsInfo)));
            }
        }
        C1407050mbs.LIZIZ.LJIIL(arrayList);
    }

    @Override // X.InterfaceC1851510yAk
    public final NotesInfo LJJI(Bundle bundle) {
        Object obj;
        NotesInfoStub notesInfoStub;
        NotesInfo notesInfo;
        if (bundle != null && (obj = bundle.get("moment_notes_Info")) != null) {
            if ((obj instanceof NotesInfo) && (notesInfo = (NotesInfo) obj) != null) {
                return notesInfo;
            }
            if ((obj instanceof NotesInfoStub) && (notesInfoStub = (NotesInfoStub) obj) != null) {
                return C1760170vnQ.LIZ(notesInfoStub);
            }
        }
        return null;
    }

    @Override // X.InterfaceC1851510yAk
    public final String LJJLIIIIJ(String uid) {
        Integer num;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C1760210vnU c1760210vnULJIILIIL = C1853500yDx.LIZIZ.LJIILIIL(uid);
        if (c1760210vnULJIILIIL == null || (num = c1760210vnULJIILIIL.LJ) == null) {
            return UGCMonitor.TYPE_PHOTO;
        }
        switch (num.intValue()) {
            case 0:
            case 4:
            case 6:
                return UGCMonitor.TYPE_PHOTO;
            case 1:
            case 5:
                return UGCMonitor.TYPE_VIDEO;
            case 2:
                return "Graffiti";
            case 3:
                return "text";
            case 7:
                return "notes";
            default:
                return "";
        }
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJIIZI(TopOnlineRecyclerView topOnlineRecyclerView) {
        int iLIZ = C1852470yCI.LIZ();
        double d = 0.0d;
        if (iLIZ != 0) {
            double d2 = 4.0d;
            if (iLIZ != 1) {
                if (iLIZ == 2) {
                    if (C8284035j.LIZ()) {
                        d2 = -1.0d;
                    }
                    int iDp2px = UnitUtils.dp2px(d2);
                    if (topOnlineRecyclerView != null) {
                        IMViewExtKt.LIZJ(topOnlineRecyclerView, iDp2px);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!C8284035j.LIZ()) {
                d = 4.0d;
            }
            int iDp2px2 = UnitUtils.dp2px(d);
            if (topOnlineRecyclerView == null) {
                return;
            }
            IMViewExtKt.LIZJ(topOnlineRecyclerView, iDp2px2);
            return;
        }
        if (C8284035j.LIZ()) {
            d = 1.0d;
        }
        int iDp2px3 = UnitUtils.dp2px(d);
        if (topOnlineRecyclerView == null) {
            return;
        }
        IMViewExtKt.LIZJ(topOnlineRecyclerView, iDp2px3);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070 A[ORIG_RETURN, RETURN] */
    @Override // X.InterfaceC1851510yAk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJJJI(X.InterfaceC1390080mAV r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo r4 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo) r4
            boolean r0 = X.C8284035j.LIZ()
            if (r0 == 0) goto L66
            java.util.Map<java.lang.String, java.lang.Integer> r0 = com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil.LIZ
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo
            r2 = 0
            r1 = 0
            if (r0 == 0) goto L35
            r0 = r4
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo r0 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo) r0
            java.lang.String r1 = r0.LJIILLIIL(r1)
        L17:
            if (r1 == 0) goto L1f
            X.0yDx r0 = X.C1853500yDx.LIZIZ
            X.0vnU r2 = r0.LJIILIIL(r1)
        L1f:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo
            if (r0 == 0) goto L59
            r0 = r4
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo r0 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo) r0
            int r1 = r0.LJJI()
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType.PastMemory
            int r0 = r0.getType()
            if (r1 != r0) goto L42
            java.lang.String r0 = "flash_back"
            return r0
        L35:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo
            if (r0 == 0) goto L1f
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            goto L17
        L42:
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo r4 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo) r4
            int r1 = r4.LJJI()
            int r0 = r4.LJJIFFI()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil.LIZLLL(r1, r0)
            if (r0 == 0) goto L59
            java.lang.String r0 = "moment_onboarding"
            return r0
        L59:
            r1 = 2
            if (r2 == 0) goto L70
            java.lang.Integer r0 = r2.LJI
            if (r0 == 0) goto L69
            int r0 = r0.intValue()
            if (r0 != r1) goto L69
        L66:
            java.lang.String r0 = "story"
            return r0
        L69:
            int r0 = r2.LIZLLL
            if (r0 != r1) goto L70
            java.lang.String r0 = "friend_moment"
            return r0
        L70:
            java.lang.String r0 = "moment"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.im.platform.aweme.moment.MomentAbilityImpl.LJJJJI(X.0mAV):java.lang.String");
    }

    @Override // X.InterfaceC1851510yAk
    public final int LJJLIIIJLJLI(BaseInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        boolean z = false;
        if (info instanceof RecommendFriendsInfo) {
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            ColorRingScene colorRingScene = ColorRingScene.SKY_LINE;
            RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) info;
            String strLJIILLIIL = recommendFriendsInfo.LJIILLIIL(false);
            if (recommendFriendsInfo.LJIILJJIL() != null && IMLiveStaticBorderExp.LIZ()) {
                z = true;
            }
            return c1853500yDx.LJIIJ(colorRingScene, new SkylightColorRingInfo(null, null, null, null, null, strLJIILLIIL, z, 31));
        }
        if (!(info instanceof IconInfo)) {
            return 0;
        }
        C1853500yDx c1853500yDx2 = C1853500yDx.LIZIZ;
        ColorRingScene colorRingScene2 = ColorRingScene.SKY_LINE;
        Map<String, Integer> map = StoryColorRingUtil.LIZ;
        return c1853500yDx2.LJIIJ(colorRingScene2, StoryColorRingUtil.LIZ((IconInfo) info, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    @Override // X.InterfaceC1851510yAk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJLJLI(X.InterfaceC1390080mAV r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo
            r4 = 0
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo r6 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo) r6
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ColorRingInfo r3 = r6.LJIIIIZZ()
        Lb:
            if (r3 == 0) goto L70
            java.util.List r0 = r3.LIZ()
            if (r0 == 0) goto L30
            java.util.Iterator r2 = r0.iterator()
        L17:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.host.wrapper.relation.ItemInfoStub r0 = (com.ss.android.ugc.aweme.im.host.wrapper.relation.ItemInfoStub) r0
            boolean r0 = r0.LJ()
            r0 = r0 ^ 1
            if (r0 == 0) goto L17
        L2c:
            com.ss.android.ugc.aweme.im.host.wrapper.relation.ItemInfoStub r1 = (com.ss.android.ugc.aweme.im.host.wrapper.relation.ItemInfoStub) r1
            if (r1 != 0) goto L51
        L30:
            java.util.List r0 = r3.LIZ()
            if (r0 == 0) goto L70
            java.util.Iterator r2 = r0.iterator()
        L3a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.host.wrapper.relation.ItemInfoStub r0 = (com.ss.android.ugc.aweme.im.host.wrapper.relation.ItemInfoStub) r0
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L3a
        L4d:
            com.ss.android.ugc.aweme.im.host.wrapper.relation.ItemInfoStub r1 = (com.ss.android.ugc.aweme.im.host.wrapper.relation.ItemInfoStub) r1
            if (r1 == 0) goto L70
        L51:
            java.lang.Integer r0 = r1.LIZIZ()
            if (r0 == 0) goto L70
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L70
            java.lang.String r0 = "story"
            return r0
        L61:
            r1 = r4
            goto L4d
        L63:
            r1 = r4
            goto L2c
        L65:
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo r6 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo) r6
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ColorRingInfo r3 = r6.LJFF()
            goto Lb
        L70:
            java.lang.String r0 = "close_friend_moment"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.im.platform.aweme.moment.MomentAbilityImpl.LJJLJLI(X.0mAV):java.lang.String");
    }

    @Override // X.InterfaceC1851510yAk
    public final int getNewMomentColorByUidWithScopeCheck(String str) {
        Integer numLIZJ = StoryColorRingUtil.LIZJ(str);
        if (numLIZJ != null && numLIZJ.intValue() == 2) {
            if (((Boolean) StoryColorRingUtil.LIZIZ.getValue()).booleanValue()) {
                return ImResUtilKt.getColor(R.color.__res_0x7f0602a6);
            }
            return ImResUtilKt.getColor(R.color.__res_0x7f060019);
        }
        Integer numLIZJ2 = StoryColorRingUtil.LIZJ(str);
        if (numLIZJ2 != null && numLIZJ2.intValue() == 1) {
            return ImResUtilKt.getColor(R.color.__res_0x7f060152);
        }
        if (((Boolean) StoryColorRingUtil.LIZIZ.getValue()).booleanValue()) {
            return ImResUtilKt.getColor(R.color.__res_0x7f0602a6);
        }
        return ImResUtilKt.getColor(R.color.__res_0x7f060152);
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJLJ(View itemView) {
        int dp;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        int iLJI;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Map<String, Integer> map = StoryColorRingUtil.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yio);
        if (C194921117s.LIZIZ.LJIIJ() && !C1852280yBz.LIZIZ.isSkylightBubbleHide()) {
            dp = DimensUtilKt.getDp(26);
        } else {
            dp = 0;
        }
        ViewGroup.LayoutParams layoutParams2 = null;
        if (C8284035j.LIZ()) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yiq)).setClipChildren(false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.topMargin = dp;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams2);
            }
            C1853000yD9 c1853000yD9LIZ = C1853010yDA.LIZ();
            if (c1853000yD9LIZ.LIZIZ() && (itemView instanceof ViewGroup) && (layoutParams = itemView.getLayoutParams()) != null) {
                if (C1852470yCI.LIZ() == 0) {
                    Context context = itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iLJI = ZoomUtils.LJI(context, C1853030yDC.LIZ().LIZJ() + (C1853030yDC.LIZ().LIZ() * 2));
                } else {
                    Context context2 = itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iLJI = ZoomUtils.LJI(context2, c1853000yD9LIZ.LIZJ() + (c1853000yD9LIZ.LIZ() * 2));
                }
                layoutParams.width = iLJI;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) == null || !EnableBubbleExp.LIZ()) {
            return;
        }
        marginLayoutParams.topMargin = dp;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019b  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0yDx] */
    @Override // X.InterfaceC1851510yAk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(com.ss.android.ugc.aweme.base.api.BaseResponse r29) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.im.platform.aweme.moment.MomentAbilityImpl.LJJJLIIL(com.ss.android.ugc.aweme.base.api.BaseResponse):void");
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJJJZ(View view, BaseInfo baseInfo) {
        return StoryColorRingUtil.LJ(view, baseInfo);
    }

    @Override // X.InterfaceC1851510yAk
    public final int LJIJI(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C845930X0i.LIZIZ(context, z);
    }

    @Override // X.InterfaceC1851510yAk
    public final GradientDrawable LJJJJL(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C845930X0i.LIZ(i, context);
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJJJLI(LottieAnimationView lottieAnimationView, AnimatorSet animatorSet) {
        if ((lottieAnimationView instanceof LottieAnimationView) && lottieAnimationView != null) {
            C19362310iI.LIZIZ.LJIJI(lottieAnimationView, animatorSet);
        }
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJLIIIJ(BaseInfo baseInfo, String uid) {
        String str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Map<String, Integer> map = StoryColorRingUtil.LIZ;
        if (StoryColorRingUtil.LIZIZ(baseInfo) != 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getMoment().LJJJJJL(baseInfo) != 1) {
                str = "unread";
            } else {
                str = "read";
            }
            C1851580yAr.LIZIZ(baseInfo, "story_circle_show", str, platformAbility.getMoment().LJJJJI(baseInfo), uid);
        }
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJZ(View view, BaseInfo baseInfo) {
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l90);
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehv);
            DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
            DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nlg);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nlj);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_description);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yio);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4m8_res_0x7f0ac6bb);
            C1852470yCI.LIZ();
            if (baseInfo instanceof IconInfo) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                C1852480yCJ.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, dmtTextView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, baseInfo);
                C1852480yCJ.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                C1852480yCJ.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, baseInfo);
                return;
            }
            if (baseInfo instanceof RecommendFriendsInfo) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                C1852480yCJ.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, dmtTextView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, baseInfo);
                C1852480yCJ.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                C1852480yCJ.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                C1852480yCJ.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, baseInfo);
                return;
            }
            if (!(baseInfo instanceof OnlineListPrivacySetting)) {
                return;
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            C1852480yCJ.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, dmtTextView3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, baseInfo);
        }
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJIJ(Object obj, IconInfo iconInfo) {
        InterfaceC1853100yDJ interfaceC1853100yDJ;
        Integer numValueOf;
        Boolean boolLJIJJLI;
        Integer numValueOf2;
        if ((iconInfo instanceof IconInfo) && iconInfo != null) {
            if ((iconInfo.LJJI() == SkylightColorRingInfo.TopWindowType.PastMemory.getType() || iconInfo.LJJI() == SkylightColorRingInfo.TopWindowType.UserVirtual.getType() || iconInfo.LJJI() == SkylightColorRingInfo.TopWindowType.PromoteInfo.getType()) && (obj instanceof InterfaceC1853100yDJ) && (interfaceC1853100yDJ = (InterfaceC1853100yDJ) obj) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iconInfo.LJJI());
                sb.append('_');
                sb.append(AccountProxyService.userService().getCurUserId());
                String strRelease = StringBuilderCache.release(sb);
                if (iconInfo != null) {
                    numValueOf = Integer.valueOf(iconInfo.LJJI());
                    boolLJIJJLI = iconInfo.LJIJJLI();
                } else {
                    numValueOf = null;
                    boolLJIJJLI = null;
                }
                C1851220yAH c1851220yAH = C1851220yAH.LIZ;
                int iLJJI = iconInfo.LJJI();
                if (iconInfo != null) {
                    numValueOf2 = Integer.valueOf(iconInfo.LJJIFFI());
                } else {
                    numValueOf2 = null;
                }
                String strValueOf = String.valueOf(numValueOf2);
                c1851220yAH.getClass();
                boolean zLIZLLL = C1851220yAH.LIZLLL(iLJJI, strValueOf);
                Map<String, Integer> map = StoryColorRingUtil.LIZ;
                interfaceC1853100yDJ.LIZIZ(new SkylightColorRingInfo(null, numValueOf, boolLJIJJLI, Boolean.valueOf(zLIZLLL), Boolean.valueOf(StoryColorRingUtil.LIZLLL(iconInfo.LJJI(), String.valueOf(iconInfo.LJJIFFI()))), strRelease, false, 65), null);
            }
        }
    }

    @Override // X.InterfaceC1851510yAk
    public final boolean LJJIFFI(TextView textView, String str, int i) {
        return C845930X0i.LIZLLL(textView, str, i);
    }

    @Override // X.InterfaceC1851510yAk
    public final C1759510vmM LIZIZ(ViewStub viewStub, boolean z, int i, boolean z2) {
        return new C1759510vmM(viewStub, z, i, z2);
    }

    @Override // X.InterfaceC1851510yAk
    public final String LJJ(int i, int i2, TextView textView, String str) {
        return C845930X0i.LIZJ(textView, str, i, i2, true);
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJII(Object obj, BaseInfo baseInfo, String str, Function0 function0) {
        InterfaceC1853100yDJ interfaceC1853100yDJ;
        if ((obj instanceof InterfaceC1853100yDJ) && (interfaceC1853100yDJ = (InterfaceC1853100yDJ) obj) != null) {
            Map<String, Integer> map = StoryColorRingUtil.LIZ;
            Intrinsics.checkNotNull(baseInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo");
            interfaceC1853100yDJ.LIZIZ(StoryColorRingUtil.LIZ((IconInfo) baseInfo, str), new ALambdaS310S0300000_36(interfaceC1853100yDJ, (InterfaceC1853100yDJ) baseInfo, (InterfaceC1390080mAV) function0, (Function0<Unit>) 19));
        }
    }

    @Override // X.InterfaceC1851510yAk
    public final InterfaceC1853100yDJ LJJJ(Object obj, LifecycleOwner lifecycleOwner, View view, final Function0 recommendFriendsInfo) throws Throwable {
        InterfaceC1853100yDJ interfaceC1853100yDJ;
        RecommendFriendsInfo recommendFriendsInfo2;
        InterfaceC1853100yDJ interfaceC1853100yDJLJIIL;
        Intrinsics.checkNotNullParameter(recommendFriendsInfo, "recommendFriendsInfo");
        if (obj instanceof InterfaceC1853100yDJ) {
            interfaceC1853100yDJ = (InterfaceC1853100yDJ) obj;
        } else {
            interfaceC1853100yDJ = null;
        }
        Object objInvoke = recommendFriendsInfo.invoke();
        if (!(objInvoke instanceof RecommendFriendsInfo) || (recommendFriendsInfo2 = (RecommendFriendsInfo) objInvoke) == null) {
            return null;
        }
        InterfaceC1853210yDU interfaceC1853210yDULJJZZI = LJJZZI(view);
        if (interfaceC1853100yDJ == null) {
            interfaceC1853100yDJLJIIL = C1853500yDx.LIZIZ.LJIIL(lifecycleOwner, ColorRingScene.SKY_LINE);
            if (interfaceC1853100yDJLJIIL != null) {
                interfaceC1853100yDJLJIIL.LIZJ(interfaceC1853210yDULJJZZI, Boolean.FALSE);
                interfaceC1853100yDJLJIIL.LIZ(new InterfaceC1853200yDT() { // from class: X.0yD8
                    @Override // X.InterfaceC1853200yDT
                    public final void LIZ(boolean z, C1853130yDM info, ColorRingChangeReason reason) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                    }

                    @Override // X.InterfaceC1853200yDT
                    public final void LIZIZ(C1853130yDM info, int i) {
                        RecommendFriendsInfo recommendFriendsInfo3;
                        Intrinsics.checkNotNullParameter(info, "info");
                        InterfaceC1390080mAV interfaceC1390080mAVInvoke = recommendFriendsInfo.invoke();
                        if ((interfaceC1390080mAVInvoke instanceof RecommendFriendsInfo) && (recommendFriendsInfo3 = (RecommendFriendsInfo) interfaceC1390080mAVInvoke) != null) {
                            Map<String, Integer> map = StoryColorRingUtil.LIZ;
                            StoryColorRingUtil.LJFF(i, recommendFriendsInfo3.LJIILLIIL(false));
                        }
                    }
                });
                interfaceC1853100yDJ = interfaceC1853100yDJLJIIL;
            } else {
                return interfaceC1853100yDJ;
            }
        } else {
            interfaceC1853100yDJLJIIL = interfaceC1853100yDJ;
        }
        boolean z = false;
        String strLJIILLIIL = recommendFriendsInfo2.LJIILLIIL(false);
        if (recommendFriendsInfo2.LJIILJJIL() != null && IMLiveStaticBorderExp.LIZ()) {
            z = true;
        }
        interfaceC1853100yDJ.LIZIZ(new SkylightColorRingInfo(null, null, null, null, null, strLJIILLIIL, z, 31), null);
        return interfaceC1853100yDJLJIIL;
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJIII(final String enterFrom, final View view, final View view2, final View view3, final Boolean bool, final Boolean bool2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IFamiliarCloseFriendsService.DefaultImpls.enterMomentPage$default(C2319041FjH.LIZIZ, null, new MomentPageEnterParamsBuilder(new Function1<MomentPageEnterParamsBuilder, Unit>() { // from class: com.im.platform.aweme.moment.MomentAbilityImpl$enterMomentCamera$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MomentPageEnterParamsBuilder momentPageEnterParamsBuilder) {
                boolean zBooleanValue;
                MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = momentPageEnterParamsBuilder;
                Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
                MomentPageEnterParamsBuilder.setEnterFrom(enterFrom);
                MomentPageEnterParamsBuilder.setEnterMethodValue(CloseFriendsRouterConstant$EnterMethod.IM_CLICK_CARD_CAMERA.getValue());
                MomentPageEnterParamsBuilder.setEnterType("camera");
                MomentPageEnterParamsBuilder.setViewToAnim(view);
                MomentPageEnterParamsBuilder.setViewToAnimAvatar(view2);
                MomentPageEnterParamsBuilder.setViewToAnimContent(view3);
                Boolean bool3 = bool;
                boolean zBooleanValue2 = false;
                if (bool3 != null) {
                    zBooleanValue = bool3.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                MomentPageEnterParamsBuilder.setShowShareAnimEnter(zBooleanValue);
                Boolean bool4 = bool2;
                if (bool4 != null) {
                    zBooleanValue2 = bool4.booleanValue();
                }
                MomentPageEnterParamsBuilder.setShowShareAnimExit(zBooleanValue2);
                return Unit.INSTANCE;
            }
        }), 67108864, null, 8, null);
    }

    @Override // X.InterfaceC1851510yAk
    public final void LJJIIJ(final Integer num, final String str, final String str2, final String str3, final String str4, final String str5) {
        IFamiliarCloseFriendsService.DefaultImpls.enterMomentPage$default(C2319041FjH.LIZIZ, null, new MomentPageEnterParamsBuilder(new Function1<MomentPageEnterParamsBuilder, Unit>() { // from class: com.im.platform.aweme.moment.MomentAbilityImpl$enterMomentList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MomentPageEnterParamsBuilder momentPageEnterParamsBuilder) {
                MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = momentPageEnterParamsBuilder;
                Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
                MomentPageEnterParamsBuilder.setEnterFrom(str2);
                MomentPageEnterParamsBuilder.setEnterMethodValue(str3);
                MomentPageEnterParamsBuilder.setEnterType(str4);
                MomentPageEnterParamsBuilder.setUserId(str);
                MomentPageEnterParamsBuilder.setInsertedAwemeId(str5);
                MomentPageEnterParamsBuilder.setFromSelfItem(num);
                return Unit.INSTANCE;
            }
        }), 67108864, null, 8, null);
    }

    @Override // X.InterfaceC1851510yAk
    public final InterfaceC1853100yDJ LJJIJIIJI(Object obj, LifecycleOwner lifecycleOwner, final Function0 itemIconInfo, View view, final AppCompatTextView appCompatTextView, final RemoteImageView remoteImageView) throws Throwable {
        IconInfo iconInfo;
        InterfaceC1853100yDJ interfaceC1853100yDJ;
        InterfaceC1853100yDJ interfaceC1853100yDJLJIIL;
        Intrinsics.checkNotNullParameter(itemIconInfo, "itemIconInfo");
        Object objInvoke = itemIconInfo.invoke();
        if (!(objInvoke instanceof IconInfo) || (iconInfo = (IconInfo) objInvoke) == null) {
            return null;
        }
        if (obj instanceof InterfaceC1853100yDJ) {
            interfaceC1853100yDJ = (InterfaceC1853100yDJ) obj;
        } else {
            interfaceC1853100yDJ = null;
        }
        InterfaceC1853210yDU interfaceC1853210yDULJJZZI = LJJZZI(view);
        if (interfaceC1853100yDJ == null) {
            interfaceC1853100yDJLJIIL = C1853500yDx.LIZIZ.LJIIL(lifecycleOwner, ColorRingScene.SKY_LINE);
            if (interfaceC1853100yDJLJIIL != null) {
                interfaceC1853100yDJLJIIL.LIZJ(interfaceC1853210yDULJJZZI, Boolean.FALSE);
                interfaceC1853100yDJLJIIL.LIZ(new InterfaceC1853200yDT() { // from class: X.0yD5
                    @Override // X.InterfaceC1853200yDT
                    public final void LIZ(boolean z, C1853130yDM info, ColorRingChangeReason reason) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x00ba  */
                    @Override // X.InterfaceC1853200yDT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZIZ(X.C1853130yDM r8, int r9) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "info"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            kotlin.jvm.functions.Function0<X.0mAV> r0 = r1
                            java.lang.Object r3 = r0.invoke()
                            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo
                            if (r0 == 0) goto Lcd
                            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo r3 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo) r3
                            if (r3 == 0) goto Lcd
                            r6 = 1
                            r2 = 0
                            r4 = 8
                            if (r9 == 0) goto L94
                            if (r9 == r6) goto L45
                            r0 = 2
                            if (r9 == r0) goto L45
                        L1e:
                            com.ss.android.ugc.aweme.closefriends.service.MomentService r0 = com.ss.android.ugc.aweme.closefriends.service.MomentService.INSTANCE
                            X.0yDZ r0 = r0.LJJJI()
                            boolean r0 = r0.LJIILL()
                            if (r0 == 0) goto L3d
                            int r1 = r3.LJJI()
                            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType.CloseFriend
                            int r0 = r0.getType()
                            if (r1 != r0) goto L3d
                            android.view.View r0 = r3
                            if (r0 == 0) goto L3d
                            r0.setVisibility(r2)
                        L3d:
                            java.util.Map<java.lang.String, java.lang.Integer> r0 = com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil.LIZ
                            java.lang.String r0 = r8.LIZ
                            com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil.LJFF(r9, r0)
                            return
                        L45:
                            com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService r0 = com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ
                            boolean r0 = r0.LIZ()
                            if (r0 != 0) goto L77
                            X.0yAH r5 = X.C1851220yAH.LIZ
                            int r1 = r3.LJJI()
                            int r0 = r3.LJJIFFI()
                            java.lang.String r0 = java.lang.String.valueOf(r0)
                            r5.getClass()
                            boolean r0 = X.C1851220yAH.LIZJ(r1, r6, r0)
                            if (r0 != 0) goto L77
                            android.widget.TextView r1 = r2
                            if (r1 == 0) goto L6f
                            java.lang.String r0 = r3.LJJ()
                            r1.setText(r0)
                        L6f:
                            android.view.View r0 = r3
                            if (r0 == 0) goto L1e
                            r0.setVisibility(r4)
                            goto L1e
                        L77:
                            android.widget.TextView r5 = r2
                            if (r5 == 0) goto L6f
                            java.util.Map r1 = r3.LJIIJ()
                            if (r1 == 0) goto L8f
                            java.lang.String r0 = "post_title"
                            java.lang.Object r0 = r1.get(r0)
                            java.lang.String r0 = (java.lang.String) r0
                            if (r0 == 0) goto L8f
                        L8b:
                            r5.setText(r0)
                            goto L6f
                        L8f:
                            java.lang.String r0 = r3.LJJ()
                            goto L8b
                        L94:
                            boolean r0 = X.C1851440yAd.LIZ(r3)
                            if (r0 != 0) goto Laf
                            int r1 = r3.LJJI()
                            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType.CloseFriend
                            int r0 = r0.getType()
                            if (r1 != r0) goto Lcb
                            r1 = 1
                        La7:
                            boolean r0 = X.C8284035j.LIZ()
                            if (r0 == 0) goto Lc3
                            if (r1 == 0) goto Lc3
                        Laf:
                            android.view.View r0 = r3
                            if (r0 == 0) goto Lb6
                            r0.setVisibility(r4)
                        Lb6:
                            android.widget.TextView r1 = r2
                            if (r1 == 0) goto L1e
                            java.lang.String r0 = r3.LJJ()
                            r1.setText(r0)
                            goto L1e
                        Lc3:
                            android.view.View r0 = r3
                            if (r0 == 0) goto Lb6
                            r0.setVisibility(r2)
                            goto Lb6
                        Lcb:
                            r1 = 0
                            goto La7
                        Lcd:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1852960yD5.LIZIZ(X.0yDM, int):void");
                    }
                });
                interfaceC1853100yDJ = interfaceC1853100yDJLJIIL;
            } else {
                return interfaceC1853100yDJ;
            }
        } else {
            interfaceC1853100yDJLJIIL = interfaceC1853100yDJ;
        }
        interfaceC1853100yDJ.LIZIZ(StoryColorRingUtil.LIZ(iconInfo, null), null);
        return interfaceC1853100yDJLJIIL;
    }

    @Override // X.InterfaceC1851510yAk
    public final InterfaceC1853080yDH LJJLIL(Object obj, Context context, ViewStub viewStub, String str, User user, String str2, CircleImageView circleImageView, RemoteImageView remoteImageView, View view, View view2, Function0 function0) {
        InterfaceC1853080yDH interfaceC1853080yDHZc;
        boolean z;
        FragmentActivity fragmentActivity;
        C1BQH c1bqhLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        String strSc = null;
        if (!(obj instanceof InterfaceC1853080yDH) || (interfaceC1853080yDHZc = (InterfaceC1853080yDH) obj) == null) {
            interfaceC1853080yDHZc = C1407050mbs.LIZIZ.zc(viewStub, context);
        }
        Map<String, Integer> map = StoryColorRingUtil.LIZ;
        Activity activity = ViewUtils.getActivity(context);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (c1bqhLIZ = TabChangeServiceImpl.LIZJ().LIZ(fragmentActivity)) != null) {
            strSc = c1bqhLIZ.sc();
        }
        if (!Intrinsics.areEqual(strSc, "NOTIFICATION") && !(ViewUtils.getActivity(context) instanceof MessagePageActivity)) {
            z = false;
        } else {
            z = true;
        }
        interfaceC1853080yDHZc.LIZ(new C1406900mbd(str, user, str2, circleImageView, remoteImageView, view, view2, function0, z));
        return interfaceC1853080yDHZc;
    }
}
