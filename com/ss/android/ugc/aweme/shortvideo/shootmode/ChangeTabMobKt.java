package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.InterfaceC682730QjU;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS14S1110000_16;
import kotlin.jvm.internal.ALambdaS8S2300000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class ChangeTabMobKt {
    public static final void LIZIZ(String str, boolean z, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        CreativeMonitorExperiment.LJII("landing_record_mode", new ALambdaS14S1110000_16(str, z, shortVideoContext, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(ObjectContainer objectContainer, ShortVideoContext shortVideoContext, String str, String to, int i, boolean z) {
        String str2;
        T t2;
        String str3 = str;
        Intrinsics.checkNotNullParameter(objectContainer, "<this>");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(to, "to");
        if (!z) {
            str2 = "outer";
        } else {
            str2 = "inner";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = to;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String str4 = "";
        T t3 = str3;
        if (str3 == null) {
            t3 = "";
        }
        objectRef2.element = t3;
        String str5 = "fast_shoot";
        if ("outer".equals(str2) && FamiliarRecordPageUtil.LJIIJ(to)) {
            objectRef.element = "fast_shoot";
        }
        switch (i) {
            case 1:
            case 7:
                str4 = "tab_bar_click";
                break;
            case 2:
            case 8:
                str4 = "tab_bar_slide";
                break;
            case 3:
                str4 = "full_slide";
                break;
            case 4:
                str4 = "cross";
                break;
            case 5:
                str4 = "click_album_btn";
                break;
            case 6:
                str4 = "toolbar";
                break;
        }
        T t4 = objectRef.element;
        CameraShootMode cameraShootMode = CameraShootMode.SHOOT_MODE_SNAP;
        if (Intrinsics.areEqual(t4, cameraShootMode.getLabel()) || Intrinsics.areEqual(t4, CameraShootMode.SHOOT_MODE_QUICK.getLabel())) {
            t2 = "fast_shoot";
        } else if (Intrinsics.areEqual(t4, CameraShootMode.SHOOT_MODE_SPLIT.getLabel()) || Intrinsics.areEqual(t4, CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND.getLabel())) {
            t2 = "video_15";
        } else if (Intrinsics.areEqual(t4, CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND.getLabel())) {
            t2 = "video_60";
        } else if (Intrinsics.areEqual(t4, CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND.getLabel())) {
            t2 = "video_180";
        } else if (Intrinsics.areEqual(t4, CameraShootMode.SHOOT_MODE_PHOTO_M.getLabel())) {
            t2 = "now";
        } else if (Intrinsics.areEqual(t4, CameraShootMode.SHOOT_MODE_INSPIRE.getLabel())) {
            t2 = "inspiration";
        } else if (Intrinsics.areEqual(t4, CameraShootMode.SHOOT_MODE_STORY_TEXT.getLabel())) {
            t2 = "text";
        } else {
            t2 = objectRef.element;
        }
        objectRef.element = t2;
        T t5 = objectRef2.element;
        T t6 = str5;
        if (!Intrinsics.areEqual(t5, cameraShootMode.getLabel())) {
            t6 = str5;
            if (!Intrinsics.areEqual(t5, CameraShootMode.SHOOT_MODE_QUICK.getLabel())) {
                if (Intrinsics.areEqual(t5, CameraShootMode.SHOOT_MODE_SPLIT.getLabel()) || Intrinsics.areEqual(t5, CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND.getLabel())) {
                    t6 = "video_15";
                } else if (Intrinsics.areEqual(t5, CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND.getLabel())) {
                    t6 = "video_60";
                } else if (Intrinsics.areEqual(t5, CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND.getLabel())) {
                    t6 = "video_180";
                } else if (Intrinsics.areEqual(t5, CameraShootMode.SHOOT_MODE_PHOTO_M.getLabel())) {
                    t6 = "now";
                } else if (Intrinsics.areEqual(t5, CameraShootMode.SHOOT_MODE_INSPIRE.getLabel())) {
                    t6 = "inspiration";
                } else if (Intrinsics.areEqual(t5, CameraShootMode.SHOOT_MODE_STORY_TEXT.getLabel())) {
                    t6 = "text";
                } else {
                    t6 = objectRef2.element;
                }
            }
        }
        objectRef2.element = t6;
        ObjectContainerExtensionsKt.LIZIZ(objectContainer, InterfaceC682730QjU.class, new ALambdaS8S2300000_16(shortVideoContext, (ShortVideoContext) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<String>) str2, str4, (String) 4));
    }
}
