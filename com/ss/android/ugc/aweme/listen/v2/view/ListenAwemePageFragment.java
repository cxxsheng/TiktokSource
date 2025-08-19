package com.ss.android.ugc.aweme.listen.v2.view;

import X.C20140813kZ;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public class ListenAwemePageFragment extends Fragment implements SceneInterface {
    public C20140813kZ c;
    public final QUIManager d = new QUIManager();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 445));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 446));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 444));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 183));

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/listen/v2/view/ListenAwemePageFragment";
    }

    public String getSceneSimpleName() {
        return "ListenAwemePageFragment";
    }

    public QUIModule uV() {
        return (QUIModule) this.h.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.d.unbind(uV().getClass());
    }

    public VideoSurfaceHolder vV() {
        Object tag;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5r)) != null) {
            tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.oy__res_0x7f0a63c3);
        } else {
            tag = null;
        }
        if (!(tag instanceof VideoSurfaceHolder)) {
            return null;
        }
        return (VideoSurfaceHolder) tag;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r5 = this;
            super.onResume()
            kotlin.Lazy r0 = r5.g
            java.lang.Object r0 = r0.getValue()
            X.0lGY r0 = (X.C1355390lGY) r0
            r4 = 0
            if (r0 == 0) goto L1e
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.a
            if (r0 == 0) goto L1e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L48
        L1e:
            kotlin.Lazy r0 = r5.e
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM r0 = (com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM) r0
            r2 = 0
            if (r0 == 0) goto Ld2
            X.13kZ r1 = r0.Yk1()
        L2d:
            X.13kZ r0 = r5.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L77
            kotlin.Lazy r0 = r5.g
            java.lang.Object r0 = r0.getValue()
            X.0lGY r0 = (X.C1355390lGY) r0
            if (r0 == 0) goto L48
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.a
            if (r1 == 0) goto L48
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L48:
            com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService r0 = com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl.LJFF()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService r0 = com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl.LJFF()
            boolean r2 = r0.LIZJ()
            androidx.fragment.app.FragmentActivity r0 = r5.getActivity()
            if (r0 == 0) goto L76
            androidx.lifecycle.ViewModelProvider r1 = new androidx.lifecycle.ViewModelProvider
            r1.<init>(r0)
            java.lang.Class<X.099h> r0 = X.C23674099h.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.099h r0 = (X.C23674099h) r0
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.setValue(r0)
        L76:
            return
        L77:
            kotlin.Lazy r0 = r5.e
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM r0 = (com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM) r0
            if (r0 == 0) goto La1
            X.13tO r0 = r0.c
            if (r0 == 0) goto La1
            java.util.List r1 = r0.nl1()
            if (r1 == 0) goto La1
            kotlin.Lazy r0 = r5.e
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM r0 = (com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM) r0
            if (r0 == 0) goto L99
            X.13kZ r2 = r0.Yk1()
        L99:
            boolean r1 = kotlin.collections.CollectionsKt.contains(r1, r2)
            r0 = 1
            if (r1 != r0) goto La1
            goto L48
        La1:
            X.13kZ r3 = r5.c
            if (r3 == 0) goto Lbd
            kotlin.Lazy r0 = r5.f
            java.lang.Object r0 = r0.getValue()
            X.0mR9 r0 = (X.C1400400mR9) r0
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer r2 = r0.a
            if (r2 == 0) goto Lbd
            X.13kK r1 = new X.13kK
            com.ss.android.ugc.aweme.listen.v2.util.PlayMethod r0 = com.ss.android.ugc.aweme.listen.v2.util.PlayMethod.AUTO
            r1.<init>(r3, r0, r4)
            r2.LJJIFFI(r1)
        Lbd:
            kotlin.Lazy r0 = r5.g
            java.lang.Object r0 = r0.getValue()
            X.0lGY r0 = (X.C1355390lGY) r0
            if (r0 == 0) goto L48
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.a
            if (r1 == 0) goto L48
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            goto L48
        Ld2:
            r1 = r2
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment.onResume():void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d.bind(uV().getClass(), this.c);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.d;
        QUIModule qUIModuleUV = uV();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        qUIManager.init(qUIModuleUV, activity, this);
        return this.d.rootView();
    }
}
