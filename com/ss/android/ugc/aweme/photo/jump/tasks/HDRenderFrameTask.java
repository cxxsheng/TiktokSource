package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C1339120kqJ;
import X.C1759690vme;
import X.C1762240vql;
import X.C2268221DjV;
import X.C698100RJt;
import X.C698110RJu;
import X.C698670RLy;
import X.InterfaceC1756390vhK;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688790QtG;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.photo.jump.events.TakePhotoHDMonitor;
import com.ss.android.ugc.aweme.photo.jump.tasks.HDRenderFrameTask;
import com.ss.android.ugc.aweme.port.in.common.VqScoreFrom;
import com.ss.android.ugc.aweme.property.VideoQualityScoreImageEnable;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEGetFrameSettings$IGetFrameCallback$CC;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEQualityScoreType;
import com.ss.android.vesdk.VESize;
import java.util.Iterator;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes9.dex */
public final class HDRenderFrameTask extends AbstractC753930Tb2 {
    public final IEffectController a;
    public final Function0<InterfaceC687550QrG> b;
    public final Function0<RecordRatioApiComponent> c;
    public final Function0<InterfaceC688630Qt0> d;

    public static String LJFF() {
        return C2268221DjV.LIZ().LJLIIL().LJIIIZ();
    }

    public final void LIZLLL() {
        String strLJFF;
        InterfaceC687550QrG interfaceC687550QrGInvoke;
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0;
        IRecorderCallbackRegistry recordCallbackRegistry;
        if (VideoQualityScoreImageEnable.LIZ() && (strLJFF = LJFF()) != null && strLJFF.length() != 0 && (interfaceC687550QrGInvoke = this.b.invoke()) != null && (iCaptureSessionProtoServiceL0 = interfaceC687550QrGInvoke.l0()) != null && (recordCallbackRegistry = iCaptureSessionProtoServiceL0.getRecordCallbackRegistry()) != null) {
            recordCallbackRegistry.LJIIIIZZ(new InterfaceC688790QtG() { // from class: X.0RLw
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str) {
                    ICaptureSessionProtoService iCaptureSessionProtoServiceL02;
                    IRecorderCallbackRegistry recordCallbackRegistry2;
                    if (i != VEInfo.TE_INFO_VQ_SCORE_RESULT || str == null) {
                        return;
                    }
                    C2268221DjV.LIZ().LJLIIL().LIZLLL(C0T5T.LIZJ(str), Float.valueOf(f), VqScoreFrom.HD_SHOT);
                    InterfaceC687550QrG interfaceC687550QrGInvoke2 = this.LIZ.b.invoke();
                    if (interfaceC687550QrGInvoke2 != null && (iCaptureSessionProtoServiceL02 = interfaceC687550QrGInvoke2.l0()) != null && (recordCallbackRegistry2 = iCaptureSessionProtoServiceL02.getRecordCallbackRegistry()) != null) {
                        recordCallbackRegistry2.LJII(this);
                    }
                }
            });
        }
    }

    public static void LJII(long j, C698100RJt c698100RJt) {
        boolean z;
        int i = c698100RJt.LIZ;
        int i2 = c698100RJt.LIZIZ;
        Integer num = c698100RJt.LJIIIZ;
        String str = c698100RJt.LIZJ;
        if (c698100RJt.LJ != null) {
            z = true;
        } else {
            z = false;
        }
        C698670RLy c698670RLy = new C698670RLy(i, i2, j, num, str, z);
        Bitmap bitmap = c698100RJt.LIZLLL;
        if (bitmap != null) {
            C1762240vql.LIZ(bitmap, 100, c698100RJt.LIZJ);
            EventBus.getDefault().postSticky(c698670RLy);
        } else {
            EventBus.getDefault().postSticky(c698670RLy);
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HDRenderFrameTask postSticky ");
        sb.append(c698100RJt.LIZJ);
        ToolsLogUtil.i(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof Long) {
                if (next != null) {
                    long jLongValue = ((Long) next).longValue();
                    for (Object obj2 : args.LIZ) {
                        if (obj2 == null || (obj2 instanceof C698110RJu)) {
                            obj = obj2;
                            break;
                        }
                    }
                    C698110RJu c698110RJu = (C698110RJu) obj;
                    if (c698110RJu != null && c698110RJu.LIZIZ != null) {
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PhotoShoot", "HDRenderFrameTask start renderFrame");
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new HDRenderFrameTask$run$1(args, c698110RJu, this, jLongValue, nodeCallback, null), 3, null);
                        return;
                    } else {
                        if (c698110RJu == null) {
                            TakePhotoHDMonitor.LIZ(-1, jLongValue, false, true);
                        } else {
                            TakePhotoHDMonitor.LIZ(-2, jLongValue, false, false);
                        }
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ("hdPhotoVEFrame is null", false);
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HDRenderFrameTask(IEffectController iEffectController, Function0<? extends InterfaceC687550QrG> cameraApi, Function0<? extends RecordRatioApiComponent> recordRatioApi, Function0<? extends InterfaceC688630Qt0> stickerApi) {
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordRatioApi, "recordRatioApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        this.a = iEffectController;
        this.b = cameraApi;
        this.c = recordRatioApi;
        this.d = stickerApi;
    }

    public final void LJI(VEFrame vEFrame, final String str, VESize vESize, final long j, final Continuation continuation) {
        LIZLLL();
        IEffectController iEffectController = this.a;
        if (iEffectController != null) {
            C1759690vme c1759690vme = new C1759690vme();
            VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
            vEGetFrameSettings.LIZIZ = vESize;
            vEGetFrameSettings.LIZ = VEGetFrameSettings.VEGetFrameType.RENDER_PICTURE_MODE;
            vEGetFrameSettings.LJ = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
            vEGetFrameSettings.LJI = VEGetFrameSettings.VEGetFrameFitMode.CENTER_CROP;
            vEGetFrameSettings.LJFF = false;
            boolean zIsFromFrontCamera = vEFrame.isFromFrontCamera();
            VEGetFrameSettings vEGetFrameSettings2 = c1759690vme.LIZ;
            vEGetFrameSettings2.LJJI = zIsFromFrontCamera ? 1 : 0;
            vEGetFrameSettings2.LJII = new InterfaceC1756390vhK() { // from class: X.0RLv
                @Override // X.InterfaceC1756390vhK
                public final /* synthetic */ void LIZ(VEFrame vEFrame2, int i) {
                    VEGetFrameSettings$IGetFrameCallback$CC.$default$onResult(this, vEFrame2, i);
                }

                @Override // X.InterfaceC1756390vhK
                public final void onResult(int[] iArr, int i, int i2) {
                    HDRenderFrameTask hDRenderFrameTask = this.LIZ;
                    String str2 = str;
                    long j2 = j;
                    Continuation<C698100RJt> continuation2 = continuation;
                    hDRenderFrameTask.getClass();
                    HDRenderFrameTask.LJ(iArr, i, i2, str2, j2, continuation2);
                }
            };
            if (StringExtKt.isNotNullOrEmpty(LJFF())) {
                VEQualityScoreType vEQualityScoreType = VEQualityScoreType.VQScoreOmni;
                String strLJFF = LJFF();
                VEGetFrameSettings vEGetFrameSettings3 = c1759690vme.LIZ;
                vEGetFrameSettings3.LJJIII = vEQualityScoreType;
                vEGetFrameSettings3.LJJIIJ = str;
                vEGetFrameSettings3.LJJIIJZLJL = strLJFF;
            }
            VEGetFrameSettings vEGetFrameSettings4 = c1759690vme.LIZ;
            Intrinsics.checkNotNullExpressionValue(vEGetFrameSettings4, "build(...)");
            iEffectController.LJIL(vEFrame, vEGetFrameSettings4);
        }
    }

    public static void LJ(int[] iArr, int i, int i2, String str, long j, Continuation continuation) {
        Integer numValueOf;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HDRenderFrameTask dealNormalRenderFrame, data: ");
        if (iArr != null) {
            numValueOf = Integer.valueOf(iArr.length);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", width: ");
        sb.append(i);
        sb.append(", height: ");
        sb.append(i2);
        ToolsLogUtil.i(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
        if (iArr == null) {
            Result.m1866constructorimpl(null);
            continuation.resumeWith(null);
            return;
        }
        ToolsLogUtil.i(c1339120kqJ, "PhotoShoot", "HDRenderFrameTask start create bitmap");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        C698100RJt c698100RJt = new C698100RJt(i, i2, str, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, null, "two_frame", j, jCurrentTimeMillis, jCurrentTimeMillis - j);
        Result.m1866constructorimpl(c698100RJt);
        continuation.resumeWith(c698100RJt);
    }
}
