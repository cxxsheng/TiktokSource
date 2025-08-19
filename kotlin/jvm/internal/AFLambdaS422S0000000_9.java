package kotlin.jvm.internal;

import X.C0GB3;
import X.C0GI7;
import X.C0R93;
import X.C0TIK;
import X.C1898770zOy;
import X.C1FNK;
import X.C1G59;
import X.C2262481DaF;
import X.C2268221DjV;
import X.C345501Fq;
import X.C411420Fxx;
import X.C411430Fxy;
import X.C414890G8m;
import X.C415210G9s;
import X.C415500GAv;
import X.C415510GAw;
import X.C415520GAx;
import X.C415530GAy;
import X.C416440GEl;
import X.C419080GOp;
import X.C419680GQx;
import X.C970550bFq;
import X.InterfaceC702020RYv;
import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.interest.api.AlbumInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$1$1;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$10$1;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$2$1;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$3$1;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$4$1;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$5$1;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$6$1;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$7$1;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$8$1;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$9$1;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.panda.network.response.OrderCenterSubtitleResponse;
import com.ss.android.ugc.aweme.profile.panda.network.response.OrderGuideResponse;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.utils.PrivateRequestManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes2.dex */
public class AFLambdaS422S0000000_9 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(82);
    public final int $t;

    public static AFLambdaS422S0000000_9 get$arr$(int i) {
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_9 = (AFLambdaS422S0000000_9) arr$.get(i);
        if (aFLambdaS422S0000000_9 != null) {
            return aFLambdaS422S0000000_9;
        }
        arr$.compareAndSet(i, null, new AFLambdaS422S0000000_9(i));
        return (AFLambdaS422S0000000_9) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS422S0000000_9(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((AlbumInfo) obj, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((List) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((SsResponse) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((SsResponse) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Throwable) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C2262481DaF) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C2262481DaF) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C419680GQx) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C419680GQx) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C419680GQx) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C419680GQx) obj, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        List serverResourceList = (List) obj2;
        Intrinsics.checkNotNullParameter(serverResourceList, "serverResourceList");
        return C0GI7.LIZIZ((String) obj, serverResourceList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        List serverResourceList = (List) obj2;
        Intrinsics.checkNotNullParameter(serverResourceList, "serverResourceList");
        return C0GI7.LIZIZ((String) obj, serverResourceList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((SlipEffect) obj2, "<unused var>");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((SlipEffect) obj2, "<unused var>");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C345501Fq key = (C345501Fq) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        key.getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C0R93) obj2, "<unused var>");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj).intValue();
        SlipEffect data = (SlipEffect) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj).intValue();
        SlipEffect data = (SlipEffect) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((List) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        String tag = (String) obj;
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        OrderGuideResponse res = (OrderGuideResponse) obj2;
        Intrinsics.checkNotNullParameter((C0GB3) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        OrderCenterSubtitleResponse res = (OrderCenterSubtitleResponse) obj2;
        Intrinsics.checkNotNullParameter((C411430Fxy) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        BaseResponse res = (BaseResponse) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        BaseResponse res = (BaseResponse) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C411420Fxx param = (C411420Fxx) obj;
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(api, "api");
        return (WeakPostAwemeList) BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$10$1(api, param, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C415520GAx param = (C415520GAx) obj;
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(api, "api");
        return (UserResponse) BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$1$1(api, param, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C415510GAw param = (C415510GAw) obj;
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(api, "api");
        return (UserResponse) BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$2$1(api, param, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C2262481DaF param = (C2262481DaF) obj;
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(api, "api");
        return (FeedItemList) BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$3$1(api, param, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C415500GAv param = (C415500GAv) obj;
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(api, "api");
        return (FeedItemList) BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$4$1(api, param, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C414890G8m param = (C414890G8m) obj;
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(api, "api");
        return (FeedItemList) BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$5$1(api, param, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C415210G9s param = (C415210G9s) obj;
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(api, "api");
        return (BaseResponse) BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$6$1(api, param, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C415530GAy param = (C415530GAy) obj;
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(api, "api");
        return (CombineMixListResponse) BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$7$1(api, param, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C0GB3 param = (C0GB3) obj;
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(api, "api");
        return (OrderGuideResponse) BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$8$1(api, param, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        IPandaNetUrl api = (IPandaNetUrl) obj2;
        Intrinsics.checkNotNullParameter((C411430Fxy) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(api, "api");
        return BuildersKt__BuildersKt.runBlocking$default(null, new PandaNetApi$9$1(api, null), 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        BaseResponse res = (BaseResponse) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        BaseResponse res = (BaseResponse) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Throwable t2 = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C411420Fxx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(t2, "t");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        BaseResponse res = (BaseResponse) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        UserResponse res = (UserResponse) obj2;
        Intrinsics.checkNotNullParameter((C415520GAx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        AigcGenerationStruct deletedItem = (AigcGenerationStruct) obj;
        AigcGenerationStruct existedItem = (AigcGenerationStruct) obj2;
        Intrinsics.checkNotNullParameter(deletedItem, "deletedItem");
        Intrinsics.checkNotNullParameter(existedItem, "existedItem");
        return Boolean.valueOf(C419080GOp.LIZ(deletedItem, existedItem));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        AigcGenerationStruct deletedItem = (AigcGenerationStruct) obj;
        AigcGenerationStruct existedItem = (AigcGenerationStruct) obj2;
        Intrinsics.checkNotNullParameter(deletedItem, "deletedItem");
        Intrinsics.checkNotNullParameter(existedItem, "existedItem");
        return Boolean.valueOf(C419080GOp.LIZ(deletedItem, existedItem));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        AICreationLoraImageCheckResult checkResult = (AICreationLoraImageCheckResult) obj;
        String resizePath = (String) obj2;
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
        Intrinsics.checkNotNullParameter(resizePath, "resizePath");
        checkResult.getClass();
        checkResult.d = resizePath;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        CombineMixListResponse res = (CombineMixListResponse) obj2;
        Intrinsics.checkNotNullParameter((C415530GAy) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        boolean z = PrivateRequestManager.LIZ;
        PrivateRequestManager.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Throwable res = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        boolean z = PrivateRequestManager.LIZ;
        PrivateRequestManager.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        BaseResponse res = (BaseResponse) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        String uid = (String) obj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        final C0TIK user = C2268221DjV.LIZ().getAccountService().queryUser(uid, (String) obj2);
        Intrinsics.checkNotNullParameter(user, "user");
        return new InterfaceC702020RYv(user) { // from class: X.0GUb
            public final C0TIK LIZ;

            @Override // X.InterfaceC702020RYv
            public final UrlModel getAvatarThumb() {
                UrlModel avatarThumb = this.LIZ.getAvatarThumb();
                Intrinsics.checkNotNullExpressionValue(avatarThumb, "getAvatarThumb(...)");
                return avatarThumb;
            }

            @Override // X.InterfaceC702020RYv
            public final String getNickname() {
                String nickname = this.LIZ.getNickname();
                Intrinsics.checkNotNullExpressionValue(nickname, "getNickname(...)");
                return nickname;
            }

            @Override // X.InterfaceC702020RYv
            public final String getShortId() {
                String shortId = this.LIZ.getShortId();
                Intrinsics.checkNotNullExpressionValue(shortId, "getShortId(...)");
                return shortId;
            }

            @Override // X.InterfaceC702020RYv
            public final String getUniqueId() {
                String uniqueId = this.LIZ.getUniqueId();
                Intrinsics.checkNotNullExpressionValue(uniqueId, "getUniqueId(...)");
                return uniqueId;
            }

            {
                Intrinsics.checkNotNullParameter(user, "user");
                this.LIZ = user;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Observable fetcher = (Observable) obj;
        Observable cache = (Observable) obj2;
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Observable observableSwitchIfEmpty = cache.switchIfEmpty(fetcher);
        Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
        return observableSwitchIfEmpty;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        CreationData creationData = (CreationData) obj;
        BizData composer = (BizData) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Creation creation = creationData.getCreation();
        if (creation != null) {
            creation.setBizData(composer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        CreationData creationData = (CreationData) obj;
        CameraComposer composer = (CameraComposer) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Creation creation = creationData.getCreation();
        if (creation != null) {
            creation.setCamera(composer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        CreationData creationData = (CreationData) obj;
        DataConfig composer = (DataConfig) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Creation creation = creationData.getCreation();
        if (creation != null) {
            creation.setDataConfig(composer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        CreationData creationData = (CreationData) obj;
        EditorComposer composer = (EditorComposer) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Creation creation = creationData.getCreation();
        if (creation != null) {
            creation.setInfiniEditor(composer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        CreationData creationData = (CreationData) obj;
        PublishComposer composer = (PublishComposer) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Creation creation = creationData.getCreation();
        if (creation != null) {
            creation.setPublish(composer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        INLEDecoration v = (INLEDecoration) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ClipTransformDecoration);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        INLEDecoration v = (INLEDecoration) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ClipTransformDecoration);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        INLEDecoration v = (INLEDecoration) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ClipTransformDecoration);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        INLEDecoration v = (INLEDecoration) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ClipTransformDecoration);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        INLEDecoration v = (INLEDecoration) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ClipTransformDecoration);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        AICreationLoraImageCheckResult checkResult = (AICreationLoraImageCheckResult) obj;
        String resizePath = (String) obj2;
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
        Intrinsics.checkNotNullParameter(resizePath, "resizePath");
        checkResult.getClass();
        checkResult.d = resizePath;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Observable fetcher = (Observable) obj;
        Observable cache = (Observable) obj2;
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Observable observableSwitchIfEmpty = cache.switchIfEmpty(fetcher);
        Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
        return observableSwitchIfEmpty;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record success, res = ");
        sb.append((BaseResponse) obj2);
        PandaLog.LIZLLL("OrderCenterSideBarViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Throwable t2 = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network onError, e = ");
        sb.append(t2);
        PandaLog.LIZIZ("OrderCenterSideBarViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record success, res = ");
        sb.append((BaseResponse) obj2);
        PandaLog.LIZLLL("OrderCenterSideBarViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Throwable t2 = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network onError, e = ");
        sb.append(t2);
        PandaLog.LIZIZ("OrderCenterSideBarViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Exception exception = (Exception) obj2;
        Intrinsics.checkNotNullParameter(exception, "exception");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createPreloadVideoTask onFailed: ");
        sb.append(exception);
        BdpLogger.e("VideoInspireManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        WeakPostAwemeList res = (WeakPostAwemeList) obj2;
        Intrinsics.checkNotNullParameter((C411420Fxx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        Integer statusCode = res.getStatusCode();
        if (statusCode != null && statusCode.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C970550bFq c970550bFq = C970550bFq.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestUsersInfoByUids failed! code: ");
        sb.append(iIntValue);
        sb.append(", msg: ");
        sb.append(msg);
        ToolsLogUtil.e(c970550bFq, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        boolean z;
        Boolean o1 = (Boolean) obj;
        Boolean o2 = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        if (o1.booleanValue() && o2.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, Object obj, Object obj2) {
        Object objCreateFailure;
        boolean z;
        String srcUrl = (String) obj;
        Intrinsics.checkNotNullParameter(srcUrl, "srcUrl");
        Intrinsics.checkNotNullParameter((File) obj2, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        AICreationLoraPreDownloader.LIZ.getClass();
        sb.append(AICreationLoraPreDownloader.LJIILJJIL(srcUrl));
        sb.append('.');
        ConcurrentHashMap<AICreationRemoteImageHelper.AICreationRemoteImageInfo, String> concurrentHashMap = AICreationRemoteImageHelper.LIZ;
        Object obj3 = "png";
        try {
            String str = null;
            String strSubstringAfterLast = StringsKt__StringsKt.substringAfterLast(StringsKt__StringsKt.substringAfterLast$default(srcUrl, '/', (String) null, 2, (Object) null), '.', "");
            if (strSubstringAfterLast.length() <= 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                str = strSubstringAfterLast;
            }
            if (str == null) {
                objCreateFailure = "png";
            } else {
                objCreateFailure = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(objCreateFailure, "toLowerCase(...)");
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.lor.AICreationRemoteImageHelper", "getImageExtension", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj3 = objCreateFailure;
        }
        sb.append((String) obj3);
        String strRelease = StringBuilderCache.release(sb);
        C416440GEl c416440GEl = C416440GEl.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("downloadRemoteImage childName ");
        sb2.append(strRelease);
        C1G59.LJIILJJIL(c416440GEl, "AICreationRemoteImageUtils", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C1FNK.LJI.LIZ);
        sb3.append("/res");
        return C1898770zOy.LIZJ(C1898770zOy.LJIIJ(StringBuilderCache.release(sb3)), strRelease);
    }
}
