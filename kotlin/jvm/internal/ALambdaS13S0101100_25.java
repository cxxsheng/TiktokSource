package kotlin.jvm.internal;

import X.C1139710feg;
import X.C1141860fi9;
import X.C1141870fiA;
import X.C1148560fsx;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C20936016pX;
import X.C549160LYx;
import X.InterfaceC1115010f0q;
import X.InterfaceC1148620ft3;
import X.InterfaceC1148640ft5;
import X.InterfaceC20867216eR;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.vip.presenter.VipEmojiTemplatePresenter;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask;
import com.ss.android.ugc.aweme.goldbooster.popup.LostUserBigRedPacketDialogTask;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS13S0101100_25 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0101100_25 aLambdaS13S0101100_25, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - aLambdaS13S0101100_25.j2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception:{");
        sb.append(Log.getStackTraceString(th));
        sb.append('}');
        String strRelease = StringBuilderCache.release(sb);
        boolean z = ((BigRedPacketDialogTask) aLambdaS13S0101100_25.l0).d;
        int i = aLambdaS13S0101100_25.i1;
        int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - ((BigRedPacketDialogTask) aLambdaS13S0101100_25.l0).c);
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        C1141860fi9.LJFF("request_luck_draw_success", strRelease, "feed", -99, -99, Boolean.FALSE, z, i, iCurrentTimeMillis2, iCurrentTimeMillis, -1, message, "");
        C549160LYx.LIZ((BigRedPacketDialogTask) aLambdaS13S0101100_25.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0101100_25 aLambdaS13S0101100_25, Object obj) {
        String str;
        ((VipEmojiTemplatePresenter) aLambdaS13S0101100_25.l0).LIZ.dismissDownloadingDialog();
        ((InterfaceC1148640ft5) C1486800ogV.LIZ(InterfaceC1148620ft3.class)).getPrivilegeSlardarMonitor().LJI(aLambdaS13S0101100_25.i1, SystemClock.uptimeMillis() - aLambdaS13S0101100_25.j2, ((VipEmojiTemplatePresenter) aLambdaS13S0101100_25.l0).LJ);
        InterfaceC1115010f0q interfaceC1115010f0q = ((VipEmojiTemplatePresenter) aLambdaS13S0101100_25.l0).LIZ;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b7a2);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        interfaceC1115010f0q.dismissWithToast(strLJJIII);
        VipEmojiTemplatePresenter vipEmojiTemplatePresenter = (VipEmojiTemplatePresenter) aLambdaS13S0101100_25.l0;
        String requestPage = vipEmojiTemplatePresenter.LIZIZ;
        String authorId = vipEmojiTemplatePresenter.LIZJ;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        boolean z = false;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage), TuplesKt.to("emoji_scale", "sample"), TuplesKt.to("emoji_type", "sample"));
        String strLIZIZ = C1148560fsx.LIZIZ();
        if (authorId.length() > 0 && !Intrinsics.areEqual(strLIZIZ, authorId)) {
            z = true;
        } else {
            authorId = strLIZIZ;
        }
        mapMutableMapOf.put("anchor_id", authorId);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapMutableMapOf.put("is_admin", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_livevip_anchor_emoji_upload_success", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS13S0101100_25 aLambdaS13S0101100_25, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - aLambdaS13S0101100_25.j2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client request error, errorMsg = ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALog.i("LostUserBigRedPacketDialogTask", StringBuilderCache.release(sb));
        C549160LYx.LIZ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0, false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("exception:{");
        sb2.append(Log.getStackTraceString(th));
        sb2.append('}');
        String strRelease = StringBuilderCache.release(sb2);
        boolean z = ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0).b;
        int i = aLambdaS13S0101100_25.i1;
        int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0).d);
        String message2 = th.getMessage();
        if (message2 == null) {
            message2 = "";
        }
        C1141860fi9.LJFF("request_luck_draw_success", strRelease, "lost_user", -99, -99, Boolean.FALSE, z, i, iCurrentTimeMillis2, iCurrentTimeMillis, -1, message2, "");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS13S0101100_25 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS13S0101100_25.invoke$1(kotlin.jvm.internal.ALambdaS13S0101100_25, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S0101100_25 aLambdaS13S0101100_25, Object obj) {
        boolean z;
        int errorCode;
        boolean z2;
        Integer numValueOf;
        Integer numValueOf2;
        String strLJIJI;
        C1139710feg c1139710feg = (C1139710feg) obj;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - aLambdaS13S0101100_25.j2);
        if (c1139710feg != null && c1139710feg.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z && c1139710feg.LIZ() != null) {
            C1141870fiA c1141870fiA = (C1141870fiA) c1139710feg.LIZ();
            if (c1141870fiA != null && c1141870fiA.LJJIIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Boolean boolValueOf = null;
            if (z2) {
                C1141870fiA c1141870fiA2 = (C1141870fiA) c1139710feg.LIZ();
                if (c1141870fiA2 != null) {
                    LostUserBigRedPacketDialogTask lostUserBigRedPacketDialogTask = (LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0;
                    int i = aLambdaS13S0101100_25.i1;
                    lostUserBigRedPacketDialogTask.a = c1141870fiA2;
                    C549160LYx.LIZ(lostUserBigRedPacketDialogTask, true);
                    Integer numValueOf3 = Integer.valueOf(c1141870fiA2.LJJII());
                    Integer numValueOf4 = Integer.valueOf(c1141870fiA2.LJIJJLI());
                    C1141870fiA c1141870fiA3 = (C1141870fiA) c1139710feg.LIZ();
                    if (c1141870fiA3 != null) {
                        boolValueOf = Boolean.valueOf(c1141870fiA3.LJIILJJIL());
                    }
                    C1141860fi9.LJII("request_luck_draw_success", "lost_user", numValueOf3, numValueOf4, boolValueOf, lostUserBigRedPacketDialogTask.b, i, (int) (System.currentTimeMillis() - lostUserBigRedPacketDialogTask.d), iCurrentTimeMillis, 0, "");
                }
            } else {
                C549160LYx.LIZ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0, false);
                C1141870fiA c1141870fiA4 = (C1141870fiA) c1139710feg.LIZ();
                if (c1141870fiA4 != null) {
                    numValueOf = Integer.valueOf(c1141870fiA4.LJJII());
                } else {
                    numValueOf = null;
                }
                C1141870fiA c1141870fiA5 = (C1141870fiA) c1139710feg.LIZ();
                if (c1141870fiA5 != null) {
                    numValueOf2 = Integer.valueOf(c1141870fiA5.LJIJJLI());
                } else {
                    numValueOf2 = null;
                }
                C1141870fiA c1141870fiA6 = (C1141870fiA) c1139710feg.LIZ();
                if (c1141870fiA6 != null) {
                    boolValueOf = Boolean.valueOf(c1141870fiA6.LJIILJJIL());
                }
                boolean z3 = ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0).b;
                int i2 = aLambdaS13S0101100_25.i1;
                int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0).d);
                C1141870fiA c1141870fiA7 = (C1141870fiA) c1139710feg.LIZ();
                if (c1141870fiA7 != null && (strLJIJI = c1141870fiA7.LJIJI()) != null) {
                    str = strLJIJI;
                }
                C1141860fi9.LJFF("request_luck_draw_success", "is pop false", "lost_user", numValueOf, numValueOf2, boolValueOf, z3, i2, iCurrentTimeMillis2, iCurrentTimeMillis, 0, "", str);
            }
        } else {
            C549160LYx.LIZ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0, false);
            if (c1139710feg != null && c1139710feg.LIZLLL()) {
                C1141860fi9.LJFF("request_luck_draw_success", "response is null", "lost_user", -99, -99, Boolean.FALSE, ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0).b, aLambdaS13S0101100_25.i1, (int) (System.currentTimeMillis() - ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0).d), iCurrentTimeMillis, 0, "", "");
            } else {
                boolean z4 = ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0).b;
                int i3 = aLambdaS13S0101100_25.i1;
                int iCurrentTimeMillis3 = (int) (System.currentTimeMillis() - ((LostUserBigRedPacketDialogTask) aLambdaS13S0101100_25.l0).d);
                if (c1139710feg != null) {
                    errorCode = c1139710feg.getErrorCode();
                } else {
                    errorCode = -1;
                }
                String strLIZJ = c1139710feg.LIZJ();
                if (strLIZJ != null) {
                    str = strLIZJ;
                }
                C1141860fi9.LJFF("request_luck_draw_success", "request failure", "lost_user", -99, -99, Boolean.FALSE, z4, i3, iCurrentTimeMillis3, iCurrentTimeMillis, errorCode, str, "");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0101100_25(long j, LostUserBigRedPacketDialogTask lostUserBigRedPacketDialogTask, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j2 = j;
        this.l0 = lostUserBigRedPacketDialogTask;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0101100_25(long j, BigRedPacketDialogTask bigRedPacketDialogTask, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j2 = j;
        this.l0 = bigRedPacketDialogTask;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0101100_25(VipEmojiTemplatePresenter vipEmojiTemplatePresenter, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = vipEmojiTemplatePresenter;
        this.j2 = j;
        this.i1 = i;
    }
}
