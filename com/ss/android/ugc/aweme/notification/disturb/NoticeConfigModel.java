package com.ss.android.ugc.aweme.notification.disturb;

import X.AbstractC1861480yQp;
import X.AnonymousClass1561;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C504840JkF;
import Y.AConsumerS90S0100000_2;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notification.disturb.NoticeConfigApi;
import com.ss.android.ugc.aweme.notification.disturb.NoticeConfigModel;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS27S0001000_12;
import kotlin.jvm.internal.ALambdaS5S1002000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NoticeConfigModel {
    public static final NoticeConfigApi LIZ = (NoticeConfigApi) PlatformAbility.LIZIZ.getNetwork().LIZ(NoticeConfigApi.class, "https://aweme.snssdk.com");
    public static Integer LIZIZ;

    @JvmStatic
    public static final Observable LIZ(int i) {
        NoticeConfigApi noticeConfigApi = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete_group_");
        sb.append(i);
        Observable<BaseResponse> observableObserveOn = noticeConfigApi.setItem(StringBuilderCache.release(sb), 1).doOnNext(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(155), 89)).doOnError(new AConsumerS90S0100000_2((Function1) AFLambdaS356S0000000_4.get$arr$(453), 89)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @JvmStatic
    public static final Observable LIZLLL(int i) {
        NoticeConfigApi noticeConfigApi = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide_group_");
        sb.append(i);
        Observable<BaseResponse> observableObserveOn = noticeConfigApi.setItem(StringBuilderCache.release(sb), 1).doOnNext(new AConsumerS90S0100000_2((Function1) new ALambdaS27S0001000_12(i, 3), 89)).doOnError(new AConsumerS90S0100000_2((Function1) AFLambdaS356S0000000_4.get$arr$(454), 89)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static void LJI(int i, String str) {
        AbstractC1861480yQp abstractC1861480yQpLJ = IMInternalProxy.get().getNoticeService().LJ(str);
        if (abstractC1861480yQpLJ != null && (abstractC1861480yQpLJ instanceof GeneralNoticeSessionInteract)) {
            AnonymousClass1561 anonymousClass1561 = ((GeneralNoticeSessionInteract) abstractC1861480yQpLJ).p;
            if (anonymousClass1561 != null) {
                anonymousClass1561.LJIILLIIL(Integer.valueOf(i));
            }
            IMInternalProxy.get().getNoticeService().LJI(abstractC1861480yQpLJ);
        }
    }

    @JvmStatic
    public static final Observable<BaseResponse> LIZIZ(int i, int i2) {
        NoticeConfigApi noticeConfigApi = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disturb_group_");
        sb.append(i);
        Observable<BaseResponse> observableObserveOn = noticeConfigApi.setItem(StringBuilderCache.release(sb), i2).doOnNext(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(157), 89)).doOnError(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(158), 89)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @JvmStatic
    public static final Observable<BaseResponse> LIZJ(int i, int i2, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        NoticeConfigApi noticeConfigApi = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disturb_group_");
        sb.append(i);
        Observable<BaseResponse> observableObserveOn = noticeConfigApi.setItem(StringBuilderCache.release(sb), i2).doOnNext(new AConsumerS90S0100000_2((Function1) new ALambdaS5S1002000_36(i, i2, sessionId, 0), 89)).doOnError(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(156), 89)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @JvmStatic
    public static final Observable<BaseResponse> LJ(int i, int i2, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        NoticeConfigApi noticeConfigApi = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pin_group_");
        sb.append(i);
        Observable<BaseResponse> observableObserveOn = noticeConfigApi.setItem(StringBuilderCache.release(sb), i2).doOnNext(new AConsumerS90S0100000_2((Function1) new ALambdaS5S1002000_36(i, i2, sessionId, 1), 89)).doOnError(new AConsumerS90S0100000_2((Function1) AFLambdaS356S0000000_4.get$arr$(455), 89)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @JvmStatic
    public static final Observable LJFF(final int i, final int i2, final String str, final String name, final boolean z) {
        int i3;
        Intrinsics.checkNotNullParameter(name, "name");
        IMModuleTag iMModuleTag = IMModuleTag.GENERAL_NOTICE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeConfigModel setUnsubscribe type=");
        sb.append(i);
        sb.append(", value=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(name);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (i2 == 0) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        Observable observableObserveOn = PlatformAbility.LIZIZ.getAwemeMain().v0(i3, str, i, name).doOnNext(new AConsumerS90S0100000_2((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.notification.disturb.NoticeConfigModel$setUnsubscribe$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                boolean z2;
                String str2;
                BaseResponse baseResponse2 = baseResponse;
                CrashlyticsWrapper.log(String.valueOf(baseResponse2));
                Activity activityLJ = C1740710vI2.LJ();
                if (activityLJ != null) {
                    boolean z3 = z;
                    int i4 = i2;
                    String str3 = name;
                    int i5 = i;
                    String str4 = str;
                    if (baseResponse2 != null && baseResponse2.error_code == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (z3) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            if (i4 == 1) {
                                sb2.append("已拒收“");
                                sb2.append(str3);
                                str2 = "”通知";
                            } else {
                                sb2.append("已恢复来自“");
                                sb2.append(str3);
                                str2 = "”的消息推送";
                            }
                            sb2.append(str2);
                            C1745020vOz.LJIIIIZZ(activityLJ, StringBuilderCache.release(sb2), 0, 12);
                        }
                        EventBusWrapper.post(new C504840JkF(i5, str4, i4));
                    } else {
                        C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 89)).doOnError(new AConsumerS90S0100000_2((Function1) AFLambdaS356S0000000_4.get$arr$(456), 89)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static void LJII(final int i, final int i2, final int i3, int i4, final String sessionID) {
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        if (i2 == 1) {
            NoticeManager.LJIIJ(i, 0, true);
            IMLog2.INSTANCE.getDelegate().logPostUnread(i, -1, "general notice set mute true");
            EventBusWrapper.post(new NotificationIndicator("NoticeConfigModel_updateNoticeSessionUnreadStyle", i, -1));
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0ya6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RedPointManager.y.LJJIIZ(i, i2);
                    NoticeConfigApi noticeConfigApi = NoticeConfigModel.LIZ;
                    NoticeConfigModel.LJI(i3, sessionID);
                }
            });
            return;
        }
        RedPointManager.y.LJJIIZ(i, i2);
        LJI(i3, sessionID);
        NoticeManager.LJIIJ(i, i4, true);
        IMLog2.INSTANCE.getDelegate().logPostUnread(i, i4, "general notice set mute false");
        EventBusWrapper.post(new NotificationIndicator("NoticeConfigModel_updateNoticeSessionUnreadStyle", i, i4));
    }
}
