package com.ss.android.ugc.aweme.socialnotice.quick.presenter;

import X.C14G8;
import X.C159X;
import X.C2241431ChO;
import X.InterfaceC2241131Cgu;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeBusinessTabStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeContentVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeTagFilterVM;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes37.dex */
public /* synthetic */ class NoticeContentPresenter$notificationAdapter$2$1$2 extends FunctionReferenceImpl implements Function0<INoticeMobParams> {
    public NoticeContentPresenter$notificationAdapter$2$1$2(Object obj) {
        super(0, obj, NoticeContentPresenter.class, "getCellTraceParam", "getCellTraceParam()Lcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final INoticeMobParams invoke() {
        C14G8 c14g8LJ;
        C159X c159x;
        INoticeMobParams iNoticeMobParamsLIZ;
        NoticeResponse noticeResponse;
        List<NoticeBusinessTabStruct> list;
        Object next;
        NoticeContentVM noticeContentVM = (NoticeContentVM) ((BaseNoticePresenter) this.receiver).T();
        noticeContentVM.getClass();
        NoticeMobParams.Companion.getClass();
        NoticeMobParams noticeMobParams = new NoticeMobParams();
        noticeMobParams.setFilterType("null");
        InterfaceC2241131Cgu<? extends C14G8> interfaceC2241131CguGl1 = noticeContentVM.gl1();
        if (interfaceC2241131CguGl1 != null) {
            c14g8LJ = interfaceC2241131CguGl1.LJ();
        } else {
            c14g8LJ = null;
        }
        if ((c14g8LJ instanceof NoticeResponse) && (noticeResponse = (NoticeResponse) c14g8LJ) != null && (list = noticeResponse.businessSubTabList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((NoticeBusinessTabStruct) next).LIZ() == C2241431ChO.LJ(noticeContentVM.c)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NoticeBusinessTabStruct noticeBusinessTabStruct = (NoticeBusinessTabStruct) next;
            if (noticeBusinessTabStruct != null) {
                int iLIZ = C2241431ChO.LIZ(noticeContentVM.c);
                String strLIZIZ = noticeBusinessTabStruct.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                return new C159X(iLIZ, strLIZIZ, noticeBusinessTabStruct.LIZ(), noticeBusinessTabStruct.LIZJ()).LIZ();
            }
        }
        NoticeTagFilterVM noticeTagFilterVM = (NoticeTagFilterVM) noticeContentVM.i.getValue();
        if (noticeTagFilterVM == null || (c159x = noticeTagFilterVM.e) == null || (iNoticeMobParamsLIZ = c159x.LIZ()) == null) {
            return noticeMobParams;
        }
        return iNoticeMobParamsLIZ;
    }
}
