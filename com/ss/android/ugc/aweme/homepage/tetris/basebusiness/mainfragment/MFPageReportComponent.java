package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC21633419ej;
import X.C039G;
import X.C0O4K;
import X.C1351600lAR;
import X.C19353610gt;
import X.C2401111IsM;
import X.C985403mT;
import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class MFPageReportComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection e;
    public boolean a = true;
    public final HashMap<String, Boolean> b = new HashMap<>();
    public final Lazy c;
    public final Lazy d;

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFPageReportComponent";
    }

    public MFPageReportComponent() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 284));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 285));
    }

    @Subscribe
    public final void onEnterTopTabEvent(C1351600lAR event) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String str = event.LIZ;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1842036323) {
                    if (iHashCode != -1271119582) {
                        if (iHashCode != 1691937916 || !str.equals("homepage_hot")) {
                            return;
                        }
                    } else if (!str.equals("homepage_follow")) {
                        return;
                    }
                } else if (!str.equals("homepage_fresh")) {
                    return;
                }
                Boolean bool = this.b.get(str);
                if (bool == null || bool.booleanValue()) {
                    if (Intrinsics.areEqual("homepage_fresh", str)) {
                        iLIZ = C985403mT.LIZIZ(str, C2401111IsM.LIZIZ.LJJIL());
                    } else {
                        iLIZ = C985403mT.LIZ(str);
                    }
                    C19353610gt.LIZLLL(iLIZ, str);
                }
                this.b.put(str, Boolean.FALSE);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.tet.bas8.mai6.mfp1", "oentoptabe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            ((AbstractC21633419ej) this.d.getValue()).Cl1(getActivity(), (Observer) this.c.getValue());
        } else if (i == 102) {
            EventBusWrapper.unregister(this);
            ((AbstractC21633419ej) this.d.getValue()).Fl1((Observer) this.c.getValue());
        }
    }
}
