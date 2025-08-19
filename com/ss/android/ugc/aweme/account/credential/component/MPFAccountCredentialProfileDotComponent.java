package com.ss.android.ugc.aweme.account.credential.component;

import X.C039G;
import X.C0O4K;
import X.C10W6;
import X.C19512111Fk;
import X.C1BN0;
import X.C807470VfC;
import X.C853780XUn;
import X.C853820XUr;
import X.InterfaceC535510Ksc;
import X.InterfaceC853880XUx;
import X.InterfaceC854850XYq;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.credential.AccountCredentialPopManager;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.profile.dot.DotEvent;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class MPFAccountCredentialProfileDotComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection f;
    public InterfaceC535510Ksc a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 257));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 258));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS318S0000000_20.get$arr$(168));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 256));

    static {
        ArrayList arrayList = new ArrayList(2);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFAccountCredentialProfileDotComponent";
    }

    public final void LLFZ() {
        String uid;
        String strCurrentShowTab;
        ConcurrentHashMap<String, Boolean> concurrentHashMap = AccountCredentialPopManager.LIZIZ;
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        boolean zAreEqual = Intrinsics.areEqual(concurrentHashMap.get(uid), Boolean.TRUE);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(strCurrentShowTab, "homepage_profile");
        if (zAreEqual && !zAreEqual2 && !AccountCredentialPopManager.LJ) {
            InterfaceC535510Ksc interfaceC535510Ksc = this.a;
            if (interfaceC535510Ksc != null) {
                interfaceC535510Ksc.LIZLLL(new C853780XUn("point", 0, null, null, null, 62), "", true);
                return;
            }
            return;
        }
        InterfaceC535510Ksc interfaceC535510Ksc2 = this.a;
        if (interfaceC535510Ksc2 == null) {
            return;
        }
        interfaceC535510Ksc2.LIZLLL(null, "", true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onProfileDotUpdate(C807470VfC updateEvent) {
        Intrinsics.checkNotNullParameter(updateEvent, "updateEvent");
        LLFZ();
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV((C853820XUr) this.e.getValue(), "root");
            }
            C19512111Fk.LIZIZ.getIProfileDotManager().LJJJLIIL((InterfaceC853880XUx) this.c.getValue(), DotEvent.NODE_INIT, DotEvent.NODE_DESTROY);
            return;
        }
        if (i == 102) {
            EventBusWrapper.unregister(this);
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.zM0((C853820XUr) this.e.getValue(), "root");
            }
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            c19512111Fk.getIProfileDotManager().LJJJZ((InterfaceC853880XUx) this.c.getValue());
            c19512111Fk.getIProfileDotManager().LJJII("my_tab", ProfileDotBusiness.PROFILE_ACCOUNT_CREDENTIAL_GUIDE_POP, (InterfaceC854850XYq) this.b.getValue());
            this.a = null;
        }
    }
}
