package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick;

import X.C1675280taV;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class AbsACTCustomContentModule extends QUIModule {
    public C1675280taV a;
    public AbsAlienCardTemplateHolderFactory b;

    public AbsACTCustomContentModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory;
        C1675280taV c1675280taV = this.a;
        AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory2 = null;
        if (c1675280taV != null) {
            absAlienCardTemplateHolderFactory = c1675280taV.LIZIZ;
        } else {
            absAlienCardTemplateHolderFactory = null;
        }
        if (absAlienCardTemplateHolderFactory == null) {
            return 8;
        }
        if (c1675280taV != null) {
            absAlienCardTemplateHolderFactory2 = c1675280taV.LIZIZ;
        }
        if (!Intrinsics.areEqual(absAlienCardTemplateHolderFactory2, this.b)) {
            return 8;
        }
        return 0;
    }
}
