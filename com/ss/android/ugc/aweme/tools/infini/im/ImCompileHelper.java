package com.ss.android.ugc.aweme.tools.infini.im;

import X.C453100Hiz;
import X.C679720Qed;
import X.InterfaceC679710Qec;
import X.InterfaceC741680SwN;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS59S0200100_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImCompileHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(boolean z, boolean z2, long j, String str, String str2, Function1 function1, InfiniPackData infiniPackData, CreationData creationData, InterfaceC741680SwN interfaceC741680SwN) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/edit, onCompileResult hasEdited=");
        sb.append(z);
        sb.append(", isAigc=");
        sb.append(z2);
        IMLog.i(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doCompile imagePath ");
        sb2.append(str);
        sb2.append(", videoPath = ");
        sb2.append(str2);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(str2) && FileUtils.LIZ(str2)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mango/edit, onCompileResult valid for imagePath ");
            sb3.append(str);
            sb3.append(", videoPath = ");
            sb3.append(str2);
            IMLog.i(StringBuilderCache.release(sb3));
            ImEditOutData imEditOutData = new ImEditOutData();
            imEditOutData.setLocalPath(str2);
            imEditOutData.setLivePhotoImagePath(str);
            imEditOutData.setEdit(z);
            imEditOutData.setAigc(z2);
            ImEditPageSendHelper.LIZ(z, infiniPackData, creationData, imEditOutData, interfaceC741680SwN, new ALambdaS59S0200100_16(imEditOutData, (ImEditOutData) j, (long) function1, (Function1<? super ImEditOutData, ? extends Object>) 1));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("doCompile error finalPath ");
        sb4.append(str2);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb4));
        function1.invoke(null);
    }

    public static void LIZ(final Context context, ObjectContainer diContainer, InterfaceC679710Qec flowControlApi, final InfiniPackData infiniPackData, Serializable serializable, final CreationData creationData, final String callbackTag, final InterfaceC741680SwN infiniPack, final boolean z, final Function1 resultData) {
        String originResourcePath;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        Intrinsics.checkNotNullParameter(infiniPackData, "infiniPackData");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(callbackTag, "callbackTag");
        Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        final boolean hasEdited = infiniPackData.getEditedData().getHasEdited();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final boolean zLLLLILI = CreationReviewerExtKt.LLLLILI(creationData);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb processFlow isLivePhotoLiveMode ");
        sb.append(zLLLLILI);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ch.kb processFlow hasEdited ");
        sb2.append(hasEdited);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb2));
        if (!hasEdited && !zLLLLILI) {
            IMLog.i("mango/edit, compile path2");
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList());
            if (infiniClipOriginalData != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ch.kb processFlow this.draftDirFilePath ");
                sb3.append(infiniClipOriginalData.getDraftDirFilePath());
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ch.kb processFlow this.originResourcePath ");
                sb4.append(infiniClipOriginalData.getOriginResourcePath());
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb4));
                if (!TextUtils.isEmpty(infiniClipOriginalData.getOriginResourcePath())) {
                    try {
                        if (FileAdapterUtils.LJIJJLI(infiniClipOriginalData.getOriginResourcePath())) {
                            originResourcePath = C453100Hiz.LIZ(context, Uri.parse(infiniClipOriginalData.getOriginResourcePath()));
                        } else {
                            originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.i.imc22", "docom4", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    originResourcePath = null;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("ch.kb processFlow originPath ");
                sb5.append(originResourcePath);
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb5));
                if (TextUtils.isEmpty(originResourcePath)) {
                    originResourcePath = infiniClipOriginalData.getDraftDirFilePath();
                }
                LIZJ(false, z, jCurrentTimeMillis, null, originResourcePath, resultData, infiniPackData, creationData, infiniPack);
                return;
            }
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("mango/edit, compile path1, ");
        sb6.append(hasEdited);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb6));
        new C679720Qed(context, diContainer, flowControlApi).processFlow(serializable, new IFlowResultCallback() { // from class: X.0GlG
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return callbackTag;
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(java.lang.String r15, com.ss.android.ugc.aweme.services.composer.FlowPage r16, java.lang.String r17, boolean r18, int r19, com.ss.android.ugc.aweme.services.composer.IFlowResult r20, java.lang.String r21) {
                /*
                    r14 = this;
                    r2 = r20
                    java.lang.String r0 = "flowPage"
                    r1 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "actionTag"
                    r1 = r17
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "mediaSource"
                    r1 = r21
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    boolean r0 = r2 instanceof com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult
                    r8 = 0
                    if (r0 == 0) goto L7c
                    com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult r2 = (com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult) r2
                    if (r2 == 0) goto L7c
                    android.content.Context r0 = r2
                    kotlin.Pair r2 = com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResultKt.getCompileMediaPath(r2, r0)
                L26:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "ch.kb doCompile picPath "
                    r1.append(r0)
                    if (r2 == 0) goto L7a
                    java.lang.Object r0 = r2.getFirst()
                    java.lang.String r0 = (java.lang.String) r0
                L37:
                    r1.append(r0)
                    java.lang.String r0 = " videoPath "
                    r1.append(r0)
                    if (r2 == 0) goto L78
                    java.lang.Object r0 = r2.getSecond()
                    java.lang.String r0 = (java.lang.String) r0
                L47:
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 4
                    com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZIZ(r0, r8, r1)
                    boolean r0 = r3
                    if (r0 == 0) goto L7e
                    boolean r3 = r4
                    boolean r4 = r5
                    long r5 = r6
                    if (r2 == 0) goto L76
                    java.lang.Object r7 = r2.getFirst()
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.Object r8 = r2.getSecond()
                    java.lang.String r8 = (java.lang.String) r8
                L6a:
                    kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.im.camera.ImEditOutData, java.lang.Object> r9 = r8
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r10 = r9
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r11 = r10
                    X.0SwN r12 = r11
                    com.ss.android.ugc.aweme.tools.infini.im.ImCompileHelper.LIZJ(r3, r4, r5, r7, r8, r9, r10, r11, r12)
                    return
                L76:
                    r7 = r8
                    goto L6a
                L78:
                    r0 = r8
                    goto L47
                L7a:
                    r0 = r8
                    goto L37
                L7c:
                    r2 = r8
                    goto L26
                L7e:
                    if (r2 == 0) goto Lbb
                    java.lang.Object r0 = r2.getFirst()
                    java.lang.String r0 = (java.lang.String) r0
                    if (r0 == 0) goto La6
                    int r0 = r0.length()
                    if (r0 <= 0) goto La6
                    java.lang.Object r9 = r2.getFirst()
                    java.lang.String r9 = (java.lang.String) r9
                L94:
                    boolean r4 = r4
                    boolean r5 = r5
                    long r6 = r6
                    kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.im.camera.ImEditOutData, java.lang.Object> r10 = r8
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r11 = r9
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r12 = r10
                    X.0SwN r13 = r11
                    com.ss.android.ugc.aweme.tools.infini.im.ImCompileHelper.LIZJ(r4, r5, r6, r8, r9, r10, r11, r12, r13)
                    return
                La6:
                    java.lang.Object r0 = r2.getSecond()
                    java.lang.String r0 = (java.lang.String) r0
                    if (r0 == 0) goto Lbb
                    int r0 = r0.length()
                    if (r0 <= 0) goto Lbb
                    java.lang.Object r9 = r2.getSecond()
                    java.lang.String r9 = (java.lang.String) r9
                    goto L94
                Lbb:
                    java.lang.String r9 = ""
                    goto L94
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C429030GlG.onResult(java.lang.String, com.ss.android.ugc.aweme.services.composer.FlowPage, java.lang.String, boolean, int, com.ss.android.ugc.aweme.services.composer.IFlowResult, java.lang.String):void");
            }
        });
    }
}
