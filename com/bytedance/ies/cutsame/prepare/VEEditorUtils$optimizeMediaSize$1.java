package com.bytedance.ies.cutsame.prepare;

import X.C1097210eY8;
import X.C1098900ear;
import X.C1098930eau;
import X.C1098960eax;
import X.C1778520wH1;
import X.InterfaceC1098970eay;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.ies.cutsame.util.MediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.io.File;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.RandomKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.bytedance.ies.cutsame.prepare.VEEditorUtils$optimizeMediaSize$1", f = "VEEditorUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class VEEditorUtils$optimizeMediaSize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $height;
    public final /* synthetic */ String $inputPath;
    public final /* synthetic */ InterfaceC1098970eay $onOptimizeListener;
    public final /* synthetic */ Integer $outBps;
    public final /* synthetic */ String $outputPath;
    public final /* synthetic */ int $width;
    public final /* synthetic */ String $workSpacePath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VEEditorUtils$optimizeMediaSize$1(Context context, String str, int i, int i2, InterfaceC1098970eay interfaceC1098970eay, String str2, String str3, Integer num, Continuation<? super VEEditorUtils$optimizeMediaSize$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$inputPath = str;
        this.$width = i;
        this.$height = i2;
        this.$onOptimizeListener = interfaceC1098970eay;
        this.$outputPath = str2;
        this.$workSpacePath = str3;
        this.$outBps = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VEEditorUtils$optimizeMediaSize$1(this.$context, this.$inputPath, this.$width, this.$height, this.$onOptimizeListener, this.$outputPath, this.$workSpacePath, this.$outBps, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.ss.android.vesdk.VEVideoEncodeSettings$Builder] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        int i2;
        int iIntValue;
        ?? r1;
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MediaUtil mediaUtil = MediaUtil.LIZ;
            Context context = this.$context;
            String str2 = this.$inputPath;
            mediaUtil.getClass();
            if (MediaUtil.LIZIZ(context, str2)) {
                VEEditor vEEditor = C1098900ear.LIZ;
                Context context2 = this.$context;
                String str3 = this.$inputPath;
                int i3 = this.$width;
                int i4 = this.$height;
                InterfaceC1098970eay interfaceC1098970eay = this.$onOptimizeListener;
                String str4 = this.$outputPath;
                if (interfaceC1098970eay != null) {
                    interfaceC1098970eay.LIZ(new C1098930eau(str3, str4, interfaceC1098970eay, null));
                    interfaceC1098970eay.onProgress(RandomKt.Random(System.currentTimeMillis()).nextInt(90) / 100.0f);
                }
                try {
                    Pair pairLIZ = C1778520wH1.LIZ(context2, Math.max(i3, i4), str3, str4);
                    if (interfaceC1098970eay != null) {
                        if (((Number) pairLIZ.getFirst()).intValue() > 0 && ((Number) pairLIZ.getSecond()).intValue() > 0) {
                            str = str4;
                        } else {
                            str = str3;
                        }
                        interfaceC1098970eay.onSuccess(str3, str);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.cut1.prepare.VEEditorUtils", "optimizeImage", "java/lang/Throwable", ProfileManager.VERSION);
                    if (interfaceC1098970eay != null) {
                        interfaceC1098970eay.onError(str3, str4, String.valueOf(th.getMessage()));
                    }
                }
            } else {
                VEEditor vEEditor2 = C1098900ear.LIZ;
                Context context3 = this.$context;
                final String str5 = this.$inputPath;
                int i5 = this.$width;
                int i6 = this.$height;
                final InterfaceC1098970eay interfaceC1098970eay2 = this.$onOptimizeListener;
                final String str6 = this.$outputPath;
                String str7 = this.$workSpacePath;
                Integer num = this.$outBps;
                final VEEditor vEEditor3 = new VEEditor(str7);
                C1097210eY8 c1097210eY8LIZ = mediaUtil.LIZ(context3, str5);
                if (c1097210eY8LIZ.LIZLLL % 180 != 0) {
                    i = c1097210eY8LIZ.LIZJ;
                    i2 = c1097210eY8LIZ.LIZIZ;
                } else {
                    i = c1097210eY8LIZ.LIZIZ;
                    i2 = c1097210eY8LIZ.LIZJ;
                }
                float f = i5;
                float f2 = i;
                float f3 = f / f2;
                float f4 = i2;
                float f5 = i6 / f4;
                if (f3 > f5) {
                    f3 = f5;
                }
                int i7 = (int) (f2 * f3);
                int i8 = (int) (f4 * f3);
                int iInit2 = vEEditor3.init2(new String[]{str5}, new int[]{0}, new int[]{-1}, null, null, null, null, VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
                if (iInit2 != 0) {
                    vEEditor3.destroy();
                    if (interfaceC1098970eay2 != null) {
                        interfaceC1098970eay2.onError(str5, "", Intrinsics.stringPlus("init ve fail code is ", Integer.valueOf(iInit2)));
                    }
                } else {
                    final C1098930eau c1098930eau = new C1098930eau(str5, str6, interfaceC1098970eay2, vEEditor3);
                    if (interfaceC1098970eay2 != null) {
                        interfaceC1098970eay2.LIZ(c1098930eau);
                    }
                    VEConfig vEConfig = C1098960eax.LIZ;
                    int i9 = mediaUtil.LIZ(context3, str5).LJII;
                    if (num == null) {
                        iIntValue = vEConfig.h.invoke(1).intValue();
                    } else {
                        iIntValue = num.intValue();
                    }
                    if (i9 <= iIntValue) {
                        i9 = iIntValue;
                    }
                    if (vEConfig.LJI()) {
                        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
                        builder.setHwEnc(true);
                        builder.setFps(vEConfig.LJ());
                        builder.setGopSize(vEConfig.LJFF());
                        builder.setBps(i9);
                        builder.setEncodeProfile(C1098960eax.LIZ());
                        r1 = builder;
                        r1 = builder;
                        if (i7 != 0 && i8 != 0) {
                            builder.setVideoRes(i7, i8);
                            r1 = builder;
                        }
                    } else {
                        VEVideoEncodeSettings.Builder builder2 = new VEVideoEncodeSettings.Builder(2);
                        builder2.setHwEnc(false);
                        builder2.setFps(vEConfig.LJ());
                        builder2.setGopSize(vEConfig.LJFF());
                        builder2.setSWCRF(15);
                        builder2.setEnableRemuxVideo(false);
                        builder2.setEncodeProfile(C1098960eax.LIZ());
                        r1 = builder2;
                        r1 = builder2;
                        if (i7 != 0 && i8 != 0) {
                            builder2.setVideoRes(i7, i8);
                            r1 = builder2;
                        }
                    }
                    vEEditor3.setCompileListener(null, C1098900ear.LIZIZ.getLooper());
                    synchronized (vEEditor3) {
                        try {
                            try {
                                if (!c1098930eau.LJ) {
                                    final String strStringPlus = Intrinsics.stringPlus(str6, ".tmp");
                                    VEVideoEncodeSettings vEVideoEncodeSettingsBuild = r1.build();
                                    VEEditor vEEditor4 = vEEditor3;
                                    boolean zCompile = vEEditor3.compile(strStringPlus, null, vEVideoEncodeSettingsBuild, new VEListener.VEEditorCompileListener() { // from class: com.bytedance.ies.cutsame.prepare.VEEditorUtils$optimizeVideo$1$1
                                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                        public final void onCompileDone() {
                                            if (c1098930eau.LJ) {
                                                FileUtils fileUtils = FileUtils.LIZ;
                                                File file = new File(strStringPlus);
                                                fileUtils.getClass();
                                                FileUtils.LJIIIZ(file);
                                            } else {
                                                new File(strStringPlus).renameTo(new File(str6));
                                                InterfaceC1098970eay interfaceC1098970eay3 = interfaceC1098970eay2;
                                                if (interfaceC1098970eay3 != null) {
                                                    interfaceC1098970eay3.onSuccess(str5, str6);
                                                }
                                                vEEditor3.setCompileListener(null, null);
                                            }
                                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new VEEditorUtils$optimizeVideo$1$1$onCompileDone$1(vEEditor3, null), 2, null);
                                        }

                                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                        public final void onCompileProgress(float f6) {
                                            InterfaceC1098970eay interfaceC1098970eay3 = interfaceC1098970eay2;
                                            if (interfaceC1098970eay3 != null) {
                                                interfaceC1098970eay3.onProgress(f6);
                                            }
                                        }

                                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                        public final void onCompileError(int i10, int i11, float f6, String str8) {
                                            FileUtils fileUtils = FileUtils.LIZ;
                                            File file = new File(strStringPlus);
                                            fileUtils.getClass();
                                            FileUtils.LJIIIZ(file);
                                            InterfaceC1098970eay interfaceC1098970eay3 = interfaceC1098970eay2;
                                            if (interfaceC1098970eay3 != null) {
                                                String str9 = str5;
                                                String str10 = str6;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(i10);
                                                sb.append('_');
                                                sb.append(i11);
                                                interfaceC1098970eay3.onError(str9, str10, StringBuilderCache.release(sb));
                                            }
                                            vEEditor3.setCompileListener(null, null);
                                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new VEEditorUtils$optimizeVideo$1$1$onCompileError$1(vEEditor3, null), 2, null);
                                        }
                                    });
                                    r1 = vEEditor4;
                                    if (!zCompile) {
                                        if (interfaceC1098970eay2 != null) {
                                            interfaceC1098970eay2.onError(str5, str6, GeckoXAdapter.INVALID_BUCKET_ID);
                                        }
                                        vEEditor3.setCompileListener(null, null);
                                        vEEditor3.destroy();
                                        r1 = vEEditor4;
                                    }
                                } else {
                                    VEEditor vEEditor5 = vEEditor3;
                                    vEEditor3.destroy();
                                    r1 = vEEditor5;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r1 = vEEditor3;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
