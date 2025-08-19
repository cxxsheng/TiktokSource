package com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated;

import X.C0BDN;
import X.C0FF8;
import X.C0XNL;
import X.C1723450uqC;
import X.C1733130v5o;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1753140vc5;
import X.C1753150vc6;
import X.C1753180vc9;
import X.C1848800y6N;
import X.C20433414qf;
import X.C20433614qh;
import X.C514760K0p;
import X.C575160MaN;
import X.InterfaceC1728110uxi;
import Y.AUListenerS218S0100000_34;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUIApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMsgViewHolder;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMBigFontOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.ShadowLinearLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS6S1211000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

@Deprecated(message = "仅官方群在用，依赖server全推浮条ext数据，这个才能删。")
/* loaded from: classes29.dex */
public final class TopMessageUI extends RipsUI<TopMessageLogic, C1753140vc5> implements TopMessageUIApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty aggregationBarApi$delegate;
    public final ReadOnlyProperty aggregationBarLogicApi$delegate;
    public final ReadOnlyProperty aggregationBarUIApi$delegate;
    public final List<TopMsgViewHolder> childViewHolders;
    public final C0BDN clickInterceptor;
    public C1753150vc6 curFoldStatus;
    public List<C1733130v5o> curTopMsgData;
    public final ReadOnlyProperty groupListApi$delegate;
    public final SessionInfo sessionInfo;
    public LinearLayout topMsgContainer;
    public final List<Long> updatingAwemeTitleMsgId;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1b63;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final AggregationBarLogicApi getAggregationBarLogicApi() {
        return (AggregationBarLogicApi) this.aggregationBarLogicApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final AggregationBarUIApi getAggregationBarUIApi() {
        return (AggregationBarUIApi) this.aggregationBarUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final GroupChatListApi getGroupListApi() {
        return (GroupChatListApi) this.groupListApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final AggregationBarLogicApi getAggregationBarApi() {
        return (AggregationBarLogicApi) this.aggregationBarApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1753140vc5 initialState() {
        return new C1753140vc5(false, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMessageUIApi
    public ShadowLinearLayout getShadowLayout() {
        if (getViewInstalled() && this.childViewHolders.size() > 0) {
            LinearLayout linearLayout = this.childViewHolders.get(0).LIZ;
            if (linearLayout instanceof ShadowLinearLayout) {
                return (ShadowLinearLayout) linearLayout;
            }
        }
        return null;
    }

    public final void goneAllChild() {
        if (getViewInstalled()) {
            Iterator<T> it = this.childViewHolders.iterator();
            while (it.hasNext()) {
                ((TopMsgViewHolder) it.next()).LIZ.setVisibility(8);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TopMessageUI.class, "groupListApi", "getGroupListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/group/GroupChatListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TopMessageUI.class, "aggregationBarUIApi", "getAggregationBarUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/aggregationbar/AggregationBarUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TopMessageUI.class, "aggregationBarApi", "getAggregationBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/aggregationbar/AggregationBarLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TopMessageUI.class, "aggregationBarLogicApi", "getAggregationBarLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/aggregationbar/AggregationBarLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    private final void checkMobShow() {
        String conversationId;
        String str;
        List<C1733130v5o> list = this.curTopMsgData;
        if (list != null) {
            for (C1733130v5o c1733130v5o : list) {
                if (!c1733130v5o.LIZLLL) {
                    c1733130v5o.LIZLLL = true;
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    Message message = c1733130v5o.LIZ;
                    Integer numValueOf = null;
                    if (message != null) {
                        conversationId = message.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                    if (conversationLJII != null) {
                        Member member = conversationLJII.getMember();
                        if (member != null) {
                            numValueOf = Integer.valueOf(member.getRole());
                        }
                        int value = GroupRole.OWNER.getValue();
                        if (numValueOf != null && numValueOf.intValue() == value) {
                            str = "owner";
                        } else {
                            int value2 = GroupRole.MANAGER.getValue();
                            if (numValueOf != null && numValueOf.intValue() == value2) {
                                str = "manager";
                            } else {
                                str = "member";
                            }
                        }
                        C1848800y6N.LJLLLLLL("top_message", conversationLJII, ConversationExtKt.LJJJLZIJ(conversationLJII), str);
                    }
                }
            }
        }
    }

    private final void prepareChildWithShadow() throws Throwable {
        LinearLayout linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) getInjectionAware().get(Context.class, null)), R.layout.__res_0x7f0d1c98, this.topMsgContainer, false);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ShadowLinearLayout) && (linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            LinearLayout linearLayout2 = this.topMsgContainer;
            if (linearLayout2 != null) {
                linearLayout2.addView(linearLayout);
            }
            TopMsgViewHolder topMsgViewHolder = new TopMsgViewHolder(linearLayout, this.clickInterceptor);
            GroupChatListApi groupListApi = getGroupListApi();
            AggregationBarUIApi aggregationBarUIApi = getAggregationBarUIApi();
            AggregationBarLogicApi aggregationBarLogicApi = getAggregationBarLogicApi();
            Intrinsics.checkNotNullParameter(groupListApi, "groupListApi");
            Intrinsics.checkNotNullParameter(aggregationBarLogicApi, "aggregationBarLogicApi");
            topMsgViewHolder.LJFF = groupListApi;
            topMsgViewHolder.LJI = aggregationBarUIApi;
            topMsgViewHolder.LJII = aggregationBarLogicApi;
            this.childViewHolders.add(0, topMsgViewHolder);
        }
    }

    private final void prepareChildWithoutShadow() throws Throwable {
        LinearLayout linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) getInjectionAware().get(Context.class, null)), R.layout.__res_0x7f0d1c99, this.topMsgContainer, false);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof LinearLayout) && (linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            LinearLayout linearLayout2 = this.topMsgContainer;
            if (linearLayout2 != null) {
                linearLayout2.addView(linearLayout);
            }
            TopMsgViewHolder topMsgViewHolder = new TopMsgViewHolder(linearLayout, this.clickInterceptor);
            GroupChatListApi groupListApi = getGroupListApi();
            AggregationBarUIApi aggregationBarUIApi = getAggregationBarUIApi();
            AggregationBarLogicApi aggregationBarLogicApi = getAggregationBarLogicApi();
            Intrinsics.checkNotNullParameter(groupListApi, "groupListApi");
            Intrinsics.checkNotNullParameter(aggregationBarLogicApi, "aggregationBarLogicApi");
            topMsgViewHolder.LJFF = groupListApi;
            topMsgViewHolder.LJI = aggregationBarUIApi;
            topMsgViewHolder.LJII = aggregationBarLogicApi;
            this.childViewHolders.add(topMsgViewHolder);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMessageUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1753140vc5) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(342)).observe(getLifecycleOwner(), new C514760K0p(new ALambdaS918S0100000_34(this, 478)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMessageUI.onAttach.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1753140vc5) obj).b);
            }
        }).observe(getLifecycleOwner(), new C514760K0p(new ALambdaS918S0100000_34(this, 479)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMessageUI.onAttach.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1753140vc5) obj).c;
            }
        }).observe(getLifecycleOwner(), new C514760K0p(new ALambdaS918S0100000_34(this, 480)));
    }

    private final boolean ensureChildViewPrepared(int i) throws Throwable {
        if (getViewInstalled()) {
            if (this.childViewHolders.size() < i) {
                prepareChildView(i);
                return true;
            }
            return true;
        }
        return false;
    }

    private final void prepareChildView(int i) throws Throwable {
        int size = this.childViewHolders.size();
        if (size >= i) {
            return;
        }
        int i2 = i - size;
        if (size == 0) {
            prepareChildWithShadow();
            i2--;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            prepareChildWithoutShadow();
        }
    }

    public final void onTopMessageUpdate(List<C1733130v5o> list) {
        if (list != null && (!list.isEmpty())) {
            if (ensureChildViewPrepared(list.size())) {
                bind(list);
                return;
            }
            return;
        }
        goneAllChild();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.topMsgContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.puf);
    }

    private final void updateChildRemoveTv(boolean z) {
        for (TopMsgViewHolder topMsgViewHolder : this.childViewHolders) {
            if (z) {
                if (topMsgViewHolder.LIZLLL().getVisibility() != 0) {
                    topMsgViewHolder.LIZ(this.sessionInfo.getConversationId(), z);
                }
            } else if (topMsgViewHolder.LIZLLL().getVisibility() == 0) {
                topMsgViewHolder.LIZ(this.sessionInfo.getConversationId(), z);
            }
        }
    }

    public final List<C1733130v5o> filterMobFlag(List<C1733130v5o> list) {
        List<C1733130v5o> list2;
        if (list != null && !list.isEmpty() && (list2 = this.curTopMsgData) != null && (!list2.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            for (C1733130v5o c1733130v5o : list) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    if (Intrinsics.areEqual(obj, c1733130v5o)) {
                        arrayList2.add(obj);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    c1733130v5o.LIZLLL = ((C1733130v5o) arrayList2.get(0)).LIZLLL;
                }
                arrayList.add(c1733130v5o);
            }
            return arrayList;
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMessageUIApi
    public Animator getRemoveTvFoldAnim(final boolean z) {
        boolean z2;
        int i;
        if (!C575160MaN.LIZIZ(this.sessionInfo.getConversationId())) {
            return null;
        }
        if (this.childViewHolders.size() > 0 && this.childViewHolders.get(0).LIZLLL().getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z ? z2 : !z2) {
            return null;
        }
        final int i2 = 54;
        if (z) {
            i = 54;
            i2 = 16;
        } else {
            i = 16;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS218S0100000_34(this, 5));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0vc3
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
                float f;
                Intrinsics.checkNotNullParameter(animator, "animator");
                for (TopMsgViewHolder topMsgViewHolder : this.a.childViewHolders) {
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    topMsgViewHolder.LJI(f, i2);
                }
            }
        };
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListener);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListener);
        return valueAnimatorOfInt;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMessageUIApi
    public boolean tryResetRemoveTv(int i) {
        int size;
        List<C1733130v5o> list = this.curTopMsgData;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(this.childViewHolders).iterator();
        boolean z = false;
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (iNextInt < size) {
                TopMsgViewHolder topMsgViewHolder = this.childViewHolders.get(iNextInt);
                String string = topMsgViewHolder.LIZ.getContext().getString(R.string.__res_0x7f11487f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!Intrinsics.areEqual(topMsgViewHolder.LIZLLL().getText(), string)) {
                    topMsgViewHolder.LIZIZ(false);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMessageUIApi
    public void onFoldStatusChanged(C1753150vc6 foldStatus) {
        Intrinsics.checkNotNullParameter(foldStatus, "foldStatus");
        this.curFoldStatus = foldStatus;
        int i = foldStatus.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        int i2 = C1753180vc9.LIZ;
                        C1753180vc9.LIZIZ(getShadowLayout());
                        updateChildRemoveTv(true);
                        checkMobShow();
                        return;
                    }
                    return;
                }
                if (foldStatus.LIZIZ == 0) {
                    int i3 = C1753180vc9.LIZ;
                    C1753180vc9.LIZLLL(getShadowLayout());
                } else {
                    int i4 = C1753180vc9.LIZ;
                    C1753180vc9.LIZIZ(getShadowLayout());
                }
                updateChildRemoveTv(false);
                List<C1733130v5o> list = this.curTopMsgData;
                if (list == null) {
                    return;
                }
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((C1733130v5o) it.next()).LIZLLL = false;
                }
                return;
            }
            if (foldStatus.LIZIZ == 0) {
                int i5 = C1753180vc9.LIZ;
                C1753180vc9.LIZLLL(getShadowLayout());
                updateChildRemoveTv(true);
                checkMobShow();
                return;
            }
            ShadowLinearLayout shadowLayout = getShadowLayout();
            if (shadowLayout != null) {
                shadowLayout.setVisibility(8);
            }
            LinearLayout linearLayout = this.topMsgContainer;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        goneAllChild();
        LinearLayout linearLayout2 = this.topMsgContainer;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        this.curTopMsgData = null;
    }

    private final void bind(List<C1733130v5o> list) {
        float f;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final int size = list.size();
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(this.childViewHolders).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            final TopMsgViewHolder topMsgViewHolder = this.childViewHolders.get(iNextInt);
            if (iNextInt < size) {
                final Message message = list.get(iNextInt).LIZ;
                if (message != null) {
                    boolean z = false;
                    topMsgViewHolder.LIZ.setVisibility(0);
                    int i = this.curFoldStatus.LIZ;
                    if (i == 3 || i == 1) {
                        z = true;
                    }
                    final ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 383);
                    topMsgViewHolder.LJIIIIZZ = message;
                    C1753150vc6 c1753150vc6 = (C1753150vc6) aLambdaS865S0100000_34.invoke();
                    LinearLayout linearLayout = topMsgViewHolder.LIZ;
                    if (linearLayout instanceof ShadowLinearLayout) {
                        ShadowLinearLayout shadowLinearLayout = (ShadowLinearLayout) linearLayout;
                        if (ABIMBigFontOptExp.LIZ()) {
                            IMViewExtKt.setBottomMargin(shadowLinearLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        int i2 = c1753150vc6.LIZ;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        C1753180vc9.LIZIZ(shadowLinearLayout);
                                    }
                                } else if (c1753150vc6.LIZIZ > 0) {
                                    C1753180vc9.LIZIZ(shadowLinearLayout);
                                } else {
                                    C1753180vc9.LIZLLL(shadowLinearLayout);
                                }
                            } else if (c1753150vc6.LIZIZ <= 0) {
                                C1753180vc9.LIZLLL(shadowLinearLayout);
                            } else {
                                C1753180vc9.LIZIZ(shadowLinearLayout);
                            }
                        } else {
                            C1753180vc9.LIZLLL(shadowLinearLayout);
                        }
                    } else {
                        int i3 = C1753180vc9.LIZ;
                        if (linearLayout != null) {
                            if (ABIMBigFontOptExp.LIZ()) {
                                f = 8.0f;
                            } else {
                                f = 6.0f;
                            }
                            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                marginLayoutParams.height = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 48.0f);
                                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), f);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
                            }
                        }
                    }
                    if (ABIMBigFontOptExp.LIZ()) {
                        float fFloatValue = ((Number) ABIMBigFontOptExp.LIZ.getValue()).floatValue();
                        Object value = topMsgViewHolder.LIZJ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        View view = (View) value;
                        if (view != null) {
                            float f2 = 20;
                            ViewExtensionKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
                        }
                        TextView textViewLIZJ = topMsgViewHolder.LIZJ();
                        if (textViewLIZJ != null) {
                            IMViewExtKt.LIZJ(textViewLIZJ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16 + (20 * fFloatValue) + 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    }
                    LinearLayout linearLayout2 = topMsgViewHolder.LIZ;
                    if (!(linearLayout2 instanceof ShadowLinearLayout)) {
                        linearLayout2.setBackground(ContextCompat.getDrawable(linearLayout2.getContext(), R.drawable.im_bg_aggregation_bar_radius12));
                    }
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(message.getSender());
                    c0ff8.LIZ.LIZIZ = message.getSecSender();
                    c0ff8.LIZ.LJ = "top_message_bind";
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                    IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS507S0200000_34(message, topMsgViewHolder, 53));
                    topMsgViewHolder.LIZ(message.getConversationId(), z);
                    LinearLayout linearLayout3 = topMsgViewHolder.LIZ;
                    if ((linearLayout3 instanceof LinearLayout) && linearLayout3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMsgViewHolder$bindClickListener$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ViewEventTracker.onViewClick(view2);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view2);
                                } else {
                                    OperateMonitor.onClick(view2, TopMsgViewHolder$bindClickListener$1.class.getName());
                                    LIZ(this, view2);
                                }
                            }

                            public static void LIZ(TopMsgViewHolder$bindClickListener$1 topMsgViewHolder$bindClickListener$1, View view2) {
                                String simpleName;
                                final boolean z2 = !C575160MaN.LIZIZ(message.getConversationId());
                                final TopMsgViewHolder topMsgViewHolder2 = topMsgViewHolder;
                                C0BDN c0bdn = topMsgViewHolder2.LIZIZ;
                                LinearLayout linearLayout4 = topMsgViewHolder2.LIZ;
                                final int i4 = size;
                                final Message message2 = message;
                                final Function0<C1753150vc6> function0 = aLambdaS865S0100000_34;
                                c0bdn.LIZ(0, false, linearLayout4, true, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMsgViewHolder$bindClickListener$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                        if (!bool.booleanValue()) {
                                            if (z2) {
                                                AggregationBarLogicApi aggregationBarLogicApi = topMsgViewHolder2.LJII;
                                                if (aggregationBarLogicApi != null) {
                                                    aggregationBarLogicApi.onChildUpdated(0, i4 - 1);
                                                }
                                                C1723450uqC.LIZ().LJII(message2.getConversationId());
                                                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                                Message message3 = message2;
                                                c20433414qfLIZ.getClass();
                                                C20433614qh.LJ().LJJLIIJ(message3);
                                            }
                                            if (function0.invoke().LIZ != 2) {
                                                AggregationBarUIApi aggregationBarUIApi = topMsgViewHolder2.LJI;
                                                if (aggregationBarUIApi != null) {
                                                    aggregationBarUIApi.foldAggregationBar();
                                                }
                                                GroupChatListApi groupChatListApi = topMsgViewHolder2.LJFF;
                                                if (groupChatListApi != null) {
                                                    groupChatListApi.jumpToSpecifiedMsg(message2.getOrderIndex(), 0, true, null);
                                                }
                                            }
                                            topMsgViewHolder2.LJ(false);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(topMsgViewHolder$bindClickListener$1.toString());
                                        sb.append(',');
                                        if (view2 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view2.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.topmsgdeprecated.TopMsgViewHolder$bindClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_topmsgdeprecated_TopMsgViewHolder$bindClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(topMsgViewHolder.LIZLLL(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMsgViewHolder$bindClickListener$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, TopMsgViewHolder$bindClickListener$2.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(TopMsgViewHolder$bindClickListener$2 topMsgViewHolder$bindClickListener$2, View view2) {
                            String simpleName;
                            topMsgViewHolder$bindClickListener$2.getClass();
                            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11487f);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114889);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            boolean zAreEqual = Intrinsics.areEqual(topMsgViewHolder.LIZLLL().getText(), string2);
                            if (zAreEqual && !NetUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
                                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114b7c, 0, 12);
                            } else {
                                TopMsgViewHolder topMsgViewHolder2 = topMsgViewHolder;
                                topMsgViewHolder2.LIZIZ.LIZ(0, zAreEqual, topMsgViewHolder2.LIZ, false, new ALambdaS6S1211000_34(topMsgViewHolder2, string, zAreEqual, size, message, 2));
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(topMsgViewHolder$bindClickListener$2.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.topmsgdeprecated.TopMsgViewHolder$bindClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_feature_topmsgdeprecated_TopMsgViewHolder$bindClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                } else {
                    IMLog.i("result is null");
                    topMsgViewHolder.LIZ.setVisibility(8);
                }
            } else {
                topMsgViewHolder.LIZ.setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopMessageUI(InterfaceC1728110uxi ripsContext, C0BDN clickInterceptor) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(clickInterceptor, "clickInterceptor");
        this.clickInterceptor = clickInterceptor;
        this.groupListApi$delegate = getInjectionAware().LJIIIZ(this, GroupChatListApi.class, null);
        this.aggregationBarUIApi$delegate = getInjectionAware().LJI(this, AggregationBarUIApi.class, null);
        this.aggregationBarApi$delegate = getInjectionAware().LJIIIZ(this, AggregationBarLogicApi.class, null);
        this.aggregationBarLogicApi$delegate = getInjectionAware().LJIIIZ(this, AggregationBarLogicApi.class, null);
        this.curFoldStatus = new C1753150vc6(0, -1);
        this.childViewHolders = new ArrayList();
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.updatingAwemeTitleMsgId = new ArrayList();
    }
}
