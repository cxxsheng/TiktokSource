package com.ss.android.ugc.aweme.notification.session.storage;

import X.AnonymousClass1561;
import X.C1740710vI2;
import X.C1754190vdm;
import X.C20460014ux;
import X.C20460314v0;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.tencent.wcdb.compat.SQLiteDatabase;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GeneralNoticeDiskCache {
    public static final Set<Integer> LIZIZ;
    public static final Set<Integer> LIZJ;
    public final C20460014ux LIZ;

    public final List<C20460314v0> LIZ() {
        List listLIZ;
        C20460014ux c20460014ux = this.LIZ;
        c20460014ux.getClass();
        try {
            SQLiteDatabase writableDatabase = c20460014ux.getWritableDatabase();
            c20460014ux.LIZ.getClass();
            listLIZ = C20460014ux.LIZ(writableDatabase.rawQuery("select * from GENERAL_NOTICE", null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.sto1.wcdb2.GeneralNoticeWcdb2OpenHelper", "gald", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            listLIZ = null;
        }
        if (listLIZ == null) {
            return null;
        }
        return Companion.LIZ(listLIZ);
    }

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(PlatformAbility.LIZIZ.getSocialNotice().LJIJ());
        linkedHashSet.add(52);
        linkedHashSet.add(63);
        LIZIZ = linkedHashSet;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(52);
        if (IMFlavorServiceImpl.LIZLLL().LIZJ()) {
            linkedHashSet2.add(59);
        }
        linkedHashSet2.add(63);
        LIZJ = linkedHashSet2;
    }

    public static final class Companion {
        public static List LIZ(Iterable iterable) {
            Intrinsics.checkNotNullParameter(iterable, "<this>");
            AFLambdaS399S0000000_41 aFLambdaS399S0000000_41 = AFLambdaS399S0000000_41.get$arr$(73);
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (((Boolean) aFLambdaS399S0000000_41.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public static boolean LIZIZ(int i) {
            if (PlatformAbility.LIZIZ.getSocialNotice().LJLJI().contains(Integer.valueOf(i))) {
                return true;
            }
            return GeneralNoticeDiskCache.LIZIZ.contains(Integer.valueOf(i));
        }

        public static boolean LIZJ(AnonymousClass1561 anonymousClass1561) {
            String uri;
            if (anonymousClass1561 != null && !GeneralNoticeDiskCache.LIZJ.contains(Integer.valueOf(anonymousClass1561.LJ())) && TextUtils.isEmpty(anonymousClass1561.LJIIJ())) {
                if (anonymousClass1561.LJII() != null) {
                    UrlModel urlModelLJII = anonymousClass1561.LJII();
                    if (urlModelLJII != null) {
                        uri = urlModelLJII.getUri();
                    } else {
                        uri = null;
                    }
                    if (TextUtils.isEmpty(uri)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
    }

    public GeneralNoticeDiskCache(String curUserId) {
        Intrinsics.checkNotNullParameter(curUserId, "curUserId");
        C1754190vdm.LIZ.LIZ();
        Context contextLIZJ = C1740710vI2.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("db_notice_");
        sb.append(curUserId);
        this.LIZ = new C20460014ux(contextLIZJ, StringBuilderCache.release(sb));
    }
}
