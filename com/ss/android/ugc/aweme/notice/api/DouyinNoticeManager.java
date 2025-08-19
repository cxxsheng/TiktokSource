package com.ss.android.ugc.aweme.notice.api;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.NoticeListServiceImpl;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.notice.api.list.NoticeListService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public final class DouyinNoticeManager {
    public static final DouyinNoticeManager LIZ = new DouyinNoticeManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((DouyinNoticeManager$noticeListService$2) new Function0<NoticeListService>() { // from class: com.ss.android.ugc.aweme.notice.api.DouyinNoticeManager$noticeListService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ NoticeListService invoke() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(NoticeListService.class, false);
            if (serviceFromMap != null) {
                return (NoticeListService) serviceFromMap;
            }
            return NoticeListServiceImpl.LIZ();
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((DouyinNoticeManager$noticeCountService$2) new Function0<NoticeCountService>() { // from class: com.ss.android.ugc.aweme.notice.api.DouyinNoticeManager$noticeCountService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ NoticeCountService invoke() {
            return NoticeCountServiceImpl.LIZIZ();
        }
    });
}
