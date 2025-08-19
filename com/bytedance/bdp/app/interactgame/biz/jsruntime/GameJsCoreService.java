package com.bytedance.bdp.app.interactgame.biz.jsruntime;

import X.C0IXK;
import X.C0IXL;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.MultiOptional1;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.scene.Scene;
import com.tt.miniapp.jsbridge.DataBuffer;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.navigate2.Nav2Util;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameJsCoreService extends ContextService<BdpAppContext> {
    public static final C0IXL Companion = new Object() { // from class: X.0IXL
    };
    public final String a;
    public final AbsentValue<Throwable> b;
    public final JsRuntimeService mJsc;
    public final AbsentValue<Throwable> mStartAppLaunchPostResult;
    public final AbsentValue<Throwable> mStartAppServicePostResult;
    public final AbsentValue<Throwable> mStartAppServiceResult;

    public final String getTAG() {
        return this.a;
    }

    public final Chain<Throwable> loadStartAppServiceTask() {
        return ((InteractLaunchSchedulerService) getAppContext().getService(InteractLaunchSchedulerService.class)).waitSonicViewReady().join(new ALambdaS948S0100000_11(this, 34));
    }

    public final Chain<Throwable> waitStartAppLaunchTaskPost() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("waitStartAppLaunchTaskPost");
        return chainCreate.joinIfAbsent(this.mStartAppLaunchPostResult, new ALambdaS948S0100000_11(this, 39));
    }

    public final Chain<Throwable> waitStartAppServiceTaskPost() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("waitStartAppServiceTaskPost start");
        return chainCreate.joinIfAbsent(this.mStartAppServicePostResult, new ALambdaS948S0100000_11(this, 40));
    }

    public final Chain<Throwable> loadStartAppLaunchTask() {
        AbsentValue<Throwable>.Value<Throwable> value = this.b.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        chainCreate.trace("loadStartAppLaunchTask absent");
        return chainCreate.joinIfAbsent(this.b, new ALambdaS948S0100000_11(this, 30));
    }

    public final void sendAppEnterBackground() {
        this.mJsc.logInfo(this.a, "sendAppEnterBackground start");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.join(new ALambdaS948S0100000_11(this, 35)).join(new ALambdaS948S0100000_11(this, 36)).certain(new ALambdaS998S0100000_11(this, 3)).start();
    }

    public final void sendAppEnterForeground() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            this.mJsc.logInfo(this.a, "sendAppEnterForeground err no schemaInfo");
            return;
        }
        this.mJsc.logInfo(this.a, "sendAppEnterForeground start");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        MultiOptional1<Object, N1> multiOptional1AppendJoin = chainCreate.asMulti().appendJoin(new ALambdaS948S0100000_11(this, 37));
        multiOptional1AppendJoin.trace("prepare app enter foreground data");
        multiOptional1AppendJoin.append(new ALambdaS587S0200000_11(this, schemeInfo, 9)).combine(AFLambdaS424S0000000_11.get$arr$(3)).join(new ALambdaS948S0100000_11(this, 38)).certain(new ALambdaS998S0100000_11(this, 4)).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameJsCoreService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "GameJsCoreService";
        this.b = new AbsentValue<>();
        this.mStartAppServicePostResult = new AbsentValue<>();
        this.mStartAppLaunchPostResult = new AbsentValue<>();
        this.mStartAppServiceResult = new AbsentValue<>();
        this.mJsc = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
    }

    public final Chain<DataBuffer> appLaunchData(SchemaInfo schemaInfo) {
        String startPage = schemaInfo.getStartPage();
        if (startPage == null) {
            startPage = "";
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("prepare app launch data 1");
        chainCreate.runOnAsync();
        Chain<N> chainJoin = chainCreate.join(new ALambdaS948S0100000_11(schemaInfo, 24));
        chainJoin.trace("prepare app launch data 2");
        return chainJoin.map(new ALambdaS180S1200000_11(schemaInfo, this, startPage, 2));
    }

    public final JSONObject makeAppEnterForegroundData(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        C0IXK c0ixk = new C0IXK();
        c0ixk.LIZ.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
        c0ixk.LIZ.put("subScene", schemaInfo.getSubScene());
        c0ixk.LIZ.put("shareTicket", schemaInfo.getShareTicket());
        c0ixk.LIZ.put("refererInfo", Nav2Util.getReferer(schemaInfo));
        return new BdpCpApiInvokeParam(c0ixk.LIZ).toJson().toJson();
    }
}
