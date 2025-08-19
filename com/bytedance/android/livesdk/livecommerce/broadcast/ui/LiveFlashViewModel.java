package com.bytedance.android.livesdk.livecommerce.broadcast.ui;

import X.C0OGU;
import X.C0OY9;
import X.C0OYD;
import X.C15YK;
import X.C15YU;
import X.C15YZ;
import X.C1880900yw9;
import X.C20579615Xz;
import X.C20581015Yn;
import X.C20596815bv;
import X.InterfaceC19884712kM;
import Y.AConsumerS129S0100000_42;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class LiveFlashViewModel extends C20596815bv {
    public C15YU A;
    public long n;
    public Map<String, ? extends List<String>> p;
    public boolean q;
    public int r;
    public FlashController u;
    public boolean v;
    public boolean w;
    public C20579615Xz x;
    public boolean y;
    public String j = "";
    public String k = "";
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f6814m = "";
    public String o = "";
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f6815t = "";
    public boolean z = true;
    public final Lazy B = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(110));
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(5));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(180));
    public final Lazy E = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(111));
    public final Lazy F = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(87));
    public final Lazy G = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(86));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(53));
    public final Lazy I = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(90));

    public final MutableLiveData<List<C20581015Yn>> bl1() {
        return (MutableLiveData) this.B.getValue();
    }

    public final String al1() {
        List listSplit$default;
        String str = this.l;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            return (String) CollectionsKt___CollectionsKt.lastOrNull(listSplit$default);
        }
        return null;
    }

    public final void Zk1() {
        String str = C0OY9.LIZ;
        Disposable disposableSubscribe = C0OY9.LIZIZ(C0OYD.LJJIJLIJ, new InterfaceC19884712kM<C1880900yw9>() { // from class: X.12kc
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C1880900yw9> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("count", ProfileManager.VERSION));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(C0OYD.LJJIJLIJ, filterNullArrayList), C1880900yw9.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS921S0100000_37(this, 63), 4), new AConsumerS129S0100000_42((Function1) new ALambdaS921S0100000_37(this, 64), 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C0OGU.LIZIZ(disposableSubscribe);
    }

    public final void cl1(final String str, final String str2, final String str3) {
        String str4 = C0OY9.LIZ;
        final String strLIZ = C0OY9.LIZ(C0OYD.LJJIJIIJIL);
        Disposable disposableSubscribe = C0OY9.LIZIZ(strLIZ, new InterfaceC19884712kM<C15YZ>() { // from class: X.12km
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C15YZ> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("category_id", str));
                filterNullArrayList.add(C19884912kO.LIZ("shop_id", str2));
                filterNullArrayList.add(C19884912kO.LIZ("target_uid", str3));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(strLIZ, filterNullArrayList), C15YZ.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS162S1100000_37(this, str, 15), 4), new AConsumerS129S0100000_42((Function1) new ALambdaS921S0100000_37(this, 65), 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C0OGU.LIZIZ(disposableSubscribe);
    }

    public final void Yk1(final String str, final String str2, final String str3, int i, int i2, final String str4, Map<String, ? extends List<String>> map, final Map<String, ? extends List<String>> lastPropertiesMulti, List<String> barCodeInfo, final int i3, final int i4, final String str5, List<String> list, final long j, final String str6) {
        Intrinsics.checkNotNullParameter(lastPropertiesMulti, "lastPropertiesMulti");
        Intrinsics.checkNotNullParameter(barCodeInfo, "barCodeInfo");
        final String[] strArr = (String[]) list.toArray(new String[0]);
        FlashController flashController = this.u;
        if (flashController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashController");
            flashController = null;
        }
        final String strLJJIIZI = flashController.LJJIIZI();
        final String str7 = this.s;
        final String strValueOf = String.valueOf(i);
        final String strValueOf2 = String.valueOf(i2);
        final String str8 = this.l;
        final String json = GsonProtectorUtils.toJson(new Gson(), map);
        String str9 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) barCodeInfo);
        if (str9 == null) {
            str9 = "";
        }
        final String strValueOf3 = String.valueOf(i3);
        String str10 = C0OY9.LIZ;
        final String strLIZ = C0OY9.LIZ(C0OYD.LJJIJIIJI);
        final String str11 = str9;
        Disposable disposableSubscribe = C0OY9.LIZIZ(strLIZ, new InterfaceC19884712kM<C15YK>() { // from class: X.12kn
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C15YK> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("product_name", str2));
                filterNullArrayList.add(C19884912kO.LIZ("target_uid", str7));
                filterNullArrayList.add(C19884912kO.LIZ("cover", str3));
                filterNullArrayList.add(C19884912kO.LIZ("stock_num", strValueOf));
                filterNullArrayList.add(C19884912kO.LIZ("price", strValueOf2));
                filterNullArrayList.add(C19884912kO.LIZ("note", str4));
                filterNullArrayList.add(C19884912kO.LIZ("cids", str8));
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str));
                filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", strLJJIIZI));
                filterNullArrayList.add(C19884912kO.LIZ("properties", json));
                filterNullArrayList.add(C19884912kO.LIZ("barcode_info", str11));
                filterNullArrayList.add(C19884912kO.LIZ("sku_state", strValueOf3));
                filterNullArrayList.add(C19884912kO.LIZ("delivery_delay_time", String.valueOf(j)));
                filterNullArrayList.add(C19884912kO.LIZ("supply_day_return_code", str6));
                int i5 = i4;
                if (i5 != 0) {
                    filterNullArrayList.add(C19884912kO.LIZ("stock_reduction", String.valueOf(i5)));
                }
                String str12 = str5;
                if (str12 != null) {
                    filterNullArrayList.add(C19884912kO.LIZ("deposit_find_goods_option_json", str12));
                }
                String[] strArr2 = strArr;
                if (strArr2 != null && strArr2.length > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (String str13 : strArr) {
                        sb.append(str13);
                        sb.append(',');
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    filterNullArrayList.add(C19884912kO.LIZ("privileges", sb.toString()));
                }
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LJFF(strLIZ, filterNullArrayList), C15YK.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<C15YK, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel$buildFlashPromotion$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C15YK c15yk) {
                C15YK c15yk2 = c15yk;
                boolean z = false;
                if (c15yk2 != null && c15yk2.statusCode == 0) {
                    FlashController flashController2 = null;
                    ((LiveData) this.this$0.C.getValue()).postValue(null);
                    C20579615Xz c20579615Xz = this.this$0.x;
                    if (c20579615Xz != null) {
                        new ECEventV3(c20579615Xz.LIZ, c20579615Xz.LIZIZ, c20579615Xz.LIZJ) { // from class: X.15Xq
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super("livesdk_create_product");
                                Intrinsics.checkNotNullParameter(productType, "productType");
                                LIZLLL("anchor_id", str);
                                LIZLLL("room_id", str);
                                LIZLLL("live_product_type", productType);
                            }
                        }.LJII();
                    }
                    LiveFlashViewModel liveFlashViewModel = this.this$0;
                    C20579615Xz c20579615Xz2 = liveFlashViewModel.x;
                    if (c20579615Xz2 != null) {
                        long j2 = liveFlashViewModel.n;
                        String[] strArr2 = strArr;
                        if (strArr2 == null || strArr2.length == 0) {
                            z = true;
                        }
                        new ECEventV3(System.currentTimeMillis() - j2, c20579615Xz2.LIZ, c20579615Xz2.LIZIZ, c20579615Xz2.LIZJ, !z) { // from class: X.15Xn
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                String str12;
                                super("livesdk_create_product_duration");
                                Intrinsics.checkNotNullParameter(productType, "productType");
                                LIZLLL("anchor_id", str);
                                LIZLLL("room_id", str);
                                LIZLLL("duration", String.valueOf(j));
                                LIZLLL("live_product_type", productType);
                                if (z) {
                                    str12 = ProfileManager.VERSION;
                                } else {
                                    str12 = "0";
                                }
                                LIZLLL("has_aftersale_insurance", str12);
                            }
                        }.LJII();
                    }
                    FlashController flashController3 = this.this$0.u;
                    if (flashController3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flashController");
                    } else {
                        flashController2 = flashController3;
                    }
                    LiveFlashViewModel liveFlashViewModel2 = this.this$0;
                    flashController2.LJJJJIZL(liveFlashViewModel2.f6814m, liveFlashViewModel2.l, lastPropertiesMulti, i3);
                } else {
                    ((LiveData) this.this$0.D.getValue()).postValue(c15yk2);
                }
                return Unit.INSTANCE;
            }
        }, 4), new AConsumerS129S0100000_42((Function1) new ALambdaS921S0100000_37(this, 62), 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C0OGU.LIZIZ(disposableSubscribe);
    }
}
