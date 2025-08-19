package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras;

import X.C1071500dsf;
import X.C1071570dsm;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosDetailWidgetStyleAB;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosExtrasExtension;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor.AnchorListUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption.CaptionUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.creation.CreationBarUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.creation.LargeScreenCreationBarUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.progress.IndicatorUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.space.ExtrasSpaceUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.time.TimeInfoUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.widget.WidgetBarUIModule;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.slides.ab.AWEPadAlbumDetailAdapt2;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotosExtrasUIModule extends QUIModule {
    public final /* synthetic */ C1071500dsf a;
    public final C1071570dsm b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotosExtrasUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        if (!PhotosService.LIZIZ.LJJJI() || AWEPadAlbumDetailAdapt2.LIZ()) {
            arrayList.add(new CreationBarUIModule());
        }
        if (CreateImageAlbumNoteFeedExperiment.getEnable()) {
            arrayList.add(new IndicatorUIModule());
        }
        arrayList.add(new CaptionUIModule());
        arrayList.add(new AnchorListUIModule(this.b));
        if (AWEPadAlbumDetailAdapt2.LIZ()) {
            arrayList.add(new LargeScreenCreationBarUIModule());
        }
        arrayList.add(new TimeInfoUIModule());
        if (PhotosDetailWidgetStyleAB.LIZIZ) {
            arrayList.add(new WidgetBarUIModule());
        }
        Set set = (Set) this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(set, "<get-extensions>(...)");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            List<QUIModule> listLIZ = ((IFlowPhotosExtrasExtension) it.next()).LIZ(this.b);
            if (listLIZ != null) {
                arrayList.addAll(listLIZ);
            }
        }
        arrayList.add(new ExtrasSpaceUIModule());
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, this.a.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotosExtrasUIModule(C1071570dsm cardConfig) {
        super(R.id.ta9);
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        this.a = new C1071500dsf();
        this.b = cardConfig;
        this.c = CommonUtilsKt.LJJIIZ(AFLambdaS297S0000000_1.get$arr$(53));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(R.id.ta__res_0x7f0a7f4e);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.PhotosExtrasUIModule.onCreateView()");
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }
}
