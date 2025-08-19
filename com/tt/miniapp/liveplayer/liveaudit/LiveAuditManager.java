package com.tt.miniapp.liveplayer.liveaudit;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer;
import com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.ALambdaS38S1101000_35;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LiveAuditManager extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final HashMap<String, String> auditNoPassList;
    public final Lazy auditOpenSwitch$delegate;
    public final Runnable checkAuditStateRunnable;
    public boolean isPollingLiveAuditState;
    public final ConcurrentHashMap<Integer, LiveAuditModel> liveAuditLists;
    public final Lazy pollInterval$delegate;
    public final Lazy retryCount$delegate;

    public static final class Companion {
    }

    private final int getAuditOpenSwitch() {
        return ((Number) this.auditOpenSwitch$delegate.getValue()).intValue();
    }

    public final long getPollInterval() {
        return ((Number) this.pollInterval$delegate.getValue()).longValue();
    }

    public final int getRetryCount() {
        return ((Number) this.retryCount$delegate.getValue()).intValue();
    }

    public final boolean checkLiveComponentIsExist(int i) {
        if (((NativeComponentService) getAppContext().getService(NativeComponentService.class)).getComponent(i) != null) {
            return true;
        }
        return false;
    }

    public final void firstCheckLiveState(String str) {
        if (!this.isPollingLiveAuditState) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        new LiveAuditRequester(getAppContext()).checkAuditResult(jSONArray, new LiveAuditRequester.CheckAuditResultListener() { // from class: com.tt.miniapp.liveplayer.liveaudit.LiveAuditManager.firstCheckLiveState.1
            @Override // com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.CheckAuditResultListener
            public void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                BdpLogger.i("LiveAuditManager", msg);
            }

            @Override // com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.CheckAuditResultListener
            public void onSuccess(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                Iterator<String> itKeys = result.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "result.keys()");
                while (itKeys.hasNext()) {
                    String checkAuditId = itKeys.next();
                    try {
                        JSONObject jSONObject = (JSONObject) result.get(checkAuditId);
                        if (jSONObject != null) {
                            int iOptInt = jSONObject.optInt("audit_result", 0);
                            String strOptString = jSONObject.optString("copy_writer");
                            if (iOptInt == 3) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("firstCheckLiveState:No pass,auditID:");
                                sb.append(checkAuditId);
                                BdpLogger.i("LiveAuditManager", StringBuilderCache.release(sb));
                                LiveAuditManager liveAuditManager = LiveAuditManager.this;
                                Intrinsics.checkNotNullExpressionValue(checkAuditId, "checkAuditId");
                                liveAuditManager.processLiveAuditNotPass(checkAuditId, strOptString);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.liv16.liv360.LiveAuditManager$firstCheckLiveState$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("LiveAuditManager", e);
                    }
                }
            }
        });
    }

    public final void startCheckLiveState(int i) {
        if (i != 1) {
            if (i == 2) {
                this.isPollingLiveAuditState = true;
                BdpPool.postLogic(getPollInterval(), this.checkAuditStateRunnable);
                return;
            }
            return;
        }
        if (this.isPollingLiveAuditState) {
            return;
        }
        this.isPollingLiveAuditState = true;
        BdpPool.postLogic(this.checkAuditStateRunnable);
    }

    public final void onRemoveLive(int i) {
        try {
            this.liveAuditLists.remove(Integer.valueOf(i));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("componentId:");
            sb.append(i);
            BdpLogger.i("LiveAuditManager", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.liv16.liv360.liv361", "oremliv", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LiveAuditManager", e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAuditManager(final BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.liveAuditLists = new ConcurrentHashMap<>();
        this.auditNoPassList = new HashMap<>();
        this.pollInterval$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 581));
        this.auditOpenSwitch$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 580));
        this.retryCount$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 582));
        this.checkAuditStateRunnable = new Runnable() { // from class: com.tt.miniapp.liveplayer.liveaudit.LiveAuditManager$checkAuditStateRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("LiveAuditManager", "checkAuditStateRunnable run");
                }
                if (this.this$0.liveAuditLists.size() < 1) {
                    this.this$0.isPollingLiveAuditState = false;
                    BdpLogger.i("LiveAuditManager", "liveAuditLists.size  == 0");
                    return;
                }
                JSONArray jSONArray = new JSONArray();
                LiveAuditManager liveAuditManager = this.this$0;
                for (LiveAuditModel liveAuditModel : liveAuditManager.liveAuditLists.values()) {
                    if (!liveAuditManager.checkLiveComponentIsExist(liveAuditModel.getComponentId())) {
                        liveAuditManager.onRemoveLive(liveAuditModel.getComponentId());
                    } else {
                        jSONArray.put(liveAuditModel.getAuditId());
                    }
                }
                if (jSONArray.length() < 1) {
                    BdpLogger.i("LiveAuditManager", "auditIds.size  == 0");
                    return;
                }
                LiveAuditRequester liveAuditRequester = new LiveAuditRequester(appContext);
                final LiveAuditManager liveAuditManager2 = this.this$0;
                liveAuditRequester.checkAuditResult(jSONArray, new LiveAuditRequester.CheckAuditResultListener() { // from class: com.tt.miniapp.liveplayer.liveaudit.LiveAuditManager$checkAuditStateRunnable$1.1
                    @Override // com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.CheckAuditResultListener
                    public void onFail(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        BdpLogger.i("LiveAuditManager", msg);
                        if (liveAuditManager2.liveAuditLists.size() > 0) {
                            liveAuditManager2.startCheckLiveState(2);
                        }
                    }

                    @Override // com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.CheckAuditResultListener
                    public void onSuccess(JSONObject result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Iterator<String> itKeys = result.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "result.keys()");
                        while (itKeys.hasNext()) {
                            String auditId = itKeys.next();
                            JSONObject jSONObject = (JSONObject) result.get(auditId);
                            if (jSONObject != null) {
                                Integer numValueOf = Integer.valueOf(jSONObject.optInt("audit_result", 0));
                                String strOptString = jSONObject.optString("copy_writer");
                                if (numValueOf != null && numValueOf.intValue() == 3) {
                                    LiveAuditManager liveAuditManager3 = liveAuditManager2;
                                    Intrinsics.checkNotNullExpressionValue(auditId, "auditId");
                                    liveAuditManager3.processLiveAuditNotPass(auditId, strOptString);
                                }
                            }
                        }
                        if (liveAuditManager2.liveAuditLists.size() > 0) {
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("LiveAuditManager", "startCheckLiveState next");
                            }
                            liveAuditManager2.startCheckLiveState(2);
                        } else {
                            BdpLogger.i("LiveAuditManager", "size ==0  stop poll");
                            liveAuditManager2.isPollingLiveAuditState = false;
                        }
                    }
                });
            }
        };
    }

    private final void processLiveAuditNotPass(int i, String str) {
        BdpPool.runOnMain(new ALambdaS38S1101000_35(this, i, str, 1));
    }

    private final boolean checkoutAuditExist(int i, String str) {
        LiveAuditModel liveAuditModel = this.liveAuditLists.get(Integer.valueOf(i));
        if (liveAuditModel != null && TextUtils.equals(liveAuditModel.getUrl(), str)) {
            return true;
        }
        return false;
    }

    public final void onUpdateLive(int i, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("componentId:");
        sb.append(i);
        BdpLogger.i("LiveAuditManager", StringBuilderCache.release(sb));
        if (getAuditOpenSwitch() != 1) {
            BdpLogger.i("LiveAuditManager", "live player audit close");
            return;
        }
        if (checkoutAuditExist(i, url)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkoutAuditExist,id:");
            sb2.append(i);
            sb2.append(" url:");
            sb2.append(url);
            BdpLogger.i("LiveAuditManager", StringBuilderCache.release(sb2));
            return;
        }
        if (this.auditNoPassList.containsKey(url)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("url had not pass:");
            sb3.append(i);
            sb3.append(" url:");
            sb3.append(url);
            BdpLogger.i("LiveAuditManager", StringBuilderCache.release(sb3));
            String str = this.auditNoPassList.get(url);
            if (str == null) {
                str = "";
            }
            processLiveAuditNotPass(i, str);
            return;
        }
        tryStartLiveAudit(url, i, 0);
    }

    public final void processLiveAuditNotPass(String str, String str2) {
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live not pass:");
        sb.append(str);
        BdpLogger.i("LiveAuditManager", StringBuilderCache.release(sb));
        for (LiveAuditModel liveAuditModel : this.liveAuditLists.values()) {
            if (TextUtils.equals(liveAuditModel.getAuditId(), str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("process,auditId:");
                sb2.append(str);
                sb2.append("id:");
                sb2.append(liveAuditModel.getComponentId());
                sb2.append(" url:");
                sb2.append(liveAuditModel.getUrl());
                BdpLogger.i("LiveAuditManager", StringBuilderCache.release(sb2));
                BaseAppComponent component = ((NativeComponentService) getAppContext().getService(NativeComponentService.class)).getComponent(liveAuditModel.getComponentId());
                if (component != null && (component.getView() instanceof CommonLivePlayer)) {
                    onRemoveLive(liveAuditModel.getComponentId());
                    CommonLivePlayer commonLivePlayer = (CommonLivePlayer) component.getView();
                    if (str2 == null) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    BdpPool.runOnMain(new ALambdaS211S1100000_35(commonLivePlayer, str3, 12));
                    this.auditNoPassList.put(liveAuditModel.getUrl(), str3);
                }
            }
        }
    }

    public final void tryStartLiveAudit(final String url, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(url, "url");
        new LiveAuditRequester(getAppContext()).createAuditTask(url, new LiveAuditRequester.CreateAuditTaskListener() { // from class: com.tt.miniapp.liveplayer.liveaudit.LiveAuditManager.tryStartLiveAudit.1
            @Override // com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.CreateAuditTaskListener
            public void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("retry:");
                sb.append(i2);
                BdpLogger.i("LiveAuditManager", StringBuilderCache.release(sb), msg);
                if (i2 < this.getRetryCount()) {
                    long pollInterval = this.getPollInterval();
                    final LiveAuditManager liveAuditManager = this;
                    final String str = url;
                    final int i3 = i;
                    final int i4 = i2;
                    BdpPool.postLogic(pollInterval, new Runnable() { // from class: com.tt.miniapp.liveplayer.liveaudit.LiveAuditManager$tryStartLiveAudit$1$onFail$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            liveAuditManager.tryStartLiveAudit(str, i3, i4 + 1);
                        }
                    });
                }
            }

            @Override // com.tt.miniapp.liveplayer.liveaudit.LiveAuditRequester.CreateAuditTaskListener
            public void onSuccess(String auditId) {
                Intrinsics.checkNotNullParameter(auditId, "auditId");
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startCheckLiveState,id:");
                    sb.append(i);
                    sb.append(" url:");
                    sb.append(url);
                    sb.append(" retry:");
                    sb.append(i2);
                    BdpLogger.d("LiveAuditManager", StringBuilderCache.release(sb));
                }
                this.liveAuditLists.put(Integer.valueOf(i), new LiveAuditModel(i, auditId, url));
                this.firstCheckLiveState(auditId);
                this.startCheckLiveState(1);
            }
        });
    }
}
