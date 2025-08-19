package com.bytedance.minigame.merge.cpapi.impl.handler.media.image;

import android.graphics.Bitmap;
import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.byted.mgl.merge.base.service.protocol.media.entity.BdpMediaEntity;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsChooseImageApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ChooseImageApiHandler extends AbsChooseImageApiHandler {
    public final String TAG;

    public final String getTAG() {
        return this.TAG;
    }

    public final void handleMediaListResultSync(List<? extends BdpMediaEntity> list) throws Throwable {
        File file;
        int i = 2;
        boolean z = false;
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray();
            PathService pathService = (PathService) getContext().getService(PathService.class);
            for (BdpMediaEntity bdpMediaEntity : list) {
                File file2 = new File(bdpMediaEntity.path);
                if (file2.exists()) {
                    String str = this.TAG;
                    Object[] objArr = new Object[i];
                    objArr[z ? 1 : 0] = "media.path ";
                    objArr[1] = bdpMediaEntity.path;
                    AppBrandLogger.d(str, objArr);
                    File currentContextTempDir = pathService.getCurrentContextTempDir();
                    String str2 = bdpMediaEntity.path;
                    Intrinsics.checkNotNullExpressionValue(str2, "media.path");
                    if (StringsKt__StringsJVMKt.endsWith$default(str2, ".png", z, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(System.currentTimeMillis());
                        sb.append(".png");
                        file = new File(currentContextTempDir, StringBuilderCache.release(sb));
                        ImageUtil.compressImage(file2, 640, 480, Bitmap.CompressFormat.PNG, 75, file.toString());
                        String string = file.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toFile.toString()");
                        arrayList.add(string);
                    } else {
                        String str3 = bdpMediaEntity.path;
                        Intrinsics.checkNotNullExpressionValue(str3, "media.path");
                        if (StringsKt__StringsJVMKt.endsWith$default(str3, ".jpg", false, 2, null)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(".jpg");
                            file = new File(currentContextTempDir, StringBuilderCache.release(sb2));
                            ImageUtil.compressImage(file2, 640, 480, Bitmap.CompressFormat.JPEG, 75, file.toString());
                            String string2 = file.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toFile.toString()");
                            arrayList.add(string2);
                        } else {
                            String str4 = bdpMediaEntity.path;
                            Intrinsics.checkNotNullExpressionValue(str4, "media.path");
                            if (StringsKt__StringsJVMKt.endsWith$default(str4, ".jpeg", false, 2, null)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(System.currentTimeMillis());
                                sb3.append(".jpeg");
                                file = new File(currentContextTempDir, StringBuilderCache.release(sb3));
                                ImageUtil.compressImage(file2, 640, 480, Bitmap.CompressFormat.JPEG, 75, file.toString());
                                String string3 = file.toString();
                                Intrinsics.checkNotNullExpressionValue(string3, "toFile.toString()");
                                arrayList.add(string3);
                            } else {
                                String name = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) name, ".", 0, false, 6, (Object) null);
                                String strSubstring = "";
                                if (iLastIndexOf$default > 0) {
                                    String name2 = file2.getName();
                                    Intrinsics.checkNotNullExpressionValue(name2, "file.name");
                                    strSubstring = name2.substring(iLastIndexOf$default);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(System.currentTimeMillis());
                                sb4.append(strSubstring);
                                file = new File(currentContextTempDir, StringBuilderCache.release(sb4));
                                IOUtils.copyFile(file2, file, false);
                                String string4 = file.toString();
                                Intrinsics.checkNotNullExpressionValue(string4, "toFile.toString()");
                                arrayList.add(string4);
                            }
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    String string5 = file.toString();
                    Intrinsics.checkNotNullExpressionValue(string5, "toFile.toString()");
                    jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, pathService.toSchemePath(string5));
                    jSONObject.put("size", IOUtils.getFileSize(file));
                    jSONArray.put(jSONObject);
                    i = 2;
                    z = false;
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray2.put(pathService.toSchemePath((String) it.next()));
            }
            String str5 = this.TAG;
            Object[] objArr2 = new Object[i];
            objArr2[0] = "tempFilePaths ";
            objArr2[1] = jSONArray2.toString();
            AppBrandLogger.d(str5, objArr2);
            AbsChooseImageApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsChooseImageApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.tempFilePaths(jSONArray2);
            callbackParamBuilderCreate.tempFiles(jSONArray);
            callbackOk(callbackParamBuilderCreate.build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.med.ima.cho8", "hmedliressy", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(this.TAG, "handleImageFiles", e);
            callbackNativeException(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseImageApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "ChooseImageApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsChooseImageApiHandler
    public void handleApi(final AbsChooseImageApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final Ref.IntRef intRef = new Ref.IntRef();
        JSONArray jSONArray = paramParser.sourceType;
        if (jSONArray != null && jSONArray.length() > 0) {
            int length = paramParser.sourceType.length();
            for (int i = 0; i < length; i++) {
                Object obj = paramParser.sourceType.get(i);
                if (Intrinsics.areEqual(obj, "camera")) {
                    intRef.element |= 1;
                } else if (Intrinsics.areEqual(obj, "album")) {
                    intRef.element |= 2;
                }
            }
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.image.ChooseImageApiHandler.handleApi.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Integer num = paramParser.count;
                int i2 = 9;
                if (num == null) {
                    num = 9;
                }
                int iIntValue = num.intValue();
                if (iIntValue > 0) {
                    i2 = 20;
                    if (iIntValue <= 20) {
                        i2 = iIntValue;
                    }
                }
                ImageService imageService = (ImageService) this.getContext().getService(ImageService.class);
                int i3 = intRef.element;
                final ChooseImageApiHandler chooseImageApiHandler = this;
                imageService.chooseImages(i3, 1, i2, new ImageService.ResultCallback<List<? extends BdpMediaEntity>>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.image.ChooseImageApiHandler.handleApi.1.1
                    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
                    public void onSucceed(final List<? extends BdpMediaEntity> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        final ChooseImageApiHandler chooseImageApiHandler2 = chooseImageApiHandler;
                        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.image.ChooseImageApiHandler$handleApi$1$1$onSucceed$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                chooseImageApiHandler2.handleMediaListResultSync(result);
                            }
                        });
                    }

                    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
                    public void onFailed(int i4, String extraMsg) {
                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                        if (i4 != 3) {
                            if (i4 != 7) {
                                if (i4 != 9) {
                                    if (i4 != 16) {
                                        chooseImageApiHandler.callbackUnknownError("chooseImage");
                                        return;
                                    } else {
                                        chooseImageApiHandler.callbackSystemAuthDeny();
                                        return;
                                    }
                                }
                                chooseImageApiHandler.callbackAuthDeny();
                                return;
                            }
                            chooseImageApiHandler.callbackCancel();
                            return;
                        }
                        chooseImageApiHandler.callbackInternalError(extraMsg);
                    }
                });
            }
        });
    }
}
