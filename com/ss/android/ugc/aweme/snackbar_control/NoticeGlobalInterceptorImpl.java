package com.ss.android.ugc.aweme.snackbar_control;

import X.C372101Pw;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.INoticeGlobalInterceptor;
import com.bytedance.dux.popupNotice.NoticeExtra;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class NoticeGlobalInterceptorImpl implements INoticeGlobalInterceptor {
    public static volatile NoticeGlobalInterceptorImpl LIZ;

    public static NoticeGlobalInterceptorImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (NoticeGlobalInterceptorImpl.class) {
                if (LIZ == null) {
                    LIZ = new NoticeGlobalInterceptorImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.dux.popupNotice.INoticeGlobalInterceptor
    public final boolean LIZ(DuxPopupNotice obj) {
        NoticeBiz noticeBiz;
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(obj, "obj");
        NoticeExtra extra = obj.builder().getExtra();
        if (extra instanceof NoticeBiz) {
            noticeBiz = (NoticeBiz) extra;
        } else {
            noticeBiz = null;
        }
        if (noticeBiz == null) {
            return false;
        }
        SnackBarGlobalInterceptSettings.LIZ.getClass();
        C372101Pw c372101Pw = (C372101Pw) SnackBarGlobalInterceptSettings.LIZJ.getValue();
        if (c372101Pw == null || (listEmptyList = c372101Pw.LIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listEmptyList.contains(noticeBiz.LIZ)) {
            return false;
        }
        return true;
    }
}
