package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C02WK;
import X.C02WM;
import X.C1319804zJ;
import X.C1750250vXQ;
import X.C1753230vcE;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C2287308qy;
import X.C825140WIj;
import X.C825150WIk;
import X.C825160WIl;
import X.C825170WIm;
import X.C825180WIn;
import X.C825190WIo;
import X.C825200WIp;
import X.C825210WIq;
import X.C825220WIr;
import X.C825230WIs;
import X.C825240WIt;
import X.C825250WIu;
import X.InterfaceC1728110uxi;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS0S0303002_34;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageChatMaskApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageInputMaskApi;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class ChatStickTopBarUI extends NestedRipsUI<ChatStickTopBarLogic, C1753230vcE> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final long ANIM_DURATION;
    public final int BIGGER_SECOND_ITEM_MARGIN_OFFSET;
    public final int CLOSE_BAR_HEIGHT;
    public final int DOUBLE_HEIGHT;
    public final int FULL_SHADOW_DOUBLE_HEIGHT_FOR_BOTTOM_ITEM;
    public final int FULL_SHADOW_SINGLE_HEIGHT_FOR_BOTTOM_ITEM;
    public final int MAX_SHOW;
    public final int PADDING;
    public final int SCREEN_WIDTH;
    public final float SECOND_ITEM_ALPHA;
    public final int SECOND_ITEM_MARGIN_OFFSET;
    public final float SECOND_ITEM_WIDTH_BIAS;
    public final int SINGLE_HEIGHT;
    public final C1750250vXQ actionParam;
    public View closeBar;
    public final Lazy conversation$delegate;
    public final ValueAnimator expandAnimation;
    public FrameLayout framelayout;
    public final ValueAnimator narrowAnimation;
    public final SessionInfo sessioninfo;
    public ConstraintLayout thisView;
    public final ReadOnlyProperty topMessageChatMaskApi$delegate;
    public final ReadOnlyProperty topMessageInputMaskApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d16b6;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1750250vXQ getActionParam() {
        return this.actionParam;
    }

    private final Conversation getConversation() {
        return (Conversation) this.conversation$delegate.getValue();
    }

    public final TopMessageChatMaskApi getTopMessageChatMaskApi() {
        return (TopMessageChatMaskApi) this.topMessageChatMaskApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final TopMessageInputMaskApi getTopMessageInputMaskApi() {
        return (TopMessageInputMaskApi) this.topMessageInputMaskApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1753230vcE initialState() {
        return new C1753230vcE(58);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1753230vcE provideInitialState() {
        return new C1753230vcE(58);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        this.expandAnimation.removeAllListeners();
        this.expandAnimation.removeAllUpdateListeners();
        this.narrowAnimation.removeAllListeners();
        this.narrowAnimation.removeAllUpdateListeners();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatStickTopBarUI.class, "topMessageChatMaskApi", "getTopMessageChatMaskApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/topmsg/mask/TopMessageChatMaskApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChatStickTopBarUI.class, "topMessageInputMaskApi", "getTopMessageInputMaskApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/topmsg/mask/TopMessageInputMaskApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2287308qy(new ALambdaS918S0100000_34(this, 494)));
    }

    private final void updateItemsLpUnderExpendState() {
        FrameLayout frameLayout = this.framelayout;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout = null;
        }
        frameLayout.getChildCount();
        int i = this.SCREEN_WIDTH;
        int[] iArrCalculateEveryItemMarginTopByIndex = calculateEveryItemMarginTopByIndex();
        FrameLayout frameLayout3 = this.framelayout;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
        } else {
            frameLayout2 = frameLayout3;
        }
        Iterator<View> it = new C02WM(frameLayout2).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            View next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = next;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
            ChatStickTopBarItemView chatStickTopBarItemView = (ChatStickTopBarItemView) view;
            PriorityChatStickTopBarModel floatBarModule = chatStickTopBarItemView.getFloatBarModule();
            Intrinsics.checkNotNull(floatBarModule);
            int itemHeight = getItemHeight(floatBarModule);
            int i4 = iArrCalculateEveryItemMarginTopByIndex[i2];
            PriorityChatStickTopBarModel floatBarModule2 = chatStickTopBarItemView.getFloatBarModule();
            Intrinsics.checkNotNull(floatBarModule2);
            int fullShadowHeightForBottomItem = getFullShadowHeightForBottomItem(floatBarModule2);
            Integer numValueOf = Integer.valueOf(i);
            if (i2 != 0) {
                fullShadowHeightForBottomItem = (int) (fullShadowHeightForBottomItem - ((fullShadowHeightForBottomItem - itemHeight) * 1.0f));
            }
            changeItemLp(view, i4, numValueOf, Integer.valueOf(fullShadowHeightForBottomItem));
            chatStickTopBarItemView.setAlpha(1.0f);
            i2 = i3;
        }
    }

    private final void updateItemsLpUnderCloseState() {
        int secondItemMarginOffset;
        int i;
        FrameLayout frameLayout = this.framelayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout = null;
        }
        int childCount = frameLayout.getChildCount() - 1;
        float f = this.SCREEN_WIDTH * this.SECOND_ITEM_WIDTH_BIAS;
        FrameLayout frameLayout2 = this.framelayout;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout2, childCount);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
        PriorityChatStickTopBarModel floatBarModule = ((ChatStickTopBarItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getFloatBarModule();
        FrameLayout frameLayout3 = this.framelayout;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout3 = null;
        }
        Iterator<View> it = new C02WK(frameLayout3).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            View next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = next;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
            ChatStickTopBarItemView chatStickTopBarItemView = (ChatStickTopBarItemView) view;
            PriorityChatStickTopBarModel floatBarModule2 = chatStickTopBarItemView.getFloatBarModule();
            Intrinsics.checkNotNull(floatBarModule2);
            int itemHeight = getItemHeight(floatBarModule2);
            int fullShadowHeightForBottomItem = getFullShadowHeightForBottomItem(floatBarModule2);
            if (i2 < childCount) {
                Intrinsics.checkNotNull(floatBarModule);
                secondItemMarginOffset = getSecondItemMarginOffset(floatBarModule, floatBarModule2);
            } else {
                secondItemMarginOffset = 0;
            }
            if (i2 < childCount) {
                i = (int) f;
            } else {
                i = this.SCREEN_WIDTH;
            }
            Integer numValueOf = Integer.valueOf(i);
            float f2 = 0.0f;
            if (i2 != 0) {
                fullShadowHeightForBottomItem = (int) (itemHeight + ((1 - 0.0f) * (fullShadowHeightForBottomItem - itemHeight)));
            }
            changeItemLp(view, secondItemMarginOffset, numValueOf, Integer.valueOf(fullShadowHeightForBottomItem));
            if (i2 == 0) {
                f2 = this.SECOND_ITEM_ALPHA;
            } else {
                FrameLayout frameLayout4 = this.framelayout;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout4 = null;
                }
                if (i2 == frameLayout4.getChildCount() - 1) {
                    f2 = 1.0f;
                }
            }
            chatStickTopBarItemView.setAlpha(f2);
            i2 = i3;
        }
    }

    public final int[] calculateEveryItemMarginTopByIndex() {
        int i;
        FrameLayout frameLayout = this.framelayout;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout = null;
        }
        int childCount = frameLayout.getChildCount();
        int[] iArr = new int[childCount];
        FrameLayout frameLayout3 = this.framelayout;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout3 = null;
        }
        Iterator<View> it = new C825150WIk(frameLayout3).iterator();
        int i2 = 0;
        while (true) {
            C825140WIj c825140WIj = (C825140WIj) it;
            if (!c825140WIj.hasNext()) {
                break;
            }
            Object next = c825140WIj.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) next;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
            PriorityChatStickTopBarModel floatBarModule = ((ChatStickTopBarItemView) view).getFloatBarModule();
            Intrinsics.checkNotNull(floatBarModule);
            iArr[i2] = getItemHeight(floatBarModule);
            i2 = i3;
        }
        FrameLayout frameLayout4 = this.framelayout;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
        } else {
            frameLayout2 = frameLayout4;
        }
        int[] iArr2 = new int[frameLayout2.getChildCount()];
        int i4 = childCount - 1;
        for (int i5 = i4; -1 < i5; i5--) {
            if (i5 == i4) {
                i = 0;
            } else {
                int i6 = i5 + 1;
                i = iArr2[i6] + iArr[i6];
            }
            iArr2[i5] = i;
        }
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("totalAfterIndex:");
        sb.append(iArr2);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
        return iArr2;
    }

    public final void changeContainerLp(int i) {
        FrameLayout frameLayout = this.framelayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout = null;
        }
        IMExtKt.setHeight(frameLayout, i);
    }

    public final int getFullShadowHeightForBottomItem(PriorityChatStickTopBarModel priorityChatStickTopBarModel) {
        if (priorityChatStickTopBarModel.getDoubleLine()) {
            return this.FULL_SHADOW_DOUBLE_HEIGHT_FOR_BOTTOM_ITEM;
        }
        return this.FULL_SHADOW_SINGLE_HEIGHT_FOR_BOTTOM_ITEM;
    }

    public final int getItemHeight(PriorityChatStickTopBarModel priorityChatStickTopBarModel) {
        if (priorityChatStickTopBarModel.getDoubleLine()) {
            return this.DOUBLE_HEIGHT;
        }
        return this.SINGLE_HEIGHT;
    }

    private final void setBottomItemHeight(FrameLayout frameLayout) {
        ViewGroup.MarginLayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            ChatStickTopBarItemView chatStickTopBarItemView = (ChatStickTopBarItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            PriorityChatStickTopBarModel floatBarModule = chatStickTopBarItemView.getFloatBarModule();
            Intrinsics.checkNotNull(floatBarModule);
            ViewGroup.LayoutParams layoutParams2 = chatStickTopBarItemView.getLayoutParams();
            if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (layoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, getFullShadowHeightForBottomItem(floatBarModule));
            }
            layoutParams.height = getFullShadowHeightForBottomItem(floatBarModule);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(chatStickTopBarItemView, layoutParams);
        }
    }

    public final void performAsSingle(boolean z) {
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        View view;
        C1753230vcE c1753230vcE = (C1753230vcE) getUiState().getValue();
        if (c1753230vcE != null && (priorityQueue = c1753230vcE.g) != null && priorityQueue.size() == 1 && (view = this.closeBar) != null) {
            view.setVisibility(8);
        }
    }

    private final void updateOneFloatingBar(PriorityChatStickTopBarModel priorityChatStickTopBarModel) {
        FrameLayout frameLayout = this.framelayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout = null;
        }
        int childCount = frameLayout.getChildCount();
        KeyEvent.Callback callback = null;
        for (int i = 0; i < childCount; i++) {
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, i);
            Intrinsics.checkNotNullExpressionValue(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ChatStickTopBarItemView) && Intrinsics.areEqual(((ChatStickTopBarItemView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getFloatBarModule(), priorityChatStickTopBarModel)) {
                callback = callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        ChatStickTopBarItemView chatStickTopBarItemView = (ChatStickTopBarItemView) callback;
        if (chatStickTopBarItemView != null) {
            chatStickTopBarItemView.LIZLLL(getConversation(), priorityChatStickTopBarModel);
        }
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateItemView:newModel:");
        sb.append(priorityChatStickTopBarModel);
        sb.append(", size=");
        FrameLayout frameLayout2 = this.framelayout;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout2 = null;
        }
        sb.append(frameLayout2.getChildCount());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateContainerLpAfterDoBarChange(java.util.PriorityQueue<com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel> r5) {
        /*
            r4 = this;
            androidx.lifecycle.LiveData r0 = r4.getUiState()
            java.lang.Object r0 = r0.getValue()
            X.0vcE r0 = (X.C1753230vcE) r0
            if (r0 == 0) goto L7f
            int r0 = r0.c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L7f
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L53
            r3 = 0
            if (r5 == 0) goto Lc3
            java.util.List r0 = kotlin.collections.CollectionsKt.sorted(r5)
            if (r0 == 0) goto Lc3
            java.util.List r2 = kotlin.collections.CollectionsKt.reversed(r0)
            if (r2 == 0) goto Lc3
            int r1 = r5.size()
            int r0 = r4.MAX_SHOW
            int r0 = java.lang.Math.min(r1, r0)
            java.util.List r0 = r2.subList(r3, r0)
            if (r0 == 0) goto Lc3
            java.util.Iterator r1 = r0.iterator()
        L3e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel r0 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r4.getItemHeight(r0)
            int r3 = r3 + r0
            goto L3e
        L53:
            int r0 = r2.intValue()
            if (r0 != 0) goto L7f
            if (r5 == 0) goto Lc7
            java.util.Iterator r3 = r5.iterator()
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel r2 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel) r2
        L6b:
            r1 = r2
        L6c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb5
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel r2 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel) r2
            int r0 = r1.compareTo(r2)
            if (r0 >= 0) goto L6c
            goto L6b
        L7f:
            if (r5 == 0) goto La5
            java.util.Iterator r3 = r5.iterator()
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La5
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel r2 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel) r2
        L91:
            r1 = r2
        L92:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel r2 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel) r2
            int r0 = r1.compareTo(r2)
            if (r0 >= 0) goto L92
            goto L91
        La5:
            int r1 = r4.SINGLE_HEIGHT
            int r0 = r4.PADDING
            goto Lb2
        Laa:
            if (r1 == 0) goto La5
            int r1 = r4.getItemHeight(r1)
            int r0 = r4.PADDING
        Lb2:
            int r3 = r0 * 2
            goto Lc2
        Lb5:
            if (r1 == 0) goto Lc7
            int r1 = r4.getItemHeight(r1)
            int r0 = r4.PADDING
            int r0 = r0 * 2
            int r1 = r1 + r0
            int r3 = r4.BIGGER_SECOND_ITEM_MARGIN_OFFSET
        Lc2:
            int r3 = r3 + r1
        Lc3:
            r4.changeContainerLp(r3)
            return
        Lc7:
            int r1 = r4.SINGLE_HEIGHT
            int r0 = r4.PADDING
            int r0 = r0 * 2
            int r1 = r1 + r0
            int r3 = r4.SECOND_ITEM_MARGIN_OFFSET
            goto Lc2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI.updateContainerLpAfterDoBarChange(java.util.PriorityQueue):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close(boolean r7) {
        /*
            r6 = this;
            androidx.lifecycle.LiveData r0 = r6.getUiState()
            java.lang.Object r0 = r0.getValue()
            X.0vcE r0 = (X.C1753230vcE) r0
            if (r0 == 0) goto La0
            java.util.PriorityQueue<com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel> r0 = r0.g
            if (r0 == 0) goto La0
            int r0 = r0.size()
            r3 = 1
            if (r0 <= r3) goto La0
            androidx.lifecycle.LiveData r0 = r6.getUiState()
            java.lang.Object r0 = r0.getValue()
            X.0vcE r0 = (X.C1753230vcE) r0
            r4 = 0
            if (r0 == 0) goto L4c
            java.util.PriorityQueue<com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel> r0 = r0.g
            if (r0 == 0) goto L4c
            java.util.Iterator r5 = r0.iterator()
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r2 = r5.next()
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel r2 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel) r2
        L38:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r1 = r5.next()
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel r1 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel) r1
            int r0 = r2.compareTo(r1)
            if (r0 >= 0) goto L38
            r2 = r1
            goto L38
        L4c:
            int r1 = r6.SINGLE_HEIGHT
            goto L55
        L4f:
            if (r2 == 0) goto L4c
            int r1 = r6.getItemHeight(r2)
        L55:
            int r0 = r6.PADDING
            int r0 = r0 * 2
            int r1 = r1 + r0
            int r0 = r6.BIGGER_SECOND_ITEM_MARGIN_OFFSET
            int r1 = r1 + r0
            if (r7 == 0) goto L90
            android.widget.FrameLayout r0 = r6.framelayout
            if (r0 != 0) goto L8e
            java.lang.String r0 = "framelayout"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L68:
            r0 = 367(0x16f, float:5.14E-43)
            kotlin.jvm.internal.AFLambdaS332S0000000_34 r0 = kotlin.jvm.internal.AFLambdaS332S0000000_34.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS332S0000000_34 r0 = (kotlin.jvm.internal.AFLambdaS332S0000000_34) r0
            r6.animationClose(r4, r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageChatMaskApi r0 = r6.getTopMessageChatMaskApi()
            android.animation.Animator r1 = r0.getMaskAlphaAnimator(r3)
            com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageInputMaskApi r0 = r6.getTopMessageInputMaskApi()
            android.animation.Animator r0 = r0.getMaskAlphaAnimator(r3)
            if (r1 == 0) goto L88
            r1.start()
        L88:
            if (r0 == 0) goto L8d
            r0.start()
        L8d:
            return
        L8e:
            r4 = r0
            goto L68
        L90:
            r6.changeContainerLp(r1)
            r6.updateItemsLpUnderCloseState()
            android.view.View r1 = r6.closeBar
            if (r1 == 0) goto L8d
            r0 = 8
            r1.setVisibility(r0)
            return
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI.close(boolean):void");
    }

    public final void expand(boolean z) {
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        int size;
        int itemHeight;
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue2;
        List listSorted;
        List listReversed;
        List<PriorityChatStickTopBarModel> listSubList;
        C1753230vcE c1753230vcE = (C1753230vcE) getUiState().getValue();
        if (c1753230vcE != null && (priorityQueue = c1753230vcE.g) != null && (size = priorityQueue.size()) > 1) {
            C1753230vcE c1753230vcE2 = (C1753230vcE) getUiState().getValue();
            FrameLayout frameLayout = null;
            if (c1753230vcE2 != null && (priorityQueue2 = c1753230vcE2.g) != null && (listSorted = CollectionsKt___CollectionsKt.sorted(priorityQueue2)) != null && (listReversed = CollectionsKt___CollectionsKt.reversed(listSorted)) != null && (listSubList = listReversed.subList(0, Math.min(size, this.MAX_SHOW))) != null) {
                itemHeight = 0;
                for (PriorityChatStickTopBarModel priorityChatStickTopBarModel : listSubList) {
                    Intrinsics.checkNotNull(priorityChatStickTopBarModel);
                    itemHeight += getItemHeight(priorityChatStickTopBarModel);
                }
            } else {
                itemHeight = 0;
            }
            if (z) {
                FrameLayout frameLayout2 = this.framelayout;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                } else {
                    frameLayout = frameLayout2;
                }
                animationExpand(frameLayout, itemHeight, AFLambdaS332S0000000_34.get$arr$(368));
                return;
            }
            changeContainerLp(itemHeight);
            updateItemsLpUnderExpendState();
            View view = this.closeBar;
            if (view == null) {
                return;
            }
            view.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        Intrinsics.checkNotNull(viewOnCreateView, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewOnCreateView;
        this.thisView = constraintLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thisView");
            constraintLayout = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.jj__res_0x7f0a416d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.framelayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ConstraintLayout constraintLayout2 = this.thisView;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thisView");
            constraintLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.dwo);
        this.closeBar = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(this, 335));
        }
        RipsLiveDataDslKt.LJ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI.onCreateView.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1753230vcE) obj).c);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI.onCreateView.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1753230vcE) obj).d);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2287308qy(new ALambdaS918S0100000_34(this, 495)));
        RipsLiveDataDslKt.LJ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI.onCreateView.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1753230vcE) obj).e;
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI.onCreateView.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1753230vcE) obj).g;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2287308qy(new ALambdaS918S0100000_34(this, 496)));
        ConstraintLayout constraintLayout3 = this.thisView;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thisView");
            return null;
        }
        return constraintLayout3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    /* JADX WARN: Type inference failed for: r1v31, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    private final void refreshList(PriorityQueue<PriorityChatStickTopBarModel> priorityQueue) {
        Integer numValueOf;
        Integer numValueOf2;
        float f;
        float f2;
        float f3;
        List<PriorityChatStickTopBarModel> listSorted;
        FrameLayout frameLayout = this.framelayout;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout = null;
        }
        int childCount = frameLayout.getChildCount();
        FrameLayout frameLayout3 = this.framelayout;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshList:removeAllViews,removeCount=");
        sb.append(childCount);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        updateContainerLpAfterDoBarChange(priorityQueue);
        if (priorityQueue != null && (listSorted = CollectionsKt___CollectionsKt.sorted(priorityQueue)) != null) {
            for (PriorityChatStickTopBarModel priorityChatStickTopBarModel : listSorted) {
                FrameLayout frameLayout4 = this.framelayout;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout4 = null;
                }
                Intrinsics.checkNotNull(priorityChatStickTopBarModel);
                FrameLayout frameLayout5 = this.framelayout;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout5 = null;
                }
                frameLayout4.addView(generateItemView(priorityChatStickTopBarModel, frameLayout5.getChildCount(), priorityQueue.size()));
            }
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.NewFloatingBar;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshList:forEach addView:newList.size=");
        if (priorityQueue != null) {
            numValueOf = Integer.valueOf(priorityQueue.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        C1753230vcE c1753230vcE = (C1753230vcE) getUiState().getValue();
        if (c1753230vcE != null) {
            numValueOf2 = Integer.valueOf(c1753230vcE.c);
        } else {
            numValueOf2 = null;
        }
        FrameLayout frameLayout6 = this.framelayout;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout6 = null;
        }
        int i = 0;
        if (frameLayout6.getChildCount() == 1) {
            FrameLayout frameLayout7 = this.framelayout;
            if (frameLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            } else {
                frameLayout2 = frameLayout7;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout2, 0).setAlpha(1.0f);
            ((ChatStickTopBarLogic) getLogic()).logShowItems(-1);
            getLogic().setState(AFLambdaS392S0000000_34.get$arr$(135));
            return;
        }
        int state = DrawerStateEnum.DrawerSingle.getState();
        if (numValueOf2 != null && numValueOf2.intValue() == state) {
            FrameLayout frameLayout8 = this.framelayout;
            if (frameLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                frameLayout8 = null;
            }
            if (frameLayout8.getChildCount() > 1) {
                FrameLayout frameLayout9 = this.framelayout;
                if (frameLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout9 = null;
                }
                Iterator<View> it = new C825190WIo(frameLayout9).iterator();
                while (true) {
                    C825180WIn c825180WIn = (C825180WIn) it;
                    if (c825180WIn.hasNext()) {
                        Object next = c825180WIn.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        View view = (View) next;
                        if (i == 0) {
                            f3 = this.SECOND_ITEM_ALPHA;
                        } else {
                            FrameLayout frameLayout10 = this.framelayout;
                            if (frameLayout10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                                frameLayout10 = null;
                            }
                            if (i == frameLayout10.getChildCount() - 1) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                        }
                        view.setAlpha(f3);
                        i = i2;
                    } else {
                        getLogic().setState(AFLambdaS392S0000000_34.get$arr$(136));
                        return;
                    }
                }
            }
        }
        if (childCount == 0) {
            FrameLayout frameLayout11 = this.framelayout;
            if (frameLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                frameLayout11 = null;
            }
            if (frameLayout11.getChildCount() > 1) {
                FrameLayout frameLayout12 = this.framelayout;
                if (frameLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout12 = null;
                }
                Iterator<View> it2 = new C825210WIq(frameLayout12).iterator();
                while (true) {
                    C825200WIp c825200WIp = (C825200WIp) it2;
                    if (c825200WIp.hasNext()) {
                        Object next2 = c825200WIp.next();
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        View view2 = (View) next2;
                        if (i == 0) {
                            f2 = this.SECOND_ITEM_ALPHA;
                        } else {
                            FrameLayout frameLayout13 = this.framelayout;
                            if (frameLayout13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                                frameLayout13 = null;
                            }
                            if (i == frameLayout13.getChildCount() - 1) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                        }
                        view2.setAlpha(f2);
                        i = i3;
                    } else {
                        C1848800y6N.LJLLL(getConversation(), null, DrawerStateEnum.DrawerClose.getState(), null);
                        return;
                    }
                }
            }
        }
        int state2 = DrawerStateEnum.DrawerClose.getState();
        if (numValueOf2 != null && numValueOf2.intValue() == state2) {
            FrameLayout frameLayout14 = this.framelayout;
            if (frameLayout14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                frameLayout14 = null;
            }
            Iterator<View> it3 = new C825230WIs(frameLayout14).iterator();
            while (true) {
                C825220WIr c825220WIr = (C825220WIr) it3;
                if (!c825220WIr.hasNext()) {
                    return;
                }
                Object next3 = c825220WIr.next();
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view3 = (View) next3;
                if (i == 0) {
                    f = this.SECOND_ITEM_ALPHA;
                } else {
                    FrameLayout frameLayout15 = this.framelayout;
                    if (frameLayout15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                        frameLayout15 = null;
                    }
                    if (i == frameLayout15.getChildCount() - 1) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                }
                view3.setAlpha(f);
                i = i4;
            }
        } else {
            int state3 = DrawerStateEnum.DrawerOpen.getState();
            if (numValueOf2 == null || numValueOf2.intValue() != state3) {
                return;
            }
            FrameLayout frameLayout16 = this.framelayout;
            if (frameLayout16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            } else {
                frameLayout2 = frameLayout16;
            }
            Iterator<View> it4 = new C825250WIu(frameLayout2).iterator();
            while (true) {
                C825240WIt c825240WIt = (C825240WIt) it4;
                if (!c825240WIt.hasNext()) {
                    return;
                }
                Object next4 = c825240WIt.next();
                int i5 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((View) next4).setAlpha(1.0f);
                i = i5;
            }
        }
    }

    public final int getSecondItemMarginOffset(PriorityChatStickTopBarModel priorityChatStickTopBarModel, PriorityChatStickTopBarModel priorityChatStickTopBarModel2) {
        int itemHeight = getItemHeight(priorityChatStickTopBarModel);
        int itemHeight2 = getItemHeight(priorityChatStickTopBarModel2);
        if (itemHeight2 == itemHeight) {
            return this.SECOND_ITEM_MARGIN_OFFSET;
        }
        if (itemHeight2 < itemHeight) {
            return this.BIGGER_SECOND_ITEM_MARGIN_OFFSET;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarUI(InterfaceC1728110uxi ripsContext, C1750250vXQ c1750250vXQ) {
        super(ripsContext, true, true, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.actionParam = c1750250vXQ;
        this.topMessageChatMaskApi$delegate = getInjectionAware().LJIIIZ(this, TopMessageChatMaskApi.class, null);
        this.topMessageInputMaskApi$delegate = getInjectionAware().LJIIIZ(this, TopMessageInputMaskApi.class, null);
        this.sessioninfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.conversation$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 390));
        float f = 16;
        this.SINGLE_HEIGHT = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.DOUBLE_HEIGHT = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.FULL_SHADOW_SINGLE_HEIGHT_FOR_BOTTOM_ITEM = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.FULL_SHADOW_DOUBLE_HEIGHT_FOR_BOTTOM_ITEM = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 82, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.SECOND_ITEM_MARGIN_OFFSET = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.BIGGER_SECOND_ITEM_MARGIN_OFFSET = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.SECOND_ITEM_WIDTH_BIAS = 0.95f;
        this.SECOND_ITEM_ALPHA = 1.0f;
        this.MAX_SHOW = 8;
        this.CLOSE_BAR_HEIGHT = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.PADDING = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.ANIM_DURATION = 200L;
        this.narrowAnimation = ObjectAnimator.ofFloat(1.0f, 0.0f);
        this.expandAnimation = ObjectAnimator.ofFloat(0.0f, 1.0f);
        this.SCREEN_WIDTH = ScreenUtils.getScreenWidth2((Context) getInjectionAware().get(Context.class, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    private final void deleteOneFloatingBar(PriorityChatStickTopBarModel priorityChatStickTopBarModel, PriorityQueue<PriorityChatStickTopBarModel> priorityQueue) {
        Integer numValueOf;
        C1753230vcE c1753230vcE = (C1753230vcE) getUiState().getValue();
        FrameLayout frameLayout = null;
        if (c1753230vcE != null) {
            numValueOf = Integer.valueOf(c1753230vcE.c);
        } else {
            numValueOf = null;
        }
        FrameLayout frameLayout2 = this.framelayout;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout2 = null;
        }
        int childCount = frameLayout2.getChildCount();
        View view = null;
        int i = -1;
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout2, i2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ChatStickTopBarItemView) && Intrinsics.areEqual(((ChatStickTopBarItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getFloatBarModule(), priorityChatStickTopBarModel)) {
                i = i2;
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        if (view != null) {
            int state = DrawerStateEnum.DrawerOpen.getState();
            if (numValueOf != null && numValueOf.intValue() == state) {
                ArrayList arrayList = new ArrayList();
                FrameLayout frameLayout3 = this.framelayout;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout3 = null;
                }
                int childCount2 = frameLayout3.getChildCount();
                for (int i3 = 0; i3 < childCount2; i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout3, i3);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "getChildAt(...)");
                    if (i3 < i) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
                        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                    }
                }
                FrameLayout frameLayout4 = this.framelayout;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout4, view);
                ChatStickTopBarItemView chatStickTopBarItemView = (ChatStickTopBarItemView) view;
                PriorityChatStickTopBarModel floatBarModule = chatStickTopBarItemView.getFloatBarModule();
                Intrinsics.checkNotNull(floatBarModule);
                int itemHeight = getItemHeight(floatBarModule);
                chatStickTopBarItemView.o = null;
                chatStickTopBarItemView.n = null;
                chatStickTopBarItemView.f = null;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    View view2 = (View) it.next();
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    changeItemLp(view2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin - itemHeight, Integer.valueOf(this.SCREEN_WIDTH), null);
                    arrayList2.add(Unit.INSTANCE);
                }
                FrameLayout frameLayout5 = this.framelayout;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout5 = null;
                }
                setBottomItemHeight(frameLayout5);
            } else {
                int state2 = DrawerStateEnum.DrawerClose.getState();
                if (numValueOf != null && numValueOf.intValue() == state2) {
                    FrameLayout frameLayout6 = this.framelayout;
                    if (frameLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                        frameLayout6 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout6, view);
                    ChatStickTopBarItemView chatStickTopBarItemView2 = (ChatStickTopBarItemView) view;
                    chatStickTopBarItemView2.o = null;
                    chatStickTopBarItemView2.n = null;
                    chatStickTopBarItemView2.f = null;
                    FrameLayout frameLayout7 = this.framelayout;
                    if (frameLayout7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                        frameLayout7 = null;
                    }
                    if (frameLayout7.getChildCount() > 0) {
                        FrameLayout frameLayout8 = this.framelayout;
                        if (frameLayout8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                            frameLayout8 = null;
                        }
                        FrameLayout frameLayout9 = this.framelayout;
                        if (frameLayout9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                            frameLayout9 = null;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout8, frameLayout9.getChildCount() - 1);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.setAlpha(1.0f);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                        Integer numValueOf2 = Integer.valueOf(this.SCREEN_WIDTH);
                        PriorityChatStickTopBarModel floatBarModule2 = ((ChatStickTopBarItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3).getFloatBarModule();
                        Intrinsics.checkNotNull(floatBarModule2);
                        changeItemLp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, 0, numValueOf2, Integer.valueOf(getFullShadowHeightForBottomItem(floatBarModule2)));
                    }
                    FrameLayout frameLayout10 = this.framelayout;
                    if (frameLayout10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                        frameLayout10 = null;
                    }
                    if (frameLayout10.getChildCount() > 1) {
                        FrameLayout frameLayout11 = this.framelayout;
                        if (frameLayout11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                            frameLayout11 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout11, 0).setAlpha(this.SECOND_ITEM_ALPHA);
                    }
                } else {
                    FrameLayout frameLayout12 = this.framelayout;
                    if (frameLayout12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                        frameLayout12 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout12, view);
                    ChatStickTopBarItemView chatStickTopBarItemView3 = (ChatStickTopBarItemView) view;
                    chatStickTopBarItemView3.o = null;
                    chatStickTopBarItemView3.n = null;
                    chatStickTopBarItemView3.f = null;
                }
            }
            FrameLayout frameLayout13 = this.framelayout;
            if (frameLayout13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            } else {
                frameLayout = frameLayout13;
            }
            if (frameLayout.getChildCount() == 1) {
                int state3 = DrawerStateEnum.DrawerOpen.getState();
                if (numValueOf == null || numValueOf.intValue() != state3) {
                    ((ChatStickTopBarLogic) getLogic()).logShowItems(-1);
                }
                getLogic().setState(AFLambdaS392S0000000_34.get$arr$(134));
                return;
            }
            updateContainerLpAfterDoBarChange(priorityQueue);
            int state4 = DrawerStateEnum.DrawerClose.getState();
            if (numValueOf != null && numValueOf.intValue() == state4) {
                updateItemsLpUnderCloseState();
            }
            int state5 = DrawerStateEnum.DrawerOpen.getState();
            if (numValueOf == null || numValueOf.intValue() != state5) {
                return;
            }
            updateItemsLpUnderExpendState();
        }
    }

    public final void doBarChange(final Pair<Integer, ? extends PriorityChatStickTopBarModel> pair, final PriorityQueue<PriorityChatStickTopBarModel> priorityQueue) {
        boolean z;
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("in doBarChange:is some animation Running?");
        boolean z2 = true;
        if (!this.expandAnimation.isRunning() && !this.narrowAnimation.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        ConstraintLayout constraintLayout = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        if (((Number) FixChatStickTopBar.LIZ.getValue()).intValue() != 1) {
            z2 = false;
        }
        if (z2 && (this.expandAnimation.isRunning() || this.narrowAnimation.isRunning())) {
            ConstraintLayout constraintLayout2 = this.thisView;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thisView");
            } else {
                constraintLayout = constraintLayout2;
            }
            TimonTransmit.android_view_View_postDelayed(constraintLayout, new Runnable() { // from class: X.0vcF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.doBarChange(pair, priorityQueue);
                }
            }, this.ANIM_DURATION);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doBarChange:changeOne = ");
        sb2.append(pair);
        sb2.append(", floatingBarList.size = ");
        sb2.append(priorityQueue.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (priorityQueue.isEmpty()) {
            ConstraintLayout constraintLayout3 = this.thisView;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thisView");
                constraintLayout3 = null;
            }
            constraintLayout3.setVisibility(8);
        } else {
            ConstraintLayout constraintLayout4 = this.thisView;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thisView");
                constraintLayout4 = null;
            }
            constraintLayout4.setVisibility(0);
        }
        if (pair != null) {
            int iIntValue = pair.getFirst().intValue();
            if (iIntValue == DrawerOpt.Add.getOpt()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("DrawerOpt.Add:");
                PriorityChatStickTopBarModel second = pair.getSecond();
                Intrinsics.checkNotNull(second);
                sb3.append(second);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                PriorityChatStickTopBarModel second2 = pair.getSecond();
                Intrinsics.checkNotNull(second2);
                addOneFloatingBar(second2, priorityQueue.size(), priorityQueue);
                return;
            }
            if (iIntValue == DrawerOpt.Delete.getOpt()) {
                PriorityChatStickTopBarModel second3 = pair.getSecond();
                Intrinsics.checkNotNull(second3);
                deleteOneFloatingBar(second3, priorityQueue);
                return;
            } else {
                PriorityChatStickTopBarModel second4 = pair.getSecond();
                Intrinsics.checkNotNull(second4);
                updateOneFloatingBar(second4);
                return;
            }
        }
        refreshList(priorityQueue);
    }

    public final boolean animationClose(final FrameLayout frameLayout, final int i, final Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        if (frameLayout == null || frameLayout.getVisibility() == 8) {
            return false;
        }
        if (this.narrowAnimation.isRunning()) {
            return true;
        }
        if (this.expandAnimation.isRunning()) {
            this.expandAnimation.cancel();
        }
        TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0vcD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout frameLayout2 = frameLayout;
                final ChatStickTopBarUI chatStickTopBarUI = this;
                int i2 = i;
                final Function0<Unit> function0 = onEnd;
                int height = frameLayout2.getHeight();
                ValueAnimator valueAnimator = chatStickTopBarUI.narrowAnimation;
                float f = chatStickTopBarUI.SCREEN_WIDTH;
                float f2 = chatStickTopBarUI.SECOND_ITEM_WIDTH_BIAS * f;
                float f3 = f - f2;
                valueAnimator.removeAllListeners();
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.setDuration(chatStickTopBarUI.ANIM_DURATION);
                int i3 = height - i2;
                FrameLayout frameLayout3 = chatStickTopBarUI.framelayout;
                FrameLayout frameLayout4 = null;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout3 = null;
                }
                int childCount = frameLayout3.getChildCount() - 1;
                int[] iArrCalculateEveryItemMarginTopByIndex = chatStickTopBarUI.calculateEveryItemMarginTopByIndex();
                FrameLayout frameLayout5 = chatStickTopBarUI.framelayout;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                } else {
                    frameLayout4 = frameLayout5;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout4, childCount);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
                valueAnimator.addUpdateListener(new AUListenerS0S0303002_34(f2, f3, chatStickTopBarUI, i2, i3, childCount, ((ChatStickTopBarItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getFloatBarModule(), iArrCalculateEveryItemMarginTopByIndex, 0));
                Intrinsics.checkNotNull(valueAnimator);
                TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.0vcH
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        function0.invoke();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        View view = chatStickTopBarUI.closeBar;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    }
                });
                chatStickTopBarUI.narrowAnimation.start();
            }
        });
        return true;
    }

    public final boolean animationExpand(FrameLayout frameLayout, int i, final Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        if (frameLayout == null) {
            return false;
        }
        if (frameLayout.getVisibility() == 0 && frameLayout.getHeight() == i) {
            return false;
        }
        if (this.expandAnimation.isRunning()) {
            return true;
        }
        if (this.narrowAnimation.isRunning()) {
            this.narrowAnimation.cancel();
        }
        int height = frameLayout.getHeight();
        float f = this.SCREEN_WIDTH;
        float f2 = f * this.SECOND_ITEM_WIDTH_BIAS;
        float f3 = f - f2;
        int[] iArrCalculateEveryItemMarginTopByIndex = calculateEveryItemMarginTopByIndex();
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expandAnimation.apply:");
        sb.append(iArrCalculateEveryItemMarginTopByIndex);
        sb.append(".size=");
        sb.append(iArrCalculateEveryItemMarginTopByIndex.length);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
        ValueAnimator valueAnimator = this.expandAnimation;
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.setDuration(this.ANIM_DURATION);
        int i2 = i - height;
        FrameLayout frameLayout2 = this.framelayout;
        FrameLayout frameLayout3 = null;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout2 = null;
        }
        int childCount = frameLayout2.getChildCount() - 1;
        FrameLayout frameLayout4 = this.framelayout;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
        } else {
            frameLayout3 = frameLayout4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout3, childCount);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
        valueAnimator.addUpdateListener(new AUListenerS0S0303002_34(f2, f3, this, height, i2, childCount, ((ChatStickTopBarItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getFloatBarModule(), iArrCalculateEveryItemMarginTopByIndex, 1));
        Intrinsics.checkNotNull(valueAnimator);
        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.0vcI
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view = this.a.closeBar;
                if (view != null) {
                    view.setVisibility(0);
                }
                onEnd.invoke();
            }
        });
        this.expandAnimation.start();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    private final void addOneFloatingBar(PriorityChatStickTopBarModel priorityChatStickTopBarModel, int i, PriorityQueue<PriorityChatStickTopBarModel> priorityQueue) {
        int childCount;
        Integer numValueOf;
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue2;
        List listSorted;
        C1753230vcE c1753230vcE = (C1753230vcE) getUiState().getValue();
        if (c1753230vcE != null && (priorityQueue2 = c1753230vcE.g) != null && (listSorted = CollectionsKt___CollectionsKt.sorted(priorityQueue2)) != null) {
            Iterator it = listSorted.iterator();
            childCount = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((PriorityChatStickTopBarModel) it.next()).getId(), priorityChatStickTopBarModel.getId())) {
                        break;
                    } else {
                        childCount++;
                    }
                } else {
                    childCount = -1;
                    break;
                }
            }
        } else {
            FrameLayout frameLayout = this.framelayout;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                frameLayout = null;
            }
            childCount = frameLayout.getChildCount();
        }
        FrameLayout frameLayout2 = this.framelayout;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout2 = null;
        }
        if (childCount > frameLayout2.getChildCount()) {
            FrameLayout frameLayout3 = this.framelayout;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                frameLayout3 = null;
            }
            childCount = frameLayout3.getChildCount();
        }
        ChatStickTopBarItemView chatStickTopBarItemViewGenerateItemView = generateItemView(priorityChatStickTopBarModel, childCount, i);
        FrameLayout frameLayout4 = this.framelayout;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout4 = null;
        }
        frameLayout4.addView(chatStickTopBarItemViewGenerateItemView, childCount);
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addItemView:newModel:");
        sb.append(priorityChatStickTopBarModel);
        sb.append(", position:");
        sb.append(childCount);
        sb.append("，size=");
        FrameLayout frameLayout5 = this.framelayout;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout5 = null;
        }
        sb.append(frameLayout5.getChildCount());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1753230vcE c1753230vcE2 = (C1753230vcE) getUiState().getValue();
        if (c1753230vcE2 != null) {
            numValueOf = Integer.valueOf(c1753230vcE2.c);
        } else {
            numValueOf = null;
        }
        FrameLayout frameLayout6 = this.framelayout;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout6 = null;
        }
        if (frameLayout6.getChildCount() == 1) {
            C1753230vcE c1753230vcE3 = (C1753230vcE) getUiState().getValue();
            if (c1753230vcE3 == null || c1753230vcE3.f == 0) {
                ((ChatStickTopBarLogic) getLogic()).logShowItems(-1);
            }
            getLogic().setState(AFLambdaS392S0000000_34.get$arr$(132));
            return;
        }
        int state = DrawerStateEnum.DrawerSingle.getState();
        if (numValueOf != null && numValueOf.intValue() == state) {
            ((ChatStickTopBarLogic) getLogic()).logShowItems(0);
            getLogic().setState(AFLambdaS392S0000000_34.get$arr$(133));
            return;
        }
        updateContainerLpAfterDoBarChange(priorityQueue);
        int state2 = DrawerStateEnum.DrawerClose.getState();
        if (numValueOf != null && numValueOf.intValue() == state2) {
            updateItemsLpUnderCloseState();
        }
        int state3 = DrawerStateEnum.DrawerOpen.getState();
        if (numValueOf == null || numValueOf.intValue() != state3) {
            return;
        }
        updateItemsLpUnderExpendState();
        GeneralFloatingBar originModel = priorityChatStickTopBarModel.getOriginModel();
        if (originModel != null && originModel.getBarType() == 104) {
            ChatStickTopBarLogic chatStickTopBarLogic = (ChatStickTopBarLogic) getLogic();
            if (chatStickTopBarLogic == null) {
                return;
            }
            chatStickTopBarLogic.logShowFloatingBannerNew(getConversation(), priorityChatStickTopBarModel.getOriginModel(), numValueOf.intValue());
            return;
        }
        C1848800y6N.LJLLL(getConversation(), priorityChatStickTopBarModel.getOriginModel(), numValueOf.intValue(), null);
    }

    private final ChatStickTopBarItemView generateItemView(PriorityChatStickTopBarModel priorityChatStickTopBarModel, int i, int i2) {
        Integer numValueOf;
        PriorityChatStickTopBarModel next;
        float f;
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        ViewGroup.MarginLayoutParams layoutParams;
        boolean z;
        LiveData liveDataLIZIZ;
        ChatStickTopBarItemView chatStickTopBarItemView = new ChatStickTopBarItemView((Context) getInjectionAware().get(Context.class, null));
        ChatStickTopBarLogic logic = (ChatStickTopBarLogic) getLogic();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        chatStickTopBarItemView.o = logic;
        LiveData<C1753230vcE> exposureStateLiveData = logic.getExposureStateLiveData();
        if (exposureStateLiveData != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureStateLiveData, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView$attachLogic$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1753230vcE) obj).c);
            }
        })) != null) {
            liveDataLIZIZ.observe(lifecycleOwner, new C1319804zJ(new ALambdaS918S0100000_34(chatStickTopBarItemView, 481)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(chatStickTopBarItemView, new ACListenerS16S0200000_2(chatStickTopBarItemView, logic, 627));
        C1754270vdu.LJFF().LJJIIJ();
        chatStickTopBarItemView.LIZLLL(getConversation(), priorityChatStickTopBarModel);
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateItemView：");
        sb.append(chatStickTopBarItemView);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, getItemHeight(priorityChatStickTopBarModel));
        layoutParams2.gravity = 1;
        C1753230vcE c1753230vcE = (C1753230vcE) getUiState().getValue();
        if (c1753230vcE != null) {
            numValueOf = Integer.valueOf(c1753230vcE.c);
        } else {
            numValueOf = null;
        }
        int state = DrawerStateEnum.DrawerOpen.getState();
        if (numValueOf != null && numValueOf.intValue() == state) {
            ArrayList arrayList = new ArrayList();
            FrameLayout frameLayout = this.framelayout;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                frameLayout = null;
            }
            int childCount = frameLayout.getChildCount();
            int itemHeight = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, i3);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                if (i3 >= 0 && i3 < i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
                    arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                } else {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
                    PriorityChatStickTopBarModel floatBarModule = ((ChatStickTopBarItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getFloatBarModule();
                    Intrinsics.checkNotNull(floatBarModule);
                    itemHeight += getItemHeight(floatBarModule);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ChatStickTopBarItemView chatStickTopBarItemView2 = (ChatStickTopBarItemView) it.next();
                ViewGroup.LayoutParams layoutParams3 = chatStickTopBarItemView2.getLayoutParams();
                if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (layoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                    PriorityChatStickTopBarModel floatBarModule2 = chatStickTopBarItemView2.getFloatBarModule();
                    Intrinsics.checkNotNull(floatBarModule2);
                    layoutParams = new FrameLayout.LayoutParams(-1, getItemHeight(floatBarModule2));
                }
                int i4 = layoutParams.topMargin;
                PriorityChatStickTopBarModel floatBarModule3 = chatStickTopBarItemView2.getFloatBarModule();
                Intrinsics.checkNotNull(floatBarModule3);
                changeItemLp(chatStickTopBarItemView2, i4 + getItemHeight(floatBarModule3), null, null);
                arrayList2.add(Unit.INSTANCE);
            }
            FrameLayout frameLayout2 = this.framelayout;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                frameLayout2 = null;
            }
            frameLayout2.getChildCount();
            layoutParams2.topMargin = itemHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(chatStickTopBarItemView, layoutParams2);
            FrameLayout frameLayout3 = this.framelayout;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                frameLayout3 = null;
            }
            setBottomItemHeight(frameLayout3);
            IMModuleTag iMModuleTag2 = IMModuleTag.NewFloatingBar;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("generateItemView1：");
            sb2.append(chatStickTopBarItemView);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return chatStickTopBarItemView;
        }
        int state2 = DrawerStateEnum.DrawerClose.getState();
        if (numValueOf != null && numValueOf.intValue() == state2) {
            float f2 = 0.0f;
            if (i != i2 - 1) {
                C1753230vcE c1753230vcE2 = (C1753230vcE) getUiState().getValue();
                if (c1753230vcE2 != null && (priorityQueue = c1753230vcE2.g) != null) {
                    Iterator<PriorityChatStickTopBarModel> it2 = priorityQueue.iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        while (it2.hasNext()) {
                            PriorityChatStickTopBarModel next2 = it2.next();
                            if (next.compareTo(next2) < 0) {
                                next = next2;
                            }
                        }
                    } else {
                        throw new NoSuchElementException();
                    }
                } else {
                    next = null;
                }
                Intrinsics.checkNotNull(next);
                PriorityChatStickTopBarModel floatBarModule4 = chatStickTopBarItemView.getFloatBarModule();
                Intrinsics.checkNotNull(floatBarModule4);
                layoutParams2.topMargin = getSecondItemMarginOffset(next, floatBarModule4);
                layoutParams2.width = (int) (this.SCREEN_WIDTH * this.SECOND_ITEM_WIDTH_BIAS);
                PriorityChatStickTopBarModel floatBarModule5 = chatStickTopBarItemView.getFloatBarModule();
                Intrinsics.checkNotNull(floatBarModule5);
                layoutParams2.height = getFullShadowHeightForBottomItem(floatBarModule5);
                if (i == 0) {
                    f = this.SECOND_ITEM_ALPHA;
                } else {
                    f = 0.0f;
                }
                chatStickTopBarItemView.setAlpha(f);
                FrameLayout frameLayout4 = this.framelayout;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout4 = null;
                }
                Iterator<View> it3 = new C825170WIm(frameLayout4).iterator();
                int i5 = 0;
                while (true) {
                    C825160WIl c825160WIl = (C825160WIl) it3;
                    if (!c825160WIl.hasNext()) {
                        break;
                    }
                    Object next3 = c825160WIl.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View view = (View) next3;
                    FrameLayout frameLayout5 = this.framelayout;
                    if (frameLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                        frameLayout5 = null;
                    }
                    if (i5 < frameLayout5.getChildCount() - 1) {
                        view.setAlpha(0.0f);
                    }
                    i5 = i6;
                }
                if (i != 0) {
                    FrameLayout frameLayout6 = this.framelayout;
                    if (frameLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                        frameLayout6 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout6, 0).setAlpha(this.SECOND_ITEM_ALPHA);
                }
            } else {
                layoutParams2.topMargin = 0;
                layoutParams2.width = this.SCREEN_WIDTH;
                PriorityChatStickTopBarModel floatBarModule6 = chatStickTopBarItemView.getFloatBarModule();
                Intrinsics.checkNotNull(floatBarModule6);
                layoutParams2.height = getFullShadowHeightForBottomItem(floatBarModule6);
                chatStickTopBarItemView.setAlpha(1.0f);
                FrameLayout frameLayout7 = this.framelayout;
                if (frameLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                    frameLayout7 = null;
                }
                if (frameLayout7.getChildCount() > 0) {
                    FrameLayout frameLayout8 = this.framelayout;
                    if (frameLayout8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                        frameLayout8 = null;
                    }
                    int childCount2 = frameLayout8.getChildCount() - 1;
                    FrameLayout frameLayout9 = this.framelayout;
                    if (frameLayout9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("framelayout");
                        frameLayout9 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout9, childCount2);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                    PriorityChatStickTopBarModel floatBarModule7 = chatStickTopBarItemView.getFloatBarModule();
                    Intrinsics.checkNotNull(floatBarModule7);
                    ChatStickTopBarItemView chatStickTopBarItemView3 = (ChatStickTopBarItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                    PriorityChatStickTopBarModel floatBarModule8 = chatStickTopBarItemView3.getFloatBarModule();
                    Intrinsics.checkNotNull(floatBarModule8);
                    int secondItemMarginOffset = getSecondItemMarginOffset(floatBarModule7, floatBarModule8);
                    Integer numValueOf2 = Integer.valueOf((int) (this.SCREEN_WIDTH * this.SECOND_ITEM_WIDTH_BIAS));
                    PriorityChatStickTopBarModel floatBarModule9 = chatStickTopBarItemView3.getFloatBarModule();
                    Intrinsics.checkNotNull(floatBarModule9);
                    changeItemLp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, secondItemMarginOffset, numValueOf2, Integer.valueOf(getFullShadowHeightForBottomItem(floatBarModule9)));
                    if (childCount2 == 0) {
                        f2 = this.SECOND_ITEM_ALPHA;
                    }
                    chatStickTopBarItemView3.setAlpha(f2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(chatStickTopBarItemView, layoutParams2);
            IMModuleTag iMModuleTag3 = IMModuleTag.NewFloatingBar;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("generateItemView2：");
            sb3.append(chatStickTopBarItemView);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            return chatStickTopBarItemView;
        }
        PriorityChatStickTopBarModel floatBarModule10 = chatStickTopBarItemView.getFloatBarModule();
        Intrinsics.checkNotNull(floatBarModule10);
        layoutParams2.height = getFullShadowHeightForBottomItem(floatBarModule10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(chatStickTopBarItemView, layoutParams2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("generateItemView3：");
        sb4.append(chatStickTopBarItemView);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
        return chatStickTopBarItemView;
    }

    public final void changeItemLp(View view, int i, Integer num, Integer num2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = i;
        if (num != null) {
            num.intValue();
            marginLayoutParams.width = num.intValue();
        }
        if (num2 != null) {
            num2.intValue();
            marginLayoutParams.height = num2.intValue();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }
}
