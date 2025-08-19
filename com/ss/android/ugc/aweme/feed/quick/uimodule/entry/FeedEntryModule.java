package com.ss.android.ugc.aweme.feed.quick.uimodule.entry;

import X.C1653230t0w;
import X.C1653810t1s;
import X.C1655100t3x;
import X.C1666730tMi;
import X.C819040Vxr;
import X.InterfaceC1652780t0D;
import X.InterfaceC1666740tMj;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DisplayStatus;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomVideoGroupModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionGroupModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.SlidePhase;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class FeedEntryModule extends FeedPriorityModule implements InterfaceC1666740tMj {
    public C1666730tMi a;

    public List<String> LJIJJLI(QModel qModel) {
        return null;
    }

    public abstract int LJJ(QModel qModel);

    public String LJJII() {
        return "";
    }

    public String LJJIII(QModel qModel) {
        return null;
    }

    public QUIModuleBusinessScene LJIJ() {
        return QUIModuleBusinessScene.FEED;
    }

    public DisplayStatus LJIL() {
        return DisplayStatus.NOT_INIT;
    }

    public FeedEntryModule() {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public String groupId() {
        return LJ().name();
    }

    public FeedEntryModule(int i) {
        super(i);
    }

    public FeedEntryModule(Object obj) {
        super(-1);
    }

    public final void LJJIIJZLJL(QModel qModel) {
        VideoItemParams videoItemParams;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            C1653810t1s c1653810t1sLJIJJLI = videoItemParams.LJIJJLI();
            QEntry entry = LJ();
            int iPriority = priority();
            int i = LIZ(qModel).LIZ;
            String id = LJJII();
            DisplayStatus displayStatus = LJIL();
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                aweme.getDesc();
            }
            c1653810t1sLJIJJLI.getClass();
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(displayStatus, "displayStatus");
            if (entry != QEntry.COMBINE_BOTTOM_BAR_AND_ACTION_BUTTON) {
                C1653230t0w c1653230t0w = c1653810t1sLJIJJLI.LIZ;
                int i2 = c1653230t0w.LIZIZ;
                QEntry qEntry = c1653230t0w.LIZ;
                int i3 = c1653230t0w.LIZJ;
                if (i2 != iPriority) {
                    if (qEntry != null) {
                        if (i > i3) {
                            c1653810t1sLJIJJLI.LIZIZ(qEntry, i2);
                            c1653810t1sLJIJJLI.LIZ(qEntry, id);
                            C1653230t0w c1653230t0w2 = c1653810t1sLJIJJLI.LIZ;
                            c1653230t0w2.getClass();
                            c1653230t0w2.LIZ = entry;
                            c1653230t0w2.LIZIZ = iPriority;
                            c1653230t0w2.LIZJ = i;
                            return;
                        }
                        return;
                    }
                    C1653230t0w c1653230t0w3 = c1653810t1sLJIJJLI.LIZ;
                    c1653230t0w3.getClass();
                    c1653230t0w3.LIZ = entry;
                    c1653230t0w3.LIZIZ = iPriority;
                    c1653230t0w3.LIZJ = i;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r13) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    public static void LJIIZILJ(QUIModule uiModule, QModel qModel) {
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (uiModule instanceof FeedEntryModule)) {
            C1653810t1s c1653810t1sLJIJJLI = videoItemParams.LJIJJLI();
            FeedEntryModule feedEntryModule = (FeedEntryModule) uiModule;
            QEntry qEntryLJ = feedEntryModule.LJ();
            int iPriority = feedEntryModule.priority();
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                aweme.getDesc();
            }
            c1653810t1sLJIJJLI.LIZIZ(qEntryLJ, iPriority);
            videoItemParams.LJIJJLI().LIZ(feedEntryModule.LJ(), feedEntryModule.LJJII());
        }
    }

    public static FeedEntryModule LJJIFFI(QUIModule qUIModule, QModel qModel) {
        List<QUIModule> subModules = qUIModule.getSubModules();
        Object obj = null;
        if (subModules != null) {
            for (Object obj2 : subModules) {
                if (obj2 instanceof FeedEntryModule) {
                    FeedEntryModule feedEntryModule = (FeedEntryModule) obj2;
                    if (feedEntryModule.visibility(qModel) != 8 && (obj == null || feedEntryModule.LIZ(qModel).LIZ > ((FeedEntryModule) obj).LIZ(qModel).LIZ)) {
                        obj = obj2;
                    }
                }
            }
        }
        return (FeedEntryModule) obj;
    }

    public final void LJJIIJ(QModel qModel, boolean z) {
        VideoItemParams videoItemParams;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            C1653810t1s c1653810t1sLJIJJLI = videoItemParams.LJIJJLI();
            QEntry entry = LJ();
            int iPriority = priority();
            String id = LJJII();
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                aweme.getDesc();
            }
            c1653810t1sLJIJJLI.getClass();
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(id, "id");
            if (z) {
                c1653810t1sLJIJJLI.LIZIZ(entry, iPriority);
                c1653810t1sLJIJJLI.LIZ(entry, id);
            }
            C1653230t0w c1653230t0w = c1653810t1sLJIJJLI.LIZ;
            if (c1653230t0w.LIZIZ == iPriority) {
                c1653230t0w.LIZ = null;
                c1653230t0w.LIZIZ = Integer.MIN_VALUE;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        VideoItemParams videoItemParams;
        QUIAction qUIAction;
        List<String> listLJIJJLI;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        Long lValueOf = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aweme.getDesc();
        }
        C1666730tMi c1666730tMi = new C1666730tMi();
        this.a = c1666730tMi;
        c1666730tMi.LIZ = conflictModule;
        Iterator<QUIModule> it = conflictModule.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (it.hasNext()) {
                QUIModule next = it.next();
                if (next != null && next.visibility(qModel) == 0 && (next instanceof FeedEntryModule)) {
                    if (this.a != null) {
                        next.getClass();
                    }
                    FeedEntryModule feedEntryModule = (FeedEntryModule) next;
                    if (feedEntryModule.LIZ(qModel).LIZ < LIZ(qModel).LIZ) {
                        qUIAction = QUIAction.REPLACE;
                    } else if (feedEntryModule.LIZ(qModel).LIZ > LIZ(qModel).LIZ) {
                        qUIAction = QUIAction.HIDE;
                    } else {
                        C819040Vxr c819040VxrLIZ = feedEntryModule.LIZ(qModel);
                        C819040Vxr c819040Vxr = C819040Vxr.LIZIZ;
                        if (Intrinsics.areEqual(c819040VxrLIZ, c819040Vxr) && Intrinsics.areEqual(LIZ(qModel), c819040Vxr)) {
                            InterfaceC1652780t0D prefMonitor = getUiManager().getPrefMonitor();
                            if (prefMonitor != null && ((next instanceof FeedBottomActionGroupModule) || (next instanceof FeedBottomVideoGroupModule))) {
                                lValueOf = Long.valueOf(System.nanoTime());
                            }
                            FeedEntryModule feedEntryModuleLJJIFFI = LJJIFFI(next, qModel);
                            FeedEntryModule feedEntryModuleLJJIFFI2 = LJJIFFI(this, qModel);
                            if (feedEntryModuleLJJIFFI == null) {
                                qUIAction = QUIAction.REPLACE;
                            } else if (feedEntryModuleLJJIFFI2 == null) {
                                qUIAction = QUIAction.HIDE;
                            } else {
                                List<String> listLJIJJLI2 = feedEntryModuleLJJIFFI.LJIJJLI(qModel);
                                if (listLJIJJLI2 != null && CollectionsKt___CollectionsKt.contains(listLJIJJLI2, feedEntryModuleLJJIFFI2.LJJIII(qModel)) && (listLJIJJLI = feedEntryModuleLJJIFFI2.LJIJJLI(qModel)) != null && CollectionsKt___CollectionsKt.contains(listLJIJJLI, feedEntryModuleLJJIFFI.LJJIII(qModel))) {
                                    qUIAction = QUIAction.SHOW;
                                } else if (feedEntryModuleLJJIFFI.LIZ(qModel).LIZ < feedEntryModuleLJJIFFI2.LIZ(qModel).LIZ) {
                                    qUIAction = QUIAction.REPLACE;
                                } else if (feedEntryModuleLJJIFFI.LIZ(qModel).LIZ > feedEntryModuleLJJIFFI2.LIZ(qModel).LIZ) {
                                    qUIAction = QUIAction.HIDE;
                                } else {
                                    qUIAction = QUIAction.SHOW;
                                }
                            }
                            if (lValueOf != null && prefMonitor != null) {
                                ((C1655100t3x) prefMonitor).LIZ.LIZIZ(SlidePhase.CONFLICT, (System.nanoTime() - lValueOf.longValue()) / 1000);
                            }
                        } else {
                            qUIAction = QUIAction.SHOW;
                        }
                    }
                }
            } else {
                qUIAction = QUIAction.REPLACE;
                break;
            }
        }
        if (qUIAction != QUIAction.SHOW && qUIAction != QUIAction.REPLACE) {
            LJJIIJ(qModel, true);
            LJIIZILJ(this, qModel);
        } else {
            LJJIIJZLJL(qModel);
            Iterator<QUIModule> it2 = conflictModule.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                QUIModule next2 = it2.next();
                if (next2 instanceof FeedEntryModule) {
                    LJIIZILJ(next2, qModel);
                }
            }
        }
        if (this.a != null) {
            qUIAction.name();
        }
        C1666730tMi c1666730tMi2 = this.a;
        return qUIAction;
    }
}
