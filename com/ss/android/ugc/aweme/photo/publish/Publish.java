package com.ss.android.ugc.aweme.photo.publish;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public final class Publish {
    public static final List<Integer> LIZ = Arrays.asList(41, 50, 51, 52, 53, 54, 55, 56, 57, 58);

    public static boolean LIZJ(int i) {
        return i == 8 || i == 7 || i == 9;
    }

    public static boolean LIZIZ(Object obj) {
        if (obj instanceof BaseShortVideoContext) {
            return ((BaseShortVideoContext) obj).getPublishModel().isFromShortCutPublish();
        }
        return false;
    }

    public static String LIZ(int i, Object obj) {
        if (i != 0 && i != 7 && i != 8 && i != 9) {
            return null;
        }
        IFoundationAVService iFoundationAVService = (IFoundationAVService) ServiceManagerExt.getOrNull(IFoundationAVService.class);
        if (iFoundationAVService != null && iFoundationAVService.convertToExposureData(obj).getOrigin() == 1) {
            return "shoot";
        }
        return "upload";
    }
}
