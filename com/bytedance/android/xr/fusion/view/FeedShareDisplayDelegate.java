package com.bytedance.android.xr.fusion.view;

import X.C10XR;
import X.C1814110xCQ;
import X.C1814130xCS;
import X.C1821260xNx;
import X.C1821510xOM;
import X.C1821660xOb;
import X.C1822330xPg;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1828450xZY;
import X.C847280X5n;
import X.InterfaceC1821100xNh;
import X.InterfaceC1821500xOL;
import X.InterpolatorC836960Wlf;
import X.RunnableC1822210xPU;
import X.ViewOnClickListenerC1812500x9p;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.business.floatwindow.VideoWindowLayout;
import com.bytedance.android.xr.fusion.feedshare.FeedShareDataItemModel;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.extension.FunctionExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS125S0201000_36;
import kotlin.jvm.internal.ALambdaS26S0401000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class FeedShareDisplayDelegate implements InterfaceC1821500xOL, InterfaceC1821100xNh {
    public final Context a;
    public final VideoWindowLayout b;
    public final List<C1821510xOM> c;
    public final XrRoomInfo d;
    public final boolean e;
    public final Function0<Boolean> f;
    public final Lazy g;
    public final RunnableC1822210xPU h;

    @Override // X.InterfaceC1821500xOL
    public final IAvCallViewController$AvCallPreviewStyle LJI() {
        return null;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIIIZZ(ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p) {
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIJ(boolean z) {
    }

    static {
        new Object() { // from class: X.0xKW
        };
    }

    public final FeedShareDetectListener LJIJI() {
        return (FeedShareDetectListener) this.g.getValue();
    }

    public final void LJIL() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, FunctionExtensionKt.getTAG(this), "releaseChatBubble", 1);
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            View viewLJIIZILJ = LJIIZILJ(i);
            if (viewLJIIZILJ instanceof FeedShareMemberInfoDisplayView) {
                FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) viewLJIIZILJ;
                C10XR c10xr = feedShareMemberInfoDisplayView.z;
                if (c10xr != null) {
                    c10xr.LIZLLL();
                }
                feedShareMemberInfoDisplayView.z = null;
            }
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJFF(C1821660xOb c1821660xOb) {
        LJIJI().LJIIL = c1821660xOb;
    }

    public final View LJIIZILJ(int i) {
        View childAt = this.b.getChildAt(i);
        if (childAt == null) {
            return this.b;
        }
        return childAt;
    }

    public final void LJIILL(LinearLayout.LayoutParams layoutParams) {
        if (!this.f.invoke().booleanValue() && this.c.size() < 4) {
            int iIntValue = C1814130xCS.LIZ(4).intValue();
            layoutParams.setMargins(iIntValue, 0, iIntValue, 0);
        } else {
            int iIntValue2 = C1814130xCS.LIZ(2).intValue();
            layoutParams.setMargins(iIntValue2, 0, iIntValue2, 0);
        }
    }

    public final FeedShareMemberInfoDisplayView LJIJJ(long j) {
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView;
        C1821510xOM currentModel;
        int childCount = this.b.getChildCount();
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2 = null;
        for (int i = 0; i < childCount; i++) {
            View viewLJIIZILJ = LJIIZILJ(i);
            if ((viewLJIIZILJ instanceof FeedShareMemberInfoDisplayView) && (currentModel = (feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) viewLJIIZILJ).getCurrentModel()) != null && currentModel.LIZ == j && feedShareMemberInfoDisplayView.getVisibility() == 0) {
                feedShareMemberInfoDisplayView2 = feedShareMemberInfoDisplayView;
            }
        }
        return feedShareMemberInfoDisplayView2;
    }

    public static void LJIJJLI(FeedShareDisplayDelegate feedShareDisplayDelegate) {
        feedShareDisplayDelegate.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String tag = FunctionExtensionKt.getTAG(feedShareDisplayDelegate);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshContainer memberList = ");
        sb.append(feedShareDisplayDelegate.c.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, tag, StringBuilderCache.release(sb), 1);
        List<C1821510xOM> list = feedShareDisplayDelegate.c;
        list.size();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) feedShareDisplayDelegate.LJIIZILJ(i);
            if (feedShareMemberInfoDisplayView != null) {
                feedShareDisplayDelegate.LIZLLL(i, false, null, null);
                feedShareDisplayDelegate.LJIILJJIL(feedShareMemberInfoDisplayView, list.get(i));
            }
        }
    }

    public final int LJIJ(Boolean bool) {
        int i;
        int iIntValue;
        int iIntValue2;
        if (this.e) {
            int screenWidth = ScreenUtils.getScreenWidth(this.a);
            int size = this.c.size();
            if (size <= 0) {
                iIntValue = C1814130xCS.LIZ(36).intValue();
                iIntValue2 = C1814130xCS.LIZ(8).intValue();
            } else {
                int i2 = 12;
                if (this.f.invoke().booleanValue()) {
                    if (Intrinsics.areEqual(bool, Boolean.TRUE) && this.f.invoke().booleanValue()) {
                        iIntValue = C1814130xCS.LIZ(64).intValue();
                        iIntValue2 = C1814130xCS.LIZ(8).intValue();
                    } else if (Intrinsics.areEqual(bool, Boolean.FALSE) && this.f.invoke().booleanValue()) {
                        iIntValue = C1814130xCS.LIZ(36).intValue();
                        iIntValue2 = C1814130xCS.LIZ(8).intValue();
                    } else {
                        int i3 = size - 1;
                        if (((screenWidth - (C1814130xCS.LIZ(60).intValue() * 2)) - (C1814130xCS.LIZ(12).intValue() * i3)) / size > C1814130xCS.LIZ(36).intValue()) {
                            iIntValue = C1814130xCS.LIZ(36).intValue();
                            iIntValue2 = C1814130xCS.LIZ(8).intValue();
                        } else {
                            iIntValue2 = ((screenWidth - (C1814130xCS.LIZ(60).intValue() * 2)) - (C1814130xCS.LIZ(12).intValue() * i3)) / size;
                            iIntValue = C1814130xCS.LIZ(8).intValue();
                        }
                    }
                } else {
                    if (this.c.size() < 4) {
                        i2 = 16;
                    }
                    int i4 = size - 1;
                    if (((screenWidth - (C1814130xCS.LIZ(4).intValue() * 2)) - (C1814130xCS.LIZ(Integer.valueOf(i2)).intValue() * i4)) / size > C1814130xCS.LIZ(88).intValue()) {
                        iIntValue = C1814130xCS.LIZ(88).intValue();
                        iIntValue2 = C1814130xCS.LIZ(8).intValue();
                    } else {
                        iIntValue2 = ((screenWidth - (C1814130xCS.LIZ(4).intValue() * 2)) - (C1814130xCS.LIZ(Integer.valueOf(i2)).intValue() * i4)) / size;
                        iIntValue = C1814130xCS.LIZ(8).intValue();
                    }
                }
            }
        } else {
            int screenWidth2 = ScreenUtils.getScreenWidth(this.a);
            int size2 = this.c.size();
            if (!this.e) {
                i = 1;
            } else {
                i = 6;
            }
            if (size2 >= 4) {
                if (this.f.invoke().booleanValue() && ((screenWidth2 - (C1814130xCS.LIZ(4).intValue() * 2)) - ((C1814130xCS.LIZ(Integer.valueOf(i)).intValue() * 2) * (size2 - 1))) / size2 > C1814130xCS.LIZ(64).intValue()) {
                    iIntValue = C1814130xCS.LIZ(64).intValue();
                    iIntValue2 = C1814130xCS.LIZ(8).intValue();
                } else {
                    int i5 = size2 - 1;
                    if (((screenWidth2 - (C1814130xCS.LIZ(4).intValue() * 2)) - ((C1814130xCS.LIZ(Integer.valueOf(i)).intValue() * 2) * i5)) / size2 > C1814130xCS.LIZ(88).intValue()) {
                        iIntValue = C1814130xCS.LIZ(88).intValue();
                        iIntValue2 = C1814130xCS.LIZ(8).intValue();
                    } else {
                        iIntValue = ((screenWidth2 - (C1814130xCS.LIZ(4).intValue() * 2)) - ((C1814130xCS.LIZ(Integer.valueOf(i)).intValue() * 2) * i5)) / size2;
                        iIntValue2 = C1814130xCS.LIZ(8).intValue();
                    }
                }
            } else if (this.f.invoke().booleanValue()) {
                iIntValue = C1814130xCS.LIZ(64).intValue();
                iIntValue2 = C1814130xCS.LIZ(8).intValue();
            } else {
                iIntValue = C1814130xCS.LIZ(88).intValue();
                iIntValue2 = C1814130xCS.LIZ(8).intValue();
            }
        }
        return iIntValue + iIntValue2;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZJ(int i, long j) {
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayViewLJIJJ = LJIJJ(j);
        if (feedShareMemberInfoDisplayViewLJIJJ != null) {
            feedShareMemberInfoDisplayViewLJIJJ.LJIILJJIL(i);
        }
    }

    public final void LJIILJJIL(FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView, C1821510xOM c1821510xOM) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String tag = FunctionExtensionKt.getTAG(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addViewToContainer, multiCallerModel ");
        sb.append(c1821510xOM);
        boolean z = true;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, tag, StringBuilderCache.release(sb), 1);
        if (c1821510xOM.LJFF != CameraState.CLOSE) {
            z = false;
        }
        feedShareMemberInfoDisplayView.LJIIZILJ(c1821510xOM, z);
    }

    @Override // X.InterfaceC1821100xNh
    public final void LJII(long j, boolean z) {
        final FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView;
        C1821510xOM currentModel;
        C10XR c10xr;
        View contentView;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String tag = FunctionExtensionKt.getTAG(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissMsgBubble uid = ");
        sb.append(j);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, tag, StringBuilderCache.release(sb), 1);
        int childCount = this.b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof FeedShareMemberInfoDisplayView) && (currentModel = (feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) childAt).getCurrentModel()) != null && currentModel.LIZ == j && feedShareMemberInfoDisplayView.getVisibility() == 0) {
                if (feedShareMemberInfoDisplayView.w.LIZ && (c10xr = feedShareMemberInfoDisplayView.z) != null && (contentView = c10xr.getContentView()) != null) {
                    TimonTransmit.android_view_View_post(contentView, new Runnable() { // from class: X.0xPE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_preview] FeedShareMemberInfoDisplayView", "dismissChatBubble", 1);
                            C10XR mChatMsgBubbleView = feedShareMemberInfoDisplayView.getMChatMsgBubbleView();
                            if (mChatMsgBubbleView != null) {
                                mChatMsgBubbleView.LIZLLL();
                            }
                        }
                    });
                }
                if (this.f.invoke().booleanValue() && z) {
                    LIZLLL(i, false, Boolean.FALSE, null);
                    return;
                }
                return;
            }
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZ(long j, CameraState status) {
        Object next;
        Long lValueOf;
        Boolean bool;
        Intrinsics.checkNotNullParameter(status, "status");
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayViewLJIJJ = LJIJJ(j);
        if (feedShareMemberInfoDisplayViewLJIJJ != null) {
            feedShareMemberInfoDisplayViewLJIJJ.LJIILL(status);
        } else {
            Iterator<T> it = this.c.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1821510xOM) next).LIZ == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1821510xOM c1821510xOM = (C1821510xOM) next;
            if (c1821510xOM != null) {
                c1821510xOM.LJFF = status;
            }
        }
        LJIILLIIL(Boolean.FALSE, 0.0f);
        if (status == CameraState.OPEN && this.c.size() >= 2 && this.b.getChildCount() >= 3) {
            VideoWindowLayout videoWindowLayout = this.b;
            View childAt = videoWindowLayout.getChildAt(videoWindowLayout.getChildCount() - 1);
            if (childAt != null && childAt.getTag() != null && Intrinsics.areEqual(childAt.getTag(), "FeedShareTopInviteWidget")) {
                C1822360xPj.LIZ(childAt);
            }
        }
        if (this.c.size() <= 4 || this.e) {
            int childCount = this.b.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = this.b.getChildAt(i);
                if (childAt2 instanceof FeedShareMemberInfoDisplayView) {
                    List<C1821510xOM> list = this.c;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Long.valueOf(((C1821510xOM) it2.next()).LIZ));
                    }
                    FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) childAt2;
                    C1821510xOM currentModel = feedShareMemberInfoDisplayView.getCurrentModel();
                    if (currentModel != null) {
                        lValueOf = Long.valueOf(currentModel.LIZ);
                    } else {
                        lValueOf = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(arrayList, lValueOf) && feedShareMemberInfoDisplayView.getVisibility() == 0) {
                        C10XR mChatMsgBubbleView = feedShareMemberInfoDisplayView.getMChatMsgBubbleView();
                        if (mChatMsgBubbleView != null && mChatMsgBubbleView.isShowing() && status == CameraState.CLOSE && this.f.invoke().booleanValue()) {
                            bool = Boolean.TRUE;
                        } else {
                            bool = null;
                        }
                        LIZLLL(i, false, bool, null);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIIZ(List<C1821510xOM> memberList, Function0<Unit> initEnd) {
        XrChatMsgPresenter xrChatMsgPresenterLJIIL;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(initEnd, "initEnd");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String tag = FunctionExtensionKt.getTAG(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDisplayLayout: ");
        sb.append(memberList.size());
        sb.append(", useCircleStyle = ");
        sb.append(this.e);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, tag, StringBuilderCache.release(sb), 1);
        String tag2 = FunctionExtensionKt.getTAG(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("layoutDisplayContainer, memberList.size = ");
        sb2.append(memberList.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, tag2, StringBuilderCache.release(sb2), 1);
        this.b.setAlpha(0.0f);
        int size = memberList.size();
        for (int i = 0; i < size; i++) {
            View viewLJIIZILJ = LJIIZILJ(i);
            if (viewLJIIZILJ instanceof FeedShareMemberInfoDisplayView) {
                LIZLLL(i, false, null, null);
                LJIILJJIL((FeedShareMemberInfoDisplayView) viewLJIIZILJ, memberList.get(i));
            }
        }
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, FunctionExtensionKt.getTAG(this), "realShowContainerView >> start", 1);
        ViewPropertyAnimator duration = this.b.animate().alpha(1.0f).setInterpolator(new InterpolatorC836960Wlf(0.25f, 0.1f, 0.25f, 1.0f)).setDuration(500L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        this.b.setAlpha(0.0f);
        duration.setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xP5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getAnimatedFraction() == 1.0f) {
                    C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, FunctionExtensionKt.getTAG(this.a), "realShowContainerView >> end", 1);
                    this.a.b.setAlpha(1.0f);
                }
            }
        });
        duration.start();
        FeedShareDetectListener feedShareDetectListenerLJIJI = LJIJI();
        boolean z = !this.e;
        feedShareDetectListenerLJIJI.LIZJ = z;
        feedShareDetectListenerLJIJI.LIZLLL = z;
        this.b.LIZJ(LJIJI());
        XrRoomInfo xrRoomInfo = this.d;
        if (xrRoomInfo != null && (xrChatMsgPresenterLJIIL = xrRoomInfo.LJIIL()) != null) {
            xrChatMsgPresenterLJIIL.LIZJ("FeedShareDisplayDelegate", this);
        }
    }

    @Override // X.InterfaceC1821100xNh
    public final void LJIIJJI(C1821260xNx chatMsgModel, Function0<Unit> function0) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(chatMsgModel, "chatMsgModel");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String tag = FunctionExtensionKt.getTAG(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showMsgBubble msgId = ");
        sb.append(chatMsgModel.LIZLLL);
        sb.append(", msgContent = ");
        sb.append(chatMsgModel.LJFF);
        sb.append(", memberList = ");
        sb.append(this.c);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, tag, StringBuilderCache.release(sb), 1);
        if (this.b.getVisibility() == 8) {
            function0.invoke();
            return;
        }
        int childCount = this.b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof FeedShareMemberInfoDisplayView) {
                FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) childAt;
                C1821510xOM currentModel = feedShareMemberInfoDisplayView.getCurrentModel();
                if (currentModel != null) {
                    lValueOf = Long.valueOf(currentModel.LIZ);
                } else {
                    lValueOf = null;
                }
                if (Intrinsics.areEqual(lValueOf, chatMsgModel.LIZ) && feedShareMemberInfoDisplayView.getVisibility() == 0) {
                    if (this.f.invoke().booleanValue()) {
                        C10XR mChatMsgBubbleView = feedShareMemberInfoDisplayView.getMChatMsgBubbleView();
                        if (mChatMsgBubbleView != null && mChatMsgBubbleView.isShowing()) {
                            feedShareMemberInfoDisplayView.LJIJ(chatMsgModel, new ALambdaS125S0201000_36(this, (FeedShareDisplayDelegate) i, (int) function0, (Function0<Unit>) 0));
                            return;
                        } else {
                            LIZLLL(i, false, Boolean.TRUE, new ALambdaS26S0401000_36(this, (FeedShareDisplayDelegate) i, (int) childAt, (View) chatMsgModel, (C1821260xNx) function0, (Function0<Unit>) 0));
                            return;
                        }
                    }
                    feedShareMemberInfoDisplayView.LJIJ(chatMsgModel, new ALambdaS125S0201000_36(this, (FeedShareDisplayDelegate) i, (int) function0, (Function0<Unit>) 1));
                    return;
                }
            }
        }
    }

    public final void LJIILLIIL(Boolean bool, float f) {
        float fLIZIZ;
        float fLIZIZ2;
        int iLJIJ;
        float fLIZIZ3;
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (this.f.invoke().booleanValue()) {
            float statusBarHeight = ScreenUtils.getStatusBarHeight();
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                layoutParams2.gravity = 17;
                if (this.b.getChildCount() > 0) {
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    String tag = FunctionExtensionKt.getTAG(this);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("containerView.getChildAt(0).width=");
                    sb.append(this.b.getChildAt(0).getWidth());
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, tag, StringBuilderCache.release(sb), 1);
                    fLIZIZ2 = ((-f) / 2) + C1814110xCQ.LIZIZ(20);
                    iLJIJ = this.b.getChildAt(0).getWidth() / 2;
                } else {
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    String tag2 = FunctionExtensionKt.getTAG(this);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("containerView.childCount == 0, width=");
                    sb2.append(LJIJ(null));
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, tag2, StringBuilderCache.release(sb2), 1);
                    fLIZIZ2 = ((-f) / 2) + C1814110xCQ.LIZIZ(20);
                    iLJIJ = LJIJ(null) / 2;
                }
            } else {
                if (C1822330xPg.LIZ(XQContextImpl.LJIIIIZZ().getCurrentActivity())) {
                    XrFeedShareSceneManager.a.getClass();
                    FeedShareDataItemModel feedShareDataItemModel = XrFeedShareSceneManager.u;
                    if (feedShareDataItemModel != null && feedShareDataItemModel.LJII) {
                        layoutParams2.gravity = 49;
                        fLIZIZ3 = C1814110xCQ.LIZIZ(16);
                        this.b.setTranslationY(fLIZIZ3);
                        this.b.setTranslationX(0.0f);
                        return;
                    }
                }
                int iMax = Math.max(ScreenUtils.getScreenHeight(this.a), ScreenUtils.getScreenWidth(this.a));
                layoutParams2.gravity = 17;
                fLIZIZ2 = ((-iMax) / 2) + C1814110xCQ.LIZIZ(20) + statusBarHeight;
                iLJIJ = LJIJ(null) / 2;
            }
            fLIZIZ3 = fLIZIZ2 + iLJIJ;
            this.b.setTranslationY(fLIZIZ3);
            this.b.setTranslationX(0.0f);
            return;
        }
        if (this.c.size() >= 4) {
            fLIZIZ = C1814110xCQ.LIZIZ(20);
        } else {
            fLIZIZ = 0.0f;
        }
        float fLIZIZ4 = C1814110xCQ.LIZIZ(20) + fLIZIZ;
        if (!C1822330xPg.LIZ(XQContextImpl.LJIIIIZZ().getCurrentActivity())) {
            XrFeedShareSceneManager.a.getClass();
            FeedShareDataItemModel feedShareDataItemModel2 = XrFeedShareSceneManager.u;
            if (feedShareDataItemModel2 != null && !feedShareDataItemModel2.LJII) {
                fLIZIZ4 += ScreenUtils.getStatusBarHeight();
            }
        }
        layoutParams2.gravity = 1;
        this.b.setTranslationY(fLIZIZ4);
        this.b.setTranslationX(0.0f);
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZIZ(Integer num, C1821510xOM callerModel, Function0<Unit> animateDoneCallback) {
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String tag = FunctionExtensionKt.getTAG(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMember, callerModel = ");
        sb.append(callerModel);
        sb.append(", memberList: ");
        sb.append(this.c.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, tag, StringBuilderCache.release(sb), 1);
        int width = this.b.getWidth();
        int height = this.b.getHeight();
        if (width == 0 && height == 0) {
            this.b.invalidate();
            return;
        }
        LJIILLIIL(Boolean.FALSE, 0.0f);
        LJIJJLI(this);
        int size = this.c.size();
        int i = size - 1;
        LIZLLL(i, false, null, null);
        View viewLJIIZILJ = LJIIZILJ(i);
        Intrinsics.checkNotNull(viewLJIIZILJ, "null cannot be cast to non-null type com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView");
        LJIILJJIL((FeedShareMemberInfoDisplayView) viewLJIIZILJ, callerModel);
        animateDoneCallback.invoke();
        if (size >= 4) {
            Iterator<T> it = this.c.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                it.next();
                LIZLLL(i2, false, null, null);
                i2++;
            }
        }
        TimonTransmit.android_view_View_postDelayed(this.b, this.h, 500L);
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIL(long j, Function1 onRemoveView, Function0 animateDoneCallback) {
        C10XR mChatMsgBubbleView;
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        Intrinsics.checkNotNullParameter(onRemoveView, "onRemoveView");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String tag = FunctionExtensionKt.getTAG(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMember, imuid = ");
        sb.append(j);
        sb.append(", size = ");
        sb.append(this.c.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, tag, StringBuilderCache.release(sb), 1);
        int width = this.b.getWidth();
        int height = this.b.getHeight();
        if (width == 0 && height == 0) {
            this.b.invalidate();
            return;
        }
        int size = this.c.size();
        ArrayList arrayList = new ArrayList();
        for (C1821510xOM c1821510xOM : this.c) {
            if (j == c1821510xOM.LIZ) {
                arrayList.add(c1821510xOM);
            }
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        String tag2 = FunctionExtensionKt.getTAG(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("removeMember, imuid = ");
        sb2.append(j);
        sb2.append(", size = ");
        sb2.append(this.c.size());
        sb2.append("，getViewByImUid(imuid)=");
        sb2.append(LJIJJ(j));
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, tag2, StringBuilderCache.release(sb2), 1);
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayViewLJIJJ = LJIJJ(j);
        if (feedShareMemberInfoDisplayViewLJIJJ != null && (mChatMsgBubbleView = feedShareMemberInfoDisplayViewLJIJJ.getMChatMsgBubbleView()) != null) {
            mChatMsgBubbleView.LIZLLL();
        }
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayViewLJIJJ2 = LJIJJ(j);
        if (feedShareMemberInfoDisplayViewLJIJJ2 != null) {
            C1822360xPj.LJFF(feedShareMemberInfoDisplayViewLJIJJ2);
        }
        this.c.removeAll(arrayList);
        LJIILLIIL(Boolean.FALSE, 0.0f);
        String tag3 = FunctionExtensionKt.getTAG(this);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("removeMember, imuid = ");
        sb3.append(j);
        sb3.append(", size = ");
        sb3.append(this.c.size());
        sb3.append("，getViewByImUid(imuid)=");
        sb3.append(LJIJJ(j));
        sb3.append(", memberList =");
        sb3.append(this.c);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, tag3, StringBuilderCache.release(sb3), 1);
        animateDoneCallback.invoke();
        int i = 0;
        if (size >= 4) {
            int i2 = 0;
            do {
                LIZLLL(i2, true, null, null);
                i2++;
            } while (i2 < 7);
        }
        if (this.c.size() == 1) {
            do {
                LIZLLL(i, true, null, null);
                i++;
            } while (i < 7);
        }
        TimonTransmit.android_view_View_postDelayed(this.b, this.h, 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(int i, boolean z, Boolean bool, final Function0<Unit> function0) {
        C10XR mChatMsgBubbleView;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        View childAt = this.b.getChildAt(i);
        boolean z2 = childAt instanceof FeedShareMemberInfoDisplayView;
        Integer numValueOf = null;
        T t2 = childAt;
        if (!z2) {
            t2 = 0;
        }
        objectRef.element = t2;
        if (t2 == 0) {
            return;
        }
        boolean z3 = true;
        if (this.f.invoke().booleanValue() && (mChatMsgBubbleView = ((FeedShareMemberInfoDisplayView) objectRef.element).getMChatMsgBubbleView()) != null && mChatMsgBubbleView.isShowing() && bool == null) {
            return;
        }
        if (!z) {
            ((View) objectRef.element).setVisibility(0);
        } else if (((View) objectRef.element).getVisibility() == 8) {
            return;
        }
        if (this.e && bool != null && this.f.invoke().booleanValue()) {
            int iLJIJ = LJIJ(bool);
            C847280X5n c847280X5n = new C847280X5n((View) objectRef.element, iLJIJ, iLJIJ);
            c847280X5n.setDuration(320L);
            c847280X5n.setAnimationListener(new Animation.AnimationListener() { // from class: X.0xOh
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    if (XrAppEnvImpl.LIZ().LIZJ(XQContextImpl.LJIIIIZZ().getCurrentActivity())) {
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        ViewGroup.LayoutParams layoutParams = objectRef.element.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        this.LJIILL((LinearLayout.LayoutParams) layoutParams);
                    }
                }
            });
            ((View) objectRef.element).startAnimation(c847280X5n);
        } else {
            ViewGroup.LayoutParams layoutParams = ((View) objectRef.element).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = LJIJ(bool);
            layoutParams2.height = LJIJ(bool);
            layoutParams2.gravity = 17;
            if (!this.e) {
                layoutParams2.setMargins(C1814130xCS.LIZ(1).intValue(), 0, C1814130xCS.LIZ(1).intValue(), 0);
            } else {
                LJIILL(layoutParams2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) objectRef.element, layoutParams2);
            ((FeedShareMemberInfoDisplayView) objectRef.element).setScaleX(1.0f);
            ((FeedShareMemberInfoDisplayView) objectRef.element).setScaleY(1.0f);
            if (bool == null) {
                z3 = false;
            }
        }
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) objectRef.element;
        if (z3) {
            numValueOf = Integer.valueOf(LJIJ(bool) - C1814130xCS.LIZ(8).intValue());
        }
        feedShareMemberInfoDisplayView.LJIILLIIL(z3, numValueOf);
        if (this.e) {
            FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2 = (FeedShareMemberInfoDisplayView) objectRef.element;
            int iLJIJ2 = LJIJ(bool);
            if (feedShareMemberInfoDisplayView2.w.LIZ) {
                float f = iLJIJ2 / 2;
                ((RoundKornerFrameLayout) feedShareMemberInfoDisplayView2.LJIIIIZZ(R.id._0fa_res_0x7f0aac3a)).setCornerRadius(f);
                ((RoundKornerFrameLayout) feedShareMemberInfoDisplayView2.LJIIIIZZ(R.id.mgz)).setCornerRadius(f);
                return;
            }
            return;
        }
        ((RoundKornerFrameLayout) objectRef.element).setCornerRadius(C1814110xCQ.LIZIZ(6));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0xPU] */
    public FeedShareDisplayDelegate(Context context, VideoWindowLayout containerView, List<C1821510xOM> memberList, XrRoomInfo xrRoomInfo, boolean z, Function0<Boolean> isAllParticipantsCameraOff) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(isAllParticipantsCameraOff, "isAllParticipantsCameraOff");
        this.a = context;
        this.b = containerView;
        this.c = memberList;
        this.d = xrRoomInfo;
        this.e = z;
        this.f = isAllParticipantsCameraOff;
        this.g = LazyKt__LazyJVMKt.lazy(new Function0<FeedShareDetectListener>() { // from class: com.bytedance.android.xr.fusion.view.FeedShareDisplayDelegate$feedShareDetectListener$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FeedShareDetectListener invoke() {
                FeedShareDisplayDelegate feedShareDisplayDelegate = this.this$0;
                return new FeedShareDetectListener(feedShareDisplayDelegate.b, feedShareDisplayDelegate.c, feedShareDisplayDelegate.e);
            }
        });
        this.h = new Runnable() { // from class: X.0xPU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.LJ();
            }
        };
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJ(long j, CallerState status, C1828450xZY c1828450xZY, boolean z, boolean z2, Function0<Unit> function0) {
        Object next;
        Intrinsics.checkNotNullParameter(status, "status");
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayViewLJIJJ = LJIJJ(j);
        if (feedShareMemberInfoDisplayViewLJIJJ != null) {
            feedShareMemberInfoDisplayViewLJIJJ.LJIJI(status, c1828450xZY);
            return;
        }
        Iterator<T> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1821510xOM) next).LIZ == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1821510xOM c1821510xOM = (C1821510xOM) next;
        if (c1821510xOM == null) {
            return;
        }
        if (status == c1821510xOM.LIZLLL && Intrinsics.areEqual(c1828450xZY, c1821510xOM.LIZJ)) {
            return;
        }
        if (status.compareTo(c1821510xOM.LIZLLL) > 0) {
            c1821510xOM.LIZLLL = status;
        }
        if (c1828450xZY == null) {
            return;
        }
        c1821510xOM.LIZJ = c1828450xZY;
    }
}
