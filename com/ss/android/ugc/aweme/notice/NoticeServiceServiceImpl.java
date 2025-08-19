package com.ss.android.ugc.aweme.notice;

import X.AbstractC1859050yMu;
import X.AbstractC1859570yNk;
import X.AbstractC1863140yTV;
import X.AbstractC1867550yac;
import X.AbstractC205074156f;
import X.AnonymousClass1561;
import X.AnonymousClass1567;
import X.AnonymousClass1569;
import X.C0G0G;
import X.C0MIK;
import X.C1325900kUz;
import X.C157A;
import X.C157B;
import X.C157R;
import X.C157S;
import X.C158S;
import X.C1867580yaf;
import X.C20460314v0;
import X.C20460614v3;
import X.C20461214v9;
import X.C20461414vB;
import X.C20462114vI;
import X.C205078156j;
import X.C205087156s;
import X.C470240IPj;
import X.InterfaceC1754250vds;
import X.InterfaceC1857280yK3;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.INoticeFlavorService;
import com.ss.android.ugc.aweme.NoticeFlavorServiceDefaultImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message.redPoint.NoticeHideManager;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.INoticeService;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationConfigExperiment;
import com.ss.android.ugc.aweme.notification.fragment.GeneralNoticeRipsFragment;
import com.ss.android.ugc.aweme.notification.migration.GeneralNoticeMigrationHelper;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import com.ss.android.ugc.aweme.notification.session.GeneralNoticeSession;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralNoticeUpdateType;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDetailResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public final class NoticeServiceServiceImpl implements INoticeService {
    public static volatile NoticeServiceServiceImpl LIZ;

    public static NoticeServiceServiceImpl LJJIL() {
        if (LIZ == null) {
            synchronized (NoticeServiceServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NoticeServiceServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIIZI() {
        C20460614v3.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LIZIZ() {
        GeneralNoticeMigrationConfigExperiment.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LIZJ() {
        return RedPointManager.y.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LIZLLL() {
        GeneralNoticeMigrationHelper.LIZIZ("setInImEnterpriseMultiTabMode");
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final int LJIILJJIL() {
        return C157R.LIZ("NoticePageHeaderPresenter#refreshTopLeftCount");
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final Fragment LJIJI() {
        return new GeneralNoticeRipsFragment();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIJJ() {
        RedPointManager.y.l.LJI();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final Pair<Integer, Boolean> LJJ() {
        return AnonymousClass1569.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final C470240IPj LJIILL() {
        C470240IPj c470240IPj = RedPointManager.y.l.LIZJ;
        Intrinsics.checkNotNullExpressionValue(c470240IPj, "getNoticeTypeCountArray(...)");
        return c470240IPj;
    }

    public static INoticeService LJJIJLIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeService.class, false);
        if (serviceFromMap != null) {
            return (INoticeService) serviceFromMap;
        }
        return LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIFFI() {
        new C205087156s();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C205087156s.LJ(PlatformAbility.LIZIZ.getSocialNotice().LJJJLL()));
        C205087156s.LIZLLL(0, arrayList, false);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIJ(int i) {
        NoticeSessionProcessor noticeSessionProcessor = C20460614v3.a;
        C20460614v3.LIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final String LJIJJLI(int i) {
        return C1325900kUz.LIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJI(long j) {
        C1867580yaf.LIZ(j, "NotificationDetailActivity_onCreate");
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJII(C157B countMessage) {
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
        return C20462114vI.LIZ(countMessage);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final int LJIIL(InterfaceC1857280yK3 noticeSessionInteract) {
        Intrinsics.checkNotNullParameter(noticeSessionInteract, "noticeSessionInteract");
        if (noticeSessionInteract instanceof AbstractC1863140yTV) {
            return ((AbstractC1863140yTV) noticeSessionInteract).l;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJIILIIL(int i) {
        RedPointManager.y.getClass();
        return RedPointManager.LJIJ(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final String LJJIII(int i) {
        String strLJJJLL = AbstractC1867550yac.LJJJLL(i);
        Intrinsics.checkNotNullExpressionValue(strLJJJLL, "generateSessionId(...)");
        return strLJJJLL;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final Observable<NoticeDetailResponse> LJJIJIIJI(List<C0G0G> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Observable<NoticeDetailResponse> observableLIZJ = C158S.LIZJ(model);
        Intrinsics.checkNotNullExpressionValue(observableLIZJ, "getNoticeDetail(...)");
        return observableLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIJIIJIL(AbstractC205074156f handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C205078156j.LIZIZ(handler);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final C157S LJJIJL(int i) {
        return RedPointManager.y.l.LIZIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LLJZIJLIL(NoticeCount noticeCount) {
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        return C205078156j.LIZJ(noticeCount);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJ(AbstractC1859050yMu session) {
        int iIntValue;
        AbstractC1859570yNk abstractC1859570yNk;
        Integer numLJJJJZ;
        Intrinsics.checkNotNullParameter(session, "session");
        if ((session instanceof GeneralNoticeSession) && (abstractC1859570yNk = (AbstractC1859570yNk) session) != null && (numLJJJJZ = abstractC1859570yNk.LJJJJZ()) != null) {
            iIntValue = numLJJJJZ.intValue();
        } else {
            iIntValue = -1;
        }
        return NoticeHideManager.LIZJ(iIntValue, true);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJFF(int i) {
        INoticeFlavorService iNoticeFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeFlavorService.class, false);
        if (serviceFromMap != null) {
            iNoticeFlavorServiceLIZ = (INoticeFlavorService) serviceFromMap;
        } else {
            iNoticeFlavorServiceLIZ = NoticeFlavorServiceDefaultImpl.LIZ();
        }
        return iNoticeFlavorServiceLIZ.LJFF(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJIIIIZZ(SessionInteract session) {
        int iLJ;
        GeneralNoticeSessionInteract generalNoticeSessionInteract;
        AnonymousClass1561 anonymousClass1561;
        Intrinsics.checkNotNullParameter(session, "session");
        if ((session instanceof GeneralNoticeSessionInteract) && (generalNoticeSessionInteract = (GeneralNoticeSessionInteract) session) != null && (anonymousClass1561 = generalNoticeSessionInteract.p) != null) {
            iLJ = anonymousClass1561.LJ();
        } else {
            iLJ = -1;
        }
        return NoticeHideManager.LIZJ(iLJ, true);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIL(ImageView backView) {
        Intrinsics.checkNotNullParameter(backView, "backView");
        DefaultFlavorService.LIZIZ().LIZ();
        final boolean z = false;
        ViewCompat.setAccessibilityDelegate(backView, new AccessibilityDelegateCompat() { // from class: X.158Q
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                int iLIZ = C157R.LIZ("NoticeServiceServiceImpl#refreshBackBtnForAccessibility");
                if (iLIZ > 0 && !z) {
                    String strLIZ = C1325900kUz.LIZ(iLIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("返回，按钮，");
                    sb.append(strLIZ);
                    sb.append("条未读消息");
                    info.setContentDescription(StringBuilderCache.release(sb));
                    info.setRoleDescription(" ");
                    return;
                }
                info.setContentDescription(host.getContext().getString(R.string.__res_0x7f1108d8));
                info.setRoleDescription("按钮");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final AbstractC1859050yMu LIZ(String sessionId) {
        Object next;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        List<C20460314v0> listLIZJ = C20460614v3.LIZJ();
        if (listLIZJ == null) {
            return null;
        }
        Iterator<T> it = listLIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(AbstractC1867550yac.LJJJLL(((C20460314v0) next).LIZ), sessionId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C20460314v0 c20460314v0 = (C20460314v0) next;
        if (c20460314v0 == null) {
            return null;
        }
        return LJJIZ(c20460314v0);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RedPointManager redPointManager = RedPointManager.y;
        redPointManager.getClass();
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_handleNoticeListMsg later will handleMsg by outter", null);
        redPointManager.LJI().sendMessage(redPointManager.LJI().obtainMessage(msg.what, msg.obj));
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final InterfaceC1857280yK3 LJIIIZ(String sessionId) {
        Object next;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        List<C20460314v0> listLIZJ = C20460614v3.LIZJ();
        if (listLIZJ == null) {
            return null;
        }
        Iterator<T> it = listLIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(AbstractC1867550yac.LJJJLL(((C20460314v0) next).LIZ), sessionId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C20460314v0 c20460314v0 = (C20460314v0) next;
        if (c20460314v0 == null) {
            return null;
        }
        return LJJJ(c20460314v0);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJII(SessionInteract interact) {
        Intrinsics.checkNotNullParameter(interact, "interact");
        if (interact instanceof GeneralNoticeSessionInteract) {
            GeneralNoticeSessionInteract generalNoticeSessionInteract = (GeneralNoticeSessionInteract) interact;
            C20461414vB.LIZLLL(generalNoticeSessionInteract.l, 0L);
            List multiNoticeResultList = CollectionsKt__CollectionsJVMKt.listOf(generalNoticeSessionInteract.p);
            Intrinsics.checkNotNullParameter(multiNoticeResultList, "multiNoticeResultList");
            AnonymousClass1567.LIZ(null, multiNoticeResultList);
            return;
        }
        CrashlyticsWrapper.log(4, "NoticeServiceServiceImpl", "interact is not GeneralNoticeSessionInteract");
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIIJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (PlatformAbility.LIZIZ.getSocialNotice().LJLJLLL()) {
                C158S.b.deleteNotice(str);
            } else {
                C158S.b.deleteNotice(str).continueWith(new Continuation() { // from class: X.0Jj4
                    @Override // bolts.Continuation
                    public final Object then(Task<BaseResponse> task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                        if (task.isCompleted()) {
                            EventBusWrapper.post(new C504120Jj5());
                            return null;
                        }
                        return null;
                    }
                });
            }
        }
    }

    public static GeneralNoticeSession LJJIZ(C20460314v0 c20460314v0) {
        C20460314v0 c20460314v02 = C20460314v0.LJIIIIZZ;
        BaseNotice baseNoticeLIZ = C20461214v9.LIZ(c20460314v0);
        Intrinsics.checkNotNull(baseNoticeLIZ);
        AnonymousClass1561 anonymousClass1561 = new AnonymousClass1561(0, null, "", null, null, "", GeneralNoticeUpdateType.UPDATE.getValue(), false, 0, 0, 0, 0, 0L, 0L, null, 0, null);
        anonymousClass1561.LJIIZILJ(c20460314v0.LIZ);
        anonymousClass1561.LJIJJ(c20460314v0.LJ);
        anonymousClass1561.LJIJI(c20460314v0.LJII);
        if (!TextUtils.isEmpty(c20460314v0.LJFF)) {
            anonymousClass1561.LJIJ((UrlModel) GsonUtil.fromJson(c20460314v0.LJFF, UrlModel.class));
        }
        anonymousClass1561.LJIJJLI(CollectionsKt__CollectionsKt.mutableListOf(baseNoticeLIZ));
        GeneralNoticeSession generalNoticeSession = new GeneralNoticeSession(baseNoticeLIZ);
        generalNoticeSession.LJJLIIIJL(anonymousClass1561);
        return generalNoticeSession;
    }

    public static GeneralNoticeSessionInteract LJJJ(C20460314v0 c20460314v0) {
        C20460314v0 c20460314v02 = C20460314v0.LJIIIIZZ;
        BaseNotice baseNoticeLIZ = C20461214v9.LIZ(c20460314v0);
        Intrinsics.checkNotNull(baseNoticeLIZ);
        AnonymousClass1561 anonymousClass1561 = new AnonymousClass1561(0, null, "", null, null, "", GeneralNoticeUpdateType.UPDATE.getValue(), false, 0, 0, 0, 0, 0L, 0L, null, 0, null);
        anonymousClass1561.LJIIZILJ(c20460314v0.LIZ);
        anonymousClass1561.LJIJJ(c20460314v0.LJ);
        anonymousClass1561.LJIJI(c20460314v0.LJII);
        if (!TextUtils.isEmpty(c20460314v0.LJFF)) {
            anonymousClass1561.LJIJ((UrlModel) GsonUtil.fromJson(c20460314v0.LJFF, UrlModel.class));
        }
        anonymousClass1561.LJIJJLI(CollectionsKt__CollectionsKt.mutableListOf(baseNoticeLIZ));
        return new GeneralNoticeSessionInteract(c20460314v0.LIZ, baseNoticeLIZ, anonymousClass1561);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final List<InterfaceC1857280yK3> LJIIJ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        ArrayList arrayList = new ArrayList();
        List<C20460314v0> listLIZJ = C20460614v3.LIZJ();
        if (listLIZJ != null) {
            for (C20460314v0 c20460314v0 : listLIZJ) {
                String str = c20460314v0.LJ;
                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) keyword, false, 2, (Object) null)) {
                    arrayList.add(LJJJ(c20460314v0));
                } else {
                    Iterator it = StringsKt__StringsKt.split$default((CharSequence) IMInternalProxy.get().getContactService().LJJLIIIJJI(c20460314v0.LJ), new String[]{" "}, false, 0, 6, (Object) null).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (StringsKt__StringsJVMKt.startsWith((String) it.next(), keyword, true)) {
                            arrayList.add(LJJJ(c20460314v0));
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final List<AbstractC1859050yMu> LJIIJJI(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        ArrayList arrayList = new ArrayList();
        List<C20460314v0> listLIZJ = C20460614v3.LIZJ();
        if (listLIZJ != null) {
            for (C20460314v0 c20460314v0 : listLIZJ) {
                String str = c20460314v0.LJ;
                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) keyword, false, 2, (Object) null)) {
                    arrayList.add(LJJIZ(c20460314v0));
                } else {
                    Iterator it = StringsKt__StringsKt.split$default((CharSequence) IMInternalProxy.get().getContactService().LJJLIIIJJI(c20460314v0.LJ), new String[]{" "}, false, 0, 6, (Object) null).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (StringsKt__StringsJVMKt.startsWith((String) it.next(), keyword, true)) {
                            arrayList.add(LJJIZ(c20460314v0));
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIIJZLJL(AbstractC1859050yMu session) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(session, "session");
        boolean z = session instanceof GeneralNoticeSession;
        if (z) {
            GeneralNoticeSession generalNoticeSession = (GeneralNoticeSession) session;
            if (generalNoticeSession.LJJLIIIJJI() != null) {
                Integer numLJJJJZ = generalNoticeSession.LJJJJZ();
                if (numLJJJJZ != null) {
                    iIntValue = numLJJJJZ.intValue();
                } else {
                    iIntValue = 0;
                }
                C20461414vB.LIZLLL(iIntValue, 0L);
                AnonymousClass1561 anonymousClass1561LJJLIIIJJI = generalNoticeSession.LJJLIIIJJI();
                Intrinsics.checkNotNull(anonymousClass1561LJJLIIIJJI);
                List multiNoticeResultList = CollectionsKt__CollectionsJVMKt.listOf(anonymousClass1561LJJLIIIJJI);
                Intrinsics.checkNotNullParameter(multiNoticeResultList, "multiNoticeResultList");
                AnonymousClass1567.LIZ(null, multiNoticeResultList);
                return;
            }
        }
        if (z) {
            CrashlyticsWrapper.log(4, "NoticeServiceServiceImpl", "session listStruct is null");
        } else {
            CrashlyticsWrapper.log(4, "NoticeServiceServiceImpl", "session is not GeneralNoticeSession");
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIIZILJ(NotificationIndicator event) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap<Integer, Integer> map = event.LJ;
        if (map != null && !map.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue().intValue() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(MapsKt___MapsKt.toList(linkedHashMap), ", ", "{", "}", 0, null, AFLambdaS356S0000000_4.get$arr$(452), 24, null);
        } else {
            strJoinToString$default = "is empty";
        }
        C157A.LIZIZ("Get notificationIndicator\r\nmergeMap " + strJoinToString$default + "\r\ngroup = " + event.LIZ + "\r\ncount = " + event.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final int LJJIIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (Intrinsics.areEqual(sessionId, "interactive_session")) {
            return PlatformAbility.LIZIZ.getSocialNotice().LJJIIJZLJL();
        }
        if (Intrinsics.areEqual(sessionId, "fans_session")) {
            return PlatformAbility.LIZIZ.getSocialNotice().LJJJLL();
        }
        if (Intrinsics.areEqual(sessionId, "flame_session")) {
            return PlatformAbility.LIZIZ.getSocialNotice().LJJJZ();
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(sessionId, "general_notice_", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sessionId ");
            sb.append(sessionId);
            CrashlyticsWrapper.catchException(new IllegalArgumentException(StringBuilderCache.release(sb)));
            return -1;
        }
        try {
            String strSubstring = sessionId.substring(15, sessionId.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Integer.parseInt(strSubstring);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.not65", "ggridbsesid", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sessionId ");
            sb2.append(sessionId);
            CrashlyticsWrapper.catchException(new IllegalArgumentException(StringBuilderCache.release(sb2), e));
            return -2;
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIILLIIL(int i, BaseNotice notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        AnonymousClass1569.LIZJ(notice, i, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice> LJJIJIL(int r3, java.util.List<? extends com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice> r4, boolean r5) {
        /*
            r2 = this;
            if (r5 != 0) goto L5
            com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor r0 = X.C20460614v3.a
        L4:
            return r4
        L5:
            com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor r0 = X.C20460614v3.a
            if (r0 == 0) goto L4
            com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager r1 = r0.LIZIZ()
            if (r1 == 0) goto L4
            java.util.Set<java.lang.Integer> r0 = com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache.Companion.LIZIZ(r3)
            if (r0 != 0) goto L2a
            X.14v0 r0 = X.C20460314v0.LJIIIIZZ
            X.14v0 r0 = r1.LIZLLL(r3)
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r0 = X.C20461214v9.LIZ(r0)
            if (r0 == 0) goto L2a
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
        L27:
            if (r4 != 0) goto L4
            return r0
        L2a:
            r0 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notice.NoticeServiceServiceImpl.LJJIJIL(int, java.util.List, boolean):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIJ(Context context, String forwardId, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(forwardId, "forwardId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1754250vds legacy = platformAbility.getLegacy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detail/");
        sb.append(forwardId);
        C0MIK c0mikLJJIJIIJIL = legacy.LJJIJIIJIL(StringBuilderCache.release(sb));
        c0mikLJJIJIIJIL.LIZ.LIZ(0, "profile_enterprise_type");
        c0mikLJJIJIIJIL.LIZ.LIZIZ("cid", null);
        c0mikLJJIJIIJIL.LIZ.LIZIZ("refer", enterFrom);
        c0mikLJJIJIIJIL.LIZ.LIZIZ("video_from", "from_launch_forward");
        platformAbility.getLegacy().LJJIL((Activity) context, c0mikLJJIJIIJIL.LIZIZ());
    }
}
