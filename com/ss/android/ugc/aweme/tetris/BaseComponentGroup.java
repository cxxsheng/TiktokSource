package com.ss.android.ugc.aweme.tetris;

import X.AbstractC977503lC;
import X.AnonymousClass0302;
import X.C8251034c;
import X.C8271034w;
import Y.AComparatorS55S0000000_1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.TetrisComponentRefactorExp;
import com.ss.android.ugc.aweme.experiment.UnLoadTetrisComponentListExp;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public abstract class BaseComponentGroup<VM extends ViewModel> extends AbstractC977503lC<State> {
    public FragmentActivity b;
    public Fragment c;
    public boolean d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 421));

    @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
    public void LIZJ() {
    }

    public String LIZLLL() {
        return "";
    }

    public BaseComponentGroup() {
        List<String> listLIZLLL;
        List<AnonymousClass0302> listLIZIZ;
        Object next;
        List<String> listLIZIZ2;
        List<String> listLIZ;
        C8271034w c8271034w = TetrisComponentRefactorExp.LIZ;
        String groupName = LIZLLL();
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Lazy lazy = TetrisComponentRefactorExp.LIZIZ;
        if (!((C8271034w) lazy.getValue()).LIZIZ() || groupName.length() == 0 || (!((C8271034w) lazy.getValue()).LIZJ() ? (listLIZLLL = ((C8271034w) lazy.getValue()).LIZLLL()) == null || !listLIZLLL.contains(groupName) : (listLIZ = ((C8271034w) lazy.getValue()).LIZ()) != null && listLIZ.contains(groupName))) {
            LIZJ();
            return;
        }
        Set services = ServiceManager.get().getServices(IBaseComponentFactory.class, LIZLLL(), true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : services) {
            IBaseComponentFactory iBaseComponentFactory = (IBaseComponentFactory) obj;
            if (iBaseComponentFactory.LIZIZ()) {
                C8251034c c8251034c = UnLoadTetrisComponentListExp.LIZ;
                String groupName2 = LIZLLL();
                Intrinsics.checkNotNull(iBaseComponentFactory);
                Intrinsics.checkNotNullParameter(groupName2, "groupName");
                if (UnLoadTetrisComponentListExp.LIZ() && groupName2.length() != 0 && (listLIZIZ = ((C8251034c) UnLoadTetrisComponentListExp.LIZIZ.getValue()).LIZIZ()) != null) {
                    Iterator<T> it = listLIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((AnonymousClass0302) next).LIZ(), groupName2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    AnonymousClass0302 anonymousClass0302 = (AnonymousClass0302) next;
                    if (anonymousClass0302 != null && (listLIZIZ2 = anonymousClass0302.LIZIZ()) != null && !listLIZIZ2.isEmpty()) {
                        String simpleName = iBaseComponentFactory.getClass().getSimpleName();
                        if (anonymousClass0302.LIZIZ().contains(simpleName)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unload component, groupName=");
                            sb.append(groupName2);
                            sb.append(", factoryName=");
                            sb.append(simpleName);
                            ALog.i("UnLoadTetrisComponentListExp", StringBuilderCache.release(sb));
                        }
                    }
                }
                arrayList.add(obj);
            }
        }
        Iterator it2 = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS55S0000000_1(39)).iterator();
        while (it2.hasNext()) {
            LIZ(((IBaseComponentFactory) it2.next()).LIZ());
        }
    }

    public final void LIZIZ(BaseComponent<? extends ViewModel> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        LIZ(component);
    }

    @Override // X.AbstractC977503lC, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        if (fragmentOrActivity instanceof Fragment) {
            this.d = true;
            Fragment fragment = (Fragment) fragmentOrActivity;
            this.c = fragment;
            FragmentActivity activity = fragment.getActivity();
            Intrinsics.checkNotNull(activity);
            Intrinsics.checkNotNullParameter(activity, "<set-?>");
            this.b = activity;
        } else if (fragmentOrActivity instanceof FragmentActivity) {
            this.d = false;
            FragmentActivity fragmentActivity = (FragmentActivity) fragmentOrActivity;
            Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
            this.b = fragmentActivity;
        }
        super.init(fragmentOrActivity);
    }
}
