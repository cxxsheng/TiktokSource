package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.holder;

import O.O;
import X.C1006870cCQ;
import X.C1006880cCR;
import X.C2227308hI;
import X.C959570ay8;
import X.C962620b33;
import X.InterfaceC1230490i16;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class RelatedRecCoverPresenter implements InterfaceC1230490i16 {
    public final View LIZ;
    public final float LIZIZ;
    public final SmartImageView LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC1230490i16
    public final void unBind() {
    }

    public RelatedRecCoverPresenter(View itemView, float f) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d6__res_0x7f0a1f58);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS326S0000000_28.get$arr$(312));
    }

    @Override // X.InterfaceC1230490i16
    public final void LIZ(Aweme aweme, Integer num) {
        float f;
        Object objCreateFailure;
        String nickname;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1006880cCR c1006880cCRLIZIZ = C1006870cCQ.LIZIZ(aweme);
        C959570ay8 c959570ay8 = C962620b33.LIZ;
        int i = c1006880cCRLIZIZ.LIZIZ;
        if (i == 0) {
            f = 1.0f;
        } else {
            f = c1006880cCRLIZIZ.LIZJ / i;
        }
        RangesKt___RangesKt.coerceIn(f, c959570ay8.LIZ, c959570ay8.LIZIZ);
        try {
            Video video = aweme.getVideo();
            Intrinsics.checkNotNull(video);
            float height = video.getHeight();
            Intrinsics.checkNotNull(aweme.getVideo());
            objCreateFailure = Float.valueOf(height / r0.getWidth());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.des6.rel6.hol.rel42", "bicov", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        Float fValueOf = Float.valueOf(1.0f);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = fValueOf;
        }
        float fFloatValue = ((Number) objCreateFailure).floatValue();
        float f2 = this.LIZIZ;
        int iCoerceIn = RangesKt___RangesKt.coerceIn((int) (f2 * fFloatValue), (int) ((3.0f * f2) / 4.0f), (int) ((f2 * 4.0f) / 3.0f));
        UtilsKt.LJI(iCoerceIn, this.LIZJ);
        UrlModel urlModel = c1006880cCRLIZIZ.LIZ;
        if (C1006870cCQ.LIZ(urlModel)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.resize((int) this.LIZIZ, iCoerceIn);
            lightenImageRequestBuilderLoad.intoImageView(this.LIZJ);
            lightenImageRequestBuilderLoad.callerId("RelatedRecVideoVH");
            Object value = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            lightenImageRequestBuilderLoad.circle((CircleOptions) value);
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0814c1);
            lightenImageRequestBuilderLoad.display();
            SmartImageView smartImageView = this.LIZJ;
            new StringBuilder();
            User author = aweme.getAuthor();
            if (author != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            smartImageView.setContentDescription(O.C(nickname, "的作品"));
        }
    }
}
