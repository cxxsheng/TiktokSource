package com.bytedance.android.ug.legacy.tile;

import X.C14LL;
import X.C1918710zv8;
import X.C1918850zvM;
import X.C19901812n7;
import android.app.StatusBarManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.tile.ITileService;
import com.bytedance.android.ug.legacy.api.tile.TileGuideType;
import com.bytedance.android.ug.legacy.tile.TileServiceImpl;
import com.bytedance.android.ug.legacy.tile.service.ScanObjectTileService;
import com.bytedance.android.ug.legacy.tile.service.ScanTileService;
import com.bytedance.android.ug.legacy.tile.service.SearchTileService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TileServiceImpl implements ITileService {
    public static volatile TileServiceImpl LIZJ;
    public final Keva LIZ;
    public boolean LIZIZ;

    public static TileServiceImpl LJIIJ() {
        if (LIZJ == null) {
            synchronized (TileServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new TileServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.android.ug.legacy.api.tile.ITileService
    public final void LIZLLL() {
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
    }

    @Override // com.bytedance.android.ug.legacy.api.tile.ITileService
    public final void LJI() {
        C14LL.LIZJ("publish");
    }

    @Override // com.bytedance.android.ug.legacy.api.tile.ITileService
    public final void LJIIIIZZ() {
        C14LL.LIZLLL("publish");
    }

    public TileServiceImpl() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_tile_service", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static ITileService LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITileService.class, false);
        if (serviceFromMap != null) {
            return (ITileService) serviceFromMap;
        }
        return LJIIJ();
    }

    @Override // com.bytedance.android.ug.legacy.api.tile.ITileService
    public final void LIZJ() {
        if (!this.LIZIZ && Build.VERSION.SDK_INT >= 33) {
            TileGuideExposeExperiment.LIZ.storeString("vid", (String) TileGuideExposeExperiment.LIZIZ.getValue());
            this.LIZIZ = true;
        }
    }

    @Override // com.bytedance.android.ug.legacy.api.tile.ITileService
    public final String LJII() {
        String str;
        C1918710zv8 c1918710zv8LIZ = C1918850zvM.LIZ();
        if (c1918710zv8LIZ == null || (str = c1918710zv8LIZ.LIZLLL) == null) {
            String str2 = C1918850zvM.LIZ.LIZLLL;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        return str;
    }

    @Override // com.bytedance.android.ug.legacy.api.tile.ITileService
    public final void LIZIZ() {
        Keva keva = TileGuideExposeExperiment.LIZ;
        Class cls = Integer.TYPE;
        String[] strArr = {"expose_tile_guide__vid"};
        ClientGroup[] clientGroupArr = new ClientGroup[1];
        Keva keva2 = TileGuideExposeExperiment.LIZ;
        String str = "";
        String string = keva2.getString("vid", "");
        Lazy lazy = TileGuideExposeExperiment.LIZIZ;
        if (Intrinsics.areEqual(string, lazy.getValue())) {
            Intrinsics.checkNotNull(string);
            str = string;
        } else if (Intrinsics.areEqual(lazy.getValue(), "")) {
            keva2.clear();
        }
        clientGroupArr[0] = new ClientGroup(str, 1.0d, 0);
        ExperimentManager.getExperimentValue("expose_tile_guide__vid", cls, 0, false, true, new ClientDataSource("com.bytedance.android.ug.legacy.tile.TileGuideExposeExperiment", 0.0d, "feed", strArr, clientGroupArr));
    }

    @Override // com.bytedance.android.ug.legacy.api.tile.ITileService
    public final void LJFF(TileGuideType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_times_");
        sb.append(type.name());
        int i = this.LIZ.getInt(StringBuilderCache.release(sb), 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("show_times_");
        sb2.append(type.name());
        this.LIZ.storeInt(StringBuilderCache.release(sb2), i + 1);
    }

    @Override // com.bytedance.android.ug.legacy.api.tile.ITileService
    public final boolean LJ(TileGuideType type) {
        Integer num;
        int iIntValue;
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            if (ABManager.getInstance().getBooleanValue(true, "ug_tile_guide_exp", 31744, false) && Build.VERSION.SDK_INT >= 33) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show_times_");
                sb.append(type.name());
                int i = this.LIZ.getInt(StringBuilderCache.release(sb), 0);
                C1918710zv8 c1918710zv8LIZ = C1918850zvM.LIZ();
                if ((c1918710zv8LIZ != null && (num = c1918710zv8LIZ.LJ) != null) || (num = C1918850zvM.LIZ.LJ) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 1;
                }
                if (i < iIntValue) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.til.TileGuideExperiment", "ena", "java/lang/Exception", ProfileManager.VERSION);
        }
        return false;
    }

    @Override // com.bytedance.android.ug.legacy.api.tile.ITileService
    public final void LIZ(Context context, final TileGuideType type) {
        StatusBarManager statusBarManager;
        ComponentName componentName;
        String string;
        Icon iconCreateWithResource;
        Intrinsics.checkNotNullParameter(type, "type");
        if (context != null && Build.VERSION.SDK_INT >= 33) {
            Object systemService = context.getSystemService("statusbar");
            if (systemService instanceof StatusBarManager) {
                statusBarManager = (StatusBarManager) systemService;
            } else {
                statusBarManager = null;
            }
            int[] iArr = C19901812n7.LIZ;
            int i = iArr[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        componentName = new ComponentName(context, (Class<?>) SearchTileService.class);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    componentName = new ComponentName(context, (Class<?>) ScanObjectTileService.class);
                }
            } else {
                componentName = new ComponentName(context, (Class<?>) ScanTileService.class);
            }
            if (statusBarManager != null) {
                int i2 = iArr[type.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            string = context.getString(R.string.__res_0x7f110090);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        string = context.getString(R.string.__res_0x7f11008f);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                } else {
                    string = context.getString(R.string.__res_0x7f11008e);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                int i3 = iArr[type.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            iconCreateWithResource = Icon.createWithResource(context, R.drawable.__res_0x7f0801eb);
                            Intrinsics.checkNotNullExpressionValue(iconCreateWithResource, "createWithResource(...)");
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        iconCreateWithResource = Icon.createWithResource(context, R.drawable.__res_0x7f0801f0);
                        Intrinsics.checkNotNullExpressionValue(iconCreateWithResource, "createWithResource(...)");
                    }
                } else {
                    iconCreateWithResource = Icon.createWithResource(context, R.drawable.__res_0x7f0801ea);
                    Intrinsics.checkNotNullExpressionValue(iconCreateWithResource, "createWithResource(...)");
                }
                statusBarManager.requestAddTileService(componentName, string, iconCreateWithResource, context.getMainExecutor(), new Consumer<Integer>() { // from class: X.14LK
                    @Override // java.util.function.Consumer
                    public final void accept(Integer num) {
                        int iIntValue = num.intValue();
                        if (iIntValue != 0) {
                            if (iIntValue != 1) {
                                if (iIntValue == 2) {
                                    ALog.i("TileManager", "TileManager addTile success");
                                    C14LL.LIZ(type.name(), "add");
                                }
                            } else {
                                ALog.i("TileManager", "TileManager addTile fail, already added");
                            }
                            C14LL.LIZIZ(type.name(), "already added", false);
                            return;
                        }
                        ALog.i("TileManager", "TileManager addTile fail, user cancel");
                        C14LL.LIZ(type.name(), "abandon");
                        ITileService iTileServiceLJIIIZ = TileServiceImpl.LJIIIZ();
                        if (iTileServiceLJIIIZ != null) {
                            iTileServiceLJIIIZ.LJFF(type);
                        }
                        C14LL.LIZIZ(type.name(), "", true);
                    }
                });
            }
        }
    }
}
