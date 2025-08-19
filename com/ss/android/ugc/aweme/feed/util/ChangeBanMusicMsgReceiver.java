package com.ss.android.ugc.aweme.feed.util;

import X.C427410Gie;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.util.ChangeBanMusicMsgReceiver;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.websocket.ws.output.ReceivedMsgEvent;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ChangeBanMusicMsgReceiver {
    public Activity LIZ;

    public ChangeBanMusicMsgReceiver(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
    }

    @Subscribe
    public final void onReceivedMsgEvent(ReceivedMsgEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LJ == 20010 && event.LIZLLL == 1) {
            try {
                byte[] bArr = event.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(bArr, "getPayload(...)");
                final JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                final boolean zOptBoolean = jSONObject.optBoolean("success");
                final String strOptString = jSONObject.optString("item_id");
                final String strOptString2 = jSONObject.optString("original_vid");
                final String strOptString3 = jSONObject.optString("cover_url");
                final int iOptInt = jSONObject.optInt(Scene.SCENE_SERVICE);
                Gson gson = GsonHolder.LIZIZ().getGson();
                String strOptString4 = jSONObject.optString("new_music_info");
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                final EditMusicStruct editMusicStruct = (EditMusicStruct) gson.fromJson(strOptString4, EditMusicStruct.class);
                if (this.LIZ != null) {
                    IExternalService.Companion.loadPlugin().then(new Function1<LoadPluginScope, Unit>() { // from class: com.ss.android.ugc.aweme.feed.util.ChangeBanMusicMsgReceiver$onReceivedMsgEvent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(LoadPluginScope loadPluginScope) {
                            long j;
                            LoadPluginScope then = loadPluginScope;
                            Intrinsics.checkNotNullParameter(then, "$this$then");
                            if (C427410Gie.LIZ()) {
                                j = 2000;
                            } else {
                                j = 0;
                            }
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "ChangeBanMusicMsgReceiver$onReceivedMsgEvent$1$1_invoke");
                            final boolean z = zOptBoolean;
                            final ChangeBanMusicMsgReceiver changeBanMusicMsgReceiver = this;
                            final String str = strOptString;
                            final String str2 = strOptString3;
                            final EditMusicStruct editMusicStruct2 = editMusicStruct;
                            final JSONObject jSONObject2 = jSONObject;
                            final String str3 = strOptString2;
                            final int i = iOptInt;
                            transmitHandler.postDelayed(new Runnable() { // from class: X.0KUm
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String musicId;
                                    IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
                                    String str4 = "";
                                    if (z) {
                                        FragmentActivity fragmentActivity = (FragmentActivity) changeBanMusicMsgReceiver.LIZ;
                                        String str5 = str;
                                        String str6 = str2;
                                        EditMusicStruct editMusicStruct3 = editMusicStruct2;
                                        if (editMusicStruct3 != null && (musicId = editMusicStruct3.getMusicId()) != null) {
                                            str4 = musicId;
                                        }
                                        iAVPublishServicePublishService.showChangeBanMusiPublishSuccessPopwindow(fragmentActivity, str5, str6, str4);
                                        ChangeBanMusicMsgReceiver changeBanMusicMsgReceiver2 = changeBanMusicMsgReceiver;
                                        String str7 = str;
                                        Intrinsics.checkNotNull(str7);
                                        changeBanMusicMsgReceiver2.getClass();
                                        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str7);
                                        if (awemeById != null) {
                                            awemeById.setMusicEditStatus(3);
                                            AwemeService.LJIJI().LLIIIZ(awemeById);
                                        }
                                    } else {
                                        Gson gson2 = GsonHolder.LIZIZ().getGson();
                                        String strOptString5 = jSONObject2.optString("edit_original_audio_info");
                                        if (strOptString5 != null) {
                                            str4 = strOptString5;
                                        }
                                        EditOriginalAudioStruct editOriginalAudioStruct = (EditOriginalAudioStruct) GsonProtectorUtils.fromJson(gson2, str4, EditOriginalAudioStruct.class);
                                        EditMusicStruct editMusicStruct4 = editMusicStruct2;
                                        if (editMusicStruct4 != null) {
                                            iAVPublishServicePublishService.showChangeBanMusicPublishFailedPopwindow((FragmentActivity) changeBanMusicMsgReceiver.LIZ, str2, str, str3, editMusicStruct4, editOriginalAudioStruct, i);
                                        }
                                    }
                                    ChangeBanMusicMsgReceiver changeBanMusicMsgReceiver3 = changeBanMusicMsgReceiver;
                                    final String str8 = str;
                                    Intrinsics.checkNotNull(str8);
                                    changeBanMusicMsgReceiver3.getClass();
                                    if (C427410Gie.LIZ()) {
                                        Observable.create(new ObservableOnSubscribe() { // from class: X.024N
                                            @Override // io.reactivex.ObservableOnSubscribe
                                            public final void subscribe(ObservableEmitter<Aweme> it) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                try {
                                                    it.onNext(DetailFeedManager.LIZLLL(str8, ""));
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.uti.ChangeBanMusicMsgReceiver$updateAweme$disposeable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                                    it.onError(e);
                                                }
                                            }
                                        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS64S1000000_13(str8, 2), 37), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(275), 37));
                                    }
                                }
                            }, j);
                            return Unit.INSTANCE;
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.uti.cha84", "orec3mse", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
