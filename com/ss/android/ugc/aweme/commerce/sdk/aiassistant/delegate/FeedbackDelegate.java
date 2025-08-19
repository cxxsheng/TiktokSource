package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate;

import X.C2324421Frx;
import X.C2324781FsX;
import X.C2324911Fsk;
import X.C2324921Fsl;
import X.C2324971Fsq;
import X.C2324991Fss;
import X.C2325001Fst;
import X.C2325021Fsv;
import X.C2325861FuH;
import X.C550160Lb9;
import X.InterfaceC1101290eei;
import X.InterfaceC2324981Fsr;
import X.InterfaceC2325031Fsw;
import X.InterfaceC2325041Fsx;
import X.InterfaceC2325711Fu2;
import X.InterfaceC2326081Fud;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.data.ChatReceiveFeedbackStatus;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS71S1300000_44;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FeedbackDelegate implements InterfaceC2324981Fsr {
    public final ShoppingGuideViewModel a;
    public final C2324421Frx b;
    public final InterfaceC2325041Fsx c;
    public final InterfaceC2325711Fu2 d;
    public final int e;

    public final void LIZ(SubmitFeedBackRequestData submitFeedBackRequestData) {
        this.d.postSubmitFeedback(submitFeedBackRequestData).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44((Function1) AFLambdaS410S0000000_50.get$arr$(56), 21), new AConsumerS131S0100000_44((Function1) AFLambdaS383S0000000_25.get$arr$(282), 21));
    }

    public final void LIZIZ(C2324971Fsq c2324971Fsq, ChatReceiveFeedbackStatus clickStatus) {
        C2324421Frx c2324421Frx = this.b;
        String messageId = c2324971Fsq.LJI;
        String positiveText = c2324971Fsq.LJII;
        String negativeText = c2324971Fsq.LJIIIIZZ;
        long j = c2324971Fsq.LJIIJ;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        Intrinsics.checkNotNullParameter(clickStatus, "clickStatus");
        C2324971Fsq c2324971Fsq2 = new C2324971Fsq(messageId, positiveText, negativeText, clickStatus, j);
        c2324971Fsq2.LJFF = c2324971Fsq.LJFF;
        c2324421Frx.LJIIIIZZ(c2324971Fsq, c2324971Fsq2);
        this.c.LIZLLL(c2324971Fsq.LJIIJ, new ALambdaS272S0300000_50(clickStatus, this, c2324971Fsq, 4));
    }

    @Override // X.InterfaceC2324851Fse
    public final void F1(View v, C2324971Fsq data) {
        C2324911Fsk c2324911Fsk;
        C2324911Fsk c2324911Fsk2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        C2325001Fst c2325001FstLIZIZ;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = v.getContext();
        EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
        ecomModuleClickEvent.LJI = "dislike";
        C2324921Fsl c2324921Fsl = data.LJFF;
        String str8 = null;
        if (c2324921Fsl != null) {
            c2324911Fsk = c2324921Fsl.LIZ;
        } else {
            c2324911Fsk = null;
        }
        ecomModuleClickEvent.LJIIL = c2324911Fsk;
        ecomModuleClickEvent.LJFF = "feed_back";
        ecomModuleClickEvent.LJ = "button";
        ecomModuleClickEvent.LIZJ(this.a, null, null);
        if (data.LJIIIZ == ChatReceiveFeedbackStatus.NEGATIVE) {
            LIZIZ(data, ChatReceiveFeedbackStatus.UN_CLICK);
            return;
        }
        C2324921Fsl c2324921Fsl2 = data.LJFF;
        if (c2324921Fsl2 != null) {
            c2324911Fsk2 = c2324921Fsl2.LIZ;
        } else {
            c2324911Fsk2 = null;
        }
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = C2325021Fsv.LIZ(this.a);
        if (interfaceC2325031FswLIZ != null && (c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ()) != null) {
            str = c2325001FstLIZIZ.LIZ;
            str2 = c2325001FstLIZIZ.LIZJ;
            str3 = c2325001FstLIZIZ.LIZLLL;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        ShoppingGuideViewModel shoppingGuideViewModel = this.a;
        C2324921Fsl c2324921Fsl3 = data.LJFF;
        String str9 = data.LJI;
        if (c2324911Fsk2 != null) {
            str8 = c2324911Fsk2.LJFF;
            str4 = c2324911Fsk2.LJIIL;
            str5 = c2324911Fsk2.LIZ;
            str6 = c2324911Fsk2.LJIIJJI;
            str7 = c2324911Fsk2.LJIIIIZZ;
        } else {
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
        }
        SmartRouter.buildRoute(context, C2324991Fss.LIZ(shoppingGuideViewModel, context, c2324921Fsl3, str9, str8, str4, str5, str6, str7, str, str2, str3, String.valueOf(this.e), data.LJIIJ)).open();
    }

    @Override // X.InterfaceC2324851Fse
    public final void y0(View v, C2324971Fsq data) {
        C2324911Fsk c2324911Fsk;
        C2324911Fsk c2324911Fsk2;
        String str;
        String str2;
        String str3;
        C2325001Fst c2325001FstLIZIZ;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(data, "data");
        v.getContext();
        EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
        ecomModuleClickEvent.LJI = "like";
        C2324921Fsl c2324921Fsl = data.LJFF;
        String str4 = null;
        if (c2324921Fsl != null) {
            c2324911Fsk = c2324921Fsl.LIZ;
        } else {
            c2324911Fsk = null;
        }
        ecomModuleClickEvent.LJIIL = c2324911Fsk;
        ecomModuleClickEvent.LJFF = "feed_back";
        ecomModuleClickEvent.LJ = "button";
        ecomModuleClickEvent.LIZJ(this.a, null, null);
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus = data.LJIIIZ;
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus2 = ChatReceiveFeedbackStatus.POSITIVE;
        if (chatReceiveFeedbackStatus == chatReceiveFeedbackStatus2) {
            LIZIZ(data, ChatReceiveFeedbackStatus.UN_CLICK);
            return;
        }
        C2324921Fsl c2324921Fsl2 = data.LJFF;
        if (c2324921Fsl2 != null) {
            c2324911Fsk2 = c2324921Fsl2.LIZ;
        } else {
            c2324911Fsk2 = null;
        }
        LIZIZ(data, chatReceiveFeedbackStatus2);
        ShoppingGuideViewModel shoppingGuideViewModel = this.a;
        Context context = v.getContext();
        if (c2324911Fsk2 == null || (str = c2324911Fsk2.LIZ) == null) {
            str = "";
        }
        C2325861FuH.LIZJ(shoppingGuideViewModel, context, R.string.__res_0x7f11180d, str);
        if (c2324911Fsk2 == null) {
            return;
        }
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = C2325021Fsv.LIZ(this.a);
        if (interfaceC2325031FswLIZ != null && (c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ()) != null) {
            str2 = c2325001FstLIZIZ.LIZ;
            str3 = c2325001FstLIZIZ.LIZJ;
            str4 = c2325001FstLIZIZ.LIZLLL;
        } else {
            str2 = null;
            str3 = null;
        }
        this.c.LJII(data.LJI, new ALambdaS71S1300000_44(this, c2324911Fsk2, str2, new ExtRequestInfo(str3, str4), 0));
    }

    public FeedbackDelegate(ShoppingGuideViewModel shoppingGuideViewModel, C2324421Frx listController, HistoryMsgAIMiddleware historyMiddleware, InterfaceC2325711Fu2 netApi, int i) {
        Intrinsics.checkNotNullParameter(listController, "listController");
        Intrinsics.checkNotNullParameter(historyMiddleware, "historyMiddleware");
        Intrinsics.checkNotNullParameter(netApi, "netApi");
        this.a = shoppingGuideViewModel;
        this.b = listController;
        this.c = historyMiddleware;
        this.d = netApi;
        this.e = i;
    }

    @Override // X.InterfaceC2324981Fsr
    public final void LLLLJI(final int i, final int i2, String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, String str10, String str11) {
        C2324971Fsq c2324971Fsq;
        final ExtRequestInfo extRequestInfo = new ExtRequestInfo(str10, str11);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("messageId: ");
        sb.append(str);
        C2324781FsX.LIZ("onFeedbackSubmit", StringBuilderCache.release(sb));
        if (C550160Lb9.LIZ(str) != null) {
            List<InterfaceC1101290eei> listLIZLLL = this.b.LIZLLL(new ALambdaS99S1000000_50(str, 6));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dataListSize: ");
            ArrayList arrayList = (ArrayList) listLIZLLL;
            sb2.append(arrayList.size());
            C2324781FsX.LIZ("onFeedbackSubmit", StringBuilderCache.release(sb2));
            if (arrayList.isEmpty()) {
                return;
            }
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listLIZLLL);
            C2324911Fsk c2324911Fsk = null;
            if ((objFirstOrNull instanceof C2324971Fsq) && (c2324971Fsq = (C2324971Fsq) objFirstOrNull) != null) {
                C2324921Fsl c2324921Fsl = c2324971Fsq.LJFF;
                if (c2324921Fsl != null) {
                    c2324911Fsk = c2324921Fsl.LIZ;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("eventData: ");
                sb3.append(c2324911Fsk);
                C2324781FsX.LIZ("onFeedbackSubmit", StringBuilderCache.release(sb3));
                LIZIZ(c2324971Fsq, ChatReceiveFeedbackStatus.NEGATIVE);
                if (c2324911Fsk == null) {
                    return;
                }
                this.c.LJII(c2324971Fsq.LJI, new Function1<List<? extends InterfaceC2326081Fud>, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.FeedbackDelegate$onFeedbackSubmit$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends InterfaceC2326081Fud> list) {
                        Object objCreateFailure;
                        List<? extends InterfaceC2326081Fud> list2 = list;
                        FeedbackDelegate feedbackDelegate = this.this$0;
                        String str12 = str2;
                        int i3 = i;
                        String str13 = str3;
                        String str14 = str4;
                        try {
                            objCreateFailure = DataUtil.LIZIZ().toJson(list2);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.del.FeedbackDelegate$onFeedbackSubmit$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        feedbackDelegate.LIZ(new SubmitFeedBackRequestData(str12, i3, str13, str14, (String) objCreateFailure, str5, str6, str7, str8, i2, str9, extRequestInfo));
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        LIZ(new SubmitFeedBackRequestData(str2, i, str3, str4, null, str5, str6, str7, str8, i2, str9, extRequestInfo));
    }
}
