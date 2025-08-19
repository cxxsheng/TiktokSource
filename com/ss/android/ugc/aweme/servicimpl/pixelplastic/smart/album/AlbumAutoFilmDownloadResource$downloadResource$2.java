package com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album;

import X.C0U83;
import X.C1875930yo8;
import X.C1875980yoD;
import X.C1876030yoI;
import X.C432460Gqn;
import X.InterfaceC1876150yoU;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.property.OneClickFilmFilterAigc;
import com.ss.android.ugc.aweme.property.WeakNetworkAlbumAutoFilmConfig;
import com.ss.android.ugc.aweme.property.WeakNetworkAlbumAutoFilmConfigModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album.AlbumAutoFilmDownloadResource$downloadResource$2", f = "AlbumAutoFilmDownloadResource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class AlbumAutoFilmDownloadResource$downloadResource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AlbumAutoFilmPerformanceMob $albumAutoFilmPerformanceMob;
    public final /* synthetic */ Function2<C1875980yoD, C1875930yo8, Unit> $callback;
    public final /* synthetic */ C1875930yo8 $data;
    public final /* synthetic */ long $startTime;
    public int label;
    public final /* synthetic */ AlbumAutoFilmDownloadResource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AlbumAutoFilmDownloadResource$downloadResource$2(AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob, AlbumAutoFilmDownloadResource albumAutoFilmDownloadResource, C1875930yo8 c1875930yo8, Function2<? super C1875980yoD, ? super C1875930yo8, Unit> function2, long j, Continuation<? super AlbumAutoFilmDownloadResource$downloadResource$2> continuation) {
        super(2, continuation);
        this.$albumAutoFilmPerformanceMob = albumAutoFilmPerformanceMob;
        this.this$0 = albumAutoFilmDownloadResource;
        this.$data = c1875930yo8;
        this.$callback = function2;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumAutoFilmDownloadResource$downloadResource$2(this.$albumAutoFilmPerformanceMob, this.this$0, this.$data, this.$callback, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        int i;
        C1876030yoI c1876030yoI;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$albumAutoFilmPerformanceMob.setNetworkType(TTNetInit.getEffectiveConnectionType());
            this.$albumAutoFilmPerformanceMob.setNetworkSpeed(TTNetInit.getNetworkQuality().LIZJ);
            if (this.this$0.LIZ.isGenericTemplateReady(new GenericTemplate(this.$data.LIZLLL.get(0)))) {
                this.$callback.invoke(new C1875980yoD(1, 0, System.currentTimeMillis() - this.$startTime, 28), this.$data);
            } else {
                AlbumAutoFilmDownloadResource albumAutoFilmDownloadResource = this.this$0;
                C1875930yo8 c1875930yo8 = this.$data;
                AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob = this.$albumAutoFilmPerformanceMob;
                albumAutoFilmDownloadResource.getClass();
                WeakNetworkAlbumAutoFilmConfigModel weakNetworkAlbumAutoFilmConfigModel = (WeakNetworkAlbumAutoFilmConfigModel) WeakNetworkAlbumAutoFilmConfig.LIZIZ.getValue();
                if (!weakNetworkAlbumAutoFilmConfigModel.getEnable()) {
                    c1876030yoI = new C1876030yoI(c1875930yo8, false);
                } else {
                    CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) CollectionsKt___CollectionsKt.firstOrNull((List) c1875930yo8.LIZLLL);
                    int i2 = 1;
                    if (cKGenericTemplateModel != null && C432460Gqn.LIZ(cKGenericTemplateModel)) {
                        c1876030yoI = new C1876030yoI(c1875930yo8, false);
                    } else {
                        System.currentTimeMillis();
                        if (albumAutoFilmPerformanceMob.getNetworkSpeed() >= weakNetworkAlbumAutoFilmConfigModel.getWeakSpeedConfig() && albumAutoFilmPerformanceMob.getNetworkType() >= weakNetworkAlbumAutoFilmConfigModel.getWeakTypeConfig()) {
                            c1876030yoI = new C1876030yoI(c1875930yo8, false);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(c1875930yo8.LIZLLL);
                            if (!albumAutoFilmDownloadResource.LIZ.isGenericTemplateReady(new GenericTemplate(c1875930yo8.LIZLLL.get(0)))) {
                                if (((Boolean) OneClickFilmFilterAigc.LIZ.getValue()).booleanValue()) {
                                    z = false;
                                    int i3 = 0;
                                    i = -1;
                                    int i4 = -1;
                                    for (Object obj2 : c1875930yo8.LIZLLL) {
                                        int i5 = i3 + 1;
                                        if (i3 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        CKGenericTemplateModel cKGenericTemplateModel2 = (CKGenericTemplateModel) obj2;
                                        if (i3 < weakNetworkAlbumAutoFilmConfigModel.getAdjustOrderRange()) {
                                            GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel2);
                                            if (albumAutoFilmDownloadResource.LIZ.isGenericTemplateReady(genericTemplate)) {
                                                if (C0U83.LIZLLL(genericTemplate)) {
                                                    i2 = 1;
                                                } else {
                                                    arrayList.remove(i3);
                                                    arrayList.add(0, cKGenericTemplateModel2);
                                                    i2 = 1;
                                                    albumAutoFilmPerformanceMob.setForceUseCache(1);
                                                    albumAutoFilmPerformanceMob.setForceUseNoPreprocess(1);
                                                    z = true;
                                                    i4 = i3;
                                                }
                                            } else {
                                                i2 = 1;
                                                i3 = i;
                                            }
                                            i = i3;
                                        }
                                        i3 = i5;
                                    }
                                    if (!z && i != -1) {
                                        arrayList.add(0, arrayList.remove(i));
                                        albumAutoFilmPerformanceMob.setForceUseCache(i2);
                                        z = true;
                                    } else {
                                        i = i4;
                                    }
                                } else {
                                    int i6 = 0;
                                    i = -1;
                                    z = false;
                                    for (Object obj3 : c1875930yo8.LIZLLL) {
                                        int i7 = i6 + 1;
                                        if (i6 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        CKGenericTemplateModel cKGenericTemplateModel3 = (CKGenericTemplateModel) obj3;
                                        if (i6 < weakNetworkAlbumAutoFilmConfigModel.getAdjustOrderRange() && albumAutoFilmDownloadResource.LIZ.isGenericTemplateReady(new GenericTemplate(cKGenericTemplateModel3))) {
                                            arrayList.remove(i6);
                                            arrayList.add(0, cKGenericTemplateModel3);
                                            albumAutoFilmPerformanceMob.setForceUseCache(1);
                                            i = i6;
                                            z = true;
                                        }
                                        i6 = i7;
                                    }
                                }
                            } else {
                                z = false;
                                i = 0;
                            }
                            albumAutoFilmPerformanceMob.setWeakNetworkAdjustUseIndex(i);
                            if (z) {
                                c1876030yoI = new C1876030yoI(new C1875930yo8(c1875930yo8.LIZ, c1875930yo8.LIZIZ, c1875930yo8.LIZJ, arrayList, c1875930yo8.LJ), z);
                            } else {
                                c1876030yoI = new C1876030yoI(c1875930yo8, z);
                            }
                        }
                    }
                }
                C1875930yo8 c1875930yo82 = c1876030yoI.LIZ;
                if (c1876030yoI.LIZIZ) {
                    this.$callback.invoke(new C1875980yoD(1, 0, System.currentTimeMillis() - this.$startTime, 28), c1875930yo82);
                    return Unit.INSTANCE;
                }
                InterfaceC1876150yoU interfaceC1876150yoU = this.this$0.LIZ;
                GenericTemplate genericTemplate2 = new GenericTemplate(this.$data.LIZLLL.get(0));
                ResourcePriorityStrategy resourcePriorityStrategy = ResourcePriorityStrategy.InsertFrontAndPauseRunning;
                final Function2<C1875980yoD, C1875930yo8, Unit> function2 = this.$callback;
                final long j = this.$startTime;
                final C1875930yo8 c1875930yo83 = this.$data;
                interfaceC1876150yoU.LJIIIIZZ(genericTemplate2, resourcePriorityStrategy, new NPGenericTemplatePresetProcessCallback() { // from class: X.0yoG
                    @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                    public final void onProgress(float f) {
                        super.onProgress(f);
                        function2.invoke(new C1875980yoD(2, (int) (f * 100), System.currentTimeMillis() - j, 24), c1875930yo83);
                    }

                    @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                    public final void onSuccess(NPPreset nPPreset) {
                        super.onSuccess(nPPreset);
                        function2.invoke(new C1875980yoD(0, 100, System.currentTimeMillis() - j, 24), c1875930yo83);
                    }

                    @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                    public final void onFailure(NPError nPError) {
                        int code;
                        String msg;
                        super.onFailure(nPError);
                        Function2<C1875980yoD, C1875930yo8, Unit> function22 = function2;
                        long jCurrentTimeMillis = System.currentTimeMillis() - j;
                        if (nPError != null) {
                            code = nPError.getCode();
                        } else {
                            code = -8888888;
                        }
                        if (nPError == null || (msg = nPError.getMsg()) == null) {
                            msg = "error default";
                        }
                        function22.invoke(new C1875980yoD(jCurrentTimeMillis, 3, -1, code, msg), c1875930yo83);
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
