package com.ss.android.ugc.aweme.pad_impl.homepage;

import X.C039G;
import X.C0O4K;
import X.C1I11;
import X.InterfaceC1297170jke;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes14.dex */
public final class PadMainPageComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public Observer<C1I11> a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "PadMainPageComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        View view;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (IPadCommonServiceDelegate.INSTANCE.LJJIJIIJIL()) {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                Fragment fragment = getFragment();
                if (fragment != null) {
                    view = fragment.getView();
                } else {
                    view = null;
                }
                InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.19h1
                    public AvailableWindowSize LIZ;

                    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
                    @Override // X.InterfaceC1297170jke
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onChange(X.C1I11 r3) {
                        /*
                            r2 = this;
                            java.lang.String r0 = "windowSizeUpdate"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            com.bytedance.dux.window.bean.AvailableWindowSize r0 = r2.LIZ
                            if (r0 == 0) goto L1f
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            float r1 = r0.getWidth()
                            com.bytedance.dux.window.bean.AvailableWindowSize r0 = r3.LIZIZ
                            float r0 = r0.getWidth()
                            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                            if (r0 != 0) goto L1f
                        L1a:
                            com.bytedance.dux.window.bean.AvailableWindowSize r0 = r3.LIZIZ
                            r2.LIZ = r0
                            return
                        L1f:
                            X.1E7Q r1 = X.C1E7Q.LIZIZ
                            android.content.res.Configuration r0 = new android.content.res.Configuration
                            r0.<init>()
                            r1.onConfigurationChanged(r0)
                            goto L1a
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C21647619h1.onChange(X.1I11):void");
                    }
                };
                duxWindowAdaptManager.getClass();
                this.a = DuxWindowAdaptManager.LIZLLL(view, 3, true, interfaceC1297170jke);
                return;
            }
            return;
        }
        if (i == 102) {
            DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
            Observer<C1I11> observer = this.a;
            duxWindowAdaptManager2.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
        }
    }
}
