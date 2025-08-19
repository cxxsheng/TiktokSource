package com.ss.android.ugc.aweme.record;

import X.C0XNL;
import X.C1366790lYw;
import X.InterfaceC680210QfQ;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creation.BizData;
import defpackage.v2;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class PublishGuideScene extends Scene implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final ShortVideoContext b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public PublishGuideScene(ObjectContainer diContainer, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = shortVideoContext;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        BizData bizData;
        BizDataCompat bizDataCompat;
        Object obj;
        String hintInfo;
        RoundedLinearLayout roundedLinearLayout;
        SimpleDraweeView simpleDraweeView;
        TextView textView;
        SimpleDraweeView simpleDraweeView2;
        final ImageView imageView;
        ViewTreeObserver viewTreeObserver;
        Map<PassDataType, ComposerPassData> composerPassData;
        Creation creation;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e89, container, false);
        try {
            ShortVideoContext shortVideoContext = this.b;
            ECCommentModel eCCommentModel = null;
            if (shortVideoContext != null && (creation = shortVideoContext.U6) != null) {
                bizData = creation.getBizData();
            } else {
                bizData = null;
            }
            if (bizData instanceof BizDataCompat) {
                bizDataCompat = (BizDataCompat) bizData;
            } else {
                bizDataCompat = null;
            }
            if (bizDataCompat == null || (composerPassData = bizDataCompat.getComposerPassData()) == null) {
                obj = null;
            } else {
                obj = (ComposerPassData) composerPassData.get(PassDataType.EC_COMMENT_DATA);
            }
            if (obj instanceof ECCommentModel) {
                eCCommentModel = (ECCommentModel) obj;
            }
            if (eCCommentModel == null || (hintInfo = eCCommentModel.getHintInfo()) == null) {
                hintInfo = "";
            }
            final JSONObject jSONObject = new JSONObject(hintInfo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.foq)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.040Z
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver(), this);
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.height = (int) (imageView.getMeasuredWidth() * 1.33d);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
                        }
                    }
                });
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zis)) != null) {
                simpleDraweeView2.setImageURI(jSONObject.optString("thumb_img"));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zix)) != null) {
                textView.setText(jSONObject.optString("thumb_title"));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zip)) != null) {
                simpleDraweeView.setImageURI(jSONObject.optString("arrow_url"));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (roundedLinearLayout = (RoundedLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ziq)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedLinearLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.record.PublishGuideScene$onCreateView$1$1$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, PublishGuideScene$onCreateView$1$1$2.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(PublishGuideScene$onCreateView$1$1$2 publishGuideScene$onCreateView$1$1$2, View view) {
                        String simpleName;
                        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        String strOptString = jSONObject.optString("panel_url");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        C1366790lYw.LIZ(context, strOptString);
                        CreativeMonitorExperiment.LJII("product_comment_page_entrance_click", AFLambdaS358S0000000_6.get$arr$(289));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(publishGuideScene$onCreateView$1$1$2.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec.PublishGuideScene$onCreateView$1$1$2", "com_ss_android_ugc_aweme_record_PublishGuideScene$onCreateView$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            CreativeMonitorExperiment.LJII("product_comment_page_entrance_show", AFLambdaS358S0000000_6.get$arr$(290));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rec.PublishGuideScene", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
