package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C0W5I;
import X.C15JY;
import X.C15KD;
import Y.AConsumerS129S0100000_42;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.notification.IMPushSettingRepo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.schedulers.SingleScheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MessageTabPushBannerHandler {
    public static Disposable LIZLLL;
    public final List<C15JY> LIZ;
    public final List<C15JY> LIZIZ;
    public final List<C15JY> LIZJ;

    public static final class Companion {
        public static void LIZLLL() {
            ThreadPoolHelper.getScheduledExecutor().submit(new Runnable() { // from class: X.0kQQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1866710yZG.LJFF("notification_switch", MapsKt__MapsKt.hashMapOf(TuplesKt.to("to_status", "on"), TuplesKt.to("label", "im_private_push"), TuplesKt.to("enter_from", "out_app_notify_lync")));
                }
            });
            SingleScheduler singleScheduler = IMPushSettingRepo.LIZ;
            int iLIZIZ = 1;
            C0W5I c0w5iLIZIZ = IMPushSettingRepo.LIZIZ();
            if (c0w5iLIZIZ == null) {
                c0w5iLIZIZ = new C0W5I(null, null, null, null, null);
            }
            if (1 == null) {
                iLIZIZ = c0w5iLIZIZ.LIZIZ();
            }
            C0W5I c0w5i = new C0W5I(iLIZIZ, c0w5iLIZIZ.LIZ(), c0w5iLIZIZ.LIZJ(), c0w5iLIZIZ.LJ(), c0w5iLIZIZ.LIZLLL());
            ((LiveData) IMPushSettingRepo.LIZJ.getValue()).setValue(c0w5i);
            IMPushSettingRepo.LIZLLL(c0w5i, "clickBanner");
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "clickBanner set user setting success", null);
        }

        public static void LIZIZ(final String eventType) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            ThreadPoolHelper.getScheduledExecutor().submit(new Runnable() { // from class: X.15EL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HashMap map = new HashMap();
                    String str = eventType;
                    map.put("show_reason", "enter_message_tab_banner");
                    map.put("selection_type", "only_message");
                    map.put("guide_type", "banner");
                    map.put("event_type", str);
                    map.put("enter_from", "message");
                    C1866710yZG.LJFF("out_app_notify_guide", map);
                }
            });
        }

        public static void LIZJ(final Function2 function2) {
            Integer numLIZIZ;
            C0W5I c0w5iLIZIZ = IMPushSettingRepo.LIZIZ();
            if (c0w5iLIZIZ != null && (numLIZIZ = c0w5iLIZIZ.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
                Disposable disposable = MessageTabPushBannerHandler.LIZLLL;
                if (disposable != null) {
                    disposable.dispose();
                }
                UserSettingApi.LIZ.getClass();
                MessageTabPushBannerHandler.LIZLLL = C15KD.LIZIZ.setItem("im_private_push", 1, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.MessageTabPushBannerHandler$Companion$openPrivacyChatPush$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                        BaseResponse baseResponse2 = baseResponse;
                        Function2<BaseResponse, Throwable, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(baseResponse2, null);
                        }
                        return Unit.INSTANCE;
                    }
                }, 58), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.MessageTabPushBannerHandler$Companion$openPrivacyChatPush$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clickBanner set user setting error: ");
                        sb.append(th2);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        Function2<BaseResponse, Throwable, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(null, th2);
                        }
                        return Unit.INSTANCE;
                    }
                }, 58));
                return;
            }
            IMLog2.LIZJ(IMModuleTag.INNER_PUSH, "clickBanner user setting is open");
            if (function2 == null) {
                return;
            }
            function2.invoke(null, new AlreadyOpenException("already open"));
        }

        public static void LIZ(final String clickReason, final String clickType) {
            Intrinsics.checkNotNullParameter(clickReason, "clickReason");
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            ThreadPoolHelper.getScheduledExecutor().submit(new Runnable() { // from class: X.0bH2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1866710yZG.LJFF("message_tab_banner_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_reason", clickReason), TuplesKt.to("click_type", clickType)));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessageTabPushBannerHandler(List<? extends C15JY> mustSteps, List<? extends C15JY> prioritySteps) {
        Intrinsics.checkNotNullParameter(mustSteps, "mustSteps");
        Intrinsics.checkNotNullParameter(prioritySteps, "prioritySteps");
        this.LIZ = mustSteps;
        this.LIZIZ = prioritySteps;
        this.LIZJ = new ArrayList();
    }
}
