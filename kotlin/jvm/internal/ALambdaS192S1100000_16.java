package kotlin.jvm.internal;

import X.C0R17;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C421590GYg;
import X.C680150QfK;
import X.C684050Qlc;
import X.C684080Qlf;
import X.InterfaceC688720Qt9;
import X.InterfaceC691210QxA;
import X.InterfaceC695870RBe;
import android.app.Activity;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.scan.arproject.ScanArProjectResultComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.LiveBottomTabMob;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ALambdaS192S1100000_16 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        CreativeStyleToastFactory.LIZJ((Context) aLambdaS192S1100000_16.l1, aLambdaS192S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        InterfaceC695870RBe interfaceC695870RBe = (InterfaceC695870RBe) aLambdaS192S1100000_16.l1;
        if (interfaceC695870RBe != null) {
            interfaceC695870RBe.wF(aLambdaS192S1100000_16.s0, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        InterfaceC695870RBe interfaceC695870RBe = (InterfaceC695870RBe) aLambdaS192S1100000_16.l1;
        if (interfaceC695870RBe != null) {
            interfaceC695870RBe.LV0(aLambdaS192S1100000_16.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        InterfaceC695870RBe interfaceC695870RBe = (InterfaceC695870RBe) aLambdaS192S1100000_16.l1;
        if (interfaceC695870RBe != null) {
            interfaceC695870RBe.aJ(aLambdaS192S1100000_16.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        Boolean boolValueOf = Boolean.valueOf(C2268221DjV.LIZ().LIZIZ().LIZLLL((Context) aLambdaS192S1100000_16.l1, aLambdaS192S1100000_16.s0));
        boolValueOf.booleanValue();
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        return Boolean.valueOf(C2268221DjV.LIZ().LIZIZ().LIZLLL((Context) aLambdaS192S1100000_16.l1, aLambdaS192S1100000_16.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        ShortVideoContext shortVideoContext = ((LiveBottomTabMob) aLambdaS192S1100000_16.l1).b;
        LiveTabMobHelper.LJFF(shortVideoContext.getEditReportModel().getShootWay(), shortVideoContext.F, aLambdaS192S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        ((BaseLivePhotoComponent) aLambdaS192S1100000_16.l1).h = false;
        ((BaseLivePhotoComponent) aLambdaS192S1100000_16.l1).t0().setVideoPath(aLambdaS192S1100000_16.s0);
        ((BaseLivePhotoComponent) aLambdaS192S1100000_16.l1).t0().setRecordMp4(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        ReuseMobParamModel reuseMobParamModel = ((RecordPresetResourceLoader) aLambdaS192S1100000_16.l1).g.G6;
        if (reuseMobParamModel != null) {
            reuseMobParamModel.setMusicStatus(-3);
        }
        ((RecordPresetResourceLoader) aLambdaS192S1100000_16.l1).LJJI("music");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordPresetLoader : download music failed ");
        sb.append(aLambdaS192S1100000_16.s0);
        C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRatio: use ratioComponent updateRatioStrategy, beforeUpdate from = ");
        sb.append(aLambdaS192S1100000_16.s0);
        sb.append(", and will change ratio to ");
        sb.append((Ratio) aLambdaS192S1100000_16.l1);
        ToolsLogUtil.i(c1339120kqJ, "RecordRatioEffectComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS192S1100000_16 aLambdaS192S1100000_16) {
        ScanArProjectResultComponent scanArProjectResultComponent = (ScanArProjectResultComponent) aLambdaS192S1100000_16.l1;
        C680150QfK c680150QfK = scanArProjectResultComponent.b;
        KProperty<?>[] kPropertyArr = ScanArProjectResultComponent.g;
        ((C0R17) c680150QfK.getValue(scanArProjectResultComponent, kPropertyArr[0])).Nh("ar_project");
        ((ScanArProjectResultComponent) aLambdaS192S1100000_16.l1).getShortVideoContext().getEditReportModel().setShootWay("reality_ar");
        ScanArProjectResultComponent scanArProjectResultComponent2 = (ScanArProjectResultComponent) aLambdaS192S1100000_16.l1;
        InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) scanArProjectResultComponent2.f.getValue(scanArProjectResultComponent2, kPropertyArr[2]);
        if (interfaceC688720Qt9 != null) {
            interfaceC688720Qt9.kU0(new RecordPresetResource(aLambdaS192S1100000_16.s0, null, null, null, null, null, null, null, null, null, null, null));
        }
        ScanArProjectResultComponent scanArProjectResultComponent3 = (ScanArProjectResultComponent) aLambdaS192S1100000_16.l1;
        InterfaceC688720Qt9 interfaceC688720Qt92 = (InterfaceC688720Qt9) scanArProjectResultComponent3.f.getValue(scanArProjectResultComponent3, kPropertyArr[2]);
        if (interfaceC688720Qt92 != null) {
            interfaceC688720Qt92.Ly0(C684080Qlf.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS192S1100000_16 aLambdaS192S1100000_16) throws JSONException {
        ScanArProjectResultComponent scanArProjectResultComponent = (ScanArProjectResultComponent) aLambdaS192S1100000_16.l1;
        ((C0R17) scanArProjectResultComponent.b.getValue(scanArProjectResultComponent, ScanArProjectResultComponent.g[0])).Nh("ar_project");
        Context contextLJFF = C2274291DtI.LJFF((ScanArProjectResultComponent) aLambdaS192S1100000_16.l1);
        StringBuilder sb = new StringBuilder("aweme://studio/create?shoot_way=reality_ar");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("&enter_scan_from=");
        sb2.append(((ScanArProjectResultComponent) aLambdaS192S1100000_16.l1).getShortVideoContext().LJJ().b);
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("&enable_album=");
        sb3.append(((ScanArProjectResultComponent) aLambdaS192S1100000_16.l1).getShortVideoContext().LJJ().h);
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("&enable_object=");
        sb4.append(((ScanArProjectResultComponent) aLambdaS192S1100000_16.l1).getShortVideoContext().LJJ().e);
        sb.append(StringBuilderCache.release(sb4));
        sb.append("&enable_ar_image=true&enable_publish=true");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("&enable_back_main=");
        sb5.append(((ScanArProjectResultComponent) aLambdaS192S1100000_16.l1).getShortVideoContext().LJJ().i);
        sb.append(StringBuilderCache.release(sb5));
        sb.append("&is_from_ar=true");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("&sticker_id=");
        sb6.append(aLambdaS192S1100000_16.s0);
        sb.append(StringBuilderCache.release(sb6));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scan_page_from", -1);
        C684050Qlc.LIZ.getClass();
        jSONObject.put("enter_method", C684050Qlc.LIZJ);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("&scan_buzi_extra=");
        sb7.append(jSONObject);
        sb.append(StringBuilderCache.release(sb7));
        SmartRouter.buildRoute(contextLJFF, sb.toString()).open();
        Context contextLJFF2 = C2274291DtI.LJFF((ScanArProjectResultComponent) aLambdaS192S1100000_16.l1);
        Intrinsics.checkNotNullParameter(contextLJFF2, "<this>");
        Activity activityLIZ = C421590GYg.LIZ(contextLJFF2);
        if (activityLIZ != null) {
            activityLIZ.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S1100000_16(String str, Ratio ratio, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = ratio;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S1100000_16(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S1100000_16(LiveBottomTabMob liveBottomTabMob, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveBottomTabMob;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS192S1100000_16(BaseLivePhotoComponent baseLivePhotoComponent, BaseLivePhotoComponent<InterfaceC691210QxA> baseLivePhotoComponent2, String str) {
        super(0);
        this.$t = str;
        this.l1 = baseLivePhotoComponent;
        this.s0 = baseLivePhotoComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S1100000_16(ScanArProjectResultComponent scanArProjectResultComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = scanArProjectResultComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S1100000_16(InterfaceC695870RBe interfaceC695870RBe, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC695870RBe;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S1100000_16(RecordPresetResourceLoader recordPresetResourceLoader, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = recordPresetResourceLoader;
        this.s0 = str;
    }
}
