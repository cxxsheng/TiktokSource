package kotlin.jvm.internal;

import X.C0PVC;
import X.C1486650ogG;
import X.C1635900sYz;
import X.C1645340soD;
import X.C2562509uG;
import X.C648850PQi;
import X.InterfaceC1614080rzn;
import X.InterfaceC1636390sZm;
import X.InterfaceC957220auL;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.viewmodel.KtvModeOrderSongViewModel;
import com.bytedance.android.livesdk.message.model.PermissionType;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class ALambdaS6S2301000_43 extends Lambda implements Function0 {
    public final int $t;
    public int i5;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S2301000_43 aLambdaS6S2301000_43) {
        long jLongValue;
        Long l;
        Activity topActivity;
        IMiddlewareLiveService liveService;
        InterfaceC957220auL interfaceC957220auLSD;
        int i = aLambdaS6S2301000_43.i5;
        String str = "chorus_order";
        if (i == PermissionType.FansClub.getValue()) {
            FansClubEntranceParams.Page page = FansClubEntranceParams.Page.FansClub;
            KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = (KtvComponentOrderSongViewModel) aLambdaS6S2301000_43.l4;
            RTChorusOperateType rTChorusOperateType = (RTChorusOperateType) aLambdaS6S2301000_43.l3;
            ktvComponentOrderSongViewModel.getClass();
            if (rTChorusOperateType != RTChorusOperateType.ORDER_SONG) {
                str = "chorus_join";
            }
            FansClubEntranceParams fansClubEntranceParams = new FansClubEntranceParams(page, false, str, (String) null, (FansClubEntranceParams.Entrance) null, false, (String) null, 250);
            InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
            if (interfaceC1614080rznLIZJ != null && (interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(fansClubEntranceParams)) != null) {
                interfaceC957220auLSD.show();
            }
        } else if (i == PermissionType.Subscribe.getValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_redirect?entry=vip_user_homepage_popup&url_query=show_joinvip_panel%3D1%26request_page%3D");
            KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel2 = (KtvComponentOrderSongViewModel) aLambdaS6S2301000_43.l4;
            RTChorusOperateType rTChorusOperateType2 = (RTChorusOperateType) aLambdaS6S2301000_43.l3;
            ktvComponentOrderSongViewModel2.getClass();
            if (rTChorusOperateType2 != RTChorusOperateType.ORDER_SONG) {
                str = "chorus_join";
            }
            sb.append(str);
            sb.append("%26author_id%3D");
            sb.append(C0PVC.LJFF());
            String strRelease = StringBuilderCache.release(sb);
            IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
            if (iMiddlewareHostApp != null && (topActivity = iMiddlewareHostApp.getTopActivity()) != null && (liveService = TTLiveServiceMiddleware.getLiveService()) != null) {
                liveService.handleSchema(topActivity, Uri.parse(strRelease));
            }
        } else if (i == PermissionType.SendAssignGift.getValue()) {
            C2562509uG c2562509uG = (C2562509uG) aLambdaS6S2301000_43.l2;
            if (c2562509uG != null && (l = c2562509uG.b) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            SendGiftSource sendGiftSource = SendGiftSource.FastGift;
            IBaseUser iBaseUser = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            Object[] objArr10 = 0;
            Object[] objArr11 = 0;
            Object[] objArr12 = 0;
            Object[] objArr13 = 0;
            Object[] objArr14 = 0;
            Object[] objArr15 = 0;
            Object[] objArr16 = 0;
            Object[] objArr17 = 0;
            Object[] objArr18 = 0;
            Object[] objArr19 = 0;
            Object[] objArr20 = 0;
            Object[] objArr21 = 0;
            Object[] objArr22 = 0;
            Object[] objArr23 = 0;
            Object[] objArr24 = 0;
            Object[] objArr25 = 0;
            Object[] objArr26 = 0;
            Object[] objArr27 = 0;
            Object[] objArr28 = 0;
            Object[] objArr29 = 0;
            int i2 = 0;
            Object[] objArr30 = 0;
            Object[] objArr31 = 0;
            Object[] objArr32 = 0;
            Object[] objArr33 = 0;
            Object[] objArr34 = 0;
            Object[] objArr35 = 0;
            Object[] objArr36 = 0;
            Object[] objArr37 = 0;
            Object[] objArr38 = 0;
            Object[] objArr39 = 0;
            Object[] objArr40 = 0;
            KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel3 = (KtvComponentOrderSongViewModel) aLambdaS6S2301000_43.l4;
            RTChorusOperateType rTChorusOperateType3 = (RTChorusOperateType) aLambdaS6S2301000_43.l3;
            ktvComponentOrderSongViewModel3.getClass();
            if (rTChorusOperateType3 != RTChorusOperateType.ORDER_SONG) {
                str = "chorus_join";
            }
            long j = 0;
            ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).sendGift(new C1645340soD(jLongValue, sendGiftSource, iBaseUser, objArr29 == true ? 1 : 0, i2, objArr40 == true ? 1 : 0, str, objArr28 == true ? 1 : 0, objArr27 == true ? 1 : 0, objArr26 == true ? 1 : 0, objArr39 == true ? 1 : 0, objArr25 == true ? 1 : 0, objArr24 == true ? 1 : 0, objArr38 == true ? 1 : 0, objArr23 == true ? 1 : 0, objArr37 == true ? 1 : 0, objArr36 == true ? 1 : 0, objArr22 == true ? 1 : 0, j, objArr21 == true ? 1 : 0, objArr35 == true ? 1 : 0, objArr20 == true ? 1 : 0, objArr34 == true ? 1 : 0, objArr33 == true ? 1 : 0, objArr19 == true ? 1 : 0, objArr18 == true ? 1 : 0, objArr17 == true ? 1 : 0, objArr16 == true ? 1 : 0, objArr15 == true ? 1 : 0, objArr14 == true ? 1 : 0, objArr13 == true ? 1 : 0, objArr32 == true ? 1 : 0, j, objArr12 == true ? 1 : 0, objArr11 == true ? 1 : 0, objArr31 == true ? 1 : 0, objArr10 == true ? 1 : 0, objArr9 == true ? 1 : 0, objArr8 == true ? 1 : 0, objArr7 == true ? 1 : 0, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, objArr30 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, -68, 262143), 1);
        }
        C648850PQi.LJIIJJI(MapsKt__MapsKt.mapOf(TuplesKt.to("limit_type", aLambdaS6S2301000_43.s0), TuplesKt.to("popup_type", aLambdaS6S2301000_43.s1), TuplesKt.to("btn_type", "confirm")));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S2301000_43 aLambdaS6S2301000_43) {
        long jLongValue;
        Long l;
        Activity topActivity;
        IMiddlewareLiveService liveService;
        InterfaceC957220auL interfaceC957220auLSD;
        int i = aLambdaS6S2301000_43.i5;
        String str = "chorus_order";
        if (i == PermissionType.FansClub.getValue()) {
            FansClubEntranceParams.Page page = FansClubEntranceParams.Page.FansClub;
            KtvModeOrderSongViewModel ktvModeOrderSongViewModel = (KtvModeOrderSongViewModel) aLambdaS6S2301000_43.l4;
            RTChorusOperateType rTChorusOperateType = (RTChorusOperateType) aLambdaS6S2301000_43.l3;
            ktvModeOrderSongViewModel.getClass();
            if (rTChorusOperateType != RTChorusOperateType.ORDER_SONG) {
                str = "chorus_join";
            }
            FansClubEntranceParams fansClubEntranceParams = new FansClubEntranceParams(page, false, str, (String) null, (FansClubEntranceParams.Entrance) null, false, (String) null, 250);
            InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
            if (interfaceC1614080rznLIZJ != null && (interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(fansClubEntranceParams)) != null) {
                interfaceC957220auLSD.show();
            }
        } else if (i == PermissionType.Subscribe.getValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_redirect?entry=vip_user_homepage_popup&url_query=show_joinvip_panel%3D1%26request_page%3D");
            KtvModeOrderSongViewModel ktvModeOrderSongViewModel2 = (KtvModeOrderSongViewModel) aLambdaS6S2301000_43.l4;
            RTChorusOperateType rTChorusOperateType2 = (RTChorusOperateType) aLambdaS6S2301000_43.l3;
            ktvModeOrderSongViewModel2.getClass();
            if (rTChorusOperateType2 != RTChorusOperateType.ORDER_SONG) {
                str = "chorus_join";
            }
            sb.append(str);
            sb.append("%26author_id%3D");
            sb.append(C0PVC.LJFF());
            String strRelease = StringBuilderCache.release(sb);
            IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
            if (iMiddlewareHostApp != null && (topActivity = iMiddlewareHostApp.getTopActivity()) != null && (liveService = TTLiveServiceMiddleware.getLiveService()) != null) {
                liveService.handleSchema(topActivity, Uri.parse(strRelease));
            }
        } else if (i == PermissionType.SendAssignGift.getValue()) {
            C2562509uG c2562509uG = (C2562509uG) aLambdaS6S2301000_43.l2;
            if (c2562509uG != null && (l = c2562509uG.b) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            SendGiftSource sendGiftSource = SendGiftSource.FastGift;
            IBaseUser iBaseUser = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            Object[] objArr10 = 0;
            Object[] objArr11 = 0;
            Object[] objArr12 = 0;
            Object[] objArr13 = 0;
            Object[] objArr14 = 0;
            Object[] objArr15 = 0;
            Object[] objArr16 = 0;
            Object[] objArr17 = 0;
            Object[] objArr18 = 0;
            Object[] objArr19 = 0;
            Object[] objArr20 = 0;
            Object[] objArr21 = 0;
            Object[] objArr22 = 0;
            Object[] objArr23 = 0;
            Object[] objArr24 = 0;
            Object[] objArr25 = 0;
            Object[] objArr26 = 0;
            Object[] objArr27 = 0;
            Object[] objArr28 = 0;
            Object[] objArr29 = 0;
            int i2 = 0;
            Object[] objArr30 = 0;
            Object[] objArr31 = 0;
            Object[] objArr32 = 0;
            Object[] objArr33 = 0;
            Object[] objArr34 = 0;
            Object[] objArr35 = 0;
            Object[] objArr36 = 0;
            Object[] objArr37 = 0;
            Object[] objArr38 = 0;
            Object[] objArr39 = 0;
            Object[] objArr40 = 0;
            KtvModeOrderSongViewModel ktvModeOrderSongViewModel3 = (KtvModeOrderSongViewModel) aLambdaS6S2301000_43.l4;
            RTChorusOperateType rTChorusOperateType3 = (RTChorusOperateType) aLambdaS6S2301000_43.l3;
            ktvModeOrderSongViewModel3.getClass();
            if (rTChorusOperateType3 != RTChorusOperateType.ORDER_SONG) {
                str = "chorus_join";
            }
            long j = 0;
            ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).sendGift(new C1645340soD(jLongValue, sendGiftSource, iBaseUser, objArr29 == true ? 1 : 0, i2, objArr40 == true ? 1 : 0, str, objArr28 == true ? 1 : 0, objArr27 == true ? 1 : 0, objArr26 == true ? 1 : 0, objArr39 == true ? 1 : 0, objArr25 == true ? 1 : 0, objArr24 == true ? 1 : 0, objArr38 == true ? 1 : 0, objArr23 == true ? 1 : 0, objArr37 == true ? 1 : 0, objArr36 == true ? 1 : 0, objArr22 == true ? 1 : 0, j, objArr21 == true ? 1 : 0, objArr35 == true ? 1 : 0, objArr20 == true ? 1 : 0, objArr34 == true ? 1 : 0, objArr33 == true ? 1 : 0, objArr19 == true ? 1 : 0, objArr18 == true ? 1 : 0, objArr17 == true ? 1 : 0, objArr16 == true ? 1 : 0, objArr15 == true ? 1 : 0, objArr14 == true ? 1 : 0, objArr13 == true ? 1 : 0, objArr32 == true ? 1 : 0, j, objArr12 == true ? 1 : 0, objArr11 == true ? 1 : 0, objArr31 == true ? 1 : 0, objArr10 == true ? 1 : 0, objArr9 == true ? 1 : 0, objArr8 == true ? 1 : 0, objArr7 == true ? 1 : 0, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, objArr30 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, -68, 262143), 1);
        }
        C648850PQi.LJIIJJI(MapsKt__MapsKt.mapOf(TuplesKt.to("limit_type", aLambdaS6S2301000_43.s0), TuplesKt.to("popup_type", aLambdaS6S2301000_43.s1), TuplesKt.to("btn_type", "confirm")));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2301000_43(int i, KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, RTChorusOperateType rTChorusOperateType, C2562509uG c2562509uG, String str, String str2, int i2) {
        super(0);
        this.$t = i2;
        this.i5 = i;
        this.l4 = ktvComponentOrderSongViewModel;
        this.l3 = rTChorusOperateType;
        this.l2 = c2562509uG;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2301000_43(int i, KtvModeOrderSongViewModel ktvModeOrderSongViewModel, RTChorusOperateType rTChorusOperateType, C2562509uG c2562509uG, String str, String str2, int i2) {
        super(0);
        this.$t = i2;
        this.i5 = i;
        this.l4 = ktvModeOrderSongViewModel;
        this.l3 = rTChorusOperateType;
        this.l2 = c2562509uG;
        this.s0 = str;
        this.s1 = str2;
    }
}
