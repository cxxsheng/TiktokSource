package com.ss.android.ugc.aweme.utils;

import android.os.MessageQueue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class SearchForceFrameMessage {
    public static boolean LIZ;
    public static final Set<Integer> LIZIZ = new LinkedHashSet();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SearchForceFrameMessage$postSyncBarrier$2) new Function0<Method>() { // from class: com.ss.android.ugc.aweme.utils.SearchForceFrameMessage$postSyncBarrier$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() throws NoSuchMethodException, SecurityException {
            try {
                Method declaredMethod = MessageQueue.class.getDeclaredMethod("postSyncBarrier", Long.TYPE);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.SearchForceFrameMessage$postSyncBarrier$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((SearchForceFrameMessage$removeSyncBarrier$2) new Function0<Method>() { // from class: com.ss.android.ugc.aweme.utils.SearchForceFrameMessage$removeSyncBarrier$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() throws NoSuchMethodException, SecurityException {
            try {
                Method declaredMethod = MessageQueue.class.getDeclaredMethod("removeSyncBarrier", Integer.TYPE);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.SearchForceFrameMessage$removeSyncBarrier$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    });
}
