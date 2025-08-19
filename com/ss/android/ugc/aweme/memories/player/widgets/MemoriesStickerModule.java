package com.ss.android.ugc.aweme.memories.player.widgets;

import X.C1388060m7F;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesStickerModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MemoriesStickerModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1388060m7F();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesStickerModule(View rootView) {
        super(R.id.e06);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.init(context);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        StickerContainer stickerContainer = new StickerContainer(context, null, 6, 0);
        stickerContainer.setId(R.id.ro7);
        SceneContextHookUtil.setViewInvokePoint(stickerContainer, "com.ss.android.ugc.aweme.memories.player.widgets.MemoriesStickerModule.onCreateView()");
        return stickerContainer;
    }
}
