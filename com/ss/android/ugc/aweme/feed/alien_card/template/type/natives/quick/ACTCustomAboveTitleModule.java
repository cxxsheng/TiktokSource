package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick;

import X.C1675200taN;
import X.C1675280taV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ACTCustomAboveTitleModule extends QUIModule {
    public final int a;
    public final C1675280taV b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ACTCustomAboveTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        HashSet<AbsAlienCardTemplateHolderFactory> hashSet = C1675200taN.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        Iterator<AbsAlienCardTemplateHolderFactory> it = hashSet.iterator();
        while (it.hasNext()) {
            AbsAlienCardTemplateHolderFactory next = it.next();
            AbsACTCustomContentModule absACTCustomContentModuleLJIIIIZZ = next.LJIIIIZZ();
            if (absACTCustomContentModuleLJIIIIZZ != null) {
                absACTCustomContentModuleLJIIIIZZ.b = next;
                absACTCustomContentModuleLJIIIIZZ.a = this.b;
            } else {
                absACTCustomContentModuleLJIIIIZZ = null;
            }
            arrayList.add(absACTCustomContentModuleLJIIIIZZ);
        }
        return CollectionsKt___CollectionsKt.filterNotNull(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (this.b.LIZIZ == null) {
            return 8;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ACTCustomAboveTitleModule(C1675280taV actUIManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(actUIManager, "actUIManager");
        this.a = R.id.ai8;
        this.b = actUIManager;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.a)) == null) {
            return new FrameLayout(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
