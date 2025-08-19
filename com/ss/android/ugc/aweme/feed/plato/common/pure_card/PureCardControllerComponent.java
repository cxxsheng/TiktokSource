package com.ss.android.ugc.aweme.feed.plato.common.pure_card;

import X.AbstractC21647719h2;
import X.C039W;
import X.C03VX;
import X.C0UHQ;
import X.C1008700cFN;
import X.C112J;
import X.C112K;
import X.C1221130hm0;
import X.C1670960tTX;
import X.C1670970tTY;
import X.C1675600tb1;
import X.C1971207h5;
import X.C21629419e5;
import X.C565630M0g;
import X.C787770UoW;
import X.C788130Up6;
import X.C788150Up8;
import X.C8232033j;
import X.C895903Vi;
import X.InterfaceC1659530tB6;
import X.InterfaceC1670940tTV;
import X.InterfaceC1670950tTW;
import X.InterfaceC1671650tUe;
import X.InterfaceC1676930tdA;
import X.InterfaceC923303cS;
import Y.AObjectS157S0100000_19;
import android.content.ComponentCallbacks2;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.popview.AntiAddictionPopViewTrigger;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class PureCardControllerComponent extends AbsFeedComponent implements InterfaceC1670950tTW {
    public static final /* synthetic */ int x = 0;
    public final TransmitHandler j;
    public boolean k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC923303cS f9999m;
    public BottomSpace n;
    public boolean o;
    public final Lazy p;
    public final C0UHQ q;
    public final Lazy r;
    public AbstractC21647719h2 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS157S0100000_19 f10000t;
    public final AObjectS157S0100000_19 u;
    public Drawable v;
    public InterfaceC1670940tTV w;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PureCardControllerComponent";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class BlockState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BlockState[] $VALUES;
        public static final BlockState ANTI_UNSELECTED_ONCE;
        public static final BlockState ANTI_UNSELECTED_TWICE;
        public static final BlockState DEFAULT;

        public static EnumEntries<BlockState> getEntries() {
            return $ENTRIES;
        }

        public static BlockState[] values() {
            return (BlockState[]) $VALUES.clone();
        }

        static {
            BlockState blockState = new BlockState("DEFAULT", 0);
            DEFAULT = blockState;
            BlockState blockState2 = new BlockState("ANTI_UNSELECTED_ONCE", 1);
            ANTI_UNSELECTED_ONCE = blockState2;
            BlockState blockState3 = new BlockState("ANTI_UNSELECTED_TWICE", 2);
            ANTI_UNSELECTED_TWICE = blockState3;
            BlockState[] blockStateArr = {blockState, blockState2, blockState3};
            $VALUES = blockStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(blockStateArr);
        }

        public static BlockState valueOf(String str) {
            return (BlockState) Enum.valueOf(BlockState.class, str);
        }

        public BlockState(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean ignorePageSelectedForPlayer() {
        if (this.q.LIZ == BlockState.ANTI_UNSELECTED_TWICE) {
            return true;
        }
        return false;
    }

    public final boolean LJLJL() {
        int iIntValue;
        AbstractC21647719h2 abstractC21647719h2 = this.s;
        if (abstractC21647719h2 == null) {
            return false;
        }
        Integer numJl1 = abstractC21647719h2.jl1();
        if (numJl1 != null) {
            iIntValue = numJl1.intValue();
        } else {
            iIntValue = -1;
        }
        if (abstractC21647719h2.il1(iIntValue) != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1670950tTW
    public final boolean onBackPressed() {
        PureCardModeContributor pureCardModeContributorLJLJI;
        C8232033j c8232033jWd;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (pureCardModeContributorLJLJI = LJLJI(currentAweme)) == null || (c8232033jWd = pureCardModeContributorLJLJI.wd(currentAweme)) == null || !c8232033jWd.LIZIZ) {
            return false;
        }
        LJLJJLL(null, false);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        QLiveData<Boolean> qLiveData;
        C1670960tTX c1670960tTXLIZ;
        QLiveData<Boolean> qLiveData2;
        super.onDestroyView();
        C1670970tTY c1670970tTY = C1670960tTX.b;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c1670970tTY.getClass();
        C1670960tTX c1670960tTXLIZ2 = C1670970tTY.LIZ(fragmentActivityLJJLIIJ);
        if (c1670960tTXLIZ2 != null && (qLiveData = c1670960tTXLIZ2.a) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && (c1670960tTXLIZ = C1670970tTY.LIZ(LJJLIIJ())) != null && (qLiveData2 = c1670960tTXLIZ.a) != null) {
            qLiveData2.setValue(Boolean.FALSE);
        }
        if (ViewLeakFixV6.LIZ()) {
            BottomSpace bottomSpace = this.n;
            if (bottomSpace != null) {
                bottomSpace.setTargetView(null);
            }
            this.n = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean qJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.k;
    }

    public final boolean LJL(int i) {
        if (LJLJI(this.a.feedDataContext().getItem(i)) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1670950tTW.class, this, fragmentActivityLJJLIIJ);
    }

    public final boolean LJLIL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        PureCardModeExtentsions.LIZ.getClass();
        List list = (List) PureCardModeExtentsions.LIZIZ.getValue();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((PureCardModeContributor) it.next()).vd(aweme, this.a.getFeedParamP())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJLILLLLZI(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageStartToSettle() called with: position = [");
        sb.append(i);
        sb.append(']');
        StringBuilderCache.release(sb);
        if (this.a.feedViewPagerContext().a.isEnabledFromBiz(i)) {
            this.q.LIZ();
        }
    }

    public final PureCardModeContributor LJLJI(Aweme aweme) {
        Object obj = null;
        if (aweme == null) {
            return null;
        }
        PureCardModeExtentsions.LIZ.getClass();
        Iterator it = ((List) PureCardModeExtentsions.LIZIZ.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((PureCardModeContributor) next).vd(aweme, this.a.getFeedParamP())) {
                obj = next;
                break;
            }
        }
        return (PureCardModeContributor) obj;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public final void LJLL(float f) {
        InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C787770UoW.LIZ(LJJLIIJ(), InterfaceC1676930tdA.class);
        if (interfaceC1676930tdA != null) {
            interfaceC1676930tdA.vI(f, "PureCardControllerComponent_setTabAlpha");
        }
        InterfaceC1671650tUe interfaceC1671650tUe = (InterfaceC1671650tUe) C787770UoW.LIZ(LJJLIIJ(), InterfaceC1671650tUe.class);
        if (interfaceC1671650tUe != null) {
            interfaceC1671650tUe.yo0(f);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
        super.onInternalEvent(c21629419e5);
        if (c21629419e5 instanceof C1221130hm0) {
            LJLJJLL(null, false);
        }
        if ((c21629419e5 instanceof C1971207h5) && C03VX.LIZ(getCurrentAweme())) {
            onPageSelected(LJJLIL());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        String strOptString;
        if (c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        if (Intrinsics.areEqual(jSONObject.optString("eventName"), "onClickClose")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("group_id");
            } else {
                strOptString = null;
            }
            LJLJJLL(strOptString, true);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTabChange(C1008700cFN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.k && LJLJL() && Intrinsics.areEqual(event.LIZ, "HOME") && !Intrinsics.areEqual(event.LIZIZ, "HOME")) {
            LJLLI(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PureCardControllerComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PureCardControllerComponent_<init>_handler");
        this.j = transmitHandler;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(318));
        this.q = new C0UHQ(this);
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(895));
        this.f10000t = new AObjectS157S0100000_19(this, 56);
        this.u = new AObjectS157S0100000_19(this, 55);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    public final void LJLLI(boolean z) {
        int i;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (z) {
            i = -1;
        } else {
            i = 8;
        }
        InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C787770UoW.LIZ(LJJLIIJ(), InterfaceC1676930tdA.class);
        if (interfaceC1676930tdA != null) {
            interfaceC1676930tdA.rk(i, UserPublishActiveness.INVALID_VALUE, "PureCardControllerComponent_setTabVisibility");
        }
        InterfaceC1671650tUe interfaceC1671650tUe = (InterfaceC1671650tUe) C787770UoW.LIZ(LJJLIIJ(), InterfaceC1671650tUe.class);
        if (interfaceC1671650tUe != null) {
            interfaceC1671650tUe.wy(i, UserPublishActiveness.INVALID_VALUE, "PureCardControllerComponent_setTabVisibility");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrollStateChanged() called with: state = [");
        sb.append(i);
        sb.append(']');
        StringBuilderCache.release(sb);
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            if (!LJLIL(this.a.feedDataContext().getItem(this.a.feedDataContext().getCurrentPosition() + 1))) {
                return;
            }
            BottomSpace bottomSpace = this.n;
            if (bottomSpace != null) {
                bottomSpace.setBackground(null);
            }
            InterfaceC923303cS interfaceC923303cS = this.f9999m;
            if (interfaceC923303cS == null) {
                return;
            }
            interfaceC923303cS.setClipChildren(false);
            return;
        }
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LIZLLL(getCurrentAweme())) {
            LJLL(1.0f);
            InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C787770UoW.LIZ(LJJLIIJ(), InterfaceC1676930tdA.class);
            if (interfaceC1676930tdA != null) {
                interfaceC1676930tdA.zP0(0.0f, "PureCardControllerComponent_onPageScrollStateChanged");
            }
        } else if (LJL(LJJLIL())) {
            LJLL(0.0f);
        } else {
            LJLL(1.0f);
        }
        if (!this.o) {
            return;
        }
        this.o = false;
        Aweme aweme = this.l;
        if (aweme == null) {
            return;
        }
        this.j.post(new C039W(this, aweme));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        PureCardModeContributor pureCardModeContributorLJLJI;
        Collection<C788150Up8<? extends IAbility>> collectionValues;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected() called with: position = [");
        sb.append(i);
        sb.append(']');
        StringBuilderCache.release(sb);
        super.onPageSelected(i);
        if (!this.a.feedViewPagerContext().a.isEnabledFromBiz(i)) {
            this.q.LIZ();
        }
        boolean z = false;
        if (this.k && !Intrinsics.areEqual(this.l, getCurrentAweme())) {
            this.o = false;
            InterfaceC1670940tTV interfaceC1670940tTV = this.w;
            if (interfaceC1670940tTV != null) {
                interfaceC1670940tTV.Tj1();
            }
            Aweme aweme = this.l;
            if (aweme != null) {
                this.j.post(new C039W(this, aweme));
            }
        }
        C788130Up6.LIZ.getClass();
        Map<String, C788150Up8<? extends IAbility>> map = C788130Up6.LIZIZ.get(InterfaceC1670940tTV.class);
        InterfaceC1670940tTV interfaceC1670940tTV2 = null;
        if (map != null && (collectionValues = map.values()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                T t2 = ((C788150Up8) it.next()).LIZ;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ability.AbilityManager.getAll");
                arrayList.add(t2);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(arrayList);
            Iterator it2 = linkedHashSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                InterfaceC1670940tTV interfaceC1670940tTV3 = (InterfaceC1670940tTV) next;
                if (getCurrentAweme() == null) {
                    break;
                }
                Aweme currentAweme = getCurrentAweme();
                Intrinsics.checkNotNull(currentAweme);
                if (interfaceC1670940tTV3.vd(currentAweme, this.a.getFeedParamP())) {
                    interfaceC1670940tTV2 = next;
                    break;
                }
            }
            interfaceC1670940tTV2 = interfaceC1670940tTV2;
        }
        if (LJLIL(getCurrentAweme())) {
            this.l = getCurrentAweme();
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null && (pureCardModeContributorLJLJI = LJLJI(currentAweme2)) != null) {
                z = pureCardModeContributorLJLJI.wd(currentAweme2).LIZ;
            }
            LJJZ(true, z);
            if (!this.k && interfaceC1670940tTV2 != null) {
                interfaceC1670940tTV2.Iq(true);
            }
            this.k = true;
            if (interfaceC1670940tTV2 != null) {
                interfaceC1670940tTV2.n10();
            }
        } else if (this.k) {
            this.k = false;
            LJJZ(false, false);
            InterfaceC1670940tTV interfaceC1670940tTV4 = this.w;
            if (interfaceC1670940tTV4 != null) {
                interfaceC1670940tTV4.Iq(false);
            }
        }
        this.w = interfaceC1670940tTV2;
    }

    public final void LJLJJLL(String str, boolean z) {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        if (str != null && !Intrinsics.areEqual(currentAweme.getAid(), str)) {
            return;
        }
        if (z || LJLIL(currentAweme)) {
            if (this.a.feedViewPagerContext().LJIIIZ()) {
                this.a.feedDataContext().LJIIJ(currentAweme.getAid(), "none");
                return;
            }
            this.o = true;
            this.l = currentAweme;
            this.a.feedViewPagerContext().moveViewPagerToNext(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        BottomSpace bottomSpace;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BottomSpace bottomSpace2;
        EventBusWrapper.register(this);
        ComponentCallbacks2 activityP = this.a.getActivityP();
        Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (activityP != null && (activityP instanceof FragmentActivity)) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ((FragmentActivity) activityP);
            this.s = abstractC21647719h2LIZ;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) activityP;
            abstractC21647719h2LIZ.Cl1(lifecycleOwner, this.f10000t);
            abstractC21647719h2LIZ.ql1(lifecycleOwner, this.u);
        }
        if (view != null) {
            bottomSpace = (BottomSpace) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space);
        } else {
            bottomSpace = null;
        }
        this.n = bottomSpace;
        if (view != null) {
            objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4tz_res_0x7f0ac7ce);
        }
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.DisallowInterceptTouchEventViewGroup");
        this.f9999m = (InterfaceC923303cS) objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager)) != null && (bottomSpace2 = this.n) != null) {
            bottomSpace2.setTargetView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlin.Unit] */
    public final void LJJZ(boolean z, boolean z2) {
        Drawable background;
        QLiveData<Boolean> qLiveData;
        C1670970tTY c1670970tTY = C1670960tTX.b;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c1670970tTY.getClass();
        C1670960tTX c1670960tTXLIZ = C1670970tTY.LIZ(fragmentActivityLJJLIIJ);
        if (c1670960tTXLIZ != null && (qLiveData = c1670960tTXLIZ.a) != null) {
            qLiveData.setValue(Boolean.valueOf(z));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        boolean z3 = true;
        if (z) {
            BottomSpace bottomSpace = this.n;
            if (bottomSpace != null) {
                background = bottomSpace.getBackground();
            } else {
                background = null;
            }
            this.v = background;
            BottomSpace bottomSpace2 = this.n;
            if (bottomSpace2 != null) {
                bottomSpace2.setBackground(null);
            }
            InterfaceC923303cS interfaceC923303cS = this.f9999m;
            if (interfaceC923303cS != null) {
                interfaceC923303cS.setClipChildren(false);
            }
        } else {
            BottomSpace bottomSpace3 = this.n;
            if (bottomSpace3 != null) {
                bottomSpace3.setBackground(this.v);
            }
            InterfaceC923303cS interfaceC923303cS2 = this.f9999m;
            if (interfaceC923303cS2 != null) {
                interfaceC923303cS2.setClipChildren(true);
            }
        }
        LJLLI(!z);
        InterfaceC923303cS interfaceC923303cS3 = this.f9999m;
        if (interfaceC923303cS3 != null) {
            interfaceC923303cS3.setDisallowInterceptTouchEvent(z);
        }
        InterfaceC923303cS interfaceC923303cS4 = this.f9999m;
        if (interfaceC923303cS4 != null) {
            interfaceC923303cS4.setClickable(z);
        }
        if (!z2 || !z) {
            z3 = false;
        }
        this.a.feedViewPagerContext().LJIILLIIL(z3);
        BottomSpace bottomSpace4 = this.n;
        if (bottomSpace4 != null) {
            bottomSpace4.setEnable(z);
        }
        if (z) {
            C112K c112k = C112J.LIZJ;
            FragmentActivity fragmentActivityLJJLIIJ2 = LJJLIIJ();
            FragmentActivity fragmentActivityLJJLIIJ3 = LJJLIIJ();
            Intrinsics.checkNotNull(fragmentActivityLJJLIIJ3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivityLJJLIIJ2, fragmentActivityLJJLIIJ3), AntiAddictionPopViewTrigger.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrolled() called with: position = [");
        sb.append(i);
        sb.append("], currentIndex = [");
        sb.append(LJJLIL());
        sb.append("], antiAddictionSelected = [");
        sb.append(this.k);
        sb.append("] , positionOffset = [");
        sb.append(f);
        sb.append("], positionOffsetPixels = [");
        sb.append(i2);
        sb.append(']');
        StringBuilderCache.release(sb);
        if (!LJL(i) && LJL(i + 1)) {
            float f2 = 1 - (f / 0.33f);
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            LJLL(f2);
            return;
        }
        if (!LJL(i) || LJL(i + 1)) {
            return;
        }
        float f3 = f / 0.33f;
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        LJLL(f3);
    }
}
