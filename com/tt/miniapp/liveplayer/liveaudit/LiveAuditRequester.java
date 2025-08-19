package com.tt.miniapp.liveplayer.liveaudit;

import X.C480090IlQ;
import X.C480100IlR;
import X.C480120IlT;
import X.C480130IlU;
import X.C480160IlX;
import X.C480170IlY;
import X.C480180IlZ;
import X.C480190Ila;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LiveAuditRequester extends C480100IlR {

    public interface CheckAuditResultListener {
        void onFail(String str);

        void onSuccess(JSONObject jSONObject);
    }

    public interface CreateAuditTaskListener {
        void onFail(String str);

        void onSuccess(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAuditRequester(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }

    public final void checkAuditResult(final JSONArray auditIds, final CheckAuditResultListener checkAuditResultListener) {
        Intrinsics.checkNotNullParameter(auditIds, "auditIds");
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.checkAuditResult.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid = BdpAppInfoUtil.getInstance().getAppId();
                String appId = ((SandboxAppService) ((C480100IlR) LiveAuditRequester.this).appContext.getService(SandboxAppService.class)).getAppId();
                if (!TextUtils.isEmpty(appId) && !TextUtils.isEmpty(aid) && auditIds.length() >= 1) {
                    LiveAuditRequester liveAuditRequester = LiveAuditRequester.this;
                    Intrinsics.checkNotNullExpressionValue(aid, "aid");
                    Intrinsics.checkNotNull(appId);
                    String string = auditIds.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "auditIds.toString()");
                    C480090IlQ c480090IlQ = new C480090IlQ(aid, appId, string);
                    final CheckAuditResultListener checkAuditResultListener2 = checkAuditResultListener;
                    liveAuditRequester.requestCheckAuditResult(c480090IlQ, new RequestCallback<C480160IlX>() { // from class: com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.checkAuditResult.1.1
                        @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
                        public void onResult(NetResult<C480160IlX> result) {
                            C480160IlX c480160IlX;
                            C480180IlZ c480180IlZ;
                            JSONObject jSONObject;
                            Intrinsics.checkNotNullParameter(result, "result");
                            C480160IlX c480160IlX2 = result.data;
                            if (c480160IlX2 != null) {
                                Intrinsics.checkNotNull(c480160IlX2);
                                if (c480160IlX2.LIZ == 0 && (c480160IlX = result.data) != null && (c480180IlZ = c480160IlX.LIZIZ) != null && (jSONObject = c480180IlZ.LIZ) != null) {
                                    CheckAuditResultListener checkAuditResultListener3 = checkAuditResultListener2;
                                    if (checkAuditResultListener3 != null) {
                                        checkAuditResultListener3.onSuccess(jSONObject);
                                        return;
                                    }
                                    return;
                                }
                            }
                            CheckAuditResultListener checkAuditResultListener4 = checkAuditResultListener2;
                            if (checkAuditResultListener4 != null) {
                                checkAuditResultListener4.onFail(result.errInfo.msg);
                            }
                        }
                    });
                    return;
                }
                CheckAuditResultListener checkAuditResultListener3 = checkAuditResultListener;
                if (checkAuditResultListener3 != null) {
                    checkAuditResultListener3.onFail("param error");
                }
            }
        });
    }

    public final void createAuditTask(final String str, final CreateAuditTaskListener createAuditTaskListener) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.createAuditTask.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid = BdpAppInfoUtil.getInstance().getAppId();
                String appId = ((SandboxAppService) ((C480100IlR) LiveAuditRequester.this).appContext.getService(SandboxAppService.class)).getAppId();
                if (!TextUtils.isEmpty(appId) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(aid)) {
                    LiveAuditRequester liveAuditRequester = LiveAuditRequester.this;
                    Intrinsics.checkNotNullExpressionValue(aid, "aid");
                    Intrinsics.checkNotNull(appId);
                    String str2 = str;
                    Intrinsics.checkNotNull(str2);
                    C480120IlT c480120IlT = new C480120IlT(new C480130IlU(aid, appId, str2));
                    final CreateAuditTaskListener createAuditTaskListener2 = createAuditTaskListener;
                    liveAuditRequester.requestCreateAuditTask(c480120IlT, new RequestCallback<C480170IlY>() { // from class: com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.createAuditTask.1.1
                        @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
                        public void onResult(NetResult<C480170IlY> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            C480170IlY c480170IlY = result.data;
                            if (c480170IlY != null) {
                                Intrinsics.checkNotNull(c480170IlY);
                                if (c480170IlY.LIZ == 0) {
                                    C480170IlY c480170IlY2 = result.data;
                                    Intrinsics.checkNotNull(c480170IlY2);
                                    C480190Ila c480190Ila = c480170IlY2.LIZIZ;
                                    Intrinsics.checkNotNull(c480190Ila);
                                    String str3 = c480190Ila.LIZ;
                                    CreateAuditTaskListener createAuditTaskListener3 = createAuditTaskListener2;
                                    if (createAuditTaskListener3 != null) {
                                        createAuditTaskListener3.onSuccess(str3);
                                        return;
                                    }
                                    return;
                                }
                            }
                            CreateAuditTaskListener createAuditTaskListener4 = createAuditTaskListener2;
                            if (createAuditTaskListener4 != null) {
                                createAuditTaskListener4.onFail(result.errInfo.msg);
                            }
                        }
                    });
                    return;
                }
                CreateAuditTaskListener createAuditTaskListener3 = createAuditTaskListener;
                if (createAuditTaskListener3 != null) {
                    createAuditTaskListener3.onFail("param is isEmpty");
                }
            }
        });
    }
}
