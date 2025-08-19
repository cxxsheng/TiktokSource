package com.xiaomi.camera.sdk;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.util.ArrayMap;
import android.util.Size;
import android.util.SparseIntArray;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.extensions.vendortag.CameraCharacteristicsVendorTags;
import com.xiaomi.extensions.vendortag.VendorTagHelper;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class DefaultSizeContainer {
    public final String DEFAULT_JSON = "[{\"Mode\":\"Normal\",\"ModeAbility\":[{\"RoleName\":\"Rear\",\"SupportSizeObject\":{\"Preview\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":2400,\"height\":1080},{\"width\":1600,\"height\":720},{\"width\":1280,\"height\":960},{\"width\":1280,\"height\":720}],\"Capture\":[{\"width\":4624,\"height\":3472},{\"width\":4012,\"height\":3008},{\"width\":4608,\"height\":2592},{\"width\":4480,\"height\":2016},{\"width\":3968,\"height\":2232},{\"width\":4000,\"height\":1800},{\"width\":4208,\"height\":3120},{\"width\":3840,\"height\":2160},{\"width\":3008,\"height\":2256},{\"width\":2592,\"height\":1940},{\"width\":2560,\"height\":1440},{\"width\":2560,\"height\":1152}],\"ContinueYuv\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":2400,\"height\":1080}]}},{\"RoleName\":\"Front\",\"SupportSizeObject\":{\"Preview\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":2400,\"height\":1080},{\"width\":1600,\"height\":720},{\"width\":1280,\"height\":960},{\"width\":1280,\"height\":720}],\"Capture\":[{\"width\":2592,\"height\":1940},{\"width\":2560,\"height\":1440},{\"width\":2560,\"height\":1152}],\"ContinueYuv\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":2400,\"height\":1080}]}},{\"RoleName\":\"UltraWide\",\"SupportSizeObject\":{\"Preview\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":2400,\"height\":1080}],\"Capture\":[{\"width\":4208,\"height\":3120},{\"width\":4096,\"height\":2304},{\"width\":4160,\"height\":1872}],\"ContinueYuv\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":2400,\"height\":1080}]}}]},{\"Mode\":\"SuperNight\",\"ModeAbility\":[{\"RoleName\":\"Front\",\"SupportSizeObject\":{\"Preview\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":2400,\"height\":1080},{\"width\":1600,\"height\":720},{\"width\":1280,\"height\":960},{\"width\":1280,\"height\":720}],\"Capture\":[{\"width\":2592,\"height\":1940},{\"width\":2560,\"height\":1440},{\"width\":2560,\"height\":1152},{\"width\":2400,\"height\":1080}]}},{\"RoleName\":\"Rear\",\"SupportSizeObject\":{\"Preview\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":2400,\"height\":1080},{\"width\":1600,\"height\":720},{\"width\":1280,\"height\":960},{\"width\":1280,\"height\":720}],\"Capture\":[{\"width\":4624,\"height\":3472},{\"width\":4012,\"height\":3008},{\"width\":4608,\"height\":2592},{\"width\":4480,\"height\":2016},{\"width\":3968,\"height\":2232},{\"width\":4000,\"height\":1800},{\"width\":4208,\"height\":3120},{\"width\":3840,\"height\":2160},{\"width\":3008,\"height\":2256},{\"width\":2592,\"height\":1940},{\"width\":2560,\"height\":1440},{\"width\":2560,\"height\":1152},{\"width\":2400,\"height\":1080}]}}]},{\"Mode\":\"AntiShake\",\"ModeAbility\":[{\"RoleName\":\"Rear\",\"SupportSizeObject\":{\"Preview\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":1280,\"height\":720}],\"Capture\":[{\"width\":1920,\"height\":1080},{\"width\":1440,\"height\":1080},{\"width\":1280,\"height\":720}],\"Video\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":1280,\"height\":720}]}},{\"RoleName\":\"UltraWide\",\"SupportSizeObject\":{\"Preview\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":1280,\"height\":720}],\"Capture\":[{\"width\":1280,\"height\":720},{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080}],\"Video\":[{\"width\":1440,\"height\":1080},{\"width\":1920,\"height\":1080},{\"width\":1280,\"height\":720}]}}]}]";
    public ArrayMap<String, List<Size>> mCameraSupportSizeMap = new ArrayMap<>();
    public SparseIntArray mRoleId2CameraIdMap;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0023 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void init() {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.camera.sdk.DefaultSizeContainer.init():void");
    }

    public DefaultSizeContainer(Context context) throws CameraAccessException, NumberFormatException {
        initCameraIDMap(context);
        init();
    }

    private int getCameraID(String str) {
        int iTranslateRoleID = translateRoleID(str);
        SparseIntArray sparseIntArray = this.mRoleId2CameraIdMap;
        if (sparseIntArray == null || sparseIntArray.indexOfKey(iTranslateRoleID) <= -1) {
            return -1;
        }
        return this.mRoleId2CameraIdMap.get(iTranslateRoleID);
    }

    public static List<Size> parseSizeArray(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(new Size(jSONObjectOptJSONObject.optInt("width"), jSONObjectOptJSONObject.optInt("height")));
            }
        }
        return arrayList;
    }

    private void initCameraIDMap(Context context) throws CameraAccessException, NumberFormatException {
        try {
            CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
            String[] cameraIdList = cameraManager.getCameraIdList();
            this.mRoleId2CameraIdMap = new SparseIntArray(cameraIdList.length);
            for (String str : cameraIdList) {
                Integer num = (Integer) VendorTagHelper.getValueSafely(cameraManager.getCameraCharacteristics(str), CameraCharacteristicsVendorTags.CAMERA_ROLE_ID);
                if (num != null) {
                    try {
                        this.mRoleId2CameraIdMap.put(num.intValue(), Integer.parseInt(str));
                    } catch (NumberFormatException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        } catch (CameraAccessException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int translateRoleID(java.lang.String r4) {
        /*
            r4.getClass()
            int r0 = r4.hashCode()
            r3 = 1
            r2 = 0
            r1 = -1
            switch(r0) {
                case -1804699824: goto Laf;
                case -1793526802: goto La4;
                case -1321219836: goto L99;
                case -1209637772: goto L8e;
                case -1178178565: goto L83;
                case -1178161891: goto L78;
                case -837606273: goto L6d;
                case 2543044: goto L64;
                case 2602954: goto L59;
                case 64365249: goto L4e;
                case 65919651: goto L43;
                case 68152841: goto L3a;
                case 74099628: goto L2f;
                case 1216019851: goto L24;
                case 1355871650: goto L19;
                case 1642500696: goto Le;
                default: goto Ld;
            }
        Ld:
            return r1
        Le:
            java.lang.String r0 = "FrontBokeh"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 81
            return r0
        L19:
            java.lang.String r0 = "UltraWideBokeh"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 63
            return r0
        L24:
            java.lang.String r0 = "VideoSat"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 62
            return r0
        L2f:
            java.lang.String r0 = "Macro"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 22
            return r0
        L3a:
            java.lang.String r0 = "Front"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            return r3
        L43:
            java.lang.String r0 = "Depth"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 25
            return r0
        L4e:
            java.lang.String r0 = "Bokeh"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 61
            return r0
        L59:
            java.lang.String r0 = "Tele"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 20
            return r0
        L64:
            java.lang.String r0 = "Rear"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            return r2
        L6d:
            java.lang.String r0 = "UltraWide"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 21
            return r0
        L78:
            java.lang.String r0 = "FrontSat"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 80
            return r0
        L83:
            java.lang.String r0 = "FrontAux"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 40
            return r0
        L8e:
            java.lang.String r0 = "PhotoSat"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 60
            return r0
        L99:
            java.lang.String r0 = "Rear3PartSat"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 64
            return r0
        La4:
            java.lang.String r0 = "Tele4X"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 23
            return r0
        Laf:
            java.lang.String r0 = "Macro4X"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 24
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.camera.sdk.DefaultSizeContainer.translateRoleID(java.lang.String):int");
    }

    public List<Size> getCaptureSize(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("_");
        sb.append(str);
        sb.append("_");
        sb.append("Capture");
        String strRelease = StringBuilderCache.release(sb);
        if (this.mCameraSupportSizeMap.containsKey(strRelease)) {
            return this.mCameraSupportSizeMap.get(strRelease);
        }
        return new ArrayList();
    }

    public List<Size> getContinueYuvSize(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("_");
        sb.append(str);
        sb.append("_");
        sb.append("ContinueYuv");
        String strRelease = StringBuilderCache.release(sb);
        if (this.mCameraSupportSizeMap.containsKey(strRelease)) {
            return this.mCameraSupportSizeMap.get(strRelease);
        }
        return new ArrayList();
    }

    public List<Size> getPreviewSize(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("_");
        sb.append(str);
        sb.append("_");
        sb.append("Preview");
        String strRelease = StringBuilderCache.release(sb);
        if (this.mCameraSupportSizeMap.containsKey(strRelease)) {
            return this.mCameraSupportSizeMap.get(strRelease);
        }
        return new ArrayList();
    }

    public List<Size> getVideoSize(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("_");
        sb.append(str);
        sb.append("_");
        sb.append("Video");
        String strRelease = StringBuilderCache.release(sb);
        if (this.mCameraSupportSizeMap.containsKey(strRelease)) {
            return this.mCameraSupportSizeMap.get(strRelease);
        }
        return new ArrayList();
    }
}
