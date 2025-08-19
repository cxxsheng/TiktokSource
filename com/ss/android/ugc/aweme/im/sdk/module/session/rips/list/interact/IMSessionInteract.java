package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.AbstractC1860600yPP;
import X.C1754270vdu;
import X.C1857660yKf;
import X.C1859530yNg;
import X.C1859540yNh;
import X.C1860180yOj;
import X.C1860220yOn;
import X.C1861780yRJ;
import X.C504990JkU;
import X.C557901zi;
import X.C777710UVy;
import X.C980303le;
import X.InterfaceC1754870ves;
import X.InterfaceC1855730yHY;
import X.InterfaceC1857730yKm;
import X.InterfaceC1860920yPv;
import Y.AObjectS173S0100000_36;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMemoryMonitor;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public abstract class IMSessionInteract extends SessionInteract implements DI {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f10755t;
    public AbstractC1860600yPP h;
    public final SessionListLogicApi i;
    public final InjectionAware j;
    public final Lazy k;
    public final RipsSessionListMsgReadStateViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public final C1859530yNg f10756m;
    public final SessionListUserActiveViewModel n;
    public final ReadOnlyProperty o;
    public C1859540yNh p;
    public final IMSessionInteract$dataContext$1 q;
    public final Lazy r;
    public final Lazy s;

    public abstract Pair<Integer, Float> LJIL();

    public abstract String LJJ();

    public abstract boolean LJJI();

    public abstract boolean LJJIII(IMBaseSession.Status status);

    public boolean LJJIIJZLJL() {
        return false;
    }

    public AbstractC1860600yPP LJIJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.j;
    }

    public final Conversation LJIJI() {
        return (Conversation) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public final C1857660yKf LJIIJ() {
        InterfaceC1857730yKm interfaceC1857730yKmLJIIJ = super.LJIIJ();
        Intrinsics.checkNotNull(interfaceC1857730yKmLJIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.rips.IMBaseSessionItemState");
        return (C1857660yKf) interfaceC1857730yKmLJIIJ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IMSessionInteract.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f10755t = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIIL() {
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("80");
        this.h = this.h.LJIIJJI(this.g);
        super.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /* renamed from: LJIJ, reason: merged with bridge method [inline-methods] */
    public C1857660yKf LJII() {
        List<Long> list = ImDropMonitor.LIZ;
        return (C1857660yKf) ImDropMonitor.LJ(ActionType.TAB_BUILD_IM_UI_STATE, new ALambdaS867S0100000_36(this, 604), null);
    }

    public final int LJIJJLI() {
        if ((LJIJJ().LJI || LJIIIZ() == 1) && LJIJJ().LJIIJ().LIZLLL() > 0) {
            return 1;
        }
        return LJIJJ().LJIIJ().LIZLLL();
    }

    public C1860180yOj LJJIIJ() {
        C1860180yOj c1860180yOjLJJIIJ = PlatformAbility.LIZIZ.getLive().LJJIIJ((FragmentActivity) this.j.get(FragmentActivity.class, null), this);
        if (!(c1860180yOjLJJIIJ instanceof C1860180yOj) || c1860180yOjLJJIIJ == null) {
            return new C1860180yOj(0, 0, (String) null, (String) null, 31);
        }
        return c1860180yOjLJJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public void LJIILJJIL(int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        this.g = i;
        UnreadState unreadStateLIZIZ = LJIIJ().LIZIZ();
        if (unreadStateLIZIZ != null && unreadStateLIZIZ.LIZLLL() > 0) {
            NoticeSessionUtilsKt.LIZJ("IMSessionInteract_bindGreetEmoji", new ALambdaS867S0100000_36(this, 603), true);
        }
    }

    public void LJJII(View itemView, View view, int i, int i2, Map<String, String> extraParam) {
        InterfaceC1754870ves interfaceC1754870vesLJL;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        if (i2 != 1 && i2 != 2) {
            return;
        }
        ImMemoryMonitor.LIZLLL = ImMemoryMonitor.LIZIZ();
        if (C1754270vdu.LJI().LIZ() && (interfaceC1754870vesLJL = C1754270vdu.LIZIZ().LJL(view.getContext())) != null) {
            interfaceC1754870vesLJL.HQ(this);
        }
        C557901zi c557901zi = InterfaceC1855730yHY.LIZ;
        boolean zIsGroupChat = LJIJI().isGroupChat();
        String conversationId = LJIJI().getConversationId();
        c557901zi.getClass();
        C557901zi.LIZIZ(conversationId, zIsGroupChat);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract$dataContext$1] */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, kotlin.Unit] */
    public IMSessionInteract(String id, int i, AbstractC1860600yPP initData, SessionListLogicApi listLogicApi, InjectionAware injectionAware) {
        long sortOrder;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(initData, "initData");
        Intrinsics.checkNotNullParameter(listLogicApi, "listLogicApi");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Conversation conversation = initData.LIZ;
        if (conversation == null) {
            sortOrder = -1;
        } else {
            sortOrder = conversation.getSortOrder();
        }
        super(id, i, sortOrder);
        this.h = initData;
        this.i = listLogicApi;
        this.j = injectionAware;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 605));
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModelYk1 = RipsSessionListMsgReadStateViewModel.Yk1((FragmentActivity) injectionAware.get(FragmentActivity.class, null));
        Intrinsics.checkNotNullExpressionValue(ripsSessionListMsgReadStateViewModelYk1, "get(...)");
        this.l = ripsSessionListMsgReadStateViewModelYk1;
        this.f10756m = new C1859530yNg((FragmentActivity) injectionAware.get(FragmentActivity.class, null));
        this.n = C504990JkU.LIZ((FragmentActivity) injectionAware.get(FragmentActivity.class, null));
        this.o = injectionAware.LJIIIZ(this, FragmentCompactApi.class, null);
        this.q = new InterfaceC1860920yPv() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract$dataContext$1
            @Override // X.InterfaceC1860920yPv
            public final void LIZ() {
                this.LIZ.LJIIZILJ();
            }

            @Override // X.InterfaceC1860920yPv
            public final SessionListUserActiveViewModel LIZJ() {
                return this.LIZ.n;
            }

            @Override // X.InterfaceC1860920yPv
            public final void LIZLLL(String id2) {
                Intrinsics.checkNotNullParameter(id2, "id");
                ConcurrentHashSet<C980303le<Boolean>> concurrentHashSet = C1861780yRJ.LIZ;
                C1861780yRJ.LIZ.remove(new C980303le(id2, C777710UVy.a));
            }

            @Override // X.InterfaceC1860920yPv
            public final void LIZIZ(String id2, Function1<? super Boolean, Unit> callback) {
                Intrinsics.checkNotNullParameter(id2, "id");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ConcurrentHashSet<C980303le<Boolean>> concurrentHashSet = C1861780yRJ.LIZ;
                C1861780yRJ.LIZ.add(new C980303le<>(id2, new AObjectS173S0100000_36((Function1) new ALambdaS94S1200000_12(this, (IMSessionInteract$dataContext$1) id2, (String) callback, (Function1<? super Boolean, Unit>) 15), 125)));
            }
        };
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.h.LJFF = new WeakReference<>(this.q);
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(587));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(588));
    }
}
