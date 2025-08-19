package com.ss.android.ugc.aweme.live.livehostimpl.awemetools;

import X.C1EWF;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class ImageTemplateHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService] */
    public static void LIZ(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        C1EWF.LIZIZ(3, "ImageTemplateHelper", "preloadTemplateResource");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            objectRef.element = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).imageTemplateService("live_room");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.awe54.ima33", "pretemres2", "java/lang/Exception", ProfileManager.VERSION);
            C1EWF.LIZJ("ImageTemplateHelper", null, e);
        }
        if (objectRef.element == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ImageTemplateHelper$preloadTemplateResource$1(objectRef, templateId, null), 3, null);
    }
}
