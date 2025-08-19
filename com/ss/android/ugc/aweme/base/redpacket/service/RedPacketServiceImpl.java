package com.ss.android.ugc.aweme.base.redpacket.service;

import X.C1139710feg;
import X.C18RB;
import X.C21379518es;
import X.C21379918ew;
import X.C21380118ey;
import X.C940110aSk;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.api.redpacket.IRedPacketService;
import com.ss.android.ugc.aweme.base.redpacket.api.IRedPacketRequestApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes40.dex */
public final class RedPacketServiceImpl implements IRedPacketService {
    public static volatile RedPacketServiceImpl LIZJ;
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;

    public static RedPacketServiceImpl LIZIZ() {
        if (LIZJ == null) {
            synchronized (RedPacketServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new RedPacketServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.bytedance.dux.toast.PopupToast] */
    @Override // com.ss.android.ugc.aweme.api.redpacket.IRedPacketService
    public final void LIZ(final int i, final int i2, final Context context, final String token, final Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        if (i != 1) {
            if (i == 2) {
                if (this.LIZIZ) {
                    ALog.i("RedPacketService", "detail is requesting");
                    return;
                }
                this.LIZIZ = true;
                final PopupToast popupToastShowDoubleBallLoadingToast = DuxToast.showDoubleBallLoadingToast(context, "");
                if (popupToastShowDoubleBallLoadingToast != null) {
                    popupToastShowDoubleBallLoadingToast.LIZ();
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C940110aSk.LIZ(token).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<C1139710feg<C21379518es>, Unit>() { // from class: com.ss.android.ugc.aweme.base.redpacket.service.RedPacketServiceImpl$requestRedPacketDetailApi$request$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C1139710feg<C21379518es> c1139710feg) {
                        C1139710feg<C21379518es> c1139710feg2 = c1139710feg;
                        popupToastShowDoubleBallLoadingToast.hidePopupToast();
                        this.LIZIZ = false;
                        if (c1139710feg2.LIZLLL()) {
                            C18RB.LIZ(i, context, null, c1139710feg2.LIZ(), token, i2, null);
                            C21379918ew.LIZLLL(0, "detail", "", System.currentTimeMillis() - jCurrentTimeMillis, true);
                            ALog.i("RedPacketService", "resp detail success");
                        } else {
                            Context context2 = context;
                            String strLIZJ = c1139710feg2.LIZJ();
                            if (strLIZJ == null) {
                                strLIZJ = "网络不给力，请稍后再试";
                            }
                            DuxToast.showText(context2, strLIZJ);
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            int iLIZIZ = c1139710feg2.LIZIZ();
                            String strLIZJ2 = c1139710feg2.LIZJ();
                            if (strLIZJ2 == null) {
                                strLIZJ2 = "";
                            }
                            C21379918ew.LIZLLL(iLIZIZ, "detail", strLIZJ2, jCurrentTimeMillis2, false);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("resp detail error, error msg = ");
                            sb.append(c1139710feg2.LIZJ());
                            ALog.i("RedPacketService", StringBuilderCache.release(sb));
                        }
                        return Unit.INSTANCE;
                    }
                }, 17), new AConsumerS131S0100000_44((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.base.redpacket.service.RedPacketServiceImpl$requestRedPacketDetailApi$request$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        popupToastShowDoubleBallLoadingToast.hidePopupToast();
                        this.LIZIZ = false;
                        DuxToast.showText(context, "网络不给力，请稍后再试");
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        String message = th2.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        C21379918ew.LIZLLL(-1, "detail", message, jCurrentTimeMillis2, false);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("client request detail error, error msg = ");
                        sb.append(th2.getMessage());
                        ALog.e("RedPacketService", StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                }, 17));
                return;
            }
            return;
        }
        if (this.LIZ) {
            ALog.i("RedPacketService", "status is requesting");
            return;
        }
        this.LIZ = true;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (i2 != 3) {
            ?? ShowDoubleBallLoadingToast = DuxToast.showDoubleBallLoadingToast(context, "");
            objectRef.element = ShowDoubleBallLoadingToast;
            if (ShowDoubleBallLoadingToast != 0) {
                ShowDoubleBallLoadingToast.LIZ();
            }
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        IRedPacketRequestApi iRedPacketRequestApi = C940110aSk.LIZ;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("token", token);
        IRedPacketRequestApi iRedPacketRequestApi2 = C940110aSk.LIZ;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), jsonObject.toString());
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        iRedPacketRequestApi2.getRedPacketStatusApi(requestBodyCreate).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<C1139710feg<C21380118ey>, Unit>() { // from class: com.ss.android.ugc.aweme.base.redpacket.service.RedPacketServiceImpl$requestRedPacketStatusApi$request$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1139710feg<C21380118ey> c1139710feg) {
                C1139710feg<C21380118ey> c1139710feg2 = c1139710feg;
                RedPacketServiceImpl redPacketServiceImpl = this.this$0;
                int i3 = i2;
                PopupToast popupToast = objectRef.element;
                redPacketServiceImpl.getClass();
                if (i3 != 3 && popupToast != null) {
                    popupToast.hidePopupToast();
                }
                this.this$0.LIZ = false;
                if (c1139710feg2.LIZLLL()) {
                    int i4 = i;
                    Context context2 = context;
                    C21380118ey c21380118eyLIZ = c1139710feg2.LIZ();
                    String str = token;
                    int i5 = i2;
                    final Function1<Pair<Integer, String>, Unit> function12 = function1;
                    C18RB.LIZ(i4, context2, c21380118eyLIZ, null, str, i5, new Function1<Pair<? extends Integer, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.base.redpacket.service.RedPacketServiceImpl$requestRedPacketStatusApi$request$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends String> pair) {
                            Pair<? extends Integer, ? extends String> pair2 = pair;
                            Intrinsics.checkNotNullParameter(pair2, "pair");
                            Function1<Pair<Integer, String>, Unit> function13 = function12;
                            if (function13 != null) {
                                function13.invoke(new Pair<>(pair2.getFirst(), pair2.getSecond()));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    C21379918ew.LIZLLL(0, "status", "", System.currentTimeMillis() - jCurrentTimeMillis2, true);
                    ALog.i("RedPacketService", "resp status success");
                } else {
                    String strLIZJ = c1139710feg2.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "网络不给力，请稍后再试";
                    }
                    DuxToast.showText(context, strLIZJ);
                    Function1<Pair<Integer, String>, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(new Pair<>(3, strLIZJ));
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                    int iLIZIZ = c1139710feg2.LIZIZ();
                    String strLIZJ2 = c1139710feg2.LIZJ();
                    if (strLIZJ2 == null) {
                        strLIZJ2 = "";
                    }
                    C21379918ew.LIZLLL(iLIZIZ, "status", strLIZJ2, jCurrentTimeMillis3, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resp status error, error msg = ");
                    sb.append(c1139710feg2.LIZJ());
                    ALog.i("RedPacketService", StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        }, 17), new AConsumerS131S0100000_44((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.base.redpacket.service.RedPacketServiceImpl$requestRedPacketStatusApi$request$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                RedPacketServiceImpl redPacketServiceImpl = this.this$0;
                int i3 = i2;
                PopupToast popupToast = objectRef.element;
                redPacketServiceImpl.getClass();
                if (i3 != 3 && popupToast != null) {
                    popupToast.hidePopupToast();
                }
                this.this$0.LIZ = false;
                DuxToast.showText(context, "网络不给力，请稍后再试");
                Function1<Pair<Integer, String>, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(new Pair<>(3, "网络不给力，请稍后再试"));
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                C21379918ew.LIZLLL(-1, "status", message, jCurrentTimeMillis3, false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("client request status error, error msg = ");
                sb.append(th2.getMessage());
                ALog.e("RedPacketService", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 17));
    }
}
