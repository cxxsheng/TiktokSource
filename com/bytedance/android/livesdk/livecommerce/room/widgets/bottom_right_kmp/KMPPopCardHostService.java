package com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp;

import X.C0OX1;
import X.C1886380z4z;
import X.C2346411GmK;
import X.C389030F7a;
import X.C612440NtP;
import X.C624670OVi;
import X.C624720OVn;
import X.C624760OVr;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.response.ECFloatWindowInfo;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.Priority;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class KMPPopCardHostService implements IPopCardHostService {
    public static volatile KMPPopCardHostService LIZ;

    public static KMPPopCardHostService LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KMPPopCardHostService.class) {
                if (LIZ == null) {
                    LIZ = new KMPPopCardHostService();
                }
            }
        }
        return LIZ;
    }

    public static C624670OVi LJJLIL(Map map) {
        boolean z = EntryController.T1;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        C0OX1 c0ox1LJJJJJ = ControllerCenter.LJ((String) linkedHashMap.get("room_id"), (String) linkedHashMap.get("room_unique_key")).LJJJJJ();
        if (c0ox1LJJJJJ instanceof C624670OVi) {
            return (C624670OVi) c0ox1LJJJJJ;
        }
        return null;
    }

    public static C2346411GmK LJJLJ(Map map) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL((String) linkedHashMap.get("room_id"), (String) linkedHashMap.get("room_unique_key")).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && c2346411GmKLJIILLIIL.isCleared()) {
            return null;
        }
        return c2346411GmKLJIILLIIL;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    @Override // com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11) {
        /*
            r9 = this;
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r1 = "auto_hide"
            r0 = r11
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            r3 = 0
            if (r0 != 0) goto L4a
            if (r10 == 0) goto L3b
            int r0 = r10.length()
            if (r0 == 0) goto L3b
            X.1GmK r0 = LJJLJ(r11)
            if (r0 == 0) goto L8f
            X.04Zy r0 = r0.jl1()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r0.getValue()
            X.0OVr r0 = (X.C624760OVr) r0
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.LIZJ
        L35:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 == 0) goto L4a
        L3b:
            X.1GmK r0 = LJJLJ(r11)
            if (r0 == 0) goto L4a
            X.04Zy r0 = r0.jl1()
            if (r0 == 0) goto L4a
            r0.setValue(r3)
        L4a:
            X.0OVi r0 = LJJLIL(r11)
            if (r0 == 0) goto L8c
            X.0OUA r4 = r0.d
            r4.getClass()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hidePopCard "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C389030F7a.LIZ(r0, r3)
            kotlin.Lazy r0 = r4.LJIIIZ
            java.lang.Object r0 = r0.getValue()
            X.0OXL r0 = (X.C0OXL) r0
            if (r0 == 0) goto L75
            r0.LIZ()
        L75:
            com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnimController r1 = r4.LJ
            if (r10 != 0) goto L8d
            java.lang.String r6 = ""
        L7b:
            android.view.ViewGroup r7 = r4.LJII
            kotlin.jvm.internal.ALambdaS232S1100000_14 r8 = new kotlin.jvm.internal.ALambdaS232S1100000_14
            r0 = 0
            r8.<init>(r10, r4, r0)
            X.0OVo r2 = new X.0OVo
            r5 = r3
            r2.<init>(r6, r7, r8)
            r1.LIZLLL(r2)
        L8c:
            return
        L8d:
            r6 = r10
            goto L7b
        L8f:
            r0 = r3
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.KMPPopCardHostService.LJJIIZ(java.lang.String, java.util.Map):void");
    }

    @Override // com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService
    public final void LJJI(String str, String str2, Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        C624670OVi c624670OViLJJLIL = LJJLIL(extras);
        if (c624670OViLJJLIL != null) {
            c624670OViLJJLIL.d.LIZJ(str, str2, extras, false);
        }
    }

    @Override // com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService
    public final void LJJJLIIL(String str, String str2, Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        C624670OVi c624670OViLJJLIL = LJJLIL(extras);
        if (c624670OViLJJLIL != null) {
            c624670OViLJJLIL.d.LIZJ(str, str2, extras, true);
        }
    }

    @Override // com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService
    public final void LJJJJLL(String str, String str2, Map<String, String> extras) {
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value;
        Long longOrNull;
        InterfaceC1162704Zy<C624760OVr> interfaceC1162704ZyJl1;
        Intrinsics.checkNotNullParameter(extras, "extras");
        try {
            C2346411GmK c2346411GmKLJJLJ = LJJLJ(extras);
            if (c2346411GmKLJJLJ != null && (interfaceC1162704ZyJl1 = c2346411GmKLJJLJ.jl1()) != null) {
                C624760OVr c624760OVr = new C624760OVr();
                c624760OVr.LIZ = (ECFloatWindowInfo) GsonUtil.fromJson(str2, ECFloatWindowInfo.class);
                c624760OVr.LIZIZ = (String) ((LinkedHashMap) extras).get("product_id");
                c624760OVr.LIZJ = (String) ((LinkedHashMap) extras).get("promotion_id");
                c624760OVr.LIZLLL = (String) ((LinkedHashMap) extras).get("item_type");
                interfaceC1162704ZyJl1.setValue(c624760OVr);
            }
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                C624720OVn.LIZ.LIZIZ(jSONObject.optLong("virtual_room_id"), (String) ((LinkedHashMap) extras).get("room_id"), (String) ((LinkedHashMap) extras).get("room_unique_key"));
                C624720OVn.LIZJ(jSONObject.optString("receive_address_id"), jSONObject.optString("address_type"), jSONObject.optString("address_strategy_type"));
            }
            C2346411GmK c2346411GmKLJJLJ2 = LJJLJ(extras);
            if (c2346411GmKLJJLJ2 != null && (interfaceC1702306eoEl1 = c2346411GmKLJJLJ2.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
                String str3 = (String) ((LinkedHashMap) extras).get("request_start");
                Long longOrNull2 = null;
                if (str3 != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3);
                } else {
                    longOrNull = null;
                }
                String str4 = (String) ((LinkedHashMap) extras).get("request_end");
                if (str4 != null) {
                    longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str4);
                }
                value.LIZJ(longOrNull, longOrNull2);
            }
            String str5 = (String) ((LinkedHashMap) extras).get("cover");
            if (str5 != null) {
                C1886380z4z.LJII.getClass();
                ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZIZ("goods_card_view"), str5, null, Priority.IMMEDIATE, null, null, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.bottom_right_kmp.KMPPopCardHostService", "onPopCardApiSuccess", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse popRoomInfo error: ");
            sb.append(e);
            C389030F7a.LIZIZ("onPopCardApiSuccess", StringBuilderCache.release(sb));
        }
    }
}
