package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module;

import X.C1167820gO1;
import X.C861700XkT;
import X.C863560XnT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.ScrollStatePresenter;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchPhotoAlbumModule;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayerPresenter;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoMobPresenter;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoPlayMobPresenter;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.presenter.SearchVideoJxTagMobPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerMaskPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerPressTapPresenter;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AutoPlayConfig;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnDynamicAddViewExp;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerCardMaskModule extends SearchBaseUIModule {
    public final C863560XnT i;
    public final List<QUIModule> j;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StaggerCardMaskModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIFFI() {
        /*
            r5 = this;
            X.0XnT r1 = r5.i
            r4 = 0
            if (r1 == 0) goto L1e
            boolean r0 = r1.LIZIZ
            r3 = 1
            if (r0 != r3) goto L1e
        La:
            r2 = 0
            if (r1 == 0) goto L1c
            java.lang.String r1 = r1.LIZ
        Lf:
            java.lang.String r0 = "general_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L20
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist.LIZ(r3)
            return r0
        L1c:
            r1 = r2
            goto Lf
        L1e:
            r3 = 0
            goto La
        L20:
            X.0XnT r0 = r5.i
            if (r0 == 0) goto L26
            java.lang.String r2 = r0.LIZ
        L26:
            java.lang.String r0 = "video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L33
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.VideoSearchColumnAutoPlayCardWhitelist.LIZ()
            return r0
        L33:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardMaskModule.LJJIFFI():boolean");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new StaggerMaskPresenter());
        qGroupPresenter.add(new StaggerPressTapPresenter(this.i));
        if (LJJIFFI()) {
            ScrollStatePresenter scrollStatePresenter = new ScrollStatePresenter();
            LJJ(scrollStatePresenter);
            qGroupPresenter.add(scrollStatePresenter);
            qGroupPresenter.add(new SearchBasePresenter() { // from class: X.0XlZ
                @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
                public final void Y(SearchCardParams model) {
                    ConcurrentHashMap<String, Long> concurrentHashMap;
                    ConcurrentHashMap<String, Long> concurrentHashMap2;
                    ConcurrentHashMap<String, Long> concurrentHashMap3;
                    Intrinsics.checkNotNullParameter(model, "model");
                    C863720Xnj c863720Xnj = model.V;
                    String str = c863720Xnj.LIZJ;
                    ScrollStateObserver scrollStateObserver = model.I;
                    if (scrollStateObserver != null) {
                        scrollStateObserver.i = false;
                    }
                    AutoPlayConfig autoPlayConfigLIZ = c863720Xnj.LIZ();
                    if (autoPlayConfigLIZ != null && autoPlayConfigLIZ.needPartPlay()) {
                        C862390Xla c862390XlaV = V();
                        if (c862390XlaV != null && (concurrentHashMap3 = c862390XlaV.d) != null) {
                            concurrentHashMap3.put(str, 0L);
                        }
                        C862390Xla c862390XlaV2 = V();
                        if (c862390XlaV2 != null && (concurrentHashMap2 = c862390XlaV2.e) != null) {
                            concurrentHashMap2.put(str, Long.valueOf(autoPlayConfigLIZ.getHighlightDuration() * 1000));
                        }
                        C862390Xla c862390XlaV3 = V();
                        if (c862390XlaV3 != null && (concurrentHashMap = c862390XlaV3.f) != null) {
                            concurrentHashMap.put(str, 0L);
                        }
                        model.E = true;
                        ScrollStateObserver scrollStateObserver2 = model.I;
                        if (scrollStateObserver2 != null) {
                            scrollStateObserver2.i = true;
                        }
                    }
                }
            });
            QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
            SearchVideoPlayerPresenter searchVideoPlayerPresenter = new SearchVideoPlayerPresenter();
            LJJ(searchVideoPlayerPresenter);
            qGroupPresenter2.add(searchVideoPlayerPresenter);
            qGroupPresenter2.add(new SearchVideoMobPresenter());
            qGroupPresenter2.add(new SearchVideoPlayMobPresenter());
            qGroupPresenter2.add(new C861700XkT());
            qGroupPresenter.add(qGroupPresenter2);
        }
        if (JXBrandExposeServiceImpl.LJ().isEnable()) {
            qGroupPresenter.add(new SearchVideoJxTagMobPresenter());
        }
        return qGroupPresenter;
    }

    public StaggerCardMaskModule(C863560XnT c863560XnT) {
        super(null, R.id.c4g, null, null, 13);
        this.i = c863560XnT;
        ArrayList arrayList = new ArrayList();
        if (LJJIFFI() && c863560XnT != null && c863560XnT.LIZIZ) {
            arrayList.add(new SearchPhotoAlbumModule());
        }
        this.j = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewStub viewStub;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30b3);
        if (LJJIFFI()) {
            ViewStub viewStub2 = null;
            if (viewLJIIZILJ != null) {
                viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIZILJ, R.id._0fh_res_0x7f0aac41);
            } else {
                viewStub = null;
            }
            if ((viewStub instanceof ViewStub) && (viewStub2 = viewStub) != null) {
                viewStub2.setLayoutInflater(new C1167820gO1(context));
                if (SearchColumnDynamicAddViewExp.LIZ()) {
                    i = R.layout.__res_0x7f0d30b5;
                } else {
                    i = R.layout.__res_0x7f0d30b6;
                }
                viewStub2.setLayoutResource(i);
            }
            viewLJIIZILJ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0603d9));
            if (viewStub2 != null) {
                viewStub2.inflate();
            }
        }
        return viewLJIIZILJ;
    }
}
