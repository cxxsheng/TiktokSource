package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.preview_card;

import X.C1090580eNR;
import X.C1090590eNS;
import X.C1090680eNb;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPlaybackRateOrder;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelModuleConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不应该出现预览卡这个通用概念，每个场景都需要细分")
/* loaded from: classes18.dex */
public final class LPPPreviewFeedbackControlModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPPreviewFeedbackControlModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:225:0x05c3, code lost:
    
        r3.add(r5, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0a0c, code lost:
    
        r8.add(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0a60, code lost:
    
        r9 = r8.iterator();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0a69, code lost:
    
        if (r9.hasNext() == false) goto L517;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0a81, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9.next().getClass().getName(), com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedShareModule.class.getName()) == false) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0a83, code lost:
    
        if (r2 == (-1)) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0a85, code lost:
    
        if (r2 == (-1)) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x0a87, code lost:
    
        r8.add(r2 + 1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x0a8e, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0a91, code lost:
    
        r8.add(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x0a9e, code lost:
    
        r8.add(r9, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0ab3, code lost:
    
        r8.add(r9, r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:311:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0832  */
    /* JADX WARN: Type inference failed for: r0v97, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule> LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 2798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.preview_card.LPPPreviewFeedbackControlModule.LJJIJLIJ():java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty() && ((aweme = params.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isSimilarAdShowing())) {
            return 0;
        }
        return 8;
    }

    public final void LJJIZ(List<LongPressPanelAbsModule> list) {
        int i;
        if (LJIL().LJIIIIZZ() && Intrinsics.areEqual(LJIL().i, "search_result_all_cover")) {
            ArrayList arrayList = (ArrayList) list;
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (true) {
                i = -1;
                if (it.hasNext()) {
                    if (it.next() instanceof LPPControlSpeedModule) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() >= 0 && 1 != 0) {
                int iIntValue = numValueOf.intValue();
                QUIModule lPPSearchVideoModule = SearchEntranceService.INSTANCE.getLPPSearchVideoModule();
                Intrinsics.checkNotNull(lPPSearchVideoModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule");
                LongPressPanelAbsModule longPressPanelAbsModule = (LongPressPanelAbsModule) lPPSearchVideoModule;
                Iterator it2 = arrayList.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((LongPressPanelAbsModule) it2.next()).LJJ(), longPressPanelAbsModule.LJJ())) {
                        i = i3;
                        break;
                    }
                    i3++;
                }
                Integer numValueOf2 = Integer.valueOf(i);
                if (numValueOf2.intValue() >= 0) {
                    int iIntValue2 = numValueOf2.intValue();
                    Lazy lazy = SearchLongPressPlaybackRateOrder.LIZ;
                    if (((Number) lazy.getValue()).intValue() == 1) {
                        arrayList.add(iIntValue2, arrayList.remove(iIntValue));
                    } else {
                        if (((Number) lazy.getValue()).intValue() != 2) {
                            return;
                        }
                        arrayList.add(iIntValue2 + 1, arrayList.remove(iIntValue));
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LPPPreviewFeedbackControlModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_FEEDBACK_CONTROL;
    }

    public static final void LJJIL(List<LongPressPanelAbsModule> list, int i, LongPressPanelAbsModule longPressPanelAbsModule, String str) {
        List<String> listLIZIZ;
        C1090590eNS c1090590eNSLIZ = LongPressPanelModuleConfig.LIZ();
        if (c1090590eNSLIZ != null && (listLIZIZ = c1090590eNSLIZ.LIZIZ()) != null) {
            for (int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) listLIZIZ, str); -1 < iIndexOf; iIndexOf--) {
                Intrinsics.checkNotNull(listLIZIZ);
                String str2 = listLIZIZ.get(iIndexOf);
                ArrayList arrayList = (ArrayList) list;
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(C1090580eNR.LIZIZ(((LongPressPanelAbsModule) it.next()).LJJ()), str2)) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i2);
                if (numValueOf.intValue() != -1) {
                    arrayList.add(numValueOf.intValue() + 1, longPressPanelAbsModule);
                    return;
                }
            }
        }
        ((ArrayList) list).add(i, longPressPanelAbsModule);
    }
}
