package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import X.C0Z16;
import X.C0ZHL;
import X.C1184720gpH;
import X.C344201Fd;
import X.C345201Fn;
import X.InterfaceC1197140h9J;
import Y.AObjectS82S0200000_26;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiSseNetworkModule extends SseBaseApiNetworkModule implements InterfaceC1197140h9J {
    public final Lazy o;
    public final Lazy p;

    @Override // X.InterfaceC1197140h9J
    public final SseBaseApiNetworkModule LJIIJ() {
        return (SseBaseApiNetworkModule) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SseBaseApiNetworkModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        ((BaseModule) this.o.getValue()).onDetach();
    }

    public SearchAiSseNetworkModule() {
        super(0);
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(634));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 747));
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SseBaseApiNetworkModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        ((BaseModule) this.o.getValue()).u(moduleContext);
    }

    public static void L0(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                ((C345201Fn) GsonUtil.fromJson(str, C345201Fn.class)).getClass();
                ((C344201Fd) GsonUtil.fromJson((String) null, C344201Fd.class)).getClass();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.n.SearchAiSseNetworkModule", "checkWhetherSuperAgentNewTask", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SseBaseApiNetworkModule, X.C0Z4H
    public final void LJJIIZI(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LJJIIZI(lifecycleOwner, new AObjectS82S0200000_26(observer, this, 12));
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SseBaseApiNetworkModule, X.C0Z4H
    public final void LJJJJJ(LifecycleOwner lifecycleOwner, Observer<C1184720gpH<AiStreamCommandData>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LJJJJJ(lifecycleOwner, new AObjectS82S0200000_26(observer, this, 13));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0080 A[Catch: Exception -> 0x01a4, TryCatch #0 {Exception -> 0x01a4, blocks: (B:3:0x0017, B:6:0x0023, B:10:0x002d, B:12:0x0035, B:14:0x0039, B:16:0x003f, B:17:0x0043, B:23:0x0056, B:25:0x005a, B:28:0x0062, B:30:0x0068, B:32:0x006c, B:33:0x006e, B:35:0x0072, B:36:0x0076, B:38:0x0080, B:47:0x00a7, B:48:0x00ae, B:50:0x00dc, B:52:0x00e0, B:53:0x00e2, B:55:0x00fa, B:57:0x0102, B:64:0x011b, B:66:0x0125, B:68:0x012b, B:69:0x0133, B:71:0x0139, B:74:0x0151, B:76:0x0159, B:77:0x015d, B:78:0x0161, B:80:0x0172, B:82:0x0176, B:84:0x0184, B:86:0x0188, B:88:0x0190, B:89:0x01a0, B:62:0x010d), top: B:94:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa A[Catch: Exception -> 0x01a4, TryCatch #0 {Exception -> 0x01a4, blocks: (B:3:0x0017, B:6:0x0023, B:10:0x002d, B:12:0x0035, B:14:0x0039, B:16:0x003f, B:17:0x0043, B:23:0x0056, B:25:0x005a, B:28:0x0062, B:30:0x0068, B:32:0x006c, B:33:0x006e, B:35:0x0072, B:36:0x0076, B:38:0x0080, B:47:0x00a7, B:48:0x00ae, B:50:0x00dc, B:52:0x00e0, B:53:0x00e2, B:55:0x00fa, B:57:0x0102, B:64:0x011b, B:66:0x0125, B:68:0x012b, B:69:0x0133, B:71:0x0139, B:74:0x0151, B:76:0x0159, B:77:0x015d, B:78:0x0161, B:80:0x0172, B:82:0x0176, B:84:0x0184, B:86:0x0188, B:88:0x0190, B:89:0x01a0, B:62:0x010d), top: B:94:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010d A[Catch: Exception -> 0x01a4, TryCatch #0 {Exception -> 0x01a4, blocks: (B:3:0x0017, B:6:0x0023, B:10:0x002d, B:12:0x0035, B:14:0x0039, B:16:0x003f, B:17:0x0043, B:23:0x0056, B:25:0x005a, B:28:0x0062, B:30:0x0068, B:32:0x006c, B:33:0x006e, B:35:0x0072, B:36:0x0076, B:38:0x0080, B:47:0x00a7, B:48:0x00ae, B:50:0x00dc, B:52:0x00e0, B:53:0x00e2, B:55:0x00fa, B:57:0x0102, B:64:0x011b, B:66:0x0125, B:68:0x012b, B:69:0x0133, B:71:0x0139, B:74:0x0151, B:76:0x0159, B:77:0x015d, B:78:0x0161, B:80:0x0172, B:82:0x0176, B:84:0x0184, B:86:0x0188, B:88:0x0190, B:89:0x01a0, B:62:0x010d), top: B:94:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0125 A[Catch: Exception -> 0x01a4, TryCatch #0 {Exception -> 0x01a4, blocks: (B:3:0x0017, B:6:0x0023, B:10:0x002d, B:12:0x0035, B:14:0x0039, B:16:0x003f, B:17:0x0043, B:23:0x0056, B:25:0x005a, B:28:0x0062, B:30:0x0068, B:32:0x006c, B:33:0x006e, B:35:0x0072, B:36:0x0076, B:38:0x0080, B:47:0x00a7, B:48:0x00ae, B:50:0x00dc, B:52:0x00e0, B:53:0x00e2, B:55:0x00fa, B:57:0x0102, B:64:0x011b, B:66:0x0125, B:68:0x012b, B:69:0x0133, B:71:0x0139, B:74:0x0151, B:76:0x0159, B:77:0x015d, B:78:0x0161, B:80:0x0172, B:82:0x0176, B:84:0x0184, B:86:0x0188, B:88:0x0190, B:89:0x01a0, B:62:0x010d), top: B:94:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139 A[Catch: Exception -> 0x01a4, TryCatch #0 {Exception -> 0x01a4, blocks: (B:3:0x0017, B:6:0x0023, B:10:0x002d, B:12:0x0035, B:14:0x0039, B:16:0x003f, B:17:0x0043, B:23:0x0056, B:25:0x005a, B:28:0x0062, B:30:0x0068, B:32:0x006c, B:33:0x006e, B:35:0x0072, B:36:0x0076, B:38:0x0080, B:47:0x00a7, B:48:0x00ae, B:50:0x00dc, B:52:0x00e0, B:53:0x00e2, B:55:0x00fa, B:57:0x0102, B:64:0x011b, B:66:0x0125, B:68:0x012b, B:69:0x0133, B:71:0x0139, B:74:0x0151, B:76:0x0159, B:77:0x015d, B:78:0x0161, B:80:0x0172, B:82:0x0176, B:84:0x0184, B:86:0x0188, B:88:0x0190, B:89:0x01a0, B:62:0x010d), top: B:94:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0172 A[Catch: Exception -> 0x01a4, TryCatch #0 {Exception -> 0x01a4, blocks: (B:3:0x0017, B:6:0x0023, B:10:0x002d, B:12:0x0035, B:14:0x0039, B:16:0x003f, B:17:0x0043, B:23:0x0056, B:25:0x005a, B:28:0x0062, B:30:0x0068, B:32:0x006c, B:33:0x006e, B:35:0x0072, B:36:0x0076, B:38:0x0080, B:47:0x00a7, B:48:0x00ae, B:50:0x00dc, B:52:0x00e0, B:53:0x00e2, B:55:0x00fa, B:57:0x0102, B:64:0x011b, B:66:0x0125, B:68:0x012b, B:69:0x0133, B:71:0x0139, B:74:0x0151, B:76:0x0159, B:77:0x015d, B:78:0x0161, B:80:0x0172, B:82:0x0176, B:84:0x0184, B:86:0x0188, B:88:0x0190, B:89:0x01a0, B:62:0x010d), top: B:94:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0190 A[Catch: Exception -> 0x01a4, TryCatch #0 {Exception -> 0x01a4, blocks: (B:3:0x0017, B:6:0x0023, B:10:0x002d, B:12:0x0035, B:14:0x0039, B:16:0x003f, B:17:0x0043, B:23:0x0056, B:25:0x005a, B:28:0x0062, B:30:0x0068, B:32:0x006c, B:33:0x006e, B:35:0x0072, B:36:0x0076, B:38:0x0080, B:47:0x00a7, B:48:0x00ae, B:50:0x00dc, B:52:0x00e0, B:53:0x00e2, B:55:0x00fa, B:57:0x0102, B:64:0x011b, B:66:0x0125, B:68:0x012b, B:69:0x0133, B:71:0x0139, B:74:0x0151, B:76:0x0159, B:77:0x015d, B:78:0x0161, B:80:0x0172, B:82:0x0176, B:84:0x0184, B:86:0x0188, B:88:0x0190, B:89:0x01a0, B:62:0x010d), top: B:94:0x0017 }] */
    @Override // X.InterfaceC1197340h9d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x0(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r32, java.lang.String r33, java.util.Map<java.lang.String, java.lang.Object> r34, X.C1172020gUn r35) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SearchAiSseNetworkModule.x0(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder, java.lang.String, java.util.Map, X.0gUn):void");
    }
}
