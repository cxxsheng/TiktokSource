package com.ss.android.ugc.aweme.tools.external.anchor.imagefilter;

import X.C1068940doX;
import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ImageFilterFeedAnchor extends BaseFeedsAnchor {
    public int A;
    public final Activity x;
    public Disposable y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onDestroyView() {
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        String title;
        AnchorInfo anchorInfo;
        this.z = true;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            title = anchorInfo.getTitle();
        } else {
            title = null;
        }
        if (!TextUtils.isEmpty(title)) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", C1068940doX.LIZIZ(this.l), "com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterFeedAnchor", "com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterFeedAnchor", "mobAnchorShowRealImpl", "()V", "0");
            this.A = 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", C1068940doX.LIZIZ(this.l), "com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterFeedAnchor", "com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterFeedAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        Aweme aweme;
        super.onClick(view);
        Disposable disposable = this.y;
        if ((disposable != null && !disposable.isDisposed()) || this.a.getAlpha() != 1.0f || (aweme = this.l) == null) {
            return;
        }
        this.y = ImageFilterAnchorHelperKt.LIZ(this.x, aweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageFilterFeedAnchor(ViewGroup parent, Activity activity) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = activity;
        this.A = -1;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException, NumberFormatException {
        AnchorInfo anchorInfo;
        int i;
        String logExtra;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            if (TextUtils.isEmpty(anchorInfo.getTitle())) {
                ImageFilterAnchorHelperKt.LIZIZ(0.0f, this.a);
                return;
            }
            ImageFilterAnchorHelperKt.LIZIZ(1.0f, this.a);
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            if (anchorInfo2 != null && (logExtra = anchorInfo2.getLogExtra()) != null) {
                i = Integer.parseInt(logExtra);
            } else {
                i = -1;
            }
            boolean z = this.z;
            int i2 = this.A;
            if (z && i >= 0 && i > i2) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", C1068940doX.LIZIZ(aweme), "com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterFeedAnchor", "com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterFeedAnchor", "anchorShowMob", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                this.A = i;
            }
            super.LJIILLIIL(jSONObject, aweme);
        }
    }
}
