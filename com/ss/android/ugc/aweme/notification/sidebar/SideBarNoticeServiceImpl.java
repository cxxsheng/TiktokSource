package com.ss.android.ugc.aweme.notification.sidebar;

import X.AnonymousClass0356;
import X.AnonymousClass1578;
import X.AnonymousClass1584;
import X.AnonymousClass1586;
import X.C00D5;
import X.C15AJ;
import X.C1857550yKU;
import X.C205079156k;
import X.C205091156w;
import X.C205093156y;
import X.C205094156z;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeFilterOptimizeSettings;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeSidebarHighlightExperiment;
import com.ss.android.ugc.aweme.notification.api.GeneralNoticeApi;
import com.ss.android.ugc.aweme.notification.api.model.GeneralNoticeCaptionResponse;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI;
import com.ss.android.ugc.aweme.notification.utils.BackToNotificationDetailWithTrace;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class SideBarNoticeServiceImpl implements ISideBarNoticeService {
    public static volatile SideBarNoticeServiceImpl LIZ;

    public static SideBarNoticeServiceImpl LJJI() {
        if (LIZ == null) {
            synchronized (SideBarNoticeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SideBarNoticeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LIZIZ() {
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        return AnonymousClass1584.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final Pair<Integer, Integer> LJIIL() {
        return C205093156y.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final List<Integer> LIZJ() {
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        return (List) ((LinkedHashMap) AnonymousClass1584.LJ).get("2");
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJI() {
        Keva keva = C205094156z.LIZ;
        C205094156z.LIZ.storeBoolean("key_sidebar_has_show_customer_tips", true);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LJIJJLI() {
        Keva keva = C205094156z.LIZ;
        return !C205094156z.LIZ.getBoolean("key_sidebar_has_show_customer_tips", false);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LJIL() {
        if (C205094156z.LIZ().length() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJII() {
        Keva keva = C205094156z.LIZ;
        Keva keva2 = C205094156z.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1857550yKU.LIZIZ());
        sb.append("_key_notice_sidebar_multi_list");
        keva2.storeString(StringBuilderCache.release(sb), "");
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LJIIIZ() {
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        NoticeCount noticeCountLJFF = AnonymousClass1584.LJFF(801);
        if (noticeCountLJFF == null || C205093156y.LIZJ(noticeCountLJFF) != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LJIILJJIL() {
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        NoticeCount noticeCountLJFF = AnonymousClass1584.LJFF(AnonymousClass0356.LIZIZ);
        if (noticeCountLJFF != null) {
            return C205091156w.LIZIZ(noticeCountLJFF, null);
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LJIILLIIL() {
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        NoticeCount noticeCountLJFF = AnonymousClass1584.LJFF(AnonymousClass0356.LIZIZ);
        if (noticeCountLJFF != null && C205093156y.LIZJ(noticeCountLJFF) == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LJIJI() {
        if (!C00D5.LIZ) {
            return 0;
        }
        Pair pairLIZIZ = C205093156y.LIZIZ();
        if (((Number) pairLIZIZ.getFirst()).intValue() != 2) {
            return 0;
        }
        return ((Number) pairLIZIZ.getSecond()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LIZ() {
        IMLog.i("sidebar notice fetch notice caption");
        List<C205079156k> list = C205093156y.LIZ;
        if (!((Boolean) GeneralNoticeSidebarHighlightExperiment.LIZ.getValue()).booleanValue()) {
            IMLog.i("sidebar notice not hit caption exp");
        } else {
            if (((Number) C205093156y.LIZIZ().getSecond()).intValue() <= 0) {
                IMLog.i("sidebar notice has no count, skip fetch caption");
                return;
            }
            IMLog.i("sidebar notice fetch notice caption");
            GeneralNoticeApi.LIZ.getClass();
            ((GeneralNoticeApi) PlatformAbility.LIZIZ.getNetwork().LIZ(GeneralNoticeApi.class, "https://aweme.snssdk.com")).fetchCaption(AnonymousClass0356.LIZIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<GeneralNoticeCaptionResponse>() { // from class: X.158X
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    IMLog.i("sidebar notice fetch caption info failed");
                }

                @Override // io.reactivex.Observer
                public final void onNext(GeneralNoticeCaptionResponse generalNoticeCaptionResponse) {
                    String str;
                    Long lLIZ;
                    String strLIZIZ;
                    GeneralNoticeCaptionResponse response = generalNoticeCaptionResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sidebar notice caption info: ");
                    sb.append(response.getNotice());
                    sb.append(", logid: ");
                    BaseResponse.ServerTimeExtra serverTimeExtra = response.extra;
                    Long lLIZ2 = null;
                    if (serverTimeExtra != null) {
                        str = serverTimeExtra.logid;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    IMLog.i(StringBuilderCache.release(sb));
                    C965960b8R notice = response.getNotice();
                    if (notice != null) {
                        lLIZ = notice.LIZ();
                    } else {
                        lLIZ = null;
                    }
                    long j = C205094156z.LIZ.getLong("key_sidebar_notice_last_caption_nid", 0L);
                    if (lLIZ != null && lLIZ.longValue() == j) {
                        IMLog.i("sidebar notice caption is null or has shown");
                        return;
                    }
                    C783640Uhr caption = response.getCaption();
                    if (caption != null && caption.LIZIZ() != null && caption.LIZ() != null) {
                        C783650Uhs c783650Uhs = new C783650Uhs(caption.LIZ(), caption.LIZIZ(), caption.LIZLLL(), caption.LIZJ());
                        InterfaceC1865840yXr awemeMain = PlatformAbility.LIZIZ.getAwemeMain();
                        if (notice != null) {
                            strLIZIZ = notice.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        C965960b8R notice2 = response.getNotice();
                        if (notice2 != null) {
                            lLIZ2 = notice2.LIZ();
                        }
                        awemeMain.r0(c783650Uhs, strLIZIZ, lLIZ2, new ALambdaS872S0100000_41(response, 197));
                        return;
                    }
                    IMLog.i("sidebar notice no caption info");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LIZLLL() {
        long jLongValue;
        int iLIZIZ;
        long jLongValue2 = 0;
        if (C205093156y.LIZIZ == null) {
            Keva keva = C205094156z.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1857550yKU.LIZIZ());
            sb.append("_key_notice_last_enter_sidebar_ecom_list");
            if (keva.getLong(StringBuilderCache.release(sb), 0L) != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1857550yKU.LIZIZ());
                sb2.append("_key_notice_last_enter_sidebar_ecom_list");
                C205093156y.LIZIZ = Long.valueOf(keva.getLong(StringBuilderCache.release(sb2), 0L));
            }
        }
        Long l = C205093156y.LIZIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        NoticeCount noticeCountLJFF = AnonymousClass1584.LJFF(801);
        if (noticeCountLJFF != null) {
            iLIZIZ = C205091156w.LIZIZ(noticeCountLJFF, null);
            Long latestTime = noticeCountLJFF.getLatestTime();
            if (latestTime != null) {
                jLongValue2 = latestTime.longValue();
            }
        } else {
            iLIZIZ = 0;
        }
        if (jLongValue >= jLongValue2) {
            return 0;
        }
        return iLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJIILIIL() {
        Long lValueOf;
        List<C205079156k> list = C205093156y.LIZ;
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        NoticeCount noticeCountLJFF = AnonymousClass1584.LJFF(801);
        if (noticeCountLJFF == null || (lValueOf = noticeCountLJFF.getLatestTime()) == null) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
        }
        C205093156y.LIZIZ = lValueOf;
        Keva keva = C205094156z.LIZ;
        Long l = C205093156y.LIZIZ;
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        Keva keva2 = C205094156z.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1857550yKU.LIZIZ());
        sb.append("_key_notice_last_enter_sidebar_ecom_list");
        keva2.storeLong(StringBuilderCache.release(sb), jLongValue);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final Pair<Integer, Integer> LJIJ() {
        Object next;
        List<C205079156k> list = C205093156y.LIZ;
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        List list2 = (List) ((LinkedHashMap) AnonymousClass1584.LIZIZ).get(ProfileManager.VERSION);
        if (list2 == null) {
            return new Pair<>(0, 0);
        }
        Iterator it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((NoticeCount) next).getGroup() == AnonymousClass0356.LIZIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NoticeCount noticeCount = (NoticeCount) next;
        if (noticeCount == null) {
            return new Pair<>(0, 0);
        }
        if (C205093156y.LIZJ(noticeCount) == 2) {
            return new Pair<>(2, Integer.valueOf(C205091156w.LIZIZ(noticeCount, null)));
        }
        return new Pair<>(1, Integer.valueOf(C205091156w.LIZIZ(noticeCount, null)));
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJIJJ() {
        long jLongValue;
        List<C205079156k> list = C205093156y.LIZ;
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        List list2 = (List) ((LinkedHashMap) AnonymousClass1584.LIZIZ).get(ProfileManager.VERSION);
        long j = 0;
        if (list2 != null) {
            Iterator it = list2.iterator();
            j = 0;
            while (it.hasNext()) {
                Long latestTime = ((NoticeCount) it.next()).getLatestTime();
                if (latestTime != null) {
                    jLongValue = latestTime.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jLongValue > j) {
                    j = jLongValue;
                }
            }
        }
        C205093156y.LIZJ = Long.valueOf(j);
        Keva keva = C205094156z.LIZ;
        Long l = C205093156y.LIZJ;
        Intrinsics.checkNotNull(l);
        long jLongValue2 = l.longValue();
        Keva keva2 = C205094156z.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1857550yKU.LIZIZ());
        sb.append("_key_notice_last_clear_outer_sidebar_dot_time");
        keva2.storeLong(StringBuilderCache.release(sb), jLongValue2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJ() {
        NoticeCount noticeCount;
        Object next;
        List<NoticeCount> items;
        Object next2;
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        int i = AnonymousClass0356.LIZIZ;
        List list = (List) ((LinkedHashMap) AnonymousClass1584.LIZIZ).get(ProfileManager.VERSION);
        NoticeCount noticeCount2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (((NoticeCount) next2).getGroup() == i) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            noticeCount = (NoticeCount) next2;
        } else {
            noticeCount = null;
        }
        AnonymousClass1584.LIZIZ(noticeCount);
        Iterator<T> it2 = AnonymousClass1584.LIZJ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (Intrinsics.areEqual(String.valueOf(((SceneNoticeCount) next).getScene()), ProfileManager.VERSION)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SceneNoticeCount sceneNoticeCount = (SceneNoticeCount) next;
        if (sceneNoticeCount != null && (items = sceneNoticeCount.getItems()) != null) {
            Iterator<T> it3 = items.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next3 = it3.next();
                if (((NoticeCount) next3).getGroup() == i) {
                    noticeCount2 = next3;
                    break;
                }
            }
            noticeCount2 = noticeCount2;
        }
        AnonymousClass1584.LIZIZ(noticeCount2);
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "SceneNoticeRedPointProcessor_clearUnreadAndNotify", MapsKt__MapsKt.mapOf(TuplesKt.to("group", String.valueOf(i)), TuplesKt.to(Scene.SCENE_SERVICE, ProfileManager.VERSION)));
        EventBusWrapper.post(new AnonymousClass1586());
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LJFF() {
        NoticeCount noticeCountLJFF;
        Object obj;
        Object next;
        List<NoticeCount> items;
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        int i = AnonymousClass0356.LIZIZ;
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        IMLog2.LJIIJ(iMModuleTag, "SceneNoticeRedPointProcessor_getRealNoticeCount", MapsKt__MapsKt.mapOf(TuplesKt.to("group", String.valueOf(i)), TuplesKt.to(Scene.SCENE_SERVICE, ProfileManager.VERSION), TuplesKt.to("reach", String.valueOf(platformAbility.getAwemeMain().Y()))));
        if (platformAbility.getAwemeMain().Y()) {
            Iterator<T> it = AnonymousClass1584.LIZJ.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(String.valueOf(((SceneNoticeCount) next).getScene()), ProfileManager.VERSION)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SceneNoticeCount sceneNoticeCount = (SceneNoticeCount) next;
            if (sceneNoticeCount != null && (items = sceneNoticeCount.getItems()) != null) {
                Iterator<T> it2 = items.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((NoticeCount) next2).getGroup() == i) {
                        obj = next2;
                        break;
                    }
                }
                noticeCountLJFF = (NoticeCount) obj;
            }
            return 0;
        }
        noticeCountLJFF = AnonymousClass1584.LJFF(i);
        if (noticeCountLJFF != null) {
            return noticeCountLJFF.getCount();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LJIIZILJ() {
        boolean z;
        List<String> listMutableListOf;
        if (((Number) SidebarNoticeCustomerSetting.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getAwemeMain().n0();
            platformAbility.getAwemeMain().x0();
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("customer_service", "notification_module");
        } else {
            PlatformAbility.LIZIZ.getAwemeMain().x0();
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("notification_module");
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (PlatformAbility.LIZIZ.getAwemeMain().findBusinessIdsFromCacheData(listMutableListOf)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sidebar notice report exp：");
            Lazy lazy = SideBarNoticeExperiment.LIZLLL;
            sb.append(((Number) lazy.getValue()).intValue());
            IMLog.i(StringBuilderCache.release(sb));
            return ((Number) lazy.getValue()).intValue();
        }
        IMLog.i("sidebar notice report exp：0");
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final View LJIILL(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        List<C205079156k> list = C205093156y.LIZ;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new AnonymousClass1578(context);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJIIIIZZ(final int[] currentFormArray) {
        Intrinsics.checkNotNullParameter(currentFormArray, "currentFormArray");
        boolean z = C15AJ.LIZ;
        if (!TiktokSkinHelper.isNightMode() && C15AJ.LIZ) {
            Nita nita = Nita.INSTANCE;
            nita.getClass();
            Nita.LJ(null, "notification_detail");
            if (!nita.hasNitaView("notification_detail")) {
                nita.addNitaView(new AbsGlobalNitaView() { // from class: X.15AI
                    @Override // com.bytedance.nita.api.INitaView
                    public final int theme() {
                        return 0;
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "notification_detail";
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final NitaSchdulerType schdulerType() {
                        return NitaSchdulerType.AT_ONCE;
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final NitaViewFactory viewFactory() {
                        return C1300930jqi.LIZ;
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        int[] iArr;
                        boolean z2 = C15AJ.LIZ;
                        int[] iArr2 = {R.layout.__res_0x7f0d0549, R.layout.__res_0x7f0d212b, R.layout.__res_0x7f0d22b0, R.layout.__res_0x7f0d270e, R.layout.__res_0x7f0d3774};
                        if (GeneralNoticeFilterOptimizeSettings.LIZ()) {
                            iArr = new int[]{R.layout.__res_0x7f0d04f0, R.layout.__res_0x7f0d04f8, R.layout.__res_0x7f0d04f8, R.layout.__res_0x7f0d04f8, R.layout.__res_0x7f0d04f8};
                        } else {
                            iArr = new int[]{R.layout.__res_0x7f0d04f0, R.layout.__res_0x7f0d051d, R.layout.__res_0x7f0d051d, R.layout.__res_0x7f0d051d, R.layout.__res_0x7f0d051d, R.layout.__res_0x7f0d051d};
                        }
                        int[] formArray = currentFormArray;
                        Intrinsics.checkNotNullParameter(formArray, "formArray");
                        int length = formArray.length;
                        int[] iArr3 = new int[length];
                        int length2 = formArray.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length2) {
                            int i3 = formArray[i];
                            GeneralNoticeContentUI.Companion.getClass();
                            iArr3[i2] = C15AM.LIZ(i3);
                            i++;
                            i2++;
                        }
                        int[] iArr4 = new int[iArr.length + 5 + length];
                        ArraysKt.copyInto$default(iArr2, iArr4, 0, 0, 0, 12, (Object) null);
                        int[] iArr5 = iArr;
                        ArraysKt.copyInto$default(iArr5, iArr4, 5, 0, 0, 12, (Object) null);
                        ArraysKt.copyInto$default(iArr3, iArr4, iArr5.length + 5, 0, 0, 12, (Object) null);
                        return iArr4;
                    }
                });
            }
            nita.preCreateView("notification_detail", 1, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJIIJ(int i) {
        int i2;
        BackToNotificationDetailWithTrace.Companion.getClass();
        switch (i) {
            case 1:
                i2 = 1;
                break;
            case 2:
                i2 = 2;
                break;
            case 3:
                i2 = 3;
                break;
            case 4:
                i2 = 4;
                break;
            case 5:
                i2 = 5;
                break;
            case 6:
                i2 = 6;
                break;
            default:
                i2 = 0;
                break;
        }
        BackToNotificationDetailWithTrace.enterFrom = i2;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJJ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sidebar_notice", String.valueOf(LJIIZILJ()));
            ((HashMap) map).put("client_ab_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.si.sid6", "apsid2expp", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a3  */
    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(android.content.Context r37, int r38, java.lang.String r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.sidebar.SideBarNoticeServiceImpl.LJIIJJI(android.content.Context, int, java.lang.String, java.lang.String):void");
    }
}
