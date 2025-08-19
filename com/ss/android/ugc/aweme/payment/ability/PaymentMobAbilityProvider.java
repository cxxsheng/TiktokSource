package com.ss.android.ugc.aweme.payment.ability;

import O.O;
import X.C1695330u6q;
import X.C1CZL;
import X.InterfaceC8181031k;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.model.DeliveryResponse;
import com.ss.android.ugc.aweme.payment.model.PreviewConfig;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class PaymentMobAbilityProvider implements IPaymentAbilityProvider {
    public static PaymentMobAbilityProvider LIZJ() {
        return new PaymentMobAbilityProvider();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final boolean LIZIZ(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final Pair<Class<? extends C1CZL>, C1CZL> LIZ() {
        return new Pair<>(InterfaceC8181031k.class, new InterfaceC8181031k() { // from class: X.0u78
            public C1695330u6q LIZ;
            public Map<String, String> LIZIZ;
            public C909680Zff LIZJ;

            @Override // X.C1CZL
            public final void LIZ() {
            }

            @Override // X.C1CZL
            public final void LJFF() {
            }

            @Override // X.C1CZL
            public final void LJII() {
            }

            @Override // X.C1CZL
            public final void LJIIL(float f, long j) {
            }

            @Override // X.C1CZL
            public final void onHide() {
            }

            @Override // X.C1CZL
            public final void onShow() {
            }

            @Override // X.C1CZL
            public final void release() {
            }

            @Override // X.InterfaceC8181031k
            public final Map<String, String> getMobParams() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(LJIJJLI());
                Map<String, String> map = this.LIZIZ;
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                return linkedHashMap;
            }

            public final Map<String, String> LJIJJLI() {
                C1695420u6z c1695420u6z;
                int iIntValue;
                int iIntValue2;
                String str;
                String str2;
                String str3;
                Integer num;
                String str4;
                boolean z;
                String str5;
                String str6;
                C2236651CZg c2236651CZgLIZ;
                C2236651CZg c2236651CZgLIZ2;
                C2236651CZg c2236651CZgLIZ3;
                C2236651CZg c2236651CZgLIZ4;
                String str7;
                PreviewConfig previewConfig;
                C2236651CZg c2236651CZgLIZ5;
                C1695420u6z c1695420u6z2;
                C1695420u6z c1695420u6z3;
                C1695420u6z c1695420u6z4;
                C1695420u6z c1695420u6z5;
                C1695420u6z c1695420u6z6;
                C1695420u6z c1695420u6z7;
                C1695480u75 c1695480u75;
                C1695480u75 c1695480u752;
                C1695420u6z c1695420u6z8;
                Integer num2;
                C1695420u6z c1695420u6z9;
                Integer num3;
                C1695330u6q c1695330u6q = this.LIZ;
                if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null && c1695420u6z.LIZ()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1695330u6q c1695330u6q2 = this.LIZ;
                    if (c1695330u6q2 != null && (c1695420u6z9 = c1695330u6q2.LJI) != null && (num3 = c1695420u6z9.LJIIIIZZ) != null) {
                        iIntValue = num3.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    C1695330u6q c1695330u6q3 = this.LIZ;
                    if (c1695330u6q3 != null && (c1695420u6z8 = c1695330u6q3.LJI) != null && (num2 = c1695420u6z8.LJIIIZ) != null) {
                        iIntValue2 = num2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    linkedHashMap.put("ce_tobe_cnt", String.valueOf(iIntValue2));
                    int i = iIntValue - iIntValue2;
                    linkedHashMap.put("ce_finish_cnt", String.valueOf(RangesKt___RangesKt.coerceAtLeast(i, 0)));
                    linkedHashMap.put("ce_need_cnt", String.valueOf(iIntValue));
                    String str8 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(i / iIntValue)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    linkedHashMap.put("ce_episode_ranks", str8);
                    C1695330u6q c1695330u6q4 = this.LIZ;
                    String str9 = "";
                    if (c1695330u6q4 == null || (c1695480u752 = c1695330u6q4.LJIIIZ) == null || (str = c1695480u752.LIZJ) == null) {
                        str = "";
                    }
                    linkedHashMap.put("ce_spu_id", str);
                    C1695330u6q c1695330u6q5 = this.LIZ;
                    if (c1695330u6q5 == null || (c1695480u75 = c1695330u6q5.LJIIIZ) == null || (str2 = c1695480u75.LJ) == null) {
                        str2 = "";
                    }
                    linkedHashMap.put("ce_sku_id", str2);
                    C1695330u6q c1695330u6q6 = this.LIZ;
                    if (c1695330u6q6 == null || (c1695420u6z7 = c1695330u6q6.LJI) == null || (str3 = c1695420u6z7.LJI) == null) {
                        str3 = "";
                    }
                    linkedHashMap.put("creator_id", str3);
                    C1695330u6q c1695330u6q7 = this.LIZ;
                    Integer num4 = null;
                    if (c1695330u6q7 != null && (c1695420u6z6 = c1695330u6q7.LJI) != null) {
                        num = c1695420u6z6.LIZJ;
                    } else {
                        num = null;
                    }
                    linkedHashMap.put("episode_rank", String.valueOf(num));
                    C1695330u6q c1695330u6q8 = this.LIZ;
                    if (c1695330u6q8 == null || (str4 = c1695330u6q8.LJ) == null) {
                        str4 = "";
                    }
                    linkedHashMap.put("ce_content_id", str4);
                    C1695330u6q c1695330u6q9 = this.LIZ;
                    if (c1695330u6q9 != null && (c1695420u6z5 = c1695330u6q9.LJI) != null && c1695420u6z5.LIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str10 = "iaa";
                    if (!z) {
                        str5 = "";
                    } else {
                        C1695330u6q c1695330u6q10 = this.LIZ;
                        if (c1695330u6q10 == null || (c1695420u6z4 = c1695330u6q10.LJI) == null || c1695420u6z4.LJIJ != 1) {
                            str5 = "iaa";
                        } else {
                            str5 = "iap_iaa";
                        }
                    }
                    linkedHashMap.put("ce_sale_type", str5);
                    C1695330u6q c1695330u6q11 = this.LIZ;
                    if (c1695330u6q11 == null || (c1695420u6z2 = c1695330u6q11.LJI) == null || !c1695420u6z2.LIZ()) {
                        str10 = "";
                    } else {
                        C1695330u6q c1695330u6q12 = this.LIZ;
                        if (c1695330u6q12 != null && (c1695420u6z3 = c1695330u6q12.LJI) != null && c1695420u6z3.LJIJ == 1) {
                            str10 = "iap";
                        }
                    }
                    linkedHashMap.put("ce_contentsale_type", str10);
                    C909680Zff c909680Zff = this.LIZJ;
                    if (c909680Zff != null && (c2236651CZgLIZ5 = c909680Zff.LIZ()) != null && (c2236651CZgLIZ5 instanceof C2236661CZh)) {
                        str6 = "try";
                    } else {
                        C909680Zff c909680Zff2 = this.LIZJ;
                        if (c909680Zff2 != null && (c2236651CZgLIZ4 = c909680Zff2.LIZ()) != null && (c2236651CZgLIZ4 instanceof C2236671CZi)) {
                            str6 = "watch";
                        } else {
                            C909680Zff c909680Zff3 = this.LIZJ;
                            if (c909680Zff3 != null && (c2236651CZgLIZ3 = c909680Zff3.LIZ()) != null && (c2236651CZgLIZ3 instanceof C2236691CZk) && ((C2236691CZk) c2236651CZgLIZ3).LIZIZ == 1) {
                                str6 = "tryend";
                            } else {
                                C909680Zff c909680Zff4 = this.LIZJ;
                                if (c909680Zff4 != null && (c2236651CZgLIZ2 = c909680Zff4.LIZ()) != null && (c2236651CZgLIZ2 instanceof C2236691CZk) && ((C2236691CZk) c2236651CZgLIZ2).LIZIZ == 2) {
                                    str6 = "watchend";
                                } else {
                                    C909680Zff c909680Zff5 = this.LIZJ;
                                    if (c909680Zff5 == null || (c2236651CZgLIZ = c909680Zff5.LIZ()) == null || !(c2236651CZgLIZ instanceof C2236681CZj)) {
                                        str6 = "";
                                    } else {
                                        str6 = "success";
                                    }
                                }
                            }
                        }
                    }
                    linkedHashMap.put("ce_watch_status", str6);
                    C1695330u6q c1695330u6q13 = this.LIZ;
                    if (c1695330u6q13 != null && (previewConfig = c1695330u6q13.LJFF) != null && previewConfig.LIZ) {
                        str7 = ProfileManager.VERSION;
                    } else {
                        str7 = "0";
                    }
                    linkedHashMap.put("is_trailer", str7);
                    C1695330u6q c1695330u6q14 = this.LIZ;
                    if (c1695330u6q14 != null) {
                        num4 = c1695330u6q14.LIZLLL;
                    }
                    int type = DeliveryResponse.VideoType.AWEME.getType();
                    if (num4 != null && num4.intValue() == type) {
                        str9 = UGCMonitor.TYPE_VIDEO;
                    } else {
                        int type2 = DeliveryResponse.VideoType.LONG_VIDEO.getType();
                        if (num4 != null && num4.intValue() == type2) {
                            str9 = "long_video";
                        } else {
                            int type3 = DeliveryResponse.VideoType.SERIES.getType();
                            if (num4 != null && num4.intValue() == type3) {
                                str9 = "playlet";
                            } else {
                                int type4 = DeliveryResponse.VideoType.MIX.getType();
                                if (num4 != null && num4.intValue() == type4) {
                                    str9 = "compilation";
                                }
                            }
                        }
                    }
                    linkedHashMap.put("ce_content_type", str9);
                    return linkedHashMap;
                }
                return new LinkedHashMap();
            }

            @Override // X.C1CZL
            public final void LJIIJ(C1CZZ paymentDataProvider) {
                Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
                this.LIZ = paymentDataProvider.LIZ;
                this.LIZIZ = paymentDataProvider.LJFF;
                this.LIZJ = paymentDataProvider.LIZJ;
            }

            @Override // X.InterfaceC8181031k
            public final void reportEvent(String eventType, String eventName, Map<String, String> map) {
                Object obj;
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(LJIJJLI());
                Map<String, String> map2 = this.LIZIZ;
                if (map2 != null) {
                    linkedHashMap.putAll(map2);
                }
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                String str = (String) linkedHashMap.get("enter_from");
                if (str != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    C1695330u6q c1695330u6q = this.LIZ;
                    Aweme aweme = null;
                    if (c1695330u6q != null) {
                        obj = c1695330u6q.LJIL;
                    } else {
                        obj = null;
                    }
                    if (obj instanceof Aweme) {
                        aweme = (Aweme) obj;
                    }
                    C1697090u9g.LJIILJJIL(str, eventName, mapBuilder, aweme, c1695330u6q);
                    return;
                }
                ALog.i("PaymentMobAbility", O.C("reportEvent eventName:", eventName, " params enter_from is null"));
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.payment.ability.PaymentMobAbility", "com.ss.android.ugc.aweme.payment.ability.PaymentMobAbility", "reportEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        });
    }
}
