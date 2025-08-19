package com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils;

import X.C1738690vEm;
import X.C20548315Ly;
import X.C559630LqQ;
import Y.AConsumerS123S0100000_36;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.module.widget.utils.ResFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMResManager {
    public static boolean LIZIZ;
    public static final IMResManager LIZ = new IMResManager();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(244));

    public static Map LIZJ() {
        return (Map) LIZJ.getValue();
    }

    public static boolean LIZLLL(ResFetchScene resFetchScene) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(resFetchScene, "resFetchScene");
        C20548315Ly c20548315Ly = (C20548315Ly) LIZJ().get(resFetchScene.getValue());
        if (c20548315Ly != null && (strLIZ = c20548315Ly.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1738690vEm.LIZ());
            sb.append(strLIZ);
            return C1738690vEm.LIZIZ(StringBuilderCache.release(sb));
        }
        return false;
    }

    public static void LIZ(ResFetchScene scene) {
        Observable<ResResponse> observableSubscribeOn;
        Observable<ResResponse> observableObserveOn;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        Observable<ResResponse> imResInfo = ChatRoomApiUtil.LIZ.getImResInfo(scene.getValue());
        if (imResInfo != null && (observableSubscribeOn = imResInfo.subscribeOn(ImThreadManager.LIZLLL())) != null && (observableObserveOn = observableSubscribeOn.observeOn(ImThreadManager.LIZLLL())) != null) {
            observableObserveOn.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS926S0100000_42(scene, 249), 16), new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(52), 16));
        }
    }

    public static String LIZIZ(ResFetchScene scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C20548315Ly c20548315Ly = (C20548315Ly) LIZJ().get(scene.getValue());
        if (!LIZLLL(scene)) {
            if (c20548315Ly == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getMediaFilePath, ");
                sb.append(scene.getValue());
                sb.append(", ");
                sb.append(str);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return null;
            }
        } else if (c20548315Ly == null) {
            C559630LqQ.LJI(new NullPointerException("info null"), false, false, 14);
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1738690vEm.LIZ());
        sb2.append(c20548315Ly.LIZ());
        sb2.append('/');
        sb2.append(str);
        File file = new File(StringBuilderCache.release(sb2));
        if (file.exists() && file.isFile()) {
            return file.getAbsolutePath();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getMediaFilePath, ");
        sb3.append(scene.getValue());
        sb3.append(", ");
        sb3.append(str);
        sb3.append(", ");
        sb3.append(c20548315Ly.LIZ());
        IMLog.LIZJ(StringBuilderCache.release(sb3));
        return null;
    }
}
