package com.ss.android.ugc.aweme.im.share.api.abtest;

import X.C098S;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSharePanelListRefactorExp;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_share_contact_list_refactor")
/* loaded from: classes18.dex */
public final class IMShareContactListRefactorExp {

    @Group(isDefault = true, value = "线上")
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMShareContactListRefactorExp$value$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.im.share.api.abtest.IMShareContactListRefactorExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (ArrayList) ABManager.getInstance().getValueSafely(true, "im_share_contact_list_refactor", 31744, ArrayList.class, IMShareContactListRefactorExp.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sha.api.ab.IMShareContactListRefactorExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            ArrayList<String> arrayList = (ArrayList) objCreateFailure;
            if (arrayList == null) {
                return IMShareContactListRefactorExp.LIZ;
            }
            return arrayList;
        }
    });

    public static boolean LIZ() {
        if (!((ArrayList) LIZIZ.getValue()).isEmpty()) {
            IMSharePanelListRefactorExp.LIZ.getClass();
            if (C098S.LIZIZ(Boolean.valueOf(IMSharePanelListRefactorExp.LIZ()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            IMSharePanelListRefactorExp.LIZ.getClass();
            if (!C098S.LIZ(Boolean.valueOf(IMSharePanelListRefactorExp.LIZ()))) {
                return ((ArrayList) LIZIZ.getValue()).contains(str);
            }
        }
        return false;
    }
}
