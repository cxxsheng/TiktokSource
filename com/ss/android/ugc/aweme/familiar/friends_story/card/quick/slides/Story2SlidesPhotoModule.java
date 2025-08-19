package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides;

import X.C1671870tV0;
import X.C933003e1;
import X.C986503me;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentResizePresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.sticker.Story2FeedStickerPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2PlayerPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2SlidesPhotoModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2SlidesPhotoModule";
    }

    public Story2SlidesPhotoModule() {
        super(R.id.y83);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        List<QUIModule> listSubModules = super.subModules();
        if (listSubModules != null) {
            arrayList.addAll(listSubModules);
        }
        C933003e1.LIZIZ.addModulesForSlidesPhoto(arrayList);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new Story2SlidesPlayerPresenter());
        qGroupPresenter2.add(new Story2FeedStickerPresenter());
        qGroupPresenter2.add(new Story2ContentResizePresenter() { // from class: X.03ms
            @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentResizePresenter
            public final float X() {
                List<ImageUrlStruct> list;
                Aweme aweme = this.j;
                if (aweme != null) {
                    list = aweme.images;
                } else {
                    list = null;
                }
                float f = 0.0f;
                for (Object obj : C0G0D.LIZIZ(list)) {
                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                    ImageUrlStruct imageUrlStruct = (ImageUrlStruct) obj;
                    float f2 = (imageUrlStruct.height * 1.0f) / imageUrlStruct.width;
                    if (f2 > f) {
                        f = f2;
                    }
                }
                return f;
            }
        });
        qGroupPresenter2.add(new Story2PlayerPresenter());
        qGroupPresenter2.add(new C986503me());
        qGroupPresenter2.add(new Story2SlidesMobPresenter());
        qGroupPresenter2.add(new C1671870tV0());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10eb, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
