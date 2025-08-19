package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C676260QXt;
import X.C677850Qbc;
import X.InterfaceC679710Qec;
import X.InterfaceC679930Qey;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.ShootTogetherPageText;
import com.ss.android.ugc.aweme.im.ShootTogetherResponse;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.im.IMShootTogetherMob;
import com.ss.android.ugc.aweme.tools.infini.im.ImCompileHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S1300000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class IMShootTogetherFlowControl implements IFlowControlService {
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public InterfaceC679930Qey d;
    public long e;
    public final EventMapBuilder f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMShootTogetherFlowControl";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.EDITOR;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    public final void LIZIZ() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS847S0100000_16(this, 1019));
    }

    public static void LIZLLL(boolean z) {
        String str;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
        C677850Qbc c677850Qbc = new C677850Qbc();
        if (z) {
            str = "保存成功";
        } else {
            str = "保存失败";
        }
        c677850Qbc.LIZ.LIZ = str;
        c677850Qbc.LIZ(new C676260QXt(17, 0.0d, 6));
        CreativeStyleToastFactory.LIZ(validTopActivity, c677850Qbc);
    }

    public final void LIZ(ShootTogetherEntryData shootTogetherEntryData) {
        PublishNoLandingStack publishNoLandingStack;
        FlowConfig flowConfig = this.c.getCreationData().getFlowConfig();
        if (flowConfig == null || (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) == null || !publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(434))) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("closeShootPage false, activity: ");
            sb.append(validTopActivity.getLocalClassName());
            sb.append(", isFinishing: ");
            sb.append(validTopActivity.isFinishing());
            IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb));
            String localClassName = validTopActivity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "VideoRecordNewActivity", false, 2, (Object) null) && !validTopActivity.isFinishing()) {
                validTopActivity.finish();
            }
        }
        if (shootTogetherEntryData != null) {
            IMProxy.get().getMessageService().launchShootTogether(shootTogetherEntryData);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        InterfaceC741680SwN interfaceC741680SwNR5;
        InterfaceC741680SwN interfaceC741680SwNR52;
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMShootTogetherMob.LIZIZ("Start Processing Images");
        this.e = System.currentTimeMillis();
        this.f.clear();
        InfiniPackData infiniPackDataLIZ = null;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS847S0100000_16(this, 1022));
        CreationData creationData = this.c.getCreationData();
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.b.LJIILIIL(null, InfiniWindowsPreviewApi.class);
        if (infiniWindowsPreviewApi != null) {
            interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5();
        } else {
            interfaceC741680SwNR5 = null;
        }
        Intrinsics.checkNotNull(interfaceC741680SwNR5);
        Context context = this.a;
        ObjectContainer objectContainer = this.b;
        if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR52 = infiniWindowsPreviewApi.r5()) != null) {
            infiniPackDataLIZ = interfaceC741680SwNR52.LIZ(false);
        }
        Intrinsics.checkNotNull(infiniPackDataLIZ);
        ImCompileHelper.LIZ(context, objectContainer, this.c, infiniPackDataLIZ, serializable, creationData, "", interfaceC741680SwNR5, false, new ALambdaS489S0200000_16(this, callback, 366));
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    public final void LIZJ(Throwable th, ShootTogetherEntryData shootTogetherEntryData) {
        boolean zOptBoolean;
        ShootTogetherResponse shootTogetherResponse;
        LIZIZ();
        ShootTogetherPageText shootTogetherPageText = IMProxy.get().getMessageService().getShootTogetherPageText(shootTogetherEntryData.isGroupChat());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = shootTogetherPageText.getDescBadNet();
        long j = 0;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (apiServerException.getErrorCode() == 1005) {
                String errorMsg = apiServerException.getErrorMsg();
                Intrinsics.checkNotNullExpressionValue(errorMsg, "getErrorMsg(...)");
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS86S1300000_16(this, (IMShootTogetherFlowControl) errorMsg, (String) IMProxy.get().getMessageService().getShootTogetherAgainText(shootTogetherEntryData.isGroupChat()), (Triple<String, String, String>) shootTogetherEntryData, (ShootTogetherEntryData) 2));
                return;
            }
            objectRef.element = apiServerException.getErrorMsg();
            try {
                Object rawResponse = ((ApiServerException) th).getRawResponse();
                if ((rawResponse instanceof ShootTogetherResponse) && (shootTogetherResponse = (ShootTogetherResponse) rawResponse) != null) {
                    zOptBoolean = Intrinsics.areEqual(shootTogetherResponse.getDismissShootPage(), Boolean.TRUE);
                } else {
                    zOptBoolean = new JSONObject(((ApiServerException) th).getResponse()).optBoolean("dismiss_shoot_page");
                }
                if (zOptBoolean) {
                    j = 500;
                    LIZ(null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.flo.ims41", "osho4togfa", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence != null && charSequence.length() != 0) {
            MapModeKtxKt.runOnUiThread(this, j, new ALambdaS537S0200000_12(objectRef, (Ref.ObjectRef<String>) shootTogetherPageText, (ShootTogetherPageText) 87));
        }
    }

    public IMShootTogetherFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
        this.f = EventMapBuilder.newBuilder();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(792));
    }
}
