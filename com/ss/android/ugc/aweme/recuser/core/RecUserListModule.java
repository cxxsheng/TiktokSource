package com.ss.android.ugc.aweme.recuser.core;

import X.C100K;
import X.C104E;
import X.C104H;
import X.C104I;
import X.C104K;
import X.C104L;
import X.C104O;
import X.C104P;
import X.C104Q;
import X.C104S;
import X.C1919450zwK;
import X.C192285104i;
import X.C192315105m;
import X.C19251510De;
import X.C19323110by;
import X.C390701Xa;
import X.InterfaceC19329010cv;
import Y.AObjectS175S0100000_38;
import Y.AObjectS91S0200000_38;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RecUserExitConfig;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import com.ss.android.ugc.aweme.recuser.core.utils.RecUserUtilsKt;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes33.dex */
public final class RecUserListModule implements InterfaceC19329010cv {
    public final C104L LIZ;
    public final C192285104i LIZIZ;
    public final Lazy LIZJ;
    public C104O LIZLLL;
    public C104Q LJ;
    public final boolean LJFF;
    public final C19323110by LJI;

    @Override // X.InterfaceC19329010cv
    public final RecUserAdapter LJI() {
        return LIZ();
    }

    @Override // X.InterfaceC19329010cv
    public final RecUserAdapter adapter() {
        return LIZ();
    }

    @Override // X.InterfaceC19329010cv
    public final void showLoadMoreLoading() {
        LIZ().showLoadMoreLoading();
    }

    public final RecUserAdapter LIZ() {
        return (RecUserAdapter) this.LIZJ.getValue();
    }

    public final RecUserViewModel LIZIZ() {
        return (RecUserViewModel) this.LJI.getValue();
    }

    @Override // X.InterfaceC19329010cv
    public final int LJII() {
        return LIZIZ().f.LIZJ();
    }

    @Override // X.InterfaceC19329010cv
    public final int LJIIL() {
        return LIZIZ().c.LJI();
    }

    @Override // X.InterfaceC19329010cv
    public final List<User> LJIILIIL() {
        return LIZIZ().bl1();
    }

    @Override // X.InterfaceC19329010cv
    public final boolean isDataEmpty() {
        if (LJIIL() == 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        C104P c104p = this.LIZIZ.b;
        RecUserExitConfig recUserExitConfig = c104p.LJI;
        if (!recUserExitConfig.LIZ) {
            return true;
        }
        int i = c104p.LIZLLL.LJJ;
        if (recUserExitConfig.LIZIZ.invoke().booleanValue() && RelationService.INSTANCE.recUserService().LJIIJJI(i)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19329010cv
    public final void reset() {
        RecUserViewModel recUserViewModelLIZIZ = LIZIZ();
        if (recUserViewModelLIZIZ.f.LIZIZ()) {
            RecUserUtilsKt.LIZ(recUserViewModelLIZIZ.e, null);
        }
        C104E c104e = LIZIZ().c;
        synchronized (c104e.LIZ) {
            ((ArrayList) c104e.LIZIZ).clear();
        }
        c104e.LJ();
        LIZ().resetLoadMoreState();
    }

    @Override // X.InterfaceC19329010cv
    public final void LJIIIZ() {
        User user;
        C104E c104e = LIZIZ().c;
        synchronized (c104e.LIZ) {
            List<C100K> list = c104e.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object obj = (C100K) it.next();
                if ((obj instanceof User) && (user = (User) obj) != null) {
                    user.setNewRecommend(false);
                }
                arrayList.add(Unit.INSTANCE);
            }
        }
        c104e.LJ();
    }

    @Override // X.InterfaceC19329010cv
    public final void LJIILJJIL() {
        List<String> listEmptyList;
        C104L c104l = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recUserViewModel.distinctWithBizData ");
        sb.append(this.LIZIZ.b.LIZLLL.LJJIFFI);
        c104l.LIZJ(StringBuilderCache.release(sb));
        RecUserViewModel recUserViewModelLIZIZ = LIZIZ();
        Set<String> shownRecUserIds = this.LIZIZ.b.LIZLLL.LJJIFFI;
        recUserViewModelLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(shownRecUserIds, "shownRecUserIds");
        Function0<List<String>> function0 = recUserViewModelLIZIZ.a.LJFF.LJIIIZ;
        if (function0 == null || (listEmptyList = function0.invoke()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<C100K> listLIZLLL = recUserViewModelLIZIZ.c.LIZLLL();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZLLL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C100K c100k = (C100K) next;
            if (listEmptyList.contains(c100k.id()) && !shownRecUserIds.contains(c100k.id())) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C100K) it2.next()).id());
        }
        recUserViewModelLIZIZ.gl1(CollectionsKt___CollectionsKt.toSet(arrayList2));
    }

    @Override // X.InterfaceC19329010cv
    public final void LJIIJ(boolean z) {
        LIZ().C = z;
    }

    @Override // X.InterfaceC19329010cv
    public final void LJIIJJI(boolean z) {
        if (z) {
            RecUserAdapter recUserAdapterLIZ = LIZ();
            if (recUserAdapterLIZ.y && !recUserAdapterLIZ.isShowFooter()) {
                recUserAdapterLIZ.setShowFooter(true);
                recUserAdapterLIZ.notifyItemInserted(recUserAdapterLIZ.getItemCount());
                return;
            }
            return;
        }
        RecUserAdapter recUserAdapterLIZ2 = LIZ();
        if (!recUserAdapterLIZ2.y || !recUserAdapterLIZ2.isShowFooter()) {
            return;
        }
        int itemCount = recUserAdapterLIZ2.getItemCount();
        recUserAdapterLIZ2.setShowFooter(false);
        if (itemCount <= 0) {
            return;
        }
        recUserAdapterLIZ2.notifyItemRemoved(itemCount - 1);
    }

    @Override // X.InterfaceC19329010cv
    public final void LJFF(Function1<? super User, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        RecUserViewModel recUserViewModelLIZIZ = LIZIZ();
        recUserViewModelLIZIZ.getClass();
        C104E c104e = recUserViewModelLIZIZ.c;
        c104e.getClass();
        synchronized (c104e.LIZ) {
            List<C100K> list = c104e.LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C100K c100k = (C100K) next;
                if ((c100k instanceof User) && predicate.invoke(c100k).booleanValue()) {
                    arrayList.add(next);
                }
            }
            ((ArrayList) c104e.LIZIZ).removeAll(arrayList);
            c104e.LJ();
        }
    }

    public RecUserListModule(Context context, C104P config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = new C104L(config);
        C192285104i c192285104i = new C192285104i(context, config);
        this.LIZIZ = c192285104i;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, config, 94));
        boolean zIsRecUserViewModelDelayInit = C1919450zwK.LIZ().isRecUserViewModelDelayInit();
        this.LJFF = zIsRecUserViewModelDelayInit;
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 804);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RecUserViewModel.class);
        this.LJI = new C19323110by(orCreateKotlinClass, new ALambdaS869S0100000_38(orCreateKotlinClass, 684), new ALambdaS869S0100000_38(c192285104i, 685), new ALambdaS869S0100000_38(c192285104i, 686), aLambdaS922S0100000_38);
        if (!zIsRecUserViewModelDelayInit) {
            RecUserViewModel recUserViewModelLIZIZ = LIZIZ();
            LifecycleOwner lifecycleOwner = c192285104i.c;
            if (lifecycleOwner != null) {
                recUserViewModelLIZIZ.dl1(lifecycleOwner, new AObjectS91S0200000_38(this, recUserViewModelLIZIZ, 5));
                recUserViewModelLIZIZ.e.observe(lifecycleOwner, new AObjectS175S0100000_38(this, 186));
            }
        }
    }

    public final void LIZLLL(boolean z, boolean z2) {
        RecUserViewModel recUserViewModelLIZIZ = LIZIZ();
        if (recUserViewModelLIZIZ.f.LIZIZ()) {
            RecUserUtilsKt.LIZ(recUserViewModelLIZIZ.e, null);
        }
        if (!z2) {
            C104E c104e = LIZIZ().c;
            synchronized (c104e.LIZ) {
                ((ArrayList) c104e.LIZIZ).clear();
            }
            c104e.LJ();
        }
        if (LIZJ() && !C390701Xa.LIZ(this.LIZIZ.b.LIZLLL.LJJ)) {
            this.LIZ.LIZJ("recUserViewModel.refresh()");
            LIZIZ().el1(z);
            C104S c104s = LIZ().D;
            if (!c104s.LJ) {
                C192315105m.LIZIZ(c104s.LIZ.b.LIZLLL.LJJ, "preloadViewHolder");
                c104s.LJ = true;
                for (int iLIZIZ = c104s.LIZJ.LIZIZ(c104s.LIZ.b.LIZLLL.LJJ); iLIZIZ > 0; iLIZIZ--) {
                    ((ArrayList) c104s.LIZLLL).add(C19251510De.LIZ(c104s.LIZ, c104s.LIZIZ));
                }
                return;
            }
            return;
        }
        C104L c104l = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                isRecUserListVisible: ");
        sb.append(LIZJ());
        sb.append("\n                isDowngrade: ");
        sb.append(C390701Xa.LIZ(this.LIZIZ.b.LIZLLL.LJJ));
        sb.append("\n                recUserViewModel.mockRefreshEmpty()\n            ");
        c104l.LIZJ(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        RecUserViewModel recUserViewModelLIZIZ2 = LIZIZ();
        C104I value = recUserViewModelLIZIZ2.e.getValue();
        if (value != null && (value instanceof C104H)) {
            return;
        }
        RecUserUtilsKt.LIZ(recUserViewModelLIZIZ2.e, new C104K(true, CollectionsKt__CollectionsKt.emptyList(), false));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.104O] */
    @Override // X.InterfaceC19329010cv
    public final void LJIIIIZZ(C104Q c104q, boolean z, final boolean z2) {
        this.LJ = c104q;
        if (z) {
            this.LIZLLL = new Runnable() { // from class: X.104O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(true, z2);
                }
            };
        } else {
            LIZLLL(false, z2);
        }
    }
}
