package kotlin.jvm.internal;

import X.AbstractC21237917x8;
import X.C09B5;
import X.C1430760nE7;
import X.C1621630sBy;
import X.C182W;
import X.C189F;
import X.C189G;
import X.C1989907k6;
import X.C21237217x1;
import X.C21237317x2;
import X.C21237517x4;
import X.C21237617x5;
import X.C21237717x6;
import X.C21237817x7;
import X.C2479009gn;
import X.C941030aUE;
import X.InterfaceC1616790s4A;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteViewModel;
import com.bytedance.android.livesdk.wgamex.gameinvite.GameInviteResponse;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS66S0100100_43 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S0100100_43 aLambdaS66S0100100_43, Object obj) {
        long j;
        boolean z;
        C941030aUE response = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        GameInviteResponse gameInviteResponse = (GameInviteResponse) response.data;
        long j2 = 0;
        if (gameInviteResponse != null) {
            AbstractC21237917x8 abstractC21237917x8LIZ = C21237617x5.LIZ(gameInviteResponse.a, gameInviteResponse.b);
            C2479009gn c2479009gn = gameInviteResponse.b;
            if (c2479009gn != null) {
                j = c2479009gn.LIZ;
            } else {
                j = 0;
            }
            boolean z2 = abstractC21237917x8LIZ instanceof C21237517x4;
            if (z2) {
                C21237517x4 c21237517x4 = (C21237517x4) abstractC21237917x8LIZ;
                c21237517x4.LIZJ = Long.valueOf(aLambdaS66S0100100_43.j1);
                j2 = c21237517x4.LIZIZ.LIZ;
                z = true;
            } else {
                z = false;
            }
            AnchorInviteViewModel anchorInviteViewModel = (AnchorInviteViewModel) aLambdaS66S0100100_43.l0;
            anchorInviteViewModel.e = abstractC21237917x8LIZ;
            anchorInviteViewModel.f.onNext(abstractC21237917x8LIZ);
            AnchorInviteViewModel anchorInviteViewModel2 = (AnchorInviteViewModel) aLambdaS66S0100100_43.l0;
            C21237217x1.LIZIZ((int) anchorInviteViewModel2.c, 3, anchorInviteViewModel2.a, j, j2, z);
            AnchorInviteViewModel anchorInviteViewModel3 = (AnchorInviteViewModel) aLambdaS66S0100100_43.l0;
            C21237317x2.LIZ(true, 100, j, j2, anchorInviteViewModel3.b, anchorInviteViewModel3.a, anchorInviteViewModel3.c);
            long j3 = aLambdaS66S0100100_43.j1;
            if (z2) {
                if (z) {
                    return new C1989907k6(j3, 2);
                }
                if (((C21237517x4) abstractC21237917x8LIZ).LIZIZ.LIZJ == 2) {
                    return new C1989907k6(j3, 1);
                }
                return new C1989907k6(j3, 3);
            }
            if (abstractC21237917x8LIZ instanceof C21237717x6) {
                if (z) {
                    return new C1989907k6(j3, 2);
                }
                if (((C21237717x6) abstractC21237917x8LIZ).LIZIZ.LIZJ == 2) {
                    return new C1989907k6(j3, 1);
                }
                return new C1989907k6(j3, 3);
            }
            if (abstractC21237917x8LIZ instanceof C21237817x7) {
                return new C1989907k6(j3, 1);
            }
            return new C1989907k6(j3, 0);
        }
        AnchorInviteViewModel anchorInviteViewModel4 = (AnchorInviteViewModel) aLambdaS66S0100100_43.l0;
        AbstractC21237917x8 abstractC21237917x8 = anchorInviteViewModel4.e;
        if (abstractC21237917x8 instanceof C21237817x7) {
            j2 = ((C21237817x7) abstractC21237917x8).LIZ.LIZ;
        }
        C21237217x1.LIZIZ((int) anchorInviteViewModel4.c, 3, anchorInviteViewModel4.a, j2, 0L, false);
        throw new IllegalStateException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S0100100_43 aLambdaS66S0100100_43, Object obj) {
        String str;
        C09B5<AnnouncementInfo> c09b5;
        AnnouncementInfo value;
        C182W c182w;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (((AnnouncementApi.AppointmentActionResponse) c1430760nE7.data).getCode() == 0) {
            InterfaceC1616790s4A<String> interfaceC1616790s4AZk1 = ((AnnounceSettingViewModel) aLambdaS66S0100100_43.l0).Zk1();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118fda);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            interfaceC1616790s4AZk1.LIZ(strLJJIII);
            ((AnnounceSettingViewModel) aLambdaS66S0100100_43.l0).kl1().LIZ(IAnnouncementService.CloseAction.ANNOUNCE_CHANGED);
            AnnounceSettingViewModel announceSettingViewModel = (AnnounceSettingViewModel) aLambdaS66S0100100_43.l0;
            long j = aLambdaS66S0100100_43.j1;
            announceSettingViewModel.getClass();
            if (C189G.LIZIZ(Integer.valueOf(announceSettingViewModel.i))) {
                str = "live_trend_page";
            } else if (C189G.LJ(Integer.valueOf(announceSettingViewModel.i))) {
                str = "live_take";
            } else if (C189G.LIZLLL(Integer.valueOf(announceSettingViewModel.i))) {
                str = "live_detail";
            } else if (C189G.LIZJ(Integer.valueOf(announceSettingViewModel.i))) {
                str = "fans_group";
            } else {
                str = "";
            }
            C189F.LJI("livesdk_live_announce_delete", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_method", "annouce_setting"), TuplesKt.to("appointment_id", String.valueOf(j)), TuplesKt.to("enter_from_merge", str)));
            AnnouncementDataSource announcementDataSource = announceSettingViewModel.h;
            if (announcementDataSource != null && (c09b5 = announcementDataSource.b) != null && (value = c09b5.getValue()) != null && (c182w = value.dateInfo) != null) {
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("button_type", "delete"), TuplesKt.to("verify_result", "success"));
                C189F.LIZLLL(announceSettingViewModel.i, mapMutableMapOf);
                C189F.LJ(mapMutableMapOf, c182w);
                C189F.LIZIZ(mapMutableMapOf, announceSettingViewModel.C);
                C189F.LIZJ(announceSettingViewModel.i, mapMutableMapOf);
                C189F.LJI("livesdk_live_announce_setting_submit_click", mapMutableMapOf);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("announce delete failed : ");
            sb.append(((AnnouncementApi.AppointmentActionResponse) c1430760nE7.data).getCode());
            ALogger.d("announcement", StringBuilderCache.release(sb));
            InterfaceC1616790s4A<String> interfaceC1616790s4AZk12 = ((AnnounceSettingViewModel) aLambdaS66S0100100_43.l0).Zk1();
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118fd9);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            interfaceC1616790s4AZk12.LIZ(strLJJIII2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0100100_43(AnnounceSettingViewModel announceSettingViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = announceSettingViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0100100_43(long j, AnchorInviteViewModel anchorInviteViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = anchorInviteViewModel;
    }
}
