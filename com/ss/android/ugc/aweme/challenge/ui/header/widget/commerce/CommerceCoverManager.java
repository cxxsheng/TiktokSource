package com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce;

import X.C08SH;
import X.C0XIN;
import X.C1330420kcH;
import X.InterfaceC1323930kRo;
import X.InterfaceC1329770kbE;
import X.InterfaceC1329780kbF;
import X.InterfaceC1329790kbG;
import X.InterfaceC714370RtQ;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.discover.model.ChallengeCoverRoomData;
import com.ss.android.ugc.aweme.discover.model.ChallengeCoverShopData;
import com.ss.android.ugc.aweme.discover.model.CommerceCoverLinkConfig;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS140S0110000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class CommerceCoverManager implements InterfaceC1323930kRo, ByteXGenericLifecycleObserver {
    public String A;
    public Map<String, String> B;
    public Context a;
    public InterfaceC1329790kbG b;
    public ScrollableLayout c;
    public int g;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public long f8877m;
    public boolean n;
    public Direction o;
    public WeakReference<LifecycleOwner> p;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f8878t;
    public boolean u;
    public InterfaceC1329780kbF w;
    public C1330420kcH x;
    public CommerceCoverLinkConfig y;
    public String z;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 62));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 63));
    public final int f = C08SH.LIZ(BuildConfig.VERSION_CODE);
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 64));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(88));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 57));
    public Rect q = new Rect(0, 0, 0, 0);
    public String r = "";
    public final List<InterfaceC1329770kbE> v = new ArrayList();
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 60));

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Direction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction DOWN;
        public static final Direction UP;

        public static EnumEntries<Direction> getEntries() {
            return $ENTRIES;
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }

        static {
            Direction direction = new Direction("UP", 0);
            UP = direction;
            Direction direction2 = new Direction("DOWN", 1);
            DOWN = direction2;
            Direction[] directionArr = {direction, direction2};
            $VALUES = directionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public Direction(String str, int i) {
        }
    }

    public final int LIZIZ() {
        return ((Number) this.i.getValue()).intValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ScrollableLayout scrollableLayout;
        if (this.f8878t < 0 && !this.s && (scrollableLayout = this.c) != null) {
            LJ(scrollableLayout, null);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LifecycleOwner lifecycleOwner;
        WeakReference<LifecycleOwner> weakReference = this.p;
        if (weakReference != null && (lifecycleOwner = weakReference.get()) != null) {
            if (lifecycleOwner instanceof Fragment) {
                Fragment fragment = (Fragment) lifecycleOwner;
                InterfaceC1329780kbF interfaceC1329780kbF = this.w;
                if (interfaceC1329780kbF != null) {
                    interfaceC1329780kbF.LJII(fragment);
                }
            }
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }

    public final void LIZ() {
        C0XIN c0xin;
        this.s = false;
        this.o = Direction.UP;
        ScrollableLayout scrollableLayout = this.c;
        if (scrollableLayout != null) {
            LJ(scrollableLayout, new ALambdaS859S0100000_28(this, 56));
        }
        Iterator it = ((ArrayList) this.v).iterator();
        while (it.hasNext()) {
            ((InterfaceC1329770kbE) it.next()).LJIIL();
        }
        InterfaceC1329780kbF interfaceC1329780kbF = this.w;
        if (interfaceC1329780kbF != null) {
            interfaceC1329780kbF.LJIIL();
        }
        C1330420kcH c1330420kcH = this.x;
        if (c1330420kcH != null) {
            Object obj = this.a;
            if ((obj instanceof C0XIN) && (c0xin = (C0XIN) obj) != null) {
                c0xin.unRegisterActivityOnKeyDownListener(c1330420kcH);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v55, types: [X.0RtQ, X.0kcH] */
    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        Object coverLinkType;
        String roomId;
        Integer coverLinkType2;
        CommerceCoverLinkConfig commerceCoverLinkConfig;
        ChallengeCoverShopData shopData;
        String shopId;
        ChallengeCoverRoomData roomData;
        ChallengeCoverRoomData roomData2;
        C0XIN c0xin = 0;
        if (((Boolean) this.C.getValue()).booleanValue()) {
            if (!this.s && this.f8878t < LIZIZ() && this.o == Direction.DOWN && !this.n) {
                this.s = true;
                if (Intrinsics.areEqual(this.r, "slideDown")) {
                    LJFF(true);
                }
                Object obj = this.a;
                if (obj instanceof C0XIN) {
                    c0xin = (C0XIN) obj;
                }
                ?? r1 = new InterfaceC714370RtQ() { // from class: X.0kcH
                    @Override // X.InterfaceC714370RtQ
                    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                        boolean z;
                        String string;
                        if (i == 4) {
                            this.a.LIZ();
                            z = true;
                        } else {
                            z = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z);
                        Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        if (zBooleanValue) {
                            C0XNK c0xnk = C0XNK.LJII;
                            String[] strArr = new String[2];
                            strArr[0] = String.valueOf(i);
                            if (keyEvent != null) {
                                string = keyEvent.toString();
                            } else {
                                string = null;
                            }
                            strArr[1] = string;
                            c0xnk.LJIILIIL("onKeyDown", false, strArr);
                        }
                        return zBooleanValue;
                    }
                };
                this.x = r1;
                if (c0xin != 0) {
                    c0xin.registerActivityOnKeyDownListener(r1);
                }
                Iterator it = ((ArrayList) this.v).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1329770kbE) it.next()).LIZIZ();
                }
                InterfaceC1329780kbF interfaceC1329780kbF = this.w;
                if (interfaceC1329780kbF != null) {
                    interfaceC1329780kbF.LIZIZ();
                }
            } else if (!this.s && this.f8878t > LIZIZ() && this.o == Direction.DOWN && this.f8878t < 0) {
                ScrollableLayout scrollableLayout = this.c;
                if (scrollableLayout != null) {
                    LJ(scrollableLayout, new ALambdaS859S0100000_28(this, 65));
                }
                InterfaceC1329780kbF interfaceC1329780kbF2 = this.w;
                if (interfaceC1329780kbF2 != null) {
                    interfaceC1329780kbF2.LJIIJ();
                }
                Iterator it2 = ((ArrayList) this.v).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1329770kbE) it2.next()).LJIIJ();
                }
            } else {
                if (this.s) {
                    if (this.o == Direction.UP && this.f8878t >= ((Number) this.j.getValue()).intValue() && !this.n) {
                        LIZ();
                        return true;
                    }
                    LJFF(false);
                    return true;
                }
                return false;
            }
            return true;
        }
        if (this.f8878t < LIZIZ() && this.o == Direction.DOWN && !this.n) {
            LIZJ(new ALambdaS859S0100000_28(this, 61));
            ScrollableLayout scrollableLayout2 = this.c;
            if (scrollableLayout2 != null) {
                LJ(scrollableLayout2, null);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str = this.z;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("challenge_id", str);
            eventMapBuilderNewBuilder.appendParam("task_id", this.A);
            CommerceCoverLinkConfig commerceCoverLinkConfig2 = this.y;
            if (commerceCoverLinkConfig2 == null || (coverLinkType = commerceCoverLinkConfig2.getCoverLinkType()) == null) {
                coverLinkType = "";
            }
            eventMapBuilderNewBuilder.appendParam("url_type", coverLinkType);
            CommerceCoverLinkConfig commerceCoverLinkConfig3 = this.y;
            if (commerceCoverLinkConfig3 == null || (roomData2 = commerceCoverLinkConfig3.getRoomData()) == null || (roomId = roomData2.getRoomId()) == null) {
                roomId = "";
            }
            eventMapBuilderNewBuilder.appendParam("room_id", roomId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_challenge_top_image", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceCoverManager", "com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceCoverManager", "onScrollEnd", "()Z", "0");
            CommerceCoverLinkConfig commerceCoverLinkConfig4 = this.y;
            if (commerceCoverLinkConfig4 == null || (coverLinkType2 = commerceCoverLinkConfig4.getCoverLinkType()) == null || coverLinkType2.intValue() != 3 || ((commerceCoverLinkConfig = this.y) != null && (roomData = commerceCoverLinkConfig.getRoomData()) != null && roomData.isValid())) {
                return true;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
            eventMapBuilderNewBuilder2.appendParam("store_type", "shop");
            CommerceCoverLinkConfig commerceCoverLinkConfig5 = this.y;
            if (commerceCoverLinkConfig5 != null && (shopData = commerceCoverLinkConfig5.getShopData()) != null && (shopId = shopData.getShopId()) != null) {
                str2 = shopId;
            }
            eventMapBuilderNewBuilder2.appendParam("shop_id", str2);
            eventMapBuilderNewBuilder2.appendParam("entrance_location", "challenge_shop_card");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_store_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceCoverManager", "com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceCoverManager", "onScrollEnd", "()Z", "0");
            return true;
        }
        if (this.f8878t <= LIZIZ() || this.o != Direction.DOWN || this.f8878t >= 0) {
            return false;
        }
        ScrollableLayout scrollableLayout3 = this.c;
        if (scrollableLayout3 != null) {
            LJ(scrollableLayout3, null);
        }
        return true;
    }

    public final void LIZJ(Function0<Unit> function0) {
        CommerceCoverLinkConfig commerceCoverLinkConfig = this.y;
        if (commerceCoverLinkConfig != null) {
            String coverLinkSchema = commerceCoverLinkConfig.getCoverLinkSchema();
            Integer coverLinkType = commerceCoverLinkConfig.getCoverLinkType();
            if (coverLinkType != null) {
                if (coverLinkType.intValue() == 1) {
                    AdOpenUtilsService.LIZ().LJJIJ(this.a, coverLinkSchema, null, this.B);
                    return;
                }
                if (coverLinkType.intValue() == 2) {
                    AdOpenUtilsService.LIZ().openAdOpenUrl(this.a, coverLinkSchema, false);
                    return;
                }
                if (coverLinkType.intValue() == 3) {
                    function0.invoke();
                } else {
                    if (coverLinkType.intValue() != 4) {
                        return;
                    }
                    ExtraParams.Builder builder = new ExtraParams.Builder();
                    builder.enterFrom("challenge");
                    MiniAppServiceProxy.inst().getService().openMiniApp(this.a, coverLinkSchema, builder.build());
                }
            }
        }
    }

    public final void LJFF(boolean z) {
        ScrollableLayout scrollableLayout = this.c;
        if (scrollableLayout != null) {
            scrollableLayout.setMinY(-((Number) this.d.getValue()).intValue());
        }
        ScrollableLayout scrollableLayout2 = this.c;
        if (scrollableLayout2 != null) {
            int i = -((Number) this.d.getValue()).intValue();
            final ALambdaS140S0110000_28 aLambdaS140S0110000_28 = new ALambdaS140S0110000_28(z, this, 0);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(scrollableLayout2.getCurScrollY(), i);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0100000_28(scrollableLayout2, 2));
            valueAnimatorOfInt.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.03Zh
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    aLambdaS140S0110000_28.invoke();
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            valueAnimatorOfInt.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceCoverManager.LIZLLL(android.view.MotionEvent):boolean");
    }

    public final void LJ(ScrollableLayout scrollableLayout, final Function0<Unit> function0) {
        if (scrollableLayout.getCurScrollY() == 0) {
            return;
        }
        this.o = Direction.UP;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(scrollableLayout.getCurScrollY(), 0);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0100000_28(scrollableLayout, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.03Zg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        valueAnimatorOfInt.setDuration(Math.abs(500L));
        valueAnimatorOfInt.start();
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        ScrollableLayout scrollableLayout;
        int i3 = this.g;
        if (i >= i3 && this.o == Direction.UP && (scrollableLayout = this.c) != null) {
            scrollableLayout.setMinY(i3);
        }
        InterfaceC1329780kbF interfaceC1329780kbF = this.w;
        if (interfaceC1329780kbF != null) {
            interfaceC1329780kbF.LJIIIIZZ(i);
        }
        Iterator it = ((ArrayList) this.v).iterator();
        while (it.hasNext()) {
            ((InterfaceC1329770kbE) it.next()).LJIIIIZZ(i);
        }
        this.f8878t = i;
    }

    public final void LJI(ChallengeDetailFragment fragment, CommerceCoverLinkConfig commerceCoverLinkConfig, String str, String str2) {
        boolean z;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        InterfaceC1329780kbF interfaceC1329780kbF;
        Lifecycle lifecycle2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        int minY = 0;
        if (commerceCoverLinkConfig != null) {
            z = true;
        } else {
            z = false;
        }
        this.y = commerceCoverLinkConfig;
        this.z = str;
        this.A = str2;
        Function0<View> layout = null;
        if (z) {
            this.q = new Rect(0, 0, ((Number) this.e.getValue()).intValue(), this.f);
            ScrollableLayout scrollableLayout = this.c;
            if (scrollableLayout != null) {
                scrollableLayout.C = this;
                if (!((ArrayList) scrollableLayout.H).contains(this)) {
                    ((ArrayList) scrollableLayout.H).add(this);
                }
            }
            ScrollableLayout scrollableLayout2 = this.c;
            if (scrollableLayout2 != null) {
                scrollableLayout2.E = true;
                scrollableLayout2.setMinY(-C08SH.LIZ(300));
            }
            WeakReference<LifecycleOwner> weakReference = new WeakReference<>(fragment);
            this.p = weakReference;
            LifecycleOwner lifecycleOwner2 = weakReference.get();
            if (lifecycleOwner2 != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                lifecycle2.addObserver(this);
            }
            ScrollableLayout scrollableLayout3 = this.c;
            if (scrollableLayout3 != null) {
                minY = scrollableLayout3.getMinY();
            }
            this.g = minY;
            if (((Boolean) this.C.getValue()).booleanValue() && (interfaceC1329780kbF = this.w) != null) {
                InterfaceC1329790kbG interfaceC1329790kbG = this.b;
                if (interfaceC1329790kbG != null) {
                    layout = interfaceC1329790kbG.getLayout();
                }
                interfaceC1329780kbF.LJIIJJI(fragment, layout, commerceCoverLinkConfig, new ALambdaS859S0100000_28(this, 59));
                return;
            }
            return;
        }
        ScrollableLayout scrollableLayout4 = this.c;
        if (scrollableLayout4 != null) {
            scrollableLayout4.C = null;
            if (((ArrayList) scrollableLayout4.H).contains(this)) {
                ((ArrayList) scrollableLayout4.H).remove(this);
            }
        }
        ScrollableLayout scrollableLayout5 = this.c;
        if (scrollableLayout5 != null) {
            scrollableLayout5.E = false;
            scrollableLayout5.setMinY(0);
        }
        WeakReference<LifecycleOwner> weakReference2 = this.p;
        if (weakReference2 != null && (lifecycleOwner = weakReference2.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        InterfaceC1329780kbF interfaceC1329780kbF2 = this.w;
        if (interfaceC1329780kbF2 == null) {
            return;
        }
        interfaceC1329780kbF2.LJII(fragment);
    }
}
