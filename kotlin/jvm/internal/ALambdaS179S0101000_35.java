package kotlin.jvm.internal;

import X.C1769910w38;
import X.C1770010w3I;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import com.ss.android.ugc.closefriends.recorder.extractor.MomentExtractFramesModel;
import com.ss.android.ugc.closefriends.recorder.extractor.MomentFrameExtractor$buildExtractTask$1;
import com.ss.android.vesdk.VEListener;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiServiceImpl;
import java.io.File;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS179S0101000_35 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS179S0101000_35 aLambdaS179S0101000_35) {
        VEListener.VEEditorCompileListener vEEditorCompileListener = (VEListener.VEEditorCompileListener) aLambdaS179S0101000_35.l0;
        if (vEEditorCompileListener != null) {
            vEEditorCompileListener.onCompileError(aLambdaS179S0101000_35.i1, 0, 0.0f, "prepare error, suspend by user");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS179S0101000_35 aLambdaS179S0101000_35) {
        VEListener.VEEditorCompileListener vEEditorCompileListener = (VEListener.VEEditorCompileListener) aLambdaS179S0101000_35.l0;
        if (vEEditorCompileListener != null) {
            vEEditorCompileListener.onCompileError(aLambdaS179S0101000_35.i1, 0, 0.0f, "init error, suspend by user");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS179S0101000_35 r3) {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "shoot page, record fail: "
            r1.append(r0)
            int r0 = r3.i1
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1773740w9J.LIZ(r0)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView r0 = (com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView) r0
            com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel r3 = r0.f13787m
            r2 = 0
            if (r3 == 0) goto L34
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage r0 = r3.b
        L20:
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage r1 = com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage.SHOOT
            if (r0 == r1) goto L2c
            if (r3 == 0) goto L28
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage r2 = r3.b
        L28:
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage r0 = com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage.RECORDING
            if (r2 != r0) goto L31
        L2c:
            if (r3 == 0) goto L31
            r3.onStageChange(r1)
        L31:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L34:
            r0 = r2
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS179S0101000_35.invoke$2(kotlin.jvm.internal.ALambdaS179S0101000_35):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS179S0101000_35 aLambdaS179S0101000_35) {
        C1770010w3I c1770010w3I;
        String absolutePath;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        if (aLambdaS179S0101000_35.i1 == 1080 && (c1770010w3I = ((MomentCamera) aLambdaS179S0101000_35.l0).LJIIIZ) != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            c1770010w3I.LJIIIIZZ = string;
            if (c1770010w3I.LIZJ) {
                c1770010w3I.LJ = true;
                C1769910w38 c1769910w38 = c1770010w3I.LIZLLL;
                String extractType = c1770010w3I.LIZ;
                c1769910w38.getClass();
                Intrinsics.checkNotNullParameter(extractType, "extractType");
                Context context = c1769910w38.LIZ;
                if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context)) != null) {
                    absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(absolutePath);
                String str = File.separator;
                sb.append(str);
                sb.append(extractType);
                sb.append(str);
                sb.append(string);
                c1769910w38.LIZIZ = StringBuilderCache.release(sb);
                File file = new File(c1769910w38.LIZIZ);
                if (!file.exists()) {
                    file.mkdirs();
                }
                MomentExtractFramesModel momentExtractFramesModel = c1770010w3I.LJFF;
                String str2 = c1770010w3I.LIZLLL.LIZIZ;
                Intrinsics.checkNotNull(str2);
                momentExtractFramesModel.setExtractFramesDir(str2);
                Integer framesCount = c1770010w3I.LJFF.getFramesCount();
                if (framesCount != null) {
                    c1770010w3I.LIZ(0, new MomentFrameExtractor$buildExtractTask$1(c1770010w3I, framesCount.intValue()));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS179S0101000_35 aLambdaS179S0101000_35) {
        if (((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).capsuleObservedWebViewIdList.contains(Integer.valueOf(aLambdaS179S0101000_35.i1))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("id=");
            sb.append(aLambdaS179S0101000_35.i1);
            sb.append(" in capsuleObservedWebViewIdList, should visibility GONE");
            BdpLogger.d("InnerConfigNaviToolStatusUiServiceImpl", StringBuilderCache.release(sb));
            ((TitleBarService) ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).getAppContext().getService(TitleBarService.class)).setMenuButtonVisibility(false);
        } else if (!((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).capsuleObservedWebViewIdList.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("id=");
            sb2.append(aLambdaS179S0101000_35.i1);
            sb2.append(" not in capsuleObservedWebViewIdList, should visibility VISIBLE");
            BdpLogger.d("InnerConfigNaviToolStatusUiServiceImpl", StringBuilderCache.release(sb2));
            ((TitleBarService) ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).getAppContext().getService(TitleBarService.class)).setMenuButtonVisibility(true);
        }
        if (((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).systemBarsObservedWebViewIdList.contains(Integer.valueOf(aLambdaS179S0101000_35.i1))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("id=");
            sb3.append(aLambdaS179S0101000_35.i1);
            sb3.append(" in systemBarsObservedWebViewIdList, should enter full screen");
            BdpLogger.d("InnerConfigNaviToolStatusUiServiceImpl", StringBuilderCache.release(sb3));
            WebViewManager.IRender render = ((WebViewManager) ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).getAppContext().getService(WebViewManager.class)).getRender(aLambdaS179S0101000_35.i1);
            if (render != null) {
                ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).enterFullScreen(render);
            }
        } else if (!((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).systemBarsObservedWebViewIdList.isEmpty()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("id=");
            sb4.append(aLambdaS179S0101000_35.i1);
            sb4.append(" not in systemBarsObservedWebViewIdList, should exit full screen");
            BdpLogger.d("InnerConfigNaviToolStatusUiServiceImpl", StringBuilderCache.release(sb4));
            WebViewManager.IRender render2 = ((WebViewManager) ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).getAppContext().getService(WebViewManager.class)).getRender(aLambdaS179S0101000_35.i1);
            if (render2 != null) {
                ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS179S0101000_35.l0).exitFullScreen(render2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S0101000_35(VEListener.VEEditorCompileListener vEEditorCompileListener, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = vEEditorCompileListener;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S0101000_35(InnerConfigNaviToolStatusUiServiceImpl innerConfigNaviToolStatusUiServiceImpl, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = innerConfigNaviToolStatusUiServiceImpl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S0101000_35(int i, MomentCamera momentCamera, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = momentCamera;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S0101000_35(int i, ImShootView imShootView, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = imShootView;
    }
}
