package com.bytedance.ies.ugc.aweme.photos.feed.uimodule;

import X.C19452010wl;
import X.C21629519e6;
import X.C8244033v;
import X.C8339037m;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.ui.IPhotoLeftGenericRootUIModuleExtension;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PhotoLeftGenericRootModule extends QUIModule {
    public final Set<IPhotoLeftGenericRootUIModuleExtension> a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotoLeftGenericRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public PhotoLeftGenericRootModule() {
        super(R.id.tbr);
        ServiceManager.get();
        this.a = MonsterSingleTon.com_bytedance_ies_ugc_aweme_photos_ui_IPhotoLeftGenericRootUIModuleExtension(true);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PhotoLeftGenericDescModule());
        Iterator<IPhotoLeftGenericRootUIModuleExtension> it = this.a.iterator();
        while (it.hasNext()) {
            List<QUIModule> listLIZ = it.next().LIZ();
            if (!listLIZ.isEmpty()) {
                arrayList.addAll(listLIZ);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        super.visibility(qModel);
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (C21629519e6.LJJJJ(videoItemParams.getAweme())) {
                return 0;
            }
            if (C8244033v.LIZ() && !C19452010wl.LIZIZ.LIZLLL().LJ()) {
                C8339037m.LIZ(videoItemParams);
                return 8;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d353d, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
