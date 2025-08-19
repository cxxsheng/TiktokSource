package com.ss.android.ugc.aweme.o.oseekbar.uimodule;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class OSeekbarContainerUIModule extends BaseOSeekbarUIModule {
    public final List<QUIModule> c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OSeekbarContainerUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final int LJIIZILJ() {
        Integer num = this.a.b;
        if (num != null) {
            return num.intValue();
        }
        return R.layout.__res_0x7f0d276b;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final QIPresenter LJIJ() {
        return (QGroupPresenter) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJIIZILJ(), viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSeekbarContainerUIModule(int i, OSeekbarConfig config, List<? extends QUIModule> list, List<? extends QIPresenter> list2) {
        super(i, null, config);
        Intrinsics.checkNotNullParameter(config, "config");
        ArrayList arrayList = new ArrayList();
        if (this.a.f) {
            arrayList.add(new OSeekbarUIModule(R.id.sre, null, config));
        }
        if (this.a.g) {
            arrayList.add(new TimeDescUIModule(config));
        }
        if (this.a.h) {
            arrayList.add(new ChapterUIModule(config));
        }
        if (this.a.i) {
            arrayList.add(new FramePreviewUIModule(config));
        }
        if (this.a.f11465m) {
            ILongVideoPlusService.LIZ.getClass();
            QUIModule qUIModuleLJJIIZ = ILongVideoPlusService.Companion.LIZ().LJJIIZ(null, config);
            if (qUIModuleLJJIIZ != null) {
                arrayList.add(qUIModuleLJJIIZ);
            }
        }
        if (this.a.n) {
            arrayList.add(new SeekBarDragBgUIModule(config));
        }
        if (list != null) {
            Iterator<? extends QUIModule> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        this.c = arrayList;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(config, (OSeekbarConfig) list2, (List<? extends QIPresenter>) 48));
    }
}
