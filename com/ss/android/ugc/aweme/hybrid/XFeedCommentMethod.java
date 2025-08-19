package com.ss.android.ugc.aweme.hybrid;

import X.C0KZ8;
import X.C1006140cBF;
import X.C1049900dJp;
import X.C1074290dxA;
import X.C1074300dxB;
import X.C16EP;
import X.C431101fG;
import Y.AActionS587S0100000_24;
import Y.AConsumerS106S0100000_19;
import Y.ARunnableS360S0100000_24;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class XFeedCommentMethod extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "sendComment";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, X.0dxB, java.lang.Object] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        final FragmentActivity fragmentActivity;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        final C1074290dxA c1074290dxA = new C1074290dxA();
        Aweme awemeById = null;
        c1074290dxA.LIZ = XCollectionsKt.optString(params, "aweme_id", "");
        c1074290dxA.LIZIZ = XCollectionsKt.optString(params, "comment_text", "");
        c1074290dxA.LIZLLL = XCollectionsKt.optString(params, "enter_from", "");
        XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(params, "track_params", null);
        if (xReadableMapOptMap != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            XKeyIterator xKeyIteratorKeyIterator = xReadableMapOptMap.keyIterator();
            while (xKeyIteratorKeyIterator.hasNextKey()) {
                String strNextKey = xKeyIteratorKeyIterator.nextKey();
                XDynamic xDynamic = xReadableMapOptMap.get(strNextKey);
                int i = C0KZ8.LIZ[xDynamic.getType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                linkedHashMap.put(strNextKey, xDynamic.asString());
                            }
                        } else {
                            linkedHashMap.put(strNextKey, String.valueOf(xDynamic.asDouble()));
                        }
                    } else {
                        linkedHashMap.put(strNextKey, String.valueOf(xDynamic.asBoolean()));
                    }
                } else {
                    linkedHashMap.put(strNextKey, String.valueOf(xDynamic.asInt()));
                }
            }
            c1074290dxA.LJ = linkedHashMap;
        }
        String strOptString = XCollectionsKt.optString(params, "sticker", "");
        if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
            try {
                c1074290dxA.LIZJ = (Emoji) new Gson().fromJson(strOptString, Emoji.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.xfe", "con1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        final ALambdaS497S0200000_24 aLambdaS497S0200000_24 = new ALambdaS497S0200000_24(this, callback, 113);
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null && !fragmentActivity.isFinishing() && (str = c1074290dxA.LIZ) != null && !StringsKt__StringsKt.isBlank(str) && ((((str2 = c1074290dxA.LIZIZ) != null && !StringsKt__StringsKt.isBlank(str2)) || c1074290dxA.LIZJ != null) && NetworkUtils.isNetworkAvailable(fragmentActivity))) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null) {
                awemeById = iAwemeServiceLJIJI.getAwemeById(c1074290dxA.LIZ);
            }
            PublishMobParam publishMobParam = new PublishMobParam();
            publishMobParam.LJIJI = c1074290dxA.LIZIZ;
            publishMobParam.LJ = awemeById;
            publishMobParam.LJIIJJI = c1074290dxA.LIZLLL;
            Map<String, String> map = c1074290dxA.LJ;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    publishMobParam.LJJZ.put(entry.getKey(), entry.getValue());
                }
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJLJLI(publishMobParam);
            InputContent inputContent = new InputContent();
            inputContent.LIZLLL(c1074290dxA.LIZJ);
            C1049900dJp c1049900dJp = new C1049900dJp();
            c1049900dJp.LIZ = c1074290dxA.LIZ;
            c1049900dJp.LJFF(c1074290dxA.LIZIZ);
            C1049900dJp c1049900dJp2 = c1049900dJp;
            c1049900dJp2.LIZLLL = new ArrayList();
            c1049900dJp2.LJII(inputContent);
            c1049900dJp2.LIZIZ(C16EP.LIZ(""));
            c1049900dJp2.getClass();
            c1049900dJp2.getClass();
            c1049900dJp2.LIZJ(C1006140cBF.LJI());
            C1049900dJp c1049900dJp3 = c1049900dJp2;
            c1049900dJp3.LJIIZILJ = true;
            final CommentPublishParameters commentPublishParametersLJI = c1049900dJp3.LJI();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? c1074300dxB = new C1074300dxB(fragmentActivity, new ALambdaS855S0100000_24(Observable.create(new ObservableOnSubscribe() { // from class: X.0dKg
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<Boolean> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    CommentPublishParameters commentPublishParameters = commentPublishParametersLJI;
                    Intrinsics.checkNotNull(commentPublishParameters);
                    commentServiceLLLL.LJJIJIIJIL(fragmentActivity2, commentPublishParameters, false, new InterfaceC1050410dKe() { // from class: X.0EsL
                        @Override // X.InterfaceC1050410dKe
                        public final void LIZJ() {
                        }

                        @Override // X.InterfaceC1050410dKe
                        public final void LIZIZ() {
                            it.onNext(Boolean.TRUE);
                        }

                        @Override // X.InterfaceC1050410dKe
                        public final void LIZ(Exception exc) {
                            String message;
                            if (exc != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("comment onPublishFailed ");
                            if (exc != null) {
                                message = exc.getMessage();
                            } else {
                                message = null;
                            }
                            sb.append(message);
                            Logger.e("jsb_sendComment", StringBuilderCache.release(sb));
                            it.onNext(Boolean.FALSE);
                        }
                    });
                }
            }).subscribeOn(Schedulers.io()).doFinally(new AActionS587S0100000_24(objectRef, 2)).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.hybrid.XFeedCommentMethod$sendComment$disposable$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    if (bool.booleanValue()) {
                        String str3 = c1074290dxA.LIZ;
                        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                            C431101fG.LIZ().storeBoolean(str3, true);
                        }
                        aLambdaS497S0200000_24.invoke(1);
                    } else {
                        aLambdaS497S0200000_24.invoke(0);
                    }
                    return Unit.INSTANCE;
                }
            }, 150), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.hybrid.XFeedCommentMethod$sendComment$disposable$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    aLambdaS497S0200000_24.invoke(0);
                    return Unit.INSTANCE;
                }
            }, 150)), 614));
            ThreadUtils.runOnUiThread(new ARunnableS360S0100000_24(c1074300dxB, 11));
            objectRef.element = c1074300dxB;
            return;
        }
        aLambdaS497S0200000_24.invoke(0);
    }
}
