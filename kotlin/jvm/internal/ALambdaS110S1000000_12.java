package kotlin.jvm.internal;

import X.C1776050wD2;
import X.C1898770zOy;
import X.C2268221DjV;
import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class ALambdaS110S1000000_12 extends Lambda implements Function0 {
    public final int $t;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        Uri uri = Uri.parse(aLambdaS110S1000000_12.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        Uri uri = Uri.parse(aLambdaS110S1000000_12.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
        iLASDKImpl.getClass();
        iLASDKImpl.LIZ(aLambdaS110S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        ResourceManager resourceManager = new ResourceManager();
        String str = aLambdaS110S1000000_12.s0;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        resourceManager.LIZ = str;
        return resourceManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        C2268221DjV.LIZ().LJL().unRegisterFlowControlCallback(aLambdaS110S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageBtm: ");
        sb.append(aLambdaS110S1000000_12.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageBtm: ");
        sb.append(aLambdaS110S1000000_12.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = aLambdaS110S1000000_12.s0;
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        File fileLIZ = C1898770zOy.LIZ(aLambdaS110S1000000_12.s0, false);
        if (fileLIZ.exists() && fileLIZ.isFile()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearFiles when quit path: ");
            sb.append(aLambdaS110S1000000_12.s0);
            sb.append(' ');
            IMRecognizeSenseLogger.LIZIZ(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS110S1000000_12 aLambdaS110S1000000_12) {
        Activity topActivity = ActivityStack.getTopActivity();
        IAVUtilsService iAVUtilsServiceAvUtilsService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().avUtilsService();
        Intrinsics.checkNotNull(topActivity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前调用来源shootWay:");
        sb.append(aLambdaS110S1000000_12.s0);
        sb.append(" 出现此弹窗可联系：huangmingfeng.ashen@bytedance.com进行适配");
        String strRelease = StringBuilderCache.release(sb);
        final String str = aLambdaS110S1000000_12.s0;
        iAVUtilsServiceAvUtilsService.showCreativeDialog(topActivity, EnterInfiniBlockUtil.ENTER_INFINI_CHECK, "非Infini编辑页即将下线，已内部迁移至Infini编辑页", strRelease, "确认不再提示 ", new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.EditServiceEnterInfiniBlockConfig$canEnterInfini$1$1$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                EnterInfiniBlockUtil.INSTANCE.getCacheShootWay().add(str);
            }
        }, "已知悉，不处理", null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1000000_12(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
