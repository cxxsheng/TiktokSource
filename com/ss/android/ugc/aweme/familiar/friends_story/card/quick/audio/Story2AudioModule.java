package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.audio;

import X.C1671870tV0;
import X.C986503me;
import X.C988003mt;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.audio.wave.AudioWaveService;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2FeedLongPressModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2FeedPostTagModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.sticker.Story2FeedStickerPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2PlayerPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2VideoPlayMobPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.widget.Story2VideoWidgetModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2AudioModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2AudioModule";
    }

    public Story2AudioModule() {
        super(R.id.y83);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new Story2PlayerPresenter());
        qGroupPresenter2.add(new C986503me());
        qGroupPresenter2.add(new Story2FeedStickerPresenter());
        qGroupPresenter2.add(new C988003mt());
        qGroupPresenter2.add(new Story2VideoPlayMobPresenter());
        qGroupPresenter2.add(new C1671870tV0());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        List<QUIModule> listSubModules = super.subModules();
        if (listSubModules != null) {
            arrayList.addAll(listSubModules);
        }
        arrayList.add(new Story2FeedLongPressModule());
        arrayList.add(new Story2FeedPostTagModule());
        arrayList.add(new Story2VideoWidgetModule());
        QUIModule qUIModuleLIZ = AudioWaveService.INSTANCE.LIZ();
        if (qUIModuleLIZ != null) {
            arrayList.add(qUIModuleLIZ);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10dd, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
