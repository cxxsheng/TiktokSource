package com.bytedance.android.livesdk.microom.enhance;

import X.AnonymousClass0282;
import X.C04YE;
import X.C04YG;
import X.C06W6;
import X.C06WB;
import X.C1621630sBy;
import X.C1687606cR;
import X.C1713006gX;
import X.C941030aUE;
import X.InterfaceC918970Zue;
import X.RunnableC1688606cb;
import X.RunnableC1688806cd;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.microom.enhance.NormalRoomMicListWidget;
import com.bytedance.android.livesdk.microom.enhance.NormalRoomMicListWidget$doWithAnimation$1;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS18S0001000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class NormalRoomMicListWidget extends RowRecyclableWidget implements C06W6, Observer<KVData> {
    public View a;
    public TextView b;
    public View c;
    public View d;
    public Room f;
    public Disposable h;
    public final int e = 60;
    public CompositeDisposable g = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3fc6;
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.g.clear();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    public final String Ig() {
        IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isMicRoom(this.f)) {
            return "carousel_room";
        }
        return "personal_room";
    }

    public final float Jg() {
        float fMeasureText;
        TextPaint paint;
        String string;
        CharSequence text;
        float fLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(16);
        TextView textView = this.b;
        if (textView != null && (paint = textView.getPaint()) != null) {
            TextView textView2 = this.b;
            if (textView2 == null || (text = textView2.getText()) == null || (string = text.toString()) == null) {
                string = "";
            }
            fMeasureText = paint.measureText(string);
        } else {
            fMeasureText = 0.0f;
        }
        return fLJIIJ + fMeasureText;
    }

    public final void Kg() {
        long j;
        Boolean bool;
        Object objCreateFailure;
        C06WB c06wb;
        Room room = this.f;
        if (room != null && (c06wb = room.officialChannelExtraInfo) != null) {
            j = c06wb.LIZ;
        } else {
            j = 0;
        }
        long j2 = 1000;
        final long jCurrentTimeMillis = j - (LiveNtpUtil.currentTimeMillis() / j2);
        if (jCurrentTimeMillis > this.e) {
            Object[] objArr = new Object[1];
            try {
                objCreateFailure = new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date(j2 * j));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.mic1.enh1.nor13", "gsstti", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                objCreateFailure = "";
            }
            objArr[0] = objCreateFailure;
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a7bd, objArr);
            Intrinsics.checkNotNull(strLJJIIJ);
            uh(strLJJIIJ);
            Runnable runnable = new Runnable() { // from class: com.bytedance.android.livesdk.microom.enhance.NormalRoomMicListWidget$startShowBeginTime$action$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RxUtilKt.LIZIZ(Observable.timer(jCurrentTimeMillis - this.e, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 830), 531)), this.g);
                }
            };
            View view = this.a;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new NormalRoomMicListWidget$doWithAnimation$1(true, this, true, runnable));
            }
        } else if (5 <= jCurrentTimeMillis) {
            String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a7be, Long.valueOf(jCurrentTimeMillis));
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getCountDownString(...)");
            uh(strLJJIIJ2);
            RunnableC1688806cd runnableC1688806cd = new RunnableC1688806cd(jCurrentTimeMillis, this);
            View view2 = this.a;
            if (view2 != null) {
                TimonTransmit.android_view_View_post(view2, new NormalRoomMicListWidget$doWithAnimation$1(true, this, true, runnableC1688806cd));
            }
        } else {
            View view3 = this.d;
            if (view3 != null) {
                view3.setBackgroundDrawable(null);
            }
            RunnableC1688606cb runnableC1688606cb = new RunnableC1688606cb(this);
            View view4 = this.a;
            if (view4 != null) {
                TimonTransmit.android_view_View_post(view4, new NormalRoomMicListWidget$doWithAnimation$1(true, this, false, runnableC1688606cb));
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null && bool.booleanValue()) {
            RxUtilKt.LIZIZ(C1687606cR.LIZ(this.dataCenter).h.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 828), 531)), this.g);
        }
    }

    public final void uh(String str) {
        View view;
        View view2 = this.d;
        if ((view2 == null || view2.getBackground() == null) && (view = this.d) != null) {
            view.setBackgroundDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086f0b));
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = this.contentView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_w_res_0x7f0a9ec0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.contentView;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e9s);
        } else {
            textView = null;
        }
        this.b = textView;
        View view3 = this.contentView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.e9r);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view4 = this.contentView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.x_t_res_0x7f0a9ebd);
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    @Override // X.C06W6
    public final void Lb(Room room) {
        Long lValueOf;
        C06WB c06wb;
        C06WB c06wb2;
        C06WB c06wb3;
        Long lValueOf2;
        C06WB c06wb4;
        C06WB c06wb5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh st:");
        String str = null;
        if (room != null && (c06wb5 = room.officialChannelExtraInfo) != null) {
            lValueOf = Long.valueOf(c06wb5.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        String s = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(s, "s");
        this.g.clear();
        Room room2 = this.f;
        if (room2 != null && (c06wb3 = room2.officialChannelExtraInfo) != null) {
            if (room != null && (c06wb4 = room.officialChannelExtraInfo) != null) {
                lValueOf2 = Long.valueOf(c06wb4.LIZ);
            } else {
                lValueOf2 = null;
            }
            Intrinsics.checkNotNull(lValueOf2);
            c06wb3.LIZ = lValueOf2.longValue();
        }
        Room room3 = this.f;
        if (room3 != null && (c06wb = room3.officialChannelExtraInfo) != null) {
            if (room != null && (c06wb2 = room.officialChannelExtraInfo) != null) {
                str = c06wb2.LIZIZ;
            }
            Intrinsics.checkNotNull(str);
            c06wb.LIZIZ = str;
        }
        Kg();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.04YE, X.06ca] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.g = new CompositeDisposable();
        View view = this.c;
        if (view != null) {
            LayoutParamExtensionsKt.LJIILL(view, 0);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_mic_room_anchor_status", this);
        }
        final ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 829);
        ?? r5 = new C04YE() { // from class: X.06ca
            @Override // X.C04YE, io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Function1<Room, Unit> function1 = aLambdaS887S0100000_3;
                Intrinsics.checkNotNull(obj);
                function1.invoke(obj);
            }
        };
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null) {
            Room value = roomContextLIZLLL.getInteractionDataPrepared().getValue();
            if (value != null) {
                r5.accept(value);
            } else {
                ((InterfaceC918970Zue) roomContextLIZLLL.getInteractionDataPrepared().onValueChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2((C04YE) r5, (C04YE<Room>) 145), 531));
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num;
        RoomRetrofitApi roomRetrofitApi;
        long id;
        Observable<C941030aUE<Room>> observableObserveOn;
        Observable<C941030aUE<Room>> observableSubscribeOn;
        Disposable disposableSubscribe;
        KVData kvData = (KVData) obj;
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        if (Intrinsics.areEqual(kvData.getKey(), "cmd_mic_room_anchor_status") && (num = (Integer) kvData.getData(0)) != null && num.intValue() == 3 && this.f != null) {
            C1713006gX.LIZLLL().getClass();
            LiveClient liveClient = LiveClient.get();
            if (liveClient != null && (roomRetrofitApi = (RoomRetrofitApi) liveClient.getService(RoomRetrofitApi.class)) != null) {
                Room room = this.f;
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                Observable<C941030aUE<Room>> roomInfoByScene = roomRetrofitApi.getRoomInfoByScene(id, "ofchannel_anchor_room");
                if (roomInfoByScene != null && (observableObserveOn = roomInfoByScene.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null && (disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 827), 531), new AConsumerS91S0100000_3((Function1) AFLambdaS354S0000000_2.get$arr$(83), 531))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.g);
                }
            }
        }
    }

    public static void Lg(String str, boolean z) {
        String str2;
        if (str != null && str.length() > 0) {
            if (z) {
                str2 = "anchor";
            } else {
                str2 = "audience";
            }
            String strLIZ = AnonymousClass0282.LIZ(str, "user_identity", str2);
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                ActivityUtil.LIZ.getClass();
                iBaseLiveActionHandler.handle(ActivityUtil.LIZLLL(), strLIZ);
            }
        }
    }

    public final void th(int i, int i2, final boolean z) {
        Disposable disposable;
        TextView textView = this.b;
        if (textView != null) {
            LayoutParamExtensionsKt.LJIILL(textView, -2);
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.h) != null) {
            disposable.dispose();
        }
        Observable.interval(1L, TimeUnit.SECONDS).map(new AFunctionS439S0100000_3((Function1) new ALambdaS18S0001000_1(i, 3), 35)).take(i2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new io.reactivex.Observer<Long>() { // from class: X.06cZ
            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                NormalRoomMicListWidget normalRoomMicListWidget = this.a;
                View view = normalRoomMicListWidget.d;
                if (view != null) {
                    view.setBackgroundDrawable(null);
                }
                RunnableC1688606cb runnableC1688606cb = new RunnableC1688606cb(normalRoomMicListWidget);
                View view2 = normalRoomMicListWidget.a;
                if (view2 != null) {
                    TimonTransmit.android_view_View_post(view2, new NormalRoomMicListWidget$doWithAnimation$1(true, normalRoomMicListWidget, false, runnableC1688606cb));
                }
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                NormalRoomMicListWidget normalRoomMicListWidget = this.a;
                normalRoomMicListWidget.h = d;
                normalRoomMicListWidget.g.add(d);
            }

            @Override // io.reactivex.Observer
            public final void onNext(Long l) {
                String strLJJIIJ;
                long jLongValue = l.longValue();
                NormalRoomMicListWidget normalRoomMicListWidget = this.a;
                boolean z2 = z;
                normalRoomMicListWidget.getClass();
                if (z2) {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a7bf, Long.valueOf(jLongValue));
                } else {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a7be, Long.valueOf(jLongValue));
                }
                Intrinsics.checkNotNull(strLJJIIJ);
                normalRoomMicListWidget.uh(strLJJIIJ);
            }
        });
    }
}
