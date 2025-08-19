package com.bytedance.android.shopping.buynow.cache;

import X.C2347921Gol;
import X.C337620D5h;
import X.C350100DhF;
import X.C350120DhH;
import X.C350250DhU;
import X.C350400Dhj;
import X.C352510Dl8;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.buynow.data.repo.BuyNowRepository;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS29S1201000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class UltimateBuyCacheQueryHelper {
    public final String LIZ;
    public Pair<C350120DhH, ? extends Map<String, String>> LIZIZ;
    public C350400Dhj LIZJ;
    public Disposable LIZLLL;
    public C352510Dl8 LJ;
    public volatile long LJFF;
    public volatile boolean LJI;
    public volatile boolean LJII;

    public final void LIZ() {
        this.LJII = false;
        Lazy lazy = BuyNowLog.LIZ;
        BuyNowLog.LIZIZ("UltimateBuyCacheQueryHelper", AFLambdaS303S0000000_7.get$arr$(337));
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public UltimateBuyCacheQueryHelper(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = sessionId;
        this.LJII = true;
    }

    public final void LIZIZ(boolean z, C350250DhU nextData, int i, final Function1<? super C352510Dl8, Unit> responseCallback) {
        C350120DhH first;
        Map<String, String> second;
        Object obj;
        Object obj2;
        Map map;
        Map map2;
        Intrinsics.checkNotNullParameter(nextData, "nextData");
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        if (!this.LJII) {
            Lazy lazy = BuyNowLog.LIZ;
            BuyNowLog.LIZIZ("UltimateBuyCacheQueryHelper", AFLambdaS303S0000000_7.get$arr$(338));
            return;
        }
        Pair<C350120DhH, ? extends Map<String, String>> pair = this.LIZIZ;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        Pair<C350120DhH, ? extends Map<String, String>> pair2 = this.LIZIZ;
        if (pair2 != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        if (first != null && second != null) {
            this.LJI = true;
            Integer numLIZJ = first.LIZJ();
            String str = ProfileManager.VERSION;
            if (numLIZJ != null && numLIZJ.intValue() == 0) {
                Map<String, Object> mapLIZIZ = first.LIZIZ();
                if (mapLIZIZ != null) {
                    obj = mapLIZIZ.get("sku_schema_param");
                } else {
                    obj = null;
                }
                if (TypeIntrinsics.isMutableMap(obj) && (map2 = (Map) obj) != null) {
                    obj2 = map2.get("client_params");
                } else {
                    obj2 = null;
                }
                if (TypeIntrinsics.isMutableMap(obj2)) {
                    map = (Map) obj2;
                    if (map != null) {
                        map.put("disable_server_specs_default_select", Boolean.TRUE);
                    }
                } else {
                    map = null;
                }
                String str2 = nextData.LIZ;
                if (str2 != null) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"_"}, false, 0, 6, (Object) null);
                    if (map != null) {
                        map.put("default_spec_id", listSplit$default);
                    }
                    Lazy lazy2 = BuyNowLog.LIZ;
                    BuyNowLog.LIZIZ("UltimateBuyCacheQueryHelper", new ALambdaS838S0100000_7(listSplit$default, (List<String>) 485));
                }
                Integer num = nextData.LIZIZ;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (map != null) {
                        map.put("default_count", Integer.valueOf(iIntValue));
                    }
                }
                Boolean bool = nextData.LIZJ;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    if (map != null) {
                        if (!zBooleanValue) {
                            str = "2";
                        }
                        map.put("spec_mode", str);
                        map.put("spec_mode_time", String.valueOf(System.currentTimeMillis() / 1000));
                    }
                } else if (map != null) {
                    map.put("spec_mode_time", String.valueOf(System.currentTimeMillis() / 1000));
                }
            } else {
                second.put("disable_server_specs_default_select", "true");
                String str3 = nextData.LIZ;
                if (str3 != null) {
                    String strLJIJJ = C337620D5h.LJIJJ(StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"_"}, false, 0, 6, (Object) null));
                    if (strLJIJJ == null) {
                        strLJIJJ = "";
                    }
                    second.put("default_spec_id", strLJIJJ);
                    Lazy lazy3 = BuyNowLog.LIZ;
                    BuyNowLog.LIZIZ("UltimateBuyCacheQueryHelper", new ALambdaS105S1000000_7(strLJIJJ, 60));
                }
                Integer num2 = nextData.LIZIZ;
                if (num2 != null) {
                    second.put("default_count", String.valueOf(num2.intValue()));
                }
                Boolean bool2 = nextData.LIZJ;
                if (bool2 != null) {
                    if (!bool2.booleanValue()) {
                        str = "2";
                    }
                    second.put("spec_mode", str);
                    second.put("spec_mode_time", String.valueOf(System.currentTimeMillis() / 1000));
                }
                C350100DhF c350100DhFLIZ = first.LIZ();
                if (c350100DhFLIZ != null) {
                    c350100DhFLIZ.LIZ(C337620D5h.LJIJJ(second));
                }
            }
            int iLIZ = C2347921Gol.LIZ();
            int iLIZIZ = C2347921Gol.LIZIZ(z);
            Disposable disposable = this.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJFF++;
            final long j = this.LJFF;
            BuyNowRepository.LIZLLL(first, iLIZ, iLIZIZ, Integer.valueOf(i), false).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SsResponse<String>>() { // from class: X.0DhY
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.LIZLLL = d;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (j == this.a.LJFF) {
                        Function1<C352510Dl8, Unit> function1 = responseCallback;
                        String str4 = this.a.LIZ;
                        C350410Dhk c350410Dhk = new C350410Dhk(null, null, null);
                        c350410Dhk.setStatusCode(1);
                        function1.invoke(new C352510Dl8(str4, null, c350410Dhk, false, e, C0HNX.LIZ(e), 0, false, false, 384));
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(SsResponse<String> ssResponse) {
                    SsResponse<String> retrofitResponse = ssResponse;
                    Intrinsics.checkNotNullParameter(retrofitResponse, "retrofitResponse");
                    if (j == this.a.LJFF) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C350410Dhk c350410Dhk = (C350410Dhk) GsonProtectorUtils.fromJson(GsonUtil.LIZ(), retrofitResponse.body(), C350410Dhk.class);
                        if (c350410Dhk.isSuccess()) {
                            C350340Dhd.LIZ(jCurrentTimeMillis, retrofitResponse, "/order/component/confirmOrder/");
                            String strLIZ = C357760Dtb.LIZ(retrofitResponse);
                            int length = retrofitResponse.body().length();
                            C352510Dl8 c352510Dl8 = new C352510Dl8(this.a.LIZ, strLIZ, c350410Dhk, false, null, null, length, false, false, 400);
                            responseCallback.invoke(c352510Dl8);
                            UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper = this.a;
                            ultimateBuyCacheQueryHelper.LJ = c352510Dl8;
                            ThreadUtilKt.LIZIZ(new ALambdaS29S1201000_7(ultimateBuyCacheQueryHelper, (UltimateBuyCacheQueryHelper) retrofitResponse, (SsResponse<String>) strLIZ, (String) length, 0));
                            return;
                        }
                        C352510Dl8 c352510Dl82 = this.a.LJ;
                        if (c352510Dl82 == null) {
                            return;
                        }
                        responseCallback.invoke(c352510Dl82);
                        Lazy lazy4 = BuyNowLog.LIZ;
                        BuyNowLog.LIZIZ("UltimateBuyCacheQueryHelper", new ALambdaS838S0100000_7(c350410Dhk, 484));
                    }
                }
            });
        }
    }
}
