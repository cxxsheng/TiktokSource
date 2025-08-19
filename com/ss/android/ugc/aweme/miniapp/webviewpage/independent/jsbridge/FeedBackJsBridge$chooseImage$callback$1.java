package com.ss.android.ugc.aweme.miniapp.webviewpage.independent.jsbridge;

import android.app.Activity;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpMediaEntity;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.webviewpage.independent.file.PathHelper;
import com.tt.miniapp.base.path.DirType;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class FeedBackJsBridge$chooseImage$callback$1 implements ImageService.ResultCallback<List<? extends BdpMediaEntity>> {
    public final /* synthetic */ FeedBackJsBridge LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
    public final void onSucceed(List<? extends BdpMediaEntity> list) throws Throwable {
        String appId;
        String strSubstring;
        List<? extends BdpMediaEntity> result = list;
        Intrinsics.checkNotNullParameter(result, "result");
        BdpLogger.i("FeedBackJsBridge", "onSuccess");
        if (result.isEmpty()) {
            this.LIZ.LIZ(false, "chooseImage:fail cancel", this.LIZIZ, 10502, null);
            return;
        }
        FeedBackJsBridge feedBackJsBridge = this.LIZ;
        int i = this.LIZIZ;
        feedBackJsBridge.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            Activity activity = feedBackJsBridge.LIZ;
            SchemaInfo schemaInfo = feedBackJsBridge.LIZLLL;
            if (schemaInfo == null || (appId = schemaInfo.getAppId()) == null) {
                appId = "";
            }
            PathHelper pathHelper = new PathHelper(activity, appId);
            for (BdpMediaEntity bdpMediaEntity : result) {
                File file = new File(bdpMediaEntity.path);
                if (file.exists()) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("FeedBackJsBridge", "media.path ", bdpMediaEntity.path);
                    }
                    File file2 = new File(pathHelper.LIZ(DirType.DIR_TEMP));
                    if (!file2.exists()) {
                        file2.mkdirs();
                        file2.exists();
                    }
                    String path = bdpMediaEntity.path;
                    Intrinsics.checkNotNullExpressionValue(path, "path");
                    try {
                        if (StringsKt__StringsJVMKt.endsWith$default(path, ".png", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("");
                            sb.append(System.currentTimeMillis());
                            sb.append(".png");
                            File file3 = new File(file2, StringBuilderCache.release(sb));
                            ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.PNG, 75, file3.toString());
                            arrayList.add(file3.toString());
                        } else {
                            String path2 = bdpMediaEntity.path;
                            Intrinsics.checkNotNullExpressionValue(path2, "path");
                            if (StringsKt__StringsJVMKt.endsWith$default(path2, ".jpg", false, 2, null)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("");
                                sb2.append(System.currentTimeMillis());
                                sb2.append(".jpg");
                                File file4 = new File(file2, StringBuilderCache.release(sb2));
                                ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.PNG, 75, file4.toString());
                                arrayList.add(file4.toString());
                            } else {
                                String path3 = bdpMediaEntity.path;
                                Intrinsics.checkNotNullExpressionValue(path3, "path");
                                if (StringsKt__StringsJVMKt.endsWith$default(path3, ".jpeg", false, 2, null)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("");
                                    sb3.append(System.currentTimeMillis());
                                    sb3.append(".jpeg");
                                    File file5 = new File(file2, StringBuilderCache.release(sb3));
                                    ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.PNG, 75, file5.toString());
                                    arrayList.add(file5.toString());
                                } else {
                                    String name = file.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) name, ".", 0, false, 6, (Object) null);
                                    if (iLastIndexOf$default <= 0) {
                                        strSubstring = "";
                                    } else {
                                        String name2 = file.getName();
                                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                        strSubstring = name2.substring(iLastIndexOf$default);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("");
                                    sb4.append(System.currentTimeMillis());
                                    sb4.append(strSubstring);
                                    File file6 = new File(file2, StringBuilderCache.release(sb4));
                                    IOUtils.copyFile(file, file6, false);
                                    arrayList.add(file6.toString());
                                }
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.web5.ind.j.fee14", "hmedliressy", "java/io/IOException", ProfileManager.VERSION);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("msg = ");
                        sb5.append(e.getMessage());
                        sb5.append(", e = ");
                        sb5.append(e);
                        BdpLogger.e("FeedBackJsBridge", StringBuilderCache.release(sb5));
                        return;
                    }
                }
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                jSONArray.put(pathHelper.LIZJ((String) next));
            }
            feedBackJsBridge.LIZ(true, "chooseImage:ok", i, 0, jSONArray);
        } catch (IOException e2) {
            e = e2;
        }
    }

    public FeedBackJsBridge$chooseImage$callback$1(FeedBackJsBridge feedBackJsBridge, int i) {
        this.LIZ = feedBackJsBridge;
        this.LIZIZ = i;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
    public final void onFailed(int i, String extraMsg) {
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        if (i == 7) {
            BdpLogger.e("FeedBackJsBridge", "onCancel");
            this.LIZ.LIZ(false, "chooseImage:fail cancel", this.LIZIZ, 10502, null);
            return;
        }
        BdpLogger.e("FeedBackJsBridge", "onFail", extraMsg);
        FeedBackJsBridge feedBackJsBridge = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chooseImage:internal error, cause: ");
        sb.append(i);
        sb.append(", errMsg: ");
        sb.append(extraMsg);
        feedBackJsBridge.LIZ(false, StringBuilderCache.release(sb), this.LIZIZ, 10401, null);
    }
}
