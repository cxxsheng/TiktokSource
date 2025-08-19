package kotlin.jvm.internal;

import X.C472940IZt;
import X.C473230IaM;
import android.graphics.Bitmap;
import com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateLoadSubPackageTaskApiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS82S0301000_11 extends Lambda implements Function3 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS82S0301000_11 aLambdaS82S0301000_11, Object obj, Object obj2, Object obj3) throws JSONException, IOException {
        File toFile = (File) obj;
        Bitmap bitmap = (Bitmap) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(toFile, "toFile");
        JSONObject jSONObject = (JSONObject) aLambdaS82S0301000_11.l2;
        PathService pathService = (PathService) aLambdaS82S0301000_11.l1;
        String canonicalPath = toFile.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "toFile.canonicalPath");
        jSONObject.put("tempFilePath", pathService.toSchemePath(canonicalPath));
        ((JSONObject) aLambdaS82S0301000_11.l2).put("size", toFile.length());
        ((JSONObject) aLambdaS82S0301000_11.l2).put("mediaType", UGCMonitor.TYPE_VIDEO);
        if (bitmap != null) {
            JSONObject jSONObject2 = (JSONObject) aLambdaS82S0301000_11.l2;
            jSONObject2.put("width", bitmap.getWidth());
            jSONObject2.put("height", bitmap.getHeight());
        }
        if (iIntValue > aLambdaS82S0301000_11.i3) {
            ((Ref.BooleanRef) aLambdaS82S0301000_11.l0).element = true;
        }
        ((JSONObject) aLambdaS82S0301000_11.l2).put("duration", iIntValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS82S0301000_11 aLambdaS82S0301000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Exception exc = (Exception) obj2;
        ?? r11 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (exc == null) {
            exc = r11;
        }
        if (exc != null && !(exc instanceof CancelEvent) && !Intrinsics.areEqual(exc.getMessage(), "not_found")) {
            C473230IaM c473230IaM = new C473230IaM();
            c473230IaM.LIZ.put("state", "fail");
            c473230IaM.LIZ.put("name", ((C472940IZt) aLambdaS82S0301000_11.l1).LIZIZ);
            c473230IaM.LIZ.put("loadTaskId", Integer.valueOf(aLambdaS82S0301000_11.i3));
            c473230IaM.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "download error");
            return ((ApiInvokeInfo) aLambdaS82S0301000_11.l0).getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CreateLoadSubPkgTaskHandler) aLambdaS82S0301000_11.l2).getCurrentApiRuntime(), "onLoadSubPackageTaskStateChange", new BdpCpApiInvokeParam(c473230IaM.LIZ)).build());
        }
        C473230IaM c473230IaM2 = new C473230IaM();
        c473230IaM2.LIZ.put("state", "success");
        c473230IaM2.LIZ.put("name", ((C472940IZt) aLambdaS82S0301000_11.l1).LIZIZ);
        c473230IaM2.LIZ.put("loadTaskId", Integer.valueOf(aLambdaS82S0301000_11.i3));
        return ((ApiInvokeInfo) aLambdaS82S0301000_11.l0).getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CreateLoadSubPkgTaskHandler) aLambdaS82S0301000_11.l2).getCurrentApiRuntime(), "onLoadSubPackageTaskStateChange", new BdpCpApiInvokeParam(c473230IaM2.LIZ)).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS82S0301000_11 aLambdaS82S0301000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Exception exc = (Exception) obj2;
        ?? r8 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (exc == null) {
            exc = r8;
        }
        if (exc != null) {
            OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate = OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder.create();
            onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.state("fail");
            onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.loadTaskId(Integer.valueOf(aLambdaS82S0301000_11.i3));
            AbsCreateLoadSubPackageTaskApiHandler.ParamParser paramParser = (AbsCreateLoadSubPackageTaskApiHandler.ParamParser) aLambdaS82S0301000_11.l1;
            if (Intrinsics.areEqual(exc.getMessage(), "not_found")) {
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.errMsg("createLoadSubPackageTask:fail module not found");
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.errNo(20000);
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.errorCode(1);
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.errorType("F");
            } else {
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.name(paramParser.name);
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.errMsg("download error");
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.errorCode(2);
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.errorType("F");
            }
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                }.build()");
            return ((ApiInvokeInfo) aLambdaS82S0301000_11.l0).getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg.CreateLoadSubPkgTaskHandler) aLambdaS82S0301000_11.l2).getCurrentApiRuntime(), "onLoadSubPackageTaskStateChange", bdpCpApiInvokeParamBuild).build());
        }
        OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate2 = OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder.create();
        onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate2.state("success");
        onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate2.name(((AbsCreateLoadSubPackageTaskApiHandler.ParamParser) aLambdaS82S0301000_11.l1).name);
        onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate2.loadTaskId(Integer.valueOf(aLambdaS82S0301000_11.i3));
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild2 = onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate2.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild2, "create()\n               …                 .build()");
        return ((ApiInvokeInfo) aLambdaS82S0301000_11.l0).getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg.CreateLoadSubPkgTaskHandler) aLambdaS82S0301000_11.l2).getCurrentApiRuntime(), "onLoadSubPackageTaskStateChange", bdpCpApiInvokeParamBuild2).build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0301000_11(C472940IZt c472940IZt, int i, ApiInvokeInfo apiInvokeInfo, CreateLoadSubPkgTaskHandler createLoadSubPkgTaskHandler, int i2) {
        super(3);
        this.$t = i2;
        this.l1 = c472940IZt;
        this.i3 = i;
        this.l0 = apiInvokeInfo;
        this.l2 = createLoadSubPkgTaskHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0301000_11(JSONObject jSONObject, PathService pathService, int i, Ref.BooleanRef booleanRef, int i2) {
        super(3);
        this.$t = i2;
        this.l2 = jSONObject;
        this.l1 = pathService;
        this.i3 = i;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0301000_11(int i, ApiInvokeInfo apiInvokeInfo, com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg.CreateLoadSubPkgTaskHandler createLoadSubPkgTaskHandler, AbsCreateLoadSubPackageTaskApiHandler.ParamParser paramParser, int i2) {
        super(3);
        this.$t = i2;
        this.i3 = i;
        this.l0 = apiInvokeInfo;
        this.l2 = createLoadSubPkgTaskHandler;
        this.l1 = paramParser;
    }
}
