package com.ss.android.ugc.aweme.listen.v2.view;

import X.C0YTX;
import X.C23674099h;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;

/* loaded from: classes36.dex */
public final class ListenAwemeCompilationPageFragment extends ListenAwemePageFragment {
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 177));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 178));

    @Override // com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/listen/v2/view/ListenAwemeCompilationPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ListenAwemeCompilationPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment
    public final QUIModule uV() {
        return (QUIModule) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment
    public final VideoSurfaceHolder vV() {
        Function0<? extends VideoSurfaceHolder> function0;
        if (!isAdded() || (function0 = ((C0YTX) this.j.getValue()).c) == null) {
            return null;
        }
        return function0.invoke();
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (KeepBgPlayServiceImpl.LJFF().LIZIZ()) {
            boolean zLIZJ = KeepBgPlayServiceImpl.LJFF().LIZJ();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ((C23674099h) new ViewModelProvider(activity).get(C23674099h.class)).b.setValue(Boolean.valueOf(zLIZJ));
            }
        }
    }
}
