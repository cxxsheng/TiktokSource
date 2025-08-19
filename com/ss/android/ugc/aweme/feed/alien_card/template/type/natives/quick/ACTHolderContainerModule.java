package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick;

import X.C1226190huA;
import X.C1675280taV;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ACTHolderContainerModule extends QUIModule {
    public final ViewGroup a;
    public final C1675280taV b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ACTHolderContainerModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedKtAsyncPresenter() { // from class: X.0hV7
            public boolean q;

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                boolean z;
                FeedEventCardInfo feedEventCardInfo;
                FeedCardTemplateInfo feedCardTemplateInfo;
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (feedEventCardInfo = awemeLJJIJLIJ.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null) {
                    z = feedCardTemplateInfo.isGray;
                } else {
                    z = false;
                }
                if (z != this.q) {
                    if (z) {
                        Paint paint = new Paint();
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(0.0f);
                        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        getView().setLayerType(2, paint);
                        this.q = true;
                        return;
                    }
                    getView().setLayerType(0, null);
                    this.q = false;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new ACTContentModule(this.b), new ACTInteractionModule(this.b), new ACTBottomTipsModule(this.b), new ACTTitleModule(this.b), new ACTGradientLayerModule(this.a, this.b), new ACTCustomAboveTitleModule(this.b), new ACTCustomAboveInteractionModule(this.b)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ACTHolderContainerModule(ViewGroup holderView, C1675280taV actUIManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        Intrinsics.checkNotNullParameter(actUIManager, "actUIManager");
        this.a = holderView;
        this.b = actUIManager;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        C1226190huA c1226190huA = this.b.LIZJ;
        if (c1226190huA != null && (mutableLiveData = c1226190huA.a) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PRE_CREATE: 获取预创建 native 模版 view: ");
            sb.append(false);
            mutableLiveData.setValue(StringBuilderCache.release(sb));
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d07d1, this.a);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
