package com.ss.android.ugc.aweme.trends.viewModel;

import X.C0JX7;
import X.C1335200kjz;
import X.InterfaceC1335220kk1;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IMusicAbilityService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICreativeUIKitService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.trends.network.TeenMusicInterceptor;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailApiRxKt;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailMusicCollectApiRx;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailMusicCollectBubbleDismissEvent;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.ugc.aweme.TrendsInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S0401100_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class TrendsDetailMusicCollectViewModel extends ViewModel {
    public Music a;
    public DuxPopover c;
    public TrendsDetail e;
    public final Map<String, Boolean> b = new LinkedHashMap();
    public TrendsDetailMusicCollectBubbleDismissEvent d = TrendsDetailMusicCollectBubbleDismissEvent.Default;

    public final Map<String, String> Yk1() {
        List<TrendsInfo> trendsInfos;
        TrendsInfo trendsInfo;
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TrendsDetail trendsDetail = this.e;
        if (trendsDetail != null && (trendsInfos = trendsDetail.getTrendsInfos()) != null && (trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos)) != null) {
            Long lValueOf = Long.valueOf(trendsInfo.id);
            if (lValueOf.longValue() != 0 && (string = lValueOf.toString()) != null) {
                linkedHashMap.put("trends_id", string);
            }
            String str = trendsInfo.title;
            if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                linkedHashMap.put("trends_name", str);
            }
            String str2 = trendsInfo.flashMobId;
            if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                linkedHashMap.put("flash_mob_id", str2);
            }
            String str3 = trendsInfo.flashMobTitle;
            if (str3 != null && (!StringsKt__StringsKt.isBlank(str3))) {
                linkedHashMap.put("flash_mob_title", str3);
            }
            linkedHashMap.put("trends_type", TrendsDetailMobUtils.LJI(trendsInfo));
            return linkedHashMap;
        }
        return linkedHashMap;
    }

    public final void Zk1(TrendsDetailMusicCollectBubbleDismissEvent event) {
        DuxPopover duxPopover;
        Intrinsics.checkNotNullParameter(event, "event");
        DuxPopover duxPopover2 = this.c;
        if (duxPopover2 != null && duxPopover2.isShowing()) {
            this.d = event;
            int i = C1335200kjz.LIZ[event.ordinal()];
            if ((i != 1 && i != 2 && i != 3) || (duxPopover = this.c) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    public final void bl1(Context context, String str) {
        int i;
        IInfoService iInfoServiceInfoService;
        ICreativeUIKitService iCreativeUIKitServiceUiKitService;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(((LinkedHashMap) this.b).get(str), Boolean.TRUE)) {
            i = R.string.__res_0x7f110fa1;
        } else {
            i = R.string.__res_0x7f111588;
        }
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iInfoServiceInfoService = iExternalService.infoService()) != null && (iCreativeUIKitServiceUiKitService = iInfoServiceInfoService.uiKitService()) != null) {
            iCreativeUIKitServiceUiKitService.showToast(context, i);
        }
    }

    public final void al1(View view, Context context, TrendsDetailActivityPageData trendsDetailActivityPageData, Music music, int i, InterfaceC1335220kk1 interfaceC1335220kk1) {
        String mid;
        String mid2;
        TrendsDetailMusicCollectApiRx trendsDetailMusicCollectApiRx;
        String mid3;
        Observable<BaseResponse> observableSubscribeOn;
        Observable<BaseResponse> observableObserveOn;
        String mid4;
        MusicModel musicModelConvertToMusicModel;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IMusicAbilityService iMusicAbilityService = (IMusicAbilityService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMusicAbilityService.class));
        if (iMusicAbilityService != null) {
            if (music != null) {
                musicModelConvertToMusicModel = music.convertToMusicModel();
            } else {
                musicModelConvertToMusicModel = null;
            }
            if (!iMusicAbilityService.LIZ(musicModelConvertToMusicModel, context, true)) {
                TrendsDetailMobUtils.LJIJ(music, trendsDetailActivityPageData, "save");
                return;
            }
        }
        if (!NetworkUtils.isNetworkAvailable(context)) {
            if (music != null) {
                mid4 = music.getMid();
            } else {
                mid4 = null;
            }
            bl1(context, mid4);
            return;
        }
        this.a = music;
        this.d = TrendsDetailMusicCollectBubbleDismissEvent.Default;
        Map<String, Boolean> map = this.b;
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        int i2 = !Intrinsics.areEqual(((LinkedHashMap) map).get(mid), Boolean.TRUE) ? 1 : 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TrendsDetailMusicCollectApiRx.LIZ.getClass();
        C0JX7 c0jx7 = (C0JX7) TrendsDetailApiRxKt.LIZ.getValue();
        if (c0jx7 != null && (trendsDetailMusicCollectApiRx = (TrendsDetailMusicCollectApiRx) c0jx7.creativeNetworkApi("https://aweme.snssdk.com", TrendsDetailMusicCollectApiRx.class, 1801, true, CollectionsKt__CollectionsJVMKt.listOf(new TeenMusicInterceptor()), null)) != null) {
            if (music != null) {
                mid3 = music.getMid();
            } else {
                mid3 = null;
            }
            Observable<BaseResponse> observableCollectMusic = trendsDetailMusicCollectApiRx.collectMusic(mid3, Integer.valueOf(i2), Integer.valueOf(i2), trendsDetailActivityPageData.getAwemeId());
            if (observableCollectMusic != null && (observableSubscribeOn = observableCollectMusic.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS1S0401100_28(interfaceC1335220kk1, this, music, view, jCurrentTimeMillis, i2, 0), 137), new AConsumerS115S0100000_28((Function1) new ALambdaS1S0401100_28(interfaceC1335220kk1, this, music, context, jCurrentTimeMillis, i2, 1), 137));
            }
        }
        Map<String, Boolean> map2 = this.b;
        if (music != null) {
            mid2 = music.getMid();
        } else {
            mid2 = null;
        }
        if (((Boolean) ((LinkedHashMap) map2).get(mid2)) != null) {
            interfaceC1335220kk1.LIZIZ(Boolean.valueOf(!r0.booleanValue()));
        }
    }
}
