package kotlin.jvm.internal;

import X.AbstractC1597450rYy;
import X.C1599120rbf;
import X.C1599300rbx;
import X.C1600140rdJ;
import X.C1600150rdK;
import X.C1600180rdN;
import X.C1600560rdz;
import X.C1625750sIc;
import X.C1642500sjd;
import X.C1645280so7;
import X.C1756906nc;
import X.C1GEZ;
import X.C2354271Gz0;
import X.C2354331Gz6;
import X.C274780Aj3;
import X.InterfaceC1605650rmC;
import X.InterfaceC1625680sIV;
import X.InterfaceC1773006qD;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.messagewindow.framework.process.card.InterceptShowPs;
import com.bytedance.android.live.profit.player.EnterEffectProfilePreviewView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayDataStore;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.TrayStatus;
import com.bytedance.android.livesdk.gift.platform.format.service.FormatSendGiftService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class ALambdaS114S1200000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        ((GiftExtraRepo) aLambdaS114S1200000_32.l2).LJJ((List) aLambdaS114S1200000_32.l1, aLambdaS114S1200000_32.s0, null, AFLambdaS330S0000000_32.get$arr$(139));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        ((CrossRoomTrayDataStore) aLambdaS114S1200000_32.l2).n.put(aLambdaS114S1200000_32.s0, TrayStatus.Busy);
        InterfaceC21118217dp<CrossRoomTrayDataStore, Map<String, C1642500sjd>> interfaceC21118217dpLJIIJ = ((CrossRoomTrayDataStore) aLambdaS114S1200000_32.l2).LJIIJ();
        Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) mutateExternal.LIZIZ(((CrossRoomTrayDataStore) aLambdaS114S1200000_32.l2).LJIIJ()));
        C1642500sjd c1642500sjd = (C1642500sjd) aLambdaS114S1200000_32.l1;
        mutableMap.put(c1642500sjd.LIZLLL, c1642500sjd);
        mutateExternal.LIZ(interfaceC21118217dpLJIIJ, mutableMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) throws JSONException {
        String traceId;
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            CustomApiServerException customApiServerException = (CustomApiServerException) th;
            String traceId2 = customApiServerException.getTraceId();
            if (traceId2 != null && traceId2.length() != 0) {
                traceId = customApiServerException.getTraceId();
                Intrinsics.checkNotNull(traceId);
            } else {
                traceId = aLambdaS114S1200000_32.s0;
            }
            ((FormatSendGiftService) aLambdaS114S1200000_32.l2).LIZLLL(th, (C1645280so7) aLambdaS114S1200000_32.l1, traceId);
        } else {
            FormatSendGiftService formatSendGiftService = (FormatSendGiftService) aLambdaS114S1200000_32.l2;
            Intrinsics.checkNotNull(th);
            formatSendGiftService.LIZLLL(th, (C1645280so7) aLambdaS114S1200000_32.l1, aLambdaS114S1200000_32.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        String string;
        C1625750sIc toFail = (C1625750sIc) obj;
        Intrinsics.checkNotNullParameter(toFail, "$this$toFail");
        Pair[] pairArr = new Pair[2];
        Object identity = ((InterfaceC1625680sIV) aLambdaS114S1200000_32.l1).getIdentity();
        if (identity == null || (string = identity.toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("strategy_id", string);
        pairArr[1] = TuplesKt.to("step", "retry_limit");
        toFail.LIZ(pairArr);
        InterceptShowPs interceptShowPs = (InterceptShowPs) aLambdaS114S1200000_32.l2;
        InterfaceC1625680sIV interfaceC1625680sIV = (InterfaceC1625680sIV) aLambdaS114S1200000_32.l1;
        String str = aLambdaS114S1200000_32.s0;
        interceptShowPs.getClass();
        toFail.LIZJ = InterceptShowPs.LJI(interfaceC1625680sIV, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        String string;
        C1625750sIc toFail = (C1625750sIc) obj;
        Intrinsics.checkNotNullParameter(toFail, "$this$toFail");
        Pair[] pairArr = new Pair[2];
        Object identity = ((InterfaceC1625680sIV) aLambdaS114S1200000_32.l1).getIdentity();
        if (identity == null || (string = identity.toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("strategy_id", string);
        pairArr[1] = TuplesKt.to("step", "continue_fail");
        toFail.LIZ(pairArr);
        InterceptShowPs interceptShowPs = (InterceptShowPs) aLambdaS114S1200000_32.l2;
        InterfaceC1625680sIV interfaceC1625680sIV = (InterfaceC1625680sIV) aLambdaS114S1200000_32.l1;
        String str = aLambdaS114S1200000_32.s0;
        interceptShowPs.getClass();
        toFail.LIZJ = InterceptShowPs.LJI(interfaceC1625680sIV, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        RenderEntity renderEntity = (RenderEntity) aLambdaS114S1200000_32.l1;
        C1600180rdN c1600180rdN = (C1600180rdN) aLambdaS114S1200000_32.l2;
        int i = c1600180rdN.LIZJ + 1;
        c1600180rdN.LIZJ = i;
        C1600560rdz c1600560rdz = new C1600560rdz(i);
        renderEntity.getClass();
        renderEntity.LIZ(c1600560rdz.getClass(), c1600560rdz);
        Uri uriLIZ = ((C1600180rdN) aLambdaS114S1200000_32.l2).LIZIZ.LIZ(aLambdaS114S1200000_32.s0);
        if (uriLIZ != null) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(view.getContext(), uriLIZ);
        }
        InterfaceC1773006qD interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ();
        if (interfaceC1773006qDLJIIJ != null) {
            HashMap map = new HashMap();
            map.put("position", "live");
            map.put("position_page", "official_danmu");
            map.put("resource_scene", "logo");
            interfaceC1773006qDLJIIJ.LIZLLL("activity_ad_click", "official_danmu", null, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        String string;
        C1625750sIc toFail = (C1625750sIc) obj;
        Intrinsics.checkNotNullParameter(toFail, "$this$toFail");
        Pair[] pairArr = new Pair[2];
        Object identity = ((InterfaceC1625680sIV) aLambdaS114S1200000_32.l1).getIdentity();
        if (identity == null || (string = identity.toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("strategy_id", string);
        pairArr[1] = TuplesKt.to("step", "rx_error");
        toFail.LIZ(pairArr);
        InterceptShowPs interceptShowPs = (InterceptShowPs) aLambdaS114S1200000_32.l2;
        InterfaceC1625680sIV interfaceC1625680sIV = (InterfaceC1625680sIV) aLambdaS114S1200000_32.l1;
        String str = aLambdaS114S1200000_32.s0;
        interceptShowPs.getClass();
        toFail.LIZJ = InterceptShowPs.LJI(interfaceC1625680sIV, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        String string;
        C1625750sIc toFail = (C1625750sIc) obj;
        Intrinsics.checkNotNullParameter(toFail, "$this$toFail");
        Pair[] pairArr = new Pair[2];
        Object identity = ((InterfaceC1625680sIV) aLambdaS114S1200000_32.l1).getIdentity();
        if (identity == null || (string = identity.toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("strategy_id", string);
        pairArr[1] = TuplesKt.to("step", "condition_unsatisfy");
        toFail.LIZ(pairArr);
        InterceptShowPs interceptShowPs = (InterceptShowPs) aLambdaS114S1200000_32.l2;
        InterfaceC1625680sIV interfaceC1625680sIV = (InterfaceC1625680sIV) aLambdaS114S1200000_32.l1;
        String str = aLambdaS114S1200000_32.s0;
        interceptShowPs.getClass();
        toFail.LIZJ = InterceptShowPs.LJI(interfaceC1625680sIV, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        String message;
        AbstractC1597450rYy abstractC1597450rYy = (AbstractC1597450rYy) obj;
        List list = (List) abstractC1597450rYy.LIZIZ();
        if (list == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MaskSrc list create failed: ");
            Throwable thLIZ = abstractC1597450rYy.LIZ();
            if (thLIZ != null) {
                message = thLIZ.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            ALogger.w("EnterEffectProfilePreview", StringBuilderCache.release(sb));
        } else {
            InterfaceC1605650rmC interfaceC1605650rmC = (InterfaceC1605650rmC) aLambdaS114S1200000_32.l1;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C2354331Gz6) interfaceC1605650rmC).LJ((C1GEZ) it.next());
            }
            ((C2354331Gz6) ((InterfaceC1605650rmC) aLambdaS114S1200000_32.l1)).LIZ((EnterEffectProfilePreviewView) aLambdaS114S1200000_32.l2);
            C2354271Gz0.LIZ((InterfaceC1605650rmC) aLambdaS114S1200000_32.l1, aLambdaS114S1200000_32.s0, true, false, false, null, 28);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle schema ");
        sb.append(aLambdaS114S1200000_32.s0);
        C1599300rbx.LIZ(StringBuilderCache.release(sb));
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(view.getContext(), aLambdaS114S1200000_32.s0);
        C1600150rdK c1600150rdK = (C1600150rdK) aLambdaS114S1200000_32.l2;
        Map<String, String> map = ((C1599120rbf) aLambdaS114S1200000_32.l1).LJIIIZ;
        c1600150rdK.getClass();
        MiddlewareLiveLogger.inst().sendLog("livesdk_redpacket_scene_egg_click", map, IRoom.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS114S1200000_32 aLambdaS114S1200000_32, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        RenderEntity renderEntity = (RenderEntity) aLambdaS114S1200000_32.l1;
        C1600140rdJ c1600140rdJ = (C1600140rdJ) aLambdaS114S1200000_32.l2;
        int i = c1600140rdJ.LIZLLL + 1;
        c1600140rdJ.LIZLLL = i;
        C1600560rdz c1600560rdz = new C1600560rdz(i);
        renderEntity.getClass();
        renderEntity.LIZ(c1600560rdz.getClass(), c1600560rdz);
        Uri uriLIZ = ((C1600140rdJ) aLambdaS114S1200000_32.l2).LIZJ.LIZ(aLambdaS114S1200000_32.s0);
        if (uriLIZ != null) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(view.getContext(), uriLIZ);
        }
        InterfaceC1773006qD interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ();
        if (interfaceC1773006qDLJIIJ != null) {
            HashMap map = new HashMap();
            map.put("position", "live");
            map.put("position_page", "official_danmu");
            map.put("resource_scene", "logo");
            interfaceC1773006qDLJIIJ.LIZLLL("activity_ad_click", "official_danmu", null, map);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S1200000_32(GiftExtraRepo giftExtraRepo, GiftExtraRepo giftExtraRepo2, List<Long> list, String str) {
        super(1);
        this.$t = str;
        this.l2 = giftExtraRepo;
        this.l1 = giftExtraRepo2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S1200000_32(String str, C1600150rdK c1600150rdK, C1599120rbf c1599120rbf, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c1600150rdK;
        this.l1 = c1599120rbf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S1200000_32(RenderEntity renderEntity, C1600140rdJ c1600140rdJ, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = renderEntity;
        this.l2 = c1600140rdJ;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S1200000_32(RenderEntity renderEntity, C1600180rdN c1600180rdN, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = renderEntity;
        this.l2 = c1600180rdN;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S1200000_32(EnterEffectProfilePreviewView enterEffectProfilePreviewView, InterfaceC1605650rmC interfaceC1605650rmC, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = enterEffectProfilePreviewView;
        this.l1 = interfaceC1605650rmC;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S1200000_32(InterfaceC1625680sIV interfaceC1625680sIV, InterceptShowPs interceptShowPs, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1625680sIV;
        this.l2 = interceptShowPs;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S1200000_32(CrossRoomTrayDataStore crossRoomTrayDataStore, String str, C1642500sjd c1642500sjd, int i) {
        super(1);
        this.$t = i;
        this.l2 = crossRoomTrayDataStore;
        this.s0 = str;
        this.l1 = c1642500sjd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S1200000_32(String str, FormatSendGiftService formatSendGiftService, C1645280so7 c1645280so7, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = formatSendGiftService;
        this.l1 = c1645280so7;
    }
}
