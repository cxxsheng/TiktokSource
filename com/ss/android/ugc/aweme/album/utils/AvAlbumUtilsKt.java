package com.ss.android.ugc.aweme.album.utils;

import X.C1868270ybm;
import X.C429360Gln;
import X.C702850Raq;
import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class AvAlbumUtilsKt {
    public static final boolean LIZJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        System.nanoTime();
        System.currentTimeMillis();
        boolean zExists = false;
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(path, "content://", false, 2, null)) {
                zExists = FileAdapterUtils.LJIJJ(path, null);
            } else {
                zExists = new File(path).exists();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ut.ava4", "isfiexi1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolValueOf = Boolean.valueOf(zExists);
        System.currentTimeMillis();
        System.nanoTime();
        return boolValueOf.booleanValue();
    }

    public static final void LIZ(List<? extends MediaModel> list, MaterialProcessPipeline materialProcessPipeline) {
        C702850Raq c702850RaqLJII;
        Object objInvoke;
        for (MediaModel sourceMediaModel : list) {
            ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(sourceMediaModel, 238);
            AFLambdaS371S0000000_16 resolver = AFLambdaS371S0000000_16.get$arr$(75);
            Intrinsics.checkNotNullParameter(sourceMediaModel, "sourceMediaModel");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            if (materialProcessPipeline != null && (c702850RaqLJII = materialProcessPipeline.LJII(sourceMediaModel)) != null) {
                objInvoke = resolver.invoke(c702850RaqLJII);
            } else {
                objInvoke = aLambdaS847S0100000_16.invoke();
            }
            if (((Boolean) objInvoke).booleanValue()) {
                sourceMediaModel.setDuration(PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Exception, java.lang.Throwable] */
    public static final void LIZLLL(Context ctx, AvAlbumModel avAlbumModel) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (Build.VERSION.SDK_INT == 33) {
            String str = Build.MANUFACTURER;
            if (StringsKt__StringsJVMKt.equals(str, "honor", true) || StringsKt__StringsJVMKt.equals(str, "oppo", true) || StringsKt__StringsJVMKt.equals(str, "vivo", true)) {
                if (ContextCompat.checkSelfPermission(ctx, "android.permission.READ_MEDIA_IMAGES") == 0 && ContextCompat.checkSelfPermission(ctx, "android.permission.READ_MEDIA_VIDEO") == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (ContextCompat.checkSelfPermission(ctx, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (!z && z2) {
                    try {
                        Method declaredMethod = Context.class.getDeclaredMethod("revokeSelfPermissionOnKill", String.class);
                        Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
                        declaredMethod.setAccessible(true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, ctx, new Object[]{"android.permission.READ_EXTERNAL_STORAGE"});
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ut.ava4", "rev6sel2pe", "java/lang/Exception", ProfileManager.VERSION);
                        objectRef.element = e;
                        C1868270ybm.LIZJ.LJI("revokeSelfPermission", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    CreativeMonitorExperiment.LJII("event_album_revoke_self_permission", new ALambdaS489S0200000_16(avAlbumModel, (AvAlbumModel) objectRef, (Ref.ObjectRef<Exception>) 46));
                }
            }
        }
    }

    public static final int LIZIZ(int i, List<? extends MediaModel> selectMediaModel, MaterialProcessPipeline materialProcessPipeline) {
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        int i2 = 9;
        if (i != 0) {
            if (i != 1) {
                if (i != 9 && i != 10) {
                    if (i != 19 && i != 29 && i != 24 && i != 25) {
                        return -1;
                    }
                } else {
                    LIZ(selectMediaModel, materialProcessPipeline);
                    return -1;
                }
            } else {
                if (selectMediaModel.size() != 1) {
                    return -1;
                }
                if (((MediaModel) CollectionsKt___CollectionsKt.first((List) selectMediaModel)).isVideoType()) {
                    return 3;
                }
                return 2;
            }
        }
        if (selectMediaModel.size() == 1) {
            if (C429360Gln.LIZLLL((MediaModel) CollectionsKt___CollectionsKt.first((List) selectMediaModel))) {
                if (materialProcessPipeline != null) {
                    return 8;
                }
                return 6;
            }
            return 4;
        }
        if ((selectMediaModel instanceof Collection) && selectMediaModel.isEmpty()) {
            return 4;
        }
        Iterator<T> it = selectMediaModel.iterator();
        while (it.hasNext()) {
            if (C429360Gln.LIZLLL((MediaModel) it.next())) {
                if (materialProcessPipeline == null) {
                    i2 = 6;
                }
                LIZ(selectMediaModel, materialProcessPipeline);
                return i2;
            }
        }
        return 4;
    }
}
