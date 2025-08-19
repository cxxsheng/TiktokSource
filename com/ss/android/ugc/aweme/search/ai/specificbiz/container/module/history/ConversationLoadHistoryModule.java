package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C0ZHL;
import X.C1203440hJT;
import X.C1203740hJx;
import X.C1203750hJy;
import X.C1203820hK5;
import X.C857603Gp;
import X.C874120YAt;
import X.C893550Yuk;
import X.C898510Z6o;
import X.InterfaceC1203780hK1;
import X.InterfaceC1203810hK4;
import X.InterfaceC1204500hLB;
import X.InterfaceC887880Ylb;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes20.dex */
public final class ConversationLoadHistoryModule extends BaseModule implements InterfaceC1204500hLB {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 859));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 723));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 722));
    public Job g;

    public final C1203750hJy L0() {
        return (C1203750hJy) this.d.getValue();
    }

    public final C1203740hJx M0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C893550Yuk.LIZ(fragmentActivity);
        }
        return null;
    }

    public final C898510Z6o N0() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        if (interfaceC887880Ylb == null) {
            return null;
        }
        return interfaceC887880Ylb.h();
    }

    @Override // X.InterfaceC1204500hLB
    public final void s() {
        Fragment fragment;
        LifecycleCoroutineScope lifecycleScope;
        C0ZHL c0zhlB0 = B0();
        Job jobLaunch$default = null;
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, Dispatchers.getMain(), null, new ConversationLoadHistoryModule$loadHistory$1(this, null), 2, null);
        }
        this.g = jobLaunch$default;
    }

    public final void J0() {
        C874120YAt c874120YAt;
        Object next;
        C874120YAt c874120YAt2;
        Object next2;
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
        if (c0zhlB0 != null && (c874120YAt2 = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 instanceof InterfaceC1203780hK1) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC1203780hK1)) {
                next2 = null;
            }
            InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) next2;
            if (interfaceC1203780hK1 != null) {
                interfaceC1203780hK1.clear();
            }
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) this.e.getValue();
        if (searchAiStreamControlManageVM != null) {
            searchAiStreamControlManageVM.Yk1();
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof InterfaceC1203810hK4) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1203810hK4) {
                obj = next;
            }
            InterfaceC1203810hK4 interfaceC1203810hK4 = (InterfaceC1203810hK4) obj;
            if (interfaceC1203810hK4 != null) {
                interfaceC1203810hK4.resetData();
            }
        }
    }

    public final String K0(Long l) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        if (l != null) {
            String str = simpleDateFormat.format(new Date(l.longValue()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Long> nextLiveData2;
        NextLiveData<C1203440hJT> nextLiveData3;
        MutableLiveData<C1203820hK5> mutableLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        C1203740hJx c1203740hJxM0 = M0();
        if (c1203740hJxM0 != null && (mutableLiveData = c1203740hJxM0.d) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C857603Gp(new ALambdaS499S0200000_26(this, moduleContext, 63)));
        }
        C1203740hJx c1203740hJxM02 = M0();
        if (c1203740hJxM02 != null && (nextLiveData3 = c1203740hJxM02.e) != null) {
            nextLiveData3.observe(moduleContext.LIZIZ, new C857603Gp(new ALambdaS499S0200000_26(this, moduleContext, 60)));
        }
        C1203740hJx c1203740hJxM03 = M0();
        if (c1203740hJxM03 != null && (nextLiveData2 = c1203740hJxM03.f) != null) {
            nextLiveData2.observe(moduleContext.LIZIZ, new C857603Gp(new ALambdaS499S0200000_26(moduleContext, this, 61)));
        }
        C1203740hJx c1203740hJxM04 = M0();
        if (c1203740hJxM04 != null && (nextLiveData = c1203740hJxM04.g) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C857603Gp(new ALambdaS499S0200000_26(this, moduleContext, 62)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c3  */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v7, types: [T, com.ss.ugc.android.cachalot.core.model.FeedModel] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O0(kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 1151
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule.O0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(java.lang.String r14, java.lang.String r15, boolean r16, X.C1203820hK5 r17) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule.I0(java.lang.String, java.lang.String, boolean, X.0hK5):void");
    }
}
