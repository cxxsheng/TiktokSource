package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C1664390tIw;
import X.C1665990tLW;
import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MusicCardBgCoverModule extends FeedBasicModeModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicCardBgCoverModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new MusicCardBgCoverPresenter();
    }

    public MusicCardBgCoverModule(int i) {
        super(R.id.rqd);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        smartImageView.setId(R.id.epo);
        SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.feed.plato.business.music.card.MusicCardBgCoverModule.onCreateView()");
        smartImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        smartImageView.setAlpha(0.32f);
        C1665990tLW.LIZ(smartImageView, R.drawable.__res_0x7f081464, new C1664390tIw());
        if (Build.VERSION.SDK_INT >= 31) {
            smartImageView.setRenderEffect(RenderEffect.createBlurEffect(80.0f, 80.0f, Shader.TileMode.DECAL));
        }
        return smartImageView;
    }
}
