package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink;

import X.C1707880uR5;
import X.C1732650v52;
import X.C1754270vdu;
import X.C2249761Cup;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TextWebLinkViewManager {
    public final View LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public final void LIZIZ() {
        C1707880uR5.LJI((View) this.LIZIZ.getValue());
        C1707880uR5.LIZIZ((View) this.LIZJ.getValue());
    }

    public TextWebLinkViewManager(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 296));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 301));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 298));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 299));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 297));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 300));
        this.LJII = UnitUtils.dp2px(224.0d);
        this.LJIIIIZZ = UnitUtils.dp2px(168.0d);
    }

    public final void LIZ(C2249761Cup c2249761Cup, Message message) {
        Long lValueOf;
        int iIntValue;
        int iIntValue2;
        View view;
        GradientDrawable gradientDrawable;
        Drawable background;
        Drawable drawable;
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        Integer height;
        Integer width;
        StringBuilder sb = new StringBuilder(" msg = ");
        Drawable drawableMutate = null;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" we = ");
        sb.append(c2249761Cup);
        IMLog.LIZ(sb.toString());
        if (message == null || c2249761Cup == null) {
            return;
        }
        C1707880uR5.LIZIZ((View) this.LIZIZ.getValue());
        C1707880uR5.LJI((View) this.LIZJ.getValue());
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams((ImageView) this.LIZLLL.getValue());
        UrlModel urlModel = c2249761Cup.LJIIIIZZ;
        if (urlModel != null && (width = urlModel.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = this.LJIIIIZZ;
        }
        frescoLoadParams.LJFF = iIntValue;
        UrlModel urlModel2 = c2249761Cup.LJIIIIZZ;
        if (urlModel2 != null && (height = urlModel2.getHeight()) != null) {
            iIntValue2 = height.intValue();
        } else {
            iIntValue2 = this.LJII;
        }
        frescoLoadParams.LJI = iIntValue2;
        frescoLoadParams.setUrlModel(c2249761Cup.LJIIIIZZ);
        frescoLoadParams.setCallerId(C1732650v52.LIZ("urlToVideo", LiveAudienceAvatarConfig.DEFAULT));
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        if (ABIMExperienceOptPart1.LJFF() && (draweeView = (DraweeView) this.LIZLLL.getValue()) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setCornersRadius(ABIMExperienceOptPart1.LJIIL());
            genericDraweeHierarchy.setRoundingParams(roundingParams);
        }
        try {
            if (ABIMExperienceOptPart1.LJFF()) {
                Context context = this.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawable = ABIMExperienceOptPart1.LJIIZILJ(context);
            } else {
                drawable = ContextCompat.getDrawable(this.LIZ.getContext(), R.drawable.im_video_loading_background_with_icon_opt);
            }
            frescoLoadParams.LJJIIJ = drawable;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.tex7.web21.tex59", "bivi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ImFrescoHelper.loadFresco(frescoLoadParams);
        if (IMExtensionsKt.isNonNullOrEmpty(c2249761Cup.LJIIIZ)) {
            View view2 = (View) this.LJ.getValue();
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            View view3 = (View) this.LJ.getValue();
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            View view4 = (View) this.LJ.getValue();
            if (view4 != null && (background = view4.getBackground()) != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
            }
        }
        ImFrescoHelper.LIZ((SimpleDraweeView) this.LJFF.getValue(), c2249761Cup.LJIIJ, "urlToVideo_bind_avatar");
        TextView textView = (TextView) this.LJI.getValue();
        if (textView != null) {
            textView.setText(c2249761Cup.LJIIIZ);
        }
        View view5 = (View) this.LIZIZ.getValue();
        if (view5 != null && view5.getVisibility() == 8 && (view = (View) this.LIZJ.getValue()) != null) {
            view.getVisibility();
        }
    }
}
