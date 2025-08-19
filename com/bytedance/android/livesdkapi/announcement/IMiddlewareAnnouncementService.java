package com.bytedance.android.livesdkapi.announcement;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public interface IMiddlewareAnnouncementService extends IService {
    boolean addAudienceAnnounceCalendar(Context context, long j, String str, String str2, int i, Map<String, String> map, List<Integer> list);

    void logAnnouncementShow(String str, String str2);

    Disposable queryAnnouncementStatus(long j, boolean z, Function1<? super Boolean, Unit> function1, Function1<? super Throwable, Unit> function12);

    void removeAudienceAnnounceCalendar(Context context, String str);

    Observable<?> subscribeAnnouncement(String str, boolean z);

    Disposable subscribeAnnouncementOpt(long j, String str, String str2, boolean z, String str3, Function0<Unit> function0);
}
