package com.bytedance.bdp.app.miniapp.business.security;

import X.InterfaceC475250Idc;
import android.webkit.ValueCallback;
import com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.util.PictureService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PageConsistencyCheck implements InterfaceC475250Idc {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(63));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 49));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 50));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 48));

    @Override // X.InterfaceC475250Idc
    public final String LIZ() {
        return "microapp_poi_consistence";
    }

    @Override // X.InterfaceC475250Idc
    public final void LIZIZ(final MiniAppContext appContext, final Map<String, ? extends Object> extraParams) {
        Policy policy;
        JSONObject jSONObject;
        final AppbrandSinglePage appbrandSinglePage;
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            Object obj = extraParams.get("policy");
            if ((obj instanceof Policy) && (policy = (Policy) obj) != null && (jSONObject = policy.LJI) != null && jSONObject.opt("poi") != null) {
                Object obj2 = extraParams.get("page");
                if ((obj2 instanceof AppbrandSinglePage) && (appbrandSinglePage = (AppbrandSinglePage) obj2) != null) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
                        str = "var array = []\nvar body = document.getElementsByTagName(\"*\")[0].getElementsByTagName(\"body\")[0]\nbody.querySelectorAll(\"[style*=\\\"transparent\\\"]\").forEach(i=>array.push(i.innerText))\nvar jsonResult = { \"full_text\" : body.innerText, \"transparent_array\" : array}\nvar dialog_node = body.querySelector(\"[style*=\\\"overflow: hidden auto\\\"]\")\nif(dialog_node != null) { jsonResult.dialog_text = dialog_node.innerText }\nelse { jsonResult.dialog_text = \"\" }\njsonResult";
                    } else {
                        str = "var jsonResult = { \"full_text\" : document.getElementsByTagName(\"*\")[0].getElementsByTagName(\"body\")[0].innerText }\njsonResult\n";
                    }
                    final Ref.LongRef longRef = new Ref.LongRef();
                    longRef.element = -1L;
                    IBdpService service = BdpManager.getInst().getService(FeatureCenterService.class);
                    Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(Fea…enterService::class.java)");
                    ((FeatureCenterService) service).getScriptFeature(appContext, appbrandSinglePage, str, new ValueCallback() { // from class: X.0IcW
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj3) {
                            final String str2 = (String) obj3;
                            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("【页面一致性检测】提取文本耗时 ");
                            sb.append(jCurrentTimeMillis2);
                            sb.append(" ms, 脚本结果 = ");
                            sb.append(str2);
                            BdpLogger.i("PageConsistencyCheck", StringBuilderCache.release(sb));
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            final boolean zIsEnableSnapshotWithPixelCpy = ((PictureService) appContext.getService(PictureService.class)).isEnableSnapshotWithPixelCpy();
                            if (((Boolean) this.LIZJ.getValue()).booleanValue() && !zIsEnableSnapshotWithPixelCpy) {
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                try {
                                    objectRef.element = (T) ((PictureService) appContext.getService(PictureService.class)).getPageSnapshot(appbrandSinglePage, 360.0f);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.sec.PageConsistencyCheck$check$1", "orec1va", "java/lang/Throwable", ProfileManager.VERSION);
                                    BdpLogger.e("PageConsistencyCheck", th.getMessage());
                                }
                                longRef.element = System.currentTimeMillis() - jCurrentTimeMillis3;
                                BdpLogger.i("PageConsistencyCheck", "截图耗时 = " + longRef.element + " ms");
                            }
                            BdpTask.TaskType taskType = BdpTask.TaskType.IO;
                            final PageConsistencyCheck pageConsistencyCheck = this;
                            final MiniAppContext miniAppContext = appContext;
                            final AppbrandSinglePage appbrandSinglePage2 = appbrandSinglePage;
                            final Ref.LongRef longRef2 = longRef;
                            final long j = jCurrentTimeMillis;
                            final Map<String, Object> map = extraParams;
                            BdpPool.execute(taskType, new Function0<Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck$check$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
                                /* JADX WARN: Removed duplicated region for block: B:42:0x010d  */
                                /* JADX WARN: Removed duplicated region for block: B:44:0x0121  */
                                /* JADX WARN: Removed duplicated region for block: B:50:0x013b  */
                                /* JADX WARN: Removed duplicated region for block: B:55:0x0154  */
                                /* JADX WARN: Removed duplicated region for block: B:58:0x018d  */
                                /* JADX WARN: Removed duplicated region for block: B:61:0x01b4  */
                                /* JADX WARN: Removed duplicated region for block: B:67:0x01f3  */
                                /* JADX WARN: Removed duplicated region for block: B:68:0x0214  */
                                /* JADX WARN: Removed duplicated region for block: B:69:0x0217  */
                                /* JADX WARN: Type inference failed for: r0v49, types: [T, android.graphics.Bitmap] */
                                /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
                                /* JADX WARN: Type inference failed for: r1v32, types: [T, org.json.JSONObject] */
                                @Override // kotlin.jvm.functions.Function0
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                                    /*
                                        Method dump skipped, instructions count: 565
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck$check$1$1.invoke():java.lang.Object");
                                }
                            });
                        }
                    }, true);
                }
            }
        }
    }
}
