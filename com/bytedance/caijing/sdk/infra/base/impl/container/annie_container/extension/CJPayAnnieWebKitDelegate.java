package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import X.C1511970pL6;
import android.net.Uri;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.LoaderProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJPayAnnieWebKitDelegate extends DefaultWebKitDelegate implements ICJTag {
    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "CJPayAnnieWebKitDelegate";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJPayAnnieWebKitDelegate(WebKitService kitService) {
        super(kitService);
        Intrinsics.checkNotNullParameter(kitService, "kitService");
    }

    @Override // com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate, com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final boolean isDelegateLoadUrl(String str) {
        Uri currentUri;
        try {
            if (getProviderFactory() != null) {
                IBulletContainer iBulletContainer = (IBulletContainer) getProviderFactory().provideInstance(IBulletContainer.class);
                String queryParameter = null;
                if (iBulletContainer == null || (currentUri = iBulletContainer.getCurrentUri()) == null) {
                    C1511970pL6 c1511970pL6 = (C1511970pL6) getProviderFactory().provideInstance(C1511970pL6.class);
                    if (c1511970pL6 != null) {
                        currentUri = c1511970pL6.LIZ;
                    } else {
                        currentUri = null;
                    }
                }
                ICJTagKt.i(this, "schema: " + currentUri);
                if (currentUri != null) {
                    queryParameter = currentUri.getQueryParameter("open_method");
                }
                if (!Intrinsics.areEqual(queryParameter, "post")) {
                    LoaderProxy.LJI.getClass();
                    if (!LoaderProxy.Companion.LIZ(currentUri)) {
                        return false;
                    }
                }
                return true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ann10.ext1.cjp2", "isdel2lour", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x012c  */
    @Override // com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate, com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void delegateLoadUrl(final com.bytedance.ies.bullet.kit.web.SSWebView r30, final java.lang.String r31, final java.util.Map<java.lang.String, java.lang.String> r32) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebKitDelegate.delegateLoadUrl(com.bytedance.ies.bullet.kit.web.SSWebView, java.lang.String, java.util.Map):void");
    }
}
