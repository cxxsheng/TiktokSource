package com.ss.android.ugc.aweme.video.simplayer;

import X.C625102Pe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.IReflect;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class ReflectImpl implements IReflect {
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IReflect
    public Field getField(Class cls, String str) {
        try {
            return C625102Pe.LIZ(cls, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim1.ref7", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IReflect
    public boolean updateField(Object obj, Field field, Object obj2) {
        try {
            field.set(obj, obj2);
            if (field.get(obj) != obj2) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim1.ref7", "ufie", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
