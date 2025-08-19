package com.bytedance.locallife.cube.api.config;

import X.C1906110zao;
import X.C2333271GEw;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.locallife.cube.api.CubeTimingVersion;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CubeContext {
    public static final /* synthetic */ int LJIJJ = 0;
    public final BulletContext LIZ;
    public WeakReference<IPoiLynxKitDelegate> LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public SchemaModelUnion LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public List<String> LJIIIZ;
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
    public final AtomicReference<DelegateStatus> LJFF = new AtomicReference<>(DelegateStatus.INIT);
    public final AtomicBoolean LJIILIIL = new AtomicBoolean(false);
    public LoadType LJIJ = LoadType.OLD_PRELOAD;

    public final CubeInternalSchemaModel LIZJ() {
        return this.schemaModel;
    }

    public final DelegateStatus LIZ() {
        DelegateStatus delegateStatus = this.LJFF.get();
        Intrinsics.checkNotNullExpressionValue(delegateStatus, "status.get()");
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
        if (!this.LJII) {
            str = "";
        } else {
            str = "_pc";
        }
        sb2.append(str);
        if (!this.LJIIIIZZ) {
            str2 = "";
        } else {
            str2 = "_pl";
        }
        sb2.append(str2);
        if (this.LJ) {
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
        C2333271GEw.LIZLLL(StringBuilderCache.release(sb));
        int i = C1906110zao.LIZ[newStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.LJFF.set(newStatus);
                            return;
                        }
                        return;
                    } else {
                        AtomicReference<DelegateStatus> atomicReference = this.LJFF;
                        DelegateStatus delegateStatus = DelegateStatus.LOADING;
                        while (!atomicReference.compareAndSet(delegateStatus, newStatus) && atomicReference.get() == delegateStatus) {
                        }
                        return;
                    }
                }
                AtomicReference<DelegateStatus> atomicReference2 = this.LJFF;
                DelegateStatus delegateStatus2 = DelegateStatus.LOADING;
                while (!atomicReference2.compareAndSet(delegateStatus2, newStatus) && atomicReference2.get() == delegateStatus2) {
                }
                return;
            }
            AtomicReference<DelegateStatus> atomicReference3 = this.LJFF;
            DelegateStatus delegateStatus3 = DelegateStatus.INIT;
            while (!atomicReference3.compareAndSet(delegateStatus3, newStatus) && atomicReference3.get() == delegateStatus3) {
            }
            return;
        }
        AtomicReference<DelegateStatus> atomicReference4 = this.LJFF;
        DelegateStatus delegateStatus4 = DelegateStatus.INIT;
        while (!atomicReference4.compareAndSet(delegateStatus4, newStatus) && atomicReference4.get() == delegateStatus4) {
        }
    }
}
