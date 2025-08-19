package com.ss.android.ugc.aweme.memories.player.widgets;

import X.C1387360m67;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesRootModule extends QUIModule {
    public final View a;
    public final C1387360m67 b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MemoriesRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MemoriesStickerModule(this.a));
        arrayList.add(new MemoriesVideoLoadingModule(this.a, this.b));
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesRootModule(View rootView, C1387360m67 config) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = rootView;
        this.b = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        frameLayout.setId(R.id.e06);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.memories.player.widgets.MemoriesRootModule.onCreateView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
        View view = this.a;
        if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
            viewGroup2.addView(frameLayout);
        }
        return this.a;
    }
}
