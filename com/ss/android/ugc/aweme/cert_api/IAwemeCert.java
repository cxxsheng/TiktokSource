package com.ss.android.ugc.aweme.cert_api;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.SurfaceView;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.cert_api.interfaces.ICertFaceLiveCallback;
import com.ss.android.ugc.aweme.cert_api.interfaces.ICertResDownloadCallback;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface IAwemeCert {

    public interface FaceLiveProxyCallback {
        void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject);
    }

    public interface H5CallbackProxy {
        void onH5Close(JSONObject jSONObject);
    }

    public interface ICertDialogDependProxy {
        boolean showDialog(FaceDetectDialogParams faceDetectDialogParams);

        ICertLoadingDialogProxy showloading(Context context, String str);
    }

    public interface ICertLoadingDialogProxy {
        void dismiss();

        void show();
    }

    /* loaded from: classes13.dex */
    public interface ICertResultCallbackProxy<T extends BaseResult> {
        void onCertResult(int i, String str, T t2);
    }

    /* loaded from: classes13.dex */
    public interface IFaceDetectVEDependency {
        void init(SurfaceView surfaceView);

        void release();

        void setImage(byte[] bArr, int i, int i2);
    }

    /* loaded from: classes13.dex */
    public interface IFaceDetectView {
        View getView();

        void onBackPressed();

        void onPause();

        void onResume();

        void release();

        void setCallback(IFaceDetectViewCallback iFaceDetectViewCallback);

        void setSize(int i, int i2);

        void setVeDependency(IFaceDetectVEDependency iFaceDetectVEDependency);
    }

    /* loaded from: classes13.dex */
    public interface IFaceDetectViewCallback {
        void onEnd();
    }

    /* loaded from: classes13.dex */
    public interface IFaceDetectViewDelegate {
        Activity getActivity();

        float getRadius();

        float getTranslationY();

        void onCreateView(IFaceDetectView iFaceDetectView);

        FaceDetectUeType ueType();

        FaceDetectUiType uiType();
    }

    /* loaded from: classes37.dex */
    public interface IWebEventCallbackProxy {
        void onWebEvent(String str, JSONObject jSONObject);
    }

    /* loaded from: classes37.dex */
    public interface IWebEventCallbackProxyV2 extends IWebEventCallbackProxy {

        public interface IWebEventCompleteCallbackProxy {
            void onEventComplete(boolean z, JSONObject jSONObject);
        }

        void onWebEventV2(Context context, String str, JSONObject jSONObject, IWebEventCompleteCallbackProxy iWebEventCompleteCallbackProxy);
    }

    public interface OCRProxyCallback {
        void onDetectOCRFinish(int i, int i2, String str, JSONObject jSONObject);
    }

    public interface PermissionCallbackProxy {
        void onRequest(boolean z);
    }

    /* loaded from: classes13.dex */
    public interface ProgressCallbackProxy {
        int progressFinish(int i, JSONObject jSONObject);
    }

    void checkAndDownloadRes(Context context, HashMap<String, String> map, ICertResDownloadCallback iCertResDownloadCallback);

    void checkLoadStatus(Context context, HashMap<String, String> map, ICertResDownloadCallback iCertResDownloadCallback);

    JSONObject convertOCRData(Context context, int i, String str, int i2, int i3);

    void doOCRDetect(Context context, String str, int i, HashMap<String, String> map, OCRProxyCallback oCRProxyCallback);

    void doOfflineFaceLive(Context context, Bitmap bitmap, ICertFaceLiveCallback iCertFaceLiveCallback);

    @Deprecated(message = "replace with setEnv")
    void enableBoe(boolean z);

    String getBytedCertVersionCode();

    Intent getTakeOCRPhotoIntent(Activity activity, String str);

    void keepUriPhoto(Context context, String str, Uri uri);

    void preload(Context context, HashMap<String, String> map, ICertResDownloadCallback iCertResDownloadCallback);

    void setEnv(String str, String str2, String str3);

    void setTheme(HashMap<String, Object> map);

    void setWebEventCallback(IWebEventCallbackProxy iWebEventCallbackProxy);

    void startBytedCert(Activity activity, Map<String, String> map, IWebEventCallbackProxy iWebEventCallbackProxy, ICertResultCallbackProxy<AwemeCertResult> iCertResultCallbackProxy, H5CallbackProxy h5CallbackProxy);

    void startCertFlow(Context context, HashMap<String, String> map, ICertResultCallbackProxy<AwemeCertResult> iCertResultCallbackProxy);

    void startFaceLiveness(Context context, FaceLivenessParams faceLivenessParams, FaceLiveProxyCallback faceLiveProxyCallback, IFaceDetectViewDelegate iFaceDetectViewDelegate);

    void startFaceLiveness(Context context, Map<String, String> map, String str, String str2, FaceLiveProxyCallback faceLiveProxyCallback);

    void startTakeOCRPhoto(Activity activity, String str, int i, PermissionCallbackProxy permissionCallbackProxy);

    public static final class FaceDetectDialogParams {
        public final Context ctx;
        public final String message;
        public final DialogInterface.OnClickListener negativeAction;
        public final String negativeLabel;
        public final DialogInterface.OnClickListener positiveAction;
        public final String positiveLabel;
        public final String title;

        public final FaceDetectDialogParams copy(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
            return new FaceDetectDialogParams(context, str, str2, str3, str4, onClickListener, onClickListener2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FaceDetectDialogParams)) {
                return false;
            }
            FaceDetectDialogParams faceDetectDialogParams = (FaceDetectDialogParams) obj;
            return Intrinsics.areEqual(this.ctx, faceDetectDialogParams.ctx) && Intrinsics.areEqual(this.title, faceDetectDialogParams.title) && Intrinsics.areEqual(this.message, faceDetectDialogParams.message) && Intrinsics.areEqual(this.positiveLabel, faceDetectDialogParams.positiveLabel) && Intrinsics.areEqual(this.negativeLabel, faceDetectDialogParams.negativeLabel) && Intrinsics.areEqual(this.positiveAction, faceDetectDialogParams.positiveAction) && Intrinsics.areEqual(this.negativeAction, faceDetectDialogParams.negativeAction);
        }

        public int hashCode() {
            Context context = this.ctx;
            int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.message;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.positiveLabel;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.negativeLabel;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            DialogInterface.OnClickListener onClickListener = this.positiveAction;
            int iHashCode6 = (iHashCode5 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
            DialogInterface.OnClickListener onClickListener2 = this.negativeAction;
            return iHashCode6 + (onClickListener2 != null ? onClickListener2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FaceDetectDialogParams(ctx=");
            sb.append(this.ctx);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(", message=");
            sb.append(this.message);
            sb.append(", positiveLabel=");
            sb.append(this.positiveLabel);
            sb.append(", negativeLabel=");
            sb.append(this.negativeLabel);
            sb.append(", positiveAction=");
            sb.append(this.positiveAction);
            sb.append(", negativeAction=");
            sb.append(this.negativeAction);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Context getCtx() {
            return this.ctx;
        }

        public final String getMessage() {
            return this.message;
        }

        public final DialogInterface.OnClickListener getNegativeAction() {
            return this.negativeAction;
        }

        public final String getNegativeLabel() {
            return this.negativeLabel;
        }

        public final DialogInterface.OnClickListener getPositiveAction() {
            return this.positiveAction;
        }

        public final String getPositiveLabel() {
            return this.positiveLabel;
        }

        public final String getTitle() {
            return this.title;
        }

        public FaceDetectDialogParams(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
            this.ctx = context;
            this.title = str;
            this.message = str2;
            this.positiveLabel = str3;
            this.negativeLabel = str4;
            this.positiveAction = onClickListener;
            this.negativeAction = onClickListener2;
        }
    }

    public static final class FaceLivenessParams {
        public final ICertDialogDependProxy certDialogDepend;
        public final Drawable customBg;
        public final HashMap<String, String> dict;
        public final String identityCode;
        public final String identityName;
        public final boolean setThemeConfig;
        public final Drawable titleIcon;

        public final FaceLivenessParams copy(HashMap<String, String> dict, Drawable drawable, Drawable drawable2, ICertDialogDependProxy iCertDialogDependProxy, String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(dict, "dict");
            return new FaceLivenessParams(dict, drawable, drawable2, iCertDialogDependProxy, str, str2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FaceLivenessParams)) {
                return false;
            }
            FaceLivenessParams faceLivenessParams = (FaceLivenessParams) obj;
            return Intrinsics.areEqual(this.dict, faceLivenessParams.dict) && Intrinsics.areEqual(this.customBg, faceLivenessParams.customBg) && Intrinsics.areEqual(this.titleIcon, faceLivenessParams.titleIcon) && Intrinsics.areEqual(this.certDialogDepend, faceLivenessParams.certDialogDepend) && Intrinsics.areEqual(this.identityName, faceLivenessParams.identityName) && Intrinsics.areEqual(this.identityCode, faceLivenessParams.identityCode) && this.setThemeConfig == faceLivenessParams.setThemeConfig;
        }

        public int hashCode() {
            int iHashCode = this.dict.hashCode() * 31;
            Drawable drawable = this.customBg;
            int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
            Drawable drawable2 = this.titleIcon;
            int iHashCode3 = (iHashCode2 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
            ICertDialogDependProxy iCertDialogDependProxy = this.certDialogDepend;
            int iHashCode4 = (iHashCode3 + (iCertDialogDependProxy == null ? 0 : iCertDialogDependProxy.hashCode())) * 31;
            String str = this.identityName;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.identityCode;
            return ((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.setThemeConfig ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FaceLivenessParams(dict=");
            sb.append(this.dict);
            sb.append(", customBg=");
            sb.append(this.customBg);
            sb.append(", titleIcon=");
            sb.append(this.titleIcon);
            sb.append(", certDialogDepend=");
            sb.append(this.certDialogDepend);
            sb.append(", identityName=");
            sb.append(this.identityName);
            sb.append(", identityCode=");
            sb.append(this.identityCode);
            sb.append(", setThemeConfig=");
            sb.append(this.setThemeConfig);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final ICertDialogDependProxy getCertDialogDepend() {
            return this.certDialogDepend;
        }

        public final Drawable getCustomBg() {
            return this.customBg;
        }

        public final HashMap<String, String> getDict() {
            return this.dict;
        }

        public final String getIdentityCode() {
            return this.identityCode;
        }

        public final String getIdentityName() {
            return this.identityName;
        }

        public final boolean getSetThemeConfig() {
            return this.setThemeConfig;
        }

        public final Drawable getTitleIcon() {
            return this.titleIcon;
        }

        public FaceLivenessParams(HashMap<String, String> dict, Drawable drawable, Drawable drawable2, ICertDialogDependProxy iCertDialogDependProxy, String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(dict, "dict");
            this.dict = dict;
            this.customBg = drawable;
            this.titleIcon = drawable2;
            this.certDialogDepend = iCertDialogDependProxy;
            this.identityName = str;
            this.identityCode = str2;
            this.setThemeConfig = z;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class FaceDetectUeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FaceDetectUeType[] $VALUES;
        public static final FaceDetectUeType SHOW_FACE = new FaceDetectUeType("SHOW_FACE", 0);
        public static final FaceDetectUeType VIRTUAL_AVATAR = new FaceDetectUeType("VIRTUAL_AVATAR", 1);
        public static final FaceDetectUeType NO_FACE = new FaceDetectUeType("NO_FACE", 2);

        public static final /* synthetic */ FaceDetectUeType[] $values() {
            return new FaceDetectUeType[]{SHOW_FACE, VIRTUAL_AVATAR, NO_FACE};
        }

        public static EnumEntries<FaceDetectUeType> getEntries() {
            return $ENTRIES;
        }

        public static FaceDetectUeType[] values() {
            return (FaceDetectUeType[]) $VALUES.clone();
        }

        static {
            FaceDetectUeType[] faceDetectUeTypeArr$values = $values();
            $VALUES = faceDetectUeTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(faceDetectUeTypeArr$values);
        }

        public static FaceDetectUeType valueOf(String str) {
            return (FaceDetectUeType) Enum.valueOf(FaceDetectUeType.class, str);
        }

        public FaceDetectUeType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class FaceDetectUiType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FaceDetectUiType[] $VALUES;
        public static final FaceDetectUiType FULL_SCREEN = new FaceDetectUiType("FULL_SCREEN", 0);
        public static final FaceDetectUiType HALF_SCREEN = new FaceDetectUiType("HALF_SCREEN", 1);

        public static final /* synthetic */ FaceDetectUiType[] $values() {
            return new FaceDetectUiType[]{FULL_SCREEN, HALF_SCREEN};
        }

        public static EnumEntries<FaceDetectUiType> getEntries() {
            return $ENTRIES;
        }

        public static FaceDetectUiType[] values() {
            return (FaceDetectUiType[]) $VALUES.clone();
        }

        static {
            FaceDetectUiType[] faceDetectUiTypeArr$values = $values();
            $VALUES = faceDetectUiTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(faceDetectUiTypeArr$values);
        }

        public static FaceDetectUiType valueOf(String str) {
            return (FaceDetectUiType) Enum.valueOf(FaceDetectUiType.class, str);
        }

        public FaceDetectUiType(String str, int i) {
        }
    }
}
