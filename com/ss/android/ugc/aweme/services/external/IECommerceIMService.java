package com.ss.android.ugc.aweme.services.external;

import android.app.Activity;
import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public interface IECommerceIMService {
    Object generateVideoCover(String str, String str2, Bitmap.CompressFormat compressFormat, Bitmap.Config config, Continuation<? super Boolean> continuation);

    String getCameraCacheDir(String str);

    String getCameraShootDir(String str);

    double getOriginalImageSizeToMB(String str);

    void startECommerceIMMediaChooseActivity(Fragment fragment, Activity activity, ChooseMediaConfig chooseMediaConfig, int i);

    void startECommerceIMMediaChooseActivity(Fragment fragment, Activity activity, ChooseMediaConfig chooseMediaConfig, int i, boolean z);

    void startECommerceIMRecordActivity(Fragment fragment, Activity activity, RecordConfig recordConfig, int i);

    void uploadImage(List<String> list, int i, AuthConfig authConfig, ImageUploadOptions imageUploadOptions, Function1<? super JSONObject, Unit> function1, Function1<? super JSONObject, Unit> function12, Function1<? super JSONObject, Unit> function13);

    void uploadImage(List<String> list, int i, AuthConfig authConfig, Function1<? super JSONObject, Unit> function1, Function1<? super JSONObject, Unit> function12, Function1<? super JSONObject, Unit> function13);

    void uploadVideo(String str, int i, AuthConfig authConfig, Function1<? super JSONObject, Unit> function1, Function1<? super JSONObject, Unit> function12);

    public static final class DefaultImpls {
        public static /* synthetic */ Object generateVideoCover$default(IECommerceIMService iECommerceIMService, String str, String str2, Bitmap.CompressFormat compressFormat, Bitmap.Config config, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    compressFormat = Bitmap.CompressFormat.JPEG;
                }
                if ((i & 8) != 0) {
                    config = Bitmap.Config.ARGB_8888;
                }
                return iECommerceIMService.generateVideoCover(str, str2, compressFormat, config, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateVideoCover");
        }
    }
}
