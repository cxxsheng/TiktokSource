package com.tt.miniapp.base.storage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.mmkv.KVUtil;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class StorageEventHelper {
    public static final StorageEventHelper INSTANCE = new StorageEventHelper();

    private final float calculateRate(int i, int i2) {
        if (i2 > 0) {
            return i / i2;
        }
        return 0.0f;
    }

    public static final class PkgCacheInfo {
        public final int appCount;
        public final int appLaunchCount;
        public final int appPreDownloadCount;
        public final long appSize;
        public final int gameCount;
        public final int gameLaunchCount;
        public final int gamePreDownloadCount;
        public final long gameSize;
        public final boolean isLaunchPkgLimit;
        public final boolean isPreDownloadPkgLimit;
        public final float unStartRatio14Days;
        public final float unStartRatio14DaysApp;
        public final float unStartRatio14DaysGame;
        public final float unStartRatio14DaysUnityGame;
        public final float unStartRatio7Days;
        public final float unStartRatio7DaysApp;
        public final float unStartRatio7DaysGame;
        public final float unStartRatio7DaysUnityGame;
        public final int unityGameCount;
        public final int unityGameLaunchCount;
        public final int unityGamePreDownloadCount;
        public final long unityGameSize;
        public final float unusedRatio14Days;
        public final float unusedRatio14DaysApp;
        public final float unusedRatio14DaysGame;
        public final float unusedRatio14DaysUnityGame;
        public final float unusedRatio7Days;
        public final float unusedRatio7DaysApp;
        public final float unusedRatio7DaysGame;
        public final float unusedRatio7DaysUnityGame;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.appCount), Integer.valueOf(this.appPreDownloadCount), Integer.valueOf(this.appLaunchCount), Long.valueOf(this.appSize), Integer.valueOf(this.gameCount), Integer.valueOf(this.gamePreDownloadCount), Integer.valueOf(this.gameLaunchCount), Long.valueOf(this.gameSize), Integer.valueOf(this.unityGameCount), Integer.valueOf(this.unityGamePreDownloadCount), Integer.valueOf(this.unityGameLaunchCount), Long.valueOf(this.unityGameSize), Boolean.valueOf(this.isPreDownloadPkgLimit), Boolean.valueOf(this.isLaunchPkgLimit), Float.valueOf(this.unusedRatio7Days), Float.valueOf(this.unusedRatio7DaysApp), Float.valueOf(this.unusedRatio7DaysGame), Float.valueOf(this.unusedRatio7DaysUnityGame), Float.valueOf(this.unusedRatio14Days), Float.valueOf(this.unusedRatio14DaysApp), Float.valueOf(this.unusedRatio14DaysGame), Float.valueOf(this.unusedRatio14DaysUnityGame), Float.valueOf(this.unStartRatio7Days), Float.valueOf(this.unStartRatio7DaysApp), Float.valueOf(this.unStartRatio7DaysGame), Float.valueOf(this.unStartRatio7DaysUnityGame), Float.valueOf(this.unStartRatio14Days), Float.valueOf(this.unStartRatio14DaysApp), Float.valueOf(this.unStartRatio14DaysGame), Float.valueOf(this.unStartRatio14DaysUnityGame)};
        }

        public final PkgCacheInfo copy(int i, int i2, int i3, long j, int i4, int i5, int i6, long j2, int i7, int i8, int i9, long j3, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
            return new PkgCacheInfo(i, i2, i3, j, i4, i5, i6, j2, i7, i8, i9, j3, z, z2, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PkgCacheInfo) {
                return CheckNpe.checkEqual(((PkgCacheInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("StorageEventHelper$PkgCacheInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final int getAppCount() {
            return this.appCount;
        }

        public final int getAppLaunchCount() {
            return this.appLaunchCount;
        }

        public final int getAppPreDownloadCount() {
            return this.appPreDownloadCount;
        }

        public final long getAppSize() {
            return this.appSize;
        }

        public final int getGameCount() {
            return this.gameCount;
        }

        public final int getGameLaunchCount() {
            return this.gameLaunchCount;
        }

        public final int getGamePreDownloadCount() {
            return this.gamePreDownloadCount;
        }

        public final long getGameSize() {
            return this.gameSize;
        }

        public final float getUnStartRatio14Days() {
            return this.unStartRatio14Days;
        }

        public final float getUnStartRatio14DaysApp() {
            return this.unStartRatio14DaysApp;
        }

        public final float getUnStartRatio14DaysGame() {
            return this.unStartRatio14DaysGame;
        }

        public final float getUnStartRatio14DaysUnityGame() {
            return this.unStartRatio14DaysUnityGame;
        }

        public final float getUnStartRatio7Days() {
            return this.unStartRatio7Days;
        }

        public final float getUnStartRatio7DaysApp() {
            return this.unStartRatio7DaysApp;
        }

        public final float getUnStartRatio7DaysGame() {
            return this.unStartRatio7DaysGame;
        }

        public final float getUnStartRatio7DaysUnityGame() {
            return this.unStartRatio7DaysUnityGame;
        }

        public final int getUnityGameCount() {
            return this.unityGameCount;
        }

        public final int getUnityGameLaunchCount() {
            return this.unityGameLaunchCount;
        }

        public final int getUnityGamePreDownloadCount() {
            return this.unityGamePreDownloadCount;
        }

        public final long getUnityGameSize() {
            return this.unityGameSize;
        }

        public final float getUnusedRatio14Days() {
            return this.unusedRatio14Days;
        }

        public final float getUnusedRatio14DaysApp() {
            return this.unusedRatio14DaysApp;
        }

        public final float getUnusedRatio14DaysGame() {
            return this.unusedRatio14DaysGame;
        }

        public final float getUnusedRatio14DaysUnityGame() {
            return this.unusedRatio14DaysUnityGame;
        }

        public final float getUnusedRatio7Days() {
            return this.unusedRatio7Days;
        }

        public final float getUnusedRatio7DaysApp() {
            return this.unusedRatio7DaysApp;
        }

        public final float getUnusedRatio7DaysGame() {
            return this.unusedRatio7DaysGame;
        }

        public final float getUnusedRatio7DaysUnityGame() {
            return this.unusedRatio7DaysUnityGame;
        }

        public final boolean isLaunchPkgLimit() {
            return this.isLaunchPkgLimit;
        }

        public final boolean isPreDownloadPkgLimit() {
            return this.isPreDownloadPkgLimit;
        }

        public PkgCacheInfo(int i, int i2, int i3, long j, int i4, int i5, int i6, long j2, int i7, int i8, int i9, long j3, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
            this.appCount = i;
            this.appPreDownloadCount = i2;
            this.appLaunchCount = i3;
            this.appSize = j;
            this.gameCount = i4;
            this.gamePreDownloadCount = i5;
            this.gameLaunchCount = i6;
            this.gameSize = j2;
            this.unityGameCount = i7;
            this.unityGamePreDownloadCount = i8;
            this.unityGameLaunchCount = i9;
            this.unityGameSize = j3;
            this.isPreDownloadPkgLimit = z;
            this.isLaunchPkgLimit = z2;
            this.unusedRatio7Days = f;
            this.unusedRatio7DaysApp = f2;
            this.unusedRatio7DaysGame = f3;
            this.unusedRatio7DaysUnityGame = f4;
            this.unusedRatio14Days = f5;
            this.unusedRatio14DaysApp = f6;
            this.unusedRatio14DaysGame = f7;
            this.unusedRatio14DaysUnityGame = f8;
            this.unStartRatio7Days = f9;
            this.unStartRatio7DaysApp = f10;
            this.unStartRatio7DaysGame = f11;
            this.unStartRatio7DaysUnityGame = f12;
            this.unStartRatio14Days = f13;
            this.unStartRatio14DaysApp = f14;
            this.unStartRatio14DaysGame = f15;
            this.unStartRatio14DaysUnityGame = f16;
        }
    }

    public final SharedPreferences getLastDiskReportTime(Context context) {
        SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(context, "mini_app_storage");
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(con…MINI_APP_STORAGE_SP_NAME)");
        return sharedPreferences;
    }

    public final long getTempSize(Context context) {
        return IOUtils.getFileSize(PathUtil.getTempDir(context)) + ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).getUnityGameTempDirSize();
    }

    public final long getUserSize(Context context) {
        return IOUtils.getFileSize(PathUtil.getUserDir(context)) + ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).getUnityGameUserDirSize();
    }

    public final PkgCacheInfo getPkgCacheInfo(Context context) {
        boolean z;
        boolean z2;
        long unityGamePkgSize;
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        Ref.IntRef intRef3 = new Ref.IntRef();
        Ref.IntRef intRef4 = new Ref.IntRef();
        Ref.IntRef intRef5 = new Ref.IntRef();
        Ref.IntRef intRef6 = new Ref.IntRef();
        HashSet<String> hashSetLIZ = MiniAppFileManager.LIZ(context);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<String> it = hashSetLIZ.iterator();
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            final boolean z3 = true;
            if (!it.hasNext()) {
                break;
            }
            String appId = it.next();
            Intrinsics.checkNotNullExpressionValue(appId, "appId");
            int iLJIIL = MiniAppFileManager.LJIIL(context, appId);
            if (iLJIIL != 2 && iLJIIL != 17 && iLJIIL != 30) {
                z3 = false;
            }
            final boolean zIsUnityGame = ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).isUnityGame(appId);
            if (!zIsUnityGame) {
                unityGamePkgSize = IOUtils.getFileSize(MiniAppFileManager.getAppDir(context, appId));
            } else {
                unityGamePkgSize = ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).getUnityGamePkgSize(appId);
            }
            boolean zIsPreDownloadPkg = isPreDownloadPkg(context, appId);
            if (z3) {
                i2++;
                j2 += unityGamePkgSize;
                if (zIsPreDownloadPkg) {
                    i10++;
                }
            } else if (zIsUnityGame) {
                i11++;
                j3 += unityGamePkgSize;
                if (zIsPreDownloadPkg) {
                    i12++;
                }
            } else {
                i++;
                j += unityGamePkgSize;
                if (zIsPreDownloadPkg) {
                    i9++;
                }
            }
            Ref.IntRef intRef7 = intRef3;
            Ref.IntRef intRef8 = intRef6;
            Ref.IntRef intRef9 = intRef5;
            Ref.IntRef intRef10 = intRef4;
            final Ref.IntRef intRef11 = intRef4;
            final Ref.IntRef intRef12 = intRef3;
            final Ref.IntRef intRef13 = intRef6;
            final Ref.IntRef intRef14 = intRef5;
            MiniAppFileManager.getLatestUsedTime(context, appId).map(new Function2<Flow, Long, Unit>() { // from class: com.tt.miniapp.base.storage.StorageEventHelper.getPkgCacheInfo.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Long l) {
                    Flow map = flow;
                    long jLongValue = l.longValue();
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    long j4 = jCurrentTimeMillis;
                    if (j4 - jLongValue > 1209600000) {
                        if (z3) {
                            intRef11.element++;
                            intRef12.element++;
                        } else if (zIsUnityGame) {
                            intRef13.element++;
                            intRef14.element++;
                        } else {
                            intRef2.element++;
                            intRef.element++;
                        }
                    } else if (j4 - jLongValue > 604800000) {
                        if (z3) {
                            intRef12.element++;
                        } else if (zIsUnityGame) {
                            intRef14.element++;
                        } else {
                            intRef.element++;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }).start();
            long jLJIIIIZZ = jCurrentTimeMillis - MiniAppFileManager.LJIIIIZZ(context, appId);
            if (jLJIIIIZZ > 1209600000) {
                if (z3) {
                    i4++;
                    i7++;
                    intRef6 = intRef8;
                    intRef5 = intRef9;
                    intRef4 = intRef10;
                } else if (zIsUnityGame) {
                    i3++;
                    i6++;
                    intRef3 = intRef7;
                    intRef6 = intRef8;
                    intRef5 = intRef9;
                    intRef4 = intRef10;
                } else {
                    i5++;
                    i8++;
                    intRef3 = intRef7;
                    intRef6 = intRef8;
                    intRef5 = intRef9;
                    intRef4 = intRef10;
                }
            } else {
                if (jLJIIIIZZ > 604800000) {
                    if (z3) {
                        i7++;
                    } else if (zIsUnityGame) {
                        i6++;
                        intRef3 = intRef7;
                        intRef6 = intRef8;
                        intRef5 = intRef9;
                        intRef4 = intRef10;
                    } else {
                        i8++;
                        intRef3 = intRef7;
                        intRef6 = intRef8;
                        intRef5 = intRef9;
                        intRef4 = intRef10;
                    }
                }
                intRef3 = intRef7;
                intRef6 = intRef8;
                intRef5 = intRef9;
                intRef4 = intRef10;
            }
        }
        if (i9 + i10 + i12 >= MiniAppPkgCleaner.LJIIIIZZ(context)) {
            z = true;
        } else {
            z = false;
        }
        int i13 = i - i9;
        if ((((i13 + i2) - i10) + i11) - i12 >= MiniAppPkgCleaner.LJII(context)) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i14 = i + i2;
        return new PkgCacheInfo(i, i9, i13, j, i2, i10, i2 - i10, j2, i11, i12, i11 - i12, j3, z, z2, calculateRate(intRef.element + intRef3.element + intRef5.element, i14), calculateRate(intRef.element, i), calculateRate(intRef3.element, i2), calculateRate(intRef5.element, i2), calculateRate(intRef2.element + intRef4.element + intRef6.element, i14), calculateRate(intRef2.element, i), calculateRate(intRef4.element, i2), calculateRate(intRef6.element, i2), calculateRate(i8 + i7 + i6, i14), calculateRate(i8, i), calculateRate(i7, i2), calculateRate(i6, i2), calculateRate(i5 + i4 + i3, i14), calculateRate(i5, i), calculateRate(i4, i2), calculateRate(i3, i2));
    }

    private final boolean isPreDownloadPkg(Context context, String str) {
        if (MiniAppFileManager.getLocalLaunchCounter(context, str) < MiniAppFileManager.getLocalPreDownloadCounter(context, str)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final Chain<Unit> getReportDiskOccupyTask(Application application, String from) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(from, "from");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        return chainCreate.map(new ALambdaS230S1100000_11(application, from, 88));
    }

    @JvmStatic
    public static final void reportDiskOccupy(Application application, String from) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(from, "from");
        getReportDiskOccupyTask(application, from).start();
    }
}
