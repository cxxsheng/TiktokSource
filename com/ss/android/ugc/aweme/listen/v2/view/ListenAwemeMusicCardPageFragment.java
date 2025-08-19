package com.ss.android.ugc.aweme.listen.v2.view;

import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;

/* loaded from: classes36.dex */
public final class ListenAwemeMusicCardPageFragment extends ListenAwemePageFragment {
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 182));

    @Override // com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/listen/v2/view/ListenAwemeMusicCardPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ListenAwemeMusicCardPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment
    public final QUIModule uV() {
        return (QUIModule) this.j.getValue();
    }
}
