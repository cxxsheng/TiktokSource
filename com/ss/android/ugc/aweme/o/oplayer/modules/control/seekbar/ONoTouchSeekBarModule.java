package com.ss.android.ugc.aweme.o.oplayer.modules.control.seekbar;

import X.C0Y57;
import X.C2293008rt;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ONoTouchSeekBarModule extends QUIModule {
    public final C2293008rt a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ONoTouchSeekBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C0Y57(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ONoTouchSeekBarModule(C2293008rt config) {
        super(config.LIZIZ, config.LIZJ);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppCompatSeekBar appCompatSeekBar = new AppCompatSeekBar(context);
        appCompatSeekBar.setId(R.id.sm1);
        SceneContextHookUtil.setViewInvokePoint(appCompatSeekBar, "com.ss.android.ugc.aweme.o.oplayer.modules.control.seekbar.ONoTouchSeekBarModule.onCreateView()");
        appCompatSeekBar.setPadding(0, 0, 0, 0);
        appCompatSeekBar.setMax(100);
        return appCompatSeekBar;
    }
}
