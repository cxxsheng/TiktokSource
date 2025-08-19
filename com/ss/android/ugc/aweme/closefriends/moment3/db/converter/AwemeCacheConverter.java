package com.ss.android.ugc.aweme.closefriends.moment3.db.converter;

import X.C1788480wX5;
import X.C20224513y4;
import X.C813402zp;
import X.InterfaceC1788490wX6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.closefriends.moment3.db.bean.AwemeCacheBean;
import com.ss.android.ugc.aweme.closefriends.moment3.db.entity.AwemeCacheEntity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class AwemeCacheConverter {
    public static AwemeCacheEntity LIZ(AwemeCacheBean b) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(b, "b");
        AwemeCacheEntity awemeCacheEntity = new AwemeCacheEntity();
        String aid = b.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        awemeCacheEntity.setAid(aid);
        String authorUid = b.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        awemeCacheEntity.setAuthorUid(authorUid);
        try {
            objCreateFailure = GsonProvider.CC.get().getGson().toJson(b.getAweme());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.db.con23.awe28", "bea1tent4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AwemeCacheConverter beanToEntity toJson error as ");
            sb.append(thM1869exceptionOrNullimpl);
            C813402zp.LIZ(StringBuilderCache.release(sb));
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (str2 == null) {
            str2 = "";
        }
        awemeCacheEntity.setAweme(str2);
        awemeCacheEntity.setUpdateTimeStamp(b.getUpdateTimeStamp());
        try {
            objCreateFailure2 = CollectionsKt___CollectionsKt.joinToString$default(b.getSources(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS393S0000000_35.get$arr$(39), 30, null);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.clo.mom1.db.con23.awe28", "bea1tent4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AwemeCacheConverter beanToEntity joinToString error as ");
            sb2.append(thM1869exceptionOrNullimpl2);
            C813402zp.LIZ(StringBuilderCache.release(sb2));
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        String str3 = (String) obj;
        if (str3 != null) {
            str = str3;
        }
        awemeCacheEntity.setSources(str);
        return awemeCacheEntity;
    }

    public static AwemeCacheBean LIZIZ(AwemeCacheEntity e) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object next;
        Intrinsics.checkNotNullParameter(e, "e");
        AwemeCacheBean awemeCacheBean = new AwemeCacheBean("", null, null, NetworkUtils.getServerTime(), new ArrayList());
        awemeCacheBean.setAid(e.getAid());
        awemeCacheBean.setAuthorUid(e.getAuthorUid());
        try {
            objCreateFailure = (Aweme) GsonProvider.CC.get().getGson().fromJson(e.getAweme(), Aweme.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.db.con23.awe28", "ent4tbea1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MomentCacheConverter entityToBean fromJson error as ");
            sb.append(thM1869exceptionOrNullimpl);
            C813402zp.LIZ(StringBuilderCache.release(sb));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        awemeCacheBean.setAweme((Aweme) objCreateFailure);
        awemeCacheBean.setUpdateTimeStamp(e.getUpdateTimeStamp());
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : StringsKt__StringsKt.split$default((CharSequence) e.getSources(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
                InterfaceC1788490wX6.LIZ.getClass();
                Iterator<T> it = C1788480wX5.LIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        ((InterfaceC1788490wX6) next).getSource();
                        if (Intrinsics.areEqual(str, "color_ring")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C20224513y4.LIZIZ(arrayList, (InterfaceC1788490wX6) next);
            }
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.clo.mom1.db.con23.awe28", "ent4tbea1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MomentCacheConverter entityToBean split error as ");
            sb2.append(thM1869exceptionOrNullimpl2);
            C813402zp.LIZ(StringBuilderCache.release(sb2));
        }
        awemeCacheBean.setSources(arrayList);
        return awemeCacheBean;
    }
}
