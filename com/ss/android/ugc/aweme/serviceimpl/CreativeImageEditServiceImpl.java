package com.ss.android.ugc.aweme.serviceimpl;

import X.C0S51;
import X.C0SD3;
import X.C0SD9;
import X.C0SDB;
import X.C0SDN;
import X.C0SDR;
import X.C0SDS;
import X.C0SDU;
import X.C0SDW;
import X.C0SZV;
import X.C0SZY;
import X.C1776250wDM;
import X.C1777600wFX;
import X.C2268221DjV;
import X.C502030Jfi;
import X.C719980S5x;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.config.ImagePixelExp;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.ImagePixelMaxSize32Bit;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.ImageEditingActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.SimpleImageEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.task.SyntheticImageTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes10.dex */
public final class CreativeImageEditServiceImpl implements C0SDN {
    @Override // X.C0SDN
    public final Class<? extends FragmentActivity> getImageEditActivityClass() {
        return ImageEditingActivity.class;
    }

    @Override // X.C0SDN
    public final String LIZJ() {
        return (String) ImagePixelExp.LIZ.getValue();
    }

    @Override // X.C0SDN
    public final void LIZLLL() {
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        Iterator<Map.Entry<String, C0SDB>> it = VEImageBufferManager.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            FileUtils.LJIJI(it.next().getValue().LIZ);
        }
        VEImageBufferManager.LIZIZ.clear();
    }

    @Override // X.C0SDN
    public final void LJIIJJI(String str) {
        C0SD3.LIZ.LIZJ(str);
    }

    @Override // X.C0SDN
    public final boolean LJIILIIL(String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        return VEImageBufferManager.LIZIZ.containsKey(imagePath);
    }

    @Override // X.C0SDN
    public final C0SDB LJIILJJIL(String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        return VEImageBufferManager.LIZJ(imagePath);
    }

    @Override // X.C0SDN
    public final void LJIILL(String str) {
        if (str != null) {
            VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
            VEImageBufferManager.LJIIIIZZ(str);
        }
        VEImageBufferManager vEImageBufferManager2 = VEImageBufferManager.LIZ;
        VEImageBufferManager.LIZ();
    }

    @Override // X.C0SDN
    public final void LJIJI(C0SD9 iImageEditor) {
        Intrinsics.checkNotNullParameter(iImageEditor, "iImageEditor");
        synchronized (C0SD3.LIZ) {
            iImageEditor.LJJJJL();
            iImageEditor.LJJJ();
            C0SD3.LIZIZ.offer(iImageEditor);
        }
    }

    @Override // X.C0SDN
    public final void LJII(VideoPublishEditModel model, List<Triple<String, String, String>> list) {
        Intrinsics.checkNotNullParameter(model, "model");
        C0SZV.LIZIZ(model, list);
    }

    @Override // X.C0SDN
    public final boolean LJIIIIZZ(ImageEditBean current, ImageEditBean originImageBean) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(originImageBean, "originImageBean");
        return C0S51.LIZIZ(current, originImageBean);
    }

    @Override // X.C0SDN
    public final List<InteractStickerStruct> LJIJ(MainBusinessContext mainBusinessContext, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return C719980S5x.LIZ(mainBusinessContext, model);
    }

    @Override // X.C0SDN
    public final void LJIJJLI(String creationId, List<String> pathList) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        C0SDU.LIZJ(creationId, pathList);
    }

    @Override // X.C0SDN
    public final void LJFF(String str, List<String> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        C2268221DjV.LIZ().LJLJL().LIZIZ(str, items);
    }

    @Override // X.C0SDN
    public final C0SD9 LJIIIZ(String str, boolean z) {
        C0SD9 c0sd9Poll;
        synchronized (C0SD3.LIZ) {
            c0sd9Poll = C0SD3.LIZIZ.poll();
            if (c0sd9Poll == null) {
                c0sd9Poll = C0SD3.LIZIZ(str, z);
            }
        }
        return c0sd9Poll;
    }

    @Override // X.C0SDN
    public final void LJIILLIIL(FragmentActivity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        int i = ImageEditingActivity.u;
        C0SDW.LIZIZ();
        intent.setClass(activity, ImageEditingActivity.class);
        LargeTransaction.LIZ.getClass();
        LargeTransaction.LJIIIIZZ(activity, intent, false);
    }

    @Override // X.C0SDN
    public final void LJIJJ(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        int i = ImageEditingActivity.u;
        C0SDW.LIZIZ();
        intent.setClass(activity, ImageEditingActivity.class);
        int intExtra = intent.getIntExtra("extra_request_code", 1002);
        LargeTransaction.LIZ.getClass();
        LargeTransaction.LJIIJ(intExtra, activity, intent, false);
    }

    @Override // X.C0SDN
    public final void LJIIZILJ(String str, List<String> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        synchronized (VEImageBufferManager.LIZ) {
            C0SD9 editor = C0SD3.LIZ();
            int i = 0;
            for (String str2 : items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                VEImageBufferManager.LIZLLL(editor, str, string, str2, false);
                i = i2;
            }
            Intrinsics.checkNotNullParameter(editor, "editor");
            ((C1777600wFX) editor).destory();
        }
    }

    @Override // X.C0SDN
    public final void LJI(String str, String uuid, String bitmapPath) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(bitmapPath, "bitmapPath");
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        VEImageBufferManager.LIZLLL(C0SD3.LIZ(), str, uuid, bitmapPath, true);
    }

    @Override // X.C0SDN
    public final void LJ(Activity activity, VideoPublishEditModel model, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intent intent = new Intent();
        intent.addFlags(603979776);
        intent.putExtra("args", (Serializable) model);
        intent.putExtra("enter_from", enterFrom);
        intent.setClass(activity, SimpleImageEditActivity.class);
        LargeTransaction.LIZ.getClass();
        LargeTransaction.LJIIJ(5, activity, intent, false);
    }

    @Override // X.C0SDN
    public final void LIZ(int i, String str, String bitmapPath) {
        int[] iArrLIZ;
        boolean z;
        File parentFile;
        Intrinsics.checkNotNullParameter(bitmapPath, "bitmapPath");
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAdjust: initGenerateSingleImageBufferTask start ThreadName:");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append(" creationId:");
        sb.append(str);
        sb.append(", index:");
        sb.append(i);
        sb.append(", bitmapPath:");
        sb.append(bitmapPath);
        ToolsLogUtil.i(c1776250wDM, StringBuilderCache.release(sb));
        System.currentTimeMillis();
        C0SDR c0sdr = C0SDR.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C0SDR.LIZ(str));
        sb2.append('/');
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("yyyyMMdd_HHmmss_");
        sb3.append(i);
        String str2 = new SimpleDateFormat(StringBuilderCache.release(sb3)).format(Long.valueOf(jCurrentTimeMillis));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("IMG_");
        sb4.append(str2);
        sb4.append(".buff");
        sb2.append(StringBuilderCache.release(sb4));
        String strRelease = StringBuilderCache.release(sb2);
        File file = new File(strRelease);
        File parentFile2 = file.getParentFile();
        if (parentFile2 != null && !parentFile2.exists() && (parentFile = file.getParentFile()) != null) {
            parentFile.mkdirs();
        }
        if (((Boolean) ImagePixelMaxSize32Bit.LIZIZ.getValue()).booleanValue()) {
            iArrLIZ = VEImageBufferManager.LIZIZ(bitmapPath, strRelease);
        } else {
            iArrLIZ = C0SDS.LIZ(bitmapPath, strRelease, 1920, 1920, false, 48);
        }
        if (iArrLIZ != null && iArrLIZ.length == 2) {
            for (int i2 : iArrLIZ) {
                if (i2 <= 0) {
                    z = false;
                    C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("ImageAdjust: initGenerateSingleImageBufferTask failed");
                    sb5.append(i);
                    ToolsLogUtil.i(c1776250wDM2, StringBuilderCache.release(sb5));
                    break;
                }
            }
            z = true;
            Intrinsics.checkNotNull(iArrLIZ);
            VEImageBufferManager.LIZIZ.put(bitmapPath, new C0SDB(strRelease, iArrLIZ[0], iArrLIZ[1]));
            C1776250wDM c1776250wDM3 = C1776250wDM.LIZIZ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("ImageAdjust: initGenerateSingleImageBufferTask currentThread:");
            sb6.append(ThreadMethodProxy.currentThread().getName());
            sb6.append(" success");
            sb6.append(i);
            ToolsLogUtil.i(c1776250wDM3, StringBuilderCache.release(sb6));
        } else {
            z = false;
            C1776250wDM c1776250wDM22 = C1776250wDM.LIZIZ;
            StringBuilder sb52 = StringBuilderCache.get();
            sb52.append("ImageAdjust: initGenerateSingleImageBufferTask failed");
            sb52.append(i);
            ToolsLogUtil.i(c1776250wDM22, StringBuilderCache.release(sb52));
            break;
        }
        File file2 = new File(bitmapPath);
        VEImageBufferManager.LJI(0, String.valueOf(com.ss.android.ugc.aweme.utils.FileUtils.LJFF(file2)), bitmapPath, z, file2.exists());
    }

    @Override // X.C0SDN
    public final void LJIIJ(Context context, AwemeDraft draft, BaseShortVideoContext model, int i) {
        VideoComposer videoComposer;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof VideoPublishEditModel) {
            Serializable serializable = draft.LJIIJ;
            if (serializable instanceof VideoComposer) {
                videoComposer = (VideoComposer) serializable;
            } else {
                videoComposer = null;
            }
            C0SDW.LIZIZ();
            if (videoComposer == null) {
                Intent intentLIZIZ = C2268221DjV.LIZ().LJJIIJZLJL().LIZIZ(context, model, i, null);
                DraftMonitorLog.LJ(intentLIZIZ);
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJIIIIZZ(context, intentLIZIZ, false);
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CreativeImageEditServiceImpl$gotoImageEditActivity$2(context, model, i, videoComposer, null), 3, null);
        }
    }

    @Override // X.C0SDN
    public final void LIZIZ(List<String> srcSelectMediaList, String creationId, ArrayList<Triple<String, String, String>> pathList, List<? extends MediaModel> list, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(srcSelectMediaList, "srcSelectMediaList");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(model, "model");
        C0SZV.LIZ(srcSelectMediaList, creationId, pathList, list, model);
    }

    @Override // X.C0SDN
    public final SyntheticImageTask LJIIL(String creationId, C0SZY dispatcher, C502030Jfi callbackUnion, VideoPublishEditModel model, ImageEditBean imageEditBean, int i, TransmitHandler transmitHandler, Object lock, List syntheticImageList, List semaList, int i2, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(callbackUnion, "callbackUnion");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(syntheticImageList, "syntheticImageList");
        Intrinsics.checkNotNullParameter(semaList, "semaList");
        return new SyntheticImageTask(creationId, dispatcher, callbackUnion, model, imageEditBean, i, transmitHandler, lock, syntheticImageList, semaList, i2, z2, z3);
    }
}
