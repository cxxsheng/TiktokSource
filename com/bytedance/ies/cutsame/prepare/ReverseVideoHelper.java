package com.bytedance.ies.cutsame.prepare;

import X.C1097210eY8;
import X.C1097480eYZ;
import X.C1098900ear;
import X.C1098990eb0;
import X.C757760ThD;
import X.InterfaceC1755670vgA;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.ies.cutsame.util.MediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEFileUtils;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class ReverseVideoHelper implements CoroutineScope {
    public final CoroutineDispatcher a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
    public List<C757760ThD> b;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    public ReverseVideoHelper() {
        new ArrayList();
    }

    public final void LIZ(final Context context, final List<C757760ThD> list, final int i, final Function1<? super Boolean, Unit> function1, final Function1<? super Float, Unit> onProgress, final Function0<Unit> function0) throws JSONException {
        C1097210eY8 c1097210eY8LIZ;
        final C757760ThD c757760ThD = list.get(i);
        MediaUtil mediaUtil = MediaUtil.LIZ;
        int i2 = mediaUtil.LIZ(context, c757760ThD.LIZ).LJ;
        String workSpacePath = C1097480eYZ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(workSpacePath);
        sb.append("/reverse_");
        sb.append((Object) MD5Utils.getMD5String(c757760ThD.LIZ));
        sb.append(".mp4");
        final String reversePath = StringBuilderCache.release(sb);
        if (C1098990eb0.LIZ.LIZJ(reversePath)) {
            Intrinsics.checkNotNullParameter(reversePath, "newPath");
            c757760ThD.LIZLLL = true;
            c757760ThD.LIZ = reversePath;
            function0.invoke();
            int i3 = i + 1;
            if (i3 < list.size()) {
                LIZ(context, list, i3, function1, onProgress, function0);
                return;
            } else {
                function1.invoke(Boolean.TRUE);
                return;
            }
        }
        VEEditor vEEditor = C1098900ear.LIZ;
        String path = c757760ThD.LIZ;
        final Function1<Integer, Unit> function12 = new Function1<Integer, Unit>() { // from class: com.bytedance.ies.cutsame.prepare.ReverseVideoHelper$reverseVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                if (num.intValue() == 0) {
                    C757760ThD c757760ThD2 = c757760ThD;
                    String newPath = reversePath;
                    c757760ThD2.getClass();
                    Intrinsics.checkNotNullParameter(newPath, "newPath");
                    c757760ThD2.LIZLLL = true;
                    c757760ThD2.LIZ = newPath;
                    C1098990eb0.LIZ.LIZ(reversePath);
                    function0.invoke();
                    int i4 = i + 1;
                    if (i4 < list.size()) {
                        this.LIZ(context, list, i4, function1, onProgress, function0);
                    } else {
                        function1.invoke(Boolean.TRUE);
                    }
                } else {
                    function1.invoke(Boolean.FALSE);
                }
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reversePath, "reversePath");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(workSpacePath, "workSpacePath");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        FileUtils.LIZ.getClass();
        if (!FileUtils.LJFF(context, path)) {
            function12.invoke(-1);
            return;
        }
        String strStringPlus = Intrinsics.stringPlus(workSpacePath, "/audio/");
        FileUtils.LJII(strStringPlus, true);
        final String fileBestStreamAudio = VEUtils.getFileBestStreamAudio(path, Intrinsics.stringPlus(strStringPlus, "audio"));
        C1097210eY8 c1097210eY8LIZ2 = mediaUtil.LIZ(context, path);
        Intrinsics.checkNotNullParameter(c1097210eY8LIZ2, "<this>");
        int i4 = c1097210eY8LIZ2.LIZLLL;
        if (i4 != 90 && i4 != 270) {
            c1097210eY8LIZ = C1097210eY8.LIZ(c1097210eY8LIZ2, c1097210eY8LIZ2.LIZIZ, c1097210eY8LIZ2.LIZJ);
        } else {
            c1097210eY8LIZ = C1097210eY8.LIZ(c1097210eY8LIZ2, c1097210eY8LIZ2.LIZJ, c1097210eY8LIZ2.LIZIZ);
        }
        final VEEditorResManager vEEditorResManager = new VEEditorResManager(workSpacePath);
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        builder.setVideoRes(c1097210eY8LIZ.LIZIZ, c1097210eY8LIZ.LIZJ);
        builder.setFps(30);
        builder.setSupportHwEnc(false);
        builder.setSWCRF(13);
        builder.setGopSize(1);
        builder.setWatermarkParam(null);
        builder.setEncodeProfile(VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE);
        builder.setEncodePreset(VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST);
        builder.setEnableRemuxVideo(false, false);
        VEEditor vEEditorGenReverseVideo2 = VEEditor.genReverseVideo2(vEEditorResManager, new VETimelineParams(new String[]{path}), builder.build(), 0, i2, new InterfaceC1755670vgA() { // from class: X.0Sdg
            @Override // X.InterfaceC1755670vgA
            public final void LIZ(double d) {
                onProgress.invoke(Float.valueOf((float) d));
            }

            @Override // X.InterfaceC1755670vgA
            public final void LIZIZ(int i5) throws JSONException, IOException {
                if (i5 == 0) {
                    if (fileBestStreamAudio != null) {
                        String strStringPlus2 = Intrinsics.stringPlus(new File(vEEditorResManager.mReverseAudioPaths[0]).getParent(), "/audio_reverse.mp4");
                        VEUtils.reverseAudio(fileBestStreamAudio, strStringPlus2);
                        VEUtils.mux(vEEditorResManager.mReverseVideoPath[0], strStringPlus2, reversePath);
                    } else {
                        new File(reversePath).createNewFile();
                        new File(vEEditorResManager.mReverseVideoPath[0]).renameTo(new File(reversePath));
                    }
                } else {
                    VEFileUtils.deleteFile(reversePath);
                }
                function12.invoke(Integer.valueOf(i5));
            }
        });
        C1098900ear.LIZ = vEEditorGenReverseVideo2;
        if (vEEditorGenReverseVideo2 != null) {
            return;
        }
        function12.invoke(-1);
    }
}
