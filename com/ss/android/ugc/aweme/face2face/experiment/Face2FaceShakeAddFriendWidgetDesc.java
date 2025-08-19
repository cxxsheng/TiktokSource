package com.ss.android.ugc.aweme.face2face.experiment;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("shake_view_desc")
/* loaded from: classes.dex */
public final class Face2FaceShakeAddFriendWidgetDesc {
    public static final Face2FaceShakeAddFriendWidgetDesc LIZ = new Face2FaceShakeAddFriendWidgetDesc();
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((Face2FaceShakeAddFriendWidgetDesc$expValue$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.face2face.experiment.Face2FaceShakeAddFriendWidgetDesc$expValue$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return ABManager.getInstance().getStringValue(true, "shake_view_desc", 31744, "面对面分享视频");
            }
        });
        LIZIZ = lazy;
        if (!TextUtils.isEmpty((String) lazy.getValue()) && !TextUtils.equals((String) lazy.getValue(), "找到附近同时抖手机的朋友")) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
    }
}
