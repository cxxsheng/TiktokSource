package com.bytedance.ies.ugc.aweme.cube.api.config;

import X.C2333161GEl;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.ugc.aweme.cube.api.CubeTimingVersion;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CubeContext {
    public static final /* synthetic */ int LJIJJ = 0;
    public final BulletContext LIZ;
    public WeakReference<IPoiLynxKitDelegate> LIZIZ;
    public boolean LIZLLL;
    public List<String> LJ;
    public boolean LJFF;
    public SchemaModelUnion LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILJJIL;
    public final String LJIILL;
    public ResourceInfo LJIILLIIL;
    public String LJIIZILJ;
    public CubeConfig LJIJI;
    public CubeInternalSchemaModel schemaModel;
    public CubeTimingVersion LIZJ = CubeTimingVersion.V2;
    public final AtomicReference<DelegateStatus> LJI = new AtomicReference<>(DelegateStatus.INIT);
    public final AtomicBoolean LJIILIIL = new AtomicBoolean(false);
    public LoadType LJIJ = LoadType.OLD_PRELOAD;

    public final CubeInternalSchemaModel LIZJ() {
        return this.schemaModel;
    }

    public final DelegateStatus LIZ() {
        DelegateStatus delegateStatus = this.LJI.get();
        Intrinsics.checkNotNullExpressionValue(delegateStatus, "get(...)");
        return delegateStatus;
    }

    public final void LJ(CubeInternalSchemaModel cubeInternalSchemaModel) {
        this.schemaModel = cubeInternalSchemaModel;
    }

    public CubeContext(BulletContext bulletContext) {
        this.LIZ = bulletContext;
        this.LJIILL = bulletContext.getSessionId();
    }

    public final String LIZIZ(boolean z) {
        String strRelease;
        String str;
        String str2;
        String string;
        if (z) {
            ResourceInfo resourceInfo = this.LJIILLIIL;
            if (resourceInfo == null || (string = Long.valueOf(resourceInfo.getVersion()).toString()) == null) {
                return this.LJIIZILJ;
            }
            return string;
        }
        ResourceInfo resourceInfo2 = this.LJIILLIIL;
        if (resourceInfo2 == null || (strRelease = Long.valueOf(resourceInfo2.getVersion()).toString()) == null) {
            String str3 = this.LJIIZILJ;
            if (str3 == null) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pd_");
            sb.append(str3);
            strRelease = StringBuilderCache.release(sb);
            if (strRelease == null) {
                return null;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        String str4 = "";
        if (!this.LJIIIIZZ) {
            str = "";
        } else {
            str = "_pc";
        }
        sb2.append(str);
        if (!this.LJIIIZ) {
            str2 = "";
        } else {
            str2 = "_pl";
        }
        sb2.append(str2);
        if (this.LJFF) {
            str4 = "_cc";
        }
        sb2.append(str4);
        return StringBuilderCache.release(sb2);
    }

    public final void LIZLLL(DelegateStatus newStatus) {
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moveToStatus current status = ");
        sb.append(LIZ());
        sb.append(", new status = ");
        sb.append(newStatus);
        ALog.i("Cube", StringBuilderCache.release(sb));
        int i = C2333161GEl.LIZ[newStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.LJI.set(newStatus);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AtomicReference<DelegateStatus> atomicReference = this.LJI;
                    DelegateStatus delegateStatus = DelegateStatus.LOADING;
                    while (!atomicReference.compareAndSet(delegateStatus, newStatus) && atomicReference.get() == delegateStatus) {
                    }
                    return;
                }
                AtomicReference<DelegateStatus> atomicReference2 = this.LJI;
                DelegateStatus delegateStatus2 = DelegateStatus.LOADING;
                while (!atomicReference2.compareAndSet(delegateStatus2, newStatus) && atomicReference2.get() == delegateStatus2) {
                }
                return;
            }
            AtomicReference<DelegateStatus> atomicReference3 = this.LJI;
            DelegateStatus delegateStatus3 = DelegateStatus.INIT;
            while (!atomicReference3.compareAndSet(delegateStatus3, newStatus) && atomicReference3.get() == delegateStatus3) {
            }
            return;
        }
        AtomicReference<DelegateStatus> atomicReference4 = this.LJI;
        DelegateStatus delegateStatus4 = DelegateStatus.INIT;
        while (!atomicReference4.compareAndSet(delegateStatus4, newStatus) && atomicReference4.get() == delegateStatus4) {
        }
    }
}
