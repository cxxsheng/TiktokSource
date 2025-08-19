package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CommentNpsCardView extends FrameLayout {
    public IECLiveHybridComponent a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentNpsCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentNpsCardView", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentNpsCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CommentNpsCardView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
    }

    public final void LIZ(PromotionProductCommentSurveyDTO surveyDTO, String scene, String productId) {
        String surveyUrl;
        Lifecycle lifecycle;
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(surveyDTO, "surveyDTO");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(productId, "productId");
        if (AnchorV3ParamKt.isNotNullOrEmpty(surveyDTO.getSurveyUrl())) {
            surveyUrl = surveyDTO.getSurveyUrl();
            if (surveyUrl == null) {
                surveyUrl = "";
            }
        } else {
            surveyUrl = "https://tosv.byted.org/obj/gecko-internal/webcast/ecom/lynx/ecom_share_fission_promotion/comment_survey/template.js";
        }
        HashMap map = new HashMap();
        map.put("surveyModel", ECHybridGsonUtilKt.toJSONString(surveyDTO));
        map.put(Scene.SCENE_SERVICE, scene);
        Boolean bool = Boolean.FALSE;
        map.put("showSubOption", bool);
        map.put("editingContent", bool);
        map.put("selectedSubOptionsMap", new JSONObject());
        map.put("contentTextMap", new JSONObject());
        map.put("productId", productId);
        IECLiveHybridComponent iECLiveHybridComponent = this.a;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            lifecycle = componentActivity.getLifecycle();
        } else {
            lifecycle = null;
        }
        this.a = ECLiveHybridUtil.createLiveHybridComponent(context, surveyUrl, map, this, null, hybridType, lifecycle, true, false, null, null);
    }
}
