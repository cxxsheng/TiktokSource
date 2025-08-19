package com.ss.android.ugc.aweme.livephoto;

import X.C0TXW;
import X.C1898770zOy;
import X.C1G59;
import X.C20726415wp;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import java.io.File;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS163S0101000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes11.dex */
public final class SingleLiveToMp4Convertor {
    public final Activity LIZ;
    public final LifecycleOwner LIZIZ;
    public final List<String> LIZJ;
    public final Music LIZLLL;
    public final boolean LJ;
    public final Function1<File, Unit> LJFF;
    public final String LJI;
    public final Lazy LJII;
    public final String LJIIIIZZ;

    public final void LJFF() {
        Function1<File, Unit> function1 = this.LJFF;
        if (function1 != null) {
            function1.invoke(C1898770zOy.LIZ("", true));
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS163S0101000_18(this, R.string.__res_0x7f1186e2, 0));
    }

    public final void LIZIZ() {
        C20726415wp c20726415wp = C20726415wp.LIZIZ;
        C1G59.LJIILJJIL(c20726415wp, "SingleLiveToMp4Convertor", "SingleLiveToMp4Convertor  >>> begin to save local");
        Music music = this.LIZLLL;
        if (music != null && (music.isPreventDownload() || this.LIZLLL.getMusicStatus() == 0)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("music not available! isPreventDownload:");
            sb.append(this.LIZLLL.isPreventDownload());
            sb.append(" musicStatus:");
            sb.append(this.LIZLLL.getMusicStatus());
            C1G59.LJIILJJIL(c20726415wp, "SingleLiveToMp4Convertor", StringBuilderCache.release(sb));
            Function1<File, Unit> function1 = this.LJFF;
            if (function1 != null) {
                function1.invoke(null);
                return;
            }
            return;
        }
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ() && !CreativePermissionManager.LJFF(9, this.LIZ)) {
            Activity activity = this.LIZ;
            if (activity instanceof FragmentActivity) {
                CreativePermissionManager.LJJI((FragmentActivity) activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 9, new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor$convertToMp4$1
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        if (!z) {
                            SingleLiveToMp4Convertor singleLiveToMp4Convertor = this.a;
                            singleLiveToMp4Convertor.getClass();
                            MapModeKtxKt.runOnUiThread(singleLiveToMp4Convertor, 0L, new ALambdaS163S0101000_18(singleLiveToMp4Convertor, R.string.__res_0x7f1186e2, 0));
                            C1G59.LJIILJJIL(C20726415wp.LIZIZ, "SingleLiveToMp4Convertor", "deny permission!");
                            Function1<File, Unit> function12 = this.a.LJFF;
                            if (function12 != null) {
                                function12.invoke(null);
                                return;
                            }
                            return;
                        }
                        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(this.a.LIZIZ.getLifecycle()), (CoroutineContext) this.a.LJII.getValue(), null, new SingleLiveToMp4Convertor$convertToMp4$1$onResult$1(this.a, null), 2, null);
                    }
                });
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(this.LIZIZ.getLifecycle()), (CoroutineContext) this.LJII.getValue(), null, new SingleLiveToMp4Convertor$convertToMp4$2(this, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            r15 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor$onPermissionAllowed$1
            if (r0 == 0) goto L9c
            r5 = r3
            com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor$onPermissionAllowed$1 r5 = (com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor$onPermissionAllowed$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9c
            int r2 = r2 - r1
            r5.label = r2
        L14:
            java.lang.Object r9 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r3 = 2
            r0 = 1
            if (r1 == 0) goto L2a
            if (r1 == r0) goto L3a
            if (r1 != r3) goto La3
            kotlin.ResultKt.throwOnFailure(r9)
        L27:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r9)
            r5.L$0 = r15
            r5.label = r0
            java.lang.Object r9 = r15.LJ(r5)
            if (r9 != r4) goto L38
            return r4
        L38:
            r2 = r15
            goto L41
        L3a:
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor r2 = (com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor) r2
            kotlin.ResultKt.throwOnFailure(r9)
        L41:
            java.util.List r9 = (java.util.List) r9
            boolean r0 = r9.isEmpty()
            r10 = 0
            if (r0 == 0) goto L5d
            X.15wp r3 = X.C20726415wp.LIZIZ
            java.lang.String r1 = "SingleLiveToMp4Convertor"
            java.lang.String r0 = "[parseResource] return empty!"
            X.C1G59.LJIILJJIL(r3, r1, r0)
            kotlin.jvm.functions.Function1<java.io.File, kotlin.Unit> r0 = r2.LJFF
            if (r0 == 0) goto L5a
            r0.invoke(r10)
        L5a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5d:
            com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder r8 = new com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder
            android.app.Activity r7 = r2.LIZ
            androidx.lifecycle.LifecycleOwner r6 = r2.LIZIZ
            long r0 = java.lang.System.currentTimeMillis()
            r8.<init>(r0, r7, r6)
            android.content.Intent r12 = new android.content.Intent
            r12.<init>()
            java.lang.String r1 = "live_composer_version"
            r0 = 0
            r12.putExtra(r1, r0)
            r11 = 0
            r13 = r10
            r14 = r10
            r8.LJFF(r9, r10, r11, r12, r13, r14)
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r6 = r8.LIZIZ
            java.lang.String r0 = r2.LJI
            if (r0 == 0) goto L91
            int r0 = r0.length()
            if (r0 == 0) goto L91
            kotlin.jvm.internal.ALambdaS489S0200000_16 r1 = new kotlin.jvm.internal.ALambdaS489S0200000_16
            r0 = 89
            r1.<init>(r2, r6, r0)
            r6.audio(r1)
        L91:
            r5.L$0 = r10
            r5.label = r3
            java.lang.Object r0 = r2.LIZ(r6, r5)
            if (r0 != r4) goto L27
            return r4
        L9c:
            com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor$onPermissionAllowed$1 r5 = new com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor$onPermissionAllowed$1
            r5.<init>(r15, r3)
            goto L14
        La3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(kotlin.coroutines.Continuation<? super java.util.List<? extends X.C1879630yu6>> r16) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor.LJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor.LIZ(com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZJ(AtomicBoolean atomicBoolean, InfiniMultiNLEHelper infiniMultiNLEHelper, InterfaceC756950Tfu interfaceC756950Tfu, C0TXW c0txw) {
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        if (infiniMultiNLEHelper != null) {
            infiniMultiNLEHelper.LJI.destroy();
        }
        interfaceC756950Tfu.LJIJ();
        if (c0txw != null) {
            c0txw.destroy();
        }
    }

    public SingleLiveToMp4Convertor(Activity activity, LifecycleOwner lifecycleOwner, List resPath, Music music, boolean z, String str, Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = resPath;
        this.LIZLLL = music;
        this.LJ = z;
        this.LJFF = function1;
        this.LJI = str;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 29));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LJIIIIZZ = string;
    }
}
