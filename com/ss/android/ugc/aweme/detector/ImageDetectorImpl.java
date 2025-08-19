package com.ss.android.ugc.aweme.detector;

import X.C1FD8;
import X.C2268221DjV;
import X.C399501aA;
import X.C549030LYk;
import X.C676480QYp;
import X.InterfaceC549040LYl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detect.DetectScene;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEImageDetectUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class ImageDetectorImpl implements C1FD8 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(154));

    @Override // X.C1FD8
    public final void LIZJ() {
        LIZLLL().LIZIZ();
    }

    public final C676480QYp LIZLLL() {
        return (C676480QYp) this.LIZ.getValue();
    }

    @Override // X.C1FD8
    public final void LIZ(String str, final Function3 resultAction, final List imagePaths) {
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(resultAction, "resultAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/detectAlgorithmConfig.json");
        C2268221DjV.LIZ().LJJJJZI().LIZ(new C549030LYk(DetectScene.PROP_TRAY, imagePaths, false, null, StringBuilderCache.release(sb), str, 360), new InterfaceC549040LYl() { // from class: X.0GPh
            @Override // X.InterfaceC549040LYl
            public final void LIZJ() {
            }

            @Override // X.InterfaceC549040LYl
            public final void LIZLLL(Effect effect) {
            }

            @Override // X.InterfaceC549040LYl
            public final void LJ() {
            }

            @Override // X.InterfaceC549040LYl
            public final void onProgress(int i) {
            }

            @Override // X.InterfaceC549040LYl
            public final void LIZIZ(C0GOX result) {
                C419250GPg c419250GPg;
                Intrinsics.checkNotNullParameter(result, "result");
                if ((result instanceof C419250GPg) && (c419250GPg = (C419250GPg) result) != null) {
                    resultAction.invoke(c419250GPg.LIZ, Boolean.valueOf(c419250GPg.LIZIZ), c419250GPg.LJ);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC549040LYl
            public final void LIZ(Exception exception, DetectError error) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                Intrinsics.checkNotNullParameter(error, "error");
                List<String> list = imagePaths;
                Function3<String, Boolean, String, Unit> function3 = resultAction;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    function3.invoke(it.next(), Boolean.TRUE, null);
                }
            }
        });
    }

    public final synchronized void LJ(String str, List list, String str2, final Function4 function4) {
        final Ref.IntRef intRef = new Ref.IntRef();
        final int size = list.size();
        if (size == 0) {
            return;
        }
        if (str2 != null && str2.equals("and")) {
            LIZLLL().LIZ(str, list, new VEImageDetectUtils.IDetectImageResultListener() { // from class: X.0QYq
                @Override // com.ss.android.vesdk.VEImageDetectUtils.IDetectImageResultListener
                public final void onDetectResult(String str3, String str4, String str5, boolean z) {
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element;
                    int i2 = size;
                    if (i == i2) {
                        return;
                    }
                    if (!z) {
                        Function4<String, String, String, Boolean, Unit> function42 = function4;
                        Intrinsics.checkNotNull(str3);
                        Intrinsics.checkNotNull(str4);
                        Intrinsics.checkNotNull(str5);
                        function42.invoke(str3, str4, str5, Boolean.FALSE);
                        this.LIZLLL().LIZIZ();
                        return;
                    }
                    int i3 = i + 1;
                    intRef2.element = i3;
                    if (i3 != i2) {
                        return;
                    }
                    Function4<String, String, String, Boolean, Unit> function43 = function4;
                    Intrinsics.checkNotNull(str3);
                    Intrinsics.checkNotNull(str4);
                    Intrinsics.checkNotNull(str5);
                    function43.invoke(str3, str4, str5, Boolean.TRUE);
                    this.LIZLLL().LIZIZ();
                }
            });
        } else {
            LIZLLL().LIZ(str, list, new VEImageDetectUtils.IDetectImageResultListener() { // from class: X.0QYr
                @Override // com.ss.android.vesdk.VEImageDetectUtils.IDetectImageResultListener
                public final void onDetectResult(String str3, String str4, String str5, boolean z) {
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element;
                    int i2 = size;
                    if (i == i2) {
                        return;
                    }
                    if (z) {
                        Function4<String, String, String, Boolean, Unit> function42 = function4;
                        Intrinsics.checkNotNull(str3);
                        Intrinsics.checkNotNull(str4);
                        Intrinsics.checkNotNull(str5);
                        function42.invoke(str3, str4, str5, Boolean.TRUE);
                        this.LIZLLL().LIZIZ();
                        return;
                    }
                    int i3 = i + 1;
                    intRef2.element = i3;
                    if (i3 != i2) {
                        return;
                    }
                    Function4<String, String, String, Boolean, Unit> function43 = function4;
                    Intrinsics.checkNotNull(str3);
                    Intrinsics.checkNotNull(str4);
                    Intrinsics.checkNotNull(str5);
                    function43.invoke(str3, str4, str5, Boolean.FALSE);
                    this.LIZLLL().LIZIZ();
                }
            });
        }
    }

    @Override // X.C1FD8
    public final void LIZIZ(String stickerId, List imagePaths, EffectSdkExtra sdkExtra, final Function4 resultAction) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(sdkExtra, "sdkExtra");
        Intrinsics.checkNotNullParameter(resultAction, "resultAction");
        if (sdkExtra.getPl().getAlg().size() == 0) {
            return;
        }
        C676480QYp c676480QYpLIZLLL = LIZLLL();
        ArrayList<String> scanAlgorithmList = sdkExtra.getPl().getAlg();
        VEImageDetectUtils.IDetectImageResultWithNumListener iDetectImageResultWithNumListener = new VEImageDetectUtils.IDetectImageResultWithNumListener() { // from class: X.0QYs
            @Override // com.ss.android.vesdk.VEImageDetectUtils.IDetectImageResultWithNumListener
            public final void onDetectResult(String str, String str2, String str3, int i) {
                Function4<String, String, String, Integer, Unit> function4 = resultAction;
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                Intrinsics.checkNotNull(str3);
                function4.invoke(str, str2, str3, Integer.valueOf(i));
                this.LIZLLL().LIZIZ();
            }
        };
        synchronized (c676480QYpLIZLLL) {
            Intrinsics.checkNotNullParameter(scanAlgorithmList, "scanAlgorithmList");
            C399501aA.LIZ(stickerId, scanAlgorithmList, imagePaths);
            VEImageDetectUtils vEImageDetectUtils = new VEImageDetectUtils();
            vEImageDetectUtils.init();
            vEImageDetectUtils.setDetectImageContentWithNumListener(iDetectImageResultWithNumListener);
            vEImageDetectUtils.detectImagesContentWithSize(stickerId, imagePaths, scanAlgorithmList, OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxH.OPTION_H);
            vEImageDetectUtils.destroy();
            c676480QYpLIZLLL.LIZ = vEImageDetectUtils;
        }
    }
}
