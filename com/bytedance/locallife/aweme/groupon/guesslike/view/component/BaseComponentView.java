package com.bytedance.locallife.aweme.groupon.guesslike.view.component;

import X.AbstractC991550bni;
import X.C021T;
import X.C04EM;
import X.C0UPP;
import X.C0XNL;
import X.C1002490c5M;
import X.C1910490zhs;
import X.C404360FmZ;
import X.C422801dv;
import X.C423701e4;
import X.C835220Wir;
import X.C987470bh8;
import X.C987900bhp;
import X.C991430bnW;
import X.C991840boB;
import X.C992170boi;
import X.C995620buH;
import X.C995950buo;
import X.C995960bup;
import X.C996150bv8;
import X.C996170bvA;
import X.C996410bvY;
import X.C996730bw4;
import X.C996820bwD;
import X.C997650bxY;
import X.InterfaceC991310bnK;
import X.InterfaceC996430bva;
import X.InterfaceC996750bw6;
import X.RunnableC996160bv9;
import X.RunnableC996780bw9;
import android.content.Context;
import android.util.Range;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.guesslike.event.ActionManager;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class BaseComponentView<T extends C992170boi> extends C835220Wir implements InterfaceC991310bnK, InterfaceC996750bw6 {
    public final C991430bnW o;
    public T p;
    public int q;
    public C1910490zhs r;
    public C0UPP s;

    /* renamed from: t, reason: collision with root package name */
    public int f7961t;
    public AbstractC991550bni u;
    public int v;
    public boolean w;
    public final C997650bxY x;
    public C995950buo y;
    public volatile boolean z;

    @Override // X.InterfaceC996750bw6
    public final void LJII() {
    }

    public boolean LJIIJJI() {
        return true;
    }

    public boolean LJIILIIL() {
        return true;
    }

    public boolean LJIJJ() {
        return !(this instanceof C991840boB);
    }

    public void LJJ(List<Object> list) {
    }

    public void LJJIII() {
    }

    public boolean LJJIIZ(C992170boi viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return false;
    }

    public void LJJIJ(C997650bxY group) {
        Intrinsics.checkNotNullParameter(group, "group");
    }

    public boolean LJJIJIL() {
        return this instanceof LiveComponentView;
    }

    @Override // X.InterfaceC991310bnK
    public void setFirstScreenShowCardsCount(int i) {
    }

    @Override // X.InterfaceC996750bw6
    public final void LIZJ() {
        C996730bw4.LIZLLL(this);
    }

    public final int getBindCount() {
        return this.f7961t;
    }

    public final int getCardHorizontalMargin() {
        return this.v;
    }

    public final AbstractC991550bni getCurrentViewHolder() {
        return this.u;
    }

    public final C995950buo getEventChainMonitorEvent$nearby_release() {
        return this.y;
    }

    public final C991430bnW getGuessLikeContext() {
        return this.o;
    }

    public final C0UPP getHeightInfo() {
        return this.s;
    }

    public final int getHolderPosition() {
        return this.q;
    }

    public final C997650bxY getMQGroupPresenter() {
        return this.x;
    }

    public final C1910490zhs getStyle() {
        return this.r;
    }

    @Override // X.InterfaceC996750bw6
    public final boolean LJI() {
        return C996730bw4.LIZIZ(this).LJI;
    }

    @Override // X.InterfaceC991310bnK
    public final void LJIIIZ() {
        LJIILJJIL(NearbyC2CardState.HANDLE_PAGE);
    }

    public Map<String, String> LJIIZILJ() {
        return new LinkedHashMap();
    }

    public void LJJII() {
        LJIILJJIL(NearbyC2CardState.ON_PAUSE);
    }

    @Override // X.InterfaceC996750bw6
    public C04EM getCacheMockImageView() {
        return C996730bw4.LIZ(this);
    }

    @Override // X.InterfaceC996750bw6
    public boolean getHasGesture() {
        return C996730bw4.LIZIZ(this).LIZJ;
    }

    @Override // X.InterfaceC996750bw6
    public Function0<Unit> getHideAction() {
        return C996730bw4.LIZIZ(this).LJFF;
    }

    public C992170boi getViewModel() {
        return getTempModel();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type CACHE;
        public static final Type NONE;
        public static final Type PRESET;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("NONE", 0);
            NONE = type;
            Type type2 = new Type("PRESET", 1);
            PRESET = type2;
            Type type3 = new Type("CACHE", 2);
            CACHE = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public void LJJIIJ() {
        this.o.f2772t.add(this);
        this.x.onViewAttachedToWindow();
    }

    @Override // X.InterfaceC991310bnK
    public final void destroy() {
        if (this.w) {
            LJJII();
        } else {
            LJJIII();
        }
    }

    public final T getTempModel() {
        T t2 = this.p;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tempModel");
        return null;
    }

    public void LJJIIJZLJL() {
        LJIILJJIL(NearbyC2CardState.SCROLL);
        this.o.f2772t.remove(this);
        this.x.onViewDetachedFromWindow();
    }

    public final void LJIILL() {
        if (this.p != null) {
            C992170boi tempModel = getTempModel();
            synchronized (tempModel.LJIILL) {
                if (((ArrayList) tempModel.LJIILL).isEmpty()) {
                    return;
                }
                Iterator it = ((ArrayList) tempModel.LJIILL).iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                ((ArrayList) tempModel.LJIILL).clear();
            }
        }
    }

    public C404360FmZ LJIILLIIL() {
        String strLJ = getTempModel().LIZIZ.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("position", String.valueOf(this.q));
        return new C404360FmZ(strLJ, linkedHashMap, 0L, 4);
    }

    public final boolean LJIJI() {
        for (Object obj : LJIJ(this)) {
            View view = (View) obj;
            if (view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0 && !Intrinsics.areEqual(view, (Object) null)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public void LJJIJL() {
        MutableLiveData<String> mutableLiveData;
        LJIILJJIL(NearbyC2CardState.DETACH);
        this.x.unbind();
        C992170boi tempModel = getTempModel();
        if (tempModel != null) {
            tempModel.LIZJ = null;
            C995960bup c995960bup = tempModel.LIZ.f;
            if (c995960bup != null && (mutableLiveData = c995960bup.d) != null) {
                mutableLiveData.setValue(tempModel.LJJIFFI());
            }
            tempModel.LJIL();
        }
        this.u = null;
        this.s = null;
    }

    public void LJJIJIIJIL() {
        List<Float> listLIZJ;
        C1910490zhs c1910490zhs = this.r;
        if (c1910490zhs != null && (listLIZJ = c1910490zhs.LIZJ()) != null && listLIZJ.size() == 4) {
            int iLIZIZ = DimensUtilKt.LIZIZ(listLIZJ.get(0));
            int iLIZIZ2 = DimensUtilKt.LIZIZ(listLIZJ.get(1));
            int iLIZIZ3 = DimensUtilKt.LIZIZ(listLIZJ.get(2));
            int iLIZIZ4 = DimensUtilKt.LIZIZ(listLIZJ.get(3));
            this.v = iLIZIZ4 + iLIZIZ2;
            C996820bwD.LJ(this, iLIZIZ4, iLIZIZ, iLIZIZ2, iLIZIZ3);
        }
    }

    public final int getContentHeight() {
        Integer num;
        List<View> listLJIJ = LJIJ(this);
        ArrayList arrayList = new ArrayList();
        for (Object it : listLJIJ) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!Intrinsics.areEqual(it, (Object) null)) {
                arrayList.add(it);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Integer numValueOf = Integer.valueOf(((View) it2.next()).getMeasuredHeight());
            loop1: while (true) {
                num = numValueOf;
                while (it2.hasNext()) {
                    numValueOf = Integer.valueOf(((View) it2.next()).getMeasuredHeight());
                    if (num.compareTo(numValueOf) < 0) {
                        break;
                    }
                }
            }
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        return 0;
    }

    public final void setBindCount(int i) {
        this.f7961t = i;
    }

    public final void setBound(boolean z) {
        this.w = z;
    }

    public final void setCardHorizontalMargin(int i) {
        this.v = i;
    }

    public final void setCurrentViewHolder(AbstractC991550bni abstractC991550bni) {
        this.u = abstractC991550bni;
    }

    public final void setEventChainMonitorEvent$nearby_release(C995950buo c995950buo) {
        this.y = c995950buo;
    }

    public final void setHeightInfo(C0UPP c0upp) {
        this.s = c0upp;
    }

    public final void setHolderPosition(int i) {
        this.q = i;
    }

    public final void setPrerender(boolean z) {
        this.z = z;
    }

    public final void setStyle(C1910490zhs c1910490zhs) {
        this.r = c1910490zhs;
    }

    @Override // X.InterfaceC996750bw6
    public void setHideAction(Function0<Unit> function0) {
        C996730bw4.LIZIZ(this).LJFF = function0;
    }

    @Override // X.InterfaceC996750bw6
    public void setIsOverlayMockImage(boolean z) {
        C996730bw4.LIZIZ(this).LJI = z;
    }

    public final void setTempModel(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.p = t2;
    }

    @Override // X.InterfaceC991310bnK
    public final void LIZIZ(boolean z) {
        NearbyC2CardState nearbyC2CardState;
        if (z) {
            nearbyC2CardState = NearbyC2CardState.BACKGROUND;
        } else {
            nearbyC2CardState = NearbyC2CardState.ON_PAUSE;
        }
        LJIILJJIL(nearbyC2CardState);
    }

    public final void LJIILJJIL(NearbyC2CardState nearbyC2CardState) {
        Float fValueOf = Float.valueOf(0.0f);
        LJJI(nearbyC2CardState, new Range<>(fValueOf, fValueOf));
    }

    public final void LJJIJIIJI(final C996170bvA action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Runnable runnable = new Runnable(this) { // from class: X.0buv
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseComponentView<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ActionManager actionManager;
                C995960bup c995960bup = this.a.getGuessLikeContext().f;
                if (c995960bup != null && (actionManager = c995960bup.a) != null) {
                    actionManager.LIZ(action, Integer.valueOf(this.a.hashCode()));
                }
            }
        };
        if (LJIILIIL()) {
            runnable.run();
            return;
        }
        C992170boi tempModel = getTempModel();
        tempModel.getClass();
        synchronized (tempModel.LJIILL) {
            ((ArrayList) tempModel.LJIILL).add(runnable);
        }
    }

    @Override // X.C835220Wir, com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.BaseComponentView", "com_bytedance_locallife_aweme_groupon_guesslike_view_component_BaseComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final List<View> LJIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    @Override // com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            java.lang.String r5 = "c.b.lo.aw.groupon.gue.v.com3.BaseComponentView"
            java.lang.String r4 = "1"
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.01dv r0 = X.C422801dv.LIZ
            X.0bnW r0 = r9.o
            java.lang.String r8 = r0.f2771m
            java.lang.String r7 = "nearby_c2_lynx_screen_shot_exp"
            r6 = 0
            X.01dv r0 = X.C422801dv.LIZ     // Catch: java.lang.Throwable -> L6f
            r0.getClass()     // Catch: java.lang.Throwable -> L6f
            java.util.Map<X.01e4, java.lang.Object> r3 = X.C422801dv.LIZJ     // Catch: java.lang.Throwable -> L6f
            X.01e4 r0 = new X.01e4     // Catch: java.lang.Throwable -> L6f
            r0.<init>(r8, r7)     // Catch: java.lang.Throwable -> L6f
            boolean r0 = r3.containsKey(r0)     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L37
            X.01e4 r0 = new X.01e4     // Catch: java.lang.Throwable -> L6f
            r0.<init>(r8, r7)     // Catch: java.lang.Throwable -> L6f
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r1 = r3.get(r0)     // Catch: java.lang.Throwable -> L6f
            boolean r0 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto L34
            r1 = r6
        L34:
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L6f
            goto L5f
        L37:
            com.google.gson.JsonElement r2 = X.C422801dv.LIZ(r8, r7)     // Catch: java.lang.Throwable -> L6f
            if (r2 == 0) goto L56
            com.google.gson.Gson r1 = X.C021T.LIZIZ()     // Catch: java.lang.Throwable -> L6f
            X.0bvV r0 = new X.0bvV     // Catch: java.lang.Throwable -> L6f
            r0.<init>()     // Catch: java.lang.Throwable -> L6f
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L6f
            boolean r0 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto L53
            r1 = r6
        L53:
            r6 = r1
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: java.lang.Throwable -> L6f
        L56:
            X.01e4 r0 = new X.01e4     // Catch: java.lang.Throwable -> L6f
            r0.<init>(r8, r7)     // Catch: java.lang.Throwable -> L6f
            r3.put(r0, r6)     // Catch: java.lang.Throwable -> L6f
            r1 = r6
        L5f:
            if (r1 == 0) goto L87
            int r0 = r1.intValue()
            r1 = 1
            if (r0 != r1) goto L87
            boolean r0 = X.C996730bw4.LJ(r9, r10)
            if (r0 == 0) goto L87
            goto L8b
        L6f:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "com_bytedance_locallife_aweme_groupon_guesslike_view_component_BaseComponentView__onInterceptTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Lb8
            com.bytedance.crash.Ensure.ensureNotReachHere(r0)
        L87:
            boolean r1 = super.onInterceptTouchEvent(r10)
        L8b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto Lb0
            boolean r3 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La7
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La7
            if (r0 == 0) goto Laf
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La7
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La7
            if (r0 == 0) goto Laf
            defpackage.v2.LIZIZ(r3, r10, r9)     // Catch: java.lang.Exception -> La7
            return r3
        La7:
            r2 = move-exception
            java.lang.String r1 = "com_bytedance_locallife_aweme_groupon_guesslike_view_component_BaseComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r4)
        Laf:
            return r3
        Lb0:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        Lb8:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.InterfaceC996750bw6
    public final void LJIIIIZZ(int i, RunnableC996780bw9 task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    public void LJJIFFI(CardContextState contextState, Range<Float> range) {
        NearbyC2CardState nearbyC2CardState;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        int i = C987900bhp.LIZ[contextState.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            nearbyC2CardState = NearbyC2CardState.DETACH;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        nearbyC2CardState = NearbyC2CardState.SCROLL;
                    }
                } else {
                    nearbyC2CardState = NearbyC2CardState.ON_RESUME;
                }
            } else {
                nearbyC2CardState = NearbyC2CardState.SCROLL;
            }
        } else {
            nearbyC2CardState = NearbyC2CardState.INIT;
        }
        LJJI(nearbyC2CardState, range);
    }

    public final void LJJIIZI(String actionType, InterfaceC996430bva actionHandler) {
        ActionManager actionManager;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        C995960bup c995960bup = this.o.f;
        if (c995960bup != null && (actionManager = c995960bup.a) != null) {
            C996150bv8 c996150bv8 = new C996150bv8(hashCode(), actionHandler);
            synchronized (actionManager.LIZ) {
                List<C996150bv8> list = actionManager.LIZ.get(actionType);
                if (list != null) {
                    list.add(c996150bv8);
                } else {
                    actionManager.LIZ.put(actionType, CollectionsKt__CollectionsKt.mutableListOf(c996150bv8));
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Type type;
        C0UPP c0upp = this.s;
        if (c0upp != null && (type = c0upp.LIZIZ) != Type.NONE) {
            if (type == Type.PRESET && !LJIJI()) {
                super.onMeasure(i, i2);
                if (!LJIJI()) {
                    setMeasuredDimension(getMeasuredWidth(), c0upp.LIZJ);
                    return;
                }
            } else if (c0upp.LIZIZ == Type.CACHE) {
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), c0upp.LIZJ);
                int i3 = c0upp.LIZLLL - 1;
                c0upp.LIZLLL = i3;
                if (i3 <= 0 && LJIIJJI()) {
                    if (getContentHeight() != getMeasuredHeight()) {
                        TimonTransmit.android_view_View_post(this, new RunnableC996160bv9(this));
                    }
                    this.s = null;
                    return;
                }
                return;
            }
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseComponentView(Context context, C991430bnW guessLikeContext) {
        Integer num;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.o = guessLikeContext;
        C422801dv c422801dv = C422801dv.LIZ;
        String str = guessLikeContext.f2771m;
        Integer num2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(str, "nearby_c2_lynx_screen_shot_exp"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(str, "nearby_c2_lynx_screen_shot_exp"));
                num = (Integer) (obj instanceof Integer ? obj : null);
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(str, "nearby_c2_lynx_screen_shot_exp");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.0bvW
                    }.getType());
                    num2 = (Integer) (objFromJson instanceof Integer ? objFromJson : null);
                }
                map.put(new C423701e4(str, "nearby_c2_lynx_screen_shot_exp"), num2);
                num = num2;
            }
            if (num != null && num.intValue() == 1) {
                C996730bw4.LIZJ(this, context, this);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.com3.BaseComponentView", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        this.q = -1;
        C997650bxY c997650bxY = new C997650bxY();
        LJJIJ(c997650bxY);
        this.x = c997650bxY;
    }

    public final void LJJI(NearbyC2CardState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        float fFloatValue = ((Number) range.getUpper()).floatValue();
        Object lower = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
        float fFloatValue2 = fFloatValue - ((Number) lower).floatValue();
        float f = getTempModel().LJFF;
        if (fFloatValue2 > 0.0f) {
            this.o.w.LIZJ.LIZIZ();
        }
        if (f <= 0.0f && fFloatValue2 > 0.0f) {
            getTempModel().LJIIJ(contextState);
        }
        if (f <= 0.6666667f && fFloatValue2 > 0.6666667f) {
            getTempModel().LJIJI(contextState);
        }
        if (f < 1.0f && fFloatValue2 >= 1.0f) {
            getTempModel().LJ(contextState);
        }
        if (f >= 1.0f && fFloatValue2 < 1.0f) {
            getTempModel().LJIJJ(contextState);
        }
        if (f > 0.6666667f && fFloatValue2 <= 0.6666667f) {
            getTempModel().LJIILLIIL(contextState);
        }
        if (f > 0.0f && fFloatValue2 <= 0.0f) {
            getTempModel().LJIIJJI(contextState);
        }
        getTempModel().LJFF = fFloatValue2;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Integer num;
        WeakReference<C04EM> weakReference;
        C04EM c04em;
        super.addView(view, i, layoutParams);
        C422801dv c422801dv = C422801dv.LIZ;
        String str = this.o.f2771m;
        Integer num2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(str, "nearby_c2_lynx_screen_shot_exp"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(str, "nearby_c2_lynx_screen_shot_exp"));
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                num = (Integer) obj;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(str, "nearby_c2_lynx_screen_shot_exp");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.0bvT
                    }.getType());
                    boolean z = objFromJson instanceof Integer;
                    Object obj2 = objFromJson;
                    if (!z) {
                        obj2 = null;
                    }
                    num2 = (Integer) obj2;
                }
                map.put(new C423701e4(str, "nearby_c2_lynx_screen_shot_exp"), num2);
                num = num2;
            }
            if (num != null && num.intValue() == 1 && C995620buH.LIZLLL() && (weakReference = C996730bw4.LIZIZ(this).LIZIZ) != null && (c04em = weakReference.get()) != null) {
                c04em.bringToFront();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.com3.BaseComponentView", "av", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                return;
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ(C992170boi model, int i, AbstractC991550bni baseViewHolder, List<Object> list) {
        Integer num;
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(baseViewHolder, "baseViewHolder");
        this.u = baseViewHolder;
        this.f7961t++;
        setTempModel(model);
        C992170boi tempModel = getTempModel();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView<com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.BaseViewModel>");
        tempModel.getClass();
        tempModel.LIZJ = this;
        this.q = i;
        this.r = model.LIZIZ.LIZJ();
        C422801dv c422801dv = C422801dv.LIZ;
        String str2 = this.o.f2771m;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(str2, "nearby_c2_lynx_screen_shot_exp"))) {
                Object obj2 = ((LinkedHashMap) map).get(new C423701e4(str2, "nearby_c2_lynx_screen_shot_exp"));
                if (!(obj2 instanceof Integer)) {
                    obj2 = null;
                }
                num = (Integer) obj2;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(str2, "nearby_c2_lynx_screen_shot_exp");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.0bvU
                    }.getType());
                    if (!(objFromJson instanceof Integer)) {
                        objFromJson = null;
                    }
                    num = (Integer) objFromJson;
                } else {
                    num = null;
                }
                map.put(new C423701e4(str2, "nearby_c2_lynx_screen_shot_exp"), num);
            }
            if (num != null && num.intValue() == 1) {
                C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
                NLynxShotScene nLynxShotScene = NLynxShotScene.FEED;
                boolean z = model.LJIIJJI;
                Map<String, Object> mapLIZIZ = model.LIZIZ.LIZIZ();
                if (mapLIZIZ != null) {
                    obj = mapLIZIZ.get("card_rawdata");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                NLynxShotHelper.LJIILL(this, nLynxShotScene, z, str, false, 0, 0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.com3.BaseComponentView", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        C404360FmZ c404360FmZLJIILLIIL = LJIILLIIL();
        if (c404360FmZLJIILLIIL != null) {
            C987470bh8.LIZ(this, c404360FmZLJIILLIIL);
        }
        C995950buo c995950buo = new C995950buo();
        c995950buo.LIZ("show_order", String.valueOf(getTempModel().LIZLLL));
        c995950buo.LIZ("is_cache", String.valueOf(getTempModel().LJIIJJI));
        c995950buo.LIZ("card_id", getTempModel().LJJIFFI());
        for (Map.Entry<String, String> entry : LJIIZILJ().entrySet()) {
            c995950buo.LIZ(entry.getKey(), entry.getValue());
        }
        this.y = c995950buo;
        c995950buo.LIZ.LIZ("life_groupon_feeds_event_chain_tech", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("stage", String.valueOf(1))));
        LJJ(list);
        C997650bxY c997650bxY = this.x;
        C996410bvY c996410bvY = new C996410bvY();
        c996410bvY.a = getTempModel();
        c996410bvY.b = this.q;
        c997650bxY.bind(c996410bvY, this, null);
        if (LJIILIIL()) {
            LJIILL();
        }
        if (LJJIJIL()) {
            Set<Integer> set = AbstractC991550bni.j;
            AbstractC991550bni.j.add(Integer.valueOf(baseViewHolder.getItemViewType()));
        }
        this.w = true;
    }
}
