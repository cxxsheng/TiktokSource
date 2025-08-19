package com.bytedance.bdp.netapi.apt.miniappSe.service;

import X.C477230Igo;
import X.C477240Igp;
import X.C477260Igr;
import X.C477890Ihs;
import X.C477980Ii1;
import X.C479210Ik0;
import X.C479230Ik2;
import X.C479260Ik5;
import X.C479290Ik8;
import X.C479320IkB;
import X.C479510IkU;
import X.C479520IkV;
import X.C479580Ikb;
import X.C484530Isa;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class AbsShareRequest extends AbsNetRequester {
    public final BdpAppContext LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsShareRequest(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    public final Chain<NetResult<C479290Ik8>> LIZ(C479210Ik0 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("cleanShare");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("cleanShare");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 74));
    }

    public final Chain<NetResult<C479580Ikb>> LIZIZ(C477230Igo params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("defaultShareInfo");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("defaultShareInfo");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 75));
    }

    public final Chain<NetResult<C477260Igr>> LIZJ(C477240Igp params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("shareContent");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("shareContent");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 76));
    }

    public final Chain<NetResult<C479520IkV>> LIZLLL(C479320IkB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("shareMessage");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("shareMessage");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 77));
    }

    public final Chain<NetResult<C479510IkU>> LJ(C477890Ihs params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("shareMessageV2");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("shareMessageV2");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 78));
    }

    public final Chain<NetResult<C479260Ik5>> LJFF(C479230Ik2 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("uploadImageForShare");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("uploadImageForShare");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 79));
    }

    public final Chain<NetResult<C484530Isa>> LJI(C477980Ii1 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("uploadUserInfo");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("uploadUserInfo");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 80));
    }
}
