package com.ss.android.ugc.aweme.mute.mutecommon;

import X.InterfaceC2250071CvK;
import X.InterfaceC2250081CvL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class VoiceSceneUtils implements IVoiceSceneService {
    public static final VoiceSceneUtils LIZ = new VoiceSceneUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(422));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(423));

    public static ConcurrentLinkedDeque LIZLLL() {
        return (ConcurrentLinkedDeque) LIZIZ.getValue();
    }

    public static boolean LJ() {
        ArrayList arrayList = (ArrayList) LIZJ();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2250071CvK interfaceC2250071CvK = (InterfaceC2250071CvK) it.next();
                Intrinsics.checkNotNullParameter(interfaceC2250071CvK, "<this>");
                if ((interfaceC2250071CvK.LIZ() & 2) == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List LIZJ() {
        ArrayList arrayList = new ArrayList();
        InterfaceC2250071CvK interfaceC2250071CvK = (InterfaceC2250071CvK) CollectionsKt___CollectionsKt.elementAtOrElse(LIZLLL(), 0, AFLambdaS399S0000000_41.get$arr$(53));
        if (interfaceC2250071CvK != null) {
            arrayList.add(interfaceC2250071CvK);
            for (int i = 1; interfaceC2250071CvK != null && (interfaceC2250071CvK.LIZLLL() & 4) == 4 && i < LIZLLL().size(); i++) {
                interfaceC2250071CvK = (InterfaceC2250071CvK) CollectionsKt___CollectionsKt.elementAt(LIZLLL(), i);
                if (interfaceC2250071CvK == null) {
                    break;
                }
                arrayList.add(interfaceC2250071CvK);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IVoiceSceneService
    public final void LIZIZ(InterfaceC2250071CvK interfaceC2250071CvK) {
        if (interfaceC2250071CvK == null) {
            return;
        }
        LIZLLL().removeFirstOccurrence(interfaceC2250071CvK);
        Lazy lazy = LIZJ;
        ((CopyOnWriteArrayList) lazy.getValue()).remove(interfaceC2250071CvK);
        Iterator it = ((CopyOnWriteArrayList) lazy.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC2250081CvL) it.next()).LIZJ(interfaceC2250071CvK);
        }
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IVoiceSceneService
    public final void LIZ(InterfaceC2250071CvK interfaceC2250071CvK) {
        if (interfaceC2250071CvK == null) {
            return;
        }
        try {
            InterfaceC2250071CvK interfaceC2250071CvK2 = (InterfaceC2250071CvK) LIZLLL().peek();
            if (interfaceC2250071CvK2 != null && Intrinsics.areEqual(interfaceC2250071CvK2.getSceneId(), interfaceC2250071CvK.getSceneId())) {
                LIZLLL().pop();
            }
        } catch (NoSuchElementException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mut.mut3.voi9", "regvoisce", "java/util/NoSuchElementException", ProfileManager.VERSION);
        }
        LIZLLL().push(interfaceC2250071CvK);
        Lazy lazy = LIZJ;
        ((CopyOnWriteArrayList) lazy.getValue()).addIfAbsent(interfaceC2250071CvK);
        Iterator it = ((CopyOnWriteArrayList) lazy.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC2250081CvL) it.next()).LIZJ(interfaceC2250071CvK);
        }
    }
}
