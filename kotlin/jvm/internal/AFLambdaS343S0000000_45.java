package kotlin.jvm.internal;

import X.C0IQR;
import X.C1A1S;
import X.C21654219i5;
import X.C21735219v9;
import X.C2178331A6y;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.utils.background.BackgroundProvider;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.ss.android.common.applog.LogReaper;
import com.ss.android.ugc.aweme.arsc.ArscCompressComposeExperiment;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushBannerDisplayDurationSettings;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderInteractiveStyleExp;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.MiSafetyDetectServiceImpl;
import com.ss.android.ugc.aweme.privacy.publish.PublishPostPermissionTypeValidList;
import com.ss.android.ugc.aweme.privacy.publish.PublishStoryPermissionTypeValidList;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* loaded from: classes41.dex */
public class AFLambdaS343S0000000_45 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(24);
    public final int $t;

    public static AFLambdaS343S0000000_45 get$arr$(int i) {
        AFLambdaS343S0000000_45 aFLambdaS343S0000000_45 = (AFLambdaS343S0000000_45) arr$.get(i);
        if (aFLambdaS343S0000000_45 != null) {
            return aFLambdaS343S0000000_45;
        }
        arr$.compareAndSet(i, null, new AFLambdaS343S0000000_45(i));
        return (AFLambdaS343S0000000_45) arr$.get(i);
    }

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
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS343S0000000_45(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return Keva.getRepo("EcomCyberProtectionConfig");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new BackgroundProvider();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new SimpleLocationHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new MiSafetyDetectServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return C2178331A6y.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new C1A1S();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new ConcurrentHashMap(6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new Object() { // from class: X.19oF
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new IllegalStateException("insert error");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new ConcurrentHashMap(3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return Integer.valueOf(C21654219i5.LJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return Long.valueOf(LogReaper.K);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new BouncyCastleProvider();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return new SimpleDateFormat("yyyy年MM月dd日-hh时mm分ss秒", Locale.getDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("snap_shot_function_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = PublishPostPermissionTypeValidList.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("publish_post_permission_type_valid_list", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = PublishStoryPermissionTypeValidList.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("publish_story_permission_type_valid_list", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        ABManager aBManager = ABManager.getInstance();
        C21735219v9 c21735219v9 = ArscCompressComposeExperiment.LIZ;
        C21735219v9 c21735219v92 = (C21735219v9) aBManager.getValueSafely(true, "arsc_compress_performance_ab_v3", 31744, C21735219v9.class, c21735219v9);
        if (c21735219v92 == null) {
            C21735219v9 c21735219v93 = ArscCompressComposeExperiment.LIZ;
            return c21735219v9;
        }
        return c21735219v92;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        InnerPushBannerDisplayDurationSettings.Config config = InnerPushBannerDisplayDurationSettings.DEFAULT;
        InnerPushBannerDisplayDurationSettings.Config config2 = (InnerPushBannerDisplayDurationSettings.Config) settingsManager.getValueSafely("inner_banner_display_duration", InnerPushBannerDisplayDurationSettings.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS343S0000000_45 aFLambdaS343S0000000_45) {
        ABManager aBManager = ABManager.getInstance();
        C0IQR c0iqr = JxVideoHolderInteractiveStyleExp.LIZ;
        C0IQR c0iqr2 = (C0IQR) aBManager.getValueSafely(true, "jx_video_holder_interactive_style_new", 31744, C0IQR.class, c0iqr);
        if (c0iqr2 == null) {
            C0IQR c0iqr3 = JxVideoHolderInteractiveStyleExp.LIZ;
            return c0iqr;
        }
        return c0iqr2;
    }
}
