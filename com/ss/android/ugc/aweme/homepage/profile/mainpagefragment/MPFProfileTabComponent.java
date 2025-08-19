package com.ss.android.ugc.aweme.homepage.profile.mainpagefragment;

import X.C0O4K;
import X.C11AP;
import X.C1232430i4E;
import X.C19512111Fk;
import X.C21615819bt;
import X.C788130Up6;
import X.C811230VlG;
import X.InterfaceC1020910cZ4;
import X.InterfaceC1313920kBf;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class MPFProfileTabComponent extends BaseComponent<ViewModel> implements C11AP {
    public static final /* synthetic */ Collection f;
    public InterfaceC1020910cZ4 a;
    public String b;
    public String c;
    public String d = "page_feed";
    public long e = -1;

    static {
        ArrayList arrayList = new ArrayList(4);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeSuperOnViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.BEFORE_SUPER_ON_DESTROY_VIEW, false, "onBeforeSuperDestroyView"));
        arrayList.add(new C0O4K(104, 0, State.PAGE_SELECTED, false, "onPageSelected"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFProfileTabComponent";
    }

    @Subscribe
    public final void onScrolledToProfileTab(C21615819bt c21615819bt) {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        InterfaceC1313920kBf interfaceC1313920kBf = (InterfaceC1313920kBf) C788130Up6.LJFF(InterfaceC1313920kBf.class, activity);
        if (interfaceC1313920kBf != null) {
            interfaceC1313920kBf.pl();
        }
    }

    @Subscribe(sticky = true)
    public final void onQueryUserFinishedEvent(C811230VlG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1020910cZ4 interfaceC1020910cZ4 = this.a;
        if (interfaceC1020910cZ4 != null) {
            Intrinsics.checkNotNull(interfaceC1020910cZ4);
            if (interfaceC1020910cZ4.F3("USER") == null) {
                Bundle bundle = new Bundle();
                bundle.putString("from", "from_main");
                InterfaceC1020910cZ4 interfaceC1020910cZ42 = this.a;
                if (interfaceC1020910cZ42 != null) {
                    interfaceC1020910cZ42.Of(bundle, "USER", C19512111Fk.LIZIZ.addProfileTabInMain());
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoPageChangeEvent(C1232430i4E event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null && aweme.getAuthor() != null) {
            User author = event.LIZ.getAuthor();
            Intrinsics.checkNotNull(author);
            String uid = author.getUid();
            if (TextUtils.equals(this.b, uid)) {
                return;
            }
            this.b = uid;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x034f  */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(int r22, com.ss.android.ugc.aweme.tetris.State r23, android.os.Bundle r24, X.C039G r25, boolean r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.profile.mainpagefragment.MPFProfileTabComponent.run(int, com.ss.android.ugc.aweme.tetris.State, android.os.Bundle, X.039G, boolean):void");
    }
}
