package com.ss.android.ugc.aweme.rewarded_ad.draw.v2.presenter;

import X.C19OK;
import X.C19OR;
import android.net.Uri;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.rewarded_ad.draw.ab.DrawSubPendantSchema;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SubPendantPresenter extends QPresenter {
    public C19OR a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        BulletCardView bulletCardView = (BulletCardView) getQuery().find(R.id.zcs).viewNullable();
        if (bulletCardView != null) {
            bulletCardView.release();
        }
        C19OR c19or = this.a;
        if (c19or != null) {
            synchronized (c19or) {
                c19or.LIZ = null;
            }
        }
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C19OR c19or;
        C19OK c19ok;
        if ((qModel instanceof C19OK) && (c19ok = (C19OK) qModel) != null) {
            c19or = c19ok.b;
        } else {
            c19or = null;
        }
        this.a = c19or;
        final BulletCardView bulletCardView = (BulletCardView) getQuery().find(R.id.zcs).viewNullable();
        if (bulletCardView != null) {
            Uri uri = Uri.parse(DrawSubPendantSchema.INSTANCE.getSchema());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            bulletCardView.loadUri(uri, null, new IBulletLifeCycle.Base() { // from class: com.ss.android.ugc.aweme.rewarded_ad.draw.v2.presenter.SubPendantPresenter.onBind.1
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onClose() {
                    super.onClose();
                    C19OR c19or2 = SubPendantPresenter.this.a;
                    if (c19or2 != null) {
                        synchronized (c19or2) {
                            c19or2.LIZ = null;
                        }
                    }
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onRuntimeReady(Uri uri2, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    super.onRuntimeReady(uri2, iKitViewService);
                    C19OR c19or2 = SubPendantPresenter.this.a;
                    if (c19or2 != null) {
                        c19or2.LIZ(new ALambdaS928S0100000_44(bulletCardView, 176));
                    }
                }
            });
        }
    }
}
