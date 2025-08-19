package com.bytedance.android.shopping.mall.homepage.impl;

import X.C584080Mol;
import X.InterfaceC582930Mmu;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class MallOpenWitchSevenSplit implements InterfaceC582930Mmu {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(306));

    @Override // X.InterfaceC582930Mmu
    public final boolean LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        List<String> listLIZIZ = ((C584080Mol) this.LIZ.getValue()).LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        List<String> listLIZJ = ((C584080Mol) this.LIZ.getValue()).LIZJ();
        if (listLIZJ != null && LIZIZ(schema, listLIZJ)) {
            return true;
        }
        List<String> listLIZ = ((C584080Mol) this.LIZ.getValue()).LIZ();
        if (listLIZ != null) {
            try {
                Uri uri = Uri.parse(schema);
                if (uri != null) {
                    String queryParameter = uri.getQueryParameter("url");
                    if (queryParameter != null || (queryParameter = uri.getQueryParameter("surl")) != null) {
                        if (LIZIZ(queryParameter, listLIZ)) {
                            return true;
                        }
                    }
                } else {
                    uri = null;
                }
                Result.m1866constructorimpl(uri);
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.im.mal16", "gscinnur", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return false;
    }

    public static boolean LIZIZ(String str, List list) {
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String queryParameter = uri.getQueryParameter((String) it.next());
                    if (queryParameter != null && queryParameter.length() != 0) {
                        return true;
                    }
                }
            } else {
                uri = null;
            }
            Result.m1866constructorimpl(uri);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.im.mal16", "churihakey1saf", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }
}
