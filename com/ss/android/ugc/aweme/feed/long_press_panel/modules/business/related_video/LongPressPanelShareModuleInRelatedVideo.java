package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.related_video;

import X.C1090680eNb;
import X.C2253641D2p;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelShareModuleInRelatedVideo extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelShareModuleInRelatedVideo";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        Object next;
        Class<?> cls;
        ArrayList arrayList = new ArrayList();
        ServiceManager.get();
        int i = 0;
        Set setCom_ss_android_ugc_aweme_feed_long_press_panel_modules_extension_LPPModuleExtension = MonsterSingleTon.com_ss_android_ugc_aweme_feed_long_press_panel_modules_extension_LPPModuleExtension(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_long_press_panel_modules_extension_LPPModuleExtension, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_long_press_panel_modules_extension_LPPModuleExtension.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((LPPModuleExtension) next).type() == 75) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LPPModuleExtension lPPModuleExtension = (LPPModuleExtension) next;
        if (lPPModuleExtension != null) {
            LongPressPanelAbsModule longPressPanelAbsModuleLIZ = lPPModuleExtension.LIZ(LJIL());
            if (lPPModuleExtension.LIZIZ(LJIL()) && !C2253641D2p.LIZIZ.LJJIIJZLJL()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Class<?> cls2 = it2.next().getClass();
                    if (longPressPanelAbsModuleLIZ != null) {
                        cls = longPressPanelAbsModuleLIZ.getClass();
                    } else {
                        cls = null;
                    }
                    if (Intrinsics.areEqual(cls2, cls)) {
                        if (i == -1) {
                            break;
                        }
                    } else {
                        i++;
                    }
                }
                if (longPressPanelAbsModuleLIZ != null) {
                    arrayList.add(longPressPanelAbsModuleLIZ);
                }
            }
        }
        List<QUIModule> listLJ = RelatedVideoServiceImpl.LIZ().LJ();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
        for (QUIModule qUIModule : listLJ) {
            Intrinsics.checkNotNull(qUIModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule");
            arrayList2.add(qUIModule);
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            LongPressPanelAbsModule longPressPanelAbsModule = (LongPressPanelAbsModule) it3.next();
            if (Intrinsics.areEqual(longPressPanelAbsModule.LJJIFFI(), "RelatedShareMoreModule")) {
                arrayList.add(longPressPanelAbsModule);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelShareModuleInRelatedVideo(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_SHARE;
    }
}
