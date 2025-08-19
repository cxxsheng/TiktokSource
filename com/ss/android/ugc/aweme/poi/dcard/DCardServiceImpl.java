package com.ss.android.ugc.aweme.poi.dcard;

import X.C037D;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1007400cDH;
import X.C1011340cJd;
import X.C1011360cJf;
import X.C1011510cJu;
import X.C1011710cKE;
import X.C1011760cKJ;
import X.C1011780cKL;
import X.C1011900cKX;
import X.C1675550taw;
import X.InterfaceC1659530tB6;
import android.R;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.dcard.alienCard.LifeServiceAlienCardComponent;
import com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest;
import com.ss.android.ugc.aweme.poi.service.DCardAsyncInsertIntent;
import com.ss.android.ugc.aweme.poi.service.DCardExposureState;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardLinkType;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FreqControlRulesStruct;
import com.ss.ugc.aweme.LifeCardImagePoiInfo;
import com.ss.ugc.aweme.LifeCardTransImageInfoStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class DCardServiceImpl implements IPoiDCardService {
    public static final Lazy<List<C037D>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(778));
    public static final Lazy<List<C037D>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(790));
    public static final Lazy<List<C037D>> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(789));
    public static volatile DCardServiceImpl LJ;
    public int LIZ = -1;

    public static DCardServiceImpl LJIJI() {
        if (LJ == null) {
            synchronized (DCardServiceImpl.class) {
                if (LJ == null) {
                    LJ = new DCardServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final int LJIIIIZZ() {
        return this.LIZ;
    }

    public static IPoiDCardService LJIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiDCardService.class, false);
        if (serviceFromMap != null) {
            return (IPoiDCardService) serviceFromMap;
        }
        return LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final void LJIIL() {
        C1007400cDH c1007400cDH = PoiFeedCardShortLinkRequest.LIZ;
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-monitor_location_upload_for_pull_reaching_poi_msg", "nclf");
        try {
            CrashlyticsWrapper.log("NearbyMsgPullManager", "registerSubmitListener...");
            SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-monitor_location_upload_for_pull_reaching_poi_msg");
            tokenCertWith.auth("nclf");
            instance.addSubmitNotification(tokenCertWith, PoiFeedCardShortLinkRequest.LJFF);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final void LJ(int i) {
        this.LIZ = i;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final void LJI(C1011360cJf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1011780cKL.LIZIZ(event);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final void LJFF(C1011340cJd intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        DCardFeedComponent dCardFeedComponentLJIJJ = LJIJJ(intent.LIZ());
        if (dCardFeedComponentLJIJJ != null) {
            dCardFeedComponentLJIJJ.LJLJI(intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final Map LJIILJJIL(String eventType) {
        Map mapLJJZ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        DCardFeedComponent dCardFeedComponentLJIJJ = LJIJJ(eventType);
        if (dCardFeedComponentLJIJJ == null || (mapLJJZ = dCardFeedComponentLJIJJ.LJJZ()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapLJJZ;
    }

    public static DCardFeedComponent LJIJJ(String str) {
        DCardFeedComponent dCardFeedComponent = DCardFeedComponent.v.get(str);
        if (dCardFeedComponent == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't find dcard feed component for event type: ");
            sb.append(str);
            sb.append(" to handle intent.");
            ALog.w("DCardServiceImpl", StringBuilderCache.release(sb));
        }
        return dCardFeedComponent;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final boolean LIZ(Aweme aweme) {
        SpecialImageStruct specialImageStruct;
        LifeCardTransImageInfoStruct lifeCardTransImageInfoStruct;
        LifeCardImagePoiInfo lifeCardImagePoiInfo;
        String str;
        if (!SimpleLocationHelper.Companion.isLocationEnabled() || aweme == null || (specialImageStruct = aweme.specialImageInfo) == null || (lifeCardTransImageInfoStruct = specialImageStruct.lifeCardTransImageInfo) == null || (lifeCardImagePoiInfo = lifeCardTransImageInfoStruct.poiInfo) == null || (str = lifeCardImagePoiInfo.cityCode) == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.equals(str, C1006140cBF.LIZJ(), true);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final boolean LJIILLIIL(FragmentActivity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id.content);
        if (viewFindViewById != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, com.ss.android.ugc.aweme.R.id.flt)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            EventBusWrapper.post(new Object() { // from class: X.0cKB
            });
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final boolean LJIIZILJ(int i) {
        DCardFeedComponent dCardFeedComponentLJIJJ = LJIJJ("homepage_hot");
        if (dCardFeedComponentLJIJJ == null) {
            return false;
        }
        if (i != 1) {
            if (i != 2) {
                return true;
            }
            C1675550taw c1675550taw = C1675550taw.LIZ;
            InterfaceC1659530tB6 interfaceC1659530tB6 = dCardFeedComponentLJIJJ.a;
            c1675550taw.getClass();
            return C1675550taw.LIZ(0, interfaceC1659530tB6, null);
        }
        C1675550taw c1675550taw2 = C1675550taw.LIZ;
        InterfaceC1659530tB6 interfaceC1659530tB62 = dCardFeedComponentLJIJJ.a;
        c1675550taw2.getClass();
        return C1675550taw.LIZ(1, interfaceC1659530tB62, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZJ(com.ss.android.ugc.aweme.kiwi.presenter.QContext r6) {
        /*
            r5 = this;
            r4 = 0
            if (r6 == 0) goto L45
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r6.getUiManager()
            if (r0 == 0) goto L45
            android.view.View r1 = r0.rootView()
            if (r1 == 0) goto L45
            r0 = 2131376812(0x7f0a3aac, float:1.837381E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L16:
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r6.getUiManager()
            if (r0 == 0) goto L29
            android.view.View r1 = r0.rootView()
            if (r1 == 0) goto L29
            r0 = 2131370544(0x7f0a2230, float:1.8361098E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L29:
            r2 = 0
            if (r3 == 0) goto L43
            int r1 = r3.getHeight()
        L30:
            if (r4 == 0) goto L41
            int r0 = r4.getHeight()
        L36:
            int r1 = r1 + r0
            double r0 = (double) r1
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.px2dp(r0)
            if (r0 == 0) goto L40
            int r2 = r0 + 18
        L40:
            return r2
        L41:
            r0 = 0
            goto L36
        L43:
            r1 = 0
            goto L30
        L45:
            r3 = r4
            if (r6 == 0) goto L29
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl.LIZJ(com.ss.android.ugc.aweme.kiwi.presenter.QContext):int");
    }

    public final String LJIL(String str) {
        Map mapLJIILJJIL = LJIILJJIL(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapLJIILJJIL.entrySet()) {
            if (((C1011510cJu) entry.getValue()).LIZJ.LIZ == DCardExposureState.NOT_EXPOSED) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(linkedHashMap.keySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final void LJIILIIL(String eventType, C1011510cJu vhStats) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(vhStats, "vhStats");
        DCardFeedComponent dCardFeedComponentLJIJJ = LJIJJ(eventType);
        if (dCardFeedComponentLJIJJ != null) {
            HashMap<String, C1011510cJu> map = dCardFeedComponentLJIJJ.f11687m;
            String aid = vhStats.LIZ.getAid();
            if (aid == null) {
                aid = "";
            }
            map.put(aid, vhStats);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final void LJIILL(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LifeServiceAlienCardComponent.o.get(eventType).insertCardForDebug(aweme);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final void LJIIJJI(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        DCardFeedComponent dCardFeedComponentLJIJJ = LJIJJ(eventType);
        if (dCardFeedComponentLJIJJ != null) {
            dCardFeedComponentLJIJJ.LJLJI(new DCardAsyncInsertIntent(eventType, aweme, 1, (Aweme) null, AFLambdaS381S0000000_23.get$arr$(249), 24));
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final void LIZLLL(String str, String aid) {
        DCardFeedComponent dCardFeedComponent;
        C1011510cJu c1011510cJu;
        String aid2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (str == null) {
            return;
        }
        for (String str2 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_fresh", "homepage_follow"})) {
            if (!TextUtils.equals(str, str2) && (dCardFeedComponent = DCardFeedComponent.v.get(str2)) != null && (c1011510cJu = (C1011510cJu) dCardFeedComponent.LJJZ().get(aid)) != null) {
                DCardExposureState dCardExposureState = c1011510cJu.LIZJ.LIZ;
                Aweme currentItem = dCardFeedComponent.a.feedDataContext().getCurrentItem();
                if (currentItem != null) {
                    aid2 = currentItem.getAid();
                } else {
                    aid2 = null;
                }
                if (!Intrinsics.areEqual(aid2, aid) && dCardExposureState == DCardExposureState.NOT_EXPOSED) {
                    dCardFeedComponent.f11688t.invoke(aid);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.poi.service.DCardProvideParam r11, boolean r12) throws org.json.JSONException {
        /*
            r10 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            long r8 = java.lang.System.currentTimeMillis()
            int[] r1 = X.C1004380c8P.LIZ
            int r0 = r11.ordinal()
            r2 = r1[r0]
            r6 = 0
            java.lang.String r5 = "homepage_hot"
            r4 = 1
            r1 = 0
            if (r2 == r4) goto L96
            r0 = 2
            if (r2 == r0) goto L8c
            r0 = 3
            java.lang.String r5 = "homepage_fresh"
            if (r2 == r0) goto L5c
            r0 = 4
            if (r2 == r0) goto L55
            r3 = 0
        L25:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "provide param: "
            r2.append(r0)
            r2.append(r11)
            java.lang.String r0 = ", value: "
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = ", used: "
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r8
            r2.append(r0)
            java.lang.String r0 = "ms"
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "DCardServiceImpl"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return r3
        L55:
            if (r12 != 0) goto L93
            java.lang.String r3 = r10.LJIL(r5)
            goto L25
        L5c:
            if (r12 != 0) goto L87
            kotlin.Lazy<java.util.List<X.037D>> r0 = com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl.LIZLLL
            java.lang.Object r3 = r0.getValue()
            java.util.List r3 = (java.util.List) r3
            double r1 = java.lang.Math.random()
            X.0cL2 r0 = com.ss.android.ugc.aweme.poi.dcard.DCardSettings.LIZ()
            X.0cL3 r0 = r0.LIZJ()
            if (r0 == 0) goto L7e
            java.lang.Double r0 = r0.LIZIZ()
            if (r0 == 0) goto L7e
            double r6 = r0.doubleValue()
        L7e:
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 < 0) goto L83
            r4 = 0
        L83:
            int r1 = LJIJJLI(r5, r3, r4)
        L87:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            goto L25
        L8c:
            if (r12 != 0) goto L93
            java.lang.String r3 = r10.LJIL(r5)
            goto L25
        L93:
            java.lang.String r3 = ""
            goto L25
        L96:
            if (r12 != 0) goto Lc1
            kotlin.Lazy<java.util.List<X.037D>> r0 = com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl.LIZJ
            java.lang.Object r3 = r0.getValue()
            java.util.List r3 = (java.util.List) r3
            double r1 = java.lang.Math.random()
            X.0cL2 r0 = com.ss.android.ugc.aweme.poi.dcard.DCardSettings.LIZ()
            X.0cL4 r0 = r0.LJ()
            if (r0 == 0) goto Lb8
            java.lang.Double r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb8
            double r6 = r0.doubleValue()
        Lb8:
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 < 0) goto Lbd
            r4 = 0
        Lbd:
            int r1 = LJIJJLI(r5, r3, r4)
        Lc1:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl.LIZIZ(com.ss.android.ugc.aweme.poi.service.DCardProvideParam, boolean):java.lang.Object");
    }

    public static int LJIJJLI(String eventType, List list, boolean z) throws JSONException {
        String str;
        int size;
        int i;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = CollectionsKt___CollectionsKt.reversed(list).iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            List<String> listLIZ = null;
            if (!it.hasNext()) {
                break;
            }
            C037D c037d = (C037D) it.next();
            if (c037d != null) {
                listLIZ = c037d.LIZ();
            }
            if (listLIZ != null) {
                size = listLIZ.size();
            } else {
                size = 0;
            }
            ArrayList arrayList2 = new ArrayList(size);
            arrayList.add(arrayList2);
            if (listLIZ == null || listLIZ.isEmpty() || ((listLIZ instanceof Collection) && listLIZ.isEmpty())) {
                i = 1;
            } else {
                for (String str2 : listLIZ) {
                    C1011900cKX c1011900cKX = new C1011900cKX();
                    c1011900cKX.LIZ = str2;
                    List<String> usingTypes = c037d.LIZIZ();
                    if (usingTypes == null) {
                        usingTypes = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    Intrinsics.checkNotNullParameter(usingTypes, "usingTypes");
                    Keva keva = DCardFreqControlManager.LIZ;
                    C1011710cKE c1011710cKELIZ = DCardFreqControlManager.LIZ(eventType, c1011900cKX, true, usingTypes);
                    arrayList2.add(c1011710cKELIZ);
                    if (!c1011710cKELIZ.LIZ) {
                        i = 0;
                        break;
                    }
                }
                i = 1;
            }
            i3 = (i3 << 1) | (i ^ 1);
        }
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("accept", i3);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(MiPushCommandMessage.KEY_REASON);
                sb.append(i2);
                String strRelease = StringBuilderCache.release(sb);
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = ((List) next).iterator();
                while (it3.hasNext()) {
                    FreqControlRulesStruct freqControlRulesStruct = ((C1011710cKE) it3.next()).LIZJ;
                    if (freqControlRulesStruct != null && (str = freqControlRulesStruct.type) != null) {
                        arrayList3.add(str);
                    }
                }
                jSONObject.put(strRelease, CollectionsKt___CollectionsKt.joinToString$default(arrayList3, ", ", null, null, 0, null, null, 62, null));
                i2 = i4;
            }
            C1002310c54.LIZLLL("dcard_accept_bits_stats", jSONObject);
        }
        return i3;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    public final void LJII(LifeServiceCardStatus status, Aweme aweme, String str, LifeServiceCardLinkType lifeServiceCardLinkType, String str2) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (aweme != null && aweme.getAwemeType() == 140) {
            C1011780cKL.LIZ(status, aweme, str, lifeServiceCardLinkType, str2);
        } else {
            C1011760cKJ.LIZ(aweme, status, str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c5 A[PHI: r5
      0x00c5: PHI (r5v4 java.lang.String) = (r5v2 java.lang.String), (r5v5 java.lang.String) binds: [B:63:0x00c3, B:61:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r11, java.lang.Integer r12, java.lang.String r13, java.lang.String r14, java.lang.String r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiDCardService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(int r13, android.content.Context r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.Integer r16, java.lang.String r17, java.lang.String r18, java.lang.String r19) throws org.json.JSONException {
        /*
            r12 = this;
            r5 = r18
            r9 = r17
            java.lang.String r4 = ""
            r1 = 1
            if (r16 == 0) goto L2e
            int r0 = r16.intValue()
            if (r0 != r1) goto L25
            java.lang.String r10 = "poi"
        L11:
            int r0 = r13 + 1
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r11 = r19
            r7 = r15
            r6 = r12
            r6.LJIIIZ(r7, r8, r9, r10, r11)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L30
            return
        L25:
            int r0 = r16.intValue()
            if (r0 != 0) goto L2e
            java.lang.String r10 = "product"
            goto L11
        L2e:
            r10 = r4
            goto L11
        L30:
            if (r16 == 0) goto L44
            int r0 = r16.intValue()
            if (r0 != r1) goto L3b
            java.lang.String r1 = "click_graphic_poi"
            goto L45
        L3b:
            int r0 = r16.intValue()
            if (r0 != 0) goto L44
            java.lang.String r1 = "click_graphic_product"
            goto L45
        L44:
            r1 = r4
        L45:
            android.net.Uri r3 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L86
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> L86
            r2.<init>()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "enter_from"
            if (r9 != 0) goto L53
            r9 = r4
        L53:
            r2.put(r0, r9)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "enter_method"
            r2.put(r0, r1)     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = "group_id"
            if (r7 == 0) goto L66
            java.lang.String r0 = r7.getAid()     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L66
            r4 = r0
        L66:
            r2.put(r1, r4)     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = "aweme_type"
            if (r7 == 0) goto L84
            int r0 = r7.getAwemeType()     // Catch: java.lang.Exception -> L86
        L71:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L86
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L86
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Exception -> L86
            android.net.Uri r0 = X.C5798027t.LIZ(r3, r2)     // Catch: java.lang.Exception -> L86
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Exception -> L86
            goto L92
        L84:
            r0 = 0
            goto L71
        L86:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.dc.dca2"
            java.lang.String r2 = "opsltagvdet"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L92:
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r14, r5)
            r0.open()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl.LJIIJ(int, android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
