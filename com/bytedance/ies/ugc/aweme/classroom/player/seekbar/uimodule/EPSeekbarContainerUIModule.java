package com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule;

import X.C843070WvW;
import X.C843170Wvg;
import X.C843180Wvh;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EPSeekbarContainerUIModule extends EPBaseSeekbarUIModule {
    public final List<QUIModule> c;
    public final C843170Wvg d;

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule.EPBaseSeekbarUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d06b8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "EPSeekbarContainerUIModule";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule.EPBaseSeekbarUIModule
    public final QIPresenter LJIJ() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.c;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule.EPBaseSeekbarUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06b8, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Wvg, com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter] */
    public EPSeekbarContainerUIModule(int i, C843180Wvh config, List<? extends QUIModule> list, List<? extends QIPresenter> list2) {
        super(i, null, config);
        Intrinsics.checkNotNullParameter(config, "config");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new EPSeekbarUIModule(config));
        arrayList.add(new SeekBarTimeDescUIModule(config));
        arrayList.add(new SeekBarFramePreviewUIModule(config));
        if (list != null) {
            Iterator<? extends QUIModule> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        this.c = arrayList;
        ?? r2 = new QGroupPresenter() { // from class: X.0Wvg
        };
        r2.add(new C843070WvW());
        if (list2 != null) {
            Iterator<? extends QIPresenter> it2 = list2.iterator();
            while (it2.hasNext()) {
                r2.add(it2.next());
            }
        }
        this.d = r2;
    }
}
