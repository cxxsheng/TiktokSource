package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C1091760ePL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GlobalPopupShowHistory implements UgDebugTextButtonViewProvider {
    public static volatile GlobalPopupShowHistory LIZ;

    public static GlobalPopupShowHistory LIZ() {
        if (LIZ == null) {
            synchronized (GlobalPopupShowHistory.class) {
                if (LIZ == null) {
                    LIZ = new GlobalPopupShowHistory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String btnText() {
        return "清空记录";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String debugTitle() {
        return "全局弹窗展示历史记录（近10次）";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String entry() {
        return "global_popup";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final Function0<Unit> btnClickAction() {
        return AFLambdaS322S0000000_24.get$arr$(637);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String infoText() {
        long j;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Keva keva = C1091760ePL.LIZ;
        String[] stringArray = C1091760ePL.LIZ.getStringArray("key_f2_popup_show_time_list", new String[0]);
        if (stringArray.length < 10) {
            Intrinsics.checkNotNull(stringArray);
        } else {
            Intrinsics.checkNotNull(stringArray);
            stringArray = (String[]) ArraysKt___ArraysJvmKt.copyOfRange(stringArray, 0, 10);
        }
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            try {
                j = Long.parseLong(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.pen1.deb.glo23", "ite", "java/lang/Throwable", ProfileManager.VERSION);
                j = 0;
            }
            arrayList.add(simpleDateFormat.format(new Date(j * 1000)));
        }
        return arrayList.toString();
    }
}
