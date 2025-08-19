package com.ss.android.ugc.aweme.xsearch.searchstacklist;

import X.C0YAO;
import X.C1181120gjT;
import X.C2290181Edp;
import X.InterfaceC2290231Edu;
import X.InterfaceC2290271Edy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SearchStackManager implements ILynxSearchStackList {
    public final XSearchStackList a;
    public final Lazy b;
    public final Lazy c;
    public final Set<InterfaceC2290231Edu> d;

    public final List<Disposable> LIZ() {
        return (List) this.c.getValue();
    }

    public final C2290181Edp LIZIZ() {
        return (C2290181Edp) this.b.getValue();
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    public SearchStackManager(XSearchStackList xSearchStackList) {
        Intrinsics.checkNotNullParameter(xSearchStackList, "xSearchStackList");
        this.a = xSearchStackList;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 261));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(975));
        this.d = new LinkedHashSet();
    }

    @Override // X.InterfaceC873960YAd
    public final void setSessionId(String str) throws NumberFormatException {
        if (str != null && str.length() != 0) {
            int i = Integer.parseInt(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSessionIdFromLynx(");
            sb.append(i);
            sb.append(')');
            C1181120gjT.LIZLLL("SearchStackManager", StringBuilderCache.release(sb));
            C2290181Edp c2290181EdpLIZIZ = LIZIZ();
            c2290181EdpLIZIZ.LJFF = i;
            InterfaceC2290271Edy interfaceC2290271Edy = c2290181EdpLIZIZ.LJI;
            if (interfaceC2290271Edy != null) {
                interfaceC2290271Edy.LIZ(i);
            }
        }
    }

    public final <T> T LIZJ(JavaOnlyMap javaOnlyMap, Class<T> cls) {
        C1181120gjT.LIZLLL("SearchStackManager", "transFromMap(" + javaOnlyMap + ", " + cls + ')');
        try {
            return (T) GsonUtil.fromJson(GsonUtil.toJson(javaOnlyMap), (Class) cls);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.sea362.sea363", "tra5fma", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchStackManager", "transFormMap(" + javaOnlyMap + ", " + cls + ')', e);
            return null;
        }
    }
}
