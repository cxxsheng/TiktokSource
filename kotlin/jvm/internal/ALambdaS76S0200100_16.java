package kotlin.jvm.internal;

import X.C0RBE;
import X.C0RLW;
import X.C0RLY;
import X.C2268221DjV;
import X.C684050Qlc;
import X.C698520RLj;
import X.InterfaceC698430RLa;
import android.app.Activity;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.property.EnableLivePhoto;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanEffectMsgHandler;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public class ALambdaS76S0200100_16 extends Lambda implements Function2 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S0200100_16 aLambdaS76S0200100_16, Object obj, Object obj2) {
        String str = (String) obj;
        ((Number) obj2).intValue();
        if (str != null) {
            ScanEffectMsgHandler scanEffectMsgHandler = (ScanEffectMsgHandler) aLambdaS76S0200100_16.l1;
            CommonScanItem commonScanItem = (CommonScanItem) aLambdaS76S0200100_16.l0;
            long j = aLambdaS76S0200100_16.j2;
            ((C0RLY) scanEffectMsgHandler.e.getValue(scanEffectMsgHandler, ScanEffectMsgHandler.k[2])).LIZLLL(str);
            ScanEffectMsgHandler.LJII(scanEffectMsgHandler, j, str, commonScanItem);
        }
        ((ScanEffectMsgHandler) aLambdaS76S0200100_16.l1).j = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS76S0200100_16 aLambdaS76S0200100_16, Object obj, Object obj2) {
        String str = (String) obj;
        ((Number) obj2).intValue();
        if (str != null) {
            C0RLW c0rlw = (C0RLW) aLambdaS76S0200100_16.l1;
            CommonScanItem commonScanItem = (CommonScanItem) aLambdaS76S0200100_16.l0;
            long j = aLambdaS76S0200100_16.j2;
            ((C0RLY) c0rlw.k.getValue(c0rlw, C0RLW.r[3])).LIZLLL(str);
            C0RLW.t0(c0rlw, j, str, commonScanItem);
        }
        ((C0RLW) aLambdaS76S0200100_16.l1).p = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S0200100_16 aLambdaS76S0200100_16, Object obj, Object obj2) {
        String str;
        String str2 = (String) obj;
        if (((Number) obj2).intValue() == -1 && ((ScanShootScene) aLambdaS76S0200100_16.l1).s > 0 && EnableLivePhoto.LIZIZ()) {
            final ScanShootScene scanShootScene = (ScanShootScene) aLambdaS76S0200100_16.l1;
            scanShootScene.s--;
            SceneExtensionsKt.LIZLLL(scanShootScene, new Runnable() { // from class: X.0R0a
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    scanShootScene.i3();
                }
            }, 50L);
            CukaieManifest.LJFF().i("livephoto: scan take photo wrong, try retake");
        } else if (str2 != null) {
            ScanShootScene scanShootScene2 = (ScanShootScene) aLambdaS76S0200100_16.l1;
            long j = aLambdaS76S0200100_16.j2;
            Boolean bool = (Boolean) aLambdaS76S0200100_16.l0;
            ScanParam scanParamLJJ = scanShootScene2.getShortVideoContext().LJJ();
            scanParamLJJ.getClass();
            scanParamLJJ.d = "shoot_scan";
            C684050Qlc.LIZ.getClass();
            scanParamLJJ.LIZIZ(C684050Qlc.LIZIZ);
            if (Intrinsics.areEqual(scanShootScene2.getShortVideoContext().LJJ().k, "question")) {
                VisualSearchParams visualSearchParams = new VisualSearchParams(scanShootScene2.getShortVideoContext().getEditReportModel().getEnterFrom(), scanShootScene2.getShortVideoContext().LJJ().b, null, "take_photo", "click_record", scanShootScene2.getShortVideoContext().m6, null, "result", 0, Float.valueOf(0.6f), null, null, 1, 1, Boolean.FALSE, null, null, 0, Long.valueOf(j), null, null, null, Boolean.FALSE, null, null, null, "question", null, null, null, null, null, "question", null, null, null, null, null, null, null, 0, null, null);
                if (bool != null) {
                    if (bool.booleanValue()) {
                        str = "balance";
                    } else {
                        str = "unbalance";
                    }
                    visualSearchParams.setScanBalanceStatus(str);
                }
                Activity activityRequireActivity = scanShootScene2.requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                C698520RLj.LIZIZ(str2, null, visualSearchParams, activityRequireActivity);
            } else {
                ((C0RLY) scanShootScene2.f12528m.getValue()).LIZLLL(str2);
                if (scanShootScene2.getActivity() != null) {
                    if (!C0RBE.LIZ()) {
                        Activity activityRequireActivity2 = scanShootScene2.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                        IScanExtService.Builder builder = new IScanExtService.Builder();
                        builder.pageType("result");
                        builder.supportPublish(C0RBE.LIZIZ(scanShootScene2.getShortVideoContext()) ? 1 : 0);
                        builder.pageRatio(0.6f);
                        builder.showBg(1);
                        String enterFrom = scanShootScene2.getShortVideoContext().getEditReportModel().getEnterFrom();
                        if (enterFrom.length() <= 0) {
                            enterFrom = scanShootScene2.getShortVideoContext().LJJ().c;
                        }
                        builder.enterFrom(enterFrom);
                        builder.enterFromSecond(scanShootScene2.getShortVideoContext().LJJ().b);
                        builder.qrcodeEnterMethod("click_record");
                        builder.groupId(scanShootScene2.getShortVideoContext().m6);
                        String str3 = scanShootScene2.getShortVideoContext().LJJ().k;
                        if (str3 == null) {
                            str3 = "scan";
                        }
                        builder.scanTabName(str3);
                        builder.searchFrom("take_photo");
                        builder.clickSearchAt(System.currentTimeMillis());
                        builder.showSelector(1);
                        ScanHistory scanHistory = new ScanHistory("", 0L, str2, CollectionsKt__CollectionsKt.emptyList(), null);
                        IScanExtService.MobBuilder mobBuilder = new IScanExtService.MobBuilder();
                        mobBuilder.setEnterFrom(ScanMobHelper.LIZIZ());
                        mobBuilder.setScanType(scanShootScene2.getShortVideoContext().LJJ().d);
                        scanShootScene2.getShortVideoContext();
                        C698520RLj.LIZJ(activityRequireActivity2, builder, scanHistory, mobBuilder, false);
                    } else {
                        ((InterfaceC698430RLa) scanShootScene2.n.getValue()).LIZIZ();
                        String str4 = ScanMobHelper.LJI;
                        Activity activityRequireActivity3 = scanShootScene2.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(activityRequireActivity3, "requireActivity(...)");
                        AVPerformance.a.step("shoot_scan_edit_sticker_show", "enterEdit");
                        C2268221DjV.LIZ().LJLJJLL().LIZLLL(activityRequireActivity3, str2, str4, null, null, scanShootScene2.getShortVideoContext(), false);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0200100_16(ScanEffectMsgHandler scanEffectMsgHandler, CommonScanItem commonScanItem, long j, int i) {
        super(2);
        this.$t = i;
        this.l1 = scanEffectMsgHandler;
        this.l0 = commonScanItem;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0200100_16(ScanShootScene scanShootScene, long j, Boolean bool, int i) {
        super(2);
        this.$t = i;
        this.l1 = scanShootScene;
        this.j2 = j;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0200100_16(C0RLW c0rlw, CommonScanItem commonScanItem, long j, int i) {
        super(2);
        this.$t = i;
        this.l1 = c0rlw;
        this.l0 = commonScanItem;
        this.j2 = j;
    }
}
