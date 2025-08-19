package com.ss.android.ugc.aweme.homepage.cta.impl;

import X.C14U8;
import X.C14VR;
import X.C20517915Ag;
import X.C20518215Aj;
import X.C966080b8d;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.nita.api.INitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.cta.TopCornerEntrancePreload;
import com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService;
import com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation;
import com.ss.android.ugc.aweme.homepage.cta.ui.TopCornerEntranceNitaView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS978S0100000_41;

/* loaded from: classes37.dex */
public final class TopCornerServiceImpl implements ITopCornerService {
    public static volatile TopCornerServiceImpl LIZ;

    public static TopCornerServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (TopCornerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TopCornerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService
    public final INitaView LIZIZ() {
        return new TopCornerEntranceNitaView();
    }

    @Override // com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService
    public final List<Integer> LIZ() {
        C14VR c14vr = C14VR.LIZ;
        List<C966080b8d> listLIZIZ = C14VR.LIZJ;
        if (listLIZIZ == null) {
            listLIZIZ = c14vr.LIZIZ();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        for (C966080b8d c966080b8d : listLIZIZ) {
            Map<String, C14U8> map = C20518215Aj.LIZ;
            arrayList.add(Integer.valueOf(C20518215Aj.LIZ(c966080b8d.LIZ())));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService
    public final List<Integer> LIZJ() {
        C14VR c14vr = C14VR.LIZ;
        List<C966080b8d> listLIZ = C14VR.LIZIZ;
        if (listLIZ == null) {
            listLIZ = c14vr.LIZ();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        for (C966080b8d c966080b8d : listLIZ) {
            Map<String, C14U8> map = C20518215Aj.LIZ;
            arrayList.add(Integer.valueOf(C20518215Aj.LIZ(c966080b8d.LIZ())));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService
    public final void LIZLLL(final TopCornerLocation.Position position) {
        Object objCreateFailure;
        ConcurrentHashMap<String, C20517915Ag> concurrentHashMap = TopCornerEntrancePreload.LIZ;
        try {
            objCreateFailure = Boolean.valueOf(((IHandler) TopCornerEntrancePreload.LIZJ.getValue()).post(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.cta.TopCornerEntrancePreload$preLoad$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C14VR c14vr = C14VR.LIZ;
                    ALambdaS978S0100000_41 aLambdaS978S0100000_41 = new ALambdaS978S0100000_41(AppContextManager.INSTANCE.getApplicationContext(), 5);
                    TopCornerLocation.Position position2 = position;
                    if (position2 == TopCornerLocation.Position.RIGHT || position2 == null) {
                        List<C966080b8d> listLIZIZ = C14VR.LIZJ;
                        if (listLIZIZ == null) {
                            listLIZIZ = c14vr.LIZIZ();
                        }
                        Iterator<C966080b8d> it = listLIZIZ.iterator();
                        while (it.hasNext()) {
                            aLambdaS978S0100000_41.invoke(TopCornerLocation.Position.RIGHT, it.next());
                        }
                    }
                    TopCornerLocation.Position position3 = position;
                    if (position3 == TopCornerLocation.Position.LEFT || position3 == null) {
                        List<C966080b8d> listLIZ = C14VR.LIZIZ;
                        if (listLIZ == null) {
                            listLIZ = c14vr.LIZ();
                        }
                        Iterator it2 = CollectionsKt___CollectionsKt.plus((Collection<? extends C966080b8d>) listLIZ, new C966080b8d("homepage_left_sidebar", null)).iterator();
                        while (it2.hasNext()) {
                            aLambdaS978S0100000_41.invoke(TopCornerLocation.Position.LEFT, it2.next());
                        }
                    }
                }
            }));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.cta.top13", "pre1lo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }
}
